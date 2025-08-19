package com.ss.android.ugc.aweme.challenge.commercialize.ui;

import X.AbstractC1023460cdB;
import X.C414130G5o;
import X.C414140G5p;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class CommerceSubChallengeAwemeListProvider extends ChallengeDetailDouyinAwemeListProvider {
    public final C414140G5p awemeModel;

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
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0G5p] */
    public CommerceSubChallengeAwemeListProvider(ChallengeDetailParam mDetailParam) {
        super(mDetailParam);
        Intrinsics.checkNotNullParameter(mDetailParam, "mDetailParam");
        this.awemeModel = new C414130G5o() { // from class: X.0G5p
            @Override // X.C414130G5o, X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C414130G5o, X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                String str;
                boolean zBooleanValue;
                Boolean bool;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length < 4 || (str = (String) params[1]) == null) {
                    return;
                }
                Object obj = params[3];
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.mListQueryType = 1;
                this.mIsLoading = true;
                LJIIJJI(12, 2, str, "", zBooleanValue, null, 0L, this.c, this.f1563m, this.b);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter<C414140G5p> baseListPresenter = new BaseListPresenter<C414140G5p>() { // from class: X.0kcY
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
        baseListPresenter.bindModel(this.awemeModel);
        return baseListPresenter;
    }
}
