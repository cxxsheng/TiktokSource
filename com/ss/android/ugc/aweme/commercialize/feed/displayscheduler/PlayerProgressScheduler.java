package com.ss.android.ugc.aweme.commercialize.feed.displayscheduler;

import X.C08OV;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C18RX;
import X.C18RY;
import X.C501040Je7;
import X.C951690alQ;
import X.InterfaceC21326018Rb;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PlayerProgressScheduler implements InterfaceC21326018Rb {
    public final C146D LIZ;
    public AdFeedPlayerVM LIZIZ;
    public C1673740tY1 LIZJ;
    public final ArrayList<C18RY> LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC21326018Rb
    public final long getProgress() {
        AdFeedPlayerVM adFeedPlayerVM;
        C1674810tZk c1674810tZkZk1;
        Aweme aweme = this.LIZ.getAweme();
        if (aweme == null || (adFeedPlayerVM = this.LIZIZ) == null || (c1674810tZkZk1 = adFeedPlayerVM.Zk1(aweme.getAid())) == null) {
            return -1L;
        }
        return c1674810tZkZk1.LIZJ;
    }

    @Override // X.InterfaceC21326018Rb
    public final void release() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1 = this.LIZJ;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
            c1673830tYA.removeObserver((Observer) this.LJ.getValue());
        }
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC21326018Rb
    public final void init() {
        C1673830tYA<Boolean> c1673830tYA;
        Fragment fragment = this.LIZ.getFragment();
        if (fragment != null) {
            AdFeedPlayerVM adFeedPlayerVM = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class);
            }
            this.LIZIZ = adFeedPlayerVM;
            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
            this.LIZJ = c1673740tY1LIZ;
            if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.d) != null) {
                c1673830tYA.observe(fragment, (Observer) this.LJ.getValue(), false);
            }
        }
    }

    public PlayerProgressScheduler(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZLLL = new ArrayList<>();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 223));
    }

    @Override // X.InterfaceC21326018Rb
    public final void LIZ(C18RY taskInfo) {
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        C1673740tY1 c1673740tY1 = this.LIZJ;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
            LIZIZ(taskInfo);
        } else {
            this.LIZLLL.add(taskInfo);
        }
    }

    public final void LIZIZ(C18RY c18ry) {
        C18RX c18rx;
        String aid = null;
        if ((c18ry instanceof C18RX) && (c18rx = (C18RX) c18ry) != null) {
            long jLongValue = c18rx.LIZ.invoke().longValue();
            final Function1<? super Long, Unit> function1 = c18rx.LIZIZ;
            AdFeedPlayerVM adFeedPlayerVM = this.LIZIZ;
            if (adFeedPlayerVM != null) {
                Aweme aweme = this.LIZ.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                adFeedPlayerVM.Yk1(new C501040Je7(aid, jLongValue, 0, new Function2<String, Long, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.displayscheduler.PlayerProgressScheduler$addPlayerTimerTask$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Long l) {
                        function1.invoke(Long.valueOf(l.longValue()));
                        return Unit.INSTANCE;
                    }
                }, null, 20), false);
            }
        }
    }
}
