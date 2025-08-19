package kotlin.jvm.internal;

import X.C0JGS;
import X.C473820IbJ;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.debugv2.remote.MiniGameRemoteDebugManager;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS43S0300100_11 extends Lambda implements Function3 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0300100_11 aLambdaS43S0300100_11, Object obj, Object obj2, Object obj3) throws JSONException, IOException {
        File file = (File) obj;
        Bitmap bitmap = (Bitmap) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (file != null) {
            JSONObject jSONObject = (JSONObject) aLambdaS43S0300100_11.l2;
            PathService pathService = (PathService) aLambdaS43S0300100_11.l1;
            String canonicalPath = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "toFile.canonicalPath");
            jSONObject.put("tempFilePath", pathService.toSchemePath(canonicalPath));
            ((JSONObject) aLambdaS43S0300100_11.l2).put("size", file.length());
            ((JSONObject) aLambdaS43S0300100_11.l2).put("mediaType", UGCMonitor.TYPE_VIDEO);
            if (bitmap != null) {
                JSONObject jSONObject2 = (JSONObject) aLambdaS43S0300100_11.l2;
                jSONObject2.put("width", bitmap.getWidth());
                jSONObject2.put("height", bitmap.getHeight());
            }
            if (iIntValue > aLambdaS43S0300100_11.j3) {
                ((Ref.BooleanRef) aLambdaS43S0300100_11.l0).element = true;
            }
            ((JSONObject) aLambdaS43S0300100_11.l2).put("duration", iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0300100_11 aLambdaS43S0300100_11, Object obj, Object obj2, Object obj3) throws JSONException {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS43S0300100_11.l0;
        if (c473820IbJ.LIZJ || c473820IbJ.LIZLLL) {
            String curRouteId = ((GameTimeline) ((MiniGameRemoteDebugManager) aLambdaS43S0300100_11.l2).getAppContext().getService(GameTimeline.class)).getCurRouteId();
            RemoteDebugManager remoteDebugManager = (RemoteDebugManager) ((MiniGameRemoteDebugManager) aLambdaS43S0300100_11.l2).getAppContext().getService(RemoteDebugManager.class);
            long j = aLambdaS43S0300100_11.j3;
            JSONObject jSONObject = new JSONObject();
            C473820IbJ c473820IbJ2 = (C473820IbJ) aLambdaS43S0300100_11.l0;
            jSONObject.put("is_blank", c473820IbJ2.LIZJ ? 1 : 0);
            jSONObject.put("is_abnormal_render", c473820IbJ2.LIZLLL ? 1 : 0);
            remoteDebugManager.sendPerformanceData(curRouteId, "na_blank_detection", j, jSONObject);
        }
        ((MiniGameRemoteDebugManager) aLambdaS43S0300100_11.l2).flushPerformanceTestData((C0JGS) aLambdaS43S0300100_11.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0300100_11(C473820IbJ c473820IbJ, MiniGameRemoteDebugManager miniGameRemoteDebugManager, long j, C0JGS c0jgs, int i) {
        super(3);
        this.$t = i;
        this.l0 = c473820IbJ;
        this.l2 = miniGameRemoteDebugManager;
        this.j3 = j;
        this.l1 = c0jgs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0300100_11(JSONObject jSONObject, PathService pathService, long j, Ref.BooleanRef booleanRef, int i) {
        super(3);
        this.$t = i;
        this.l2 = jSONObject;
        this.l1 = pathService;
        this.j3 = j;
        this.l0 = booleanRef;
    }
}
