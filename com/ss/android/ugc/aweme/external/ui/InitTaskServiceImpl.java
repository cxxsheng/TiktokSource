package com.ss.android.ugc.aweme.external.ui;

import X.AbstractC2313591FaU;
import X.AbstractC2313901Faz;
import X.C0RK6;
import X.C1AOH;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C530450KkS;
import X.C698830RMo;
import X.C704300RdB;
import X.InterfaceC2221041Bpb;
import X.InterfaceC698820RMn;
import android.app.Application;
import androidx.core.view.MotionEventCompat;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoimpl.task.CleanEffectsTask;
import com.ss.android.ugc.aweme.legoimpl.task.DCPreloadEffectTask;
import com.ss.android.ugc.aweme.legoimpl.task.TCPreFetchEffectTask;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader;
import com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile;
import com.ss.android.ugc.aweme.requesttask.idle.AVCameraInitManager;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.scan.base.PreloadActionTag;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.aweme.storage.constants.StorageType;
import com.ss.android.ugc.aweme.storage.impl.AVKtvStorage;
import com.ss.android.ugc.aweme.storage.impl.AVRemoteConfigStorage;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class InitTaskServiceImpl implements IInitTaskService {
    public static void LIZ() {
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final LegoTask mainCleanEffectsTask() {
        LIZ();
        return new CleanEffectsTask();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final List<InterfaceC2221041Bpb> getAVStorageList() {
        LIZ();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC2313591FaU() { // from class: X.1FZY
            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
            }

            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "draft";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.DRAFT;
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C2268221DjV.LIZ().LJJIIZ();
                return DraftServiceOld.LIZ.LJIILL();
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sLegacyDraftDir = C1FEY.LIZJ;
                Intrinsics.checkNotNullExpressionValue(sLegacyDraftDir, "sLegacyDraftDir");
                return fileProvider.getFile(sLegacyDraftDir);
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fap
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "effect";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJIIIIZZ() {
                super.LJIIIIZZ();
                C1894340zHp.LIZ(true);
                EffectDownloadedMemoryCache.LIZ.clear();
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                return fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "effect");
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                Set<String> setLIZIZ = C409760FvH.LIZ;
                if (setLIZIZ != null && !setLIZIZ.isEmpty()) {
                    setLIZIZ.addAll(C751650TTs.LIZIZ());
                } else {
                    setLIZIZ = C751650TTs.LIZIZ();
                }
                C426950Ghu c426950Ghu = new C426950Ghu(setLIZIZ, null, 2);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                ((Keva) StickerBindMusicKeva.LIZ.getValue()).clear();
                if (!LIZIZ().exists()) {
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                CreativeMonitorExperiment.LJII("manual_effect_storage_clean", AFLambdaS367S0000000_13.get$arr$(203));
                Set<String> setLIZIZ = C409760FvH.LIZ;
                if (setLIZIZ != null && !setLIZIZ.isEmpty()) {
                    setLIZIZ.addAll(C751650TTs.LIZIZ());
                } else {
                    setLIZIZ = C751650TTs.LIZIZ();
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(setLIZIZ, null, ToolRecordUnifyDeleteEffectFile.LIZ(1), null, 10);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true ^ ToolRecordUnifyDeleteEffectFile.LIZ(1));
                c2313961Fb5.LIZIZ();
                CreativeMonitorExperiment.LJII("manual_effect_storage_clean", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.storage.impl.AVEffectStorage$doClean$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("status", "end");
                        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                        return Unit.INSTANCE;
                    }
                });
                Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                C0SK6.LIZ().getClass();
                AudioEffectManager.LIZJ.getValue().LIZ.trimToSize(-1);
            }

            @Override // X.AbstractC2313591FaU
            public final void LJI(boolean z) {
                super.LJI(z);
                C1894340zHp.LIZ(false);
            }
        }, new AbstractC2313591FaU() { // from class: X.1Far
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "effectmodel";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJIIIIZZ() {
                super.LJIIIIZZ();
                C1894340zHp.LIZ(true);
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                return fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "effectmodel");
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                if (!LIZIZ().exists()) {
                    return;
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), null, ToolRecordUnifyDeleteEffectFile.LIZ(1), CacheType.Algorithm, 2);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), !ToolRecordUnifyDeleteEffectFile.LIZ(1));
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJI(boolean z) {
                super.LJI(z);
                C1894340zHp.LIZ(false);
                ((ArrayList) C0TI9.LIZ).clear();
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fas
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "effectpreload";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJIIIIZZ() {
                super.LJIIIIZZ();
                C1894340zHp.LIZ(true);
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                return fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "effectpreload");
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                if (!LIZIZ().exists()) {
                    return;
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), null, false, null, 14);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true);
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJI(boolean z) {
                super.LJI(z);
                C1894340zHp.LIZ(false);
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fan
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "filter";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sFilterDir = C1FEY.LJIILL;
                Intrinsics.checkNotNullExpressionValue(sFilterDir, "sFilterDir");
                return fileProvider.getFile(sFilterDir);
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                Set setLIZIZ = C751650TTs.LIZIZ();
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                File fileLIZLLL = fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "filter");
                C426950Ghu c426950Ghu = new C426950Ghu(setLIZIZ, null, 2);
                if (fileLIZLLL.exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(fileLIZLLL, true);
                }
                long j = c426950Ghu.LIZJ + 0;
                InterfaceC1900670zS2 fileProvider2 = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sFilterDir = C1FEY.LJIILL;
                Intrinsics.checkNotNullExpressionValue(sFilterDir, "sFilterDir");
                File file = fileProvider2.getFile(sFilterDir);
                C426950Ghu c426950Ghu2 = new C426950Ghu(setLIZIZ, null, 2);
                if (file.exists()) {
                    C761360Tn1 c761360Tn12 = new C761360Tn1();
                    c761360Tn12.LIZ(c426950Ghu2);
                    c761360Tn12.LIZIZ(file, true);
                }
                return j + c426950Ghu2.LIZJ + 0;
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                File fileLIZLLL = fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "filter");
                if (fileLIZLLL.exists()) {
                    C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), null, ToolRecordUnifyDeleteEffectFile.LIZ(1), null, 10);
                    c2313961Fb5.LJ = true;
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c2313961Fb5);
                    c761360Tn1.LIZIZ(fileLIZLLL, !ToolRecordUnifyDeleteEffectFile.LIZ(1));
                    c2313961Fb5.LIZIZ();
                }
                if (LIZIZ().exists()) {
                    C2313961Fb5 c2313961Fb52 = new C2313961Fb5(C751650TTs.LIZIZ(), null, ToolRecordUnifyDeleteEffectFile.LIZ(1), null, 10);
                    c2313961Fb52.LJ = true;
                    C761360Tn1 c761360Tn12 = new C761360Tn1();
                    c761360Tn12.LIZ(c2313961Fb52);
                    c761360Tn12.LIZIZ(LIZIZ(), true ^ ToolRecordUnifyDeleteEffectFile.LIZ(1));
                    c2313961Fb52.LIZIZ();
                }
                new C0R7X().LJI(-1);
                C2268221DjV.LIZ().LJIJJLI().setFrontCameraFilter(-1);
                C2268221DjV.LIZ().LJJZZI().LJI().LJII();
                C2268221DjV.LIZ().LJJZZI().LIZJ().LIZIZ();
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fb0
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "person-effect";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                return C2268221DjV.LIZ().LIZ().getFileProvider().getFile(C700600RTj.LJIIJJI());
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                Keva.getRepo("personal_effect").clear();
                C2315281FdD.LJ(C700600RTj.LJIIJJI());
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fau
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "save-photo-effect";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String str = C420520GUd.LIZ;
                File file = new File(C420520GUd.LIZ);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String path = file.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                return C2268221DjV.LIZ().LIZ().getFileProvider().getFile(path);
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                if (!LIZIZ().exists()) {
                    return;
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), null, false, null, 14);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true);
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fav
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "mv-theme";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                return C2268221DjV.LIZ().LIZ().getFileProvider().getFile(C2268221DjV.LIZ().LJLJL().LIZJ().LJIIIIZZ());
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                if (!LIZIZ().exists()) {
                    return;
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), SetsKt__SetsJVMKt.setOf("contact_video"), false, null, 12);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true);
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(C751650TTs.LIZIZ(), null, 2);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }
        }, new AbstractC2313591FaU() { // from class: X.1FaW
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "download_vs_video";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                return LJIIIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                File fileLJIIIZ = LJIIIZ();
                if (fileLJIIIZ.isDirectory()) {
                    File[] fileArrListFiles = fileLJIIIZ.listFiles();
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                    for (File file : fileArrListFiles) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }

            public static File LJIIIZ() {
                C2268221DjV.LIZ().getApplicationService().getClass();
                Application application = ApplicationHolder.getApplication();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(application, "vs_video_offline");
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).getAbsolutePath());
                    sb.append("/vs_video_offline");
                    return new File(StringBuilderCache.release(sb));
                }
                return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                File fileLJIIIZ = LJIIIZ();
                long length = 0;
                if (fileLJIIIZ.isDirectory()) {
                    File[] fileArrListFiles = fileLJIIIZ.listFiles();
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                    for (File file : fileArrListFiles) {
                        length += file.length();
                    }
                }
                return length;
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fam
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "cache";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.CACHE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sCacheDir = C1FEY.LJIILJJIL;
                Intrinsics.checkNotNullExpressionValue(sCacheDir, "sCacheDir");
                return fileProvider.getFile(sCacheDir);
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                Set setLIZIZ = C751650TTs.LIZIZ();
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sCacheDir = C1FEY.LJIILJJIL;
                Intrinsics.checkNotNullExpressionValue(sCacheDir, "sCacheDir");
                File file = fileProvider.getFile(sCacheDir);
                InterfaceC761370Tn2 interfaceC761370Tn2 = new InterfaceC761370Tn2(setLIZIZ) { // from class: X.02Rj
                    public final Set<String> LIZ;

                    {
                        Intrinsics.checkNotNullParameter(setLIZIZ, "prefixWhiteList");
                        this.LIZ = setLIZIZ;
                    }

                    @Override // X.InterfaceC761370Tn2
                    public final void LIZ(File file2, boolean z) {
                        Intrinsics.checkNotNullParameter(file2, "file");
                        if (!z && file2.isFile() && file2.isFile()) {
                            String name = file2.getName();
                            Iterator<T> it = this.LIZ.iterator();
                            int i = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                String path = file2.getPath();
                                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                if (StringsKt__StringsJVMKt.startsWith$default(path, (String) next, false, 2, null)) {
                                    if (i != -1) {
                                        return;
                                    }
                                } else {
                                    i++;
                                }
                            }
                            Intrinsics.checkNotNull(name);
                            if (StringsKt__StringsJVMKt.startsWith$default(name, "download_", false, 2, null)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                        }
                    }
                };
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(interfaceC761370Tn2);
                c761360Tn1.LIZIZ(file, true);
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                long length;
                final Set setLIZIZ = C751650TTs.LIZIZ();
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sCacheDir = C1FEY.LJIILJJIL;
                Intrinsics.checkNotNullExpressionValue(sCacheDir, "sCacheDir");
                File file = fileProvider.getFile(sCacheDir);
                if (file.exists()) {
                    File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.02Qm
                        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
                        
                            r1 = r11.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getName(...)");
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
                        
                            if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r1, "download_", false, 2, null) == false) goto L28;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
                        
                            return true;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
                        
                            return false;
                         */
                        @Override // java.io.FileFilter
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean accept(java.io.File r11) {
                            /*
                                r10 = this;
                                r9 = 1
                                r8 = 0
                                if (r11 == 0) goto L51
                                boolean r0 = r11.exists()
                                if (r0 == 0) goto L51
                                java.lang.String r0 = r11.getName()
                                if (r0 == 0) goto L51
                                java.util.Set<java.lang.String> r0 = r1
                                java.util.Iterator r7 = r0.iterator()
                                r6 = 0
                            L17:
                                boolean r0 = r7.hasNext()
                                r5 = 0
                                r4 = 2
                                r3 = -1
                                if (r0 == 0) goto L3c
                                java.lang.Object r2 = r7.next()
                                if (r6 >= 0) goto L29
                                kotlin.collections.CollectionsKt.throwIndexOverflow()
                            L29:
                                java.lang.String r2 = (java.lang.String) r2
                                java.lang.String r1 = r11.getPath()
                                java.lang.String r0 = "getPath(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r2, r8, r4, r5)
                                if (r0 == 0) goto L4e
                                if (r6 != r3) goto L51
                            L3c:
                                java.lang.String r1 = r11.getName()
                                java.lang.String r0 = "getName(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                java.lang.String r0 = "download_"
                                boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r8, r4, r5)
                                if (r0 == 0) goto L51
                                return r9
                            L4e:
                                int r6 = r6 + 1
                                goto L17
                            L51:
                                r9 = 0
                                return r9
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C628502Qm.accept(java.io.File):boolean");
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                    length = 0;
                    for (File file2 : fileArrListFiles) {
                        length += file2.length();
                    }
                } else {
                    length = 0;
                }
                return length + 0;
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fb3
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "av_image_tpl_res";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String str = C428380GkD.LIZ;
                return new File(C428380GkD.LIZIZ);
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                File fileLIZIZ = LIZIZ();
                if (fileLIZIZ.exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(fileLIZIZ, true);
                }
                return c426950Ghu.LIZJ;
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(null, null, false, null, 15);
                c2313961Fb5.LJ = true;
                File fileLIZIZ = LIZIZ();
                if (fileLIZIZ.exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c2313961Fb5);
                    c761360Tn1.LIZIZ(fileLIZIZ, true);
                }
                c2313961Fb5.LIZIZ();
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fb2
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "av_image_tpl_cache";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.CACHE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String str = C428380GkD.LIZ;
                return new File(C428380GkD.LIZ);
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(null, null, false, null, 15);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true);
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ;
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fay
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "music_stream_res";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String str = C1FEY.LJIL;
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                Intrinsics.checkNotNull(str);
                return fileProvider.getFile(str);
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                if (!LIZIZ().exists()) {
                    return;
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), null, false, null, 14);
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true);
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fb1
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "ve_get_images";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.CACHE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String str = C427850GjM.LIZ;
                return new File(C427850GjM.LIZ);
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                File fileLIZIZ = LIZIZ();
                if (fileLIZIZ.exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(fileLIZIZ, true);
                }
                return c426950Ghu.LIZJ;
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(null, null, false, null, 15);
                c2313961Fb5.LJ = true;
                File fileLIZIZ = LIZIZ();
                if (fileLIZIZ.exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c2313961Fb5);
                    c761360Tn1.LIZIZ(fileLIZIZ, true);
                }
                c2313961Fb5.LIZIZ();
            }
        }, new AbstractC2313901Faz() { // from class: X.1Faf
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "originTextBg";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.AbstractC2313901Faz
            public final boolean LJIIIZ() {
                return ToolRecordUnifyDeleteEffectFile.LIZ(1);
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sOriginTextDir = C1FEY.LJJ;
                Intrinsics.checkNotNullExpressionValue(sOriginTextDir, "sOriginTextDir");
                return fileProvider.getFile(sOriginTextDir);
            }
        }, new AbstractC2313901Faz() { // from class: X.1Fad
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "generic-template-preset";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
                return fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "preset");
            }
        }, new AbstractC2313591FaU() { // from class: X.1Fat
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "effect_ugc";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJIIIIZZ() {
                super.LJIIIIZZ();
                C1894340zHp.LIZIZ().storeBoolean("key_is_effect_ugc_storage_cleaning", true);
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                return C2268221DjV.LIZ().LIZ().getFileProvider().getFile(C2268221DjV.LIZ().LIZ().getFileProvider().LJII("effect_ugc_read_dir"));
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                if (!LIZIZ().exists()) {
                    return;
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), null, false, null, 14);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true);
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ + 0;
            }

            @Override // X.AbstractC2313591FaU
            public final void LJI(boolean z) {
                super.LJI(z);
                C1894340zHp.LIZIZ().storeBoolean("key_is_effect_ugc_storage_cleaning", false);
            }
        });
        ToolsLogUtil.d(C530450KkS.LIZIZ, "ManualCleanDiskDirsExpand.enable");
        listMutableListOf.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2313591FaU[]{new AbstractC2313591FaU() { // from class: X.1Faq
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "font";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sFontDir = C1FEY.LJJIFFI;
                Intrinsics.checkNotNullExpressionValue(sFontDir, "sFontDir");
                return fileProvider.getFile(sFontDir);
            }

            @Override // X.AbstractC2313591FaU
            public final void LIZLLL() {
                C1371380lgL c1371380lgL;
                String str;
                if (!LIZIZ().exists()) {
                    return;
                }
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(C751650TTs.LIZIZ());
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                String str2 = C0T36.LJIIIIZZ().LIZIZ;
                c0t36LJIIIIZZ.getClass();
                Pair pairLJFF = C0T36.LJFF(str2);
                if (pairLJFF != null && (c1371380lgL = (C1371380lgL) pairLJFF.getSecond()) != null && (str = c1371380lgL.LJIIJJI) != null) {
                    mutableSet.add(str);
                }
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(mutableSet, C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ(), ToolRecordUnifyDeleteEffectFile.LIZ(1), null, 8);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(LIZIZ(), true ^ ToolRecordUnifyDeleteEffectFile.LIZ(1));
                c2313961Fb5.LIZIZ();
            }

            @Override // X.AbstractC2313591FaU
            public final long LJII() {
                C1371380lgL c1371380lgL;
                String str;
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(C751650TTs.LIZIZ());
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                String str2 = C0T36.LJIIIIZZ().LIZIZ;
                c0t36LJIIIIZZ.getClass();
                Pair pairLJFF = C0T36.LJFF(str2);
                if (pairLJFF != null && (c1371380lgL = (C1371380lgL) pairLJFF.getSecond()) != null && (str = c1371380lgL.LJIIJJI) != null) {
                    mutableSet.add(str);
                }
                C426950Ghu c426950Ghu = new C426950Ghu(mutableSet, C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ());
                if (LIZIZ().exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                }
                return c426950Ghu.LIZJ;
            }
        }, new AbstractC2313901Faz() { // from class: X.1FaY
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "music";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sMusicDir = C1FEY.LJIIZILJ;
                Intrinsics.checkNotNullExpressionValue(sMusicDir, "sMusicDir");
                return fileProvider.getFile(sMusicDir);
            }
        }, new AbstractC2313901Faz() { // from class: X.1Fae
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "cutSameZip";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sCutSameZipDir = C1FEY.LJJII;
                Intrinsics.checkNotNullExpressionValue(sCutSameZipDir, "sCutSameZipDir");
                return fileProvider.getFile(sCutSameZipDir);
            }
        }, new AbstractC2313901Faz() { // from class: X.1Fab
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "streamEdit";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sStreamEditDir = C1FEY.LJIJJLI;
                Intrinsics.checkNotNullExpressionValue(sStreamEditDir, "sStreamEditDir");
                return fileProvider.getFile(sStreamEditDir);
            }
        }, new AbstractC2313901Faz() { // from class: X.1Fac
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "concat";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String sConcatDir = C1FEY.LJJIII;
                Intrinsics.checkNotNullExpressionValue(sConcatDir, "sConcatDir");
                return fileProvider.getFile(sConcatDir);
            }
        }, new AVKtvStorage(), new AVRemoteConfigStorage()}));
        if (DiskCacheService.LJII().LJFF()) {
            listMutableListOf.add(new AbstractC2313591FaU() { // from class: X.1Fao
                @Override // X.AbstractC2313591FaU
                public final String LJFF() {
                    return "synthetise-video";
                }

                @Override // X.AbstractC2313591FaU
                public final StorageType LJ() {
                    return StorageType.CACHE;
                }

                @Override // X.InterfaceC2221041Bpb
                public final File LIZIZ() {
                    InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                    String sTmpVideoDir = C1FEY.LJIIJJI;
                    Intrinsics.checkNotNullExpressionValue(sTmpVideoDir, "sTmpVideoDir");
                    return fileProvider.getFile(sTmpVideoDir);
                }

                /* JADX WARN: Code restructure failed: missing block: B:33:0x00f3, code lost:
                
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5);
                 */
                @Override // X.AbstractC2313591FaU
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL() {
                    /*
                        Method dump skipped, instructions count: 312
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2313791Fao.LIZLLL():void");
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x00e3  */
                @Override // X.AbstractC2313591FaU
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final long LJII() {
                    /*
                        Method dump skipped, instructions count: 351
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2313791Fao.LJII():long");
                }
            });
        }
        if (C2268221DjV.LIZ().getPublishService().LIZJ()) {
            listMutableListOf.add(new AbstractC2313591FaU() { // from class: X.1Fax
                @Override // X.AbstractC2313591FaU
                public final String LJFF() {
                    return "av_publish_video_cache";
                }

                @Override // X.AbstractC2313591FaU
                public final StorageType LJ() {
                    return StorageType.CACHE;
                }

                @Override // X.InterfaceC2221041Bpb
                public final File LIZIZ() {
                    return new File(C2268221DjV.LIZ().LIZ().getFileProvider().LJ("local_videos"));
                }

                @Override // X.AbstractC2313591FaU
                public final void LIZLLL() {
                    C2313961Fb5 c2313961Fb5 = new C2313961Fb5(null, null, false, null, 15);
                    c2313961Fb5.LJ = true;
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c2313961Fb5);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                    c2313961Fb5.LIZIZ();
                    C2268221DjV.LIZ().getPublishService().LJIILL(this.LIZIZ);
                }

                @Override // X.AbstractC2313591FaU
                public final long LJII() {
                    C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                    if (LIZIZ().exists()) {
                        C761360Tn1 c761360Tn1 = new C761360Tn1();
                        c761360Tn1.LIZ(c426950Ghu);
                        c761360Tn1.LIZIZ(LIZIZ(), true);
                    }
                    return c426950Ghu.LIZJ;
                }
            });
            listMutableListOf.add(new AbstractC2313591FaU() { // from class: X.1Faw
                @Override // X.AbstractC2313591FaU
                public final String LJFF() {
                    return "av_publish_image_cache";
                }

                @Override // X.AbstractC2313591FaU
                public final StorageType LJ() {
                    return StorageType.CACHE;
                }

                @Override // X.InterfaceC2221041Bpb
                public final File LIZIZ() {
                    return new File(C2268221DjV.LIZ().LIZ().getFileProvider().LJ("local_images"));
                }

                @Override // X.AbstractC2313591FaU
                public final void LIZLLL() {
                    C2313961Fb5 c2313961Fb5 = new C2313961Fb5(null, null, false, null, 15);
                    c2313961Fb5.LJ = true;
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c2313961Fb5);
                    c761360Tn1.LIZIZ(LIZIZ(), true);
                    c2313961Fb5.LIZIZ();
                    C2268221DjV.LIZ().getPublishService().LJIL(this.LIZIZ);
                }

                @Override // X.AbstractC2313591FaU
                public final long LJII() {
                    C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                    if (LIZIZ().exists()) {
                        C761360Tn1 c761360Tn1 = new C761360Tn1();
                        c761360Tn1.LIZ(c426950Ghu);
                        c761360Tn1.LIZIZ(LIZIZ(), true);
                    }
                    return c426950Ghu.LIZJ;
                }
            });
        }
        listMutableListOf.add(new AbstractC2313901Faz() { // from class: X.1FaZ
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "creative_tools_cache";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.CACHE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                C1FNJ c1fnj = C1FNK.LIZ;
                return new File(C1FNK.LIZ.LIZ);
            }
        });
        listMutableListOf.add(new AbstractC2313901Faz() { // from class: X.1FaX
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "creative_tools_resources";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.RESOURCE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                C1FNJ c1fnj = C1FNL.LIZ;
                return new File(C1FNL.LIZ.LIZ);
            }
        });
        listMutableListOf.add(new AbstractC2313901Faz() { // from class: X.1Faa
            @Override // X.AbstractC2313591FaU
            public final String LJFF() {
                return "creative_tools_creationtemp";
            }

            @Override // X.AbstractC2313591FaU
            public final StorageType LJ() {
                return StorageType.CACHE;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                C1FNJ c1fnj = C1FNM.LIZ;
                return new File(C1FNM.LIZ.LIZ);
            }
        });
        return CollectionsKt___CollectionsKt.plus((Collection) listMutableListOf, (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2221041Bpb[]{new InterfaceC2221041Bpb() { // from class: X.0Ghy
            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.LJII(true);
                return true;
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                String DRAFT_DIR_NEW = C1FEY.LJ;
                Intrinsics.checkNotNullExpressionValue(DRAFT_DIR_NEW, "DRAFT_DIR_NEW");
                return fileProvider.getFile(DRAFT_DIR_NEW);
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                C2268221DjV.LIZ().LJJIIZ();
                Iterator<T> it = DraftServiceOld.LIZ.LJIILIIL().iterator();
                long length = 0;
                while (it.hasNext()) {
                    length += ((File) it.next()).length();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getDraftTmpFileSize]: size = ");
                sb.append(length);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                return length;
            }
        }, new InterfaceC2221041Bpb() { // from class: X.0Ktt
            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                return new File(EcFileUtils.LIZIZ());
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                C426950Ghu c426950Ghu = new C426950Ghu(null, null, 3);
                String strLIZIZ = EcFileUtils.LIZIZ();
                if (new File(strLIZIZ).exists()) {
                    C761360Tn1 c761360Tn1 = new C761360Tn1();
                    c761360Tn1.LIZ(c426950Ghu);
                    c761360Tn1.LIZJ(strLIZIZ);
                }
                long j = c426950Ghu.LIZJ + 0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getCacheSize]:  cloud album  ");
                sb.append(EcFileUtils.LIZIZ());
                sb.append(" cache size = ");
                sb.append(j);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                return j;
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                String strLIZIZ = EcFileUtils.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[cleanCache]: cloud album dir = ");
                sb.append(strLIZIZ);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                FileUtils.LJIJ(strLIZIZ);
                FlowerLoader.LIZ.getClass();
                List<? extends C0KOE> list = FlowerLoader.LIZJ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof InterfaceC528770Khk) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0KOE c0koe = (C0KOE) it.next();
                    Intrinsics.checkNotNull(c0koe, "null cannot be cast to non-null type com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.ICleanable");
                    ((InterfaceC528770Khk) c0koe).LIZIZ();
                }
                return true;
            }
        }}));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.external.ui.AVCameraInitTask] */
    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final LegoTask initTask(int i) {
        LIZ();
        switch (i) {
            case 4:
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = new AVCameraInitTask();
                }
                return (LegoTask) callScope.getCallResult().value;
            case 5:
                return new DownloadSuperEntranceResTask();
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            default:
                return null;
            case 8:
                return new TCPreFetchEffectTask();
            case 10:
                return new AVDraftDBUpgradeTask();
            case 13:
                return new MemoriesPrefetchTask();
            case 14:
                return new DCPreloadEffectTask();
            case 15:
                return new AVCameraInitTask(WorkType.BACKGROUND);
            case 16:
                return new AIGCStickerConnectionTask();
            case 19:
                return new AICreationQueueQueryTask();
            case 20:
                return new PreFetchBeautyData();
            case 21:
                Log.INSTANCE.d("PreFetchBeautyData", "PRE_FETCH_BEAUTY_DATA_BOOT_FINISH");
                return new PreFetchBeautyData();
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                Log.INSTANCE.d("PreLoadRecordConfig", "PRE_LOAD_RECORD_CONFIG");
                return new PreLoadRecordConfig();
            case 24:
                C1G59.LJIILJJIL(ToolsLogBusiness.ComposerScheme.LIZIZ, "ShootWayChecker", "start null");
                return null;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new AVCleanUselessDraftTask();
            case 26:
                return new CleanUselessCacheTask();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final Runnable initTask(int i, Object obj) {
        LIZ();
        if (i != 2) {
            if (i == 3) {
                return new Runnable() { // from class: X.1Fgx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2317371Fga.LJIILL.invalidate();
                        C2317371Fga.LJIILJJIL.invalidate();
                    }
                };
            }
            return null;
        }
        C1AOH c1aoh = C2317371Fga.LJII;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        c1aoh.LJJIZ((String) obj);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final void init(int i, Object obj) {
        String string;
        InterfaceC698820RMn<?> interfaceC698820RMn;
        LIZ();
        if (i != 6) {
            if (i != 7) {
                if (i == 11) {
                    PreloadActionTag tag = PreloadActionTag.SCAN_BEF;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ConcurrentHashMap<String, InterfaceC698820RMn<?>> concurrentHashMap = C698830RMo.LIZ;
                    if ((concurrentHashMap.containsKey(tag.getNickname()) && (interfaceC698820RMn = concurrentHashMap.get(tag.getNickname())) != null && interfaceC698820RMn.LIZ()) || C2268221DjV.LIZIZ() == null) {
                        return;
                    }
                    C0RK6 c0rk6 = C0RK6.LIZIZ;
                    if (obj != null) {
                        string = obj.toString();
                    } else {
                        string = null;
                    }
                    C1G59.LIZLLL(c0rk6, "PreloadFwk", string);
                    ThreadExtensionKt.LIZIZ(AFLambdaS314S0000000_16.get$arr$(220));
                    return;
                }
                return;
            }
            if (obj == null) {
                return;
            }
            Application application = (Application) obj;
            Intrinsics.checkNotNullParameter(application, "application");
            C704300RdB.LIZIZ = application;
            return;
        }
        C2317371Fga.LJ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final void avCameraInitManagerInit(int i, boolean z, boolean z2) {
        LIZ();
        AVCameraInitManager.LIZIZ(false, i, false, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public final void avCameraInitManagerInit(boolean z, boolean z2, int i, boolean z3, boolean z4) {
        LIZ();
        AVCameraInitManager.LIZIZ(z, i, z2, z3, z4);
    }
}
