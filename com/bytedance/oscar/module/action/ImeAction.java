package com.bytedance.oscar.module.action;

import X.AbstractC858420XfB;
import X.C0WNU;
import X.WindowCallbackC1907240zcd;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.oscar.module.p015case.TargetViewInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ImeAction extends AbstractC858420XfB implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static final /* synthetic */ int j = 0;
    public int e;
    public WindowCallbackC1907240zcd f;
    public final long g;
    public final String h;
    public final int i;

    public static final class Companion {
    }

    @Override // X.AbstractC858420XfB
    public final long LIZ() {
        return this.g;
    }

    @Override // X.AbstractC858420XfB
    public final boolean LIZIZ() {
        return Intrinsics.areEqual(this.h, "hide");
    }

    @Override // X.AbstractC858420XfB
    public final boolean LJ() {
        return Intrinsics.areEqual(this.h, "hide");
    }

    @Override // X.AbstractC858420XfB
    public final JSONObject LJFF() throws JSONException {
        JSONObject jSONObjectLJFF = super.LJFF();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_time", this.g);
        jSONObject.put("action_type", this.h);
        if (Intrinsics.areEqual(this.h, "action")) {
            jSONObject.put("action_id", this.i);
        }
        jSONObjectLJFF.put("ime", jSONObject);
        return jSONObjectLJFF;
    }

    @Override // X.AbstractC858420XfB
    public final void LIZLLL(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
        this.e = 0;
        View viewFindFocus = windowCallbackC1907240zcd.c.findFocus();
        if (viewFindFocus != null) {
            LJI(viewFindFocus);
        } else {
            windowCallbackC1907240zcd.c.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
            this.f = windowCallbackC1907240zcd;
        }
    }

    @Override // X.AbstractC858420XfB
    public final void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
        String str = this.h;
        if (str.hashCode() == -1422950858 && str.equals("action")) {
            View viewFindFocus = windowCallbackC1907240zcd.c.findFocus();
            if (viewFindFocus instanceof EditText) {
                ((TextView) viewFindFocus).onEditorAction(this.i);
            }
        }
    }

    public final void LJI(final View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        if (!(systemService instanceof InputMethodManager)) {
            systemService = null;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (inputMethodManager != null && inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0)) {
            return;
        }
        int i = this.e + 1;
        this.e = i;
        if (i > 1) {
            return;
        }
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, false);
        QmiHandler.setName2(c0wnu, "ImeAction_hideIme");
        c0wnu.postDelayed(new Runnable() { // from class: X.0Xf4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(view);
            }
        }, 1000L);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        View view3;
        ViewTreeObserver viewTreeObserver;
        if (view2 != null) {
            LJI(view2);
        }
        WindowCallbackC1907240zcd windowCallbackC1907240zcd = this.f;
        if (windowCallbackC1907240zcd != null && (view3 = windowCallbackC1907240zcd.c) != null && (viewTreeObserver = view3.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImeAction(int i, int i2, long j2, String str, String str2) {
        super(TargetViewInfo.n, str2, i2);
        TargetViewInfo.CREATOR.getClass();
        this.g = j2;
        this.h = str;
        this.i = i;
    }
}
