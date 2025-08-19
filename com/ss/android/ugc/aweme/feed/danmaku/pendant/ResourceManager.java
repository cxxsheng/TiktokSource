package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.AbstractC527440Kfb;
import X.C527380KfV;
import X.C527420KfZ;
import X.C527430Kfa;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuResourceDownload;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPlatformConfig;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.SimpleCopyResourceSaver$savePackageInternal$2;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuFileDownloader;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ResourceManager {
    public static final AbstractC527440Kfb LIZJ;
    public static final File LIZLLL;
    public static final File LJ;
    public static final C527430Kfa LJFF;
    public static final C527420KfZ LJI;
    public static final AbstractResourceSaver LJII;
    public final /* synthetic */ C527380KfV LIZ = new C527380KfV("rs_mgr");
    public static final ResourceManager LIZIZ = new ResourceManager();
    public static final Mutex LJIIIIZZ = MutexKt.Mutex$default(false, 1, null);

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Kff, com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Kfb, X.0Kfi] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0Kfe, com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Kfb, X.0Kfg] */
    static {
        final AbstractC527440Kfb abstractC527440Kfb = LIZJ;
        final ?? r2 = new AbstractC527440Kfb(abstractC527440Kfb) { // from class: X.0Kfg
            @Override // X.AbstractC527440Kfb
            public final Set<RemoteResource> LIZIZ(Object obj) {
                RemoteResource.Type type;
                if (!(obj instanceof C527450Kfc)) {
                    return null;
                }
                Keva keva = DanmakuFileDownloader.LIZ;
                Keva keva2 = DanmakuFileDownloader.LIZ;
                int i = keva2.getInt("test_type", 0);
                if (i != 1) {
                    if (i != 2) {
                        return SetsKt__SetsKt.emptySet();
                    }
                    type = RemoteResource.Type.ALPHA_VIDEO;
                } else {
                    type = RemoteResource.Type.LOTTIE;
                }
                String string = keva2.getString("test_url", null);
                if (string == null) {
                    return SetsKt__SetsKt.emptySet();
                }
                return SetsKt__SetsJVMKt.setOf(new RemoteResource(string, null, type, "local_test"));
            }
        };
        LIZJ = r2;
        final ?? r1 = new AbstractC527440Kfb(r2) { // from class: X.0Kfi
            @Override // X.AbstractC527440Kfb
            public final Set<RemoteResource> LIZIZ(Object obj) {
                if (!(obj instanceof C527860KgH)) {
                    return null;
                }
                C527860KgH c527860KgH = (C527860KgH) obj;
                List<C527540Kfl> listLIZJ = c527860KgH.LIZJ();
                if (listLIZJ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (C527540Kfl c527540Kfl : listLIZJ) {
                        String strLIZIZ = c527540Kfl.LIZIZ();
                        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                            RemoteResource.Type type = RemoteResource.Type.IMAGE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c527860KgH.LIZIZ());
                            sb.append('_');
                            sb.append(c527540Kfl.LIZ());
                            arrayList.add(new RemoteResource(strLIZIZ, null, type, StringBuilderCache.release(sb)));
                        }
                    }
                    Set<RemoteResource> set = CollectionsKt___CollectionsKt.toSet(arrayList);
                    if (set != null) {
                        return set;
                    }
                }
                return SetsKt__SetsKt.emptySet();
            }
        };
        LIZJ = r1;
        LIZJ = new AbstractC527440Kfb(r1) { // from class: X.0Kfh
            @Override // X.AbstractC527440Kfb
            public final Set<RemoteResource> LIZIZ(Object obj) {
                RemoteResource.Type type;
                if (!(obj instanceof C527850KgG)) {
                    return null;
                }
                C527850KgG c527850KgG = (C527850KgG) obj;
                List<C527550Kfm> listLIZJ = c527850KgG.LIZJ();
                if (listLIZJ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (C527550Kfm c527550Kfm : listLIZJ) {
                        String strLIZIZ = c527550Kfm.LIZIZ();
                        String strLIZ = c527550Kfm.LIZ();
                        int iLIZLLL = c527550Kfm.LIZLLL();
                        if (iLIZLLL != 1) {
                            if (iLIZLLL != 2) {
                                return null;
                            }
                            type = RemoteResource.Type.ALPHA_VIDEO;
                        } else {
                            type = RemoteResource.Type.LOTTIE;
                        }
                        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ) && strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c527850KgG.LIZIZ());
                            sb.append('_');
                            sb.append(c527550Kfm.LIZJ());
                            arrayList.add(new RemoteResource(strLIZIZ, strLIZ, type, StringBuilderCache.release(sb)));
                        }
                    }
                    Set<RemoteResource> set = CollectionsKt___CollectionsKt.toSet(arrayList);
                    if (set != null) {
                        return set;
                    }
                }
                return SetsKt__SetsKt.emptySet();
            }
        };
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), "danmaku_activity_resource");
        LIZLLL = file;
        LJ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext), "danmaku_activity_resource");
        if (!file.exists()) {
            file.mkdirs();
        }
        final C527430Kfa c527430Kfa = new C527430Kfa(file);
        LJFF = c527430Kfa;
        LJI = new C527420KfZ(file, c527430Kfa);
        final AbstractResourceSaver abstractResourceSaver = LJII;
        final ?? r12 = new AbstractResourceSaver(abstractResourceSaver, c527430Kfa) { // from class: X.0Kfe
            @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
            public final boolean LIZLLL(RemoteResource resource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
            public final String LIZIZ(RemoteResource resource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (StringsKt__StringsKt.contains$default((CharSequence) resource.LIZ, '.', false, 2, (Object) null)) {
                    String str = resource.LIZ;
                    String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return "tmp";
            }

            {
                Intrinsics.checkNotNullParameter(c527430Kfa, "mapper");
            }

            @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
            public final Object LJFF(RemoteResource remoteResource, File file2, Continuation<? super Unit> continuation) {
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SimpleCopyResourceSaver$savePackageInternal$2(file2, this, remoteResource, null), continuation);
                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return Unit.INSTANCE;
                }
                return objWithContext;
            }
        };
        LJII = r12;
        ?? r0 = new AbstractResourceSaver(r12, c527430Kfa) { // from class: X.0Kff
            @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
            public final String LIZIZ(RemoteResource resource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                return "png";
            }

            @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
            public final boolean LIZLLL(RemoteResource resource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (resource.LIZJ == RemoteResource.Type.IMAGE) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(c527430Kfa, "mapper");
            }

            @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
            public final Object LJFF(RemoteResource remoteResource, File file2, Continuation<? super Unit> continuation) throws IOException {
                File fileLIZ = this.LIZIZ.LIZ(remoteResource);
                if (!fileLIZ.exists()) {
                    fileLIZ.mkdirs();
                }
                IOUtils.copyFile(file2, new File(fileLIZ, "image.png"));
                AbstractResourceSaver.LIZJ(fileLIZ);
                return Unit.INSTANCE;
            }
        };
        LJII = r0;
        UnzipResourceSaver unzipResourceSaver = new UnzipResourceSaver(r0, c527430Kfa);
        LJII = unzipResourceSaver;
        LJII = new ExtractLottieJsonSaver(unzipResourceSaver, c527430Kfa);
    }

    public static File LIZ(String str) {
        if (str == null || !((Boolean) DanmakuResourceDownload.LIZ.getValue()).booleanValue()) {
            return null;
        }
        C527430Kfa c527430Kfa = LJFF;
        c527430Kfa.getClass();
        File file = new File(c527430Kfa.LIZ, Md5Utils.hexDigest(str));
        if (!new File(file, ".resource_ready").exists()) {
            return null;
        }
        return file;
    }

    public static void LIZJ(RemoteResource remoteResource) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", remoteResource.LIZ);
        jSONObject.put("resource_id", remoteResource.LIZLLL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_resource_download_succeed", jSONObject, "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager", "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager", "trackDownloadComplete", "(Lcom/ss/android/ugc/aweme/feed/danmaku/pendant/RemoteResource;)V", "0");
    }

    public static Object LIZIZ(DanmakuPlatformConfig danmakuPlatformConfig, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ResourceManager$onFetchConfig$2(danmakuPlatformConfig, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static void LIZLLL(int i, RemoteResource remoteResource) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", i);
        jSONObject.put("url", remoteResource.LIZ);
        jSONObject.put("resource_id", remoteResource.LIZLLL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_resource_download_start", jSONObject, "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager", "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager", "trackDownloadStart", "(ILcom/ss/android/ugc/aweme/feed/danmaku/pendant/RemoteResource;)V", "0");
    }
}
