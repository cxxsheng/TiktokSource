package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh;

import X.AbstractC1860710yPa;
import X.AbstractC1860840yPn;
import X.C1474605jB;
import X.C1706850uPQ;
import X.C1720520ulT;
import X.C1772906qC;
import X.C1857660yKf;
import X.C1859450yNY;
import X.C1860180yOj;
import X.C1860780yPh;
import X.C1861100yQD;
import X.C1861140yQH;
import X.C1861160yQJ;
import X.C1861170yQK;
import X.C1861190yQM;
import X.C1861230yQQ;
import X.C2030107qa;
import X.InterfaceC1857730yKm;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.view.CirclePieChartView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.action.SessionListCellViewManager;
import com.ss.android.ugc.aweme.im.sdk.widget.SessionStatusImageView;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.exview.ExTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class IMSessionViewHolder extends AbstractC1860710yPa {
    public static final int F = UnitUtils.dp2px(2.0d);
    public static final int G = UnitUtils.dp2px(3.0d);
    public final TextView A;
    public final C1859450yNY B;
    public final ViewStub C;
    public SessionListCellViewManager D;
    public final Lazy E;
    public final TextView w;
    public final ExTextView x;
    public final ImageView y;
    public final FrameLayout z;

    public abstract void J2(AvatarImageView avatarImageView);

    static {
        UnitUtils.dp2px(8.0d);
        UnitUtils.dp2px(34.0d);
        UnitUtils.dp2px(48.0d);
    }

    public final void D2(boolean z) {
        if (z) {
            ImageView imageView = this.y;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.y;
            if (imageView2 != null) {
                int i = G;
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                Float fValueOf = Float.valueOf(22.0f);
                C2030107qa.LIZ(imageView2, fValueOf, fValueOf);
                int i2 = F;
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, i2, i2);
                imageView2.setPadding(i, i, i, i);
                imageView2.requestLayout();
                return;
            }
            return;
        }
        ImageView imageView3 = this.y;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(8);
    }

    public static Pair I2(Context context, FastMediaState fastMediaState) {
        SmartImageView smartImageView;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1a6e, null);
        if (viewInflate != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            if (smartImageView != null) {
                smartImageView.setBackgroundResource(R.drawable.im_session_list_play_btn_bg);
            }
        } else {
            smartImageView = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.LJII(48.0f), DuxUnitExtensionKt.LJII(40.0f));
        layoutParams.setMarginEnd(DuxUnitExtensionKt.LJII(8.0f));
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        if (smartImageView != null) {
            smartImageView.setBackground(null);
            frescoLoadParams.setFrescoDisplayListener(new C1772906qC(smartImageView, context));
        }
        frescoLoadParams.LIZLLL = fastMediaState.LIZJ;
        frescoLoadParams.setCallerId("interactive_vh");
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        Intrinsics.checkNotNull(viewInflate);
        return new Pair(viewInflate, layoutParams);
    }

    public final void G2(boolean z, C1860180yOj c1860180yOj) {
        TextView textView;
        if (z) {
            FrameLayout frameLayout = this.z;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            int i = c1860180yOj.LIZ;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (i == platformAbility.getLive().LJI()) {
                TextView textView2 = this.A;
                if (textView2 != null) {
                    textView2.setText("直播中");
                    return;
                }
                return;
            }
            if (c1860180yOj.LIZ != platformAbility.getLive().LJIIL() || (textView = this.A) == null) {
                return;
            }
            textView.setText("连线中");
            return;
        }
        FrameLayout frameLayout2 = this.z;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setVisibility(8);
    }

    public final void H2(C1860780yPh c1860780yPh, String str) {
        KeyEvent.Callback callbackInflate;
        View viewInflate;
        SessionStatusImageView sessionStatusImageView;
        View viewInflate2;
        TextView textView;
        CirclePieChartView circlePieChartView = null;
        if (!TextUtils.isEmpty(c1860780yPh.LJ())) {
            C1859450yNY c1859450yNY = this.B;
            if (c1859450yNY.LJFF == null) {
                ViewStub viewStub = c1859450yNY.LIZJ;
                if (viewStub != null) {
                    viewInflate2 = viewStub.inflate();
                } else {
                    viewInflate2 = null;
                }
                if (viewInflate2 instanceof TextView) {
                    textView = (TextView) viewInflate2;
                } else {
                    textView = null;
                }
                c1859450yNY.LJFF = textView;
            }
            TextView textView2 = this.B.LJFF;
            if (textView2 != null) {
                textView2.setText(c1860780yPh.LJ());
            }
            TextView textView3 = this.B.LJFF;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            C1706850uPQ.LIZLLL(this.B.LJFF, str);
        } else {
            TextView textView4 = this.B.LJFF;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        }
        if (c1860780yPh.LIZIZ() != 0) {
            C1859450yNY c1859450yNY2 = this.B;
            if (c1859450yNY2.LIZLLL == null) {
                ViewStub viewStub2 = c1859450yNY2.LIZIZ;
                if (viewStub2 != null) {
                    viewInflate = viewStub2.inflate();
                } else {
                    viewInflate = null;
                }
                if (viewInflate instanceof SessionStatusImageView) {
                    sessionStatusImageView = (SessionStatusImageView) viewInflate;
                } else {
                    sessionStatusImageView = null;
                }
                c1859450yNY2.LIZLLL = sessionStatusImageView;
            }
            SessionStatusImageView sessionStatusImageView2 = this.B.LIZLLL;
            if (sessionStatusImageView2 != null) {
                sessionStatusImageView2.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), c1860780yPh.LIZIZ()));
            }
            C1474605jB.LIZIZ(this.B.LIZLLL, c1860780yPh.LIZ());
            SessionStatusImageView sessionStatusImageView3 = this.B.LIZLLL;
            if (sessionStatusImageView3 != null) {
                sessionStatusImageView3.setVisibility(0);
            }
        } else {
            SessionStatusImageView sessionStatusImageView4 = this.B.LIZLLL;
            if (sessionStatusImageView4 != null) {
                sessionStatusImageView4.setVisibility(8);
            }
        }
        if (c1860780yPh.LIZLLL() == 0.0f) {
            CirclePieChartView circlePieChartView2 = this.B.LJ;
            if (circlePieChartView2 != null) {
                circlePieChartView2.setVisibility(8);
                return;
            }
            return;
        }
        C1859450yNY c1859450yNY3 = this.B;
        if (c1859450yNY3.LJ == null) {
            ViewStub viewStub3 = c1859450yNY3.LIZ;
            if (viewStub3 != null) {
                callbackInflate = viewStub3.inflate();
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof CirclePieChartView) {
                circlePieChartView = (CirclePieChartView) callbackInflate;
            }
            c1859450yNY3.LJ = circlePieChartView;
        }
        CirclePieChartView circlePieChartView3 = this.B.LJ;
        if (circlePieChartView3 != null) {
            float fLIZLLL = c1860780yPh.LIZLLL();
            if (fLIZLLL != circlePieChartView3.a) {
                circlePieChartView3.a = fLIZLLL;
                circlePieChartView3.invalidate();
            }
        }
        CirclePieChartView circlePieChartView4 = this.B.LJ;
        if (circlePieChartView4 == null) {
            return;
        }
        circlePieChartView4.setVisibility(0);
    }

    @Override // X.AbstractC1860710yPa, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public void h2(InterfaceC1857730yKm sessionState, int i) {
        C1857660yKf c1857660yKf;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        super.h2(sessionState, i);
        if ((sessionState instanceof C1857660yKf) && (c1857660yKf = (C1857660yKf) sessionState) != null) {
            String strLJIIJ = c1857660yKf.LJIIJ();
            if (!TextUtils.isEmpty(strLJIIJ)) {
                this.x.setText(strLJIIJ);
                this.x.setVisibility(0);
            } else {
                this.x.setVisibility(8);
            }
            String strLJIIIZ = c1857660yKf.LJIIIZ();
            if (!TextUtils.isEmpty(strLJIIIZ)) {
                this.w.setText(strLJIIIZ);
                this.w.setEllipsize(null);
                this.w.setVisibility(0);
            } else {
                this.w.setVisibility(8);
            }
            H2(c1857660yKf.LJIIIIZZ(), c1857660yKf.getId());
            D2(c1857660yKf.LJIIJJI());
            G2(c1857660yKf.LJIILL, c1857660yKf.LJIILLIIL);
            F2(c1857660yKf.LJII(), i, c1857660yKf.getId());
            String str = c1857660yKf.LJIJ;
            TextView textView = (TextView) this.E.getValue();
            if (textView != null) {
                textView.setText(str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSessionViewHolder(View itemView, String str, String str2) {
        super(itemView, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wex);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.w = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lbx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.x = (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4l4_res_0x7f0ac68f);
        this.y = imageView;
        this.z = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4o4_res_0x7f0ac707);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4o6_res_0x7f0ac709);
        C1859450yNY c1859450yNY = new C1859450yNY();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lbu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            c1859450yNY.LIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_8_res_0x7f0a4c61);
            c1859450yNY.LIZIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_a);
            c1859450yNY.LIZJ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k___res_0x7f0a4c66);
        } else {
            c1859450yNY.LIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_8_res_0x7f0a4c61);
            c1859450yNY.LIZIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_a);
        }
        this.B = c1859450yNY;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.im_fast_media_shoot_view_stub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.C = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 617));
        AvatarImageView avatarImageView = this.g;
        if (avatarImageView != null) {
            avatarImageView.getHierarchy().setPlaceholderImage(R.drawable.im_header_loading);
            avatarImageView.getHierarchy().setFailureImage(R.drawable.im_ic_img_signin_defaultavatar);
            J2(avatarImageView);
        }
        C1720520ulT.LJ(4.0f, imageView);
    }

    @Override // X.AbstractC1860710yPa, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void o2(InterfaceC1857730yKm sessionState, int i, List<? extends AbstractC1860840yPn> payloads) {
        C1857660yKf c1857660yKf;
        C1857660yKf c1857660yKf2;
        C1857660yKf c1857660yKf3;
        C1857660yKf c1857660yKf4;
        C1857660yKf c1857660yKf5;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.o2(sessionState, i, payloads);
        if (payloads.contains(C1861160yQJ.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with online point");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf5 = (C1857660yKf) sessionState) != null) {
                D2(c1857660yKf5.LJIIJJI());
            }
        }
        if (payloads.contains(C1861170yQK.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with read state");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf4 = (C1857660yKf) sessionState) != null) {
                H2(c1857660yKf4.LJIIIIZZ(), c1857660yKf4.getId());
            }
        }
        if (payloads.contains(C1861230yQQ.LIZ) || payloads.contains(C1861100yQD.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with fast media");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf = (C1857660yKf) sessionState) != null) {
                F2(c1857660yKf.LJII(), i, c1857660yKf.getId());
            }
        }
        if (payloads.contains(C1861140yQH.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with live tag");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf3 = (C1857660yKf) sessionState) != null) {
                G2(c1857660yKf3.LJIILL, c1857660yKf3.LJIILLIIL);
            }
        }
        if (payloads.contains(C1861190yQM.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with Session tag");
            if ((sessionState instanceof C1857660yKf) && (c1857660yKf2 = (C1857660yKf) sessionState) != null) {
                String strLJIIJ = c1857660yKf2.LJIIJ();
                if (!TextUtils.isEmpty(strLJIIJ)) {
                    this.x.setText(strLJIIJ);
                    this.x.setVisibility(0);
                } else {
                    this.x.setVisibility(8);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F2(com.ss.android.ugc.aweme.im.service.rips.FastMediaState r12, int r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.IMSessionViewHolder.F2(com.ss.android.ugc.aweme.im.service.rips.FastMediaState, int, java.lang.String):void");
    }
}
