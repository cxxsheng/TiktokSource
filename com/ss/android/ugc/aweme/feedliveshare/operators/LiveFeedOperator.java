package com.ss.android.ugc.aweme.feedliveshare.operators;

import X.AbstractC202569147w;
import X.AnonymousClass1486;
import X.C0G64;
import X.C10LS;
import X.C148M;
import X.C202556147j;
import X.InterfaceC202568147v;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.LiveRequestScene;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsAwemeModel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LiveFeedOperator extends AbstractC202569147w<FlsAwemeModel, C148M> {
    public final C148M LJ;
    public final FlsAwemeModel LJFF;
    public boolean LJI;

    @Override // X.InterfaceC202542146v
    public final String getTag() {
        return "Live";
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
    public final List<Aweme> getItems() {
        return this.LJFF.getItems();
    }

    @Override // X.AbstractC202569147w
    public final int LJIIJJI() {
        Iterator<Aweme> it = this.LJFF.getItems().iterator();
        int i = 0;
        while (true) {
            String aid = null;
            if (it.hasNext()) {
                String aid2 = it.next().getAid();
                Aweme aweme = this.LIZ.LIZIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (TextUtils.equals(aid2, aid)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() == -1) {
            return 0;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedOperator(C10LS startShareParam) {
        super(startShareParam);
        Intrinsics.checkNotNullParameter(startShareParam, "startShareParam");
        this.LJ = new C148M();
        Object flsAwemeModel = startShareParam.LJ;
        if (flsAwemeModel == null) {
            flsAwemeModel = new FlsAwemeModel(new AwemeListPanelParams(new User(), AwemeListPanelParams.TargetUserType.Audience, 0L, AwemeListPanelParams.ShareFeedStatus.WATCHING, null, 0, false, 112), FlsFragmentTab.Live);
        }
        this.LJFF = (FlsAwemeModel) flsAwemeModel;
        this.LJI = true;
    }

    @Override // X.AbstractC202569147w
    public final boolean LJIILLIIL(int i, C202556147j c202556147j) {
        return this.LJ.sendRequest(Integer.valueOf(i), Integer.valueOf(LiveRequestScene.FEED.getValue()));
    }

    @Override // X.AbstractC202569147w
    public final boolean LJIIZILJ(int i, C202556147j c202556147j) {
        return this.LJ.sendRequest(Integer.valueOf(i), Integer.valueOf(LiveRequestScene.FEED.getValue()));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final void LIZLLL(FeedShareFragmentPanel panel, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        super.LIZLLL(panel, z);
        String string = null;
        if (this.LJI) {
            C10LS c10ls = this.LIZ;
            Aweme aweme = c10ls.LIZIZ;
            if (aweme != null) {
                FlsAwemeModel flsAwemeModel = this.LJFF;
                flsAwemeModel.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(aweme);
                ?? feedItemList = new FeedItemList();
                feedItemList.setItems(arrayList);
                flsAwemeModel.mData = feedItemList;
                if (z) {
                    LJIIIZ(4, null, false);
                }
            } else {
                FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo = c10ls.LIZJ;
                if (feedShareAwemeSimpleInfo != null) {
                    FlsAwemeModel flsAwemeModel2 = this.LJFF;
                    Long l = c10ls.LJIIJJI;
                    if (l != null) {
                        string = l.toString();
                    }
                    flsAwemeModel2.LJIIZILJ(feedShareAwemeSimpleInfo, string, new ALambdaS871S0100000_40(this, 152));
                } else if (this.LJFF.isDataEmpty()) {
                    LJIIIZ(1, null, false);
                } else {
                    this.LJ.onSuccess();
                    if (z) {
                        LJIIIZ(4, null, false);
                    }
                }
            }
            this.LJI = false;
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

    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC202569147w, X.InterfaceC202542146v
    public final void LJI(InterfaceC202568147v view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view, z);
        String string = null;
        if (this.LJI) {
            C10LS c10ls = this.LIZ;
            Aweme aweme = c10ls.LIZIZ;
            if (aweme != null) {
                FlsAwemeModel flsAwemeModel = this.LJFF;
                flsAwemeModel.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(aweme);
                ?? feedItemList = new FeedItemList();
                feedItemList.setItems(arrayList);
                flsAwemeModel.mData = feedItemList;
                if (z) {
                    LJIIIZ(4, null, false);
                }
            } else {
                FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo = c10ls.LIZJ;
                if (feedShareAwemeSimpleInfo != null) {
                    FlsAwemeModel flsAwemeModel2 = this.LJFF;
                    Long l = c10ls.LJIIJJI;
                    if (l != null) {
                        string = l.toString();
                    }
                    flsAwemeModel2.LJIIZILJ(feedShareAwemeSimpleInfo, string, new ALambdaS871S0100000_40(this, 153));
                } else if (this.LJFF.isDataEmpty()) {
                    LJIIIZ(1, null, false);
                } else {
                    this.LJ.onSuccess();
                    if (z) {
                        LJIIIZ(4, null, false);
                    }
                }
            }
            this.LJI = false;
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
