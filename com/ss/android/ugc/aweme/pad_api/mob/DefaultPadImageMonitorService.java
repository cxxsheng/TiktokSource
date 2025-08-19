package com.ss.android.ugc.aweme.pad_api.mob;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DefaultPadImageMonitorService implements IPadImageMonitorService {
    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService
    public void onCoverEvent(Object obj, Uri uri, Integer num, Integer num2, int i, boolean z, String str) {
    }
}
