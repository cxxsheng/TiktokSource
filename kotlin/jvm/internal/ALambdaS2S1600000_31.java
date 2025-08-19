package kotlin.jvm.internal;

import X.C1529780pnp;
import X.C1529800pnr;
import X.C1529820pnt;
import X.C1529850pnw;
import X.C1529860pnx;
import X.C1747680vTH;
import X.C970260bFN;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.kit.resourceloader.TimeInterval;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS2S1600000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1600000_31 aLambdaS2S1600000_31, Object obj) {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1747680vTH.LIZLLL((Context) aLambdaS2S1600000_31.l2, ConversationExtKt.LJIJJLI((Conversation) aLambdaS2S1600000_31.l3, "petFelWindow"), it, (Message) aLambdaS2S1600000_31.l5, (Boolean) aLambdaS2S1600000_31.l4, (Boolean) aLambdaS2S1600000_31.l6, aLambdaS2S1600000_31.s0, (Map) aLambdaS2S1600000_31.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.ies.bullet.service.base.ResourceInfo] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1600000_31 aLambdaS2S1600000_31, Object obj) throws JSONException {
        C1529850pnw it = (C1529850pnw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS2S1600000_31.l1).element = it.LIZ;
        JSONObject metrics = ((ResourceInfo) aLambdaS2S1600000_31.l5).getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("memory_resolve", ((TimeInterval) aLambdaS2S1600000_31.l2).LIZ());
        }
        JSONObject metrics2 = ((ResourceInfo) aLambdaS2S1600000_31.l5).getPerformanceInfo().getMetrics();
        if (metrics2 != null) {
            metrics2.put("total", ((TimeInterval) aLambdaS2S1600000_31.l2).getTotalTime());
        }
        C1529820pnt c1529820pnt = C1529820pnt.LIZ;
        T t2 = ((Ref.ObjectRef) aLambdaS2S1600000_31.l1).element;
        Intrinsics.checkNotNull(t2);
        TaskConfig taskConfig = (TaskConfig) aLambdaS2S1600000_31.l4;
        c1529820pnt.getClass();
        C1529820pnt.LIZJ((ResourceInfo) t2, taskConfig);
        HybridLogger.INSTANCE.i("XResourceLoader", "sync fetch successfully", MapsKt__MapsKt.mapOf(TuplesKt.to("url", aLambdaS2S1600000_31.s0), TuplesKt.to("ppl", it.LIZ.getPipelineStatus().toString())), (LoggerContext) aLambdaS2S1600000_31.l3);
        SharedPreferences sharedPreferences = C1529860pnx.LIZ;
        C1529860pnx.LJ(((ResourceLoaderService) aLambdaS2S1600000_31.l6).getResourceConfig(), it.LIZ, (TaskConfig) aLambdaS2S1600000_31.l4, SystemClock.elapsedRealtime() - ((ResourceInfo) aLambdaS2S1600000_31.l5).getStartLoadTime());
        C1529860pnx.LIZLLL((ResourceInfo) aLambdaS2S1600000_31.l5, ((ResourceLoaderService) aLambdaS2S1600000_31.l6).getResourceConfig(), (TaskConfig) aLambdaS2S1600000_31.l4, "success");
        if (it.LIZ.getFrom() == ResourceFrom.GECKO && ((ResourceInfo) aLambdaS2S1600000_31.l5).getCacheKey() != null) {
            if (((TaskConfig) aLambdaS2S1600000_31.l4).isPreload()) {
                it.LIZ.setFrom(ResourceFrom.PRELOAD);
            }
            C1529780pnp.LJ.getClass();
            C1529780pnp c1529780pnpLIZ = C1529800pnr.LIZ();
            ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
            ResourceInfo resourceInfo = it.LIZ;
            TaskConfig taskConfig2 = (TaskConfig) aLambdaS2S1600000_31.l4;
            resourceLoaderUtils.getClass();
            c1529780pnpLIZ.LIZLLL(ResourceLoaderUtils.LIZ(resourceInfo, taskConfig2), (ResourceInfo) aLambdaS2S1600000_31.l5);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1600000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<ResourceInfo> objectRef2, ResourceInfo resourceInfo, TimeInterval timeInterval, TaskConfig taskConfig, String str, LoggerContext loggerContext, ResourceLoaderService resourceLoaderService) {
        super(1);
        this.$t = resourceLoaderService;
        this.l1 = objectRef;
        this.l5 = objectRef2;
        this.l2 = resourceInfo;
        this.l4 = timeInterval;
        this.s0 = taskConfig;
        this.l3 = str;
        this.l6 = loggerContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1600000_31(Context context, Context context2, Conversation conversation, Message message, Boolean bool, Boolean bool2, String str, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l2 = context;
        this.l3 = context2;
        this.l5 = conversation;
        this.l4 = message;
        this.l6 = bool;
        this.s0 = bool2;
        this.l1 = str;
    }
}
