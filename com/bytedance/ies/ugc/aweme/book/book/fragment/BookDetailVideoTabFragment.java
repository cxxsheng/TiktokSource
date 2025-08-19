package com.bytedance.ies.ugc.aweme.book.book.fragment;

import X.AnonymousClass1042;
import X.C10ES;
import X.C10EV;
import X.C10EW;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFeedVideoPresenter;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS869S0100000_38;

/* loaded from: classes33.dex */
public final class BookDetailVideoTabFragment extends C10ES implements C10EV {
    public Object h;
    public AnonymousClass1042 j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 17));
    public final int l = R.layout.__res_0x7f0d215d;

    @Override // X.C10ES, com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/book/book/fragment/BookDetailVideoTabFragment";
    }

    @Override // X.C10ES, com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BookDetailVideoTabFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final int getLayoutId() {
        return this.l;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final List<Pair<Integer, QPresenter>> subPresenters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(Integer.valueOf(R.id.oki), this.k.getValue()));
        return arrayList;
    }

    @Override // X.C10EV
    public final void l2(int i) {
        ((LearningBookDetailFeedVideoPresenter) this.k.getValue()).g.postValue(Integer.valueOf(i));
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final void uV(long j) {
        BookDetailParams bookDetailParamsZk1;
        LearningBookDetailViewModel learningBookDetailViewModel = this.g;
        String str = null;
        if (learningBookDetailViewModel != null) {
            bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
        } else {
            bookDetailParamsZk1 = null;
        }
        AnonymousClass1042 anonymousClass1042 = this.j;
        if (anonymousClass1042 != null) {
            str = anonymousClass1042.LIZJ;
        }
        C10EW.LIZJ(bookDetailParamsZk1, str, j);
    }

    @Override // X.C10ES, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "Deprecated in Java")
    public final void setUserVisibleHint(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        BookDetailParams bookDetailParamsZk1;
        MutableLiveData<Boolean> mutableLiveData2;
        super.setUserVisibleHint(z);
        if (z) {
            LearningBookDetailViewModel learningBookDetailViewModel = this.g;
            String str = null;
            if (learningBookDetailViewModel != null) {
                bookDetailParamsZk1 = learningBookDetailViewModel.Zk1();
            } else {
                bookDetailParamsZk1 = null;
            }
            AnonymousClass1042 anonymousClass1042 = this.j;
            if (anonymousClass1042 != null) {
                str = anonymousClass1042.LIZJ;
            }
            C10EW.LJ(bookDetailParamsZk1, str);
            LearningBookDetailViewModel learningBookDetailViewModel2 = this.g;
            if (learningBookDetailViewModel2 != null && (mutableLiveData2 = learningBookDetailViewModel2.f) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            LearningBookDetailViewModel learningBookDetailViewModel3 = this.g;
            if (learningBookDetailViewModel3 != null) {
                learningBookDetailViewModel3.E = true;
                return;
            }
            return;
        }
        LearningBookDetailViewModel learningBookDetailViewModel4 = this.g;
        if (learningBookDetailViewModel4 == null || (mutableLiveData = learningBookDetailViewModel4.f) == null) {
            return;
        }
        mutableLiveData.setValue(Boolean.FALSE);
    }
}
