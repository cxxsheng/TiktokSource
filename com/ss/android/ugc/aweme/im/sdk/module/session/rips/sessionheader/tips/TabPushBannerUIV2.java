package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C15HG;
import X.C1709190uTC;
import X.C1754270vdu;
import X.C1865790yXm;
import X.C20536315Hi;
import X.C20536815Hn;
import X.C20537115Hq;
import X.C514990K1m;
import X.C555440Ljf;
import X.InterfaceC1728110uxi;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.PushBannerApi;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class TabPushBannerUIV2 extends RipsUI<TabPushBannerLogicV2, C20536815Hn> implements PushBannerApi {
    public static final C20537115Hq Companion = new Object() { // from class: X.15Hq
    };
    public final Lazy helper$delegate;
    public boolean isCashType;
    public LottieAnimationView lottieLeft;
    public LottieAnimationView lottieRight;
    public DuxTextView pushCancelBtn;
    public DuxTextView pushConfirmBtn;
    public DuxTextView pushContent;
    public View pushGuideContainerNew;
    public View pushGuideContainerOld;
    public RemoteImageView pushIcon;
    public View pushRootContainer;
    public DuxTextView pushTitle;
    public DuxTextView txtSubTitle;
    public DuxTextView txtTitle;
    public Boolean useNewStyle;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cd9;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1709190uTC getHelper() {
        return (C1709190uTC) this.helper$delegate.getValue();
    }

    private final void initIconLottie() {
        String str;
        LottieAnimationView lottieAnimationViewFindLottieView = findLottieView();
        if (lottieAnimationViewFindLottieView != null) {
            lottieAnimationViewFindLottieView.setImageAssetsFolder("images");
            if (this.isCashType) {
                str = "im_push_hongbao.json";
            } else {
                str = "im_push_lingdang.json";
            }
            lottieAnimationViewFindLottieView.setAnimation(str);
        }
    }

    public final LottieAnimationView findLottieView() {
        LottieAnimationView lottieAnimationView = this.lottieLeft;
        if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) {
            return this.lottieLeft;
        }
        LottieAnimationView lottieAnimationView2 = this.lottieRight;
        if (lottieAnimationView2 != null && lottieAnimationView2.getVisibility() == 0) {
            return this.lottieRight;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C20536815Hn initialState() {
        if (C15HG.LIZ()) {
            return new C20536815Hn(true);
        }
        return new C20536815Hn(false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.PushBannerApi
    public boolean isShowing() {
        try {
            if (getMyView().getVisibility() != 0) {
                return false;
            }
            return true;
        } catch (UninitializedPropertyAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.ses8.tip.tab39", "issho5", "kotlin/UninitializedPropertyAccessException", ProfileManager.VERSION);
            return false;
        }
    }

    public final void playIconAnim() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C2431871(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C20536815Hn provideInitialState() {
        if (C15HG.LIZ()) {
            return new C20536815Hn(true);
        }
        return new C20536815Hn(false);
    }

    private final void initIconPosition() {
        int i;
        LottieAnimationView lottieAnimationView = this.lottieRight;
        int i2 = 8;
        if (lottieAnimationView != null) {
            if (C20536315Hi.LIZ() && 2 == ABManager.getInstance().getIntValue(true, "push_banner_opt_icon_position", 31744, 0)) {
                i = 0;
            } else {
                i = 8;
            }
            lottieAnimationView.setVisibility(i);
        }
        LottieAnimationView lottieAnimationView2 = this.lottieLeft;
        if (lottieAnimationView2 != null) {
            if (C20536315Hi.LIZ() && 1 == ABManager.getInstance().getIntValue(true, "push_banner_opt_icon_position", 31744, 0)) {
                i2 = 0;
            }
            lottieAnimationView2.setVisibility(i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C20536815Hn) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(427)), getLifecycleOwner(), new AObjectS151S0100000_13(this, 93));
    }

    private final void initViewsOpt() {
        this.pushGuideContainerNew = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u81);
        this.lottieLeft = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.p8m);
        this.lottieRight = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.p8p);
        this.txtTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._3og_res_0x7f0ac0a3);
        this.txtSubTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._3od_res_0x7f0ac0a0);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C20536815Hn) obj).c;
            }
        }).observe(getLifecycleOwner(), new C514990K1m(new ALambdaS926S0100000_42(this, 276)));
        RipsLiveDataDslKt.LIZJ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2.observeUIState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C20536815Hn) obj).b);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2.observeUIState.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C20536815Hn) obj).a);
            }
        }, (AnonymousClass5) new Function2<Boolean, Boolean, Pair<? extends Boolean, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2.observeUIState.5
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Boolean> invoke(Boolean bool, Boolean bool2) {
                return TuplesKt.to(Boolean.valueOf(bool.booleanValue()), Boolean.valueOf(bool2.booleanValue()));
            }
        }).observe(getLifecycleOwner(), new C514990K1m(new ALambdaS918S0100000_34(this, 847)));
        if (C20536315Hi.LIZ() && 1 == ABManager.getInstance().getIntValue(true, "push_banner_opt_icon_anim", 31744, 0)) {
            RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2.observeUIState.7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C20536815Hn) obj).d;
                }
            }).observe(getLifecycleOwner(), new C514990K1m(new ALambdaS926S0100000_42(this, 277)));
        }
    }

    private final void initViews() {
        View view;
        this.pushRootContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u8y);
        this.pushGuideContainerOld = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u80);
        this.pushIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u87);
        this.pushCancelBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u8i);
        this.pushConfirmBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u8l);
        this.pushTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u95);
        this.pushContent = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u8n);
        DuxTextView duxTextView = this.pushCancelBtn;
        if (duxTextView != null) {
            ViewExtensionKt.LIZJ(duxTextView, new ALambdaS926S0100000_42(this, 275));
        }
        if (C1865790yXm.LJIILJJIL() && (view = this.pushRootContainer) != null) {
            view.setBackgroundColor(0);
        }
    }

    private final void initInteract(BannerStruct bannerStruct) {
        View view = this.pushGuideContainerNew;
        if (view != null) {
            ViewExtensionKt.LIZJ(view, new ALambdaS515S0200000_42(this, bannerStruct, 55));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initViews();
        initViewsOpt();
        observeUIState();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2$playIconAnim$1", f = "TabPushBannerUIV2.kt", i = {}, l = {535}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2$playIconAnim$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2431871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431871(Continuation<? super C2431871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TabPushBannerUIV2.this.new C2431871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(600L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LottieAnimationView lottieAnimationViewFindLottieView = TabPushBannerUIV2.this.findLottieView();
            if (lottieAnimationViewFindLottieView != null) {
                TabPushBannerUIV2 tabPushBannerUIV2 = TabPushBannerUIV2.this;
                lottieAnimationViewFindLottieView.cancelAnimation();
                lottieAnimationViewFindLottieView.playAnimation();
                tabPushBannerUIV2.getLogic().markLottiePlay();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabPushBannerUIV2(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.helper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 913));
    }

    public final void doAfterDataChangedNew(BannerStruct bannerStruct) {
        String incentiveType;
        int i;
        String bannerTitle;
        View view = this.pushGuideContainerOld;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.pushGuideContainerNew;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        String bannerContent = null;
        if (bannerStruct != null) {
            incentiveType = bannerStruct.getIncentiveType();
        } else {
            incentiveType = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(incentiveType, "cash");
        this.isCashType = zAreEqual;
        if (zAreEqual) {
            i = R.drawable.im_bg_guide_notification_banner_cash;
        } else {
            i = R.drawable.im_bg_guide_notification_banner;
        }
        View view3 = this.pushGuideContainerNew;
        if (view3 != null) {
            view3.setBackground(ContextCompat.getDrawable(getMyView().getContext(), i));
        }
        DuxTextView duxTextView = this.txtTitle;
        if (duxTextView != null) {
            if (bannerStruct != null) {
                bannerTitle = bannerStruct.getBannerTitle();
            } else {
                bannerTitle = null;
            }
            duxTextView.setText(bannerTitle);
        }
        DuxTextView duxTextView2 = this.txtSubTitle;
        if (duxTextView2 != null) {
            if (bannerStruct != null) {
                bannerContent = bannerStruct.getBannerContent();
            }
            duxTextView2.setText(bannerContent);
        }
        initInteract(bannerStruct);
        initIconPosition();
        initIconLottie();
        getLogic().tryPlayAnim();
    }

    public final void doAfterDataChangeOld(BannerStruct bannerStruct) {
        String incentiveType;
        String bannerTitle;
        String rightBtnText;
        String leftBtnText;
        String iconUrl;
        RemoteImageView remoteImageView;
        String bannerContent = null;
        if (bannerStruct != null) {
            incentiveType = bannerStruct.getIncentiveType();
        } else {
            incentiveType = null;
        }
        if (Intrinsics.areEqual(incentiveType, "cash")) {
            RemoteImageView remoteImageView2 = this.pushIcon;
            if (remoteImageView2 != null) {
                remoteImageView2.setBackground(null);
            }
            DuxTextView duxTextView = this.pushConfirmBtn;
            if (duxTextView != null) {
                ViewExtensionKt.LIZJ(duxTextView, new ALambdaS515S0200000_42(this, bannerStruct, 54));
            }
        } else {
            RemoteImageView remoteImageView3 = this.pushIcon;
            if (remoteImageView3 != null) {
                Context context = getMyView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iLJI = ZoomUtils.LJI(context, 10);
                remoteImageView3.setPadding(iLJI, iLJI, iLJI, iLJI);
            }
            RemoteImageView remoteImageView4 = this.pushIcon;
            if (remoteImageView4 != null) {
                remoteImageView4.setBackground(ContextCompat.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_simple_pair_view_container_bg));
            }
            DuxTextView duxTextView2 = this.pushConfirmBtn;
            if (duxTextView2 != null) {
                ViewExtensionKt.LIZJ(duxTextView2, new ALambdaS926S0100000_42(this, 274));
            }
        }
        if (bannerStruct != null && (iconUrl = bannerStruct.getIconUrl()) != null && iconUrl.length() > 0 && (remoteImageView = this.pushIcon) != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ("cause_TabPushBannerUIV2");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = iconUrl;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
        DuxTextView duxTextView3 = this.pushCancelBtn;
        if (duxTextView3 != null) {
            if (bannerStruct != null) {
                leftBtnText = bannerStruct.getLeftBtnText();
            } else {
                leftBtnText = null;
            }
            duxTextView3.setText(leftBtnText);
        }
        DuxTextView duxTextView4 = this.pushConfirmBtn;
        if (duxTextView4 != null) {
            if (bannerStruct != null) {
                rightBtnText = bannerStruct.getRightBtnText();
            } else {
                rightBtnText = null;
            }
            duxTextView4.setText(rightBtnText);
        }
        DuxTextView duxTextView5 = this.pushTitle;
        if (duxTextView5 != null) {
            if (bannerStruct != null) {
                bannerTitle = bannerStruct.getBannerTitle();
            } else {
                bannerTitle = null;
            }
            duxTextView5.setText(bannerTitle);
        }
        DuxTextView duxTextView6 = this.pushContent;
        if (duxTextView6 != null) {
            if (bannerStruct != null) {
                bannerContent = bannerStruct.getBannerContent();
            }
            duxTextView6.setText(bannerContent);
        }
    }
}
