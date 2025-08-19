package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("rt_view_pager_opt")
/* loaded from: classes.dex */
public final class RTViewPagerOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RTViewPagerOpt$enableAll$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.RTViewPagerOpt$enableAll$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(((Set) RTViewPagerOpt.LIZIZ.getValue()).contains("all"));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RTViewPagerOpt$value$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.experiment.RTViewPagerOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "rt_view_pager_opt", 31744, "");
            if (stringValue != null && stringValue.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new char[]{','}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                }
                return CollectionsKt___CollectionsKt.toSet(arrayList);
            }
            return SetsKt__SetsKt.emptySet();
        }
    });
}
