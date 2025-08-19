package com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view;

import X.C08QN;
import X.C1435805cv;
import X.C1748690vUu;
import X.C1849320y7D;
import X.C1864320yVP;
import X.C1864340yVR;
import X.C1864380yVV;
import X.C1865230yWs;
import X.C1865310yX0;
import X.C1866710yZG;
import X.C290430BJu;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.WorkBenchDetailModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view.WorkBenchMissionFitPanel2;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.FitModelItem;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.WorkBenchFitModel;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WorkBenchMissionFitPanel2 extends ExViewStub {
    public final C1865230yWs a;
    public DmtTextView b;
    public RecyclerView c;
    public C290430BJu d;
    public C1864380yVV e;
    public int f;
    public int g;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1d05;
    }

    public final boolean LIZLLL() {
        C1864380yVV c1864380yVV = this.e;
        if (c1864380yVV == null || !c1864380yVV.isShowing()) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        C1864380yVV c1864380yVV = this.e;
        if (c1864380yVV == null) {
            return;
        }
        c1864380yVV.LIZJ();
        DmtTextView dmtTextView = this.b;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceTv");
            dmtTextView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已收起，");
        DmtTextView dmtTextView3 = this.b;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceTv");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        sb.append((Object) dmtTextView2.getText());
        C1435805cv.LIZJ(dmtTextView, StringBuilderCache.release(sb));
    }

    public final void LJ() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("task_source", String.valueOf(this.f));
        c1849320y7D.LJJIFFI("task_status", String.valueOf(this.g));
        C1866710yZG.LJFF("screen_setting_click", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        List mutableList;
        WorkBenchFitModel workBenchFitModelLJJLIIJ;
        List<FitModelItem> missionSource;
        int i;
        String name;
        FitModelItem fitModelItem;
        WorkBenchFitModel workBenchFitModelLJJLIIJ2;
        List<FitModelItem> missionSource2;
        WorkBenchFitModel workBenchFitModelLJJLIIJ3;
        List<FitModelItem> missionStatus;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.yp6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        WorkBenchDetailModel workBenchDetailModel = this.a.l;
        DmtTextView dmtTextView = null;
        if (workBenchDetailModel != null && (workBenchFitModelLJJLIIJ3 = workBenchDetailModel.LJJLIIJ()) != null && (missionStatus = workBenchFitModelLJJLIIJ3.getMissionStatus()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : missionStatus) {
                Integer value = ((FitModelItem) obj).getValue();
                if (value == null || value.intValue() != 0) {
                    arrayList.add(obj);
                }
            }
            List<FitModelItem> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList2 != null) {
                RecyclerView recyclerView = this.c;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    recyclerView = null;
                }
                RecyclerView recyclerView2 = this.c;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    recyclerView2 = null;
                }
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
                C290430BJu c290430BJu = new C290430BJu(new ALambdaS920S0100000_36(this, 434));
                this.d = c290430BJu;
                c290430BJu.b = mutableList2;
                RecyclerView recyclerView3 = this.c;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    recyclerView3 = null;
                }
                recyclerView3.setAdapter(this.d);
            }
        }
        WorkBenchDetailModel workBenchDetailModel2 = this.a.l;
        if (workBenchDetailModel2 != null && (workBenchFitModelLJJLIIJ2 = workBenchDetailModel2.LJJLIIJ()) != null && (missionSource2 = workBenchFitModelLJJLIIJ2.getMissionSource()) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) missionSource2);
        } else {
            mutableList = null;
        }
        if (C1748690vUu.LIZIZ(mutableList)) {
            DmtTextView dmtTextView2 = this.b;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sourceTv");
                dmtTextView2 = null;
            }
            if (mutableList != null && (fitModelItem = (FitModelItem) mutableList.get(0)) != null) {
                name = fitModelItem.getName();
            } else {
                name = null;
            }
            dmtTextView2.setText(name);
        }
        ArrayList arrayList2 = new ArrayList();
        WorkBenchDetailModel workBenchDetailModel3 = this.a.l;
        if (workBenchDetailModel3 != null && (workBenchFitModelLJJLIIJ = workBenchDetailModel3.LJJLIIJ()) != null && (missionSource = workBenchFitModelLJJLIIJ.getMissionSource()) != null) {
            for (FitModelItem fitModelItem2 : missionSource) {
                C1864320yVP c1864320yVP = new C1864320yVP();
                String name2 = fitModelItem2.getName();
                if (name2 == null) {
                    name2 = "";
                }
                c1864320yVP.LIZLLL = name2;
                c1864320yVP.LJFF = R.id.lfa;
                c1864320yVP.LJI = fitModelItem2;
                c1864320yVP.LJ = R.color.TextPrimary;
                c1864320yVP.LIZ = R.id.lfa;
                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    i = R.drawable.im_setting_list_selected_white;
                } else {
                    i = R.drawable.im_setting_list_selected;
                }
                c1864320yVP.LIZIZ = i;
                arrayList2.add(new C1864340yVR(c1864320yVP));
            }
        }
        DmtTextView dmtTextView3 = this.b;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceTv");
            dmtTextView3 = null;
        }
        Context context = dmtTextView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1864380yVV c1864380yVV = new C1864380yVV(context, arrayList2);
        this.e = c1864380yVV;
        c1864380yVV.LJIIJ = new C08QN() { // from class: X.0yWq
            @Override // X.C08QN
            public final void LIZ(View v) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(v, "v");
                Object tag = v.getTag(R.id.lfa);
                if (tag instanceof FitModelItem) {
                    FitModelItem fitModelItem3 = (FitModelItem) tag;
                    Integer value2 = fitModelItem3.getValue();
                    if (value2 != null) {
                        iIntValue = value2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    WorkBenchMissionFitPanel2 workBenchMissionFitPanel2 = this.LIZ;
                    if (workBenchMissionFitPanel2.f != iIntValue) {
                        workBenchMissionFitPanel2.f = iIntValue;
                        DmtTextView dmtTextView4 = workBenchMissionFitPanel2.b;
                        if (dmtTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sourceTv");
                            dmtTextView4 = null;
                        }
                        dmtTextView4.setText(fitModelItem3.getName());
                        WorkBenchMissionFitPanel2 workBenchMissionFitPanel22 = this.LIZ;
                        workBenchMissionFitPanel22.a.kl1(workBenchMissionFitPanel22.f, workBenchMissionFitPanel22.g, true);
                    }
                    this.LIZ.LJ();
                }
            }
        };
        DmtTextView dmtTextView4 = this.b;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceTv");
        } else {
            dmtTextView = dmtTextView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS65S0100000_28(this, 46));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkBenchMissionFitPanel2(ViewStub viewStub, C1865230yWs viewModel, C1865310yX0 listener) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = viewModel;
        this.f = viewModel.f;
        this.g = viewModel.g;
    }
}
