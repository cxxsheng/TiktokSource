package com.ss.android.ugc.aweme.challenge.ui;

import X.AbstractC1023460cdB;
import X.C414130G5o;
import X.C414150G5q;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseChallengeDetailDouyinAwemeListProvider extends ChallengeDetailDouyinAwemeListProvider {
    public abstract C414150G5q getChallengeAwemeModel();

    @Override // com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseChallengeDetailDouyinAwemeListProvider(ChallengeDetailParam detailParam) {
        super(detailParam);
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter<C414130G5o> baseListPresenter = new BaseListPresenter<C414130G5o>() { // from class: X.0kcX
            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                boolean z = true;
                C1330500kcP.LIZJ(true);
                if (C1330500kcP.LJI == 0) {
                    C1330500kcP.LJI = SystemClock.elapsedRealtime();
                }
                T t2 = this.mModel;
                if (t2 != 0 && this.mView != 0) {
                    int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
                    if (listQueryType != 1) {
                        if (listQueryType != 2) {
                            if (listQueryType == 4) {
                                C0XH9 c0xh9 = (C0XH9) this.mView;
                                List<Aweme> listLJIILIIL = ((C414130G5o) this.mModel).LJIILIIL();
                                if (!((AbstractC1023460cdB) this.mModel).isHasMore() || ((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                                    z = false;
                                }
                                c0xh9.onLoadMoreResult(listLJIILIIL, z);
                                return;
                            }
                            return;
                        }
                        ((C0XH9) this.mView).onLoadLatestResult(((C414130G5o) this.mModel).LJIILIIL(), true ^ ((AbstractC1023460cdB) this.mModel).isNewDataEmpty());
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                        ((C0XH9) this.mView).showLoadEmpty();
                    } else {
                        ((C0XH9) this.mView).onRefreshResult(((C414130G5o) this.mModel).LJIILIIL(), ((AbstractC1023460cdB) this.mModel).isHasMore());
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                C1330500kcP.LIZJ(false);
            }
        };
        baseListPresenter.bindModel(getChallengeAwemeModel());
        return baseListPresenter;
    }
}
