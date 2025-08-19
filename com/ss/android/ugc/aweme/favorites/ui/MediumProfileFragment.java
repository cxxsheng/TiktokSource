package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC1023460cdB;
import X.C1030960cpH;
import X.C1031060cpR;
import X.C10HT;
import X.C19458110xk;
import X.C895903Vi;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS10S1200000_24;
import Y.ACallableS5S0101100_38;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.favorites.exp.LVTheaterTabLargeFontExp;
import com.ss.android.ugc.aweme.favorites.exp.LongVideoCollectTabAB;
import com.ss.android.ugc.aweme.favorites.model.CompassInfo;
import com.ss.android.ugc.aweme.favorites.model.MediumCollectModelV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class MediumProfileFragment extends C10HT {
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 218));

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/MediumProfileFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediumProfileFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        if (getActivity() == null) {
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
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // X.C10HT
    public final void HV() {
        Object mediumCollectModelV2;
        if (((Boolean) LongVideoCollectTabAB.LIZ.getValue()).booleanValue()) {
            mediumCollectModelV2 = new MediumCollectModelV2(this, this.p, this.q);
        } else {
            final String str = this.p;
            final String str2 = this.q;
            mediumCollectModelV2 = new AbstractC1023460cdB<C1030960cpH, C19458110xk>(str, str2) { // from class: X.10xj
                @Override // X.C0G80
                public final boolean checkParams(Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final List<C1030960cpH> getItems() {
                    C19458110xk c19458110xk = (C19458110xk) this.mData;
                    if (c19458110xk != null) {
                        return c19458110xk.LJ();
                    }
                    return null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final boolean isHasMore() {
                    Boolean boolLIZJ;
                    C19458110xk c19458110xk = (C19458110xk) this.mData;
                    if (c19458110xk != null && (boolLIZJ = c19458110xk.LIZJ()) != null) {
                        return boolLIZJ.booleanValue();
                    }
                    return false;
                }

                @Override // X.AbstractC1023460cdB
                public final void refreshList(Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS5S0101100_38(this, 0L, 0), 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final void loadMoreList(Object... params) {
                    long jLongValue;
                    Long lLIZIZ;
                    Intrinsics.checkNotNullParameter(params, "params");
                    C19458110xk c19458110xk = (C19458110xk) this.mData;
                    if (c19458110xk != null && (lLIZIZ = c19458110xk.LIZIZ()) != null) {
                        jLongValue = lLIZIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS5S0101100_38(this, jLongValue, 0), 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x012c A[ORIG_RETURN, RETURN] */
                /* JADX WARN: Type inference failed for: r7v1, types: [T, X.10xk, java.lang.Object] */
                @Override // X.C0G80
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleData(java.lang.Object r7) {
                    /*
                        Method dump skipped, instructions count: 301
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19458010xj.handleData(java.lang.Object):void");
                }

                {
                    setUid(str);
                    setSecUid(str2);
                }
            };
        }
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.bindModel(mediumCollectModelV2);
        }
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        final String str;
        if (this.r) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        if (((Boolean) LongVideoCollectTabAB.LIZ.getValue()).booleanValue()) {
            final MediumProfileFragment$getAdapter$1 mediumProfileFragment$getAdapter$1 = new MediumProfileFragment$getAdapter$1(this);
            return new BaseAdapter<C1030960cpH>(this, str, mediumProfileFragment$getAdapter$1) { // from class: X.0cpS
                public final Fragment x;
                public final String y;
                public final Function2<String, View, Unit> z;

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final int getBasicItemViewType(int i) {
                    List<T> mItems = this.mItems;
                    Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
                    C1030960cpH c1030960cpH = (C1030960cpH) CollectionsKt___CollectionsKt.getOrNull(mItems, i);
                    if (c1030960cpH == null) {
                        return -1;
                    }
                    int iLIZJ = c1030960cpH.LIZJ();
                    if (iLIZJ != 0) {
                        if (iLIZJ != 1) {
                            return -1;
                        }
                        return 1002;
                    }
                    return 1001;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewAttachedToWindow(holder);
                    if (holder instanceof InterfaceC1031100cpV) {
                        ((InterfaceC1031100cpV) holder).Q1();
                    }
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i != 1001) {
                        if (i != 1002) {
                            int i2 = C1031090cpU.a;
                            return C1031080cpT.LIZ(parent);
                        }
                        int i3 = C1069730dpo.l;
                        Bundle arguments = this.x.getArguments();
                        Function2<String, View, Unit> function2 = this.z;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b06, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1069730dpo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, arguments, function2);
                    }
                    int i4 = C1030900cpB.h;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b07, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C1030900cpB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
                    String strLJIIIIZZ;
                    String strLIZLLL;
                    String strLJIIIZ;
                    List<String> listLIZ;
                    String strLJIILIIL;
                    CompassInfo compassInfoLIZ;
                    int basicItemViewType = getBasicItemViewType(i);
                    if (basicItemViewType != 1001) {
                        if (basicItemViewType == 1002 && (compassInfoLIZ = ((C1030960cpH) this.mItems.get(i)).LIZ()) != null) {
                            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.favorites.viewholder.LvHolder");
                            ((InterfaceC1031100cpV) viewHolder).B0(compassInfoLIZ);
                            return;
                        }
                        return;
                    }
                    C1031040cpP c1031040cpPLIZIZ = ((C1030960cpH) this.mItems.get(i)).LIZIZ();
                    if (c1031040cpPLIZIZ == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolderV2");
                    C1030900cpB c1030900cpB = (C1030900cpB) viewHolder;
                    String str2 = this.y;
                    c1030900cpB.getClass();
                    c1030900cpB.g = c1031040cpPLIZIZ;
                    FrescoHelper.LJIIJJI(c1031040cpPLIZIZ.LIZIZ(), c1030900cpB.a);
                    C1031040cpP c1031040cpP = c1030900cpB.g;
                    String strLJIIJJI = null;
                    if (c1031040cpP != null) {
                        strLJIIIIZZ = c1031040cpP.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    if (TextUtils.isEmpty(strLJIIIIZZ)) {
                        DuxTextView tvCoverTag = c1030900cpB.b;
                        Intrinsics.checkNotNullExpressionValue(tvCoverTag, "tvCoverTag");
                        ViewExtensionsKt.makeGone(tvCoverTag);
                    } else {
                        c1030900cpB.i2(c1030900cpB.b, 10.0f);
                        DuxTextView tvCoverTag2 = c1030900cpB.b;
                        Intrinsics.checkNotNullExpressionValue(tvCoverTag2, "tvCoverTag");
                        ViewExtensionsKt.LJIIIIZZ(tvCoverTag2);
                        c1030900cpB.b.setText(strLJIIIIZZ);
                    }
                    c1030900cpB.i2(c1030900cpB.c, 15.0f);
                    DuxTextView duxTextView = c1030900cpB.c;
                    C1031040cpP c1031040cpP2 = c1030900cpB.g;
                    if (c1031040cpP2 != null) {
                        strLIZLLL = c1031040cpP2.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    duxTextView.setText(strLIZLLL);
                    C1031040cpP c1031040cpP3 = c1030900cpB.g;
                    if (c1031040cpP3 != null && (strLJIILIIL = c1031040cpP3.LJIILIIL()) != null) {
                        c1030900cpB.i2(c1030900cpB.e, 10.0f);
                        c1030900cpB.e.setText(strLJIILIIL);
                        DuxTextView tvLabel = c1030900cpB.e;
                        Intrinsics.checkNotNullExpressionValue(tvLabel, "tvLabel");
                        ViewExtensionsKt.LJIIIIZZ(tvLabel);
                    }
                    StringBuilder sb = new StringBuilder();
                    C1031040cpP c1031040cpP4 = c1030900cpB.g;
                    if (c1031040cpP4 != null && (listLIZ = c1031040cpP4.LIZ()) != null) {
                        Iterator<T> it = listLIZ.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append("/");
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (StringUtilKt.isNotNullOrEmpty(string) && string.charAt(string.length() - 1) == '/') {
                        string = string.substring(0, string.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                    }
                    c1030900cpB.i2(c1030900cpB.d, 12.0f);
                    c1030900cpB.d.setText(string);
                    C1031040cpP c1031040cpP5 = c1030900cpB.g;
                    if (c1031040cpP5 != null) {
                        strLJIIIZ = c1031040cpP5.LJIIIZ();
                    } else {
                        strLJIIIZ = null;
                    }
                    C1031040cpP c1031040cpP6 = c1030900cpB.g;
                    if (c1031040cpP6 != null) {
                        strLJIIJJI = c1031040cpP6.LJIIJJI();
                    }
                    if (!TextUtils.isEmpty(strLJIIIZ) && !TextUtils.isEmpty(strLJIIJJI)) {
                        c1030900cpB.f.LIZ(R.style.__res_0x7f1201a0);
                        DuxButton duxButton = c1030900cpB.f;
                        if (LVTheaterTabLargeFontExp.LIZ()) {
                            if (duxButton != null) {
                                duxButton.setTextSize(2, 13.0f);
                            }
                        } else if (duxButton != null) {
                            ResUtil.INSTANCE.getClass();
                            duxButton.setTextSize(0, ResUtil.LIZ(13.0f));
                        }
                        c1030900cpB.f.setText(strLJIIIZ);
                        DuxButton btnBuy = c1030900cpB.f;
                        Intrinsics.checkNotNullExpressionValue(btnBuy, "btnBuy");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnBuy, new ACListenerS10S1200000_24(btnBuy, c1030900cpB, strLJIIJJI, 3));
                    } else {
                        c1030900cpB.f.LIZ(R.style.__res_0x7f12039d);
                        c1030900cpB.f.setText(c1030900cpB.itemView.getContext().getString(R.string.__res_0x7f116f8b));
                        DuxButton btnBuy2 = c1030900cpB.f;
                        Intrinsics.checkNotNullExpressionValue(btnBuy2, "btnBuy");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnBuy2, new ACListenerS0S1200000_2(btnBuy2, c1030900cpB, str2, 17));
                    }
                    View itemView = c1030900cpB.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS0S1200000_2(itemView, c1030900cpB, str2, 16));
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(this, "fragment");
                    this.x = this;
                    this.y = str;
                    this.z = mediumProfileFragment$getAdapter$1;
                }
            };
        }
        return new C1031060cpR(getArguments(), str, this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            refreshData();
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc5), "getString(...)");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadcastReceiver(C895903Vi broadCastEvent) {
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        if (TextUtils.equals("movieDetailStateChange", JSONObjectProtectorUtils.getString(broadCastEvent.LIZIZ, "eventName"))) {
            tryRefreshList();
        }
    }

    @Override // X.C10HT
    public final void initView(View view) {
        RecyclerView recyclerView;
        super.initView(view);
        if (((Boolean) LongVideoCollectTabAB.LIZ.getValue()).booleanValue() && getContext() != null && (recyclerView = this.l) != null) {
            recyclerView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.reverse_bgContainer));
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("page_name", "collection_ysz_list");
        eventMapBuilder.appendParam("enter_from", "show_personal_collection");
        eventMapBuilder.appendParam("maidian_type", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("page_view", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.MediumProfileFragment", "com.ss.android.ugc.aweme.favorites.ui.MediumProfileFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        if (this.w) {
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc5), "getString(...)");
        }
    }
}
