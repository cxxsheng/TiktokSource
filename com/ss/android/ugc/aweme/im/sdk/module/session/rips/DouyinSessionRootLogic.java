package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.C1736950vBy;
import X.C1754270vdu;
import X.C1854520yFb;
import X.C1866270yYY;
import X.C1866460yYr;
import X.C1881470yx4;
import X.C318810CUy;
import X.C579310Mh4;
import X.InterfaceC1866310yYc;
import X.InterfaceC2371409Av;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.SkylightInteractiveFragment;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.DouyinSessionRootLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public class DouyinSessionRootLogic extends SessionRootLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1866460yYr Companion;
    public boolean benchmarkOnDoing;
    public final Fragment fragment;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public boolean fromResumeFlag;
    public final Handler mHandler;
    public final InterfaceC1866310yYc newsPresenter;
    public final ReadOnlyProperty sessionListLogicApi$delegate;

    private final SessionListLogicApi getSessionListLogicApi() {
        return (SessionListLogicApi) this.sessionListLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void startBenchmark() {
        if (PlatformAbility.LIZIZ.getAvTools().LJJIJIL()) {
            this.benchmarkOnDoing = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        getInjectionAware().get(Activity.class, null);
        c1736950vByLIZJ.getClass();
        this.newsPresenter.unRegister();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        Worker.postMain(new Runnable() { // from class: X.0yYf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1861440yQl awemeNotice = platformAbility.getAwemeNotice();
                platformAbility.getSocialNotice().LJJLIIIJJI();
                awemeNotice.LJJIIJZLJL(0, platformAbility.getSocialNotice().LJLJLJ());
            }
        }, 1000);
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 538), true);
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 539), true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 540), true);
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 541), true);
    }

    public final void stopBenchmark() {
        if (this.benchmarkOnDoing && PlatformAbility.LIZIZ.getAvTools().stopBenchmark()) {
            this.benchmarkOnDoing = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yYr] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DouyinSessionRootLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DouyinSessionRootLogic.class, "sessionListLogicApi", "getSessionListLogicApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0yYr
        };
    }

    private final boolean isSameActivityAndChatRoomVisible() {
        Fragment fragmentFindFragmentByTag = ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
        if (fragmentFindFragmentByTag != null && C1754270vdu.LIZIZ().LJJLL(fragmentFindFragmentByTag)) {
            return fragmentFindFragmentByTag.isVisible();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        IMLog.i("ImLog_Perf", "DouyinSessionRootLogic on create start");
        C1754270vdu.LIZIZ().LJJLIIIJLLLLLLLZ();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getLegacy().LJIL();
        platformAbility.getRelation().LJJJLIIL((String) getInjectionAware().get(String.class, "relationUniqueKey"));
        IMLog.i("ImLog_Perf", "DouyinSessionRootLogic on create end");
        EventBusWrapper.register(this);
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881470yx4(new ALambdaS920S0100000_36(this, 281)));
        }
        InterfaceC2371409Av interfaceC2371409Av = new InterfaceC2371409Av() { // from class: X.0yYZ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C1866270yYY c1866270yYY = (C1866270yYY) obj;
                String stringExtra = null;
                if (c1866270yYY.LIZ == 20) {
                    int i = IMSongGroupLiveViewModel.d;
                    C504980JkT.LIZ((FragmentActivity) this.a.getInjectionAware().get(FragmentActivity.class, null)).Zk1();
                    return;
                }
                C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                Activity activity = (Activity) this.a.getInjectionAware().get(Activity.class, null);
                c1736950vByLIZJ.getClass();
                ActivityResultCaller activityResultCallerLIZJ = C1736950vBy.LIZJ(activity);
                if (activityResultCallerLIZJ instanceof InterfaceC1738450vEO) {
                    ((InterfaceC1738450vEO) activityResultCallerLIZJ).onActivityResult(c1866270yYY.LIZ, c1866270yYY.LIZIZ, c1866270yYY.LIZJ);
                    return;
                }
                Message message = LightCameraInteractiveHelper.LIZ;
                Intent intent = c1866270yYY.LIZJ;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("im_entrance");
                }
                LightCameraInteractiveHelper.LJIIL(stringExtra);
                int i2 = c1866270yYY.LIZ;
                if (i2 == 6) {
                    if (c1866270yYY.LIZIZ != 7 || c1866270yYY.LIZJ == null) {
                        return;
                    }
                    DouyinSessionRootLogic douyinSessionRootLogic = this.a;
                    Intrinsics.checkNotNull(c1866270yYY);
                    douyinSessionRootLogic.applyMediaRecordResult(c1866270yYY);
                    return;
                }
                if (i2 != 1101 || c1866270yYY.LIZIZ != 1001 || c1866270yYY.LIZJ == null) {
                    return;
                }
                DouyinSessionRootLogic douyinSessionRootLogic2 = this.a;
                Intrinsics.checkNotNull(c1866270yYY);
                douyinSessionRootLogic2.applyPFPResult(c1866270yYY);
            }
        };
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 535), true);
        C1854520yFb.LIZIZ(new ALambdaS561S0200000_36(this, (DouyinSessionRootLogic) interfaceC2371409Av, (InterfaceC2371409Av<C1866270yYY>) 104), false);
        C1854520yFb.LIZ(new ALambdaS561S0200000_36(this, (DouyinSessionRootLogic) interfaceC2371409Av, (InterfaceC2371409Av<C1866270yYY>) 105), false);
        this.newsPresenter.register();
    }

    public final void applyPFPResult(C1866270yYY c1866270yYY) {
        String stringExtra;
        Intent intent = c1866270yYY.LIZJ;
        if (intent != null && (stringExtra = intent.getStringExtra("conversation_id")) != null) {
            getSessionListLogicApi().openConversation(stringExtra);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImShootEvent(C318810CUy openChatPageEvent) {
        Intrinsics.checkNotNullParameter(openChatPageEvent, "openChatPageEvent");
        String str = openChatPageEvent.LIZ;
        if (str != null) {
            getSessionListLogicApi().openConversation(str);
        }
    }

    public void onHiddenChanged(boolean z) {
        if (z) {
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 536), true);
            BtmSDK.INSTANCE.onPageHide((Object) this.fragment, (Boolean) null);
            return;
        }
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 537), true);
        PlatformAbility.LIZIZ.getLegacy().LJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Fragment fragment = this.fragment;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Object) fragment, (Boolean) null, pageShowParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DouyinSessionRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.sessionListLogicApi$delegate = getInjectionAware().LJIIIZ(this, SessionListLogicApi.class, null);
        this.fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        this.newsPresenter = (InterfaceC1866310yYc) getInjectionAware().get(InterfaceC1866310yYc.class, null);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DouyinSessionRootLogic_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public final void applyMediaRecordResult(C1866270yYY c1866270yYY) {
        final Intent intent;
        final String stringExtra;
        if (isSameActivityAndChatRoomVisible() || tryDispatchToInteractivePanel(c1866270yYY.LIZ, c1866270yYY.LIZIZ, c1866270yYY.LIZJ) || (intent = c1866270yYY.LIZJ) == null || (stringExtra = intent.getStringExtra("conversation_id")) == null) {
            return;
        }
        if (!Intrinsics.areEqual("cell_shortcut", intent.getStringExtra("shoot_way"))) {
            this.mHandler.postDelayed(new Runnable() { // from class: X.0uxq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent2 = intent;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(stringExtra);
                    sb.append("_camera");
                    C1744080vNT.LJIIIZ(intent2, StringBuilderCache.release(sb), LinkScene.UPLOAD);
                    C1754270vdu.LIZIZ().LJLLILLLL(stringExtra, intent, null, "im_shoot_upload", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("send_from_share", ProfileManager.VERSION)), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("send_from_share", ProfileManager.VERSION)));
                }
            }, 1000L);
        }
        getSessionListLogicApi().openConversation(stringExtra);
    }

    private final boolean tryDispatchToInteractivePanel(int i, int i2, Intent intent) {
        Fragment fragmentFindFragmentByTag = ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).getSupportFragmentManager().findFragmentByTag("quick_interactive");
        if ((fragmentFindFragmentByTag instanceof SkylightInteractiveFragment) && fragmentFindFragmentByTag.isVisible()) {
            fragmentFindFragmentByTag.onActivityResult(i, i2, intent);
            return true;
        }
        return false;
    }
}
