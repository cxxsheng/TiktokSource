package com.ss.android.ugc.aweme.hybrid.monitor;

import X.AbstractC1551070qMA;
import X.AbstractC20310814Sp;
import X.C1546360qEZ;
import X.C1GYO;
import X.C1GZI;
import X.C1GZM;
import X.C1GZN;
import X.InterfaceC20308614Rt;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public abstract class UnitAbstractSession extends AbstractC1551070qMA implements C1GZI {
    public final Uri LIZLLL;
    public final C1546360qEZ LJ;
    public final Map<String, String> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.C1GZI
    public final void LJIILLIIL() {
    }

    @Override // X.C1GZI
    public final void LJIJJ() {
    }

    public abstract void LJJI(AbstractC20310814Sp abstractC20310814Sp, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    @Override // X.C1GZI
    public final C1GZN LJIIZILJ() {
        return (C1GZN) this.LJI.getValue();
    }

    public final C1GZM LJIL() {
        return (C1GZM) this.LJII.getValue();
    }

    public final C1GYO LJJ() {
        return (C1GYO) this.LJ.LIZ(C1GYO.class);
    }

    public UnitAbstractSession(Uri uri, C1546360qEZ providerFactory, Map<String, String> customCategories) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(customCategories, "customCategories");
        this.LIZLLL = uri;
        this.LJ = providerFactory;
        this.LJFF = customCategories;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 244));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 243));
    }

    public final void LJJII(String url, String type, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        InterfaceC20308614Rt interfaceC20308614Rt = (InterfaceC20308614Rt) this.LJ.LIZ(InterfaceC20308614Rt.class);
        if (interfaceC20308614Rt != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("url", url);
            linkedHashMap.put("type", type);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hybrid ");
            sb.append(type);
            sb.append(" report failed");
            interfaceC20308614Rt.LJFF(e, StringBuilderCache.release(sb), linkedHashMap);
        }
    }
}
