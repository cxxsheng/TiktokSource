package com.tt.miniapp.report.timeline;

import android.os.SystemClock;
import androidx.core.view.ViewCompat;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TLPoint {
    public final long cpuTime;
    public Callable<JSONObject> extra;
    public final String name;
    public final long timestamp;
    public int tlType;

    public TLPoint(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.tlType = ViewCompat.MEASURED_SIZE_MASK;
        this.timestamp = System.currentTimeMillis();
        this.cpuTime = SystemClock.elapsedRealtime();
    }
}
