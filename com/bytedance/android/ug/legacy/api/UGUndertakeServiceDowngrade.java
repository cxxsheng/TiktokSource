package com.bytedance.android.ug.legacy.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UGUndertakeServiceDowngrade implements IUGUndertakeService {
    @Override // com.bytedance.android.ug.legacy.api.IUGUndertakeService
    public final void LIZ(String diversionChannel, String diversionType, String crossToken, String taskType, String gdLabel, String diversionChannelType) {
        Intrinsics.checkNotNullParameter(diversionChannel, "diversionChannel");
        Intrinsics.checkNotNullParameter(diversionType, "diversionType");
        Intrinsics.checkNotNullParameter(crossToken, "crossToken");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(diversionChannelType, "diversionChannelType");
    }

    @Override // com.bytedance.android.ug.legacy.api.IUGUndertakeService
    public final String LIZIZ() {
        return "";
    }
}
