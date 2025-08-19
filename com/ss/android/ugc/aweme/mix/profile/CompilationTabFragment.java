package com.ss.android.ugc.aweme.mix.profile;

import X.AbstractC19287710Rc;
import X.C10P5;
import X.C1214150hak;
import X.C1699950uEI;
import X.C1B8C;
import X.C2203921B7j;
import X.C23573095k;
import X.C554990Liw;
import X.C555070Lj4;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.experiment.CompilationTabLoadSettingKt;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationTabFragment extends AbstractC19287710Rc implements C1B8C {
    public SmartRefreshLayout l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f11297m;
    public DmtStatusView n;
    public C10P5 o;
    public final CompilationTabAdapter p = new CompilationTabAdapter(this);
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 622));

    @Override // X.C1B8C
    public final int E10() {
        return -1;
    }

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.C1B8C
    public final void Uk1() {
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        return false;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/profile/CompilationTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CompilationTabFragment";
    }

    @Override // X.C1B8C
    public final boolean z01() {
        return false;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.f11297m;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // X.C1B8C
    public final int HP0() {
        return ((Number) CompilationTabLoadSettingKt.LIZJ.getValue()).intValue();
    }

    public final C554990Liw IV() {
        return (C554990Liw) this.q.getValue();
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        return BaseDataFlowViewModel.this.q;
    }

    @Override // X.C1B8C
    public final void Wq0() {
        IV().b.rl1(null);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        if (this.p.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        Boolean value = BaseDataFlowViewModel.this.e.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (isAdded()) {
            if (!NetworkUtils.isNetworkAvailable(getActivity())) {
                DuxToast.showText(requireContext(), R.string.network_unavailable);
            }
            IV().b.qU(null);
        }
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        BaseDataFlowViewModel<T, K>.a aVar = IV().b.f10126t;
        if (BaseDataFlowViewModel.this.q && ((ArrayList) IV().b.nl1()).isEmpty() && !Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void HV() {
        float fFloatValue;
        int iMax;
        C554990Liw c554990LiwIV = IV();
        if (!PadCommonServiceImpl.LIZJ().isPad()) {
            iMax = ((Number) CompilationTabLoadSettingKt.LIZIZ.getValue()).intValue() + 3;
        } else {
            float screenWidth = ScreenUtils.getScreenWidth(requireContext());
            Float fValueOf = Float.valueOf(C23573095k.LIZIZ(128));
            if (fValueOf.floatValue() > 0.0f) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 384.0f;
            }
            iMax = Math.max(((int) Math.ceil(screenWidth / fFloatValue)) + ((Number) CompilationTabLoadSettingKt.LIZIZ.getValue()).intValue(), 5);
        }
        c554990LiwIV.g = iMax;
        c554990LiwIV.b.v = iMax;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        HV();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            IV().e.clear();
        }
        if (!Intrinsics.areEqual(IV().f.getValue(), Boolean.valueOf(z))) {
            IV().f.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[PHI: r3
      0x0061: PHI (r3v3 java.lang.Long) = (r3v0 java.lang.Long), (r3v4 java.lang.Long) binds: [B:45:0x00f8, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc A[PHI: r3
      0x00fc: PHI (r3v1 java.lang.Long) = (r3v0 java.lang.Long), (r3v3 java.lang.Long), (r3v3 java.lang.Long), (r3v3 java.lang.Long) binds: [B:45:0x00f8, B:27:0x0065, B:29:0x0069, B:31:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.profile.CompilationTabFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.o = data;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        HV();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a24, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) C1214150hak.LJ(R.id.zto, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        smartRefreshLayout.setEnableRefresh(false);
        smartRefreshLayout.LIZIZ(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        smartRefreshLayout.LJJIII(new C1699950uEI(contextRequireContext, new ALambdaS844S0100000_13(this, 621)), -2);
        this.l = smartRefreshLayout;
        RecyclerView recyclerView = (RecyclerView) C1214150hak.LJ(R.id.ztn, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        recyclerView.setAdapter(this.p);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        C2203921B7j.LIZ(recyclerView, this);
        this.f11297m = recyclerView;
        DmtStatusView dmtStatusView = (DmtStatusView) C1214150hak.LJ(R.id.ztq, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(requireContext());
        builder.useDefaultLoadingView();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DuxTextView duxTextView = new DuxTextView(contextRequireContext2, null, 0);
        Resources resources = duxTextView.getResources();
        String string2 = null;
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f115d8c);
        } else {
            string = null;
        }
        duxTextView.setText(string);
        DuxTextView.TextSpec textSpec = DuxTextView.TextSpec.H4;
        duxTextView.setTextSpec(textSpec);
        duxTextView.setTextColor(C555070Lj4.LIZ(R.color.TextPrimary));
        duxTextView.setGravity(17);
        builder.setEmptyView(duxTextView);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        DuxTextView duxTextView2 = new DuxTextView(contextRequireContext3, null, 0);
        Resources resources2 = duxTextView2.getResources();
        if (resources2 != null) {
            string2 = resources2.getString(R.string.__res_0x7f115413);
        }
        duxTextView2.setText(string2);
        duxTextView2.setTextSpec(textSpec);
        duxTextView2.setTextColor(C555070Lj4.LIZ(R.color.TextPrimary));
        duxTextView2.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS50S0100000_13(this, 218));
        builder.setErrorView(duxTextView2);
        dmtStatusView.setBuilder(builder);
        this.n = dmtStatusView;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
