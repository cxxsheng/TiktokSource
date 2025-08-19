package com.ss.android.ugc.aweme.search.adapter.phone;

import X.C1181120gjT;
import X.C886210Yiu;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMultiColumnUtils {
    public static final Map<Integer, String> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final int LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return LIZJ(fragment.getActivity(), (String) ((LinkedHashMap) LIZ).get(Integer.valueOf(fragment.hashCode())));
    }

    @JvmStatic
    public static final int LIZ(Context context, String str) {
        return LIZJ(context, str);
    }

    public static int LIZJ(Context context, String str) {
        Integer value;
        MultiColumnViewModel multiColumnViewModelLIZIZ;
        NextLiveData<Integer> nextLiveData;
        Integer value2;
        NextLiveData<Integer> nextLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isDoubleColumnListByServer] key: ");
        sb.append(str);
        sb.append(" currentvalue: ");
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        MultiColumnViewModel multiColumnViewModelLIZIZ2 = C886210Yiu.LIZIZ(context);
        if (multiColumnViewModelLIZIZ2 != null && (nextLiveData2 = multiColumnViewModelLIZIZ2.c) != null) {
            value = nextLiveData2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        C1181120gjT.LIZLLL("MultiColumnSMFAdapter", StringBuilderCache.release(sb));
        if ("general".equals(str) && (multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(context)) != null && (nextLiveData = multiColumnViewModelLIZIZ.c) != null && (value2 = nextLiveData.getValue()) != null) {
            return value2.intValue();
        }
        return 1;
    }
}
