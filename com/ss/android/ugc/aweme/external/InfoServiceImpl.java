package com.ss.android.ugc.aweme.external;

import O.O;
import X.C0SR4;
import X.C0TRM;
import X.C1776150wDC;
import X.C1G59;
import X.C1GAI;
import X.C2248641Ct1;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2318591FiY;
import X.C2318601FiZ;
import X.C413901cU;
import X.C515440K3f;
import X.C530450KkS;
import X.C677870Qbe;
import X.C744860T3p;
import Y.ACallableS403S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.os.Process;
import android.system.Os;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.effectplatform.DownloadEffectLogger;
import com.ss.android.ugc.aweme.env.CreativeMonitorExperimentGetter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.ToolSurfaceSizeCalculate;
import com.ss.android.ugc.aweme.property.ToolsEffectTrafficRouteOut;
import com.ss.android.ugc.aweme.services.external.ICreativeLancetService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.story.IAVStoryProxyService;
import com.ss.android.ugc.aweme.services.video.VideoExposureData;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.FixResourcePathIsNullOptimized;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClipIllegalParamsException;
import com.ss.android.ugc.aweme.utils.FileDeleteLancetUtils;
import com.ss.android.ugc.aweme.utils.SystemAlbumFileIOLancetUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS103S1000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes47.dex */
public final class InfoServiceImpl implements IInfoService {
    public final Supplier<IAVStoryProxyService> LIZ = Suppliers.memoize(new Supplier() { // from class: X.0L9t
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return ServiceManager.get().getService(IAVStoryProxyService.class);
        }
    });

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void agreePrivacyPolicy() {
        VERuntime.getInstance().sensorReport();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final boolean enableStyleRecommend() {
        return C0TRM.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final ICreativeLancetService lancetService() {
        return new ICreativeLancetService() { // from class: com.ss.android.ugc.aweme.external.InfoServiceImpl.lancetService.1
            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final boolean enableLancet() {
                return AVInitializerImpl.LJI;
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final boolean exifInterfaceLocationLancet(boolean z) {
                return C1776150wDC.LIZ(z);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final void systemApiPrivacyLancetTrace(String str) {
                if (ABManager.getInstance().getBooleanValue(true, "enable_report_privacy_api_log", 31744, true) && str != null) {
                    StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "#", false, 2, (Object) null);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final boolean fileDeleteLancetTrace(File file) {
                if (file != null) {
                    file.getName();
                    file.getAbsolutePath();
                    try {
                        FileDeleteLancetUtils.LIZ(file);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.fil36", "delfiint5", "java/lang/Throwable", ProfileManager.VERSION);
                        C1G59.LJIILJJIL(C530450KkS.LIZIZ, "FileDeleteLancet", O.C("check step error:", Log.getStackTraceString(th)));
                    }
                    try {
                        String[] strArr = SystemAlbumFileIOLancetUtils.LIZ;
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        return SystemAlbumFileIOLancetUtils.LIZ(absolutePath);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.fil36", "delfiint5", "java/lang/Throwable", ProfileManager.VERSION);
                        C1G59.LJIILJJIL(C530450KkS.LIZIZ, "FileDeleteLancet", O.C("intercept step error:", Log.getStackTraceString(th2)));
                        return false;
                    }
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean queryMediaFileLancet(android.net.Uri r7) {
                /*
                    r6 = this;
                    java.util.List<java.lang.Long> r0 = X.C435610Gvs.LIZ
                    r3 = 1
                    r5 = 0
                    if (r7 == 0) goto L39
                    java.lang.String r4 = r7.toString()
                    if (r4 == 0) goto L39
                    java.lang.String r2 = "content://media"
                    r1 = 2
                    r0 = 0
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r2, r5, r1, r0)
                    if (r0 != r3) goto L39
                    android.app.Application r2 = X.C2317371Fga.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt.needAdaptToTarget33()
                    r1 = 35
                    if (r0 == 0) goto L44
                    if (r2 != 0) goto L3b
                    java.util.Map<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LIZ
                L24:
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIL(r1, r2)
                    if (r0 != 0) goto L36
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIJ(r1, r2)
                    if (r0 != 0) goto L36
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIILL(r1, r2)
                    if (r0 == 0) goto L4a
                L36:
                    X.C1894260zHh.LIZ()
                L39:
                    r3 = 0
                    return r3
                L3b:
                    java.lang.String r0 = "android.permission.READ_MEDIA_AUDIO"
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIILJJIL(r2, r0)
                    if (r0 != 0) goto L36
                    goto L24
                L44:
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIIZ(r1, r2)
                    if (r0 != 0) goto L36
                L4a:
                    boolean r0 = X.C1894260zHh.LIZ()
                    if (r0 == 0) goto L36
                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                    X.0TtB r0 = r0.getApplicationService()
                    r0.getClass()
                    com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils.LIZIZ(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.InfoServiceImpl.AnonymousClass1.queryMediaFileLancet(android.net.Uri):boolean");
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final boolean saveFileToAlbumForPathLancet(FileOutputStream fileOutputStream) {
                FileDescriptor fd;
                Field declaredField;
                try {
                    if (SystemAlbumFileIOLancetUtils.LIZJ() && fileOutputStream != null && (fd = fileOutputStream.getFD()) != null && (declaredField = fd.getClass().getDeclaredField("descriptor")) != null) {
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(fileOutputStream.getFD());
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        String str = Os.readlink("/proc/" + Process.myPid() + "/fd/" + ((Integer) obj).intValue());
                        if (str != null) {
                            return SystemAlbumFileIOLancetUtils.LIZIZ(str);
                        }
                        return false;
                    }
                    return false;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.sys13", "hanhosafostr1", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final boolean exifInterfaceLancet(String str, boolean z) {
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:3:0x0001, B:7:0x000a, B:9:0x0012, B:10:0x0016, B:12:0x001e, B:13:0x0022, B:15:0x002a, B:23:0x0039, B:33:0x0064, B:26:0x0041, B:29:0x0049, B:31:0x004f), top: B:38:0x0001 }] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0039 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:3:0x0001, B:7:0x000a, B:9:0x0012, B:10:0x0016, B:12:0x001e, B:13:0x0022, B:15:0x002a, B:23:0x0039, B:33:0x0064, B:26:0x0041, B:29:0x0049, B:31:0x004f), top: B:38:0x0001 }] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0064 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:3:0x0001, B:7:0x000a, B:9:0x0012, B:10:0x0016, B:12:0x001e, B:13:0x0022, B:15:0x002a, B:23:0x0039, B:33:0x0064, B:26:0x0041, B:29:0x0049, B:31:0x004f), top: B:38:0x0001 }] */
            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean saveFileToAlbumForUriLancet(android.net.Uri r7, android.content.ContentValues r8) {
                /*
                    r6 = this;
                    r5 = 0
                    boolean r0 = com.ss.android.ugc.aweme.utils.SystemAlbumFileIOLancetUtils.LIZJ()     // Catch: java.lang.Throwable -> L69
                    if (r0 == 0) goto L75
                    r3 = 0
                    if (r8 == 0) goto L75
                    java.lang.String r0 = "_data"
                    java.lang.Object r0 = r8.get(r0)     // Catch: java.lang.Throwable -> L69
                    if (r0 == 0) goto L2f
                    java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L69
                L16:
                    java.lang.String r0 = "relative_path"
                    java.lang.Object r0 = r8.get(r0)     // Catch: java.lang.Throwable -> L69
                    if (r0 == 0) goto L33
                    java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L69
                L22:
                    java.lang.String r0 = "_display_name"
                    java.lang.Object r0 = r8.get(r0)     // Catch: java.lang.Throwable -> L69
                    if (r0 == 0) goto L37
                    java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L69
                    goto L37
                L2f:
                    r1 = r3
                    if (r8 == 0) goto L33
                    goto L16
                L33:
                    r2 = r3
                    if (r8 == 0) goto L37
                    goto L22
                L37:
                    if (r1 == 0) goto L3f
                    int r0 = r1.length()     // Catch: java.lang.Throwable -> L69
                    if (r0 != 0) goto L62
                L3f:
                    if (r2 == 0) goto L75
                    int r0 = r2.length()     // Catch: java.lang.Throwable -> L69
                    if (r0 == 0) goto L75
                    if (r3 == 0) goto L75
                    int r0 = r3.length()     // Catch: java.lang.Throwable -> L69
                    if (r0 == 0) goto L75
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
                    r0.<init>()     // Catch: java.lang.Throwable -> L69
                    java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()     // Catch: java.lang.Throwable -> L69
                    java.lang.String r1 = r0.getPath()     // Catch: java.lang.Throwable -> L69
                    java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> L69
                    java.lang.String r1 = O.O.C(r1, r0, r2, r3)     // Catch: java.lang.Throwable -> L69
                L62:
                    if (r1 == 0) goto L75
                    boolean r5 = com.ss.android.ugc.aweme.utils.SystemAlbumFileIOLancetUtils.LIZIZ(r1)     // Catch: java.lang.Throwable -> L69
                    return r5
                L69:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.ut.sys13"
                    java.lang.String r0 = "hanhosafouri"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L75:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.InfoServiceImpl.AnonymousClass1.saveFileToAlbumForUriLancet(android.net.Uri, android.content.ContentValues):boolean");
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeLancetService
            public final void fixResourcePathIsNullOptimized(String str, Object obj) {
                if ((obj instanceof NLEResourceNode) && ((Boolean) FixResourcePathIsNullOptimized.LIZ.getValue()).booleanValue()) {
                    if (str == null || str.length() == 0) {
                        NLEResourceNode nLEResourceNode = (NLEResourceNode) obj;
                        if (nLEResourceNode.LJIIIIZZ() == NLEResType.IMAGE || nLEResourceNode.LJIIIIZZ() == NLEResType.VIDEO || nLEResourceNode.LJIIIIZZ() == NLEResType.NONE) {
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("resourcePath(");
                            sb2.append(str);
                            sb2.append("), originalResourceFile(");
                            sb2.append(nLEResourceNode.LJ());
                            sb2.append("), resourceID:");
                            sb2.append(nLEResourceNode.LJFF());
                            sb.append(StringBuilderCache.release(sb2));
                            NLECanvasClipIllegalParamsException nLECanvasClipIllegalParamsException = new NLECanvasClipIllegalParamsException();
                            String stackTraceString = Log.getStackTraceString(nLECanvasClipIllegalParamsException);
                            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                            CreativeMonitorExperimentGetter.LIZ.LIZ(sb.toString(), nLECanvasClipIllegalParamsException);
                            sb.append(" | ");
                            sb.append(stackTraceString);
                            C1G59.LJI(C0SR4.LIZIZ, sb.toString());
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfoServiceImpl$lancetService$1$fixResourcePathIsNullOptimized$1(obj, stackTraceString, null), 2, null);
                            C2248641Ct1.LIZIZ(new ALambdaS103S1000000_4(str, 3));
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final ICreativeUIKitService uiKitService() {
        return new ICreativeUIKitService() { // from class: X.0JeR
            @Override // com.ss.android.ugc.aweme.services.external.ICreativeUIKitService
            public final void showToast(Context context, String msg) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CreativeStyleToastFactory.LIZJ(context, msg);
            }

            @Override // com.ss.android.ugc.aweme.services.external.ICreativeUIKitService
            public final void showToast(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                CreativeStyleToastFactory.LIZIZ(i, context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final String getLastPagePlayGid() {
        CreativeRecommendMobModel creativeRecommendMobModelLIZIZ = C2318591FiY.LIZIZ();
        if (creativeRecommendMobModelLIZIZ != null) {
            return creativeRecommendMobModelLIZIZ.getLastpagePlayGid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final Map<String, String> getRecommendMobParams() {
        return C2318591FiY.LIZLLL(C2318591FiY.LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void notifyRouteOutIdToXS() {
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("54544130", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void checkSecurityDialogReadyStatus(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final String getRegion(int i) {
        return C1GAI.LJ(i);
    }

    public static ShareContext LIZ(String str) {
        MainBusinessContext mainBusinessContext = (MainBusinessContext) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), str, MainBusinessContext.class);
        if (mainBusinessContext != null) {
            return mainBusinessContext.getShareContext();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void calculateAdaptPlan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ToolSurfaceSizeCalculate.LIZ()) {
            return;
        }
        Task.callInBackground(new ACallableS403S0100000_16(context, 3));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final long getDurationSinceAppForeground(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C744860T3p.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - C744860T3p.LIZJ;
        C744860T3p.LIZLLL = jCurrentTimeMillis;
        C744860T3p.LIZIZ = creationId;
        return jCurrentTimeMillis;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final VideoExposureData convertToExposureData(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        if (any instanceof CreationData) {
            return CreationReviewerExtKt.LJIIIZ((CreationData) any);
        }
        if (any instanceof VideoPublishEditModel) {
            VideoExposureData videoExposureDataConvertToExposureData = VideoPublishEditModel.convertToExposureData(any);
            Intrinsics.checkNotNull(videoExposureDataConvertToExposureData);
            return videoExposureDataConvertToExposureData;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final boolean enableLinkToThirdAppTraffic(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        if (!((Boolean) ToolsEffectTrafficRouteOut.LIZ.getValue()).booleanValue() || !StringsKt__StringsJVMKt.startsWith$default(schemaUrl, "effectcam", false, 2, null)) {
            return false;
        }
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("992119554", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final Map<Object, Object> getDataMapForEditActivity(Context context) {
        IAVStoryProxyService iAVStoryProxyService;
        Intrinsics.checkNotNullParameter(context, "context");
        Supplier<IAVStoryProxyService> supplier = this.LIZ;
        if (supplier != null && (iAVStoryProxyService = supplier.get()) != null) {
            return iAVStoryProxyService.getTrickyMapByActivity(context);
        }
        if (!(context instanceof VEVideoPublishEditActivity)) {
            return null;
        }
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) context;
        vEVideoPublishEditActivity.getClass();
        HashMap map = new HashMap();
        VideoPublishEditModel videoPublishEditModel = vEVideoPublishEditActivity.r;
        if (videoPublishEditModel == null) {
            return map;
        }
        map.put("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        return map;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final VideoFileInfo getVideoFileInfo(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(path);
        if (vEVideoFileInfoLIZIZ == null) {
            return null;
        }
        return new VideoFileInfo(vEVideoFileInfoLIZIZ.width, vEVideoFileInfoLIZIZ.height, vEVideoFileInfoLIZIZ.duration, vEVideoFileInfoLIZIZ.fps, vEVideoFileInfoLIZIZ.bitrate, vEVideoFileInfoLIZIZ.codec, vEVideoFileInfoLIZIZ.keyFrameCount, -1, vEVideoFileInfoLIZIZ.floatFPS, vEVideoFileInfoLIZIZ.bHDR, vEVideoFileInfoLIZIZ.Color_Space, vEVideoFileInfoLIZIZ.bitDepth);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final ShareContext shareContextInfo(Object args) {
        ShareContext shareContextLIZ;
        Intrinsics.checkNotNullParameter(args, "args");
        if (args instanceof ShortVideoContext) {
            Intrinsics.checkNotNull(args, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
            ShortVideoContext shortVideoContext = (ShortVideoContext) args;
            String str = shortVideoContext.V3.a;
            Intrinsics.checkNotNull(str);
            if (!StringUtils.isEmpty(str)) {
                shareContextLIZ = LIZ(str);
                if (shareContextLIZ != null) {
                    shareContextLIZ.mIsFromDraft = shortVideoContext.u1;
                }
            } else {
                return null;
            }
        } else if (args instanceof VideoPublishEditModel) {
            String mainBusinessData = VideoPublishEditModel.convertToExposureData(args).getMainBusinessData();
            if (!StringUtils.isEmpty(mainBusinessData)) {
                Intrinsics.checkNotNull(mainBusinessData);
                shareContextLIZ = LIZ(mainBusinessData);
                if (shareContextLIZ != null) {
                    shareContextLIZ.mIsFromDraft = ((BaseShortVideoContext) args).fromDraft();
                    return shareContextLIZ;
                }
            } else {
                return null;
            }
        } else if (args instanceof CreationData) {
            BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) args;
            String mainBusinessData2 = baseShortVideoContext.getMainBusinessData();
            if (!StringUtils.isEmpty(mainBusinessData2)) {
                Intrinsics.checkNotNull(mainBusinessData2);
                shareContextLIZ = LIZ(mainBusinessData2);
                if (shareContextLIZ != null) {
                    shareContextLIZ.mIsFromDraft = baseShortVideoContext.fromDraft();
                    return shareContextLIZ;
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
        return shareContextLIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void startDownloadEffectAlog(Effect effect, long j) {
        DownloadEffectLogger.LIZIZ(effect, j);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void setRecordPresetMusic(MusicModel musicModel, String str) {
        Music music;
        if (musicModel != null && (music = musicModel.getMusic()) != null) {
            music.setPath(str);
        }
        C2317371Fga.LJII.LJIILIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final Map<String, String> getRecommendMobParams(Aweme aweme, String str) {
        String aid;
        String str2;
        String authorUid;
        Long lValueOf;
        ArrayList<String> arrayList = C2318591FiY.LIZ;
        String strLIZ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (CollectionsKt___CollectionsKt.contains(C2318591FiY.LIZ, str)) {
            C2318601FiZ c2318601FiZ = C2318591FiY.LJFF;
            if (!Intrinsics.areEqual(c2318601FiZ.LIZIZ, str)) {
                c2318601FiZ.LJII = c2318601FiZ.LIZIZ;
                c2318601FiZ.LJI = c2318601FiZ.LIZ;
            }
            c2318601FiZ.LIZ = aid;
            c2318601FiZ.LIZIZ = str;
            if (aweme != null) {
                c2318601FiZ.LIZJ = aweme.getAuthorUid();
                Music music = aweme.getMusic();
                if (music != null) {
                    lValueOf = Long.valueOf(music.getId());
                } else {
                    lValueOf = null;
                }
                c2318601FiZ.LIZLLL = lValueOf;
                c2318601FiZ.LJFF = aweme.getStickerIDs();
                List<TextExtraStruct> textExtra = aweme.getTextExtra();
                if (textExtra != null) {
                    strLIZ = C413901cU.LIZ(textExtra);
                }
                c2318601FiZ.LJ = strLIZ;
            }
        }
        String str3 = "";
        if (aid == null) {
            str2 = "";
        } else {
            str2 = aid;
        }
        linkedHashMap.put("last_play_gid", str2);
        C2318601FiZ c2318601FiZ2 = C2318591FiY.LJFF;
        String str4 = c2318601FiZ2.LIZIZ;
        if (str4 == null) {
            if (str == null) {
                str = "";
            }
        } else {
            str = str4;
        }
        linkedHashMap.put("lastpage_name", str);
        String str5 = c2318601FiZ2.LIZ;
        if (str5 == null) {
            if (aid == null) {
                aid = "";
            }
        } else {
            aid = str5;
        }
        linkedHashMap.put("lastpage_play_gid", aid);
        String str6 = c2318601FiZ2.LIZJ;
        if (str6 == null) {
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                str3 = authorUid;
            }
        } else {
            str3 = str6;
        }
        linkedHashMap.put("lastpage_play_author_id", str3);
        String str7 = c2318601FiZ2.LJII;
        if (str7 == null) {
            str7 = C2318591FiY.LIZLLL;
        }
        linkedHashMap.put("prepage_name", str7);
        String str8 = c2318601FiZ2.LJI;
        if (str8 == null) {
            str8 = C2318591FiY.LJ;
        }
        linkedHashMap.put("prepage_play_gid", str8);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final List<MediaModel> getMediaLoaderImages(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        MediaQueryBusinessManager.LIZIZ.getClass();
        return C677870Qbe.LIZ().LIZ(context, i2, i, null, 11);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setLastPlayVideoInfo(com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.InfoServiceImpl.setLastPlayVideoInfo(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public final void endDownloadEffectAlog(Effect effect, long j, long j2, int i, ExceptionResult exceptionResult) {
        DownloadEffectLogger.LIZ(effect, j, j2, i, exceptionResult);
    }
}
