package com.ss.android.ugc.aweme.services;

import X.C0LKR;
import X.C0VSS;
import X.C2385271IIw;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.friends.service.IRecommendDependentService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class BaseRecommendDependentImpl implements IRecommendDependentService {
    public abstract /* synthetic */ void addFriendFaceToFace(Context context, String str);

    public String getAppProtocol() {
        return "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public abstract /* synthetic */ void inviteFriends(Activity activity, TokenShareDialogParams tokenShareDialogParams);

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public abstract /* synthetic */ void inviteFriendsByChannel(Activity activity, TokenShareDialogParams tokenShareDialogParams);

    public abstract /* synthetic */ void inviteFriendsByChannel(String str, Activity activity, String str2);

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public abstract /* synthetic */ void inviteFriendsWithoutPanel(Activity activity, TokenShareDialogParams tokenShareDialogParams, Function1<? super Boolean, Unit> function1);

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public List<IMUser> getAllFollowIMUsers() {
        return IMProxy.get().getContactService().LJIILIIL("BaseRecommendDependentImpl-getAllFollowIMUsers");
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public List<IMUser> getRecentIMUsers() {
        return IMProxy.get().getContactService().LJJIIJZLJL("BaseRecommendDependentImpl-getRecentIMUsers");
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public IImContactService getRelationService() {
        IExternalContactService contactService = IMProxy.get().getContactService();
        Intrinsics.checkNotNullExpressionValue(contactService, "<get-contactService>(...)");
        return contactService;
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public IMUser convert(User user) {
        return IMProxy.get().getContactService().convert(user);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public String toPinyin(char c) {
        String strLIZJ = C2385271IIw.LIZJ(c);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toPinyin(...)");
        return strLIZJ;
    }

    public void launchQRCodePermissionActivity(Context context, boolean z) {
        QrCodeImpl.LJIIJJI().openQRCodeScanActivity(context, z);
    }

    public List<IMUser> searchFollowIMUser(List<? extends IMUser> data, String keyword) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return IMProxy.get().getContactService().LJJIFFI(data, keyword);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void openPrivacyReminder(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", false);
        intent.putExtra("use_webview_title", true);
        intent.setData(Uri.parse(str));
        AppBaseUtils.LIZJ(context, intent);
    }

    public void startChatActivity(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        IExternalConversationService conversationService = IMProxy.get().getConversationService();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = user.getUid();
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void launchQRCodePermissionActivity(Context context, boolean z, String pageEnterFrom) {
        Intrinsics.checkNotNullParameter(pageEnterFrom, "pageEnterFrom");
        QrCodeImpl.LJIIJJI().LIZ(context, pageEnterFrom, z);
    }

    public void launchProfileActivity(Context context, User user, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("follow_from_type_pre", i);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public List<IMUser> searchFollowIMUser(List<? extends IMUser> data, String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return IMProxy.get().getContactService().searchFollowIMUser(data, keyword, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void watchFromSearch(Context context, User user, String previousPage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        ISearchService.Companion.LIZ(ISearchService.LIZ).u(context, user, previousPage, bundle);
    }

    public void launchProfileActivity(Context context, User user, String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String uid = user.getUid();
        String secUid = user.getSecUid();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("uid", uid);
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        if (!TextUtils.isEmpty(str)) {
            smartRouteBuildRoute.withParam("enter_from_request_id", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            smartRouteBuildRoute.withParam("extra_previous_page_position", str2);
        }
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void launchProfileActivity(Context context, User user, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("uid", user.getUid());
        c0vss.LIZ.putString("sec_user_id", user.getSecUid());
        if (str == null) {
            str = "find_friends";
        }
        c0vss.LIZ.putString("enter_from", str);
        c0vss.LIZ.putString("enter_from_request_id", str2);
        c0vss.LIZ.putInt("from_recommend_card", 1);
        c0vss.LIZ.putInt("follow_from_type_pre", i);
        c0vss.LIZ.putInt("need_track_compare_recommend_reason", 1);
        c0vss.LIZ.putString("previous_recommend_reason", user.getRecommendReason());
        c0vss.LIZ.putString("recommend_from_type", "list");
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void sendEnterPersonalDetailForAddFriend(int i, String keyword, int i2, String str, String uid, String enterMethod, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ISearchService.Companion.LIZ(ISearchService.LIZ).sendEnterPersonalDetailForAddFriend(i, keyword, i2, str, uid, enterMethod, str2, bool);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IRecommendDependentService
    public void launchProfileActivity(Context context, User user, String enterFrom, String str, String str2, int i, Boolean bool, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String uid = user.getUid();
        String secUid = user.getSecUid();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("uid", uid);
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", i);
        if (!TextUtils.isEmpty(str)) {
            smartRouteBuildRoute.withParam("enter_from_request_id", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            smartRouteBuildRoute.withParam("extra_previous_page_position", str2);
        }
        if (bool != null) {
            smartRouteBuildRoute.withParam("is_from_phone_number", bool.booleanValue() ? 1 : 0);
        }
        if (!TextUtils.isEmpty(str3)) {
            smartRouteBuildRoute.withParam("previous_recommend_reason", str3);
        }
        smartRouteBuildRoute.open();
    }
}
