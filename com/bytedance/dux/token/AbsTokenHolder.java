package com.bytedance.dux.token;

import X.C809630Vig;
import X.C849450XDw;
import X.InterfaceC840120Wql;
import com.bytedance.dux.api.DuxComponent;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class AbsTokenHolder<T extends InterfaceC840120Wql<T>> {
    public final Lazy LIZ;

    public abstract DuxComponent LIZIZ();

    public abstract Map<FontModeToken, T> LIZJ();

    public AbsTokenHolder(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(this, clazz, 18));
    }

    public final T LIZ(boolean z) {
        DuxComponent duxComponentLIZIZ = LIZIZ();
        Gson gson = C809630Vig.LIZ;
        Intrinsics.checkNotNullParameter(duxComponentLIZIZ, "<this>");
        C849450XDw c849450XDw = C849450XDw.LIZIZ;
        FontModeToken fontModeTokenM397final = null;
        if (!c849450XDw.LJII(duxComponentLIZIZ.getId()).getFirst().booleanValue()) {
            return null;
        }
        Map map = (Map) this.LIZ.getValue();
        FontModeToken fontMode = c849450XDw.getFontMode();
        if (fontMode != null) {
            fontModeTokenM397final = fontMode.m397final(z);
        }
        return (T) map.get(fontModeTokenM397final);
    }
}
