package com.bytedance.ies.android.rifle.initializer.ad;

import X.C1544660qBp;
import kotlin.jvm.JvmStatic;

/* loaded from: classes26.dex */
public enum TypeEnum {
    START_WITH(0),
    CONTAINS(1),
    REGEX_MATCHES(2),
    REGEX_CONTAINS_MATCH_IN(3),
    EQUAL(4);

    public static final C1544660qBp Companion = new Object() { // from class: X.0qBp
    };
    public final int type;

    public final int getType() {
        return this.type;
    }

    @JvmStatic
    public static final boolean isRegex(int i) {
        Companion.getClass();
        if (i != REGEX_MATCHES.getType() && i != REGEX_CONTAINS_MATCH_IN.getType()) {
            return false;
        }
        return true;
    }

    TypeEnum(int i) {
        this.type = i;
    }
}
