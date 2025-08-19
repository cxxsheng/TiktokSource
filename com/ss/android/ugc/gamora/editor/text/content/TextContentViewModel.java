package com.ss.android.ugc.gamora.editor.text.content;

import O.O;
import X.C0R30;
import X.C692300Qyv;
import X.InterfaceC720000S5z;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS29S2000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class TextContentViewModel extends JediViewModel<TextContentState> implements InterfaceC720000S5z {
    public View a;
    public WebView b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(762));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(833));

    @Override // X.InterfaceC720000S5z
    public final View me0() {
        return this.a;
    }

    @Override // X.InterfaceC720000S5z
    public final C692300Qyv<Boolean> F2() {
        return (C692300Qyv) this.c.getValue();
    }

    @Override // X.InterfaceC720000S5z
    public final void I60() {
        setState(AFLambdaS387S0000000_29.get$arr$(435));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new TextContentState(new C0R30(), null, null);
    }

    @Override // X.InterfaceC720000S5z
    public final C692300Qyv<Integer> lO() {
        return (C692300Qyv) this.d.getValue();
    }

    @Override // X.InterfaceC720000S5z
    public final void m40(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        WebView webView = this.b;
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(callback, (Function1<? super EffectPlatformBuilder, Unit>) 1181);
        if (webView != null) {
            webView.evaluateJavascript("window.getContent()", new ValueCallback() { // from class: X.0W72
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    String str = (String) obj;
                    try {
                        aLambdaS913S0100000_29.invoke(str);
                        C535310KsI.LIZ(O.C("getContent, data : ", str));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.con4.we.ContentHelper$getContent$1", "orec1va", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        } else {
            aLambdaS913S0100000_29.invoke(null);
        }
    }

    @Override // X.InterfaceC720000S5z
    public final void z90(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        WebView webView = this.b;
        if (webView != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            JsbridgeEventHelper.INSTANCE.sendEvent(event, jSONObject2, webView);
        }
    }

    @Override // X.InterfaceC720000S5z
    public final void zV0(String bgColor, String bgImageId) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(bgImageId, "bgImageId");
        setState(new ALambdaS29S2000000_29(bgColor, bgImageId, 3));
    }
}
