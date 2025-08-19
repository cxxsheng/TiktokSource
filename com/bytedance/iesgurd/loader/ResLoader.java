package com.bytedance.iesgurd.loader;

import X.C1531150pq2;
import X.C1531160pq3;
import X.C1557450qWS;
import X.C1557480qWV;
import X.C1560060qaf;
import X.C1560340qb7;
import X.C1560420qbF;
import X.C1560580qbV;
import X.InterfaceC1557390qWM;
import android.os.AsyncTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GkFSUtils;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.TTNetImpl;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.gkfs.io.GkFSFileInputStream;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.IESGurdResFrom;
import com.bytedance.iesgurd.core.BlockType;
import com.bytedance.iesgurd.core.ResCdnCode;
import com.bytedance.iesgurd.core.ResOfflineCode;
import com.bytedance.iesgurd.loader.ResLoader;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.bytedance.iesgurd.meta.PrepareMetaPackage;
import com.bytedance.iesgurd.meta.UltraUpdateResource;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Response;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ResLoader {
    public static final Map<String, Long> LJIILIIL = new ConcurrentHashMap();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ = System.currentTimeMillis();
    public long LJFF;
    public UltraUpdateResource LJI;
    public Pair<Boolean, Long> LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public final C1557450qWS LJIIJJI;
    public final Function1<C1531150pq2, Unit> LJIIL;

    public final boolean LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('@');
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Long> map = LJIILIIL;
        Long l = (Long) ((ConcurrentHashMap) map).get(strRelease);
        if (l != null && this.LJ - l.longValue() < 1000) {
            return false;
        }
        ((ConcurrentHashMap) map).put(strRelease, Long.valueOf(this.LJ));
        return true;
    }

    public final void LIZLLL() {
        UltraUpdateResource ultraUpdateResource;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getData: ");
        sb.append(this.LJIIJJI);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        if (this.LIZ.length() != 0 && this.LIZIZ.length() != 0 && this.LIZJ.length() != 0 && this.LIZLLL.length() != 0) {
            C1531150pq2 c1531150pq2LJ = LJ(true);
            C1531160pq3 c1531160pq3 = c1531150pq2LJ.LIZ;
            if (c1531160pq3 == null) {
                LJFF("getData", c1531150pq2LJ);
                LIZJ(c1531150pq2LJ);
                return;
            }
            if (this.LJIIJJI.LJ) {
                c1531160pq3.LIZJ = ResCdnCode.ONLY_OFFLINE.getType();
                c1531160pq3.LIZLLL = "only offline";
                LIZJ(c1531150pq2LJ);
                return;
            }
            PrepareMeta prepareMetaLIZIZ = PrepareMetaManager.LIZIZ(this.LIZIZ, this.LIZJ);
            if (prepareMetaLIZIZ == null) {
                c1531160pq3.LIZJ = ResCdnCode.NO_PREPARE_META.getType();
                c1531160pq3.LIZLLL = "prepare meta not exists";
            } else {
                PrepareMetaPackage fullPackage = prepareMetaLIZIZ.getFullPackage();
                if (fullPackage != null && (ultraUpdateResource = fullPackage.getUltraUpdateResource()) != null) {
                    if (ultraUpdateResource.getSchema().length() != 0 && !ultraUpdateResource.getDomains().isEmpty() && ultraUpdateResource.getResourcePrefix().length() != 0) {
                        this.LJI = ultraUpdateResource;
                        this.LJFF = prepareMetaLIZIZ.getVersion();
                        boolean zLJI = LJI();
                        this.LJIIIZ = zLJI;
                        if (zLJI) {
                            ((Executor) GeckoExecutors.LIZLLL.getValue()).execute(new Runnable() { // from class: X.0qWT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ResLoader resLoader = this.a;
                                    C1557500qWX c1557500qWX = C1557500qWX.LIZ;
                                    String str = resLoader.LIZIZ;
                                    String str2 = resLoader.LIZJ;
                                    long j = resLoader.LJFF;
                                    long j2 = resLoader.LJ;
                                    c1557500qWX.getClass();
                                    resLoader.LJII = C1557500qWX.LIZJ(j, 0L, j2, str, str2);
                                }
                            });
                        }
                        this.LJIIIIZZ = System.currentTimeMillis();
                        if (this.LJIIJJI.LJFF) {
                            LIZIZ(0, c1531150pq2LJ);
                            return;
                        }
                        Lazy lazy = GeckoExecutors.LIZ;
                        final ALambdaS556S0200000_31 aLambdaS556S0200000_31 = new ALambdaS556S0200000_31(this, c1531150pq2LJ, 37);
                        AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: X.07nR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                Intrinsics.checkExpressionValueIsNotNull(aLambdaS556S0200000_31.invoke(), "invoke(...)");
                            }
                        });
                        return;
                    }
                    c1531160pq3.LIZJ = ResCdnCode.ULTRA_RESOURCE_ERROR.getType();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ultra resource data error: ");
                    sb2.append(ultraUpdateResource);
                    c1531160pq3.LIZLLL = StringBuilderCache.release(sb2);
                } else {
                    c1531160pq3.LIZJ = ResCdnCode.ULTRA_RESOURCE_IS_NULL.getType();
                    c1531160pq3.LIZLLL = "ultra resource is null";
                }
            }
            LJFF("getData", c1531150pq2LJ);
            LIZJ(c1531150pq2LJ);
            return;
        }
        int type = ResOfflineCode.INVALID_PARAMS.getType();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("invalid params: ");
        sb3.append(this.LIZ);
        sb3.append('-');
        sb3.append(this.LIZIZ);
        sb3.append('-');
        sb3.append(this.LIZJ);
        sb3.append('-');
        sb3.append(this.LIZLLL);
        LIZJ(new C1531150pq2(new C1531160pq3(type, StringBuilderCache.release(sb3), 12), (IESGurdResFrom) null, 0L, (String) null, 30));
    }

    public final void LIZJ(C1531150pq2 c1531150pq2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResLoader excuteCallback: ");
        sb.append(this.LJIIJJI);
        sb.append(", ");
        sb.append(c1531150pq2);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        this.LJIIL.invoke(c1531150pq2);
    }

    public final C1531150pq2 LJ(boolean z) {
        Long id;
        String str = this.LJIIJJI.LJI;
        if (str == null) {
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            str = geckoGlobalManagerInst.getAccessKeyDirs().get(this.LIZIZ);
            if (str == null || str.length() == 0) {
                return new C1531150pq2(new C1531160pq3(ResOfflineCode.ACCESS_KEY_DIR_NOT_REGISTER.getType(), "accesskey dir not register", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
            }
        }
        Keva keva = C1560340qb7.LIZ;
        ChannelMeta channelMetaLIZJ = C1560340qb7.LIZJ(this.LIZIZ, this.LIZJ);
        if (channelMetaLIZJ != null && (id = channelMetaLIZJ.getId()) != null) {
            if (channelMetaLIZJ.getForbidden()) {
                int type = ResOfflineCode.VERSION_IS_FORBIDDEN.getType();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local version is forbidden: ");
                sb.append(id);
                return new C1531150pq2(new C1531160pq3(type, StringBuilderCache.release(sb), 12), (IESGurdResFrom) null, 0L, (String) null, 30);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('/');
            sb2.append(this.LIZIZ);
            sb2.append('/');
            sb2.append(this.LIZJ);
            sb2.append('/');
            sb2.append(id);
            File file = new File(StringBuilderCache.release(sb2));
            if (!file.exists()) {
                int type2 = ResOfflineCode.NO_VERSION_FILE.getType();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("version dir not exists: ");
                sb3.append(id);
                return new C1531150pq2(new C1531160pq3(type2, StringBuilderCache.release(sb3), 12), (IESGurdResFrom) null, 0L, (String) null, 30);
            }
            if (z && GkFSUtils.LIZJ()) {
                String strLIZIZ = GkFSUtils.LIZIZ(this.LIZIZ, this.LIZJ, this.LIZLLL);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("res/");
                if (strLIZIZ == null) {
                    strLIZIZ = this.LIZLLL;
                }
                sb4.append(strLIZIZ);
                File file2 = new File(file, StringBuilderCache.release(sb4));
                if (file2.exists()) {
                    IESGurdResFrom iESGurdResFrom = IESGurdResFrom.OFFLINE;
                    long jLongValue = id.longValue();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("res/");
                    sb5.append(this.LIZLLL);
                    C1531150pq2 c1531150pq2 = new C1531150pq2((C1531160pq3) null, iESGurdResFrom, jLongValue, new File(file, StringBuilderCache.release(sb5)).getAbsolutePath(), 16);
                    c1531150pq2.LJ = new GkFSFileInputStream(file2);
                    return c1531150pq2;
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("res/");
            sb6.append(this.LIZLLL);
            File file3 = new File(file, StringBuilderCache.release(sb6));
            if (!file3.exists()) {
                int type3 = ResOfflineCode.NO_BUNDLE_FILE.getType();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("bundle file not exists: ");
                sb7.append(id);
                sb7.append('-');
                sb7.append(this.LIZLLL);
                return new C1531150pq2(new C1531160pq3(type3, StringBuilderCache.release(sb7), 12), (IESGurdResFrom) null, 0L, (String) null, 30);
            }
            AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
            if (appSettingsManagerInst.isCheckFileBrokenNew()) {
                try {
                    C1560420qbF.LIZ(file3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.iesgurd.loa.ResLoader", "getOfflineData", "java/lang/Throwable", ProfileManager.VERSION);
                    C1560420qbF.LJFF(file3, this.LIZIZ, this.LIZJ, this.LIZLLL);
                    Map<String, InterfaceC1557390qWM> map = IESGurdKit.LIZ;
                    IESGurdKit.LIZ(this.LIZIZ, this.LIZJ);
                    return new C1531150pq2(new C1531160pq3(ResOfflineCode.CHECK_FILE_BROKEN.getType(), "file was broken", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
                }
            }
            C1531150pq2 c1531150pq22 = new C1531150pq2((C1531160pq3) null, IESGurdResFrom.OFFLINE, id.longValue(), file3.getAbsolutePath(), 16);
            if (z) {
                c1531150pq22.LJ = new FileInputStream(file3);
            }
            return c1531150pq22;
        }
        PrepareMeta prepareMetaLIZIZ = PrepareMetaManager.LIZIZ(this.LIZIZ, this.LIZJ);
        if (prepareMetaLIZIZ != null) {
            BlockType blockType = prepareMetaLIZIZ.getBlockType();
            if (blockType != null) {
                int i = C1560580qbV.LIZ[blockType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                return new C1531150pq2(new C1531160pq3(ResOfflineCode.BLOCK_BY_OCCASION_UPDATE.getType(), "block by occasion update", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
                            }
                        } else {
                            return new C1531150pq2(new C1531160pq3(ResOfflineCode.BLOCK_BY_LOW_STORAGE.getType(), "block by low storage", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
                        }
                    } else {
                        return new C1531150pq2(new C1531160pq3(ResOfflineCode.BLOCK_BY_CLEAN_BLOCK_LIST.getType(), "block by clean blocklist", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
                    }
                } else {
                    return new C1531150pq2(new C1531160pq3(ResOfflineCode.BLOCK_BY_ON_DEMAND.getType(), "block by on demand", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
                }
            }
            if (C1560060qaf.LIZIZ(this.LIZIZ, this.LIZJ)) {
                return new C1531150pq2(new C1531160pq3(ResOfflineCode.UPDATING.getType(), "updating", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
            }
            return new C1531150pq2(new C1531160pq3(ResOfflineCode.WAIT_UPDATE.getType(), "wait update", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
        }
        return new C1531150pq2(new C1531160pq3(ResOfflineCode.NO_PREPARE_META.getType(), "prepare meta not exists", 12), (IESGurdResFrom) null, 0L, (String) null, 30);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResLoader(C1557450qWS c1557450qWS, Function1<? super C1531150pq2, Unit> function1) {
        this.LJIIJJI = c1557450qWS;
        this.LJIIL = function1;
        this.LIZ = c1557450qWS.LIZ;
        this.LIZIZ = c1557450qWS.LIZIZ;
        this.LIZJ = c1557450qWS.LIZJ;
        this.LIZLLL = c1557450qWS.LIZLLL;
    }

    public final void LJFF(final String str, final C1531150pq2 c1531150pq2) {
        if (!LJI()) {
            return;
        }
        ((Executor) GeckoExecutors.LIZLLL.getValue()).execute(new Runnable() { // from class: X.0qWQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, IOException {
                long j;
                C1531150pq2 c1531150pq22 = c1531150pq2;
                if (c1531150pq22.LIZIZ == IESGurdResFrom.OFFLINE) {
                    j = c1531150pq22.LIZJ;
                } else {
                    j = 0;
                }
                C1557500qWX c1557500qWX = C1557500qWX.LIZ;
                ResLoader resLoader = this.a;
                String str2 = resLoader.LIZIZ;
                String str3 = resLoader.LIZJ;
                long j2 = c1531150pq22.LIZJ;
                long j3 = resLoader.LJ;
                c1557500qWX.getClass();
                Pair pairLIZJ = C1557500qWX.LIZJ(j2, j, j3, str2, str3);
                ResLoader resLoader2 = this.a;
                JSONObject jSONObjectLIZ = C1557500qWX.LIZ(resLoader2.LIZIZ, resLoader2.LIZJ, Long.valueOf(c1531150pq2.LIZJ), str, pairLIZJ);
                if (jSONObjectLIZ != null) {
                    this.a.LIZ(jSONObjectLIZ, c1531150pq2.LIZ);
                    jSONObjectLIZ.put("res_from", c1531150pq2.LIZIZ.name());
                    C1531150pq2 c1531150pq23 = c1531150pq2;
                    if (c1531150pq23.LIZIZ == IESGurdResFrom.OFFLINE_FROM_CDN) {
                        jSONObjectLIZ.put("offline_from_cdn_url", c1531150pq23.LIZLLL);
                    }
                    C1559850qaK.LIZJ("geckosdk_resource_access_stats", jSONObjectLIZ);
                }
            }
        });
    }

    public final void LIZ(JSONObject jSONObject, C1531160pq3 c1531160pq3) throws JSONException {
        jSONObject.put("tag", this.LIZ);
        jSONObject.put("bundle", this.LIZLLL);
        if (c1531160pq3 != null) {
            jSONObject.put("offline_error_code", c1531160pq3.LIZ);
            jSONObject.put("offline_error_message", c1531160pq3.LIZIZ);
            int i = c1531160pq3.LIZJ;
            if (i != 0) {
                jSONObject.put("cdn_error_code", i);
            }
            String str = c1531160pq3.LIZLLL;
            if (str != null) {
                jSONObject.put("cdn_error_message", str);
            }
        }
    }

    public final void LIZIZ(int i, final C1531150pq2 c1531150pq2) {
        Response response;
        UltraUpdateResource ultraUpdateResource = this.LJI;
        if (ultraUpdateResource == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resource");
        }
        final String url = ultraUpdateResource.getUrl(i, this.LIZJ, this.LIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offline_from_cdn，get url: ");
        sb.append(url);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        final C1557480qWV c1557480qWVLIZ = TTNetImpl.LIZ(url);
        int i2 = c1557480qWVLIZ.LIZ;
        if (200 <= i2 && 299 >= i2 && (response = c1557480qWVLIZ.LIZJ) != null && response.getBody() != null) {
            final C1531150pq2 c1531150pq22 = new C1531150pq2(c1531150pq2.LIZ, IESGurdResFrom.OFFLINE_FROM_CDN, this.LJFF, url, c1557480qWVLIZ.LIZJ.getBody().in());
            if (this.LJIIIZ) {
                ((Executor) GeckoExecutors.LIZLLL.getValue()).execute(new Runnable() { // from class: X.0qWP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C1557500qWX c1557500qWX = C1557500qWX.LIZ;
                        ResLoader resLoader = this.a;
                        String str = resLoader.LIZIZ;
                        String str2 = resLoader.LIZJ;
                        Long lValueOf = Long.valueOf(c1531150pq22.LIZJ);
                        Pair<Boolean, Long> pair = this.a.LJII;
                        if (pair == null) {
                            Intrinsics.throwNpe();
                        }
                        c1557500qWX.getClass();
                        JSONObject jSONObjectLIZ = C1557500qWX.LIZ(str, str2, lValueOf, "getData", pair);
                        if (jSONObjectLIZ != null) {
                            this.a.LIZ(jSONObjectLIZ, c1531150pq22.LIZ);
                            jSONObjectLIZ.put("res_from", c1531150pq22.LIZIZ.name());
                            jSONObjectLIZ.put("offline_from_cdn_url", url);
                            jSONObjectLIZ.put("offline_from_cdn_http_status", c1557480qWVLIZ.LIZ);
                            jSONObjectLIZ.put("offline_from_cdn_duration", System.currentTimeMillis() - this.a.LJIIIIZZ);
                            jSONObjectLIZ.put("offline_from_cdn_failed_times", this.a.LJIIJ);
                            C1559850qaK.LIZJ("geckosdk_resource_access_stats", jSONObjectLIZ);
                        }
                    }
                });
            }
            LIZJ(c1531150pq22);
            return;
        }
        if (!ArraysKt___ArraysKt.contains(new Integer[]{400, 404, 412}, Integer.valueOf(c1557480qWVLIZ.LIZ))) {
            UltraUpdateResource ultraUpdateResource2 = this.LJI;
            if (ultraUpdateResource2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resource");
            }
            if (i < ultraUpdateResource2.getDomains().size() - 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("offline_from_cdn，get url failed: ");
                sb2.append(url);
                sb2.append(", ");
                sb2.append(c1557480qWVLIZ.LIZ);
                sb2.append(", ");
                sb2.append(c1557480qWVLIZ.LIZIZ);
                GeckoLogger.LJFF(StringBuilderCache.release(sb2));
                this.LJIIJ++;
                LIZIZ(i + 1, c1531150pq2);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("offline_from_cdn，all url failed: ");
        sb3.append(url);
        sb3.append(", ");
        sb3.append(c1557480qWVLIZ.LIZ);
        sb3.append(", ");
        sb3.append(c1557480qWVLIZ.LIZIZ);
        GeckoLogger.LJFF(StringBuilderCache.release(sb3));
        C1531160pq3 c1531160pq3 = c1531150pq2.LIZ;
        if (c1531160pq3 == null) {
            Intrinsics.throwNpe();
        }
        c1531160pq3.LIZJ = c1557480qWVLIZ.LIZ;
        c1531150pq2.LIZ.LIZLLL = c1557480qWVLIZ.LIZIZ;
        if (this.LJIIIZ) {
            ((Executor) GeckoExecutors.LIZLLL.getValue()).execute(new Runnable() { // from class: X.0qWP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C1557500qWX c1557500qWX = C1557500qWX.LIZ;
                    ResLoader resLoader = this.a;
                    String str = resLoader.LIZIZ;
                    String str2 = resLoader.LIZJ;
                    Long lValueOf = Long.valueOf(c1531150pq2.LIZJ);
                    Pair<Boolean, Long> pair = this.a.LJII;
                    if (pair == null) {
                        Intrinsics.throwNpe();
                    }
                    c1557500qWX.getClass();
                    JSONObject jSONObjectLIZ = C1557500qWX.LIZ(str, str2, lValueOf, "getData", pair);
                    if (jSONObjectLIZ != null) {
                        this.a.LIZ(jSONObjectLIZ, c1531150pq2.LIZ);
                        jSONObjectLIZ.put("res_from", c1531150pq2.LIZIZ.name());
                        jSONObjectLIZ.put("offline_from_cdn_url", url);
                        jSONObjectLIZ.put("offline_from_cdn_http_status", c1557480qWVLIZ.LIZ);
                        jSONObjectLIZ.put("offline_from_cdn_duration", System.currentTimeMillis() - this.a.LJIIIIZZ);
                        jSONObjectLIZ.put("offline_from_cdn_failed_times", this.a.LJIIJ);
                        C1559850qaK.LIZJ("geckosdk_resource_access_stats", jSONObjectLIZ);
                    }
                }
            });
        }
        LIZJ(c1531150pq2);
    }
}
