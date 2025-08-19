package com.bytedance.ies.ugc.aweme.cube.preload;

import X.C0M06;
import X.InterfaceC1523450pdc;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS74S1000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS93S0110000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes26.dex */
public final class LynxTemplatePreLoader {
    public static final ResourceLoaderService LIZ = ResourceLoader.INSTANCE.with("default_bid", "default_bid");

    public static Map LIZJ(List list) {
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String strLIZ = LIZ((String) obj, "channel");
                Object arrayList = linkedHashMap.get(strLIZ);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strLIZ, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }
        return null;
    }

    public static void LJ(String str) {
        Object objCreateFailure;
        try {
            ResourceLoaderService resourceLoaderService = LIZ;
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setDynamic(0);
            if (PoiServiceImpl.LLJJJJLIIL().LLJILJIL()) {
                taskConfig.setResTag("template");
            }
            taskConfig.setEnableCached(true);
            taskConfig.setChannel(LIZ(str, "channel"));
            taskConfig.setBundle(LIZ(str, "bundle"));
            objCreateFailure = resourceLoaderService.loadAsync(str, taskConfig, new ALambdaS74S1000000_23(str, 1), new ALambdaS74S1000000_23(str, 2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.pre1.lyn40", "pretemtmem2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx template ");
            sb.append(str);
            sb.append(" preload template to memory error: ");
            sb.append(thM1869exceptionOrNullimpl);
            ALog.e("Cube", StringBuilderCache.release(sb));
        }
    }

    public static String LIZ(String str, String str2) {
        Object objCreateFailure;
        try {
            objCreateFailure = Uri.parse(str).getQueryParameter(str2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.pre1.lyn40", "gqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str3 = (String) objCreateFailure;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    public static void LIZIZ(List list, boolean z) {
        Object objCreateFailure;
        InterfaceC1523450pdc interfaceC1523450pdc;
        if (list.isEmpty()) {
            return;
        }
        try {
            interfaceC1523450pdc = Cube.LIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.pre1.lyn40", "gtemfnet1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (interfaceC1523450pdc != null && interfaceC1523450pdc.LIZJ((String) CollectionsKt___CollectionsKt.first(list), null)) {
            return;
        }
        ResourceLoaderService resourceLoaderService = LIZ;
        String str = (String) CollectionsKt___CollectionsKt.first(list);
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setDynamic(2);
        taskConfig.setEnableCached(false);
        taskConfig.setChannel(LIZ((String) CollectionsKt___CollectionsKt.first(list), "channel"));
        objCreateFailure = resourceLoaderService.loadAsync(str, taskConfig, new ALambdaS93S0110000_23(list, (List<String>) z, false), new ALambdaS907S0100000_23(list, (List<String>) 16));
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx templates ");
            sb.append(list);
            sb.append(" fetch from net error: ");
            sb.append(thM1869exceptionOrNullimpl);
            ALog.e("Cube", StringBuilderCache.release(sb));
        }
    }

    public static void LIZLLL(String timing, List templates, boolean z, Type dynamic, long j) {
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(templates, "templates");
        Intrinsics.checkNotNullParameter(dynamic, "dynamic");
        BuildersKt__Builders_commonKt.launch$default(C0M06.LIZ, null, null, new LynxTemplatePreLoader$preload$1(j, templates, dynamic, timing, z, null), 3, null);
    }
}
