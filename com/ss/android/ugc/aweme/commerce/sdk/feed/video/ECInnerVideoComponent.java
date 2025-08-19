package com.ss.android.ugc.aweme.commerce.sdk.feed.video;

import X.C01SF;
import X.C01XA;
import X.C1029530cmy;
import X.C1029800cnP;
import X.C1046990dF8;
import X.InterfaceC1659530tB6;
import Y.AConsumerS89S0100000_1;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECInnerVideoComponent extends AbsFeedComponent {
    public final CommerceInnerVideoApi j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECInnerVideoComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECInnerVideoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        CommerceInnerVideoApi.LIZ.getClass();
        this.j = C1046990dF8.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1029530cmy c1029530cmy;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            Object obj = currentAweme.mallVideoLiveCardData;
            if ((obj instanceof C1029530cmy) && (c1029530cmy = (C1029530cmy) obj) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C01XA(Integer.valueOf(c1029530cmy.LJ()), c1029530cmy.LIZJ()));
                List<C1029800cnP> listLIZLLL = c1029530cmy.LIZLLL();
                if (listLIZLLL != null) {
                    Iterator<T> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C01XA(38, ((C1029800cnP) it.next()).LIZJ()));
                    }
                }
                this.j.impression(this.a.getFeedParamP().getEcPageName(), this.a.getFeedParamP().getEnterFrom(), new C01SF(arrayList)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(AFLambdaS382S0000000_24.get$arr$(64), 7), new AConsumerS89S0100000_1(AFLambdaS382S0000000_24.get$arr$(65), 7));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) {
        this.a.getFeedParamP().setEcShouldHideBottomBar(true);
    }
}
