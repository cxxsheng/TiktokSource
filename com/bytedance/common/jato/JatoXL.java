package com.bytedance.common.jato;

import X.C1268490j0O;
import X.C1ECT;
import X.C1ECV;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.View;
import com.bytedance.common.jato.adrenalin.Adrenalin;
import com.bytedance.common.jato.boost.AccessFlagOpt;
import com.bytedance.common.jato.boost.AssetManagerOpt;
import com.bytedance.common.jato.boost.AtraceOpt;
import com.bytedance.common.jato.boost.ClassMethodAndFieldPreload;
import com.bytedance.common.jato.boost.CpusetManager;
import com.bytedance.common.jato.boost.DexCacheExpandOpt;
import com.bytedance.common.jato.boost.GCThreadOpt;
import com.bytedance.common.jato.boost.ModifyVsyncRate;
import com.bytedance.common.jato.boost.MtkDispatcherOpt;
import com.bytedance.common.jato.boost.MutexOpt;
import com.bytedance.common.jato.boost.NonMovingSpaceOpt;
import com.bytedance.common.jato.boost.PostStartupMethodOpt;
import com.bytedance.common.jato.boost.PrePageFaultOpt;
import com.bytedance.common.jato.boost.SeempLogOpt;
import com.bytedance.common.jato.boost.SignalStackOpt;
import com.bytedance.common.jato.boost.SqliteOpt;
import com.bytedance.common.jato.boost.TextureOpt;
import com.bytedance.common.jato.boost.WaitingForGCBoost;
import com.bytedance.common.jato.boost.hardware.BoostFramework;
import com.bytedance.common.jato.boost.sched.AbsPriorityManager;
import com.bytedance.common.jato.boost.sched.ThreadPrioProtector;
import com.bytedance.common.jato.dex.DexTypeLookupTableOpt;
import com.bytedance.common.jato.dex.VerifierModeSwitch;
import com.bytedance.common.jato.fastnative.FastNative;
import com.bytedance.common.jato.gfx.BufferBarrier;
import com.bytedance.common.jato.gfx.GLESInitBoost;
import com.bytedance.common.jato.gfx.GraphicsUtil;
import com.bytedance.common.jato.gfx.PositionUpdateProxy;
import com.bytedance.common.jato.gfx.RenderThreadAsyncOpt;
import com.bytedance.common.jato.gfx.RenderThreadOpt;
import com.bytedance.common.jato.gfx.RenderThreadUnblockOpt;
import com.bytedance.common.jato.gfx.TextureViewUtil;
import com.bytedance.common.jato.interpreter.InterpreterBridge;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.jato.jit.JitBuildGraphOpt;
import com.bytedance.common.jato.jit.JitCodeCacheOpt;
import com.bytedance.common.jato.jit.JitNterpHotnessOpt;
import com.bytedance.common.jato.jit.JitOptions;
import com.bytedance.common.jato.jit.JitPassesOpt;
import com.bytedance.common.jato.lock.LockMaxSpinsOpt;
import com.bytedance.common.jato.logcut.LogCut;
import com.bytedance.common.jato.memory.BufferQueueExpand;
import com.bytedance.common.jato.memory.GcVisitReferenceOpt;
import com.bytedance.common.jato.memory.MadviseFreeOpt;
import com.bytedance.common.jato.memory.MallocOpt;
import com.bytedance.common.jato.memory.WeakRefOpt;
import com.bytedance.common.jato.memory.YoungGcOpt;
import com.bytedance.common.jato.memory.gcblocker.GcBlockerManager;
import com.bytedance.common.jato.power.PowerModelBoost;
import com.bytedance.common.jato.scheduler.JatoScheduler;
import com.bytedance.common.jato.shrinker.MemTrim;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.common.jato.threads.ThreadSuspendTimeout;
import com.bytedance.common.jato.util.JNIHook;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.ss.android.ugc.aweme.lancet.pad.PadBoostSetting;
import com.ss.android.ugc.aweme.legoImp.task.MemOptTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes49.dex */
public class JatoXL {
    public static volatile boolean isInited;
    public static Adrenalin sAdrenalin;
    public static JatoXLConfig sConfig;
    public static int sGcBlockerVersion;

    public static void releaseBoost() {
        com_bytedance_common_jato_JatoXL_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_releaseBoost();
    }

    public static void tryCpuBoost(long j) {
        com_bytedance_common_jato_JatoXL_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryCpuBoostXL(j);
    }

    public static void tryGpuBoost(long j) {
        com_bytedance_common_jato_JatoXL_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryGpuBoostXL(j);
    }

    public static void bindBigCore() {
        CpusetManager.bindBigCore();
    }

    public static void bindLittleCore() {
        CpusetManager.bindLittleCore();
    }

    public static Adrenalin getAdrenalin() {
        return sAdrenalin;
    }

    public static void optimizeRenderNodeMemory() {
        GraphicsUtil.optimizeRenderNodeMemory();
    }

    public static void resetCoreBind() {
        CpusetManager.resetCoreBind();
    }

    public static void resetPriority() {
        AbsPriorityManager.resetPriority();
    }

    public static void optimizeJemallocTcache() {
        optimizeJemallocTcache(true);
    }

    public static void shrinkVM() {
        shrinkVM(512, 2048);
    }

    public static boolean checkPauseDrawInit() {
        if (isInited()) {
            return RenderThreadAsyncOpt.checkPauseDrawInit();
        }
        return false;
    }

    public static void com_bytedance_common_jato_JatoXL_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_releaseBoost() {
        C1268490j0O.LIZ.getClass();
        com_bytedance_common_jato_JatoXL__releaseBoost$___twin___();
    }

    public static synchronized JatoXLConfig getConfig() {
        return sConfig;
    }

    public static void lightJitBlockStart() {
        if (isInited()) {
            JitBlock.lightJitBlockStart();
        }
    }

    public static void lightJitBlockStop() {
        if (isInited()) {
            JitBlock.lightJitBlockStop();
        }
    }

    public static void logCutStart() {
        if (isInited()) {
            LogCut.logCutStart();
        }
    }

    public static void logCutStop() {
        if (isInited()) {
            LogCut.logCutStop();
        }
    }

    public static boolean mtkDispatcherOpt() {
        if (isInited()) {
            return MtkDispatcherOpt.opt();
        }
        return false;
    }

    public static void assetManagerOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.60
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AssetManagerOpt.cacheReference();
                }
            });
        }
    }

    public static void atraceOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.73
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AtraceOpt.paletteTraceEnabledOpt();
                }
            });
        }
    }

    public static void cacheStringPoolOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.61
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AssetManagerOpt.cacheStringPool();
                }
            });
        }
    }

    public static void chaOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.23
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InterpreterBridge.chaOpt();
                }
            });
        }
    }

    public static void checkNativeForTest() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.33
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.checkNativeForTest();
                }
            });
        }
    }

    public static void classMethodAndFieldPreloadpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.74
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ClassMethodAndFieldPreload.optimize();
                }
            });
        }
    }

    public static void com_bytedance_common_jato_JatoXL__releaseBoost$___twin___() {
        BoostFramework boostFramework;
        if (isInited() && sConfig.mExecuteService != null && (boostFramework = BoostFramework.getInstance()) != null) {
            boostFramework.release();
        }
    }

    public static void disableAccessFlagOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.85
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AccessFlagOpt.disable();
                }
            });
        }
    }

    public static void disableClassVerify() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.12
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VerifierModeSwitch.init(JatoXL.sConfig.mContext);
                    VerifierModeSwitch.disableVerifier();
                }
            });
        }
    }

    public static void doGcVisitReferenceOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.52
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GcVisitReferenceOpt.doGcVisitReferenceOpt();
                }
            });
        }
    }

    public static void enableAccessFlagOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.84
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AccessFlagOpt.enable();
                }
            });
        }
    }

    public static void enableClassVerify() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.13
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VerifierModeSwitch.enableVerifier();
                }
            });
        }
    }

    public static void enableGpuResourceCleanup() {
        ExecutorService executorService;
        int i = Build.VERSION.SDK_INT;
        if (i <= 30 && i >= 28 && isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.53
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GraphicsUtil.enableGpuResourceCleanup();
                }
            });
        }
    }

    public static void ignoreSeempLogPrintln() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.58
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SeempLogOpt.ignorePrintln(false);
                }
            });
        }
    }

    public static void initInterpreterBridge() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.22
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InterpreterBridge.initInterpreterBridge();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean isInited() {
        /*
            java.lang.Class<com.bytedance.common.jato.JatoXL> r1 = com.bytedance.common.jato.JatoXL.class
            monitor-enter(r1)
            boolean r0 = com.bytedance.common.jato.JatoXL.isInited     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            com.bytedance.common.jato.JatoXLConfig r0 = com.bytedance.common.jato.JatoXL.sConfig     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.JatoXL.isInited():boolean");
    }

    public static void keepBuffers() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.18
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BufferBarrier.init();
                    BufferBarrier.keepBuffers();
                }
            });
        }
    }

    public static void lookupOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.70
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    DexTypeLookupTableOpt.lookupOpt();
                }
            });
        }
    }

    public static void munlockInBackground() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.43
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PrePageFaultOpt.munlockInBackground();
                }
            });
        }
    }

    public static void nonMovingSpaceMprotectOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.71
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    NonMovingSpaceOpt.mprotectOpt();
                }
            });
        }
    }

    public static void nterpGetShortyOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.24
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InterpreterBridge.nterpGetShortyOpt();
                }
            });
        }
    }

    public static void optTextureBufferQueue() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.20
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TextureOpt.unblockJNISurfaceTexture();
                }
            });
        }
    }

    public static void pinImagesOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.28
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.pinImagesOpt(10);
                }
            });
        }
    }

    public static void releaseBuffers() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.19
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BufferBarrier.releaseBuffers();
                }
            });
        }
    }

    public static void replaceMadviseDontNeedToFree() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.45
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MadviseFreeOpt.replaceDontNeedToFree();
                }
            });
        }
    }

    public static void reportFrameOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.32
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.reportFrameOpt();
                }
            });
        }
    }

    public static void resetRenderThread() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AbsPriorityManager.resetRenderThread();
                }
            });
        }
    }

    public static void shrinkWebviewNative() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Shrinker.getInstance().shrinkWebviewNative();
                }
            });
        }
    }

    public static void signalStackOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.72
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SignalStackOpt.signalStackOpt();
                }
            });
        }
    }

    public static void ssaRedundantPhiEliminationOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.80
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JitBuildGraphOpt.ssaRedundantPhiEliminationOpt();
                }
            });
        }
    }

    public static void trimDexMap() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.17
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MemTrim.trimVdex();
                }
            });
        }
    }

    public static void unboostWaitForGC() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.82
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WaitingForGCBoost.unboost();
                }
            });
        }
    }

    public static void unixFileControlOpt() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.75
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SqliteOpt.unixFileControlOpt();
                }
            });
        }
    }

    public static void weakRefReduceBlock() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.48
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WeakRefOpt.reduceBlock();
                }
            });
        }
    }

    public static void weakRefRepalceDisableCheckpointWithSTW() {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.49
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WeakRefOpt.repalceDisableCheckpointWithSTW();
                }
            });
        }
    }

    public static void initInternal() {
        JNIHook.init();
        JatoXLConfig jatoXLConfig = sConfig;
        if (jatoXLConfig.isEnabledCpuSetFeature) {
            jatoXLConfig.mExecuteService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CpusetManager.init();
                }
            });
        }
        JatoXLConfig jatoXLConfig2 = sConfig;
        if (jatoXLConfig2.mUseJitBlock) {
            JatoListener jatoListener = jatoXLConfig2.mMonitor;
            if (jatoListener != null) {
                JitBlock.setMonitor(jatoListener);
            }
            JitBlock.initJitBlock(sConfig.mIsAddref);
            long j = sConfig.mBlockInterval;
            if (j > 0) {
                JitBlock.setInterval(j);
            }
            int i = sConfig.mPriority;
            if (i != -1) {
                JitBlock.setPriority(i);
            }
            JitBlock.lightJitBlockStart();
        }
        JatoXLConfig jatoXLConfig3 = sConfig;
        if (jatoXLConfig3.mUseLogCut) {
            JatoListener jatoListener2 = jatoXLConfig3.mMonitor;
            if (jatoListener2 != null) {
                LogCut.setMonitor(jatoListener2);
            }
            LogCut.initLogCut(sConfig.mLogCutType);
        }
        JatoXLConfig jatoXLConfig4 = sConfig;
        if (jatoXLConfig4.mUseInterpreterBridge) {
            jatoXLConfig4.mExecuteService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InterpreterBridge.initInterpreterBridge();
                }
            });
        }
        AbsPriorityManager.setVersion(sConfig.mPrioVersion);
        sConfig.mExecuteService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JatoXLConfig jatoXLConfig5 = JatoXL.sConfig;
                AbsPriorityManager.init(jatoXLConfig5.mResetForNewThread, jatoXLConfig5.mEnabledThreadPrioProtect);
            }
        });
    }

    public static void setEnabledThreadPrioProtect(boolean z) {
        ThreadPrioProtector.setPrioProtectEnabled(z);
    }

    public static void switchGcBlockerVersion(int i) {
        sGcBlockerVersion = i;
    }

    public static void bindBigCore(int i) {
        CpusetManager.bindBigCore(i);
    }

    public static void bindLittleCore(int i) {
        CpusetManager.bindLittleCore(i);
    }

    public static void resetCoreBind(int i) {
        CpusetManager.resetCoreBind(i);
    }

    public static void resetPriority(int i) {
        AbsPriorityManager.resetPriority(i);
    }

    public static void setPriority(int i) {
        AbsPriorityManager.setPriority(i);
    }

    public static void drawOnceWhenPaused(View view) {
        if (isInited()) {
            RenderThreadAsyncOpt.drawOnceWhenPaused(view);
        }
    }

    public static boolean initVsyncRate(Choreographer choreographer) {
        if (isInited()) {
            return ModifyVsyncRate.init(choreographer);
        }
        return false;
    }

    public static void requestBlockGc(long j) {
        if (sGcBlockerVersion != 2) {
            requestBlockGcV2(j);
        }
    }

    public static void setDisableGcBlocker(boolean z) {
        if (isInited()) {
            GcBlockerManager.getInstance().setDisabled(z);
        }
    }

    public static void setMaxGcBlockDuration(int i) {
        if (isInited()) {
            GcBlockerManager.getInstance().setMaxGcBlockDuration(i);
        }
    }

    public static int setVsyncFrameRate(int i) {
        if (isInited()) {
            return ModifyVsyncRate.setVsyncFps(i);
        }
        return -1;
    }

    public static int setVsyncRate(int i) {
        if (isInited()) {
            return ModifyVsyncRate.setRate(i);
        }
        return -1;
    }

    public static void startBlockGc(String str) {
        if (sGcBlockerVersion != 2) {
            startBlockGcV2(str);
        }
    }

    public static void stopBlockGc(String str) {
        if (sGcBlockerVersion != 2) {
            stopBlockGcV2(str);
        }
    }

    public static void addDrawOpOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.36
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.addDrawOpOpt(i);
                }
            });
        }
    }

    public static void boostGLESInit(final boolean z) {
        if (!isInited() || sConfig.mExecuteService == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        sConfig.mExecuteService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.27
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLESInitBoost.init(z);
            }
        });
    }

    public static void boostWaitForGC(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.81
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WaitingForGCBoost.boost(i);
                }
            });
        }
    }

    public static void com_bytedance_common_jato_JatoXL__tryCpuBoost$___twin___(final long j) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BoostFramework boostFramework = BoostFramework.getInstance();
                    if (boostFramework != null) {
                        boostFramework.tryCpuBoost(j);
                    }
                }
            });
        }
    }

    public static void com_bytedance_common_jato_JatoXL__tryGpuBoost$___twin___(final long j) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.11
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BoostFramework boostFramework = BoostFramework.getInstance();
                    if (boostFramework != null) {
                        boostFramework.tryGpuBoost(j);
                    }
                }
            });
        }
    }

    public static void com_bytedance_common_jato_JatoXL_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryGpuBoostXL(long j) {
        C1268490j0O.LIZ.getClass();
        com_bytedance_common_jato_JatoXL__tryGpuBoost$___twin___((long) (j * PadBoostSetting.INSTANCE.getConfig().getGpuFactor()));
    }

    public static void doCodecInputBufferQueueExpandOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.54
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BufferQueueExpand.doCodecInputBufferQueueExpandOpt(i);
                }
            });
        }
    }

    public static void doYoungGcOpt(final double d) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.50
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    YoungGcOpt.doYoungGcOpt(d);
                }
            });
        }
    }

    public static void drawPathOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.35
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.drawPathOpt(i);
                }
            });
        }
    }

    public static void enablePowerModeBoost(final Application application) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.83
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PowerModelBoost.initNewActivitys(application);
                }
            });
        }
    }

    public static void enlargeProfileOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.79
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PostStartupMethodOpt.enlargeProfileOpt(i);
                }
            });
        }
    }

    public static void exclusiveLockSpinOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.77
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MutexOpt.exclusiveLockSpinOpt(i);
                }
            });
        }
    }

    public static void gcStwThreadBoost(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.76
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GCThreadOpt.getInstance().increaseGCThreadPrio(Build.VERSION.SDK_INT, i);
                }
            });
        }
    }

    public static void initAdrenalin(final Application application) {
        ExecutorService executorService;
        if (sAdrenalin == null && isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.21
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BoostFramework.getInstanceOrCreate(application, JatoXL.sConfig.mMonitor);
                    Adrenalin.Builder builderNewBuilder = Adrenalin.newBuilder();
                    builderNewBuilder.setApplication(application);
                    builderNewBuilder.setMinThreshold(Adrenalin.AdrenalinConfig.sMinThreshold);
                    builderNewBuilder.setMaxThreshold(Adrenalin.AdrenalinConfig.sMaxThreshold);
                    builderNewBuilder.setDeadThreshold(Adrenalin.AdrenalinConfig.sDeadThreshold);
                    Adrenalin adrenalinBuild = builderNewBuilder.build();
                    adrenalinBuild.init();
                    JatoXL.sAdrenalin = adrenalinBuild;
                }
            });
        }
    }

    public static void initBoostFramework(final Context context) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BoostFramework.getInstanceOrCreate(context, JatoXL.sConfig.mMonitor);
                }
            });
        }
    }

    public static void initScheduler(final int i) {
        JatoXLConfig jatoXLConfig;
        ExecutorService executorService;
        if (isInited() && (executorService = (jatoXLConfig = sConfig).mExecuteService) != null && jatoXLConfig.mContext != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JatoScheduler.getInstance().init(JatoXL.sConfig.mContext, i);
                }
            });
        }
    }

    public static void mlockCodeItem(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.42
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PrePageFaultOpt.mlockCodeItem(i);
                }
            });
        }
    }

    public static void optimizeJemallocTcache(final boolean z) {
        ExecutorService executorService;
        int i = Build.VERSION.SDK_INT;
        if (i <= 34 && i >= 29 && isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.62
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MallocOpt.optJeTcache(z);
                }
            });
        }
    }

    public static void optimizeScudomallocTSD(final int i) {
        ExecutorService executorService;
        if (Build.VERSION.SDK_INT >= 30 && isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.63
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MallocOpt.optScuTsd(i);
                }
            });
        }
    }

    public static void pauseAllActivity(final Application application) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.69
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadAsyncOpt.pauseAllActivity(application, true);
                }
            });
        }
    }

    public static void proxyRenderNodePositionUpdate(PositionUpdateProxy.PositionUpdateListener positionUpdateListener) {
        if (isInited() && sConfig.mExecuteService != null) {
            PositionUpdateProxy.setGlobalPositionUpdateListener(positionUpdateListener);
            sConfig.mExecuteService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.30
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.enablePositionUpdateProxy();
                }
            });
        }
    }

    public static void reclaimCodeItem(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.41
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PrePageFaultOpt.reclaimCodeItem(i);
                }
            });
        }
    }

    public static void requestBlockGcV2(final long j) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.14
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GcBlockerManager.getInstance().requestBlockGc(j);
                }
            });
        }
    }

    public static void resourceCacheOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.34
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.resourceCacheOpt(i);
                }
            });
        }
    }

    public static void setEnableFrameCallbackOpt(final boolean z) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.66
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.setEnableFrameCallbackOpt(z);
                }
            });
        }
    }

    public static void setJitPasses(final String[] strArr) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.56
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JitPassesOpt.setPasses(strArr);
                }
            });
        }
    }

    public static void setLockMaxSpinsAsync(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.26
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LockMaxSpinsOpt.setLockMaxSpins(i);
                }
            });
        }
    }

    public static void setMaxHeapLimit(int i) {
        if (isInited()) {
            GcBlockerManager.getInstance().setHeapLimit(getConfig().isLargeHeapApp(), i);
        }
    }

    public static void setNterpJitHotnessCount(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.57
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JitNterpHotnessOpt.setJitHotness(i);
                }
            });
        }
    }

    public static void setThreadSuspendTimeoutInSeconds(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.39
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ThreadSuspendTimeout.setSuspendTimeoutInSeconds(i);
                }
            });
        }
    }

    public static void startBlockGcV2(final String str) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.15
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GcBlockerManager.getInstance().startBlockGc(str);
                }
            });
        }
    }

    public static void stopBlockGcV2(final String str) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.16
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GcBlockerManager.getInstance().stopBlockGc(str);
                }
            });
        }
    }

    public static void unblockRenderThreadTask(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.55
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadUnblockOpt.unblockTask(i);
                }
            });
        }
    }

    public static void writeProfileOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.78
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PostStartupMethodOpt.writeProfileOpt(i);
                }
            });
        }
    }

    public static void dexCacheExpand(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.46
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    DexCacheExpandOpt.expand(i);
                }
            });
        }
    }

    public static void ignoreSeempLogPrintln(final boolean z) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.59
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SeempLogOpt.ignorePrintln(z);
                }
            });
        }
    }

    public static synchronized boolean init(JatoXLConfig jatoXLConfig) {
        if (isInited) {
            return true;
        }
        if (jatoXLConfig == null) {
            return false;
        }
        if (!JatoNativeLoader.loadLibrary()) {
            return false;
        }
        sConfig = jatoXLConfig;
        isInited = true;
        initInternal();
        return true;
    }

    public static void pinImagesOpt(final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.29
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.pinImagesOpt(i);
                }
            });
        }
    }

    public static void com_bytedance_common_jato_JatoXL_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_tryCpuBoostXL(long j) {
        C1ECV c1ecv;
        C1268490j0O.LIZ.getClass();
        long cpuFactor = (long) (j * PadBoostSetting.INSTANCE.getConfig().getCpuFactor());
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 256) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, (int) cpuFactor);
        }
        C1ECT c1ect = (C1ECT) ABManager.getInstance().getValueSafely(true, "douyin_qualcom_native_perflock_extend_ab", 31744, C1ECT.class, null);
        if (c1ect != null && c1ect.LIZ && c1ect.LIZLLL) {
            MemOptTask.LIZLLL((int) cpuFactor, null);
        }
        com_bytedance_common_jato_JatoXL__tryCpuBoost$___twin___(cpuFactor);
    }

    public static void optimizeSurfaceHandler(TextureView textureView, boolean z) {
        TextureViewUtil.optimizeHandler(textureView, z);
    }

    public static void setPriority(int i, int i2) {
        AbsPriorityManager.setPriority(i, i2);
    }

    public static boolean pauseDraw(View view, boolean z) {
        if (isInited()) {
            return RenderThreadAsyncOpt.pauseDraw(view, z);
        }
        return false;
    }

    public static void boostRenderThread(final Application application, final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null && application != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AbsPriorityManager.promoteRenderThread(application, JatoXL.sConfig.mExecuteService, i);
                }
            });
        }
    }

    public static void optGCForJemallocTcache(final int i, final int i2) {
        ExecutorService executorService;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 <= 34 && i3 >= 29 && isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.64
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MallocOpt.optTcacheGC(i, i2);
                }
            });
        }
    }

    public static void prePageFault(final int i, final int i2) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.40
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PrePageFaultOpt.prePageFault(i, i2);
                }
            });
        }
    }

    public static void setAsyncDraw(final boolean z, final int i) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.65
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadAsyncOpt.init(i);
                    RenderThreadAsyncOpt.asyncDraw(z);
                }
            });
        }
    }

    public static void shrinkVM(final int i, final int i2) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Shrinker.getInstance().doShrink(i, i2);
                }
            });
        }
    }

    public static void addThreadPrioProtect(int i, int i2, int i3) {
        ThreadPrioProtector.addThreadPrioProtect(i, i2, i3);
    }

    public static void doJitCodecacheOpt(final Context context, final String str, final long j) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.51
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JitOptions.setCompilerOptionsDebugInfoExplicit(false);
                    JitCodeCacheOpt.enable(context, str, j);
                }
            });
        }
    }

    public static void reclaimPluginCodeItem(final int i, final String str, final ClassLoader classLoader) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.44
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PrePageFaultOpt.reclaimPluginCodeItem(i, str, classLoader);
                }
            });
        }
    }

    public static void setJitCompilerOptions(final int i, final boolean z, final boolean z2) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.38
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (z2) {
                        JitOptions.compilerOptionsSupport14();
                    }
                    JitOptions.setCompilerOptionsExplicit(i, z);
                }
            });
        }
    }

    public static void skipDelayDraw(final float f, final float f2, final float f3) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.67
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadAsyncOpt.skipDelayDraw(f, f2, f3);
                }
            });
        }
    }

    public static void skipDrawWhenBusy(final int i, final int i2, final int i3) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.68
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadAsyncOpt.skipDrawWhenBusy(i, i2, i3);
                }
            });
        }
    }

    public static void dexCacheExpand(final int i, final int i2, final int i3, final int i4) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.47
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    DexCacheExpandOpt.expand(i, i2, i3, i4);
                }
            });
        }
    }

    public static void prepareTreeOpt(final int i, final boolean z, final boolean z2, final boolean z3) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.31
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderThreadOpt.prepareTreeOpt(i, z, z2, z3);
                }
            });
        }
    }

    public static void setFastNative(final String[] strArr, final String[] strArr2, final String[] strArr3, boolean z) {
        if (!isInited()) {
            return;
        }
        if (z) {
            ExecutorService executorService = sConfig.mExecuteService;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.25
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        FastNative.nativeModifyFastNativeAsync(strArr, strArr2, strArr3, false);
                    }
                });
                return;
            }
            return;
        }
        FastNative.nativeModifyFastNativeSync(strArr, strArr2, strArr3, false);
    }

    public static void setJitOptions(final int i, final int i2, final int i3, final int i4, final int i5) {
        ExecutorService executorService;
        if (isInited() && (executorService = sConfig.mExecuteService) != null) {
            executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoXL.37
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JitOptions.setCompileThreshold(i, i2, i3, i4, i5);
                }
            });
        }
    }
}
