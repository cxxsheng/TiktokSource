package com.ss.android.ugc.aweme.feedliveshare.operators;

import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.C10LS;
import X.C202556147j;
import X.C202557147k;
import X.InterfaceC202568147v;
import X.InterfaceC202594148v;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes36.dex */
public final class LongVideoOperator extends HostRecommendFeedOperator {
    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator, X.AbstractC202569147w
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator, X.InterfaceC202542146v
    public final String getTag() {
        return "LongVideo";
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator, X.InterfaceC202542146v
    public final List<Aweme> getItems() {
        return this.LJFF.getItems();
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final boolean LJIIIIZZ() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 == null || !anonymousClass1478.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC202569147w
    public final void LJIJ() {
        if (this.LJFF.getItems().isEmpty()) {
            return;
        }
        this.LIZJ = this.LIZJ;
        InterfaceC202594148v interfaceC202594148v = this.LIZIZ;
        if (interfaceC202594148v != null) {
            interfaceC202594148v.LJIJ(this.LIZJ, TypeIntrinsics.asMutableList(this.LJFF.getItems()), LIZIZ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoOperator(C10LS startShareParam) {
        super(startShareParam);
        Intrinsics.checkNotNullParameter(startShareParam, "startShareParam");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator
    public final C202557147k LJIJI(C202556147j c202556147j) {
        String roomId;
        C202557147k c202557147k = new C202557147k();
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            roomId = anonymousClass1478.getRoomId();
        } else {
            roomId = null;
        }
        c202557147k.LIZLLL = 2;
        c202557147k.LIZJ = roomId;
        c202557147k.LJFF = false;
        c202557147k.LJ = 0;
        return c202557147k;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator, X.AbstractC202569147w, X.InterfaceC202542146v
    public final void LIZLLL(FeedShareFragmentPanel panel, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        super.LIZLLL(panel, z);
        String roomId = null;
        if (this.LIZLLL && !this.LJFF.getItems().isEmpty()) {
            this.LJ.onSuccess();
            if (this.LJFF.getItems().size() == 1 && LJIIIIZZ()) {
                LJIIIZ(4, null, false);
                return;
            }
            return;
        }
        C10LS c10ls = this.LIZ;
        FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo = c10ls.LIZJ;
        Aweme aweme = c10ls.LIZIZ;
        if (aweme == null) {
            if (feedShareAwemeSimpleInfo != null) {
                this.LJFF.mIsLoading = true;
                FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
                if (feedShareCommandViewModel != null) {
                    Long l = c10ls.LJIIJJI;
                    if (l != null) {
                        roomId = String.valueOf(l);
                    } else {
                        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                        if (anonymousClass1478 != null) {
                            roomId = anonymousClass1478.getRoomId();
                        }
                    }
                    feedShareCommandViewModel.al1(feedShareAwemeSimpleInfo, roomId, new ALambdaS924S0100000_40(this, 138));
                    return;
                }
                return;
            }
            return;
        }
        FeedShareHostRecommendModel feedShareHostRecommendModel = this.LJFF;
        feedShareHostRecommendModel.mIsLoading = false;
        feedShareHostRecommendModel.LJJ(aweme);
        this.LJ.onSuccess();
        if (!LJIIIIZZ()) {
            return;
        }
        LJIIIZ(4, null, false);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator, X.AbstractC202569147w, X.InterfaceC202542146v
    public final void LJI(InterfaceC202568147v view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view, z);
        String roomId = null;
        if (this.LIZLLL && !this.LJFF.getItems().isEmpty()) {
            this.LJ.onSuccess();
            if (this.LJFF.getItems().size() == 1 && LJIIIIZZ()) {
                LJIIIZ(4, null, false);
                return;
            }
            return;
        }
        C10LS c10ls = this.LIZ;
        FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo = c10ls.LIZJ;
        Aweme aweme = c10ls.LIZIZ;
        if (aweme == null) {
            if (feedShareAwemeSimpleInfo != null) {
                this.LJFF.mIsLoading = true;
                FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
                if (feedShareCommandViewModel != null) {
                    Long l = c10ls.LJIIJJI;
                    if (l != null) {
                        roomId = String.valueOf(l);
                    } else {
                        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                        if (anonymousClass1478 != null) {
                            roomId = anonymousClass1478.getRoomId();
                        }
                    }
                    feedShareCommandViewModel.al1(feedShareAwemeSimpleInfo, roomId, new ALambdaS924S0100000_40(this, 139));
                    return;
                }
                return;
            }
            return;
        }
        FeedShareHostRecommendModel feedShareHostRecommendModel = this.LJFF;
        feedShareHostRecommendModel.mIsLoading = false;
        feedShareHostRecommendModel.LJJ(aweme);
        this.LJ.onSuccess();
        if (!LJIIIIZZ()) {
            return;
        }
        LJIIIZ(4, null, false);
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final void LJIIIZ(int i, C202556147j c202556147j, boolean z) {
        if (!LJIIIIZZ()) {
            return;
        }
        super.LJIIIZ(i, c202556147j, z);
    }
}
