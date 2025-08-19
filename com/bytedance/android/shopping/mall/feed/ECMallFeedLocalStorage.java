package com.bytedance.android.shopping.mall.feed;

import X.C284870AzK;
import X.C284880AzL;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class ECMallFeedLocalStorage {
    public static final Lazy<Integer> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(417));
    public final Context LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;
    public List<String> LJFF;

    public final SharedPreferences LIZIZ() {
        return (SharedPreferences) this.LJ.getValue();
    }

    public final boolean LIZ(long j) {
        List<C284880AzL> list;
        if (j > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            long j2 = 60;
            long jIntValue = LJI.getValue().intValue() * 1000 * j2 * j2 * 24;
            Long l = this.LIZJ;
            if (l != null && l.longValue() > 0) {
                jIntValue = l.longValue();
            }
            if (jCurrentTimeMillis <= jIntValue) {
                Lazy<ECMallFeedLocalStorageConfig> lazy = ECMallFeedLocalStorageConfig.LIZIZ;
                String pageName = this.LIZIZ;
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                Map<String, List<C284880AzL>> mapLIZ = ECMallFeedLocalStorageConfig.LIZIZ.getValue().LIZ();
                if (mapLIZ != null && (list = mapLIZ.get(pageName)) != null && (!list.isEmpty())) {
                    Iterator<C284880AzL> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().LIZ(j)) {
                        }
                    }
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt__StringsKt.isBlank(key)) {
            return null;
        }
        if (LIZ(LIZIZ().getLong(C284870AzK.LIZ(key), -1L))) {
            SharedPreferences.Editor editorEdit = LIZIZ().edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            SharedPreferences.Editor editorRemove = editorEdit.remove(C284870AzK.LIZ(key)).remove(key);
            Intrinsics.checkNotNullExpressionValue(editorRemove, "remove(...)");
            editorRemove.apply();
            return null;
        }
        String string = LIZIZ().getString(key, null);
        if (string == null || StringsKt__StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }

    public ECMallFeedLocalStorage(Context context, String str, Integer num, Long l) {
        int iIntValue;
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = l;
        if (num != null && num.intValue() > 0) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        this.LIZLLL = iIntValue;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 227));
    }
}
