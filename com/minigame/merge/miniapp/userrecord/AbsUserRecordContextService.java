package com.minigame.merge.miniapp.userrecord;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsUserRecordContextService extends ContextService<BdpAppContext> {
    public abstract boolean hasUpdateRecentlyUsedRecord();

    public abstract void launchFromDirectPlay();

    public abstract void onColdLaunchStart();

    public abstract void onFp();

    public abstract void uploadUsingInfo(long j, long j2, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsUserRecordContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
