package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history;

import X.C1200500hEj;
import X.C898070Z4w;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class AwemeTypeAdapter extends TypeAdapter<Aweme> {
    public final ProtoAdapter<Aweme> LIZ;
    public final Gson LIZIZ;

    public AwemeTypeAdapter() {
        ProtoAdapter<Aweme> ADAPTER = Aweme.ADAPTER;
        Intrinsics.checkNotNullExpressionValue(ADAPTER, "ADAPTER");
        this.LIZ = ADAPTER;
        this.LIZIZ = C898070Z4w.LIZ;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Aweme com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        if (reader.peek() == JsonToken.STRING) {
            String strNextString = reader.nextString();
            try {
                ByteString.Companion companion = ByteString.Companion;
                Intrinsics.checkNotNull(strNextString);
                ByteString byteStringDecodeBase64 = companion.decodeBase64(strNextString);
                if (byteStringDecodeBase64 != null) {
                    return this.LIZ.decode(byteStringDecodeBase64);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.hi.AwemeTypeAdapter", "rea", "java/lang/Exception", ProfileManager.VERSION);
                C1200500hEj.LJFF("Failed to parse Aweme: not valid Base64", e);
                return null;
            }
        }
        try {
            return (Aweme) this.LIZIZ.fromJson(reader, Aweme.class);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.hi.AwemeTypeAdapter", "rea", "java/lang/Exception", ProfileManager.VERSION);
            C1200500hEj.LJFF("Failed to parse Aweme as JSON", e2);
            return null;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, Aweme aweme) {
        Intrinsics.checkNotNullParameter(out, "out");
        if (aweme == null) {
            out.nullValue();
            return;
        }
        Buffer buffer = new Buffer();
        this.LIZ.encode((BufferedSink) buffer, (Buffer) aweme);
        out.value(buffer.readByteString().base64());
    }
}
