package com.ss.android.ugc.aweme.profile.presenter;

import X.C818910Vxe;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.api.ProfileFavoriteSwitchApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;

/* loaded from: classes13.dex */
public final class ProfileFavoriteSwitchViewModel extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final CompositeDisposable a;
    public boolean b;

    public ProfileFavoriteSwitchViewModel() {
        new MutableLiveData();
        this.a = new CompositeDisposable();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.dispose();
    }

    public final void Yk1(boolean z) {
        boolean z2;
        Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
        if (cache != null && cache.intValue() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("profile open again: ");
            sb.append(z);
            CrashlyticsWrapper.log("who_can_see_my_like_list_value", StringBuilderCache.release(sb));
            return;
        }
        if (this.b) {
            return;
        }
        this.b = true;
        CompositeDisposable compositeDisposable = this.a;
        ProfileFavoriteSwitchApi.LIZ.getClass();
        compositeDisposable.add(((ProfileFavoriteSwitchApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ProfileFavoriteSwitchApi.class)).switchFavoriteListOpen("favorite_permission", !z ? 1 : 0).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(z, this, 3), 198), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 565), 198)));
    }
}
