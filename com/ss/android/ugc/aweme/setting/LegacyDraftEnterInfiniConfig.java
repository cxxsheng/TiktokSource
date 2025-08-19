package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

@ABKey("studio_old_draft_to_infini_config")
/* loaded from: classes11.dex */
public final class LegacyDraftEnterInfiniConfig {
    public static final LegacyDraftEnterInfiniConfig INSTANCE = new LegacyDraftEnterInfiniConfig();

    @Group(english = "default", isDefault = true, value = "默认")
    public static final LegacyDraftConvertConfig DEFAULT = new LegacyDraftConvertConfig(true, true, null, true, null);
    public static final Lazy libraValue$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(354));

    public static final class LegacyDraftConvertConfig {

        @SerializedName("disable_content_type")
        public final String[] disableContentType;

        @SerializedName("enable_mv")
        public final boolean enableMv;

        @SerializedName("enable_old_live_photo")
        public final boolean enableOldLivePhoto;

        @SerializedName("failed_toast_txt")
        public final String failedToastTxt;

        @SerializedName("opti_rgba")
        public final boolean optiRgba;

        public final LegacyDraftConvertConfig copy(boolean z, boolean z2, String[] strArr, boolean z3, String str) {
            return new LegacyDraftConvertConfig(z, z2, strArr, z3, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LegacyDraftConvertConfig)) {
                return false;
            }
            LegacyDraftConvertConfig legacyDraftConvertConfig = (LegacyDraftConvertConfig) obj;
            return this.enableMv == legacyDraftConvertConfig.enableMv && this.enableOldLivePhoto == legacyDraftConvertConfig.enableOldLivePhoto && Intrinsics.areEqual(this.disableContentType, legacyDraftConvertConfig.disableContentType) && this.optiRgba == legacyDraftConvertConfig.optiRgba && Intrinsics.areEqual(this.failedToastTxt, legacyDraftConvertConfig.failedToastTxt);
        }

        public int hashCode() {
            int i = (((this.enableMv ? 1231 : 1237) * 31) + (this.enableOldLivePhoto ? 1231 : 1237)) * 31;
            String[] strArr = this.disableContentType;
            int iHashCode = (((i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31) + (this.optiRgba ? 1231 : 1237)) * 31;
            String str = this.failedToastTxt;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LegacyDraftConvertConfig(enableMv=");
            sb.append(this.enableMv);
            sb.append(", enableOldLivePhoto=");
            sb.append(this.enableOldLivePhoto);
            sb.append(", disableContentType=");
            sb.append(Arrays.toString(this.disableContentType));
            sb.append(", optiRgba=");
            sb.append(this.optiRgba);
            sb.append(", failedToastTxt=");
            sb.append(this.failedToastTxt);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String[] getDisableContentType() {
            return this.disableContentType;
        }

        public final boolean getEnableMv() {
            return this.enableMv;
        }

        public final boolean getEnableOldLivePhoto() {
            return this.enableOldLivePhoto;
        }

        public final String getFailedToastTxt() {
            return this.failedToastTxt;
        }

        public final boolean getOptiRgba() {
            return this.optiRgba;
        }

        public LegacyDraftConvertConfig() {
            this(true, true, null, true, null);
        }

        public LegacyDraftConvertConfig(boolean z, boolean z2, String[] strArr, boolean z3, String str) {
            this.enableMv = z;
            this.enableOldLivePhoto = z2;
            this.disableContentType = strArr;
            this.optiRgba = z3;
            this.failedToastTxt = str;
        }
    }

    private final LegacyDraftConvertConfig getLibraValue() {
        return (LegacyDraftConvertConfig) libraValue$delegate.getValue();
    }

    public final boolean enableMv() {
        return getLibraValue().getEnableMv();
    }

    public final boolean enableOldLivePhoto() {
        return getLibraValue().getEnableOldLivePhoto();
    }

    public final String failedToast() {
        return getLibraValue().getFailedToastTxt();
    }

    public final boolean optiRgba() {
        return getLibraValue().getOptiRgba();
    }

    public final boolean blockContentType(String str) {
        String[] disableContentType;
        if (str == null || str.length() == 0 || (disableContentType = getLibraValue().getDisableContentType()) == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains(disableContentType, str);
    }
}
