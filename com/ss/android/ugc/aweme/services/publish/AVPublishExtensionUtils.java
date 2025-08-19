package com.ss.android.ugc.aweme.services.publish;

import androidx.core.util.Pair;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AVPublishExtensionUtils {
    public static final <T> T findModel(List<? extends Pair<Class<?>, IAVPublishExtension<?>>> list, Class<T> clazz) {
        IAVPublishExtension iAVPublishExtension;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<T> it = list.iterator();
        boolean z = false;
        Pair pair = null;
        while (true) {
            if (it.hasNext()) {
                T next = it.next();
                F f = ((Pair) next).first;
                Intrinsics.checkNotNull(f);
                if (Intrinsics.areEqual(f, clazz)) {
                    if (z) {
                        break;
                    }
                    z = true;
                    pair = next;
                }
            } else if (!z) {
                break;
            }
        }
        pair = null;
        Pair pair2 = pair;
        if (pair2 == null || (iAVPublishExtension = (IAVPublishExtension) pair2.second) == null) {
            return null;
        }
        return (T) iAVPublishExtension.provideExtensionData();
    }
}
