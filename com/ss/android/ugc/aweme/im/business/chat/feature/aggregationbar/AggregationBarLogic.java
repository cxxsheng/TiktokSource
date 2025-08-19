package com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar;

import X.C1753210vcC;
import X.C1753280vcJ;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedPriorityLogic;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class AggregationBarLogic extends NestedPriorityLogic<C1753210vcC> implements AggregationBarLogicApi {
    public static final C1753280vcJ Companion = new Object() { // from class: X.0vcJ
    };
    public boolean curIsFold;
    public int foldStatus;
    public Map<Integer, Integer> showingChildMap;

    public static /* synthetic */ void getFoldStatus$annotations() {
    }

    public final boolean curIsFold() {
        return this.curIsFold;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
    }

    public final int getShowingChildCount() {
        return CollectionsKt___CollectionsKt.sumOfInt(this.showingChildMap.values());
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(23));
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(24));
    }

    public final int getFirstShowingChildType() {
        if (this.showingChildMap.containsKey(1)) {
            return 1;
        }
        if (this.showingChildMap.containsKey(0)) {
            return 0;
        }
        return -1;
    }

    public final void updateFoldStatus() {
        int i;
        int showingChildCount = getShowingChildCount();
        if (showingChildCount <= 0) {
            i = 0;
        } else if (showingChildCount == 1) {
            i = 1;
        } else if (this.curIsFold) {
            i = 2;
        } else {
            i = 3;
        }
        setState(new ALambdaS134S0101000_34(i, this, 4));
    }

    public final void setCurIsFold(boolean z) {
        this.curIsFold = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregationBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.showingChildMap = new LinkedHashMap();
        this.foldStatus = 2;
        this.curIsFold = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogicApi
    public void onChildUpdated(int i, int i2) {
        if (i2 > 0) {
            this.showingChildMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            this.showingChildMap.remove(Integer.valueOf(i));
        }
        if (getShowingChildCount() > 0) {
            requestToShow();
        } else {
            requestToHide();
        }
        updateFoldStatus();
    }
}
