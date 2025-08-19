package com.ss.android.ugc.aweme.discover.utils.actionrecord;

import X.C777340UUn;
import X.RunnableC1065160diR;
import Y.AConsumerS111S0100000_24;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.EcomSearchDocDuplicateEmoval;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import defpackage.SearchActionMobEvent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SearchActionRecordManager {
    public static final /* synthetic */ int LJFF = 0;
    public final Map<String, Object> LIZIZ;
    public PthreadHandlerThreadV2 LIZJ;
    public TransmitHandler LIZLLL;
    public final LinkedHashSet<C777340UUn> LIZ = new LinkedHashSet<>();
    public final RunnableC1065160diR LJ = new Runnable() { // from class: X.0diR
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZIZ("count_down");
            TransmitHandler transmitHandler = this.a.LIZLLL;
            if (transmitHandler != null) {
                transmitHandler.postDelayed(this, EcomSearchDocDuplicateEmoval.LIZ() * 1000);
            }
        }
    };

    public final void LIZLLL() {
        try {
            TransmitHandler transmitHandler = this.LIZLLL;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.LJ);
            }
            this.LIZLLL = null;
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LIZJ;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
            }
            this.LIZJ = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ut.act5.sea65", "storeclis", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopRecordListener error");
            sb.append(th.getMessage());
            StringBuilderCache.release(sb);
        }
    }

    public final void LIZJ() {
        int iIntValue;
        if (this.LIZJ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SearchActionRecordManager");
            this.LIZJ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        long jLIZ = EcomSearchDocDuplicateEmoval.LIZ() * 1000;
        Integer switchCountDown = ((EcomSearchDocDuplicateEmovalConfig) EcomSearchDocDuplicateEmoval.LIZIZ.getValue()).getSwitchCountDown();
        if (switchCountDown != null) {
            iIntValue = switchCountDown.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.LIZLLL == null && this.LIZJ != null && jLIZ > 0 && iIntValue == 1) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LIZJ;
            Intrinsics.checkNotNull(pthreadHandlerThreadV22);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
            QmiHandler.setName2(transmitHandler, "SearchActionRecordManager_startRecordListener_mHandler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.LIZLLL = transmitHandler2;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(this.LJ, jLIZ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0diR] */
    public SearchActionRecordManager(Map<String, Object> map) {
        this.LIZIZ = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025 A[Catch: all -> 0x0046, PHI: r2
      0x0025: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:13:0x0021, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0046, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000c, B:8:0x0014, B:10:0x001a, B:15:0x0025, B:18:0x0034, B:19:0x003c), top: B:24:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r7) {
        /*
            r6 = this;
            boolean r0 = X.C1031810cqe.LIZIZ(r7)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L65
            boolean r0 = X.C1031810cqe.LIZJ(r7)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L65
            java.util.LinkedHashSet<X.0UUn> r5 = r6.LIZ     // Catch: java.lang.Throwable -> L46
            X.0UUn r4 = new X.0UUn     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = ""
            if (r7 == 0) goto L20
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r7.getLogPbBean()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L20
            java.lang.String r2 = r0.getImprId()     // Catch: java.lang.Throwable -> L46
            if (r2 != 0) goto L25
        L20:
            r2 = r3
            if (r7 != 0) goto L25
            r0 = 0
            goto L3c
        L25:
            long r0 = r7.getDocId()     // Catch: java.lang.Throwable -> L46
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L34
            r3 = r0
        L34:
            int r0 = r7.getDocType()     // Catch: java.lang.Throwable -> L46
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L46
        L3c:
            r4.<init>(r2, r3, r0)     // Catch: java.lang.Throwable -> L46
            r5.add(r4)     // Catch: java.lang.Throwable -> L46
            r6.LIZJ()     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ut.act5.sea65"
            java.lang.String r2 = "recsact"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "recordShowAction error"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.utils.actionrecord.SearchActionRecordManager.LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    public final void LIZIZ(String reportType) {
        int iIntValue;
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        String str3;
        Object obj4;
        String str4;
        Object obj5;
        String str5;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        try {
            int size = this.LIZ.size();
            Lazy lazy = EcomSearchDocDuplicateEmoval.LIZIZ;
            Integer switchScrollEnd = ((EcomSearchDocDuplicateEmovalConfig) lazy.getValue()).getSwitchScrollEnd();
            int iIntValue3 = 0;
            if (switchScrollEnd != null) {
                iIntValue = switchScrollEnd.intValue();
            } else {
                iIntValue = 0;
            }
            Integer switchCountDown = ((EcomSearchDocDuplicateEmovalConfig) lazy.getValue()).getSwitchCountDown();
            if (switchCountDown != null) {
                iIntValue3 = switchCountDown.intValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportShowAction size:");
            sb.append(size);
            sb.append("  reportType: ");
            sb.append(reportType);
            sb.append(", switchScrollEnd: ");
            sb.append(iIntValue);
            sb.append(", switchCountDown: ");
            sb.append(iIntValue3);
            StringBuilderCache.release(sb);
            if (size > 0 && ((!Intrinsics.areEqual("scroll_end", reportType) || iIntValue == 1) && (!Intrinsics.areEqual("count_down", reportType) || iIntValue3 == 1))) {
                JSONArray jSONArray = new JSONArray();
                Iterator<C777340UUn> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    C777340UUn next = it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("doc_id", next.LIZ());
                    jSONObject.putOpt("doc_type", next.LIZIZ());
                    jSONArray.put(jSONObject);
                }
                IActionApi iActionApi = ActionNet.LIZIZ;
                Map<String, Object> map = this.LIZIZ;
                if (map != null) {
                    obj = map.get("enter_from");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Map<String, Object> map2 = this.LIZIZ;
                if (map2 != null) {
                    obj2 = map2.get("enter_from_second");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                Map<String, Object> map3 = this.LIZIZ;
                if (map3 != null) {
                    obj3 = map3.get("search_source");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    str3 = (String) obj3;
                } else {
                    str3 = null;
                }
                Map<String, Object> map4 = this.LIZIZ;
                if (map4 != null) {
                    obj4 = map4.get("search_channel");
                } else {
                    obj4 = null;
                }
                if (obj4 instanceof String) {
                    str4 = (String) obj4;
                } else {
                    str4 = null;
                }
                Map<String, Object> map5 = this.LIZIZ;
                if (map5 != null) {
                    obj5 = map5.get("key_word");
                } else {
                    obj5 = null;
                }
                if (obj5 instanceof String) {
                    str5 = (String) obj5;
                } else {
                    str5 = null;
                }
                iActionApi.searchRecordShowDocs(str, str2, str3, str4, str5, jSONArray.toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04ZD
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj6) {
                    }
                }, new AConsumerS111S0100000_24((SearchActionRecordManager$reportShowAction$3) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.discover.utils.actionrecord.SearchActionRecordManager$reportShowAction$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        String message;
                        Throwable th2 = th;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reportShowAction error: ");
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        StringBuilderCache.release(sb2);
                        return Unit.INSTANCE;
                    }
                }, 35));
                this.LIZ.clear();
                SearchActionMobEvent searchActionMobEvent = new SearchActionMobEvent();
                searchActionMobEvent.LJJI("max_seconds", String.valueOf(EcomSearchDocDuplicateEmoval.LIZ()));
                Integer showDocs = ((EcomSearchDocDuplicateEmovalConfig) EcomSearchDocDuplicateEmoval.LIZIZ.getValue()).getShowDocs();
                if (showDocs != null) {
                    iIntValue2 = showDocs.intValue();
                } else {
                    iIntValue2 = 20;
                }
                searchActionMobEvent.LJJI("max_show_docs", String.valueOf(iIntValue2));
                searchActionMobEvent.LJJI("report_type", reportType);
                searchActionMobEvent.LJJI("show_docs_num", String.valueOf(size));
                searchActionMobEvent.post();
                return;
            }
            this.LIZ.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ut.act5.sea65", "rsact", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportShowAction error");
            sb2.append(th.getMessage());
            StringBuilderCache.release(sb2);
        }
    }
}
