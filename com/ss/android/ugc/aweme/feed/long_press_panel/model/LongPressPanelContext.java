package com.ss.android.ugc.aweme.feed.long_press_panel.model;

import X.C1090680eNb;
import X.InterfaceC1091250eOW;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes18.dex */
public final class LongPressPanelContext {
    public final View LIZ;
    public final List<InterfaceC1091250eOW> LIZIZ;
    public Fragment LIZJ;
    public FragmentActivity LIZLLL;
    public C1090680eNb LJ;
    public Dialog LJFF;
    public Window LJI;
    public CoroutineScope LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public LongPressPanelViewModel LJIIJ;
    public SocialIMViewModel LJIIJJI;

    public final FragmentActivity LIZIZ() {
        FragmentActivity fragmentActivity = this.LIZLLL;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    public final Fragment LIZJ() {
        Fragment fragment = this.LIZJ;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final LongPressPanelViewModel LIZLLL() {
        QViewModel qViewModel;
        if (this.LJIIJ == null) {
            if (LIZJ().getActivity() == null) {
                qViewModel = null;
            } else {
                qViewModel = (QViewModel) ViewModelProviders.of(LIZJ()).get(LongPressPanelViewModel.class);
            }
            this.LJIIJ = (LongPressPanelViewModel) qViewModel;
        }
        return this.LJIIJ;
    }

    public final SocialIMViewModel LJ() {
        if (this.LJIIJJI == null) {
            if (LIZJ().getActivity() == null) {
                return null;
            }
            this.LJIIJJI = (SocialIMViewModel) ViewModelProviders.of(LIZJ()).get(SocialIMViewModel.class);
        }
        return this.LJIIJJI;
    }

    public final void LIZ(InterfaceC1091250eOW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZIZ.contains(listener)) {
            this.LIZIZ.add(0, listener);
        }
    }

    public LongPressPanelContext(View rootView, List<InterfaceC1091250eOW> backPressListeners) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(backPressListeners, "backPressListeners");
        this.LIZ = rootView;
        this.LIZIZ = backPressListeners;
        this.LJIIIIZZ = FeedDescExternalKt.LIZLLL(AFLambdaS300S0000000_4.get$arr$(384));
        this.LJIIIZ = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 468));
    }
}
