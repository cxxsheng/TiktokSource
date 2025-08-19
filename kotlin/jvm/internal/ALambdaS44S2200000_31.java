package kotlin.jvm.internal;

import X.C1509930pHo;
import X.C1546740qFB;
import X.C1546800qFH;
import X.C1546810qFI;
import X.C1546850qFM;
import X.C634702Sw;
import android.content.Context;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.TraceEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS44S2200000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S2200000_31 aLambdaS44S2200000_31) {
        if (!((AtomicBoolean) aLambdaS44S2200000_31.l3).getAndSet(true)) {
            String str = aLambdaS44S2200000_31.s0;
            String str2 = aLambdaS44S2200000_31.s1;
            if (str.length() == 0) {
                str = str2;
            }
            ALogService aLogService = (ALogService) CJPayViewExtensionsKt.LIZ.getValue();
            if (aLogService != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open_schema: ");
                sb.append(str);
                aLogService.i("ttcjpay.preRender", StringBuilderCache.release(sb));
            }
            IHostContainerInfo iHostContainerInfo = (IHostContainerInfo) CJServiceManager.INSTANCE.getService(IHostContainerInfo.class);
            if (iHostContainerInfo != null) {
                iHostContainerInfo.openSchema(str, (Context) aLambdaS44S2200000_31.l2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S2200000_31 aLambdaS44S2200000_31) {
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始加载预取配置，cdnUrl: ");
        String str = aLambdaS44S2200000_31.s1;
        String strLIZ = null;
        if (str != null) {
            strLIZIZ = C634702Sw.LIZIZ(str, "prefetch.json");
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(", channel: ");
        sb.append((String) ((Ref.ObjectRef) aLambdaS44S2200000_31.l3).element);
        sb.append(", bundle: ");
        String str2 = (String) ((Ref.ObjectRef) aLambdaS44S2200000_31.l2).element;
        if (str2 != null) {
            strLIZ = C634702Sw.LIZ(str2, "prefetch.json");
        }
        sb.append(strLIZ);
        sb.append(", ak: ");
        sb.append(aLambdaS44S2200000_31.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S2200000_31 aLambdaS44S2200000_31) throws JSONException {
        IBulletPerfClient iBulletPerfClient;
        TraceEvent.enableTrace();
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZLLL;
        String str = aLambdaS44S2200000_31.s1;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        C1546800qFH c1546800qFHLIZIZ = MonitorManager.LIZIZ(aLambdaS44S2200000_31.s1, MonitorManager.LJ);
        C1546740qFB.LIZIZ((Map) aLambdaS44S2200000_31.l2, c1546810qFILJJL, c1546800qFHLIZIZ);
        C1546740qFB.LIZJ((Map) aLambdaS44S2200000_31.l2, (Map) aLambdaS44S2200000_31.l3, c1546810qFILJJL, c1546800qFHLIZIZ);
        C1546740qFB.LIZLLL((Map) aLambdaS44S2200000_31.l2, (Map) aLambdaS44S2200000_31.l3, c1546810qFILJJL, c1546800qFHLIZIZ);
        MonitorManager.LIZ(aLambdaS44S2200000_31.s1).addAndGet(1);
        String str2 = aLambdaS44S2200000_31.s1;
        String str3 = aLambdaS44S2200000_31.s0;
        AtomicInteger atomicIntegerLIZ = MonitorManager.LIZ(str2);
        TraceEvent.enableTrace();
        if (atomicIntegerLIZ.get() > 2 && (iBulletPerfClient = (IBulletPerfClient) C1509930pHo.LIZ(str2).provideInstance(IBulletPerfClient.class)) != null) {
            iBulletPerfClient.onUpdate(C1546740qFB.LIZ(MonitorManager.LJJL(str2, MonitorManager.LJFF), MonitorManager.LIZIZ(str2, MonitorManager.LJI)), C1546740qFB.LIZ(MonitorManager.LJJL(str2, MonitorManager.LIZIZ), MonitorManager.LIZIZ(str2, MonitorManager.LIZJ)), str3);
            TraceEvent.enableTrace();
        }
        C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(aLambdaS44S2200000_31.s1);
        if (c1546850qFM != null) {
            c1546850qFM.LJ = "data_update";
        }
        MonitorManager.LJJJJZI(monitorManager, aLambdaS44S2200000_31.s1, null, 5);
        MonitorManager.LJFF(aLambdaS44S2200000_31.s1).LIZIZ(null, C1546740qFB.LJFF(c1546810qFILJJL, c1546800qFHLIZIZ));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S2200000_31(AtomicBoolean atomicBoolean, String str, Context context, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = atomicBoolean;
        this.s0 = str;
        this.l2 = context;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S2200000_31(String str, String str2, Map<String, Object> map, Map<String, Long> map2, String str3) {
        super(0);
        this.$t = str3;
        this.s1 = str;
        this.l2 = str2;
        this.l3 = map;
        this.s0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S2200000_31(String str, String str2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str3) {
        super(0);
        this.$t = str3;
        this.s1 = str;
        this.l3 = str2;
        this.l2 = objectRef;
        this.s0 = objectRef2;
    }
}
