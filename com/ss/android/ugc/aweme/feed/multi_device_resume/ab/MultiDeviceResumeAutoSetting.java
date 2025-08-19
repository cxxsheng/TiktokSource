package com.ss.android.ugc.aweme.feed.multi_device_resume.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("multi_device_auto_continue_play_support_setting")
/* loaded from: classes2.dex */
public final class MultiDeviceResumeAutoSetting {
    public static final MultiDeviceResumeAutoSetting INSTANCE = new MultiDeviceResumeAutoSetting();

    @Group(isDefault = true, value = "默认展示")
    public static final PlayableStuckCheckInfo DEFAULT = new PlayableStuckCheckInfo(false, 30, null, null);
    public static final Lazy settingData$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(241));

    public static final class PlayableStuckCheckInfo {

        @SerializedName("duration_category")
        public final ArrayList<Map<String, Integer>> durationCategory;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("exclude_aweme_type")
        public final ArrayList<Integer> excludeAwemeType;

        @SerializedName("play_progress")
        public final int playProgress;

        public final PlayableStuckCheckInfo copy(boolean z, int i, ArrayList<Map<String, Integer>> arrayList, ArrayList<Integer> arrayList2) {
            return new PlayableStuckCheckInfo(z, i, arrayList, arrayList2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlayableStuckCheckInfo)) {
                return false;
            }
            PlayableStuckCheckInfo playableStuckCheckInfo = (PlayableStuckCheckInfo) obj;
            return this.enable == playableStuckCheckInfo.enable && this.playProgress == playableStuckCheckInfo.playProgress && Intrinsics.areEqual(this.durationCategory, playableStuckCheckInfo.durationCategory) && Intrinsics.areEqual(this.excludeAwemeType, playableStuckCheckInfo.excludeAwemeType);
        }

        public int hashCode() {
            int i = (((this.enable ? 1231 : 1237) * 31) + this.playProgress) * 31;
            ArrayList<Map<String, Integer>> arrayList = this.durationCategory;
            int iHashCode = (i + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
            ArrayList<Integer> arrayList2 = this.excludeAwemeType;
            return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayableStuckCheckInfo(enable=");
            sb.append(this.enable);
            sb.append(", playProgress=");
            sb.append(this.playProgress);
            sb.append(", durationCategory=");
            sb.append(this.durationCategory);
            sb.append(", excludeAwemeType=");
            sb.append(this.excludeAwemeType);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final ArrayList<Map<String, Integer>> getDurationCategory() {
            return this.durationCategory;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final ArrayList<Integer> getExcludeAwemeType() {
            return this.excludeAwemeType;
        }

        public final int getPlayProgress() {
            return this.playProgress;
        }

        public PlayableStuckCheckInfo() {
            this(false, 30, null, null);
        }

        public PlayableStuckCheckInfo(boolean z, int i, ArrayList<Map<String, Integer>> arrayList, ArrayList<Integer> arrayList2) {
            this.enable = z;
            this.playProgress = i;
            this.durationCategory = arrayList;
            this.excludeAwemeType = arrayList2;
        }
    }

    @JvmStatic
    public static final List<Integer> getExcludeAwemeType() {
        PlayableStuckCheckInfo settingData = INSTANCE.getSettingData();
        if (settingData != null) {
            return settingData.getExcludeAwemeType();
        }
        return null;
    }

    @JvmStatic
    public static final int getProgress() {
        PlayableStuckCheckInfo settingData = INSTANCE.getSettingData();
        if (settingData != null) {
            return settingData.getPlayProgress();
        }
        return 30;
    }

    private final PlayableStuckCheckInfo getSettingData() {
        return (PlayableStuckCheckInfo) settingData$delegate.getValue();
    }

    @JvmStatic
    public static final boolean isEnableAutoPlay() {
        PlayableStuckCheckInfo settingData = INSTANCE.getSettingData();
        if (settingData != null) {
            return settingData.getEnable();
        }
        return false;
    }

    public final PlayableStuckCheckInfo getConfig() {
        try {
            return (PlayableStuckCheckInfo) SettingsManager.getInstance().getValue("multi_device_auto_continue_play_support_setting", PlayableStuckCheckInfo.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.mul111", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }

    @JvmStatic
    public static final List<Map<String, Integer>> getDurationCategory() {
        ArrayList<Map<String, Integer>> durationCategory;
        Map<String, Integer> map;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        int iIntValue2;
        PlayableStuckCheckInfo settingData = INSTANCE.getSettingData();
        if (settingData != null) {
            durationCategory = settingData.getDurationCategory();
        } else {
            durationCategory = null;
        }
        ArrayList arrayList = new ArrayList();
        if (durationCategory != null) {
            int size = durationCategory.size();
            for (int i = 0; i < size; i++) {
                if (durationCategory != null) {
                    map = durationCategory.get(i);
                } else {
                    map = null;
                }
                if (map != null) {
                    numValueOf = map.get("upper_bound");
                } else {
                    numValueOf = null;
                }
                if (map != null) {
                    numValueOf2 = map.get("left_time");
                } else {
                    numValueOf2 = null;
                }
                if (numValueOf != null && numValueOf.intValue() == -1) {
                    numValueOf = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
                }
                if (numValueOf2 != null && numValueOf2.intValue() == -1) {
                    numValueOf2 = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
                }
                Pair[] pairArr = new Pair[2];
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                pairArr[0] = TuplesKt.to("upper_bound", Integer.valueOf(iIntValue));
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                pairArr[1] = TuplesKt.to("left_time", Integer.valueOf(iIntValue2));
                arrayList.add(MapsKt__MapsKt.mapOf(pairArr));
            }
        }
        return arrayList;
    }
}
