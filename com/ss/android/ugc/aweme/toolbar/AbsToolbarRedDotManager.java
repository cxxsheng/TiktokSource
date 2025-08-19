package com.ss.android.ugc.aweme.toolbar;

import X.C0RDW;
import X.C0SED;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public abstract class AbsToolbarRedDotManager implements C0SED {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AbsToolbarRedDotManager$repo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.toolbar.AbsToolbarRedDotManager$repo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("tools_toolbar_reddot_repo");
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AbsToolbarRedDotManager$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.toolbar.AbsToolbarRedDotManager$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.enableComplexMapKeySerialization();
            return gsonBuilder.create();
        }
    });
    public final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public final Map<String, Boolean> LIZLLL = new LinkedHashMap();

    public abstract String LIZIZ();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0SED
    public final void LIZ(C0RDW id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.areEqual(id, (Object) null);
        if (!(!this.LIZJ.isEmpty())) {
            Object value = this.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String string = ((Keva) value).getString(LIZIZ(), "");
            if (string != null && !StringsKt__StringsKt.isBlank(string)) {
                Object value2 = this.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                Object objFromJson = GsonProtectorUtils.fromJson((Gson) value2, string, new TypeToken<Map<String, ? extends Boolean>>() { // from class: X.01Tu
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    this.LIZJ.put(entry.getKey(), Boolean.valueOf(((Boolean) entry.getValue()).booleanValue()));
                }
            }
        }
        this.LIZJ.put(id.getConfName(), Boolean.TRUE);
        Object value3 = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        String json = GsonProtectorUtils.toJson((Gson) value3, this.LIZJ);
        Object value4 = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((Keva) value4).storeString(LIZIZ(), json);
    }
}
