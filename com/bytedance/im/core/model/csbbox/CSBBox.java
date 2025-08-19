package com.bytedance.im.core.model.csbbox;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBBox {

    @SerializedName("business_type")
    public BusinessBoxType LIZ;

    @SerializedName("importantUnread")
    public int LIZIZ;

    @SerializedName("unread")
    public int LIZJ;

    @SerializedName("hint")
    public Map<String, String> LIZLLL;

    @SerializedName("sortOrder")
    public long LJ;

    @SerializedName("lastMsgCreateTime")
    public long LJFF;

    @SerializedName("conversationId")
    public String LJI;

    @SerializedName("update_time")
    public long LJII;

    @SerializedName("last_unread_time")
    public long LJIIIIZZ;

    public final String LIZIZ() {
        return this.LJI;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJIIIIZZ;
    }

    public final long LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final long LJIIIIZZ() {
        return this.LJII;
    }

    public CSBBox() {
        this.LJI = "";
    }

    public final void LJIIIZ() {
        this.LIZJ = 0;
        this.LIZIZ = 0;
    }

    public final int hashCode() {
        int iHashCode;
        int i = ((this.LIZIZ * 31) + this.LIZJ) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode2 = 0;
        if (map != null) {
            iHashCode = map.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.LJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJI;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        long j3 = this.LJII;
        int i4 = (((i3 + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIIZZ;
        return i4 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CSBBox(ic=");
        sb.append(this.LIZIZ);
        sb.append(", c=");
        sb.append(this.LIZJ);
        sb.append(", hint=");
        sb.append(this.LIZLLL);
        sb.append(", order=");
        sb.append(this.LJ);
        sb.append(", lt=");
        sb.append(this.LJFF);
        sb.append(", ut=");
        sb.append(this.LJII);
        sb.append(", lut=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIILL(long j) {
        this.LJ = j;
    }

    public final void LJIIJJI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LJI = conversationId;
    }

    public final void LJIILIIL(Long l) {
        if (l != null) {
            this.LJFF = l.longValue();
        }
    }

    public final void LJIILJJIL(long j) {
        if (j > this.LJIIIIZZ) {
            this.LJIIIIZZ = j;
        }
    }

    public final void LIZ(CSBConversationUnreadResult diff) {
        Intrinsics.checkNotNullParameter(diff, "diff");
        this.LIZJ = Math.max(0, this.LIZJ + diff.LIZ);
        this.LIZIZ = Math.max(0, this.LIZIZ + diff.LIZIZ);
    }

    public final void LJIIJ(CSBConversationUnreadResult diff) {
        Intrinsics.checkNotNullParameter(diff, "diff");
        this.LIZJ = Math.max(0, this.LIZJ - diff.LIZ);
        this.LIZIZ = Math.max(0, this.LIZIZ - diff.LIZIZ);
    }

    public final void LJIILLIIL(Long l) {
        if (l != null && l.longValue() > this.LJII) {
            this.LJII = l.longValue();
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CSBBox.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.im.core.model.csbbox.CSBBox");
        CSBBox cSBBox = (CSBBox) obj;
        if (this.LIZIZ == cSBBox.LIZIZ && this.LIZJ == cSBBox.LIZJ && Intrinsics.areEqual(this.LIZLLL, cSBBox.LIZLLL) && this.LJ == cSBBox.LJ && this.LJFF == cSBBox.LJFF && Intrinsics.areEqual(this.LJI, cSBBox.LJI) && this.LJII == cSBBox.LJII && this.LJIIIIZZ == cSBBox.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public final void LJIIL(String str, Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (str != null && str.length() != 0) {
            try {
                this.LIZLLL = (Map) GsonUtil.getGson().fromJson(str, new TypeToken<Map<String, ? extends String>>() { // from class: com.bytedance.im.core.model.csbbox.CSBBox$setHint$1
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.csbbox.CSBBox", "setHint", "java/lang/Exception", ProfileManager.VERSION);
                onError.invoke(e);
            }
        }
    }

    public CSBBox(BusinessBoxType businessBoxType, long j, long j2) {
        Intrinsics.checkNotNullParameter(businessBoxType, "businessBoxType");
        this.LJI = "";
        this.LIZ = businessBoxType;
        this.LJII = j;
        this.LJIIIIZZ = j2;
    }
}
