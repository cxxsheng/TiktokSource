package com.bytedance.im.core.label;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class UnReadCountInfo {
    public long LIZ;
    public HashSet<String> LIZIZ = new HashSet<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(count=");
        sb.append(this.LIZ);
        sb.append(", labelSet=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(List<String> labelList) {
        Intrinsics.checkNotNullParameter(labelList, "labelList");
        for (String str : labelList) {
            HashSet<String> hashSet = this.LIZIZ;
            if (hashSet != null && hashSet.contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String str) {
        if (str != null) {
            for (Object obj : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null)) {
                HashSet<String> hashSet = this.LIZIZ;
                if (hashSet != 0) {
                    hashSet.add(obj);
                }
            }
        }
    }
}
