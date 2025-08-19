package com.ss.android.ugc.aweme.feed.model;

import X.InterfaceC562740LvR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FeedSharePlayerViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public boolean hasBindCover;
    public IPlayerManager player;

    public final void al1() {
        this.hasBindCover = true;
    }

    public final boolean Yk1() {
        return this.hasBindCover;
    }

    public final IPlayerManager Zk1() {
        return this.player;
    }

    public final void bl1(IPlayerManager iPlayerManager) {
        this.player = iPlayerManager;
    }

    public static final class Companion {
        @JvmStatic
        public static IPlayerManager LIZ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return LIZIZ(activity).Zk1();
        }

        @JvmStatic
        public static FeedSharePlayerViewModel LIZIZ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity instanceof InterfaceC562740LvR) {
                return (FeedSharePlayerViewModel) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(activity).get(FeedSharePlayerViewModel.class);
            }
            return (FeedSharePlayerViewModel) ViewModelProviders.of(activity).get(FeedSharePlayerViewModel.class);
        }
    }
}
