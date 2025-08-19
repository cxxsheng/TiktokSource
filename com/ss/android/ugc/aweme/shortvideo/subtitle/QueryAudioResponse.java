package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QueryAudioResponse implements Serializable {

    @SerializedName("code")
    public int code;

    @SerializedName("id")
    public String id;

    @SerializedName("message")
    public String message;

    @SerializedName("utterances")
    public ArrayList<UtteranceWithWords> utterances;

    private Object[] getObjects() {
        return new Object[]{this.id, Integer.valueOf(this.code), this.message, this.utterances};
    }

    public final QueryAudioResponse copy(String id, int i, String message, ArrayList<UtteranceWithWords> utterances) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        return new QueryAudioResponse(id, i, message, utterances);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QueryAudioResponse) {
            return CheckNpe.checkEqual(((QueryAudioResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("QueryAudioResponse:%s,%s,%s,%s", getObjects());
    }

    public final int getCode() {
        return this.code;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ArrayList<UtteranceWithWords> getUtterances() {
        return this.utterances;
    }

    public QueryAudioResponse() {
        this("", 0, "", new ArrayList());
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setUtterances(ArrayList<UtteranceWithWords> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.utterances = arrayList;
    }

    public QueryAudioResponse(String id, int i, String message, ArrayList<UtteranceWithWords> utterances) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        this.id = id;
        this.code = i;
        this.message = message;
        this.utterances = utterances;
    }
}
