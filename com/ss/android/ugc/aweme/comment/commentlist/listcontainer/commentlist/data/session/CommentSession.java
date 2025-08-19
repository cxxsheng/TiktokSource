package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.session;

import X.AbstractC1045160dCB;
import X.C08TW;
import X.C1045200dCF;
import X.C1045340dCT;
import X.InterfaceC1045530dCm;
import X.InterfaceC1045570dCq;
import X.InterfaceC1045580dCr;
import X.InterfaceC1045590dCs;
import X.InterfaceC1045780dDB;
import X.InterfaceC1045790dDC;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes18.dex */
public final class CommentSession extends AbstractC1045160dCB {
    public final String i;
    public final CommentVTree j;
    public final List<InterfaceC1045570dCq> k;

    @Override // X.AbstractC1045160dCB, X.InterfaceC1045800dDD
    public final String getSessionId() {
        return this.i;
    }

    @Override // X.AbstractC1045160dCB
    public final CommentRoot<?> LJII() {
        return this.j.LIZ;
    }

    @Override // X.AbstractC1045160dCB
    public final int LJIILJJIL() {
        return ((ArrayList) this.j.LIZIZ).size();
    }

    @Override // X.AbstractC1045160dCB
    public final int LJIIIZ() {
        Iterator<C1045200dCF> it = this.j.LIZIZ.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().LIZIZ().size();
        }
        return size;
    }

    @Override // X.AbstractC1045160dCB
    public final void LJIILL() {
        Iterator<InterfaceC1045570dCq> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.AbstractC1045160dCB
    public final List<Comment> LJIIIIZZ() {
        List<C1045200dCF> list = this.j.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C1045200dCF) it.next()).LIZ);
        }
        return arrayList;
    }

    @Override // X.AbstractC1045160dCB
    public final void LJIJ(CommentRoot<?> commentRoot) {
        this.j.LIZ = commentRoot;
    }

    @Override // X.AbstractC1045160dCB
    public final C1045200dCF LJFF(String str) {
        return (C1045200dCF) ((LinkedHashMap) this.j.LIZJ).get(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentSession(String sessionId) {
        super(sessionId);
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.i = sessionId;
        this.j = new CommentVTree();
        this.k = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.arch.model.DataModel
    public final void LIZJ(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            ((InterfaceC1045570dCq) it.next()).LIZJ(event, this.j);
        }
    }

    @Override // X.AbstractC1045160dCB
    public final int LJIIJ(String parentCid) {
        List<Comment> list;
        Intrinsics.checkNotNullParameter(parentCid, "parentCid");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.j.LIZJ).get(parentCid);
        if (c1045200dCF != null && (list = c1045200dCF.LIZIZ) != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.AbstractC1045160dCB
    public final List<Comment> LJIIJJI(String parentCid) {
        Intrinsics.checkNotNullParameter(parentCid, "parentCid");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.j.LIZJ).get(parentCid);
        if (c1045200dCF != null) {
            return c1045200dCF.LIZIZ;
        }
        return null;
    }

    @Override // X.AbstractC1045160dCB
    public final Comment LJ(Comment comment) {
        Object next;
        Iterator it = ((ArrayList) this.j.LIZIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1045200dCF) next).LIZ(new ALambdaS888S0100000_4(comment, 157)) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1045200dCF c1045200dCF = (C1045200dCF) next;
        if (c1045200dCF == null) {
            return null;
        }
        return c1045200dCF.LIZ;
    }

    @Override // X.AbstractC1045160dCB
    public final int LJI(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Iterator it = ((ArrayList) this.j.LIZIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(((C1045200dCF) it.next()).LIZ.getCid(), cid)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // X.AbstractC1045160dCB
    public final boolean LJIILIIL(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentVTree commentVTree = this.j;
        commentVTree.getClass();
        if (((ArrayList) commentVTree.LIZIZ).size() != 1) {
            return false;
        }
        if (!Intrinsics.areEqual(((C1045200dCF) ((ArrayList) commentVTree.LIZIZ).get(0)).LIZ.getCid(), comment.getCid()) && !Intrinsics.areEqual(((C1045200dCF) ((ArrayList) commentVTree.LIZIZ).get(0)).LIZ.getFakeId(), comment.getFakeId())) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1045160dCB
    public final void LJIILLIIL(String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        ((ArrayList) this.k).clear();
        List<InterfaceC1045570dCq> list = this.k;
        String sessionId = this.i;
        CommentVTree commentVTree = this.j;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(commentVTree, "commentVTree");
        InterfaceC1045530dCm interfaceC1045530dCmLIZ = C1045340dCT.LIZ(region);
        ((ArrayList) list).addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1045570dCq[]{interfaceC1045530dCmLIZ.LIZ(InterfaceC1045590dCs.class, sessionId, commentVTree, this), interfaceC1045530dCmLIZ.LIZ(InterfaceC1045580dCr.class, sessionId, commentVTree, this), interfaceC1045530dCmLIZ.LIZ(InterfaceC1045790dDC.class, sessionId, commentVTree, this), interfaceC1045530dCmLIZ.LIZ(InterfaceC1045780dDB.class, sessionId, commentVTree, this)}));
    }

    @Override // X.AbstractC1045160dCB
    public final void LJIIZILJ(Comment comment) {
        String fakeId;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Iterator it = ((ArrayList) this.j.LIZIZ).iterator();
        while (it.hasNext()) {
            C1045200dCF c1045200dCF = (C1045200dCF) it.next();
            Comment comment2 = c1045200dCF.LIZ;
            String fakeId2 = "";
            if (StringUtilsKt.isNonNullOrEmpty(comment2.getCid())) {
                fakeId = comment2.getCid();
                if (fakeId == null) {
                    fakeId = "";
                }
            } else {
                fakeId = comment2.getFakeId();
            }
            if (StringUtilsKt.isNonNullOrEmpty(comment.getCid())) {
                String cid = comment.getCid();
                if (cid != null) {
                    fakeId2 = cid;
                }
            } else {
                fakeId2 = comment.getFakeId();
            }
            if (Intrinsics.areEqual(fakeId, fakeId2)) {
                it.remove();
                Map<String, C1045200dCF> map = this.j.LIZJ;
                TypeIntrinsics.asMutableMap(map).remove(comment.getCid());
            } else if (c1045200dCF.LIZIZ.remove(comment)) {
                Comment comment3 = c1045200dCF.LIZ;
                comment3.setReplyCommentTotal(Math.max(comment3.getReplyCommentTotal() - 1, 0L));
            }
        }
    }

    @Override // X.AbstractC1045160dCB
    public final boolean LJIIL(String cid, String replyToCid) {
        List<Comment> list;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(replyToCid, "replyToCid");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) this.j.LIZJ).get(replyToCid);
        if (c1045200dCF != null && (list = c1045200dCF.LIZIZ) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Comment) it.next()).getCid(), cid)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
