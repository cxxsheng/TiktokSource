package com.ss.android.ugc.aweme.refactor.douyin.share.impl;

import X.C1008460cEz;
import X.C1069070dok;
import X.C1085920eFv;
import X.C1086920eHX;
import X.C1090390eN8;
import X.C1094630eTy;
import X.C1094720eU7;
import X.C112J;
import X.C1221010hlo;
import X.C1440650nU4;
import X.C14SA;
import X.C16EX;
import X.C1IMO;
import X.C20647215k3;
import X.C20678215p3;
import X.C20678615p7;
import X.C20679615pH;
import X.C20680015pL;
import X.C2201991Azy;
import X.C462470Hy6;
import X.C818910Vxe;
import X.CallableC20678715p8;
import X.InterfaceC1089280eLL;
import X.InterfaceC1094210eTI;
import X.InterfaceC20731415xd;
import X.InterfaceC410620Fwf;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialogType;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareFromSearchABTest;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.link.ShareLinkManager;
import com.ss.android.ugc.aweme.share.link.UrlShorter;
import com.ss.android.ugc.aweme.share.popview.PublishSuccessPopViewUtils;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.share.utils.ShareCommandDialogHelper;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils$getSaveListener$1;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.DateUtils;
import io.reactivex.Maybe;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareUtilImpl implements IShareUtilService {
    public static volatile ShareUtilImpl LIZ;

    public static ShareUtilImpl LJJJLL() {
        if (LIZ == null) {
            synchronized (ShareUtilImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareUtilImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJJJIZL() {
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJII() {
        C20678215p3.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIJIIJIL() {
        C20678215p3.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final C16EX LJIIIZ() {
        return PublishSuccessPopViewUtils.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String LJJI() {
        String TMP_DIR = InterfaceC20731415xd.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(TMP_DIR, "TMP_DIR");
        return TMP_DIR;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJJIL() {
        return C20678215p3.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJJJJJL() {
        return C20678215p3.LJ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIIJZLJL() {
        C2201991Azy.LIZIZ().LJIIIIZZ("last_share_type", null);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJJIIZ() {
        return ((Boolean) ShareFromSearchABTest.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJJJI() {
        return C14SA.LIZ().LIZ();
    }

    public static IShareUtilService LJJJLIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareUtilService.class, false);
        if (serviceFromMap != null) {
            return (IShareUtilService) serviceFromMap;
        }
        return LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJIIJ() {
        try {
            if (SettingsManager.getInstance().getIntValue("share_video_with_preview", 1) == 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.sha114", "gallpre4", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJIJI() {
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        String str = String.format("show_dou_share_anim_count_%s", AccountProxyService.userService().getCurUser().getUid());
        c1221010hloLIZIZ.LJI(str, c1221010hloLIZIZ.LIZ(str, 0) + 1);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIZ() {
        C2201991Azy.LIZIZ().LJII(String.format("show_dou_share_anim_time_%s", AccountProxyService.userService().getCurUser().getUid()), System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String LJJJIL() {
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        C1IMO c1imo = C818910Vxe.LIZ;
        String strLIZJ = c1221010hloLIZIZ.LIZJ("last_share_type", c1imo.LJIIIIZZ().getCache());
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null) {
            iIMServiceCreateIIMServicebyMonsterPlugin.isImReduction();
        }
        if (TextUtils.equals(strLIZJ, "chat_merge")) {
            return c1imo.LJIIIIZZ().getCache();
        }
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJI() {
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        User curUser = AccountProxyService.userService().getCurUser();
        String str = String.format("show_dou_share_anim_count_%s", curUser.getUid());
        int iLIZ = c1221010hloLIZIZ.LIZ(str, 0);
        long jLIZIZ = c1221010hloLIZIZ.LIZIZ(String.format("show_dou_share_anim_time_%s", curUser.getUid()), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iLIZ >= 3) {
            if (jCurrentTimeMillis - jLIZIZ >= 30 * 86400000) {
                c1221010hloLIZIZ.LJI(str, 0);
            } else {
                return false;
            }
        }
        if (!DateUtils.LJFF(jLIZIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final Aweme LJFF(C16EX c16ex) {
        return PublishSuccessPopViewUtils.LIZJ(c16ex);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJJJLL(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final ViewGroup LIZ(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C20647215k3.LIZ.LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final int LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return CommandServiceImpl.LIZJ().LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C20647215k3.LIZ.LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final SharePanelModel LJIIIIZZ(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return ShareFeedImpl.LJJI().LJIIZILJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJIILJJIL(SheetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return C1085920eFv.LIZIZ(action);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJJJLI(InterfaceC1094210eTI interfaceC1094210eTI) {
        ImChannel imChannel;
        if ((interfaceC1094210eTI instanceof ImChannel) && (imChannel = (ImChannel) interfaceC1094210eTI) != null) {
            imChannel.i = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final List<DecorateQrChannel> LJJJJZ(List<DecorateQrChannel> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        ShareQrCodeUtils.LIZ.getClass();
        return ShareQrCodeUtils.LIZJ(channels);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final AbsActivity LJJJJZI(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PublishSuccessPopViewUtils.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final ShareParams extractLiveFromSharePackage(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        if (!(sharePackage instanceof LiveSharePackage) || (liveSharePackage = (LiveSharePackage) sharePackage) == null) {
            return null;
        }
        return liveSharePackage.a;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String getShortUrl(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return UrlShorter.LIZ(origin, "", true);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void recordLastShareType(String shareType) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        if (!"chat_merge".equals(shareType)) {
            c1221010hloLIZIZ.LJIIIIZZ("last_share_type", shareType);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJIIZILJ(int i) {
        String str;
        C20678215p3.LIZ();
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        if (i == 0) {
            str = "share_guide_show_times";
        } else if (i == 1) {
            str = "key_share_guide_digg_show_times";
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (i == 1) {
                c1221010hloLIZIZ.LJII("key_share_guide_digg_last_digg_time", System.currentTimeMillis());
            }
            c1221010hloLIZIZ.LJI(str, c1221010hloLIZIZ.LIZ(str, 0) + 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final boolean LJJIJLIJ(int i) {
        int i2;
        String str;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 14;
        }
        C20678215p3.LIZ();
        C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
        if (i == 0) {
            str = "share_guide_show_times";
        } else if (i == 1) {
            str = "key_share_guide_digg_show_times";
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && c1221010hloLIZIZ.LIZ(str, 0) < i2) {
            if (i == 1 && Math.abs(System.currentTimeMillis() - c1221010hloLIZIZ.LIZIZ("key_share_guide_digg_last_digg_time", 0L)) < 60000) {
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        if (r1.equals("luna_page") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        if (r1.equals("music_card") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0042, code lost:
    
        if ((r4 instanceof com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0044, code lost:
    
        r4 = (com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r4 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004a, code lost:
    
        return r4.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return null;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.Aweme extractAwemeFromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage r4) {
        /*
            r3 = this;
            r2 = 0
            if (r4 == 0) goto L10
            java.lang.String r1 = r4.getItemType()
            if (r1 == 0) goto L10
            int r0 = r1.hashCode()
            switch(r0) {
                case -1106436609: goto L4b;
                case -780512022: goto L37;
                case -321425160: goto L24;
                case 1823144946: goto L1b;
                default: goto L10;
            }
        L10:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage r4 = (com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage) r4
            if (r4 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.a
        L1a:
            return r2
        L1b:
            java.lang.String r0 = "luna_page"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L40
            goto L10
        L24:
            java.lang.String r0 = "long_video"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage r4 = (com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage) r4
            if (r4 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.a
            return r2
        L37:
            java.lang.String r0 = "music_card"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L40
            goto L10
        L40:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage r4 = (com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage) r4
            if (r4 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.b
            return r2
        L4b:
            java.lang.String r0 = "comment_share"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.comment.CommentSharePackage
            if (r0 == 0) goto L1a
            if (r4 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = X.C1064410dhE.LIZIZ(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.extractAwemeFromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LIZJ(boolean z, ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C20647215k3.LIZ.LIZJ(z, config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String LJ(Schema result, String str) {
        Intrinsics.checkNotNullParameter(result, "result");
        return CommandServiceImpl.LIZJ().LJ(result, str);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJIL(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC1089280eLL interfaceC1089280eLL) {
        ImChannel imChannel;
        if ((interfaceC1094210eTI instanceof ImChannel) && (imChannel = (ImChannel) interfaceC1094210eTI) != null) {
            imChannel.e = interfaceC1089280eLL;
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final LiveSharePackage parseLive(ShareParams shareParams, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        return LiveSharePackage.Companion.LJII(shareParams, context);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final SharePanelModel LJIJJ(C1086920eHX config, boolean z) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (z) {
            return ShareFeedImpl.LJJI().LIZIZ(config);
        }
        return ShareFeedImpl.LJJI().LJFF(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJ(String destUri, TokenCert cert) {
        Intrinsics.checkNotNullParameter(destUri, "destUri");
        Intrinsics.checkNotNullParameter(cert, "cert");
        ShareQrCodeUtils.LIZ.getClass();
        ShareQrCodeUtils.LIZLLL(destUri, cert);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final CommonShareDialogPanel LJJIJL(Context context, C1069070dok panelModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        CommonShareDialogPanel commonShareDialogPanel = new CommonShareDialogPanel(context, null, R.style.__res_0x7f120718, false);
        commonShareDialogPanel.needNotSlideDismiss();
        CommonShareDialogPanel.init$default(commonShareDialogPanel, panelModel, 0, 2, null);
        return commonShareDialogPanel;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void saveImgFileName(Context context, String command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(command, "command");
        CommandServiceImpl.LIZJ().saveImgFileName(context, command);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String LJJIIZI(String sharePackageUrl, String channel) {
        String strReplaceAll;
        Intrinsics.checkNotNullParameter(sharePackageUrl, "sharePackageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (TextUtils.isEmpty(sharePackageUrl)) {
            return null;
        }
        if (!sharePackageUrl.contains("utm_source")) {
            C1440650nU4 c1440650nU4 = new C1440650nU4(sharePackageUrl);
            c1440650nU4.LIZLLL("utm_source", channel);
            c1440650nU4.LIZLLL("utm_campaign", "client_share");
            c1440650nU4.LIZLLL("utm_medium", "android");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            c1440650nU4.LIZLLL("share_app_name", "douyin");
            if (!C20679615pH.LIZ()) {
                c1440650nU4.LIZLLL("iid", AppLog.getInstallId());
            }
            strReplaceAll = c1440650nU4.LJ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("utm_source=");
            sb.append(channel);
            strReplaceAll = sharePackageUrl.replaceAll("utm_source=\\w*_?\\w?", StringBuilderCache.release(sb));
        }
        return ShareProxyService.extService().LJJIJIIJI(strReplaceAll, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021c  */
    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJL(com.ss.android.ugc.aweme.base.ui.RemoteImageView r10, com.ss.android.ugc.aweme.sharer.ui.SharePackage r11) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJJL(com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.ss.android.ugc.aweme.sharer.ui.SharePackage):boolean");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String LJIJ(String str, String channel, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return UrlShorter.LIZ(str, channel, z);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIJIL(C1094720eU7 config, Context context, C1094630eTy c1094630eTy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        ShareCommandManager.LIZLLL(config, context, c1094630eTy);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final LinearLayout LJII(Context context, ShareQrcodeConfig config, C1090390eN8 c1090390eN8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        ShareQrCodeUtils.LIZ.getClass();
        return ShareQrCodeUtils.LIZIZ(context, config, c1090390eN8);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final ShareQrCodeUtils$getSaveListener$1 LJIILIIL(Context context, DecorateQrChannel channel, ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        ShareQrCodeUtils.LIZ.getClass();
        return new ShareQrCodeUtils$getSaveListener$1(context, null, channel, config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIFFI(int i, String id, final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C20678615p7 c20678615p7 = new C20678615p7();
        c20678615p7.LIZ(new InterfaceC410620Fwf() { // from class: X.15p5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                String str;
                try {
                    if (((QRCodeInfo) c20678615p7.b).LJJLJ().getUrlList() == null || ((QRCodeInfo) c20678615p7.b).LJJLJ().getUrlList().isEmpty()) {
                        str = "";
                    } else {
                        str = ((QRCodeInfo) c20678615p7.b).LJJLJ().getUrlList().get(0);
                    }
                    callback.invoke(str);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.ShareHelper$1", "osu", "java/lang/NullPointerException", ProfileManager.VERSION);
                    callback.invoke("");
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                callback.invoke("");
            }
        });
        c20678615p7.LIZIZ(i, 0, id, "");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIII(Activity activity, User user, List<? extends Aweme> list) {
        ShareProxyService.shareService().shareProfile(null, activity, user, list, false, "", "", null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIIJ(ShareLinkConfig config, Context context, Function1<? super String, Unit> onSaveListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSaveListener, "onSaveListener");
        ShareLinkManager.LIZIZ(config, context, onSaveListener);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final String LJJIJ(Bitmap bitmap, String fileName, TokenCert cert) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(cert, "cert");
        ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        shareQrCodeUtils.getClass();
        return ShareQrCodeUtils.LJI(bitmap, fileName, compressFormat, cert);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final Dialog LJJJ(Activity activity, int i, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        return ShareFeedImpl.LJJI().LJIILL(activity, i, model);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void jumpToAppStore(Context context, String pkg, TokenCert cert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(cert, "cert");
        C462470Hy6.LJFF(context, pkg, cert);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void jumpToApp(Context context, String pkg, TokenCert cert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (ToolUtils.isInstalledApp(context, pkg)) {
            AppJumpEntry.checkStartActivityAuth(cert, null, new ALambdaS167S1100000_42(context, pkg, 19));
        } else {
            C462470Hy6.LJFF(context, pkg, cert);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final Maybe LJIIJJI(Context context, int i, String schema, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(id, "id");
        Maybe<Command> maybeLIZ = new C20680015pL(context).LIZ(schema, i, id, "");
        Intrinsics.checkNotNullExpressionValue(maybeLIZ, "getCommand(...)");
        return maybeLIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJIIL(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, Bitmap.CompressFormat compressFormat, Function3 callBack) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ShareQrCodeUtils.LIZ.getClass();
        ShareQrCodeUtils.LJ(shareQrcodeConfig, bitmap, null, true, compressFormat, callBack);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJIILL(FragmentActivity fragmentActivity, User user, List list, Bundle bundle) {
        ShareProxyService.shareService().shareProfile(null, fragmentActivity, user, list, false, "", "", "others_homepage", null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final UserSharePackage LJIILLIIL(Context context, User user, List list, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean z = UserSharePackage.b;
        return UserSharePackage.Companion.LIZJ(user, context, list, str, null, null);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJJJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, boolean z, Function3 callBack) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        shareQrCodeUtils.getClass();
        ShareQrCodeUtils.LJ(shareQrcodeConfig, bitmap, null, z, compressFormat, callBack);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJJJI(Activity activity, User user, List list, HashMap map) {
        ShareProxyService.shareService().shareProfile(null, activity, user, list, false, "", "", "others_homepage", map, null);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJIJJLI(int i, String id, String editionUid, final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(editionUid, "editionUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C20678615p7 c20678615p7 = new C20678615p7();
        c20678615p7.LIZ(new InterfaceC410620Fwf() { // from class: X.15p6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                String str;
                try {
                    if (((QRCodeInfo) c20678615p7.b).LJJLJ().getUrlList() == null || ((QRCodeInfo) c20678615p7.b).LJJLJ().getUrlList().isEmpty()) {
                        str = "";
                    } else {
                        str = ((QRCodeInfo) c20678615p7.b).LJJLJ().getUrlList().get(0);
                    }
                    callback.invoke(str);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.ShareHelper$2", "osu", "java/lang/NullPointerException", ProfileManager.VERSION);
                    callback.invoke("");
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                callback.invoke("");
            }
        });
        C1008460cEz.LIZIZ().LIZ(c20678615p7.a, new CallableC20678715p8(i, id, editionUid), 0);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJJJJ(Context context, Bitmap bitmap, String str, boolean z, Function3<? super Boolean, ? super String, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ShareQrCodeUtils.LIZ.getClass();
        ShareQrCodeUtils.LJ(null, bitmap, str, z, Bitmap.CompressFormat.JPEG, callBack);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final MultiImageSelectionDialog showMultiImageSelectionDialog(Activity activity, CharSequence title, CharSequence btnStr, String enterFrom, Aweme aweme, List list, Function1 onSaveListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(btnStr, "btnStr");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(onSaveListener, "onSaveListener");
        MultiImageSelectionDialog multiImageSelectionDialog = new MultiImageSelectionDialog(enterFrom, activity, MultiImageSelectionDialogType.COLLECT_TO_EMOJI);
        multiImageSelectionDialog.show(title, btnStr, aweme, list, onSaveListener, AFLambdaS365S0000000_12.get$arr$(274));
        return multiImageSelectionDialog;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareUtilService
    public final void LJJIJIIJI(Context context, String channel, String message, String desc, int i, int i2, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(desc, "desc");
        ShareCommandDialogHelper.LIZ.getClass();
        ShareCommandDialogHelper.LIZJ(context, channel, message, desc, i, i2, function0, function02);
    }
}
