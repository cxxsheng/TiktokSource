package com.ss.android.ugc.aweme.tools.external.profile.ui;

import X.AbstractC1023460cdB;
import X.C10HT;
import X.C10QY;
import X.C1332060kev;
import X.C1341480ku7;
import X.C395360FVj;
import X.C423110Gbi;
import X.C431920Gpv;
import X.C854630XXu;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateScrollEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes2.dex */
public final class EffectTemplateCollectionFragment extends C10HT {
    public boolean A;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 304));
    public int B = -1;

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/external/profile/ui/EffectTemplateCollectionFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EffectTemplateCollectionFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.A = true;
    }

    @Override // X.C10HT
    public final void HV() {
        this.v.bindModel(RV());
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return new C431920Gpv(RV().a);
    }

    public final C423110Gbi RV() {
        return (C423110Gbi) this.z.getValue();
    }

    @Override // X.C10HT, X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return RV().isHasMore();
    }

    public final void SV() {
        if (this.A && !isHidden()) {
            this.A = false;
            refreshData();
        }
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        View viewCreateEmptyView;
        if (!isViewValid() || getActivity() == null || (viewCreateEmptyView = super.createEmptyView()) == null) {
            return null;
        }
        refreshData();
        return viewCreateEmptyView;
    }

    @Override // X.C10HT
    public final void initPresenter() {
        BaseListPresenter baseListPresenter = new BaseListPresenter<T>() { // from class: X.0cdI
            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2 = this.mModel;
                if (t2 != 0 && this.mView != 0) {
                    int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
                    boolean z = false;
                    if (listQueryType != 1) {
                        if (listQueryType != 2) {
                            if (listQueryType != 4 && listQueryType != 6 && listQueryType != 8) {
                                return;
                            }
                            ToolsLogUtil.i(C1DWT.LIZIZ, "EffectTemplatePresenter onLoadMoreResult");
                            C0XH9 c0xh9 = (C0XH9) this.mView;
                            List items = ((AbstractC1023460cdB) this.mModel).getItems();
                            if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                                z = true;
                            }
                            c0xh9.onLoadMoreResult(items, z);
                            return;
                        }
                        ToolsLogUtil.i(C1DWT.LIZIZ, "EffectTemplatePresenter onLoadLatestResult");
                        C0XH9 c0xh92 = (C0XH9) this.mView;
                        List items2 = ((AbstractC1023460cdB) this.mModel).getItems();
                        if (((AbstractC1023460cdB) this.mModel).isPreHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                            z = true;
                        }
                        c0xh92.onLoadLatestResult(items2, z);
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty() && ((AbstractC1023460cdB) this.mModel).isHasMore()) {
                        ToolsLogUtil.i(C1DWT.LIZIZ, "EffectTemplatePresenter refresh -> loadMore");
                        sendRequest(4);
                    } else if (((AbstractC1023460cdB) this.mModel).isDataEmpty() && !((AbstractC1023460cdB) this.mModel).isHasMore()) {
                        ToolsLogUtil.i(C1DWT.LIZIZ, "EffectTemplatePresenter refresh -> showLoadEmpty");
                        ((C0XH9) this.mView).showLoadEmpty();
                    } else {
                        ToolsLogUtil.i(C1DWT.LIZIZ, "EffectTemplatePresenter refresh -> onRefreshResult");
                        ((C0XH9) this.mView).onRefreshResult(((AbstractC1023460cdB) this.mModel).getItems(), ((AbstractC1023460cdB) this.mModel).isHasMore());
                    }
                }
            }
        };
        this.v = baseListPresenter;
        baseListPresenter.LJJ(this);
        this.v.LJJJJL(this);
        HV();
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        LinearLayoutManager linearLayoutManager;
        super.onResume();
        if (!isHidden() && this.w) {
            SV();
            Integer numValueOf = Integer.valueOf(this.B);
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0 && iIntValue < IV().getItemCount() && 1 != 0) {
                int iIntValue2 = numValueOf.intValue();
                if (this.w) {
                    EventBusWrapper.post(new C10QY(true));
                }
                RecyclerView.LayoutManager layoutManager = this.l.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iIntValue2, 0);
                }
            }
            this.B = -1;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            SV();
        }
    }

    @Subscribe
    public final void onRefreshStartEvent(C854630XXu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.A = true;
        SV();
    }

    @Subscribe
    public final void onStickerCollectEvent(C1332060kev event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C395360FVj.LIZ(new ALambdaS534S0200000_9(this, event, 59));
    }

    @Subscribe
    public final void onTemplateCollectEvent(TemplateCollectEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C395360FVj.LIZ(new ALambdaS534S0200000_9(this, event, 60));
    }

    @Subscribe
    public final void onUserCollectedEvent(C1341480ku7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.A = true;
    }

    @Subscribe
    public final void onTemplateScrollEvent(TemplateScrollEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return;
        }
        event.getNewMvItem();
        this.B = event.getPos();
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.w) {
            this.A = true;
        }
        SV();
    }

    @Override // X.C10HT, X.C0XH9
    public final void onLoadMoreResult(List<Object> list, boolean z) {
        if ((list == null || list.isEmpty()) && RV().isDataEmpty() && !RV().isHasMore()) {
            showLoadEmpty();
        } else {
            super.onLoadMoreResult(list, z);
        }
    }
}
