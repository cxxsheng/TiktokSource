package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("share_memory_mock_fav")
/* loaded from: classes17.dex */
public final class ShareMemoryMockFav {

    @Group(isDefault = true, value = "线上逻辑")
    public static final int DEFAULT = 0;
    public static final ShareMemoryMockFav INSTANCE = new ShareMemoryMockFav();

    @Group("mock用本地相册数据")
    public static final int MOCK_WITH_LOCAL = 1;

    @Group("mock用喜欢数据")
    public static final int MOCK_WITH_FAV = 2;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getMOCK_WITH_FAV() {
        return MOCK_WITH_FAV;
    }

    public final int getMOCK_WITH_LOCAL() {
        return MOCK_WITH_LOCAL;
    }

    public final boolean enable() {
        if (!mockLocal() && !mockFav()) {
            return false;
        }
        return true;
    }

    public final boolean mockFav() {
        if (ABManager.getInstance().getIntValue(true, "share_memory_mock_fav", 31744, 0) == MOCK_WITH_FAV) {
            return true;
        }
        return false;
    }

    public final boolean mockLocal() {
        if (ABManager.getInstance().getIntValue(true, "share_memory_mock_fav", 31744, 0) == MOCK_WITH_LOCAL) {
            return true;
        }
        return false;
    }
}
