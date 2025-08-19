package com.ss.android.ugc.aweme.closefriends;

import X.C19383910lm;
import X.InterfaceC19383210lf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class BaseCloseFriendsViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC19383210lf a;
    public final LifecycleOwner b;
    public final ViewGroup c;
    public final Lazy d;

    public void h2(Object data, C19383910lm friendListRange) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(friendListRange, "friendListRange");
    }

    public final Context getAppContext() {
        return (Context) this.d.getValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseCloseFriendsViewHolder(InterfaceC19383210lf interfaceC19383210lf, LifecycleOwner lifecycleOwner, ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.a = interfaceC19383210lf;
        this.b = lifecycleOwner;
        this.c = parent;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(82));
    }
}
