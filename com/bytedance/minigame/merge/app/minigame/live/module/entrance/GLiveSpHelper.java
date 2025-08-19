package com.bytedance.minigame.merge.app.minigame.live.module.entrance;

import X.C0JJ3;
import X.C485420Iu1;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveSpHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public String mId;
    public final ReentrantReadWriteLock mLiveCntLock;
    public SharedPreferencesC490270J4k mSp;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public static final class LRUEntity implements Comparable<LRUEntity> {

        @SerializedName("guide_policy")
        public final long guidePolicy;

        @SerializedName("id")
        public final String id;

        @SerializedName("auto_live")
        public final boolean isAutoLive;

        @SerializedName("live_cnt")
        public final int liveCnt;

        @SerializedName("timestamp")
        public final long timestamp;

        public final LRUEntity copy(String id, long j, boolean z, long j2, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new LRUEntity(id, j, z, j2, i);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LRUEntity(id=");
            sb.append(this.id);
            sb.append(", timestamp=");
            sb.append(this.timestamp);
            sb.append(", isAutoLive=");
            sb.append(this.isAutoLive);
            sb.append(", guidePolicy=");
            sb.append(this.guidePolicy);
            sb.append(", liveCnt=");
            sb.append(this.liveCnt);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final long getGuidePolicy() {
            return this.guidePolicy;
        }

        public final String getId() {
            return this.id;
        }

        public final int getLiveCnt() {
            return this.liveCnt;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final boolean isAutoLive() {
            return this.isAutoLive;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @Override // java.lang.Comparable
        public int compareTo(LRUEntity other) {
            Intrinsics.checkNotNullParameter(other, "other");
            long j = other.timestamp;
            long j2 = this.timestamp;
            if (j > j2) {
                return 1;
            }
            if (j < j2) {
                return -1;
            }
            return 0;
        }

        public boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(LRUEntity.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSpHelper.LRUEntity");
            if (Intrinsics.areEqual(this.id, ((LRUEntity) obj).id)) {
                return true;
            }
            return false;
        }

        public LRUEntity(String id, long j, boolean z, long j2, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.timestamp = j;
            this.isAutoLive = z;
            this.guidePolicy = j2;
            this.liveCnt = i;
        }
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final boolean needShowDeepenDialog() {
        int liveCnt = getLiveCnt();
        this.ctx.getApplicationContext();
        if (liveCnt >= C485420Iu1.LJI(1L, GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.GUIDE_DIALOG_DEEPEN_CNT)) {
            return false;
        }
        return true;
    }

    public final boolean needShowFloatGuide() {
        int liveCnt = getLiveCnt();
        this.ctx.getApplicationContext();
        if (liveCnt >= C485420Iu1.LJI(5L, GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.GUIDE_FLOAT_GUIDE_CNT)) {
            return false;
        }
        return true;
    }

    private final int getLiveCnt() {
        SharedPreferencesC490270J4k sp = getSp(this.ctx.getApplicationContext(), this.service);
        String str = this.mId;
        boolean z = true;
        if (sp != null && str != null) {
            this.mLiveCntLock.readLock().lock();
            try {
                JSONObject jSONObjectOptJSONObject = new SandboxJsonObject(sp.getString("key-data", null)).toJson().optJSONObject(str);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = buildDefaultJSON(str);
                }
                updateUseTime(jSONObjectOptJSONObject);
                int iOptInt = jSONObjectOptJSONObject.optInt("live_cnt", 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLiveCnt:");
                sb.append(iOptInt);
                AppBrandLogger.d("GLive.client.m.entrance.sp", StringBuilderCache.release(sb));
                return iOptInt;
            } finally {
                this.mLiveCntLock.readLock().unlock();
            }
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getLiveCnt: failed, null==sp?");
        if (sp != null) {
            z = false;
        }
        sb2.append(z);
        sb2.append(";id=");
        sb2.append(str);
        objArr[0] = StringBuilderCache.release(sb2);
        AppBrandLogger.d("GLive.client.m.entrance.sp", objArr);
        return 0;
    }

    public final void addLiveCnt() {
        SharedPreferencesC490270J4k sp = getSp(this.ctx.getApplicationContext(), this.service);
        String str = this.mId;
        boolean z = true;
        if (sp != null && str != null) {
            this.mLiveCntLock.writeLock().lock();
            try {
                JSONObject json = new SandboxJsonObject(sp.getString("key-data", null)).toJson();
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(str);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = buildDefaultJSON(str);
                }
                updateUseTime(jSONObjectOptJSONObject);
                jSONObjectOptJSONObject.put("live_cnt", jSONObjectOptJSONObject.optInt("live_cnt", 0) + 1);
                if (jSONObjectOptJSONObject.has("first_live_ts")) {
                    jSONObjectOptJSONObject.remove("first_live_ts");
                }
                if (jSONObjectOptJSONObject.has("last_float_guide_ts")) {
                    jSONObjectOptJSONObject.remove("last_float_guide_ts");
                }
                json.put(str, jSONObjectOptJSONObject);
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sp.edit();
                sharedPreferencesEditorC490300J4n.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json), "key-data");
                sharedPreferencesEditorC490300J4n.apply();
                this.mLiveCntLock.writeLock().unlock();
                AppBrandLogger.d("GLive.client.m.entrance.sp", "addLiveCnt:succeed");
                return;
            } catch (Throwable th) {
                this.mLiveCntLock.writeLock().unlock();
                throw th;
            }
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLiveCnt: failed, null==sp?");
        if (sp != null) {
            z = false;
        }
        sb.append(z);
        sb.append(";id=");
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        AppBrandLogger.d("GLive.client.m.entrance.sp", objArr);
    }

    public final boolean canAutoShowLive() {
        boolean z;
        this.ctx.getApplicationContext();
        boolean z2 = true;
        if (C485420Iu1.LIZIZ(0, GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.AUTO_LIVE_SWITCH) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            AppBrandLogger.d("GLive.client.m.entrance.sp", "canAutoShowLive: false by sdk switch");
            return false;
        }
        SharedPreferencesC490270J4k sp = getSp(this.ctx.getApplicationContext(), this.service);
        String str = this.mId;
        if (sp != null && str != null) {
            JSONObject jSONObjectOptJSONObject = new SandboxJsonObject(sp.getString("key-data", null)).toJson().optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = buildDefaultJSON(str);
            }
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("auto_live", false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canAutoShowLive: ");
            sb.append(zOptBoolean);
            AppBrandLogger.d("GLive.client.m.entrance.sp", StringBuilderCache.release(sb));
            return zOptBoolean;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canAutoShowLive: false, null==sp?");
        if (sp != null) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(";id=");
        sb2.append(str);
        objArr[0] = StringBuilderCache.release(sb2);
        AppBrandLogger.d("GLive.client.m.entrance.sp", objArr);
        return false;
    }

    public final boolean needShowGuide2Live() {
        boolean z;
        if (HostAppInfoUtil.getHostInfo().isDebugMode()) {
            return false;
        }
        boolean z2 = true;
        if (((PermissionService) this.ctx.getService(PermissionService.class)).enableTeenMode()) {
            AppBrandLogger.d("GLive.client.m.entrance.sp", "needShowGuide: false, teen mode game");
            return false;
        }
        SharedPreferencesC490270J4k sp = getSp(this.ctx.getApplicationContext(), this.service);
        String str = this.mId;
        if (sp != null && str != null) {
            JSONObject jSONObjectOptJSONObject = new SandboxJsonObject(sp.getString("key-data", null)).toJson().optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = buildDefaultJSON(str);
            }
            long jOptLong = jSONObjectOptJSONObject.optLong("guide_policy", 0L);
            if (jOptLong == 0) {
                AppBrandLogger.d("GLive.client.m.entrance.sp", "needShowGuide: true, first show");
                return true;
            }
            if (jOptLong < 0) {
                AppBrandLogger.d("GLive.client.m.entrance.sp", "needShowGuide: false, first deny show");
                return false;
            }
            if (System.currentTimeMillis() > jOptLong) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needShowGuide: ");
            sb.append(z);
            sb.append(", normal");
            AppBrandLogger.d("GLive.client.m.entrance.sp", StringBuilderCache.release(sb));
            return z;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("needShowGuide: false, null==sp?");
        if (sp != null) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(";id=");
        sb2.append(str);
        objArr[0] = StringBuilderCache.release(sb2);
        AppBrandLogger.d("GLive.client.m.entrance.sp", objArr);
        return false;
    }

    private final JSONObject updateUseTime(JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > jSONObject.optLong("timestamp", 0L)) {
            jSONObject.put("timestamp", jCurrentTimeMillis);
        }
        return jSONObject;
    }

    private final JSONObject buildDefaultJSON(String str) {
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("id", str);
        sandboxJsonObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        sandboxJsonObject.put("auto_live", Boolean.FALSE);
        sandboxJsonObject.put("guide_policy", 0);
        sandboxJsonObject.put("live_cnt", 0);
        return sandboxJsonObject.toJson();
    }

    public final void updateAutoShowLive(boolean z) throws JSONException {
        SharedPreferencesC490270J4k sp = getSp(this.ctx.getApplicationContext(), this.service);
        String str = this.mId;
        boolean z2 = true;
        if (sp != null && str != null) {
            JSONObject json = new SandboxJsonObject(sp.getString("key-data", null)).toJson();
            JSONObject jSONObjectOptJSONObject = json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = buildDefaultJSON(str);
            }
            updateUseTime(jSONObjectOptJSONObject);
            jSONObjectOptJSONObject.put("auto_live", z);
            json.put(str, jSONObjectOptJSONObject);
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sp.edit();
            sharedPreferencesEditorC490300J4n.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json), "key-data");
            sharedPreferencesEditorC490300J4n.apply();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAutoShowLive: target=");
            sb.append(z);
            AppBrandLogger.d("GLive.client.m.entrance.sp", StringBuilderCache.release(sb));
            return;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateAutoShowLive: failed, null==sp?");
        if (sp != null) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(";id=");
        sb2.append(str);
        objArr[0] = StringBuilderCache.release(sb2);
        AppBrandLogger.d("GLive.client.m.entrance.sp", objArr);
    }

    public final void updateShowGuide2Live(boolean z) {
        SharedPreferencesC490270J4k sp = getSp(this.ctx.getApplicationContext(), this.service);
        String str = this.mId;
        boolean z2 = true;
        if (sp != null && str != null) {
            JSONObject json = new SandboxJsonObject(sp.getString("key-data", null)).toJson();
            JSONObject jSONObjectOptJSONObject = json.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = buildDefaultJSON(str);
            }
            updateUseTime(jSONObjectOptJSONObject);
            long jLJI = -1;
            long jOptLong = jSONObjectOptJSONObject.optLong("guide_policy", -1L);
            if (!z && 0 == jOptLong) {
                this.ctx.getApplicationContext();
                jLJI = (C485420Iu1.LJI(604800L, GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.GUIDE_DIALOG_SECOND_GAP) * 1000) + System.currentTimeMillis();
            }
            jSONObjectOptJSONObject.put("guide_policy", jLJI);
            json.put(str, jSONObjectOptJSONObject);
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sp.edit();
            sharedPreferencesEditorC490300J4n.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json), "key-data");
            sharedPreferencesEditorC490300J4n.apply();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateShowGuide: target=");
            sb.append(jLJI);
            AppBrandLogger.d("GLive.client.m.entrance.sp", StringBuilderCache.release(sb));
            return;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateShowGuide: failed, null==sp?");
        if (sp != null) {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(";id=");
        sb2.append(str);
        objArr[0] = StringBuilderCache.release(sb2);
        AppBrandLogger.d("GLive.client.m.entrance.sp", objArr);
    }

    public GLiveSpHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        this.mLiveCntLock = new ReentrantReadWriteLock();
    }

    private final SharedPreferencesC490270J4k getSp(Context context, GameLiveServiceImpl gameLiveServiceImpl) {
        String id;
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k = this.mSp;
        if (sharedPreferencesC490270J4k != null) {
            return sharedPreferencesC490270J4k;
        }
        synchronized (GLiveSpHelper.class) {
            SharedPreferencesC490270J4k sharedPreferencesC490270J4k2 = this.mSp;
            if (sharedPreferencesC490270J4k2 != null) {
                return sharedPreferencesC490270J4k2;
            }
            C0JJ3 userInfo$minigame_ext_live_stream_release = gameLiveServiceImpl.getMPrepareHelper$minigame_ext_live_stream_release().getUserInfo$minigame_ext_live_stream_release();
            if (userInfo$minigame_ext_live_stream_release == null) {
                return null;
            }
            if (!TextUtils.isEmpty(userInfo$minigame_ext_live_stream_release.LJII)) {
                id = CharacterUtils.md5Hex(userInfo$minigame_ext_live_stream_release.LJII);
            } else {
                if (TextUtils.isEmpty(userInfo$minigame_ext_live_stream_release.LJI)) {
                    return null;
                }
                id = CharacterUtils.md5Hex(userInfo$minigame_ext_live_stream_release.LJI);
            }
            SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(context, "g-live");
            if (sharedPreferencesC490270J4kLIZJ == null) {
                return null;
            }
            context.getApplicationContext();
            int iLIZIZ = C485420Iu1.LIZIZ(5, GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.MAX_USER_RECORD);
            this.mId = id;
            try {
                Intrinsics.checkNotNullExpressionValue(id, "id");
                lru(sharedPreferencesC490270J4kLIZJ, iLIZIZ, id);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.l.mod.ent.gli3", "gsp", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("GLive.client.m.entrance.sp", "lru exception", th);
            }
            this.mSp = sharedPreferencesC490270J4kLIZJ;
            return sharedPreferencesC490270J4kLIZJ;
        }
    }

    private final void lru(SharedPreferencesC490270J4k sharedPreferencesC490270J4k, int i, String str) throws JSONException {
        String string = sharedPreferencesC490270J4k.getString("key-data", null);
        if (string != null && !TextUtils.isEmpty(string)) {
            JSONObject jSONObject = new JSONObject(string);
            if (!jSONObject.has(str)) {
                jSONObject.put(str, buildDefaultJSON(str));
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = buildDefaultJSON(str);
                }
                updateUseTime(jSONObjectOptJSONObject);
                jSONObject.put(str, jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames == null) {
                jSONArrayNames = new JSONArray();
            }
            if (jSONArrayNames.length() <= i) {
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4k.edit();
                sharedPreferencesEditorC490300J4n.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "key-data");
                sharedPreferencesEditorC490300J4n.apply();
                return;
            }
            Gson gson = new Gson();
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayNames.length();
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, JSONArrayProtectorUtils.getString(jSONArrayNames, i2))), LRUEntity.class));
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator<LRUEntity>() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSpHelper.lru.1
                @Override // java.util.Comparator
                public int compare(LRUEntity p0, LRUEntity p1) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    if (Intrinsics.areEqual(p0.getId(), GLiveSpHelper.this.mId)) {
                        return -1;
                    }
                    if (Intrinsics.areEqual(p1.getId(), GLiveSpHelper.this.mId)) {
                        return 1;
                    }
                    return p0.compareTo(p1);
                }
            });
            int size = arrayList.size();
            while (i < size) {
                jSONObject.remove(((LRUEntity) arrayList.get(i)).getId());
                i++;
            }
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n2 = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4k.edit();
            sharedPreferencesEditorC490300J4n2.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "key-data");
            sharedPreferencesEditorC490300J4n2.apply();
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesC490270J4k.edit();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put(str, buildDefaultJSON(str));
        SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n3 = (SharedPreferencesEditorC490300J4n) editorEdit;
        sharedPreferencesEditorC490300J4n3.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(sandboxJsonObject.toJson()), "key-data");
        sharedPreferencesEditorC490300J4n3.apply();
    }
}
