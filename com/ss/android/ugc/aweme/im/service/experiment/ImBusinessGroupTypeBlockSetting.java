package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_group_type_block_lists")
/* loaded from: classes.dex */
public final class ImBusinessGroupTypeBlockSetting {
    public static final ImBusinessGroupTypeBlockSetting INSTANCE = new ImBusinessGroupTypeBlockSetting();

    @Group(isDefault = true, value = "默认")
    public static final HashMap<String, List<Integer>> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImBusinessGroupTypeBlockSetting$blockBusinessList$2) new Function0<Map<String, ? extends List<? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.ImBusinessGroupTypeBlockSetting$blockBusinessList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends List<? extends Integer>> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            HashMap<String, List<Integer>> map = ImBusinessGroupTypeBlockSetting.LIZ;
            Map<String, ? extends List<? extends Integer>> map2 = (Map) settingsManager.getValueSafely("im_group_type_block_lists", HashMap.class, map);
            if (map2 == null) {
                ImBusinessGroupTypeBlockSetting.INSTANCE.getClass();
                return map;
            }
            return map2;
        }
    });

    public final List<Integer> getGroupStickerBlockList() {
        return (List) ((Map) LIZIZ.getValue()).get("group_sticker");
    }

    public final boolean isBlockType(Integer num) {
        boolean z = false;
        if (num == null) {
            return false;
        }
        List<Integer> groupStickerBlockList = getGroupStickerBlockList();
        if (groupStickerBlockList != null) {
            Iterator<T> it = groupStickerBlockList.iterator();
            while (it.hasNext()) {
                if (num.intValue() == ((Number) it.next()).intValue()) {
                    z = true;
                }
            }
        }
        return z;
    }
}
