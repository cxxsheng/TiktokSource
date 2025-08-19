package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ScheduledPublishSettingItem$onItemClicked$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public ScheduledPublishSettingItem$onItemClicked$1(Object obj) {
        super(1, obj, ScheduledPublishSettingItem.class, "updatePublishTime", "updatePublishTime(J)V", 0);
    }

    public final void invoke(long j) {
        ((ScheduledPublishSettingItem) this.receiver).LJJIJIL(j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }
}
