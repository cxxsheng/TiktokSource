package kotlin.jvm.internal;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.BdpUnityGameSdkServiceImpl;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS50S0000100_11 extends Lambda implements Function3 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0000100_11(long j, int i) {
        super(3);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0000100_11 aLambdaS50S0000100_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj2 == null) {
            obj2 = th;
        }
        String str = UnityWebGLResLoader.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload unity jscore end ,");
        sb.append(obj2);
        sb.append(", ");
        sb.append(System.currentTimeMillis() - aLambdaS50S0000100_11.j0);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (th != null) {
            UnityGameRuntimeCache.LIZ.LIZIZ();
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0000100_11 aLambdaS50S0000100_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable errorCodeEvent = (Throwable) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (errorCodeEvent == null) {
            errorCodeEvent = th;
        }
        if (errorCodeEvent != null) {
            if (!(errorCodeEvent instanceof ErrorCodeEvent)) {
                errorCodeEvent = new ErrorCodeEvent(ErrorCode.JSCORE.TMG_SETUP_ENGINE_ERROR, "setupEngine ", th, null);
            }
        } else {
            errorCodeEvent = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebGL startGame exe end, ts-->");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS50S0000100_11.j0);
        BdpLogger.i(BdpUnityGameSdkServiceImpl.TAG, StringBuilderCache.release(sb));
        return errorCodeEvent;
    }
}
