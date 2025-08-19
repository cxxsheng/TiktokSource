package com.ss.android.ugc.aweme.discover.hotspot_ai;

import X.C885760YiB;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HotSpotDynamicTab {

    @SerializedName("tab_id")
    public String LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSpotDynamicTab)) {
            return false;
        }
        HotSpotDynamicTab hotSpotDynamicTab = (HotSpotDynamicTab) obj;
        return Intrinsics.areEqual(this.LIZ, hotSpotDynamicTab.LIZ) && Intrinsics.areEqual(this.LIZIZ, hotSpotDynamicTab.LIZIZ) && Intrinsics.areEqual(this.LIZJ, hotSpotDynamicTab.LIZJ) && Intrinsics.areEqual(this.LIZLLL, hotSpotDynamicTab.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotDynamicTab(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", requestPath=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public HotSpotDynamicTab() {
        this(null, null, null, null);
    }

    public final String LIZIZ() {
        String str = this.LIZ;
        if (str == null) {
            String str2 = this.LIZJ;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return str;
    }

    public final boolean LJFF() {
        return Intrinsics.areEqual(this.LIZ, "ai_tab");
    }

    public final boolean LJI() {
        return Intrinsics.areEqual(this.LIZ, "discussion_tab");
    }

    public final boolean LJII() {
        return Intrinsics.areEqual(this.LIZ, "general_tab");
    }

    public final HashMap<String, String> LJIIIIZZ() {
        String str = this.LIZLLL;
        if (str != null) {
            return C885760YiB.LIZ(str);
        }
        return new HashMap<>();
    }

    public final Pair<String, String> LIZ(boolean z) {
        if (z) {
            return new Pair<>(((HashMap) this.LJFF.getValue()).get("light_selected"), ((HashMap) this.LJFF.getValue()).get("dark_selected"));
        }
        return new Pair<>(((HashMap) this.LJFF.getValue()).get("light_unselected"), ((HashMap) this.LJFF.getValue()).get("dark_unselected"));
    }

    public HotSpotDynamicTab(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 104));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 105));
    }
}
