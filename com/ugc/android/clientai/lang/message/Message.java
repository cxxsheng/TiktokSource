package com.ugc.android.clientai.lang.message;

import X.C20031513Je;
import X.C20031613Jf;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class Message {
    public static final C20031613Jf Companion = new Object() { // from class: X.13Jf
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("role")
    public final Role role;

    public final Message copy(Role role, String str) {
        return new Message(role, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Message)) {
            return false;
        }
        Message message = (Message) obj;
        return this.role == message.role && Intrinsics.areEqual(this.content, message.content);
    }

    public int hashCode() {
        Role role = this.role;
        int iHashCode = (role == null ? 0 : role.hashCode()) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message(role=");
        sb.append(this.role);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Role {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Role[] $VALUES;
        public static final C20031513Je Companion;
        public final String value;

        @SerializedName("assistant")
        public static final Role ASSISTANT = new Role("ASSISTANT", 0, "assistant");

        @SerializedName("system")
        public static final Role SYSTEM = new Role("SYSTEM", 1, "system");

        @SerializedName("user")
        public static final Role USER = new Role("USER", 2, "user");

        public static final /* synthetic */ Role[] $values() {
            return new Role[]{ASSISTANT, SYSTEM, USER};
        }

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }

        public static Role[] values() {
            return (Role[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.13Je] */
        static {
            Role[] roleArr$values = $values();
            $VALUES = roleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(roleArr$values);
            Companion = new Object() { // from class: X.13Je
            };
        }

        public static Role valueOf(String str) {
            return (Role) Enum.valueOf(Role.class, str);
        }

        public Role(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final String getContent() {
        return this.content;
    }

    public final Role getRole() {
        return this.role;
    }

    public Message() {
        this(Role.SYSTEM, null);
    }

    public Message(Role role, String str) {
        this.role = role;
        this.content = str;
    }
}
