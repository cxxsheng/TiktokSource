package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0HHR;
import X.C0T9N;
import X.C0T9Q;
import X.C0T9W;
import X.C0T9Z;
import X.C0TDB;
import X.C0TIK;
import X.C1382910lyw;
import X.C1DRD;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C238500pI;
import X.C739390Ssg;
import X.C747190TCo;
import X.InterfaceC2260331DSi;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.MidVideoSyncPermissionStruct;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoLandscapeStatus;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncFailReason;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoSyncPanel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class XiguaVideoSyncHelper {
    public static final XiguaVideoSyncHelper LIZ = new XiguaVideoSyncHelper();

    public static VideoSyncStruct LIZLLL(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return ((VideoPublishEditModel) baseShortVideoContext).videoSyncStruct;
        }
        if (baseShortVideoContext instanceof CreationData) {
            return ((CreationData) baseShortVideoContext).getMiddleVideoModel().getVideoSyncStruct();
        }
        return null;
    }

    public static boolean LJI(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if ((!C0TDB.LJIIIIZZ(shortVideoContext)) || (currentUser != null && currentUser.isSecret())) {
            return true;
        }
        return false;
    }

    public static Boolean LJFF(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return Boolean.valueOf(((VideoPublishEditModel) baseShortVideoContext).isImageEditMode());
        }
        if (baseShortVideoContext instanceof CreationData) {
            return Boolean.valueOf(CreationReviewerExtKt.LLLLLLZ((CreationData) baseShortVideoContext));
        }
        return null;
    }

    public static String LJII(BaseShortVideoContext shortVideoContext) {
        MidVideoSyncPermissionStruct videoSyncPermissionStruct;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        VideoSyncStruct videoSyncStructLIZLLL = LIZLLL(shortVideoContext);
        if (videoSyncStructLIZLLL != null && (videoSyncPermissionStruct = videoSyncStructLIZLLL.getVideoSyncPermissionStruct()) != null && Intrinsics.areEqual(videoSyncPermissionStruct.isVideoExclusive(), Boolean.FALSE)) {
            return "other";
        }
        if (VideoSyncModel.INSTANCE.isOpenExclusive()) {
            return "on";
        }
        return "off";
    }

    public static String LJIIIIZZ(VideoSyncStruct videoSyncStruct) {
        MidVideoSyncPermissionStruct videoSyncPermissionStruct;
        if (videoSyncStruct != null && (videoSyncPermissionStruct = videoSyncStruct.getVideoSyncPermissionStruct()) != null && Intrinsics.areEqual(videoSyncPermissionStruct.isVideoExclusive(), Boolean.FALSE)) {
            return "other";
        }
        if (VideoSyncModel.INSTANCE.isOpenExclusive()) {
            return "on";
        }
        return "off";
    }

    public static void LJIIIZ(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        VideoSyncModel.INSTANCE.videoSyncStatusLog("ShareModel_isSyncOpen", "7>>> isSyncOpen:false");
        model.getShareModel().setSyncOpen(false);
        model.getShareModel().setOriginalOpen(false);
        model.getShareModel().setExclusiveOpen(false);
    }

    public static boolean LJIIL(BaseShortVideoContext shortVideoContext) {
        C747190TCo publishAdvanceSettingManagerProxy;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (C238500pI.LIZ()) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null && (publishAdvanceSettingManagerProxy = privacyPermissionService.getPublishAdvanceSettingManagerProxy()) != null && publishAdvanceSettingManagerProxy.LIZIZ(shortVideoContext) && VideoSyncModel.INSTANCE.getHasData()) {
                return true;
            }
        }
        return false;
    }

    public static void LJIIJ(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("8>>> isSyncOpen:");
        sb.append(videoSyncModel.isOpenSync());
        videoSyncModel.videoSyncStatusLog("ShareModel_isSyncOpen", StringBuilderCache.release(sb));
        model.getShareModel().setSyncOpen(videoSyncModel.isOpenSync());
        model.getShareModel().setExclusiveOpen(videoSyncModel.isOpenExclusive());
        model.getShareModel().setOriginalOpen(videoSyncModel.isOpenOriginal());
    }

    public static boolean LJIILIIL(BaseShortVideoContext shortVideoContext) {
        boolean z;
        boolean z2;
        C747190TCo publishAdvanceSettingManagerProxy;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyPermissionService.publishPackSyncExperimentIsEnabled() = ");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        sb.append(privacyPermissionService.publishPackSyncExperimentIsEnabled());
        sb.append(",(PrivacyPermissionService.getPublishAdvanceSettingManagerProxy() != null = ");
        if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",PrivacyPermissionService.getPublishAdvanceSettingManagerProxy()?.isSyncOpen(model) == true = ");
        C747190TCo publishAdvanceSettingManagerProxy2 = privacyPermissionService.getPublishAdvanceSettingManagerProxy();
        if (publishAdvanceSettingManagerProxy2 != null && publishAdvanceSettingManagerProxy2.LIZIZ(shortVideoContext)) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(",hasData = ");
        sb.append(videoSyncModel.getHasData());
        videoSyncModel.videoSyncStatusLog("shouldShowVideoSyncItem", StringBuilderCache.release(sb));
        if (privacyPermissionService.publishPackSyncExperimentIsEnabled() && privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null && (publishAdvanceSettingManagerProxy = privacyPermissionService.getPublishAdvanceSettingManagerProxy()) != null && publishAdvanceSettingManagerProxy.LIZIZ(shortVideoContext) && videoSyncModel.getHasData()) {
            return true;
        }
        return false;
    }

    public static void LJIIJJI(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            if (!model.fromDraft()) {
                VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
                videoSyncModel.videoSyncStatusLog("OpenSync", "2>>>" + C2268221DjV.LIZ().getAccountService().getVideoSyncOpenSyncCache());
                videoSyncModel.setIsOpenSync(C2268221DjV.LIZ().getAccountService().getVideoSyncOpenSyncCache());
            } else {
                VideoSyncModel videoSyncModel2 = VideoSyncModel.INSTANCE;
                videoSyncModel2.videoSyncStatusLog("OpenSync", "1>>>" + model.getShareModel().isSyncOpen());
                videoSyncModel2.setIsOpenSync(model.getShareModel().isSyncOpen());
                videoSyncModel2.setOpenOriginal(model.getShareModel().isOriginalOpen());
                videoSyncModel2.setOpenExclusive(model.getShareModel().isExclusiveOpen());
                if (!videoSyncModel2.isOpenSync()) {
                    videoSyncModel2.setOpenOriginal(false);
                    videoSyncModel2.setOpenExclusive(false);
                }
                if (!videoSyncModel2.isOpenOriginal()) {
                    videoSyncModel2.setOpenExclusive(false);
                }
            }
            LJIIJ(model);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.xig3", "sevisystaca", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(BaseShortVideoContext shortVideoContext) {
        int value;
        VideoSyncStruct videoSyncStructLIZLLL;
        long videoLength;
        MultiEditVideoRecordData multiEditVideoRecordData;
        MultiEditVideoRecordData multiEditVideoRecordData2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Long lValueOf = null;
        if (LIZLLL(shortVideoContext) == null) {
            VideoSyncStruct videoSyncStruct = new VideoSyncStruct(null, null);
            if (shortVideoContext instanceof VideoPublishEditModel) {
                ((VideoPublishEditModel) shortVideoContext).videoSyncStruct = videoSyncStruct;
            }
            if (shortVideoContext instanceof CreationData) {
                ((CreationData) shortVideoContext).getMiddleVideoModel().setVideoSyncStruct(videoSyncStruct);
            }
        }
        if (shortVideoContext instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) shortVideoContext;
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData;
            if (multiEditVideoStatusRecordData != null && (multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData) != null && Long.valueOf(multiEditVideoRecordData.endTime) != null) {
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData2 = videoPublishEditModel.multiEditVideoRecordData;
                if (multiEditVideoStatusRecordData2 != null && (multiEditVideoRecordData2 = multiEditVideoStatusRecordData2.curMultiEditVideoRecordData) != null) {
                    lValueOf = Long.valueOf(multiEditVideoRecordData2.endTime);
                }
                Intrinsics.checkNotNull(lValueOf);
                videoLength = lValueOf.longValue();
            } else {
                videoLength = videoPublishEditModel.getVideoLength();
            }
            videoPublishEditModel.videoSyncStruct.setVideoLength(videoLength / 1000.0f);
            VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) shortVideoContext;
            if (videoPublishEditModel2.videoWidth() > videoPublishEditModel2.videoHeight()) {
                if (videoPublishEditModel2.notUseCanvasSize()) {
                    videoPublishEditModel2.videoSyncStruct.setLandScapeStatus(VideoLandscapeStatus.LANDSCAPE.getValue());
                } else {
                    videoPublishEditModel2.videoSyncStruct.setLandScapeStatus(VideoLandscapeStatus.FAKE_LANDSCAPE.getValue());
                }
            } else {
                videoPublishEditModel2.videoSyncStruct.setLandScapeStatus(VideoLandscapeStatus.PORTRAIT.getValue());
            }
        } else {
            if (shortVideoContext instanceof CreationData) {
                VideoSyncStruct videoSyncStruct2 = ((CreationData) shortVideoContext).getMiddleVideoModel().getVideoSyncStruct();
                if (videoSyncStruct2 != null) {
                    videoSyncStruct2.setVideoLength(InfiniPackDataReviewerExtKt.LIZJ(r2.getEditorData().getPackData().get(0)) / 1000.0f);
                }
            }
            if (shortVideoContext instanceof CreationData) {
                CreationData creationData = (CreationData) shortVideoContext;
                InfiniPackData infiniPackData = creationData.getEditorData().getPackData().get(0);
                VideoSyncStruct videoSyncStruct3 = creationData.getMiddleVideoModel().getVideoSyncStruct();
                if (videoSyncStruct3 != null) {
                    if (infiniPackData.getSyntheticData().getPreviewDrawWidth() > infiniPackData.getSyntheticData().getPreviewDrawHeight()) {
                        if (!infiniPackData.getSyntheticData().getUseCanvasSize()) {
                            value = VideoLandscapeStatus.LANDSCAPE.getValue();
                        } else {
                            value = VideoLandscapeStatus.FAKE_LANDSCAPE.getValue();
                        }
                    } else {
                        value = VideoLandscapeStatus.PORTRAIT.getValue();
                    }
                    videoSyncStruct3.setLandScapeStatus(value);
                }
            }
        }
        if (LJI(shortVideoContext) && (videoSyncStructLIZLLL = LIZLLL(shortVideoContext)) != null) {
            videoSyncStructLIZLLL.setVideoSyncFailReason(VideoSyncFailReason.PRIVATE_VIDEO.getValue());
        }
        C1382910lyw.LJI(new ALambdaS491S0200000_18(new Ref.ObjectRef(), (Ref.ObjectRef<UploadAuthKeyConfig>) shortVideoContext, (BaseShortVideoContext) 51), new ALambdaS902S0100000_18(shortVideoContext, 173), false);
    }

    public static String LIZJ(Context context, BaseShortVideoContext model) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        VideoSyncStruct videoSyncStructLIZLLL = LIZLLL(model);
        if (videoSyncStructLIZLLL == null) {
            return "";
        }
        boolean zIsPaidToWatchEnabled = ChargeContentModelExtKt.isPaidToWatchEnabled(model.getPublishModel().getChargeInfo());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        if ((!videoSyncModel.isOpenSync() || zIsPaidToWatchEnabled) && !model.isXGUpdatedUserPublishVideo()) {
            string = context.getResources().getString(R.string.__res_0x7f11b97a);
        } else {
            string = context.getResources().getString(R.string.__res_0x7f11b97b);
        }
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        MidVideoSyncPermissionStruct videoSyncPermissionStruct = videoSyncStructLIZLLL.getVideoSyncPermissionStruct();
        if (videoSyncPermissionStruct != null && Intrinsics.areEqual(videoSyncPermissionStruct.getRewardProjectAuthorBenefit(), Boolean.TRUE) && C2268221DjV.LIZ().getAccountService().getCurrentUser().LIZIZ() != 1) {
            if (videoSyncStructLIZLLL.getVideoLength() >= 60.0f && videoSyncModel.isOpenSync() && videoSyncModel.isOpenOriginal() && videoSyncStructLIZLLL.getLandScapeStatus() == VideoLandscapeStatus.LANDSCAPE.getValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" · ");
                sb2.append(context.getResources().getString(R.string.__res_0x7f11b97c));
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" · ");
            sb3.append(context.getResources().getString(R.string.__res_0x7f11b97d));
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    @JvmStatic
    public static final void LIZ(CommonItemView commonItemView, final String title, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(commonItemView, "commonItemView");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ImageView imageView = new ImageView(commonItemView.getContext());
        imageView.getId();
        imageView.setImageResource(R.drawable.__res_0x7f08049b);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        commonItemView.i.addView(imageView);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.height = (int) UIUtils.dip2Px(commonItemView.getContext(), 20.0f);
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(commonItemView.getContext(), 6.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, listener);
        C0HHR.LJ(imageView, new C0T9N() { // from class: X.0T9Y
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setContentDescription(title);
            }
        });
    }

    public static void LJIILJJIL(Context context, String title, String desc, VideoSyncStruct videoSyncStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2767, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title)).setText(title);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nhr)).setText(desc);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.0T9a
            @Override // X.InterfaceC2260331DSi
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.InterfaceC2260331DSi
            public final void LIZIZ(Context context2, FrameLayout parentView) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                parentView.addView(viewInflate);
            }
        });
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f114e01), new DialogInterface.OnClickListener() { // from class: X.05W3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                try {
                    dialogInterface.dismiss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.XiguaVideoSyncHelper$syncTipsDialog$1$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        CreativeStyleDialogFactory.LIZ(context, 1805, c1drd).show();
        if (videoSyncStruct != null) {
            VideoSyncMob.LJ(videoSyncStruct);
        }
    }

    public static void LIZIZ(final Context context, final BaseShortVideoContext shortVideoContext, final CommonItemView commonItemView, C0T9Q[] extendItems, Function0 function0, final Function0 function02) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(extendItems, "extendItems");
        C0T9Z c0t9z = new C0T9Z() { // from class: X.0T9X
            @Override // X.C0T9Z
            public final void onChange() {
                CommonItemView commonItemView2 = commonItemView;
                if (commonItemView2 != null) {
                    XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
                    Context context2 = context;
                    BaseShortVideoContext baseShortVideoContext = shortVideoContext;
                    xiguaVideoSyncHelper.getClass();
                    commonItemView2.LJIILJJIL(R.drawable.__res_0x7f08345e, XiguaVideoSyncHelper.LIZJ(context2, baseShortVideoContext));
                }
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        };
        if (!NetworkUtils.isNetworkAvailable(context)) {
            CreativeStyleToastFactory.LIZLLL(context, C739390Ssg.LIZJ(R.string.__res_0x7f115792), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return;
        }
        if (LJI(shortVideoContext) && !shortVideoContext.isXGUpdatedUserPublishVideo()) {
            CreativeStyleToastFactory.LJ(context, R.string.__res_0x7f115793, CreativeStyleToastFactory.ToastScene.PUBLISH);
            VideoSyncStruct videoSyncStructLIZLLL = LIZLLL(shortVideoContext);
            if (videoSyncStructLIZLLL != null) {
                videoSyncStructLIZLLL.setVideoSyncFailReason(VideoSyncFailReason.PRIVATE_VIDEO.getValue());
            }
        } else if (ChargeContentModelExtKt.isPaidToWatchEnabled(shortVideoContext.getPublishModel().getChargeInfo())) {
            CreativeStyleToastFactory.LJ(context, R.string.__res_0x7f11661b, CreativeStyleToastFactory.ToastScene.PUBLISH);
            VideoSyncStruct videoSyncStructLIZLLL2 = LIZLLL(shortVideoContext);
            if (videoSyncStructLIZLLL2 != null) {
                videoSyncStructLIZLLL2.setVideoSyncFailReason(VideoSyncFailReason.OTHER_REASONS.getValue());
            }
        } else {
            if (shortVideoContext.isXGUpdatedUserPublishVideo() && !C0T9W.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            VideoSyncPanel videoSyncPanel = new VideoSyncPanel(shortVideoContext, context, extendItems, function0, z);
            if (commonItemView != null) {
                videoSyncPanel.setHintListener(c0t9z);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(videoSyncPanel);
        }
        VideoSyncMob.LIZIZ(shortVideoContext);
    }
}
