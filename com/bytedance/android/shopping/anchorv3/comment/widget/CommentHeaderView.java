package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C02YC;
import X.C0DMN;
import X.C0XNL;
import X.C15UM;
import X.C20566815Tb;
import X.C359080Dvj;
import X.C359200Dvv;
import X.InterfaceC20565515So;
import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.RankTypeEnum;
import com.bytedance.android.shopping.widget.legacy.AvatarImageView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CommentHeaderView extends FrameLayout {
    public final AvatarImageView a;
    public final TextView b;
    public final TextView c;
    public final ECDraweeView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public final View j;
    public final ImageView k;
    public final ECDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public final ECDraweeView f7010m;
    public final ECDraweeView n;
    public final ECDraweeView o;
    public final LinearLayout p;
    public final ConstraintLayout q;
    public int r;
    public CommentNodeVO s;

    public final void LIZLLL(boolean z) {
        if (z) {
            final View view = this.i;
            if (view != null) {
                view.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f08118e));
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.07t6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2 = view;
                        Intrinsics.checkNotNullParameter(view2, "<this>");
                        view2.setBackground(null);
                    }
                }, 5000L);
                return;
            }
            return;
        }
        View view2 = this.i;
        if (view2 == null) {
            return;
        }
        view2.setBackground(null);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setCommentTime(CommentNodeVO commentNodeVO) {
        boolean z;
        String string;
        String string2;
        if (C359080Dvj.LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLIZIZ = C20566815Tb.LIZIZ(context, commentNodeVO.getCommentTime());
            Integer rankType = commentNodeVO.getRankType();
            if (rankType != null && rankType.intValue() >= RankTypeEnum.GOOD.getValue() && rankType.intValue() <= RankTypeEnum.BAD.getValue()) {
                int value = RankTypeEnum.GOOD.getValue();
                if (rankType != null && rankType.intValue() == value) {
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    string2 = companion.getString(context2, R.string.__res_0x7f11170c, new Object[0]);
                } else {
                    int value2 = RankTypeEnum.MIDDLE.getValue();
                    if (rankType != null && rankType.intValue() == value2) {
                        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        string2 = companion2.getString(context3, R.string.__res_0x7f11170d, new Object[0]);
                    } else {
                        int value3 = RankTypeEnum.BAD.getValue();
                        if (rankType != null && rankType.intValue() == value3) {
                            ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                            Context context4 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            string2 = companion3.getString(context4, R.string.__res_0x7f11170b, new Object[0]);
                        } else {
                            ResourceHelper.Companion companion4 = ResourceHelper.Companion;
                            Context context5 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            string2 = companion4.getString(context5, R.string.__res_0x7f11170c, new Object[0]);
                        }
                    }
                }
                ResourceHelper.Companion companion5 = ResourceHelper.Companion;
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                string = companion5.getString(context6, R.string.__res_0x7f11170f, string2);
            } else {
                ResourceHelper.Companion companion6 = ResourceHelper.Companion;
                Context context7 = getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                string = companion6.getString(context7, R.string.__res_0x7f111710, new Object[0]);
            }
            TextView textView = this.f;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append(' ');
                sb.append(string);
                textView.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (C359080Dvj.LJFF() == 2) {
            Context context8 = getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            String strLIZIZ2 = C20566815Tb.LIZIZ(context8, commentNodeVO.getCommentTime());
            ResourceHelper.Companion companion7 = ResourceHelper.Companion;
            Context context9 = getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            String string3 = companion7.getString(context9, R.string.__res_0x7f11170e, new Object[0]);
            TextView textView2 = this.g;
            if (textView2 == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZIZ2);
            sb2.append(string3);
            textView2.setText(StringBuilderCache.release(sb2));
            return;
        }
        Context context10 = getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        String strLIZIZ3 = C20566815Tb.LIZIZ(context10, commentNodeVO.getCommentTime());
        TextView textView3 = this.f;
        if (textView3 == null) {
            return;
        }
        textView3.setText(strLIZIZ3);
    }

    public final void LIZJ(String str, boolean z) {
        CommentNodeVO commentNodeVO = this.s;
        if (commentNodeVO != null) {
            C15UM c15um = C15UM.LIZ;
            Function7 commentHeaderView$mobProductCommentTag$1$show$1 = new CommentHeaderView$mobProductCommentTag$1$show$1(c15um);
            Function7 commentHeaderView$mobProductCommentTag$1$click$1 = new CommentHeaderView$mobProductCommentTag$1$click$1(c15um);
            if (!z) {
                commentHeaderView$mobProductCommentTag$1$show$1 = commentHeaderView$mobProductCommentTag$1$click$1;
            }
            Context context = getContext();
            Long lValueOf = Long.valueOf(commentNodeVO.getProductId());
            Long lValueOf2 = Long.valueOf(commentNodeVO.getOrderId());
            Long lValueOf3 = Long.valueOf(commentNodeVO.getId());
            Long lValueOf4 = Long.valueOf(this.r);
            C0DMN.LIZ.getClass();
            commentHeaderView$mobProductCommentTag$1$show$1.invoke(context, lValueOf, lValueOf2, lValueOf3, lValueOf4, C0DMN.LIZLLL, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentHeaderView(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cfb, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ede);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cy1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eeo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d___res_0x7f0a2071);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eef);
        this.f = textView;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eee);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eeg);
        this.g = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.user_name_container);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_6_res_0x7f0a206c);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ecz);
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxa);
        this.l = eCDraweeView;
        this.f7010m = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxb);
        this.n = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kx0);
        this.o = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_h_res_0x7f0a2053);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ecw);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ecv);
        if (C359080Dvj.LJI() != 1 && C359080Dvj.LJI() != 7 && !C02YC.LIZ() && eCDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCDraweeView, new ACListenerS20S0200000_7(context, this, 4));
        }
        this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.edo);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.klt);
        this.q = constraintLayout;
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rjb);
        if (C359080Dvj.LJFF() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (textView != null && textView.getVisibility() != 8) {
                textView.setVisibility(8);
            }
            if (textView2 != null && textView2.getVisibility() != 0) {
                textView2.setVisibility(0);
            }
            if (constraintLayout != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.connect(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getId(), 4, 0, 4);
                constraintSet.applyTo(constraintLayout);
                return;
            }
            return;
        }
        if (textView != null && textView.getVisibility() != 0) {
            textView.setVisibility(0);
        }
        if (textView2 != null && textView2.getVisibility() != 8) {
            textView2.setVisibility(8);
        }
        if (C359080Dvj.LJFF() != 1 || textView == null) {
            return;
        }
        textView.setTextColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06083e));
    }

    public static String LIZIZ(CommentNodeVO commentNodeVO, InterfaceC20565515So interfaceC20565515So, String str) {
        boolean z;
        String queryParameter;
        String str2;
        Map<String, Object> baseLogParams;
        Uri uri = Uri.parse(str);
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z || (queryParameter = uri.getQueryParameter("url")) == null || queryParameter.length() == 0) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("url")).buildUpon();
        StringBuilder sb = StringBuilderCache.get();
        CommentParams commentParamsLJI = interfaceC20565515So.LJI();
        Object obj = null;
        if (commentParamsLJI != null && (baseLogParams = commentParamsLJI.getBaseLogParams()) != null) {
            obj = baseLogParams.get("previous_page");
        }
        if ((obj instanceof String) && (str2 = (String) obj) != null) {
            str3 = str2;
        }
        sb.append(str3);
        sb.append("__comment_card");
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("previous_page", StringBuilderCache.release(sb)).appendQueryParameter("is_anonymous", C359200Dvv.LIZ(commentNodeVO));
        C0DMN.LIZ.getClass();
        String string = builderAppendQueryParameter.appendQueryParameter("comment_module", C0DMN.LIZIZ).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intrinsics.checkNotNull(uri);
        String string2 = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon().appendQueryParameter("url", string).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO r26, X.InterfaceC20565515So r27, int r28) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView.LIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO, X.15So, int):void");
    }
}
