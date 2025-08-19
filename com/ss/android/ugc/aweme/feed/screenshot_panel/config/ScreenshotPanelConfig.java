package com.ss.android.ugc.aweme.feed.screenshot_panel.config;

import X.C1213920haN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("screenshot_panel_config")
/* loaded from: classes20.dex */
public final class ScreenshotPanelConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C1213920haN LIZ = new C1213920haN(0, false, null, 0, null, null, 63, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS324S0000000_26.get$arr$(349));

    public static final class ItemConfig {

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String LIZ;

        @SerializedName("key")
        public String LIZIZ;

        @SerializedName("position")
        public int LIZJ;

        @SerializedName("short_title")
        public String LIZLLL;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ItemConfig)) {
                return false;
            }
            ItemConfig itemConfig = (ItemConfig) obj;
            return Intrinsics.areEqual(this.LIZ, itemConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, itemConfig.LIZIZ) && this.LIZJ == itemConfig.LIZJ && Intrinsics.areEqual(this.LIZLLL, itemConfig.LIZLLL);
        }

        public final int hashCode() {
            String str = this.LIZ;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.LIZIZ;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
            String str3 = this.LIZLLL;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ItemConfig(title=");
            sb.append(this.LIZ);
            sb.append(", key=");
            sb.append(this.LIZIZ);
            sb.append(", position=");
            sb.append(this.LIZJ);
            sb.append(", shortTitle=");
            sb.append(this.LIZLLL);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int LIZ() {
            return this.LIZJ;
        }

        public final String LIZIZ() {
            return this.LIZLLL;
        }

        public final String LIZJ() {
            return this.LIZ;
        }

        public final String getKey() {
            return this.LIZIZ;
        }

        public ItemConfig() {
            this(null, null, 0, null);
        }

        public final void LIZLLL(String str) {
            this.LIZLLL = str;
        }

        public ItemConfig(String str, String str2, int i, String str3) {
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = i;
            this.LIZLLL = str3;
        }
    }
}
