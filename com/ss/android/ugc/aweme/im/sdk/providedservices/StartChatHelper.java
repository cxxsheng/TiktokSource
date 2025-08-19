package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C0LKR;
import X.C1754270vdu;
import X.C1845680y1L;
import X.C1846670y2w;
import X.C568800MCl;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StartChatHelper {
    public static final StartChatHelper INSTANCE = new StartChatHelper();
    public static boolean isEnterChatFromPush;

    public final boolean isEnterChatFromPush() {
        return isEnterChatFromPush;
    }

    public final void setEnterChatFromPush(boolean z) {
        isEnterChatFromPush = z;
    }

    private final String sharePackageToJSONObject(SharePackage sharePackage) {
        String strLIZ = null;
        if (sharePackage == null) {
            return null;
        }
        try {
            strLIZ = C1846670y2w.LIZ(sharePackage);
            return strLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.pro248.sta97", "shpactjsonob", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("JsonObject put failed", e);
            return strLIZ;
        }
    }

    private final ShareFromThirdPartModel getShareFromThirdPartModel(SharePackage sharePackage) {
        ShareFromThirdPartModel shareFromThirdPartModelLIZ = C1845680y1L.LIZ(sharePackage, true);
        if (shareFromThirdPartModelLIZ != null) {
            return shareFromThirdPartModelLIZ;
        }
        ShareFromThirdPartModel shareFromThirdPartModel = new ShareFromThirdPartModel();
        shareFromThirdPartModel.setAppName(sharePackage.getExtras().getString("app_name"));
        shareFromThirdPartModel.setThirdPackage(sharePackage.getExtras().getString(Constants.PACKAGE_NAME));
        shareFromThirdPartModel.setThirdClientKey(sharePackage.getExtras().getString("client_key"));
        Bundle extras = sharePackage.getExtras();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getOpenPlatform().LIZIZ();
        shareFromThirdPartModel.setThirdShareType(extras.getInt("third_share_type"));
        Bundle extras2 = sharePackage.getExtras();
        platformAbility.getOpenPlatform().LJIIIZ();
        shareFromThirdPartModel.setThirdLinkId(extras2.getString("third_link_id"));
        Bundle extras3 = sharePackage.getExtras();
        platformAbility.getOpenPlatform().LIZJ();
        shareFromThirdPartModel.setThirdInviteAppId(extras3.getInt("third_invite_app_id"));
        shareFromThirdPartModel.setThirdDialogExtra(INSTANCE.sharePackageToJSONObject(sharePackage));
        return shareFromThirdPartModel;
    }

    @JvmStatic
    public static final void startChatFromThirdApp(Context context, String str, String str2, SharePackage sharePackage) {
        if (sharePackage != null && context != null) {
            if (str2 == null && str == null) {
                return;
            }
            isEnterChatFromPush = true;
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = str;
            c0lkr.LIZJ = str2;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setNeedHalfScreen(false);
            businessExtra.setThirdPartModel(INSTANCE.getShareFromThirdPartModel(sharePackage));
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        }
    }

    @JvmStatic
    public static final boolean startChatFromOutside(Context context, String str, String str2, String str3, boolean z) {
        ChatRoomEnterType chatRoomEnterType;
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog.i("StartChatHelper", "startChatFromOutside");
        if (str != null && str.length() != 0) {
            if (!C568800MCl.LJ()) {
                IMLog.i("StartChatHelper", "startChatFromOutside not login");
                return z;
            }
            isEnterChatFromPush = true;
            if (StringUtilKt.isNotNullOrEmpty(str2)) {
                chatRoomEnterType = ChatRoomEnterType.TypeFriend;
            } else {
                chatRoomEnterType = ChatRoomEnterType.TypeGroup;
            }
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
            c0lkr.LIZJ = str2;
            c0lkr.LIZLLL = str;
            c0lkr.LJI = str3;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(15);
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), AFLambdaS365S0000000_12.get$arr$(436));
            return true;
        }
        return z;
    }
}
