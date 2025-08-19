package com.ss.android.ugc.aweme.dsp.download;

import X.C12OM;
import X.C12OU;
import X.C12OV;
import X.C12P8;
import X.C12PN;
import X.C19790512Om;
import X.C19790612On;
import X.C19790912Oq;
import X.C404380Fmb;
import X.InterfaceC19791812Oz;
import X.InterfaceC21721819sz;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.ZlinkUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* loaded from: classes35.dex */
public final class LunaDownloadDelegate {
    public boolean LIZ;
    public String LIZIZ;
    public volatile BaseTaskBuilder LIZJ;
    public final ConcurrentHashMap<Object, InterfaceC19791812Oz> LIZLLL;
    public final ConcurrentHashMap<Object, C12OM> LJ;
    public final C12OV LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final IAppDownloadService LIZJ() {
        return (IAppDownloadService) this.LJIIIIZZ.getValue();
    }

    public final DownloadInfo LIZIZ() {
        BaseTaskBuilder baseTaskBuilder = this.LIZJ;
        if (baseTaskBuilder != null) {
            return LIZJ().getDownloadInfo(baseTaskBuilder.LIZ());
        }
        return null;
    }

    public final void LJ() {
        if (this.LIZJ != null) {
            C12OV c12ov = this.LJFF;
            c12ov.LJIIIZ = -1L;
            c12ov.LIZLLL = 0L;
            c12ov.LJ = 0L;
            c12ov.LJFF = 0;
            c12ov.LJI = -1;
            LJFF(this, null);
            LJI(this, null);
            this.LIZJ = null;
        }
    }

    public LunaDownloadDelegate(String monitorScene) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        this.LIZIZ = monitorScene;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new C12OV();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 488));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 489));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(455));
    }

    public final void LJFF(Object key, LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        BaseTaskBuilder baseTaskBuilder = this.LIZJ;
        if (baseTaskBuilder != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            baseTaskBuilder.LIZJ.remove(key);
        }
        InterfaceC19791812Oz interfaceC19791812OzRemove = this.LIZLLL.remove(key);
        if (interfaceC19791812OzRemove != null && lifecycleObserver != null && (lifecycleOwner = interfaceC19791812OzRemove.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(lifecycleObserver);
        }
    }

    public final void LJI(Object key, LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        BaseTaskBuilder baseTaskBuilder = this.LIZJ;
        if (baseTaskBuilder != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            baseTaskBuilder.LIZLLL.remove(key);
        }
        C12OM c12omRemove = this.LJ.remove(key);
        if (c12omRemove != null && lifecycleObserver != null && (lifecycleOwner = c12omRemove.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(lifecycleObserver);
        }
    }

    public static void LIZ(DownloadInfo downloadInfo, String str, String str2) {
        String asString;
        JsonElement jsonElement;
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(downloadInfo.getExtra(), JsonObject.class);
            if (jsonObject != null && (jsonElement = jsonObject.get("open_url")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            C12PN c12pn = C12PN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateCBToken: parsed openUrl=");
            sb.append(asString);
            c12pn.LIZJ(StringBuilderCache.release(sb), null);
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.do.LunaDownloadDelegate", "generateCBToken", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C12PN c12pn2 = C12PN.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("generateCBToken: failed parsing open_url. extra=");
            sb2.append(downloadInfo.getExtra());
            c12pn2.LIZIZ(StringBuilderCache.release(sb2), null, e);
        }
        if (asString == null) {
            asString = "luna://luna.com/";
        }
        Uri.Builder builderBuildUpon = Uri.parse(asString).buildUpon();
        if (str != null && str.length() != 0) {
            builderBuildUpon.appendQueryParameter("aweme_sec_uid", str);
        }
        if (str2 != null && str2.length() != 0) {
            builderBuildUpon.appendQueryParameter("aweme_encrypted_did", str2);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C12PN c12pn3 = C12PN.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("generateCBToken: uri=");
        sb3.append(string);
        c12pn3.LIZJ(StringBuilderCache.release(sb3), null);
        ZlinkUtils.LIZ.getClass();
        ZlinkApi.INSTANCE.generateCBToken(string, string, new InterfaceC21721819sz() { // from class: X.12PH
            @Override // X.InterfaceC21721819sz
            public final void onFailed(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC21721819sz
            public final void onSuccess(String token) {
                Intrinsics.checkNotNullParameter(token, "token");
            }
        }, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJII(DownloadInfo downloadInfo, boolean z, LunaNotificationType type) {
        LunaApkInfo lunaApkInfoLJI;
        String value;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(type, "type");
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        if (LunaDownloadUtils.LJFF) {
            lunaApkInfoLJI = LunaDownloadUtils.LJI();
            if (lunaApkInfoLJI != null) {
                LunaDownloadUtils.LJIILLIIL();
                LunaDownloadUtils.LJIJ(lunaApkInfoLJI);
            } else {
                lunaApkInfoLJI = null;
            }
        } else {
            lunaApkInfoLJI = LunaDownloadUtils.LJIIIZ;
        }
        boolean z2 = false;
        if (lunaApkInfoLJI == null) {
            return false;
        }
        String str = lunaApkInfoLJI.b;
        Regex regex = new Regex("\\w*\\.apk");
        if (str == null) {
            str = "";
        }
        MatchResult matchResultFind$default = Regex.find$default(regex, str, 0, 2, null);
        if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null || value.length() == 0) {
            return false;
        }
        ConcurrentHashMap<Object, C12OM> concurrentHashMap = this.LJ;
        if (C12P8.LIZ() == LunaNotificationErrorType.NONE) {
            C19790612On c19790612OnLIZ = C19790512Om.LIZ();
            Lazy lazy = MusicKVUtils.LIZ;
            if (((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue() != 0) {
                float f = 60;
                if (System.currentTimeMillis() - ((Number) MusicKVUtils.LIZLLL("last_luna_download_info_Expired_time", -1L)).longValue() <= c19790612OnLIZ.LIZJ() * f * f * 1000) {
                    z2 = true;
                }
            }
        }
        concurrentHashMap.put(this, new C12OU(this, z2, z, type));
        this.LIZLLL.put(this, this.LJI.getValue());
        ConcurrentHashMap<Object, InterfaceC19791812Oz> concurrentHashMap2 = this.LIZLLL;
        ConcurrentHashMap<Object, C12OM> concurrentHashMap3 = this.LJ;
        GuideUseLunaUtils.LIZ.LJIILLIIL();
        HashMap map = new HashMap();
        map.put("is_auto_resume_by_cache", C404380Fmb.LJFF(true));
        C19790912Oq c19790912Oq = new C19790912Oq(lunaApkInfoLJI, downloadInfo, value, concurrentHashMap2, concurrentHashMap3, map);
        this.LIZJ = c19790912Oq;
        c19790912Oq.LJIIL.download(DownloadScene.APK);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047 A[PHI: r1
      0x0047: PHI (r1v53 X.12PS) = (r1v52 X.12PS), (r1v54 X.12PS), (r1v58 X.12PS) binds: [B:8:0x0033, B:10:0x0037, B:12:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1516010pRc LIZLLL(com.ss.android.ugc.aweme.utils.LunaAPKInstallScene r18, boolean r19, boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate.LIZLLL(com.ss.android.ugc.aweme.utils.LunaAPKInstallScene, boolean, boolean):X.0pRc");
    }
}
