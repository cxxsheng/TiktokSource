package com.bytedance.bdp.serviceapi.hostimpl.aweme;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpAwemeServiceDefaultImpl implements BdpAwemeService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void callCJPayMethod(Activity activity, String method, JSONObject params, Function1<? super JSONObject, Unit> onSuccess, Function2<? super String, ? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean canPreDownloadResourceByHost(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void checkFollowAwemeState(String str, String str2, FollowAwemeCallback followAwemeCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void fetchBulletContent(int i, int i2, Map<String, ?> map, BdpAwemeService.FetchBulletContentCallBack fetchBulletContentCallBack) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void followAwemeAccountWithOutJump(String id, String secUserId, int i, int i2, int i3, String str, int i4, String str2, BdpAwemeService.FollowStatusListener followStatusListener, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void followDesignateAwemeUser(Activity activity, String secUserId, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean getAuthorizeInfo(String str, String str2, boolean z) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void getAwemeAccountInfo(String str, String str2, BdpAwemeService.GetAwemeAccountInfoListener getAwemeAccountInfoListener) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void getAwemeOfficialAccountInfo(String str, String str2, BdpAwemeService.GetAwemeOfficialAccountInfoListener getAwemeOfficialAccountInfoListener) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean getChatGroupInfo(String str, GroupInfoCallback groupInfoCallback, BdpUserInfo bdpUserInfo) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public String getGameDetailSchema(String str) {
        return "";
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public int getPreDownloadLevel() {
        return 0;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void getUserInfo(String secUid, BdpAwemeService.UserInfoCallback userInfoCallback) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean hasAwemeImpl() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean hasPOILocationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void installPlugin(String str, InstallPluginCallback installPluginCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean isAwemeTeenMode() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean isPad() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void isSideMenuInMainPage(Function1<? super Boolean, Unit> function1) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean isSideMenuInMainPageSync() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean isSupportAwemeAuthAbility() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean joinChatGroup(Activity activity, String appId, boolean z, JoinChatGroupCallback joinChatGroupCallback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean joinConversation(Map<String, String> map, JoinConversationCallback joinConversationCallback, Activity activity, BdpUserInfo bdpUserInfo) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void joinFansGroup(Boolean bool, String str, String str2, String str3, boolean z, JSONObject jSONObject, JoinFansGroupCallback joinFansGroupCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void joinFansGroup(String str, String str2, String str3, BdpAwemeService.JoinFansGroupListener joinFansGroupListener) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void openAwemeCamera(Activity activity, String str, HashMap<String, String> map, BdpAwemeService.AwemeCameraRequest awemeCameraRequest, BdpAwemeService.AwemeCameraCallback awemeCameraCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void openAwemeUserProfile(Activity activity, String str, String str2, boolean z, boolean z2, OpenAwemeUserProfileCallback openAwemeUserProfileCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void openCardProfilePanel(Activity activity, String secUid, String str, OnProfileCardOpenCallback onProfileCardOpenCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean openMiniAppIsoWebViewActivity(Activity source, Uri schema) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void rateAwemeOrder(Activity activity, String str, RateAwemeOrderCallback rateAwemeOrderCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void requestAuthCode(String appId, List<String> scopeKeyList, String ticket, RequestAuthCodeListener requestAuthCodeListener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(scopeKeyList, "scopeKeyList");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(requestAuthCodeListener, "requestAuthCodeListener");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void requestAuthScopeInfo(String appId, BdpAwemeService.AuthTickerRequestResult authTickerRequestResult, RequestAuthInfoListener requestAuthInfoListener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(authTickerRequestResult, "authTickerRequestResult");
        Intrinsics.checkNotNullParameter(requestAuthInfoListener, "requestAuthInfoListener");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void requestAuthTicket(String appId, List<String> scopeKeyList, RequestAuthTicketListener requestAuthTicketListener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(scopeKeyList, "scopeKeyList");
        Intrinsics.checkNotNullParameter(requestAuthTicketListener, "requestAuthTicketListener");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void requestLynxPayment(Activity activity, String str, int i, String str2, String str3, String str4, RequestLynxPaymentCallback requestLynxPaymentCallback) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean saveAuthorizeInfo(String str, String str2, boolean z) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void sendAuthorLiveCastingPageChanged(String str, String str2) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void setIsCanShowShareFlow(boolean z) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void showAuth(FragmentActivity fragmentActivity, String str, BdpAwemeService.AuthResultCallBack authResultCallBack) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void showAwemeSideBarAnimGuide(String str, String str2, String str3, Function1<? super Boolean, Unit> function1) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void showAwemeSideMenuCaption(String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1<? super Boolean, Unit> function1) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void showInvitePanel(Activity activity, HashMap<String, String> appInfoMap, HashMap<String, String> map, OnInvitePanelCallback onInvitePanelCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appInfoMap, "appInfoMap");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public JSONArray fetchAwemeFriendsList(String str, int i) {
        return new JSONArray();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void loadRecentContact(Function1<? super List<?>, Unit> function1, Function1<? super String, Unit> function12) {
        if (function12 != null) {
            function12.invoke("not support");
        }
    }
}
