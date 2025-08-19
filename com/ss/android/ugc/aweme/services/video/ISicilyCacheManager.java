package com.ss.android.ugc.aweme.services.video;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface ISicilyCacheManager {

    public interface LazyNotifier {
        void onAnchorInfoLoaded(String str);
    }

    String observeAnchorLoad(LifecycleOwner lifecycleOwner, String str, String str2, LazyNotifier lazyNotifier);

    void preloadAnchorInfo(String str, String str2, String str3);

    public static final class SicilyAnchorResponse {

        @SerializedName("effect_id")
        public final String effectId;

        @SerializedName("effect_name")
        public final String effectName;

        public final SicilyAnchorResponse copy(String str, String str2) {
            return new SicilyAnchorResponse(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SicilyAnchorResponse)) {
                return false;
            }
            SicilyAnchorResponse sicilyAnchorResponse = (SicilyAnchorResponse) obj;
            return Intrinsics.areEqual(this.effectId, sicilyAnchorResponse.effectId) && Intrinsics.areEqual(this.effectName, sicilyAnchorResponse.effectName);
        }

        public int hashCode() {
            String str = this.effectId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.effectName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SicilyAnchorResponse(effectId=");
            sb.append(this.effectId);
            sb.append(", effectName=");
            sb.append(this.effectName);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getEffectId() {
            return this.effectId;
        }

        public final String getEffectName() {
            return this.effectName;
        }

        public SicilyAnchorResponse(String str, String str2) {
            this.effectId = str;
            this.effectName = str2;
        }
    }
}
