package com.bytedance.android.shopping.buynow.eventcenter.handle;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C352810Dlc;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfScrollToBottomFunction extends C0E64 {
    public final BuyNowViewModel LIZ;
    public final Map<String, RecyclerView> LIZIZ;
    public final RecyclerView LIZJ;

    public static void LIZLLL(RecyclerView recyclerView) {
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(recyclerView, 499);
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("orderListRunCatch ");
        sb.append("selfScrollToBottom");
        BuyNowLog.LIZ("OrderListThrowableUtils", StringBuilderCache.release(sb));
        try {
            aLambdaS838S0100000_7.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.ut.buy13", "rucat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                String message = th.getMessage();
                Map params = MapsKt__MapsKt.emptyMap();
                Intrinsics.checkNotNullParameter(params, "params");
                Lazy lazy2 = BuyNowLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("logForException ");
                sb2.append("selfScrollToBottom");
                sb2.append(' ');
                sb2.append(message);
                sb2.append(' ');
                sb2.append(params);
                BuyNowLog.LIZJ("OrderListThrowableUtils", StringBuilderCache.release(sb2));
                return;
            }
            throw th;
        }
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        BuyNowLog.LIZLLL("selfScrollToBottom", "selfScrollBottom starts");
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("popup_code");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            RecyclerView recyclerView = this.LIZIZ.get(str);
            if (recyclerView != null) {
                LIZLLL(recyclerView);
            } else {
                C352810Dlc.LIZLLL(this.LIZ.c, "selfScrollToBottom", "popup code is empty", input);
            }
        } else {
            LIZLLL(this.LIZJ);
        }
        BuyNowLog.LIZLLL("selfScrollToBottom", "selfScrollBottom finishes");
        return C0E67.LIZJ(false, null, null, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelfScrollToBottomFunction(BuyNowViewModel viewModel, Map<String, ? extends RecyclerView> popupMap, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(popupMap, "popupMap");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = viewModel;
        this.LIZIZ = popupMap;
        this.LIZJ = recyclerView;
    }
}
