package com.ss.android.ugc.aweme.enterprise.shop;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1329350kaY;
import X.C1343800kxr;
import X.C829400WYt;
import X.C965203jD;
import X.InterfaceC1329400kad;
import X.InterfaceC1329410kae;
import X.InterfaceC1343810kxs;
import X.InterfaceC1662260tFV;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import Y.AUListenerS209S0200000_2;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.gestureguide.GestureType;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.rifle.ab.EnterpriseLynxLoadAB;
import com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity;
import com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopRifleWrapperLayout;
import com.ss.android.ugc.aweme.enterprise.shop.model.ImageInfo;
import com.ss.android.ugc.aweme.enterprise.shop.model.VideoInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class EnterpriseShopActivity extends AmeSSActivity implements IPlayListener {
    public static final /* synthetic */ int l = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public ActivityResultListener b;
    public EnterpriseShopViewModel c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final ContextProviderFactory k;

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        IPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        IPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        IPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        IPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        IPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlaying(String str) {
        IPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final /* synthetic */ void onPreRenderReady(String str) {
        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        IPlayListener.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        IPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        IPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    public EnterpriseShopActivity() {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1329410kae.class, new InterfaceC1329410kae() { // from class: X.0kaa
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC1329410kae
            public final void LIZ(String eventName) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                switch (eventName.hashCode()) {
                    case -1612718730:
                        if (eventName.equals("lynxScrollToTop")) {
                            ((EnterpriseShopRifleWrapperLayout) this.LIZ._$_findCachedViewById(R.id.x88)).setLynxScrollToTopStatus(true);
                            break;
                        }
                        break;
                    case -1378365328:
                        if (eventName.equals("expandToFullScreen")) {
                            EnterpriseShopActivity enterpriseShopActivity = this.LIZ;
                            enterpriseShopActivity._$_findCachedViewById(R.id.apg).setVisibility(8);
                            enterpriseShopActivity._$_findCachedViewById(R.id.x9m).setVisibility(8);
                            ((EnterpriseShopRifleWrapperLayout) enterpriseShopActivity._$_findCachedViewById(R.id.x88)).setInHomepage(false);
                            break;
                        }
                        break;
                    case -1171262585:
                        if (eventName.equals("lynxScrollToNonTop")) {
                            ((EnterpriseShopRifleWrapperLayout) this.LIZ._$_findCachedViewById(R.id.x88)).setLynxScrollToTopStatus(false);
                            break;
                        }
                        break;
                    case 990601492:
                        if (eventName.equals("cancelInterceptBackPress")) {
                            this.LIZ.f = false;
                            break;
                        }
                        break;
                    case 1686619088:
                        if (eventName.equals("backToHomepage")) {
                            EnterpriseShopActivity enterpriseShopActivity2 = this.LIZ;
                            enterpriseShopActivity2._$_findCachedViewById(R.id.apg).setVisibility(0);
                            enterpriseShopActivity2._$_findCachedViewById(R.id.x9m).setVisibility(0);
                            ((EnterpriseShopRifleWrapperLayout) enterpriseShopActivity2._$_findCachedViewById(R.id.x88)).setInHomepage(true);
                            break;
                        }
                        break;
                    case 1753899258:
                        if (eventName.equals("interceptBackPress")) {
                            this.LIZ.f = true;
                            break;
                        }
                        break;
                }
            }
        });
        this.k = contextProviderFactory;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.d) {
            ((ImageView) _$_findCachedViewById(R.id.ntr)).setVisibility(0);
            InterfaceC1662260tFV interfaceC1662260tFV = C1343800kxr.LIZ;
            if (interfaceC1662260tFV != null) {
                interfaceC1662260tFV.pause();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 8192);
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.f) {
            ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).LIZ("onBackPressed");
        } else if (this.d && ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).f == 2) {
            X3(1, true);
        } else {
            Y3("clue_store_exit", true);
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        MutableLiveData<ImageInfo> mutableLiveData;
        MutableLiveData<VideoInfo> mutableLiveData2;
        super.onDestroy();
        EnterpriseShopViewModel enterpriseShopViewModel = this.c;
        if (enterpriseShopViewModel != null && (mutableLiveData2 = enterpriseShopViewModel.b) != null) {
            mutableLiveData2.removeObservers(this);
        }
        EnterpriseShopViewModel enterpriseShopViewModel2 = this.c;
        if (enterpriseShopViewModel2 != null && (mutableLiveData = enterpriseShopViewModel2.c) != null) {
            mutableLiveData.removeObservers(this);
        }
        ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).c = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.sho1.EnterpriseShopActivity", "com_ss_android_ugc_aweme_enterprise_shop_EnterpriseShopActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.en.sho1.EnterpriseShopActivity", "com_ss_android_ugc_aweme_enterprise_shop_EnterpriseShopActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompleted(String str) {
        IPlayListener.CC.$default$onPlayCompleted(this, str);
        ((ImageView) _$_findCachedViewById(R.id.ntr)).setVisibility(0);
        ((ImageView) _$_findCachedViewById(R.id.hss)).setVisibility(0);
        _$_findCachedViewById(R.id.hsr).setVisibility(4);
        Y3("clue_storehomepage_video_over", false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        MutableLiveData<ImageInfo> mutableLiveData;
        MutableLiveData<VideoInfo> mutableLiveData2;
        String name = EnterpriseShopActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0107);
        int i = C1329350kaY.LIZIZ;
        C1329350kaY.LJFF = System.currentTimeMillis();
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("sec_to_uid")) == null) {
            stringExtra = "";
        }
        this.g = C1329350kaY.LIZJ;
        this.h = C1329350kaY.LIZ();
        this.i = C1329350kaY.LIZIZ(this);
        EnterpriseShopViewModel enterpriseShopViewModel = (EnterpriseShopViewModel) new ViewModelProvider(this).get(EnterpriseShopViewModel.class);
        this.c = enterpriseShopViewModel;
        if (enterpriseShopViewModel != null && (mutableLiveData2 = enterpriseShopViewModel.b) != null) {
            mutableLiveData2.observe(this, new AObjectS165S0100000_28(this, 43));
        }
        EnterpriseShopViewModel enterpriseShopViewModel2 = this.c;
        if (enterpriseShopViewModel2 != null && (mutableLiveData = enterpriseShopViewModel2.c) != null) {
            mutableLiveData.observe(this, new AObjectS165S0100000_28(this, 44));
        }
        EnterpriseShopViewModel enterpriseShopViewModel3 = this.c;
        if (enterpriseShopViewModel3 != null) {
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) enterpriseShopViewModel3.e.getValue(), null, null, new EnterpriseShopViewModel$requestShopBackground$1(enterpriseShopViewModel3, stringExtra, null), 3, null);
        }
        final EnterpriseShopRifleWrapperLayout enterpriseShopRifleWrapperLayout = (EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88);
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("lynx_url")) != null) {
            str = stringExtra2;
        }
        ContextProviderFactory contextProviderFactory = this.k;
        InterfaceC1329400kad interfaceC1329400kad = new InterfaceC1329400kad() { // from class: X.0kab
            @Override // X.InterfaceC1329400kad
            public final int LIZ() {
                return this.LIZ._$_findCachedViewById(R.id.apg).getHeight();
            }
        };
        enterpriseShopRifleWrapperLayout.getClass();
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerViewStubStrategy() { // from class: X.0kaZ
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStubStrategy
            public final ViewStub getViewStub() {
                EnterpriseShopRifleWrapperLayout enterpriseShopRifleWrapperLayout2 = enterpriseShopRifleWrapperLayout;
                if (enterpriseShopRifleWrapperLayout2.a == null) {
                    enterpriseShopRifleWrapperLayout2.a = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) enterpriseShopRifleWrapperLayout2.a).get(Integer.valueOf(R.id.hsq));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(enterpriseShopRifleWrapperLayout2, R.id.hsq);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        enterpriseShopRifleWrapperLayout2.a.put(Integer.valueOf(R.id.hsq), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                }
                return (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        });
        Bundle bundle2 = new Bundle();
        int iIntValue = ((Number) EnterpriseLynxLoadAB.LIZ.getValue()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            if (iIntValue == 5) {
                                bundle2.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                            }
                        } else {
                            bundle2.putInt("thread_strategy", ThreadStrategyForRendering.MULTI_THREADS.id());
                        }
                    } else {
                        bundle2.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                        bundle2.putBoolean("create_view_async", true);
                        bundle2.putBoolean("read_res_info_in_main", false);
                        bundle2.putBoolean("render_temp_in_main", false);
                    }
                } else {
                    bundle2.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                    bundle2.putBoolean("create_view_async", true);
                }
            } else {
                bundle2.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
            }
        } else {
            bundle2.putInt("thread_strategy", ThreadStrategyForRendering.ALL_ON_UI.id());
        }
        rifleLoaderBuilderWith.params(bundle2);
        rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kaX
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - jCurrentTimeMillis2);
                eventMapBuilderNewBuilder.appendParam("is_success", ProfileManager.VERSION);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("clue_store_load_lynx_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopRifleWrapperLayout", "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopRifleWrapperLayout$initLynxView$2", "onLoadUriSuccess", "(Landroid/net/Uri;Lcom/bytedance/ies/bullet/service/base/IKitViewService;)V", "0");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                String str2 = enterpriseShopRifleWrapperLayout.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadLynxView error, ");
                sb.append(e.getMessage());
                ALog.e(str2, StringBuilderCache.release(sb));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - jCurrentTimeMillis2);
                eventMapBuilderNewBuilder.appendParam("is_success", "0");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("clue_store_load_lynx_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopRifleWrapperLayout", "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopRifleWrapperLayout$initLynxView$2", "onLoadFail", "(Landroid/net/Uri;Ljava/lang/Throwable;)V", "0");
            }
        });
        if (contextProviderFactory == null) {
            rifleLoaderBuilderWith.getClass();
        } else {
            rifleLoaderBuilderWith.LJ = contextProviderFactory;
        }
        enterpriseShopRifleWrapperLayout.c = rifleLoaderBuilderWith.load();
        enterpriseShopRifleWrapperLayout.d = interfaceC1329400kad;
        C829400WYt c829400WYt = C829400WYt.LIZ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.x9m);
        AppCompatImageView appCompatImageView = (AppCompatImageView) _$_findCachedViewById(R.id.iv_back);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) _$_findCachedViewById(R.id.ka__res_0x7f0a4648);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) _$_findCachedViewById(R.id.kcj);
        c829400WYt.getClass();
        C829400WYt.LIZ(view_$_findCachedViewById, appCompatImageView, appCompatImageView2, appCompatImageView3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 1982));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ka__res_0x7f0a4648), new ACListenerS40S0100000_2(this, 1983));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.kcj), new ACListenerS40S0100000_2(this, 1984));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clue_store_load_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity", "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity", "com_ss_android_ugc_aweme_enterprise_shop_EnterpriseShopActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        int i;
        InterfaceC1343810kxs playState;
        InterfaceC1343810kxs playState2;
        if (this.e) {
            return super.onTouchEvent(motionEvent);
        }
        int i2 = this.i;
        int i3 = this.h;
        int i4 = (i2 - i3) / 3;
        int i5 = this.g;
        int i6 = i5 + ((i3 - i5) / 2);
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).setTouchEventStartY(motionEvent.getY());
                ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).setCurrentVideoHeight(_$_findCachedViewById(R.id.apg).getHeight());
                ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).setHasAlreadyActionDown(true);
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    if (((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).getHasAlreadyActionDown()) {
                        float y = motionEvent.getY() - ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).getTouchEventStartY();
                        int currentVideoHeight = ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).getCurrentVideoHeight() + ((int) y);
                        if (!C1329350kaY.LIZJ(y)) {
                            int i7 = this.g;
                            if (currentVideoHeight <= this.j && i7 <= currentVideoHeight) {
                                View view_$_findCachedViewById = _$_findCachedViewById(R.id.apg);
                                ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.apg).getLayoutParams();
                                layoutParams.height = currentVideoHeight;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
                                if (currentVideoHeight < i6) {
                                    C829400WYt c829400WYt = C829400WYt.LIZ;
                                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.x9m);
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) _$_findCachedViewById(R.id.iv_back);
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) _$_findCachedViewById(R.id.ka__res_0x7f0a4648);
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) _$_findCachedViewById(R.id.kcj);
                                    c829400WYt.getClass();
                                    C829400WYt.LIZIZ(view_$_findCachedViewById2, appCompatImageView, appCompatImageView2, appCompatImageView3, currentVideoHeight, i6);
                                } else {
                                    C829400WYt c829400WYt2 = C829400WYt.LIZ;
                                    View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.x9m);
                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) _$_findCachedViewById(R.id.iv_back);
                                    AppCompatImageView appCompatImageView5 = (AppCompatImageView) _$_findCachedViewById(R.id.ka__res_0x7f0a4648);
                                    AppCompatImageView appCompatImageView6 = (AppCompatImageView) _$_findCachedViewById(R.id.kcj);
                                    c829400WYt2.getClass();
                                    C829400WYt.LIZ(view_$_findCachedViewById3, appCompatImageView4, appCompatImageView5, appCompatImageView6);
                                }
                            }
                        }
                    }
                } else if (numValueOf.intValue() == 1) {
                    ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).setHasAlreadyActionDown(false);
                    int i8 = C1329350kaY.LIZIZ;
                    if (C1329350kaY.LIZJ(motionEvent.getY() - ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).getTouchEventStartY()) && motionEvent.getY() <= ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).getCurrentVideoHeight()) {
                        ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 117);
                        if (C1343800kxr.LIZIZ != null) {
                            InterfaceC1662260tFV interfaceC1662260tFV = C1343800kxr.LIZ;
                            if (interfaceC1662260tFV != null && (playState2 = interfaceC1662260tFV.getPlayState()) != null && playState2.isPlaying()) {
                                InterfaceC1662260tFV interfaceC1662260tFV2 = C1343800kxr.LIZ;
                                if (interfaceC1662260tFV2 != null) {
                                    interfaceC1662260tFV2.pause();
                                }
                                aLambdaS904S0100000_20.invoke(Boolean.FALSE);
                            } else {
                                aLambdaS904S0100000_20.invoke(Boolean.TRUE);
                                InterfaceC1662260tFV interfaceC1662260tFV3 = C1343800kxr.LIZ;
                                if (interfaceC1662260tFV3 != null && (playState = interfaceC1662260tFV3.getPlayState()) != null && playState.isPaused()) {
                                    InterfaceC1662260tFV interfaceC1662260tFV4 = C1343800kxr.LIZ;
                                    if (interfaceC1662260tFV4 != null) {
                                        interfaceC1662260tFV4.resume();
                                    }
                                } else {
                                    InterfaceC1662260tFV interfaceC1662260tFV5 = C1343800kxr.LIZ;
                                    if (interfaceC1662260tFV5 != null) {
                                        interfaceC1662260tFV5.LIZ(C1343800kxr.LIZ());
                                    }
                                }
                            }
                        }
                    } else {
                        int height = _$_findCachedViewById(R.id.apg).getHeight();
                        if (((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).getTouchEventStartY() < motionEvent.getY()) {
                            i = this.h;
                        } else {
                            i = this.h;
                            i4 *= 2;
                        }
                        int i9 = i + i4;
                        if (height < i6) {
                            X3(3, true);
                        } else if (height < i9) {
                            X3(1, true);
                        } else {
                            X3(2, true);
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        Y3("clue_storehomepage_video_play", false);
    }

    public static void Y3(String str, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("clue_log_extra", C1329350kaY.LJI);
        if (z) {
            eventMapBuilderNewBuilder.appendParam("stay_time", System.currentTimeMillis() - C1329350kaY.LJFF);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity", "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity", "sendMobEvent", "(Ljava/lang/String;Z)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EnterpriseShopActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(int i, boolean z) {
        int iLIZ;
        int i2 = _$_findCachedViewById(R.id.apg).getLayoutParams().height;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    iLIZ = C1329350kaY.LIZ();
                } else {
                    iLIZ = C1329350kaY.LIZJ;
                }
            } else {
                iLIZ = C1329350kaY.LIZIZ(this);
            }
        } else {
            iLIZ = C1329350kaY.LIZ();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, iLIZ);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0200000_2(valueAnimatorOfInt, this, 7));
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.start();
        ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).setCurrentStatus(i);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).LIZ("showBottomBar");
                    ((ImageView) _$_findCachedViewById(R.id.ntr)).setVisibility(0);
                    InterfaceC1662260tFV interfaceC1662260tFV = C1343800kxr.LIZ;
                    if (interfaceC1662260tFV != null) {
                        interfaceC1662260tFV.pause();
                    }
                    C829400WYt c829400WYt = C829400WYt.LIZ;
                    View view_$_findCachedViewById = _$_findCachedViewById(R.id.x9m);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) _$_findCachedViewById(R.id.iv_back);
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) _$_findCachedViewById(R.id.ka__res_0x7f0a4648);
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) _$_findCachedViewById(R.id.kcj);
                    c829400WYt.getClass();
                    C829400WYt.LIZIZ(view_$_findCachedViewById, appCompatImageView, appCompatImageView2, appCompatImageView3, 0, 0);
                    return;
                }
                return;
            }
            if (z) {
                Keva repo = Keva.getRepo("repo_enterprise_shop_guide");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("guide_up");
                sb.append(AccountProxyService.userService().getCurUserId());
                if (!repo.getBoolean(StringBuilderCache.release(sb), false)) {
                    ViewGroup containerView = (ViewGroup) _$_findCachedViewById(R.id.hsk);
                    Intrinsics.checkNotNullParameter(containerView, "containerView");
                    GestureType gestureType = GestureType.SwipeUp;
                    String string = containerView.getContext().getResources().getString(R.string.__res_0x7f112be0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C965203jD.LIZ(containerView, gestureType, string);
                    Keva repo2 = Keva.getRepo("repo_enterprise_shop_guide");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("guide_up");
                    sb2.append(AccountProxyService.userService().getCurUserId());
                    repo2.storeBoolean(StringBuilderCache.release(sb2), true);
                }
            }
            ((ImageView) _$_findCachedViewById(R.id.nty)).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.ntx)).setVisibility(0);
            C829400WYt c829400WYt2 = C829400WYt.LIZ;
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.x9m);
            AppCompatImageView appCompatImageView4 = (AppCompatImageView) _$_findCachedViewById(R.id.iv_back);
            AppCompatImageView appCompatImageView5 = (AppCompatImageView) _$_findCachedViewById(R.id.ka__res_0x7f0a4648);
            AppCompatImageView appCompatImageView6 = (AppCompatImageView) _$_findCachedViewById(R.id.kcj);
            c829400WYt2.getClass();
            C829400WYt.LIZ(view_$_findCachedViewById2, appCompatImageView4, appCompatImageView5, appCompatImageView6);
            ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).LIZ("hideBottomBar");
            return;
        }
        ((ImageView) _$_findCachedViewById(R.id.ntx)).setVisibility(8);
        ((ImageView) _$_findCachedViewById(R.id.nty)).setVisibility(0);
        C829400WYt c829400WYt3 = C829400WYt.LIZ;
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.x9m);
        AppCompatImageView appCompatImageView7 = (AppCompatImageView) _$_findCachedViewById(R.id.iv_back);
        AppCompatImageView appCompatImageView8 = (AppCompatImageView) _$_findCachedViewById(R.id.ka__res_0x7f0a4648);
        AppCompatImageView appCompatImageView9 = (AppCompatImageView) _$_findCachedViewById(R.id.kcj);
        c829400WYt3.getClass();
        C829400WYt.LIZ(view_$_findCachedViewById3, appCompatImageView7, appCompatImageView8, appCompatImageView9);
        ((EnterpriseShopRifleWrapperLayout) _$_findCachedViewById(R.id.x88)).LIZ("showBottomBar");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("EnterpriseShopActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.b;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
