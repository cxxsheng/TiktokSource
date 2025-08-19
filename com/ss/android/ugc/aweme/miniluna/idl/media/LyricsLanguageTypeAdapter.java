package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LyricsLanguageTypeAdapter extends TypeAdapter<NetLyricsLanguage> {
    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage, java.lang.Object] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final NetLyricsLanguage com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (jsonReader != null) {
            try {
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek != null) {
                    if (jsonTokenPeek == JsonToken.NULL) {
                        jsonReader.nextNull();
                        return null;
                    }
                    String strNextString = jsonReader.nextString();
                    NetLyricsLanguage.Companion.getClass();
                    for (NetLyricsLanguage netLyricsLanguage : NetLyricsLanguage.values()) {
                        if (Intrinsics.areEqual(netLyricsLanguage.getValue(), strNextString)) {
                            return netLyricsLanguage;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.idl3.med.lyr5", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                ?? CreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(CreateFailure);
                if (!Result.m1872isFailureimpl(CreateFailure)) {
                    return CreateFailure;
                }
            }
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, NetLyricsLanguage netLyricsLanguage) {
        NetLyricsLanguage netLyricsLanguage2 = netLyricsLanguage;
        try {
            if (netLyricsLanguage2 == null) {
                if (jsonWriter != null) {
                    jsonWriter.nullValue();
                }
            } else {
                if (jsonWriter == null) {
                    jsonWriter = null;
                } else {
                    jsonWriter.value(netLyricsLanguage2.getValue());
                }
                Result.m1866constructorimpl(jsonWriter);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.idl3.med.lyr5", "wr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
