package com.ss.android.ugc.aweme.lancet;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import me.ele.lancet.base.Origin;

/* loaded from: classes26.dex */
public class TTCJPayUtilLancet {
    public void declareNotUtilClass() {
    }

    public static TTCJPayUtils getInstance() {
        TTCJPayUtils tTCJPayUtils = (TTCJPayUtils) Origin.call();
        LocalTest.get().enableBoe();
        LocalTest.get().enableBoe();
        LocalTest.get().enablePpe();
        return tTCJPayUtils;
    }
}
