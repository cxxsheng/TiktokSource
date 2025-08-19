package com.bytedance.pia.core.worker;

import X.C0WAR;
import X.C0WAT;
import X.C19869612hv;
import X.C1FSC;
import X.C1G1A;
import X.C1GBE;
import X.C1GBJ;
import X.C1GBK;
import X.C1GBS;
import X.C1GBT;
import X.C1GBU;
import X.C1GBV;
import X.C1GC2;
import X.C1GC4;
import X.C1GCH;
import X.C1GCJ;
import X.C1GCN;
import X.C1GCT;
import X.C1GCU;
import X.C2332371GBk;
import X.C2332381GBl;
import X.InterfaceC1508420pFN;
import X.InterfaceC1526160phz;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS386S0100000_50;
import Y.ARunnableS56S1100000_50;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.api.services.IPiaWorkerService;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.pia.core.worker.binding.BaseModule;
import com.bytedance.pia.core.worker.network.WorkerDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.JsWorker;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Worker implements C1FSC {
    public final C1GCU<String> LIZIZ = new C1GCU<>();
    public final C1GCU<String> LIZJ;
    public final C1GCU<JsonObject> LIZLLL;
    public final C1GCU<JsonObject> LJ;
    public final BaseModule LJFF;
    public final String LJI;
    public final String LJII;
    public final Uri LJIIIIZZ;
    public final String LJIIIZ;
    public final Uri LJIIJ;
    public final C1G1A LJIIJJI;
    public final String LJIIL;
    public final JsWorker LJIILIIL;
    public final JSModuleManager LJIILJJIL;
    public final Map<String, ?> LJIILL;
    public final C1GCT LJIILLIIL;
    public final C2332381GBl LJIIZILJ;
    public final InterfaceC1508420pFN<JsonObject> LJIJ;
    public final C1GBV LJIJI;
    public C1FSC LJIJJ;
    public Status LJIJJLI;

    public enum Status {
        Create,
        Fetching,
        Ready,
        Terminate
    }

    @Override // X.C1FSC
    public final void release() {
        LJII(null);
    }

    public final boolean LIZ() {
        if (this.LJIJJLI != Status.Terminate && this.LJIILIIL.isRunning()) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        C1GBV c1gbv = this.LJIJI;
        if (c1gbv == null) {
            this.LJIIZILJ.LJIILLIIL.LIZIZ("request_worker.start", System.currentTimeMillis());
        } else {
            this.LJIIZILJ.LJIILLIIL.LIZIZ("request_worker.start", c1gbv.LJIIIIZZ);
        }
        String string = this.LJIIIIZZ.toString();
        AtomicBoolean atomicBoolean = C1GBS.LIZ;
        if (this.LJIJJLI != Status.Create) {
            return;
        }
        this.LJIJJLI = Status.Fetching;
        C1GC4 c1gc4LJIIIIZZ = LJIIIIZZ(EventName.WorkerScriptRequestStart);
        c1gc4LJIIIIZZ.LIZLLL.put("url", string);
        C1GCJ c1gcj = c1gc4LJIIIIZZ.LJFF;
        c1gcj.getClass();
        ThreadUtil.LIZLLL(new C1GCH(c1gcj, c1gc4LJIIIIZZ, false));
        C1GBV c1gbv2 = this.LJIJI;
        if (c1gbv2 != null) {
            ARunnableS386S0100000_50 aRunnableS386S0100000_50 = new ARunnableS386S0100000_50(this, 20);
            synchronized (c1gbv2) {
                if (c1gbv2.LIZLLL) {
                    aRunnableS386S0100000_50.run();
                } else {
                    c1gbv2.LJ = aRunnableS386S0100000_50;
                }
            }
            return;
        }
        String str = this.LJIIIZ;
        if (str != null) {
            LJ(Boolean.TRUE, str);
            return;
        }
        C2332381GBl c2332381GBl = this.LJIIZILJ;
        C1GBE c1gbe = c2332381GBl.LJIJJ;
        if (c1gbe != null) {
            String str2 = c1gbe.LIZIZ;
            if (str2 != null) {
                c2332381GBl.LJIJ.LJFF("manifestV2", str2);
            }
            String str3 = c1gbe.LIZJ;
            if (str3 != null) {
                c2332381GBl.LJIJ.LJFF("manifestV3", str3);
            }
            Integer num = c1gbe.LIZLLL;
            if (num != null) {
                OnlineTracing onlineTracing = c2332381GBl.LJIJ;
                String value = num.toString();
                onlineTracing.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                if (!onlineTracing.LJIILL.contains("st_preload_res")) {
                    onlineTracing.LJIILL.put("st_preload_res", value);
                }
            }
            if (!TextUtils.isEmpty(c1gbe.LIZ) && TextUtils.equals(string, c1gbe.LIZ)) {
                this.LJIJJ = c1gbe.LIZ(new C1GBT(this), new C1GBU(this));
                return;
            }
        }
        C1G1A c1g1a = this.LJIIJJI;
        LoadFrom loadFrom = LoadFrom.Auto;
        this.LJIJJ = c1g1a.LIZIZ(new C1GBT(this), new C1GBU(this), new InterfaceC1526160phz() { // from class: X.1GDR
            @Override // X.InterfaceC1526160phz
            public final /* synthetic */ Map getOptions() {
                return null;
            }

            @Override // X.InterfaceC1526160phz
            public final /* synthetic */ Map getRequestHeaders() {
                return null;
            }

            @Override // X.InterfaceC1526160phz
            public final /* synthetic */ boolean isForMainFrame() {
                return false;
            }

            @Override // X.InterfaceC1526160phz
            public final Uri getUrl() {
                return this.LIZ.LJIIIIZZ;
            }
        }, loadFrom);
    }

    public final void LJFF(final InterfaceC1508420pFN<String> interfaceC1508420pFN) {
        this.LIZIZ.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GCx
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                Worker worker = this;
                InterfaceC1508420pFN interfaceC1508420pFN2 = interfaceC1508420pFN;
                String str = (String) obj;
                worker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(worker.LJII);
                sb.append("Handle error from worker(Error: ");
                sb.append(str);
                sb.append(")");
                C1GBK.LIZIZ(StringBuilderCache.release(sb));
                interfaceC1508420pFN2.accept(str);
            }
        });
    }

    public final void LIZJ(String str) {
        if (!TextUtils.isEmpty(str) && LIZ()) {
            this.LJIILIIL.evaluateJavaScript(str);
        }
    }

    public final C1GC4 LJIIIIZZ(EventName eventName) {
        C1GC4 c1gc4LIZ = this.LJIIZILJ.LJIIZILJ.LIZ(eventName);
        c1gc4LIZ.LIZLLL.put("worker", this.LJIIZILJ.LIZIZ(this));
        return c1gc4LIZ;
    }

    public final void LJII(JsonObject jsonObject) {
        if (!LIZ()) {
            return;
        }
        InterfaceC1508420pFN<JsonObject> interfaceC1508420pFN = this.LJIJ;
        if (interfaceC1508420pFN != null) {
            interfaceC1508420pFN.accept(jsonObject);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJII);
        sb.append("PIA worker was terminated (URL: ");
        sb.append(this.LJIIJ);
        sb.append(")");
        C1GBK.LJFF(StringBuilderCache.release(sb));
        C1FSC c1fsc = this.LJIJJ;
        if (c1fsc != null) {
            c1fsc.release();
            this.LJIJJ = null;
        }
        this.LJIJJLI = Status.Terminate;
        C1GCT c1gct = this.LJIILLIIL;
        c1gct.getClass();
        ThreadUtil.LIZJ(new ARunnableS386S0100000_50(c1gct, 9));
        this.LJIILIIL.terminate();
    }

    public final void LIZLLL(Throwable th) {
        C1GBV c1gbv = this.LJIJI;
        if (c1gbv == null) {
            this.LJIIZILJ.LJIILLIIL.LIZIZ("request_worker.end", System.currentTimeMillis());
        } else {
            this.LJIIZILJ.LJIILLIIL.LIZIZ("request_worker.end", c1gbv.LJIIIZ);
        }
        C2332371GBk c2332371GBk = this.LJIIZILJ.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url=");
        sb.append(this.LJIIIIZZ);
        sb.append(", error=");
        sb.append(Log.getStackTraceString(th));
        c2332371GBk.LIZIZ("worker", -6, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJII);
        sb2.append("PIA worker fails to fetch script(URL:");
        sb2.append(this.LJIIIIZZ);
        sb2.append(", Reason: ");
        sb2.append(th);
        sb2.append(")");
        C1GBK.LIZJ(StringBuilderCache.release(sb2), th);
        this.LJIJJLI = Status.Terminate;
        C1GC4 c1gc4LJIIIIZZ = LJIIIIZZ(EventName.WorkerScriptRequestEnd);
        c1gc4LJIIIIZZ.LIZLLL.put("url", this.LJIIIIZZ.toString());
        c1gc4LJIIIIZZ.LIZLLL.put("flag", "failed");
        c1gc4LJIIIIZZ.LIZLLL.put("mode", "online");
        c1gc4LJIIIIZZ.LIZLLL.put("f", 0);
        c1gc4LJIIIIZZ.LIZLLL.put("m", 0);
        c1gc4LJIIIIZZ.LIZ();
        ThreadUtil.LIZ().post(new ARunnableS181S0200000_50(this, th, 17));
    }

    public Worker(final C1GC2 c1gc2) {
        String strSubstring;
        boolean z;
        final C1GCU<String> c1gcu = new C1GCU<>();
        this.LIZJ = c1gcu;
        this.LIZLLL = new C1GCU<>();
        this.LJ = new C1GCU<>();
        c1gc2.LIZ.LJIILLIIL.LIZIZ("initialize_worker.start", System.currentTimeMillis());
        Lazy<Settings> lazy = Settings.LJJIII;
        if (C19869612hv.LIZ().LJIJJ()) {
            if (TextUtils.isEmpty(c1gc2.LIZIZ)) {
                this.LJI = "Worker";
            } else {
                this.LJI = c1gc2.LIZIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(this.LJI);
            sb.append("] ");
            String strRelease = StringBuilderCache.release(sb);
            this.LJII = strRelease;
            C2332381GBl c2332381GBl = c1gc2.LIZ;
            this.LJIIZILJ = c2332381GBl;
            LJIIIIZZ(EventName.WorkerEnvironmentInitializeStart).LIZ();
            try {
                if (!TextUtils.isEmpty(c1gc2.LIZJ)) {
                    C1GBV c1gbv = null;
                    if (c1gc2.LIZJ.startsWith("javascript:")) {
                        strSubstring = c1gc2.LIZJ.substring(11);
                        this.LJIIIIZZ = Uri.EMPTY;
                    } else {
                        this.LJIIIIZZ = Uri.parse(c1gc2.LIZJ);
                        strSubstring = null;
                    }
                    JsWorker.EngineType engineType = JsWorker.EngineType.QUICKJS;
                    AtomicBoolean atomicBoolean = C1GBS.LIZ;
                    Uri uri = this.LJIIIIZZ;
                    synchronized (C1GBV.class) {
                        if (C1GBV.LJIIJ != null && C1GBV.LJIIJ.LIZ.equals(uri)) {
                            C1GBV c1gbv2 = C1GBV.LJIIJ;
                            C1GBV.LJIIJ = null;
                            c1gbv = c1gbv2;
                        }
                    }
                    this.LJIJI = c1gbv;
                    if (c1gbv == null) {
                        c2332381GBl.LJIILLIIL.LIZ(0, "pia_is_warmup");
                        JSModuleManager jSModuleManager = new JSModuleManager(C2332381GBl.LJIJJLI);
                        this.LJIILJJIL = jSModuleManager;
                        try {
                            this.LJIILIIL = new JsWorker(jSModuleManager, engineType, null, false, "PIA");
                            C1GBS.LIZ(Boolean.TRUE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.Worker", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                            C1GBS.LIZ(Boolean.FALSE);
                            c1gc2.LIZ.LJIIIZ.LIZIZ("worker", -3, Log.getStackTraceString(th));
                            throw new IPiaWorkerService.NoJSRuntimeException(th);
                        }
                    } else {
                        c2332381GBl.LJIILLIIL.LIZ(1, "pia_is_warmup");
                        c2332381GBl.LJIILLIIL.LIZIZ("warmup.start", c1gbv.LJI);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("consume warmup worker.");
                        C1GBK.LJFF(StringBuilderCache.release(sb2));
                        this.LJIILIIL = c1gbv.LIZIZ;
                        this.LJIILJJIL = c1gbv.LIZJ;
                    }
                    this.LJIIJ = c1gc2.LIZLLL;
                    this.LJIIJJI = c1gc2.LJ;
                    this.LJIIIZ = strSubstring;
                    this.LJIJ = c1gc2.LJII;
                    this.LJIILL = c1gc2.LJIIJ;
                    this.LJIJJLI = Status.Create;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(c2332381GBl.LJIIL);
                    sb3.append("PIANativeWorker ");
                    if (c1gc2.LJIIIIZZ) {
                        sb3.append(" PIAWarmup");
                    }
                    if (c1gbv != null) {
                        sb3.append(" WarmupWorker");
                    }
                    String string = sb3.toString();
                    this.LJIIL = string;
                    C1GCT c1gct = c1gc2.LJFF;
                    this.LJIILLIIL = c1gct;
                    c1gct.getClass();
                    ThreadUtil.LIZJ(new ARunnableS181S0200000_50(c1gct, new C1GCN(this), 7));
                    this.LJIILJJIL.registerModule("BaseModule", BaseModule.class, this);
                    BaseModule baseModule = (BaseModule) this.LJIILJJIL.getModule("BaseModule").getModule();
                    this.LJFF = baseModule;
                    baseModule.setMessageHandle(new InterfaceC1508420pFN() { // from class: X.1GCz
                        @Override // X.InterfaceC1508420pFN
                        public final void accept(Object obj) {
                            Worker worker = this.LIZ;
                            ReadableMap readableMap = (ReadableMap) obj;
                            if (readableMap != null) {
                                worker.LIZLLL.LIZ(WorkerUtils.LIZLLL(readableMap));
                            } else {
                                worker.getClass();
                            }
                        }
                    });
                    baseModule.setBridgeMessageHandle(new InterfaceC1508420pFN() { // from class: X.1GD0
                        @Override // X.InterfaceC1508420pFN
                        public final void accept(Object obj) {
                            Worker worker = this.LIZ;
                            ReadableMap readableMap = (ReadableMap) obj;
                            if (readableMap != null) {
                                worker.LJ.LIZ(WorkerUtils.LIZLLL(readableMap));
                            } else {
                                worker.getClass();
                            }
                        }
                    });
                    if (c1gc2.LJIIIZ) {
                        String str = C1GBJ.LIZ;
                        if (!TextUtils.isEmpty(str)) {
                            this.LJIILIIL.evaluateJavaScript(str);
                        } else {
                            c1gc2.LIZ.LJIIIZ.LIZ("worker", -4);
                            throw new RuntimeException("Polyfill load failed!");
                        }
                    }
                    if (C19869612hv.LIZ().LJIJ()) {
                        if (c1gc2.LJI != null) {
                            this.LJIILIIL.setWorkerDelegate(new WorkerDelegate(strRelease, string, c1gc2.LJI, c1gc2.LJ));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease);
                            sb4.append("Initialize Fetch-API successfully");
                            C1GBK.LJFF(StringBuilderCache.release(sb4));
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease);
                            sb5.append("Initialize Fetch-API failed (Reason: 'Retrofit is null')");
                            C1GBK.LIZIZ(StringBuilderCache.release(sb5));
                        }
                    }
                    this.LJIILIIL.setOnErrorCallback(new IWorkerCallback() { // from class: X.1GCs
                        @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                        public final void execute(String str2) {
                            Worker worker = this.LIZ;
                            C1GC2 c1gc22 = c1gc2;
                            worker.getClass();
                            c1gc22.LIZ.LJIIIZ.LIZIZ("worker", -7, str2);
                            worker.LIZIZ.LIZ(str2);
                        }
                    });
                    this.LJIILIIL.setOnMessageCallback(new IWorkerCallback() { // from class: X.1GDp
                        @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                        public final void execute(String str2) {
                            c1gcu.LIZ(str2);
                        }
                    });
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append("Worker create successfully (URL: ");
                    sb6.append(c1gc2.LIZLLL);
                    sb6.append(")");
                    C1GBK.LJFF(StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease);
                    sb7.append("Create PIA worker (UserAgent: '");
                    sb7.append(string);
                    sb7.append("', RuntimeType: ");
                    sb7.append(engineType);
                    sb7.append(", URL: ");
                    sb7.append(this.LJIIIIZZ);
                    sb7.append(", Debuggable: ");
                    if (engineType == JsWorker.EngineType.V8) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb7.append(z);
                    sb7.append(")");
                    C1GBK.LJFF(StringBuilderCache.release(sb7));
                    return;
                }
                c1gc2.LIZ.LJIIIZ.LIZIZ("worker", -2, "script url is empty.");
                throw new PiaMethod.Error(-10001);
            } finally {
            }
        } else {
            c1gc2.LIZ.LJIIIZ.LIZ("worker", -1);
            throw new PiaMethod.SettingDisableError();
        }
    }

    public static void LIZIZ(Worker worker, C0WAR c0war) {
        boolean z;
        worker.getClass();
        try {
            String strLIZ = C0WAT.LIZ(c0war);
            if (c0war.LIZ() == LoadFrom.Offline) {
                z = true;
            } else {
                z = false;
            }
            worker.LJ(Boolean.valueOf(z), strLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.Worker", "onLoadFinish", "java/lang/Throwable", ProfileManager.VERSION);
            worker.LIZLLL(th);
        }
    }

    public final void LJ(Boolean bool, String str) {
        String str2;
        String str3;
        C1GBV c1gbv = this.LJIJI;
        if (c1gbv == null) {
            this.LJIIZILJ.LJIILLIIL.LIZIZ("request_worker.end", System.currentTimeMillis());
        } else {
            this.LJIIZILJ.LJIILLIIL.LIZIZ("request_worker.end", c1gbv.LJIIIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJII);
        sb.append("PIA worker fetches script successfully(URL: ");
        sb.append(this.LJIIIIZZ);
        sb.append(", Mode: ");
        if (bool.booleanValue()) {
            str2 = "Offline";
        } else {
            str2 = "Network";
        }
        sb.append(str2);
        sb.append(")");
        C1GBK.LJFF(StringBuilderCache.release(sb));
        C1GC4 c1gc4LJIIIIZZ = LJIIIIZZ(EventName.WorkerScriptRequestEnd);
        c1gc4LJIIIIZZ.LIZLLL.put("url", this.LJIIIIZZ.toString());
        c1gc4LJIIIIZZ.LIZLLL.put("flag", "success");
        if (bool.booleanValue()) {
            str3 = BuiltinFetcher.BUILTIN_DIR;
        } else {
            str3 = "online";
        }
        c1gc4LJIIIIZZ.LIZLLL.put("mode", str3);
        c1gc4LJIIIIZZ.LIZLLL.put("f", 1);
        c1gc4LJIIIIZZ.LIZLLL.put("m", Integer.valueOf(bool.booleanValue() ? 1 : 0));
        c1gc4LJIIIIZZ.LIZ();
        ARunnableS56S1100000_50 aRunnableS56S1100000_50 = new ARunnableS56S1100000_50(this, str, 5);
        if (C19869612hv.LIZJ()) {
            ThreadUtil.LIZJ(aRunnableS56S1100000_50);
        } else {
            ThreadUtil.LIZ().post(aRunnableS56S1100000_50);
        }
    }
}
