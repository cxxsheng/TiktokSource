package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1025020cfh;
import X.C119Z;
import X.C19332510dU;
import X.C820840W1v;
import X.C856503Ge;
import X.InterfaceC1659530tB6;
import Y.AConsumerS125S0100000_38;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class RecFriendBadgeComponent extends FamiliarAbsComp {
    public Disposable o;

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RecFriendBadgeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecFriendBadgeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe
    public final void onDecreaseRecFamiliarChange(C820840W1v event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 0) {
            EventBusWrapper.post(new C19332510dU());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        C1025020cfh c1025020cfhLJL;
        QArchLiveData<Boolean> qArchLiveData;
        super.onCreate(bundle);
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        C119Z c119z = C119Z.LIZ;
        if (C119Z.LJII() <= 0) {
            Observable<NewUserCount> observableObserveOn = ((RecFriendApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(RecFriendApi.class)).getCount(6).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            this.o = observableObserveOn.subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(189), 61), new AConsumerS125S0100000_38((Function1) AFLambdaS387S0000000_29.get$arr$(83), 61));
        }
        Fragment fragment = getFragment();
        if ((fragment instanceof LifecycleOwner) && fragment != null && (c1025020cfhLJL = LJL()) != null && (qArchLiveData = c1025020cfhLJL.d) != null) {
            qArchLiveData.observe(fragment, new C856503Ge(new ALambdaS922S0100000_38(this, 348)));
        }
    }
}
