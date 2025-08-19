package com.bytedance.iac.iacGen.api;

import com.bytedance.iac.iacGen.impl.CreativeToolsImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class IaCCreativeTools {
    static {
        new IaCCreativeTools();
    }

    @JvmStatic
    public static final CreativeToolsApi get() {
        CreativeToolsApi creativeToolsApiLIZ;
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CreativeToolsApi.class, false);
        if (serviceFromMap != null) {
            creativeToolsApiLIZ = (CreativeToolsApi) serviceFromMap;
        } else {
            creativeToolsApiLIZ = CreativeToolsImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(creativeToolsApiLIZ, "getService(...)");
        return creativeToolsApiLIZ;
    }
}
