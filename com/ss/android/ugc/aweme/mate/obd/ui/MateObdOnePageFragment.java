package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C0IQZ;
import X.C118I;
import X.C1389300m9F;
import X.C14HE;
import X.C19390610mr;
import X.C19390810mt;
import X.C859080XgF;
import X.C920003bv;
import X.C971403kD;
import Y.AObjectS153S0300000_8;
import android.animation.Animator;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mate.feedcard.insert.FluencyScene;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class MateObdOnePageFragment extends Fragment implements SceneInterface {
    public LottieAnimationView c;
    public DuxTextView d;
    public DuxTextView e;
    public DuxButton f;
    public ViewGroup g;
    public ViewGroup h;
    public ViewGroup j;
    public DuxButton k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11183m = 1;
    public final String n = "obd_full_screen";
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(551));
    public final String p = "homepage_familiar";
    public final Lazy q;
    public final Lazy r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f11184t;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/obd/ui/MateObdOnePageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MateObdOnePageFragment";
    }

    public final MateObdListVM getListVM() {
        return (MateObdListVM) this.q.getValue();
    }

    public MateObdOnePageFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateObdListVM.class);
        this.q = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(this, orCreateKotlinClass, orCreateKotlinClass, 5));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 447));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV() {
        /*
            r9 = this;
            android.animation.Animator r0 = r9.f11184t
            r6 = 1
            r8 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isRunning()
            if (r0 != r6) goto Ld
            return
        Ld:
            android.animation.Animator r0 = r9.f11184t
            if (r0 == 0) goto L18
            boolean r0 = r0.isStarted()
            if (r0 != r6) goto L18
            return
        L18:
            android.view.View r2 = r9.getView()
            if (r2 != 0) goto L1f
            return
        L1f:
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            r7 = 2
            float[] r1 = new float[r7]
            r1 = {x0092: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r2, r0, r1)
            r0 = 300(0x12c, double:1.48E-321)
            r4.setDuration(r0)
            r3 = 1054280253(0x3ed70a3d, float:0.42)
            r2 = 0
            r1 = 1058306785(0x3f147ae1, float:0.58)
            r0 = 1065353216(0x3f800000, float:1.0)
            android.view.animation.Interpolator r0 = androidx.core.view.animation.PathInterpolatorCompat.create(r3, r2, r1, r0)
            r4.setInterpolator(r0)
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 != 0) goto L69
            X.0Up6 r3 = X.C788130Up6.LIZ
            java.lang.Class<X.0tA8> r2 = X.InterfaceC1658930tA8.class
            androidx.fragment.app.FragmentActivity r1 = r9.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r2, r1)
            X.0tA8 r0 = (X.InterfaceC1658930tA8) r0
            if (r0 == 0) goto L7a
            boolean r0 = r0.PA0()
            if (r0 != r6) goto L7a
        L69:
            r5.play(r4)
        L6c:
            X.03kM r0 = new X.03kM
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r5, r0)
            r5.start()
            r9.f11184t = r5
            return
        L7a:
            float[] r0 = new float[r7]
            r0 = {x009a: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r0)
            X.0WRR r0 = new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRR
                static {
                    /*
                        X.0WRR r0 = new X.0WRR
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0WRR) X.0WRR.a X.0WRR
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0WRR.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0WRR.<init>():void");
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(android.animation.ValueAnimator r5) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r3 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                        if (r3 == 0) goto L1f
                        java.lang.Object r1 = r5.getAnimatedValue()
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Float"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.Float r1 = (java.lang.Float) r1
                        float r2 = r1.floatValue()
                        r1 = 1
                        r0 = 0
                        r3.UP0(r2, r0, r1)
                    L1f:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0WRR.onAnimationUpdate(android.animation.ValueAnimator):void");
                }
            }
            r1.addUpdateListener(r0)
            android.animation.Animator[] r0 = new android.animation.Animator[r7]
            r0[r8] = r4
            r0[r6] = r1
            r5.playTogether(r0)
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.obd.ui.MateObdOnePageFragment.uV():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.050l
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13252050l.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13252050l viewOnLongClickListenerC13252050l, View view2) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13252050l.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.obd.ui.MateObdOnePageFragment$onViewCreated$1", "com_ss_android_ugc_aweme_mate_obd_ui_MateObdOnePageFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13252050l.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        int statusBarHeight = ScreenUtils.getStatusBarHeight();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = getActivity();
        c14he.getClass();
        view.setPadding(0, statusBarHeight, 0, C14HE.LJ(activity));
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gom);
        DuxButton duxButton2 = null;
        if (duxButton != null) {
            C118I c118i = MateObdConfigSettings.LIZ;
            String strLJII = MateObdConfigSettings.LIZIZ(this.f11183m).LJII();
            if (strLJII == null) {
                strLJII = "我知道了";
            }
            duxButton.setText(strLJII);
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS922S0100000_38(this, 581));
        } else {
            duxButton = null;
        }
        this.f = duxButton;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go6);
        if (duxTextView != null) {
            C118I c118i2 = MateObdConfigSettings.LIZ;
            duxTextView.setText(MateObdConfigSettings.LIZIZ(this.f11183m).LIZJ());
        } else {
            duxTextView = null;
        }
        this.d = duxTextView;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go5);
        if (duxTextView2 != null) {
            C118I c118i3 = MateObdConfigSettings.LIZ;
            duxTextView2.setText(MateObdConfigSettings.LIZIZ(this.f11183m).LIZIZ());
        } else {
            duxTextView2 = null;
        }
        this.e = duxTextView2;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_p_res_0x7f0a5f3c);
        if (lottieAnimationView != null) {
            C1389300m9F.LIZ(lottieAnimationView, true);
        } else {
            lottieAnimationView = null;
        }
        this.c = lottieAnimationView;
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pt5);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.it1);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ps9);
        DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go2);
        if (duxTextView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView3, new ALambdaS922S0100000_38(this, 582));
        } else {
            duxTextView3 = null;
        }
        this.l = duxTextView3;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go7);
        if (textView != null) {
            C118I c118i4 = MateObdConfigSettings.LIZ;
            textView.setText(MateObdConfigSettings.LIZIZ(this.f11183m).LJFF());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go3);
        C118I c118i5 = MateObdConfigSettings.LIZ;
        String strLJ = MateObdConfigSettings.LIZIZ(getListVM().h).LJ();
        if (textView2 != null) {
            textView2.setText(strLJ);
            if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                z = false;
            } else {
                z = true;
            }
            ViewExtentionKt.LIZIZ(textView2, !z);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go4);
        if (textView3 != null) {
            String strLIZ = MateObdConfigSettings.LIZIZ(getListVM().h).LIZ();
            if (strLIZ == null) {
                strLIZ = "发送申请后，朋友将会收到申请通知";
            }
            textView3.setText(strLIZ);
        }
        DuxButton duxButton3 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gon);
        if (duxButton3 != null) {
            duxButton3.setText(MateObdConfigSettings.LIZJ(getListVM().h));
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton3, new ALambdaS922S0100000_38(this, 583));
            duxButton2 = duxButton3;
        }
        this.k = duxButton2;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.spn);
        if (recyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setChangeDuration(0L);
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            C859080XgF c859080XgF = new C859080XgF(this);
            c859080XgF.observeViewModel(getListVM());
            recyclerView.setAdapter(c859080XgF);
        }
        ((MateObdPagingVM) this.r.getValue()).cl1();
        Lazy lazy = MateObdStateUtils.LIZ;
        MateObdStateUtils.LJ(this.f11183m, this.p);
        MateObdMobUtils mateObdMobUtils = MateObdMobUtils.LIZ;
        String enterFrom = this.p;
        String obdType = this.n;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(obdType, "obdType");
        mateObdMobUtils.getClass();
        MateObdMobUtils.LIZJ(null, enterFrom, "notify_page", "show", obdType, "");
        getListVM().fl1().observe(this, new C971403kD(new ALambdaS922S0100000_38(this, 584)));
        getListVM().dl1().observe(this, new C971403kD(new ALambdaS922S0100000_38(this, 585)));
        getListVM().el1().observe(this, new C971403kD(new ALambdaS922S0100000_38(this, 586)));
        getListVM().h = this.f11183m;
        MateObdListVM listVM = getListVM();
        String str = this.p;
        listVM.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        listVM.i = str;
        if (((Boolean) this.o.getValue()).booleanValue()) {
            MateObdListVM.hl1(getListVM(), this, false, true, 2);
        }
        EventBusWrapper.post(new C0IQZ(this.f11183m));
        MateObdCardInsertState mateObdCardInsertState = C19390810mt.LIZ;
        C19390610mr.LIZ(FluencyScene.OBD_PAGE_SHOW);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d130a, viewGroup, false);
    }
}
