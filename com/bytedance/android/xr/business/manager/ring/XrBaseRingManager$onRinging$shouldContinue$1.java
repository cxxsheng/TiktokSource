package com.bytedance.android.xr.business.manager.ring;

import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class XrBaseRingManager$onRinging$shouldContinue$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ XrBaseRingManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrBaseRingManager$onRinging$shouldContinue$1(XrBaseRingManager xrBaseRingManager) {
        super(0);
        this.this$0 = xrBaseRingManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        XrEvnModel xrEvnModel;
        AtomicBoolean atomicBooleanIsNotificationShow;
        this.this$0.LIZLLL = true;
        XrRoomInfo xrRoomInfo = this.this$0.LJFF;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && (atomicBooleanIsNotificationShow = xrEvnModel.isNotificationShow()) != null) {
            atomicBooleanIsNotificationShow.set(true);
        }
        XrtcPreloadHelper.LIZIZ();
        return Unit.INSTANCE;
    }
}
