package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1856790yJG;
import X.C1856800yJH;
import X.C2275808p7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS173S0100000_36;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.duoshan.IDuoshanBizAbility;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.duoshan.abtest.DuoshanNoticePushBannerStyleExp;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerUI;
import com.ss.android.ugc.aweme.im.sdk.setting.DuoshanNoticePushGuideSettings;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicPriorityLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class DuoshanNoticePushBannerUI extends AbsCacheInitStateRipsUI<DuoshanNoticePushBannerLogic, DuoShanNoticePushBannerState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1856790yJG Companion;
    public static final IMModuleTag TAG;
    public final ReadOnlyProperty appBarLayoutApi$delegate;
    public final Lazy imFlavorService$delegate;
    public DuxImageView ivClose;
    public DuxImageView ivInfo;
    public View rootContainView;
    public DuxTextView tvDescHint;
    public DuxTextView tvMessage;
    public DuxTextView tvOpenSetting;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsCacheInitStateRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return getNoticePushBannerLayoutResource();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsCacheInitStateRipsUI
    public DuoShanNoticePushBannerState noCacheInitialState() {
        return new DuoShanNoticePushBannerState(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final AppBarLayoutApi getAppBarLayoutApi() {
        return (AppBarLayoutApi) this.appBarLayoutApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final IIMFlavorService getImFlavorService() {
        return (IIMFlavorService) this.imFlavorService$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yJG] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuoshanNoticePushBannerUI.class, "appBarLayoutApi", "getAppBarLayoutApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/AppBarLayoutApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0yJG
        };
        TAG = IMModuleTag.DUOSHAN_PUSH;
    }

    private final int getNoticePushBannerLayoutResource() {
        getImFlavorService().LJJIIZI();
        int iIntValue = ((Number) DuoshanNoticePushBannerStyleExp.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return R.layout.__res_0x7f0d1cd7;
            }
            return R.layout.__res_0x7f0d1cd8;
        }
        return R.layout.__res_0x7f0d1cd6;
    }

    private final void tryLoadBannerIcon() {
        String strLIZIZ = DuoshanNoticePushGuideSettings.LIZ().LIZIZ();
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) strLIZIZ).loadBitmap(new DummyImageLoadListener() { // from class: X.0yJF
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    IMLog2.LJIIJ(DuoshanNoticePushBannerUI.TAG, "load banner icon success", null);
                    DuxImageView duxImageView = this.a.ivInfo;
                    if (duxImageView != null) {
                        duxImageView.setImageBitmap(bitmap);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    DuxImageView duxImageView = this.a.ivInfo;
                    if (duxImageView != null) {
                        duxImageView.setImageResource(R.drawable.im_ic_notice_push_banner_bell);
                    }
                    if (th != null) {
                        IMLog2.LIZLLL(DuoshanNoticePushBannerUI.TAG, "load banner icon failed", th);
                    } else {
                        IMLog2.LIZJ(DuoshanNoticePushBannerUI.TAG, "load banner icon failed, null throwable");
                    }
                }
            });
            return;
        }
        DuxImageView duxImageView = this.ivInfo;
        if (duxImageView == null) {
            return;
        }
        duxImageView.setImageResource(R.drawable.im_ic_notice_push_banner_bell);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsCacheInitStateRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        IMExtKt.LJIIJ(RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DuoShanNoticePushBannerState) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(425)), getLifecycleOwner(), new AObjectS173S0100000_36(this, 49));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onForcePushUIHideEvent(C1856800yJH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((BasicPriorityLogic) getLogic()).performHide();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoshanNoticePushBannerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.appBarLayoutApi$delegate = getInjectionAware().LJI(this, AppBarLayoutApi.class, null);
        this.imFlavorService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(592));
    }

    private final void applyBannerStyleExp(View view) {
        View view2;
        View view3;
        getImFlavorService().LJJIIZI();
        int iIntValue = ((Number) DuoshanNoticePushBannerStyleExp.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                view.requestLayout();
                if (PlatformAbility.LIZIZ.getApplication().isNightMode() && (view3 = this.rootContainView) != null) {
                    view3.setBackgroundResource(R.drawable.im_bg_high_priority_cell_ripple_new_v1);
                    return;
                }
                return;
            }
            tryLoadBannerIcon();
            view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            view.requestLayout();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getApplication().isNightMode() && (view2 = this.rootContainView) != null) {
                view2.setBackgroundResource(R.drawable.im_bg_high_priority_cell_ripple_new_v1);
            }
            DuxTextView duxTextView = this.tvOpenSetting;
            if (duxTextView == null) {
                return;
            }
            platformAbility.getDuoshanBiz().LIZ(duxTextView, IDuoshanBizAbility.DuoshanViewBgSizeProxy.SMALL);
            platformAbility.getDuoshanBiz().LIZIZ(8, duxTextView);
            return;
        }
        tryLoadBannerIcon();
        view.requestLayout();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gn7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 69, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            PlatformAbility.LIZIZ.getDuoshanBiz().LIZIZ(16, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        view.requestLayout();
        DuxTextView duxTextView2 = this.tvOpenSetting;
        if (duxTextView2 == null) {
            return;
        }
        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
        platformAbility2.getDuoshanBiz().LIZ(duxTextView2, IDuoshanBizAbility.DuoshanViewBgSizeProxy.SMALL);
        platformAbility2.getDuoshanBiz().LIZIZ(8, duxTextView2);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.rootContainView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.gn6);
        this.tvMessage = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.xpe);
        this.tvDescHint = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._14j_res_0x7f0ab68e);
        this.tvOpenSetting = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._2tk_res_0x7f0abb21);
        this.ivClose = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.iv_close);
        this.ivInfo = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.js9);
        DuxTextView duxTextView = this.tvMessage;
        if (duxTextView != null) {
            duxTextView.setText(DuoshanNoticePushGuideSettings.LIZ().LIZJ());
        }
        DuxTextView duxTextView2 = this.tvDescHint;
        if (duxTextView2 != null) {
            duxTextView2.setText(DuoshanNoticePushGuideSettings.LIZ().LIZ());
        }
        DuxTextView duxTextView3 = this.tvOpenSetting;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS42S0100000_4(this, 370));
        }
        applyBannerStyleExp(myView);
        DefaultIMOpenPushService.LJIILIIL().LIZ();
        DuxImageView duxImageView = this.ivClose;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS42S0100000_4(this, 371));
        }
        DuxImageView duxImageView2 = this.ivClose;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(8);
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DuoShanNoticePushBannerState) obj).a);
            }
        }).observe(getLifecycleOwner(), new C2275808p7(new ALambdaS509S0200000_36(myView, this, 55)));
        EventBusWrapper.register(this);
    }
}
