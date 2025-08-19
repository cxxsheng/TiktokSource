package com.ss.android.ugc.aweme.dmt_integration.typeadapter;

import X.C345350DZa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BooleanAsIntTypeAdapter extends TypeAdapter<Integer> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Integer com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader in) {
        int i;
        Intrinsics.checkNotNullParameter(in, "in");
        JsonToken jsonTokenPeek = in.peek();
        if (jsonTokenPeek == null) {
            i = -1;
        } else {
            i = C345350DZa.LIZ[jsonTokenPeek.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (Boolean.parseBoolean(in.nextString())) {
                            return 1;
                        }
                        return 0;
                    }
                    throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                }
                try {
                    return Integer.valueOf(in.nextInt());
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dmt10.typ8.boo18", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new JsonSyntaxException(e);
                }
            }
            in.nextNull();
            return null;
        }
        if (in.nextBoolean()) {
            return 1;
        }
        return 0;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, Integer num) {
        Integer num2 = num;
        Intrinsics.checkNotNullParameter(out, "out");
        if (num2 == null) {
            out.nullValue();
        } else {
            out.value(num2);
        }
    }
}
