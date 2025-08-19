package com.ss.android.ugc.aweme.video.preload;

import X.C1232350i46;
import X.C1238730iEO;
import X.C1241740iJF;
import X.C1326720kWJ;
import X.C13SD;
import X.C13SJ;
import X.C13T6;
import X.C13TB;
import X.C13TE;
import X.C13TF;
import X.C13TL;
import X.C13UU;
import X.C1785190wRm;
import X.C1830090xcC;
import X.C20048813Pv;
import X.C20059013Tt;
import X.C20059413Tx;
import X.C20060213Uf;
import X.C20101313eC;
import X.C20117813gr;
import X.InterfaceC1326710kWI;
import X.InterfaceC1830080xcB;
import X.InterfaceC20053613Rr;
import X.InterfaceC20054213Rx;
import X.InterfaceC20069313Xs;
import X.InterfaceC791210Uu4;
import android.app.Application;
import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.util.DebugUtils;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS11S1102000_40;
import kotlin.jvm.internal.ALambdaS128S0201000_40;
import kotlin.jvm.internal.ALambdaS151S0110000_40;
import kotlin.jvm.internal.ALambdaS166S1200000_40;
import kotlin.jvm.internal.ALambdaS16S0400100_40;
import kotlin.jvm.internal.ALambdaS184S0101000_40;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.ALambdaS3S1202000_40;
import kotlin.jvm.internal.ALambdaS3S1220000_40;
import kotlin.jvm.internal.ALambdaS41S1101000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS78S2100000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS96S0210000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class DVideoPreloadManager implements IVideoPreloadManager, C13TE {
    public static final TransmitHandler LJIIJJI;
    public static final C20060213Uf LJIIL;
    public final Boolean LIZ = PlayerSettingCenter.isReadCacheSizeFromCacheManager();
    public final IVideoPreloadConfig LIZIZ;
    public final IVideoPreloadManager.Type LIZJ;
    public final IPreloader LIZLLL;
    public boolean LJ;
    public final ConcurrentHashMap<String, Long> LJFF;
    public final CountDownLatch LJI;
    public final Function0<Unit> LJII;
    public final IPreloaderInit LJIIIIZZ;
    public final CountDownLatch LJIIIZ;
    public final UpdateAppStateHelper LJIIJ;

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final /* synthetic */ void LJJL() {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final /* synthetic */ void LJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final IPreloader LJIIZILJ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean isInited() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final String LJJJJZ() {
        return this.LIZLLL.LJJJJZ();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJII() {
        LJJZZI(new ALambdaS871S0100000_40(this, 263));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIL() {
        this.LJIIIZ.countDown();
        this.LIZLLL.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJI() {
        LJJZZI(new ALambdaS871S0100000_40(this, 269));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJJ() {
        LJJZZI(new ALambdaS871S0100000_40(this, 265));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJLIIIJJIZ() {
        LJJZZI(new ALambdaS184S0101000_40(this, 1, 7));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJLIL() {
        LJJZZI(new ALambdaS184S0101000_40(this, 0, 8));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJLJ() {
        LJJZZI(new ALambdaS216S1100000_40(this, "offline_mode.", 11));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public void cancelAll() {
        LJJZZI(new ALambdaS871S0100000_40(this, 262));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public void clearCache() {
        LJJZZI(new ALambdaS871S0100000_40(this, 264));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final int LJJIII() {
        return ((Number) DebugUtils.INSTANCE.exec("DVideoPreloadManager", "getPreloadRunningTaskInSC:", new ALambdaS871S0100000_40(this, 266))).intValue();
    }

    public final void LJJZZIII() {
        boolean zLJII;
        if (!this.LJ && (zLJII = this.LIZLLL.LJII()) && !PlayerSettingCenter.isPreloaderStartCompleteByCallback().booleanValue()) {
            this.LJ = zLJII;
            this.LJI.countDown();
        }
    }

    static {
        TransmitHandler transmitHandler;
        try {
            TransmitHandler transmitHandler2 = new TransmitHandler(ThreadUtil.getHandlerThread("VideoPreloadHandlerThread").getLooper());
            QmiHandler.setName2(transmitHandler2, "DVideoPreloadManager_<clinit>");
            transmitHandler = transmitHandler2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.dv", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "DVideoPreloadManager_<clinit>");
            transmitHandler = transmitHandler3;
        }
        LJIIJJI = transmitHandler;
        LJIIL = new C20060213Uf();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final File getCacheDir() {
        Application application;
        if (this.LJ) {
            return this.LIZLLL.LJJLIIIJJI();
        }
        try {
            application = C20059413Tx.LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.dv", "gcadir", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (application == null) {
            return null;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application);
        if (C20059413Tx.LIZIZ().isDebug()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = C1785190wRm.LIZIZ(application);
        }
        if (TextUtils.equals("playback_simulator_test", C20059413Tx.LIZIZ().getChannel())) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = C1785190wRm.LIZIZ(application);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir != null) {
            if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.mkdirs();
            }
            return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, this.LIZJ.cacheDir);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.13S6] */
    public DVideoPreloadManager() {
        C20060213Uf c20060213Uf = LJIIL;
        this.LJFF = new ConcurrentHashMap<>(1024);
        this.LJI = new CountDownLatch(1);
        final ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 270);
        this.LJII = aLambdaS871S0100000_40;
        Object config = InjectedConfigManager.getConfig(IPreloaderInit.class, IPreloaderInit.DEF);
        Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
        IPreloaderInit iPreloaderInit = (IPreloaderInit) config;
        this.LJIIIIZZ = iPreloaderInit;
        this.LJIIIZ = new CountDownLatch(1);
        this.LJIIJ = new UpdateAppStateHelper();
        iPreloaderInit.beforeInitSync();
        TransmitHandler transmitHandler = LJIIJJI;
        transmitHandler.post(new Runnable() { // from class: X.13Um
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ.beforeInitAsync();
            }
        });
        C1241740iJF.LIZ.getClass();
        IVideoPreloadConfig iVideoPreloadConfigLIZ = C20048813Pv.LIZ();
        Intrinsics.checkNotNullExpressionValue(iVideoPreloadConfigLIZ, "get(...)");
        this.LIZIZ = iVideoPreloadConfigLIZ;
        IVideoPreloadManager.Type typePreloadTypeExperiment = iVideoPreloadConfigLIZ.getExperiment().PreloadTypeExperiment();
        Intrinsics.checkNotNullExpressionValue(typePreloadTypeExperiment, "PreloadTypeExperiment(...)");
        this.LIZJ = typePreloadTypeExperiment;
        IPreloader iPreloaderLIZ = c20060213Uf.LIZ(typePreloadTypeExperiment);
        Intrinsics.checkNotNullExpressionValue(iPreloaderLIZ, "getPreloader(...)");
        this.LIZLLL = iPreloaderLIZ;
        iPreloaderLIZ.LJJJLZIJ(new Runnable(aLambdaS871S0100000_40) { // from class: X.13S6
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS871S0100000_40, "function");
                this.a = aLambdaS871S0100000_40;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        if (PlayerSettingCenter.INSTANCE.getCOLD_BOOT_MDL_RUNNABLE_DEGRADE() && !Cbof.LJI) {
            SimRadar.keyScan("CBOF", "cold boot mdl degrade: block task post", new Object[0]);
            transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DVideoPreloadManager dVideoPreloadManager = DVideoPreloadManager.this;
                    ALambdaS871S0100000_40 aLambdaS871S0100000_402 = new ALambdaS871S0100000_40(dVideoPreloadManager, 261);
                    dVideoPreloadManager.getClass();
                    DVideoPreloadManager.LJLIIL(aLambdaS871S0100000_402);
                    SimRadar.keyScan("CBOF", "cold boot mdl degrade: block task remove", new Object[0]);
                }
            });
            Cbof.LIZIZ(C1238730iEO.LIZ(new Runnable() { // from class: X.13Ul
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ.countDown();
                }
            }, "TASK_PRELOAD_MANAGER_SERVICE_IMPL_INIT"));
        }
        LJII();
        iPreloaderInit.afterInitSync();
        transmitHandler.post(new Runnable() { // from class: X.13Un
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ.afterInitAsync();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJFF(InterfaceC20053613Rr interfaceC20053613Rr) {
        if (interfaceC20053613Rr != null) {
            this.LIZLLL.LJFF(interfaceC20053613Rr);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIILL(InterfaceC1326710kWI interfaceC1326710kWI) {
        if (interfaceC1326710kWI != null) {
            this.LIZLLL.LJIILL(interfaceC1326710kWI);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIJLIJ(InterfaceC20053613Rr interfaceC20053613Rr) {
        if (interfaceC20053613Rr != null) {
            this.LIZLLL.LJJIJLIJ(interfaceC20053613Rr);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJ(C1326720kWJ c1326720kWJ) {
        if (c1326720kWJ != null) {
            this.LIZLLL.LJJJJ(c1326720kWJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean LJJLIIIIJ(SimVideoUrlModel simVideoUrlModel) {
        return LJJJLL(simVideoUrlModel, 0L);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final int LJJLIIJ(SimVideoUrlModel simVideoUrlModel) {
        return LJJJJZI(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final List<C20117813gr> LIZ(SimVideoUrlModel simVideoUrlModel) {
        if (this.LJ) {
            return this.LIZLLL.LIZ(simVideoUrlModel);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LIZLLL(InterfaceC20054213Rx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJZZI(new ALambdaS565S0200000_40(this, listener, 41));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIIIIZZ(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 15));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIIIZ(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 14));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIILIIL(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 13));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIILJJIL(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 16));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIILLIIL(Map<String, String> map) {
        LJJZZI(new ALambdaS565S0200000_40(this, (DVideoPreloadManager) map, (Map<String, String>) 42));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIJJ(SimVideoUrlModel simVideoUrlModel) {
        LJJZZI(new ALambdaS565S0200000_40(this, simVideoUrlModel, 35));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJ(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 17));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZLLL.LJJI(key);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIFFI(SimVideoUrlModel simVideoUrlModel) {
        LJJZZI(new ALambdaS565S0200000_40(this, simVideoUrlModel, 34));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final C20117813gr LJJII(SimVideoUrlModel simVideoUrlModel) {
        if (!this.LJ || simVideoUrlModel == null) {
            return null;
        }
        return this.LIZLLL.LJJII(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIIJ(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 12));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIIJZLJL(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 21));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIIZ(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 19));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager, X.C13TE
    public final void LJJIJ(String str) {
        LJJZZI(new ALambdaS41S1101000_40(this, 31221, str, 2));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIJIIJIL(int i) {
        LJJZZI(new ALambdaS184S0101000_40(this, i, 9));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final List<C13UU> LJJJI(SimVideoUrlModel simVideoUrlModel) {
        if (this.LJ) {
            return this.LIZLLL.LJJJI(simVideoUrlModel);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJIL(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 20));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJIZL(InterfaceC20054213Rx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJZZI(new ALambdaS565S0200000_40(this, listener, 31));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJLI(String str) {
        C1232350i46.LIZ.LJI(str);
        LJJZZI(new ALambdaS216S1100000_40(str, this, 10));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJLZIJ(String str) {
        LJJZZI(new ALambdaS216S1100000_40(this, str, 18));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJZ(final String str) {
        final boolean z = true;
        LJJZZI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager$removePreloadMedias$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZLLL.LJJJLL(str, z);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJLIIIJL(String str) {
        LJJZZI(new ALambdaS41S1101000_40(this, 31228, str, 3));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final C20059013Tt LJJLJLI(SimVideoUrlModel simVideoUrlModel) {
        if (!this.LJ || simVideoUrlModel == null) {
            return null;
        }
        return this.LIZLLL.LJJL(simVideoUrlModel);
    }

    public final void LJJZZI(final Function0<Unit> function0) {
        LJIIJJI.post(new Runnable() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager$asyncSerial$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DVideoPreloadManager dVideoPreloadManager = this.a;
                ALambdaS565S0200000_40 aLambdaS565S0200000_40 = new ALambdaS565S0200000_40(dVideoPreloadManager, (DVideoPreloadManager) function0, (Function0<Unit>) 32);
                dVideoPreloadManager.getClass();
                DVideoPreloadManager.LJLIIL(aLambdaS565S0200000_40);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void updateAppState(boolean z) {
        LJJZZI(new ALambdaS151S0110000_40(this, z, 3));
    }

    public final class UpdateAppStateHelper {
        public boolean LIZ;
        public final TransmitHandler LIZIZ;

        public UpdateAppStateHelper() {
            TransmitHandler transmitHandler = new TransmitHandler(DVideoPreloadManager.LJIIJJI.getLooper());
            QmiHandler.setName2(transmitHandler, "DVideoPreloadManager$UpdateAppStateHelper_<init>_tempHandler");
            this.LIZIZ = transmitHandler;
        }

        public final void LIZ(boolean z) {
            if (this.LIZ == z) {
                return;
            }
            this.LIZ = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doUpdateAppState: background = ");
            sb.append(z);
            SimRadar.keyScan("DVideoPreloadManager", StringBuilderCache.release(sb), new Object[0]);
            DVideoPreloadManager dVideoPreloadManager = DVideoPreloadManager.this;
            dVideoPreloadManager.LJJZZI(new ALambdaS151S0110000_40(dVideoPreloadManager, z, 2));
        }
    }

    public static void LJLIIL(Function0 function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.dv", "saf", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final String LJIJJLI(SimVideoUrlModel simVideoUrlModel) {
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCachePath sourceID : ");
        sb.append(simVideoUrlModel.getSourceId());
        return (String) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS565S0200000_40(this, simVideoUrlModel, 36));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean LJJIIZI(SimVideoUrlModel simVideoUrlModel) {
        String sourceId;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCacheCompleted: ");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        return ((Boolean) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS565S0200000_40(this, simVideoUrlModel, 40))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final long LJJIJIIJI(String str) {
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreloadedSize: ");
        sb.append(str);
        return ((Number) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS216S1100000_40(this, str, 8))).longValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final long LJJIZ(String str) {
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoSize: ");
        sb.append(str);
        return ((Number) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS216S1100000_40(this, str, 9))).longValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final long LJJJJL(SimVideoUrlModel simVideoUrlModel) {
        String sourceId;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoSize: ");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        return ((Number) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS565S0200000_40(this, simVideoUrlModel, 37))).longValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final int LJJJJZI(SimVideoUrlModel simVideoUrlModel) {
        String sourceId;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheSize: ");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        return ((Number) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS565S0200000_40(this, simVideoUrlModel, 33))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final int LJJLIIIJLJLI(IVideoPreloadManager.IODemandType demandType) {
        Intrinsics.checkNotNullParameter(demandType, "demandType");
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVodIODemandLevel: demandType: ");
        sb.append(demandType);
        return ((Number) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS565S0200000_40(this, demandType, 38))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        String sourceId;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCache: ");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        return ((Boolean) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS565S0200000_40(this, simVideoUrlModel, 39))).booleanValue();
    }

    public static void LJL(SimVideoUrlModel simVideoUrlModel) {
        SimBitRate simBitRate;
        if (simVideoUrlModel != null) {
            if (simVideoUrlModel.getHitBitrate() == null) {
                simVideoUrlModel.setHitBitrate(SessionManager.LJJIIZ.LJIILLIIL(simVideoUrlModel.getSourceId()));
            }
            if (simVideoUrlModel.getHitDashVideoBitrate() == null) {
                SessionManager sessionManager = SessionManager.LJJIIZ;
                String sourceId = simVideoUrlModel.getSourceId();
                synchronized (sessionManager) {
                    if (!TextUtils.isEmpty(sourceId)) {
                        simBitRate = sessionManager.LJ.get(sourceId);
                    } else {
                        simBitRate = null;
                    }
                }
                simVideoUrlModel.setHitDashVideoBitrate(simBitRate);
            }
            if (simVideoUrlModel.getHitDashAudioBitrate() == null) {
                simVideoUrlModel.setHitDashAudioBitrate(SessionManager.LJJIIZ.LJIIZILJ(simVideoUrlModel.getSourceId()));
            }
            if (TextUtils.isEmpty(simVideoUrlModel.getDashVideoId())) {
                simVideoUrlModel.setDashVideoId(SessionManager.LJJIIZ.LJII(simVideoUrlModel.getSourceId()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJJL(String str) {
        C13TB c13tb = C1232350i46.LIZ;
        c13tb.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((ConcurrentHashMap) c13tb.LIZ).remove(str);
            if (((ConcurrentHashMap) c13tb.LJI).containsKey(str)) {
                ((ConcurrentHashMap) c13tb.LJI).remove(str);
            }
            if (str.equals(c13tb.LIZJ)) {
                c13tb.LIZJ = "";
            }
            Iterator it = ((CopyOnWriteArrayList) c13tb.LJII).iterator();
            while (it.hasNext()) {
                ((C13TF) it.next()).onDestroyScene(str);
            }
        }
        LJJZZI(new ALambdaS216S1100000_40(str, this, 7));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean LJJJLL(SimVideoUrlModel simVideoUrlModel, long j) {
        return LJJLIIIJ(simVideoUrlModel, j, PreloadType.Normal.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LIZIZ(SimVideoUrlModel simVideoUrlModel, PreloadTaskInfo preloadTaskInfo) {
        LJJZZI(new ALambdaS314S0300000_40(this, simVideoUrlModel, preloadTaskInfo, 12));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LIZJ(final int i, final int i2) {
        LJJZZI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager$businessEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZLLL.LIZJ(i, i2);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIIJJI(ExCacheDir exCacheDir, int i) {
        LJJZZI(new ALambdaS128S0201000_40(this, exCacheDir, i, 3));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJJLL(String key, C13SJ c13sj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZLLL.LJJJJLL(key, c13sj);
    }

    public static String LJLIIIL(SimVideoUrlModel simVideoUrlModel, String[] strArr) {
        if (PlayerSettingCenter.isProxyUrlNullOpt().booleanValue()) {
            return LJLI(simVideoUrlModel, strArr);
        }
        return null;
    }

    @Override // X.C13TE
    public final void LJJIJIL(String sceneId, InterfaceC791210Uu4<String> consumer) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        LJJZZI(new ALambdaS166S1200000_40(this, (DVideoPreloadManager) sceneId, (String) consumer, (InterfaceC791210Uu4<String>) 7));
    }

    public static String LJLI(SimVideoUrlModel simVideoUrlModel, String[] strArr) {
        long cdnUrlExpired;
        if (strArr != null && strArr.length != 0) {
            String str = strArr[0];
            String str2 = strArr[strArr.length - 1];
            int cdnUrlExpiredOffsetBySecond = PlayerSettingCenter.getCdnUrlExpiredOffsetBySecond();
            if (cdnUrlExpiredOffsetBySecond < 0) {
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (simVideoUrlModel != null) {
                cdnUrlExpired = simVideoUrlModel.getCdnUrlExpired();
            } else {
                cdnUrlExpired = 0;
            }
            if (cdnUrlExpired > jCurrentTimeMillis + cdnUrlExpiredOffsetBySecond) {
                return str;
            }
            return str2;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final long LJIJI(SimBitRate simBitRate, boolean z) {
        String urlKey;
        SimUrlModel playAddr;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoSize: ");
        if (z) {
            if (simBitRate != null && (playAddr = simBitRate.getPlayAddr()) != null) {
                urlKey = playAddr.getFileHash();
                if (urlKey == null) {
                }
            }
            urlKey = "";
        } else {
            if (simBitRate != null) {
                urlKey = simBitRate.getUrlKey();
                if (urlKey == null) {
                }
            }
            urlKey = "";
        }
        sb.append(urlKey);
        return ((Number) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS96S0210000_40(this, simBitRate, z, 0))).longValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        String sourceId;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCacheAboveOrComplete: ");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        return ((Boolean) debugUtils.exec("DVideoPreloadManager", StringBuilderCache.release(sb), new ALambdaS128S0201000_40(this, simVideoUrlModel, i, 4))).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.13Uo] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.13TC] */
    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIJ(final String str, String str2) {
        final C13TB c13tb = C1232350i46.LIZ;
        c13tb.getClass();
        if (!TextUtils.isEmpty(str) && PlayerSettingCenter.getSyncMediaConfig().LJFF() == 2 && PlayerSettingCenter.getSyncMediaConfig().LJ() == 3 && !TextUtils.isEmpty(str) && !((ConcurrentHashMap) c13tb.LJI).containsKey(str)) {
            C1830090xcC c1830090xcC = new C1830090xcC(new DiffUtil.ItemCallback<SimVideoUrlModel>() { // from class: X.13Uo
                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areContentsTheSame(SimVideoUrlModel simVideoUrlModel, SimVideoUrlModel simVideoUrlModel2) {
                    return simVideoUrlModel.getSourceId().equals(simVideoUrlModel2.getSourceId());
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public final boolean areItemsTheSame(SimVideoUrlModel simVideoUrlModel, SimVideoUrlModel simVideoUrlModel2) {
                    return simVideoUrlModel.getSourceId().equals(simVideoUrlModel2.getSourceId());
                }
            }, new C13TL(str) { // from class: X.13TC
                @Override // androidx.recyclerview.widget.ListUpdateCallback
                public final void onMoved(int i, int i2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMoved ,curScene = ");
                    sb.append(this.a);
                    sb.append(", fromPosition = ");
                    sb.append(i);
                    sb.append(", toPosition = ");
                    sb.append(i2);
                    C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
                    if (i >= 0 && i2 >= 0) {
                        C13TE c13te = c13tb.LJFF;
                        if (c13te != null) {
                            c13te.LJIL(this.a, i, i2);
                            return;
                        }
                        return;
                    }
                    C20101313eC.LIZ("PMOperate_SM", " move action, index is out of bounds");
                }

                @Override // androidx.recyclerview.widget.ListUpdateCallback
                public final void onRemoved(int i, int i2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRemoved ,curScene = ");
                    sb.append(this.a);
                    sb.append(", position = ");
                    sb.append(i);
                    sb.append(", count = ");
                    sb.append(i2);
                    C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
                    if (i >= 0 && i2 >= 1) {
                        C13TE c13te = c13tb.LJFF;
                        if (c13te != null) {
                            c13te.LJ(this.a, i, i2);
                            return;
                        }
                        return;
                    }
                    C20101313eC.LIZ("PMOperate_SM", " remove action, index is out of bounds");
                }

                @Override // androidx.recyclerview.widget.ListUpdateCallback
                public final void onInserted(int i, int i2) {
                    int i3;
                    int i4;
                    Object objValueOf;
                    ArrayList arrayList;
                    SimVideoUrlModel simVideoUrlModel;
                    if (!TextUtils.isEmpty(this.a)) {
                        if (((ConcurrentHashMap) c13tb.LJI).containsKey(this.a)) {
                            List<T> list = ((C1830090xcC) ((ConcurrentHashMap) c13tb.LJI).get(this.a)).LJ;
                            if (i > 0 && PlayerSettingCenter.getSyncMediaConfig().LIZJ() > 0) {
                                C13TA c13ta = (C13TA) ((ConcurrentHashMap) c13tb.LIZ).get(this.a);
                                if (c13ta != null) {
                                    if (c13ta.LJ == null) {
                                        arrayList = new ArrayList();
                                    } else {
                                        arrayList = new ArrayList(c13ta.LJ);
                                    }
                                } else {
                                    arrayList = null;
                                }
                                int i5 = i - 1;
                                if (arrayList != null && !arrayList.isEmpty() && list != 0 && !list.isEmpty()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("oldList ====================== size = ");
                                    sb.append(arrayList.size());
                                    C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb));
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        SimVideoUrlModel simVideoUrlModel2 = (SimVideoUrlModel) it.next();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("oldList ,sourceId = ");
                                        sb2.append(simVideoUrlModel2.getSourceId());
                                        sb2.append(", des = ");
                                        sb2.append(simVideoUrlModel2.getDes());
                                        C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb2));
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("newList======================size = ");
                                    sb3.append(list.size());
                                    C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb3));
                                    for (T t2 : list) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("newList ,aid = ");
                                        sb4.append(t2.getSourceId());
                                        sb4.append(", des = ");
                                        sb4.append(t2.getDes());
                                        C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb4));
                                    }
                                    if (i5 > 0 && arrayList.size() > i5 && (simVideoUrlModel = (SimVideoUrlModel) arrayList.get(i5)) != null && !TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("startIndexInOldList aid = ");
                                        sb5.append(simVideoUrlModel.getSourceId());
                                        sb5.append(",des = ");
                                        sb5.append(simVideoUrlModel.getDes());
                                        C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb5));
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= list.size()) {
                                                break;
                                            }
                                            SimVideoUrlModel simVideoUrlModel3 = (SimVideoUrlModel) list.get(i6);
                                            if (simVideoUrlModel3 != null && simVideoUrlModel.getSourceId().equals(simVideoUrlModel3.getSourceId())) {
                                                if (i6 < 0 || i5 == i6) {
                                                    break;
                                                }
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(", update startIndexInNewList, old = ");
                                                sb6.append(i5);
                                                sb6.append(",new = ");
                                                sb6.append(i6);
                                                C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb6));
                                            } else {
                                                i6++;
                                            }
                                        }
                                        i6 = i5;
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("startIndexInOldList = ");
                                        sb7.append(i5);
                                        sb7.append(",startIndexInNewList  = ");
                                        sb7.append(i6);
                                        C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb7));
                                        i5 = i6;
                                    } else {
                                        i6 = i5;
                                        StringBuilder sb72 = StringBuilderCache.get();
                                        sb72.append("startIndexInOldList = ");
                                        sb72.append(i5);
                                        sb72.append(",startIndexInNewList  = ");
                                        sb72.append(i6);
                                        C20101313eC.LIZ("SceneListUpdater", StringBuilderCache.release(sb72));
                                        i5 = i6;
                                    }
                                } else {
                                    C20101313eC.LIZ("SceneListUpdater", "oldList or newList is null or empty");
                                }
                                i3 = i5 + 1;
                            } else {
                                i3 = i;
                            }
                            if (i3 >= 0 && i2 >= 1 && i3 < list.size() && (i4 = i3 + i2) <= list.size()) {
                                List listSubList = list.subList(i3, i4);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("onInserted sub list ==============, subStartIndex = ");
                                sb8.append(i3);
                                sb8.append(", position = ");
                                sb8.append(i);
                                sb8.append(", count = ");
                                sb8.append(i2);
                                sb8.append(",item size = ");
                                if (listSubList == null) {
                                    objValueOf = "null";
                                } else {
                                    objValueOf = Integer.valueOf(listSubList.size());
                                }
                                sb8.append(objValueOf);
                                C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb8));
                                C13TE c13te = c13tb.LJFF;
                                if (c13te != null) {
                                    c13te.LJJJ(i, i2, this.a, listSubList);
                                    return;
                                }
                                return;
                            }
                            C20101313eC.LIZ("PMOperate_SM", " insert action, index is out of bounds");
                            return;
                        }
                    }
                    C20101313eC.LIZ("PMOperate_SM", "onInserted mediaListDiffer not find !!!!");
                }
            });
            ((CopyOnWriteArrayList) c1830090xcC.LIZJ).add(new InterfaceC1830080xcB() { // from class: X.13MJ
                @Override // X.InterfaceC1830080xcB
                public final void LIZ(List list, List list2) {
                    C13TB c13tb2 = c13tb;
                    c13tb2.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCurrentListChanged ,curScene = ");
                    sb.append(c13tb2.LIZJ);
                    C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
                    if (list != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("previousList======================size = ");
                        sb2.append(list.size());
                        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb2));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) it.next();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("previousList ,sourceId = ");
                            sb3.append(simVideoUrlModel.getSourceId());
                            sb3.append(", des = ");
                            sb3.append(simVideoUrlModel.getDes());
                            C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb3));
                        }
                    }
                    if (list2 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("currentList======================size = ");
                        sb4.append(list2.size());
                        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb4));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            SimVideoUrlModel simVideoUrlModel2 = (SimVideoUrlModel) it2.next();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("currentList ,sourceId = ");
                            sb5.append(simVideoUrlModel2.getSourceId());
                            sb5.append(", des = ");
                            sb5.append(simVideoUrlModel2.getDes());
                            C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb5));
                        }
                    }
                }
            });
            ((ConcurrentHashMap) c13tb.LJI).put(str, c1830090xcC);
        }
        LJJZZI(new ALambdaS78S2100000_40(str, this, str2, 3));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJJLIIL(final String str, final String str2, final String str3) {
        LJJZZI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager$createSceneWithBriefId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createSceneWithBriefId ,sceneId = ");
                sb.append(str);
                sb.append(",briefSceneId = ");
                sb.append(str2);
                C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
                this.LIZLLL.LJJJLIIL(str, str2, str3);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean LJJLIIIJ(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType) {
        return LJI(simVideoUrlModel, j, preloadType, null);
    }

    @Override // X.C13TE
    public final void LJ(String sceneId, int i, int i2) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        LJJZZI(new ALambdaS11S1102000_40(sceneId, i, i2, this, 1));
    }

    @Override // X.C13TE
    public final void LJIL(String sceneId, int i, int i2) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        LJJZZI(new ALambdaS11S1102000_40(sceneId, i, i2, this, 0));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final String LJIIJ(SimVideoUrlModel simVideoUrlModel, String str, String[] strArr) {
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if ((!playerSettingCenter.getCOLD_BOOT_MDL_RUNNABLE_DEGRADE() || Cbof.LJI) && (!playerSettingCenter.getCOLD_BOOT_MDL_RUNNABLE_DEGRADE_PRECISELY() || Cbof.LJI || Cbof.LJ)) {
            if (this.LJ) {
                SimRadar.keyScan("DVideoPreloadManager", "proxyUrl: just call proxyUrl since inited", new Object[0]);
                String strLJIIJ = this.LIZLLL.LJIIJ(simVideoUrlModel, str, strArr);
                if (strLJIIJ == null) {
                    return LJLIIIL(simVideoUrlModel, strArr);
                }
                return strLJIIJ;
            }
            SimRadar.keyScan("DVideoPreloadManager", "proxyUrl but not inited, waiting", new Object[0]);
            LJLIIL(new ALambdaS871S0100000_40(this, 267));
            if (this.LJ) {
                SimRadar.keyScan("DVideoPreloadManager", "proxyUrl after waiting, inited is true, call proxyUrl", new Object[0]);
                String strLJIIJ2 = this.LIZLLL.LJIIJ(simVideoUrlModel, str, strArr);
                if (strLJIIJ2 == null) {
                    return LJLIIIL(simVideoUrlModel, strArr);
                }
                return strLJIIJ2;
            }
            if (PlayerSettingCenter.isProxyUrlNetworkCheck().booleanValue() && !NetworkUtils.isNetworkAvailableFast(C20059413Tx.LIZ)) {
                SimRadar.keyScan("DVideoPreloadManager", "proxyUrl after waiting, inited is false but network is not available, just waiting", new Object[0]);
                LJLIIL(new ALambdaS871S0100000_40(this, 268));
                String strLJIIJ3 = this.LIZLLL.LJIIJ(simVideoUrlModel, str, strArr);
                if (strLJIIJ3 == null) {
                    return LJLIIIL(simVideoUrlModel, strArr);
                }
                return strLJIIJ3;
            }
            SimRadar.keyScan("DVideoPreloadManager", "proxyUrl after waiting, inited is false and network is available, getFallbackUrl", new Object[0]);
            return LJLI(simVideoUrlModel, strArr);
        }
        if (strArr != null && strArr.length != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cold boot mdl degrade: return raw url ");
            sb.append(strArr[0]);
            SimRadar.keyScan("CBOF", StringBuilderCache.release(sb), new Object[0]);
            return LJLI(simVideoUrlModel, strArr);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJIJL(String str, boolean z, boolean z2, List list) {
        LJJZZI(new ALambdaS3S1220000_40(str, (String) list, (List<SimVideoUrlModel>) z, (boolean) this, (DVideoPreloadManager) z2, false));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJJLIIIJLLLLLLLZ(C13SD c13sd, boolean z, boolean z2, String str) {
        LJJZZI(new ALambdaS3S1220000_40(c13sd, str, z, this, z2, 1));
    }

    @Override // X.C13TE
    public final void LJJJ(int i, int i2, String sceneId, List mediaList) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        LJJZZI(new ALambdaS3S1202000_40(sceneId, (String) mediaList, (List<? extends SimVideoUrlModel>) i, i2, (int) this, (DVideoPreloadManager) 1));
    }

    @Override // X.C13TE
    public final void LJJLI(String sceneId, boolean z, boolean z2, List mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        LJJZZI(new ALambdaS3S1220000_40(sceneId, (String) mediaList, (List<SimVideoUrlModel>) z, (boolean) this, (DVideoPreloadManager) z2, true));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean LJI(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig) {
        if (!PlayerKitUtils.LIZIZ(simVideoUrlModel) && (!PlayerSettingCenter.isEnableCallPreloadByViewModel().booleanValue() || simVideoUrlModel == null || !simVideoUrlModel.hasValidDash())) {
            return false;
        }
        LJJZZI(new ALambdaS16S0400100_40(j, this, simVideoUrlModel, preloadType, taskConfig, 1));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final boolean LJJLIIIJILLIZJL(final SimVideoUrlModel simVideoUrlModel, final long j, final PreloadType preloadType, final InterfaceC20069313Xs interfaceC20069313Xs) {
        final IPreloader.TaskConfig taskConfig = null;
        if (!PlayerKitUtils.LIZIZ(simVideoUrlModel) && (!PlayerSettingCenter.isEnableCallPreloadByViewModel().booleanValue() || simVideoUrlModel == null || !simVideoUrlModel.hasValidDash())) {
            return false;
        }
        LJJZZI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager$preload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String uri;
                if (this.LIZLLL.LJJJZ(simVideoUrlModel, Math.max(j, 0L), preloadType, taskConfig, interfaceC20069313Xs)) {
                    ConcurrentHashMap<String, Long> concurrentHashMap = this.LJFF;
                    SimVideoUrlModel simVideoUrlModel2 = simVideoUrlModel;
                    if (simVideoUrlModel2 == null || (uri = simVideoUrlModel2.getUri()) == null) {
                        uri = "";
                    }
                    concurrentHashMap.put(uri, 0L);
                }
                return Unit.INSTANCE;
            }
        });
        return true;
    }

    public final void LJJZ(String str, boolean z, boolean z2, List list) {
        Integer numValueOf = null;
        if (PlayerSettingCenter.getSyncMediaConfig().LJFF() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMediasInternal to SC ,sceneId = ");
            sb.append(str);
            sb.append(",mediaList = ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            sb.append(numValueOf);
            sb.append(" , reset = ");
            sb.append(z);
            C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
            this.LIZLLL.LJJIJL(str, z, z2, list);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addMediasInternal to SM ,sceneId = ");
        sb2.append(str);
        sb2.append(",mediaList = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf);
        sb2.append(" , reset = ");
        sb2.append(z);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb2));
        C1232350i46.LIZ.LIZ(str, list, z);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager
    public final void LJIIL(final SimVideoUrlModel simVideoUrlModel, final String str, final boolean z, final boolean z2, final C13T6 c13t6) {
        LJJZZI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager$copyCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZLLL.LJIIL(simVideoUrlModel, str, z, z2, c13t6);
                return Unit.INSTANCE;
            }
        });
    }
}
