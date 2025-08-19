package com.bytedance.android.shopping.store.home.preload.resource;

import X.C0E43;
import X.C0NRZ;
import X.C0NV6;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.ExecutorType;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreResourcePreloadManager {
    public static final Lazy<ECStoreResourcePreloadManager> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS311S0000000_14.get$arr$(401));
    public final ConcurrentHashMap<Integer, View> LIZ = new ConcurrentHashMap<>();
    public final List<Integer> LIZIZ;

    public ECStoreResourcePreloadManager() {
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R.layout.__res_0x7f0d0eac), Integer.valueOf(R.layout.__res_0x7f0d0ec6), Integer.valueOf(R.layout.__res_0x7f0d0eb3), Integer.valueOf(R.layout.__res_0x7f0d0ec9), Integer.valueOf(R.layout.__res_0x7f0d0ec8), Integer.valueOf(R.layout.__res_0x7f0d0eb4));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0e50));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0ea1));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0ec0));
        boolean z = C0NV6.LIZ;
        boolean z2 = C0NV6.LIZJ;
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0e53));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0e84));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0eb2));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0ec7));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0eca));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0e4c));
        listMutableListOf.add(Integer.valueOf(R.layout.__res_0x7f0d0e71));
        this.LIZIZ = listMutableListOf;
    }

    public static boolean LIZJ(ECStoreParam eCStoreParam, PageType pageType) {
        if (pageType != PageType.ISV && pageType != PageType.FEATURED) {
            if (eCStoreParam.getTabId() != null) {
                Integer tabId = eCStoreParam.getTabId();
                if (tabId != null && tabId.intValue() == 3) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final View LIZ(int i, Context context) {
        MutableContextWrapper mutableContextWrapper;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewRemove = this.LIZ.remove(Integer.valueOf(i));
        Context context2 = null;
        if (viewRemove != null) {
            context2 = viewRemove.getContext();
        }
        if ((context2 instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context2) != null) {
            mutableContextWrapper.setBaseContext(new ContextThemeWrapper(context, R.style.__res_0x7f12046b));
        }
        return viewRemove;
    }

    public final void LIZIZ(Context context, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(context, this, 87);
        eCTaskManagerLIZ.getClass();
        C0E43.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, aLambdaS539S0200000_14);
    }
}
