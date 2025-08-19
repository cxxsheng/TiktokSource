package com.ss.android.ugc.aweme.xiaoyi;

import X.InterfaceC463880I0x;
import com.bytedance.user.engagement.service.model.DonationTiming;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes3.dex */
public final class WidgetCallTrigger implements InterfaceC463880I0x {
    @Override // X.InterfaceC463880I0x
    public final DonationTiming LIZ() {
        return DonationTiming.WIDGET_CALL;
    }

    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new WidgetCallTrigger$inject$1(this, null), 3, null);
    }
}
