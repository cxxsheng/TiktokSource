package com.ss.android.ugc.aweme.sidebar.viewmodel;

import X.C0XP0;
import X.C0XP2;
import X.C0XP7;
import X.C778210UXw;
import X.C852340XOz;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.service.IProfileSideBarDefaultData;
import com.ss.android.ugc.aweme.sidebar.service.ProfileSideBarDefaultDataImpl;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class ProfileSideBarViewModel extends ViewModel {
    public Pair<C0XP2, C0XP2> a;
    public List<String> b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(661));
    public final C0XP0 d;
    public final MutableLiveData<Pair<C0XP2, C0XP2>> e;
    public final MutableLiveData<Integer> f;

    public final Pair<C0XP2, C0XP2> Yk1() {
        if (this.a == null) {
            this.a = Zk1();
        }
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AccountProxyService.get().removeLoginOrLogoutListener(this.d);
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0XP0, com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener] */
    public ProfileSideBarViewModel() {
        ?? r1 = new IAccountService.ILoginOrLogoutListener() { // from class: X.0XP0
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "ProfileSideBarViewModel";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if ((i == 1 || i == 3 || i == 2) && z) {
                    C0XP6 c0xp6 = C0XP6.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loginOrLogoutListener, type: ");
                    sb.append(i);
                    c0xp6.LIZJ("ProfileSideBarViewModel", StringBuilderCache.release(sb));
                    C0XP7.LIZIZ.LIZJ("ProfileSideBarLocalDataManager", "sideBarDataHotSwitch");
                    C852340XOz.LJ = false;
                    C852340XOz.LIZLLL = null;
                    C852340XOz.LIZJ = null;
                    this.a.getClass();
                    Pair<C0XP2, C0XP2> pairZk1 = ProfileSideBarViewModel.Zk1();
                    ProfileSideBarViewModel profileSideBarViewModel = this.a;
                    profileSideBarViewModel.a = pairZk1;
                    profileSideBarViewModel.b = null;
                    profileSideBarViewModel.e.postValue(pairZk1);
                }
            }
        };
        this.d = r1;
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        EventBusWrapper.register(this);
        AccountProxyService.get().addLoginOrLogoutListener(r1);
    }

    public static Pair Zk1() {
        IProfileSideBarDefaultData iProfileSideBarDefaultDataLIZIZ;
        Pair<C0XP2, C0XP2> pairLIZIZ = C852340XOz.LIZ.LIZIZ();
        if (pairLIZIZ == null) {
            C0XP7.LIZIZ.LIZJ("ProfileSideBarViewModel", "getCacheSideBarData == null, use default data");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileSideBarDefaultData.class, false);
            if (serviceFromMap != null) {
                iProfileSideBarDefaultDataLIZIZ = (IProfileSideBarDefaultData) serviceFromMap;
            } else {
                iProfileSideBarDefaultDataLIZIZ = ProfileSideBarDefaultDataImpl.LIZIZ();
            }
            return iProfileSideBarDefaultDataLIZIZ.LIZ();
        }
        return pairLIZIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProfileSideBarHotSwitchEvent(C778210UXw event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Pair<C0XP2, C0XP2> pair = event.LIZ;
        this.a = pair;
        this.b = null;
        this.e.setValue(pair);
    }
}
