package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("enable_reuse_cover_from_2c_scene")
/* loaded from: classes.dex */
public final class TwoColToDetailCoverOptScene {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TwoColToDetailCoverOptScene$scenes$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.experiment.TwoColToDetailCoverOptScene$scenes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "enable_reuse_cover_from_2c_scene", 31744, "homepage_square");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((TwoColToDetailCoverOptScene$sceneList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.experiment.TwoColToDetailCoverOptScene$sceneList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String str = (String) TwoColToDetailCoverOptScene.LIZ.getValue();
            ArrayList arrayList = new ArrayList();
            if (str != null && str.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) str).toString(), new char[]{','}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList2.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() != 0) {
                        arrayList3.add(next);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (!arrayList.contains(next2)) {
                        arrayList.add(next2);
                    }
                }
            }
            return arrayList;
        }
    });
}
