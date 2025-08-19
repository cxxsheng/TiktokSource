package com.ss.android.ugc.aweme.following.recent.unread;

import X.AbstractC19469610zb;
import X.AnonymousClass0212;
import X.C0G0B;
import X.C1301990jsQ;
import X.C19468310zO;
import X.C19468410zP;
import X.C19469210zX;
import X.C19469510za;
import X.C19469710zc;
import Y.AConsumerS125S0100000_38;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateApi;
import com.ss.android.ugc.aweme.following.recent.RecentlyUpdateViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UnreadRecentUpdateVM extends RecentlyUpdateViewModel {
    public final NextLiveData<AbstractC19469610zb> g;
    public final Lazy h;
    public final List<User> i;

    @Override // com.ss.android.ugc.aweme.following.recent.RecentlyUpdateViewModel, X.InterfaceC19466610z7
    public final void loadMore() {
        if (Intrinsics.areEqual(this.g.getValue(), C19469510za.LIZ)) {
            return;
        }
        this.b = false;
        C19468410zP c19468410zP = this.a;
        RecentUpdateApi.LIZ.getClass();
        RecentUpdateApi recentUpdateApiLIZ = C1301990jsQ.LIZ();
        String str = c19468410zP.LIZ;
        String str2 = c19468410zP.LIZIZ;
        C19468310zO c19468310zO = this.f;
        this.c = C0G0B.LIZ(recentUpdateApiLIZ.fetch(str, str2, c19468310zO.LIZ, 20, 1, 1, true, c19468310zO.LIZLLL, null, c19468410zP.LJFF)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 367), 73), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 368), 73), new Action() { // from class: X.10zU
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 369), 73));
    }

    @Override // com.ss.android.ugc.aweme.following.recent.RecentlyUpdateViewModel
    public final void refresh() {
        if (Intrinsics.areEqual(this.g.getValue(), C19469510za.LIZ)) {
            return;
        }
        this.b = true;
        C19468410zP c19468410zP = this.a;
        RecentUpdateApi.LIZ.getClass();
        this.c = C0G0B.LIZ(C1301990jsQ.LIZ().fetch(c19468410zP.LIZ, c19468410zP.LIZIZ, 0L, 20, 1, 0, true, 0, Zk1(), c19468410zP.LJFF)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 370), 73), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 371), 73), new Action() { // from class: X.10zV
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 372), 73));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadRecentUpdateVM(C19468410zP params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = new NextLiveData<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(params, 279));
        this.i = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.following.recent.RecentlyUpdateViewModel
    public final void al1(AnonymousClass0212 resp, int i) {
        List<User> listLIZLLL;
        Intrinsics.checkNotNullParameter(resp, "resp");
        bl1(resp.LJFF());
        C19468310zO c19468310zO = this.f;
        c19468310zO.LIZIZ = resp.LIZIZ();
        c19468310zO.LIZ = resp.LIZ();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                for (User user : this.f.LIZJ) {
                    String uid = user.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    if (hashSet.add(uid)) {
                        arrayList.add(user);
                    }
                }
            }
        } else {
            ((ArrayList) this.i).clear();
            List<User> listLJFF = resp.LJFF();
            if (listLJFF != null) {
                Iterator<T> it = listLJFF.iterator();
                while (it.hasNext()) {
                    ((ArrayList) this.i).add(it.next());
                }
            }
        }
        List<User> listLJFF2 = resp.LJFF();
        if (listLJFF2 != null) {
            for (User user2 : listLJFF2) {
                String uid2 = user2.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                if (hashSet.add(uid2)) {
                    arrayList.add(user2);
                }
            }
        }
        if (!((Boolean) this.h.getValue()).booleanValue() && (listLIZLLL = resp.LIZLLL()) != null) {
            for (User user3 : listLIZLLL) {
                String uid3 = user3.getUid();
                if (uid3 == null) {
                    uid3 = "";
                }
                if (hashSet.add(uid3)) {
                    arrayList.add(user3);
                }
            }
        }
        c19468310zO.LIZJ = arrayList;
        c19468310zO.LIZLLL = resp.LIZJ();
        NextLiveData<AbstractC19469610zb> nextLiveData = this.g;
        C19468310zO c19468310zO2 = this.f;
        List<? extends User> list = c19468310zO2.LIZJ;
        if (!c19468310zO2.LIZIZ || ((Boolean) this.h.getValue()).booleanValue()) {
            z = false;
        }
        nextLiveData.setValue(new C19469210zX(z, list, this.i, this.b));
        C19469710zc.LIZ(resp.LJFF());
        C19469710zc.LIZ(resp.LIZLLL());
    }
}
