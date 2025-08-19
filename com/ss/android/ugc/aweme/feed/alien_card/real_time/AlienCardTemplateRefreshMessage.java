package com.ss.android.ugc.aweme.feed.alien_card.real_time;

import X.C1677550teA;
import X.C1678350tfS;
import X.C1678360tfT;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes28.dex */
public final class AlienCardTemplateRefreshMessage {
    public static final C1678350tfS LJI = new C1678350tfS();
    public AlienCardEventCastType LIZ = AlienCardEventCastType.MULTICAST;
    public NotifyType LIZIZ = NotifyType.REFRESH;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AlienCardEventCastType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AlienCardEventCastType[] $VALUES;
        public static final C1677550teA Companion;
        public static final AlienCardEventCastType MULTICAST;
        public static final AlienCardEventCastType UNICAST;
        public final int value;

        public static EnumEntries<AlienCardEventCastType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static AlienCardEventCastType[] values() {
            return (AlienCardEventCastType[]) $VALUES.clone();
        }

        public final String description() {
            if (this.value == 1) {
                return "单播";
            }
            return "组播";
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0teA] */
        static {
            AlienCardEventCastType alienCardEventCastType = new AlienCardEventCastType("MULTICAST", 0, 0);
            MULTICAST = alienCardEventCastType;
            AlienCardEventCastType alienCardEventCastType2 = new AlienCardEventCastType("UNICAST", 1, 1);
            UNICAST = alienCardEventCastType2;
            AlienCardEventCastType[] alienCardEventCastTypeArr = {alienCardEventCastType, alienCardEventCastType2};
            $VALUES = alienCardEventCastTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alienCardEventCastTypeArr);
            Companion = new Object() { // from class: X.0teA
            };
        }

        public static AlienCardEventCastType valueOf(String str) {
            return (AlienCardEventCastType) Enum.valueOf(AlienCardEventCastType.class, str);
        }

        public AlienCardEventCastType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NotifyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NotifyType[] $VALUES;
        public static final C1678360tfT Companion;
        public static final NotifyType MODIFY;
        public static final NotifyType REFRESH;
        public final int value;

        public static EnumEntries<NotifyType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static NotifyType[] values() {
            return (NotifyType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0tfT] */
        static {
            NotifyType notifyType = new NotifyType("REFRESH", 0, 0);
            REFRESH = notifyType;
            NotifyType notifyType2 = new NotifyType("MODIFY", 1, 1);
            MODIFY = notifyType2;
            NotifyType[] notifyTypeArr = {notifyType, notifyType2};
            $VALUES = notifyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(notifyTypeArr);
            Companion = new Object() { // from class: X.0tfT
            };
        }

        public static NotifyType valueOf(String str) {
            return (NotifyType) Enum.valueOf(NotifyType.class, str);
        }

        public NotifyType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlienCardTemplateRefreshMessage(castType=");
        sb.append(this.LIZ);
        sb.append(", notifyType=");
        sb.append(this.LIZIZ);
        sb.append(", bizId=");
        sb.append(this.LIZJ);
        sb.append(", subscriptionId=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
