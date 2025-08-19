package com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter;

import X.C1D7C;
import X.C2306708u6;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LVLandscapeCastCtrlPresenter extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public View v;
    public final AObjectS144S0100000_4 w;
    public final AObjectS144S0100000_4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVLandscapeCastCtrlPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = new AObjectS144S0100000_4(this, 93);
        this.x = new AObjectS144S0100000_4(this, 92);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIILIL(boolean r21) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.LVLandscapeCastCtrlPresenter.LLLIILIL(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        String groupId;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.u = (LandscapeFeedItem) qModel;
        if (CastUtils.LJFF(qModel) && !C1D7C.LIZ()) {
            CastUtils.LJI(LLJZ(), true);
            LLJZIJLIL().u.observe(getQContext().lifecycleOwner(), new C2306708u6(new ALambdaS888S0100000_4(this, 319)));
            LLJZ().p4.removeObserver(this.w);
            LLJZ().p4.observe(getQContext().lifecycleOwner(), this.w);
            Boolean value = LLJZ().n4.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(LLJZ().o4.getValue(), bool)) {
                QArchLiveData<String> qArchLiveData = LLJZ().m4;
                LandscapeFeedItem landscapeFeedItem = this.u;
                if (landscapeFeedItem == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem = null;
                }
                Aweme aweme = landscapeFeedItem.getAweme();
                if (aweme == null || (groupId = aweme.getGroupId()) == null) {
                    groupId = "";
                }
                qArchLiveData.setValue(groupId);
            }
            LLLIILIL(true);
            LLJZ().m4.observe(getQContext().lifecycleOwner(), this.x, false);
        }
    }
}
