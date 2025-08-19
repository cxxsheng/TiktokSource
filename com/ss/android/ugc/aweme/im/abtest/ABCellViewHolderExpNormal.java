package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_chat_vh_use_cell")
/* loaded from: classes29.dex */
public final class ABCellViewHolderExpNormal {
    public static final int TYPE_FORBID_OLD_PRELOAD = 256;
    public static final int TYPE_INFLATE_OPT = 32;
    public static final int TYPE_LAZY_OPT = 128;
    public static final int TYPE_PRELOAD_OPT = 16;
    public static final int TYPE_RECYCLE_OPT = 8;
    public static final int TYPE_SCROLL_OPT = 64;
    public static final int TYPE_TO_MAP_OPT = 4;
    public static final int TYPE_USE_NEW_CELL = 1;
    public static final int TYPE_XML_OPT = 2;
    public static final ABCellViewHolderExpNormal INSTANCE = new ABCellViewHolderExpNormal();

    @Group(isDefault = true, value = "线上逻辑")
    public static final int DEFAULT = 405;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(91));

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean forbidOldPreload() {
        if ((getValue() & 256) == 256) {
            return true;
        }
        return false;
    }

    public final boolean isEnable() {
        if ((getValue() & 1) == 1) {
            return true;
        }
        return false;
    }

    public final boolean isInflateOpt() {
        if ((getValue() & 32) == 32) {
            return true;
        }
        return false;
    }

    public final boolean isLazyInteractOpt() {
        if ((getValue() & 128) == 128) {
            return true;
        }
        return false;
    }

    public final boolean isPreloadOpt() {
        if ((getValue() & 16) == 16) {
            return true;
        }
        return false;
    }

    public final boolean isRecycleOpt() {
        if ((getValue() & 8) == 8) {
            return true;
        }
        return false;
    }

    public final boolean isScrollPreloadOpt() {
        if ((getValue() & 64) == 64) {
            return true;
        }
        return false;
    }

    public final boolean isToMapOptOpen() {
        if ((getValue() & 4) == 4) {
            return true;
        }
        return false;
    }

    public final boolean isXmlOptOpen() {
        if ((getValue() & 2) == 2) {
            return true;
        }
        return false;
    }
}
