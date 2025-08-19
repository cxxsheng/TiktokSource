package com.ss.android.ugc.aweme.tools.external.profile.ui;

import X.AbstractC1023460cdB;
import X.C0RK7;
import X.C10HT;
import X.C10QY;
import X.C292000BPv;
import X.C423130Gbk;
import X.C423220Gbt;
import X.C423230Gbu;
import X.C854630XXu;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateScrollEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.external.profile.model.TemplateCollectModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes2.dex */
public final class TemplateCollectionFragment extends C10HT {
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(358));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(701));
    public int B = -1;

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/external/profile/ui/TemplateCollectionFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TemplateCollectionFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return RV();
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.bindModel(SV());
        }
    }

    public final C292000BPv RV() {
        return (C292000BPv) this.z.getValue();
    }

    public final TemplateCollectModel SV() {
        return (TemplateCollectModel) this.A.getValue();
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        if (!isViewValid()) {
            return null;
        }
        return super.createEmptyView();
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
        ToolsLogUtil.i(C0RK7.LIZIZ, "TemplateCollection_", "loadMore: ");
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
        ToolsLogUtil.i(C0RK7.LIZIZ, "TemplateCollection_", "refreshData: ");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        LinearLayoutManager linearLayoutManager;
        super.onResume();
        if (!isHidden()) {
            Integer numValueOf = Integer.valueOf(this.B);
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0 && iIntValue < RV().getItemCount() && 1 != 0) {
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
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        super.onHiddenChanged(!z);
    }

    @Override // X.C10HT, X.C0XH9
    public final void showLoadError(Exception exc) {
        if (SV().isDataEmpty()) {
            super.showLoadError(exc);
        }
    }

    @Subscribe
    public final void onRefreshStartEvent(C854630XXu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshStartEvent: ");
        sb.append(event);
        ToolsLogUtil.i(c0rk7, "TemplateCollection_", StringBuilderCache.release(sb));
        refreshData();
    }

    @Subscribe
    public final void onTemplateScrollEvent(TemplateScrollEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return;
        }
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTemplateScrollEvent: ");
        sb.append(event);
        ToolsLogUtil.i(c0rk7, "TemplateCollection_", StringBuilderCache.release(sb));
        event.getNewMvItem();
        this.B = event.getPos();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onTemplateCollectEvent(TemplateCollectEvent event) {
        int i;
        ArrayList<C423220Gbt> arrayListLJI;
        TemplateResponseItem templateResponseItem;
        List<String> urlPrefixList;
        MvEffect mvEffect;
        Effect effect;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return;
        }
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTemplateCollectEvent: ");
        sb.append(event);
        ToolsLogUtil.i(c0rk7, "TemplateCollection_", StringBuilderCache.release(sb));
        NewMvItem data = event.getNewMvItem();
        if (event.isCollect()) {
            MV();
            TemplateCollectModel templateCollectModelSV = SV();
            templateCollectModelSV.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            C423130Gbk c423130Gbk = (C423130Gbk) templateCollectModelSV.mData;
            if (c423130Gbk != null && (arrayListLJI = c423130Gbk.LJI()) != null) {
                TemplateResponseItem templateResponseItem2 = null;
                if (data.getType() == 0) {
                    OldMvDataItem oldMvDataItem = data.getOldMvDataItem();
                    if (oldMvDataItem != null) {
                        effect = oldMvDataItem.getEffect();
                    } else {
                        effect = null;
                    }
                    if (effect instanceof MvEffect) {
                        mvEffect = (MvEffect) effect;
                    } else {
                        mvEffect = null;
                    }
                    OldMvDataItem oldMvDataItem2 = data.getOldMvDataItem();
                    if (oldMvDataItem2 != null) {
                        urlPrefixList = oldMvDataItem2.getUrlPrefixList();
                    } else {
                        urlPrefixList = null;
                    }
                } else {
                    CutsameDataItem cutsameDataItem = data.getCutsameDataItem();
                    if (cutsameDataItem != null) {
                        templateResponseItem = new TemplateResponseItem(data.getId(), cutsameDataItem.getAuthor(), cutsameDataItem.getMusic(), data.getVideo(), cutsameDataItem.getTitle(), cutsameDataItem.getDescription(), cutsameDataItem.getTemplateUrl(), cutsameDataItem.getFragmentCount(), cutsameDataItem.getUsageAmount(), cutsameDataItem.getExtra(), data.getCollect(), cutsameDataItem.getSdkVersion(), cutsameDataItem.getItemType(), cutsameDataItem.getMd5(), cutsameDataItem.getOpenShareId(), cutsameDataItem.getOpenClientKey(), data.getChallengeIds(), cutsameDataItem.getNleTemplateUrl(), cutsameDataItem.getNleTemplateMd5(), cutsameDataItem.getFreePaidTemplate(), cutsameDataItem.getPaidTemplateTips(), cutsameDataItem.getPaidTemplateTipsColor(), 0, null, null, null, null, new ShareInfo());
                    } else {
                        templateResponseItem = null;
                    }
                    urlPrefixList = null;
                    mvEffect = null;
                    templateResponseItem2 = templateResponseItem;
                }
                arrayListLJI.add(0, new C423220Gbt(data.getId(), data.getType(), templateResponseItem2, urlPrefixList, mvEffect));
            }
            C292000BPv c292000BPvRV = RV();
            c292000BPvRV.getClass();
            List<T> list = c292000BPvRV.mItems;
            if (list != 0) {
                list.add(0, data);
            }
            c292000BPvRV.notifyDataSetChanged();
            RV().notifyItemInserted(0);
            if (this.w) {
                this.l.scrollToPosition(0);
                return;
            }
            return;
        }
        TemplateCollectModel templateCollectModelSV2 = SV();
        long id = data.getId();
        ArrayList<C423220Gbt> arrayListLJI2 = ((C423130Gbk) templateCollectModelSV2.mData).LJI();
        int i2 = -1;
        if (arrayListLJI2 != null) {
            Iterator<C423220Gbt> it = arrayListLJI2.iterator();
            i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().LIZJ() == id) {
                    if (i >= 0) {
                        ArrayList<C423220Gbt> arrayListLJI3 = ((C423130Gbk) templateCollectModelSV2.mData).LJI();
                        if (arrayListLJI3 != null) {
                            arrayListLJI3.remove(i);
                        }
                    }
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        C292000BPv c292000BPvRV2 = RV();
        long id2 = data.getId();
        List<T> list2 = c292000BPvRV2.mItems;
        if (list2 != 0) {
            Iterator it2 = list2.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((NewMvItem) it2.next()).getId() == id2) {
                    if (i3 >= 0) {
                        List<T> list3 = c292000BPvRV2.mItems;
                        if (list3 != 0) {
                            list3.remove(i3);
                        }
                        i2 = i3;
                    }
                } else {
                    i3++;
                }
            }
        }
        if (i >= 0 && i2 >= 0) {
            RV().notifyDataSetChanged();
            if (RV().getItemCount() < 10) {
                loadMore();
            }
        }
        if (!SV().isDataEmpty()) {
            return;
        }
        showLoadEmpty();
    }

    @Override // X.C10HT, X.C0XH9
    public final void onLoadMoreResult(List<Object> list, boolean z) {
        if ((list == null || list.isEmpty()) && SV().isDataEmpty() && !SV().isHasMore()) {
            showLoadEmpty();
        } else {
            super.onLoadMoreResult(list, z);
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C423230Gbu dataLoad = SV().LJIIJJI();
        C292000BPv c292000BPvRV = RV();
        c292000BPvRV.getClass();
        Intrinsics.checkNotNullParameter(dataLoad, "dataLoad");
        c292000BPvRV.x = dataLoad;
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, marginLayoutParams);
    }
}
