package com.ugc.android.clientai.lang.response;

import X.AbstractC780110UcA;
import X.C20031713Jg;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ugc.android.clientai.lang.message.Message;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ChatCompletionResponse {
    public static final C20031713Jg Companion = new Object() { // from class: X.13Jg
    };

    @SerializedName("choices")
    public final List<Choice> choices;

    @SerializedName("created")
    public final long created;

    @SerializedName("isStream")
    public final boolean isStream;
    public final transient AbstractC780110UcA usage;

    public static final class Choice {

        @SerializedName("delta")
        public final Message delta;

        @SerializedName("finish")
        public final boolean finish;

        @SerializedName("finishReason")
        public final String finishReason;

        @SerializedName("message")
        public final Message message;

        public final Choice copy(Message message, String str, boolean z, Message message2) {
            return new Choice(message, str, z, message2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Choice)) {
                return false;
            }
            Choice choice = (Choice) obj;
            return Intrinsics.areEqual(this.message, choice.message) && Intrinsics.areEqual(this.finishReason, choice.finishReason) && this.finish == choice.finish && Intrinsics.areEqual(this.delta, choice.delta);
        }

        public int hashCode() {
            Message message = this.message;
            int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
            String str = this.finishReason;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.finish ? 1231 : 1237)) * 31;
            Message message2 = this.delta;
            return iHashCode2 + (message2 != null ? message2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Choice(message=");
            sb.append(this.message);
            sb.append(", finishReason=");
            sb.append(this.finishReason);
            sb.append(", finish=");
            sb.append(this.finish);
            sb.append(", delta=");
            sb.append(this.delta);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Message getDelta() {
            return this.delta;
        }

        public final boolean getFinish() {
            return this.finish;
        }

        public final String getFinishReason() {
            return this.finishReason;
        }

        public final Message getMessage() {
            return this.message;
        }

        public Choice() {
            this(null, null, true, null);
        }

        public Choice(Message message, String str, boolean z, Message message2) {
            this.message = message;
            this.finishReason = str;
            this.finish = z;
            this.delta = message2;
        }
    }

    public final List<Choice> getChoices() {
        return this.choices;
    }

    public final long getCreated() {
        return this.created;
    }

    public final AbstractC780110UcA getUsage() {
        return this.usage;
    }

    public final boolean isStream() {
        return this.isStream;
    }

    public final boolean isStop() {
        Choice choice = (Choice) CollectionsKt___CollectionsKt.lastOrNull((List) this.choices);
        if (choice != null) {
            return choice.getFinish();
        }
        return true;
    }

    public ChatCompletionResponse(long j, boolean z, List<Choice> choices, AbstractC780110UcA abstractC780110UcA) {
        Intrinsics.checkNotNullParameter(choices, "choices");
        this.created = j;
        this.isStream = z;
        this.choices = choices;
        this.usage = abstractC780110UcA;
    }
}
