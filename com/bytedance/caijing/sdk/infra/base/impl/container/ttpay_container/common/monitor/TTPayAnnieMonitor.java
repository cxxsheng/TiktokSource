package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TTPayAnnieMonitor implements ITTPayAnnieService, ICJTag {
    public static final TTPayAnnieMonitor a = new TTPayAnnieMonitor();

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "TTPayAnnieMonitor";
    }

    public static String LIZ(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                sb.append(line);
                sb.append('\n');
            }
            bufferedReader.close();
            inputStream.close();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ttpay_container.com.mon.TTPayAnnieMonitor", "readJsFileFromInputStream", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    public final void LIZIZ(String triggerFrom, ContextProviderFactory contextProviderFactory, IContainer iContainer, WebView webView) {
        Object objCreateFailure;
        State stateLJIIIZ;
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        try {
            stateLJIIIZ = ITTPayAnnieService.DefaultImpls.LJIIIZ(contextProviderFactory, iContainer);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ttpay_container.com.mon.TTPayAnnieMonitor", "reportStageEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (stateLJIIIZ.LJIIIZ.getAndSet(true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has report end2end event already, trigger_from=");
            sb.append(triggerFrom);
            ICJTagKt.i(this, StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("report end2end event, trigger_from=");
        sb2.append(triggerFrom);
        ICJTagKt.i(this, StringBuilderCache.release(sb2));
        final Map<String, Object> mapLIZ = stateLJIIIZ.LIZ();
        mapLIZ.putAll(ITTPayAnnieService.DefaultImpls.LJIIIIZZ(this, contextProviderFactory, iContainer));
        mapLIZ.put("trigger_from", triggerFrom);
        mapLIZ.put("container_report_time", Long.valueOf(System.currentTimeMillis() - stateLJIIIZ.LJIIIIZZ.LIZ));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Runnable runnable = new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor.TTPayAnnieMonitor$reportStageEvent$1$reportAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ICJTagKt.i(this.a, "reportAction Runnable invoke");
                if (!atomicBoolean.getAndSet(true)) {
                    ICJTagKt.i(this.a, "reportAction real invoke");
                    ICJReporter iCJReporter = (ICJReporter) CJServiceManagerKt.getOrNull(ICJReporter.class);
                    if (iCJReporter != null) {
                        ICJReporter.DefaultImpls.reportBizEvent$default(iCJReporter, "cjpay_container_load_stage", mapLIZ, 0L, false, 12, null);
                    }
                }
            }
        };
        if (webView == null) {
            runnable.run();
            objCreateFailure = Unit.INSTANCE;
        } else {
            InputStream inputStreamOpen = webView.getContext().getAssets().open("cj_anniex_monitor.js");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            String strLIZ = LIZ(inputStreamOpen);
            if (!StringsKt__StringsKt.isBlank(strLIZ)) {
                webView.evaluateJavascript(strLIZ, new ValueCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor.TTPayAnnieMonitor$reportStageEvent$1$1$1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str = (String) obj;
                        Intrinsics.checkNotNull(str);
                        JSONObject jSONObjectSafeCreate = KtSafeMethodExtensionKt.safeCreate(str);
                        Intrinsics.checkNotNullParameter(jSONObjectSafeCreate, "<this>");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        try {
                            Iterator<String> itKeys = jSONObjectSafeCreate.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object objOpt = jSONObjectSafeCreate.opt(next);
                                if (objOpt != null) {
                                    linkedHashMap.put(next, objOpt);
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                        mapLIZ.putAll(linkedHashMap);
                        runnable.run();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "TTPayAnnieMonitor$reportStageEvent$1$1$1_onReceiveValue");
                        QmiHandler.removeCallbacks2(transmitHandler, runnable);
                    }
                });
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TTPayAnnieMonitor_reportStageEvent");
                objCreateFailure = Boolean.valueOf(transmitHandler.postDelayed(runnable, 5000L));
            } else {
                runnable.run();
                objCreateFailure = Unit.INSTANCE;
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            TTPayAnnieMonitor tTPayAnnieMonitor = a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("evaluate cj_anniex_monitor.js failed, trigger_from=");
            sb3.append(triggerFrom);
            ICJTagKt.e(tTPayAnnieMonitor, StringBuilderCache.release(sb3), thM1869exceptionOrNullimpl);
        }
    }
}
