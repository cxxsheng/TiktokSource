package kotlin.jvm.internal;

import X.C483960Irf;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.livecast.LiveCastController;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS145S1000000_11 extends Lambda implements Function3 {
    public final int $t;
    public String s0;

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
    public ALambdaS145S1000000_11(String str, int i) {
        super(3);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS145S1000000_11 aLambdaS145S1000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        C483960Irf c483960Irf = (C483960Irf) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (c483960Irf == null) {
            if (th != null) {
                String str = aLambdaS145S1000000_11.s0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin:");
                sb.append(str);
                sb.append(" is not exist!");
                return new C483960Irf(1010, StringBuilderCache.release(sb));
            }
            return null;
        }
        return c483960Irf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS145S1000000_11 aLambdaS145S1000000_11, Object obj, Object obj2, Object obj3) {
        Throwable th;
        String message;
        Flow certain = (Flow) obj;
        Throwable th2 = (Throwable) obj2;
        Throwable th3 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th2 == null) {
            th = th3;
            if (th == null) {
                MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
                TypeIntrinsics.asMutableMap(MiniGameLiveCastController.LIZIZ).remove(aLambdaS145S1000000_11.s0);
            }
        } else {
            th = th2;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastController stopLiveCast appId:");
        sb.append(aLambdaS145S1000000_11.s0);
        sb.append(" result:");
        if (th == null || (message = th.getMessage()) == null) {
            message = "success";
        }
        sb.append(message);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("live_cast_importance_key", objArr);
        if (th2 == null) {
            return th3;
        }
        return th2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS145S1000000_11 aLambdaS145S1000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        JsLoaderBase.JsData jsData = (JsLoaderBase.JsData) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (jsData == null) {
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPkgFileData error:");
                sb.append(Log.getStackTraceString(th));
                BdpLogger.e("JsLoaderBase", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("path:");
                sb2.append(aLambdaS145S1000000_11.s0);
                sb2.append(" error:");
                sb2.append(th);
                return new JsLoaderBase.JsData(null, StringBuilderCache.release(sb2), null, JsLoaderBase.LoadScriptErrorCode.OTHER);
            }
            return new JsLoaderBase.JsData(null, "failed", null, JsLoaderBase.LoadScriptErrorCode.OTHER);
        }
        return jsData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS145S1000000_11 aLambdaS145S1000000_11, Object obj, Object obj2, Object obj3) {
        Throwable th;
        String message;
        Flow certain = (Flow) obj;
        Throwable th2 = (Throwable) obj2;
        Throwable th3 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th2 == null) {
            th = th3;
            if (th == null) {
                TypeIntrinsics.asMutableMap(LiveCastController.INSTANCE.getMLiveCasterMap()).remove(aLambdaS145S1000000_11.s0);
            }
        } else {
            th = th2;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastController stopLiveCast appId:");
        sb.append(aLambdaS145S1000000_11.s0);
        sb.append(" result:");
        if (th == null || (message = th.getMessage()) == null) {
            message = "success";
        }
        sb.append(message);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("live_cast_importance_key", objArr);
        if (th2 == null) {
            return th3;
        }
        return th2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS145S1000000_11 r25, java.lang.Object r26, java.lang.Object r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS145S1000000_11.invoke$0(kotlin.jvm.internal.ALambdaS145S1000000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
