package com.bytedance.ies.im.core.api.exp;

import X.C20463414vV;
import com.bytedance.im.core.exp.OptConfig;
import com.bytedance.im.core.exp.PortraitStrategyConfig;
import com.bytedance.im.core.exp.StrategyConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class OptConfigTypeAdapter extends TypeAdapter<OptConfig> {
    public static final OptConfigTypeAdapter LIZ = new OptConfigTypeAdapter();

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.im.core.exp.OptConfig, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final OptConfig com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZ(jsonReader);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static OptConfig LIZ(JsonReader src) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(src, "src");
        OptConfig optConfig = new OptConfig();
        src.beginObject();
        while (src.hasNext()) {
            String strNextName = src.nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1771244265:
                        if (!strNextName.equals("init_split_enable")) {
                            break;
                        } else {
                            optConfig.LJIIZILJ(src.nextBoolean());
                            break;
                        }
                    case -1633928984:
                        if (!strNextName.equals("template_enable")) {
                            break;
                        } else {
                            optConfig.LJIJJ(src.nextBoolean());
                            break;
                        }
                    case -1429387137:
                        if (!strNextName.equals("enable_alog")) {
                            break;
                        } else {
                            optConfig.LJIILIIL(src.nextBoolean());
                            break;
                        }
                    case -1298848381:
                        if (!strNextName.equals("enable")) {
                            break;
                        } else {
                            optConfig.LJIIL(src.nextBoolean());
                            break;
                        }
                    case -1165103027:
                        if (!strNextName.equals("base_task_sequence")) {
                            break;
                        } else {
                            JsonObject jsonObject = new JsonObject();
                            src.beginObject();
                            if (src.hasNext()) {
                                String strNextName2 = src.nextName();
                                if (Intrinsics.areEqual(strNextName2, "full")) {
                                    JsonArray jsonArray = new JsonArray();
                                    src.beginArray();
                                    while (src.hasNext()) {
                                        jsonArray.add(src.nextString());
                                    }
                                    src.endArray();
                                    jsonObject.add("full", jsonArray);
                                } else if (Intrinsics.areEqual(strNextName2, "insert")) {
                                    JsonArray jsonArray2 = new JsonArray();
                                    src.beginArray();
                                    while (src.hasNext()) {
                                        jsonArray2.add(src.nextString());
                                    }
                                    src.endArray();
                                    jsonObject.add("insert", jsonArray2);
                                }
                            }
                            src.endObject();
                            optConfig.LJIIJJI(jsonObject);
                            break;
                        }
                    case -283628164:
                        if (!strNextName.equals("enable_process_check")) {
                            break;
                        } else {
                            optConfig.LJIILLIIL(src.nextBoolean());
                            break;
                        }
                    case -30121849:
                        if (!strNextName.equals("im_sdk_login_sync_execute")) {
                            break;
                        } else {
                            optConfig.LJIILL(src.nextBoolean());
                            break;
                        }
                    case 41259110:
                        if (!strNextName.equals("portrait_config")) {
                            break;
                        } else {
                            PortraitStrategyConfigTypeAdapter.LIZ.getClass();
                            optConfig.LJIJ(PortraitStrategyConfigTypeAdapter.LIZ(src));
                            break;
                        }
                    case 424200296:
                        if (!strNextName.equals("second_opt")) {
                            break;
                        } else {
                            optConfig.LJIJI(src.nextBoolean());
                            break;
                        }
                    case 802091290:
                        if (!strNextName.equals("user_strategy_config")) {
                            break;
                        } else {
                            HashMap map = new HashMap();
                            src.beginObject();
                            String strNextName3 = src.nextName();
                            Intrinsics.checkNotNullExpressionValue(strNextName3, "nextName(...)");
                            int i = Integer.parseInt(strNextName3);
                            StrategyConfigTypeAdapter.LIZ.getClass();
                            StrategyConfig strategyConfigLIZ = StrategyConfigTypeAdapter.LIZ(src);
                            src.endObject();
                            map.put(Integer.valueOf(i), strategyConfigLIZ);
                            optConfig.LJIJJLI(map);
                            break;
                        }
                    case 1843084836:
                        if (!strNextName.equals("delay_pre_async")) {
                            break;
                        } else {
                            optConfig.LJIILJJIL(src.nextBoolean());
                            break;
                        }
                }
            }
        }
        src.endObject();
        return optConfig;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, OptConfig optConfig) {
        LIZIZ(jsonWriter, optConfig);
    }

    public static void LIZIZ(JsonWriter dst, OptConfig config) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(config, "config");
        dst.beginObject();
        dst.name("enable");
        dst.value(config.LIZIZ());
        dst.name("init_split_enable");
        dst.value(config.LJI());
        dst.name("enable_process_check");
        dst.value(config.LJFF());
        JsonObject jsonObjectLIZ = config.LIZ();
        if (jsonObjectLIZ != null && jsonObjectLIZ.size() > 0) {
            dst.name("base_task_sequence");
            dst.beginObject();
            if (jsonObjectLIZ.has("full")) {
                dst.name("full");
                dst.beginArray();
                JsonArray asJsonArray = jsonObjectLIZ.get("full").getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    dst.value(it.next().getAsString());
                }
                dst.endArray();
            } else if (jsonObjectLIZ.has("insert")) {
                dst.name("insert");
                dst.beginArray();
                JsonArray asJsonArray2 = jsonObjectLIZ.get("insert").getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                Iterator<JsonElement> it2 = asJsonArray2.iterator();
                while (it2.hasNext()) {
                    dst.value(it2.next().getAsString());
                }
                dst.endArray();
            }
            dst.endObject();
        }
        if (C20463414vV.LIZIZ != config.LJII()) {
            dst.name("portrait_config");
            PortraitStrategyConfigTypeAdapter portraitStrategyConfigTypeAdapter = PortraitStrategyConfigTypeAdapter.LIZ;
            PortraitStrategyConfig portraitStrategyConfigLJII = config.LJII();
            portraitStrategyConfigTypeAdapter.getClass();
            PortraitStrategyConfigTypeAdapter.LIZIZ(dst, portraitStrategyConfigLJII);
        }
        StrategyConfig strategyConfigLIZJ = IMServiceInitOptAB.LIZJ(config);
        if (strategyConfigLIZJ != null) {
            dst.name("user_strategy_config");
            dst.beginObject();
            dst.name(String.valueOf(IMServiceInitOptAB.LIZLLL(config.LJII())));
            StrategyConfigTypeAdapter.LIZ.getClass();
            StrategyConfigTypeAdapter.LIZIZ(dst, strategyConfigLIZJ);
            dst.endObject();
        }
        dst.name("template_enable");
        dst.value(config.LJIIIZ());
        dst.name("im_sdk_login_sync_execute");
        dst.value(config.LJ());
        dst.name("delay_pre_async");
        dst.value(config.LIZLLL());
        dst.name("second_opt");
        dst.value(config.LJIIIIZZ());
        dst.name("enable_alog");
        dst.value(config.LIZJ());
        dst.endObject();
    }
}
