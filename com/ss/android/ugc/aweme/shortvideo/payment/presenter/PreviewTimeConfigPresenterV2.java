package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C1389190m94;
import X.C1399990mQU;
import X.C2290008rP;
import Y.ACListenerS18S0200000_4;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PreviewTimeConfigPresenterV2 extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    public final C1399990mQU LLJJL() {
        return (C1399990mQU) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewTimeConfigPresenterV2(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 619));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 618));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        if (hasBind() || (duxTextView = (DuxTextView) getQuery().find(R.id._2zw_res_0x7f0abc1f).viewNullable()) == null || (duxTextView2 = (DuxTextView) getQuery().find(R.id._2zv_res_0x7f0abc1e).viewNullable()) == null) {
            return;
        }
        LLJJL().g.setValue(Long.valueOf(((C1389190m94) this.a.getValue()).x));
        LLJJL().h.setValue(Long.valueOf(((C1389190m94) this.a.getValue()).y));
        LLJJL().g.observe(getQContext().lifecycleOwner(), new C2290008rP(new ALambdaS900S0100000_16(duxTextView, 503)));
        LLJJL().h.observe(getQContext().lifecycleOwner(), new C2290008rP(new ALambdaS900S0100000_16(duxTextView2, BuildConfig.VERSION_CODE)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS18S0200000_4(duxTextView, this, 326));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS18S0200000_4(duxTextView2, this, 327));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJL(int r33) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenterV2.LLJL(int):void");
    }
}
