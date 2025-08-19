package com.ss.android.ugc.aweme.feed.anchor.framework.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_anchor_container_max_width_opt")
/* loaded from: classes13.dex */
public final class FeedAnchorFrameworkContainerMaxWidthOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final Config LIZ = new Config(false, false, new Integer[0], new Integer[0], 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(522));

    public static final class Config {

        @SerializedName("black_type_list")
        public final Integer[] blackTypeList;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("enable_all_type")
        public final boolean enableAllType;

        @SerializedName("layer")
        public final int layer;

        @SerializedName("white_type_list")
        public final Integer[] whiteTypeList;

        public final Config copy(boolean z, boolean z2, Integer[] whiteTypeList, Integer[] blackTypeList, int i) {
            Intrinsics.checkNotNullParameter(whiteTypeList, "whiteTypeList");
            Intrinsics.checkNotNullParameter(blackTypeList, "blackTypeList");
            return new Config(z, z2, whiteTypeList, blackTypeList, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enable == config.enable && this.enableAllType == config.enableAllType && Intrinsics.areEqual(this.whiteTypeList, config.whiteTypeList) && Intrinsics.areEqual(this.blackTypeList, config.blackTypeList) && this.layer == config.layer;
        }

        public int hashCode() {
            return ((((((((this.enable ? 1231 : 1237) * 31) + (this.enableAllType ? 1231 : 1237)) * 31) + Arrays.hashCode(this.whiteTypeList)) * 31) + Arrays.hashCode(this.blackTypeList)) * 31) + this.layer;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", enableAllType=");
            sb.append(this.enableAllType);
            sb.append(", whiteTypeList=");
            sb.append(Arrays.toString(this.whiteTypeList));
            sb.append(", blackTypeList=");
            sb.append(Arrays.toString(this.blackTypeList));
            sb.append(", layer=");
            sb.append(this.layer);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer[] getBlackTypeList() {
            return this.blackTypeList;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnableAllType() {
            return this.enableAllType;
        }

        public final int getLayer() {
            return this.layer;
        }

        public final Integer[] getWhiteTypeList() {
            return this.whiteTypeList;
        }

        public Config() {
            this(false, false, new Integer[0], new Integer[0], 0);
        }

        public Config(boolean z, boolean z2, Integer[] whiteTypeList, Integer[] blackTypeList, int i) {
            Intrinsics.checkNotNullParameter(whiteTypeList, "whiteTypeList");
            Intrinsics.checkNotNullParameter(blackTypeList, "blackTypeList");
            this.enable = z;
            this.enableAllType = z2;
            this.whiteTypeList = whiteTypeList;
            this.blackTypeList = blackTypeList;
            this.layer = i;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Layer {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Layer[] $VALUES;
        public static final Layer NORMAL;
        public static final Layer SOFTADS;
        public static final Layer UNKNOWN;
        public final int value;

        public static EnumEntries<Layer> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Layer[] values() {
            return (Layer[]) $VALUES.clone();
        }

        static {
            Layer layer = new Layer("UNKNOWN", 0, 0);
            UNKNOWN = layer;
            Layer layer2 = new Layer("NORMAL", 1, 1);
            NORMAL = layer2;
            Layer layer3 = new Layer("SOFTADS", 2, 2);
            SOFTADS = layer3;
            Layer[] layerArr = {layer, layer2, layer3};
            $VALUES = layerArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layerArr);
        }

        public static Layer valueOf(String str) {
            return (Layer) Enum.valueOf(Layer.class, str);
        }

        public Layer(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
