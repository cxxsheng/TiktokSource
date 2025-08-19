package kotlin.jvm.internal;

import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl$initDebugWebView$webBridge$1;
import com.tt.miniapp.jsbridge.TMARuntime;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS56S2200000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S2200000_11 aLambdaS56S2200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th2 != null) {
            th = th2;
        }
        if (th != null) {
            DebugWebViewControl$initDebugWebView$webBridge$1 debugWebViewControl$initDebugWebView$webBridge$1 = (DebugWebViewControl$initDebugWebView$webBridge$1) aLambdaS56S2200000_11.l2;
            BdpAppContext appContext = ((DebugWebViewControl) aLambdaS56S2200000_11.l3).getAppContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#vConsoleSendDataToJsCore event=");
            sb.append(aLambdaS56S2200000_11.s0);
            sb.append(" webId=");
            sb.append(((DebugWebViewControl) aLambdaS56S2200000_11.l3).mVConsoleWebViewId);
            sb.append(" err=");
            sb.append(Log.getStackTraceString(th));
            debugWebViewControl$initDebugWebView$webBridge$1.logError(appContext, StringBuilderCache.release(sb));
        } else {
            DebugWebViewControl$initDebugWebView$webBridge$1 debugWebViewControl$initDebugWebView$webBridge$12 = (DebugWebViewControl$initDebugWebView$webBridge$1) aLambdaS56S2200000_11.l2;
            BdpAppContext appContext2 = ((DebugWebViewControl) aLambdaS56S2200000_11.l3).getAppContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#vConsoleSendDataToJsCore event=");
            sb2.append(aLambdaS56S2200000_11.s0);
            sb2.append(" webId=");
            sb2.append(((DebugWebViewControl) aLambdaS56S2200000_11.l3).mVConsoleWebViewId);
            sb2.append(" param=");
            sb2.append(aLambdaS56S2200000_11.s1);
            debugWebViewControl$initDebugWebView$webBridge$12.logInfo(appContext2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S2200000_11 aLambdaS56S2200000_11, Object obj, Object obj2, Object obj3) {
        Object next;
        Flow certain = (Flow) obj;
        List list = (List) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((TMARuntime) aLambdaS56S2200000_11.l3).preloadInjectWorker((MiniAppFileDao) aLambdaS56S2200000_11.l2, aLambdaS56S2200000_11.s0, aLambdaS56S2200000_11.s1).start();
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Throwable th2 = (Throwable) next;
            if (th2 != null) {
                th = th2;
            }
        }
        Object obj4 = certain.get("__exeXPluginList__");
        if (th != null) {
            TMARuntime tMARuntime = (TMARuntime) aLambdaS56S2200000_11.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadXPlugin has error appId=");
            sb.append(((MiniAppFileDao) aLambdaS56S2200000_11.l2).cachePkgId);
            sb.append(" XPluginIdList:");
            sb.append(obj4);
            tMARuntime.logError("JsRuntimeCache", StringBuilderCache.release(sb), th);
        } else {
            TMARuntime tMARuntime2 = (TMARuntime) aLambdaS56S2200000_11.l3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadXPlugin (success) appId=");
            sb2.append(((MiniAppFileDao) aLambdaS56S2200000_11.l2).cachePkgId);
            sb2.append(" XPluginIdList:");
            sb2.append(obj4);
            sb2.append('}');
            tMARuntime2.logInfo("JsRuntimeCache", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S2200000_11(DebugWebViewControl$initDebugWebView$webBridge$1 debugWebViewControl$initDebugWebView$webBridge$1, DebugWebViewControl debugWebViewControl, String str, String str2, int i) {
        super(3);
        this.$t = i;
        this.l2 = debugWebViewControl$initDebugWebView$webBridge$1;
        this.l3 = debugWebViewControl;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S2200000_11(TMARuntime tMARuntime, MiniAppFileDao miniAppFileDao, String str, String str2, int i) {
        super(3);
        this.$t = i;
        this.l3 = tMARuntime;
        this.l2 = miniAppFileDao;
        this.s0 = str;
        this.s1 = str2;
    }
}
