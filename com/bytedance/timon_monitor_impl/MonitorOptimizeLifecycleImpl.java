package com.bytedance.timon_monitor_impl;

import X.C1243510iM6;
import X.C1244540iNl;
import android.app.Application;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MonitorOptimizeLifecycleImpl implements ITMLifecycleService {
    public static volatile MonitorOptimizeLifecycleImpl LIZ;

    public static MonitorOptimizeLifecycleImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MonitorOptimizeLifecycleImpl.class) {
                if (LIZ == null) {
                    LIZ = new MonitorOptimizeLifecycleImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "monitor_optimize";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.MAIN;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return C1244540iNl.LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        HeliosOptimize.addFilter(110000, new HeliosOptimize.Filter() { // from class: X.0iOW
            @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
            public final boolean shouldSkip(int i2, Object obj) {
                if (obj == null) {
                    return false;
                }
                Method method = (Method) obj;
                StringBuilder sb = StringBuilderCache.get();
                Class<?> declaringClass = method.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append(".");
                sb.append(method.getName());
                String strRelease = StringBuilderCache.release(sb);
                C1246840iRT.LJ.getClass();
                return !C1246840iRT.LIZ.containsKey(strRelease);
            }

            @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
            public final boolean shouldSkip(int i2, Object obj, Object[] objArr) {
                return HeliosOptimize.Filter.DefaultImpls.shouldSkip(this, i2, obj, objArr);
            }
        });
    }
}
