package com.ss.android.ugc.aweme.im.creama;

import X.AbstractC396590Fa2;
import X.C396430FZm;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class FriendRadioSelectViewHolder extends AbstractC396590Fa2<IMContact> {
    public final ViewGroup r;
    public final EnterRelationParams s;

    /* renamed from: t, reason: collision with root package name */
    public final View f10575t;
    public final ImageView u;
    public final TextView v;
    public final Lazy w;
    public boolean x;
    public final ActiveStatusViewHolderHolder y;

    public final String o2(IMContact iMContact) {
        IMUser iMUser;
        if (iMContact instanceof IMMember) {
            return ((IMMember) iMContact).getInitialLetter();
        }
        if (!(iMContact instanceof IMUser) || (iMUser = (IMUser) iMContact) == null) {
            return null;
        }
        return iMUser.getInitialLetter();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FriendRadioSelectViewHolder(ViewGroup parent, EnterRelationParams enterRelationParams) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a15, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = parent;
        this.s = enterRelationParams;
        this.f10575t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        this.u = imageView;
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dvm);
        Object context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FriendRadioSelectViewModel.class);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8((LifecycleOwner) context, orCreateKotlinClass, orCreateKotlinClass, 4));
        this.x = true;
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.y = C396430FZm.LIZ().LJ(imageView, UserActiveFetchScene.SHARE_PULL, parent.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    @Override // X.AbstractC396590Fa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.creama.FriendRadioSelectViewHolder.h2(int, java.lang.Object, java.lang.Object):void");
    }
}
