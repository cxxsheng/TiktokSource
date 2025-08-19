package com.ss.android.ugc.aweme.feedliveshare.operators;

import X.AbstractC1023460cdB;
import X.AbstractC202569147w;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1481;
import X.AnonymousClass1486;
import X.C0G64;
import X.C10LS;
import X.C202556147j;
import X.C202557147k;
import X.InterfaceC202568147v;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class HostRecommendFeedOperator extends AbstractC202569147w<FeedShareHostRecommendModel, AnonymousClass1481> {
    public final AnonymousClass1481 LJ;
    public final FeedShareHostRecommendModel LJFF;

    @Override // X.AbstractC202569147w
    public boolean LJII() {
        return !(this instanceof LongVideoOperator);
    }

    @Override // X.AbstractC202569147w
    public void LJIILL() {
    }

    @Override // X.InterfaceC202542146v
    public String getTag() {
        return "HostRecommend";
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final BaseListPresenter LIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC202569147w
    public final C0G64 LJIIL() {
        return this.LJFF;
    }

    @Override // X.AbstractC202569147w
    public final AnonymousClass1486 LJIILIIL() {
        return this.LJ;
    }

    @Override // X.AbstractC202569147w
    /* renamed from: LJIILJJIL */
    public final AnonymousClass1486 LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC202542146v
    public List<Aweme> getItems() {
        return this.LJFF.getItems();
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final void onDestroyView() {
        super.onDestroyView();
        FeedShareHostRecommendModel feedShareHostRecommendModel = this.LJFF;
        feedShareHostRecommendModel.mIsLoading = false;
        feedShareHostRecommendModel.a.dispose();
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final boolean LIZIZ() {
        T t2;
        AnonymousClass1481 anonymousClass1481 = this.LJ;
        if (anonymousClass1481 == null || (t2 = anonymousClass1481.mModel) == 0 || !((AbstractC1023460cdB) t2).isHasMore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final void LJ() {
        List<Aweme> items;
        FeedShareHostRecommendModel feedShareHostRecommendModel = this.LJFF;
        FeedItemList feedItemList = (FeedItemList) feedShareHostRecommendModel.mData;
        if (feedItemList != null) {
            items = feedItemList.getItems();
        } else {
            items = null;
        }
        feedShareHostRecommendModel.LJIIJJI(Boolean.FALSE, items);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostRecommendFeedOperator(C10LS startShareParam) {
        super(startShareParam);
        Intrinsics.checkNotNullParameter(startShareParam, "startShareParam");
        this.LJ = new AnonymousClass1481();
        this.LJFF = new FeedShareHostRecommendModel();
        AFLambdaS398S0000000_40.get$arr$(69);
    }

    public C202557147k LJIJI(C202556147j c202556147j) {
        C202557147k c202557147k;
        String roomId;
        if (c202556147j instanceof C202557147k) {
            c202557147k = (C202557147k) c202556147j;
        } else {
            c202557147k = new C202557147k();
        }
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            roomId = anonymousClass1478.getRoomId();
        } else {
            roomId = null;
        }
        c202557147k.LIZLLL = 2;
        c202557147k.LIZJ = roomId;
        c202557147k.LJ = 0;
        return c202557147k;
    }

    @Override // X.AbstractC202569147w
    public final boolean LJIIZILJ(int i, C202556147j c202556147j) {
        return this.LJ.sendRequest(1, LJIJI(c202556147j));
    }

    @Override // X.AbstractC202569147w
    public final boolean LJIILLIIL(int i, C202556147j c202556147j) {
        C202557147k c202557147kLJIJI = LJIJI(c202556147j);
        if (c202557147kLJIJI.LIZIZ) {
            this.LJ.b = true;
        }
        return this.LJ.sendRequest(4, c202557147kLJIJI);
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public void LIZLLL(FeedShareFragmentPanel panel, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        super.LIZLLL(panel, z);
        if (this.LIZ.LIZ == AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO) {
            return;
        }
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
        if (aweme != null) {
            FeedShareHostRecommendModel feedShareHostRecommendModel = this.LJFF;
            feedShareHostRecommendModel.mIsLoading = false;
            feedShareHostRecommendModel.LJJ(aweme);
            this.LJ.onSuccess();
            LJIIIZ(4, null, false);
        } else if (feedShareAwemeSimpleInfo != null) {
            FeedShareHostRecommendModel feedShareHostRecommendModel2 = this.LJFF;
            Long l = c10ls.LJIIJJI;
            if (l != null) {
                roomId = String.valueOf(l);
            } else {
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    roomId = anonymousClass1478.getRoomId();
                }
            }
            feedShareHostRecommendModel2.LJIIZILJ(feedShareAwemeSimpleInfo, roomId, new ALambdaS871S0100000_40(this, 150));
        } else if (this.LJFF.isDataEmpty()) {
            LJIIIZ(1, null, false);
        } else {
            this.LJ.onSuccess();
            if (z) {
                LJIIIZ(4, null, false);
            }
        }
        panel.getEventType();
        this.LJ.c = panel;
    }

    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public void LJI(InterfaceC202568147v view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view, z);
        if (this.LIZ.LIZ == AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO) {
            return;
        }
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
        if (aweme != null) {
            FeedShareHostRecommendModel feedShareHostRecommendModel = this.LJFF;
            feedShareHostRecommendModel.mIsLoading = false;
            feedShareHostRecommendModel.LJJ(aweme);
            this.LJ.onSuccess();
            LJIIIZ(4, null, false);
            return;
        }
        if (feedShareAwemeSimpleInfo != null) {
            FeedShareHostRecommendModel feedShareHostRecommendModel2 = this.LJFF;
            Long l = c10ls.LJIIJJI;
            if (l != null) {
                roomId = String.valueOf(l);
            } else {
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    roomId = anonymousClass1478.getRoomId();
                }
            }
            feedShareHostRecommendModel2.LJIIZILJ(feedShareAwemeSimpleInfo, roomId, new ALambdaS871S0100000_40(this, 151));
            return;
        }
        if (this.LJFF.isDataEmpty()) {
            LJIIIZ(1, null, false);
            return;
        }
        this.LJ.onSuccess();
        if (!z) {
            return;
        }
        LJIIIZ(4, null, false);
    }
}
