package com.ss.android.ugc.aweme.profile.panda;

import X.C10PZ;
import X.C10Q7;
import X.C10Q9;
import X.C10QA;
import X.C10TV;
import X.C10UV;
import Y.AObjectS158S0100000_20;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaProfilePagerInfo extends C10TV {
    public ConstraintLayout d;
    public C10Q9 e;
    public C10PZ f;
    public int g;
    public C10Q7 h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 560));

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaProfilePagerInfo";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
            return null;
        }
        return constraintLayout;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        ConstraintLayout constraintLayout = this.d;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        ConstraintLayout constraintLayout3 = this.d;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(constraintLayout2);
        this.g = 0;
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
            constraintLayout = null;
        }
        LJJLJ(user, constraintLayout);
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.d = (ConstraintLayout) viewGroup;
        LJJLIIIJJI(new AObjectS158S0100000_20(this, 82));
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileInfoBelowHeader");
            return null;
        }
        return constraintLayout;
    }

    public final View LJJLJLI(String str, String str2) {
        View viewLJII = PandaViewUtils.LJII(LJJIJIIJI(), R.layout.__res_0x7f0d2bcb, LJJJLIIL());
        if (viewLJII == null) {
            return null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id._0o2_res_0x7f0aadc2);
        textView.setText(str);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.e4n);
        textView2.setText(str2);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.lgt);
        imageView.setImageResource(R.drawable.__res_0x7f084fab);
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        profileLargeFontModeUtil.LIZLLL(56, imageView);
        return viewLJII;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0220, code lost:
    
        if (r3 != 0) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [X.10TV, com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.105g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(final com.ss.android.ugc.aweme.profile.model.User r21, androidx.constraintlayout.widget.ConstraintLayout r22) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo.LJJLJ(com.ss.android.ugc.aweme.profile.model.User, androidx.constraintlayout.widget.ConstraintLayout):void");
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.10Q9] */
    public final void LJJZ(final ConstraintLayout constraintLayout, View view, ConstraintLayout.LayoutParams layoutParams) {
        ViewTreeObserver viewTreeObserver;
        View view2;
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null && (view2 = pandaTabLayout.g) != null) {
            view2.setVisibility(8);
        }
        C10UV c10uv = (C10UV) this.i.getValue();
        if (c10uv != null) {
            c10uv.aj();
        }
        constraintLayout.setVisibility(0);
        constraintLayout.addView(view, layoutParams);
        if (this.e == null) {
            this.e = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10Q9
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    PandaProfilePagerInfo pandaProfilePagerInfo = this;
                    ConstraintLayout constraintLayout2 = constraintLayout;
                    if (pandaProfilePagerInfo.isViewValid()) {
                        TimonTransmit.android_view_View_post(constraintLayout2, new C10QA(constraintLayout2, pandaProfilePagerInfo));
                    }
                }
            };
            View viewLJJJJZ = LJJIZ().d.LJJJJZ();
            if (viewLJJJJZ != null && (viewTreeObserver = viewLJJJJZ.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.e);
            }
        }
        if (isViewValid()) {
            TimonTransmit.android_view_View_post(constraintLayout, new C10QA(constraintLayout, this));
        }
    }
}
