package com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel;

import X.AbstractC1848280y5X;
import X.C1848230y5S;
import X.C1848240y5T;
import X.C1848260y5V;
import X.C1848270y5W;
import X.C1848330y5c;
import X.C1848350y5e;
import X.C1848360y5f;
import X.C397630Fbi;
import X.C504990JkU;
import X.InterfaceC1754380ve5;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMActiveStatusLocalStoreOpt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS70S0301000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class UserActivePrivacyViewModel extends ViewModel {
    public final MutableLiveData<C1848230y5S> a;
    public final MutableLiveData b;
    public final MutableLiveData<AbstractC1848280y5X> c;
    public final MutableLiveData d;
    public Function1<? super Boolean, Unit> e;
    public Function2<? super Integer, ? super Boolean, Unit> f;
    public final C1848240y5T g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public final void cl1() {
        C1848230y5S c1848230y5SLIZ;
        int iLIZIZ = PlatformAbility.LIZIZ.getFriends().LIZIZ();
        MutableLiveData<C1848230y5S> mutableLiveData = this.a;
        C1848230y5S value = mutableLiveData.getValue();
        if (value != null) {
            c1848230y5SLIZ = C1848230y5S.LIZ(value, 0, null, null, false, false, 0, iLIZIZ, null, 191);
        } else {
            c1848230y5SLIZ = null;
        }
        mutableLiveData.setValue(c1848230y5SLIZ);
    }

    public UserActivePrivacyViewModel() {
        MutableLiveData<C1848230y5S> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData<AbstractC1848280y5X> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        this.d = mutableLiveData2;
        C1848360y5f c1848360y5f = C1848240y5T.LIZ;
        C1848240y5T c1848240y5T = C1848240y5T.LIZIZ;
        if (c1848240y5T == null) {
            synchronized (c1848360y5f) {
                c1848240y5T = C1848240y5T.LIZIZ;
                if (c1848240y5T == null) {
                    c1848240y5T = new C1848240y5T();
                    C1848240y5T.LIZIZ = c1848240y5T;
                }
            }
        }
        this.g = c1848240y5T;
        EventBusWrapper.register(this);
        mutableLiveData.setValue(new C1848230y5S(0, null, null, UserActiveStatusManager.LJIJJ(), 238));
    }

    public final void bl1(boolean z) {
        this.c.postValue(new C1848270y5W(z));
        this.g.getClass();
        UserActiveStatusManager.LJJIJIIJIL(z, true);
        Function1<? super Boolean, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public final void Yk1(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        C1848230y5S value = this.a.getValue();
        if (value == null) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        int iLIZIZ = platformAbility.getFriends().LIZIZ();
        if (!platformAbility.getFriends().LJIIIIZZ() && platformAbility.getFriends().LIZLLL()) {
            cl1();
            Zk1(5);
        } else if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            platformAbility.getFriends().LJJJJIZL(supportFragmentManager, new ALambdaS70S0301000_36(this, value, fragmentActivity, iLIZIZ, 3));
        }
    }

    public final void al1(int i) {
        C1848230y5S value = this.a.getValue();
        if (value == null) {
            return;
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(32, null);
        builderLIZ.LIZ.f10894Y = 0;
        builderLIZ.setEnterMethod(value.LJII);
        builderLIZ.LIZ.F = value.LJII;
        builderLIZ.LIZIZ(Integer.valueOf(i), "key_private_active_setting_option");
        builderLIZ.LIZIZ(GsonUtil.LJIIJJI(value.LIZIZ), "key_private_active_invisiable_uid_list");
        builderLIZ.LIZIZ(GsonUtil.LJIIJJI(value.LIZJ), "key_private_active_visiable_uid_list");
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        if (i != 2) {
            if (i != 3) {
                if (i == 5) {
                    this.c.postValue(C1848330y5c.LIZ);
                    return;
                }
                return;
            }
            this.c.postValue(new C1848260y5V(enterRelationParams));
            return;
        }
        this.c.postValue(new C1848260y5V(enterRelationParams));
    }

    @Subscribe
    public final void onEvent(C397630Fbi event) {
        boolean z;
        List<String> list;
        List<String> list2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1848230y5S value = this.a.getValue();
        if (value == null) {
            return;
        }
        this.a.postValue(C1848230y5S.LIZ(value, 0, null, null, false, false, 0, 0, null, 247));
        if (!event.LIZLLL) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        int i = 1;
        if (topActivity != null && (topActivity instanceof FragmentActivity)) {
            C504990JkU.LIZ((FragmentActivity) topActivity).fl1(true, UserActiveFetchScene.SESSION_GUIDE_ONLINE);
        }
        if (!event.LIZJ) {
            return;
        }
        List<String> list3 = event.LIZIZ;
        if (list3 != null && !list3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (event.LIZ == 2) {
                bl1(true);
            } else {
                bl1(false);
                i = 4;
            }
        } else {
            bl1(true);
            i = event.LIZ;
        }
        int i2 = event.LIZ;
        if (i2 == 2) {
            list = event.LIZIZ;
        } else {
            list = value.LIZIZ;
        }
        if (i2 == 3) {
            list2 = event.LIZIZ;
        } else {
            list2 = value.LIZJ;
        }
        this.a.postValue(C1848230y5S.LIZ(value, i, list, list2, false, false, 0, 0, null, 248));
        Function2<? super Integer, ? super Boolean, Unit> function2 = this.f;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), Boolean.FALSE);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0y5Q] */
    public final void Zk1(final int i) {
        final C1848230y5S value = this.a.getValue();
        if (value == null || value.LIZLLL) {
            return;
        }
        this.a.setValue(C1848230y5S.LIZ(value, 0, null, null, true, false, 0, 0, null, 247));
        this.c.setValue(C1848350y5e.LIZ);
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(32, null);
        builderLIZ.LIZ.f10894Y = 0;
        builderLIZ.setEnterMethod(value.LJII);
        builderLIZ.LIZIZ(Integer.valueOf(i), "key_private_active_setting_option");
        builderLIZ.LIZIZ(GsonUtil.LJIIJJI(value.LIZIZ), "key_private_active_invisiable_uid_list");
        builderLIZ.LIZIZ(GsonUtil.LJIIJJI(value.LIZJ), "key_private_active_visiable_uid_list");
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        final int i2 = value.LIZ;
        ?? r2 = new InterfaceC1754380ve5() { // from class: X.0y5Q
            @Override // X.InterfaceC1754380ve5
            public final void LIZ() {
                this.LIZ.a.postValue(C1848230y5S.LIZ(value, 0, null, null, false, false, 0, 0, null, 247));
                this.LIZ.c.postValue(C1848340y5d.LIZ);
            }

            @Override // X.InterfaceC1754380ve5
            public final void postSuccess() {
                boolean z;
                int i3;
                Activity topActivity;
                boolean z2;
                MutableLiveData<C1848230y5S> mutableLiveData = this.LIZ.a;
                int i4 = i;
                if (i4 != 4) {
                    z = true;
                } else {
                    z = false;
                }
                mutableLiveData.postValue(C1848230y5S.LIZ(value, i4, null, null, false, z, 0, 0, null, 230));
                this.LIZ.c.postValue(C1848320y5b.LIZ);
                UserActivePrivacyViewModel userActivePrivacyViewModel = this.LIZ;
                int i5 = i;
                userActivePrivacyViewModel.getClass();
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 5) {
                                userActivePrivacyViewModel.g.getClass();
                                if (C1754050vdY.LJ().LIZ.getInt("enable_enterprise_active_by_privacy", 0) == 1) {
                                    i3 = R.string.__res_0x7f113ad9;
                                } else {
                                    i3 = R.string.__res_0x7f113ad8;
                                }
                            } else {
                                i3 = R.string.__res_0x7f113ad7;
                            }
                        } else {
                            i3 = R.string.__res_0x7f113ae0;
                        }
                    } else {
                        i3 = R.string.__res_0x7f113adf;
                    }
                } else {
                    i3 = R.string.__res_0x7f113add;
                }
                C1848240y5T c1848240y5T = this.LIZ.g;
                int i6 = i;
                C1848230y5S c1848230y5S = value;
                List<String> list = c1848230y5S.LIZIZ;
                List<String> list2 = c1848230y5S.LIZJ;
                c1848240y5T.getClass();
                C1754270vdu.LIZIZ().LJJJJL(i6, list, list2);
                int i7 = i2;
                int i8 = i;
                if (i7 != i8) {
                    if (i8 != 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.LIZ.bl1(z2);
                    UserActivePrivacyViewModel userActivePrivacyViewModel2 = this.LIZ;
                    int i9 = i;
                    String str = value.LJII;
                    userActivePrivacyViewModel2.getClass();
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 4) {
                                    C1854550yFe.LLIIIJ("online_status_show_button_new", str, false);
                                }
                            } else {
                                C1854550yFe.LLIIIJ("online_status_part_show", str, true);
                            }
                        } else {
                            C1854550yFe.LLIIIJ("online_status_not_show", str, true);
                        }
                    } else {
                        C1854550yFe.LLIIIJ("online_status_show_button_new", str, true);
                    }
                    Function2<? super Integer, ? super Boolean, Unit> function2 = this.LIZ.f;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i), Boolean.FALSE);
                    }
                }
                C1848240y5T c1848240y5T2 = this.LIZ.g;
                int i10 = i;
                c1848240y5T2.getClass();
                if (!IMActiveStatusLocalStoreOpt.LIZ()) {
                    C1754050vdY.LJ().LIZ.storeInt("key_active_setting_option", i10);
                }
                this.LIZ.c.postValue(new C1848250y5U(i, i3));
                UserActivePrivacyViewModel userActivePrivacyViewModel3 = this.LIZ;
                int i11 = i2;
                int i12 = i;
                userActivePrivacyViewModel3.getClass();
                if (i11 != i12 && (topActivity = ActivityStack.getTopActivity()) != null && (topActivity instanceof FragmentActivity)) {
                    C504990JkU.LIZ((FragmentActivity) topActivity).fl1(true, UserActiveFetchScene.SESSION_GUIDE_ONLINE);
                }
            }
        };
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.g.getClass();
                            C1848240y5T.LIZIZ(i, null, r2);
                            return;
                        }
                        return;
                    }
                    this.g.getClass();
                    C1848240y5T.LIZIZ(i, null, r2);
                    return;
                }
                List<String> list = value.LIZJ;
                if (list != null && !list.isEmpty()) {
                    C1848240y5T c1848240y5T = this.g;
                    List<String> list2 = value.LIZJ;
                    c1848240y5T.getClass();
                    C1848240y5T.LIZIZ(i, list2, r2);
                    return;
                }
                this.a.postValue(C1848230y5S.LIZ(value, 0, null, null, false, false, 0, 0, null, 247));
                this.c.postValue(new C1848260y5V(enterRelationParams));
                return;
            }
            List<String> list3 = value.LIZIZ;
            if (list3 != null && !list3.isEmpty()) {
                C1848240y5T c1848240y5T2 = this.g;
                List<String> list4 = value.LIZIZ;
                c1848240y5T2.getClass();
                C1848240y5T.LIZIZ(i, list4, r2);
                return;
            }
            this.a.postValue(C1848230y5S.LIZ(value, 0, null, null, false, false, 0, 0, null, 247));
            this.c.postValue(new C1848260y5V(enterRelationParams));
            return;
        }
        this.g.getClass();
        C1848240y5T.LIZIZ(i, null, r2);
    }
}
