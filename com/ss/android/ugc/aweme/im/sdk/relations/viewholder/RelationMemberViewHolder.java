package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.AbstractC396590Fa2;
import X.AbstractC397190Fb0;
import X.C0FEA;
import X.C396410FZk;
import X.C396420FZl;
import X.C396430FZm;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public class RelationMemberViewHolder extends AbstractC396590Fa2<IMContact> {
    public final Lazy A;
    public final Lazy B;
    public final AbstractC397190Fb0<?> C;
    public final ActiveStatusViewHolderHolder D;
    public final LifecycleOwner r;
    public final ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public final Integer f10839t;
    public final boolean u;
    public boolean v;
    public final View w;
    public final DuxTextView x;
    public final ImageView y;
    public final DmtTextView z;

    public String q2() {
        RelationMemberListViewModel relationMemberListViewModel;
        AbstractC397190Fb0<?> abstractC397190Fb0 = this.C;
        if (!(abstractC397190Fb0 instanceof RelationMemberListViewModel) || (relationMemberListViewModel = (RelationMemberListViewModel) abstractC397190Fb0) == null) {
            return null;
        }
        return relationMemberListViewModel.u;
    }

    public final C396420FZl r2() {
        return (C396420FZl) this.B.getValue();
    }

    public final C396410FZk s2() {
        return (C396410FZk) this.A.getValue();
    }

    public List<IMContact> t2() {
        RelationMemberListViewModel relationMemberListViewModel;
        AbstractC397190Fb0<?> abstractC397190Fb0 = this.C;
        if (!(abstractC397190Fb0 instanceof RelationMemberListViewModel) || (relationMemberListViewModel = (RelationMemberListViewModel) abstractC397190Fb0) == null) {
            return null;
        }
        return relationMemberListViewModel.K;
    }

    public AbstractC397190Fb0<?> u2() {
        LifecycleOwner lifecycleOwner = this.r;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        return (AbstractC397190Fb0) LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(lifecycleOwner, orCreateKotlinClass, orCreateKotlinClass, 22)).getValue();
    }

    public void p2(IMUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        AbstractC397190Fb0<?> abstractC397190Fb0 = this.C;
        if ((abstractC397190Fb0 != null && abstractC397190Fb0.f == 12) || this.u || ((user.getType() != 2 && user.getType() != 1) || user.getFollowStatus() != 2)) {
            DmtTextView dmtTextView = this.z;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.z;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f114538));
        }
        DmtTextView dmtTextView3 = this.z;
        if (dmtTextView3 != null) {
            dmtTextView3.setBackgroundResource(R.drawable.im_bg_recent_friend_tag);
        }
        DmtTextView dmtTextView4 = this.z;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setVisibility(0);
    }

    public final void v2(int i, String str) {
        this.x.setText(this.c.getContext().getString(i, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0338  */
    @Override // X.AbstractC396590Fa2
    /* renamed from: o2, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.ss.android.ugc.aweme.im.service.model.IMContact r26, com.ss.android.ugc.aweme.im.service.model.IMContact r27, int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder.h2(com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.im.service.model.IMContact, int):void");
    }

    public /* synthetic */ RelationMemberViewHolder(LifecycleOwner lifecycleOwner, ViewGroup viewGroup, int i, Integer num, int i2) {
        this(lifecycleOwner, viewGroup, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : num, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RelationMemberViewHolder(LifecycleOwner owner, ViewGroup parent, int i, Integer num, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i == 0 ? R.layout.__res_0x7f0d1a12 : i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = owner;
        this.s = parent;
        this.f10839t = num;
        this.u = z;
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        this.x = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vj3);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 301));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 300));
        this.C = u2();
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.D = C396430FZm.LIZ().LJ(this.l, UserActiveFetchScene.SHARE_PULL, parent.getContext());
    }
}
