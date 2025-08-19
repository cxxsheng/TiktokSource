package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.AbstractC1864240yVH;
import X.C0FQE;
import X.C1707880uR5;
import X.C1714680uc3;
import X.C1726180uub;
import X.C1728470uyI;
import X.C1730050v0q;
import X.C1737790vDK;
import X.C1738320vEB;
import X.C1748700vUv;
import X.C1750190vXK;
import X.C1750350vXa;
import X.C1754050vdY;
import X.C1754210vdo;
import X.C1754270vdu;
import X.C1847050y3Y;
import X.C1854520yFb;
import X.C1862450ySO;
import X.C1864230yVG;
import X.C1865870yXu;
import X.C1865900yXx;
import X.C1865930yY0;
import X.C1865940yY1;
import X.C1865950yY2;
import X.C1865970yY4;
import X.C1865990yY6;
import X.C1866270yYY;
import X.C1866680yZD;
import X.C1866710yZG;
import X.C1E64;
import X.InterfaceC1703210uJY;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1862050yRk;
import X.InterfaceC1866060yYD;
import X.InterfaceC1866130yYK;
import X.InterfaceC1866310yYc;
import X.RunnableC1864260yVJ;
import X.RunnableC788370UpU;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.RipsLoggerImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ExpireDIPreloadRepository;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ImRipsInflaterProvider3;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.SnapBoostEnterConvUtil;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Setting;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS145S0110000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class MessagesFragment3 extends C1865950yY2 implements InterfaceC1866060yYD, C1E64, FragmentCompactApi, IBtmFragment, MessageTabEventObservableApi, InterfaceC1721500un3 {
    public static final /* synthetic */ int z = 0;
    public View e;
    public boolean h;
    public View j;
    public C1865940yY1 l;

    /* renamed from: m, reason: collision with root package name */
    public String f10748m;
    public final Function0<Unit> r;
    public final MutableLiveData<Object> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Object> f10749t;
    public final MutableLiveData<Object> u;
    public final MutableLiveData<Object> v;
    public final List<InterfaceC1866130yYK> w;
    public final MutableLiveData<C1866270yYY> x;
    public final Lazy y;
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public long k = 1;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 554));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(133));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(602));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 545));

    @Override // X.C1865950yY2, X.AbstractC1866010yY8
    public final String CV() {
        return "message_list";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/session/rips/MessagesFragment3";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MessagesFragment3";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean hiddenByChatRoomFragment() {
        return false;
    }

    @Override // X.InterfaceC1866060yYD
    public final void lI() {
        this.h = true;
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData getActivityResultEvent() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData getHiddenChangedLiveData() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi
    public final LiveData getOnMessageTabChange() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi
    public final LiveData getOnMessageTabClick() {
        return this.f10749t;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi
    public final LiveData getOnMessageTabClickFromOutside() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi
    public final LiveData getOnMessageTabDoubleClick() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final String getRealTag() {
        return "message_fragment3_real";
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.SessionList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData getVisibleChangedLiveData() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean isInPadMode() {
        return this.h;
    }

    public static final class PreloadHandler extends AbstractC1864240yVH {
        public static final PreloadHandler LJ = new PreloadHandler();

        public PreloadHandler() {
            super("MessagesFragment3");
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZLLL(Context activity) {
            C1865870yXu preloader = C1865870yXu.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(preloader, "preloader");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getPerfOpt().LJJJIL();
            int i = MessagesFragment3.z;
            C1865870yXu.LIZIZ(platformAbility.getBizSessionLegou().LJIIJ(AFLambdaS334S0000000_36.get$arr$(566)), activity, 1, "notice_page");
            DefaultMessageTabFlavorService.LJIJI().preloadView(activity);
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
            taskCollector.LIZ(new ALambdaS867S0100000_36(activity, 542));
        }

        @Override // X.AbstractC1864240yVH
        public final void LJ(Context activity, RunnableC1864260yVJ diCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(diCollector, "diCollector");
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(567);
            ((ArrayList) diCollector.b).add(new C1865900yXx(String.class, "familiar_config_content", aFLambdaS334S0000000_36));
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_362 = AFLambdaS334S0000000_36.get$arr$(568);
            ((ArrayList) diCollector.b).add(new C1865900yXx(Boolean.class, "is_im_reduction", aFLambdaS334S0000000_362));
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_363 = AFLambdaS334S0000000_36.get$arr$(569);
            ((ArrayList) diCollector.b).add(new C1865900yXx(Boolean.class, "can_show_old_push_guide", aFLambdaS334S0000000_363));
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_364 = AFLambdaS334S0000000_36.get$arr$(570);
            ((ArrayList) diCollector.b).add(new ExpireDIPreloadRepository(InterfaceC1866310yYc.class, aFLambdaS334S0000000_364));
        }
    }

    @Override // X.AbstractC1866010yY8
    public final boolean BV() {
        return IMModifyConLifeExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final View getRootView() {
        return requireView();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean getUserVisibleHintCompat() {
        return super.getUserVisibleHintCompat();
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(MessagesFragment3.class, "a1128.b4809", true, true);
        C1737790vDK.LIZ.LIZ();
    }

    @Override // X.InterfaceC1866060yYD
    public final void Ow() {
        this.u.setValue(new Object());
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.o.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 547), false);
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 549), false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 551), false);
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        return (FragmentActivity) this.y.getValue();
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        return (Context) this.y.getValue();
    }

    @Override // X.InterfaceC1866060yYD
    public final void rP() {
        this.f10749t.setValue(new Object());
    }

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        boolean zLIZ = C1847050y3Y.LIZ();
        if (!zLIZ) {
            List<Integer> list = ZoomUtils.LIZ;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ZoomUtils.LJIIL(fragmentActivityRequireActivity);
        }
        return zLIZ;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 552), false);
        SnapBoostEnterConvUtil.LIZLLL("snap_boost_im_enter_conv");
    }

    @Override // X.InterfaceC1866060yYD
    public final void pn() {
        this.v.setValue(new Object());
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        MessageListPerfMonitor.LIZJ = "tab_click";
    }

    public static void IV() {
        String str;
        if (C1748700vUv.LJIILL(C0FQE.LIZIZ().getRoleIds())) {
            if (EnterpriseModeManager.LIZJ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C1866710yZG.LJFF("show_service_msg_tab", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_multi_tab", str)));
        }
    }

    public final void NV() {
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onStop beigin", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        PlatformAbility.LIZIZ.getLegacy().LJJIJ();
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onStop end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("66");
    }

    public final void OV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Window window;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getBizSessionLegou().LIZIZ()) {
            FragmentActivity activity = getActivity();
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            if (activity != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.statusBarBackground)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
            }
        }
        platformAbility.getBizSessionLegou().LJIJI(this.r);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Iterator it = ((ArrayList) this.w).iterator();
        while (it.hasNext()) {
            ((InterfaceC1866130yYK) it.next()).unbind();
        }
        ((List) this.p.getValue()).clear();
    }

    public final void JV() {
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onPause begin", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        C1854520yFb.LIZIZ(new ALambdaS865S0100000_34(this, 907), false);
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 548), false);
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onPause end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("65");
    }

    public final void MV() {
        C1754210vdo c1754210vdo;
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("61");
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onStart begin", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        Map<String, C1754210vdo> map = MessageListPerfMonitor.LIZIZ;
        C1754210vdo c1754210vdo2 = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor));
        if (c1754210vdo2 != null && c1754210vdo2.LJIJJ == 0 && (c1754210vdo = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
            c1754210vdo.LJIJJ = System.currentTimeMillis();
        }
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onStart end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
    }

    public MessagesFragment3() {
        new CompositeDisposable();
        this.r = new ALambdaS835S0100000_4(this, 340);
        this.s = new MutableLiveData<>();
        this.f10749t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
        ArrayList arrayList = new ArrayList();
        C1866680yZD c1866680yZDLIZ = PlatformAbility.LIZIZ.getPullExtend().LIZ();
        if (c1866680yZDLIZ != null) {
            Intrinsics.checkNotNull(c1866680yZDLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.IPullExtendController");
            arrayList.add(c1866680yZDLIZ);
        }
        this.w = arrayList;
        this.x = new MutableLiveData<>();
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 543));
    }

    public final void KV() {
        Context contextRequireContext;
        String stringExtra;
        FragmentActivity activity;
        Intent intent;
        Intent intent2;
        C1754210vdo c1754210vdo;
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onResume begin", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        Map<String, C1754210vdo> map = MessageListPerfMonitor.LIZIZ;
        C1754210vdo c1754210vdo2 = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor));
        if (c1754210vdo2 != null && c1754210vdo2.LJIJJLI == 0 && (c1754210vdo = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
            c1754210vdo.LJIJJLI = System.currentTimeMillis();
        }
        RipsLoggerImpl.LJI = RipsLoggerImpl.Scene.SessionList;
        if (EnterpriseModeManager.LJFF && !EnterpriseModeManager.LJI) {
            Boolean value = EnterpriseModeManager.LIZ.getValue();
            if (value != null) {
                EnterpriseModeManager.LJIIIIZZ(value.booleanValue());
            }
            EnterpriseModeManager.LJI = true;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        if (enableContextProvider()) {
            contextRequireContext = (Context) this.y.getValue();
        } else {
            contextRequireContext = requireContext();
            Intrinsics.checkNotNull(contextRequireContext);
        }
        iChatRoomServiceLIZIZ.LJJIIJZLJL(contextRequireContext);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
            stringExtra = intent2.getStringExtra("from_friendship_fund");
        } else {
            stringExtra = null;
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, stringExtra) && (activity = getActivity()) != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("from_friendship_fund", "0");
        }
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 550), true);
        C1854520yFb.LIZ(new ALambdaS865S0100000_34(this, 908), false);
        C1854520yFb.LIZIZ(new ALambdaS865S0100000_34(this, 909), false);
        OV();
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onResume end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("64");
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        ViewGroup viewGroup;
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "MessageFragment_onDestroy begin", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        super.onDestroy();
        EventBusWrapper.unregister(this);
        MessageListPerfMonitor.LJIILL(this, false);
        C1864230yVG c1864230yVG = C1864230yVG.LIZ;
        IMLog.i("reset");
        C1864230yVG.LIZLLL = false;
        C1864230yVG.LIZJ = false;
        for (AbstractC1864240yVH abstractC1864240yVH : C1864230yVG.LIZIZ) {
            abstractC1864240yVH.LIZLLL = false;
            ((ArrayList) abstractC1864240yVH.LIZ.b).clear();
            ((ArrayList) abstractC1864240yVH.LIZIZ.b).clear();
        }
        ((LinkedHashMap) C1865870yXu.LIZIZ).clear();
        C1865870yXu.LIZJ = false;
        RipsLoggerImpl.LJI = null;
        getViewModelStore().clear();
        BaseSessionListLogic.Companion.getClass();
        SessionListUserActiveViewModel sessionListUserActiveViewModel = BaseSessionListLogic.userActiveVM;
        if (sessionListUserActiveViewModel != null) {
            sessionListUserActiveViewModel.Yk1();
        }
        BaseSessionListLogic.userActiveVM = null;
        View view = this.e;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.j = null;
        ((ArrayList) this.w).clear();
        C1754270vdu.LIZIZ().LLILZIL();
        C1865940yY1 c1865940yY1 = this.l;
        if (c1865940yY1 != null && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(c1865940yY1);
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "MessageFragment_onDestroy end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("67");
    }

    @Override // X.InterfaceC1866060yYD
    public final void HA(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.InterfaceC1866060yYD
    public final void lg(String messageTabName) {
        Intrinsics.checkNotNullParameter(messageTabName, "messageTabName");
        this.s.setValue(messageTabName);
    }

    @Override // X.InterfaceC1866060yYD
    public final void WC(boolean z2) {
        List list = (List) this.p.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    @Subscribe
    public final void onEvent(C1738320vEB fullChatRoomEvent) {
        Intrinsics.checkNotNullParameter(fullChatRoomEvent, "fullChatRoomEvent");
        C1854520yFb.LIZIZ(new ALambdaS559S0200000_34(fullChatRoomEvent, this, 85), false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final void registerPadOrientationChange(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.p.getValue()).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final void unregisterPadOrientationChange(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.p.getValue()).remove(listener);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(ChatRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1854520yFb.LIZIZ(new ALambdaS559S0200000_34(this, event, 86), false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1714680uc3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "event_send_success")) {
            this.f10748m = event.LIZIZ;
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 546), true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Context context = getContext();
        if (context != null && DefaultFlavorService.LIZIZ().LJJJJI(context) && C1754270vdu.LIZ().getProxy().getMainTheme() > 0) {
            context.setTheme(C1754270vdu.LIZ().getProxy().getMainTheme());
            LayoutInflater layoutInflaterCloneInContext = super.onGetLayoutInflater(bundle).cloneInContext(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
            return layoutInflaterCloneInContext;
        }
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
        return layoutInflaterOnGetLayoutInflater;
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "MessageFragment_onHiddenChanged", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode())), TuplesKt.to("hidden", Boolean.valueOf(z2))));
        super.onHiddenChanged(z2);
        ImConvPagePerfOpt1Setting.LIZ.getClass();
        if (ImConvPagePerfOpt1Setting.LIZ().LJI()) {
            if (z2) {
                View view = getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.u7w);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                C1707880uR5.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            } else {
                View view2 = getView();
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, com.ss.android.ugc.aweme.R.id.u7w)) != null) {
                    C1707880uR5.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
        }
        this.f.setValue(Boolean.valueOf(z2));
        C1854520yFb.LIZIZ(new ALambdaS145S0110000_34(this, z2, 5), true);
        if (!z2) {
            IV();
        }
        C1865930yY0 c1865930yY0 = (C1865930yY0) this.q.getValue();
        if (c1865930yY0 != null && !((Boolean) IMModifyConLifeExperiment.LIZJ.getValue()).booleanValue()) {
            IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHiddenChanged ");
            sb.append(z2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (z2) {
                c1865930yY0.LIZJ();
                c1865930yY0.LJFF = z2;
            } else {
                c1865930yY0.LJFF = z2;
                c1865930yY0.LIZIZ();
            }
        }
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        Integer numValueOf;
        Context applicationContext;
        Resources resources;
        Configuration configuration;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(topActivity, com.ss.android.ugc.aweme.R.color.__res_0x7f0610b5))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("hashCode", Integer.toHexString(hashCode()));
        pairArr[1] = TuplesKt.to("isNightMode", Boolean.valueOf(TiktokSkinHelper.isNightMode()));
        FragmentActivity activity = getActivity();
        if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            numValueOf = Integer.valueOf(configuration.uiMode);
        } else {
            numValueOf = null;
        }
        pairArr[2] = TuplesKt.to("resources.configuration.uiMode", numValueOf);
        pairArr[3] = TuplesKt.to("im_session_list_bg", str);
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onCreate begin", MapsKt__MapsKt.mapOf(pairArr));
        MessageListPerfMonitor.LJ++;
        MessageListPerfMonitor.LJIILL(this, true);
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        C1854520yFb.LIZIZ(new ALambdaS865S0100000_34(this, 906), false);
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0vCE
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                C1726180uub c1726180uub = ImConvPagePerfOpt1Exp.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("opt ");
                sb.append("idle start snapboot");
                IMLog.i(StringBuilderCache.release(sb));
                SnapBoostEnterConvUtil.LIZLLL("snap_boost_im_enter_conv");
                return false;
            }
        });
        if (!IMTabPercentTailOptExp.LIZ()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.READ_STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("req switch ");
            sb.append(((Boolean) IMSetReadStateExp.LIZ.getValue()).booleanValue());
            sb.append(' ');
            IMKevaConfig.Companion.getClass();
            sb.append(C1750190vXK.LIZ().getReadSwitchDirty());
            sb.append(' ');
            sb.append(C1754050vdY.LJ().LIZ.getInt("read_switch_status", 0));
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
            if (IMSetReadStateSettings.LIZ().LIZIZ()) {
                if (!IMSetReadStateExp.LIZ() && C1754050vdY.LJ().LIZ.getInt("read_switch_status", 0) == -1) {
                    C1750350vXa.LIZ();
                }
            } else {
                C1750350vXa.LIZ();
            }
        }
        SimpleDraweeView.enableLazySize(true);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (applicationContext = activity2.getApplicationContext()) != null) {
            PlatformAbility.LIZIZ.getFlowBiz().LJII(applicationContext);
        }
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onCreate end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        IV();
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("60");
        Keva.getRepo("ab_repo_cold_boot").storeLong("preload_im", System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1865970yY4 c1865970yY4;
        C1865970yY4 c1865970yY42;
        LifecycleRegistry lifecycleRegistry;
        C1754210vdo c1754210vdo;
        C1754210vdo c1754210vdo2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageFragment3.onViewCreated");
        sb.append(hashCode());
        NoticeSessionUtilsKt.LJI(StringBuilderCache.release(sb));
        FragmentActivity activity = getActivity();
        if (activity == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fragmentHash=");
            sb2.append(hashCode());
            sb2.append(", activity = null");
            ALog.i("MessageFragment3", StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fragmentHash=");
            sb3.append(hashCode());
            sb3.append(", activityHash=");
            sb3.append(activity.hashCode());
            sb3.append(", name=");
            sb3.append(Reflection.getOrCreateKotlinClass(activity.getClass()).getSimpleName());
            ALog.i("MessageFragment3", StringBuilderCache.release(sb3));
        }
        getRipsContext().clean();
        InterfaceC1728110uxi ripsContext = getRipsContext();
        InterfaceC1728110uxi ripsContext2 = getRipsContext();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ripsContext.LIZJ(new ImRipsInflaterProvider3(contextRequireContext, ripsContext2));
        View view2 = this.e;
        C1865970yY4 c1865970yY43 = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, com.ss.android.ugc.aweme.R.id.status_bar);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(requireContext());
        }
        View view3 = this.j;
        if (view3 != null) {
            view3.requestLayout();
        }
        C1864230yVG c1864230yVG = C1864230yVG.LIZ;
        C1865930yY0 c1865930yY0 = (C1865930yY0) this.q.getValue();
        if (c1865930yY0 != null) {
            c1865970yY4 = c1865930yY0.LIZJ;
        } else {
            c1865970yY4 = null;
        }
        C1864230yVG.LIZ(this, c1865970yY4);
        C1865930yY0 c1865930yY02 = (C1865930yY0) this.q.getValue();
        if (c1865930yY02 != null) {
            c1865970yY43 = c1865930yY02.LIZJ;
        }
        RipsDslKt.attach(this, c1865970yY43, new ALambdaS867S0100000_36(this, 553));
        PlatformAbility.LIZIZ.getCamera().LJIIIZ();
        DefaultMessageTabFlavorService.LJIJI().LJII();
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        Map<String, C1754210vdo> map = MessageListPerfMonitor.LIZIZ;
        C1754210vdo c1754210vdo3 = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor));
        if (c1754210vdo3 != null && c1754210vdo3.LJJ == 0 && (c1754210vdo2 = map.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
            c1754210vdo2.LJJ = System.currentTimeMillis();
        }
        Iterator it = ((ArrayList) this.w).iterator();
        while (it.hasNext()) {
            InterfaceC1866130yYK interfaceC1866130yYK = (InterfaceC1866130yYK) it.next();
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            interfaceC1866130yYK.LIZJ(viewRequireView, this);
        }
        MessageListPerfMonitor messageListPerfMonitor2 = MessageListPerfMonitor.LIZ;
        Map<String, C1754210vdo> map2 = MessageListPerfMonitor.LIZIZ;
        C1754210vdo c1754210vdo4 = map2.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor2));
        if (c1754210vdo4 != null && c1754210vdo4.LJJI == 0 && (c1754210vdo = map2.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor2))) != null) {
            c1754210vdo.LJJI = System.currentTimeMillis();
        }
        IMessageTabFlavorService iMessageTabFlavorServiceLJIJI = DefaultMessageTabFlavorService.LJIJI();
        getContext();
        iMessageTabFlavorServiceLJIJI.LIZJ(this.e, this.j);
        InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String enterMethod = MessageListPerfMonitor.LIZJ;
        interfaceC1703210uJYLIZ.getClass();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        SDKManager sDKManager = SDKManager.a;
        if (SDKManager.o.getOptions().msgTabEnterTime <= 0) {
            SDKManager.o.getOptions().msgTabEnterTime = jCurrentTimeMillis;
            SDKManager.o.getOptions().msgTabEnterMethod = enterMethod;
            SDKManager.o.tryTriggerMobEnterList();
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("63");
        C1865930yY0 c1865930yY03 = (C1865930yY0) this.q.getValue();
        if (c1865930yY03 != null && (c1865970yY42 = c1865930yY03.LIZJ) != null && (lifecycleRegistry = c1865970yY42.a) != null) {
            lifecycleRegistry.addObserver(new C1865990yY6(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        this.x.setValue(new C1866270yYY(i, i2, intent));
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0yY1, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onCreateView begin", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        FragmentActivity activity = getActivity();
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (activity == null) {
            return null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getPerfOpt().LJJJIL();
        InterfaceC1862050yRk bizSessionLegou = platformAbility.getBizSessionLegou();
        AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(566);
        View viewLIZ = C1865870yXu.LIZ(activity, bizSessionLegou.LJIIJ(aFLambdaS334S0000000_36), "notice_page");
        this.e = viewLIZ;
        if (viewLIZ == null) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, platformAbility.getBizSessionLegou().LJIIJ(aFLambdaS334S0000000_36), viewGroup, false);
        }
        C1862450ySO.LIZ = activity.getIntent().getStringExtra("jump_to_message_sub_tab");
        Lazy lazy = ImConvPagePerfOpt1Exp.LIZIZ;
        if (((C1726180uub) lazy.getValue()).LIZLLL()) {
            Task.call(new Callable() { // from class: X.0zR7
                @Override // java.util.concurrent.Callable
                public final Object call() throws SecurityException {
                    Field fieldExactField = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View")).exactField("mViewFlags", new Class[0]);
                    if (fieldExactField != null) {
                        try {
                            fieldExactField.setAccessible(true);
                        } catch (SecurityException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ex.ImConvPagePerfOpt1Exp$optSyncFrame$1", "cal", "java/lang/SecurityException", ProfileManager.VERSION);
                        }
                    }
                    ImConvPagePerfOpt1Exp.LIZJ = fieldExactField;
                    return Unit.INSTANCE;
                }
            });
        }
        if (((C1726180uub) lazy.getValue()).LIZLLL()) {
            View view = this.e;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._4qa_res_0x7f0ac73a);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != 0) {
                ?? r0 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0yY1
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentStopped(FragmentManager fm, Fragment f) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        super.onFragmentStopped(fm, f);
                        if (Intrinsics.areEqual(f.getClass(), C1754270vdu.LIZIZ().LLFII())) {
                            C1726180uub c1726180uub = ImConvPagePerfOpt1Exp.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("opt ");
                            sb.append("refresh helper");
                            IMLog.i(StringBuilderCache.release(sb));
                            View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (view2 != null && view2.getVisibility() == 0) {
                                View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                            } else {
                                View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                if (view4 != null) {
                                    view4.setVisibility(0);
                                }
                            }
                        }
                        C1726180uub c1726180uub2 = ImConvPagePerfOpt1Exp.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFragmentStopped ");
                        sb2.append(f);
                        String msg = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        IMLog iMLog = IMLog.LIZ;
                    }
                };
                this.l = r0;
                supportFragmentManager.registerFragmentLifecycleCallbacks(r0, false);
            }
        }
        IMLog2.LJIIJ(iMModuleTag, "MessageFragment_onCreateView end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("62");
        return this.e;
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
