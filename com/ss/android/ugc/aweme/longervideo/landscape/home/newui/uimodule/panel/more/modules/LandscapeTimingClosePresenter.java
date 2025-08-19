package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C05UZ;
import X.C1311504xy;
import X.C1318380kIr;
import X.C1327170kX2;
import X.C2317308vo;
import X.C2330508xw;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class LandscapeTimingClosePresenter extends QPresenter {
    public final Fragment a;
    public final IAntiAddictionService b;
    public AbstractC2228708hW c;
    public Job d;
    public C05UZ e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
    }

    public final void T() {
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
        int iLJJIZ = (int) this.b.LJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCountDown, left = ");
        sb.append(iLJJIZ);
        Log.d("TimingClose", StringBuilderCache.release(sb));
        this.d = C2317308vo.LIZ(iLJJIZ, LifecycleOwnerKt.getLifecycleScope(this.a), new ALambdaS888S0100000_4(this, 462), null, 48);
    }

    public final void resetData() {
        C1318380kIr c1318380kIrLJIJI = this.b.LJIJI();
        AbstractC2228708hW abstractC2228708hW = null;
        if (c1318380kIrLJIJI.LIZJ) {
            AbstractC2228708hW abstractC2228708hW2 = this.c;
            if (abstractC2228708hW2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                abstractC2228708hW2 = null;
            }
            abstractC2228708hW2.LIZ(true);
            AbstractC2228708hW abstractC2228708hW3 = this.c;
            if (abstractC2228708hW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
            } else {
                abstractC2228708hW = abstractC2228708hW3;
            }
            abstractC2228708hW.setText(C1327170kX2.LIZ(c1318380kIrLJIJI));
            return;
        }
        AbstractC2228708hW abstractC2228708hW4 = this.c;
        if (abstractC2228708hW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            abstractC2228708hW4 = null;
        }
        abstractC2228708hW4.LIZ(false);
        AbstractC2228708hW abstractC2228708hW5 = this.c;
        if (abstractC2228708hW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            abstractC2228708hW = abstractC2228708hW5;
        }
        abstractC2228708hW.setText("定时关闭");
    }

    public LandscapeTimingClosePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = ComplianceServiceProvider.antiAddictionService();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> mutableLiveData;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
        this.c = (AbstractC2228708hW) view;
        this.e = (C05UZ) ViewModelProviders.of(this.a).get(C05UZ.class);
        View view2 = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 750));
        C05UZ c05uz = this.e;
        if (c05uz != null && (mutableLiveData = c05uz.p) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C1311504xy(new ALambdaS888S0100000_4(this, 459)));
        }
        C2330508xw c2330508xw = (C2330508xw) getQContext().vmOfActivity(C2330508xw.class);
        c2330508xw.M.observe(getQContext().lifecycleOwner(), new C1311504xy(new ALambdaS888S0100000_4(this, 460)));
        c2330508xw.i.observe(getQContext().lifecycleOwner(), new C1311504xy(new ALambdaS888S0100000_4(this, 461)), true);
    }
}
