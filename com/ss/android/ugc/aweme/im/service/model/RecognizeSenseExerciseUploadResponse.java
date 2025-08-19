package com.ss.android.ugc.aweme.im.service.model;

import X.C504630Jju;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RecognizeSenseExerciseUploadResponse extends BaseResponse {

    @SerializedName("recognize_sense_exercise_info")
    public final C504630Jju a;

    @SerializedName("exercise_activity_status")
    public final Integer b;

    @SerializedName("ext_str")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecognizeSenseExerciseUploadResponse)) {
            return false;
        }
        RecognizeSenseExerciseUploadResponse recognizeSenseExerciseUploadResponse = (RecognizeSenseExerciseUploadResponse) obj;
        return Intrinsics.areEqual(this.a, recognizeSenseExerciseUploadResponse.a) && Intrinsics.areEqual(this.b, recognizeSenseExerciseUploadResponse.b) && Intrinsics.areEqual(this.c, recognizeSenseExerciseUploadResponse.c);
    }

    public final int hashCode() {
        C504630Jju c504630Jju = this.a;
        int iHashCode = (c504630Jju == null ? 0 : c504630Jju.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseExerciseUploadResponse(recognizeSenseExerciseInfo=");
        sb.append(this.a);
        sb.append(", exerciseActivityStatus=");
        sb.append(this.b);
        sb.append(", extra=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public RecognizeSenseExerciseUploadResponse() {
        this(null, null, null);
    }

    public RecognizeSenseExerciseUploadResponse(C504630Jju c504630Jju, Integer num, String str) {
        this.a = c504630Jju;
        this.b = num;
        this.c = str;
    }
}
