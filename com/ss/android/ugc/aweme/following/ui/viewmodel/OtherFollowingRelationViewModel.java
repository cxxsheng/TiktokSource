package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.C111L;
import X.C1294110jfi;
import X.C19343610fH;
import X.C194762111p;
import X.C194764111r;
import X.C194765111s;
import X.C194799113a;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.following.repository.FollowingRelationRepository;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class OtherFollowingRelationViewModel extends FollowingRelationViewModel<C194762111p> {

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<C194762111p> f10246m;

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final NextLiveData<C194762111p> fl1() {
        return this.f10246m;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final void Zk1() {
        pl1(AFLambdaS396S0000000_38.get$arr$(210));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    /* renamed from: rl1, reason: merged with bridge method [inline-methods] */
    public final C194762111p dl1() {
        C194762111p value = this.f10246m.getValue();
        if (value == null) {
            return new C194762111p(0);
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final Observable<FollowingItemList> el1() {
        int i;
        long j = dl1().LJIILJJIL;
        dl1();
        FollowingRelationRepository followingRelationRepository = this.f;
        C194765111s c194765111s = this.a;
        String str = c194765111s.LIZ;
        String str2 = c194765111s.LIZIZ;
        int i2 = dl1().LJIILIIL;
        if (dl1().LJIILLIIL) {
            i = 2;
        } else {
            i = 1;
        }
        return followingRelationRepository.LJJ(new C194799113a(str, str2, j, i2, i, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), C1294110jfi.LIZIZ(), dl1().LJIIJ, this.d, 0L, 0, dl1().LJIL, null, 0, 55296));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherFollowingRelationViewModel(C194765111s param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.f10246m = new NextLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final void ql1(Function1<? super List<Object>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<Object> listCl1 = cl1();
        if (listCl1 == null) {
            listCl1 = new ArrayList<>();
        }
        pl1(new ALambdaS261S0300000_38(this, (OtherFollowingRelationViewModel) listCl1, (List<? extends Object>) block, (Function1<? super List<Object>, Unit>) 15));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final Observable<FollowingItemList> gl1(int i, int i2) {
        FollowingRelationRepository followingRelationRepository = this.f;
        C194765111s c194765111s = this.a;
        return followingRelationRepository.LJJ(new C194799113a(c194765111s.LIZ, c194765111s.LIZIZ, 0L, 0, 2, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), C1294110jfi.LIZIZ(), 0, this.d, 0L, 0, dl1().LJIL, null, 0, 53248));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final C111L bl1(List list, FollowingItemList resp, boolean z) {
        boolean z2;
        String strLJJLIIIJLJLI;
        int i;
        int size;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resp, "resp");
        C194762111p c194762111pDl1 = dl1();
        Intrinsics.checkNotNull(c194762111pDl1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowingListPayload");
        if (!c194762111pDl1.LJIIIIZZ && !resp.LJJLL()) {
            z2 = false;
        } else {
            z2 = true;
        }
        int iLJJLJLI = resp.LJJLJLI();
        String strLJJLIIIJLJLI2 = resp.LJJLIIIJLJLI();
        if (strLJJLIIIJLJLI2 != null && strLJJLIIIJLJLI2.length() != 0) {
            strLJJLIIIJLJLI = resp.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
        } else {
            strLJJLIIIJLJLI = c194762111pDl1.LJIIJJI;
        }
        boolean zIsHasMore = resp.isHasMore();
        boolean z3 = resp.o;
        boolean z4 = resp.n;
        int offset = resp.getOffset();
        long minTime = resp.getMinTime();
        long maxTime = resp.getMaxTime();
        boolean zLJJLIIJ = resp.LJJLIIJ();
        if (z) {
            i = 1;
        } else {
            i = dl1().LJIIZILJ + 1;
        }
        List<User> items = resp.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        return C194762111p.LJIIIIZZ(c194762111pDl1, z2, iLJJLJLI, strLJJLIIIJLJLI, zIsHasMore, offset, minTime, maxTime, zLJJLIIJ, i, size, resp.getLogPbBean(), new C194764111r(list, !z, 4), 0, resp.LJJLJ(), z3, z4, resp.LJJLIIIJLLLLLLLZ(), 8194);
    }
}
