# Online Auction System

## Overview
The Online Auction System is a web application that allows users to register, list products for auction, place bids, and manage auctions in real-time. The system includes features for both buyers and sellers, as well as an admin dashboard for managing the overall platform.

## Features
- **User Registration and Login**: Users can create accounts and log in to the system.
- **Product Listing for Sellers**: Sellers can list their products for auction, providing details such as name, description, and starting price.
- **Bidding System for Buyers**: Buyers can place bids on products, with real-time updates on the highest bid.
- **Auction Timer**: Each auction has a timer that counts down to the end of the bidding period.
- **Winner Selection**: The system automatically selects the highest bidder as the winner once the auction ends.
- **Notifications**: Users receive notifications for important events, such as being outbid or winning an auction.
- **Search and Filter Options**: Users can search for products and filter listings based on various criteria.
- **Payment Integration**: The system supports payment processing for completed auctions.
- **Admin Dashboard**: Admins can manage users, products, and view reports on auction activities.
- **Reports and History**: Users can view their bidding history and auction results.

## Getting Started
### Prerequisites
- Java 11 or higher
- Maven
- A relational database (e.g., MySQL, PostgreSQL)

### Installation
1. Clone the repository:
   ```
   git clone <repository-url>
   ```
2. Navigate to the project directory:
   ```
   cd online-auction-system
   ```
3. Install dependencies:
   ```
   mvn install
   ```
4. Configure the database connection in `src/main/resources/application.properties`.
5. Run the application:
   ```
   mvn spring-boot:run
   ```

## Usage
- Access the application in your web browser at `http://localhost:8080`.
- Register a new account or log in with existing credentials.
- Sellers can list products, and buyers can start placing bids.

## Contributing
Contributions are welcome! Please open an issue or submit a pull request for any enhancements or bug fixes.

## License
This project is licensed under the MIT License. See the LICENSE file for details.