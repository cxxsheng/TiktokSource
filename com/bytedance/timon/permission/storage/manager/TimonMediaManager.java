package com.bytedance.timon.permission.storage.manager;

import X.InterfaceC538370KxE;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS474S0000000_12;

/* loaded from: classes5.dex */
public final class TimonMediaManager {
    public static JsonObject LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(39));
    public static InterfaceC538370KxE LIZJ = new InterfaceC538370KxE() { // from class: X.0Kx1
        @Override // X.InterfaceC538370KxE
        public final void LIZ(int i, String str, Map map) {
        }

        @Override // X.InterfaceC538370KxE
        public final void LIZIZ(boolean z, TimonMedia.ExtraInfo extraInfo) {
            C538340KxB.LIZ(this, z, extraInfo);
        }
    };
    public static Function3<? super Throwable, ? super String, ? super Map<String, String>, Unit> LIZLLL = AFLambdaS474S0000000_12.get$arr$(1);
}
