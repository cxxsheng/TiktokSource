package com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite;

import X.C0XNL;
import X.C1361190lPu;
import X.C1369710lde;
import X.C1369720ldf;
import X.C1825480xUl;
import X.C1825490xUm;
import X.C1826370xWC;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430840GoB;
import X.InterfaceC1826720xWl;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FavoriteGenericEffectTabView extends C1825480xUl {
    public final FavoriteGenericEffectViewModel LIZ;
    public final LifecycleOwner LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C1825480xUl, com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView
    public final /* bridge */ /* synthetic */ C1369710lde LIZ(FragmentActivity fragmentActivity, GenericEffectCategoryModel genericEffectCategoryModel, TabLayout tabLayout, Function0 function0) {
        return LIZ(fragmentActivity, genericEffectCategoryModel, tabLayout, function0);
    }

    @Override // X.C1825480xUl, com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView
    public final InterfaceC1826720xWl<Fragment> LIZIZ(int i, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        FavoriteGenericEffectViewModel viewModel = this.LIZ;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C1825490xUm c1825490xUm = new C1825490xUm();
        c1825490xUm.EV(i, requiredDependency, optionalDependency, null);
        c1825490xUm.A = viewModel;
        return c1825490xUm;
    }

    @Override // X.C1825480xUl
    /* renamed from: LIZLLL */
    public final C1369710lde LIZ(final FragmentActivity activity, GenericEffectCategoryModel model, TabLayout tabLayout, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(activity);
        c1369710ldeLIZ.setText(activity.getString(R.string.__res_0x7f118616));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710ldeLIZ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectTabView$tabView$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, FavoriteGenericEffectTabView$tabView$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZ(FavoriteGenericEffectTabView$tabView$1$1 favoriteGenericEffectTabView$tabView$1$1, View view) {
                boolean zIsLogin;
                T t2;
                T t3;
                InterfaceC497690JWy accountService;
                FragmentActivity fragmentActivity = activity;
                FavoriteGenericEffectTabView favoriteGenericEffectTabView = this;
                Function0<Unit> function0 = onClick;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                String simpleName = null;
                if (!zIsLogin) {
                    C430840GoB c430840GoB = new C430840GoB();
                    c430840GoB.LIZ.putString("login_title", fragmentActivity.getString(R.string.__res_0x7f112f3b));
                    CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LIZLLL(c420420GTt, fragmentActivity, "", "click_favorite_prop", c430840GoB.LIZ), new ALambdaS840S0100000_9(favoriteGenericEffectTabView, 463));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                c420420GTt.LIZJ = t2;
                if (zIsLogin) {
                    function0.invoke();
                    t3 = Unit.INSTANCE;
                } else {
                    t3 = 0;
                }
                c420420GTt.LIZIZ = t3;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(favoriteGenericEffectTabView$tabView$1$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.pa.fav3.FavoriteGenericEffectTabView$tabView$1$1", "com_ss_android_ugc_aweme_tools_infini_effect_panel_favorite_FavoriteGenericEffectTabView$tabView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1361190lPu c1361190lPu = (C1361190lPu) this.LIZJ.getValue();
        c1361190lPu.getClass();
        if (c1361190lPu.e == null) {
            c1361190lPu.e = tabLayout;
            c1361190lPu.c.invoke().observe(c1361190lPu.a, c1361190lPu);
        }
        return c1369710ldeLIZ;
    }

    public FavoriteGenericEffectTabView(AppCompatActivity activity, GenericEffectDependency$Required requiredDependency, C1826370xWC stickerViewConfigure, FavoriteGenericEffectViewModel viewModel, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = viewModel;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(activity, this, requiredDependency, 24));
    }
}
