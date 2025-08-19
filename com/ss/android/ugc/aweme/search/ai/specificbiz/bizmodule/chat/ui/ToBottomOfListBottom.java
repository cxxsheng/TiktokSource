package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui;

import X.C0KIM;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202260hHZ;
import X.C1202270hHa;
import X.C515110K1y;
import Y.ACListenerS53S0100000_16;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ToBottomOfListBottom {
    public final FragmentActivity LIZ;
    public final ViewGroup LIZIZ;

    public final C1202270hHa LIZ() {
        return C1202260hHZ.LIZ(this.LIZ);
    }

    public ToBottomOfListBottom(ViewGroup root, FragmentActivity activity) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<C1201590hGU> mutableLiveData3;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.w3l);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._0ru_res_0x7f0aae32);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS53S0100000_16(this, 98));
        }
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(activity);
        if (c1201570hGSLIZ != null && (mutableLiveData3 = c1201570hGSLIZ.a) != null) {
            mutableLiveData3.observe(activity, new C515110K1y(new ALambdaS900S0100000_16(this, 354)));
        }
        C1202270hHa c1202270hHaLIZ = LIZ();
        if (c1202270hHaLIZ != null && (mutableLiveData2 = c1202270hHaLIZ.b) != null) {
            mutableLiveData2.observe(activity, new C515110K1y(new ALambdaS900S0100000_16(this, 355)));
        }
        C1202270hHa c1202270hHaLIZ2 = LIZ();
        if (c1202270hHaLIZ2 != null && (mutableLiveData = c1202270hHaLIZ2.a) != null) {
            mutableLiveData.observe(activity, new C515110K1y(new ALambdaS900S0100000_16(this, 356)));
        }
    }
}
