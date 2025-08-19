package com.ss.android.ugc.aweme.discover.webview.ability;

import X.C1IWY;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS101S1000000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SearchWebViewAbilityDispatcher implements C1IWY {
    public final List<C1IWY> a = new ArrayList();

    @Override // X.C1IWY
    public final void RK() {
        LIZ(AFLambdaS413S0000000_53.get$arr$(268));
    }

    @Override // X.C1IWY
    public final void Ug() {
        LIZ(AFLambdaS413S0000000_53.get$arr$(266));
    }

    @Override // X.C1IWY
    public final void XO() {
        LIZ(AFLambdaS413S0000000_53.get$arr$(265));
    }

    @Override // X.C1IWY
    public final void onDestroy() {
        LIZ(AFLambdaS413S0000000_53.get$arr$(267));
    }

    @Override // X.C1IWY
    public final void onShowLoading() {
        LIZ(AFLambdaS413S0000000_53.get$arr$(269));
    }

    @Override // X.C1IWY, X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        LIZ(AFLambdaS413S0000000_53.get$arr$(270));
    }

    @Override // X.C1IWY
    public final void EM(SearchWebViewContainer host) {
        Intrinsics.checkNotNullParameter(host, "host");
        LIZ(new ALambdaS937S0100000_53(host, 63));
    }

    @Override // X.C1IWY
    public final void Gr(ViewGroup.LayoutParams layoutParams) {
        LIZ(new ALambdaS937S0100000_53(layoutParams, 64));
    }

    @Override // X.C1IWY
    public final void onLoadFail(String str) {
        LIZ(new ALambdaS101S1000000_53(str, 0));
    }

    @Override // X.C1IWY
    public void onReceivedFeEvent(Js2NativeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(new ALambdaS937S0100000_53(event, 65));
    }

    @Override // X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(new ALambdaS937S0100000_53(v, 66));
    }

    @Override // X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(new ALambdaS937S0100000_53(v, 67));
    }

    public final void LIZ(Function1<? super C1IWY, Unit> function1) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }
}
