package com.ss.android.ugc.aweme.share;

import X.AbstractC1082920eB5;
import X.C1080930e7s;
import X.C1080960e7v;
import X.C1081000e7z;
import X.C1081320e8V;
import X.C1082940eB7;
import X.C1085030eEU;
import X.C1085050eEW;
import X.C1085120eEd;
import X.C1085140eEf;
import X.C1085510eFG;
import X.C1085570eFM;
import X.C1085750eFe;
import X.C1085800eFj;
import X.C1085900eFt;
import X.C1085910eFu;
import X.C1085970eG0;
import X.C1085980eG1;
import X.C1085990eG2;
import X.C1086170eGK;
import X.C1086700eHB;
import X.C1087780eIv;
import X.C1087880eJ5;
import X.C1088560eKB;
import X.C1088740eKT;
import X.C1090350eN4;
import X.C1091570eP2;
import X.C1091610eP6;
import X.C1091940ePd;
import X.C1094140eTB;
import X.C1094640eTz;
import X.C1122470fCs;
import X.C1975607hn;
import X.C19UG;
import X.C1AZ4;
import X.C20841116aE;
import X.InterfaceC1082590eAY;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.report.IReportService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.fans.FansToolsEntry;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.ReuseMusicAction;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.ReuseMvThemeAction;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.improve.action.IDeleteAction;
import com.ss.android.ugc.aweme.share.improve.action.IDouShareAction;
import com.ss.android.ugc.aweme.share.improve.action.LocalPromotionAction;
import com.ss.android.ugc.aweme.share.improve.action.ShareToThirdAppAction;
import com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction;
import com.ss.android.ugc.aweme.share.improve.action.delete.DeleteActionDefaultImpl;
import com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class ShareActionImpl implements ShareActionService {
    public static volatile ShareActionImpl LIZ;

    public static ShareActionImpl LJJJJZI() {
        if (LIZ == null) {
            synchronized (ShareActionImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareActionImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0eFe] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085750eFe LJJIJL() {
        return new SheetAction() { // from class: X.0eFe
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return "landscape_auto_rotate_switch";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f118001;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }
        };
    }

    public static ShareActionService LJJJLIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareActionService.class, false);
        if (serviceFromMap != null) {
            return (ShareActionService) serviceFromMap;
        }
        return LJJJJZI();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1122470fCs LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C1122470fCs(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1094640eTz LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C1094640eTz(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1086170eGK LJIJ(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        return new C1086170eGK(music);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eG2] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085990eG2 LJIJJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new SheetAction(aweme) { // from class: X.0eG2
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f1180b9;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.fansTools.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                C1301950jsM.LIZ.LJIIJJI();
                return R.drawable.__res_0x7f085015;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                C1301950jsM.LIZ.LJI(FansToolsEntry.PROFILE_SHARE_BUTTON, null, null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1090350eN4 LJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C1090350eN4(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1087780eIv LJJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C1087780eIv(aweme);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eEW] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085050eEW LJJIIZI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new SheetAction(aweme) { // from class: X.0eEW
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f11804b;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.contactFriends.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (TiktokSkinHelper.isNightMode()) {
                    RelationService.INSTANCE.sharePanelEntryService().LJIILIIL();
                    return R.drawable.__res_0x7f0852a1;
                }
                RelationService.INSTANCE.sharePanelEntryService().LIZJ();
                return R.drawable.__res_0x7f0852a0;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                RelationService.INSTANCE.sharePanelEntryService().LIZ(sharePackage.getExtras().getString("enter_from"));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eHB] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1086700eHB LJJIJ(NewFaceStickerBean sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return new SheetAction(sticker) { // from class: X.0eHB
            public final NewFaceStickerBean a;
            public final String b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f117619;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.stickerReport.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (C1083510eC2.LIZ) {
                    return R.drawable.__res_0x7f0859e7;
                }
                if (TiktokSkinHelper.isNightMode()) {
                    return R.drawable.__res_0x7f083371;
                }
                return R.drawable.__res_0x7f083370;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(sticker, "stickerData");
                this.a = sticker;
                this.b = "https://aweme.snssdk.com/falcon/fe_report/report_v2/report/index.html";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append("?pipeline_id=143&locale=zh&object_id=");
                sb.append(this.a.id);
                sb.append("&owner_id=");
                sb.append(this.a.ownerId);
                sb.append("&isFirst=1");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme://webview?locale=zh&isFirst=1&pipeline_id=143&sqr_session=F3A3F7A8-F1CA-46C6-9908-2B00040FA10B&hide_nav_bar=1&object_id=");
                sb2.append(this.a.id);
                sb2.append("&owner_id=");
                sb2.append(this.a.ownerId);
                sb2.append("&url=");
                sb2.append(strRelease);
                SmartRouter.buildRoute(context, StringBuilderCache.release(sb2)).open();
                IReportService iReportServiceReportService = ComplianceServiceProvider.reportService();
                NewFaceStickerBean newFaceStickerBean = this.a;
                iReportServiceReportService.LJIIJJI("", "sticker", newFaceStickerBean.id, newFaceStickerBean.ownerId, sharePackage.getExtras().getString("from_group_id"));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C19UG LJJIJIIJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C19UG(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final SheetAction LJJIJLIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return LocalTest.get().getAdShareDataAction(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final VideoFeedbackAction LJJJJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new VideoFeedbackAction(aweme);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eEU] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085030eEU LJJJJIZL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new SheetAction(aweme) { // from class: X.0eEU
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.addWeChatFriends.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return ShareFeedImpl.LJJI().LJIIJJI("share_add_wechat_friends");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (TiktokSkinHelper.isNightMode()) {
                    RelationService.INSTANCE.sharePanelEntryService().LJFF();
                    return R.drawable.__res_0x7f0852a3;
                }
                RelationService.INSTANCE.sharePanelEntryService().LIZLLL();
                return R.drawable.__res_0x7f0852a2;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                RelationService.INSTANCE.sharePanelEntryService().LJIIJJI(sharePackage.getExtras().getString("enter_from"), null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C20841116aE LJJJJLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C20841116aE(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final SheetAction LJIILJJIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ShareDependService.LIZ.getClass();
        return C1081320e8V.LIZ().LJJJJJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final SheetAction LJJIFFI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ShareDependService.LIZ.getClass();
        return C1081320e8V.LIZ().LJIIJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final SheetAction LJJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ShareDependService.LIZ.getClass();
        return C1081320e8V.LIZ().LJJIJ(aweme);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eFj] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085800eFj LJII(FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new SheetAction(activity, aweme) { // from class: X.0eFj
            public static final String c = ChannelKey.visualizeAweme.getValue();
            public final Activity a;
            public final Aweme b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f11b7bb;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return c;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (C1083510eC2.LIZ) {
                    return LocalTest.get().getVisualizeAwemeIconResId();
                }
                return R.drawable.__res_0x7f0859a3;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.a = activity;
                this.b = aweme;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                LocalTestApi localTestApi = LocalTest.get();
                Activity activity2 = this.a;
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                localTestApi.showAwemeVisualizationDialog(((FragmentActivity) activity2).getSupportFragmentManager(), this.b);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eFu] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085910eFu LJIIIIZZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new SheetAction(aweme, eventType) { // from class: X.0eFu
            public final Aweme a;
            public final String b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.__res_0x7f0859dd;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f1156b8;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f0859de;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.adsPlan.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                this.a = aweme;
                this.b = eventType;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                if (!C1085920eFv.LIZ(this, context, this.a, this.b)) {
                    return;
                }
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("promote_layer_show");
                String str = this.b;
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent.LJ("enter_from", str, c8398039t);
                mobClickHelperV3$TrickEvent.LJ(MiPushMessage.KEY_CONTENT, "promote_plan", c8398039t);
                mobClickHelperV3$TrickEvent.LJ("group_id", this.a.getAid(), c8398039t);
                mobClickHelperV3$TrickEvent.post();
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setTitle(R.string.__res_0x7f1156b0);
                builder.setMessage(this.a.getAdSchedule());
                builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                builder.create().showDmtDialog();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1088740eKT LJIIJ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1088740eKT(enterFrom, aweme);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eG1] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085980eG1 LJIIL(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new SheetAction(aweme, enterFrom) { // from class: X.0eG1
            public static final String c = ChannelKey.ad_auth.getValue();
            public final Aweme a;
            public final String b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f1187bb;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return c;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return C21629519e6.LJJJJLL(this.a);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return iconId();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (C1083510eC2.LIZ) {
                    return R.drawable.__res_0x7f0859b7;
                }
                return R.drawable.__res_0x7f0859d0;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
                eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
                eventMapBuilderNewBuilder.appendParam("author_id", this.a.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("enter_method", "slide");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_adauthorization_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.TalentAuthVideoAction", "com.ss.android.ugc.aweme.share.improve.action.TalentAuthVideoAction", "onFirstVisibleToUser", "(Landroid/content/Context;)V", "0");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.a = aweme;
                this.b = enterFrom;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                String auth;
                String str = "";
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                try {
                    auth = C01Z8.LIZIZ.LIZ.getAwemeFeConf().getVideoAuth().getAuth();
                    Intrinsics.checkNotNull(auth);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.act1.tal4", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    auth = "";
                }
                if (TextUtils.isEmpty(auth)) {
                    auth = "aweme://lynxview/?hide_nav_bar=1&channel=fe_ad_lynx_auth&bundle=auth_detail/template.js&dynamic=1&auth_target_id=targetId&auth_target_type=1&fallback_url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Ffe_ad_lynx%2Fpages%2Fauth%2Fauth_detail%2Findex.html%3Fhide_nav_bar%3D1%26auth_target_id%3DtargetId%26auth_target_type%3D1";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
                eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
                eventMapBuilderNewBuilder.appendParam("author_id", this.a.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("enter_method", "click");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_adauthorization_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.TalentAuthVideoAction", "com.ss.android.ugc.aweme.share.improve.action.TalentAuthVideoAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
                String aid = this.a.getAid();
                if (aid != null) {
                    str = aid;
                }
                AdLandPageServiceImpl.LIZ().openLynxSchema(context, StringsKt__StringsJVMKt.replace(auth, "targetId", str, false));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1087880eJ5 LJIILL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new C1087880eJ5(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085120eEd LJIJJLI(Aweme aweme, String tag) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new C1085120eEd(aweme, tag);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085140eEf LJJIII(Aweme aweme, String tag) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new C1085140eEf(aweme, tag);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final ReuseMusicAction LJJJJJ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new ReuseMusicAction(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final ShareToThirdAppAction LJJJJJL(int i, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new ShareToThirdAppAction(i, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1088560eKB LJJJJL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new C1088560eKB(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085970eG0 LJJJJLI(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1085970eG0(aweme, enterFrom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final BaseCopyAction LJI(int i, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (i == 1) {
            return new LinkSharePlatformAction(i, sharePackage, null, 0 == true ? 1 : 0, 12);
        }
        return new BaseCopyAction(i, "", true);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final boolean LJIIIZ(int i, Aweme aweme) {
        if (i != 1 || (aweme.getAwemeControl().canShare() && !ComplianceServiceProvider.teenModeService().isTeenModeON())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1091570eP2 LJJIL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new C1091570eP2(aweme, eventType, null, 12);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final ReuseMvThemeAction LJJJIL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new ReuseMvThemeAction(aweme, eventType, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final SheetAction LJJJJI(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ShareDependService.LIZ.getClass();
        return C1081320e8V.LIZ().LJJJLIIL(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final SheetAction LJIIJJI(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ShareDependService.LIZ.getClass();
        if (C1081320e8V.LIZ().LJJJLZIJ(aweme)) {
            return C1081320e8V.LIZ().LJJJJJ(aweme, eventType);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1094140eTB LJJIZ(AbstractC1082920eB5 commonModel, String enterFrom) {
        C1082940eB7 c1082940eB7;
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!(commonModel instanceof C1082940eB7) || (c1082940eB7 = (C1082940eB7) commonModel) == null) {
            return null;
        }
        return LJIL(((C1082940eB7) commonModel).LJIIIIZZ, c1082940eB7.LJIIIIZZ(), commonModel.LIZIZ(), enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1080930e7s LJJIIZ(Activity activity, Aweme aweme, String str) {
        return new C1080930e7s(activity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final boolean LIZLLL(int i, Aweme aweme, boolean z) {
        if (i != 1 || z) {
            return true;
        }
        AwemeControl awemeControl = aweme.getAwemeControl();
        if (awemeControl != null && awemeControl.canShare()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1080960e7v LJJ(FragmentActivity activity, Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1080960e7v(activity, aweme, enterFrom);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1AZ4] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1AZ4 LJJIIJZLJL(FragmentActivity activity, Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new SheetAction(activity, aweme, enterFrom) { // from class: X.1AZ4
            public final Activity a;
            public final Aweme b;
            public final String c;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.__res_0x7f08336b;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f1181db;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f08336b;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.redPacket.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                String str;
                String authorUid;
                String aid;
                String string;
                String aid2;
                UrlModel cover;
                List<String> urlList;
                String str2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                boolean zLIZ = C1085920eFv.LIZ(this, context, this.b, this.c);
                String str3 = "";
                if (zLIZ && (aid2 = this.b.getAid()) != null && aid2.length() != 0) {
                    IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
                    if (iRedPacketServiceLIZJ != null) {
                        Activity activity2 = this.a;
                        Aweme aweme2 = this.b;
                        String str4 = aweme2.favourRpNo;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String aid3 = aweme2.getAid();
                        Intrinsics.checkNotNull(aid3);
                        String str5 = this.c;
                        String authorUid2 = this.b.getAuthorUid();
                        if (authorUid2 == null) {
                            authorUid2 = "";
                        }
                        Video video = this.b.getVideo();
                        if (video != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                            str3 = str2;
                        }
                        iRedPacketServiceLIZJ.LJIIJJI(activity2, str4, aid3, str5, authorUid2, str3);
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zs.august Adx: ");
                sb.append(zLIZ);
                sb.append(", aweme.aid: ");
                sb.append(this.b.getAid());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                Aweme aweme3 = this.b;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("merchant_id", "1200006765");
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                eventMapBuilderNewBuilder.appendParam("aid", String.valueOf(appContextManager.getAppId()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Android");
                sb2.append(Build.VERSION.RELEASE);
                eventMapBuilderNewBuilder.appendParam("os_name", StringBuilderCache.release(sb2));
                eventMapBuilderNewBuilder.appendParam("app_platform", "native");
                eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
                eventMapBuilderNewBuilder.appendParam("tea_source", "selfvideo_page");
                eventMapBuilderNewBuilder.appendParam("redpacket_product_type", "视频红包");
                eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
                if (aweme3 == null || (str = aweme3.favourRpNo) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("envelope_order_no", str);
                if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                    authorUid = "";
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("item_id", aid);
                Bundle extras = sharePackage.getExtras();
                if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                    str3 = string;
                }
                eventMapBuilderNewBuilder.appendParam("video_source", str3);
                eventMapBuilderNewBuilder.appendParam("error_msg", "isAdxAd or aweme.aid.isNullOrEmpty");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_open_send_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.RedPacketAction", "com.ss.android.ugc.aweme.share.improve.action.RedPacketAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.a = activity;
                this.b = aweme;
                this.c = enterFrom;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0e7z] */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1081000e7z LJJIJIL(Aweme aweme, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return new SheetAction(aweme, enterFrom, enterMethod) { // from class: X.0e7z
            public final Aweme a;
            public final String b;
            public final String c;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.__res_0x7f081bf1;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f111a18;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f081bf1;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.collectToEmoji.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
                    return false;
                }
                return iIMServiceCreateIIMServicebyMonsterPlugin.getEmojiService().LJIIJ(this.a);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
                    return;
                }
                if (!iIMServiceCreateIIMServicebyMonsterPlugin.getEmojiService().LJIIJ(this.a)) {
                    DmtToast.makeNegativeToast(context, R.string.__res_0x7f118030, 0).show();
                } else {
                    iIMServiceCreateIIMServicebyMonsterPlugin.getEmojiService().LJIIIIZZ(context, this.a, this.b, this.c);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                this.a = aweme;
                this.b = enterFrom;
                this.c = enterMethod;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1091610eP6 LJJJI(Aweme aweme, FragmentActivity activity, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new C1091610eP6(aweme, activity, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final boolean LJJIJIIJIL(int i, InterfaceC1082590eAY sceneType, Aweme aweme) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        if (i == 1) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.longVideo, SceneType.forward, SceneType.others});
            if ((!listListOf.contains(sceneType) && !listListOf.contains(SceneType.all)) || C1975607hn.LIZJ(aweme) || PrivacyPermissionService.LIZIZ.LIZ(aweme) || aweme.isImage() || aweme.isLiveReplay()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJZ(int r8, X.InterfaceC1082590eAY r9, com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r7 = this;
            java.lang.String r0 = "sceneType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r1 = 1
            if (r8 != r1) goto L7d
            r0 = 6
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType[] r6 = new com.ss.android.ugc.aweme.sharePlatformApi.SceneType[r0]
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r0 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.landscape
            r5 = 0
            r6[r5] = r0
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r4 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.isprivate
            r6[r1] = r4
            r2 = 2
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r0 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.knowledge
            r6[r2] = r0
            r2 = 3
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r0 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.forward
            r6[r2] = r0
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r3 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.xiGua
            r0 = 4
            r6[r0] = r3
            r2 = 5
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r0 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.others
            r6[r2] = r0
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r6)
            boolean r0 = r2.contains(r9)
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.sharePlatformApi.SceneType r0 = com.ss.android.ugc.aweme.sharePlatformApi.SceneType.all
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L3b
            return r5
        L3b:
            if (r9 != r4) goto L61
            com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct r0 = r10.getCommerceVideoAuthInfo()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct r0 = r10.getCommerceVideoAuthInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isShowShareLink()
            if (r0 != 0) goto L5e
        L50:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJII(r10)
            if (r0 == 0) goto L5f
            boolean r0 = X.C21629519e6.LJJJJLL(r10)
            if (r0 == 0) goto L5f
        L5e:
            return r1
        L5f:
            r1 = 0
            return r1
        L61:
            boolean r0 = r10.isImage()
            if (r0 != 0) goto L7c
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LIZ(r10)
            if (r0 != 0) goto L7c
            boolean r0 = r10.isLiveReplay()
            if (r0 != 0) goto L7c
            if (r9 != r3) goto L7d
            boolean r0 = X.C1085760eFf.LIZ()
            return r0
        L7c:
            return r5
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareActionImpl.LJJJJZ(int, X.0eAY, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085510eFG LJIIZILJ(InterfaceC2238708j8 interfaceC2238708j8, Aweme aweme, SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new C1085510eFG(interfaceC2238708j8, aweme, sharePackage, z);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1091940ePd LJ(Aweme aweme, Activity activity, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1091940ePd(aweme, activity, z, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1085570eFM LJIJI(int i, Aweme aweme, SharePackage sharePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1085570eFM(i, aweme, sharePackage, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final IDouShareAction LJFF(Activity activity, Aweme aweme, SharePackage sharePackage, String enterFrom) {
        IDouShareAction iDouShareActionLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = DouShareActionDefaultImpl.h;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDouShareAction.class, false);
        if (serviceFromMap != null) {
            iDouShareActionLIZ = (IDouShareAction) serviceFromMap;
        } else {
            iDouShareActionLIZ = DouShareActionDefaultImpl.LIZ();
        }
        iDouShareActionLIZ.QX(activity, aweme, sharePackage, enterFrom);
        return iDouShareActionLIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final C1094140eTB LJIL(int i, Aweme aweme, SharePackage sharePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 23) {
                        return null;
                    }
                } else {
                    if (!(sharePackage instanceof MusicSharePackage)) {
                        return null;
                    }
                    return new QrCodeSharePlatformAction(i, sharePackage, null, null, 12);
                }
            }
            if (!(sharePackage instanceof ChallengeSharePackage)) {
                return null;
            }
            return new QrCodeSharePlatformAction(i, sharePackage, null, null, 12);
        }
        if (!aweme.getAwemeControl().canShare() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            z = false;
        }
        return new C1085900eFt(aweme, enterFrom, z);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final LocalPromotionAction LJIILLIIL(Activity activity, Aweme aweme, String enterFrom, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new LocalPromotionAction(activity, aweme, enterFrom, i, i2, z);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final IDeleteAction LIZJ(Aweme aweme, InterfaceC2238708j8 listener, String eventType, int i, String forwardPageType, Bundle bundle, boolean z) {
        IDeleteAction iDeleteActionLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(forwardPageType, "forwardPageType");
        String str = DeleteActionDefaultImpl.h;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDeleteAction.class, false);
        if (serviceFromMap != null) {
            iDeleteActionLIZ = (IDeleteAction) serviceFromMap;
        } else {
            iDeleteActionLIZ = DeleteActionDefaultImpl.LIZ();
        }
        iDeleteActionLIZ.LJFF(aweme, listener, eventType, i, forwardPageType, bundle, z);
        return iDeleteActionLIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final DislikeAction LJIILIIL(int i, int i2, Aweme aweme, SharePackage sharePackage, String eventType, String enterMethod, String videoSource) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        return new DislikeAction(i2, aweme, sharePackage, eventType, enterMethod, videoSource);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareActionService
    public final DownloadAction LJJJ(Activity activity, Aweme aweme, String enterFrom, boolean z, boolean z2, String downloadMethod, int i, InterfaceC1082590eAY sceneType, boolean z3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return new DownloadAction(activity, aweme, enterFrom, z, z2, downloadMethod, i, sceneType, null, z3, 256);
    }
}
