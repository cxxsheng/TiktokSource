package com.ss.android.ugc.aweme.im.business.chat.foundation.watermark;

import X.C1708080uRP;
import X.C1708370uRs;
import X.C1708380uRt;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class WaterMarkUI extends RipsUI<WaterMarkLogic, C1708080uRP> {
    public static final C1708370uRs Companion = new Object() { // from class: X.0uRs
    };
    public static Function2<? super Context, ? super View, Unit> interceptor;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d0671;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static final Function2<Context, View, Unit> getInterceptor() {
        Companion.getClass();
        return interceptor;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    public static final void setInterceptor(Function2<? super Context, ? super View, Unit> function2) {
        Companion.getClass();
        interceptor = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaterMarkUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        IMLog2.LJIIJ(C1708380uRt.LIZ, "load water mark", null);
        ViewExtensionsKt.LJIIIIZZ(myView);
        PlatformAbility.LIZIZ.getWaterMark().LIZ(myView, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
    }
}
