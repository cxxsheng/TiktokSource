package kotlin.jvm.internal;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS13S1102000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1102000_11 aLambdaS13S1102000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
        int i = aLambdaS13S1102000_11.i2;
        miniAppPkgCleaner.getClass();
        if (MiniAppPkgCleaner.LJIIL(i, jCurrentTimeMillis, jLongValue)) {
            Context context = (Context) aLambdaS13S1102000_11.l1;
            String appId = aLambdaS13S1102000_11.s0;
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            final Context context2 = (Context) aLambdaS13S1102000_11.l1;
            final String str = aLambdaS13S1102000_11.s0;
            final int i2 = aLambdaS13S1102000_11.i3;
            MiniAppFileManager.tryLockRun(context, appId, new Runnable() { // from class: X.0IW9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Context context3 = context2;
                        String appId2 = str;
                        Intrinsics.checkNotNullExpressionValue(appId2, "appId");
                        IOUtils.delete(PathUtil.getFeedbackLogFiles(context3, appId2, i2));
                        Context context4 = context2;
                        String appId3 = str;
                        Intrinsics.checkNotNullExpressionValue(appId3, "appId");
                        IOUtils.delete(MiniAppFileManager.getAppDir(context4, appId3));
                        MiniAppPkgCleaner miniAppPkgCleaner2 = MiniAppPkgCleaner.LIZ;
                        String appId4 = str;
                        Intrinsics.checkNotNullExpressionValue(appId4, "appId");
                        miniAppPkgCleaner2.getClass();
                        if (MiniAppPkgCleaner.LJIIJJI(appId4)) {
                            IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                            String appId5 = str;
                            Intrinsics.checkNotNullExpressionValue(appId5, "appId");
                            iBdpScGameService.clearUnusedPkgWithinNDays(appId5);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("#clearUnusedPkgWithinNDays, clear ");
                        sb.append(str);
                        sb.append(", techType = ");
                        sb.append(i2);
                        BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$clearUnusedAppGamePkgWithinNDays$1$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#clearUnusedPkgWithinNDays, clear ");
                        sb2.append(str);
                        sb2.append(", techType = ");
                        sb2.append(i2);
                        sb2.append(" fail");
                        BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2), e);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1102000_11 aLambdaS13S1102000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (((SonicRenderServiceImpl) aLambdaS13S1102000_11.l1).mSonicAppDestroyed) {
            BdpLogger.i("SonicRenderServiceImpl", "SonicApp has been destroyed");
            return Chain.Companion.simple(null);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(aLambdaS13S1102000_11.i3 * aLambdaS13S1102000_11.i2 * 4);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(dstWidth * dstHeight * 4)");
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((SonicRenderServiceImpl) aLambdaS13S1102000_11.l1).getAppContext().getService(JsRuntimeService.class);
        final SonicRenderServiceImpl sonicRenderServiceImpl = (SonicRenderServiceImpl) aLambdaS13S1102000_11.l1;
        final String str = aLambdaS13S1102000_11.s0;
        final int i = aLambdaS13S1102000_11.i3;
        final int i2 = aLambdaS13S1102000_11.i2;
        Chain<Throwable> chainExeInJsc = jsRuntimeService.exeInJsc("getSonicViewSnapShot", new JsEngine.ScopeCallback() { // from class: X.0Iby
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                boolean zScreenshot;
                Ref.BooleanRef booleanRef2 = booleanRef;
                SonicRenderServiceImpl sonicRenderServiceImpl2 = sonicRenderServiceImpl;
                if (sonicRenderServiceImpl2.mSonicAppDestroyed) {
                    zScreenshot = false;
                    BdpLogger.i("SonicRenderServiceImpl", "SonicApp has been destroyed");
                } else {
                    zScreenshot = sonicRenderServiceImpl2.mCanvasService.screenshot(str, i, i2, byteBufferAllocateDirect);
                }
                booleanRef2.element = zScreenshot;
            }
        });
        final int i3 = aLambdaS13S1102000_11.i3;
        final int i4 = aLambdaS13S1102000_11.i2;
        return chainExeInJsc.map(new Function2<Flow, Throwable, Bitmap>() { // from class: com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl$getSonicViewSnapShot$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [T, android.graphics.Bitmap] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Bitmap invoke(Flow flow, Throwable th) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                if (!booleanRef.element) {
                    return null;
                }
                objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                Bitmap bitmap = objectRef.element;
                if (bitmap != null) {
                    bitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                }
                return objectRef.element;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1102000_11(int i, Context context, String str, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.i2 = i;
        this.l1 = context;
        this.s0 = str;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1102000_11(SonicRenderServiceImpl sonicRenderServiceImpl, int i, int i2, String str, int i3) {
        super(2);
        this.$t = i3;
        this.l1 = sonicRenderServiceImpl;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }
}
