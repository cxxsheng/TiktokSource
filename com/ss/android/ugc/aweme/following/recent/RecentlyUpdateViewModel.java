package com.ss.android.ugc.aweme.following.recent;

import X.AbstractC19467110zC;
import X.AnonymousClass0212;
import X.C0G0B;
import X.C1301990jsQ;
import X.C19343010fB;
import X.C19467010zB;
import X.C19467310zE;
import X.C19468310zO;
import X.C19468410zP;
import X.C19469710zc;
import X.C556160Lkp;
import X.InterfaceC19466610z7;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class RecentlyUpdateViewModel extends ViewModel implements InterfaceC19466610z7 {
    public final C19468410zP a;
    public boolean b;
    public Disposable c;
    public final NextLiveData<AbstractC19467110zC> d;
    public final NextLiveData<Long> e;
    public final C19468310zO f;

    @Override // X.InterfaceC19466610z7
    public final C19468410zP getParam() {
        return this.a;
    }

    @Override // X.InterfaceC19466610z7
    public final C19468310zO getPayload() {
        return this.f;
    }

    @Override // X.InterfaceC19466610z7
    public final boolean hasMore() {
        return this.f.LIZIZ;
    }

    @Override // X.InterfaceC19466610z7
    public final int Wl0() {
        return this.f.LIZJ.size();
    }

    public final void Yk1() {
        super.onCleared();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String Zk1() {
        if ("homepage_hot".equals(this.a.LIZJ)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("follow_update_bar");
            arrayList.add("follow_update_tag");
            if (CollectionsKt___CollectionsKt.contains(arrayList, this.a.LIZLLL) && !TextUtils.isEmpty(this.a.LJ)) {
                return this.a.LJ;
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC19466610z7
    public void loadMore() {
        int i;
        if (Intrinsics.areEqual(this.d.getValue(), C19467310zE.LIZ)) {
            return;
        }
        this.b = false;
        RecentUpdateApi.LIZ.getClass();
        RecentUpdateApi recentUpdateApiLIZ = C1301990jsQ.LIZ();
        C19468410zP c19468410zP = this.a;
        String str = c19468410zP.LIZ;
        String str2 = c19468410zP.LIZIZ;
        long j = this.f.LIZ;
        String str3 = c19468410zP.LIZJ;
        boolean z = true;
        if (!Intrinsics.areEqual(str3, "following") && Intrinsics.areEqual(str3, "homepage_follow")) {
            i = 1;
        } else {
            i = 2;
        }
        String str4 = this.a.LIZJ;
        if (Intrinsics.areEqual(str4, "following") || !Intrinsics.areEqual(str4, "homepage_follow")) {
            z = false;
        }
        this.c = C0G0B.LIZ(recentUpdateApiLIZ.fetch(str, str2, j, 20, i, 1, z, this.f.LIZLLL, null, false)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 359), 71), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 360), 71), new Action() { // from class: X.10zS
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 361), 71));
    }

    public void refresh() {
        int i;
        if (!Intrinsics.areEqual(this.d.getValue(), C19467310zE.LIZ)) {
            boolean z = true;
            this.b = true;
            RecentUpdateApi.LIZ.getClass();
            RecentUpdateApi recentUpdateApiLIZ = C1301990jsQ.LIZ();
            C19468410zP c19468410zP = this.a;
            String str = c19468410zP.LIZ;
            String str2 = c19468410zP.LIZIZ;
            String str3 = c19468410zP.LIZJ;
            if (!Intrinsics.areEqual(str3, "following") && Intrinsics.areEqual(str3, "homepage_follow")) {
                i = 1;
            } else {
                i = 2;
            }
            String str4 = this.a.LIZJ;
            if (Intrinsics.areEqual(str4, "following") || !Intrinsics.areEqual(str4, "homepage_follow")) {
                z = false;
            }
            this.c = C0G0B.LIZ(recentUpdateApiLIZ.fetch(str, str2, 0L, 20, i, 0, z, 0, Zk1(), false)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 362), 71), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 363), 71), new Action() { // from class: X.10zT
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 364), 71));
        }
    }

    public RecentlyUpdateViewModel(C19468410zP param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = true;
        this.d = new NextLiveData<>();
        this.e = new NextLiveData<>();
        this.f = new C19468310zO(null, 31);
    }

    public final void bl1(List<? extends User> list) {
        if (list != null && !list.isEmpty()) {
            C556160Lkp.LIZ.LJJJJJ();
            BasicUserService basicUserService = BasicUserService.LIZ;
            C19343010fB c19343010fB = SyncConfig.Companion;
            AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(194);
            c19343010fB.getClass();
            basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), list);
        }
    }

    public void al1(AnonymousClass0212 resp, int i) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        bl1(resp.LJFF());
        C19468310zO c19468310zO = this.f;
        c19468310zO.LIZIZ = resp.LIZIZ();
        c19468310zO.LIZ = resp.LIZ();
        List<User> listLJFF = resp.LJFF();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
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
        if (listLJFF != null) {
            for (User user2 : listLJFF) {
                String uid2 = user2.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                if (hashSet.add(uid2)) {
                    arrayList.add(user2);
                }
            }
        }
        c19468310zO.LIZJ = arrayList;
        c19468310zO.LIZLLL = resp.LIZJ();
        NextLiveData<AbstractC19467110zC> nextLiveData = this.d;
        C19468310zO c19468310zO2 = this.f;
        nextLiveData.setValue(new C19467010zB(c19468310zO2.LIZJ, c19468310zO2.LIZIZ, this.b));
        C19469710zc.LIZ(resp.LJFF());
    }
}
