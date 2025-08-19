package kotlin.jvm.internal;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.util.BlankViewUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS101S0100100_11 extends Lambda implements Function3 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0100100_11(TMGRuntime tMGRuntime, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = tMGRuntime;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0100100_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = miniAppPkgSourcesImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0100100_11(BlankViewUtil.DetectResult detectResult, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = detectResult;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0100100_11(JscCoreService jscCoreService, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = jscCoreService;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0100100_11(long j, PkgSources pkgSources, int i) {
        super(3);
        this.$t = i;
        this.j1 = j;
        this.l0 = pkgSources;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S0100100_11 aLambdaS101S0100100_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th == null) {
            BdpLogger.d(((JscCoreService) aLambdaS101S0100100_11.l0).getTAG(), "mgl--- game.js end");
            ((GameTimeline) ((JscCoreService) aLambdaS101S0100100_11.l0).getAppContext().getService(GameTimeline.class)).gameJsReady(SystemClock.elapsedRealtime() - aLambdaS101S0100100_11.j1);
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS101S0100100_11 aLambdaS101S0100100_11, Object obj, Object obj2, Object obj3) {
        Event event;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                event = (Event) th;
                if (event == null) {
                }
                return event;
            }
            return new ErrorCodeEvent(ErrorCode.JSCORE.TMG_SETUP_ENGINE_ERROR, "setupEngine ", th2, null);
        }
        event = null;
        ((TMGRuntime) aLambdaS101S0100100_11.l0).LJJII = SystemClock.elapsedRealtime() - aLambdaS101S0100100_11.j1;
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S0100100_11 aLambdaS101S0100100_11, Object obj, Object obj2, Object obj3) {
        long jCurrentTimeMillis;
        Flow certain = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (appConfig == null) {
            BdpLogger.e(((MiniAppPkgSourcesImpl) aLambdaS101S0100100_11.l0).TAG, "#reportAppConfigEvent (config is null) err:", th);
        } else {
            long j = appConfig.LIZJ;
            if (j > aLambdaS101S0100100_11.j1) {
                jCurrentTimeMillis = appConfig.LIZLLL - j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS101S0100100_11.j1;
            }
            ((PageTimeline) ((MiniAppPkgSourcesImpl) aLambdaS101S0100100_11.l0).getAppContext().getService(PageTimeline.class)).appConfigReady(jCurrentTimeMillis, appConfig.getEntryPath());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS101S0100100_11 aLambdaS101S0100100_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS101S0100100_11.j1;
        if (appConfig == null) {
            String str = ((PkgSources) aLambdaS101S0100100_11.l0).TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#reportAppConfigEvent (config is null) dur=");
            sb.append(jElapsedRealtime);
            BdpLogger.e(str, StringBuilderCache.release(sb), th);
        } else {
            ((GameTimeline) ((PkgSources) aLambdaS101S0100100_11.l0).getAppContext().getService(GameTimeline.class)).appConfigReady(jElapsedRealtime, (JSONObject) appConfig.LJJIFFI.getValue());
            ((LaunchScheduler) ((PkgSources) aLambdaS101S0100100_11.l0).getAppContext().getService(LaunchScheduler.class)).onAppConfigDataReady(appConfig.appConfigJson);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS101S0100100_11 aLambdaS101S0100100_11, Object obj, Object obj2, Object obj3) throws BlankViewUtil.StopEvent {
        Flow certain = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((BlankViewUtil.DetectResult) aLambdaS101S0100100_11.l0).setScreenshotDuration(SystemClock.elapsedRealtime() - aLambdaS101S0100100_11.j1);
        if (th != null) {
            ((BlankViewUtil.DetectResult) aLambdaS101S0100100_11.l0).setTr(th.getCause());
            BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) aLambdaS101S0100100_11.l0;
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            detectResult.setErrMsg(message);
            throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS101S0100100_11.l0);
        }
        if (bitmap != null) {
            return bitmap;
        }
        ((BlankViewUtil.DetectResult) aLambdaS101S0100100_11.l0).setErrMsg("view shot is null (use PixelCopy)");
        throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS101S0100100_11.l0);
    }
}
