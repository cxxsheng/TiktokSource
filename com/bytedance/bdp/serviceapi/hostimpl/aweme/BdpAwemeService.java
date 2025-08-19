package com.bytedance.bdp.serviceapi.hostimpl.aweme;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.model.AwemeAccountInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface BdpAwemeService extends IBdpService {

    public interface AuthResultCallBack {
        void onUserAuthorized(String str);

        void onUserDenied(boolean z);
    }

    public interface AwemeCameraCallback {
        void onCancel();

        void onError(String str, int i);

        void onSuccess(String str, Boolean bool);
    }

    /* loaded from: classes47.dex */
    public interface FetchBulletContentCallBack {
        void onFailed();

        void onSuccess(int i, Map<String, ?> map);
    }

    public interface FollowStatusListener {
        void onFollow(int i);
    }

    /* loaded from: classes48.dex */
    public interface GetAwemeAccountInfoListener {
        void onResponse(AwemeAccountInfo awemeAccountInfo);
    }

    public interface GetAwemeOfficialAccountInfoListener {
        void onResponse(AwemeOfficialAccountInfo awemeOfficialAccountInfo);
    }

    /* loaded from: classes47.dex */
    public interface JoinFansGroupListener {
        void onError(int i, String str);

        void onSuccess();
    }

    /* loaded from: classes14.dex */
    public interface UserInfoCallback {
        void onResult(String str, String str2, String str3);
    }

    void callCJPayMethod(Activity activity, String str, JSONObject jSONObject, Function1<JSONObject, Unit> function1, Function2<String, String, Unit> function2);

    boolean canPreDownloadResourceByHost(String str);

    void checkFollowAwemeState(String str, String str2, FollowAwemeCallback followAwemeCallback);

    JSONArray fetchAwemeFriendsList(String str, int i);

    void fetchBulletContent(int i, int i2, Map<String, ?> map, FetchBulletContentCallBack fetchBulletContentCallBack);

    void followAwemeAccountWithOutJump(String str, String str2, int i, int i2, int i3, String str3, int i4, String str4, FollowStatusListener followStatusListener, String str5);

    void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback);

    boolean getAuthorizeInfo(String str, String str2, boolean z);

    void getAwemeAccountInfo(String str, String str2, GetAwemeAccountInfoListener getAwemeAccountInfoListener);

    void getAwemeOfficialAccountInfo(String str, String str2, GetAwemeOfficialAccountInfoListener getAwemeOfficialAccountInfoListener);

    boolean getChatGroupInfo(String str, GroupInfoCallback groupInfoCallback, BdpUserInfo bdpUserInfo);

    String getGameDetailSchema(String str);

    int getPreDownloadLevel();

    void getUserInfo(String str, UserInfoCallback userInfoCallback);

    boolean hasAwemeImpl();

    boolean hasPOILocationPermission(Context context);

    void installPlugin(String str, InstallPluginCallback installPluginCallback);

    boolean isAwemeTeenMode();

    boolean isPad();

    void isSideMenuInMainPage(Function1<Boolean, Unit> function1);

    boolean isSideMenuInMainPageSync();

    boolean isSupportAwemeAuthAbility();

    boolean joinChatGroup(Activity activity, String str, boolean z, JoinChatGroupCallback joinChatGroupCallback);

    boolean joinConversation(Map<String, String> map, JoinConversationCallback joinConversationCallback, Activity activity, BdpUserInfo bdpUserInfo);

    void joinFansGroup(Boolean bool, String str, String str2, String str3, boolean z, JSONObject jSONObject, JoinFansGroupCallback joinFansGroupCallback);

    void joinFansGroup(String str, String str2, String str3, JoinFansGroupListener joinFansGroupListener);

    void loadRecentContact(Function1<? super List<?>, Unit> function1, Function1<String, Unit> function12);

    void openAwemeCamera(Activity activity, String str, HashMap<String, String> map, AwemeCameraRequest awemeCameraRequest, AwemeCameraCallback awemeCameraCallback);

    void openAwemeUserProfile(Activity activity, String str, String str2, boolean z, boolean z2, OpenAwemeUserProfileCallback openAwemeUserProfileCallback);

    void openCardProfilePanel(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback);

    boolean openMiniAppIsoWebViewActivity(Activity activity, Uri uri);

    void rateAwemeOrder(Activity activity, String str, RateAwemeOrderCallback rateAwemeOrderCallback);

    void requestAuthCode(String str, List<String> list, String str2, RequestAuthCodeListener requestAuthCodeListener);

    void requestAuthScopeInfo(String str, AuthTickerRequestResult authTickerRequestResult, RequestAuthInfoListener requestAuthInfoListener);

    void requestAuthTicket(String str, List<String> list, RequestAuthTicketListener requestAuthTicketListener);

    void requestLynxPayment(Activity activity, String str, int i, String str2, String str3, String str4, RequestLynxPaymentCallback requestLynxPaymentCallback);

    boolean saveAuthorizeInfo(String str, String str2, boolean z);

    void sendAuthorLiveCastingPageChanged(String str, String str2);

    void setIsCanShowShareFlow(boolean z);

    void showAuth(FragmentActivity fragmentActivity, String str, AuthResultCallBack authResultCallBack);

    void showAwemeSideBarAnimGuide(String str, String str2, String str3, Function1<Boolean, Unit> function1);

    void showAwemeSideMenuCaption(String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1<Boolean, Unit> function1);

    void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback);

    /* loaded from: classes40.dex */
    public enum IMUserMock {
        NICK_NAME("name"),
        AVATAR_SMALL("avatar_url"),
        SEC_UID("sec_uid"),
        IS_FRIEND("is_friend"),
        IS_FREQUENCY_CONTROL("is_frequency_control");

        public String value;

        public String value() {
            return this.value;
        }

        IMUserMock(String str) {
            this.value = str;
        }
    }

    public static class AuthTickerRequestResult {
        public final ScopesData normalScopesData;
        public final String ticket;

        public boolean canSkipConfirm() {
            return this.normalScopesData.canSkipConfirm;
        }

        public AuthTickerRequestResult(ScopesData scopesData, String str) {
            this.normalScopesData = scopesData;
            this.ticket = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class AwemeCameraRequest implements Parcelable {
        public static final Parcelable.Creator<AwemeCameraRequest> CREATOR = new Parcelable.Creator<AwemeCameraRequest>() { // from class: com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.AwemeCameraRequest.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AwemeCameraRequest[] newArray(int i) {
                return new AwemeCameraRequest[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AwemeCameraRequest createFromParcel(Parcel parcel) {
                return new AwemeCameraRequest(parcel);
            }
        };
        public String cameraPosition;
        public boolean enableImage;
        public boolean enableVideo;
        public String finishButtonText;
        public int maxVideoDuration;
        public int minVideoDuration;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AwemeCameraRequest() {
            this.cameraPosition = "front";
            this.finishButtonText = "下一步";
            this.enableImage = true;
            this.enableVideo = true;
            this.maxVideoDuration = 300;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AwemeCameraRequest{cameraPosition='");
            sb.append(this.cameraPosition);
            sb.append('\'');
            sb.append(", finishButtonText='");
            sb.append(this.finishButtonText);
            sb.append('\'');
            sb.append(", enableImage=");
            sb.append(this.enableImage);
            sb.append(", enableVideo=");
            sb.append(this.enableVideo);
            sb.append(", maxVideoDuration=");
            sb.append(this.maxVideoDuration);
            sb.append(", minVideoDuration=");
            sb.append(this.minVideoDuration);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public AwemeCameraRequest(Parcel parcel) {
            boolean z;
            this.cameraPosition = "front";
            this.finishButtonText = "下一步";
            this.enableImage = true;
            this.enableVideo = true;
            this.maxVideoDuration = 300;
            this.cameraPosition = parcel.readString();
            this.finishButtonText = parcel.readString();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.enableImage = z;
            this.enableVideo = parcel.readByte() != 0;
            this.maxVideoDuration = parcel.readInt();
            this.minVideoDuration = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.cameraPosition);
            parcel.writeString(this.finishButtonText);
            parcel.writeByte(this.enableImage ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.enableVideo ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.maxVideoDuration);
            parcel.writeInt(this.minVideoDuration);
        }
    }

    public static class ScopesData {
        public final boolean canSkipConfirm;
        public final List<String> scopeNames;

        public ScopesData(List<String> list, boolean z) {
            this.scopeNames = list;
            this.canSkipConfirm = z;
        }
    }

    public static class AwemeOfficialAccountInfo {
        public final String mAvatar;
        public final boolean mHasFollowed;
        public final String mName;

        public AwemeOfficialAccountInfo(String str, String str2, boolean z) {
            this.mName = str;
            this.mAvatar = str2;
            this.mHasFollowed = z;
        }
    }
}
