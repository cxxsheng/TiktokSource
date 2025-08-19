package com.bytedance.ies.fluent2.cache;

import O.O;
import X.C0CY1;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ChangeEvent<V> {
    public final int LIZ;
    public int LIZIZ;
    public final List<? extends V> LIZJ;
    public List<? extends V> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final ChangeEvent<V> LJI;
    public List<? extends V> LJII;

    public ChangeEvent() {
        throw null;
    }

    public final String toString() {
        return LIZ(AFLambdaS381S0000000_23.get$arr$(16));
    }

    public final String LIZ(Function1<? super V, String> function1) {
        String strValueOf;
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 8) {
                        if (i != 16) {
                            strValueOf = String.valueOf(i);
                        } else {
                            strValueOf = "move";
                        }
                    } else {
                        strValueOf = "update";
                    }
                } else {
                    strValueOf = "refresh";
                }
            } else {
                strValueOf = "delete";
            }
        } else {
            strValueOf = "add";
        }
        Integer numValueOf = Integer.valueOf(this.LIZIZ);
        Integer numValueOf2 = Integer.valueOf(this.LJFF);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.LIZJ, null, null, null, 0, null, function1, 31, null);
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL, null, null, null, 0, null, function1, 31, null);
        Integer numValueOf3 = Integer.valueOf(this.LJ);
        ChangeEvent<V> changeEvent = this.LJI;
        String str = ")";
        if (changeEvent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(", origin: ");
            sb.append(changeEvent);
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                str = strRelease;
            }
        }
        return O.C("ChangeEvent(op: ", strValueOf, ", pos: ", numValueOf, ", toPos: ", numValueOf2, ", items: [", strJoinToString$default, "], olds: [", strJoinToString$default2, "], count: ", numValueOf3, str);
    }

    public ChangeEvent(int i, int i2, List items, List olds, int i3, int i4, ChangeEvent changeEvent, List copy, int i5) {
        items = (i5 & 4) != 0 ? C0CY1.LIZ : items;
        olds = (i5 & 8) != 0 ? C0CY1.LIZ : olds;
        i3 = (i5 & 16) != 0 ? 1 : i3;
        i4 = (i5 & 32) != 0 ? -1 : i4;
        changeEvent = (i5 & 64) != 0 ? null : changeEvent;
        copy = (i5 & 128) != 0 ? C0CY1.LIZ : copy;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(olds, "olds");
        Intrinsics.checkNotNullParameter(copy, "copy");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = items;
        this.LIZLLL = olds;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = changeEvent;
        this.LJII = copy;
    }
}
