package com.ss.android.ugc.aweme.utils;

import X.C347230Dcc;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AwemeRawAdJsonAdapterFactory implements TypeAdapterFactory {

    public static final class AwemeRawAdAdapter extends TypeAdapter<AwemeRawAd> {
        public final Gson LIZ;

        public AwemeRawAdAdapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            this.LIZ = gson;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final AwemeRawAd com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader readIn) {
            Intrinsics.checkNotNullParameter(readIn, "readIn");
            JsonToken jsonTokenPeek = readIn.peek();
            if (jsonTokenPeek != null) {
                int i = C347230Dcc.LIZ[jsonTokenPeek.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        AwemeRawAd awemeRawAd = (AwemeRawAd) GsonProtectorUtils.fromJson(this.LIZ, readIn.nextString(), AwemeRawAd.class);
                        if (awemeRawAd != null) {
                            awemeRawAd.convertAwemeRawAd();
                            return awemeRawAd;
                        }
                        return null;
                    }
                } else {
                    readIn.nextNull();
                    return null;
                }
            }
            AwemeRawAd awemeRawAd2 = (AwemeRawAd) GsonProtectorUtils.fromJson(this.LIZ, readIn, AwemeRawAd.class);
            if (awemeRawAd2 != null) {
                awemeRawAd2.convertAwemeRawAd();
                return awemeRawAd2;
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, AwemeRawAd awemeRawAd) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.value(GsonProtectorUtils.toJson(this.LIZ, awemeRawAd));
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type.getRawType(), AwemeRawAd.class)) {
            return new AwemeRawAdAdapter(gson);
        }
        return null;
    }
}
