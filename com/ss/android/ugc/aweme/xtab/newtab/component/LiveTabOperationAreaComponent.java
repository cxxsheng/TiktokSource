package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C0FCS;
import X.C0FYT;
import X.C1690660tzJ;
import X.C374220Ef3;
import X.C384550Evi;
import X.C389810FAa;
import X.C389830FAc;
import X.C933160aHX;
import X.C933440aHz;
import X.InterfaceC931920aFX;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes54.dex */
public final class LiveTabOperationAreaComponent extends AbstractC933230aHe {
    public final InterfaceC931920aFX c;
    public final String d;
    public FrameLayout e;
    public final Lazy f;
    public final List<C0FYT> g;
    public final CompositeDisposable h;

    @Override // X.AbstractC933230aHe
    public final void LJIIL() {
        this.h.clear();
    }

    public final C389810FAa LJIJ() {
        return (C389810FAa) this.f.getValue();
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        LJIJ().LIZ.getClass();
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) {
                C384550Evi c384550Evi = LJIJ().LIZ;
                if (c384550Evi.LIZLLL) {
                    c384550Evi.LIZLLL = false;
                } else {
                    ICommonOperationViewModel.DefaultImpls.LIZIZ(c384550Evi);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabOperationAreaComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "LiveTabOperationAreaComponent";
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 431));
        this.g = new ArrayList();
        this.h = new CompositeDisposable();
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9l);
        Context context = this.c.getContext();
        if (context != null) {
            new C389830FAc();
            ComposeView composeViewLIZIZ = C389830FAc.LIZIZ(context, LJIJ());
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                frameLayout.addView(composeViewLIZIZ);
            }
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveTabOperationAreaComponent$observerData$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIILL;
                }
            }, new LiveTabOperationAreaComponent$observerData$2(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData.observe(LJ(), new C0FCS(new ALambdaS892S0100000_8(this, 414)));
        }
        LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
        Disposable disposableSubscribe = LiveChannelLogger.LIZJ().subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 415), 44));
        if (disposableSubscribe != null) {
            this.h.add(disposableSubscribe);
        }
    }
}
