package com.bytedance.ies.ugc.aweme.photos.service;

import X.C0WNY;
import X.C826360WNb;
import X.C826370WNc;
import X.C826410WNg;
import X.C826420WNh;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.ies.ugc.aweme.photos.state.CreateRuleMather;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PhotosStateServiceImpl implements IPhotosStateService {
    public static volatile PhotosStateServiceImpl LIZJ;
    public final CreateRuleMather LIZ = new CreateRuleMather();
    public final C826360WNb LIZIZ = new C826360WNb();

    public static PhotosStateServiceImpl LIZLLL() {
        if (LIZJ == null) {
            synchronized (PhotosStateServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new PhotosStateServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public PhotosStateServiceImpl() {
        new C0WNY<Map<String, ? extends String>>() { // from class: X.0WNa
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService
    public final C826410WNg LIZJ(String str) {
        Map<String, Object> mapLIZIZ = this.LIZ.LIZIZ(str, "detail");
        if (mapLIZIZ == null) {
            mapLIZIZ = MapsKt__MapsKt.emptyMap();
        }
        return LJ(str, mapLIZIZ);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService
    public final void LIZ(C826410WNg photosStateData) {
        List list;
        List<String> listFilterIsInstance;
        Intrinsics.checkNotNullParameter(photosStateData, "photosStateData");
        Map<String, Object> mapLIZIZ = this.LIZ.LIZIZ(photosStateData.LIZ, photosStateData.LIZIZ);
        if (mapLIZIZ == null) {
            mapLIZIZ = MapsKt__MapsKt.emptyMap();
        }
        Object obj = mapLIZIZ.get("saveStatus");
        if (obj == null) {
            return;
        }
        HashMap map = new HashMap(mapLIZIZ);
        HashMap<String, Object> map2 = null;
        if ((obj instanceof List) && (list = (List) obj) != null && (listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(list, String.class)) != null) {
            for (String str : listFilterIsInstance) {
                map.put(str, photosStateData.LIZJ.opt(str));
            }
        }
        String scene = C826370WNc.LIZ(photosStateData.LIZ);
        String type = C826370WNc.LIZ(photosStateData.LIZIZ);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        CreateRuleMather createRuleMather = this.LIZ;
        createRuleMather.getClass();
        HashMap<String, HashMap<String, Object>> map3 = createRuleMather.LIZIZ;
        if (map3 != null) {
            String strLIZ = C826370WNc.LIZ(scene);
            String strLIZ2 = C826370WNc.LIZ(type);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(':');
            sb.append(strLIZ2);
            map2 = map3.get(StringBuilderCache.release(sb));
            if (map2 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZ);
                sb2.append(":*");
                map2 = map3.get(StringBuilderCache.release(sb2));
                if (map2 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("*:");
                    sb3.append(strLIZ2);
                    map2 = map3.get(StringBuilderCache.release(sb3));
                    if (map2 == null) {
                        map2 = map3.get("*:*");
                    }
                }
            }
        }
        HashMap<String, Object> map4 = map2;
        if (map4 != null) {
            map4.putAll(map);
        }
    }

    public static C826410WNg LJ(String str, Map map) {
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        C826420WNh c826420WNh = new C826420WNh();
        c826420WNh.LIZ = str;
        c826420WNh.LIZIZ = "detail";
        Object obj = map.get("enableAutoPlay");
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c826420WNh.LIZJ.put("enableAutoPlay", Boolean.valueOf(zBooleanValue));
        Object obj2 = map.get("muted");
        if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        c826420WNh.LIZJ.put("muted", Boolean.valueOf(zBooleanValue2));
        return c826420WNh.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService
    public final C826410WNg LIZIZ(C826410WNg enterFrom, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Map mapLIZIZ = this.LIZIZ.LIZIZ(enterFrom.LIZ, enterFrom.LIZIZ, str);
        Map<String, Object> mapLIZIZ2 = this.LIZ.LIZIZ(str, "detail");
        if (mapLIZIZ2 == null) {
            mapLIZIZ2 = MapsKt__MapsKt.emptyMap();
        }
        if (mapLIZIZ == null) {
            return LJ(str, mapLIZIZ2);
        }
        C826420WNh c826420WNh = new C826420WNh();
        c826420WNh.LIZIZ = "detail";
        c826420WNh.LIZ = str;
        for (Map.Entry entry : mapLIZIZ.entrySet()) {
            c826420WNh.LIZJ.put(entry.getKey(), enterFrom.LIZJ.opt((String) entry.getValue()));
        }
        if (MuteModeService.LIZIZ.LIZIZ()) {
            c826420WNh.LIZJ.put("muted", Boolean.TRUE);
            PhotosALog.LIZ("PhotosStateService", "全局静音模式开始，手动将当前场景设置为mute");
        }
        return c826420WNh.LIZ();
    }
}
