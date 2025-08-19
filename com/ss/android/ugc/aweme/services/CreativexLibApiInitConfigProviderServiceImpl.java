package com.ss.android.ugc.aweme.services;

import X.C0TRM;
import X.C1880950ywE;
import X.C1882740yz7;
import X.C1882770yzA;
import X.C1G59;
import X.C530450KkS;
import X.C692320Qyx;
import X.C757410Tge;
import X.InterfaceC1880970ywG;
import X.InterfaceC1882800yzD;
import X.InterfaceC1882810yzE;
import X.InterfaceC1882830yzG;
import X.InterfaceC1893020zFh;
import X.InterfaceC1893030zFi;
import X.InterfaceC2313501FaL;
import X.InterfaceC757610Tgy;
import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.property.StoragePermissionUseTimonSaveVideoDirOpt;
import com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl;
import com.ss.android.ugc.aweme.setting.EnableAndroidRDiskAdapter;
import com.ss.android.ugc.aweme.setting.StoragePermissionUseTimonOpt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifEnable;
import com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class CreativexLibApiInitConfigProviderServiceImpl implements ICreativexLibApiInitConfigProviderService {
    public static volatile CreativexLibApiInitConfigProviderServiceImpl singletonServiceImplInstanceOfSPI;

    public static CreativexLibApiInitConfigProviderServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CreativexLibApiInitConfigProviderServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CreativexLibApiInitConfigProviderServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC1893020zFh getFileAdapterAndroidRErrorInfoReportCallback() {
        return new AnonymousClass3();
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC1880970ywG getFileAdapterApplicationProvider() {
        return new InterfaceC1880970ywG() { // from class: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl.1
            @Override // X.InterfaceC1880970ywG
            public Application getApplication() {
                return ApplicationHolder.getApplication();
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC1893030zFi getFileMetaInfoQueryCallback() {
        return new AnonymousClass6();
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public FileAdapterUtils.IExtraImageMimeTypeProvider getIExtraImageMimeTypeProvider() {
        return new FileAdapterUtils.IExtraImageMimeTypeProvider() { // from class: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl.4
            @Override // com.ss.android.ugc.tools.utils.FileAdapterUtils.IExtraImageMimeTypeProvider
            public String[] provideExtraImageSuffixArray() {
                C1880950ywE[] c1880950ywEArr = (C1880950ywE[]) AlbumImportConfig.LIZIZ.getValue();
                ArrayList arrayList = new ArrayList();
                for (C1880950ywE c1880950ywE : c1880950ywEArr) {
                    if (Build.VERSION.SDK_INT >= c1880950ywE.LIZIZ()) {
                        arrayList.add(c1880950ywE);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    List<String> listLIZJ = ((C1880950ywE) it.next()).LIZJ();
                    if (listLIZJ == null) {
                        listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listLIZJ);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!TextUtils.isEmpty((String) next)) {
                        arrayList3.add(next);
                    }
                }
                return (String[]) arrayList3.toArray(new String[0]);
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC1882830yzG getIFileAdapterConfig() {
        return new InterfaceC1882830yzG() { // from class: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl.2
            @Override // X.InterfaceC1882830yzG
            public boolean needViewSaveToVideoPath() {
                Lazy lazy = StoragePermissionUseTimonSaveVideoDirOpt.LIZ;
                return ((Boolean) StoragePermissionUseTimonSaveVideoDirOpt.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC1882830yzG
            public boolean enableAndroidUriPath() {
                int i;
                if (StoragePermissionUseTimonOpt.INSTANCE.isOpen()) {
                    i = 29;
                } else {
                    i = 30;
                }
                if (Build.VERSION.SDK_INT < i && !EnableAndroidRDiskAdapter.getValue()) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public FileAdapterUtils.IMediaMimeTypeParser getIMediaMimeTypeParser() {
        return new AnonymousClass5();
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC1882810yzE getIMetaInfoConfig() {
        return new InterfaceC1882810yzE() { // from class: X.0yz8
            @Override // X.InterfaceC1882810yzE
            public final C1882770yzA config() {
                return CreativexLibApiInitConfigProviderServiceImpl.lambda$getIMetaInfoConfig$1();
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC1882800yzD getIStyleRecommendConfig() {
        return new InterfaceC1882800yzD() { // from class: X.0yz9
            @Override // X.InterfaceC1882800yzD
            public final C1882740yz7 config() {
                return CreativexLibApiInitConfigProviderServiceImpl.lambda$getIStyleRecommendConfig$2();
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC757610Tgy getIVESDKVideoMetaQueryService() {
        return new InterfaceC757610Tgy() { // from class: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl.7
            @Override // X.InterfaceC757610Tgy
            public HashMap<String, String> queryCustomMetaInfo(String str) {
                if (!FileUtils.LIZJ(str)) {
                    return null;
                }
                return VEUtils.getMetaData(str);
            }

            @Override // X.InterfaceC757610Tgy
            public C757410Tge queryMetaInfo(String str) {
                VEUtils.VEVideoFileInfo videoFileInfo;
                if (TextUtils.isEmpty(str) || (videoFileInfo = VEUtils.getVideoFileInfo(str)) == null) {
                    return null;
                }
                C757410Tge c757410Tge = new C757410Tge();
                c757410Tge.LJIIIIZZ = videoFileInfo.bitrate;
                c757410Tge.LJI = videoFileInfo.duration;
                c757410Tge.LJII = videoFileInfo.fps;
                c757410Tge.LJ = videoFileInfo.width;
                c757410Tge.LJFF = videoFileInfo.height;
                c757410Tge.LJIIJJI = videoFileInfo.codec;
                c757410Tge.LJIIJ = videoFileInfo.maxDuration;
                c757410Tge.LJIIIZ = videoFileInfo.rotation;
                return c757410Tge;
            }
        };
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiInitConfigProviderService
    public InterfaceC2313501FaL getQueryDataCallback() {
        return new InterfaceC2313501FaL() { // from class: X.0yzB
            @Override // X.InterfaceC2313501FaL
            public final void LIZ(int i, int i2) {
                CreativexLibApiInitConfigProviderServiceImpl.lambda$getQueryDataCallback$0(i, i2, null);
            }
        };
    }

    public static /* synthetic */ C1882770yzA lambda$getIMetaInfoConfig$1() {
        return new C1882770yzA(C0TRM.LJII(), true, ToolsCompileImageHeifEnable.LIZ());
    }

    public static /* synthetic */ C1882740yz7 lambda$getIStyleRecommendConfig$2() {
        return new C1882740yz7(C0TRM.LJIJI(), C692320Qyx.LIZ());
    }

    /* renamed from: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceC1893020zFh {
        public AnonymousClass3() {
        }

        @Override // X.InterfaceC1893020zFh
        public void monitorMsg(final int i, final String str) {
            CreativeMonitorExperiment.LJII("android_r_adapter_file", new Function1() { // from class: X.0yxx
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CreativexLibApiInitConfigProviderServiceImpl.AnonymousClass3.lambda$monitorMsg$0(i, str, (EventMapBuilder) obj);
                }
            });
        }

        @Override // X.InterfaceC1893020zFh
        public void toolsLog(int i, String str) {
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FileAdapterAndroidR code:");
            sb.append(i);
            sb.append(", msg:");
            sb.append(str);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
            Throwable th = new Throwable();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("FileAdapterAndroidR code:");
            sb2.append(i);
            sb2.append(", msg:");
            sb2.append(str);
            sb2.append(", trace:");
            sb2.append(Log.getStackTraceString(new Throwable()));
            String strRelease = StringBuilderCache.release(sb2);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, strRelease);
        }

        public static /* synthetic */ Unit lambda$monitorMsg$0(int i, String str, EventMapBuilder eventMapBuilder) {
            eventMapBuilder.appendParam("code", i);
            eventMapBuilder.appendParam("error_msg", str);
            return null;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl$5, reason: invalid class name */
    /* loaded from: classes9.dex */
    public class AnonymousClass5 implements FileAdapterUtils.IMediaMimeTypeParser {
        public AnonymousClass5() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[RETURN] */
        @Override // com.ss.android.ugc.tools.utils.FileAdapterUtils.IMediaMimeTypeParser
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String getMimeType(final java.lang.String r9, java.lang.String r10) {
            /*
                r8 = this;
                java.lang.String r7 = "tools_parse_mimetype_err"
                java.lang.String r6 = ""
                java.lang.String r5 = X.C515440K3f.LIZ(r10)     // Catch: java.lang.Throwable -> L1e
                if (r5 == 0) goto Lc
                r6 = r5
                goto Ld
            Lc:
                r5 = r9
            Ld:
                X.0GKw r1 = X.C418110GKw.LIZIZ     // Catch: java.lang.Throwable -> L1c
                int r0 = X.C1G59.LIZ     // Catch: java.lang.Throwable -> L1c
                java.lang.String r0 = "tag"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L1c
                X.0QcJ r0 = new X.0QcJ
                r0.<init>()
                goto L35
            L1c:
                r4 = move-exception
                goto L20
            L1e:
                r4 = move-exception
                r5 = r9
            L20:
                java.lang.String r3 = "c.s.a.u.aw.ser.CreativexLibApiInitConfigProviderServiceImpl$5"
                java.lang.String r2 = "gmimty"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3e
                X.0GKw r0 = X.C418110GKw.LIZIZ     // Catch: java.lang.Throwable -> L3e
                X.C1G59.LJIIIZ(r0, r4)     // Catch: java.lang.Throwable -> L3e
                X.0QcJ r0 = new X.0QcJ
                r0.<init>()
            L35:
                com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r7, r0)
                if (r5 != 0) goto L3d
                java.lang.String r0 = "unknown"
                return r0
            L3d:
                return r5
            L3e:
                r1 = move-exception
                X.0QcJ r0 = new X.0QcJ
                r0.<init>()
                com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r7, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl.AnonymousClass5.getMimeType(java.lang.String, java.lang.String):java.lang.String");
        }

        public static /* synthetic */ Unit lambda$getMimeType$0(String str, String str2, EventMapBuilder eventMapBuilder) {
            eventMapBuilder.appendParam("img_mime_type", str);
            eventMapBuilder.appendParam("ve_mime_type", str2);
            return null;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.services.CreativexLibApiInitConfigProviderServiceImpl$6, reason: invalid class name */
    public class AnonymousClass6 implements InterfaceC1893030zFi {
        public AnonymousClass6() {
        }

        public static /* synthetic */ Unit lambda$queryMetaInfoError$0(String str, EventMapBuilder eventMapBuilder) {
            eventMapBuilder.appendParam("msg", str);
            return null;
        }

        @Override // X.InterfaceC1893030zFi
        public void queryImageMetaInfo(String str, int i) {
            CreativeSecurityMonitorUtils.LJ(i, str, false);
        }

        @Override // X.InterfaceC1893030zFi
        public void queryVideoMetaInfo(String str, int i) {
            CreativeSecurityMonitorUtils.LJ(i, str, true);
        }

        @Override // X.InterfaceC1893030zFi
        public void queryMetaInfoError(String str, final String str2) {
            CreativeMonitorExperiment.LJII("query_metainfo_error", new Function1() { // from class: X.0yzC
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CreativexLibApiInitConfigProviderServiceImpl.AnonymousClass6.lambda$queryMetaInfoError$0(str2, (EventMapBuilder) obj);
                }
            });
        }
    }

    public static ICreativexLibApiInitConfigProviderService createICreativexLibApiInitConfigProviderServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICreativexLibApiInitConfigProviderService.class, z);
        if (serviceFromMap != null) {
            return (ICreativexLibApiInitConfigProviderService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public static /* synthetic */ void lambda$getQueryDataCallback$0(int i, int i2, String str) {
        boolean z = true;
        if (i2 != 1) {
            z = false;
        }
        CreativeSecurityMonitorUtils.LIZLLL(i, z);
    }
}
