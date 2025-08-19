package com.bytedance.android.window.shop.home.tab.presenter;

import X.C0NL2;
import X.C0NPE;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowTabPresenter$initOnce$2 extends FunctionReferenceImpl implements Function1<C0NPE, Integer> {
    public ECWindowTabPresenter$initOnce$2(Object obj) {
        super(1, obj, WindowTypeSeparatedAdapter.class, "getNearestDynamicInsertDistance", "getNearestDynamicInsertDistance(Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(C0NPE p0) {
        int i;
        Intrinsics.checkNotNullParameter(p0, "p0");
        WindowTypeSeparatedAdapter windowTypeSeparatedAdapter = (WindowTypeSeparatedAdapter) this.receiver;
        windowTypeSeparatedAdapter.getClass();
        int i2 = 0;
        if (!C0NL2.LIZ(p0)) {
            int iIndexOf = ((ArrayList) windowTypeSeparatedAdapter.l).indexOf(p0);
            if (iIndexOf >= 0) {
                int size = ((ArrayList) windowTypeSeparatedAdapter.l).size();
                i2 = 1;
                while (i2 <= size / 2) {
                    int i3 = iIndexOf - i2;
                    if ((i3 >= 0 && C0NL2.LIZ((C0NPE) ((ArrayList) windowTypeSeparatedAdapter.l).get(i3))) || ((i = iIndexOf + i2) < size && C0NL2.LIZ((C0NPE) ((ArrayList) windowTypeSeparatedAdapter.l).get(i)))) {
                        break;
                    }
                    i2++;
                    if (i2 < 0) {
                        break;
                    }
                }
                i2 = UserPublishActiveness.INVALID_VALUE;
            } else {
                i2 = UserPublishActiveness.INVALID_VALUE;
            }
        }
        return Integer.valueOf(i2);
    }
}
