package com.ss.android.ugc.aweme.listen.v2.presenter.musiccard;

import X.C0G63;
import X.C1348610l5c;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LAMusicCardFavouritePresenter extends ListenAwemeFavouritePresenter {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10989m;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((CollectClient) this.f10989m.getValue()).LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LAMusicCardFavouritePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10989m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 365));
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter
    public final void d0(Aweme aweme) {
        LottieAnimationView lottieAnimationView;
        DuxTextView duxTextView;
        Fragment fragment;
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        if (aweme == null || (lottieAnimationView = this.i) == null || (duxTextView = this.j) == null || (fragment = getFragment()) == null || (listenAwemeFragmentVMU = U()) == null) {
            return;
        }
        ((CollectClient) this.f10989m.getValue()).LJIIIZ();
        CollectClient collectClient = (CollectClient) this.f10989m.getValue();
        C1348610l5c c1348610l5c = new C1348610l5c(lottieAnimationView, duxTextView, lottieAnimationView);
        C0G63 c0g63 = new C0G63(aweme);
        String str = listenAwemeFragmentVMU.e;
        String str2 = listenAwemeFragmentVMU.a.b;
        if (str2 == null) {
            str2 = "";
        }
        collectClient.LIZ(c1348610l5c, c0g63, str, str2, fragment);
    }
}
