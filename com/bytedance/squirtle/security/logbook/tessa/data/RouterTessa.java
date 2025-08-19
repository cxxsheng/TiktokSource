package com.bytedance.squirtle.security.logbook.tessa.data;

import X.AnonymousClass0262;
import X.C1242140iJt;
import X.C447801hx;
import X.C5743025q;
import com.bytedance.squirtle.security.logbook.config.RouterLogbookConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouterTessa {
    public transient TessaStatus LIZ = TessaStatus.Dirty;
    public final transient ReentrantReadWriteLock LIZIZ = new ReentrantReadWriteLock();

    @SerializedName("identifier")
    public final String LIZJ;

    @SerializedName("type")
    public final Set<String> LIZLLL;

    @SerializedName("feature_tags")
    public final Set<String> LJ;

    @SerializedName("destination_page")
    public final Set<String> LJFF;

    @SerializedName("featured_params")
    public final Map<String, Set<String>> LJI;

    @SerializedName("param_keys")
    public final Map<String, Set<String>> LJII;

    /* loaded from: classes16.dex */
    public enum TessaStatus {
        Dirty,
        Clean
    }

    public final Object[] LJI() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RouterTessa) {
            return CheckNpe.checkEqual(((RouterTessa) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouterTessa:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final Set<String> LIZLLL() {
        return this.LJFF;
    }

    public final Set<String> LJ() {
        return this.LJ;
    }

    public final Map<String, Set<String>> LJFF() {
        return this.LJI;
    }

    public final Map<String, Set<String>> LJII() {
        return this.LJII;
    }

    public final Set<String> LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final RouterTessa LIZIZ() {
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            String str = this.LIZJ;
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(this.LIZLLL);
            Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(this.LJ);
            Set mutableSet3 = CollectionsKt___CollectionsKt.toMutableSet(this.LJFF);
            Map<String, Set<String>> map = this.LJI;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), CollectionsKt___CollectionsKt.toMutableSet(entry.getValue())));
            }
            return new RouterTessa(str, mutableSet, mutableSet2, mutableSet3, MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(arrayList)), MapsKt__MapsKt.toMutableMap(this.LJII));
        } finally {
            lock.unlock();
        }
    }

    public final int LIZ() {
        RouterLogbookConfig routerLogbookConfig = AnonymousClass0262.LIZ;
        if (AnonymousClass0262.LIZ.LJFF().isEmpty()) {
            return 1;
        }
        Map<String, ?> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("identifier", this.LIZJ), TuplesKt.to("type", this.LIZLLL), TuplesKt.to("destination_page", this.LJFF), TuplesKt.to("featured_params", this.LJI), TuplesKt.to("feature_tags", this.LJ), TuplesKt.to("param_keys", this.LJII));
        int iMin = UserPublishActiveness.INVALID_VALUE;
        for (C5743025q c5743025q : AnonymousClass0262.LIZ.LJFF()) {
            if (c5743025q.LIZJ(mapMapOf) && (iMin = Math.min(iMin, c5743025q.LIZIZ())) == 1) {
                return 1;
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("identifier", this.LIZJ);
        if (!this.LIZLLL.isEmpty()) {
            jSONObject.put("type", CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL, "|", null, null, 0, null, null, 62, null));
        }
        if (!this.LJ.isEmpty()) {
            jSONObject.put("feature_tags", CollectionsKt___CollectionsKt.joinToString$default(this.LJ, "|", null, null, 0, null, null, 62, null));
        }
        if (!this.LJFF.isEmpty()) {
            jSONObject.put("destination_page", CollectionsKt___CollectionsKt.joinToString$default(this.LJFF, "|", null, null, 0, null, null, 62, null));
        }
        if (!this.LJI.isEmpty()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Set<String>> entry : this.LJI.entrySet()) {
                jSONObject2.put(entry.getKey(), CollectionsKt___CollectionsKt.joinToString$default(entry.getValue(), "|", null, null, 0, null, null, 62, null));
            }
            jSONObject.put("featured_params", jSONObject2);
        }
        return jSONObject;
    }

    public final C1242140iJt LJIIIZ(RouterTessa routerTessa, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ReentrantReadWriteLock.ReadLock lock = routerTessa.LIZIZ.readLock();
        lock.lock();
        try {
            if (!Intrinsics.areEqual(this.LIZJ, routerTessa.LIZJ)) {
                return null;
            }
            Set setSubtract = CollectionsKt___CollectionsKt.subtract(routerTessa.LIZLLL, this.LIZLLL);
            if (!this.LIZLLL.addAll(routerTessa.LIZLLL)) {
                z = false;
            } else {
                z = true;
            }
            Set setSubtract2 = CollectionsKt___CollectionsKt.subtract(routerTessa.LJ, this.LJ);
            if (!this.LJ.addAll(routerTessa.LJ) && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            Set setSubtract3 = CollectionsKt___CollectionsKt.subtract(routerTessa.LJFF, this.LJFF);
            if (!this.LJFF.addAll(routerTessa.LJFF) && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            Map<String, Set<String>> mapLIZ = C447801hx.LIZ(this.LJI, routerTessa.LJI);
            if (!(!mapLIZ.isEmpty()) && !z3) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!C447801hx.LIZIZ(this.LJII, routerTessa.LJII) && !z4) {
                return null;
            }
            this.LIZ = TessaStatus.Dirty;
            return new C1242140iJt(new RouterTessa(this.LIZJ, CollectionsKt___CollectionsKt.toMutableSet(setSubtract), CollectionsKt___CollectionsKt.toMutableSet(setSubtract2), CollectionsKt___CollectionsKt.toMutableSet(setSubtract3), mapLIZ, new LinkedHashMap()), str, "update");
        } finally {
            lock.unlock();
        }
    }

    public RouterTessa(String str, Set<String> set, Set<String> set2, Set<String> set3, Map<String, Set<String>> map, Map<String, Set<String>> map2) {
        this.LIZJ = str;
        this.LIZLLL = set;
        this.LJ = set2;
        this.LJFF = set3;
        this.LJI = map;
        this.LJII = map2;
    }
}
