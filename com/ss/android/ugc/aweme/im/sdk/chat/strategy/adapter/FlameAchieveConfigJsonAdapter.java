package com.ss.android.ugc.aweme.im.sdk.chat.strategy.adapter;

import X.C840820Wrt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FlameAchieveConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.lang.reflect.Field;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FlameAchieveConfigJsonAdapter extends TypeAdapter<FlameAchieveConfig> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final FlameAchieveConfig com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) throws Exception {
        JsonToken jsonTokenPeek;
        String string;
        Field[] fields;
        if (jsonReader != null) {
            jsonTokenPeek = jsonReader.peek();
        } else {
            jsonTokenPeek = null;
        }
        if (jsonTokenPeek == JsonToken.NULL) {
            jsonReader.nextNull();
        } else {
            JsonElement jsonElement = Streams.parse(jsonReader);
            if (jsonElement == null) {
                string = null;
            } else {
                try {
                    string = jsonElement.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.str.ada.fla36", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "FlameAchieveConfigJsonAdapter");
                    String channel = C840820Wrt.LIZ().getChannel();
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    String lowerCase = channel.toLowerCase(US);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "local_test", false, 2, (Object) null)) {
                        throw e;
                    }
                }
            }
            FlameAchieveConfig flameAchieveConfig = new FlameAchieveConfig();
            flameAchieveConfig.LIZIZ(string);
            IBusinessData iBusinessData = (IBusinessData) GsonUtil.LJII(IBusinessData.class, string);
            if (iBusinessData != null && (fields = iBusinessData.getClass().getFields()) != null) {
                for (Field field : fields) {
                    field.setAccessible(true);
                    Object obj = field.get(iBusinessData);
                    if (obj != null) {
                        field.set(flameAchieveConfig, obj);
                    }
                }
            }
            return flameAchieveConfig;
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, FlameAchieveConfig flameAchieveConfig) {
        String strLIZ;
        FlameAchieveConfig flameAchieveConfig2 = flameAchieveConfig;
        JsonParser jsonParser = new JsonParser();
        if (flameAchieveConfig2 == null || (strLIZ = flameAchieveConfig2.LIZ()) == null) {
            strLIZ = "";
        }
        JsonElement jsonElement = GsonProtectorUtils.parse(jsonParser, strLIZ);
        Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
        TypeAdapters.JSON_ELEMENT.write(jsonWriter, jsonElement);
    }
}
