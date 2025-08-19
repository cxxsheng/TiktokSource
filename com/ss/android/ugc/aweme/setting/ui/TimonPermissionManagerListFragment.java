package com.ss.android.ugc.aweme.setting.ui;

import X.AbstractC817160Vup;
import X.C00EQ;
import X.C06R4;
import X.C0HDC;
import X.C0WGI;
import X.C0WGJ;
import X.C0XNL;
import X.C826580WNx;
import X.InterfaceC817150Vuo;
import Y.AObjectS158S0100000_20;
import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem;
import com.bytedance.timon.permission_keeper.utils.PermissionEventReporter;
import com.bytedance.timonbase.TimonIgnoreToken;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment;
import com.ss.android.ugc.aweme.setting.ui.TimonScenePermissionManageActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class TimonPermissionManagerListFragment extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public static boolean A;
    public static String w;
    public static String x;
    public static boolean y;
    public static final boolean z = C00EQ.LIZ;
    public Map<Integer, View> c = new LinkedHashMap();
    public String d;
    public final String e;
    public final String f;
    public IPermissionKeeperBusinessService g;
    public final String h;
    public final String j;
    public final String k;
    public RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f12314m;
    public RelativeLayout n;
    public RelativeLayout o;
    public TimonScenePermissionManageActivity p;
    public final String[] q;
    public final String[] r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f12315t;
    public C826580WNx u;
    public boolean v;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/TimonPermissionManagerListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimonPermissionManagerListFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void wV() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimonPermissionManagerListFragment_checkFineLocation");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment$checkFineLocation$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TimonPermissionManagerListFragment timonPermissionManagerListFragment = this.a;
                boolean z2 = false;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{timonPermissionManagerListFragment.k, timonPermissionManagerListFragment.h, timonPermissionManagerListFragment.j});
                TimonPermissionManagerListFragment timonPermissionManagerListFragment2 = this.a;
                if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                    Iterator it = listListOf.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (timonPermissionManagerListFragment2.AV((String) it.next())) {
                            z2 = true;
                            break;
                        }
                    }
                }
                Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this.a, 699));
                if (z2 && ((Boolean) lazy.getValue()).booleanValue()) {
                    CommonItemView commonItemView = (CommonItemView) this.a._$_findCachedViewById(R.id.l_f_res_0x7f0a52dd);
                    if (commonItemView != null) {
                        commonItemView.setDesc("开启精确位置权限，以便我们精准地为你推荐附近的内容、服务等相关信息，或供你在内容发布、查询、添加地点时选择准确的位置。");
                        return;
                    }
                    return;
                }
                CommonItemView commonItemView2 = (CommonItemView) this.a._$_findCachedViewById(R.id.l_f_res_0x7f0a52dd);
                if (commonItemView2 == null) {
                    return;
                }
                commonItemView2.setDesc(null);
            }
        });
    }

    public TimonPermissionManagerListFragment() {
        new CompositeDisposable();
        this.e = "permission_type";
        this.f = "scene_id";
        this.h = "scene_publish";
        this.j = "scene_shopping";
        this.k = "scene_main";
        this.q = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        this.r = new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
        this.f12315t = "";
        this.v = true;
    }

    public final void CV() throws Resources.NotFoundException {
        String str;
        String str2 = x;
        if (str2 == null || str2.length() == 0 || (str = x) == null) {
            str = "scene_main";
        }
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026220546", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
        C0HDC c0hdc = C0HDC.LIZIZ;
        TimonScenePermissionManageActivity timonScenePermissionManageActivity = this.p;
        c0hdc.getClass();
        C0HDC.LJFF(timonScenePermissionManageActivity);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        super.onDestroy();
        if (A) {
            A = false;
            String str2 = this.d;
            if (str2 != null) {
                if (Intrinsics.areEqual(this.f12315t, "lead_dialog")) {
                    str = w;
                } else {
                    str = x;
                }
                if (str != null && SceneStore.LIZIZ.LIZ(str, str2) == 0) {
                    Lazy lazy = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(new ALambdaS196S1100000_20(str, this, 11));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        String str;
        super.onResume();
        boolean z2 = false;
        this.v = false;
        wV();
        boolean z3 = z;
        if (z3 && A) {
            A = false;
            String str2 = this.d;
            if (str2 != null && (str = x) != null) {
                GV(str2, str);
            }
        }
        if (this.s) {
            this.s = false;
            if (z3) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                String str3 = this.d;
                Intrinsics.checkNotNull(str3);
                String str4 = x;
                Intrinsics.checkNotNull(str4);
                EV(fragmentActivityRequireActivity, str3, str4);
                return;
            }
            if (PermissionKeeperBusinessService.LIZ().LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION") == 0) {
                z2 = true;
            }
            String str5 = x;
            if (str5 == null) {
                return;
            }
            int iHashCode = str5.hashCode();
            if (iHashCode != -773844900) {
                if (iHashCode != 142534587) {
                    if (iHashCode != 2080382348 || !str5.equals("scene_main")) {
                        return;
                    }
                    if (!z2 && AV(this.k) && (relativeLayout3 = this.l) != null) {
                        Intrinsics.checkNotNull(relativeLayout3);
                        FV(relativeLayout3);
                        return;
                    }
                    RelativeLayout relativeLayout4 = this.f12314m;
                    if (relativeLayout4 == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(relativeLayout4);
                    FV(relativeLayout4);
                    return;
                }
                if (!str5.equals("scene_shopping")) {
                    return;
                }
                if (!z2 && AV(this.j) && (relativeLayout2 = this.l) != null) {
                    Intrinsics.checkNotNull(relativeLayout2);
                    FV(relativeLayout2);
                    return;
                }
                RelativeLayout relativeLayout5 = this.o;
                if (relativeLayout5 == null) {
                    return;
                }
                Intrinsics.checkNotNull(relativeLayout5);
                FV(relativeLayout5);
                return;
            }
            if (!str5.equals("scene_publish")) {
                return;
            }
            if (!z2 && AV(this.h) && (relativeLayout = this.l) != null) {
                Intrinsics.checkNotNull(relativeLayout);
                FV(relativeLayout);
                return;
            }
            RelativeLayout relativeLayout6 = this.n;
            if (relativeLayout6 == null) {
                return;
            }
            Intrinsics.checkNotNull(relativeLayout6);
            FV(relativeLayout6);
        }
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        TimonScenePermissionManageActivity timonScenePermissionManageActivity = this.p;
        if (timonScenePermissionManageActivity != null) {
            timonScenePermissionManageActivity.onBackPressed();
        }
    }

    public final void FV(final RelativeLayout relativeLayout) {
        TimonTransmit.android_view_View_postDelayed(relativeLayout, new Runnable() { // from class: X.06Vl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
                valueAnimatorOfInt.setDuration(500L);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                final TimonPermissionManagerListFragment timonPermissionManagerListFragment = this.a;
                final RelativeLayout relativeLayout2 = relativeLayout;
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.06Vm
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (timonPermissionManagerListFragment.getContext() == null) {
                            return;
                        }
                        relativeLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(timonPermissionManagerListFragment.getResources(), R.color.__res_0x7f06002e));
                        Drawable background = relativeLayout2.getBackground();
                        if (background != null) {
                            background.setAlpha(0);
                        }
                    }
                });
                valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(relativeLayout, 45));
                valueAnimatorOfInt.start();
            }
        }, 220L);
        TimonTransmit.android_view_View_postDelayed(relativeLayout, new Runnable() { // from class: X.06Vo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
                valueAnimatorOfInt.setDuration(500L);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                final TimonPermissionManagerListFragment timonPermissionManagerListFragment = this.a;
                final RelativeLayout relativeLayout2 = relativeLayout;
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.06Vn
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (timonPermissionManagerListFragment.getContext() == null) {
                            return;
                        }
                        relativeLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(timonPermissionManagerListFragment.getResources(), R.color.transparent));
                        Drawable background = relativeLayout2.getBackground();
                        if (background != null) {
                            background.setAlpha(255);
                        }
                    }
                });
                valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(relativeLayout, 46));
                valueAnimatorOfInt.start();
            }
        }, 1720L);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            xV(this, view);
        } else {
            OperateMonitor.onClick(view, TimonPermissionManagerListFragment.class.getName());
            xV(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final boolean AV(String str) {
        CommonItemView commonItemView;
        if (Intrinsics.areEqual(str, this.k)) {
            CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mel);
            if (commonItemView2 == null) {
                return false;
            }
            return commonItemView2.LJIIIZ();
        }
        if (Intrinsics.areEqual(str, this.h)) {
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.mej);
            if (commonItemView3 == null) {
                return false;
            }
            return commonItemView3.LJIIIZ();
        }
        if (!Intrinsics.areEqual(str, this.j) || (commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mek)) == null) {
            return false;
        }
        return commonItemView.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.d = arguments.getString(this.e);
            String string = arguments.getString(this.f);
            x = string;
            w = string;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.setting.ui.TimonScenePermissionManageActivity");
        this.p = (TimonScenePermissionManageActivity) fragmentActivityRequireActivity;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.u = (C826580WNx) new ViewModelProvider(fragmentActivityRequireActivity2).get(C826580WNx.class);
    }

    public final void BV(int i, String str) {
        boolean z2 = !((CommonItemView) _$_findCachedViewById(i)).LJIIIZ();
        for (String str2 : this.q) {
            vV(str2, str, z2);
        }
    }

    public final boolean GV(String str, String str2) {
        String str3 = C0WGJ.LIZ;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (fragmentActivityRequireActivity.checkSelfPermission(str) != 0 || str2.length() <= 0) {
            return false;
        }
        PermissionKeeperManager.LJ(str2, str, true, true);
        C826580WNx c826580WNx = this.u;
        if (c826580WNx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c826580WNx = null;
        }
        c826580WNx.refresh();
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS196S1100000_20(str2, this, 12));
        return true;
    }

    public final void uV(String str, boolean z2) {
        if (AV(str) != z2) {
            if (Intrinsics.areEqual(str, this.k)) {
                ((CommonItemView) _$_findCachedViewById(R.id.mel)).setChecked(z2);
            } else if (Intrinsics.areEqual(str, this.h)) {
                ((CommonItemView) _$_findCachedViewById(R.id.mej)).setChecked(z2);
            } else if (Intrinsics.areEqual(str, this.j)) {
                ((CommonItemView) _$_findCachedViewById(R.id.mek)).setChecked(z2);
            }
            for (String str2 : this.q) {
                vV(str2, str, z2);
            }
        }
    }

    public static void xV(TimonPermissionManagerListFragment timonPermissionManagerListFragment, View view) throws Resources.NotFoundException {
        Integer numValueOf;
        timonPermissionManagerListFragment.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.l_f_res_0x7f0a52dd) {
                timonPermissionManagerListFragment.CV();
            } else if (numValueOf.intValue() == R.id.mel) {
                timonPermissionManagerListFragment.BV(R.id.mel, timonPermissionManagerListFragment.k);
            } else if (numValueOf.intValue() == R.id.mej) {
                timonPermissionManagerListFragment.BV(R.id.mej, timonPermissionManagerListFragment.h);
            } else if (numValueOf.intValue() == R.id.mek) {
                timonPermissionManagerListFragment.BV(R.id.mek, timonPermissionManagerListFragment.j);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(timonPermissionManagerListFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.TimonPermissionManagerListFragment", "com_ss_android_ugc_aweme_setting_ui_TimonPermissionManagerListFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            abstractC817160Vup.setTitle(R.string.__res_0x7f117e24);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById2 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById2) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l_f_res_0x7f0a52dd);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, this);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.mel);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, this);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.mej);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.mek);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, this);
        }
        wV();
        if (bundle != null) {
            this.f12315t = "recreate";
        } else {
            String str2 = this.d;
            if (str2 != null && str2.length() != 0 && (str = x) != null && str.length() != 0) {
                this.f12315t = "lead_dialog";
                this.s = true;
            } else {
                this.f12315t = "setting_page";
            }
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS851S0100000_20(this, 700));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void EV(androidx.fragment.app.FragmentActivity r6, final java.lang.String r7, final java.lang.String r8) {
        /*
            r5 = this;
            r4 = 1
            com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment.A = r4
            boolean r0 = com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment.y
            if (r0 != 0) goto L42
            com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment.y = r4
            java.lang.String r0 = X.C0WGJ.LIZ
            androidx.fragment.app.FragmentActivity r0 = r5.requireActivity()
            java.lang.String r3 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.String r2 = "android.permission.ACCESS_COARSE_LOCATION"
            int r0 = r0.checkSelfPermission(r2)
            if (r0 != 0) goto L4c
            androidx.fragment.app.FragmentActivity r1 = r5.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = r1.checkSelfPermission(r0)
            if (r0 == 0) goto L4c
        L2b:
            com.bytedance.timon.permission.ui.PermissionRetainDialog r3 = new com.bytedance.timon.permission.ui.PermissionRetainDialog
            if (r4 == 0) goto L43
            java.lang.String r0 = "精确位置"
            java.lang.String[] r2 = new java.lang.String[]{r0}
            java.lang.String r1 = "开启精确位置权限，以便我们精准地为你推荐附近的内容、服务等相关信息，或供你在内容发布、查询、添加地点时选择准确的位置。"
        L37:
            X.0WNy r0 = new X.0WNy
            r0.<init>()
            r3.<init>(r6, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r3)
        L42:
            return
        L43:
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r1 = com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil.LIZIZ(r7, r8)
            goto L37
        L4c:
            r4 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment.EV(androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String):void");
    }

    public final void zV(String str, String str2, boolean z2) {
        int i;
        if (z2) {
            i = 0;
        } else {
            i = -1;
        }
        if (Intrinsics.areEqual(str, this.k) && z2 && PermissionKeeperBusinessService.LIZ().LJJIZ(this.h, "android.permission.ACCESS_COARSE_LOCATION") == -1) {
            DmtToast.makeNegativeToast(this.p, getString(R.string.__res_0x7f117dba)).show();
        }
        PermissionKeeperManager.LJ(str, str2, z2, true);
        PermissionKeeperManager.LIZLLL(i, "SceneManageDialog", str, str2);
        C826580WNx c826580WNx = this.u;
        if (c826580WNx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c826580WNx = null;
        }
        c826580WNx.refresh();
        wV();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32ef, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.g = PermissionKeeperBusinessService.LIZ();
        this.l = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_f_res_0x7f0a52dd);
        this.f12314m = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mel);
        this.n = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mej);
        this.o = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mek);
        C826580WNx c826580WNx = this.u;
        C826580WNx c826580WNx2 = null;
        if (c826580WNx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c826580WNx = null;
        }
        c826580WNx.d.observe(getViewLifecycleOwner(), new AObjectS158S0100000_20(this, 95));
        C826580WNx c826580WNx3 = this.u;
        if (c826580WNx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c826580WNx3 = null;
        }
        c826580WNx3.e.observe(getViewLifecycleOwner(), new AObjectS158S0100000_20(this, 96));
        C826580WNx c826580WNx4 = this.u;
        if (c826580WNx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c826580WNx4 = null;
        }
        c826580WNx4.f.observe(getViewLifecycleOwner(), new AObjectS158S0100000_20(this, 97));
        C826580WNx c826580WNx5 = this.u;
        if (c826580WNx5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c826580WNx2 = c826580WNx5;
        }
        c826580WNx2.refresh();
        wV();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void vV(final String permission, final String sceneId, boolean z2) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        if (this.v) {
            return;
        }
        x = sceneId;
        PermissionEventReporter.LIZIZ("toggle", permission, sceneId, z2);
        if (z2) {
            String str = C0WGJ.LIZ;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (fragmentActivityRequireActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                final TimonScenePermissionManageActivity timonScenePermissionManageActivity = this.p;
                if (timonScenePermissionManageActivity != null) {
                    C06R4 c06r4 = new C06R4() { // from class: X.0WGK
                        @Override // X.C06R4
                        public final void onDenied() {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "TimonPermissionManagerListFragment$checkChange$1_onDenied");
                            final TimonPermissionManagerListFragment timonPermissionManagerListFragment = this.LIZ;
                            final String str2 = sceneId;
                            transmitHandler.post(new Runnable() { // from class: X.0WGL
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    timonPermissionManagerListFragment.uV(str2, false);
                                }
                            });
                            TimonPermissionManagerListFragment timonPermissionManagerListFragment2 = this.LIZ;
                            if (timonPermissionManagerListFragment2.p != null) {
                                for (String permission2 : timonPermissionManagerListFragment2.r) {
                                    TimonScenePermissionManageActivity activity = timonPermissionManagerListFragment2.p;
                                    Intrinsics.checkNotNull(activity);
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    Intrinsics.checkNotNullParameter(permission2, "permission");
                                    if (!activity.shouldShowRequestPermissionRationale(permission2)) {
                                        TimonPermissionManagerListFragment timonPermissionManagerListFragment3 = this.LIZ;
                                        TimonScenePermissionManageActivity timonScenePermissionManageActivity2 = timonPermissionManagerListFragment3.p;
                                        Intrinsics.checkNotNull(timonScenePermissionManageActivity2);
                                        timonPermissionManagerListFragment3.EV(timonScenePermissionManageActivity2, permission, sceneId);
                                        return;
                                    }
                                }
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
                        @Override // X.C06R4
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onGranted() {
                            /*
                                r14 = this;
                                com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment r0 = r14.LIZ
                                com.ss.android.ugc.aweme.setting.ui.TimonScenePermissionManageActivity r10 = r0.p
                                r5 = 0
                                r3 = 1
                                if (r10 == 0) goto L6b
                                java.lang.String r2 = r2
                                r1 = 102608(0x190d0, float:1.43784E-40)
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10)
                                if (r0 != 0) goto L66
                                java.lang.Object[] r11 = new java.lang.Object[r3]
                                r11[r5] = r2
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10, r11)
                                if (r0 != 0) goto L66
                                com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r6.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r0 = "(Ljava/lang/String;)I"
                                r13.<init>(r5, r0)
                                r4 = -1222435300(0xffffffffb7231e1c, float:-9.7225675E-6)
                                java.lang.String r1 = java.lang.String.valueOf(r4)
                                java.lang.String r0 = "auto_cert_"
                                java.lang.String r0 = r0.concat(r1)
                                r13.proxyCallerToken = r0
                                r13.setHashTokenValue(r4)
                                r13.psm = r5
                                r7 = 102608(0x190d0, float:1.43784E-40)
                                java.lang.String r8 = "com/ss/android/ugc/aweme/setting/ui/TimonScenePermissionManageActivity"
                                java.lang.String r9 = "checkSelfPermission"
                                java.lang.String r12 = "int"
                                com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
                                boolean r0 = r1.isIntercept()
                                if (r0 == 0) goto L66
                                java.lang.Object r0 = r1.getReturnValue()
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                int r0 = r0.intValue()
                            L5a:
                                if (r0 != 0) goto L6b
                                com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment r2 = r14.LIZ
                                java.lang.String r1 = r3
                                java.lang.String r0 = r2
                                r2.zV(r1, r0, r3)
                                return
                            L66:
                                int r0 = r10.checkSelfPermission(r2)
                                goto L5a
                            L6b:
                                com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment r2 = r14.LIZ
                                java.lang.String r1 = r3
                                java.lang.String r0 = "android.permission.ACCESS_COARSE_LOCATION"
                                r2.zV(r1, r0, r3)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0WGK.onGranted():void");
                        }
                    };
                    PermissionVerifySystem.Companion.LIZ();
                    timonScenePermissionManageActivity.a = c06r4;
                    List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(permission);
                    for (List<String> list : C0WGI.LJ) {
                        if (list.contains(permission)) {
                            listListOf = list;
                        }
                    }
                    try {
                        TimonIgnoreToken.add(timonScenePermissionManageActivity.b, timonScenePermissionManageActivity.c);
                        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(timonScenePermissionManageActivity, TokenCert.Companion.with("bpea-scene_permission_manage_page"));
                        ezPermissionRequestBuilderWith.permissions(listListOf);
                        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0L0J
                            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                            public final void onResult(boolean z3, List<String> grantedList, List<String> deniedList) {
                                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                                if (!grantedList.isEmpty()) {
                                    C06R4 c06r42 = timonScenePermissionManageActivity.a;
                                    if (c06r42 != null) {
                                        c06r42.onGranted();
                                        return;
                                    }
                                    return;
                                }
                                C06R4 c06r43 = timonScenePermissionManageActivity.a;
                                if (c06r43 == null) {
                                    return;
                                }
                                c06r43.onDenied();
                            }
                        });
                        return;
                    } finally {
                        TimonIgnoreToken.remove(timonScenePermissionManageActivity.b);
                    }
                }
                return;
            }
            zV(sceneId, permission, true);
            return;
        }
        zV(sceneId, permission, false);
    }
}
