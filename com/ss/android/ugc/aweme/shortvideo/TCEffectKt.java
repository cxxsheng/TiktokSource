package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ui.EffectTrackEvent;
import com.ss.android.ugc.aweme.shortvideo.ui.TCEffectField;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class TCEffectKt {
    public static final String LIZIZ(ArrayList<TimeSpeedModelExtension> modelExtensions) {
        Intrinsics.checkNotNullParameter(modelExtensions, "modelExtensions");
        return LIZ(modelExtensions, AFLambdaS371S0000000_16.get$arr$(180));
    }

    public static final String LIZJ(ArrayList<TimeSpeedModelExtension> modelExtensions) {
        Intrinsics.checkNotNullParameter(modelExtensions, "modelExtensions");
        return LIZ(modelExtensions, AFLambdaS371S0000000_16.get$arr$(181));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(ArrayList<TimeSpeedModelExtension> arrayList, Function1<? super EffectTrackEvent, Boolean> function1) {
        List<EffectTrackEvent> effectTrackEventList;
        String string;
        ArrayList arrayList2 = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
        while (true) {
            String strJoinToString$default = "";
            if (!it.hasNext()) {
                break;
            }
            TimeSpeedModelExtension next = it.next();
            Intrinsics.checkNotNullParameter(next, "<this>");
            TCEffectField tCEffectField = (TCEffectField) next.getFromRecordExtras("extra_tc_effect_field");
            if (tCEffectField != null && (effectTrackEventList = tCEffectField.getEffectTrackEventList()) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : effectTrackEventList) {
                    if (function1.invoke(obj).booleanValue()) {
                        arrayList3.add(obj);
                    }
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            Map<String, String> eventMap = ((EffectTrackEvent) it2.next()).getEventMap();
                            if (eventMap == null || eventMap.isEmpty()) {
                                string = "";
                            } else {
                                StringBuilder sb = new StringBuilder();
                                for (Map.Entry<String, String> entry : eventMap.entrySet()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(entry.getKey());
                                    sb2.append(':');
                                    sb2.append(entry.getValue());
                                    sb2.append(',');
                                    sb.append(StringBuilderCache.release(sb2));
                                }
                                sb.deleteCharAt(StringsKt__StringsKt.getLastIndex(sb));
                                string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            }
                            arrayList4.add(string);
                        }
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList4, null, null, null, 0, null, null, 63, null);
                    }
                    arrayList2.add(strJoinToString$default);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "; ", null, null, 0, null, null, 62, null);
    }
}
