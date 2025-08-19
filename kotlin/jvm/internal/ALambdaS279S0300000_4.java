package kotlin.jvm.internal;

import X.AnonymousClass0944;
import X.AnonymousClass0997;
import X.C08TB;
import X.C094Z;
import X.C09HI;
import X.C1316760kGF;
import X.C1689230tx0;
import X.C1912220zkf;
import X.C2160908Rw;
import X.C2198808ch;
import X.C2227308hI;
import X.C2284508qW;
import X.C2299208st;
import X.C2313908vG;
import X.C2314008vH;
import X.C2314108vI;
import X.C2314208vJ;
import X.C2325508x8;
import X.C565340Lzd;
import X.C850490XHw;
import X.InterfaceC21561519Jq;
import Y.AObserverS238S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.ManageTimePageLauncher;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidFormatPicturesPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.LongVideoDetailInfoDialog;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.PadAdaptLongVideoDetailInfoDialog;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.LongVideoEpisodeDialogPanel;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.PadAdaptLongVideoEpisodeDialogPanel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.popup.PopupInfoManager;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.repurchase.model.ContentPayCouponApplyResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleResponse;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoPreviewConfig;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS279S0300000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(C565340Lzd c565340Lzd, Aweme aweme, Aweme aweme2, int i) {
        super(0);
        this.$t = i;
        this.l2 = c565340Lzd;
        this.l1 = aweme;
        this.l0 = aweme2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(Fragment fragment, Function0 function0, Function0 function02, int i) {
        super(0);
        this.$t = i;
        this.l2 = fragment;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(RecyclerView recyclerView, Aweme aweme, LongVideoEpisodeDialogPanel longVideoEpisodeDialogPanel, int i) {
        super(0);
        this.$t = i;
        this.l1 = recyclerView;
        this.l0 = aweme;
        this.l2 = longVideoEpisodeDialogPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(DesktopFloatIconComponent desktopFloatIconComponent, DuxRadiusImageView duxRadiusImageView, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = desktopFloatIconComponent;
        this.l1 = duxRadiusImageView;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS279S0300000_4(BaseDitoModel baseDitoModel, BaseDitoModel<?> baseDitoModel2, DitoViewModel ditoViewModel, BaseDitoView<?> baseDitoView) {
        super(0);
        this.$t = baseDitoView;
        this.l1 = baseDitoModel;
        this.l2 = baseDitoModel2;
        this.l0 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(HotSearchCommentContentViewHolder hotSearchCommentContentViewHolder, Comment comment, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = hotSearchCommentContentViewHolder;
        this.l1 = comment;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment, WechatCALink wechatCALink, C08TB c08tb, int i) {
        super(0);
        this.$t = i;
        this.l2 = wechatWorkMasterListDialogFragment;
        this.l0 = wechatCALink;
        this.l1 = c08tb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(ContentPayCouponApplyResponse contentPayCouponApplyResponse, RePurchaseVM rePurchaseVM, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = contentPayCouponApplyResponse;
        this.l2 = rePurchaseVM;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS279S0300000_4(Function2 function2, Function2<? super AwemeDraft, ? super String, Unit> function22, Throwable th, Context context) {
        super(0);
        this.$t = context;
        this.l2 = function2;
        this.l1 = function22;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(CoroutineScope coroutineScope, ImageView imageView, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l2 = coroutineScope;
        this.l1 = imageView;
        this.l0 = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        final RecyclerView recyclerView = (RecyclerView) aLambdaS279S0300000_4.l1;
        final Aweme aweme = (Aweme) aLambdaS279S0300000_4.l0;
        final LongVideoEpisodeDialogPanel longVideoEpisodeDialogPanel = (LongVideoEpisodeDialogPanel) aLambdaS279S0300000_4.l2;
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0925
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                EpisodeInfoStructNew episodeInfoStructNew;
                RecyclerView recyclerView2 = recyclerView;
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                    str = episodeInfoStructNew.episodeId;
                } else {
                    str = null;
                }
                C2314008vH.LJIIIZ(recyclerView2, str, longVideoEpisodeDialogPanel.infoParams.b);
            }
        }, 100L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        final RecyclerView recyclerView = (RecyclerView) aLambdaS279S0300000_4.l1;
        final Aweme aweme = (Aweme) aLambdaS279S0300000_4.l0;
        final LongVideoEpisodeDialogPanel longVideoEpisodeDialogPanel = (LongVideoEpisodeDialogPanel) aLambdaS279S0300000_4.l2;
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0926
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                EpisodeInfoStructNew episodeInfoStructNew;
                RecyclerView recyclerView2 = recyclerView;
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                    str = episodeInfoStructNew.episodeId;
                } else {
                    str = null;
                }
                C2314008vH.LJIIIZ(recyclerView2, str, longVideoEpisodeDialogPanel.infoParams.b);
            }
        }, 100L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        ((C565340Lzd) aLambdaS279S0300000_4.l2).a.setSelected(Intrinsics.areEqual((Aweme) aLambdaS279S0300000_4.l1, (Aweme) aLambdaS279S0300000_4.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        ((Function2) aLambdaS279S0300000_4.l2).invoke(null, ((Throwable) aLambdaS279S0300000_4.l1).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Object objLIZ;
        InteractStickerStruct interactStickerStruct = ((FlashMobGatherTitleResponse) aLambdaS279S0300000_4.l0).getInteractStickerStruct();
        if (interactStickerStruct != null) {
            objLIZ = C2325508x8.LIZ(C2325508x8.LIZJ(interactStickerStruct), InteractStickerStruct.class);
        } else {
            objLIZ = null;
        }
        ((Function1) aLambdaS279S0300000_4.l1).invoke(objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        ((HotSearchCommentContentViewHolder) aLambdaS279S0300000_4.l2).i2((Aweme) aLambdaS279S0300000_4.l0, (Comment) aLambdaS279S0300000_4.l1);
        ((HotSearchCommentContentViewHolder) aLambdaS279S0300000_4.l2).m2("tap_comment", null);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C1689230tx0.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 943), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 944), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDynamicDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 945), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 946), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 947), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDynamicDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 948), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterPageVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 949), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 950), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        ((View) aLambdaS279S0300000_4.l0).setVisibility(4);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) aLambdaS279S0300000_4.l2)).topMargin = UnitUtils.dp2px(24.0d);
        ((ConstraintLayout.LayoutParams) aLambdaS279S0300000_4.l2).topToBottom = ((View) aLambdaS279S0300000_4.l0).getId();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aLambdaS279S0300000_4.l2;
        layoutParams.topToTop = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aLambdaS279S0300000_4.l1, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 951), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDynamicDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 952), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 953), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 954), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 955), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDynamicDataVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 956), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterPageVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 957), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C1689230tx0.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 958), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 959), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 960), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 961), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 962), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Fragment fragment = (Fragment) aLambdaS279S0300000_4.l2;
        Function0 function0 = (Function0) aLambdaS279S0300000_4.l1;
        return (ViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterPageVM.class), new ALambdaS845S0100000_14(function0, (Function0<Unit>) 963), (Function0) aLambdaS279S0300000_4.l0).getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        ImageView imageView = (ImageView) aLambdaS279S0300000_4.l1;
        Bitmap bitmap = (Bitmap) aLambdaS279S0300000_4.l0;
        if (imageView != null) {
            try {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Intrinsics.checkNotNull(bitmap);
                imageView.setImageBitmap(bitmap);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil$readFileToBitmapIntoImageView$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Boolean.valueOf(CoverUtil.LJI.add(bitmap)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        RecyclerView recyclerView = (RecyclerView) aLambdaS279S0300000_4.l1;
        LVideoBriefStruct lVideoBriefStruct = ((Aweme) aLambdaS279S0300000_4.l0).lvideoBrief;
        if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        C2314008vH.LJIIIIZZ(recyclerView, str, ((LongVideoEpisodeDialogPanel) aLambdaS279S0300000_4.l2).infoParams.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        RecyclerView recyclerView = (RecyclerView) aLambdaS279S0300000_4.l1;
        LVideoBriefStruct lVideoBriefStruct = ((Aweme) aLambdaS279S0300000_4.l0).lvideoBrief;
        if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        C2314008vH.LJIIIIZZ(recyclerView, str, ((LongVideoEpisodeDialogPanel) aLambdaS279S0300000_4.l2).infoParams.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        WechatCALink wechatCALink;
        C2198808ch c2198808ch = ((WechatWorkMasterListDialogFragment) aLambdaS279S0300000_4.l2).adapter;
        if (c2198808ch != null && (wechatCALink = (WechatCALink) aLambdaS279S0300000_4.l0) != null) {
            c2198808ch.c.add(wechatCALink);
        }
        C08TB c08tb = (C08TB) aLambdaS279S0300000_4.l1;
        if (c08tb != null) {
            c08tb.e = true;
            c08tb.h2();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Object objValueOf;
        String desc;
        User author;
        UrlModel avatarThumb;
        Aweme currentAweme = ((DesktopFloatIconComponent) aLambdaS279S0300000_4.l2).getCurrentAweme();
        if (currentAweme != null && (author = currentAweme.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null) {
            ((Ref.BooleanRef) aLambdaS279S0300000_4.l0).element = true;
            objValueOf = C2227308hI.LIZ(avatarThumb);
        } else {
            objValueOf = Integer.valueOf(R.drawable.__res_0x7f082c23);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objValueOf);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLoad.intoImageView((DuxRadiusImageView) aLambdaS279S0300000_4.l1);
        lightenImageRequestBuilderLoad.display();
        Aweme currentAweme2 = ((DesktopFloatIconComponent) aLambdaS279S0300000_4.l2).getCurrentAweme();
        String desc2 = null;
        if (currentAweme2 != null && (desc = currentAweme2.getDesc()) != null && desc.length() != 0) {
            Aweme currentAweme3 = ((DesktopFloatIconComponent) aLambdaS279S0300000_4.l2).getCurrentAweme();
            if (currentAweme3 != null) {
                desc2 = currentAweme3.getDesc();
            }
            Intrinsics.checkNotNull(desc2);
            return desc2;
        }
        return "继续浏览抖音";
    }

    public static final Object invoke$1(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(((BaseDitoModel) aLambdaS279S0300000_4.l1).LIZIZ.LIZIZ);
        String strLIZLLL = C1912220zkf.LIZLLL((DitoViewModel) aLambdaS279S0300000_4.l2);
        if (C1912220zkf.LJIIIZ(strLIZLLL)) {
            Intrinsics.checkNotNull(strLIZLLL);
            listMutableListOf.add(strLIZLLL);
        }
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS279S0300000_4.l2;
        ditoViewModel.a.uV(listMutableListOf, ditoViewModel, (BaseDitoView) aLambdaS279S0300000_4.l0);
        if (!(listMutableListOf instanceof Collection) || !listMutableListOf.isEmpty()) {
            for (String str : listMutableListOf) {
                if (str == null || str.length() == 0) {
                    return null;
                }
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(listMutableListOf, "_", null, null, 0, null, null, 62, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        LVideoBriefStruct lVideoBriefStruct = (LVideoBriefStruct) aLambdaS279S0300000_4.l0;
        C2314208vJ c2314208vJ = new C2314208vJ();
        Aweme aweme = ((VideoItemParams) aLambdaS279S0300000_4.l1).getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c2314208vJ.LIZ(aweme);
        String eventType = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c2314208vJ.LIZIZ(eventType);
        String eventType2 = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        c2314208vJ.LIZ.LIZJ = eventType2;
        c2314208vJ.LIZ.LJFF = Integer.valueOf((int) (UIUtils.getScreenHeight(QPresenterKt.getContext((LongVideoFeedVerticalDetailPresenter) aLambdaS279S0300000_4.l2)) * 0.73d));
        C2314108vI c2314108vI = c2314208vJ.LIZ;
        c2314108vI.LIZLLL = true;
        return new LongVideoDetailInfoDialog(lVideoBriefStruct, c2314108vI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        LVideoBriefStruct lVideoBriefStruct = (LVideoBriefStruct) aLambdaS279S0300000_4.l0;
        C2314208vJ c2314208vJ = new C2314208vJ();
        Aweme aweme = ((VideoItemParams) aLambdaS279S0300000_4.l1).getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c2314208vJ.LIZ(aweme);
        String eventType = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c2314208vJ.LIZIZ(eventType);
        String eventType2 = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        c2314208vJ.LIZ.LIZJ = eventType2;
        c2314208vJ.LIZ.LJFF = Integer.valueOf((int) (UIUtils.getScreenHeight(QPresenterKt.getContext((LongVideoFeedVerticalDetailPresenter) aLambdaS279S0300000_4.l2)) * 0.73d));
        C2314108vI c2314108vI = c2314208vJ.LIZ;
        c2314108vI.LIZLLL = true;
        return new PadAdaptLongVideoDetailInfoDialog(lVideoBriefStruct, c2314108vI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        if (((C1316760kGF) aLambdaS279S0300000_4.l0).LJII.LIZ.length() == 0) {
            Context context = ((DuxTextView) aLambdaS279S0300000_4.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ == null) {
                activityLIZ = ActivityStack.getTopActivity();
            }
            Intrinsics.checkNotNull(activityLIZ);
            ManageTimePageLauncher.Companion.LIZ(activityLIZ, ((C1316760kGF) aLambdaS279S0300000_4.l0).LJII.LIZIZ);
        } else {
            SmartRouter.buildRoute(((DuxTextView) aLambdaS279S0300000_4.l1).getContext(), ((C1316760kGF) aLambdaS279S0300000_4.l0).LJII.LIZ).open();
        }
        C2160908Rw c2160908Rw = ((BaseUserMaskLayout) aLambdaS279S0300000_4.l2).r;
        if (c2160908Rw != null) {
            c2160908Rw.LJ((C1316760kGF) aLambdaS279S0300000_4.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        float f = 12;
        int width = (((Size) aLambdaS279S0300000_4.l0).getWidth() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 68;
        ((Ref.IntRef) aLambdaS279S0300000_4.l2).element = width / MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((Ref.IntRef) aLambdaS279S0300000_4.l1).element = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ((width % MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / ((Ref.IntRef) aLambdaS279S0300000_4.l2).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS279S0300000_4.l2;
        int i = 5;
        int width = (C850490XHw.LJIIL((Context) aLambdaS279S0300000_4.l0).getWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 5);
        float fLIZ = C2313908vG.LIZ();
        if (fLIZ >= 1.3f) {
            i = 4;
        } else if (fLIZ < 1.15f) {
            i = 6;
        }
        intRef.element = width / i;
        ((Ref.IntRef) aLambdaS279S0300000_4.l1).element = (int) (((Ref.IntRef) aLambdaS279S0300000_4.l2).element / 1.1041666f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        String str;
        SeriesStructV2 seriesStructV2;
        String str2;
        SeriesStructV2 seriesStructV22;
        ContentPayCouponApplyResponse contentPayCouponApplyResponse = (ContentPayCouponApplyResponse) aLambdaS279S0300000_4.l1;
        if (contentPayCouponApplyResponse.a != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Popup_ fetchPopupCouponData success but return because response.applystatus:");
            sb.append(((ContentPayCouponApplyResponse) aLambdaS279S0300000_4.l1).a);
            ALog.i("RePurchaseVM", StringBuilderCache.release(sb));
            C094Z.LJFF(((RePurchaseVM) aLambdaS279S0300000_4.l2).e, ((ContentPayCouponApplyResponse) aLambdaS279S0300000_4.l1).e);
        } else {
            Aweme aweme = (Aweme) aLambdaS279S0300000_4.l0;
            String str3 = "";
            if (aweme == null || (seriesStructV22 = aweme.seriesInfo) == null || (str = seriesStructV22.seriesId) == null) {
                str = "";
            }
            PopupInfoManager.LIZIZ.put(str, contentPayCouponApplyResponse);
            List<AnonymousClass0997> list = ((ContentPayCouponApplyResponse) aLambdaS279S0300000_4.l1).c;
            if (list != null) {
                Aweme aweme2 = (Aweme) aLambdaS279S0300000_4.l0;
                if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null && (str2 = seriesStructV2.seriesId) != null) {
                    str3 = str2;
                }
                PopupInfoManager.LIZ.put(str3, list);
            }
            C094Z.LJFF(((RePurchaseVM) aLambdaS279S0300000_4.l2).e, ((ContentPayCouponApplyResponse) aLambdaS279S0300000_4.l1).e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        AnonymousClass0944 anonymousClass0944 = (AnonymousClass0944) aLambdaS279S0300000_4.l0;
        C2314208vJ c2314208vJ = new C2314208vJ();
        Aweme aweme = ((VideoItemParams) aLambdaS279S0300000_4.l1).getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c2314208vJ.LIZ(aweme);
        String eventType = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c2314208vJ.LIZIZ(eventType);
        String eventType2 = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        c2314208vJ.LIZ.LIZJ = eventType2;
        c2314208vJ.LIZ.LJFF = Integer.valueOf((int) (UIUtils.getScreenHeight(QPresenterKt.getContext((LongVideoFeedSelectEpisodePresenter) aLambdaS279S0300000_4.l2)) * 0.73d));
        C2314108vI c2314108vI = c2314208vJ.LIZ;
        c2314108vI.LJIIIZ = 0;
        c2314108vI.LIZLLL = true;
        return new LongVideoEpisodeDialogPanel(anonymousClass0944, c2314108vI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        AnonymousClass0944 anonymousClass0944 = (AnonymousClass0944) aLambdaS279S0300000_4.l0;
        C2314208vJ c2314208vJ = new C2314208vJ();
        Aweme aweme = ((VideoItemParams) aLambdaS279S0300000_4.l1).getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c2314208vJ.LIZ(aweme);
        String eventType = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c2314208vJ.LIZIZ(eventType);
        String eventType2 = ((VideoItemParams) aLambdaS279S0300000_4.l1).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        c2314208vJ.LIZ.LIZJ = eventType2;
        c2314208vJ.LIZ.LJFF = Integer.valueOf((int) (UIUtils.getScreenHeight(QPresenterKt.getContext((LongVideoFeedSelectEpisodePresenter) aLambdaS279S0300000_4.l2)) * 0.73d));
        C2314108vI c2314108vI = c2314208vJ.LIZ;
        c2314108vI.LIZLLL = true;
        return new PadAdaptLongVideoEpisodeDialogPanel(anonymousClass0944, c2314108vI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.09Dx, X.19Jq, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS279S0300000_4 aLambdaS279S0300000_4) {
        LifecycleOwner lifecycleOwner;
        int width;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoPreviewConfig lVideoPreviewConfig;
        UrlModel urlModel;
        LVideoPreviewConfig lVideoPreviewConfig2;
        UrlModel urlModel2;
        View view;
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<VideoScalingParams> mutableLiveData;
        QLiveData<C2299208st> qLiveData;
        VideoItemParams videoItemParams;
        if (!ViewLeakFixV3.LIZ() || (videoItemParams = (VideoItemParams) aLambdaS279S0300000_4.l0) == null || (lifecycleOwner = videoItemParams.feedItemFragment) == null) {
            lifecycleOwner = ((PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2).getQContext().lifecycleOwner();
        }
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) ((PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2).x.getValue();
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.w5) != null) {
            qLiveData.observe(lifecycleOwner, new AObserverS238S0100000_4((PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2, 26));
        }
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (!iPadCommonServiceDelegate.isPad() && (feedItemFragmentVM = (FeedItemFragmentVM) ((PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2).x.getValue()) != null && (mutableLiveData = feedItemFragmentVM.d5) != null) {
            mutableLiveData.observe(lifecycleOwner, new C2284508qW(new ALambdaS888S0100000_4((PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2, 205)));
        }
        PaidFormatPicturesPresenter paidFormatPicturesPresenter = (PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2;
        Video video = paidFormatPicturesPresenter.g.getAweme().getVideo();
        int height = 0;
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        Video video2 = paidFormatPicturesPresenter.g.getAweme().getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        }
        int iMin = Math.min(ScreenUtils.getScreenWidth(paidFormatPicturesPresenter.getQContext().context()), ScreenUtils.getScreenHeight(paidFormatPicturesPresenter.getQContext().context()));
        if (iMin > 0 && width > 0 && height > 0 && width / height < 1.7777778f && (view = (View) paidFormatPicturesPresenter.w.getValue()) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (height * iMin) / width;
            layoutParams2.dimensionRatio = "";
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
        LVideoBriefStruct lVideoBriefStruct2 = paidFormatPicturesPresenter.g.getAweme().lvideoBrief;
        if (lVideoBriefStruct2 != null && (lVideoPreviewConfig2 = lVideoBriefStruct2.config) != null && (urlModel2 = lVideoPreviewConfig2.upCover) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel2));
            lightenImageRequestBuilderLoad.into(paidFormatPicturesPresenter.LJJJJ());
            lightenImageRequestBuilderLoad.display();
        } else {
            SmartImageView smartImageViewLJJJJ = paidFormatPicturesPresenter.LJJJJ();
            if (smartImageViewLJJJJ != null) {
                smartImageViewLJJJJ.setController(null);
            }
        }
        VideoItemParams videoItemParams2 = paidFormatPicturesPresenter.g;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (lVideoPreviewConfig = lVideoBriefStruct.config) != null && (urlModel = lVideoPreviewConfig.downCover) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad2.into(paidFormatPicturesPresenter.LJJJIL());
            lightenImageRequestBuilderLoad2.display();
        } else {
            SmartImageView smartImageViewLJJJIL = paidFormatPicturesPresenter.LJJJIL();
            if (smartImageViewLJJJIL != null) {
                smartImageViewLJJJIL.setController(null);
            }
        }
        ((PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2).LJJJJI();
        final PaidFormatPicturesPresenter paidFormatPicturesPresenter2 = (PaidFormatPicturesPresenter) aLambdaS279S0300000_4.l2;
        final View view2 = (View) aLambdaS279S0300000_4.l1;
        ?? r1 = new InterfaceC21561519Jq() { // from class: X.09Dx
            @Override // X.InterfaceC21561519Jq
            public final void LIZ(Activity activity, int i, int i2) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                View view3 = view2;
                if (view3 != null) {
                    final PaidFormatPicturesPresenter paidFormatPicturesPresenter3 = paidFormatPicturesPresenter2;
                    TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.09Dy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            paidFormatPicturesPresenter3.LJJJJI();
                        }
                    });
                }
            }
        };
        paidFormatPicturesPresenter2.y = r1;
        Intrinsics.checkNotNull(r1);
        iPadCommonServiceDelegate.LJIJJ(r1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(VideoItemParams videoItemParams, PaidFormatPicturesPresenter paidFormatPicturesPresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l2 = paidFormatPicturesPresenter;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(Size size, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(0);
        this.$t = i;
        this.l0 = size;
        this.l2 = intRef;
        this.l1 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS279S0300000_4(FlashMobGatherTitleResponse flashMobGatherTitleResponse, FlashMobGatherTitleResponse flashMobGatherTitleResponse2, FlashMobStickerCommonLogicComponent flashMobStickerCommonLogicComponent, Function1<? super InteractStickerStruct, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = flashMobGatherTitleResponse;
        this.l2 = flashMobGatherTitleResponse2;
        this.l1 = flashMobStickerCommonLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(View view, ConstraintLayout.LayoutParams layoutParams, View view2, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l2 = layoutParams;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(C1316760kGF c1316760kGF, DuxTextView duxTextView, BaseUserMaskLayout baseUserMaskLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1316760kGF;
        this.l1 = duxTextView;
        this.l2 = baseUserMaskLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(LVideoBriefStruct lVideoBriefStruct, VideoItemParams videoItemParams, LongVideoFeedVerticalDetailPresenter longVideoFeedVerticalDetailPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = lVideoBriefStruct;
        this.l1 = videoItemParams;
        this.l2 = longVideoFeedVerticalDetailPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(AnonymousClass0944 anonymousClass0944, VideoItemParams videoItemParams, LongVideoFeedSelectEpisodePresenter longVideoFeedSelectEpisodePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass0944;
        this.l1 = videoItemParams;
        this.l2 = longVideoFeedSelectEpisodePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS279S0300000_4(Ref.IntRef intRef, Context context, Ref.IntRef intRef2, int i) {
        super(0);
        this.$t = i;
        this.l2 = intRef;
        this.l0 = context;
        this.l1 = intRef2;
    }
}
