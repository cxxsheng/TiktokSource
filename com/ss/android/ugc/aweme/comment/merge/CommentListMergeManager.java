package com.ss.android.ugc.aweme.comment.merge;

import X.C1032030cr0;
import X.InterfaceC1035860cxB;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListMergeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(414));

    public static List LIZJ() {
        return (List) LIZ.getValue();
    }

    public static InterfaceC1035860cxB LIZ(C1032030cr0 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        for (InterfaceC1035860cxB interfaceC1035860cxB : LIZJ()) {
            if (interfaceC1035860cxB.LIZLLL(param)) {
                return interfaceC1035860cxB;
            }
        }
        return null;
    }

    public static InterfaceC1035860cxB LIZIZ(Comment comment) {
        if (comment == null) {
            return null;
        }
        for (InterfaceC1035860cxB interfaceC1035860cxB : LIZJ()) {
            if (interfaceC1035860cxB.LIZJ(comment) || interfaceC1035860cxB.LIZ(comment)) {
                return interfaceC1035860cxB;
            }
        }
        return null;
    }

    public static boolean LIZLLL(Comment comment) {
        if (comment == null) {
            return false;
        }
        Iterator it = LIZJ().iterator();
        while (it.hasNext()) {
            if (((InterfaceC1035860cxB) it.next()).LIZJ(comment)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJ(Comment comment) {
        if (comment == null) {
            return false;
        }
        for (InterfaceC1035860cxB interfaceC1035860cxB : LIZJ()) {
            if (interfaceC1035860cxB.LIZJ(comment) || interfaceC1035860cxB.LIZ(comment)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJFF(Comment comment) {
        if (comment == null) {
            return false;
        }
        Iterator it = LIZJ().iterator();
        while (it.hasNext()) {
            if (((InterfaceC1035860cxB) it.next()).LIZ(comment)) {
                return true;
            }
        }
        return false;
    }
}
