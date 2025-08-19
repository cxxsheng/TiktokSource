package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

/* loaded from: classes23.dex */
public final class CustomTagLengthLimit {
    public static final CustomTagLengthLimit INSTANCE = new CustomTagLengthLimit();

    @Group(isDefault = true)
    public static final int DEFAULT = 15;

    @JvmStatic
    public static final int get() {
        return 15;
    }

    public final int getDEFAULT() {
        return DEFAULT;
    }
}
