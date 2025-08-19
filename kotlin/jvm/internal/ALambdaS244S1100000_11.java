package kotlin.jvm.internal;

import X.C471770IVg;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsworker.JsWorker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS244S1100000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l1;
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
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S1100000_11(JscCoreService jscCoreService, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = jscCoreService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S1100000_11(MiniAppFileDao miniAppFileDao, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S1100000_11(String str, C471770IVg[] c471770IVgArr, int i) {
        super(3);
        this.$t = i;
        this.s0 = str;
        this.l1 = c471770IVgArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S1100000_11(JsRuntimeService jsRuntimeService, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = jsRuntimeService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S1100000_11(BdpAppContext bdpAppContext, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S1100000_11(JsWorker jsWorker, String str, int i) {
        super(3);
        this.$t = i;
        this.l1 = jsWorker;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS244S1100000_11 aLambdaS244S1100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        JscCoreService jscCoreService = (JscCoreService) aLambdaS244S1100000_11.l1;
        String str = aLambdaS244S1100000_11.s0;
        if (th != null) {
            JsRuntimeService jsRuntimeService = jscCoreService.mJsc;
            String tag = jscCoreService.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendOnXScreenSizeChange type: ");
            sb.append(str);
            sb.append(", err: ");
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb), th);
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS244S1100000_11 aLambdaS244S1100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            JsWorker jsWorker = (JsWorker) aLambdaS244S1100000_11.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#exeInJs (catch error) trace=");
            sb.append(aLambdaS244S1100000_11.s0);
            jsWorker.logError("JsWorker", StringBuilderCache.release(sb), th);
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS244S1100000_11 aLambdaS244S1100000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        byte[][] bArr = (byte[][]) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (bArr == null) {
            if (th == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadXPluginFiles pluginId:");
                sb.append(aLambdaS244S1100000_11.s0);
                sb.append(" error");
                throw new Event(StringBuilderCache.release(sb));
            }
            throw th;
        }
        ArrayList arrayList = new ArrayList();
        int length = ((C471770IVg[]) aLambdaS244S1100000_11.l1).length;
        for (int i = 0; i < length; i++) {
            C471770IVg c471770IVg = ((C471770IVg[]) aLambdaS244S1100000_11.l1)[i];
            byte[] bArr2 = bArr[i];
            if (bArr2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(aLambdaS244S1100000_11.s0);
                sb2.append('/');
                sb2.append(c471770IVg.LIZIZ);
                arrayList.add(new PkgFileData("", StringBuilderCache.release(sb2), aLambdaS244S1100000_11.s0, bArr2));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS244S1100000_11 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "$this$certain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto L59
            r3 = r7
            if (r3 == 0) goto L1d
        L10:
            java.lang.String r1 = r4.s0
            com.minigame.merge.miniapp.livecast.MiniGameLiveCastController r0 = com.minigame.merge.miniapp.livecast.MiniGameLiveCastController.LIZ
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper> r0 = com.minigame.merge.miniapp.livecast.MiniGameLiveCastController.LIZIZ
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r0.remove(r1)
        L1d:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LiveCastController startLiveCast:"
            r1.append(r0)
            java.lang.Object r0 = r4.l1
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = (com.bytedance.bdp.appbase.context.BdpAppContext) r0
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            r1.append(r0)
            java.lang.String r0 = " result:"
            r1.append(r0)
            if (r3 == 0) goto L56
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L44:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "live_cast_importance_key"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            if (r6 != 0) goto L5b
            return r7
        L56:
            java.lang.String r0 = "success"
            goto L44
        L59:
            r3 = r6
            goto L10
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS244S1100000_11.invoke$2(kotlin.jvm.internal.ALambdaS244S1100000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS244S1100000_11 aLambdaS244S1100000_11, Object obj, Object obj2, Object obj3) {
        Flow foldJoin = (Flow) obj;
        List preloadList = (List) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(preloadList, "preloadList");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (((Number) acc.acc).intValue() >= preloadList.size()) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        return JsRuntimeCache.preloadPdf((String) ((Pair) preloadList.get(((Number) acc.acc).intValue())).getFirst(), (MiniAppFileDao) aLambdaS244S1100000_11.l1, aLambdaS244S1100000_11.s0, PreloadEntryType.PreloadApp.INSTANCE, false).map(new ALambdaS587S0200000_11(acc, (Accumulate<Integer>) preloadList, (List<String>) 210));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS244S1100000_11 aLambdaS244S1100000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS244S1100000_11.l1;
            String tag = jsRuntimeService.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#sendMsgToJsCore event=");
            sb.append(aLambdaS244S1100000_11.s0);
            sb.append(" error");
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb), th);
        } else {
            JsRuntimeService jsRuntimeService2 = (JsRuntimeService) aLambdaS244S1100000_11.l1;
            String tag2 = jsRuntimeService2.getTAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#sendMsgToJsCore event=");
            sb2.append(aLambdaS244S1100000_11.s0);
            jsRuntimeService2.logInfo(tag2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS244S1100000_11 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "$this$certain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto L5b
            r3 = r7
            if (r3 == 0) goto L1f
        L10:
            java.lang.String r1 = r4.s0
            com.tt.miniapp.livecast.LiveCastController r0 = com.tt.miniapp.livecast.LiveCastController.INSTANCE
            java.util.concurrent.ConcurrentHashMap r0 = r0.getMLiveCasterMap()
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r0.remove(r1)
        L1f:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LiveCastController startLiveCast:"
            r1.append(r0)
            java.lang.Object r0 = r4.l1
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = (com.bytedance.bdp.appbase.context.BdpAppContext) r0
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            r1.append(r0)
            java.lang.String r0 = " result:"
            r1.append(r0)
            if (r3 == 0) goto L47
            java.lang.String r0 = r3.getMessage()
            if (r0 != 0) goto L49
        L47:
            java.lang.String r0 = "success"
        L49:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "live_cast_importance_key"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            if (r6 != 0) goto L5d
            return r7
        L5b:
            r3 = r6
            goto L10
        L5d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS244S1100000_11.invoke$6(kotlin.jvm.internal.ALambdaS244S1100000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
