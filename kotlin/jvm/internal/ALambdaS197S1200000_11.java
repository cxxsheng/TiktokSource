package kotlin.jvm.internal;

import X.C471770IVg;
import X.C472490IYa;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.unisus.uniservice.ErrorCodeException;
import com.bytedance.unisus.uniservice.plugin.PluginInfo;
import com.bytedance.unisus.uniservice.ttpkg.PackageFile;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS197S1200000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS197S1200000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<PluginInfo> objectRef2, String str, C471770IVg[] c471770IVgArr) {
        super(3);
        this.$t = c471770IVgArr;
        this.l2 = objectRef;
        this.s0 = objectRef2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1200000_11(JsRuntime.JsFileResult jsFileResult, JsRuntime jsRuntime, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = jsFileResult;
        this.l2 = jsRuntime;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS197S1200000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<Runnable> objectRef2, JsRuntime jsRuntime, String str) {
        super(3);
        this.$t = str;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS197S1200000_11(Context context, String str, TriggerType triggerType, int i) {
        super(3);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = triggerType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS197S1200000_11 aLambdaS197S1200000_11, Object obj, Object obj2, Object obj3) {
        BdpHandler mJsThreadHandler;
        Flow certain = (Flow) obj;
        Exception exc = (Exception) obj2;
        ?? r6 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (exc == null) {
            exc = r6;
        }
        if (exc != null) {
            Runnable runnable = (Runnable) ((Ref.ObjectRef) aLambdaS197S1200000_11.l1).element;
            if (runnable != null && (mJsThreadHandler = ((JsRuntime) aLambdaS197S1200000_11.l2).getMJsThreadHandler()) != null) {
                QmiHandler.removeCallbacks2(mJsThreadHandler, runnable);
            }
            ((JsRuntime) aLambdaS197S1200000_11.l2).exeJscRunError(exc);
            JsRuntime jsRuntime = (JsRuntime) aLambdaS197S1200000_11.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#exeInJs (catch error) trace=");
            sb.append(aLambdaS197S1200000_11.s0);
            jsRuntime.logError("JsRuntime", StringBuilderCache.release(sb), exc);
        }
        return exc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS197S1200000_11 aLambdaS197S1200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        ((JsRuntime.JsFileResult) aLambdaS197S1200000_11.l1).postResult.setValueIfAbsent(th);
        if (th == null) {
            JsRuntime jsRuntime = (JsRuntime) aLambdaS197S1200000_11.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#exeJsFileIfNot success src:");
            sb.append(aLambdaS197S1200000_11.s0);
            jsRuntime.logInfo("JsRuntime", StringBuilderCache.release(sb));
            return th;
        }
        JsRuntime jsRuntime2 = (JsRuntime) aLambdaS197S1200000_11.l2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#exeJsFileIfNot src:");
        sb2.append(aLambdaS197S1200000_11.s0);
        sb2.append(" err:");
        jsRuntime2.logError("JsRuntime", StringBuilderCache.release(sb2), th);
        return th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [C, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS197S1200000_11 aLambdaS197S1200000_11, Object obj, Object obj2, Object obj3) {
        String str;
        Flow foldJoin = (Flow) obj;
        List input = (List) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (((Number) acc.acc).intValue() < input.size()) {
            str = (String) input.get(((Number) acc.acc).intValue());
        } else {
            str = null;
        }
        boolean z = true;
        acc.acc = Integer.valueOf(((Number) acc.acc).intValue() + 1);
        Context context = (Context) aLambdaS197S1200000_11.l1;
        String str2 = aLambdaS197S1200000_11.s0;
        TriggerType triggerType = (TriggerType) aLambdaS197S1200000_11.l2;
        C472490IYa c472490IYa = new C472490IYa(str2);
        if (str != null) {
            c472490IYa.LIZIZ = str;
            c472490IYa.LIZJ = Uri.parse(str).getPath();
        }
        BdpNetworkService bdpNetworkService = (BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class);
        if (triggerType != TriggerType.silence) {
            z = false;
        }
        Pair<String, String> dyeRequestTagHeader = bdpNetworkService.getDyeRequestTagHeader(z);
        if (dyeRequestTagHeader != null) {
            HashMap map = new HashMap();
            map.put(dyeRequestTagHeader.first, dyeRequestTagHeader.second);
            c472490IYa.LIZLLL = map;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do requestPluginMeta settingUrl:");
        sb.append(str);
        sb.append(" (to use def url if null)");
        chainCreate.trace(StringBuilderCache.release(sb));
        return chainCreate.join(new ALambdaS587S0200000_11(context, c472490IYa, 53)).map(new ALambdaS587S0200000_11(acc, (Accumulate<Integer>) input, (List<String>) 52));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS197S1200000_11 aLambdaS197S1200000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        float fLongValue;
        String message;
        PackageFile packageFile;
        Flow certain = (Flow) obj;
        byte[][] bArr = (byte[][]) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        PluginInfo pluginInfo = (PluginInfo) ((Ref.ObjectRef) aLambdaS197S1200000_11.l2).element;
        if (pluginInfo != null && (packageFile = pluginInfo.packageFile) != null) {
            packageFile.close();
        }
        String str = aLambdaS197S1200000_11.s0;
        PluginInfo pluginInfo2 = (PluginInfo) ((Ref.ObjectRef) aLambdaS197S1200000_11.l2).element;
        int length = ((C471770IVg[]) aLambdaS197S1200000_11.l1).length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = ((C471770IVg[]) aLambdaS197S1200000_11.l1)[i].LIZIZ;
        }
        String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(strArr, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        Long l = (Long) certain.get("_millis_");
        if (l != null) {
            fLongValue = l.longValue();
        } else {
            fLongValue = 0.0f;
        }
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        PluginManager.reportJsLoad(null, str, pluginInfo2, null, strJoinToString$default, fLongValue, message);
        if (bArr == null) {
            if (th != null) {
                if (!(th instanceof Event)) {
                    if (th instanceof ErrorCodeException) {
                        ErrorCodeException errorCodeException = (ErrorCodeException) th;
                        ErrorCode.XPlugin xPluginFromCode = ErrorCode.XPlugin.fromCode(errorCodeException.code);
                        Intrinsics.checkNotNullExpressionValue(xPluginFromCode, "fromCode(tr.code)");
                        String message2 = th.getMessage();
                        if (message2 == null) {
                            message2 = "";
                        }
                        ErrorCodeEvent errorCodeEvent = new ErrorCodeEvent(xPluginFromCode, message2, null, null);
                        int i2 = errorCodeException.subCode;
                        if (i2 != 0) {
                            errorCodeEvent.setSubErrorCode(String.valueOf(i2));
                            throw errorCodeEvent;
                        }
                        throw errorCodeEvent;
                    }
                    ErrorCode.XPlugin xPlugin = ErrorCode.XPlugin.UNKNOWN_ERROR;
                    String stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(tr)");
                    throw new ErrorCodeEvent(xPlugin, stackTraceString, th, null);
                }
                throw th;
            }
            ErrorCode.XPlugin xPlugin2 = ErrorCode.XPlugin.UNKNOWN_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadXPluginFileData pluginId:");
            sb.append(aLambdaS197S1200000_11.s0);
            sb.append(" error");
            throw new ErrorCodeEvent(xPlugin2, StringBuilderCache.release(sb), null, null);
        }
        return bArr;
    }
}
