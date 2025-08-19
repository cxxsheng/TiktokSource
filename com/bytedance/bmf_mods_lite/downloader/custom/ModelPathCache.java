package com.bytedance.bmf_mods_lite.downloader.custom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ModelPathCache {
    public static final ModelPathCache LIZIZ = new ModelPathCache();
    public static final List<Pair<String, String>> LIZ = new ArrayList();

    public final String LIZ(String modelName) {
        boolean z;
        Pair<String, String> next;
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        if (modelName.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String second = null;
        if (z) {
            return null;
        }
        synchronized (this) {
            Iterator<Pair<String, String>> it = LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getFirst(), modelName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair<String, String> pair = next;
            if (pair != null) {
                second = pair.getSecond();
            }
        }
        return second;
    }

    public final void LIZIZ(final String modelName, final String modelPath) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelPath, "modelPath");
        if (modelName.length() != 0 && modelPath.length() != 0) {
            synchronized (this) {
                List<Pair<String, String>> list = LIZ;
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.bmf_mods_lite.downloader.custom.ModelPathCache$storeModelPath$$inlined$synchronized$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair) {
                        Pair<? extends String, ? extends String> it = pair;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Boolean.valueOf(Intrinsics.areEqual(it.getFirst(), modelName));
                    }
                });
                ((ArrayList) list).add(new Pair(modelName, modelPath));
            }
        }
    }
}
