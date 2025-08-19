package com.ss.android.ugc.aweme;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ForegroundActivityMonitor {
    public static final LinkedList<WeakReference<Activity>> LIZ = new LinkedList<>();

    @JvmStatic
    public static final Activity LIZIZ() {
        Reference reference = (Reference) CollectionsKt___CollectionsKt.firstOrNull((List) LIZ);
        if (reference != null) {
            return (Activity) reference.get();
        }
        return null;
    }

    public static void LIZJ(final Activity activity) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) LIZ, (Function1) new Function1<WeakReference<Activity>, Boolean>() { // from class: com.ss.android.ugc.aweme.ForegroundActivityMonitor$remove$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<Activity> weakReference) {
                boolean z;
                WeakReference<Activity> it = weakReference;
                Intrinsics.checkNotNullParameter(it, "it");
                Activity activity2 = it.get();
                if (activity2 != null && !Intrinsics.areEqual(activity2, activity)) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @JvmStatic
    public static final int LIZ(Context context) {
        if (!(context instanceof Activity)) {
            return 1;
        }
        if (!Intrinsics.areEqual(LIZIZ(), context)) {
            return 2;
        }
        return 3;
    }
}
