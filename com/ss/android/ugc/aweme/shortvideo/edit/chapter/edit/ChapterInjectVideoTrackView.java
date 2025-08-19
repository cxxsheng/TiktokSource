package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C0XNL;
import X.C1115310f1K;
import X.C1878750ysg;
import X.C1897530zMy;
import X.C21349418a1;
import X.InterfaceC1115300f1J;
import X.InterfaceC1881150ywY;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897540zMz;
import X.InterfaceC1897890zNY;
import Y.ATListenerS643S0100000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public final class ChapterInjectVideoTrackView extends LinearLayout implements InterfaceC1115300f1J, InterfaceC1897890zNY, InterfaceC1897540zMz {
    public final FrameHorizontalScrollView a;
    public InterfaceC1897460zMr b;
    public InterfaceC1897500zMv c;
    public final C21349418a1 d;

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
        LIZIZ(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC1897540zMz
    public final void m8() {
        this.a.LIZLLL();
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    @Override // X.InterfaceC1897540zMz
    public final void l8(ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        this.a.LIZLLL();
    }

    public final void LIZIZ(List<? extends ChapterDetail> list) {
        FrameHorizontalScrollView frameHorizontalScrollView = this.a;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterInjectVideoTrackView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterInjectVideoTrackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ObjectContainer diContainer) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        final InterfaceC1897460zMr interfaceC1897460zMr = (InterfaceC1897460zMr) diContainer.LJII(null, InterfaceC1897460zMr.class);
        final InterfaceC1897500zMv interfaceC1897500zMv = (InterfaceC1897500zMv) diContainer.LJII(null, InterfaceC1897500zMv.class);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new ATListenerS643S0100000_37(interfaceC1897460zMr, 4));
        this.a.setFrameScrollListener(new InterfaceC1881150ywY() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectVideoTrackView$initInjectAware$2
            @Override // X.InterfaceC1881150ywY
            public final void LIZ() {
                if (interfaceC1897460zMr.isPlaying()) {
                    return;
                }
                interfaceC1897460zMr.LJII(3, this.a.getCurTimePosition());
            }

            @Override // X.InterfaceC1881150ywY
            public final void LIZIZ() {
                float pxPerMs;
                C1115310f1K.LIZ("ChapterEditVideoTrackView", "onScrollIdle");
                long jLIZLLL = interfaceC1897500zMv.LIZLLL(this.a.getCurTimePosition());
                if (jLIZLLL != -1 && jLIZLLL != this.a.getCurTimePosition()) {
                    FrameHorizontalScrollView frameHorizontalScrollView = this.a;
                    float f = jLIZLLL;
                    C1878750ysg c1878750ysg = frameHorizontalScrollView.d;
                    if (c1878750ysg != null) {
                        pxPerMs = c1878750ysg.getPxPerMs();
                    } else {
                        pxPerMs = 0.0f;
                    }
                    int i = (int) (f * pxPerMs);
                    if (frameHorizontalScrollView.getScrollX() != i) {
                        frameHorizontalScrollView.i = false;
                        frameHorizontalScrollView.smoothScrollTo(i, 0);
                    }
                    interfaceC1897460zMr.LJII(3, jLIZLLL);
                    ChapterInjectVideoTrackView chapterInjectVideoTrackView = this;
                    chapterInjectVideoTrackView.d.LIZ(chapterInjectVideoTrackView.getContext());
                }
                CreativeMonitorExperiment.LJII("chapter_rectangle_edit", new ALambdaS921S0100000_37(interfaceC1897500zMv, 459));
            }
        });
        if (this.b == null || r7.getVideoWidth() / r7.getVideoHeight() > 1.7777778f) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        this.a.LIZIZ(interfaceC1897460zMr.LJIIIIZZ(), iRoundToInt, new VideoFrameCache(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new Size(iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
        LIZIZ(interfaceC1897500zMv.LJIIIZ());
        interfaceC1897460zMr.LIZJ(this);
        interfaceC1897500zMv.LIZIZ(this);
        this.b = interfaceC1897460zMr;
        this.c = interfaceC1897500zMv;
        if (SmartChapterAsyncV2Experiment.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ddb);
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LIZIZ(totalChapters);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LIZIZ(totalChapters);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterInjectVideoTrackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C21349418a1();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d018f, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jjx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (FrameHorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1115300f1J
    public final void LLJJIJIIJIL(int i, long j, long j2) {
        if (i != 0 && i != 2 && i != 4) {
            return;
        }
        this.a.LIZJ(j);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        List<ChapterDetail> listLJIIIZ;
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        InterfaceC1897500zMv interfaceC1897500zMv = this.c;
        if (interfaceC1897500zMv != null && (listLJIIIZ = interfaceC1897500zMv.LJIIIZ()) != null) {
            LIZIZ(listLJIIIZ);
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
