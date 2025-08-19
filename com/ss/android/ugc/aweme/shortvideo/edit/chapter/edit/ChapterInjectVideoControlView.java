package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C05U6;
import X.C0XNL;
import X.C1373670lk2;
import X.C1897530zMy;
import X.C1897580zN3;
import X.C501510Jes;
import X.C759160TjT;
import X.InterfaceC1115300f1J;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897890zNY;
import Y.ACListenerS55S0100000_18;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChapterInjectVideoControlView extends ConstraintLayout implements InterfaceC1115300f1J, InterfaceC1897890zNY {
    public final AppCompatTextView a;
    public final AppCompatImageView b;
    public final AppCompatTextView c;
    public final DuxRadio d;
    public IChapterEditData e;
    public InterfaceC1897460zMr f;
    public InterfaceC1897500zMv g;
    public ChapterMob h;
    public boolean i;
    public int j;
    public int k;

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
    }

    @Override // X.InterfaceC1115300f1J
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1115300f1J
    public final void onFirstFrame() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
        E1(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC1115300f1J
    public final void onPause() {
        C501510Jes.LIZIZ(0L, new ALambdaS868S0100000_37(this, 375));
    }

    @Override // X.InterfaceC1115300f1J
    public final void onPlay() {
        C501510Jes.LIZIZ(0L, new ALambdaS868S0100000_37(this, 376));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    public final void E1(List<? extends ChapterDetail> list) {
        if (!list.isEmpty()) {
            AppCompatTextView appCompatTextView = this.c;
            if (appCompatTextView != null) {
                appCompatTextView.setAlpha(1.0f);
            }
            AppCompatTextView appCompatTextView2 = this.c;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setEnabled(true);
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView3 = this.c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setAlpha(0.34f);
        }
        AppCompatTextView appCompatTextView4 = this.c;
        if (appCompatTextView4 == null) {
            return;
        }
        appCompatTextView4.setEnabled(false);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterInjectVideoControlView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterInjectVideoControlView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(ObjectContainer diContainer) {
        float videoWidth;
        Chapter draftChapter;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Integer chapterType = null;
        this.e = (IChapterEditData) diContainer.LJII(null, IChapterEditData.class);
        this.f = (InterfaceC1897460zMr) diContainer.LJII(null, InterfaceC1897460zMr.class);
        this.g = (InterfaceC1897500zMv) diContainer.LJII(null, InterfaceC1897500zMv.class);
        this.h = (ChapterMob) diContainer.LJII(null, ChapterMob.class);
        InterfaceC1897460zMr interfaceC1897460zMr = this.f;
        if (interfaceC1897460zMr != null) {
            interfaceC1897460zMr.LIZJ(this);
        }
        C1897580zN3 c1897580zN3 = (C1897580zN3) diContainer.LJII(null, C1897580zN3.class);
        InterfaceC1897460zMr interfaceC1897460zMr2 = this.f;
        if (interfaceC1897460zMr2 != null) {
            videoWidth = interfaceC1897460zMr2.getVideoWidth();
        } else {
            videoWidth = 0.0f;
        }
        InterfaceC1897460zMr interfaceC1897460zMr3 = this.f;
        if (interfaceC1897460zMr3 != null) {
            float videoHeight = interfaceC1897460zMr3.getVideoHeight();
            if (videoHeight != 0.0f && videoWidth / videoHeight > 1.0f) {
                DuxRadio duxRadio = this.d;
                if (duxRadio != null) {
                    C759160TjT.LJ(duxRadio);
                }
                IChapterEditData iChapterEditData = this.e;
                if ((iChapterEditData != null && (draftChapter = iChapterEditData.getDraftChapter()) != null && (chapterType = draftChapter.getChapterType()) != null && chapterType.intValue() == 0) || (c1897580zN3.LIZJ && chapterType == null)) {
                    this.i = false;
                    DuxRadio duxRadio2 = this.d;
                    if (duxRadio2 != null) {
                        duxRadio2.setChecked(false);
                    }
                }
                DuxRadio duxRadio3 = this.d;
                if (duxRadio3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxRadio3, new ACListenerS55S0100000_18(this, 6));
                }
            }
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        E1(totalChapters);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        E1(totalChapters);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterInjectVideoControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d018e, this);
        this.a = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4bg_res_0x7f0ac4e4);
        this.c = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dur);
        this.d = (DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dc0);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4a8_res_0x7f0ac4d8);
        this.b = appCompatImageView;
        C05U6.LIZ(appCompatImageView);
        if (appCompatImageView != null) {
            C1373670lk2.LJ(appCompatImageView, 300, new ALambdaS868S0100000_37(this, 374));
        }
        this.j = -1;
        this.k = -1;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
    }

    @Override // X.InterfaceC1115300f1J
    public final void LLJJIJIIJIL(int i, long j, long j2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int seconds = (int) timeUnit.toSeconds(j);
        if (seconds != this.j) {
            this.j = seconds;
            if (this.k == -1) {
                this.k = (int) timeUnit.toSeconds(j2);
            }
            C501510Jes.LIZIZ(0L, new ALambdaS868S0100000_37(this, 377));
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LJ(this, chapterDetail, i, list, list2);
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LIZLLL(chapterDetail, list, list2);
    }
}
