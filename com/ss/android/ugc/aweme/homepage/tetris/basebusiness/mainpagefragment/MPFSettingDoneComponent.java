package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1277010jE8;
import X.C1294810jgq;
import X.C2065907wM;
import X.C788130Up6;
import X.C800620VMb;
import X.C818850VxY;
import X.InterfaceC1313920kBf;
import X.InterfaceC1313930kBg;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFSettingDoneComponent;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.specact.legacy.FestivalSetting;
import com.ss.android.ugc.aweme.specact.legacy.IFestivalSetting;
import com.ss.android.ugc.aweme.specact.minePopup.INinePatchIconBubbleManager;
import com.ss.android.ugc.aweme.specact.minePopup.NinePatchIconBubbleSpi;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MPFSettingDoneComponent extends BaseComponent<ViewModel> implements InterfaceC1313920kBf {
    public static final /* synthetic */ Collection e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 297));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 292));
    public InterfaceC1313930kBg c;
    public boolean d;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFSettingDoneComponent";
    }

    @Override // X.InterfaceC1313920kBf
    public final void pl() {
        InterfaceC1313930kBg interfaceC1313930kBg = this.c;
        if (interfaceC1313930kBg != null) {
            Intrinsics.checkNotNull(interfaceC1313930kBg);
            interfaceC1313930kBg.LIZIZ();
        }
    }

    public final void LLFZ() {
        if (!Lego.INSTANCE.isColdBoot()) {
            return;
        }
        if (AccountProxyService.userService().isLogin() && this.d) {
            return;
        }
        this.d = true;
        MiraPluginInternalServiceImpl.LJIIL().LJIIJ(false);
    }

    @Subscribe(sticky = true)
    public final void onSettingSyncDone(C1294810jgq c1294810jgq) {
        Worker.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFSettingDoneComponent.onSettingSyncDone.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                final MPFSettingDoneComponent mPFSettingDoneComponent = MPFSettingDoneComponent.this;
                mPFSettingDoneComponent.getClass();
                Runnable runnable = new Runnable() { // from class: X.0kFl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IFestivalSetting iFestivalSettingLIZIZ;
                        View viewLJIIJ;
                        INinePatchIconBubbleManager iNinePatchIconBubbleManagerLIZIZ;
                        try {
                            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFestivalSetting.class, false);
                            if (serviceFromMap != null) {
                                iFestivalSettingLIZIZ = (IFestivalSetting) serviceFromMap;
                            } else {
                                iFestivalSettingLIZIZ = FestivalSetting.LIZIZ();
                            }
                            UgAwemeActivitySetting ugAwemeActivitySettingLIZ = iFestivalSettingLIZIZ.LIZ();
                            if (((AbstractC21633419ej) mPFSettingDoneComponent.a.getValue()).isCurrentPager("page_feed") && !TextUtils.equals("USER", ((AbstractC2209641BTj) mPFSettingDoneComponent.b.getValue()).sc()) && (viewLJIIJ = C2209831BUc.LJIIJ("USER")) != null) {
                                MPFSettingDoneComponent mPFSettingDoneComponent2 = mPFSettingDoneComponent;
                                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(INinePatchIconBubbleManager.class, false);
                                if (serviceFromMap2 != null) {
                                    iNinePatchIconBubbleManagerLIZIZ = (INinePatchIconBubbleManager) serviceFromMap2;
                                } else {
                                    iNinePatchIconBubbleManagerLIZIZ = NinePatchIconBubbleSpi.LIZIZ();
                                }
                                mPFSettingDoneComponent2.c = iNinePatchIconBubbleManagerLIZIZ.LIZ(viewLJIIJ, mPFSettingDoneComponent.getActivity(), ugAwemeActivitySettingLIZ);
                                InterfaceC1313930kBg interfaceC1313930kBg = mPFSettingDoneComponent.c;
                                if (interfaceC1313930kBg != null) {
                                    interfaceC1313930kBg.LIZ(Boolean.valueOf(AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity));
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tet.bas8.mai8.MPFSettingDoneComponent$tryShowFissionPopupWindow$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                };
                Fragment fragment = mPFSettingDoneComponent.getFragment();
                if (fragment != null && (view = fragment.getView()) != null) {
                    TimonTransmit.android_view_View_postDelayed(view, runnable, 4000L);
                }
                if (NunkiOptAB.LIZ()) {
                    ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(MPFSettingDoneComponent.this, 293);
                    Nunki nunki = C818850VxY.LIZ;
                    if (nunki.LJIIIIZZ && nunki.LJII) {
                        if (!C800620VMb.LIZ()) {
                            aLambdaS859S0100000_28.invoke();
                            return;
                        } else {
                            C1277010jE8.LIZLLL(aLambdaS859S0100000_28, new ALambdaS209S1100000_33("enable_plugin_fetch_degrade", aLambdaS859S0100000_28, 21));
                            return;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nunki is not working!!!hasInit:");
                    sb.append(nunki.LJII);
                    NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                    aLambdaS859S0100000_28.invoke();
                    return;
                }
                ALambdaS859S0100000_28 aLambdaS859S0100000_282 = new ALambdaS859S0100000_28(MPFSettingDoneComponent.this, 294);
                long jLIZ = C2065907wM.LIZ("enable_plugin_fetch_degrade");
                if (jLIZ > 0) {
                    BizDegradeStrategy.LIZIZ(jLIZ, "enable_plugin_fetch_degrade", aLambdaS859S0100000_282);
                } else {
                    BizDegradeStrategy.LIZJ("enable_plugin_fetch_degrade", aLambdaS859S0100000_282);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC1313920kBf.class, this, activity);
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
