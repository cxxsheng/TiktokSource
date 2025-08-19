package com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator;

import X.C05KM;
import X.C0BPY;
import X.C0UZ6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.InnerProductCardButton;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.model.Tracker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECInnerProductCardViewHolder extends AbstractECVideoViewHolder {
    public final Context LIZIZ;
    public final View LIZJ;
    public final FrameLayout LIZLLL;
    public final FeedParam LJ;
    public final Tracker LJFF;
    public Aweme LJI;
    public final C05KM LJII;
    public final C0BPY LJIIIIZZ;
    public final View LJIIIZ;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJ(int i) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LJIIIIZZ(View view, C0UZ6 feedStarAtlasVisible) {
        Intrinsics.checkNotNullParameter(feedStarAtlasVisible, "feedStarAtlasVisible");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void enterDislikeMode(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void openCleanMode(boolean z) {
    }

    @Override // X.InterfaceC1668770tQ0
    public final boolean isVisible() {
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null && frameLayout.getVisibility() == 0 && this.LJII.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void onViewHolderUnSelected() {
        LJIIJ();
        this.LIZ.invoke(Boolean.FALSE);
        AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(322);
        Intrinsics.checkNotNullParameter(aFLambdaS359S0000000_7, "<set-?>");
        this.LIZ = aFLambdaS359S0000000_7;
    }

    public final void LJIIJ() {
        ViewGroup viewGroup;
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.LIZLLL;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        C0BPY c0bpy = this.LJIIIIZZ;
        c0bpy.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0bpy);
        ViewParent parent = c0bpy.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0bpy);
        }
    }

    public final void LIZ() {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.LIZLLL;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.LJII);
        }
        View view = this.LIZJ;
        ViewParent parent2 = null;
        if ((view instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, this.LJIIIIZZ);
            viewGroup3.addView(this.LJIIIIZZ);
        }
        FrameLayout frameLayout3 = this.LIZLLL;
        if (frameLayout3 != null) {
            parent = frameLayout3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.LJIIIZ);
        }
        FrameLayout frameLayout4 = this.LIZLLL;
        if (frameLayout4 != null) {
            parent2 = frameLayout4.getParent();
        }
        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
            viewGroup.addView(this.LJIIIZ, 0);
        }
    }

    @Override // X.InterfaceC1668770tQ0
    public final void LJII(Aweme aweme) {
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LIZIZ(float f) {
        C0BPY c0bpy = this.LJIIIIZZ;
        View view = c0bpy.b;
        if (view != null) {
            view.getHeight();
            InnerProductCardButton innerProductCardButton = c0bpy.a;
            if (innerProductCardButton != null) {
                innerProductCardButton.setTranslationY(-f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0191  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r26, com.ss.android.ugc.aweme.feed.model.Aweme r27) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECInnerProductCardViewHolder.LIZJ(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public ECInnerProductCardViewHolder(Context context, View view, FrameLayout frameLayout, FeedParam feedParam) {
        String tracker;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZJ = view;
        this.LIZLLL = frameLayout;
        this.LJ = feedParam;
        Gson gson = new Gson();
        if (feedParam != null) {
            tracker = feedParam.getTracker();
        } else {
            tracker = null;
        }
        this.LJFF = (Tracker) GsonProtectorUtils.fromJson(gson, tracker, Tracker.class);
        this.LJII = new C05KM(context);
        this.LJIIIIZZ = new C0BPY(context);
        if (frameLayout != null) {
            this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0770, frameLayout, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r36, java.lang.String r37, int r38, final java.lang.String r39) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.ECInnerProductCardViewHolder.LJIIIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, java.lang.String, int, java.lang.String):void");
    }
}
