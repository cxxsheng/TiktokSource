package com.ss.android.ugc.aweme.feed.model;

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

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JsonToken.values().length];
            try {
                iArr[JsonToken.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.BooleanAsIntTypeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[JsonToken.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.mo.BooleanAsIntTypeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.mo.BooleanAsIntTypeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[JsonToken.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.mo.BooleanAsIntTypeAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Integer com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader reader) {
        int i;
        Intrinsics.checkNotNullParameter(reader, "reader");
        JsonToken jsonTokenPeek = reader.peek();
        if (jsonTokenPeek == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[jsonTokenPeek.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (Boolean.parseBoolean(reader.nextString())) {
                            return 1;
                        }
                        return 0;
                    }
                    throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                }
                try {
                    return Integer.valueOf(reader.nextInt());
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.boo18", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new JsonSyntaxException(e);
                }
            }
            reader.nextNull();
            return null;
        }
        if (reader.nextBoolean()) {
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
