package kotlin.jvm.internal;

import X.AbstractC1371610lgi;
import X.AbstractC2274651Dts;
import X.C084X;
import X.C0CYE;
import X.C0GW1;
import X.C0OV6;
import X.C0RVP;
import X.C1357520lJz;
import X.C1357650lKC;
import X.C1366430lYM;
import X.C1367670laM;
import X.C1367840lad;
import X.C1369280lcx;
import X.C1369290lcy;
import X.C1369310ld0;
import X.C1369390ld8;
import X.C1370250leW;
import X.C1374760lln;
import X.C1375920lnf;
import X.C1377430lq6;
import X.C1377460lq9;
import X.C1377470lqA;
import X.C1377570lqK;
import X.C1383780m0L;
import X.C1383800m0N;
import X.C1383810m0O;
import X.C1383820m0P;
import X.C1383860m0T;
import X.C1384460m1R;
import X.C1388460m7t;
import X.C1388880m8Z;
import X.C1389190m94;
import X.C1389990mAM;
import X.C1390000mAN;
import X.C16ET;
import X.C16H1;
import X.C1849460y7R;
import X.C1900440zRf;
import X.C1972707hK;
import X.C20737815yf;
import X.C20788216Gf;
import X.C318960CVn;
import X.C559490LqC;
import X.C706280RgN;
import X.C717730Ryq;
import X.C733600SjL;
import X.C734060Sk5;
import X.C842403At;
import X.C882420Ycn;
import X.InterfaceC1383870m0U;
import X.InterfaceC1388480m7v;
import X.InterfaceC732090Sgu;
import X.InterpolatorC1365440lWl;
import Y.ACListenerS29S0300000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRepository;
import com.ss.android.ugc.aweme.choosemusic.scene.ChooseMusicSceneViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageAnimComponent;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.im.sdk.chat.longclick.LongTouchEventType;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.panel.EmojiViewHolder;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver;
import com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver$onDownloadSuccess$2$1;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.EcAlbumDetailRootScene;
import com.ss.android.ugc.aweme.memories.component.bottom.MemoriesBottomUIComponent;
import com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesPlayControlUIComponent;
import com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessUIComponent;
import com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailComponent;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryGuideFragment;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.template.TextTemplateBanItemHolder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PaymentTipsEnable;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ShortVideoPrivilegeInfo;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentEntranceShowUtils;
import com.ss.android.ugc.aweme.social.camera.flow.publish.component.FlowPublishComponent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.download.DownloadStickerAndHintIconCombiner;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentComponent;
import com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationComponent;
import com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelComponent;
import com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.comment.CommentLivePhotoLabelComponent;
import com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseScene;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.flow.InfiniBottomCustomLoadingComponent;
import com.ss.android.ugc.aweme.tools.infini.flow.InfiniCustomLoadingComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoIndicatorUIComponent;
import com.ss.android.ugc.aweme.tools.infini.nativetext.SelectNativeTextTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent;
import com.ss.android.ugc.aweme.tools.infini.thirdpart.InfiniThirdPartRootComponent;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.CompletableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS252S0300000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, EcAlbumDetailRootScene ecAlbumDetailRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = ecAlbumDetailRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = featureDSLComponentBuilder;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C0RVP c0rvp, Effect effect, DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0rvp;
        this.l0 = effect;
        this.l2 = downloadStickerAndHintIconCombiner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C1383800m0N c1383800m0N, User user, C1383780m0L c1383780m0L, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1383800m0N;
        this.l0 = user;
        this.l2 = c1383780m0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C1383820m0P c1383820m0P, User user, C1383810m0O c1383810m0O, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1383820m0P;
        this.l0 = user;
        this.l2 = c1383810m0O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(Rect rect, ImageView.ScaleType scaleType, Bitmap bitmap, int i) {
        super(1);
        this.$t = i;
        this.l2 = rect;
        this.l1 = scaleType;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(View view, View view2, C0OV6 c0ov6, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = view;
        this.l0 = view2;
        this.l1 = c0ov6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(View view, View view2, PaymentInfoSettingActivity paymentInfoSettingActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = view2;
        this.l2 = paymentInfoSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(ChooseMusicSceneViewModel chooseMusicSceneViewModel, ChooseMusicSceneViewModel chooseMusicSceneViewModel2, LifecycleOwner lifecycleOwner, Function2<? super Integer, ? super Intent, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = chooseMusicSceneViewModel;
        this.l0 = chooseMusicSceneViewModel2;
        this.l1 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(LocalMemoryHelperImpl localMemoryHelperImpl, LocalMemoryHelperImpl localMemoryHelperImpl2, FragmentActivity fragmentActivity, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = localMemoryHelperImpl;
        this.l0 = localMemoryHelperImpl2;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(LocalMemoryHelperImpl localMemoryHelperImpl, LocalMemoryHelperImpl localMemoryHelperImpl2, PastMemoryGuideFragment pastMemoryGuideFragment, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = localMemoryHelperImpl;
        this.l0 = localMemoryHelperImpl2;
        this.l1 = pastMemoryGuideFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(TextTemplateBanItemHolder textTemplateBanItemHolder, View view, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l2 = textTemplateBanItemHolder;
        this.l1 = view;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner, Effect effect, C0RVP c0rvp, int i) {
        super(1);
        this.$t = i;
        this.l2 = downloadStickerAndHintIconCombiner;
        this.l0 = effect;
        this.l1 = c0rvp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(EditEraseScene editEraseScene, EditEraseScene editEraseScene2, C1375920lnf c1375920lnf, Pair<C1375920lnf, Boolean> pair) {
        super(1);
        this.$t = pair;
        this.l2 = editEraseScene;
        this.l1 = editEraseScene2;
        this.l0 = c1375920lnf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(InfiniFilterUIComponent infiniFilterUIComponent, FilterBean filterBean, InterfaceC732090Sgu interfaceC732090Sgu, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniFilterUIComponent;
        this.l1 = filterBean;
        this.l0 = interfaceC732090Sgu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Effect effect, C734060Sk5 c734060Sk5, int i) {
        super(1);
        this.$t = i;
        this.l2 = newInfiniSubtitleViewComponent;
        this.l0 = effect;
        this.l1 = c734060Sk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(Effect effect, DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner, C0RVP c0rvp, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.l2 = downloadStickerAndHintIconCombiner;
        this.l1 = c0rvp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(Long l, Effect effect, C318960CVn c318960CVn, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l2 = effect;
        this.l1 = c318960CVn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(Long l, InfoStickerEffect infoStickerEffect, LogNewDownloadObserver logNewDownloadObserver, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l1 = infoStickerEffect;
        this.l2 = logNewDownloadObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = atomicInteger;
        this.l2 = atomicInteger2;
        this.l1 = newInfiniSubtitleViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(Ref.BooleanRef booleanRef, SlideSlipBottomStickerScene slideSlipBottomStickerScene, SlideSlipBottomStickerScene.AnonymousClass1 anonymousClass1, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = slideSlipBottomStickerScene;
        this.l2 = anonymousClass1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(Ref.IntRef intRef, C706280RgN c706280RgN, InterfaceC1388480m7v interfaceC1388480m7v, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = c706280RgN;
        this.l2 = interfaceC1388480m7v;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MemoriesBottomUIComponent memoriesBottomUIComponent = new MemoriesBottomUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        memoriesBottomUIComponent.afterInit$als_release(jUptimeMillis);
        return memoriesBottomUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MemoriesPlayControlUIComponent memoriesPlayControlUIComponent = new MemoriesPlayControlUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((FeatureDSLComponentBuilder) aLambdaS252S0300000_29.l2).afterInit(memoriesPlayControlUIComponent, jUptimeMillis);
        return memoriesPlayControlUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MemoriesProcessUIComponent memoriesProcessUIComponent = new MemoriesProcessUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((FeatureDSLComponentBuilder) aLambdaS252S0300000_29.l2).afterInit(memoriesProcessUIComponent, jUptimeMillis);
        return memoriesProcessUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ((DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2).LJ((Effect) aLambdaS252S0300000_29.l0, (C0RVP) aLambdaS252S0300000_29.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CommentLivePhotoLabelComponent commentLivePhotoLabelComponent = new CommentLivePhotoLabelComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        commentLivePhotoLabelComponent.afterInit$als_release(jUptimeMillis);
        return commentLivePhotoLabelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = new InfiniBeautyPanelComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniBeautyPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniBeautyPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniLivePhotoIndicatorUIComponent infiniLivePhotoIndicatorUIComponent = new InfiniLivePhotoIndicatorUIComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniLivePhotoIndicatorUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniLivePhotoIndicatorUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniLivePhotoIndicatorUIComponent infiniLivePhotoIndicatorUIComponent = new InfiniLivePhotoIndicatorUIComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniLivePhotoIndicatorUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniLivePhotoIndicatorUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AiEnhanceAnimationComponent aiEnhanceAnimationComponent = new AiEnhanceAnimationComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        aiEnhanceAnimationComponent.afterInit$als_release(jUptimeMillis);
        return aiEnhanceAnimationComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SelectNativeTextTemplateUIComponent selectNativeTextTemplateUIComponent = new SelectNativeTextTemplateUIComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        selectNativeTextTemplateUIComponent.afterInit$als_release(jUptimeMillis);
        return selectNativeTextTemplateUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniFilterUIComponent infiniFilterUIComponent = new InfiniFilterUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniFilterUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniFilterUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAdjustmentComponent infiniAdjustmentComponent = new InfiniAdjustmentComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniAdjustmentComponent.afterInit$als_release(jUptimeMillis);
        return infiniAdjustmentComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AiEnhancePanelComponent aiEnhancePanelComponent = new AiEnhancePanelComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        aiEnhancePanelComponent.afterInit$als_release(jUptimeMillis);
        return aiEnhancePanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = new InfiniVoiceCloneComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniVoiceCloneComponent.afterInit$als_release(jUptimeMillis);
        return infiniVoiceCloneComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniCutSameComponent infiniCutSameComponent = new InfiniCutSameComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniCutSameComponent.afterInit$als_release(jUptimeMillis);
        return infiniCutSameComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditEraseComponent editEraseComponent = new EditEraseComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        editEraseComponent.afterInit$als_release(jUptimeMillis);
        return editEraseComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniThirdPartRootComponent infiniThirdPartRootComponent = new InfiniThirdPartRootComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniThirdPartRootComponent.afterInit$als_release(jUptimeMillis);
        return infiniThirdPartRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        FilterUIComponent filterUIComponent = new FilterUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((FeatureDSLComponentBuilder) aLambdaS252S0300000_29.l2).afterInit(filterUIComponent, jUptimeMillis);
        return filterUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = new InfiniBeautyPanelComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniBeautyPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniBeautyPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniLivePhotoIndicatorUIComponent infiniLivePhotoIndicatorUIComponent = new InfiniLivePhotoIndicatorUIComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniLivePhotoIndicatorUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniLivePhotoIndicatorUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniLivePhotoIndicatorUIComponent infiniLivePhotoIndicatorUIComponent = new InfiniLivePhotoIndicatorUIComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniLivePhotoIndicatorUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniLivePhotoIndicatorUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AiEnhanceAnimationComponent aiEnhanceAnimationComponent = new AiEnhanceAnimationComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        aiEnhanceAnimationComponent.afterInit$als_release(jUptimeMillis);
        return aiEnhanceAnimationComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniCutSameComponent infiniCutSameComponent = new InfiniCutSameComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniCutSameComponent.afterInit$als_release(jUptimeMillis);
        return infiniCutSameComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditEraseComponent editEraseComponent = new EditEraseComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        editEraseComponent.afterInit$als_release(jUptimeMillis);
        return editEraseComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AiEnhancePanelComponent aiEnhancePanelComponent = new AiEnhancePanelComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        aiEnhancePanelComponent.afterInit$als_release(jUptimeMillis);
        return aiEnhancePanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniFilterUIComponent infiniFilterUIComponent = new InfiniFilterUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniFilterUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniFilterUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAdjustmentComponent infiniAdjustmentComponent = new InfiniAdjustmentComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniAdjustmentComponent.afterInit$als_release(jUptimeMillis);
        return infiniAdjustmentComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniThirdPartRootComponent infiniThirdPartRootComponent = new InfiniThirdPartRootComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniThirdPartRootComponent.afterInit$als_release(jUptimeMillis);
        return infiniThirdPartRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        FilterUIComponent filterUIComponent = new FilterUIComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((FeatureDSLComponentBuilder) aLambdaS252S0300000_29.l2).afterInit(filterUIComponent, jUptimeMillis);
        return filterUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1389990mAM c1389990mAM = new C1389990mAM(it, (EcAlbumDetailRootScene) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        c1389990mAM.afterInit$als_release(jUptimeMillis);
        return c1389990mAM;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomCustomLoadingComponent infiniBottomCustomLoadingComponent = new InfiniBottomCustomLoadingComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniBottomCustomLoadingComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomCustomLoadingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniCustomLoadingComponent infiniCustomLoadingComponent = new InfiniCustomLoadingComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniCustomLoadingComponent.afterInit$als_release(jUptimeMillis);
        return infiniCustomLoadingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1390000mAN c1390000mAN = new C1390000mAN(it, (EcAlbumDetailRootScene) aLambdaS252S0300000_29.l1);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        c1390000mAN.afterInit$als_release(jUptimeMillis);
        return c1390000mAN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MemoriesThumbnailComponent memoriesThumbnailComponent = new MemoriesThumbnailComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        memoriesThumbnailComponent.afterInit$als_release(jUptimeMillis);
        return memoriesThumbnailComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        PastMemoryGuideFragment guideFragment = (PastMemoryGuideFragment) obj;
        Intrinsics.checkNotNullParameter(guideFragment, "guideFragment");
        ((LocalMemoryHelperImpl) aLambdaS252S0300000_29.l2).setLocalMemoryAuthority(true);
        ILocalMemoryHelper.DefaultImpls.setUserLocalMemoryAuthority$default((LocalMemoryHelperImpl) aLambdaS252S0300000_29.l2, true, null, 2, null);
        LocalMemoryHelperImpl localMemoryHelperImpl = (LocalMemoryHelperImpl) aLambdaS252S0300000_29.l2;
        localMemoryHelperImpl.LIZ((FragmentActivity) aLambdaS252S0300000_29.l0, new ALambdaS252S0300000_29(localMemoryHelperImpl, (LocalMemoryHelperImpl) guideFragment, (PastMemoryGuideFragment) aLambdaS252S0300000_29.l1, (Function2<? super Boolean, ? super Boolean, Unit>) 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageDrawable(C1900440zRf.LJ(R.drawable.__res_0x7f08456e));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS29S0300000_29((PageContext) aLambdaS252S0300000_29.l0, (DuxPopupNotice.Builder) aLambdaS252S0300000_29.l2, (IPlayable) aLambdaS252S0300000_29.l1, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxPopover duxPopover = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).e;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        SmartRouter.buildRoute((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2, ((C0CYE) aLambdaS252S0300000_29.l1).LIZJ()).open();
        C20788216Gf.LIZJ("poi_more_option_click", ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c, (List) aLambdaS252S0300000_29.l0, ((C0CYE) aLambdaS252S0300000_29.l1).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        List<RecCoverTitleBean> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        ((EffectTextViewModel) aLambdaS252S0300000_29.l2).f.setValue(list);
        ((Function0) aLambdaS252S0300000_29.l1).invoke();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coast : ");
        sb.append(System.currentTimeMillis() - ((Ref.LongRef) aLambdaS252S0300000_29.l0).element);
        log.d("text_recommend", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Intrinsics.checkNotNull(aLambdaS252S0300000_29.l1, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
        FlowPublishComponent flowPublishComponent = new FlowPublishComponent((AbstractC2274651Dts) aLambdaS252S0300000_29.l1, it);
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        flowPublishComponent.afterInit$als_release(jUptimeMillis);
        return flowPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2).LJIIIIZZ = true;
        }
        ((DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2).LIZJ((Effect) aLambdaS252S0300000_29.l0, (C0RVP) aLambdaS252S0300000_29.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ((DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2).LJII = false;
        ((C0RVP) aLambdaS252S0300000_29.l1).onFailed((Effect) aLambdaS252S0300000_29.l0, new ExceptionResult(new Exception((Throwable) obj)), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Ref.BooleanRef) aLambdaS252S0300000_29.l0).element = zBooleanValue;
        if (zBooleanValue && ((SlideSlipBottomStickerScene) aLambdaS252S0300000_29.l1).b.LJJLIIJ.invoke().booleanValue()) {
            ((SlideSlipBottomStickerScene.AnonymousClass1) aLambdaS252S0300000_29.l2).b = -1L;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        C1374760lln setState = (C1374760lln) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1374760lln.LIZ(setState, false, false, null, null, null, (Rect) aLambdaS252S0300000_29.l2, new UIEvent(Boolean.TRUE), (ImageView.ScaleType) aLambdaS252S0300000_29.l1, (Bitmap) aLambdaS252S0300000_29.l0, 1183);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniTemplateLoadingComponent infiniTemplateLoadingComponent = new InfiniTemplateLoadingComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1, AFLambdaS327S0000000_29.get$arr$(630));
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniTemplateLoadingComponent.afterInit$als_release(jUptimeMillis);
        return infiniTemplateLoadingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniTemplateLoadingComponent infiniTemplateLoadingComponent = new InfiniTemplateLoadingComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1, AFLambdaS327S0000000_29.get$arr$(632));
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniTemplateLoadingComponent.afterInit$als_release(jUptimeMillis);
        return infiniTemplateLoadingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        Bitmap resource = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(resource, "resource");
        AIEraseTouchView aIEraseTouchView = ((EditEraseScene) aLambdaS252S0300000_29.l2).i;
        if (aIEraseTouchView != null) {
            aIEraseTouchView.LJIIIIZZ(resource, ((C1375920lnf) aLambdaS252S0300000_29.l1).LJIIJ);
        }
        if (((Boolean) ((Pair) aLambdaS252S0300000_29.l0).getSecond()).booleanValue()) {
            ((EditEraseScene) aLambdaS252S0300000_29.l2).getUiActions().LJIJJ.invoke(resource);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) aLambdaS252S0300000_29.l2;
        final Effect effect = (Effect) aLambdaS252S0300000_29.l0;
        final C734060Sk5 c734060Sk5 = (C734060Sk5) aLambdaS252S0300000_29.l1;
        newInfiniSubtitleViewComponent.getClass();
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$applyAnotherSubtitlesTemplate$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = newInfiniSubtitleViewComponent;
                newInfiniSubtitleViewComponent2.s0(effect, new ALambdaS303S0300000_29(newInfiniSubtitleViewComponent2, (NewInfiniSubtitleViewComponent) c734060Sk5, (C734060Sk5) emitter, (SingleEmitter<Boolean>) 30), new ALambdaS860S0100000_29(emitter, (SingleEmitter<Boolean>) 1134));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        int iFloatValue = (int) ((Number) obj).floatValue();
        if (iFloatValue != ((Ref.IntRef) aLambdaS252S0300000_29.l1).element) {
            C706280RgN c706280RgN = (C706280RgN) aLambdaS252S0300000_29.l0;
            InterfaceC1388480m7v interfaceC1388480m7v = (InterfaceC1388480m7v) aLambdaS252S0300000_29.l2;
            int i = C1388460m7t.d;
            C1388880m8Z.LJFF(c706280RgN, interfaceC1388480m7v.getCallID(), 2, 0, "onProgress", iFloatValue, null, null);
            ((Ref.IntRef) aLambdaS252S0300000_29.l1).element = iFloatValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniTemplateLoadingComponent infiniTemplateLoadingComponent = new InfiniTemplateLoadingComponent(it, (AbstractC2274651Dts) aLambdaS252S0300000_29.l1, AFLambdaS327S0000000_29.get$arr$(384));
        ((AlsComponentBuilder) aLambdaS252S0300000_29.l2).getClass();
        infiniTemplateLoadingComponent.afterInit$als_release(jUptimeMillis);
        return infiniTemplateLoadingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        final View view = (View) aLambdaS252S0300000_29.l2;
        final C0OV6 c0ov6 = (C0OV6) aLambdaS252S0300000_29.l0;
        final Function0 function0 = (Function0) aLambdaS252S0300000_29.l1;
        float width = 0.0f;
        view.setAlpha(0.0f);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        if (c0ov6.LJIL()) {
            width = view.getWidth();
        }
        view.setPivotX(width);
        view.setPivotY(iIntValue);
        view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(280L).setInterpolator(new InterpolatorC1365440lWl()).setListener(new AnimatorListenerAdapter() { // from class: X.1Gnj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                C0OV6 c0ov6LIZLLL;
                InterfaceC1702306eo<CartCardLinkedAnimController> interfaceC1702306eoNl1;
                CartCardLinkedAnimController value;
                C1GFL c1gfl;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWl1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
                if (c0ov6.LJIL()) {
                    c0ov6LIZLLL = c0ov6;
                } else {
                    c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                }
                C2346411GmK c2346411GmKLJIILLIIL = c0ov6LIZLLL.LJIILLIIL();
                if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoNl1 = c2346411GmKLJIILLIIL.nl1()) != null && (value = interfaceC1702306eoNl1.getValue()) != null) {
                    View cardView = view;
                    Intrinsics.checkNotNullParameter(cardView, "cardView");
                    InterfaceC2347291Gnk interfaceC2347291Gnk = value.LJFF;
                    if (interfaceC2347291Gnk != null && interfaceC2347291Gnk.LIZ() && !value.LIZJ && value.LIZ(cardView) && value.LJFF != null) {
                        C2346411GmK c2346411GmKLIZ = C2346551GmY.LIZ(Integer.valueOf(value.LIZIZ), value.LIZ);
                        if (c2346411GmKLIZ != null && (interfaceC1162204ZtWl1 = c2346411GmKLIZ.wl1()) != null && interfaceC1162204ZtWl1.getValue().booleanValue()) {
                            return;
                        }
                        InterfaceC2347291Gnk interfaceC2347291Gnk2 = value.LJFF;
                        if (interfaceC2347291Gnk2 != null) {
                            interfaceC2347291Gnk2.LIZIZ(false, CartCardLinkedAnimController.LJI(false), value.LJ(false));
                        }
                        if (value.LJ != null && ECLiveABUtils.INSTANCE.getENABLE_KMP_POP_CARD() && (c1gfl = value.LJ) != null) {
                            c1gfl.onCanceled();
                        }
                        value.LJ = null;
                        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(value.LJII, 1000L);
                    }
                }
            }
        }).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        C084X c084x = (C084X) obj;
        if (c084x != null) {
            ChooseMusicSceneViewModel chooseMusicSceneViewModel = (ChooseMusicSceneViewModel) aLambdaS252S0300000_29.l2;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS252S0300000_29.l0;
            Function2 function2 = (Function2) aLambdaS252S0300000_29.l1;
            MusicListRepository.d.getValue().b.clear();
            ((LiveData) chooseMusicSceneViewModel.b.getValue()).removeObservers(lifecycleOwner);
            chooseMusicSceneViewModel.a = null;
            ((LiveData) chooseMusicSceneViewModel.b.getValue()).setValue(null);
            function2.invoke(Integer.valueOf(c084x.LIZ), c084x.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LocalMemoryHelperImpl) aLambdaS252S0300000_29.l2).getClass();
            LocalMemoryHelperImpl.LJI(LocalMemoryHelperImpl.LIZJ());
            ((LocalMemoryHelperImpl) aLambdaS252S0300000_29.l2).reportPermissionIfNeeded(true);
            ((PastMemoryGuideFragment) aLambdaS252S0300000_29.l0).dismiss();
            Function2 function2 = (Function2) aLambdaS252S0300000_29.l1;
            Boolean bool = Boolean.TRUE;
            function2.invoke(bool, bool);
        } else {
            ((LocalMemoryHelperImpl) aLambdaS252S0300000_29.l2).setLocalMemoryAuthority(false);
            ((PastMemoryGuideFragment) aLambdaS252S0300000_29.l0).dismiss();
            ((Function2) aLambdaS252S0300000_29.l1).invoke(Boolean.FALSE, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        boolean z;
        AbstractC1371610lgi abstractC1371610lgi = (AbstractC1371610lgi) obj;
        if (!((TextTemplateBanItemHolder) aLambdaS252S0300000_29.l2).c.r) {
            if (abstractC1371610lgi != null && C1384460m1R.LJI(abstractC1371610lgi)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ((TextTemplateBanItemHolder) aLambdaS252S0300000_29.l2).d = true;
                View view = (View) aLambdaS252S0300000_29.l1;
                if (view != null) {
                    view.setVisibility(8);
                }
                ((ImageView) aLambdaS252S0300000_29.l0).setBackgroundResource(R.drawable.__res_0x7f0832ec);
            } else {
                ((TextTemplateBanItemHolder) aLambdaS252S0300000_29.l2).d = false;
                View view2 = (View) aLambdaS252S0300000_29.l1;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ((ImageView) aLambdaS252S0300000_29.l0).setBackgroundResource(R.drawable.__res_0x7f08344a);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((MomentPageAnimComponent) aLambdaS252S0300000_29.l2).LLIIII().LIZ == null) {
            if (!((Ref.BooleanRef) aLambdaS252S0300000_29.l1).element && !((CompletableEmitter) aLambdaS252S0300000_29.l0).isDisposed()) {
                ((CompletableEmitter) aLambdaS252S0300000_29.l0).onError(new Exception("getEnterExitView null"));
            }
            ((Ref.BooleanRef) aLambdaS252S0300000_29.l1).element = true;
        } else {
            ((CompletableEmitter) aLambdaS252S0300000_29.l0).onComplete();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        C1357650lKC c1357650lKC = (C1357650lKC) obj;
        int i = C1357520lJz.LIZ[c1357650lKC.LIZ.ordinal()];
        if (i != 1) {
            int iIntValue = 0;
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ((DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2).LJII = false;
                        ((C0RVP) aLambdaS252S0300000_29.l1).onFailed((Effect) aLambdaS252S0300000_29.l0, new ExceptionResult(c1357650lKC.LIZLLL), null);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner = (DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2;
                    downloadStickerAndHintIconCombiner.LJII = true;
                    downloadStickerAndHintIconCombiner.LIZ((Effect) aLambdaS252S0300000_29.l0, (C0RVP) aLambdaS252S0300000_29.l1, false);
                }
            } else {
                ((DownloadStickerAndHintIconCombiner) aLambdaS252S0300000_29.l2).LJII = false;
                C0RVP c0rvp = (C0RVP) aLambdaS252S0300000_29.l1;
                Effect effect = (Effect) aLambdaS252S0300000_29.l0;
                Integer num = c1357650lKC.LJ;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                c0rvp.onProgress(effect, iIntValue, null);
            }
        } else {
            ((C0RVP) aLambdaS252S0300000_29.l1).onDownloading((Effect) aLambdaS252S0300000_29.l0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        String requestId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("search_keyword", ((C1383820m0P) aLambdaS252S0300000_29.l1).c);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        InterfaceC1383870m0U interfaceC1383870m0U = ((C1383820m0P) aLambdaS252S0300000_29.l1).d;
        if (interfaceC1383870m0U != null) {
            requestId = interfaceC1383870m0U.getRequestId();
        } else {
            requestId = null;
        }
        creativeMobEvent.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        creativeMobEvent.appendParam("to_user_id", ((User) aLambdaS252S0300000_29.l0).getUid());
        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
        AtFriendLogPbManager atFriendLogPbManagerLIZ = C1383860m0T.LIZ();
        String uid = ((User) aLambdaS252S0300000_29.l0).getUid();
        if (uid == null) {
            uid = "";
        }
        creativeMobEvent.appendParam("impr_id", atFriendLogPbManagerLIZ.LIZIZ(uid, ((C1383820m0P) aLambdaS252S0300000_29.l1).c));
        creativeMobEvent.appendParam("relation_tag", ((User) aLambdaS252S0300000_29.l0).getFollowStatus());
        creativeMobEvent.appendParam("impr_position", ((C1383810m0O) aLambdaS252S0300000_29.l2).getAdapterPosition() + 1);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        Integer num;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ("info_effect"));
        creativeMobEvent.appendParam("duration", (Long) aLambdaS252S0300000_29.l0);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("resource_id", ((Effect) aLambdaS252S0300000_29.l2).getEffectId());
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        C318960CVn c318960CVn = (C318960CVn) aLambdaS252S0300000_29.l1;
        if (c318960CVn != null) {
            num = c318960CVn.LIZ;
        } else {
            num = null;
        }
        creativeMobEvent.appendParam("error_code", String.valueOf(num));
        creativeMobEvent.appendParam("is_auto_download", Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ("info_effect"));
        creativeMobEvent.appendParam("duration", (Long) aLambdaS252S0300000_29.l0);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("resource_id", ((InfoStickerEffect) aLambdaS252S0300000_29.l1).getEffectId());
        creativeMobEvent.appendParam("is_auto_download", Boolean.FALSE);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) ((LogNewDownloadObserver) aLambdaS252S0300000_29.l2).LIZ.getValue()));
        CreativeMonitorExperiment.LJII("info_sticker_res_download", (LogNewDownloadObserver$onDownloadSuccess$2$1) new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver$onDownloadSuccess$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent2 = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent2, "$this$creativeMobEvent");
                creativeMobEvent2.appendParam(creativeMobEvent2.builder());
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        String strLJJIJIIJI;
        C1367840lad setState = (C1367840lad) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) aLambdaS252S0300000_29.l2;
        FilterBean filterBean = (FilterBean) aLambdaS252S0300000_29.l1;
        InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) aLambdaS252S0300000_29.l0;
        if (interfaceC732090Sgu == null || (strLJJIJIIJI = interfaceC732090Sgu.LJJIJIIJI()) == null) {
            strLJJIJIIJI = "";
        }
        if (infiniFilterUIComponent.T0(filterBean, strLJJIJIIJI)) {
            InfiniFilterUIComponent infiniFilterUIComponent2 = (InfiniFilterUIComponent) aLambdaS252S0300000_29.l2;
            FilterBean filterBean2 = (FilterBean) aLambdaS252S0300000_29.l1;
            infiniFilterUIComponent2.s = filterBean2;
            return C1367840lad.LIZ(setState, null, filterBean2, new UIEvent(new C1367670laM(filterBean2)), null, null, null, null, null, null, false, 0, 0.0f, null, null, null, null, null, 131065);
        }
        return C1367840lad.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, 0.0f, null, null, null, null, null, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        UIEvent uIEvent;
        C1369390ld8 setState = (C1369390ld8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FilterUIComponent filterUIComponent = (FilterUIComponent) aLambdaS252S0300000_29.l2;
        UIEvent uIEvent2 = new UIEvent(new C1369310ld0(filterUIComponent.o, filterUIComponent.n));
        UIEvent uIEvent3 = new UIEvent((C1369290lcy) aLambdaS252S0300000_29.l1);
        C1369280lcx c1369280lcx = (C1369280lcx) aLambdaS252S0300000_29.l0;
        if (c1369280lcx == null) {
            uIEvent = null;
        } else {
            uIEvent = new UIEvent(c1369280lcx);
        }
        return C1369390ld8.LIZ(setState, null, null, uIEvent2, null, null, uIEvent3, uIEvent, null, null, null, null, null, null, null, null, null, 130971);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((AtomicInteger) aLambdaS252S0300000_29.l0).decrementAndGet() == 0) {
            C717730Ryq.LIZ(((NewInfiniSubtitleViewComponent) aLambdaS252S0300000_29.l2).O0(), ((NewInfiniSubtitleViewComponent) aLambdaS252S0300000_29.l2).O0().r5().getData().getUuid()).LIZIZ();
            List<C733600SjL> listX0 = ((NewInfiniSubtitleViewComponent) aLambdaS252S0300000_29.l2).I0().x0();
            if (listX0 != null) {
                NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) aLambdaS252S0300000_29.l2;
                Iterator<C733600SjL> it = listX0.iterator();
                while (it.hasNext()) {
                    newInfiniSubtitleViewComponent.I0().E0(it.next(), newInfiniSubtitleViewComponent.T0());
                }
            }
        }
        Function0 function0 = (Function0) aLambdaS252S0300000_29.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        PoiBundle poiBundle;
        PoiCoinLabel poiCoinLabel;
        boolean z;
        PoiAlbumParams poiAlbumParams;
        PoiAlbumParams poiAlbumParams2;
        PoiAlbumParams poiAlbumParams3;
        PoiAlbumParams poiAlbumParams4;
        PoiAlbumParams poiAlbumParams5;
        PoiBundle poiBundle2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxPopover duxPopover = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).e;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        C16H1 c16h1 = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c;
        if (c16h1 != null && (poiAlbumParams5 = c16h1.j) != null && (poiBundle2 = poiAlbumParams5.getPoiBundle()) != null) {
            poiBundle2.fromAlbum = "album_page";
        }
        Context context = ((C1366430lYM) aLambdaS252S0300000_29.l1).LIZ;
        C16H1 c16h12 = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c;
        PoiBundle poiBundle3 = null;
        if (c16h12 != null && (poiAlbumParams4 = c16h12.j) != null) {
            poiBundle = poiAlbumParams4.getPoiBundle();
        } else {
            poiBundle = null;
        }
        C16H1 c16h13 = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c;
        if (c16h13 != null && (poiAlbumParams3 = c16h13.j) != null) {
            poiCoinLabel = poiAlbumParams3.getPoiCoinLabel();
        } else {
            poiCoinLabel = null;
        }
        boolean z2 = true;
        if (poiCoinLabel != null) {
            z = true;
        } else {
            z = false;
        }
        C20737815yf.LIZ(context, poiBundle, "upload_image_icon_click", "album_page", z);
        C16H1 c16h14 = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c;
        if (c16h14 != null && (poiAlbumParams2 = c16h14.j) != null) {
            poiBundle3 = poiAlbumParams2.getPoiBundle();
        }
        C16H1 c16h15 = ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c;
        if (c16h15 == null || (poiAlbumParams = c16h15.j) == null || poiAlbumParams.getPoiCoinLabel() == null) {
            z2 = false;
        }
        C20788216Gf.LJ(poiBundle3, z2);
        C20788216Gf.LIZJ("poi_more_option_click", ((PoiAlbumPageActivity) aLambdaS252S0300000_29.l2).c, (List) aLambdaS252S0300000_29.l0, "upload_image");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        long monthPrice;
        SubscribePrivilegeInfoData data;
        ShortVideoPrivilegeInfo shortVideoInfo;
        SubscribePrivilegeInfoData data2;
        ShortVideoPrivilegeInfo shortVideoInfo2;
        Integer num = (Integer) obj;
        long monthPrice2 = 0;
        if (num != null && num.intValue() == 1) {
            View view = (View) aLambdaS252S0300000_29.l0;
            Intrinsics.checkNotNull(view);
            com.ixigua.utility.UtilityKotlinExtentionsKt.setVisibilityInVisible(view);
            ((View) aLambdaS252S0300000_29.l1).setEnabled(false);
            MutableLiveData<String> mutableLiveData = ((PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2).j4().e;
            SubscribePrivilegeInfoResponse subscribePrivilegeInfoResponse = PaymentEntranceShowUtils.LIZ;
            if (subscribePrivilegeInfoResponse != null && (data2 = subscribePrivilegeInfoResponse.getData()) != null && (shortVideoInfo2 = data2.getShortVideoInfo()) != null) {
                monthPrice = shortVideoInfo2.getMonthPrice();
            } else {
                monthPrice = 0;
            }
            mutableLiveData.postValue(String.valueOf(monthPrice));
            C1389190m94 c1389190m94J4 = ((PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2).j4();
            SubscribePrivilegeInfoResponse subscribePrivilegeInfoResponse2 = PaymentEntranceShowUtils.LIZ;
            if (subscribePrivilegeInfoResponse2 != null && (data = subscribePrivilegeInfoResponse2.getData()) != null && (shortVideoInfo = data.getShortVideoInfo()) != null) {
                monthPrice2 = shortVideoInfo.getMonthPrice();
            }
            c1389190m94J4.f = monthPrice2;
            if (PaymentTipsEnable.LIZ()) {
                ((PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2).d4();
            }
        } else {
            View view2 = (View) aLambdaS252S0300000_29.l0;
            Intrinsics.checkNotNull(view2);
            com.ixigua.utility.UtilityKotlinExtentionsKt.setVisibilityVisible(view2);
            if (PaymentTipsEnable.LIZ()) {
                PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2;
                if (paymentInfoSettingActivity.Z3(paymentInfoSettingActivity.f12489m)) {
                    ((PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2).H4();
                }
            }
            ((View) aLambdaS252S0300000_29.l1).setEnabled(true);
            PaymentInfoSettingActivity paymentInfoSettingActivity2 = (PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2;
            if (paymentInfoSettingActivity2.i) {
                paymentInfoSettingActivity2.i = false;
                paymentInfoSettingActivity2.j4().e.postValue("");
                ((PaymentInfoSettingActivity) aLambdaS252S0300000_29.l2).j4().f = 0L;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        String strShootWay;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("search_keyword", "");
        creativeMobEvent.appendParam("content_type", ((C1383800m0N) aLambdaS252S0300000_29.l1).e);
        creativeMobEvent.appendParam("creation_id", ((C1383800m0N) aLambdaS252S0300000_29.l1).f);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        String uid = ((User) aLambdaS252S0300000_29.l0).getUid();
        if (uid == null) {
            uid = "";
        }
        creativeMobEvent.appendParam("log_pb", c882420Ycn.LJI(uid));
        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
        AtFriendLogPbManager atFriendLogPbManagerLIZ = C1383860m0T.LIZ();
        String uid2 = ((User) aLambdaS252S0300000_29.l0).getUid();
        if (uid2 == null) {
            uid2 = "";
        }
        creativeMobEvent.appendParam("impr_id", atFriendLogPbManagerLIZ.LIZIZ(uid2, ""));
        creativeMobEvent.appendParam("to_user_id", ((User) aLambdaS252S0300000_29.l0).getUid());
        creativeMobEvent.appendParam("relation_tag", ((User) aLambdaS252S0300000_29.l0).getFollowStatus());
        creativeMobEvent.appendParam("at_selected_from", "text_entrance");
        creativeMobEvent.appendParam("impr_position", ((C1383780m0L) aLambdaS252S0300000_29.l2).getAdapterPosition() + 1);
        creativeMobEvent.appendParam("enter_from", ((C1383800m0N) aLambdaS252S0300000_29.l1).g);
        TrackingContext trackingContext = ((C1383800m0N) aLambdaS252S0300000_29.l1).d;
        if (trackingContext != null) {
            strShootWay = trackingContext.shootWay();
        } else {
            strShootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", strShootWay);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS252S0300000_29 aLambdaS252S0300000_29, Object obj) {
        C842403At c842403At = (C842403At) obj;
        AhaUtil.Companion.getClass();
        Hardware.LIZ.vibrate().getClass();
        C559490LqC.LIZIZ(25L);
        C1377430lq6 c1377430lq6 = (C1377430lq6) aLambdaS252S0300000_29.l1;
        RemoteImageView view = ((EmojiViewHolder) aLambdaS252S0300000_29.l2).b;
        String schema = ((C1377570lqK) aLambdaS252S0300000_29.l0).LIZLLL;
        c1377430lq6.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(schema, "schema");
        c1377430lq6.Yk1();
        C1377470lqA c1377470lqA = c1377430lq6.j;
        if (c1377470lqA != null) {
            c1377430lq6.d.setValue(view);
            String str = c1377470lqA.LIZ;
            if (str != null) {
                C1377460lq9 c1377460lq9 = (C1377460lq9) ((LinkedHashMap) c1377430lq6.h).get(str);
                if (c1377460lq9 == null) {
                    c1377460lq9 = new C1377460lq9();
                    c1377430lq6.h.put(str, c1377460lq9);
                }
                C16ET c16etLIZ = C1849460y7R.LIZ(schema);
                C1849460y7R.LIZIZ(c16etLIZ, "online_board");
                C1849460y7R.LIZLLL(c16etLIZ, c1377470lqA.LIZIZ, c1377470lqA.LIZJ);
                String str2 = c1377470lqA.LIZ;
                Intrinsics.checkNotNullParameter(c16etLIZ, "<this>");
                c16etLIZ.LJ("conversation_key", str2);
                c16etLIZ.LJI = new AbsOpenResultCallback() { // from class: X.0lqE
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj2) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("enter_from", "message");
                        linkedHashMap.put("event_type", "click");
                        linkedHashMap.put("enter_method", "online_board");
                        C1866710yZG.LJFF("reply_friend_im", linkedHashMap);
                    }
                };
                c1377460lq9.LIZ(c16etLIZ, schema);
            }
        }
        if (c842403At.LIZ == LongTouchEventType.EVENT_VALUE_UP) {
            C1377430lq6 viewModel = (C1377430lq6) aLambdaS252S0300000_29.l1;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(C1377430lq6 c1377430lq6, EmojiViewHolder emojiViewHolder, C1377570lqK c1377570lqK, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1377430lq6;
        this.l2 = emojiViewHolder;
        this.l0 = c1377570lqK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(EffectTextViewModel effectTextViewModel, EffectTextViewModel effectTextViewModel2, Function0<Unit> function0, Ref.LongRef longRef) {
        super(1);
        this.$t = longRef;
        this.l2 = effectTextViewModel;
        this.l1 = effectTextViewModel2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(MomentPageAnimComponent momentPageAnimComponent, Ref.BooleanRef booleanRef, CompletableEmitter completableEmitter, int i) {
        super(1);
        this.$t = i;
        this.l2 = momentPageAnimComponent;
        this.l1 = booleanRef;
        this.l0 = completableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(PoiAlbumPageActivity poiAlbumPageActivity, PoiAlbumPageActivity poiAlbumPageActivity2, C0CYE c0cye, List<String> list) {
        super(1);
        this.$t = list;
        this.l2 = poiAlbumPageActivity;
        this.l1 = poiAlbumPageActivity2;
        this.l0 = c0cye;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(FilterUIComponent filterUIComponent, C1369290lcy c1369290lcy, C1369280lcx c1369280lcx, int i) {
        super(1);
        this.$t = i;
        this.l2 = filterUIComponent;
        this.l1 = c1369290lcy;
        this.l0 = c1369280lcx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(DuxPopupNotice.Builder builder, IPlayable iPlayable, PageContext pageContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = builder;
        this.l1 = iPlayable;
        this.l0 = pageContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS252S0300000_29(PoiAlbumPageActivity poiAlbumPageActivity, PoiAlbumPageActivity poiAlbumPageActivity2, C1366430lYM c1366430lYM, List<String> list) {
        super(1);
        this.$t = list;
        this.l2 = poiAlbumPageActivity;
        this.l1 = poiAlbumPageActivity2;
        this.l0 = c1366430lYM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS252S0300000_29(DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner, C0RVP c0rvp, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = downloadStickerAndHintIconCombiner;
        this.l1 = c0rvp;
        this.l0 = effect;
    }
}
