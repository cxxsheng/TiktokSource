package com.ss.android.ugc.aweme.dsp.profile;

import X.C777250UUe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ProfileHeaderLoggerUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EntranceFunctionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EntranceFunctionType[] $VALUES;
        public static final EntranceFunctionType MY_MUSIC;
        public static final EntranceFunctionType TA_MUSIC;
        public final String functionName;

        public static EnumEntries<EntranceFunctionType> getEntries() {
            return $ENTRIES;
        }

        public final String getFunctionName() {
            return this.functionName;
        }

        public static EntranceFunctionType[] values() {
            return (EntranceFunctionType[]) $VALUES.clone();
        }

        static {
            EntranceFunctionType entranceFunctionType = new EntranceFunctionType("MY_MUSIC", 0, "我的音乐");
            MY_MUSIC = entranceFunctionType;
            EntranceFunctionType entranceFunctionType2 = new EntranceFunctionType("TA_MUSIC", 1, "Ta的音乐");
            TA_MUSIC = entranceFunctionType2;
            EntranceFunctionType[] entranceFunctionTypeArr = {entranceFunctionType, entranceFunctionType2};
            $VALUES = entranceFunctionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(entranceFunctionTypeArr);
        }

        public static EntranceFunctionType valueOf(String str) {
            return (EntranceFunctionType) Enum.valueOf(EntranceFunctionType.class, str);
        }

        public EntranceFunctionType(String str, int i, String str2) {
            this.functionName = str2;
        }
    }

    @JvmStatic
    public static final void LIZIZ(boolean z, String taUserId, C777250UUe params) {
        Intrinsics.checkNotNullParameter(taUserId, "taUserId");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_music_collection_entrance", (Map<String, String>) LIZ(z, taUserId, params), "com.ss.android.ugc.aweme.dsp.profile.ProfileHeaderLoggerUtil", "com.ss.android.ugc.aweme.dsp.profile.ProfileHeaderLoggerUtil", "logShowMusicEntrance", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/profile/ProfileHeaderLoggerUtil$MusicEntranceParams;)V", ProfileManager.VERSION);
    }

    public static Map LIZ(boolean z, String str, C777250UUe c777250UUe) {
        String str2;
        String str3;
        if (z) {
            str2 = "personal_homepage";
            str = "";
        } else {
            str2 = "others_homepage";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        eventMapBuilderNewBuilder.appendParam("function_name", c777250UUe.LIZ.getFunctionName());
        Integer num = c777250UUe.LIZIZ;
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("luna_icon_show_cnt", num.intValue());
        }
        String str4 = c777250UUe.LIZJ;
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("sub_content", str4);
        }
        Boolean bool = c777250UUe.LIZLLL;
        String str5 = ProfileManager.VERSION;
        if (bool != null) {
            if (!bool.booleanValue()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_enter_mini", str3);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (!GuideUseLunaUtils.LJIL(false)) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str5);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }
}
