package com.ss.android.ugc.aweme.applog;

import X.C345650Da4;
import X.C345660Da5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GsonTypeAdapter {
    public static final GsonTypeAdapter$booleanAsIntAdapter$1 LIZ = new TypeAdapter<Boolean>() { // from class: com.ss.android.ugc.aweme.applog.GsonTypeAdapter$booleanAsIntAdapter$1
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Boolean com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader in) {
            Intrinsics.checkNotNullParameter(in, "in");
            JsonToken jsonTokenPeek = in.peek();
            Intrinsics.checkNotNullExpressionValue(jsonTokenPeek, "peek(...)");
            int i = C345660Da5.LIZ[jsonTokenPeek.ordinal()];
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app1.GsonTypeAdapter$booleanAsIntAdapter$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
    public static final GsonTypeAdapter$intAsBooleanAdapter$1 LIZIZ = new TypeAdapter<Integer>() { // from class: com.ss.android.ugc.aweme.applog.GsonTypeAdapter$intAsBooleanAdapter$1
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Integer com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader in) {
            Intrinsics.checkNotNullParameter(in, "in");
            JsonToken jsonTokenPeek = in.peek();
            Intrinsics.checkNotNullExpressionValue(jsonTokenPeek, "peek(...)");
            int i = C345650Da4.LIZ[jsonTokenPeek.ordinal()];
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app1.GsonTypeAdapter$intAsBooleanAdapter$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(726));
}
