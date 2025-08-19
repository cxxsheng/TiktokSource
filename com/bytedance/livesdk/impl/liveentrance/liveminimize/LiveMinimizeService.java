package com.bytedance.livesdk.impl.liveentrance.liveminimize;

import X.AbstractC21647719h2;
import X.C565630M0g;
import X.InterfaceC278830Apa;
import X.InterfaceC927810a8u;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveMinimizeService implements InterfaceC927810a8u, InterfaceC278830Apa {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final List<Long> LIZIZ = new ArrayList();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(615));

    @Override // X.InterfaceC278830Apa
    public final Room LIZJ() {
        return null;
    }

    @Override // X.InterfaceC278830Apa
    public final void LJ() {
    }

    @Override // X.InterfaceC927810a8u
    public final void onDetach() {
        this.LIZ.clear();
        ((ArrayList) this.LIZIZ).clear();
    }

    @Override // X.InterfaceC278830Apa
    public final void LIZIZ(long j) {
        ((ArrayList) this.LIZIZ).add(Long.valueOf(j));
    }

    @Override // X.InterfaceC927810a8u
    public final void LIZLLL(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.clear();
        params.putInt("is_cache_minimize", 1);
    }

    @Override // X.InterfaceC278830Apa
    public final void LIZ(long j) {
        FragmentActivity fragmentActivity;
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if ((previousActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) previousActivity) != null && MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass().isAssignableFrom(fragmentActivity.getClass())) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed")) {
                Intrinsics.areEqual("HOME", C565630M0g.LIZ(fragmentActivity).j);
            }
        }
        ((ArrayList) this.LIZIZ).contains(Long.valueOf(j));
        ((ArrayList) this.LIZIZ).remove(Long.valueOf(j));
    }
}
