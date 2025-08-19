package kotlin.jvm.internal;

import X.C0JA6;
import X.C0JA8;
import X.C483860IrV;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.core.caster.GameEnginePushStreamCaster;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster;
import com.minigame.merge.miniapp.livecast.core.reader.GameEngineFrameReader;
import com.minigame.merge.miniapp.livecast.core.reader.WindowCaptureFrameReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS42S1201000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S1201000_11 aLambdaS42S1201000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
        int i = aLambdaS42S1201000_11.i3;
        miniAppPkgCleaner.getClass();
        if (MiniAppPkgCleaner.LJIIL(i, jCurrentTimeMillis, jLongValue)) {
            try {
                Ref.LongRef longRef = (Ref.LongRef) aLambdaS42S1201000_11.l2;
                long j = longRef.element;
                Context context = (Context) aLambdaS42S1201000_11.l1;
                String appId = aLambdaS42S1201000_11.s0;
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                longRef.element = j + IOUtils.getFileSize(MiniAppFileManager.getAppDir(context, appId));
                String appId2 = aLambdaS42S1201000_11.s0;
                Intrinsics.checkNotNullExpressionValue(appId2, "appId");
                if (MiniAppPkgCleaner.LJIIJJI(appId2)) {
                    Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS42S1201000_11.l2;
                    long j2 = longRef2.element;
                    IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                    String appId3 = aLambdaS42S1201000_11.s0;
                    Intrinsics.checkNotNullExpressionValue(appId3, "appId");
                    longRef2.element = j2 + iBdpScGameService.getUnityGamePkgSize(appId3);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#getSizeOfUnusedAppGamePkgWithinNDays, calculate ");
                sb.append(aLambdaS42S1201000_11.s0);
                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$getSizeOfUnusedAppGamePkgWithinNDays$1", "inv1", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#getSizeOfUnusedAppGamePkgWithinNDays, calculate ");
                sb2.append(aLambdaS42S1201000_11.s0);
                sb2.append(" fail");
                BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2), e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S1201000_11 aLambdaS42S1201000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
        int i = aLambdaS42S1201000_11.i3;
        miniAppPkgCleaner.getClass();
        if (MiniAppPkgCleaner.LJIIL(i, jCurrentTimeMillis, jLongValue)) {
            try {
                Ref.LongRef longRef = (Ref.LongRef) aLambdaS42S1201000_11.l2;
                long j = longRef.element;
                Context context = (Context) aLambdaS42S1201000_11.l1;
                String appId = aLambdaS42S1201000_11.s0;
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                longRef.element = j + IOUtils.getFileSize(MiniAppFileManager.getAppDir(context, appId));
                String appId2 = aLambdaS42S1201000_11.s0;
                Intrinsics.checkNotNullExpressionValue(appId2, "appId");
                if (MiniAppPkgCleaner.LJIIJJI(appId2)) {
                    Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS42S1201000_11.l2;
                    long j2 = longRef2.element;
                    IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                    String appId3 = aLambdaS42S1201000_11.s0;
                    Intrinsics.checkNotNullExpressionValue(appId3, "appId");
                    longRef2.element = j2 + iBdpScGameService.getUnityGamePkgSize(appId3);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#getSizeOfUnusedPkgWithinNDays, calculate ");
                sb.append(aLambdaS42S1201000_11.s0);
                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$getSizeOfUnusedPkgWithinNDays$1", "inv1", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#getSizeOfUnusedPkgWithinNDays, calculate ");
                sb2.append(aLambdaS42S1201000_11.s0);
                sb2.append(" fail");
                BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2), e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S1201000_11 aLambdaS42S1201000_11, Object obj, Object obj2) {
        C0JA8 windowCaptureFrameReader;
        C0JA6 gameEnginePushStreamCaster;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS42S1201000_11.l1;
        int i = aLambdaS42S1201000_11.i3;
        if (i == 2 && Build.VERSION.SDK_INT < 26) {
            throw new MiniGameLiveCastController.UnsupportedOsVersionException("UnsupportedOsVersionException");
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (i == 1) {
            windowCaptureFrameReader = new GameEngineFrameReader(bdpAppContext);
        } else {
            windowCaptureFrameReader = new WindowCaptureFrameReader(appId);
        }
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("supprot liveCaster type:");
                sb.append(i);
                BdpLogger.i("MiniGameCast", StringBuilderCache.release(sb));
            } else if (Build.VERSION.SDK_INT >= 26) {
                gameEnginePushStreamCaster = new WindowCaptureCaster(bdpAppContext, appId, windowCaptureFrameReader);
            }
            throw new IllegalStateException("create liveCaster fail");
        }
        gameEnginePushStreamCaster = new GameEnginePushStreamCaster(bdpAppContext, appId, windowCaptureFrameReader);
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = new MiniGameLiveCastWrapper(appId, gameEnginePushStreamCaster, new C483860IrV(appId, bdpAppContext));
        ConcurrentHashMap<String, MiniGameLiveCastWrapper> concurrentHashMap = MiniGameLiveCastController.LIZIZ;
        String str = aLambdaS42S1201000_11.s0;
        Intrinsics.checkNotNull(str);
        concurrentHashMap.put(str, miniGameLiveCastWrapper);
        Application applicationContext = ((BdpAppContext) aLambdaS42S1201000_11.l1).getApplicationContext();
        return miniGameLiveCastWrapper.LJFF((BdpAppContext) aLambdaS42S1201000_11.l1, new Rect(0, 0, DevicesUtil.getScreenWidth(applicationContext), DevicesUtil.getScreenHeight(applicationContext)), (Rect) aLambdaS42S1201000_11.l2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S1201000_11(BdpAppContext bdpAppContext, int i, String str, Rect rect, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = bdpAppContext;
        this.i3 = i;
        this.s0 = str;
        this.l2 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S1201000_11(int i, Ref.LongRef longRef, Context context, String str, int i2) {
        super(2);
        this.$t = i2;
        this.i3 = i;
        this.l2 = longRef;
        this.l1 = context;
        this.s0 = str;
    }
}
