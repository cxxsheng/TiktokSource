package com.bytedance.android.ug.expore.jsb;

import X.C1120540f9l;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.example.ug.explore.api.IChooseUgExploreBridgesService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class ChooseUgExploreBridgesServiceImpl implements IChooseUgExploreBridgesService {
    public static volatile ChooseUgExploreBridgesServiceImpl LIZ;

    public static ChooseUgExploreBridgesServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ChooseUgExploreBridgesServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ChooseUgExploreBridgesServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.example.ug.explore.api.IChooseUgExploreBridgesService
    public final List<Class<? extends IDLXBridgeMethod>> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1120540f9l.class);
    }
}
