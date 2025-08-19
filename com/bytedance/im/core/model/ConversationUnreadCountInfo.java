package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.ConvUnread;
import com.bytedance.im.core.proto.ConvUnreadType;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationUnreadCountInfo {
    public static final Factory LIZIZ = new Factory();
    public final Map<ConversationUnreadCountType, ConversationUnreadCount> LIZ = new LinkedHashMap();

    public static final class ConversationUnreadCount {
        public static final Companion LJ = new Companion();
        public String LIZ;
        public Integer LIZIZ;
        public Integer LIZJ;
        public ConversationUnreadCountType LIZLLL;

        public static final class Companion {
        }

        public final Integer getBadgeCount() {
            return this.LIZJ;
        }

        public final String getConversationId() {
            return this.LIZ;
        }

        public final Integer getReadBadgeCount() {
            return this.LIZIZ;
        }

        public final ConversationUnreadCountType getUnreadCountType() {
            return this.LIZLLL;
        }

        public ConversationUnreadCount() {
            this.LIZ = "";
            this.LIZLLL = ConversationUnreadCountType.MEANLESS;
        }

        public final void setBadgeCount(Integer num) {
            this.LIZJ = num;
        }

        public final void setReadBadgeCount(Integer num) {
            this.LIZIZ = num;
        }

        public final void setConversationId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZ = str;
        }

        public final void setUnreadCountType(ConversationUnreadCountType conversationUnreadCountType) {
            Intrinsics.checkNotNullParameter(conversationUnreadCountType, "<set-?>");
            this.LIZLLL = conversationUnreadCountType;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ConversationUnreadCount(String conversationId, Integer num, Integer num2, ConversationUnreadCountType unreadCountType) {
            this();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(unreadCountType, "unreadCountType");
            this.LIZ = conversationId;
            this.LIZIZ = num;
            this.LIZJ = num2;
            this.LIZLLL = unreadCountType;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConversationUnreadCountType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConversationUnreadCountType[] $VALUES;
        public static final Companion Companion;
        public int type;
        public static final ConversationUnreadCountType MEANLESS = new ConversationUnreadCountType("MEANLESS", 0, -1);
        public static final ConversationUnreadCountType VITAL = new ConversationUnreadCountType("VITAL", 1, ConvUnreadType.VITAL.getValue());
        public static final ConversationUnreadCountType TRIVIAL = new ConversationUnreadCountType("TRIVIAL", 2, ConvUnreadType.TRIVIAL.getValue());

        public static final /* synthetic */ ConversationUnreadCountType[] $values() {
            return new ConversationUnreadCountType[]{MEANLESS, VITAL, TRIVIAL};
        }

        public static EnumEntries<ConversationUnreadCountType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static ConversationUnreadCountType[] values() {
            return (ConversationUnreadCountType[]) $VALUES.clone();
        }

        static {
            ConversationUnreadCountType[] conversationUnreadCountTypeArr$values = $values();
            $VALUES = conversationUnreadCountTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(conversationUnreadCountTypeArr$values);
            Companion = new Companion();
        }

        public final void setType(int i) {
            this.type = i;
        }

        public static final class Companion {
            public final ConversationUnreadCountType getType(int i) {
                if (i != 0) {
                    if (i != 1) {
                        return ConversationUnreadCountType.MEANLESS;
                    }
                    return ConversationUnreadCountType.TRIVIAL;
                }
                return ConversationUnreadCountType.VITAL;
            }
        }

        public static ConversationUnreadCountType valueOf(String str) {
            return (ConversationUnreadCountType) Enum.valueOf(ConversationUnreadCountType.class, str);
        }

        public ConversationUnreadCountType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final Collection<ConversationUnreadCount> getUnreadCountList() {
        Collection<ConversationUnreadCount> collectionValues = ((LinkedHashMap) this.LIZ).values();
        if (collectionValues == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return collectionValues;
    }

    public final void LIZ() {
        for (ConversationUnreadCount conversationUnreadCount : ((LinkedHashMap) this.LIZ).values()) {
            if (conversationUnreadCount != null) {
                conversationUnreadCount.setReadBadgeCount(conversationUnreadCount.getBadgeCount());
            }
        }
    }

    public final boolean hasUnreadCount() {
        Integer num;
        int iIntValue;
        Collection<ConversationUnreadCount> collectionValues = ((LinkedHashMap) this.LIZ).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (ConversationUnreadCount conversationUnreadCount : collectionValues) {
                if (conversationUnreadCount != null && (num = conversationUnreadCount.LIZJ) != null) {
                    int iIntValue2 = num.intValue();
                    Integer num2 = conversationUnreadCount.LIZIZ;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue2 - iIntValue > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void addUnreadCount(ConversationUnreadCount count) {
        Intrinsics.checkNotNullParameter(count, "count");
        this.LIZ.put(count.getUnreadCountType(), count);
    }

    public final ConversationUnreadCount getUnreadCount(ConversationUnreadCountType conversationUnreadCountType) {
        return (ConversationUnreadCount) ((LinkedHashMap) this.LIZ).get(conversationUnreadCountType);
    }

    public static final class Factory {
        public static ConvUnreadUnion LIZIZ(ConversationUnreadCountInfo conversationUnreadCountInfo) {
            if (conversationUnreadCountInfo == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (ConversationUnreadCount conversationUnreadCount : conversationUnreadCountInfo.getUnreadCountList()) {
                if (conversationUnreadCount != null) {
                    Integer numValueOf = Integer.valueOf(conversationUnreadCount.getUnreadCountType().getType());
                    ConversationUnreadCount.LJ.getClass();
                    linkedHashMap.put(numValueOf, new ConvUnread(conversationUnreadCount.getBadgeCount(), conversationUnreadCount.getReadBadgeCount()));
                }
            }
            return new ConvUnreadUnion(linkedHashMap);
        }

        public static ConversationUnreadCountInfo LIZ(String conversationId, ConvUnreadUnion convUnreadUnion) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (convUnreadUnion == null) {
                return null;
            }
            ConversationUnreadCountInfo conversationUnreadCountInfo = new ConversationUnreadCountInfo();
            Map<Integer, ConvUnread> ConvUnreadInfo = convUnreadUnion.ConvUnreadInfo;
            Intrinsics.checkNotNullExpressionValue(ConvUnreadInfo, "ConvUnreadInfo");
            for (Map.Entry<Integer, ConvUnread> entry : ConvUnreadInfo.entrySet()) {
                ConversationUnreadCountType.Companion companion = ConversationUnreadCountType.Companion;
                Integer key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                conversationUnreadCountInfo.addUnreadCount(new ConversationUnreadCount(conversationId, entry.getValue().read_badge_count, entry.getValue().badge_count, companion.getType(key.intValue())));
            }
            return conversationUnreadCountInfo;
        }
    }
}
