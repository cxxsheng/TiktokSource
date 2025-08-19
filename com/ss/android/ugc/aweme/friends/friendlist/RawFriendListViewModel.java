package com.ss.android.ugc.aweme.friends.friendlist;

import X.C194774112b;
import X.C781120Udn;
import android.os.Looper;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RawFriendListViewModel extends ViewModel {
    public final NextLiveData<RawFriendListPayload> a;
    public final NextLiveData<C781120Udn> b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawFriendListViewModel() {
        new C194774112b(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1023);
        this.a = new NextLiveData<>();
        new NextLiveData();
        new NextLiveData();
        new NextLiveData();
        this.b = new NextLiveData<>();
    }

    public final void Yk1(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        al1(new ALambdaS922S0100000_38(user, 471));
    }

    public final void Zk1(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        al1(new ALambdaS922S0100000_38(user, 472));
    }

    public final void cl1(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        al1(new ALambdaS922S0100000_38(user, 473));
    }

    public final void dl1(String removeFriendUid) {
        Intrinsics.checkNotNullParameter(removeFriendUid, "removeFriendUid");
        al1(new ALambdaS89S1000000_38(removeFriendUid, 2));
    }

    public final void bl1(Function1<? super C781120Udn, C781120Udn> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C781120Udn value = this.b.getValue();
        if (value == null) {
            value = new C781120Udn(0);
        }
        this.b.postValue(block.invoke(value));
    }

    public final void al1(Function1<? super RawFriendListPayload, RawFriendListPayload> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        RawFriendListPayload value = this.a.getValue();
        if (value == null) {
            value = new RawFriendListPayload(0, null, null, null, null, null);
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.a.setValue(block.invoke(value));
        } else {
            this.a.postValue(block.invoke(value));
        }
    }
}
