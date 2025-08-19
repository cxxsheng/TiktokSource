package com.ss.android.ugc.aweme.deeplink;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IntentWriteProxy {
    public final Intent LIZ;

    public IntentWriteProxy(Intent intent) {
        this.LIZ = intent;
    }

    public final void addFlags(int i) {
        Intent intent = this.LIZ;
        if (intent != null) {
            intent.addFlags(i);
        }
    }

    public final void putExtra(String name, Object value) {
        Intent intent;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            Intent intent2 = this.LIZ;
            if (intent2 != null) {
                intent2.putExtra(name, ((Boolean) value).booleanValue());
                return;
            }
            return;
        }
        if (value instanceof Byte) {
            Intent intent3 = this.LIZ;
            if (intent3 == null) {
                return;
            }
            intent3.putExtra(name, ((Number) value).byteValue());
            return;
        }
        if (value instanceof Character) {
            Intent intent4 = this.LIZ;
            if (intent4 == null) {
                return;
            }
            intent4.putExtra(name, ((Character) value).charValue());
            return;
        }
        if (value instanceof Short) {
            Intent intent5 = this.LIZ;
            if (intent5 == null) {
                return;
            }
            intent5.putExtra(name, ((Number) value).shortValue());
            return;
        }
        if (value instanceof Integer) {
            Intent intent6 = this.LIZ;
            if (intent6 == null) {
                return;
            }
            intent6.putExtra(name, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            Intent intent7 = this.LIZ;
            if (intent7 == null) {
                return;
            }
            intent7.putExtra(name, ((Number) value).longValue());
            return;
        }
        if (value instanceof Float) {
            Intent intent8 = this.LIZ;
            if (intent8 == null) {
                return;
            }
            intent8.putExtra(name, ((Number) value).floatValue());
            return;
        }
        if (value instanceof Double) {
            Intent intent9 = this.LIZ;
            if (intent9 == null) {
                return;
            }
            intent9.putExtra(name, ((Number) value).doubleValue());
            return;
        }
        if (value instanceof String) {
            Intent intent10 = this.LIZ;
            if (intent10 == null) {
                return;
            }
            intent10.putExtra(name, (String) value);
            return;
        }
        if (value instanceof CharSequence) {
            Intent intent11 = this.LIZ;
            if (intent11 == null) {
                return;
            }
            intent11.putExtra(name, (CharSequence) value);
            return;
        }
        if (value instanceof Parcelable) {
            Intent intent12 = this.LIZ;
            if (intent12 == null) {
                return;
            }
            intent12.putExtra(name, (Parcelable) value);
            return;
        }
        if (value instanceof Serializable) {
            Intent intent13 = this.LIZ;
            if (intent13 == null) {
                return;
            }
            intent13.putExtra(name, (Serializable) value);
            return;
        }
        if (value instanceof boolean[]) {
            Intent intent14 = this.LIZ;
            if (intent14 == null) {
                return;
            }
            intent14.putExtra(name, (boolean[]) value);
            return;
        }
        if (value instanceof byte[]) {
            Intent intent15 = this.LIZ;
            if (intent15 == null) {
                return;
            }
            intent15.putExtra(name, (byte[]) value);
            return;
        }
        if (value instanceof short[]) {
            Intent intent16 = this.LIZ;
            if (intent16 == null) {
                return;
            }
            intent16.putExtra(name, (short[]) value);
            return;
        }
        if (value instanceof char[]) {
            Intent intent17 = this.LIZ;
            if (intent17 == null) {
                return;
            }
            intent17.putExtra(name, (char[]) value);
            return;
        }
        if (value instanceof int[]) {
            Intent intent18 = this.LIZ;
            if (intent18 == null) {
                return;
            }
            intent18.putExtra(name, (int[]) value);
            return;
        }
        if (value instanceof long[]) {
            Intent intent19 = this.LIZ;
            if (intent19 == null) {
                return;
            }
            intent19.putExtra(name, (long[]) value);
            return;
        }
        if (value instanceof float[]) {
            Intent intent20 = this.LIZ;
            if (intent20 == null) {
                return;
            }
            intent20.putExtra(name, (float[]) value);
            return;
        }
        if (value instanceof double[]) {
            Intent intent21 = this.LIZ;
            if (intent21 == null) {
                return;
            }
            intent21.putExtra(name, (double[]) value);
            return;
        }
        if (!(value instanceof Bundle) || (intent = this.LIZ) == null) {
            return;
        }
        intent.putExtra(name, (Bundle) value);
    }
}
