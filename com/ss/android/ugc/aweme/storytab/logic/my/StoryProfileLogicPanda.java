package com.ss.android.ugc.aweme.storytab.logic.my;

import X.C03WC;
import X.C1672530tW4;
import X.C19512111Fk;
import X.C1D01;
import X.C2209211BRs;
import X.C2253271D1e;
import Y.AConsumerS135S0100000_48;
import Y.AObserverS274S0100000_48;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.tab.framework.compat.ISocialTabProfileLogicPanda;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class StoryProfileLogicPanda implements ISocialTabProfileLogicPanda {
    public User LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(557));
    public int LIZJ;

    public static StoryProfileLogicPanda LIZ() {
        return new StoryProfileLogicPanda();
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.compat.ISocialTabProfileLogicPanda
    public final void clearData() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.compat.ISocialTabProfileLogicPanda
    public final void W(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        C1D01.LIZIZ(user, "user_load_and_has_publish");
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.compat.ISocialTabProfileLogicPanda
    public final void X(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        C1D01.LIZIZ(user, "loadSimpleUser");
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        User user;
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        if (C1D01.LJ(privateModelEvent.LIZIZ) && (user = this.LIZ) != null && C1D01.LIZ(user, "private_permission")) {
            C2253271D1e.LJ("tab_landing", "refresh show tab by user");
            User user2 = this.LIZ;
            if (user2 != null) {
                C19512111Fk.LIZIZ.notifyUserTabChange(user2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.compat.ISocialTabProfileLogicPanda
    public final void LLFFF(FragmentActivity activity) {
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(activity, "activity");
        EventBusWrapper.safeRegisterOnCreate(this, activity);
        C2253271D1e.LJ("tab_landing", "StoryTabVisibleManager init");
        C2209211BRs.LIZ(activity).c.LIZIZ(activity, new AObserverS274S0100000_48(this, 32));
        IMomentPublishManager iMomentPublishManager = (IMomentPublishManager) this.LIZIZ.getValue();
        if (iMomentPublishManager != null && (observableObservePublishSuccess = iMomentPublishManager.observePublishSuccess()) != null && (disposableSubscribe = observableObservePublishSuccess.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 463), 101), new AConsumerS135S0100000_48((Function1) AFLambdaS360S0000000_8.get$arr$(312), 101))) != null) {
            C03WC.LIZIZ(disposableSubscribe, activity);
        }
    }
}
