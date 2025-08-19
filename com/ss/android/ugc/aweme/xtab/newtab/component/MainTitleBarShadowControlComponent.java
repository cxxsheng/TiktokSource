package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C03MH;
import X.C932530aGW;
import X.InterfaceC931920aFX;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MainTitleBarShadowControlComponent extends AbstractC933230aHe {
    public final String c;
    public boolean d;
    public final Lazy e;

    @Override // X.AbstractC933230aHe
    public final void onCreate() {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData.observe(LJ(), new C03MH(new ALambdaS906S0100000_22(this, 718)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTitleBarShadowControlComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "MainTitleBarShadowControlComponent";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 811));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILLIIL(boolean z) {
        this.d = z;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint ");
        sb.append(z);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
    }
}
