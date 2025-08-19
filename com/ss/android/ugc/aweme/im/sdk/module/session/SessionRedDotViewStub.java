package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.AbstractC1861040yQ7;
import X.C1849320y7D;
import X.C1857940yL7;
import X.C1865690yXc;
import X.C1865870yXu;
import X.C1866710yZG;
import X.C834830WiE;
import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionRedDotViewStub extends AbstractC1861040yQ7 {
    public static final HashMap<String, Boolean> d = new HashMap<>();
    public ImageView a;
    public DuxBadgeView b;
    public DuxBadgeView c;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d192b;
    }

    public final int LIZLLL() {
        DuxBadgeView duxBadgeView = this.b;
        if (duxBadgeView == null) {
            return 8;
        }
        return duxBadgeView.getVisibility();
    }

    public final int LJ() {
        ImageView imageView = this.a;
        if (imageView == null) {
            return 8;
        }
        return imageView.getVisibility();
    }

    public final void LIZJ() {
        View parentView;
        int i;
        if (IMMsgTabUIOptExp.LIZ() && (parentView = getParentView()) != null) {
            if (LJFF()) {
                i = 0;
            } else {
                i = 8;
            }
            parentView.setVisibility(i);
        }
    }

    public final boolean LJFF() {
        boolean z;
        boolean z2;
        boolean z3;
        ImageView imageView = this.a;
        if (imageView != null && imageView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        DuxBadgeView duxBadgeView = this.b;
        if (duxBadgeView != null && duxBadgeView.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        DuxBadgeView duxBadgeView2 = this.c;
        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || z2 || z3) {
            return true;
        }
        return false;
    }

    public final void LJI(int i) {
        DuxBadgeView duxBadgeView = this.c;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(i);
        }
        LIZJ();
    }

    public final void LJIIJ(int i) {
        DuxBadgeView duxBadgeView = this.b;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(i);
        }
        LIZJ();
    }

    public final void LJIIJJI(int i) {
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
        LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionRedDotViewStub(final ViewStub viewStub) {
        new ExViewStub(viewStub) { // from class: X.0yQ7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewStub);
                Intrinsics.checkNotNullParameter(viewStub, "viewStub");
            }
        };
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutInflater(new C834830WiE(viewStub.getContext(), viewStub.getLayoutInflater()));
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final View getReuseView(Context context) {
        String strLJII;
        Activity activity;
        if (context == null || (strLJII = C1857940yL7.LJ.LJII(R.layout.__res_0x7f0d192b)) == null || !(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return C1865870yXu.LIZ(activity, R.layout.__res_0x7f0d192b, strLJII);
    }

    public final void LJII(int i) {
        if (i == 0) {
            DuxBadgeView duxBadgeView = this.b;
            if (duxBadgeView != null) {
                duxBadgeView.setVisibility(8);
            }
            LIZJ();
            return;
        }
        DuxBadgeView duxBadgeView2 = this.b;
        if (duxBadgeView2 != null) {
            if (i > 99) {
                i = 99;
            }
            if (duxBadgeView2.getVisibility() == 8) {
                setVisibility(0);
            }
            duxBadgeView2.setCount(i);
            Companion.LIZ(duxBadgeView2, String.valueOf(i));
            LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Context context;
        TextPaint paint;
        TextPaint paint2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.red_tips_dot_view);
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.vtp);
        this.b = duxBadgeView;
        if (duxBadgeView != null && (paint2 = duxBadgeView.getPaint()) != null) {
            paint2.setFakeBoldText(true);
        }
        DuxBadgeView duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.j8m);
        this.c = duxBadgeView2;
        if (duxBadgeView2 != null && (paint = duxBadgeView2.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        int iLIZIZ = (int) (ImRedPointSizeOpt.LIZ().LIZIZ() * PlatformAbility.LIZIZ.getFont().getFontMode().LIZ);
        AhaUtil.Companion.getClass();
        float fLIZ = ImRedPointSizeOpt.LIZ().LIZ();
        ViewStub viewStub = getViewStub();
        if (viewStub != null) {
            context = viewStub.getContext();
        } else {
            context = null;
        }
        float fLIZLLL = C1865690yXc.LIZLLL(fLIZ, context);
        DuxBadgeView duxBadgeView3 = this.b;
        if (duxBadgeView3 != null) {
            duxBadgeView3.LJJ(fLIZLLL, iLIZIZ);
        }
        DuxBadgeView duxBadgeView4 = this.c;
        if (duxBadgeView4 != null) {
            duxBadgeView4.LJJ(fLIZLLL, iLIZIZ);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZIZ(final String str, final String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_show_");
            sb.append(type);
            final String strRelease = StringBuilderCache.release(sb);
            if (Intrinsics.areEqual(SessionRedDotViewStub.d.get(strRelease), Boolean.TRUE)) {
                return;
            }
            NoticeSessionUtilsKt.LIZJ("SessionRedDotViewStub_logRedDotShow", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub$Companion$logRedDotShow$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("conversation_id", str);
                    c1849320y7D.LJJIFFI("dot_type", type);
                    C1866710yZG.LJFF("chatcell_red_dot_show", c1849320y7D.builder());
                    SessionRedDotViewStub.d.put(strRelease, Boolean.TRUE);
                    return Unit.INSTANCE;
                }
            }, true);
        }

        @JvmStatic
        public static void LIZ(DuxBadgeView tabCountDot, String str) {
            Intrinsics.checkNotNullParameter(tabCountDot, "tabCountDot");
            ViewGroup.LayoutParams layoutParams = tabCountDot.getLayoutParams();
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(tabCountDot.getTextSize());
            if (str != null && str.length() <= 1) {
                layoutParams.width = tabCountDot.getMinWidth();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabCountDot, layoutParams);
            } else {
                layoutParams.width = Math.max(((int) (textPaint.measureText(str) + tabCountDot.getPaddingLeft() + tabCountDot.getPaddingRight())) + ((int) Math.ceil(UnitUtils.dp2px(1.0d))), tabCountDot.getMinWidth());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabCountDot, layoutParams);
            }
        }
    }
}
