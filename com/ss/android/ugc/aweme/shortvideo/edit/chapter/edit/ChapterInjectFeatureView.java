package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C0XNL;
import X.C1373670lk2;
import X.C1897530zMy;
import X.C1897560zN1;
import X.C1897580zN3;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897540zMz;
import X.InterfaceC1897890zNY;
import X.InterfaceC548100LUv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChapterInjectFeatureView extends LinearLayout implements InterfaceC1897890zNY {
    public final AppCompatTextView a;
    public final ViewGroup b;
    public final AppCompatTextView c;
    public final AppCompatTextView d;
    public final AppCompatImageView e;
    public InterfaceC1897460zMr f;
    public InterfaceC1897500zMv g;
    public ChapterMob h;
    public InterfaceC548100LUv i;
    public InterfaceC1897540zMz j;
    public C1897580zN3 k;
    public ChapterInjectVideoTrackView l;

    /* renamed from: m, reason: collision with root package name */
    public ChapterDetail f12418m;

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
        LIZ();
    }

    public final ChapterInjectVideoTrackView getChapterEditVideoTrackView$tools_creative_camera_edit_release() {
        return this.l;
    }

    public final InterfaceC1897540zMz getOnChapterEditFeatureListener() {
        return this.j;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
        if (this.f12418m != null) {
            this.f12418m = null;
            LIZ();
        }
    }

    public final void LIZ() {
        InterfaceC1897500zMv interfaceC1897500zMv = this.g;
        if (interfaceC1897500zMv != null && interfaceC1897500zMv.LIZJ()) {
            this.a.setVisibility(0);
            this.c.setVisibility(0);
        } else {
            this.a.setVisibility(4);
            this.c.setVisibility(4);
        }
        if (this.f12418m != null) {
            this.d.setText(R.string.__res_0x7f1111e5);
            this.e.setImageResource(R.drawable.__res_0x7f0826bf);
            this.c.setEnabled(true);
            this.c.setAlpha(1.0f);
            return;
        }
        this.d.setText(R.string.__res_0x7f1111ce);
        this.e.setImageResource(R.drawable.__res_0x7f0826bc);
        this.c.setEnabled(false);
        this.c.setAlpha(0.5f);
    }

    public final void setChapterEditVideoTrackView$tools_creative_camera_edit_release(ChapterInjectVideoTrackView chapterInjectVideoTrackView) {
        this.l = chapterInjectVideoTrackView;
    }

    public final void setOnChapterEditFeatureListener(InterfaceC1897540zMz interfaceC1897540zMz) {
        this.j = interfaceC1897540zMz;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterInjectFeatureView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterInjectFeatureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LIZ();
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterInjectFeatureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d018a, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ca_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = appCompatTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3v_res_0x7f0a04fe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3w_res_0x7f0a04ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3x_res_0x7f0a0500);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fuq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.c = appCompatTextView2;
        C1897560zN1.LIZ(viewGroup, appCompatTextView, appCompatTextView2);
        if (appCompatTextView != null) {
            C1373670lk2.LJ(appCompatTextView, 300, new ALambdaS868S0100000_37(this, 371));
        }
        if (viewGroup != null) {
            C1373670lk2.LJ(viewGroup, 300, new ALambdaS868S0100000_37(this, 372));
        }
        if (appCompatTextView2 != null) {
            C1373670lk2.LJ(appCompatTextView2, 300, new ALambdaS868S0100000_37(this, 373));
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LIZLLL(chapterDetail, list, list2);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters, List<ChapterBarColorModel> localChapterBarColorList) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        C1897530zMy.LJ(this, chapter, i, totalChapters, localChapterBarColorList);
        this.f12418m = chapter;
        LIZ();
    }
}
