package com.ss.android.ugc.aweme.video.local;

import O.O;
import X.C1FFQ;
import X.C1FMI;
import X.C1FMJ;
import X.C1FMK;
import Y.ACallableS1S2000000_12;
import Y.AObjectS337S0100000_50;
import Y.AObjectS755S0100000_50;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ClipLocalVideoKeyOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReason;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReasonKt;
import com.ss.android.ugc.aweme.video.bean.MockTestCondition;
import com.ss.android.ugc.aweme.video.experiment.PublishVideoCacheWriteOptSwitch;
import com.ss.android.ugc.aweme.video.experiment.SlidesLocalVideoCacheSizeFixSwitch;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* loaded from: classes47.dex */
public class LocalVideoPlayerManager implements ByteXGenericLifecycleObserver {
    public static LocalVideoPlayerManager e;
    public final LocalVideoCache a = new LocalVideoCache();
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final IAwemeService c = AwemeService.LJIJI();
    public final AObjectS337S0100000_50 d = new AObjectS337S0100000_50(this, 2);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static LocalVideoPlayerManager LIZLLL() {
        if (e == null) {
            synchronized (LocalVideoPlayerManager.class) {
                if (e == null) {
                    e = new LocalVideoPlayerManager();
                }
            }
        }
        return e;
    }

    public static boolean LJFF() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "is_local_video_play_enable", 31744, true);
        C1FFQ.LIZIZ("[LocalVideoPlayerManager:isLocalVideoPlayEnable] " + booleanValue);
        return booleanValue;
    }

    public final void LJI() {
        try {
            LIZIZ();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_local_video", 0);
            String json = GsonHelper.get().toJson(this.a.LIZ);
            C1FFQ.LIZIZ(O.C("[LocalVideoPlayerManager:saveDataState] ", json));
            sharedPreferences.edit().putString("extra_data", json).apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.loc1.loc13", "sadsta1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Map LJIIJ() {
        try {
            String string = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_local_video", 0).getString("extra_data", null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[LocalVideoPlayerManager:restoreDataState] ");
            sb.append(string);
            C1FFQ.LIZIZ(StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return (Map) GsonHelper.get().fromJson(string, new TypeToken<HashMap<String, LocalVideoUrlModel>>() { // from class: X.1009
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.loc1.loc13", "res7dsta1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZIZ() {
        if (!LJFF()) {
            return;
        }
        if (((Boolean) PublishVideoCacheWriteOptSwitch.LIZ.getValue()).booleanValue()) {
            synchronized (this) {
                if (!this.b.get()) {
                    Map mapLJIIJ = LJIIJ();
                    if (this.b.compareAndSet(false, true) && mapLJIIJ != null && !mapLJIIJ.isEmpty()) {
                        this.a.LJII(mapLJIIJ.values());
                    }
                }
            }
        } else if (!this.b.get()) {
            Map mapLJIIJ2 = LJIIJ();
            synchronized (this) {
                if (this.b.compareAndSet(false, true) && mapLJIIJ2 != null && !mapLJIIJ2.isEmpty()) {
                    this.a.LJII(mapLJIIJ2.values());
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LocalVideoPlayerManager:ensureRestoreDataState] ");
        LocalVideoCache localVideoCache = this.a;
        localVideoCache.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[LocalVideoCache] publishVideosSize: ");
        sb2.append(localVideoCache.LIZ.size());
        sb2.append(", currentSize: ");
        sb2.append(localVideoCache.LIZJ);
        sb2.append(", cacheListSize: ");
        sb2.append(localVideoCache.LIZLLL.size());
        sb2.append(", pendingExpiredTaskSize: ");
        sb2.append(localVideoCache.LIZIZ.size());
        sb2.append(", maxSize: ");
        sb2.append(LocalVideoCache.LIZLLL());
        sb2.append(", maxAge: ");
        sb2.append(LocalVideoCache.LIZJ());
        sb.append(StringBuilderCache.release(sb2));
        C1FFQ.LIZIZ(StringBuilderCache.release(sb));
    }

    public void notifyUserClearCache(String str) {
        LIZIZ();
        this.a.LJFF(str);
    }

    public boolean isFileInCache(String str) {
        LIZIZ();
        Iterator<Map.Entry<String, LocalVideoUrlModel>> it = this.a.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getValue().localPath, str)) {
                return true;
            }
        }
        return false;
    }

    public final C1FMI LJ(String str) {
        Aweme awemeById;
        if (TextUtils.isEmpty(str)) {
            C1FFQ.LIZ("[LocalVideoPlayerManager:isLocalCacheAvailable] sourceId = null");
            return new C1FMI(false, 4, null);
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        LocalVideoUrlModel localVideoUrlModelLIZIZ = this.a.LIZIZ(str);
        if (localVideoUrlModelLIZIZ == null) {
            IAwemeService iAwemeService = this.c;
            if (iAwemeService != null && (awemeById = iAwemeService.getAwemeById(str)) != null && !TextUtils.equals(awemeById.getAuthorUid(), curUserId)) {
                return new C1FMI(false, 11, null);
            }
            C1FFQ.LIZ("[LocalVideoPlayerManager:isLocalCacheAvailable] local model is null");
            return new C1FMI(false, 2, null);
        }
        if (!LJFF()) {
            C1FFQ.LIZ("[LocalVideoPlayerManager:isLocalCacheAvailable] isLocalVideoPlayEnable = false");
            return new C1FMI(false, 5, null);
        }
        this.a.getClass();
        C1FMK c1fmkLJ = LocalVideoCache.LJ(localVideoUrlModelLIZIZ);
        if (c1fmkLJ.LIZ) {
            this.a.LJIIIIZZ(str, CacheDeleteReasonKt.mapErrorCode2CacheDeleteReason(c1fmkLJ.LIZIZ), new AObjectS755S0100000_50(this, 3));
            C1FFQ.LIZ("[LocalVideoPlayerManager:isLocalCacheAvailable] isLocalVideoExpired = true");
            return new C1FMI(false, c1fmkLJ.LIZIZ, null);
        }
        C1FFQ.LIZIZ("[LocalVideoPlayerManager:isLocalCacheAvailable] getCache success");
        return new C1FMI(true, 0, localVideoUrlModelLIZIZ);
    }

    public boolean mockTest(MockTestCondition mockTestCondition) {
        LocalVideoUrlModel localVideoUrlModel;
        String str;
        LIZIZ();
        if (mockTestCondition instanceof MockTestCondition.VideoFileBroke) {
            LocalVideoUrlModel localVideoUrlModelLIZIZ = this.a.LIZIZ(((MockTestCondition.VideoFileBroke) mockTestCondition).LIZ);
            if (localVideoUrlModelLIZIZ != null && (str = localVideoUrlModelLIZIZ.localPath) != null) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.loc1.loc13", "moctes", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        } else if (mockTestCondition instanceof MockTestCondition.VideoUriNotMatch) {
            LocalVideoUrlModel localVideoUrlModelLIZIZ2 = this.a.LIZIZ(((MockTestCondition.VideoUriNotMatch) mockTestCondition).LIZ);
            if (localVideoUrlModelLIZIZ2 != null) {
                LocalVideoCache localVideoCache = this.a;
                localVideoCache.getClass();
                if (localVideoUrlModelLIZIZ2.getSourceId() != null && (localVideoUrlModel = localVideoCache.LIZ.get(localVideoUrlModelLIZIZ2.getSourceId())) != null) {
                    localVideoUrlModel.setUrlKey("MOCK_TEST");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[LocalVideoCache:updateCachePath] uri=");
                    sb.append("MOCK_TEST");
                    C1FFQ.LIZIZ(StringBuilderCache.release(sb));
                }
                LJI();
                return true;
            }
        } else if (mockTestCondition instanceof MockTestCondition.ClearCache) {
            Iterator<LocalVideoUrlModel> it = this.a.LIZ.values().iterator();
            while (it.hasNext()) {
                String str2 = it.next().localPath;
                if (str2 != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str2));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.vi.loc1.loc13", "moctes", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            this.a.LJFF("MOCK_TEST");
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ(Aweme aweme, String str) {
        if (!LJFF() || aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LocalVideoPlayerManager:putVideo] awemeId: ");
        sb.append(aweme.getAid());
        sb.append(", localPath: ");
        sb.append(str);
        sb.append(", isMainThread:");
        sb.append(ThreadUtils.isMainThread());
        C1FFQ.LIZIZ(StringBuilderCache.release(sb));
        LIZIZ();
        LocalVideoUrlModel localVideoUrlModelLIZ = LIZ(aweme.getAid(), aweme.getAuthorUid(), aweme.isVr(), aweme.getVideo());
        localVideoUrlModelLIZ.localPath = str;
        this.a.LJI(localVideoUrlModelLIZ, this.d);
        LJI();
    }

    public final void LJIIIZ(CacheDeleteReason cacheDeleteReason, final Aweme aweme) {
        if (!LJFF()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LocalVideoPlayerManager:removeVideo] awemeId: ");
        sb.append(aweme.getAid());
        sb.append(", isMainThread:");
        sb.append(ThreadUtils.isMainThread());
        C1FFQ.LIZIZ(StringBuilderCache.release(sb));
        LIZIZ();
        if (aweme.getAid() != null) {
            try {
                this.a.LJIIIIZZ(aweme.getAid(), cacheDeleteReason, new Function2() { // from class: X.1FMF
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        LocalVideoPlayerManager localVideoPlayerManager = this.a;
                        Aweme aweme2 = aweme;
                        Long l = (Long) obj2;
                        localVideoPlayerManager.LJI();
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("from", "video_cache");
                        eventJsonBuilderNewBuilder.addValuePair("remove_cache_size", l);
                        eventJsonBuilderNewBuilder.addValuePair("remove_cache_age", Long.valueOf(SystemClock.elapsedRealtime() - ((VideoUrlModel) obj).getCreateTime()));
                        eventJsonBuilderNewBuilder.addValuePair("total_size", Long.valueOf(localVideoPlayerManager.a.LIZJ + l.longValue()));
                        eventJsonBuilderNewBuilder.addValuePair("remove_reason", "userManualRemove");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_remove_local_personal_video_cache", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager", "com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager", "lambda$removeVideo$2", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/video/local/LocalVideoUrlModel;Ljava/lang/Long;)Lkotlin/Unit;", "0");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[LocalVideoPlayerManager:removeVideoFinish] awemeId: ");
                        sb2.append(aweme2.getAid());
                        sb2.append(", isMainThread:");
                        sb2.append(ThreadUtils.isMainThread());
                        C1FFQ.LIZIZ(StringBuilderCache.release(sb2));
                        return null;
                    }
                });
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.loc1.loc13", "remvi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20048713Pu LIZJ(com.ss.android.ugc.aweme.video.bean.GetPlayAddressScene r23, com.ss.android.ugc.aweme.feed.model.VideoUrlModel r24) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager.LIZJ(com.ss.android.ugc.aweme.video.bean.GetPlayAddressScene, com.ss.android.ugc.aweme.feed.model.VideoUrlModel):X.13Pu");
    }

    public final boolean LJIIJJI(String str, final String str2, final C1FMJ c1fmj) {
        String str3;
        LIZIZ();
        if (!LJ(str).LIZ) {
            str3 = null;
        } else {
            LocalVideoUrlModel localVideoUrlModelLIZIZ = this.a.LIZIZ(str);
            if (localVideoUrlModelLIZIZ == null) {
                str3 = "";
            } else {
                str3 = localVideoUrlModelLIZIZ.localPath;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[LocalVideoPlayerManager:getPlayAddress] ");
            sb.append(str3);
            C1FFQ.LIZIZ(StringBuilderCache.release(sb));
        }
        boolean z = !TextUtils.isEmpty(str3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[LocalVideoPlayerManager:tryUseLocalVideo] isLocalAvailable: ");
        sb2.append(z);
        sb2.append("awemeId: ");
        sb2.append(str);
        sb2.append("localPath: ");
        sb2.append(str3);
        sb2.append(", outputFilePath: ");
        sb2.append(str2);
        C1FFQ.LIZIZ(StringBuilderCache.release(sb2));
        if (z) {
            Task.callInBackground(new ACallableS1S2000000_12(str3, str2, 2)).continueWith(new Continuation() { // from class: X.1FMH
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    C1FMJ c1fmj2 = c1fmj;
                    String str4 = str2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[LocalVideoPlayerManager:tryUseLocalVideo] isFaulted: ");
                    sb3.append(task.isFaulted());
                    C1FFQ.LIZIZ(StringBuilderCache.release(sb3));
                    if (task.isFaulted()) {
                        c1fmj2.onFailed();
                        return null;
                    }
                    c1fmj2.onSuccess(str4);
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        return z;
    }

    public static LocalVideoUrlModel LIZ(String str, String str2, boolean z, Video video) {
        LocalVideoUrlModel localVideoUrlModel = new LocalVideoUrlModel(str);
        localVideoUrlModel.authorId = str2;
        localVideoUrlModel.setVr(z);
        if (video != null) {
            localVideoUrlModel.setDuration(video.getDuration());
            localVideoUrlModel.setWidth(Integer.valueOf(video.getWidth()));
            localVideoUrlModel.setHeight(Integer.valueOf(video.getHeight()));
            if (video.getProperPlayAddr() != null) {
                localVideoUrlModel.setUri(video.getProperPlayAddr().getUri());
                Integer num = video.isH265;
                if (num != null) {
                    localVideoUrlModel.setCodecType(num.intValue());
                }
            }
        }
        return localVideoUrlModel;
    }

    public final String LJII(String str, Integer num, Integer num2, Aweme aweme, ImageUrlStruct imageUrlStruct) {
        LocalVideoUrlModel localVideoUrlModelLIZ = null;
        uri = null;
        uri = null;
        uri = null;
        uri = null;
        uri = null;
        String uri = null;
        if (!CommonAdDataBaseUtils.LJL(aweme)) {
            if (!LJFF()) {
                return null;
            }
            if (!ClipLocalVideoKeyOpt.LIZ() && !aweme.isSlides) {
                return null;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LocalVideoPlayerManager:putSlidesVideo] awemeId: ");
        sb.append(aweme.getAid());
        sb.append(", localPath: ");
        sb.append(str);
        sb.append(", isMainThread:");
        sb.append(ThreadUtils.isMainThread());
        C1FFQ.LIZIZ(StringBuilderCache.release(sb));
        LIZIZ();
        if (imageUrlStruct != null) {
            if (ClipLocalVideoKeyOpt.LIZ()) {
                Video video = imageUrlStruct.video;
                if (video != null && video.getPlayAddr() != null && imageUrlStruct.video.getPlayAddr().getOriginUri() != null) {
                    uri = imageUrlStruct.video.getPlayAddr().getOriginUri();
                }
            } else {
                Video video2 = imageUrlStruct.video;
                if (video2 != null && video2.getPlayAddr() != null && imageUrlStruct.video.getPlayAddr().getUri() != null) {
                    uri = imageUrlStruct.video.getPlayAddr().getUri();
                }
            }
            localVideoUrlModelLIZ = LIZ(uri, aweme.getAuthorUid(), false, imageUrlStruct.video);
            if (((Boolean) SlidesLocalVideoCacheSizeFixSwitch.LIZ.getValue()).booleanValue() && num != null && num2 != null) {
                localVideoUrlModelLIZ.setWidth(num);
                localVideoUrlModelLIZ.setHeight(num2);
            }
        }
        localVideoUrlModelLIZ.localPath = str;
        this.a.LJI(localVideoUrlModelLIZ, this.d);
        LJI();
        return localVideoUrlModelLIZ.getSourceId();
    }
}
