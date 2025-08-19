package com.ss.android.ugc.gamora.editor.text.keyboard;

import X.C1363400lTT;
import X.InterfaceC1363420lTV;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC719990S5y;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextKeyBoardComponent extends LogicComponent<InterfaceC719990S5y> implements InterfaceC719990S5y, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Activity b;
    public final TextKeyBoardComponent c;
    public final MutableLiveData<Pair<Boolean, Integer>> d;
    public final MutableLiveData e;
    public C1363400lTT f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC719990S5y
    public final MutableLiveData jL() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C1363400lTT c1363400lTT = this.f;
        if (c1363400lTT != null) {
            c1363400lTT.LIZ();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C1363400lTT c1363400lTT = new C1363400lTT(this.b, null, null);
        c1363400lTT.LIZIZ(new InterfaceC1363420lTV() { // from class: com.ss.android.ugc.gamora.editor.text.keyboard.TextKeyBoardComponent$onCreate$1$1
            public int a;

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i) {
                this.a = 0;
                this.b.d.setValue(new Pair<>(Boolean.FALSE, Integer.valueOf(i)));
                CreativeMonitorExperiment.LJII("text_complete", AFLambdaS373S0000000_17.get$arr$(305));
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i) {
                int i2 = this.a + i;
                this.a = i2;
                boolean z = false;
                if (i2 < 0) {
                    this.a = 0;
                }
                MutableLiveData<Pair<Boolean, Integer>> mutableLiveData = this.b.d;
                if (this.a > 0) {
                    z = true;
                }
                mutableLiveData.setValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(this.a)));
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i) {
                this.a = i;
                this.b.d.setValue(new Pair<>(Boolean.TRUE, Integer.valueOf(i)));
                CreativeMonitorExperiment.LJII("click_text_entrance", AFLambdaS373S0000000_17.get$arr$(306));
            }
        });
        this.f = c1363400lTT;
    }

    @Override // X.InterfaceC719990S5y
    public final boolean hideKeyboard() {
        try {
            Object systemService = this.b.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return ((InputMethodManager) systemService).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.b.getWindow()).getWindowToken(), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.ke.tex23", "hikey", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC719990S5y
    public final boolean E11(View view) {
        try {
            Object systemService = this.b.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (view == null) {
                inputMethodManager.toggleSoftInput(2, 2);
                return true;
            }
            return inputMethodManager.showSoftInput(view, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.ke.tex23", "skey", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public TextKeyBoardComponent(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = this;
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
    }
}
