package com.ss.android.ugc.gamora.editor.filter;

import X.C0R74;
import X.C2268221DjV;
import X.C413610G3o;
import X.C718970S2a;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Supplier;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditFilterDataMigrationHelper {
    public final C0R74 LIZ;
    public final C0R74 LIZIZ;
    public final Map<String, String> LIZJ;
    public final Keva LIZLLL;

    public final void LIZ(Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        final String str = this.LIZJ.get(C2268221DjV.LIZ().LJJZZI().LIZIZ().get());
        if (str == null) {
            return;
        }
        Keva keva = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Edit_Filter_Data_Has_Migrated_");
        sb.append(str);
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            return;
        }
        new C413610G3o(new Supplier() { // from class: X.0R7F
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return C2268221DjV.LIZ().LJJZZI().getEffectPlatform();
            }
        }, new Supplier() { // from class: X.0R7G
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return str;
            }
        }).LIZ(new ALambdaS98S1200000_16(this, (EditFilterDataMigrationHelper) str, (String) onSuccess, (Function0<Unit>) 39), AFLambdaS371S0000000_16.get$arr$(507));
    }

    public EditFilterDataMigrationHelper(C718970S2a oldIntensityStore, C718970S2a newIntensityStore) {
        Intrinsics.checkNotNullParameter(oldIntensityStore, "oldIntensityStore");
        Intrinsics.checkNotNullParameter(newIntensityStore, "newIntensityStore");
        this.LIZ = oldIntensityStore;
        this.LIZIZ = newIntensityStore;
        this.LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("filtercomposer", "colorfilternew"), TuplesKt.to("filtercomposerexperiment", "colorfilterexperiment"));
        this.LIZLLL = Keva.getRepo("Edit_Filter_Data_Migration");
    }
}
