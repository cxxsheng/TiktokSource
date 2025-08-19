package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base;

import X.C1006900cCT;
import X.C1031900cqn;
import X.C1317804yz;
import X.C1317904z0;
import X.C14MQ;
import X.C14N2;
import X.C14N3;
import X.C1501905na;
import X.C1AIX;
import X.C21580819Rb;
import X.C2227308hI;
import X.C996940bwP;
import X.InterfaceC20295814Mv;
import X.InterfaceC2180701AGb;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS75S0100000_38;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoCardExperiment;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.vp.ActionVHPresenter;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public abstract class LearningBaseNormalCardHolder extends LearningBaseCardHolder {
    public final SmartImageView n;
    public final ImageView o;
    public final DuxTextView p;
    public final RemoteImageView q;
    public final DuxTextView r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7730t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean l2() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean m2() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean o2() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final void onCellShow() {
    }

    public abstract void p2(C14MQ c14mq);

    public abstract List<C14N3> q2();

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void h2() {
        float f;
        int iI2;
        String nickname;
        super.h2();
        Aweme aweme = this.c;
        if (aweme == null) {
            return;
        }
        ViewExtensionsKt.makeGone(this.o);
        C1006900cCT c1006900cCTLIZIZ = C996940bwP.LIZIZ(aweme);
        int i = c1006900cCTLIZIZ.LIZIZ;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = c1006900cCTLIZIZ.LIZJ / i;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.75f, 1.3333334f);
        if (this.f7730t) {
            iI2 = (int) (i2() * 1.3333334f);
        } else {
            iI2 = (int) (i2() * fCoerceIn);
        }
        ViewUtilsKt.LJIIJ(iI2, this.n);
        UrlModel urlModel = c1006900cCTLIZIZ.LIZ;
        if (!C996940bwP.LIZ(urlModel)) {
            ViewExtensionsKt.LJIIIIZZ(this.o);
        } else {
            this.n.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            InterfaceC20295814Mv interfaceC20295814MvOm = ((InterfaceC2180701AGb) this.f7729m.getValue()).om();
            if (interfaceC20295814MvOm != null) {
                interfaceC20295814MvOm.bl0(aweme, Integer.valueOf(this.d));
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.resize(i2(), iI2);
            lightenImageRequestBuilderLoad.into(this.n);
            lightenImageRequestBuilderLoad.callerId(this.h.getScene().LIZIZ);
            Object value = this.u.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            lightenImageRequestBuilderLoad.circle(((CircleOptions.Builder) value).build());
            lightenImageRequestBuilderLoad.LJIIZILJ = (Drawable) this.v.getValue();
            lightenImageRequestBuilderLoad.LJIJJ = (Drawable) this.v.getValue();
            lightenImageRequestBuilderLoad.display((ImageDisplayListener) this.w.getValue());
        }
        String strLJ = aweme.simpleDesc;
        boolean z = false;
        if (strLJ == null || StringsKt__StringsKt.isBlank(strLJ)) {
            strLJ = C21580819Rb.LIZIZ.LJ(aweme);
            if (strLJ.length() == 0 && (strLJ = aweme.getDesc()) == null) {
                strLJ = "";
            }
        }
        DuxTextView duxTextView = this.p;
        if ((!StringsKt__StringsKt.isBlank(strLJ)) || this.f7730t) {
            z = true;
        }
        ViewExtentionKt.LIZIZ(duxTextView, z);
        this.p.setText(strLJ);
        User author = aweme.getAuthor();
        UrlModel avatarThumb = null;
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        this.r.setText(nickname);
        RemoteImageView remoteImageView = this.q;
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            avatarThumb = author2.getAvatarThumb();
        }
        FrescoHelper.LJIIJJI(avatarThumb, remoteImageView);
        View view = this.itemView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.p.getText());
        sb.append("按钮");
        view.setContentDescription(StringBuilderCache.release(sb));
        Aweme aweme2 = this.c;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        new C1031900cqn(this.d, this.b, itemView, aweme2).LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LearningBaseNormalCardHolder(View view, C1AIX vhContext) {
        super(view, vhContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mg__res_0x7f0a544d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.o = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1i0_res_0x7f0ab328);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.p = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mgm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.q = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ie_res_0x7f0ab312);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.r = duxTextView2;
        this.s = LearningFeedVideoCardExperiment.LIZ();
        this.f7730t = LearningFeedVideoCardExperiment.LIZ();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(itemView);
        c1317904z0LIZ.LIZ((this.h.isDarkMode() ? Integer.valueOf(R.color.__res_0x7f061189) : Integer.valueOf(R.color.__res_0x7f06118b)).intValue());
        c1317904z0LIZ.LIZJ.setCornerRadius(this.h.LIZ().LJI);
        c1317904z0LIZ.LIZJ();
        if (this.h.isDarkMode()) {
            ViewUtilsKt.LJI(R.color.__res_0x7f061197, duxTextView);
            ViewUtilsKt.LJI(R.color.__res_0x7f061196, duxTextView2);
            imageView.setImageResource(R.drawable.__res_0x7f0841d1);
        } else {
            ViewUtilsKt.LJI(R.color.__res_0x7f061188, duxTextView);
            ViewUtilsKt.LJI(R.color.__res_0x7f061186, duxTextView2);
            imageView.setImageResource(R.drawable.__res_0x7f0841d1);
        }
        Iterator<T> it = q2().iterator();
        while (it.hasNext()) {
            this.i.LIZ((C14N3) it.next());
        }
        C14N2 c14n2 = this.i;
        boolean z = this.s;
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 28);
        c14n2.getClass();
        if (z) {
            c14n2.a.add(aLambdaS859S0100000_28.invoke());
        }
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        c14n2.LIZ(new ActionVHPresenter(itemView2, this.h));
        View itemView3 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView3, new ACListenerS40S0200000_28(itemView3, this, 1));
        if (this.h.LJ()) {
            ACListenerS75S0100000_38 aCListenerS75S0100000_38 = new ACListenerS75S0100000_38(this, 2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, aCListenerS75S0100000_38);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, aCListenerS75S0100000_38);
        }
        if (this.f7730t) {
            this.p.setLines(2);
            this.p.setGravity(8388611);
            ViewUtilsKt.LJIIJ(C1501905na.LIZ(41.0f), this.p);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(vhContext, 36));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(this, vhContext, 2));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 72));
    }
}
