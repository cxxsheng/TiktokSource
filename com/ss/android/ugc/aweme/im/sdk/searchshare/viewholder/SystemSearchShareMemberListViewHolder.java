package com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder;

import X.AbstractC1843000xx1;
import X.C1353460lDR;
import X.C396430FZm;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS7S0211000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public final class SystemSearchShareMemberListViewHolder extends AbstractC1843000xx1<IMContact> {
    public final Lazy n;
    public final ActiveStatusViewHolderHolder o;

    public final SearchShareListViewModel i2() {
        return (SearchShareListViewModel) this.n.getValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SystemSearchShareMemberListViewHolder(LifecycleOwner owner, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (context instanceof Activity) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1353460lDR.LIZ((Activity) context, R.layout.__res_0x7f0d1a58, new ALambdaS7S0211000_1(context, R.layout.__res_0x7f0d1a58, parent, false, 1));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a58, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SearchShareListViewModel.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 30));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.o = C396430FZm.LIZ().LJ(imageView, UserActiveFetchScene.SHARE_PULL, parent.getContext());
        View view = this.b;
        if (view != null) {
            view.setBackground(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0267  */
    @Override // X.AbstractC1843000xx1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r19, java.lang.Object r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SystemSearchShareMemberListViewHolder.h2(int, java.lang.Object, java.lang.Object):void");
    }
}
