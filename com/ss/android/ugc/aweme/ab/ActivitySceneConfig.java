package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;

@ABKey("bind_core_activity_list")
/* loaded from: classes.dex */
public final class ActivitySceneConfig {

    @Group(isDefault = true, value = "默认不开启")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ActivitySceneConfig$abValue$2) new Function0<HashSet<String>>() { // from class: com.ss.android.ugc.aweme.ab.ActivitySceneConfig$abValue$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashSet<String> invoke() {
            HashSet<String> hashSet = new HashSet<>();
            Object[] objArr = (Object[]) ABManager.getInstance().getValueSafely(true, "bind_core_activity_list", 31744, ActivitySceneConfig.LIZ);
            if (objArr != null) {
                Iterator it = ArrayIteratorKt.iterator(objArr);
                while (it.hasNext()) {
                    hashSet.add(it.next());
                }
            }
            return hashSet;
        }
    });
}
