package com.ss.android.ugc.aweme.sticker.flashmob;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobTypeExtraData {
    public static final Companion Companion = new Companion();

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("activity_schema")
    public final String LIZIZ;

    @SerializedName("flash_edit_type")
    public final Boolean LIZJ;

    @SerializedName("panel_single_btn")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobTypeExtraData)) {
            return false;
        }
        FlashMobTypeExtraData flashMobTypeExtraData = (FlashMobTypeExtraData) obj;
        return Intrinsics.areEqual(this.LIZ, flashMobTypeExtraData.LIZ) && Intrinsics.areEqual(this.LIZIZ, flashMobTypeExtraData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, flashMobTypeExtraData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, flashMobTypeExtraData.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean getEditType() {
        return this.LIZJ;
    }

    public FlashMobTypeExtraData() {
        this(null, null, null, null);
    }

    public final String toString() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static final class Companion {
        public final FlashMobTypeExtraData fromJson(String str) {
            boolean z;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            try {
                return (FlashMobTypeExtraData) GsonUtil.fromJson(str, FlashMobTypeExtraData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla1.fla33", "fj", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "Tools-Client.sticker", Log.getStackTraceString(e));
                return null;
            }
        }
    }

    public FlashMobTypeExtraData(String str, String str2, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
    }
}
