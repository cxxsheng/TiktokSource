package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp;

import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPConfigSceneExtension;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class LPPCommonConfigSceneExtension implements ILPPConfigSceneExtension {
    public static volatile LPPCommonConfigSceneExtension LIZ;

    public static LPPCommonConfigSceneExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPCommonConfigSceneExtension.class) {
                if (LIZ == null) {
                    LIZ = new LPPCommonConfigSceneExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPConfigSceneExtension
    public final List<String> LIZ() {
        List<String> list;
        String[] strArr = LPPFunctionCommonConfigSceneListV1.LIZ;
        Object[] objArr = (Object[]) LPPFunctionCommonConfigSceneListV1.LIZIZ.getValue();
        if (objArr == null || (list = ArraysKt___ArraysKt.toList(objArr)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
