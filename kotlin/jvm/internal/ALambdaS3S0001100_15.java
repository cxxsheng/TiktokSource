package kotlin.jvm.internal;

import X.C0C44;
import X.C0PBD;
import X.C12M5;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS3S0001100_15 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public long j1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0001100_15 aLambdaS3S0001100_15, Object obj) {
        C0PBD linkMicGameFullLinkMonitor;
        C12M5 c12m5 = (C12M5) obj;
        ALogger.i("XplayRTCManager", "xplay_init_callback_result, success");
        C0C44 c0c44 = C0C44.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initStatus: ");
        sb.append(aLambdaS3S0001100_15.i0);
        sb.append(", lodId = ");
        sb.append(c12m5.logId);
        c0c44.LIZ(0, "xplay_init_callback_result", StringBuilderCache.release(sb), true);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            LinkMonitorData linkMonitorData = LinkMonitorData.XplayInitCallBack;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S0001100_15.j1;
            String str = c12m5.logId;
            HashMap map = new HashMap();
            map.put("xplay_init_callback_status", Integer.valueOf(aLambdaS3S0001100_15.i0));
            linkMicGameFullLinkMonitor.LIZIZ(linkMonitorData, jCurrentTimeMillis, str, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0001100_15 aLambdaS3S0001100_15, Object obj) {
        C0PBD linkMicGameFullLinkMonitor;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xplay_init_callback_result, failed, lodId = ");
        C0C44 c0c44 = C0C44.LIZ;
        sb.append(C0C44.LIZIZ(th));
        ALogger.e("XplayRTCManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initStatus: ");
        sb2.append(aLambdaS3S0001100_15.i0);
        sb2.append(", lodId = ");
        sb2.append(C0C44.LIZIZ(th));
        c0c44.LIZ(-1, "xplay_init_callback_result", StringBuilderCache.release(sb2), true);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            LinkMonitorData linkMonitorData = LinkMonitorData.XplayInitCallBack;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S0001100_15.j1;
            HashMap map = new HashMap();
            map.put("xplay_init_callback_status", Integer.valueOf(aLambdaS3S0001100_15.i0));
            linkMicGameFullLinkMonitor.LIZJ(linkMonitorData, jCurrentTimeMillis, th, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0001100_15 aLambdaS3S0001100_15, Object obj) {
        C0PBD linkMicGameFullLinkMonitor;
        C12M5 c12m5 = (C12M5) obj;
        ALogger.i("XplayController", "xplay_init_callback_result, success");
        C0C44 c0c44 = C0C44.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initStatus: ");
        sb.append(aLambdaS3S0001100_15.i0);
        sb.append(", lodId = ");
        sb.append(c12m5.logId);
        c0c44.LIZ(0, "xplay_init_callback_result", StringBuilderCache.release(sb), false);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            LinkMonitorData linkMonitorData = LinkMonitorData.XplayInitCallBack;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S0001100_15.j1;
            String str = c12m5.logId;
            HashMap map = new HashMap();
            map.put("xplay_init_callback_status", Integer.valueOf(aLambdaS3S0001100_15.i0));
            linkMicGameFullLinkMonitor.LIZIZ(linkMonitorData, jCurrentTimeMillis, str, map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0001100_15 aLambdaS3S0001100_15, Object obj) {
        C0PBD linkMicGameFullLinkMonitor;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xplay_init_callback_result, failed, lodId = ");
        C0C44 c0c44 = C0C44.LIZ;
        sb.append(C0C44.LIZIZ(th));
        ALogger.e("XplayController", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initStatus: ");
        sb2.append(aLambdaS3S0001100_15.i0);
        sb2.append(", lodId = ");
        sb2.append(C0C44.LIZIZ(th));
        c0c44.LIZ(-1, "xplay_init_callback_result", StringBuilderCache.release(sb2), false);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            LinkMonitorData linkMonitorData = LinkMonitorData.XplayInitCallBack;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS3S0001100_15.j1;
            HashMap map = new HashMap();
            map.put("xplay_init_callback_status", Integer.valueOf(aLambdaS3S0001100_15.i0));
            linkMicGameFullLinkMonitor.LIZJ(linkMonitorData, jCurrentTimeMillis, th, map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0001100_15(int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
        this.j1 = j;
    }
}
