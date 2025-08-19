package com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation;

import X.AbstractC1866010yY8;
import X.C0KHD;
import X.C0M19;
import X.C1849320y7D;
import X.C1859830yOA;
import X.C1865570yXQ;
import X.C1865580yXR;
import X.C1866560yZ1;
import X.C1866710yZG;
import X.InterfaceC1512505pI;
import X.InterfaceC287430B8g;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.WorkBenLifeDelFixSetting;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchApi;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchManager;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.ConversationCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.WorkBenchDetailModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WorkBenchConversationFragment extends AbstractC1866010yY8 {
    public static final /* synthetic */ int l = 0;
    public Integer e;
    public RecyclerView f;
    public DmtStatusView g;
    public C1865570yXQ h;
    public boolean j = true;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 765));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "WorkBenchConversationFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/workbench/detail/conversation/WorkBenchConversationFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WorkBenchConversationFragment";
    }

    public final WorkBenchConversationViewModel IV() {
        return (WorkBenchConversationViewModel) this.k.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        WorkBenchManager workBenchManager = C1859830yOA.LJIIIIZZ().i;
        if (workBenchManager != null) {
            workBenchManager.LIZLLL(IV());
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        WorkBenchConversationViewModel workBenchConversationViewModelIV = IV();
        workBenchConversationViewModelIV.f = false;
        QmiHandler.removeMessages2((Handler) workBenchConversationViewModelIV.j.getValue(), 20211202);
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        WorkBenchConversationViewModel workBenchConversationViewModelIV = IV();
        workBenchConversationViewModelIV.f = true;
        workBenchConversationViewModelIV.kl1(true);
        if (!this.j) {
            JV(false);
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Integer numValueOf;
        super.onCreate(bundle);
        if (this.e == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                numValueOf = Integer.valueOf(arguments.getInt("enter_card_type"));
            } else {
                numValueOf = null;
            }
            this.e = numValueOf;
        }
    }

    public final void KV(boolean z) {
        RecyclerView recyclerView = null;
        if (z) {
            DmtStatusView dmtStatusView = this.g;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.setVisibility(0);
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvMessage");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(8);
            return;
        }
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setVisibility(8);
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMessage");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setVisibility(0);
    }

    public final void JV(boolean z) {
        String str;
        long jLongValue;
        String str2;
        Long unreadCnt;
        Integer num;
        if (z && (num = this.e) != null && num.intValue() == 2) {
            str = "workbench_click";
        } else {
            str = "tab_change";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("page_type", "invite_cooperation");
        c1849320y7D.LJJIFFI("enter_method", str);
        C1865570yXQ c1865570yXQ = this.h;
        if (c1865570yXQ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1865570yXQ = null;
        }
        c1849320y7D.LJIL(c1865570yXQ.getBasicItemCount(), "task_count");
        WorkBenchCellModel workBenchCellModelLIZJ = C0KHD.LIZJ(2);
        if (workBenchCellModelLIZJ != null && (unreadCnt = workBenchCellModelLIZJ.getUnreadCnt()) != null) {
            jLongValue = unreadCnt.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0) {
            if (workBenchCellModelLIZJ != null && workBenchCellModelLIZJ.isMute()) {
                str2 = "yellow_dot";
            } else {
                str2 = "number_dot";
            }
            c1849320y7D.LJJIFFI("notice_type", str2);
        } else {
            c1849320y7D.LJJIFFI("notice_type", "");
        }
        c1849320y7D.LJIJJLI(jLongValue, "show_cnt");
        C1866710yZG.LJFF("enter_task_list_page", c1849320y7D.builder());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment$initViews$1] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1865570yXQ c1865570yXQ = new C1865570yXQ(new InterfaceC287430B8g() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment$initViews$1
            @Override // X.InterfaceC287430B8g
            public final void LIZ(Integer num, C1865580yXR c1865580yXR) {
                String string;
                if ((c1865580yXR != null && c1865580yXR.i == 3) || (!((Boolean) WorkBenLifeDelFixSetting.LIZ.getValue()).booleanValue() && c1865580yXR != null)) {
                    WorkBenchConversationFragment workBenchConversationFragment = this.LIZ;
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    Context context = workBenchConversationFragment.getContext();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f113e57);
                    } else {
                        string = null;
                    }
                    ALambdaS132S0400000_12 aLambdaS132S0400000_12 = new ALambdaS132S0400000_12(workBenchConversationFragment, c1865580yXR, num, c1865580yXR, 11);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, string, true, aLambdaS132S0400000_12);
                    FragmentActivity activity = workBenchConversationFragment.getActivity();
                    if (activity != null) {
                        C1866560yZ1.LJI(activity);
                    }
                }
            }
        });
        c1865570yXQ.setShowFooter(false);
        c1865570yXQ.o = new InterfaceC1512505pI() { // from class: X.0yVo
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                final WorkBenchConversationViewModel workBenchConversationViewModelIV = this.a.IV();
                workBenchConversationViewModelIV.fl1();
                WorkBenchApi.LIZ.getClass();
                C1831510xeU.LIZJ(WorkBenchApi.Companion.LIZ().getWorkBenchDetail(2, 0, 0, workBenchConversationViewModelIV.h), new ApiObserver<WorkBenchDetailModel>(workBenchConversationViewModelIV.e) { // from class: X.0yVn
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(WorkBenchDetailModel workBenchDetailModel) {
                        String str;
                        boolean zBooleanValue;
                        long jLongValue;
                        WorkBenchDetailModel workBenchDetailModel2 = workBenchDetailModel;
                        if (workBenchDetailModel2 == null) {
                            workBenchConversationViewModelIV.el1(new Exception("result is null"));
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("workbench loadMoreConversations logid=");
                        BaseResponse.ServerTimeExtra serverTimeExtra = workBenchDetailModel2.extra;
                        if (serverTimeExtra != null) {
                            str = serverTimeExtra.logid;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        sb.append(", unread=");
                        sb.append(workBenchDetailModel2.LJJLIIIJLLLLLLLZ());
                        IMLog.i(StringBuilderCache.release(sb));
                        ArrayList arrayList = new ArrayList();
                        if (workBenchDetailModel2.status_code != 0) {
                            return;
                        }
                        List<ConversationCardBody> listLJJLIIIJLJLI = workBenchDetailModel2.LJJLIIIJLJLI();
                        if (listLJJLIIIJLJLI != null) {
                            Function1<ConversationCardBody, C1865580yXR> function1 = workBenchConversationViewModelIV.i;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
                            Iterator<T> it = listLJJLIIIJLJLI.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(function1.invoke(it.next()));
                            }
                            arrayList.addAll(arrayList2);
                        }
                        if (Intrinsics.areEqual(workBenchDetailModel2.getHasMore(), Boolean.TRUE)) {
                            WorkBenchConversationViewModel workBenchConversationViewModel = workBenchConversationViewModelIV;
                            Long cursor = workBenchDetailModel2.getCursor();
                            if (cursor != null) {
                                jLongValue = cursor.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            workBenchConversationViewModel.h = jLongValue;
                        }
                        WorkBenchConversationViewModel workBenchConversationViewModel2 = workBenchConversationViewModelIV;
                        Boolean hasMore = workBenchDetailModel2.getHasMore();
                        if (hasMore != null) {
                            zBooleanValue = hasMore.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        workBenchConversationViewModel2.gl1(arrayList, zBooleanValue);
                    }
                }, null);
                this.a.KV(false);
            }
        };
        this.h = c1865570yXQ;
        RecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMessage");
            recyclerView = null;
        }
        C1865570yXQ c1865570yXQ2 = this.h;
        if (c1865570yXQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1865570yXQ2 = null;
        }
        recyclerView.setAdapter(c1865570yXQ2);
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMessage");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder.title(R.string.__res_0x7f113da0);
        builder.LIZ.LJIIZILJ = true;
        dmtDefaultView.setStatus(builder.build());
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(dmtDefaultView2.getContext());
        builder2.title(R.string.__res_0x7f113da2);
        builder2.desc(R.string.__res_0x7f113da1);
        builder2.LIZ.LJIIZILJ = true;
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f114c42, new ACListenerS43S0100000_6(this, 515));
        dmtDefaultView2.setStatus(builder2.build());
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
        builder3.useDefaultLoadingView();
        builder3.setEmptyView(dmtDefaultView);
        builder3.setErrorView(dmtDefaultView2);
        dmtStatusView.setBuilder(builder3);
        WorkBenchManager workBenchManager = C1859830yOA.LJIIIIZZ().i;
        if (workBenchManager != null) {
            workBenchManager.LIZ(IV());
        }
        IV().e = this;
        IV().cl1(this, C0M19.LIZ(new ALambdaS843S0100000_12(this, 171), new ALambdaS896S0100000_12(this, 474), new ALambdaS949S0100000_12(this, 26)), C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), new ALambdaS896S0100000_12(this, 475), new ALambdaS949S0100000_12(this, 27)), C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), AFLambdaS367S0000000_13.get$arr$(161), new ALambdaS949S0100000_12(this, 28)));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1861, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wm3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
