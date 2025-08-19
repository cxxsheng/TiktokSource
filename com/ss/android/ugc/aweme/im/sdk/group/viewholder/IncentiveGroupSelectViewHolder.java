package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import X.AbstractC396590Fa2;
import X.C396430FZm;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class IncentiveGroupSelectViewHolder extends AbstractC396590Fa2<IMContact> {
    public final LifecycleOwner r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f10734t;
    public final ActiveStatusViewHolderHolder u;

    /* JADX WARN: Illegal instructions before constructor call */
    public IncentiveGroupSelectViewHolder(LifecycleOwner owner, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1916, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = owner;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupListViewModel.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 14));
        this.f10734t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x1q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.u = C396430FZm.LIZ().LJ(this.l, UserActiveFetchScene.SHARE_PULL, parent.getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x01e3  */
    @Override // X.AbstractC396590Fa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.viewholder.IncentiveGroupSelectViewHolder.h2(int, java.lang.Object, java.lang.Object):void");
    }
}
