package com.bytedance.android.livesdk.share;

import X.C941030aUE;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public interface LivePosterApiService {
    @GET("/webcast/room/paid_live_grab_ticket/")
    Observable<C941030aUE<PaidLiveGrabTicketResponse>> grabPaidLiveTicket(@QueryMap HashMap<String, String> map);

    @GET("/webcast/room/poster/")
    Observable<C941030aUE<PosterResponse>> queryLivePoster(@QueryMap HashMap<String, String> map);

    @GET("/webcast/room/poster_content/")
    Observable<C941030aUE<PosterContentResponse>> queryLivePosterContent(@QueryMap HashMap<String, String> map);

    @GET("/webcast/room/paid_live_view_right/")
    Observable<C941030aUE<PaidLiveRightResponse>> queryPaidLiveViewRight(@QueryMap HashMap<String, String> map);

    @GET("/webcast/room/paid_live_ticket_data/")
    Observable<C941030aUE<PaidLiveShareTicketDataResponse>> queryShareTicketData(@QueryMap HashMap<String, String> map);

    @GET("/webcast/room/paid_live_share_ticket_return/")
    Observable<C941030aUE<ReturnPaidLiveTicketResponse>> returnPaidLiveTicket(@QueryMap HashMap<String, String> map);

    public static final class PaidLiveGrabTicketResponse {

        @SerializedName("from_user")
        public final User fromUser;

        @SerializedName("fail_reason")
        public final String msg;

        @SerializedName("ret_type")
        public final int retType;

        @SerializedName("ticket_id")
        public final long ticketId;

        @SerializedName("ticket_type")
        public final int ticketType;

        public final User getFromUser() {
            return this.fromUser;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final int getRetType() {
            return this.retType;
        }

        public final long getTicketId() {
            return this.ticketId;
        }

        public final int getTicketType() {
            return this.ticketType;
        }

        public PaidLiveGrabTicketResponse() {
            this(0, 4, 0L, null, "");
        }

        public PaidLiveGrabTicketResponse(int i, int i2, long j, User user, String str) {
            this.retType = i;
            this.ticketType = i2;
            this.ticketId = j;
            this.fromUser = user;
            this.msg = str;
        }
    }

    public static final class PaidLiveRightResponse {

        @SerializedName("from_user")
        public final User fromUser;

        @SerializedName("view_right")
        public final int viewRight;

        public final User getFromUser() {
            return this.fromUser;
        }

        public final int getViewRight() {
            return this.viewRight;
        }

        public PaidLiveRightResponse() {
            this(0, null);
        }

        public PaidLiveRightResponse(int i, User user) {
            this.viewRight = i;
            this.fromUser = user;
        }
    }

    public static final class PaidLiveShareTicketDataResponse {

        @SerializedName("original_image")
        public final ImageModel avatar;

        @SerializedName("full_price")
        public final String fullPrice;

        @SerializedName("grey_image")
        public final ImageModel greyImage;

        @SerializedName("purchase_user_count")
        public final int purchaseUserCount;

        @SerializedName("purchase_users")
        public final List<User> purchaseUsers;

        @SerializedName("release_time")
        public final long releaseTime;

        @SerializedName("ticket_detail_url")
        public final String ticketDetailUrl;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        public final ImageModel getAvatar() {
            return this.avatar;
        }

        public final String getFullPrice() {
            return this.fullPrice;
        }

        public final ImageModel getGreyImage() {
            return this.greyImage;
        }

        public final int getPurchaseUserCount() {
            return this.purchaseUserCount;
        }

        public final List<User> getPurchaseUsers() {
            return this.purchaseUsers;
        }

        public final long getReleaseTime() {
            return this.releaseTime;
        }

        public final String getTicketDetailUrl() {
            return this.ticketDetailUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public PaidLiveShareTicketDataResponse() {
            this("", 0L, "", null, null, "", null, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PaidLiveShareTicketDataResponse(String str, long j, String str2, ImageModel imageModel, ImageModel imageModel2, String str3, List<? extends User> list, int i) {
            this.title = str;
            this.releaseTime = j;
            this.fullPrice = str2;
            this.avatar = imageModel;
            this.greyImage = imageModel2;
            this.ticketDetailUrl = str3;
            this.purchaseUsers = list;
            this.purchaseUserCount = i;
        }
    }

    public static final class PosterContentResponse {

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public final String content;

        @SerializedName("date")
        public final String date;

        @SerializedName("date_image")
        public final ImageModel dateImage;

        @SerializedName("image")
        public final ImageModel image;

        @SerializedName("image_vertical")
        public final ImageModel imageVertical;

        public final String getContent() {
            return this.content;
        }

        public final String getDate() {
            return this.date;
        }

        public final ImageModel getDateImage() {
            return this.dateImage;
        }

        public final ImageModel getImage() {
            return this.image;
        }

        public final ImageModel getImageVertical() {
            return this.imageVertical;
        }

        public PosterContentResponse(ImageModel image, ImageModel imageVertical, String content, ImageModel dateImage, String date) {
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(imageVertical, "imageVertical");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(dateImage, "dateImage");
            Intrinsics.checkNotNullParameter(date, "date");
            this.image = image;
            this.imageVertical = imageVertical;
            this.content = content;
            this.dateImage = dateImage;
            this.date = date;
        }
    }

    public static final class PosterImages {

        @SerializedName("preview_image")
        public final ImageModel preImage;

        @SerializedName("image")
        public final ImageModel saveImage;

        public final ImageModel getPreImage() {
            return this.preImage;
        }

        public final ImageModel getSaveImage() {
            return this.saveImage;
        }

        public PosterImages() {
            this(null, null);
        }

        public PosterImages(ImageModel imageModel, ImageModel imageModel2) {
            this.preImage = imageModel;
            this.saveImage = imageModel2;
        }
    }

    /* loaded from: classes25.dex */
    public static final class PosterResponse {

        @SerializedName("image")
        public final ImageModel image;

        @SerializedName("poster_nums")
        public final int posterNumber;

        @SerializedName("poster_order")
        public final int posterOrder;

        @SerializedName("poster_text")
        public final String posterText;

        @SerializedName("image_list")
        public final List<PosterImages> posters;

        @SerializedName("share_content")
        public final String shareContent;

        @SerializedName("share_order")
        public final long shareOrder;

        public final ImageModel getImage() {
            return this.image;
        }

        public final int getPosterNumber() {
            return this.posterNumber;
        }

        public final int getPosterOrder() {
            return this.posterOrder;
        }

        public final String getPosterText() {
            return this.posterText;
        }

        public final List<PosterImages> getPosters() {
            return this.posters;
        }

        public final String getShareContent() {
            return this.shareContent;
        }

        public final long getShareOrder() {
            return this.shareOrder;
        }

        public PosterResponse(ImageModel image, long j, String shareContent, int i, int i2, String str, List<PosterImages> list) {
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(shareContent, "shareContent");
            this.image = image;
            this.shareOrder = j;
            this.shareContent = shareContent;
            this.posterOrder = i;
            this.posterNumber = i2;
            this.posterText = str;
            this.posters = list;
        }
    }

    public static final class ReturnPaidLiveTicketResponse {

        @SerializedName("fail_reason")
        public final String msg;

        @SerializedName("ret_type")
        public final int retType;

        @SerializedName("ticket_id")
        public final long ticketId;

        public final String getMsg() {
            return this.msg;
        }

        public final int getRetType() {
            return this.retType;
        }

        public final long getTicketId() {
            return this.ticketId;
        }

        public ReturnPaidLiveTicketResponse() {
            this(0, 0L, "");
        }

        public ReturnPaidLiveTicketResponse(int i, long j, String str) {
            this.retType = i;
            this.ticketId = j;
            this.msg = str;
        }
    }
}
