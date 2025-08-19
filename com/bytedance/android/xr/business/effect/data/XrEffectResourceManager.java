package com.bytedance.android.xr.business.effect.data;

import X.AbstractC1394320mHL;
import X.C0G1P;
import X.C0GU1;
import X.C1395550mJK;
import X.InterfaceC1819540xLB;
import X.InterfaceC414620G7l;
import android.content.Context;
import com.bytedance.android.xferrari.context.XQContext;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class XrEffectResourceManager implements InterfaceC414620G7l {
    public static final C0G1P LIZJ = new Object() { // from class: X.0G1P
    };
    public static final String LIZLLL = "[xr_sticker] EffectResourceManager";
    public static final Lazy<XrEffectResourceManager> LJ = LazyKt__LazyJVMKt.lazy((XrEffectResourceManager$Companion$instance$2) new Function0<XrEffectResourceManager>() { // from class: com.bytedance.android.xr.business.effect.data.XrEffectResourceManager$Companion$instance$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ XrEffectResourceManager invoke() {
            return new XrEffectResourceManager();
        }
    });
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0<C0GU1>() { // from class: com.bytedance.android.xr.business.effect.data.XrEffectResourceManager$effectPlatform$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C0GU1 invoke() {
            XrEffectResourceManager xrEffectResourceManager = this.this$0;
            Context context = XQContext.INSTANCE.getContextSecurity();
            C0G1P c0g1p = XrEffectResourceManager.LIZJ;
            xrEffectResourceManager.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC1394320mHL.LJIIJJI.getClass();
            return C1395550mJK.LIZ(context, null);
        }
    });
    public final CopyOnWriteArrayList<InterfaceC1819540xLB> LIZIZ = new CopyOnWriteArrayList<>();
}
