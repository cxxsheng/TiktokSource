package com.bytedance.ies.cutsame.cut_android;

import X.BinderC1113630eyc;
import X.C1113700eyj;
import X.C1113780eyr;
import X.C1113830eyw;
import X.C1146840fqB;
import X.C1787100wUr;
import Y.ARunnableS9S0100100_25;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcher;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloader;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.CutSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLETemplateSource {
    public final CutSource LIZ;
    public long LIZIZ;
    public final HashMap<ResourceFetcher.ResourceSchema, ResourceFetcher> LIZJ;
    public final Lazy LIZLLL;
    public final List<NLEPrepareListener> LJ;
    public final Lazy LJFF;
    public ICutReporter LJI;
    public int LJII;

    private final native long nativeClone_nle(long j);

    private final native long nativeCreate_nle(String str, String str2, String str3, String str4);

    private final native void nativePrepare_nle(long j, int i);

    private final native void nativeRelease_nle(long j);

    private final native void nativeSetDownloaderParams_nle(long j, long j2);

    private final native void nativeSetDownloader_nle(long j, long j2);

    private final native void nativeSetFetchThreadCount(long j, int i);

    private final native void nativeSetPrepareListener_nle(long j, NLEPrepareListener nLEPrepareListener);

    private final native void nativeSetReporter(long j, ICutReporter iCutReporter);

    private final native void nativeSetResourceFetcher_nle(long j, ResourceFetcher resourceFetcher);

    static {
        TemplateSDK.LIZ.LIZ();
        NLE.LIZ.LIZIZ(false);
    }

    public final boolean LIZIZ() {
        if (this.LIZIZ == 0) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (LIZIZ()) {
            return;
        }
        nativePrepare_nle(this.LIZIZ, 1);
        LJI(jUptimeMillis);
    }

    public NLETemplateSource() {
        this.LIZJ = new HashMap<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 32));
        this.LJ = new ArrayList();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 33));
        this.LJI = new BinderC1113630eyc("cutsame.report");
    }

    public final void LJ() {
        C1113830eyw.LIZLLL("NLETemplateSource", "prepareAsync");
        if (LIZIZ()) {
            return;
        }
        ThreadMethodProxy.start(new TransmitThread(new ARunnableS9S0100100_25(this, nativeClone_nle(this.LIZIZ), 0)));
    }

    public final void LJFF() {
        C1113830eyw.LIZLLL("NLETemplateSource", Intrinsics.stringPlus("releaseObject : ", Long.valueOf(this.LIZIZ)));
        this.LIZJ.clear();
        long j = this.LIZIZ;
        if (j != 0) {
            nativeRelease_nle(j);
            this.LIZIZ = 0L;
        }
    }

    public final void finalize() {
        try {
            if (this.LIZIZ != 0) {
                C1113830eyw.LJ("NLETemplateSource", "You forget to release TemplateSource !!");
                LJFF();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.cut1.cut27.nle25", "fin10", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIIIZ(ICutReporter iCutReporter) {
        this.LJI = iCutReporter;
        nativeSetReporter(this.LIZIZ, iCutReporter);
    }

    public final void LJII(int i) {
        if (LIZIZ()) {
            return;
        }
        nativeSetFetchThreadCount(this.LIZIZ, i);
    }

    public static final class InnerNLEPrepareListener implements NLEPrepareListener {
        public final WeakReference<NLETemplateSource> LIZ;
        public final Function0<NLETemplateSource> LIZIZ;

        public InnerNLEPrepareListener(WeakReference<NLETemplateSource> sourceRef) {
            Intrinsics.checkNotNullParameter(sourceRef, "sourceRef");
            this.LIZ = sourceRef;
            this.LIZIZ = new ALambdaS856S0100000_25(this, 31);
        }

        @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
        public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
            List<NLEPrepareListener> list;
            NLETemplateSource nLETemplateSourceInvoke = this.LIZIZ.invoke();
            if (nLETemplateSourceInvoke != null && (list = nLETemplateSourceInvoke.LJ) != null) {
                Iterator<NLEPrepareListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onPreSuccess(nLETemplateModel);
                }
            }
        }

        @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
        public final void onSuccess(NLETemplateModel nLETemplateModel) {
            List<NLEPrepareListener> list;
            NLETemplateSource nLETemplateSourceInvoke = this.LIZIZ.invoke();
            if (nLETemplateSourceInvoke != null && (list = nLETemplateSourceInvoke.LJ) != null) {
                Iterator<NLEPrepareListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess(nLETemplateModel);
                }
            }
            NLETemplateSource nLETemplateSourceInvoke2 = this.LIZIZ.invoke();
            if (nLETemplateSourceInvoke2 != null) {
                nLETemplateSourceInvoke2.LJII = 0;
            }
        }

        @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
        public final void onError(int i, String str) {
            List<NLEPrepareListener> list;
            NLETemplateSource nLETemplateSourceInvoke = this.LIZIZ.invoke();
            if (nLETemplateSourceInvoke != null && (list = nLETemplateSourceInvoke.LJ) != null) {
                Iterator<NLEPrepareListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onError(i, str);
                }
            }
            NLETemplateSource nLETemplateSourceInvoke2 = this.LIZIZ.invoke();
            if (nLETemplateSourceInvoke2 != null) {
                nLETemplateSourceInvoke2.LJII = i;
            }
        }

        @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
        public final void onProgress(float f, String str) {
            List<NLEPrepareListener> list;
            NLETemplateSource nLETemplateSourceInvoke = this.LIZIZ.invoke();
            if (nLETemplateSourceInvoke != null && (list = nLETemplateSourceInvoke.LJ) != null) {
                Iterator<NLEPrepareListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onProgress(f, str);
                }
            }
        }
    }

    public final void LIZ(NLEPrepareListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZIZ()) {
            return;
        }
        ((ArrayList) this.LJ).add(listener);
    }

    public final void LJIIIIZZ(C1787100wUr networkFileFetcher) {
        Intrinsics.checkNotNullParameter(networkFileFetcher, "networkFileFetcher");
        C1113830eyw.LIZ("NLETemplateSource", "setNetworkFileFetcher");
        if (LIZIZ()) {
            return;
        }
        this.LIZJ.put(ResourceFetcher.ResourceSchema.NORMAL, networkFileFetcher);
    }

    public final void LJIIJ(NLEModelDownloader downloader) {
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        C1113830eyw.LIZ("NLETemplateSource", "setNetworkFileFetcher");
        if (LIZIZ()) {
            return;
        }
        nativeSetDownloader_nle(this.LIZIZ, C1146840fqB.LIZLLL(downloader));
    }

    public final void LJI(long j) {
        ICutReporter iCutReporter = this.LJI;
        if (iCutReporter != null) {
            String strValueOf = String.valueOf(this.LJII);
            String strValueOf2 = String.valueOf(SystemClock.uptimeMillis() - j);
            CutSource cutSource = this.LIZ;
            Intrinsics.checkNotNull(cutSource);
            String desc = cutSource.b.getDesc();
            CutSource cutSource2 = this.LIZ;
            Intrinsics.checkNotNull(cutSource2);
            iCutReporter.report(1, strValueOf, strValueOf2, desc, cutSource2.a, null, null);
        }
    }

    public static void LIZJ(NLETemplateSource this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this$0.nativePrepare_nle(j, 0);
            this$0.LJI(jUptimeMillis);
        } finally {
            this$0.nativeRelease_nle(j);
        }
    }

    public /* synthetic */ NLETemplateSource(Context context, CutSource cutSource, String str, int i) {
        this(context, cutSource, (i & 4) != 0 ? "" : str, (String) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NLETemplateSource(Context context, CutSource cutSource, String str, String str2) {
        String strRelease;
        this();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cutSource, "cutSource");
        context.getApplicationContext();
        this.LIZ = cutSource;
        TemplateSDK templateSDK = TemplateSDK.LIZ;
        TemplateSDK.LIZIZ = context.getApplicationContext();
        String str3 = cutSource.a;
        int i = C1113780eyr.LIZ[cutSource.b.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4 || i == 5) {
                    strRelease = "";
                } else {
                    throw new RuntimeException("unknown CutSourceType");
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.TEMPLATE_WORKSPACE));
                sb.append('/');
                sb.append(cutSource.a);
                strRelease = StringBuilderCache.release(sb);
                str3 = strRelease;
            }
        } else {
            str2 = (str2 == null || str2.length() == 0) ? TemplateFilesManager.LIZ(cutSource.a) : str2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.TEMPLATE_CACHE));
            sb2.append('/');
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("constructor : source=");
        sb3.append(cutSource);
        sb3.append(", initFolder=");
        sb3.append((Object) strRelease);
        sb3.append(", zipMd5 = ");
        sb3.append((Object) str);
        C1113830eyw.LIZ("NLETemplateSource", StringBuilderCache.release(sb3));
        Intrinsics.checkNotNull(cutSource);
        long jNativeCreate_nle = nativeCreate_nle(strRelease, cutSource.b.getDesc(), str3, str == null ? "" : str);
        this.LIZIZ = jNativeCreate_nle;
        nativeSetResourceFetcher_nle(jNativeCreate_nle, (C1113700eyj) this.LIZLLL.getValue());
        nativeSetDownloaderParams_nle(this.LIZIZ, C1146840fqB.LIZLLL(DavinciManagerSingleton.LIZ.LIZ(context)));
        nativeSetPrepareListener_nle(this.LIZIZ, (InnerNLEPrepareListener) this.LJFF.getValue());
        nativeSetReporter(this.LIZIZ, this.LJI);
    }
}
