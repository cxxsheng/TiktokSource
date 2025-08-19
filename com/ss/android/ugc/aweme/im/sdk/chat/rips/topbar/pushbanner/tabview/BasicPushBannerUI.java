package com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview;

import X.C1709190uTC;
import X.C1709240uTH;
import X.C2288708rC;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public abstract class BasicPushBannerUI extends RipsUI<BasicPushBannerLogic, C1709240uTH> implements PushBannerApi {
    public final Lazy animatorHelper$delegate;
    public View dividerView;
    public boolean hasShow;
    public RemoteImageView pushIcon;
    public TextView pushTextView;

    public abstract float getBarHeight();

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ce3;
    }

    public void onBannerShowFirst() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View getDividerView() {
        return this.dividerView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709240uTH initialState() {
        return new C1709240uTH(false, false, null, null);
    }

    public final C1709190uTC getAnimatorHelper() {
        return (C1709190uTC) this.animatorHelper$delegate.getValue();
    }

    public final void onBannerShow() {
        if (!this.hasShow) {
            this.hasShow = true;
            onBannerShowFirst();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.PushBannerApi
    public boolean isShowing() {
        try {
            if (!this.hasShow) {
                return false;
            }
            if (getMyView().getVisibility() != 0) {
                return false;
            }
            return true;
        } catch (UninitializedPropertyAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.top2.pus53.tab60.bas245", "issho5", "kotlin/UninitializedPropertyAccessException", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709240uTH) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(405)).observe(getLifecycleOwner(), new C2288708rC(new ALambdaS918S0100000_34(this, 826)));
    }

    public final void setDividerView(View view) {
        this.dividerView = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPushBannerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.animatorHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.pushTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.u8__res_0x7f0a8b0d);
        this.pushIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.u87);
        this.dividerView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.u85);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS42S0100000_4(this, 358));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1709240uTH) obj).d;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288708rC(new ALambdaS918S0100000_34(this, 827)));
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1709240uTH) obj).e;
            }
        }), AFLambdaS356S0000000_4.get$arr$(368)).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288708rC(new ALambdaS897S0100000_13(this, 509)));
        RipsLiveDataDslKt.LIZJ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI.onViewCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709240uTH) obj).b);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709240uTH) obj).c);
            }
        }, (AnonymousClass9) new Function2<Boolean, Boolean, Pair<? extends Boolean, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI.onViewCreated.9
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Boolean> invoke(Boolean bool, Boolean bool2) {
                return TuplesKt.to(Boolean.valueOf(bool.booleanValue()), Boolean.valueOf(bool2.booleanValue()));
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288708rC(new ALambdaS507S0200000_34(this, myView, 107)));
    }
}
