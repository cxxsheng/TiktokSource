package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C0XNL;
import X.C1373670lk2;
import X.C1897530zMy;
import X.C1897580zN3;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897890zNY;
import X.InterfaceC763980TrF;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.upload.ChapterUploadComponent;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChapterEditIChapterBarView extends FrameLayout implements InterfaceC1897890zNY {
    public final AppCompatTextView a;
    public InterfaceC1897460zMr b;
    public InterfaceC1897500zMv c;
    public InterfaceC763980TrF d;
    public ChapterUploadComponent e;
    public C1897580zN3 f;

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
        LIZ(0, -1, null);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
        int size;
        List<ChapterDetail> listLJIIIZ;
        InterfaceC1897500zMv interfaceC1897500zMv = this.c;
        if (interfaceC1897500zMv != null && (listLJIIIZ = interfaceC1897500zMv.LJIIIZ()) != null) {
            size = listLJIIIZ.size();
        } else {
            size = 0;
        }
        LIZ(size, -1, null);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterEditIChapterBarView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterEditIChapterBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZIZ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZ(chapterDetail, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterEditIChapterBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0189, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_6_res_0x7f0a8bd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dcx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.a = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS868S0100000_37(this, 369));
        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS868S0100000_37(this, 370));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        if (z) {
            LIZ(-1, i, chapter);
        }
    }

    public final void LIZ(int i, int i2, ChapterDetail chapterDetail) {
        if (chapterDetail != null) {
            this.a.setText(getContext().getString(R.string.__res_0x7f1111e2, Integer.valueOf(i2 + 1), chapterDetail.getDesc()));
        } else if (i == 0) {
            this.a.setText(getContext().getString(R.string.__res_0x7f1111e1));
        } else {
            this.a.setText(getContext().getString(R.string.__res_0x7f1111e4, Integer.valueOf(i)));
        }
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
        LIZ(((ArrayList) totalChapters).size(), i, chapter);
    }
}
