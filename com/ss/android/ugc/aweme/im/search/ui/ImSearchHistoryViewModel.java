package com.ss.android.ugc.aweme.im.search.ui;

import X.C1853530yE0;
import X.C1857200yJv;
import X.C559630LqQ;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS87S1000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImSearchHistoryViewModel extends ViewModel {
    public final CopyOnWriteArrayList<C1857200yJv> a = new CopyOnWriteArrayList<>();
    public final HashSet<String> b = new HashSet<>();

    public final void Yk1(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.a, (Function1) new ALambdaS87S1000000_36(conversationId, 4));
        this.b.add(conversationId);
        C1853530yE0.LJ(new ArrayList(this.a));
    }

    public final void Zk1(int i) {
        if (i == 0) {
            return;
        }
        if (i >= 0 && i < this.a.size()) {
            this.a.add(0, this.a.remove(i));
            C1853530yE0.LJ(new ArrayList(this.a));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("index ");
            sb.append(i);
            sb.append(", size ");
            sb.append(this.a.size());
            C559630LqQ.LJI(new IndexOutOfBoundsException(StringBuilderCache.release(sb)), false, false, 12);
        }
    }

    public final void al1(String noticeSessionId, AppImageUri appImageUri, String str) {
        boolean z;
        C1857200yJv next;
        Intrinsics.checkNotNullParameter(noticeSessionId, "noticeSessionId");
        Iterator<C1857200yJv> it = this.a.iterator();
        while (true) {
            z = false;
            if (it.hasNext()) {
                next = it.next();
                C1857200yJv c1857200yJv = next;
                if (c1857200yJv.LJII() == -1 && Intrinsics.areEqual(c1857200yJv.LJ(), noticeSessionId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1857200yJv c1857200yJv2 = next;
        if (c1857200yJv2 != null) {
            if (!Intrinsics.areEqual(c1857200yJv2.LIZJ(), appImageUri)) {
                c1857200yJv2.LJIIIIZZ(appImageUri);
                z = true;
            }
            if (!Intrinsics.areEqual(c1857200yJv2.LIZLLL(), str)) {
                c1857200yJv2.LJIIIZ(str);
            } else if (!z) {
                return;
            }
            C1853530yE0.LJ(new ArrayList(this.a));
        }
    }
}
