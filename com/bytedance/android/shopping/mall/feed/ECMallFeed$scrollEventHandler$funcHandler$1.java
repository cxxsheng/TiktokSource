package com.bytedance.android.shopping.mall.feed;

import X.C587100Mtd;
import X.C591760N2t;
import android.text.TextUtils;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class ECMallFeed$scrollEventHandler$funcHandler$1 extends Lambda implements Function2<Integer, Boolean, Unit> {
    public final /* synthetic */ Ref.LongRef $lastInvokeTime;
    public final /* synthetic */ ECMallFeed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallFeed$scrollEventHandler$funcHandler$1(ECMallFeed eCMallFeed, Ref.LongRef longRef) {
        super(2);
        this.this$0 = eCMallFeed;
        this.$lastInvokeTime = longRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        int iIntValue;
        int iIntValue2 = num.intValue();
        boolean zBooleanValue = bool.booleanValue();
        Integer num2 = this.this$0.LJJJJJ;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        this.this$0.LIZIZ.xo();
        this.this$0.LIZIZ.kS(iIntValue2, iIntValue);
        if (zBooleanValue || System.currentTimeMillis() - this.$lastInvokeTime.element > this.this$0.LIZJ.LJIJJLI) {
            this.$lastInvokeTime.element = System.currentTimeMillis();
            if (TextUtils.equals(this.this$0.LIZJ.LIZJ, "xtab_homepage")) {
                C587100Mtd.LIZ.getClass();
                if (iIntValue2 >= 0 && C587100Mtd.LIZIZ == 0) {
                    int i = iIntValue2 - C587100Mtd.LIZLLL;
                    if (i > 0) {
                        C587100Mtd.LIZJ = 0;
                        C587100Mtd.LIZLLL = iIntValue2;
                    } else {
                        if (i < 0) {
                            int iAbs = C587100Mtd.LIZJ + Math.abs(i);
                            C587100Mtd.LIZJ = iAbs;
                            if (iAbs > 300) {
                                C591760N2t.LIZIZ.installDesktopApp("ecom_desktop_icon", "ecom_shop_home_page_new", "half_screen", ProfileManager.VERSION);
                                C587100Mtd.LIZIZ = 1;
                            }
                        }
                        C587100Mtd.LIZLLL = iIntValue2;
                    }
                }
            }
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.mallFeedDidScroll", this.this$0.LJIILLIIL(), MapsKt__MapsKt.mapOf(TuplesKt.to("y", Integer.valueOf(iIntValue2)), TuplesKt.to("tabId", Integer.valueOf(iIntValue))), false, false));
            this.this$0.LIZIZ.f6(iIntValue2, iIntValue);
            this.this$0.LIZIZ.xo();
        }
        return Unit.INSTANCE;
    }
}
