package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0ZHL;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC887610YlA;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;

/* loaded from: classes15.dex */
public final class DiscussCommentBottomBarModule extends AbstractCommentBottomBarModule {
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(210));

    public final AtomicInteger S0() {
        return (AtomicInteger) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final void P0() {
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        super.P0();
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC887880Ylb) {
                obj = next;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) obj;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.LIZLLL(AFLambdaS379S0000000_21.get$arr$(27)).remove();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final int L0(InterfaceC887610YlA interfaceC887610YlA) {
        List<FeedStructModel> listY;
        Integer indexInFlatList;
        if (interfaceC887610YlA != null) {
            listY = interfaceC887610YlA.y(AFLambdaS379S0000000_21.get$arr$(26));
        } else {
            listY = null;
        }
        if (listY == null || !(!listY.isEmpty()) || (indexInFlatList = ((FeedStructModel) CollectionsKt___CollectionsKt.last((List) listY)).getIndexInFlatList()) == null) {
            return 0;
        }
        return indexInFlatList.intValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    public final void Q0(int i) {
        Object obj;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null) {
            return;
        }
        Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        final InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 == null) {
            return;
        }
        ThreadUtils.LIZJ(0L, new Runnable() { // from class: X.0YYR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
                if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                    interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(0, 0);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x025e A[PHI: r1
      0x025e: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v24 java.lang.String) binds: [B:62:0x025a, B:19:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0263 A[PHI: r1 r10
      0x0263: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v23 java.lang.String) binds: [B:65:0x025f, B:22:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0263: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v7 java.lang.String) binds: [B:65:0x025f, B:22:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int I0(com.ss.ugc.android.cachalot.core.model.FeedModel r17, com.ss.android.ugc.aweme.comment.model.Comment r18, X.C896350YzG r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.discuss.module.DiscussCommentBottomBarModule.I0(com.ss.ugc.android.cachalot.core.model.FeedModel, com.ss.android.ugc.aweme.comment.model.Comment, X.0YzG):int");
    }
}
