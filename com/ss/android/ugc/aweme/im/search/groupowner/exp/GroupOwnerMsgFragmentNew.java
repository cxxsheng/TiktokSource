package com.ss.android.ugc.aweme.im.search.groupowner.exp;

import X.AbstractC1731930v3s;
import X.C1310104xk;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1863270yTi;
import X.C1866710yZG;
import X.C576970MdI;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.GroupOwnerMsgFragmentNew;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgAudioViewHolder;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBigEmojiViewHolder;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgMediaViewHolder;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgShareCommonViewHolder;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgTextViewHolder;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.UnSupportViewHolder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupOwnerMsgFragmentNew extends AbstractC1731930v3s implements InterfaceC1512505pI {
    public static final int k = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
    public C576970MdI f;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 776));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 777));
    public String g = "";
    public String h = "";
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 775));

    @Override // X.AbstractC1731930v3s, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/search/groupowner/exp/GroupOwnerMsgFragmentNew";
    }

    @Override // X.AbstractC1731930v3s, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupOwnerMsgFragmentNew";
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        vV().Yk1();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final C1863270yTi vV() {
        return (C1863270yTi) this.j.getValue();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return (View) this.d.getValue();
    }

    public final void onRefresh() {
        C1863270yTi c1863270yTiVV = vV();
        String conId = this.h;
        c1863270yTiVV.getClass();
        Intrinsics.checkNotNullParameter(conId, "conId");
        c1863270yTiVV.f = conId;
        c1863270yTiVV.d = false;
        c1863270yTiVV.e = 0L;
        vV().Yk1();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final View uV(boolean z) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1b3b, null, false);
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText(R.string.__res_0x7f115413);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText("暂无内容");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0MdI] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        View viewUV;
        String string;
        String string2;
        ConversationCoreInfo coreInfo;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final RecyclerView recyclerView = (RecyclerView) this.d.getValue();
        this.f = new BaseAdapter<Message>(recyclerView) { // from class: X.0MdI
            public final RecyclerView x;

            {
                this.x = recyclerView;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (this.mItems != null && (!r0.isEmpty()) && i >= 0 && i < this.mItems.size()) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    if (!C577020MdN.LIZIZ((Message) obj)) {
                        Object obj2 = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        if (!C577020MdN.LIZ((Message) obj2)) {
                            IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
                            ((Message) this.mItems.get(i)).getMsgType();
                            iIMFlavorServiceLIZIZ.LJJJLIIL();
                        } else {
                            return -1;
                        }
                    }
                    return ((Message) this.mItems.get(i)).getMsgType();
                }
                return super.getItemViewType(i);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                Collection collection;
                if ((viewHolder instanceof OwnerMsgBaseViewHolder) && (collection = this.mItems) != null && (!collection.isEmpty()) && i >= 0 && i < this.mItems.size()) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    ((OwnerMsgBaseViewHolder) viewHolder).h2((Message) obj);
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                switch (i) {
                    case -1:
                        int i2 = UnSupportViewHolder.l;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18b1, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new UnSupportViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    case 2:
                    case 8:
                    case 12:
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    case 30:
                    case 77:
                    case 86:
                    case 117:
                    case 168:
                        List<Long> list = OwnerMsgMediaViewHolder.k;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18ac, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        return new OwnerMsgMediaViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    case 5:
                    case 51:
                        int i3 = OwnerMsgBigEmojiViewHolder.g;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18ae, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        return new OwnerMsgBigEmojiViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    case 7:
                    case 84:
                    case 1004:
                        Lazy<Integer> lazy = OwnerMsgTextViewHolder.j;
                        return C576980MdJ.LIZ(parent, this.x);
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    case 109:
                    case 501:
                        int i4 = OwnerMsgAudioViewHolder.h;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18ad, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        return new OwnerMsgAudioViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                    case 21:
                    case 28:
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    case 58:
                    case 61:
                    case BaseNotice.CREATOR /* 62 */:
                    case 64:
                    case 74:
                    case 76:
                    case 80:
                    case 88:
                    case 110:
                    case 1021:
                        int i5 = OwnerMsgShareCommonViewHolder.i;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18b0, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                        return new OwnerMsgShareCommonViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                    default:
                        if (i > 0) {
                            Lazy<Integer> lazy2 = OwnerMsgTextViewHolder.j;
                            return C576980MdJ.LIZ(parent, this.x);
                        }
                        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(parent, i);
                        Intrinsics.checkNotNull(viewHolderOnCreateViewHolder);
                        return viewHolderOnCreateViewHolder;
                }
            }
        };
        RecyclerView recyclerView2 = (RecyclerView) this.d.getValue();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f);
        }
        RecyclerView recyclerView3 = (RecyclerView) this.d.getValue();
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView4 = (RecyclerView) this.d.getValue();
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05l7
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view2, parent, state);
                    if (parent.getChildAdapterPosition(view2) == 0) {
                        int i = GroupOwnerMsgFragmentNew.k;
                        outRect.top = -GroupOwnerMsgFragmentNew.k;
                    }
                }
            });
        }
        C576970MdI c576970MdI = this.f;
        if (c576970MdI != null) {
            c576970MdI.o = this;
        }
        if (c576970MdI != null) {
            c576970MdI.setShowFooter(false);
        }
        vV().a.observe(getViewLifecycleOwner(), new C1310104xk(new ALambdaS920S0100000_36(this, 435)));
        vV().b.observe(getViewLifecycleOwner(), new C1310104xk(new ALambdaS920S0100000_36(this, 436)));
        vV().c.observe(getViewLifecycleOwner(), new C1310104xk(new ALambdaS920S0100000_36(this, 437)));
        if (uV(false) == null) {
            DmtStatusView dmtStatusView = (DmtStatusView) this.e.getValue();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.LJFF(" ");
            builder.desc(R.string.__res_0x7f1141b9);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2937));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        } else {
            DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder2, "createDefaultBuilder(...)");
            builderCreateDefaultBuilder2.LJIIJ(new ViewGroup.LayoutParams(-1, -2));
            View viewUV2 = null;
            if (getActivity() != null) {
                viewUV = uV(true);
                if (viewUV != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewUV, new ACListenerS40S0100000_2(this, 2938));
                }
            } else {
                viewUV = null;
            }
            builderCreateDefaultBuilder2.setErrorView(viewUV);
            if (getActivity() != null) {
                viewUV2 = uV(false);
            }
            builderCreateDefaultBuilder2.setEmptyView(viewUV2);
            DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
                dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
            }
        }
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("conversation_id")) == null) {
            string = "";
        }
        this.h = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("enter_from")) == null) {
            string2 = "";
        }
        this.g = string2;
        C1863270yTi c1863270yTiVV = vV();
        String conId = this.h;
        c1863270yTiVV.getClass();
        Intrinsics.checkNotNullParameter(conId, "conId");
        c1863270yTiVV.f = conId;
        c1863270yTiVV.d = false;
        c1863270yTiVV.e = 0L;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.h);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (string3 = Long.valueOf(coreInfo.getOwner()).toString()) != null) {
            str = string3;
        }
        String cId = this.h;
        String enterFrom = this.g;
        String str2 = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(cId, "cId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("author_id", str);
        c1849320y7D.LJJIFFI("group_id", cId);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        C1866710yZG.LJFF("show_group_owner_his", c1849320y7D.builder());
        ((DmtStatusView) this.e.getValue()).showLoading();
        onRefresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18af, viewGroup, false);
    }
}
