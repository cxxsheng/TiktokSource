package com.ss.android.ugc.aweme.services;

import X.C0GCT;
import X.C0S1Y;
import X.C0X0E;
import X.C1692760u2h;
import X.C1898770zOy;
import X.C1FA3;
import X.C1FCZ;
import X.InterfaceC1377350lpy;
import X.InterfaceC2313291Fa0;
import X.InterfaceC2313331Fa4;
import X.InterfaceC2314331Fbg;
import X.InterfaceC694340R5h;
import X.InterfaceC700950RUs;
import X.InterfaceC701290RWa;
import X.InterfaceC831610Wd2;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ViewConfigInitializer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.editSticker.interact.ext.StickerItemModelExtKt;
import com.ss.android.ugc.aweme.experiment.DoubleColorDrawDelayOpt;
import com.ss.android.ugc.aweme.services.CreativexLibRuntimeInitConfigServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.StickerPoi;
import com.ss.android.ugc.aweme.shortvideo.ui.TCEffectField;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent;
import com.ss.android.ugc.gamora.recorder.panelrecord.RecordOnStickerPanelComponent;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.monitor.MonitorLogType;
import com.ss.android.ugc.tools.monitor.MonitorServiceName;
import com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService;
import com.ss.android.ugc.tools.view.style.FontType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class CreativexLibRuntimeInitConfigServiceImpl implements ICreativexLibRuntimeInitConfigService {
    public static volatile CreativexLibRuntimeInitConfigServiceImpl singletonServiceImplInstanceOfSPI;

    public static CreativexLibRuntimeInitConfigServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CreativexLibRuntimeInitConfigServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CreativexLibRuntimeInitConfigServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService
    public InterfaceC2314331Fbg getIPerformanceExperimentDepend() {
        return new InterfaceC2314331Fbg() { // from class: X.12p5
            @Override // X.InterfaceC2314331Fbg
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final int LJFF() {
                return -1;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJII() {
                return true;
            }

            @Override // X.InterfaceC2314331Fbg
            public final int LJIIIIZZ() {
                return 0;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.InterfaceC2314331Fbg
            public final boolean LJIIL() {
                return true;
            }

            @Override // X.InterfaceC2314331Fbg
            public final InterfaceC700270RSc LJ() {
                return new C19914212p7();
            }

            @Override // X.InterfaceC2314331Fbg
            public final long LIZ() {
                return ((Number) DoubleColorDrawDelayOpt.LIZ.getValue()).longValue();
            }
        };
    }

    public Application getApplication() {
        return ApplicationHolder.getApplication();
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService
    public Function1<InterfaceC2313291Fa0, Unit> getIAppLaunchHandlerBlock() {
        return new Function1() { // from class: X.1Fa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.lambda$getIAppLaunchHandlerBlock$1((InterfaceC2313291Fa0) obj);
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService
    public Function1<InterfaceC700950RUs, Unit> getILogLaunchHandlerBlock() {
        return new Function1() { // from class: X.1Fa8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getILogLaunchHandlerBlock$5((InterfaceC700950RUs) obj);
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService
    public Function1<InterfaceC2313331Fa4, Unit> getIModelLaunchHandlerBlock() {
        return new Function1() { // from class: X.1FaG
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getIModelLaunchHandlerBlock$9((InterfaceC2313331Fa4) obj);
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibRuntimeInitConfigService
    public Function1<C1FCZ, Unit> getIStyleLaunchHandlerBlock() {
        return new Function1() { // from class: X.1FaA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.lambda$getIStyleLaunchHandlerBlock$4((C1FCZ) obj);
            }
        };
    }

    public static Typeface lambda$getIStyleLaunchHandlerBlock$2() {
        C1692760u2h c1692760u2hLIZ = C1692760u2h.LIZ();
        FontType.REGULAR.getFONT_NAME();
        synchronized (c1692760u2hLIZ) {
        }
        return null;
    }

    /* renamed from: com.ss.android.ugc.aweme.services.CreativexLibRuntimeInitConfigServiceImpl$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC1377350lpy {
        public AnonymousClass1() {
        }

        public static /* synthetic */ Unit lambda$onEvent$0(Map map, EventMapBuilder eventMapBuilder) {
            eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
            return null;
        }

        @Override // X.InterfaceC1377350lpy
        public void onEvent(String str, final Map<String, String> map) {
            CreativeMonitorExperiment.LJII(str, new Function1() { // from class: X.1Fa5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CreativexLibRuntimeInitConfigServiceImpl.AnonymousClass1.lambda$onEvent$0(map, (EventMapBuilder) obj);
                }
            });
        }
    }

    public static /* synthetic */ Unit lambda$getILogLaunchHandlerBlock$5(InterfaceC700950RUs interfaceC700950RUs) {
        interfaceC700950RUs.logger();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit lambda$getIModelLaunchHandlerBlock$7(InterfaceC701290RWa interfaceC701290RWa) {
        NationalTask.register(interfaceC701290RWa);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit lambda$getIModelLaunchHandlerBlock$8(C0S1Y c0s1y) {
        StickerItemModelExtKt.LIZ(c0s1y);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit lambda$getIStyleLaunchHandlerBlock$3(AVViewConfig aVViewConfig) {
        ViewConfigInitializer.LIZ(aVViewConfig);
        return Unit.INSTANCE;
    }

    public static ICreativexLibRuntimeInitConfigService createICreativexLibRuntimeInitConfigServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICreativexLibRuntimeInitConfigService.class, z);
        if (serviceFromMap != null) {
            return (ICreativexLibRuntimeInitConfigService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FaB] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1FaC] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1FaD] */
    public static /* synthetic */ Unit lambda$getIModelLaunchHandlerBlock$9(InterfaceC2313331Fa4 interfaceC2313331Fa4) {
        interfaceC2313331Fa4.LIZ(new Function1() { // from class: X.1FaB
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getIModelLaunchHandlerBlock$6((InterfaceC701290RWa) obj);
            }
        });
        interfaceC2313331Fa4.LIZJ(new Function1() { // from class: X.1FaC
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getIModelLaunchHandlerBlock$7((InterfaceC701290RWa) obj);
            }
        });
        interfaceC2313331Fa4.LIZIZ(new Function1() { // from class: X.1FaD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getIModelLaunchHandlerBlock$8((C0S1Y) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FaE] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1FaF] */
    public /* synthetic */ Unit lambda$getIStyleLaunchHandlerBlock$4(C1FCZ c1fcz) {
        c1fcz.LIZ(new Function0() { // from class: X.1FaE
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getIStyleLaunchHandlerBlock$2();
            }
        });
        c1fcz.LIZJ(new InterfaceC831610Wd2() { // from class: com.ss.android.ugc.aweme.services.CreativexLibRuntimeInitConfigServiceImpl.4
            @Override // X.InterfaceC831610Wd2
            public Typeface getFont(String str) {
                synchronized (C1692760u2h.LIZ()) {
                }
                return null;
            }

            @Override // X.InterfaceC831610Wd2
            public Typeface getFont(int i) {
                if (C0X0E.LIZJ == null) {
                    synchronized (C0X0E.class) {
                        if (C0X0E.LIZJ == null) {
                            C0X0E.LIZJ = new C0X0E();
                        }
                    }
                }
                C0X0E c0x0e = C0X0E.LIZJ;
                Typeface typeface = c0x0e.LIZ.get(i, null);
                if (typeface == null) {
                    ((HashMap) c0x0e.LIZIZ).get(C0X0E.LIZLLL.get(i));
                    c0x0e.LIZ.put(i, null);
                    return null;
                }
                return typeface;
            }
        });
        c1fcz.LIZIZ(new Function1() { // from class: X.1FaF
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreativexLibRuntimeInitConfigServiceImpl.lambda$getIStyleLaunchHandlerBlock$3((AVViewConfig) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Fa7] */
    public /* synthetic */ Unit lambda$getIAppLaunchHandlerBlock$1(InterfaceC2313291Fa0 interfaceC2313291Fa0) {
        interfaceC2313291Fa0.LIZLLL(ApplicationHolder.getApplication());
        interfaceC2313291Fa0.LIZ(AVInitializerImpl.LJI());
        interfaceC2313291Fa0.LIZJ(new C1FA3() { // from class: X.1Fa7
            @Override // X.C1FA3
            public final void LIZ(int i, Context context, int i2, String str) {
                CreativeStyleToastFactory.LIZJ(context, str);
            }
        });
        interfaceC2313291Fa0.LJI(new AVInitializerConfigProviderServiceImpl().getIAVEnvApi().LJJLIIIJLJLI().getGson());
        interfaceC2313291Fa0.LJII(new AnonymousClass1());
        interfaceC2313291Fa0.LJ(new C0GCT() { // from class: com.ss.android.ugc.aweme.services.CreativexLibRuntimeInitConfigServiceImpl.2
            @Override // X.C0GCT
            public File getFile(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                return C1898770zOy.LIZ(path, false);
            }

            public FileOutputStream getFileOutputStream(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                return C1898770zOy.LJFF(path);
            }

            public FileWriter getFileWriter(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return C1898770zOy.LJI(file, false, 6);
            }

            public FileOutputStream getFileOutputStream(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return C1898770zOy.LJ(file);
            }

            public FileWriter getFileWriter(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                return C1898770zOy.LJII(path);
            }

            public RandomAccessFile getRandomAccessFile(File file, String str) {
                return C1898770zOy.LJIIIIZZ(file, str);
            }

            public RandomAccessFile getRandomAccessFile(String path, String mode) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(mode, "mode");
                return C1898770zOy.LJIIIZ(path, mode, false);
            }

            public File getFile(File parent, String child) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(child, "child");
                return C1898770zOy.LIZJ(parent, child);
            }
        });
        interfaceC2313291Fa0.LIZIZ(new InterfaceC694340R5h() { // from class: com.ss.android.ugc.aweme.services.CreativexLibRuntimeInitConfigServiceImpl.3
            public void monitorOnTimer(String str, String str2, float f) {
            }

            public void monitorCommonLog(MonitorLogType monitorLogType, JSONObject jSONObject) {
                CreativeMonitorExperiment.LJIIJJI(monitorLogType.getLogType(), jSONObject);
            }

            public void monitorCommonLog(MonitorLogType monitorLogType, MonitorServiceName monitorServiceName, JSONObject jSONObject) {
                CreativeMonitorExperiment.LJIIJJI(monitorServiceName.getServiceName(), jSONObject);
            }

            @Override // X.InterfaceC694340R5h
            public void monitorStatusRate(MonitorServiceName monitorServiceName, int i, JSONObject jSONObject) {
                CreativeMonitorExperiment.LJIIIZ(i, monitorServiceName.getServiceName(), jSONObject);
            }

            public void monitorDuration(MonitorServiceName monitorServiceName, JSONObject jSONObject, JSONObject jSONObject2) {
                try {
                    if (jSONObject2 != null) {
                        CreativeMonitorExperiment.LJIIJJI(monitorServiceName.getServiceName(), jSONObject2.put("duration", jSONObject.opt("duration")));
                    } else {
                        CreativeMonitorExperiment.LJIIJJI(monitorServiceName.getServiceName(), jSONObject);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.CreativexLibRuntimeInitConfigServiceImpl$3", "monitorDuration", "org/json/JSONException", ProfileManager.VERSION);
                }
            }

            public void monitorEvent(MonitorServiceName monitorServiceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                CreativeMonitorExperiment.LJIIJJI(monitorServiceName.getServiceName(), jSONObject3);
            }

            public void monitorStatusAndDuration(MonitorServiceName monitorServiceName, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                try {
                    if (jSONObject2 != null && jSONObject != null) {
                        CreativeMonitorExperiment.LJIIIZ(i, monitorServiceName.getServiceName(), jSONObject2.put("duration", jSONObject.opt("duration")));
                    } else {
                        CreativeMonitorExperiment.LJIIIZ(i, monitorServiceName.getServiceName(), jSONObject);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.CreativexLibRuntimeInitConfigServiceImpl$3", "mostaanddu", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static Unit lambda$getIModelLaunchHandlerBlock$6(InterfaceC701290RWa mapping) {
        StickerPoi.register(mapping);
        TCEffectField.register(mapping);
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        mapping.LIZ(String.class, "sticker_match_id");
        RecordStickerGreyCoreComponent.register(mapping);
        RecordDuetComponent.r.getClass();
        mapping.LIZ(ArrayList.class, "duet_green_screen_appearance_duration");
        RecordOnStickerPanelComponent.f14016m.getClass();
        mapping.LIZ(String.class, "record_location");
        mapping.LIZ(Integer.TYPE, "count_down_type");
        mapping.LIZ(String.class, "count_down_by_hand");
        BeautifySegmentInfo.register(mapping);
        mapping.LIZ(Boolean.class, "is_auto_use_prop");
        mapping.LIZ(String.class, "current_sticker_mention");
        mapping.LIZ(ArrayList.class, "current_sticker_mention_list");
        mapping.LIZ(Double.class, "voice_loudness_lufs");
        mapping.LIZ(Double.class, "voice_loudness_peak");
        mapping.LIZ(String.class, "prop_search_params");
        mapping.LIZ(ArrayList.class, "sticker_transparent_publish_message");
        mapping.LIZ(ArrayList.class, "sticker_voice_recognition");
        mapping.LIZ(Boolean.class, "has_flash_mob");
        mapping.LIZ(String.class, "provider");
        mapping.LIZ(String.class, "model_names");
        mapping.LIZ(String.class, "zip_size");
        mapping.LIZ(String.class, "record_draft_mp4_path");
        mapping.LIZ(String.class, "effect_ugc_data_path");
        return Unit.INSTANCE;
    }
}
