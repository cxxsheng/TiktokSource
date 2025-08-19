package com.bytedance.ies.im.core.api.exp;

import com.bytedance.im.core.exp.PortraitStrategyConfig;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PortraitStrategyConfigTypeAdapter extends TypeAdapter<PortraitStrategyConfig> {
    public static final PortraitStrategyConfigTypeAdapter LIZ = new PortraitStrategyConfigTypeAdapter();

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.im.core.exp.PortraitStrategyConfig, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final PortraitStrategyConfig com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZ(jsonReader);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static PortraitStrategyConfig LIZ(JsonReader src) {
        Intrinsics.checkNotNullParameter(src, "src");
        PortraitStrategyConfig portraitStrategyConfig = new PortraitStrategyConfig();
        src.beginObject();
        while (src.hasNext()) {
            String strNextName = src.nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1970831469:
                        if (!strNextName.equals("strategy_key")) {
                            break;
                        } else {
                            portraitStrategyConfig.LJI(src.nextString());
                            break;
                        }
                    case -1298848381:
                        if (!strNextName.equals("enable")) {
                            break;
                        } else {
                            portraitStrategyConfig.LJFF(src.nextBoolean());
                            break;
                        }
                    case -966148137:
                        if (!strNextName.equals("strategy_name")) {
                            break;
                        } else {
                            portraitStrategyConfig.LJII(src.nextString());
                            break;
                        }
                    case 1318671859:
                        if (!strNextName.equals("default_value")) {
                            break;
                        } else {
                            portraitStrategyConfig.LJ(src.nextInt());
                            break;
                        }
                }
            }
        }
        src.endObject();
        return portraitStrategyConfig;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, PortraitStrategyConfig portraitStrategyConfig) {
        LIZIZ(jsonWriter, portraitStrategyConfig);
    }

    public static void LIZIZ(JsonWriter dst, PortraitStrategyConfig config) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(config, "config");
        dst.beginObject();
        dst.name("enable");
        dst.value(config.LIZIZ());
        dst.name("strategy_name");
        dst.value(config.LIZLLL());
        dst.name("strategy_key");
        dst.value(config.LIZJ());
        dst.name("default_value");
        dst.value(Integer.valueOf(config.LIZ()));
        dst.endObject();
    }
}
