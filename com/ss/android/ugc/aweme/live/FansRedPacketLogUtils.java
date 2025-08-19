package com.ss.android.ugc.aweme.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.LivePreviewFansRedPacketExp;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FansRedPacketLogUtils {
    public static boolean LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TeaSourceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TeaSourceType[] $VALUES;
        public static final TeaSourceType FOLLOW_LIVE_COVER;
        public static final TeaSourceType WINDOW_BOTTOM_BUTTON;
        public static final TeaSourceType WINDOW_BOTTOM_BUTTON_AND_ICON;
        public static final TeaSourceType WINDOW_ICON;
        public final String value;

        public static EnumEntries<TeaSourceType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static TeaSourceType[] values() {
            return (TeaSourceType[]) $VALUES.clone();
        }

        static {
            TeaSourceType teaSourceType = new TeaSourceType("WINDOW_BOTTOM_BUTTON", 0, "window_bottom_button");
            WINDOW_BOTTOM_BUTTON = teaSourceType;
            TeaSourceType teaSourceType2 = new TeaSourceType("WINDOW_ICON", 1, "window_icon");
            WINDOW_ICON = teaSourceType2;
            TeaSourceType teaSourceType3 = new TeaSourceType("FOLLOW_LIVE_COVER", 2, "follow+live_cover");
            FOLLOW_LIVE_COVER = teaSourceType3;
            TeaSourceType teaSourceType4 = new TeaSourceType("WINDOW_BOTTOM_BUTTON_AND_ICON", 3, "window_bottom_button_window_icon");
            WINDOW_BOTTOM_BUTTON_AND_ICON = teaSourceType4;
            TeaSourceType[] teaSourceTypeArr = {teaSourceType, teaSourceType2, teaSourceType3, teaSourceType4};
            $VALUES = teaSourceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(teaSourceTypeArr);
        }

        public static TeaSourceType valueOf(String str) {
            return (TeaSourceType) Enum.valueOf(TeaSourceType.class, str);
        }

        public TeaSourceType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static String LIZIZ(TeaSourceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LivePreviewFansRedPacketExp.LIZ().LJ());
        sb.append("&tea_source=");
        sb.append(type.getValue());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r4) {
        /*
            if (r4 == 0) goto L4b
            com.bytedance.android.livesdkapi.depend.model.live.LabelInfo r0 = r4.dynamicLabel
            if (r0 == 0) goto L4b
            long r3 = r0.getLabelType()
            com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo$Companion r0 = com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo.Companion
            r0.getClass()
            long r1 = com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo.Companion.LJ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L4b
            r1 = 1
        L16:
            boolean r0 = com.ss.android.ugc.aweme.live.FansRedPacketLogUtils.LIZ
            if (r1 == 0) goto L3f
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.live.FansRedPacketLogUtils$TeaSourceType r0 = com.ss.android.ugc.aweme.live.FansRedPacketLogUtils.TeaSourceType.WINDOW_BOTTOM_BUTTON_AND_ICON
            java.lang.String r2 = r0.getValue()
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "generate red pack value: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PreviewFansRedPacketLogger"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            return r2
        L38:
            com.ss.android.ugc.aweme.live.FansRedPacketLogUtils$TeaSourceType r0 = com.ss.android.ugc.aweme.live.FansRedPacketLogUtils.TeaSourceType.WINDOW_ICON
            java.lang.String r2 = r0.getValue()
            goto L22
        L3f:
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.live.FansRedPacketLogUtils$TeaSourceType r0 = com.ss.android.ugc.aweme.live.FansRedPacketLogUtils.TeaSourceType.WINDOW_BOTTOM_BUTTON
            java.lang.String r2 = r0.getValue()
            goto L22
        L48:
            java.lang.String r2 = ""
            goto L22
        L4b:
            r1 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.FansRedPacketLogUtils.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.lang.String");
    }
}
