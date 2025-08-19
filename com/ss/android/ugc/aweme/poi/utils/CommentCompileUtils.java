package com.ss.android.ugc.aweme.poi.utils;

import X.C406000FpD;
import X.C520400KMh;
import X.C520480KMp;
import X.C520610KNc;
import X.C520630KNe;
import X.C520870KOc;
import android.os.CancellationSignal;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.utils.CommentCompileUtils;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.bduploader.BDVideoUploader;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class CommentCompileUtils {
    public static final Map<String, WeakReference<CancellationSignal>> LIZ = new LinkedHashMap();

    public static Object LIZLLL(String str, Continuation continuation) {
        boolean z;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        } else {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS137S1100000_12(str, (String) safeContinuation, (Continuation<? super IAVProcessService.VideoInfo>) 75));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static void LIZIZ(final Function2 function2, final String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final C520480KMp c520480KMp = (C520480KMp) it.next();
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            String str2 = c520480KMp.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            C520870KOc.LIZIZ.put(str2, new C406000FpD(System.currentTimeMillis(), 1));
            LIZ(str2, c520480KMp.LIZIZ, str, null, new IAVProcessService.ICommentCompileListener() { // from class: X.0KNa
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                public final void onGetFileInfo(IAVProcessService.VideoInfo videoInfo) {
                    IAVProcessService.ICommentCompileListener.DefaultImpls.onGetFileInfo(this, videoInfo);
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                public final void onCompileProgress(float f) {
                    int i = (int) (f * 100);
                    Ref.IntRef intRef2 = intRef;
                    if (i == intRef2.element) {
                        return;
                    }
                    intRef2.element = i;
                    String str3 = c520480KMp.LIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    CommentUploadUtils.LJIILIIL(i, "poiFileCompressProgress", str3, str, MapsKt__MapsKt.emptyMap());
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                public final void onCompileResult(boolean z, int i, String str3, String str4, int i2, float f) {
                    if (z) {
                        if (str4 != null && str4.length() != 0) {
                            c520480KMp.LIZIZ = str4;
                        }
                    } else if (i == -999) {
                        return;
                    }
                    CommentUploadUtils.LJIJI(CollectionsKt__CollectionsJVMKt.listOf(c520480KMp), str, MapsKt__MapsKt.emptyMap(), function2);
                }
            });
        }
    }

    public static void LJ(String str, String str2, String str3) {
        Event event = new Event("poiFileUploadFail", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("id", str), TuplesKt.to("container_id", str2)));
        event.setContainerID(str2);
        if (!C520610KNc.LIZJ()) {
            if (str3 == null) {
                str3 = "null";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> mapParams = event.getMapParams();
            if (mapParams != null) {
                for (Map.Entry<String, Object> entry : mapParams.entrySet()) {
                    if (ArraysKt___ArraysKt.contains(C520400KMh.LIZ, entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (str != null) {
                linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            }
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str3);
            C520400KMh.LIZ("noti_poiFileCompressFail", linkedHashMap);
        }
    }

    public static void LIZJ(Function2 callback, String containerId, List videoList) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C520630KNe c520630KNeLJ = C520610KNc.LJ();
        if (c520630KNeLJ != null && c520630KNeLJ.LIZJ() == 1) {
            Iterator it = videoList.iterator();
            while (it.hasNext()) {
                CommentUploadUtils.LJIJI(CollectionsKt__CollectionsJVMKt.listOf(it.next()), containerId, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("with_compress", 1)), callback);
            }
            return;
        }
        C520630KNe c520630KNeLJ2 = C520610KNc.LJ();
        if (c520630KNeLJ2 != null && c520630KNeLJ2.LIZLLL() == 1) {
            C520630KNe c520630KNeLJ3 = C520610KNc.LJ();
            if (c520630KNeLJ3 != null) {
                iLIZ = c520630KNeLJ3.LIZ();
            } else {
                iLIZ = 0;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : videoList) {
                C520480KMp c520480KMp = (C520480KMp) obj;
                if (iLIZ > 0 && (IOUtils.getFileSize(c520480KMp.LIZIZ) / 1024.0f) / 1024.0f > iLIZ) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list = (List) pair.getFirst();
            List videoList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) pair.getSecond());
            Intrinsics.checkNotNullParameter(videoList2, "videoList");
            if (videoList2.isEmpty()) {
                callback.invoke(Boolean.FALSE, null);
            } else {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CommentCompileWithUploadUtils$compileWithUploadVideo$2(callback, videoList2, containerId, null), 3, null);
            }
            LIZIZ(callback, containerId, CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            return;
        }
        LIZIZ(callback, containerId, videoList);
    }

    public static void LIZ(final String videoId, final String str, String str2, final BDVideoUploader bDVideoUploader, final IAVProcessService.ICommentCompileListener compileListener) {
        CancellationSignal cancellationSignal;
        final String str3 = str2;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(compileListener, "compileListener");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJIIL(FileHelper.LJ()));
        sb.append("/comment/video/compile/");
        final String strRelease = StringBuilderCache.release(sb);
        if (!FileHelper.LIZ(strRelease)) {
            FileHelper.LIZJ(strRelease, false);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FileHelper.LJIIL(FileHelper.LJ()));
        sb2.append("/comment/video/compilewithupload/");
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!FileHelper.LIZ(strRelease2)) {
            FileHelper.LIZJ(strRelease2, false);
        }
        C520630KNe c520630KNeLJ = C520610KNc.LJ();
        if (c520630KNeLJ != null && c520630KNeLJ.LIZJ() == 1) {
            IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, 0, "video compress disable", null, 0, 0.0f, 56, null);
            return;
        }
        if (str == null) {
            IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, -101, "video file path empty", null, 0, 0.0f, 56, null);
            if (str3 == null) {
                str3 = "";
            }
            LJ("", str3, "video file path empty");
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("vc_");
        sb3.append(System.currentTimeMillis());
        final String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append("vc_");
        sb4.append(System.currentTimeMillis());
        final String strRelease4 = StringBuilderCache.release(sb4);
        final CancellationSignal cancellationSignal2 = new CancellationSignal();
        Map<String, WeakReference<CancellationSignal>> map = LIZ;
        Reference reference = (Reference) ((LinkedHashMap) map).get(videoId);
        if (reference != null && (cancellationSignal = (CancellationSignal) reference.get()) != null) {
            cancellationSignal.cancel();
        }
        map.put(videoId, new WeakReference<>(cancellationSignal2));
        IExternalService.Companion.asyncSpi(null).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.poi.utils.CommentCompileUtils$compileVideo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                int iLJI;
                int iLJ;
                int iLIZIZ;
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IAVProcessService iAVProcessServiceProcessService = execute.abilityService().processService();
                String str4 = str;
                String str5 = strRelease3;
                String str6 = strRelease;
                String str7 = strRelease4;
                C520630KNe c520630KNeLJ2 = C520610KNc.LJ();
                if (c520630KNeLJ2 != null) {
                    iLJI = c520630KNeLJ2.LJI();
                } else {
                    iLJI = 960;
                }
                C520630KNe c520630KNeLJ3 = C520610KNc.LJ();
                if (c520630KNeLJ3 != null) {
                    iLJ = c520630KNeLJ3.LJ();
                } else {
                    iLJ = 30;
                }
                C520630KNe c520630KNeLJ4 = C520610KNc.LJ();
                if (c520630KNeLJ4 != null) {
                    iLIZIZ = c520630KNeLJ4.LIZIZ();
                } else {
                    iLIZIZ = 28;
                }
                IAVProcessService.CompileEncodeSettings compileEncodeSettings = new IAVProcessService.CompileEncodeSettings(iLJI, iLJ, iLIZIZ);
                CancellationSignal cancellationSignal3 = cancellationSignal2;
                BDVideoUploader bDVideoUploader2 = bDVideoUploader;
                final String videoId2 = videoId;
                final String outPutPath = strRelease3;
                final String videoFilePath = str;
                final String str8 = str3;
                final long j = jCurrentTimeMillis;
                final IAVProcessService.ICommentCompileListener compileListener2 = compileListener;
                Intrinsics.checkNotNullParameter(videoId2, "videoId");
                Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
                Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
                Intrinsics.checkNotNullParameter(compileListener2, "compileListener");
                iAVProcessServiceProcessService.compileVideo(str4, str5, str6, str7, compileEncodeSettings, cancellationSignal3, bDVideoUploader2, new IAVProcessService.ICommentCompileListener() { // from class: X.0KNg
                    public IAVProcessService.VideoInfo LIZ;

                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                    public final void onCompileProgress(float f) {
                        compileListener2.onCompileProgress(f);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                    public final void onGetFileInfo(IAVProcessService.VideoInfo fileInfo) {
                        Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
                        compileListener2.onGetFileInfo(fileInfo);
                        this.LIZ = fileInfo;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                    public final void onCompileResult(boolean z, int i, String str9, String str10, int i2, float f) {
                        long bitrate;
                        String formatName;
                        int duration;
                        if (this.LIZ == null) {
                            bitrate = 0;
                        } else {
                            bitrate = (r3.getBitrate() * r3.getDuration()) / 8;
                        }
                        IAVProcessService.VideoInfo videoInfo = this.LIZ;
                        if (videoInfo == null || (formatName = videoInfo.getFormatName()) == null) {
                            formatName = "unkonw";
                        }
                        IAVProcessService.VideoInfo videoInfo2 = this.LIZ;
                        if (videoInfo2 != null) {
                            duration = videoInfo2.getDuration();
                        } else {
                            duration = 0;
                        }
                        CommentCompileUtils.LIZ.remove(videoId2);
                        if (z) {
                            compileListener2.onCompileResult(true, 0, "compile done", outPutPath, i2, f);
                            C520870KOc.LIZ.LJFF(1, formatName, videoId2, j, bitrate, 0, duration);
                            return;
                        }
                        IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener2, false, i, str9, null, i2, f, 8, null);
                        C520870KOc.LIZ.LJFF(0, formatName, videoId2, j, bitrate, i, duration);
                        String str11 = videoFilePath;
                        String str12 = str8;
                        if (str12 == null) {
                            str12 = "";
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("nle compile error error=");
                        sb5.append(i2);
                        sb5.append(" ext=");
                        sb5.append(i);
                        sb5.append(" f=");
                        sb5.append(f);
                        sb5.append(" msg=");
                        sb5.append(str9);
                        CommentCompileUtils.LJ(str11, str12, StringBuilderCache.release(sb5));
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
