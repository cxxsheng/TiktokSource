package com.ss.android.ugc.aweme.share;

import X.C1016840cSV;
import X.C1083510eC2;
import X.C1085510eFG;
import X.C1085570eFM;
import X.C1089300eLN;
import X.C1091580eP3;
import X.C1093380eRx;
import X.C1093390eRy;
import X.C1295100jhJ;
import X.C20653515l4;
import X.C20678315p4;
import X.C20722815wF;
import X.C21629519e6;
import X.C3064010p;
import X.C819120Vxz;
import X.C950930akC;
import X.InterfaceC1094210eTI;
import X.InterfaceC1181330gjo;
import X.InterfaceC1339520kqx;
import X.InterfaceC1340650ksm;
import X.InterfaceC1342010kuy;
import X.InterfaceC20710615uH;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSelfseeNoticeModel;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.component.MAShareComponent;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction4Friend;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.share.utils.UrlShorter;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class ShareExtServiceImpl implements ShareExtService {
    public static volatile ShareExtServiceImpl LIZ;

    public static ShareExtServiceImpl LJJIJIL() {
        if (LIZ == null) {
            synchronized (ShareExtServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareExtServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJJI(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJJIFFI() {
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final MAShareComponent LIZLLL() {
        return new MAShareComponent();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final SQLiteDatabase LJIIIIZZ() {
        return C819120Vxz.LIZ().b;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJIIJJI() {
        return C1083510eC2.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final C1295100jhJ LJIIL() {
        return new C1295100jhJ();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJIJ() {
        return ABManager.getInstance().getBooleanValue(true, "send_msg_after_share", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final String LJJIIZ() {
        return CommandServiceImpl.LIZJ().LJIIIIZZ();
    }

    public static ShareExtService LJJIJL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareExtService.class, false);
        if (serviceFromMap != null) {
            return (ShareExtService) serviceFromMap;
        }
        return LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJIILLIIL(DecorateQrChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        C20653515l4.LIZ = channel;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJIILL(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return CommandServiceImpl.LIZJ().LJIIIZ(uri);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJI(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("errorDesc", "url is illegal");
        eventJsonBuilder.addValuePair("url", url);
        TerminalMonitor.monitorStatusRate("save_video_success_rate", 4, eventJsonBuilder.build());
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJIILJJIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (AdDataBaseUtilsImpl.LIZ().LJIIIZ(aweme) && !CommonAdDataBaseUtils.LJJJJL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final C1085510eFG LJIJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!(!C21629519e6.LJJJJLL(aweme))) {
            return null;
        }
        return new C1085510eFG(null, aweme, null, false);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((aweme.isAd() || aweme.isProductCard()) && !aweme.isForwardAweme()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isForwardAweme() && aweme.isReversionForwardAweme()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJJIIJZLJL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!aweme.isAd() && !C21629519e6.LJJJJLL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final String LJ(Context context) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getApplicationContext() == null || (sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "share_command", 0)) == null) {
            return "";
        }
        return sharedPreferences.getString(MiPushCommandMessage.KEY_COMMAND, "");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final InterfaceC1340650ksm getReuseMvThemeHelper(Context context, int i) {
        return LJII(context, i, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final InterfaceC1339520kqx LIZJ(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIJIL(activity, bundle);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final InterfaceC1094210eTI keyToChannel(String key, Activity activity) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C1089300eLN.LIZ(key, activity);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJIIIZ(Context context, C1091580eP3 config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        new BottomSheetDeleteDialog(context, config).showDialog(config);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final C1085570eFM LJIL(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (str == null) {
            str = "";
        }
        return new C1085570eFM(0, aweme, null, str);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJJIJ(FragmentActivity activity, TokenShareDialogParams tokenShareDialogParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        CommandServiceImpl.LIZJ().inviteFriends(activity, tokenShareDialogParams);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final String LJJIJIIJI(String str, String str2) {
        if (str != null && str.length() == 0) {
            return "";
        }
        Intrinsics.checkNotNull(str);
        return UrlShorter.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean needDownloadAction(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1093380eRx c1093380eRx = new C1093380eRx(aweme, "长按面板");
        c1093380eRx.LIZJ = str;
        return c20722815wF.LIZ(new C1093390eRy(c1093380eRx));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final boolean LJIJJLI(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(context, "context");
        if ((!Intrinsics.areEqual(enterFrom, "general_search") || !(context instanceof InterfaceC1181330gjo)) && !Intrinsics.areEqual(enterFrom, "inside_flashback")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final String LJJIJIIJIL(ShareInfo shareInfo, String channel) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(channel, "channel");
        C20678315p4.LIZ(shareInfo, channel, shareInfo.getShareUrl(), -1);
        String strLIZ = UrlShorter.LIZ(shareInfo.getShareUrl(), null);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getShortenUrl(...)");
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void markLocalCommand(Context context, String command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(command, "command");
        if (C3064010p.LIZ()) {
            CommandServiceImpl.LIZJ().LJIL(command);
        } else {
            if (context.getApplicationContext() == null) {
                return;
            }
            KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "share_command", 0).edit().putString(MiPushCommandMessage.KEY_COMMAND, command).apply();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final InterfaceC1342010kuy LIZIZ(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final InterfaceC1340650ksm LJII(Context context, int i, RecordConfig recordConfig) {
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LJIIL(context, i, recordConfig);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final DislikeAction4Friend LJJ(Aweme aweme, String str, String str2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (str == null) {
            str = "";
        }
        return new DislikeAction4Friend(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LIZ(int i, String enterFrom, Function1 isChecked) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        CommandServiceImpl.LIZJ().LIZ(i, enterFrom, isChecked);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final DislikeAction LJIIJ(Aweme aweme, String str, String str2) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (str3 == null) {
            str3 = "";
        }
        return new DislikeAction(aweme, str3, str2, 0, 120);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJJIII(Context context, String content, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
        ClipData clipDataNewPlainText = ClipData.newPlainText(content, content);
        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
        UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, null, 6);
        if ((!StringsKt__StringsKt.isBlank(content)) && StringUtilsKt.isNonNullOrEmpty(str)) {
            DmtToast.makePositiveToast(context, str).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJJIIZI(Context context, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        C1016840cSV c1016840cSV = new C1016840cSV(context, aid);
        c1016840cSV.c = z;
        c1016840cSV.bindModel(new FeedSelfseeNoticeModel());
        c1016840cSV.sendRequest(aid);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01c5  */
    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareExtServiceImpl.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final void LJIILIIL(int i, String str, String str2, String isLong) {
        Intrinsics.checkNotNullParameter(isLong, "isLong");
        C950930akC.LIZ(i, str, "video_post_page", str2, isLong, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final DislikeAction LJIIZILJ(String str, int i, Aweme aweme, String str2) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        return new DislikeAction(aweme, str3, str4, i, 56);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareExtService
    public final DownloadAction LJIJJ(Activity activity, Aweme aweme, String str, String str2, InterfaceC20710615uH interfaceC20710615uH) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        return new DownloadAction(activity, aweme, str3, false, false, str4, 0, null, interfaceC20710615uH, false, 728);
    }
}
