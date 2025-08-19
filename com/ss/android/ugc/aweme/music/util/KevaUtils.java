package com.ss.android.ugc.aweme.music.util;

import X.C345610Da0;
import X.C345620Da1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class KevaUtils {
    public static final Gson LIZ;

    static {
        TypeAdapter<Boolean> typeAdapter = new TypeAdapter<Boolean>() { // from class: com.ss.android.ugc.aweme.music.util.KevaUtils$Companion$booleanAsIntAdapter$1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final Boolean com_google_gson_Gson$5__read$___twin___(JsonReader in) {
                Intrinsics.checkNotNullParameter(in, "in");
                JsonToken jsonTokenPeek = in.peek();
                Intrinsics.checkNotNullExpressionValue(jsonTokenPeek, "peek(...)");
                int i = C345610Da0.LIZ[jsonTokenPeek.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                return Boolean.valueOf(Boolean.parseBoolean(in.nextString()));
                            }
                            throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                        }
                        try {
                            in.nextInt();
                            return Boolean.valueOf(Boolean.parseBoolean(in.nextString()));
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uti.KevaUtils$Companion$booleanAsIntAdapter$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            throw new JsonSyntaxException(e);
                        }
                    }
                    in.nextNull();
                    return null;
                }
                return Boolean.valueOf(in.nextBoolean());
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter out, Boolean bool) {
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(out, "out");
                if (bool2 == null) {
                    out.nullValue();
                } else {
                    out.value(bool2.booleanValue());
                }
            }
        };
        TypeAdapter<Integer> typeAdapter2 = new TypeAdapter<Integer>() { // from class: com.ss.android.ugc.aweme.music.util.KevaUtils$Companion$intAsBooleanAdapter$1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final Integer com_google_gson_Gson$5__read$___twin___(JsonReader in) {
                Intrinsics.checkNotNullParameter(in, "in");
                JsonToken jsonTokenPeek = in.peek();
                Intrinsics.checkNotNullExpressionValue(jsonTokenPeek, "peek(...)");
                int i = C345620Da1.LIZ[jsonTokenPeek.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                return Integer.valueOf(Boolean.parseBoolean(in.nextString()) ? 1 : 0);
                            }
                            throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                        }
                        try {
                            return Integer.valueOf(in.nextInt());
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uti.KevaUtils$Companion$intAsBooleanAdapter$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            throw new JsonSyntaxException(e);
                        }
                    }
                    in.nextNull();
                    return null;
                }
                return Integer.valueOf(in.nextBoolean() ? 1 : 0);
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
        };
        GsonBuilder gsonBuilder = new GsonBuilder();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, typeAdapter);
        gsonBuilder.registerTypeAdapter(cls, typeAdapter);
        Class cls2 = Integer.TYPE;
        gsonBuilder.registerTypeAdapter(cls2, typeAdapter2);
        gsonBuilder.registerTypeAdapter(cls2, typeAdapter2);
        gsonBuilder.setLenient();
        LIZ = gsonBuilder.create();
    }
}
