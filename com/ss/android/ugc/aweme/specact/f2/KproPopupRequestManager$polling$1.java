package com.ss.android.ugc.aweme.specact.f2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes19.dex */
public final class KproPopupRequestManager$polling$1 extends Lambda implements Function1<Long, Unit> {
    public final /* synthetic */ KproPopupRequestManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KproPopupRequestManager$polling$1(KproPopupRequestManager kproPopupRequestManager) {
        super(1);
        this.this$0 = kproPopupRequestManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        l.longValue();
        this.this$0.doAwemeSettingRequest(false, null, false, false, true, "", "", "", "", "", "", null, false, false);
        return Unit.INSTANCE;
    }
}
