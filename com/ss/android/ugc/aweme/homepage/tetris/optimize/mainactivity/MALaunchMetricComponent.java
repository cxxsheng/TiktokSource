package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4K;
import X.C1289400jY7;
import X.C20848616bR;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes21.dex */
public final class MALaunchMetricComponent extends BaseComponent<Object> implements Observer<C20848616bR> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(3);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_PAUSE, false, "beforeSuperOnPause"));
        arrayList.add(new C0O4K(103, 0, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MALaunchMetricComponent";
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1289400jY7.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r12, com.ss.android.ugc.aweme.tetris.State r13, android.os.Bundle r14, X.C039G r15, boolean r16) throws org.json.JSONException {
        /*
            r11 = this;
            super.run(r12, r13, r14, r15, r16)
            r2 = -1
            r0 = 101(0x65, float:1.42E-43)
            r5 = 0
            r8 = 0
            if (r12 != r0) goto L59
            r4 = 1
            if (r14 == 0) goto L57
            r3 = 1
        Le:
            boolean r0 = X.C1289400jY7.LIZIZ
            if (r0 == 0) goto L52
            if (r3 != 0) goto L52
            X.0imc r0 = X.C997103oM.LIZ
            long r0 = r0.LJIIIIZZ
        L18:
            X.C1289400jY7.LIZ = r0
            boolean r1 = X.C1289400jY7.LIZIZ
            if (r1 == 0) goto L4e
            if (r3 != 0) goto L50
            r2 = 0
        L21:
            X.C1289400jY7.LJFF = r2
            if (r2 == 0) goto L4b
            if (r2 != r4) goto L2f
            java.lang.String r0 = "warm_start"
        L29:
            X.C1289400jY7.LIZJ = r1
            X.C1289400jY7.LIZLLL = r0
            X.C1289400jY7.LJ = r4
        L2f:
            X.C1289400jY7.LIZIZ = r8
            androidx.fragment.app.FragmentActivity r0 = r11.getActivity()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.141b> r0 = X.C202392141b.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.141b r0 = (X.C202392141b) r0
            androidx.lifecycle.MutableLiveData<X.16bR> r1 = r0.a
            androidx.fragment.app.FragmentActivity r0 = r11.getActivity()
            r1.observe(r0, r11)
            return
        L4b:
            java.lang.String r0 = "cold_start"
            goto L29
        L4e:
            if (r3 == 0) goto L21
        L50:
            r2 = 1
            goto L21
        L52:
            long r0 = java.lang.System.currentTimeMillis()
            goto L18
        L57:
            r3 = 0
            goto Le
        L59:
            r0 = 102(0x66, float:1.43E-43)
            if (r12 != r0) goto L61
            X.C1289400jY7.LIZ()
            return
        L61:
            r0 = 103(0x67, float:1.44E-43)
            if (r12 != r0) goto Lcf
            if (r14 == 0) goto Lcf
            java.lang.String r0 = "onWindowFocusChanged_hasFocus"
            boolean r0 = r14.getBoolean(r0)
            if (r0 == 0) goto Ld0
            boolean r0 = X.C1289400jY7.LJ
            if (r0 == 0) goto Lcf
            X.C1289400jY7.LJFF = r2
            X.C1289400jY7.LJ = r8
            java.lang.String r10 = X.C1289400jY7.LIZLLL
            int r9 = X.C1289400jY7.LIZJ
            int r7 = X.C1289400jY7.LJFF
            long r2 = X.C1289400jY7.LIZ
            X.0jY4 r6 = X.C1289380jY5.LIZIZ
            java.lang.Object r0 = r6.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lcf
            java.lang.String r1 = "start"
            boolean r0 = X.C1289380jY5.LIZ(r1, r10)
            if (r0 == 0) goto Lcf
            X.0jY6 r4 = new X.0jY6
            r4.<init>()
            r4.LIZ = r1
            r4.LIZIZ = r10
            r4.LIZLLL = r7
            r4.LIZJ = r9
            r4.LJ = r2
            java.lang.Object r0 = r6.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc0
            r4.LJFF = r8
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r4.LJ
            long r2 = r2 - r0
            r4.LJI = r2
            r4.LJIIJ = r5
            X.C1289380jY5.LJIIIIZZ(r4)
        Lc0:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onSuccess(): "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lcf:
            return
        Ld0:
            X.C1289400jY7.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MALaunchMetricComponent.run(int, com.ss.android.ugc.aweme.tetris.State, android.os.Bundle, X.039G, boolean):void");
    }
}
