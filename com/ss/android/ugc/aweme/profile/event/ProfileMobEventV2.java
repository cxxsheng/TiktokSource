package com.ss.android.ugc.aweme.profile.event;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ProfileMobEventV2 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Name {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Name[] $VALUES;
        public static final Name follow = new Name("follow", 0);
        public static final Name follow_cancel = new Name("follow_cancel", 1);
        public static final Name update_urge_click = new Name("update_urge_click", 2);
        public static final Name stay_time = new Name("stay_time", 3);
        public static final Name show_backgroundimage_link = new Name("show_backgroundimage_link", 4);
        public static final Name click_backgroundimage_link = new Name("click_backgroundimage_link", 5);
        public static final Name enter_personal_detail = new Name("enter_personal_detail", 6);
        public static final Name enter_life_personal_detail = new Name("enter_life_personal_detail", 7);

        public static final /* synthetic */ Name[] $values() {
            return new Name[]{follow, follow_cancel, update_urge_click, stay_time, show_backgroundimage_link, click_backgroundimage_link, enter_personal_detail, enter_life_personal_detail};
        }

        public static EnumEntries<Name> getEntries() {
            return $ENTRIES;
        }

        public static Name[] values() {
            return (Name[]) $VALUES.clone();
        }

        static {
            Name[] nameArr$values = $values();
            $VALUES = nameArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(nameArr$values);
        }

        public static Name valueOf(String str) {
            return (Name) Enum.valueOf(Name.class, str);
        }

        public Name(String str, int i) {
        }
    }

    public static boolean LIZ(Map map) {
        try {
            return Intrinsics.areEqual(map.get("mb_merge"), ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ev.pro42", "apparifnot1exi1", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZLLL(String str, String str2) {
        if (str2 != null) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                if (listSplit$default != null) {
                    return CollectionsKt___CollectionsKt.contains(listSplit$default, str);
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ev.pro42", "nainli", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LIZIZ(Name name, Map map) {
        if (map.isEmpty()) {
            return false;
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("mb_wl"))) {
            return LIZLLL(name.toString(), (String) map.get("mb_wl"));
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("mb_bl")) && LIZLLL(name.toString(), (String) map.get("mb_bl"))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZJ(Name name, Map<String, String> builder, Map<String, String> autoMobParams, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(autoMobParams, "autoMobParams");
        if (jSONObject != null) {
            try {
                ProfileMobEvent.LIZJ(ProfileMobEvent.Name.valueOf(name.toString()), builder, jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ev.pro42", "mr", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(new RuntimeException(th));
            }
        }
        if (LIZIZ(name, autoMobParams)) {
            boolean zLIZ = LIZ(autoMobParams);
            for (Map.Entry<String, String> entry : autoMobParams.entrySet()) {
                if (!zLIZ || !builder.containsKey(entry.getKey())) {
                    builder.put(entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(name.name(), builder, "com.ss.android.ugc.aweme.profile.event.ProfileMobEventV2", "com.ss.android.ugc.aweme.profile.event.ProfileMobEventV2", "mobReport", "(Lcom/ss/android/ugc/aweme/profile/event/ProfileMobEventV2$Name;Ljava/util/Map;Ljava/util/Map;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJ(boolean z, FollowUserEvent followUserEvent, Map autoMobParams, JSONObject jSONObject) {
        Name name;
        ProfileMobEvent.Name name2;
        Intrinsics.checkNotNullParameter(autoMobParams, "autoMobParams");
        if (z) {
            name = Name.follow_cancel;
        } else {
            name = Name.follow;
        }
        if (jSONObject != null) {
            try {
                if (!z) {
                    name2 = ProfileMobEvent.Name.follow;
                } else {
                    name2 = ProfileMobEvent.Name.follow_cancel;
                }
                ProfileMobEvent.LIZLLL(followUserEvent, name2, jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ev.pro42", "pofoluse", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(new RuntimeException(th));
            }
        }
        if (LIZIZ(name, autoMobParams)) {
            boolean zLIZ = LIZ(autoMobParams);
            for (Map.Entry entry : autoMobParams.entrySet()) {
                if (zLIZ) {
                    if (!((HashMap) followUserEvent.LJIILIIL).containsKey(entry.getKey())) {
                    }
                }
                Map<String, String> map = followUserEvent.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
                ((HashMap) map).put(entry.getKey(), entry.getValue());
            }
        }
        followUserEvent.post();
    }
}
