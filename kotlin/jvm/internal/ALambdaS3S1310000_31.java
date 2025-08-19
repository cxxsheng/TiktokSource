package kotlin.jvm.internal;

import X.C1533810puK;
import Y.ACallableS16S1300000_31;
import Y.ACallableS3S1400000_31;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions;
import com.bytedance.ies.ugc.aweme.cube.decode.LynxTemplateDecodeImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS3S1310000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1310000_31 aLambdaS3S1310000_31, Object obj) {
        String str;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        if (aLambdaS3S1310000_31.z4) {
            str = GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG;
        } else {
            str = "RL";
        }
        sb.append(str);
        sb.append(" failed to get initial data from debug url");
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
        Task.call(new ACallableS16S1300000_31((LynxKitView) aLambdaS3S1310000_31.l3, (Uri) aLambdaS3S1310000_31.l2, (IBulletLifeCycle) aLambdaS3S1310000_31.l1, aLambdaS3S1310000_31.s0, 2), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1310000_31 aLambdaS3S1310000_31, Object obj) {
        String str;
        ResourceInfo it = (ResourceInfo) obj;
        String str2 = GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG;
        Intrinsics.checkNotNullParameter(it, "it");
        InputStream inputStreamProvideInputStream = it.provideInputStream();
        if (inputStreamProvideInputStream != null) {
            boolean z = aLambdaS3S1310000_31.z4;
            LynxKitView lynxKitView = (LynxKitView) aLambdaS3S1310000_31.l3;
            Uri uri = (Uri) aLambdaS3S1310000_31.l2;
            String str3 = aLambdaS3S1310000_31.s0;
            IBulletLifeCycle iBulletLifeCycle = (IBulletLifeCycle) aLambdaS3S1310000_31.l1;
            try {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                if (!z) {
                    str = "RL";
                } else {
                    str = GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG;
                }
                sb.append(str);
                sb.append(" get initial data from debug url success");
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
                Task.call(new ACallableS3S1400000_31(lynxKitView, inputStreamProvideInputStream, uri, str3, iBulletLifeCycle, 2), Task.UI_THREAD_EXECUTOR);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.LynxKitView$loadUri$2$onSuccess$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                if (!z) {
                    str2 = "RL";
                }
                sb2.append(str2);
                sb2.append(" failed to get initial data from debug url");
                bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XLynxKit");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a A[Catch: all -> 0x015b, PHI: r3
      0x012a: PHI (r3v3 com.lynx.tasm.TemplateBundle) = (r3v2 com.lynx.tasm.TemplateBundle), (r3v4 com.lynx.tasm.TemplateBundle) binds: [B:63:0x0128, B:61:0x011e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x015b, blocks: (B:55:0x00fc, B:57:0x010b, B:64:0x012a, B:66:0x0132, B:70:0x0150, B:71:0x0156, B:69:0x0142, B:62:0x0120, B:58:0x0110, B:60:0x011a), top: B:150:0x00fa }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS3S1310000_31 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S1310000_31.invoke$2(kotlin.jvm.internal.ALambdaS3S1310000_31, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1310000_31(boolean z, LynxKitView lynxKitView, Uri uri, String str, IBulletLifeCycle iBulletLifeCycle, int i) {
        super(1);
        this.$t = i;
        this.z4 = z;
        this.l3 = lynxKitView;
        this.l2 = uri;
        this.s0 = str;
        this.l1 = iBulletLifeCycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1310000_31(LynxTemplateDecodeImpl lynxTemplateDecodeImpl, boolean z, String str, TemplateBundleBuildOptions templateBundleBuildOptions, C1533810puK c1533810puK, int i) {
        super(1);
        this.$t = i;
        this.l3 = lynxTemplateDecodeImpl;
        this.z4 = z;
        this.s0 = str;
        this.l2 = templateBundleBuildOptions;
        this.l1 = c1533810puK;
    }
}
