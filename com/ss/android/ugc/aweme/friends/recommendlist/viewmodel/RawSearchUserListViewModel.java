package com.ss.android.ugc.aweme.friends.recommendlist.viewmodel;

import X.AnonymousClass1164;
import X.C19332810dX;
import X.C194764111r;
import X.C194773112a;
import X.C194778112f;
import X.C453480Hjb;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RawSearchUserListViewModel extends ViewModel {
    public String f;
    public Disposable g;
    public final C194778112f a = new C194778112f();
    public final NextLiveData<C19332810dX> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<C194764111r<SearchUser>> d = new NextLiveData<>();
    public final NextLiveData<C194773112a> e = new NextLiveData<>();
    public Payload h = new Payload(true, 0);

    public final C19332810dX Zk1() {
        C19332810dX value = this.b.getValue();
        if (value == null) {
            return new C19332810dX(0);
        }
        return value;
    }

    public final void loadMore() {
        cl1(this.e, new C194773112a(3, null));
        this.g = this.a.LJJ(Zk1().LIZ, this.h.getCursor()).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 487), 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 490), 92), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 491), 92));
    }

    public final void refresh() {
        this.f = null;
        if (TextUtils.isEmpty(Zk1().LIZ)) {
            return;
        }
        cl1(this.e, new C194773112a(1, null));
        this.g = this.a.LJJ(Zk1().LIZ, 0L).doAfterSuccess(new AConsumerS125S0100000_38((Function1) new ALambdaS910S0100000_26(this, 204), 92)).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 482), 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 485), 92), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 486), 92));
    }

    public final void al1(Function1<? super Boolean, Boolean> function1) {
        boolean zBooleanValue;
        Boolean value = this.c.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        cl1(this.c, function1.invoke(Boolean.valueOf(zBooleanValue)));
    }

    public final void bl1(Function1<? super C194764111r<SearchUser>, C194764111r<SearchUser>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C194764111r<SearchUser> value = this.d.getValue();
        if (value == null) {
            value = new C194764111r<>((List) null, false, 7);
        }
        cl1(this.d, block.invoke(value));
    }

    public final void dl1(boolean z) {
        if (!z) {
            bl1(AFLambdaS396S0000000_38.get$arr$(225));
        }
        setState(new ALambdaS45S0010000_38(z, 2));
    }

    public final void el1(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        setState(new ALambdaS89S1000000_38(keyword, 3));
        if (TextUtils.isEmpty(keyword)) {
            bl1(AFLambdaS396S0000000_38.get$arr$(225));
        }
    }

    public final void setState(Function1<? super C19332810dX, C19332810dX> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C19332810dX value = this.b.getValue();
        if (value == null) {
            value = new C19332810dX(0);
        }
        cl1(this.b, block.invoke(value));
    }

    public final void Yk1(List<? extends SearchUser> list) {
        User user;
        if (list == null) {
            return;
        }
        PrivacySettingManager privacySettingManagerLJIIIIZZ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ();
        String str = Zk1().LIZ;
        if (privacySettingManagerLJIIIIZZ.canBeSearchedByPhoneNumberEnable() && privacySettingManagerLJIIIIZZ.checkPhoneNumber(str)) {
            for (SearchUser searchUser : list) {
                if (searchUser != null && searchUser.isRedPhoneNumber() && (user = searchUser.getUser()) != null) {
                    user.setBindPhone(C453480Hjb.LIZ(searchUser.getEncryptedPhoneNumber()));
                }
            }
        }
    }

    public static void cl1(NextLiveData nextLiveData, Object obj) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            nextLiveData.setValue(obj);
        } else {
            nextLiveData.postValue(obj);
        }
    }
}
