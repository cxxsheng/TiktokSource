package com.hihonor.mcs.system.diagnosis.manager;

import android.content.Context;
import android.os.Looper;
import com.hihonor.mcs.system.diagnosis.core.DiagHandlerExecutor;
import com.hihonor.mcs.system.diagnosis.core.DiagKitInterface;
import com.hihonor.mcs.system.diagnosis.core.resource.PowerUsageStats;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

/* loaded from: classes36.dex */
public class ResourceDiagnosis {
    public static ResourceDiagnosis resourceDiagnosis;
    public DiagHandlerExecutor diagHandlerExecutor;
    public DiagKitInterface diagKitInterface = null;

    public static ResourceDiagnosis getInstance(Context context) {
        ResourceDiagnosis resourceDiagnosis2;
        synchronized (ResourceDiagnosis.class) {
            if (resourceDiagnosis == null) {
                resourceDiagnosis = new ResourceDiagnosis();
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null || looperMyLooper == context.getMainLooper()) {
                throw new RuntimeException("Cannot invoke on the main thread or cannot get looper");
            }
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            resourceDiagnosis.diagKitInterface = DiagKitInterface.getInstance(context, transmitHandler);
            resourceDiagnosis2 = resourceDiagnosis;
        }
        return resourceDiagnosis2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.time.ZonedDateTime] */
    public static long getMilliTimestamp(LocalDateTime localDateTime) {
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public Optional<PowerUsageStats> queryPowerUsage(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        DiagKitInterface diagKitInterface = this.diagKitInterface;
        return diagKitInterface == null ? Optional.empty() : Optional.ofNullable(diagKitInterface.getPowerUsage(getMilliTimestamp(localDateTime), getMilliTimestamp(localDateTime2)));
    }
}
