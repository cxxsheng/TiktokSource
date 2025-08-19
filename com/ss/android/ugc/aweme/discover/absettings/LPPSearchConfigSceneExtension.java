package com.ss.android.ugc.aweme.discover.absettings;

import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPConfigSceneExtension;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class LPPSearchConfigSceneExtension implements ILPPConfigSceneExtension {
    public static volatile LPPSearchConfigSceneExtension LIZ;

    public static LPPSearchConfigSceneExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPSearchConfigSceneExtension.class) {
                if (LIZ == null) {
                    LIZ = new LPPSearchConfigSceneExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPConfigSceneExtension
    public final List<String> LIZ() {
        List<String> list;
        String[] strArr = LPPFunctionSearchConfigSceneListV1.LIZ;
        Object[] objArr = (Object[]) LPPFunctionSearchConfigSceneListV1.LIZIZ.getValue();
        if (objArr == null || (list = ArraysKt___ArraysKt.toList(objArr)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
