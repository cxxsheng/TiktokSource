package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AnonymousClass0701;
import X.C05F3;
import X.C07JV;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class MultiCameraLinkedRoomTopWidget extends LiveRecyclableWidget {
    public View a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e7a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = findViewById(R.id.mask_view);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 870)));
        }
        boolean z = true;
        LiveAccessibilityHelper.LIZIZ(this.a, "关闭", true);
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI != null) {
            View view2 = this.a;
            if (view2 != null) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa = c07jvLJIJI.Ha();
                if (interfaceC1162204ZtHa == null || !interfaceC1162204ZtHa.getValue().booleanValue()) {
                    z = false;
                }
                view2.setClickable(z);
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa2 = c07jvLJIJI.Ha();
            if (interfaceC1162204ZtHa2 != null && (observableOnValueChanged = interfaceC1162204ZtHa2.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDisposeWithTransformer())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 871), 563));
            }
        }
    }
}
