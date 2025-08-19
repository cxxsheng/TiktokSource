package com.bytedance.ies.ugc.aweme.hunter.jsb;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IntAdapter extends TypeAdapter<Integer> {
    /* JADX WARN: Type inference failed for: r0v21, types: [com.google.gson.JsonElement, java.lang.Integer] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Integer com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader in) {
        int i;
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(in);
        }
        Intrinsics.checkNotNullParameter(in, "in");
        try {
            if (in.peek() == null) {
                in.nextNull();
                return null;
            }
            if (in.peek() == JsonToken.BOOLEAN) {
                if (in.nextBoolean()) {
                    i = 1;
                } else {
                    i = 0;
                }
                return Integer.valueOf(i);
            }
            if (in.peek() == JsonToken.STRING) {
                try {
                    String strNextString = in.nextString();
                    Intrinsics.checkNotNullExpressionValue(strNextString, "nextString(...)");
                    return Integer.valueOf(Integer.parseInt(strNextString));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.js.int38", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return Integer.valueOf(in.nextInt());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.js.int38", "rea", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, Integer num) {
        Integer num2 = num;
        Intrinsics.checkNotNullParameter(out, "out");
        if (num2 == null) {
            try {
                num2 = -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.js.int38", "wr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        out.value(num2);
    }
}
