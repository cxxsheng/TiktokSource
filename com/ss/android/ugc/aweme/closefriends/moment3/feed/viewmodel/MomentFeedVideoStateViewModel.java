package com.ss.android.ugc.aweme.closefriends.moment3.feed.viewmodel;

import X.C508060JpR;
import X.C979603lX;
import X.C983003m5;
import X.InterfaceC1400760mRj;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;

/* loaded from: classes24.dex */
public final class MomentFeedVideoStateViewModel extends ViewModel implements InterfaceC1400760mRj {
    public final C983003m5<Boolean> a;
    public final C983003m5<C979603lX<Boolean>> b;

    @Override // X.InterfaceC1400760mRj
    public final C983003m5 isMute() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    @Override // X.InterfaceC1400760mRj
    public final C983003m5 rO() {
        return this.b;
    }

    public final void Yk1() {
        if (!mo17isMute()) {
            return;
        }
        this.b.setValue(new C979603lX<>(Boolean.FALSE));
    }

    @Override // X.InterfaceC1400760mRj
    /* renamed from: isMute */
    public final boolean mo17isMute() {
        Boolean value = this.a.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return true;
    }

    public MomentFeedVideoStateViewModel() {
        C983003m5<Boolean> c983003m5 = new C983003m5<>();
        this.a = c983003m5;
        this.b = new C983003m5<>();
        c983003m5.setValue(Boolean.TRUE);
        c983003m5.observeForever(new C508060JpR(AFLambdaS354S0000000_2.get$arr$(109)));
    }

    @Override // X.InterfaceC1400760mRj
    public final void If1(boolean z) {
        this.a.LIZ(Boolean.valueOf(z));
    }
}
