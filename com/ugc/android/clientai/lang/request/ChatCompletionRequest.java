package com.ugc.android.clientai.lang.request;

import X.C13JJ;
import X.C13JM;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ugc.android.clientai.lang.message.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ChatCompletionRequest {

    @SerializedName("diversity_penalty")
    public final float diversityPenalty;

    @SerializedName("do_sample")
    public final boolean doSample;

    @SerializedName("length_penalty")
    public final float lengthPenalty;

    @SerializedName("max_length")
    public final int maxLength;

    @SerializedName("messages")
    public final List<Message> messages;

    @SerializedName("model")
    public final String model;

    @SerializedName("num_beams")
    public final int numBeams;
    public final transient C13JJ param;

    @SerializedName("penalty_alpha")
    public final float penaltyAlpha;

    @SerializedName("random_seed")
    public final int randomSeed;

    @SerializedName("repetition_penalty")
    public final float repetitionPenalty;

    @SerializedName("stream")
    public final boolean stream;

    @SerializedName("temperature")
    public final float temperature;

    @SerializedName("top_k")
    public final int topK;

    @SerializedName("top_p")
    public final float topP;

    @SerializedName("typical_p")
    public final float typicalP;

    private Object[] getObjects() {
        return new Object[]{this.model, this.messages, this.param, Boolean.valueOf(this.stream)};
    }

    public final ChatCompletionRequest copy(String model, List<Message> messages, C13JJ param, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(param, "param");
        return new ChatCompletionRequest(model, messages, param, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChatCompletionRequest) {
            return CheckNpe.checkEqual(((ChatCompletionRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChatCompletionRequest:%s,%s,%s,%s", getObjects());
    }

    public final float getDiversityPenalty() {
        return this.diversityPenalty;
    }

    public final boolean getDoSample() {
        return this.doSample;
    }

    public final float getLengthPenalty() {
        return this.lengthPenalty;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public final List<Message> getMessages() {
        return this.messages;
    }

    public final String getModel() {
        return this.model;
    }

    public final int getNumBeams() {
        return this.numBeams;
    }

    public final C13JJ getParam() {
        return this.param;
    }

    public final float getPenaltyAlpha() {
        return this.penaltyAlpha;
    }

    public final int getRandomSeed() {
        return this.randomSeed;
    }

    public final float getRepetitionPenalty() {
        return this.repetitionPenalty;
    }

    public final boolean getStream() {
        return this.stream;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final int getTopK() {
        return this.topK;
    }

    public final float getTopP() {
        return this.topP;
    }

    public final float getTypicalP() {
        return this.typicalP;
    }

    public final C13JM convert() {
        String strMessagePrompt = messagePrompt();
        String strSystemPrompt = systemPrompt();
        if (strSystemPrompt == null) {
            strSystemPrompt = "";
        }
        return new C13JM(strMessagePrompt, strSystemPrompt, this.param);
    }

    public final String systemPrompt() {
        Object next;
        Iterator<T> it = this.messages.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Message) next).getRole() == Message.Role.SYSTEM) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Message message = (Message) next;
        if (message == null) {
            return null;
        }
        return message.getContent();
    }

    public final String messagePrompt() {
        List<Message> list = this.messages;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Message) obj).getRole() != Message.Role.SYSTEM) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Message) it.next()).getContent());
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "\n", null, null, 0, null, null, 62, null);
    }

    public ChatCompletionRequest(String model, List<Message> messages, C13JJ param, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(param, "param");
        this.model = model;
        this.messages = messages;
        this.param = param;
        this.stream = z;
        this.numBeams = param.LJ();
        this.maxLength = param.LIZLLL();
        this.doSample = param.LIZIZ();
        this.penaltyAlpha = param.LJI();
        this.temperature = param.LJIIIZ();
        this.topK = param.LJIIJ();
        this.topP = param.LJIIJJI();
        this.typicalP = param.LJIIL();
        this.diversityPenalty = param.LIZ();
        this.repetitionPenalty = param.LJIIIIZZ();
        this.lengthPenalty = param.LIZJ();
        this.randomSeed = param.LJII();
    }
}
