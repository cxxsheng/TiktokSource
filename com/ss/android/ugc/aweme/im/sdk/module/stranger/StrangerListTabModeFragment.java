package com.ss.android.ugc.aweme.im.sdk.module.stranger;

import X.AbstractC20455714uG;
import X.AbstractC2386941IPh;
import X.C01G4;
import X.C03WD;
import X.C0FEA;
import X.C1233080i5H;
import X.C1363380lTR;
import X.C1384350m1G;
import X.C1408230mdm;
import X.C1722320uoN;
import X.C1731460v37;
import X.C1738730vEq;
import X.C1748690vUu;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1857590yKY;
import X.C1859080yMx;
import X.C1864400yVX;
import X.C20456014uJ;
import X.C20456114uK;
import X.C20456214uL;
import X.C205067155y;
import X.C20541815Jl;
import X.C3205016a;
import X.InterfaceC1512505pI;
import X.InterfaceC1738710vEo;
import X.InterfaceC1847080y3b;
import X.InterfaceC205063155u;
import X.InterfaceC205068155z;
import X.RunnableC205064155v;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS129S0200000_36;
import Y.ACallableS134S0200000_41;
import Y.AConsumerS128S0100000_41;
import Y.AContinuationS56S0201000_41;
import Y.AContinuationS686S0100000_41;
import Y.ADListenerS718S0100000_36;
import Y.AOSubscribeS779S0100000_41;
import Y.AObjectS178S0100000_41;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.tabs.TabLayout;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogSkyEyeSetting;
import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerGarbageFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS617S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public final class StrangerListTabModeFragment extends Fragment implements InterfaceC1512505pI, InterfaceC1738710vEo, InterfaceC205063155u, SceneInterface {
    public RecyclerView d;
    public DmtStatusView e;
    public ImTextTitleBar f;
    public C1857590yKY g;
    public InterfaceC205068155z h;
    public ImageView j;
    public TabLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f10770m;
    public C20456114uK n;
    public AbstractC20455714uG o;
    public C20456214uL p;
    public C1233080i5H q;
    public Disposable r;
    public View v;
    public C1864400yVX z;
    public final String c = "StrangerListTabModeFragment";
    public final ImThreadPoolExecutor s = ImThreadManager.LJI();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10771t = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 186));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(415));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 185));
    public final AObjectS178S0100000_41 x = new AObjectS178S0100000_41(this, 3);
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 184));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/stranger/StrangerListTabModeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StrangerListTabModeFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C20456014uJ.LIZIZ = 0L;
        C20456014uJ.LIZJ = 0;
        C20456014uJ.LIZ = 0L;
        C20456014uJ.LIZLLL = 0L;
        C20456014uJ.LJFF = false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        AbstractC20455714uG abstractC20455714uG = this.o;
        AbstractC20455714uG abstractC20455714uG2 = null;
        if (abstractC20455714uG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
            abstractC20455714uG = null;
        }
        if (abstractC20455714uG.isLoading()) {
            return;
        }
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        if (!dmtStatusView.isLoading()) {
            C1857590yKY c1857590yKY = this.g;
            if (c1857590yKY == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                c1857590yKY = null;
            }
            c1857590yKY.showLoadMoreLoading();
        }
        C1384350m1G c1384350m1G = new C1384350m1G(1, Integer.valueOf(CommonExtKt.LIZ() ? 1 : 0));
        AbstractC20455714uG abstractC20455714uG3 = this.o;
        if (abstractC20455714uG3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
        } else {
            abstractC20455714uG2 = abstractC20455714uG3;
        }
        abstractC20455714uG2.cj(GsonUtil.LJIIJJI(c1384350m1G));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1738730vEq.LIZJ(this);
        C20456114uK c20456114uK = this.n;
        if (c20456114uK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pureStrangerModel");
            c20456114uK = null;
        }
        c20456114uK.a.LIZIZ().unregister();
        C20456214uL c20456214uL = this.p;
        if (c20456214uL != null) {
            c20456214uL.a.LIZIZ().unregister();
        }
        if (C01G4.LIZ(16)) {
            RecyclerView recyclerView = this.d;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setAdapter(null);
        }
        C1859080yMx.LIZLLL.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C205067155y c205067155yLIZ;
        super.onResume();
        if (C1722320uoN.LIZIZ(2) && (c205067155yLIZ = UnderAgeDialogSkyEyeSetting.LIZ(2, false)) != null) {
            if (c205067155yLIZ.LIZIZ() != null && c205067155yLIZ.LIZJ() != null && c205067155yLIZ.LIZ() != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                long jLJJJZ = C1754050vdY.LJ().LJJJZ(2);
                String strLIZJ = c205067155yLIZ.LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                String strLIZ = c205067155yLIZ.LIZ();
                Intrinsics.checkNotNull(strLIZ);
                ImSecurityInterventionConfig imSecurityInterventionConfigLIZIZ = c205067155yLIZ.LIZIZ();
                Intrinsics.checkNotNull(imSecurityInterventionConfigLIZIZ);
                C20541815Jl.LIZIZ(2, fragmentActivityRequireActivity, jLJJJZ, strLIZJ, strLIZ, imSecurityInterventionConfigLIZIZ, null);
                return;
            }
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config ");
            sb.append(c205067155yLIZ.LIZIZ());
            sb.append(", interventionCode ");
            sb.append(c205067155yLIZ.LIZJ());
            sb.append(", bizScene ");
            sb.append(c205067155yLIZ.LIZ());
            IMLog.e(str, StringBuilderCache.release(sb));
        }
    }

    public final void refreshData() {
        AbstractC20455714uG abstractC20455714uG = this.o;
        AbstractC20455714uG abstractC20455714uG2 = null;
        if (abstractC20455714uG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
            abstractC20455714uG = null;
        }
        if (abstractC20455714uG.isLoading()) {
            return;
        }
        C1384350m1G c1384350m1G = new C1384350m1G(1, Integer.valueOf(CommonExtKt.LIZ() ? 1 : 0));
        C20456014uJ.LIZIZ = 0L;
        C20456014uJ.LIZJ = 0;
        C20456014uJ.LIZ = 0L;
        C20456014uJ.LIZLLL = 0L;
        C20456014uJ.LJFF = false;
        C20456014uJ.LIZ = System.currentTimeMillis();
        if (C20456014uJ.LIZ()) {
            C20456014uJ.LIZIZ = System.currentTimeMillis();
        }
        AbstractC20455714uG abstractC20455714uG3 = this.o;
        if (abstractC20455714uG3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
        } else {
            abstractC20455714uG2 = abstractC20455714uG3;
        }
        abstractC20455714uG2.il1(GsonUtil.LJIIJJI(c1384350m1G));
    }

    public final void vV() {
        Context context;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (getActivity() != null) {
            View view = this.v;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                context = null;
            } else {
                context = view.getContext();
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                String strLIZ = C0FEA.LIZ(R.string.__res_0x7f1145bf);
                duxActionSheetBuilder.LIZ = null;
                duxActionSheetBuilder.LIZIZ = strLIZ;
                duxActionSheetBuilder.addHighlightAction(C0FEA.LIZ(R.string.__res_0x7f113d7a), new ALambdaS617S0200000_41(this, booleanRef, 1));
                DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                duxActionSheetBuild.show(supportFragmentManager, (String) null);
                duxActionSheetBuild.addOnDismissListener(new ADListenerS718S0100000_36(booleanRef, 11));
            }
        }
    }

    @Override // X.InterfaceC1738710vEo
    public final void refreshUnReadCount(int i) {
        ImTextTitleBar imTextTitleBar = this.f;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        imTextTitleBar.setLeftUnReadCount(i);
    }

    @Override // X.InterfaceC205063155u
    public final <T extends AbstractC2386941IPh> PriorityManager lf(Class<T> clazzPriority) {
        Intrinsics.checkNotNullParameter(clazzPriority, "clazzPriority");
        PriorityManager priorityManager = (PriorityManager) ((HashMap) this.u.getValue()).get(clazzPriority);
        if (priorityManager == null) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return null;
            }
            PriorityManager priorityManager2 = new PriorityManager(activity, this);
            ((HashMap) this.u.getValue()).put(clazzPriority, priorityManager2);
            return priorityManager2;
        }
        return priorityManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV(X.AbstractC20455714uG r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L9b
            X.14uG r0 = r6.o
            java.lang.String r5 = "strangerModel"
            r2 = 0
            if (r0 != 0) goto Ld
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        Ld:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L9b
            X.14uK r0 = r6.n
            if (r0 != 0) goto L1d
            java.lang.String r0 = "pureStrangerModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L1d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            java.lang.String r4 = "stranger_chat_cell_tab_click"
            java.lang.String r3 = "tab_name"
            if (r0 == 0) goto L9e
            java.lang.String r1 = "stranger_message"
            X.0LpS r0 = X.C1866710yZG.LIZLLL()
            X.0y7D r0 = (X.C1849320y7D) r0
            r0.LJJIFFI(r3, r1)
            java.util.Map r0 = r0.builder()
            X.C1866710yZG.LJFF(r4, r0)
        L39:
            X.14uG r0 = r6.o
            if (r0 != 0) goto L41
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        L41:
            androidx.lifecycle.MutableLiveData r1 = r0.e
            Y.AObjectS178S0100000_41 r0 = r6.x
            r1.removeObserver(r0)
            r6.o = r7
            androidx.lifecycle.MutableLiveData r0 = r7.e
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L6b
            X.14uG r0 = r6.o
            if (r0 != 0) goto L5a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        L5a:
            androidx.lifecycle.MutableLiveData r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L89
            boolean r1 = r0.isEmpty()
            r0 = 1
            if (r1 != r0) goto L89
        L6b:
            X.14uG r0 = r6.o
            if (r0 != 0) goto L73
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        L73:
            boolean r0 = r0.isLoading()
            if (r0 != 0) goto L89
            r6.refreshData()
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r6.e
            if (r0 != 0) goto L86
            java.lang.String r0 = "statusView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L86:
            r0.showLoading()
        L89:
            X.14uG r0 = r6.o
            if (r0 != 0) goto L9c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
        L90:
            androidx.lifecycle.MutableLiveData r2 = r2.e
            androidx.lifecycle.LifecycleOwner r1 = r6.getViewLifecycleOwner()
            Y.AObjectS178S0100000_41 r0 = r6.x
            r2.observe(r1, r0)
        L9b:
            return
        L9c:
            r2 = r0
            goto L90
        L9e:
            X.14uL r0 = r6.p
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L39
            java.lang.String r1 = "trash_message"
            X.0LpS r0 = X.C1866710yZG.LIZLLL()
            X.0y7D r0 = (X.C1849320y7D) r0
            r0.LJJIFFI(r3, r1)
            java.util.Map r0 = r0.builder()
            X.C1866710yZG.LJFF(r4, r0)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment.wV(X.14uG):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (C1748690vUu.LIZIZ(C3205016a.LIZ) && (activity = getActivity()) != null) {
            this.q = (C1233080i5H) new ViewModelProvider(activity).get(C1233080i5H.class);
        }
    }

    public static final TextView uV(StrangerListTabModeFragment strangerListTabModeFragment, String str) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(strangerListTabModeFragment.getContext());
        Intrinsics.checkNotNull(layoutInflaterFrom, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d1c85, (ViewGroup) null);
        TabLayout tabLayout = strangerListTabModeFragment.k;
        if (tabLayout != null) {
            TabLayout.Tab tabNewTab = tabLayout.newTab();
            tabNewTab.setCustomView(viewInflate);
            tabLayout.addTab(tabNewTab);
            viewInflate.getLayoutParams().height = (int) UIUtils.dip2Px(strangerListTabModeFragment.getContext(), 36.0f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_g_res_0x7f0a9eb0);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        textView.setText(str);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        return textView;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.14uG, X.14uK] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IMLog.i(this.c, "onCreateView()");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d166b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final ImThreadPoolExecutor imThreadPoolExecutor = this.s;
        ?? r1 = new AbstractC20455714uG(imThreadPoolExecutor) { // from class: X.14uK
            public final ExecutorService i;
            public final String j;
            public final Lazy k;

            @Override // X.AbstractC20455714uG
            public final ExecutorService el1() {
                return this.i;
            }

            public final AbstractCollection<C1754790vek> ll1() {
                return (AbstractCollection) this.k.getValue();
            }

            @Override // X.AbstractC20455714uG, X.InterfaceC20406414mJ
            public final void Y3() {
                super.Y3();
                C568800MCl.LIZ();
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDeleteAll: ");
                sb.append(((ArrayList) this.f).size());
                IMLog.i(str, StringBuilderCache.release(sb));
                ll1().clear();
            }

            public final void kl1() {
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addCacheBottom() bottomSet.size: ");
                sb.append(ll1().size());
                sb.append(" data.size: ");
                sb.append(((ArrayList) this.f).size());
                IMLog.i(str, StringBuilderCache.release(sb));
                ((ArrayList) this.f).addAll(ll1());
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ll1());
                if (!mutableList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = mutableList.iterator();
                    while (it.hasNext()) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((AbstractC1859050yMu) it.next()).LJIIZILJ());
                        if (conversationLJII != null) {
                            arrayList.add(conversationLJII);
                        }
                    }
                    Task.call(new ACallableS129S0200000_36(arrayList, CollectionsKt___CollectionsKt.toMutableList((Collection) ll1()), 14), this.i).continueWith(new AContinuationS686S0100000_41(this, 1), Task.UI_THREAD_EXECUTOR);
                }
                ll1().clear();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(StrangerQueryType.STRANGER, imThreadPoolExecutor);
                Intrinsics.checkNotNullParameter(imThreadPoolExecutor, "singleExecutor");
                this.i = imThreadPoolExecutor;
                this.j = "PureStrangerListModel";
                this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(417));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC20455714uG
            public final void bl1(List<C1754790vek> resultList) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                ListIterator listIterator = ((ArrayList) resultList).listIterator();
                while (listIterator.hasNext()) {
                    IMBaseSession iMBaseSession = (IMBaseSession) listIterator.next();
                    if (C1859720yNz.LIZ(iMBaseSession.LJJLIIIIJ())) {
                        String str = this.j;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cacheBottom() session: ");
                        sb.append(iMBaseSession.LJIIIZ());
                        IMLog.i(str, StringBuilderCache.release(sb));
                        ll1().add(iMBaseSession);
                        listIterator.remove();
                    }
                }
            }

            @Override // X.InterfaceC20406414mJ
            public final void onUpdateConversation(Conversation conversation, int i) {
                if (C1727090uw4.LIZ(conversation)) {
                    return;
                }
                C568800MCl.LIZ();
                Task.call(new ACallableS134S0200000_41(this, conversation, 3), this.i).continueWith(new AContinuationS56S0201000_41(this, conversation, i, 2), Task.UI_THREAD_EXECUTOR);
            }

            @Override // X.AbstractC20455714uG
            public final void fl1(List<C1754790vek> sessionList, boolean z) {
                Intrinsics.checkNotNullParameter(sessionList, "sessionList");
                C568800MCl.LIZ();
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadMore invoke: ");
                sb.append(((ArrayList) this.f).size());
                sb.append(", ");
                sb.append(sessionList.size());
                IMLog.i(str, StringBuilderCache.release(sb));
                this.g = Boolean.valueOf(z);
                if (!z) {
                    kl1();
                } else {
                    ((ArrayList) this.f).size();
                }
                ((ArrayList) this.f).addAll(sessionList);
                jl1(this.f);
                dl1().postValue(this.f);
            }

            @Override // X.AbstractC20455714uG
            public final void gl1(List<Conversation> list, List<C1754790vek> sessionList, boolean z) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(sessionList, "sessionList");
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRefresh: ");
                sb.append(((ArrayList) this.f).size());
                sb.append(", ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", ");
                sb.append(sessionList.size());
                sb.append(", ");
                sb.append(z);
                IMLog.i(str, StringBuilderCache.release(sb));
                C568800MCl.LIZ();
                if (sessionList.isEmpty() && ll1().isEmpty()) {
                    IMLog.i(this.j, "onRefresh sessionList and bottomSet is empty");
                } else {
                    ((ArrayList) this.f).clear();
                    ((ArrayList) this.f).addAll(sessionList);
                    IMLog.i(this.j, "ABTest preload is open :dispatchUpdatesTo()");
                }
                if (!z) {
                    kl1();
                } else {
                    ((ArrayList) this.f).size();
                }
                jl1(this.f);
                dl1().postValue(this.f);
            }
        };
        this.n = r1;
        this.o = r1;
        View view = this.v;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = imTextTitleBar;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        imTextTitleBar.setLeftUnReadCount(C1738730vEq.LIZ());
        if (ImAbStrangerGrabageOpt.LIZ()) {
            ImTextTitleBar imTextTitleBar2 = this.f;
            if (imTextTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar2 = null;
            }
            imTextTitleBar2.setRightIcon(R.drawable.im_title_bar_right_detail_icon_more);
            ImTextTitleBar imTextTitleBar3 = this.f;
            if (imTextTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar3 = null;
            }
            imTextTitleBar3.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0yVY
                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    FragmentActivity activity = this.LIZ.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [X.0yVZ] */
                /* JADX WARN: Type inference failed for: r1v0, types: [X.0yVX, com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow] */
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                    C1864400yVX c1864400yVX;
                    final StrangerListTabModeFragment strangerListTabModeFragment = this.LIZ;
                    final FragmentActivity activity = strangerListTabModeFragment.getActivity();
                    if (activity != null) {
                        C1864400yVX c1864400yVX2 = strangerListTabModeFragment.z;
                        if (c1864400yVX2 != null) {
                            c1864400yVX2.LIZJ();
                        }
                        ?? r12 = new C1864350yVS(activity, new C08QN() { // from class: X.0yVZ
                            @Override // X.C08QN
                            public final void LIZ(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                if (v.getId() == R.id.ld0) {
                                    strangerListTabModeFragment.vV();
                                    C1727090uw4.LIZIZ("click");
                                } else if (v.getId() == R.id.ldz) {
                                    new IMMobEvent() { // from class: X.0yTX
                                    }.report();
                                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                    InterfaceC205068155z interfaceC205068155z = strangerListTabModeFragment.h;
                                    StrangerGarbageFragmentV2 strangerGarbageFragmentV2 = new StrangerGarbageFragmentV2();
                                    if (interfaceC205068155z != null) {
                                        strangerGarbageFragmentV2.f10769m = interfaceC205068155z;
                                    }
                                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                                    fragmentTransactionBeginTransaction.add(R.id.container, strangerGarbageFragmentV2);
                                    fragmentTransactionBeginTransaction.show(strangerGarbageFragmentV2);
                                    fragmentTransactionBeginTransaction.addToBackStack(C1864520yVj.class.getName());
                                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                                }
                                C1864400yVX c1864400yVX3 = strangerListTabModeFragment.z;
                                if (c1864400yVX3 != null) {
                                    c1864400yVX3.LIZJ();
                                }
                            }
                        }) { // from class: X.0yVX
                            @Override // com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
                            public final C1864460yVd LIZLLL() {
                                C1864460yVd c1864460yVdLIZLLL = super.LIZLLL();
                                c1864460yVdLIZLLL.LIZLLL = ZoomUtils.LJI(this.LIZ, 148);
                                return c1864460yVdLIZLLL;
                            }

                            @Override // X.C1864350yVS, com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow
                            public final void LJFF() throws Throwable {
                                super.LJFF();
                                ImageView imageView = this.LJI;
                                if (imageView != null) {
                                    imageView.setImageResource(R.drawable.im_ic_triangle_auto);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(activity, "context");
                                Intrinsics.checkNotNullParameter(clickListener, "clickListener");
                                C1864320yVP c1864320yVP = new C1864320yVP();
                                c1864320yVP.LIZIZ = R.drawable.__res_0x7f082cd5;
                                String string = activity.getString(R.string.__res_0x7f114424);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                c1864320yVP.LIZ(string);
                                c1864320yVP.LJ = R.color.TextPrimary;
                                c1864320yVP.LIZ = R.id.ld0;
                                c1864320yVP.LJII = Integer.valueOf(ZoomUtils.LJI(activity, 132));
                                c1864320yVP.LJIIIIZZ = R.color.TextPrimary;
                                C1864320yVP c1864320yVP2 = new C1864320yVP();
                                c1864320yVP2.LIZIZ = R.drawable.__res_0x7f082f61;
                                String string2 = activity.getString(R.string.__res_0x7f114b51);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                c1864320yVP2.LIZ(string2);
                                c1864320yVP2.LJII = Integer.valueOf(ZoomUtils.LJI(activity, 132));
                                c1864320yVP2.LJ = R.color.TextPrimary;
                                c1864320yVP2.LJIIIIZZ = R.color.TextPrimary;
                                c1864320yVP2.LIZ = R.id.ldz;
                                super(activity, CollectionsKt__CollectionsKt.listOf((Object[]) new C1864340yVR[]{new C1864340yVR(c1864320yVP), new C1864340yVR(c1864320yVP2)}), 0);
                                this.LJIIJ = clickListener;
                            }
                        };
                        strangerListTabModeFragment.z = r12;
                        r12.LJI(1);
                        ImTextTitleBar imTextTitleBar4 = strangerListTabModeFragment.f;
                        if (imTextTitleBar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                            imTextTitleBar4 = null;
                        }
                        View rightIconView = imTextTitleBar4.getRightIconView();
                        if (rightIconView != null && (c1864400yVX = strangerListTabModeFragment.z) != null) {
                            c1864400yVX.LJII(rightIconView);
                        }
                        new IMMobEvent() { // from class: X.0yTW
                        }.report();
                    }
                }
            });
        } else {
            ImTextTitleBar imTextTitleBar4 = this.f;
            if (imTextTitleBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar4 = null;
            }
            ImTextTitleBar imTextTitleBar5 = this.f;
            if (imTextTitleBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar5 = null;
            }
            imTextTitleBar4.setRightTextSize(UIUtils.dip2Px(imTextTitleBar5.getContext(), 15.0f));
            ImTextTitleBar imTextTitleBar6 = this.f;
            if (imTextTitleBar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar6 = null;
            }
            imTextTitleBar6.setRightText((String) this.w.getValue());
            ImTextTitleBar imTextTitleBar7 = this.f;
            if (imTextTitleBar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar7 = null;
            }
            imTextTitleBar7.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0yZ9
                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                    this.LIZ.vV();
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    FragmentActivity activity = this.LIZ.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                }
            });
        }
        View view2 = this.v;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.loading);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.v;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.v;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.k = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.y_e);
        AbstractC20455714uG abstractC20455714uG = this.o;
        if (abstractC20455714uG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
            abstractC20455714uG = null;
        }
        abstractC20455714uG.e.observe(getViewLifecycleOwner(), this.x);
        if (!ImAbStrangerGrabageOpt.LIZ()) {
            Observable observableCreate = Observable.create(new AOSubscribeS779S0100000_41(this, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = C03WD.LIZ(observableCreate).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 53), 36), new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 54), 36));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IMExtKt.autoDispose(disposableSubscribe, getViewLifecycleOwner());
        }
        View view5 = this.v;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(view5.getContext());
        builder.title(R.string.__res_0x7f114b59);
        View view6 = this.v;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(view6.getContext(), null);
        builder.LIZLLL(R.drawable.__res_0x7f085cb7);
        builder.LJ(UnitExtKt.getDp2px(80.0f), UnitExtKt.getDp2px(80.0f));
        dmtDefaultView.setStatus(builder.build());
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView dmtStatusView2 = this.e;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView2.getContext());
        builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2816));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView3 = this.e;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        dmtStatusView3.showLoading();
        View view7 = this.v;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.y_b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        new C1731460v37("stranger_list", recyclerView, null).LIZIZ();
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        Context context = recyclerView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StrangerSafeLinearLayoutManager strangerSafeLinearLayoutManager = new StrangerSafeLinearLayoutManager(context);
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(strangerSafeLinearLayoutManager);
        RecyclerView recyclerView4 = this.d;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        this.g = new C1857590yKY(recyclerView4, this, strangerSafeLinearLayoutManager);
        RecyclerView recyclerView5 = this.d;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView5 = null;
        }
        C1857590yKY c1857590yKY = this.g;
        if (c1857590yKY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY = null;
        }
        recyclerView5.setAdapter(c1857590yKY);
        if (getActivity() != null) {
            RecyclerView recyclerView6 = this.d;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView6 = null;
            }
            recyclerView6.addOnScrollListener(new C1363380lTR(getActivity()));
        }
        new C1408230mdm();
        C1857590yKY c1857590yKY2 = this.g;
        if (c1857590yKY2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY2 = null;
        }
        c1857590yKY2.getClass();
        C1857590yKY c1857590yKY3 = this.g;
        if (c1857590yKY3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY3 = null;
        }
        c1857590yKY3.o = this;
        C1857590yKY c1857590yKY4 = this.g;
        if (c1857590yKY4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY4 = null;
        }
        c1857590yKY4.setShowFooter(C1754270vdu.LIZ().LIZ().needSessionListShowMore());
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("page_entrance", "");
        }
        View view8 = this.v;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view8 = null;
        }
        TimonTransmit.android_view_View_postDelayed(view8, new RunnableC205064155v(this), 500L);
        B2CLibraConfigUtils.LIZ();
        C1738730vEq.LIZIZ(this);
        refreshData();
        View view9 = this.v;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view9;
    }
}
