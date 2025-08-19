package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree;

import X.C1042140d7J;
import X.C1045200dCF;
import X.C1047880dGZ;
import X.C20224513y4;
import X.C602602Gn;
import X.InterfaceC1045520dCl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFixDuplicateDataSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes18.dex */
public final class CommentVTree implements InterfaceC1045520dCl {
    public CommentRoot<?> LIZ;
    public final List<C1045200dCF> LIZIZ = new ArrayList();
    public final Map<String, C1045200dCF> LIZJ = new LinkedHashMap();

    @Override // X.InterfaceC1045520dCl
    public final Map<String, C1045200dCF> LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1045520dCl
    public final List<C1045200dCF> LIZIZ() {
        return this.LIZIZ;
    }

    public final void LJI() {
        ((ArrayList) this.LIZIZ).clear();
        ((LinkedHashMap) this.LIZJ).clear();
    }

    public final void LJIIIIZZ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1045200dCF c1045200dCFLJIIL = LJIIL(comment, this.LIZJ);
        if (c1045200dCFLJIIL == null) {
            return;
        }
        ((ArrayList) this.LIZIZ).remove(c1045200dCFLJIIL);
    }

    public final void LJIIIZ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.LIZJ).get(C1047880dGZ.LJ(comment));
        if (c1045200dCF == null) {
            return;
        }
        c1045200dCF.LIZIZ.remove(comment);
    }

    public static C1045200dCF LJII(Comment comment) {
        ArrayList arrayList = new ArrayList();
        List<Comment> replyComments = comment.getReplyComments();
        if (replyComments != null) {
            Iterator<T> it = replyComments.iterator();
            while (it.hasNext()) {
                C20224513y4.LIZ(it.next(), arrayList);
            }
        }
        return new C1045200dCF(comment, arrayList);
    }

    public static int LJIIJ(C1045200dCF c1045200dCF) {
        Comment comment;
        List<? extends Comment> list = c1045200dCF.LIZJ;
        if (list != null && !list.isEmpty()) {
            List<Comment> list2 = c1045200dCF.LIZIZ;
            List<? extends Comment> list3 = c1045200dCF.LIZJ;
            if (list3 != null) {
                comment = list3.get(0);
            } else {
                comment = null;
            }
            return CollectionsKt___CollectionsKt.indexOf((List<? extends Comment>) list2, comment);
        }
        return c1045200dCF.LIZIZ.size();
    }

    public final boolean LJIIJJI(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Map<String, C1045200dCF> map = this.LIZJ;
        String cid = comment.getCid();
        if (cid == null) {
            cid = "";
        }
        if (((LinkedHashMap) map).get(cid) == null) {
            if (((LinkedHashMap) this.LIZJ).get(comment.getFakeId()) == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LJIILIIL(List<C1045200dCF> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        for (C1045200dCF c1045200dCF : nodes) {
            LJIIL(c1045200dCF.LIZ, this.LIZJ);
        }
        ((ArrayList) this.LIZIZ).removeAll(nodes);
    }

    public final void LJIILJJIL(C1045200dCF node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Map<String, C1045200dCF> map = this.LIZJ;
        TypeIntrinsics.asMutableMap(map).remove(node.LIZ.getCid());
        this.LIZJ.remove(node.LIZ.getFakeId());
        ((ArrayList) this.LIZIZ).remove(node);
    }

    public final void LJIILL(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1045200dCF c1045200dCFLJFF = CommentVTreeExtKt.LJFF(this, comment);
        if (c1045200dCFLJFF == null) {
            return;
        }
        List<Comment> replyComments = c1045200dCFLJFF.LIZIZ;
        Intrinsics.checkNotNullParameter(replyComments, "replyComments");
        C1045200dCF c1045200dCF = new C1045200dCF(comment, replyComments);
        ((ArrayList) this.LIZIZ).set(C602602Gn.LIZ(this.LIZIZ, new ALambdaS908S0100000_24(comment, 192)), c1045200dCF);
        Comment comment2 = c1045200dCF.LIZ;
        String cid = comment2.getCid();
        String fakeId = comment2.getFakeId();
        if (cid != null && cid.length() != 0 && (this.LIZJ.containsKey(cid) || this.LIZJ.containsKey(fakeId))) {
            this.LIZJ.put(cid, c1045200dCF);
            this.LIZJ.remove(comment2.getFakeId());
        } else {
            if (fakeId.length() > 0 && this.LIZJ.containsKey(fakeId)) {
                this.LIZJ.put(fakeId, c1045200dCF);
                return;
            }
            Map<String, C1045200dCF> map = this.LIZJ;
            if (cid == null) {
                cid = fakeId;
            }
            map.put(cid, c1045200dCF);
        }
    }

    public final List<C1045200dCF> LIZLLL(List<? extends Comment> comments) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        if (((Boolean) CommentFixDuplicateDataSettings.LIZ.getValue()).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            for (Comment comment : comments) {
                if (IMExtensionsKt.isNonNullOrEmpty(comment.getCid()) && !this.LIZJ.containsKey(comment.getCid())) {
                    C1045200dCF c1045200dCFLJII = LJII(comment);
                    ((ArrayList) this.LIZIZ).add(c1045200dCFLJII);
                    this.LIZJ.put(C1042140d7J.LJ(comment), c1045200dCFLJII);
                    arrayList.add(c1045200dCFLJII);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : comments) {
            Comment comment2 = (Comment) obj;
            if (IMExtensionsKt.isNonNullOrEmpty(comment2.getCid()) && !this.LIZJ.containsKey(comment2.getCid())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Comment comment3 = (Comment) it.next();
            C1045200dCF c1045200dCFLJII2 = LJII(comment3);
            ((ArrayList) this.LIZIZ).add(c1045200dCFLJII2);
            this.LIZJ.put(C1042140d7J.LJ(comment3), c1045200dCFLJII2);
            arrayList3.add(c1045200dCFLJII2);
        }
        return arrayList3;
    }

    public static C1045200dCF LJIIL(Comment comment, Map map) {
        String cid = comment.getCid();
        if (cid == null || cid.length() == 0) {
            cid = comment.getFakeId();
        }
        return (C1045200dCF) map.remove(cid);
    }

    public final void LJ(Comment comment, String firstLevelCid) {
        Intrinsics.checkNotNullParameter(firstLevelCid, "firstLevelCid");
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.LIZJ).get(firstLevelCid);
        if (c1045200dCF == null || LJIIJ(c1045200dCF) < 0) {
            return;
        }
        c1045200dCF.LIZIZ.add(LJIIJ(c1045200dCF), comment);
        Comment comment2 = c1045200dCF.LIZ;
        comment2.setReplyCommentTotal(comment2.getReplyCommentTotal() + 1);
    }

    public final void LIZJ(int i, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        String strLJ = C1042140d7J.LJ(comment);
        if (IMExtensionsKt.isNonNullOrEmpty(strLJ) && !this.LIZJ.containsKey(strLJ) && i >= 0 && i < ((ArrayList) this.LIZIZ).size() + 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addComment index:");
            sb.append(i);
            sb.append(", cid:");
            sb.append(comment.getCid());
            sb.append(" fakeId:");
            sb.append(comment.getFakeId());
            ALog.d("CommentVTree", StringBuilderCache.release(sb));
            C1045200dCF c1045200dCFLJII = LJII(comment);
            ((ArrayList) this.LIZIZ).add(i, c1045200dCFLJII);
            this.LIZJ.put(strLJ, c1045200dCFLJII);
        }
    }

    public final List<Comment> LJFF(String firstLevelCid, List<? extends Comment> comments) {
        Intrinsics.checkNotNullParameter(firstLevelCid, "firstLevelCid");
        Intrinsics.checkNotNullParameter(comments, "comments");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.LIZJ).get(firstLevelCid);
        if (c1045200dCF == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : comments) {
            if (!c1045200dCF.LIZIZ.contains(obj)) {
                arrayList.add(obj);
            }
        }
        c1045200dCF.LIZIZ.addAll(arrayList);
        return arrayList;
    }

    public final void LJIILLIIL(Comment comment, String firstLevelCid) {
        Intrinsics.checkNotNullParameter(firstLevelCid, "firstLevelCid");
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.LIZJ).get(firstLevelCid);
        if (c1045200dCF == null) {
            return;
        }
        List<Comment> list = c1045200dCF.LIZIZ;
        ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(comment, 193);
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Boolean) aLambdaS908S0100000_24.invoke(list.get(i))).booleanValue()) {
                list.set(i, comment);
            }
        }
    }
}
