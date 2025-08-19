package com.ss.android.ugc.aweme.im.sdk.group.review;

import X.C1435805cv;
import X.C1740710vI2;
import X.C561090Lsm;
import X.C561130Lsq;
import X.C561140Lsr;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.exview.ExTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EnterGroupReviewViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int x = 0;
    public final C561130Lsq a;
    public final ViewGroup b;
    public final ImageView c;
    public final View d;
    public final AvatarImageView e;
    public final ImageView f;
    public final DmtTextView g;
    public final DuxTextView h;
    public final DmtTextView i;
    public final ExTextView j;
    public final ImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f10729m;
    public final DmtTextView n;
    public final RoundedLinearLayout o;
    public final DmtTextView p;
    public final ImageView q;
    public final DuxTextView r;
    public final Context s;

    /* renamed from: t, reason: collision with root package name */
    public C561140Lsr f10730t;
    public int u;
    public final Lazy v;
    public final int w;

    public final C561090Lsm j2() {
        return (C561090Lsm) this.v.getValue();
    }

    public final void h2() {
        ApplyStatusCode applyStatusCode;
        ApplyStatusCode applyStatusCode2;
        ExTextView exTextView = this.j;
        ViewGroup.LayoutParams layoutParams = exTextView.getLayoutParams();
        layoutParams.width = DuxUnitExtensionKt.LJII(64.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(exTextView, layoutParams);
        C561140Lsr c561140Lsr = this.f10730t;
        ApplyStatusCode applyStatusCode3 = null;
        if (c561140Lsr != null) {
            applyStatusCode = c561140Lsr.LJFF;
        } else {
            applyStatusCode = null;
        }
        if (applyStatusCode == ApplyStatusCode.APPLYING) {
            this.j.setEnabled(true);
            this.j.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b00));
            return;
        }
        if (c561140Lsr != null) {
            applyStatusCode2 = c561140Lsr.LJFF;
        } else {
            applyStatusCode2 = null;
        }
        if (applyStatusCode2 == ApplyStatusCode.AGREE) {
            this.j.setEnabled(false);
            this.j.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aff));
            return;
        }
        if (c561140Lsr != null) {
            applyStatusCode3 = c561140Lsr.LJFF;
        }
        if (applyStatusCode3 == ApplyStatusCode.DENY) {
            this.j.setEnabled(false);
            this.j.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b03));
        } else {
            this.j.setEnabled(false);
            this.j.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b01));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            r7 = this;
            X.0Lsm r0 = r7.j2()
            r4 = 0
            if (r0 == 0) goto L85
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            if (r0 == 0) goto L85
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L15:
            r3 = 8
            if (r0 == 0) goto L87
            android.widget.ImageView r0 = r7.c
            r0.setVisibility(r4)
            android.widget.ImageView r6 = r7.c
            X.0Lsm r0 = r7.j2()
            if (r0 == 0) goto L83
            X.0Lsr r1 = r7.f10730t
            r5 = 1
            if (r1 == 0) goto L83
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Long>> r0 = r0.d
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L83
            long r0 = r1.LJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != r5) goto L83
        L41:
            r6.setSelected(r5)
            com.ss.android.ugc.aweme.base.ui.AvatarImageView r1 = r7.e
            r0 = 32
            int r0 = com.common.utils.UExKt.LIZIZ(r0)
            com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.g
            int r0 = com.common.utils.UExKt.LIZIZ(r4)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.bytedance.dux.text.DuxTextView r1 = r7.h
            int r0 = com.common.utils.UExKt.LIZIZ(r4)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.i
            int r0 = com.common.utils.UExKt.LIZIZ(r4)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.n
            int r0 = com.common.utils.UExKt.LIZIZ(r4)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.ss.android.ugc.exview.ExTextView r0 = r7.j
            r0.setVisibility(r3)
            android.widget.ImageView r0 = r7.k
            r0.setVisibility(r3)
            android.view.View r0 = r7.d
            r0.setVisibility(r4)
            return
        L83:
            r5 = 0
            goto L41
        L85:
            r0 = 0
            goto L15
        L87:
            android.widget.ImageView r0 = r7.c
            r0.setVisibility(r3)
            com.ss.android.ugc.aweme.base.ui.AvatarImageView r1 = r7.e
            int r0 = com.common.utils.UExKt.LIZIZ(r4)
            com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.g
            r2 = 12
            int r0 = com.common.utils.UExKt.LIZIZ(r2)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.bytedance.dux.text.DuxTextView r1 = r7.h
            int r0 = com.common.utils.UExKt.LIZIZ(r2)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.i
            int r0 = com.common.utils.UExKt.LIZIZ(r2)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r7.n
            int r0 = com.common.utils.UExKt.LIZIZ(r2)
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r1, r0)
            com.ss.android.ugc.exview.ExTextView r0 = r7.j
            r0.setVisibility(r4)
            android.widget.ImageView r0 = r7.k
            r0.setVisibility(r4)
            android.view.View r0 = r7.d
            r0.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewViewHolder.i2():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterGroupReviewViewHolder(View itemView, C561130Lsq adapter, String enterFrom) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = adapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._93_res_0x7f0a05f6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ExTextView exTextView = (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.j = exTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vuk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.k = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f10729m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ak1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._8l_res_0x7f0a05bc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1mp_res_0x7f0ab3c0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mjn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.q = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a0s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.r = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        Context context = itemView.getContext();
        this.s = context;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 569));
        this.w = ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f0601f2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS50S0100000_13(this, 183));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 184));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView, new ACListenerS50S0100000_13(this, 185));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 186));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS50S0100000_13(this, 187));
        C1435805cv.LIZJ(imageView, "删除");
    }
}
