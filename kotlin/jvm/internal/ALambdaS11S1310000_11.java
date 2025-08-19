package kotlin.jvm.internal;

import X.C479860Il3;
import X.C479870Il4;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.PdfEvalInfo;
import com.tt.miniapp.jsbridge.TMARuntime;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS11S1310000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1310000_11 aLambdaS11S1310000_11, Object obj, Object obj2) {
        C479870Il4 c479870Il4;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C479860Il3 c479860Il3 = (C479860Il3) param.data;
        if (c479860Il3 != null) {
            c479870Il4 = c479860Il3.LIZ;
        } else {
            c479870Il4 = null;
        }
        if (c479870Il4 != null && c479870Il4.LIZIZ == 0) {
            if (DebugSettingHelper.saveSpecificVersion((Context) aLambdaS11S1310000_11.l1, aLambdaS11S1310000_11.s0, "", 0, Long.MAX_VALUE, null, null)) {
                BdpPool.postMain(new ALambdaS78S0210000_11(aLambdaS11S1310000_11.z4, (Context) aLambdaS11S1310000_11.l1, (Runnable) aLambdaS11S1310000_11.l3, 6));
            } else {
                BdpPool.postMain(new ALambdaS78S0210000_11(aLambdaS11S1310000_11.z4, (Context) aLambdaS11S1310000_11.l1, (Runnable) aLambdaS11S1310000_11.l2, 7));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request latest version success, version: ");
            sb.append(c479870Il4.LIZ);
            sb.append(", has_audit: ");
            sb.append(c479870Il4.LIZIZ);
            BdpLogger.i("DebugSettingHelper", StringBuilderCache.release(sb));
        } else {
            BdpPool.postMain(new ALambdaS78S0210000_11(aLambdaS11S1310000_11.z4, (Context) aLambdaS11S1310000_11.l1, (Runnable) aLambdaS11S1310000_11.l2, 8));
            BdpLogger.i("DebugSettingHelper", "request latest version fail, ", c479870Il4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v30, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1310000_11 aLambdaS11S1310000_11, Object obj, Object obj2) throws Event {
        long jLongValue;
        boolean z;
        Flow join = (Flow) obj;
        final List pdfJsList = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pdfJsList, "pdfJsList");
        if (!pdfJsList.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = (Long) join.get("_read_data_start_");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = jCurrentTimeMillis;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (((TMARuntime) aLambdaS11S1310000_11.l3).newPdfPkgInfo.size() >= JsRuntimeCache.getAllowPdfCount()) {
                Iterator<Map.Entry<String, PdfEvalInfo>> it = ((TMARuntime) aLambdaS11S1310000_11.l3).newPdfPkgInfo.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry<String, PdfEvalInfo> next = it.next();
                    TMARuntime tMARuntime = (TMARuntime) aLambdaS11S1310000_11.l3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#preloadPdf reuse oldKey:");
                    sb.append(next.getKey());
                    tMARuntime.logError("JsRuntimeCache", StringBuilderCache.release(sb));
                    objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("appId", next.getValue().fileDao.metaInfo.appId));
                    ((TMARuntime) aLambdaS11S1310000_11.l3).newPdfPkgInfo.remove(next.getKey());
                }
            }
            final PdfEvalInfo pdfEvalInfo = new PdfEvalInfo((MiniAppFileDao) aLambdaS11S1310000_11.l1);
            pdfEvalInfo.migration = aLambdaS11S1310000_11.z4;
            PdfEvalInfo pdfEvalInfo2 = ((TMARuntime) aLambdaS11S1310000_11.l3).newPdfPkgInfo.get(((MiniAppFileDao) aLambdaS11S1310000_11.l1).cachePkgId);
            if (pdfEvalInfo2 != null) {
                pdfEvalInfo.paths.addAll(pdfEvalInfo2.paths);
            }
            pdfEvalInfo.startTs = jLongValue;
            pdfEvalInfo.fileTotalCount = pdfJsList.size();
            pdfEvalInfo.readPdfDataDur = jCurrentTimeMillis - jLongValue;
            AtomicBoolean atomicBoolean = (AtomicBoolean) join.get(JsRuntimeCache.GRAPH);
            if (atomicBoolean != null) {
                z = atomicBoolean.get();
            } else {
                z = false;
            }
            pdfEvalInfo.hasGraph = z;
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("appId", ((MiniAppFileDao) aLambdaS11S1310000_11.l1).metaInfo.appId));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().put(\"appId\"…etaInfo.appId).toString()");
            final TMARuntime tMARuntime2 = (TMARuntime) aLambdaS11S1310000_11.l3;
            final String str = aLambdaS11S1310000_11.s0;
            final MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS11S1310000_11.l1;
            final TMARuntime.JsRuntimeType jsRuntimeType = (TMARuntime.JsRuntimeType) aLambdaS11S1310000_11.l2;
            return tMARuntime2.exeInJsc("preDefineBegin", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache$preloadPdf$3$2
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (tMARuntime2.getBindFileDao() != null) {
                        pdfEvalInfo.endTs = System.currentTimeMillis();
                        PdfEvalInfo pdfEvalInfo3 = pdfEvalInfo;
                        pdfEvalInfo3.evalDur = pdfEvalInfo3.endTs - jCurrentTimeMillis2;
                        pdfEvalInfo3.paths.add(str);
                        tMARuntime2.newPdfPkgInfo.put(miniAppFileDao.cachePkgId, pdfEvalInfo);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("if(typeof preDefineBegin == 'function'){preDefineBegin(");
                    sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    sb2.append(");}");
                    jsScopedContext.eval(StringBuilderCache.release(sb2), (String) null);
                    JsRuntimeCache jsRuntimeCache = JsRuntimeCache.INSTANCE;
                    jsRuntimeCache.setSupportPdf(jsRuntimeType, jsScopedContext.popBoolean());
                    if (!jsRuntimeCache.isSupportPdf(jsRuntimeType)) {
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("if(typeof resetDefine == 'function'){resetDefine(");
                    sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    sb3.append(");}");
                    jsScopedContext.eval(StringBuilderCache.release(sb3), (String) null);
                    jsScopedContext.popBoolean();
                    if (objectRef.element != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("if(typeof resetDefine == 'function'){resetDefine(");
                        sb4.append(objectRef.element);
                        sb4.append(");}");
                        jsScopedContext.eval(StringBuilderCache.release(sb4), (String) null);
                        jsScopedContext.popBoolean();
                    }
                    for (Pair<String, byte[]> pair : pdfJsList) {
                        if (tMARuntime2.getBindFileDao() != null) {
                            break;
                        }
                        try {
                            jsScopedContext.eval(pair.getSecond(), pair.getFirst());
                            jsScopedContext.pop();
                            PdfEvalInfo pdfEvalInfo4 = pdfEvalInfo;
                            pdfEvalInfo4.fileCount++;
                            pdfEvalInfo4.fileSize += pair.getSecond().length;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.tt.m.j.JsRuntimeCache$preloadPdf$3$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            TMARuntime tMARuntime3 = tMARuntime2;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("#preloadPdf (inject predefine js error) file=");
                            sb5.append(pair.getFirst());
                            tMARuntime3.logError("JsRuntimeCache", StringBuilderCache.release(sb5), th);
                        }
                    }
                    pdfEvalInfo.endTs = System.currentTimeMillis();
                    PdfEvalInfo pdfEvalInfo5 = pdfEvalInfo;
                    pdfEvalInfo5.evalDur = pdfEvalInfo5.endTs - jCurrentTimeMillis2;
                    pdfEvalInfo5.paths.add(str);
                    tMARuntime2.newPdfPkgInfo.put(miniAppFileDao.cachePkgId, pdfEvalInfo);
                }
            }).map(new ALambdaS331S0300000_11((TMARuntime.JsRuntimeType) aLambdaS11S1310000_11.l2, (TMARuntime) aLambdaS11S1310000_11.l3, (MiniAppFileDao) aLambdaS11S1310000_11.l1, BalanceExecutionNormalLow.ID));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pdf js is empty.key:");
        sb2.append(((MiniAppFileDao) aLambdaS11S1310000_11.l1).cachePkgId);
        sb2.append(" pagePath:");
        sb2.append(aLambdaS11S1310000_11.s0);
        throw new Event(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1310000_11(MiniAppFileDao miniAppFileDao, String str, TMARuntime tMARuntime, boolean z, TMARuntime.JsRuntimeType jsRuntimeType, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
        this.l3 = tMARuntime;
        this.z4 = z;
        this.l2 = jsRuntimeType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1310000_11(Context context, String str, boolean z, Runnable runnable, Runnable runnable2, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.z4 = z;
        this.l3 = runnable;
        this.l2 = runnable2;
    }
}
