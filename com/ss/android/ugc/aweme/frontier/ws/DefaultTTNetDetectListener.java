package com.ss.android.ugc.aweme.frontier.ws;

import com.ss.android.ugc.aweme.frontier.ws.connect.TTNetDetectListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DefaultTTNetDetectListener implements TTNetDetectListener {
    @Override // com.ss.android.ugc.aweme.frontier.ws.connect.TTNetDetectListener
    public void onTTNetDetectResult(String jsonResult) {
        Intrinsics.checkNotNullParameter(jsonResult, "jsonResult");
    }
}
