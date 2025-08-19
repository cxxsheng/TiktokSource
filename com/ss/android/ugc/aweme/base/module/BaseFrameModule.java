package com.ss.android.ugc.aweme.base.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment;
import com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment$frameModule$2$1;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class BaseFrameModule extends QUIModule {
    public final Fragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = this.a;
        return new QFragmentPresenter(fragment) { // from class: X.0kYz
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onBind(QModel qModel) {
                View view = getQuery().find(R.id.ixq).view();
                int statusBarHeight = UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()) + view.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getFragment().getActivity();
                c14he.getClass();
                view.setPadding(0, statusBarHeight, 0, C14HE.LJ(activity));
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) getQuery().find(R.id.s73).view();
                Fragment fragment2 = getFragment();
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment");
                doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(((BaseFrameFragment) fragment2).f8619t);
                doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0kZ0
                    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public final void onRefresh() {
                        getQContext().vmOfFragment(AbstractC1161500gDp.class).getClass();
                        throw null;
                    }
                });
                getQContext().vmOfFragment(AbstractC1161500gDp.class).getClass();
                throw null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final BaseFrameFragment baseFrameFragment = ((BaseFrameFragment$frameModule$2$1) this).b;
        BaseContentModule baseContentModule = new BaseContentModule() { // from class: com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment$frameModule$2$1$getMainContentModuleList$1$1
            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "BaseFrameFragment$frameModule$2$1$getMainContentModuleList$1$1";
            }

            @Override // com.ss.android.ugc.aweme.base.module.BaseContentModule
            public final int LJIIZILJ() {
                return baseFrameFragment.FV();
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final QIPresenter presenter() {
                return (QFragmentPresenter) baseFrameFragment.v.getValue();
            }
        };
        baseFrameFragment.getClass();
        arrayList2.add(baseContentModule);
        List listHV = baseFrameFragment.HV();
        if (listHV != null) {
            arrayList2.addAll(listHV);
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new StatusViewModule(this.a));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFrameModule(Fragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2614, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
