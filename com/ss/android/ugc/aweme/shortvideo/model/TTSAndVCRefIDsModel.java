package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TTSAndVCRefIDsModel implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("tts_voice_ids")
    public ArrayList<String> ttsVoiceIDs;

    @SerializedName("tts_voice_ref_ids")
    public ArrayList<String> ttsVoiceRefIDs;

    @SerializedName("vc_voice_ids")
    public ArrayList<String> vcVoiceIDs;

    @SerializedName("vc_voice_ref_ids")
    public ArrayList<String> vcVoiceRefIDs;

    public static final class Companion {
    }

    public final ArrayList<String> getTtsVoiceIDs() {
        return this.ttsVoiceIDs;
    }

    public final ArrayList<String> getTtsVoiceRefIDs() {
        return this.ttsVoiceRefIDs;
    }

    public final ArrayList<String> getVcVoiceIDs() {
        return this.vcVoiceIDs;
    }

    public final ArrayList<String> getVcVoiceRefIDs() {
        return this.vcVoiceRefIDs;
    }

    public TTSAndVCRefIDsModel() {
        this(null, null, null, null);
    }

    public final void setTtsVoiceIDs(ArrayList<String> arrayList) {
        this.ttsVoiceIDs = arrayList;
    }

    public final void setTtsVoiceRefIDs(ArrayList<String> arrayList) {
        this.ttsVoiceRefIDs = arrayList;
    }

    public final void setVcVoiceIDs(ArrayList<String> arrayList) {
        this.vcVoiceIDs = arrayList;
    }

    public final void setVcVoiceRefIDs(ArrayList<String> arrayList) {
        this.vcVoiceRefIDs = arrayList;
    }

    @JvmStatic
    public static final String splitListToSingleString(List<String> list) {
        String strJoinToString$default;
        Companion.getClass();
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, (TTSAndVCRefIDsModel$Companion$splitListToSingleString$1) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel$Companion$splitListToSingleString$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('\"');
                sb.append(it);
                sb.append('\"');
                return StringBuilderCache.release(sb);
            }
        }, 31, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public TTSAndVCRefIDsModel(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4) {
        this.ttsVoiceIDs = arrayList;
        this.ttsVoiceRefIDs = arrayList2;
        this.vcVoiceIDs = arrayList3;
        this.vcVoiceRefIDs = arrayList4;
    }
}
