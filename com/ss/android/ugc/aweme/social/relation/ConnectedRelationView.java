package com.ss.android.ugc.aweme.social.relation;

import X.C0XNL;
import X.C10QV;
import X.C19294910Tw;
import X.C19391710n2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ConnectedRelationView extends FrameLayout {
    public static final /* synthetic */ int o = 0;
    public final View a;
    public final ImageView b;
    public final ImageView c;
    public final ViewGroup d;
    public final DuxTextView e;
    public final View f;
    public final View g;
    public String h;
    public String i;
    public Integer j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final C10QV f12713m;
    public int n;

    public final String getCurrentUID() {
        return this.l;
    }

    public final void LIZJ() {
        this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        this.c.setVisibility(8);
        this.b.setVisibility(0);
    }

    public final String getCurrentText() {
        String string;
        CharSequence text = this.e.getText();
        if (text == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    public static String LIZIZ(User user) {
        return C19391710n2.LIZIZ.LJIJJLI(user.recommendTemplate, C19294910Tw.LJFF(user), user.recommendReasonData, new RecommendReasonRevealParams(user));
    }

    public final boolean LIZLLL(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.n;
        }
        if (iIntValue != 2 && iIntValue != 3) {
            return false;
        }
        return true;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.ConnectedRelationView", "com_ss_android_ugc_aweme_social_relation_ConnectedRelationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setIconDrawable(int i) {
        this.n = i;
        Drawable drawable = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f96);
                        }
                    } else {
                        drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082fc3);
                    }
                } else {
                    drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082c63);
                }
            } else {
                drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082fc9);
            }
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082f84);
        }
        if (this.k) {
            this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060076));
        }
        boolean zLIZLLL = LIZLLL(Integer.valueOf(i));
        int i2 = R.color.__res_0x7f060156;
        if (zLIZLLL) {
            this.c.setVisibility(8);
            if (this.j == null) {
                this.j = Integer.valueOf(this.e.getCurrentTextColor());
            }
            DuxTextView duxTextView = this.e;
            if ((true ^ this.k) && duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060156));
            }
        } else {
            Integer num = this.j;
            if (num != null) {
                this.e.setTextColor(num.intValue());
            }
        }
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (!LIZLLL(Integer.valueOf(i))) {
                i2 = R.color.TextPrimary;
            }
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i2));
            this.b.setImageDrawable(drawableMutate);
            this.b.setAlpha(1.0f);
        }
    }

    public final void LJFF(int i, String recommendReason) {
        Intrinsics.checkNotNullParameter(recommendReason, "recommendReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update recommendReason: ");
        sb.append(recommendReason);
        sb.append(", iconType: ");
        sb.append(i);
        RelationLog.i("ConnectedRelationView", StringBuilderCache.release(sb));
        if (recommendReason.length() == 0) {
            recommendReason = this.i;
        }
        if (TextUtils.isEmpty(recommendReason)) {
            setVisibility(8);
            return;
        }
        if (!TextUtils.equals(this.e.getText(), recommendReason)) {
            this.e.setText(recommendReason);
        }
        LIZJ();
        setIconDrawable(i);
        setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectedRelationView(Context context, AttributeSet attributeSet) {
        int iLJIILIIL;
        int iLJIILIIL2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d2bcc, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vmn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._24a_res_0x7f0abcd2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vag);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.h = "";
        this.i = "";
        this.f12713m = new C10QV(this);
        this.n = -1;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(14, 2, 3);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(14);
        }
        duxTextView.setTextSize(0, iLJIILIIL);
        LayoutParamExtensionsKt.LJII(0, duxTextView);
        LayoutParamExtensionsKt.LJII(0, viewGroup);
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL2 = ProfileLargeFontModeUtil.LIZ.LIZIZ(16, 2, 4);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL2 = ProfileLargeFontModeUtil.LJIILIIL(16);
        }
        LayoutParamExtensionsKt.LIZLLL(imageView, iLJIILIIL2);
        LayoutParamExtensionsKt.setLayoutWidth(imageView, iLJIILIIL2);
        ProfileLargeFontModeUtil.LIZ.getClass();
        LayoutParamExtensionsKt.LIZLLL(imageView2, ProfileLargeFontModeUtil.LJIILIIL(12));
        LayoutParamExtensionsKt.setLayoutWidth(imageView2, ProfileLargeFontModeUtil.LJIILIIL(12));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.ss.android.ugc.aweme.profile.model.User r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.relation.ConnectedRelationView.LJ(com.ss.android.ugc.aweme.profile.model.User, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.profile.model.User r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.relation.ConnectedRelationView.LIZ(com.ss.android.ugc.aweme.profile.model.User, java.lang.String, java.lang.String):void");
    }
}
