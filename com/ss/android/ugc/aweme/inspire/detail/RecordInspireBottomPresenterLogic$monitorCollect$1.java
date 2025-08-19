package com.ss.android.ugc.aweme.inspire.detail;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class RecordInspireBottomPresenterLogic$monitorCollect$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ boolean $collect;
    public final /* synthetic */ Integer $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ boolean $isSuccess;
    public final /* synthetic */ String $logId;
    public final /* synthetic */ String $mvId;
    public final /* synthetic */ int $mvType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordInspireBottomPresenterLogic$monitorCollect$1(boolean z, Integer num, String str, String str2, String str3, int i, boolean z2) {
        super(1);
        this.$isSuccess = z;
        this.$errorCode = num;
        this.$errorMsg = str;
        this.$logId = str2;
        this.$mvId = str3;
        this.$mvType = i;
        this.$collect = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = "0";
        if (this.$isSuccess) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("status", str);
        if (!this.$isSuccess) {
            creativeMobEvent.appendParam("error_code", this.$errorCode);
            creativeMobEvent.appendParam("error_msg", this.$errorMsg);
            creativeMobEvent.appendParam("log_id", this.$logId);
        }
        creativeMobEvent.appendParam("mv_id", this.$mvId);
        creativeMobEvent.appendParam("type", this.$mvType);
        if (this.$collect) {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("operation_type", str2);
        return Unit.INSTANCE;
    }
}
