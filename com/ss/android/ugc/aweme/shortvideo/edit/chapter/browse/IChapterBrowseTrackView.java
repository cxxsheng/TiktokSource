package com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse;

import X.C0XNL;
import X.C1897530zMy;
import X.C21349418a1;
import X.InterfaceC1115300f1J;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897890zNY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class IChapterBrowseTrackView extends FrameLayout implements InterfaceC1115300f1J, InterfaceC1897890zNY {
    public InterfaceC1897460zMr a;
    public InterfaceC1897500zMv b;
    public final FrameHorizontalScrollView c;
    public final C21349418a1 d;
    public boolean e;
    public final String f;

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

    @Override // X.InterfaceC1115300f1J
    public final void onPause() {
    }

    @Override // X.InterfaceC1115300f1J
    public final void onPlay() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
        LIZ(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    public final void LIZ(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        FrameHorizontalScrollView frameHorizontalScrollView = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(totalChapters, 10));
        Iterator<T> it = totalChapters.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ChapterDetail) it.next()).getTimestamp()));
        }
        frameHorizontalScrollView.LJ(arrayList);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.bro24.IChapterBrowseTrackView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_browse_IChapterBrowseTrackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LIZ(totalChapters);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LIZ(totalChapters);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IChapterBrowseTrackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C21349418a1();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0181, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jjx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (FrameHorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = "chapter_view_controller_page";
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
        if (i != 0 && i != 2) {
            return;
        }
        this.c.LIZJ(j);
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
