package com.bytedance.ies.im.core.api.exp;

import com.bytedance.im.core.exp.StrategyConfig;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class StrategyConfigTypeAdapter extends TypeAdapter<StrategyConfig> {
    public static final StrategyConfigTypeAdapter LIZ = new StrategyConfigTypeAdapter();

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.im.core.exp.StrategyConfig, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final StrategyConfig com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZ(jsonReader);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static StrategyConfig LIZ(JsonReader src) {
        Intrinsics.checkNotNullParameter(src, "src");
        StrategyConfig strategyConfig = new StrategyConfig();
        src.beginObject();
        while (src.hasNext()) {
            String strNextName = src.nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1956700211:
                        if (!strNextName.equals("preload_delay")) {
                            break;
                        } else {
                            strategyConfig.LJIIIZ(src.nextInt());
                            break;
                        }
                    case -1260432416:
                        if (!strNextName.equals("task_type_info_white_map")) {
                            break;
                        } else {
                            HashMap map = new HashMap();
                            src.beginObject();
                            while (src.hasNext()) {
                                String strNextName2 = src.nextName();
                                Intrinsics.checkNotNullExpressionValue(strNextName2, "nextName(...)");
                                map.put(Integer.valueOf(Integer.parseInt(strNextName2)), Integer.valueOf(src.nextInt()));
                            }
                            src.endObject();
                            strategyConfig.LJIILLIIL(map);
                            break;
                        }
                    case -139036330:
                        if (!strNextName.equals("recent_link_opt_delay")) {
                            break;
                        } else {
                            strategyConfig.LJIIJ(src.nextInt());
                            break;
                        }
                    case 710801672:
                        if (!strNextName.equals("work_thread_count")) {
                            break;
                        } else {
                            strategyConfig.LJIIZILJ(src.nextInt());
                            break;
                        }
                    case 995335511:
                        if (!strNextName.equals("task_config_enable_list")) {
                            break;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            src.beginArray();
                            while (src.hasNext()) {
                                arrayList.add(Integer.valueOf(src.nextInt()));
                            }
                            src.endArray();
                            strategyConfig.LJIILIIL(arrayList);
                            break;
                        }
                    case 1077939623:
                        if (!strNextName.equals("task_type_change_enable")) {
                            break;
                        } else {
                            strategyConfig.LJIILJJIL(src.nextInt());
                            break;
                        }
                    case 1155753912:
                        if (!strNextName.equals("task_config_disable_list")) {
                            break;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            src.beginArray();
                            while (src.hasNext()) {
                                arrayList2.add(Integer.valueOf(src.nextInt()));
                            }
                            src.endArray();
                            strategyConfig.LJIIL(arrayList2);
                            break;
                        }
                    case 1726430390:
                        if (!strNextName.equals("task_type_info_black_map")) {
                            break;
                        } else {
                            HashMap map2 = new HashMap();
                            src.beginObject();
                            while (src.hasNext()) {
                                String strNextName3 = src.nextName();
                                Intrinsics.checkNotNullExpressionValue(strNextName3, "nextName(...)");
                                map2.put(Integer.valueOf(Integer.parseInt(strNextName3)), Integer.valueOf(src.nextInt()));
                            }
                            src.endObject();
                            strategyConfig.LJIILL(map2);
                            break;
                        }
                    case 1787798387:
                        if (!strNextName.equals("strategy")) {
                            break;
                        } else {
                            strategyConfig.LJIIJJI(src.nextInt());
                            break;
                        }
                }
            }
        }
        src.endObject();
        return strategyConfig;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, StrategyConfig strategyConfig) {
        LIZIZ(jsonWriter, strategyConfig);
    }

    public static void LIZIZ(JsonWriter dst, StrategyConfig config) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(config, "config");
        dst.beginObject();
        dst.name("strategy");
        dst.value(Integer.valueOf(config.LIZJ()));
        dst.name("preload_delay");
        dst.value(Integer.valueOf(config.LIZ()));
        dst.name("recent_link_opt_delay");
        dst.value(Integer.valueOf(config.LIZIZ()));
        dst.name("work_thread_count");
        dst.value(Integer.valueOf(config.LJIIIIZZ()));
        List<Integer> listLIZLLL = config.LIZLLL();
        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
            dst.name("task_config_disable_list");
            dst.beginArray();
            List<Integer> listLIZLLL2 = config.LIZLLL();
            if (listLIZLLL2 != null) {
                Iterator<T> it = listLIZLLL2.iterator();
                while (it.hasNext()) {
                    dst.value(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }
            dst.endArray();
        }
        List<Integer> listLJ = config.LJ();
        if (listLJ != null && !listLJ.isEmpty()) {
            dst.name("task_config_enable_list");
            dst.beginArray();
            List<Integer> listLJ2 = config.LJ();
            if (listLJ2 != null) {
                Iterator<T> it2 = listLJ2.iterator();
                while (it2.hasNext()) {
                    dst.value(Integer.valueOf(((Number) it2.next()).intValue()));
                }
            }
            dst.endArray();
        }
        dst.name("task_type_change_enable");
        dst.value(Integer.valueOf(config.LJFF()));
        Map<Integer, Integer> mapLJII = config.LJII();
        if (mapLJII != null && !mapLJII.isEmpty()) {
            dst.name("task_type_info_white_map");
            dst.beginObject();
            Map<Integer, Integer> mapLJII2 = config.LJII();
            if (mapLJII2 != null) {
                for (Map.Entry<Integer, Integer> entry : mapLJII2.entrySet()) {
                    dst.name(String.valueOf(entry.getKey().intValue()));
                    dst.value(entry.getValue());
                }
            }
            dst.endObject();
        }
        Map<Integer, Integer> mapLJI = config.LJI();
        if (mapLJI != null && !mapLJI.isEmpty()) {
            dst.name("task_type_info_black_map");
            dst.beginObject();
            Map<Integer, Integer> mapLJI2 = config.LJI();
            if (mapLJI2 != null) {
                for (Map.Entry<Integer, Integer> entry2 : mapLJI2.entrySet()) {
                    dst.name(String.valueOf(entry2.getKey().intValue()));
                    dst.value(entry2.getValue());
                }
            }
            dst.endObject();
        }
        dst.endObject();
    }
}
