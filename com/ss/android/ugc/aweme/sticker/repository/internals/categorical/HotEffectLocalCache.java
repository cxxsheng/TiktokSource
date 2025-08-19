package com.ss.android.ugc.aweme.sticker.repository.internals.categorical;

import X.C0GCS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.image.AVFresco;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HotEffectLocalCache {
    public static final HotEffectLocalCache LIZ = new HotEffectLocalCache();
    public static final Keva LIZIZ = Keva.getRepo("EffectListLocalCache");
    public static boolean LIZJ;
    public static int LIZLLL;
    public static long LJ;
    public static HotEffectLocalCacheModel LJFF;
    public static C0GCS LJI;

    public static final class HotEffectLocalCacheModel {

        @SerializedName("cacheEffects")
        public List<Effect> cacheEffects;

        @SerializedName("saveTime")
        public long saveTime;

        private Object[] getObjects() {
            return new Object[]{this.cacheEffects, Long.valueOf(this.saveTime)};
        }

        public final HotEffectLocalCacheModel copy(List<Effect> cacheEffects, long j) {
            Intrinsics.checkNotNullParameter(cacheEffects, "cacheEffects");
            return new HotEffectLocalCacheModel(cacheEffects, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof HotEffectLocalCacheModel) {
                return CheckNpe.checkEqual(((HotEffectLocalCacheModel) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("HotEffectLocalCache$HotEffectLocalCacheModel:%s,%s", getObjects());
        }

        public final List<Effect> getCacheEffects() {
            return this.cacheEffects;
        }

        public final long getSaveTime() {
            return this.saveTime;
        }

        public final void setSaveTime(long j) {
            this.saveTime = j;
        }

        public final void setCacheEffects(List<Effect> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.cacheEffects = list;
        }

        public HotEffectLocalCacheModel(List<Effect> cacheEffects, long j) {
            Intrinsics.checkNotNullParameter(cacheEffects, "cacheEffects");
            this.cacheEffects = cacheEffects;
            this.saveTime = j;
        }
    }

    public static HotEffectLocalCacheModel LIZIZ() {
        try {
            HotEffectLocalCacheModel hotEffectLocalCacheModel = (HotEffectLocalCacheModel) CukaieManifest.LJ().fromJson(LIZIZ.getStringJustDisk("HotEffectLocalCache", ""), HotEffectLocalCacheModel.class);
            if (hotEffectLocalCacheModel != null && hotEffectLocalCacheModel.getCacheEffects() != null) {
                return hotEffectLocalCacheModel;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.rep.int47.cat19.hot44", "gfloc", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new HotEffectLocalCacheModel(new ArrayList(), -1L);
    }

    public static boolean LIZJ(Effect effect) {
        if (effect.getUnzipPath().length() > 0 && CukaieManifest.LIZLLL().getFile(effect.getUnzipPath()).exists()) {
            return true;
        }
        return false;
    }

    public final synchronized void LIZ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (LIZJ) {
            return;
        }
        if (LJFF == null) {
            HotEffectLocalCacheModel hotEffectLocalCacheModelLIZIZ = LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init cache:");
            sb.append(hotEffectLocalCacheModelLIZIZ);
            StringBuilderCache.release(sb);
            if (hotEffectLocalCacheModelLIZIZ.getCacheEffects().size() >= 30 && System.currentTimeMillis() - hotEffectLocalCacheModelLIZIZ.getSaveTime() < 172800000) {
                LIZJ = true;
                return;
            }
            LJFF = hotEffectLocalCacheModelLIZIZ;
        }
        HotEffectLocalCacheModel hotEffectLocalCacheModel = LJFF;
        if (hotEffectLocalCacheModel != null) {
            hotEffectLocalCacheModel.getCacheEffects().add(0, effect);
            LIZLLL++;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addEffect: ");
            sb2.append(effect.getName());
            sb2.append(" addTimes:");
            sb2.append(LIZLLL);
            sb2.append(" isBlockAdd:");
            sb2.append(LIZJ);
            StringBuilderCache.release(sb2);
            if (LIZLLL >= 30) {
                LIZJ = true;
            }
            LIZLLL(hotEffectLocalCacheModel, LIZJ, z);
        }
    }

    public static void LIZLLL(HotEffectLocalCacheModel hotEffectLocalCacheModel, boolean z, boolean z2) {
        if (LIZLLL < 3) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJ < 60000 && !z) {
            return;
        }
        LJ = jCurrentTimeMillis;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Effect effect : hotEffectLocalCacheModel.getCacheEffects()) {
            if (arrayList.size() < 60) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), effect.getEffectId())) {
                            break;
                        }
                    }
                }
                if (LIZJ(effect)) {
                    String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
                    if (str != null) {
                        AVFresco.INSTANCE.getClass();
                        if (AVFresco.LIZIZ(str, z2)) {
                            arrayList.add(effect);
                        }
                    }
                    arrayList2.add(effect);
                }
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (arrayList.size() < 60) {
                arrayList.add(next);
            }
        }
        hotEffectLocalCacheModel.setCacheEffects(arrayList);
        hotEffectLocalCacheModel.setSaveTime(jCurrentTimeMillis);
        LIZIZ.storeStringJustDisk("HotEffectLocalCache", GsonProtectorUtils.toJson(CukaieManifest.LJ(), hotEffectLocalCacheModel));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveLocal size:");
        sb.append(arrayList.size());
        sb.append(" dur:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" isForceSave:");
        sb.append(z);
        StringBuilderCache.release(sb);
    }
}
