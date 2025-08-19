package com.ss.android.excitingvideo.utils;

import X.C347220Dcb;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.excitingvideo.model.BaseAd;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BaseAdTypeAdapter extends TypeAdapter<BaseAd> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final BaseAd com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (jsonReader != null) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != null) {
                int i = C347220Dcb.LIZ[jsonTokenPeek.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        jsonReader.nextNull();
                    }
                } else {
                    return new BaseAd(new JSONObject(jsonReader.nextString()));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected String or null but was ");
            sb.append(jsonTokenPeek);
            throw new JsonParseException(StringBuilderCache.release(sb));
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, BaseAd baseAd) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        BaseAd baseAd2 = baseAd;
        if (baseAd2 == null) {
            if (jsonWriter != null) {
                jsonWriter.nullValue();
            }
        } else {
            if (jsonWriter == null) {
                return;
            }
            JSONObject adJsonObject = baseAd2.getAdJsonObject();
            if (adJsonObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adJsonObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            jsonWriter.value(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
