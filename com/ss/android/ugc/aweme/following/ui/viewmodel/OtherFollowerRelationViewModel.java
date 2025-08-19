package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.AnonymousClass1110;
import X.C1294110jfi;
import X.C19343610fH;
import X.C194763111q;
import X.C194764111r;
import X.C194765111s;
import X.C194801113c;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.repository.FollowerRelationRepository;
import com.ss.android.ugc.aweme.hotsoon.core.api.follow.HtsFollowRelationItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class OtherFollowerRelationViewModel extends FollowerRelationViewModel<C194763111q> {
    public final NextLiveData<C194763111q> n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void ol1() {
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final NextLiveData<C194763111q> hl1() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void Zk1() {
        pl1(AFLambdaS396S0000000_38.get$arr$(209));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void al1() {
        pl1(new ALambdaS922S0100000_38(this, 451));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final Observable<HtsFollowRelationItemList> dl1() {
        Observable<HtsFollowRelationItemList> observableJust = Observable.just(new HtsFollowRelationItemList());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    /* renamed from: sl1, reason: merged with bridge method [inline-methods] */
    public final C194763111q fl1() {
        C194763111q value = this.n.getValue();
        if (value == null) {
            return new C194763111q(0);
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final Observable<FollowerItemList> gl1() {
        int i;
        FollowerRelationRepository followerRelationRepository = this.c;
        C194765111s c194765111s = this.a;
        String str = c194765111s.LIZ;
        String str2 = c194765111s.LIZIZ;
        long j = fl1().LIZJ;
        int i2 = fl1().LIZIZ;
        boolean z = fl1().LJ;
        if (this.o) {
            i = 3;
        } else if (z) {
            i = 2;
        } else {
            i = 1;
        }
        return followerRelationRepository.LJJ(new C194801113c(str, str2, j, i2, i, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), C1294110jfi.LIZIZ(), fl1().LJIIIZ, fl1().LJIILIIL));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherFollowerRelationViewModel(C194765111s param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.n = new NextLiveData<>();
    }

    public final void tl1(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        pl1(new ALambdaS511S0200000_38(this, (OtherFollowerRelationViewModel) list, (List<? extends Object>) 59));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void rl1(Function1<? super List<Object>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<Object> listEl1 = el1();
        if (listEl1 == null) {
            listEl1 = new ArrayList<>();
        }
        pl1(new ALambdaS261S0300000_38(this, (OtherFollowerRelationViewModel) listEl1, (List<? extends Object>) block, (Function1<? super List<Object>, Unit>) 14));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final Observable<FollowerItemList> il1(int i) {
        int i2;
        FollowerRelationRepository followerRelationRepository = this.c;
        C194765111s c194765111s = this.a;
        String str = c194765111s.LIZ;
        String str2 = c194765111s.LIZIZ;
        if (this.o) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        return followerRelationRepository.LJJ(new C194801113c(str, str2, 0L, 0, i2, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), C1294110jfi.LIZIZ(), 0, fl1().LJIILIIL));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final AnonymousClass1110 cl1(List list, FollowerItemList resp, boolean z) {
        long minTime;
        int i;
        int size;
        boolean z2;
        String strLJJLIIJ;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resp, "resp");
        C194763111q c194763111qFl1 = fl1();
        boolean zIsHasMore = resp.isHasMore();
        int offset = resp.getOffset();
        if (this.o) {
            minTime = resp.getMaxTime();
        } else {
            minTime = resp.getMinTime();
        }
        boolean zLJLI = resp.LJLI();
        if (z) {
            i = 1;
        } else {
            i = c194763111qFl1.LJFF + 1;
        }
        List<User> items = resp.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (!c194763111qFl1.LJIIIIZZ && !resp.LJJZZIII()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z3 = resp.f10220t;
        boolean z4 = resp.s;
        int iLJJZZI = resp.LJJZZI();
        String strLJJLIIJ2 = resp.LJJLIIJ();
        if (strLJJLIIJ2 != null && strLJJLIIJ2.length() != 0) {
            strLJJLIIJ = resp.LJJLIIJ();
            if (strLJJLIIJ == null) {
                strLJJLIIJ = "";
            }
        } else {
            strLJJLIIJ = c194763111qFl1.LJIIJ;
        }
        return C194763111q.LJIIIZ(c194763111qFl1, zIsHasMore, offset, minTime, zLJLI, i, size, z2, iLJJZZI, strLJJLIIJ, new C194764111r(list, !z, 4), 0, resp.LJJZ(), z3, z4, resp.LJJLJ(), 4232);
    }
}
