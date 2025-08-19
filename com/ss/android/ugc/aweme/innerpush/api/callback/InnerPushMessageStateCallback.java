package com.ss.android.ugc.aweme.innerpush.api.callback;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public interface InnerPushMessageStateCallback {
    void onChange(InnerPushMessage innerPushMessage, State state);

    public static final class InnerPushMonitorMsg {
        public final String businessType;
        public final String content;
        public final String id;
        public final String imageUrl;
        public final String openUrl;
        public final String title;

        public final InnerPushMonitorMsg copy(String id, String str, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new InnerPushMonitorMsg(id, str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InnerPushMonitorMsg)) {
                return false;
            }
            InnerPushMonitorMsg innerPushMonitorMsg = (InnerPushMonitorMsg) obj;
            return Intrinsics.areEqual(this.id, innerPushMonitorMsg.id) && Intrinsics.areEqual(this.title, innerPushMonitorMsg.title) && Intrinsics.areEqual(this.content, innerPushMonitorMsg.content) && Intrinsics.areEqual(this.businessType, innerPushMonitorMsg.businessType) && Intrinsics.areEqual(this.imageUrl, innerPushMonitorMsg.imageUrl) && Intrinsics.areEqual(this.openUrl, innerPushMonitorMsg.openUrl);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.content;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.businessType;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.imageUrl;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.openUrl;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InnerPushMonitorMsg(id=");
            sb.append(this.id);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", content=");
            sb.append(this.content);
            sb.append(", businessType=");
            sb.append(this.businessType);
            sb.append(", imageUrl=");
            sb.append(this.imageUrl);
            sb.append(", openUrl=");
            sb.append(this.openUrl);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBusinessType() {
            return this.businessType;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getId() {
            return this.id;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getOpenUrl() {
            return this.openUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public InnerPushMonitorMsg(String id, String str, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.title = str;
            this.content = str2;
            this.businessType = str3;
            this.imageUrl = str4;
            this.openUrl = str5;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes44.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public final int color;
        public final String desc;
        public static final State ARRIVED = new State("ARRIVED", 0, "到达", -7829368);
        public static final State ASSEMBLED = new State("ASSEMBLED", 1, "聚合", -16776961);
        public static final State IDLE = new State("IDLE", 2, "待展示", -16711936);
        public static final State SHOW = new State("SHOW", 3, "展示", -65281);
        public static final State ABANDON = new State("ABANDON", 4, "丢弃", -65536);
        public static final State INVALID = new State("INVALID", 5, "无效", -3355444);

        public static final /* synthetic */ State[] $values() {
            return new State[]{ARRIVED, ASSEMBLED, IDLE, SHOW, ABANDON, INVALID};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getColor() {
            return this.color;
        }

        public final String getDesc() {
            return this.desc;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, String str2, int i2) {
            this.desc = str2;
            this.color = i2;
        }
    }
}
