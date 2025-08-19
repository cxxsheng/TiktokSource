package com.ss.android.ugc.aweme.frescomonitor;

import X.AbstractC1380720lvP;
import X.C1886780z5d;
import android.util.Pair;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequest;
import com.optimize.statistics.IMonitorHookV2;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class ToolsFrescoMonitorHook implements IMonitorHookV2 {
    public static final Lazy<int[]> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(472));
    public static final Lazy<RenamedLruCache<String, Object>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(471));
    public static final Object LJ = new Object();
    public final ALSComponentFirstFrameMonitor$MonitorScene LIZ;
    public final Function0<C1886780z5d> LIZIZ;

    public ToolsFrescoMonitorHook(ALSComponentFirstFrameMonitor$MonitorScene scene, Function0<C1886780z5d> commonParamsGetter) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(commonParamsGetter, "commonParamsGetter");
        this.LIZ = scene;
        this.LIZIZ = commonParamsGetter;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.facebook.imagepipeline.request.ImageRequest r39, final X.AbstractC1380720lvP r40, final org.json.JSONObject r41, final boolean r42) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.frescomonitor.ToolsFrescoMonitorHook.LIZ(com.facebook.imagepipeline.request.ImageRequest, X.0lvP, org.json.JSONObject, boolean):void");
    }

    @Override // com.optimize.statistics.IMonitorHookV2
    public final Pair<Boolean, Map<String, Object>> onMonitorCompleted(ImageRequest imageRequest, Object obj, String str, JSONObject jSONObject, boolean z, boolean z2) {
        if (!(obj instanceof AbstractC1380720lvP)) {
            return null;
        }
        try {
            LIZ(imageRequest, (AbstractC1380720lvP) obj, jSONObject, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre18.too14", "omocom21", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new Pair<>(Boolean.TRUE, new HashMap());
    }
}
