package com.ss.android.ugc.aweme.teen.api;

import android.content.Context;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenCreationRecordServiceEmptyImpl implements ITeenCreationRecordService {
    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final void checkAndJumpToRecord(Context context, String funcTabName, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(funcTabName, "funcTabName");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final IInterceptor getVideoRecordInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService
    public final boolean worksBeenPublished() {
        return false;
    }
}
