package com.bytedance.squirtle.security.jump.engine;

import X.C1236200iAJ;
import X.C1236350iAY;
import X.C1236380iAb;
import X.C1236410iAe;
import X.C1236490iAm;
import X.InterfaceC1236470iAk;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.jump.judge.SeclinkJudge;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS552S0200000_27;

/* loaded from: classes21.dex */
public final class CloudSubEngine implements InterfaceC1236470iAk {
    public SeclinkJudge LIZ;

    @Override // X.InterfaceC1236470iAk
    public final int getType() {
        return 2;
    }

    @Override // X.InterfaceC1236470iAk
    public final void LIZ(C1236490iAm c1236490iAm) {
        this.LIZ = new SeclinkJudge(c1236490iAm.LJIILIIL());
    }

    @Override // X.InterfaceC1236470iAk
    public final C1236200iAJ LIZIZ(C1236380iAb c1236380iAb) {
        final Uri uri = c1236380iAb.LJIILL;
        if (uri != null) {
            Map map = (Map) C1236350iAY.LIZIZ("cloud_engine_generate_params", null, new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.squirtle.security.jump.engine.CloudSubEngine$validCheck$params$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri.toString()), TuplesKt.to("scheme", uri.getScheme()));
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scan Params=");
            sb.append(map);
            StringBuilderCache.release(sb);
            C1236410iAe c1236410iAe = (C1236410iAe) C1236350iAY.LIZIZ("cloud_engine_valid_check", null, new ALambdaS552S0200000_27(this, map, 8));
            if (c1236410iAe != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("validCheck: ");
                sb2.append(c1236410iAe);
                StringBuilderCache.release(sb2);
                return new C1236200iAJ(c1236410iAe.LIZIZ, c1236410iAe.LIZJ, CollectionsKt__CollectionsKt.mutableListOf(c1236410iAe), null, 24);
            }
            return new C1236200iAJ(300, null, null, null, 30);
        }
        return new C1236200iAJ(0, null, null, null, 30);
    }
}
