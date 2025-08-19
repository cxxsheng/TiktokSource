package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.AbstractC1722200uoB;
import X.C1708180uRZ;
import X.C1717060uft;
import X.C1721640unH;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1723870uqs;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.InterfaceC559030LpS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMAcbMobFixSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class ActionbarMobHelper {
    public static final Map<String, C1721640unH> LIZ = new LinkedHashMap();
    public static C1721640unH LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class MobEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MobEventType[] $VALUES;
        public static final MobEventType BUTTON_CLICK;
        public static final MobEventType BUTTON_SHOW;
        public final int type;

        public static EnumEntries<MobEventType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static MobEventType[] values() {
            return (MobEventType[]) $VALUES.clone();
        }

        static {
            MobEventType mobEventType = new MobEventType("BUTTON_SHOW", 0, 1);
            BUTTON_SHOW = mobEventType;
            MobEventType mobEventType2 = new MobEventType("BUTTON_CLICK", 1, 2);
            BUTTON_CLICK = mobEventType2;
            MobEventType[] mobEventTypeArr = {mobEventType, mobEventType2};
            $VALUES = mobEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mobEventTypeArr);
        }

        public static MobEventType valueOf(String str) {
            return (MobEventType) Enum.valueOf(MobEventType.class, str);
        }

        public MobEventType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static C1721640unH LIZJ(String str) {
        Map<String, C1721640unH> map = LIZ;
        C1721640unH c1721640unH = (C1721640unH) ((LinkedHashMap) map).get(str);
        if (c1721640unH == null) {
            C1721640unH c1721640unH2 = new C1721640unH();
            map.put(str, c1721640unH2);
            return c1721640unH2;
        }
        return c1721640unH;
    }

    public static int LJ(C1721670unK c1721670unK) {
        Pair<String, Map<String, String>> pairLJIILL;
        String first;
        AbstractC1722200uoB abstractC1722200uoB = c1721670unK.LJIIIIZZ;
        if (!(abstractC1722200uoB instanceof C1723870uqs) || (pairLJIILL = ((C1723870uqs) abstractC1722200uoB).LJIILL()) == null || (first = pairLJIILL.getFirst()) == null || (!StringsKt__StringsKt.contains$default((CharSequence) first, (CharSequence) "//im/smsPresent", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) first, (CharSequence) "//im/conversation/openWorkVX", false, 2, (Object) null))) {
            return 0;
        }
        return 1;
    }

    public static String LIZLLL(C1721670unK c1721670unK) {
        String str;
        String uri;
        List<String> urlList;
        String uri2 = null;
        String str2 = "";
        if (((Boolean) IMAcbMobFixSetting.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJFF(c1721670unK, ""));
            sb.append('-');
            if (!IMExtensionsKt.isNonNullOrEmpty(c1721670unK.LJI)) {
                str = "";
            } else {
                str = c1721670unK.LJI;
            }
            sb.append(str);
            sb.append('-');
            UrlModel urlModel = c1721670unK.LJFF;
            if (urlModel != null) {
                uri = urlModel.getUri();
            } else {
                uri = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(uri)) {
                UrlModel urlModel2 = c1721670unK.LJFF;
                if (urlModel2 != null) {
                    uri2 = urlModel2.getUri();
                }
            } else {
                UrlModel urlModel3 = c1721670unK.LJFF;
                if (urlModel3 != null && (urlList = urlModel3.getUrlList()) != null) {
                    uri2 = urlList.get(0);
                }
            }
            sb.append(uri2);
            sb.append('-');
            String str3 = c1721670unK.LJJIIJ;
            if (str3 != null) {
                str2 = str3;
            }
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJFF(c1721670unK, ""));
        sb2.append('-');
        if (IMExtensionsKt.isNonNullOrEmpty(c1721670unK.LJI)) {
            uri2 = c1721670unK.LJI;
        } else {
            UrlModel urlModel4 = c1721670unK.LJFF;
            if (urlModel4 != null) {
                uri2 = urlModel4.getUri();
            }
        }
        sb2.append(uri2);
        return StringBuilderCache.release(sb2);
    }

    public static String LJFF(C1721670unK c1721670unK, String str) {
        if (c1721670unK == null) {
            return str;
        }
        String str2 = c1721670unK.LJIJJ;
        if (str2 == null || str2.length() == 0) {
            return "no_config";
        }
        return str2;
    }

    public static void LIZ(InterfaceC559030LpS interfaceC559030LpS, C1721670unK c1721670unK) {
        String str;
        if (c1721670unK == null) {
            return;
        }
        if (c1721670unK.LJIILJJIL == 1) {
            str = "interaction_card";
        } else {
            str = "normal_bar";
        }
        interfaceC559030LpS.LJJIFFI("style_type", str);
    }

    public static void LIZIZ(InterfaceC559030LpS interfaceC559030LpS, C1721670unK c1721670unK) {
        String str;
        String str2;
        if (c1721670unK.LJIIIIZZ instanceof C1717060uft) {
            Map<String, String> map = c1721670unK.LJIJJLI;
            if (map != null && (str2 = map.get("emoji_type")) != null) {
                interfaceC559030LpS.LJJIFFI("emoji_type", str2);
            }
            Map<String, String> map2 = c1721670unK.LJIJJLI;
            if (map2 != null && (str = map2.get("is_system_recommend")) != null) {
                interfaceC559030LpS.LJJIFFI("is_system_recommend", str);
            }
        }
    }

    public static void LJIIIIZZ(final int i, final String str, final Map map) {
        String str2;
        Integer intOrNull;
        if (map != null && (str2 = (String) map.get("ACTIONBAR_EVENT_FLAG")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            intOrNull.intValue();
            if ((intOrNull.intValue() & i) != 0) {
                EventBusWrapper.post(new Object(i, str, map) { // from class: X.0CYA
                    public final Map<String, String> LIZ;
                    public final String LIZIZ;
                    public final int LIZJ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0CYA)) {
                            return false;
                        }
                        C0CYA c0cya = (C0CYA) obj;
                        return Intrinsics.areEqual(this.LIZ, c0cya.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cya.LIZIZ) && this.LIZJ == c0cya.LIZJ;
                    }

                    public final int hashCode() {
                        Map<String, String> map2 = this.LIZ;
                        int iHashCode = (map2 == null ? 0 : map2.hashCode()) * 31;
                        String str3 = this.LIZIZ;
                        return ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZJ;
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MobActionbarEvent(mobExtra=");
                        sb.append(this.LIZ);
                        sb.append(", conversationId=");
                        sb.append(this.LIZIZ);
                        sb.append(", type=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = map;
                        this.LIZIZ = str;
                        this.LIZJ = i;
                    }
                });
            }
        }
    }

    public static void LJI(C1721670unK c1721670unK, int i, SessionInfo sessionInfo, boolean z) {
        String str;
        String enterFromForMob;
        String enterMethodForMob;
        String str2;
        String value;
        if (z) {
            str = "format_action_bar_click";
        } else {
            str = "format_action_bar_button_show";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String conversationId = null;
        if (sessionInfo != null) {
            enterFromForMob = sessionInfo.getEnterFromForMob();
        } else {
            enterFromForMob = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", enterFromForMob);
        if (sessionInfo != null) {
            enterMethodForMob = sessionInfo.getEnterMethodForMob();
        } else {
            enterMethodForMob = null;
        }
        c1849320y7D.LJJIFFI("enter_method", enterMethodForMob);
        c1849320y7D.LJIL(i + 1, "button_index");
        if (IMExtensionsKt.isNonNullOrEmpty(c1721670unK.LJI)) {
            str2 = c1721670unK.LJI;
        } else {
            str2 = c1721670unK.LJIJ;
        }
        c1849320y7D.LJJIFFI("button_name", str2);
        Map<String, String> map = c1721670unK.LJIL;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().length() > 0 && (value = entry.getValue()) != null && value.length() != 0) {
                    c1849320y7D.LJJIFFI(entry.getKey(), entry.getValue());
                }
            }
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        }
        C1708180uRZ.LIZ(c20433414qfLIZ.LJII(conversationId), c1849320y7D);
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public static void LJII(String extraButtons, int i, String missButtons, String source, String str, String chatType, String acbType, String conversationId, String originButtons) {
        Intrinsics.checkNotNullParameter(extraButtons, "extraButtons");
        Intrinsics.checkNotNullParameter(missButtons, "missButtons");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(acbType, "acbType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(originButtons, "originButtons");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("extra_buttons", extraButtons);
        c1849320y7D.LJJIFFI("miss_buttons", missButtons);
        c1849320y7D.LJJIFFI("source", source);
        c1849320y7D.LJJIFFI("config_name", str);
        c1849320y7D.LJJIFFI("chat_type", chatType);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJIL(i, "status");
        c1849320y7D.LJJIFFI("origin_buttons", originButtons);
        c1849320y7D.LJJIFFI("acb_type", acbType);
        C1866710yZG.LJFF("im_actionbar_error", c1849320y7D.builder());
    }
}
