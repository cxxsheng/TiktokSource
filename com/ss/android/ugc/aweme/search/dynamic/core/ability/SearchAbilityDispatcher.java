package com.ss.android.ugc.aweme.search.dynamic.core.ability;

import X.AbstractC892640YtH;
import X.C893960YvP;
import X.C893980YvR;
import X.InterfaceC889820Yoj;
import X.InterfaceC894050YvY;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS146S1100000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAbilityDispatcher implements ISearchDynamicAbility {
    public InterfaceC889820Yoj b;
    public boolean c;
    public final Map<String, ISearchDynamicAbility> a = new LinkedHashMap();
    public final String d = "";

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.d;
    }

    public final List<ISearchDynamicAbility> LJI() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.a).values());
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
        LIZ(AFLambdaS379S0000000_21.get$arr$(99));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        LIZ(AFLambdaS379S0000000_21.get$arr$(97));
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
    }

    public final void LJIIJ() {
        if (!this.c) {
            return;
        }
        LIZ(AFLambdaS379S0000000_21.get$arr$(98));
        this.c = false;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        LIZ(new ALambdaS905S0100000_21(annieXLynxView, 185));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        LIZ(new ALambdaS905S0100000_21(annieXLynxView, 183));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        LIZ(new ALambdaS905S0100000_21(annieXLynxView, 184));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        LIZ(new ALambdaS905S0100000_21(annieXLynxView, 186));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(new ALambdaS905S0100000_21(v, 188));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(new ALambdaS905S0100000_21(v, 189));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        LIZ(new ALambdaS905S0100000_21(cardData, 182));
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJFF(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        LIZ(new ALambdaS905S0100000_21(cardData, 187));
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
    }

    public final void LIZ(Function1<? super ISearchDynamicAbility, ? extends Object> function1) {
        for (Map.Entry entry : ((LinkedHashMap) this.a).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) entry.getKey());
            sb.append("::dispatch");
            String strRelease = StringBuilderCache.release(sb);
            if (DynamicTool.LIZIZ()) {
                TraceEvent.beginSection(0L, strRelease);
            }
            try {
                function1.invoke(entry.getValue());
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, strRelease);
                }
            } catch (Throwable th) {
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, strRelease);
                }
                throw th;
            }
        }
    }

    public final <T extends AbstractC892640YtH> T LIZIZ(String name) {
        T t2;
        Intrinsics.checkNotNullParameter(name, "name");
        Object obj = ((LinkedHashMap) this.a).get(name);
        if (obj instanceof AbstractC892640YtH) {
            t2 = (T) obj;
            if (t2 == null) {
            }
            return t2;
        }
        t2 = null;
        ISearchDynamicHost.LIZ.getClass();
        ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ != null && iSearchDynamicHostLIZIZ.isLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't find ");
            sb.append(name);
            sb.append(" ability");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return t2;
    }

    public final void LJIIJJI(ISearchDynamicAbility iSearchDynamicAbility) {
        if (iSearchDynamicAbility == null) {
            return;
        }
        if (iSearchDynamicAbility.getName().length() == 0) {
            throw new IllegalArgumentException(" ability name is empty!");
        }
        if (((LinkedHashMap) this.a).get(iSearchDynamicAbility.getName()) == null) {
            AbstractC892640YtH abstractC892640YtH = (AbstractC892640YtH) iSearchDynamicAbility;
            abstractC892640YtH.LJIILJJIL(this);
            this.a.put(abstractC892640YtH.getName(), iSearchDynamicAbility);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ability name is exist: name: ");
            sb.append(iSearchDynamicAbility.getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        LIZ(new ALambdaS146S1100000_21(annieXLynxView, str, 3));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        LIZ(new ALambdaS494S0200000_21(uri, annieXLynxView, 57));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        LIZ(new ALambdaS494S0200000_21(annieXLynxView, lynxError, 58));
    }

    @Override // X.InterfaceC894050YvY
    public final JSONObject LIZJ(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC894050YvY interfaceC894050YvY = (InterfaceC894050YvY) ((LinkedHashMap) this.a).get("JsHandleAbility");
        if (interfaceC894050YvY != null) {
            return interfaceC894050YvY.LIZJ(bridge, param);
        }
        return null;
    }

    @Override // X.InterfaceC894050YvY
    public final void LIZLLL(String eventType, JSONObject value) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ(new ALambdaS146S1100000_21(eventType, value, 2));
    }

    @Override // X.InterfaceC894050YvY
    public final void LJIIIIZZ(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC894050YvY interfaceC894050YvY = (InterfaceC894050YvY) ((LinkedHashMap) this.a).get("JsHandleAbility");
        if (interfaceC894050YvY != null) {
            interfaceC894050YvY.LJIIIIZZ(bridge, param);
        }
    }
}
