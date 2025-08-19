package com.bytedance.android.shopping.store.tabkit.mixframe;

import X.C0NK8;
import Y.AObjectS152S0100000_14;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.PreloadStatus;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MixFrameLoadMorePresenter extends QFragmentPresenter implements IHybridListViewHolder {
    public final Lazy a;

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnPause() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnPause(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnResume() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnResume(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnStart() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnStart(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnStop() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnStop(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onCreate() {
        IHybridListViewHolder.DefaultImpls.onCreate(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        IHybridListViewHolder.DefaultImpls.onHide(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        IHybridListViewHolder.DefaultImpls.onRelease(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        IHybridListViewHolder.DefaultImpls.onShow(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        IHybridListViewHolder.DefaultImpls.onUnbind(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onVideoComplete() {
        IHybridListViewHolder.DefaultImpls.onVideoComplete(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        IHybridListViewHolder.DefaultImpls.stopVideo(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void setPreLoadStatus(PreloadStatus preloadStatus) {
        IHybridListViewHolder.DefaultImpls.setPreLoadStatus(this, preloadStatus);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixFrameLoadMorePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 540));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        getQuery().find(R.id.zk5).view();
        ((TextView) getQuery().find(R.id._20n_res_0x7f0abc3e).view()).setText(ResUtilKt.getString(R.string.__res_0x7f11833b));
        String str = ((MixFrameViewModel) this.a.getValue()).r;
        if (str != null) {
            ((TextView) getQuery().find(R.id._20n_res_0x7f0abc3e).view()).setText(str);
        }
        LLJJL(((MixFrameViewModel) this.a.getValue()).j.getValue());
        ((MixFrameViewModel) this.a.getValue()).j.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 273));
    }

    public final void LLJJL(LoadStatus loadStatus) {
        int i;
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NK8.LIZ[loadStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).resetEC();
                    getQuery().find(R.id.wc3).view().setVisibility(8);
                    return;
                } else {
                    ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).resetEC();
                    getQuery().find(R.id.wc3).view().setVisibility(8);
                    UIUtils.displayToast(getQContext().context(), R.string.__res_0x7f11827d);
                    return;
                }
            }
            ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).showECLoading();
            getQuery().find(R.id.wc3).view().setVisibility(8);
            getQuery().find(R.id.wc3).view().setVisibility(8);
            return;
        }
        getQuery().find(R.id.zk5).view().setVisibility(8);
        getQuery().find(R.id.wc3).view().setVisibility(0);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScrollStateChange(int i, double d) {
        IHybridListViewHolder.DefaultImpls.onListScrollStateChange(this, i, d);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveCustomCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.onReceiveCustomCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveGlobalCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.onReceiveGlobalCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void sendCustomCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.sendCustomCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void sendGlobalCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.sendGlobalCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String str, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        IHybridListViewHolder.DefaultImpls.onBind(this, obj, str, eCHybridListItemConfig);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScroll(int i, int i2, double d) {
        IHybridListViewHolder.DefaultImpls.onListScroll(this, i, i2, d);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onPageVisibleChange(boolean z, String str, String str2) {
        IHybridListViewHolder.DefaultImpls.onPageVisibleChange(this, z, str, str2);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void preLoad(String str, Integer num, Function0<Unit> function0) {
        IHybridListViewHolder.DefaultImpls.preLoad(this, str, num, function0);
    }
}
