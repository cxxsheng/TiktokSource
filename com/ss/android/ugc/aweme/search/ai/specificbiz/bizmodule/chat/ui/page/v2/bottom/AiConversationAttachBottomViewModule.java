package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom;

import X.C08KW;
import X.C0ZHL;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202270hHa;
import X.C1203130hIy;
import X.C1203740hJx;
import X.C856703Gg;
import Y.ACListenerS53S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom.AiConversationAttachBottomViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiConversationAttachBottomViewModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 556));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 555));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 553));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 554));
    public ViewGroup h;
    public View i;
    public View j;

    public final C1202270hHa I0() {
        return (C1202270hHa) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        FragmentActivity fragmentActivity;
        ViewGroup viewGroup;
        FragmentActivity fragmentActivity2;
        DispatchTouchEventFrameLayout dispatchTouchEventFrameLayout;
        FragmentActivity fragmentActivity3;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        NextLiveData<AiPageStateV2> nextLiveData;
        NextLiveData<Pair<Boolean, String>> nextLiveData2;
        MutableLiveData<C1201590hGU> mutableLiveData3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (viewGroup = (ViewGroup) fragmentActivity.findViewById(R.id._4)) != null) {
            this.j = viewGroup;
            C0ZHL c0zhlB02 = B0();
            Intrinsics.checkNotNull(c0zhlB02);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c0zhlB02.LIZ), R.layout.__res_0x7f0d01f6, viewGroup, true);
            this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            ViewGroup viewGroup2 = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w3l);
            }
            this.h = viewGroup2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0ru_res_0x7f0aae32)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS53S0100000_16(this, 99));
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (fragmentActivity3 = c0zhlB03.LIZJ) != null) {
                C1201570hGS c1201570hGS = (C1201570hGS) this.e.getValue();
                if (c1201570hGS != null && (mutableLiveData3 = c1201570hGS.a) != null) {
                    mutableLiveData3.observe(fragmentActivity3, new C856703Gg(new ALambdaS900S0100000_16(this, 357)));
                }
                C1203130hIy c1203130hIy = (C1203130hIy) this.f.getValue();
                if (c1203130hIy != null && (nextLiveData2 = c1203130hIy.c) != null) {
                    nextLiveData2.observe(fragmentActivity3, new C856703Gg(new ALambdaS910S0100000_26(this, 297)));
                }
                C1203740hJx c1203740hJx = (C1203740hJx) this.g.getValue();
                if (c1203740hJx != null && (nextLiveData = c1203740hJx.i) != null) {
                    nextLiveData.observe(fragmentActivity3, new C856703Gg(new ALambdaS910S0100000_26(this, 298)));
                }
                C1202270hHa c1202270hHaI0 = I0();
                if (c1202270hHaI0 != null && (mutableLiveData2 = c1202270hHaI0.b) != null) {
                    mutableLiveData2.observe(fragmentActivity3, new C856703Gg(new ALambdaS900S0100000_16(this, 358)));
                }
                C1202270hHa c1202270hHaI02 = I0();
                if (c1202270hHaI02 != null && (mutableLiveData = c1202270hHaI02.a) != null) {
                    mutableLiveData.observe(fragmentActivity3, new C856703Gg(new ALambdaS900S0100000_16(this, 359)));
                }
            }
            C0ZHL c0zhlB04 = B0();
            if (c0zhlB04 != null && (fragmentActivity2 = c0zhlB04.LIZJ) != null && (dispatchTouchEventFrameLayout = (DispatchTouchEventFrameLayout) fragmentActivity2.findViewById(R.id.ib5)) != null) {
                dispatchTouchEventFrameLayout.setOnDispatchTouchEventListener(new C08KW() { // from class: X.0hMk
                    @Override // X.C08KW
                    public void onDispatchTouchEvent(MotionEvent ev) {
                        MutableLiveData<Boolean> mutableLiveData4;
                        MutableLiveData<Boolean> mutableLiveData5;
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        AiConversationAttachBottomViewModule aiConversationAttachBottomViewModule = this.LIZ;
                        C1202270hHa c1202270hHaI03 = aiConversationAttachBottomViewModule.I0();
                        if (c1202270hHaI03 != null && (mutableLiveData5 = c1202270hHaI03.c) != null) {
                            mutableLiveData5.setValue(Boolean.FALSE);
                        }
                        C1202270hHa c1202270hHaI04 = aiConversationAttachBottomViewModule.I0();
                        if (c1202270hHaI04 != null && (mutableLiveData4 = c1202270hHaI04.f) != null) {
                            mutableLiveData4.setValue(Boolean.FALSE);
                        }
                    }
                });
            }
        }
    }
}
