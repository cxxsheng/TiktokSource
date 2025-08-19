package com.ss.android.ugc.aweme.keyboard;

import X.C1053000dOp;
import X.C1055080dSB;
import X.ViewTreeObserverOnGlobalLayoutListenerC1059220dYr;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class KeyboardFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int l = 0;
    public ViewTreeObserverOnGlobalLayoutListenerC1059220dYr d;
    public ValueAnimator e;
    public Animator f;
    public Animator g;
    public C1055080dSB c = new C1055080dSB(KeyboardTag.DEFAULT, -1, -1, -1);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(637));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(544));
    public KeyboardFragmentPanel k = new DefaultEmptyPanelImpl(this, getActivity());

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/keyboard/KeyboardFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "KeyboardFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1053000dOp.LJI("KeyboardFragment#onDestroy");
        super.onDestroy();
        this.k.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1053000dOp.LJI("KeyboardFragment#onDestroyView");
        super.onDestroyView();
        this.k.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C1053000dOp.LJI("KeyboardFragment#onPause");
        super.onPause();
        this.k.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C1053000dOp.LJI("KeyboardFragment#onResume");
        super.onResume();
        this.k.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        C1053000dOp.LJI("KeyboardFragment#onStart");
        super.onStart();
        this.k.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        C1053000dOp.LJI("KeyboardFragment#onStop");
        super.onStop();
        this.k.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1053000dOp.LJI("KeyboardFragment#onCreate");
        super.onCreate(bundle);
        this.k.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C1053000dOp.LJI("KeyboardFragment#onConfigurationChanged");
        super.onConfigurationChanged(newConfig);
        this.k.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyboardFragment#onViewCreated, isPreload=");
        sb.append(this.c.LJI);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        super.onViewCreated(view, bundle);
        this.k.onViewCreated(view, bundle);
        if (this.c.LJI) {
            view.setVisibility(8);
            return;
        }
        this.k.updateData();
        this.k.updateView();
        this.k.onFragmentShow();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        C1053000dOp.LJI("KeyboardFragment#onActivityResult");
        super.onActivityResult(i, i2, intent);
        this.k.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "KeyboardFragment#onCreateView"
            X.C1053000dOp.LJI(r0)
            com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel r0 = r4.k
            android.view.View r2 = r0.onCreateView(r5, r6, r7)
            if (r2 != 0) goto L31
            X.0dSB r0 = r4.c
            int r3 = r0.LIZJ
            if (r3 > 0) goto L1a
            r0 = 0
            return r0
        L1a:
            r2 = 0
            if (r6 != 0) goto L5e
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r1.getCurrentActivity()
            if (r0 == 0) goto L5e
            android.app.Activity r0 = r1.getCurrentActivity()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r3, r6, r2)
        L31:
            android.content.Context r0 = r4.getContext()
            if (r0 == 0) goto L47
            if (r2 == 0) goto L47
            X.0dYr r1 = new X.0dYr
            android.content.Context r0 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0, r2)
            r4.d = r1
        L47:
            X.0dYr r1 = r4.d
            if (r1 == 0) goto L52
            X.0dXd r0 = new X.0dXd
            r0.<init>()
            r1.j = r0
        L52:
            X.0dSB r0 = r4.c
            boolean r0 = r0.LJI
            if (r0 != 0) goto L5d
            if (r1 == 0) goto L5d
            r1.LIZ()
        L5d:
            return r2
        L5e:
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r5, r3, r6, r2)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keyboard.KeyboardFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
