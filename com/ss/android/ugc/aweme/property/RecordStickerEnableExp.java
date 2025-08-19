package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ABKey("studio_record_sticker_enable_type")
/* loaded from: classes.dex */
public final class RecordStickerEnableExp {

    @Group(isDefault = true, value = "default")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("28");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RecordStickerEnableExp$enabledStickers$2) new Function0<ArrayList<Integer>>() { // from class: com.ss.android.ugc.aweme.property.RecordStickerEnableExp$enabledStickers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<Integer> invoke() {
            ArrayList<Integer> arrayList = new ArrayList<>();
            ABManager aBManager = ABManager.getInstance();
            ArrayList<String> arrayList2 = RecordStickerEnableExp.LIZ;
            ArrayList<String> arrayList3 = (ArrayList) aBManager.getValueSafely(true, "studio_record_sticker_enable_type", 31744, ArrayList.class, arrayList2);
            if (arrayList3 != null) {
                arrayList2 = arrayList3;
            }
            Iterator<String> it = arrayList2.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(it.next());
                if (intOrNull != null) {
                    arrayList.add(Integer.valueOf(intOrNull.intValue()));
                }
            }
            return arrayList;
        }
    });

    public static boolean LIZ() {
        return !((ArrayList) LIZIZ.getValue()).isEmpty();
    }

    public static boolean LIZIZ() {
        Lazy lazy = LIZIZ;
        if (!((ArrayList) lazy.getValue()).contains(4) && !((ArrayList) lazy.getValue()).contains(16)) {
            return false;
        }
        return true;
    }
}
