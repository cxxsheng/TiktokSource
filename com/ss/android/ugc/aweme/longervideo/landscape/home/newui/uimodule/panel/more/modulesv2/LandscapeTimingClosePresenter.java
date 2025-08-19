package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C05UZ;
import X.C1253904og;
import X.C2330508xw;
import X.C568660MBx;
import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class LandscapeTimingClosePresenter extends QPresenter {
    public final Fragment a;
    public final IAntiAddictionService b;
    public Job c;
    public C05UZ d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.c = null;
    }

    public final void resetData() {
        String strLIZ;
        long jLJJIZ = this.b.LJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetData, left = ");
        sb.append(jLJJIZ);
        Log.d("TimingClose", StringBuilderCache.release(sb));
        if (jLJJIZ > 0) {
            Query queryFind = getQuery().find(R.id._14o_res_0x7f0ab693);
            int i = (int) jLJJIZ;
            if (i / 3600 > 0) {
                strLIZ = C568660MBx.LIZJ(i);
            } else {
                strLIZ = C568660MBx.LIZ(i);
            }
            queryFind.text(strLIZ);
            return;
        }
        getQuery().find(R.id._14o_res_0x7f0ab693).text("不开启");
    }

    public LandscapeTimingClosePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = ComplianceServiceProvider.antiAddictionService();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        MutableLiveData<Boolean> mutableLiveData;
        this.d = (C05UZ) ViewModelProviders.of(this.a).get(C05UZ.class);
        View view = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 759));
        MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
        if (morePanelCommonItemView != null) {
            morePanelCommonItemView.D1(AFLambdaS356S0000000_4.get$arr$(411));
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (!iLargeFontModeServiceLIZ.isLargeFontMode() && !iLargeFontModeServiceLIZ.isElderModeEnable()) {
            z = false;
        } else {
            z = true;
        }
        TextView textView = (TextView) getQuery().find(R.id._14o_res_0x7f0ab693).viewNullable();
        if (textView != null && z) {
            textView.setTextSize(1, 15.0f);
        }
        View viewViewNullable = getQuery().find(R.id.mu1).viewNullable();
        if (viewViewNullable != null && z) {
            float f = 14;
            ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewViewNullable);
        }
        resetData();
        C05UZ c05uz = this.d;
        if (c05uz != null && (mutableLiveData = c05uz.p) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C1253904og(new ALambdaS888S0100000_4(this, 465)));
        }
        ((C2330508xw) getQContext().vmOfActivity(C2330508xw.class)).M.observe(getQContext().lifecycleOwner(), new C1253904og(new ALambdaS888S0100000_4(this, 466)));
    }
}
