package com.ss.android.ugc.aweme.ad.container.profile.delegate;

import X.C0UQF;
import X.C0UQG;
import X.C1569680qqB;
import X.C19577411bt;
import X.C19818112Zc;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.ServiceRecordGuidanceDelegate;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.ab.AdServiceRecordGuidanceAB;
import com.ss.android.ugc.aweme.commercialize.ab.AdServiceRecordGuidanceSettings;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class ServiceRecordGuidanceDelegate extends BaseProfilePageDelegate {
    public boolean LIZJ;
    public int LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public static int LJIILLIIL(int i) {
        if (i == 3) {
            return 0;
        }
        if (i != 16) {
            return i != 17 ? -1 : 2;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJII() {
        this.LJI = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LIZJ() {
        super.LIZJ();
        EventBusWrapper.unregister(this);
        this.LJI = false;
    }

    public final int LJIIZILJ() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIIJJI() {
        int iLJIILLIIL;
        String str;
        Long longOrNull;
        Long longOrNull2;
        int iLJIIZILJ = LJIIZILJ();
        String curSecUserId = AccountProxyService.get().userService().getCurSecUserId();
        String[] stringArray = ((Keva) this.LJII.getValue()).getStringArray(curSecUserId, new String[0]);
        String[] stringArray2 = ((Keva) this.LJIIIIZZ.getValue()).getStringArray(curSecUserId, new String[0]);
        View view = (View) this.LIZIZ.getValue();
        if (view != null && ViewCompat.isAttachedToWindow(view) && ViewUtils.LJII(view) && !AppMonitor.INSTANCE.isAppBackground() && ForegroundActivityMonitor.LIZ(this.LIZ.LIZ) != 2 && (iLJIILLIIL = LJIILLIIL(iLJIIZILJ)) != -1 && this.LJI && curSecUserId != null && curSecUserId.length() != 0) {
            long jLongValue = 0;
            if (((C0UQF) AdServiceRecordGuidanceAB.LIZIZ.getValue()).LIZIZ()) {
                Intrinsics.checkNotNull(stringArray2);
                String str2 = (String) ArraysKt___ArraysKt.getOrNull(stringArray2, iLJIILLIIL);
                if (str2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null && longOrNull2.longValue() == 1) {
                    return;
                }
            }
            if (stringArray != null && stringArray.length != 0) {
                String str3 = (String) ArraysKt___ArraysKt.getOrNull(stringArray, iLJIILLIIL);
                if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                    jLongValue = longOrNull.longValue();
                }
                if (System.currentTimeMillis() - jLongValue < 1296000000) {
                    return;
                }
                stringArray[LJIILLIIL(iLJIIZILJ)] = String.valueOf(System.currentTimeMillis());
                ((Keva) this.LJII.getValue()).storeStringArray(curSecUserId, stringArray);
                this.LJI = false;
            } else {
                String[] strArr = new String[5];
                strArr[LJIILLIIL(iLJIIZILJ)] = String.valueOf(System.currentTimeMillis());
                ((Keva) this.LJII.getValue()).storeStringArray(curSecUserId, strArr);
                this.LJI = false;
            }
            this.LIZJ = false;
            Context baseContext = this.LIZ.LIZ.getBaseContext();
            Intrinsics.checkNotNull(baseContext);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(baseContext, null, null, false, false, 30, null);
            basicPanelDefaultHeader.LJIIL.setPadding(0, (int) UIUtils.dip2Px(baseContext, 12.0f), 0, 0);
            DuxBasicPanel duxBasicPanelBuild = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null).build();
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(duxBasicPanelBuild, 1364));
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(baseContext, 0);
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(baseContext, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            duxInfoPanelDoubleBtnActionView.configLeftBtn("我知道了", new ACListenerS40S0100000_2(duxBasicPanelBuild, 1365));
            duxInfoPanelDoubleBtnActionView.configRightBtn("查看服务记录", new ACListenerS33S0200000_20(baseContext, this, 26));
            duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
            View viewInflate = LayoutInflater.from(this.LIZ.LIZ.getBaseContext()).inflate(R.layout.__res_0x7f0d1ecb, (ViewGroup) null);
            final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kbj);
            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tha);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(((C0UQG) AdServiceRecordGuidanceSettings.LIZIZ.getValue()).LIZJ());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Zsd
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str4, Throwable th) {
                    imageView.setVisibility(0);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str4, Object obj, Animatable animatable) {
                    Animatable animatable2;
                    imageView.setVisibility(8);
                    Intrinsics.checkNotNull(animatable, "null cannot be cast to non-null type com.facebook.fresco.animation.drawable.AnimatedDrawable2");
                    final ServiceRecordGuidanceDelegate serviceRecordGuidanceDelegate = this;
                    final SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                    serviceRecordGuidanceDelegate.LIZLLL = r6.getFrameCount() - 1;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new AnimationListener() { // from class: X.0Zse
                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
                            serviceRecordGuidanceDelegate.LIZJ = true;
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                            DraweeController controller;
                            Animatable animatable3;
                            ServiceRecordGuidanceDelegate serviceRecordGuidanceDelegate2 = serviceRecordGuidanceDelegate;
                            if (i >= serviceRecordGuidanceDelegate2.LIZLLL && serviceRecordGuidanceDelegate2.LIZJ && (controller = simpleDraweeView2.getController()) != null && (animatable3 = controller.getAnimatable()) != null) {
                                animatable3.stop();
                            }
                        }
                    });
                    DraweeController controller = simpleDraweeView.getController();
                    if (controller != null && (animatable2 = controller.getAnimatable()) != null) {
                        animatable2.start();
                    }
                }
            });
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            Intrinsics.checkNotNull(viewInflate);
            duxInfoPanelView.E1(viewInflate, null);
            duxInfoPanelView.setTitle("下次去哪里找 服务记录");
            int iLJIIZILJ2 = LJIIZILJ();
            if (iLJIIZILJ2 != 3) {
                if (iLJIIZILJ2 != 16) {
                    if (iLJIIZILJ2 != 17) {
                        str = "体验过服务";
                    } else {
                        str = "购买了商品";
                    }
                } else {
                    str = "使用了小程序";
                }
            } else {
                str = "下载了应用";
            }
            String str4 = String.format("如果你%s，可以通过「服务记录」查看，如遇问题可及时反馈", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            duxInfoPanelView.setDesc(str4);
            builder.content(duxInfoPanelView);
            duxBasicPanelBuild.setPanelConfig(builder);
            duxBasicPanelBuild.setPanelHeader(basicPanelDefaultHeader);
            Activity activity = this.LIZ.LIZ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            duxBasicPanelBuild.show(((FragmentActivity) activity).getSupportFragmentManager(), "");
            C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("landing_ad", "othershow", AwemeRawAdExtensions.LIZIZ((Aweme) this.LJ.getValue()), "ad_ordercenter_picguide_pop");
            c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(LJIIZILJ()), "landing_type");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
        }
    }

    @Subscribe
    public final void onHandleEvent(C19577411bt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJI = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceRecordGuidanceDelegate(C1569680qqB delegateModel) {
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        this.LIZLLL = 73;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(delegateModel, 260));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 261));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(170));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(169));
        EventBusWrapper.register(this);
    }
}
