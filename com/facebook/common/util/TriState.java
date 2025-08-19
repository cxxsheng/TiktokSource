package com.facebook.common.util;

import X.C1888350z8A;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum TriState {
    YES,
    NO,
    UNSET;

    public boolean isSet() {
        if (this != UNSET) {
            return true;
        }
        return false;
    }

    public int getDbValue() {
        int i = C1888350z8A.LIZ[ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 3;
            }
        }
        return i2;
    }

    public Boolean asBooleanObject() {
        int i = C1888350z8A.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unrecognized TriState value: ");
                sb.append(this);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public boolean asBoolean() {
        int i = C1888350z8A.LIZ[ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unrecognized TriState value: ");
                sb.append(this);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            throw new IllegalStateException("No boolean equivalent for UNSET");
        }
        return false;
    }

    public static TriState valueOf(boolean z) {
        if (z) {
            return YES;
        }
        return NO;
    }

    public static TriState fromDbValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return UNSET;
            }
            return NO;
        }
        return YES;
    }

    public static TriState valueOf(Boolean bool) {
        if (bool != null) {
            return valueOf(bool.booleanValue());
        }
        return UNSET;
    }

    public boolean asBoolean(boolean z) {
        int i = C1888350z8A.LIZ[ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            if (i == 3) {
                return z;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unrecognized TriState value: ");
            sb.append(this);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        return false;
    }
}
