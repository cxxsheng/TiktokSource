package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree;

import X.C1045200dCF;
import X.InterfaceC1045520dCl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.ALambdaS75S1000000_24;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentVTreeExtKt {
    public static final Comment LIZJ(CommentVTree commentVTree, String str) {
        Intrinsics.checkNotNullParameter(commentVTree, "<this>");
        return LIZIZ(commentVTree, new ALambdaS75S1000000_24(str, 1));
    }

    public static final Comment LIZLLL(CommentVTree commentVTree, String str) {
        Intrinsics.checkNotNullParameter(commentVTree, "<this>");
        return LIZIZ(commentVTree, new ALambdaS52S1000000_1(str, 5));
    }

    public static final Comment LIZ(InterfaceC1045520dCl interfaceC1045520dCl, Comment comment) {
        Intrinsics.checkNotNullParameter(interfaceC1045520dCl, "<this>");
        Intrinsics.checkNotNullParameter(comment, "comment");
        return LIZIZ(interfaceC1045520dCl, new ALambdaS908S0100000_24(comment, 194));
    }

    public static final Comment LIZIZ(InterfaceC1045520dCl interfaceC1045520dCl, Function1<? super Comment, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(interfaceC1045520dCl, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<T> it = interfaceC1045520dCl.LIZIZ().iterator();
        while (it.hasNext()) {
            Comment commentLIZ = ((C1045200dCF) it.next()).LIZ(new ALambdaS885S0100000_1(predicate, (Function1<? super Boolean, Unit>) 90));
            if (commentLIZ != null) {
                return commentLIZ;
            }
        }
        return null;
    }

    public static final C1045200dCF LJ(CommentVTree commentVTree, Function1 predicate) {
        Intrinsics.checkNotNullParameter(commentVTree, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (C1045200dCF c1045200dCF : commentVTree.LIZIZ) {
            if (c1045200dCF.LIZ(new ALambdaS885S0100000_1(predicate, (Function1<? super Boolean, Unit>) 91)) != null) {
                return c1045200dCF;
            }
        }
        return null;
    }

    public static final C1045200dCF LJFF(InterfaceC1045520dCl interfaceC1045520dCl, Comment comment) {
        Intrinsics.checkNotNullParameter(interfaceC1045520dCl, "<this>");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Map<String, C1045200dCF> mapLIZ = interfaceC1045520dCl.LIZ();
        String cid = comment.getCid();
        if (cid == null) {
            cid = "";
        }
        C1045200dCF c1045200dCF = mapLIZ.get(cid);
        if (c1045200dCF == null) {
            return interfaceC1045520dCl.LIZ().get(comment.getFakeId());
        }
        return c1045200dCF;
    }
}
