package com.ss.android.ugc.aweme.im.test.test_util;

import X.InterfaceC2211081BYx;
import X.InterfaceC2211091BYy;
import X.InterfaceC2211101BYz;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class IMGrowthDebugDefaultImpl implements IIMGrowthDebug {
    public void appendLog(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
    }

    public InterfaceC2211081BYx getContinueChatFixDebugger() {
        return null;
    }

    public InterfaceC2211091BYy getIMIncentiveShareDebugger() {
        return null;
    }

    public InterfaceC2211101BYz getIMShareDebugger() {
        return null;
    }

    public void openDebugPanel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void setActiveCid(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
    }
}
