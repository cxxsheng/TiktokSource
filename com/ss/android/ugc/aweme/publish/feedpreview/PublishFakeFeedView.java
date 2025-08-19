package com.ss.android.ugc.aweme.publish.feedpreview;

import X.C0TIK;
import X.C0XNL;
import X.C2268221DjV;
import X.C728740SbV;
import X.C728750SbW;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.view.AvatarWithBorderView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PublishFakeFeedView extends FrameLayout {
    public View a;
    public View b;
    public View c;
    public AvatarWithBorderView d;
    public CircleImageView e;
    public CircleImageView f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtTextView i;
    public C728740SbV[] j;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.feedpreview.PublishFakeFeedView", "com_ss_android_ugc_aweme_publish_feedpreview_PublishFakeFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C728750SbW params) {
        float f;
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        View view = this.a;
        if (view != null) {
            if (Intrinsics.areEqual(params.LIZ, Boolean.TRUE)) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        C728740SbV[] c728740SbVArr = this.j;
        if (c728740SbVArr != null) {
            for (C728740SbV c728740SbV : c728740SbVArr) {
                View view2 = c728740SbV.LIZ;
                if (Intrinsics.areEqual(params.LIZIZ, Boolean.TRUE)) {
                    f = c728740SbV.LIZIZ;
                } else {
                    f = c728740SbV.LIZJ;
                }
                view2.setAlpha(f);
            }
        }
        String str = params.LIZLLL;
        if (str != null && str.length() != 0) {
            DmtTextView dmtTextView = this.h;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(params.LIZLLL);
            }
        } else {
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
        }
        String str2 = params.LIZJ;
        if (str2 != null && str2.length() != 0) {
            DmtTextView dmtTextView4 = this.i;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(0);
            }
            DmtTextView dmtTextView5 = this.i;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(params.LIZJ);
                return;
            }
            return;
        }
        DmtTextView dmtTextView6 = this.i;
        if (dmtTextView6 == null) {
            return;
        }
        dmtTextView6.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishFakeFeedView(Context context, AttributeSet attributeSet) throws Throwable {
        String nickname;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d44b7, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_l_res_0x7f0a45de);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j92);
        this.d = (AvatarWithBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
        this.e = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rqq);
        this.f = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sqk);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._210_res_0x7f0abc74);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._21__res_0x7f0abc81);
        AvatarWithBorderView avatarWithBorderView = this.d;
        if (avatarWithBorderView != null) {
            avatarWithBorderView.setBorderColor(R.color.__res_0x7f0603c5);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lk3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lj5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lmr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._21__res_0x7f0abc81);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._210_res_0x7f0abc74);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rqq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sqk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.j = new C728740SbV[]{new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, 0.0f, 6), new C728740SbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, 0.65f, 2)};
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser != null && currentUser.getAvatarThumb() != null) {
            AvatarWithBorderView avatarWithBorderView2 = this.d;
            UrlModel avatarThumb = currentUser.getAvatarThumb();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context2, 44.0f);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            AVFrescoHelper.bindImage(avatarWithBorderView2, avatarThumb, iDip2Px, (int) UIUtils.dip2Px(context3, 44.0f));
        } else {
            AVFrescoHelper.bindDrawableResource(this.d, R.drawable.__res_0x7f082a24);
        }
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            C2268221DjV.LIZ().getUiService().getClass();
            if (currentUser != null) {
                nickname = currentUser.getNickname();
            } else {
                nickname = null;
            }
            sb.append(TextUtils.isEmpty(nickname) ? resources.getText(R.string.app_name).toString() : nickname);
            dmtTextView.setText(StringBuilderCache.release(sb));
        }
        AVFrescoHelper.bindImage(this.f, currentUser != null ? currentUser.getAvatarThumb() : null, 27, 27);
        AVFrescoHelper.bindDrawableResource(this.e, R.drawable.__res_0x7f082895);
    }
}
