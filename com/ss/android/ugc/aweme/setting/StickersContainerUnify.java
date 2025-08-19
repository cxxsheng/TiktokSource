package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("sticker_container_unify")
/* loaded from: classes28.dex */
public final class StickersContainerUnify {
    public static final StickersContainerUnify INSTANCE = new StickersContainerUnify();

    @Group(isDefault = true, value = "关闭")
    public static final int OPTION_DEFAULT = 0;

    @Group("全局贴纸")
    public static final int OPTION_PROJECT = 1;

    @Group("全局贴纸+标记")
    public static final int OPTION_PROJECT_TAG = 2;

    @Group("全局贴纸+标记+打入型可交互贴纸")
    public static final int OPTION_PROJECT_TAG_HASHTAG = 3;

    @JvmStatic
    public static final int get() {
        return ABManager.getInstance().getIntValue(true, "sticker_container_unify", 31744, 0);
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (get() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean useNewStickerPosition(InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (StickerUtils.INSTANCE.isProjectSticker(struct.getType())) {
            if (get() >= 1 && StickerUtils.LIZ(struct)) {
                return true;
            }
        } else if (struct.getType() == 19) {
            if (get() >= 2 && StickerUtils.LIZ(struct)) {
                return true;
            }
        } else {
            int type = struct.getType();
            if ((type == 8 || type == 9 || type == 1 || type == 14) && get() >= 3 && StickerUtils.LIZ(struct)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean useNewTagViewGroupSize(List<? extends InteractStickerStruct> list) {
        if (get() < 2 || list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            StickerUtils stickerUtils = StickerUtils.INSTANCE;
            int type = ((InteractStickerStruct) obj).getType();
            stickerUtils.getClass();
            if (type == 19) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it.next();
            StickerUtils.INSTANCE.getClass();
            if (!StickerUtils.LIZ(interactStickerStruct)) {
                return false;
            }
        }
        return true;
    }
}
