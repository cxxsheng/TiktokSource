package com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission;

import X.AbstractC1866010yY8;
import X.C0KHD;
import X.C0M19;
import X.C15IZ;
import X.C1849320y7D;
import X.C1865230yWs;
import X.C1866710yZG;
import X.C20538815Ih;
import X.InterfaceC1834930xk0;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchApi;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.WorkBenchDetailModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view.WorkBenchMissionFitPanel2;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.MissionCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionCardBody;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WorkBenchMissionFragment extends AbstractC1866010yY8 implements InterfaceC1834930xk0 {
    public static final /* synthetic */ int r = 0;
    public Map<Integer, View> e = new LinkedHashMap();
    public Integer f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10882m;
    public WorkBenchMissionFitPanel2 n;
    public boolean o;
    public final Lazy p;
    public C20538815Ih q;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "WorkBenchMissionFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/workbench/detail/mission/WorkBenchMissionFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WorkBenchMissionFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    public final C1865230yWs IV() {
        return (C1865230yWs) this.p.getValue();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.InterfaceC1834930xk0
    public final boolean onBackPressed() {
        WorkBenchMissionFitPanel2 workBenchMissionFitPanel2 = this.n;
        if (workBenchMissionFitPanel2 == null || !workBenchMissionFitPanel2.LIZLLL()) {
            return false;
        }
        WorkBenchMissionFitPanel2 workBenchMissionFitPanel22 = this.n;
        if (workBenchMissionFitPanel22 != null) {
            workBenchMissionFitPanel22.LIZJ();
        }
        return true;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1865230yWs c1865230yWsIV = IV();
        if (!c1865230yWsIV.f3842m) {
            c1865230yWsIV.kl1(c1865230yWsIV.f, c1865230yWsIV.g, false);
        }
        if (!this.o) {
            JV(false);
        }
    }

    public WorkBenchMissionFragment() {
        BtmSDK.INSTANCE.registerPageClass(WorkBenchMissionFragment.class, "a1128.b4341.c0.d0", true);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 771));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 772));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 767));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 774));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 773));
        this.f10882m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        this.o = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 483));
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Integer numValueOf;
        super.onCreate(bundle);
        if (this.f == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                numValueOf = Integer.valueOf(arguments.getInt("enter_card_type"));
            } else {
                numValueOf = null;
            }
            this.f = numValueOf;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.e).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void JV(boolean z) {
        String str;
        Integer numValueOf;
        long jLongValue;
        String str2;
        Long unreadCnt;
        Integer num;
        if (z && (num = this.f) != null && num.intValue() == 1) {
            str = "workbench_click";
        } else {
            str = "tab_change";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("page_type", "business_task");
        c1849320y7D.LJJIFFI("enter_method", str);
        C20538815Ih c20538815Ih = this.q;
        if (c20538815Ih != null) {
            List<Object> list = c20538815Ih.b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof MissionCardBody) || (obj instanceof RecommendMissionCardBody)) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        c1849320y7D.LJI(numValueOf, "task_count");
        WorkBenchCellModel workBenchCellModelLIZJ = C0KHD.LIZJ(1);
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

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yWu] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0yX0] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((RecyclerView) this.g.getValue()).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.q = new C20538815Ih(new C15IZ() { // from class: X.0yWu
            @Override // X.C15IZ
            public final boolean LIZIZ(MissionCardBody missionCardBody) {
                String missionId;
                C1865230yWs c1865230yWsIV = this.LIZ.IV();
                c1865230yWsIV.getClass();
                String missionId2 = null;
                if (missionCardBody != null) {
                    missionId = missionCardBody.getMissionId();
                } else {
                    missionId = null;
                }
                if (TextUtils.isEmpty(missionId)) {
                    return false;
                }
                HashSet<String> hashSet = c1865230yWsIV.n;
                if (missionCardBody != null) {
                    missionId2 = missionCardBody.getMissionId();
                }
                return CollectionsKt___CollectionsKt.contains(hashSet, missionId2);
            }

            @Override // X.C15IZ
            public final void LIZ(MissionCardBody missionCardBody, String str) {
                C1032410crc.LIZ(str);
                C1865230yWs c1865230yWsIV = this.LIZ.IV();
                c1865230yWsIV.getClass();
                if (missionCardBody != null) {
                    missionCardBody.setUnreadDot(false);
                    String missionId = missionCardBody.getMissionId();
                    if (missionId != null) {
                        c1865230yWsIV.n.add(missionId);
                    }
                }
            }

            @Override // X.C15IZ
            public final void LIZJ(C1865280yWx c1865280yWx, final int i) {
                if (c1865280yWx != null && c1865280yWx.LIZ) {
                    final C1865230yWs c1865230yWsIV = this.LIZ.IV();
                    c1865230yWsIV.fl1();
                    WorkBenchApi.LIZ.getClass();
                    C1831510xeU.LIZJ(WorkBenchApi.Companion.LIZ().getWorkBenchDetail(1, c1865230yWsIV.f, c1865230yWsIV.g, c1865230yWsIV.h), new ApiObserver<WorkBenchDetailModel>(c1865230yWsIV.e) { // from class: X.0yWt
                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onError(e);
                            c1865230yWsIV.el1(e);
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                        public final void LIZJ(WorkBenchDetailModel workBenchDetailModel) {
                            long jLongValue;
                            WorkBenchDetailModel workBenchDetailModel2 = workBenchDetailModel;
                            String strLIZ = null;
                            if (workBenchDetailModel2 != null && workBenchDetailModel2.status_code == 0) {
                                c1865230yWsIV.k = i;
                                ArrayList arrayList = new ArrayList();
                                C1865230yWs c1865230yWs = c1865230yWsIV;
                                Long cursor = workBenchDetailModel2.getCursor();
                                if (cursor != null) {
                                    jLongValue = cursor.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                c1865230yWs.h = jLongValue;
                                List<MissionCardBody> listLJJLJ = workBenchDetailModel2.LJJLJ();
                                boolean zBooleanValue = false;
                                if (listLJJLJ != null && !listLJJLJ.isEmpty()) {
                                    arrayList.addAll(listLJJLJ);
                                }
                                if (Intrinsics.areEqual(workBenchDetailModel2.getHasMore(), Boolean.TRUE)) {
                                    arrayList.add(new C1865280yWx(true));
                                } else {
                                    arrayList.add(new C1865280yWx(false));
                                    C1865270yWw c1865270yWwLJJLL = workBenchDetailModel2.LJJLL();
                                    if (c1865270yWwLJJLL != null) {
                                        strLIZ = c1865270yWwLJJLL.LIZ();
                                    }
                                    if (!TextUtils.isEmpty(strLIZ)) {
                                        arrayList.add(new C1865260yWv(workBenchDetailModel2.LJJLL()));
                                    }
                                }
                                C1865230yWs c1865230yWs2 = c1865230yWsIV;
                                Boolean hasMore = workBenchDetailModel2.getHasMore();
                                if (hasMore != null) {
                                    zBooleanValue = hasMore.booleanValue();
                                }
                                c1865230yWs2.gl1(arrayList, zBooleanValue);
                                return;
                            }
                            C1865230yWs c1865230yWs3 = c1865230yWsIV;
                            if (workBenchDetailModel2 != null) {
                                strLIZ = workBenchDetailModel2.status_msg;
                            }
                            c1865230yWs3.el1(new Throwable(strLIZ));
                        }
                    }, null);
                    C20538815Ih c20538815Ih = this.LIZ.q;
                    if (c20538815Ih != null) {
                        c20538815Ih.LLLLJI("click_spread");
                        return;
                    }
                    return;
                }
                C1865230yWs c1865230yWsIV2 = this.LIZ.IV();
                c1865230yWsIV2.k = i;
                WorkBenchDetailModel workBenchDetailModel = c1865230yWsIV2.l;
                if (workBenchDetailModel != null) {
                    c1865230yWsIV2.ll1(workBenchDetailModel, false, false);
                }
                C20538815Ih c20538815Ih2 = this.LIZ.q;
                if (c20538815Ih2 == null) {
                    return;
                }
                c20538815Ih2.LLLLJI("click_fold");
            }
        });
        final Context context = getContext();
        if (context != null) {
            RecyclerView recyclerView = (RecyclerView) this.g.getValue();
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 10.0f);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context, iDip2Px) { // from class: X.05Rn
                public final int a;
                public final Paint b;

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.a = iDip2Px;
                    Paint paint = new Paint();
                    this.b = paint;
                    paint.setAntiAlias(true);
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060007));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDraw(c, parent, state);
                    int childCount = parent.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                            return;
                        }
                        int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop();
                        Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(50331648);
                        if (tag instanceof Integer) {
                            iIntValue = ((Number) tag).intValue();
                        } else {
                            iIntValue = this.a;
                        }
                        c.drawRect(parent.getPaddingLeft(), top - iIntValue, parent.getWidth() - parent.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop(), this.b);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view2) > 0) {
                        Object tag = view2.getTag(50331648);
                        if (tag instanceof Integer) {
                            iIntValue = ((Number) tag).intValue();
                        } else {
                            iIntValue = this.a;
                        }
                        outRect.top = iIntValue;
                    }
                }
            });
        }
        ((RecyclerView) this.g.getValue()).setAdapter(this.q);
        this.n = new WorkBenchMissionFitPanel2((ViewStub) this.f10882m.getValue(), IV(), new Object() { // from class: X.0yX0
        });
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f113da2);
        builder.desc(R.string.__res_0x7f113da1);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.LIZ(ButtonStyle.BORDER, "重试", new ACListenerS57S0100000_20(this, 129));
        dmtDefaultView.setStatus(builder.build());
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.desc(R.string.__res_0x7f11449d);
        dmtDefaultView2.setStatus(builder2.build());
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
        builder3.useDefaultLoadingView();
        builder3.setEmptyView(dmtDefaultView2);
        builder3.setErrorView(dmtDefaultView);
        statusView.setBuilder(builder3);
        C1865230yWs c1865230yWsIV = IV();
        c1865230yWsIV.getClass();
        c1865230yWsIV.e = this;
        IV().cl1(this, C0M19.LIZ(new ALambdaS867S0100000_36(this, 769), new ALambdaS920S0100000_36(this, 432), new ALambdaS973S0100000_36(this, 38)), C0M19.LIZ(new ALambdaS867S0100000_36(this, 770), new ALambdaS920S0100000_36(this, 433), new ALambdaS973S0100000_36(this, 39)), null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1862, viewGroup, false);
    }
}
