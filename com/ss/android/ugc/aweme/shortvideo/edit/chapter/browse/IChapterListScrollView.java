package com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse;

import X.C0XNL;
import X.C1115310f1K;
import X.C1897450zMq;
import X.C1897530zMy;
import X.InterfaceC1897080zMF;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897890zNY;
import X.InterfaceC548100LUv;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterListScrollView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterExperiment;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class IChapterListScrollView extends ScrollView implements InterfaceC1897890zNY {
    public ChapterMob a;
    public InterfaceC1897080zMF b;
    public InterfaceC548100LUv c;
    public InterfaceC1897460zMr d;
    public InterfaceC1897500zMv e;
    public final C1897450zMq f;
    public final LinearLayout g;
    public final LayoutInflater h;
    public final Map<ChapterDetail, View> i;
    public ChapterDetail j;

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChapterUnselect  current = ");
        sb.append(this.j);
        C1115310f1K.LIZ("ChapterListScrollView", StringBuilderCache.release(sb));
        ChapterDetail chapterDetail = this.j;
        if (chapterDetail != null) {
            View view = (View) ((LinkedHashMap) this.i).get(chapterDetail);
            if (view != null) {
                view.setSelected(false);
            }
            View view2 = (View) ((LinkedHashMap) this.i).get(this.j);
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mxa)) != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            this.j = null;
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setSelectChapter(int i) {
        final ChapterDetail chapterDetailLJIIZILJ;
        InterfaceC1897500zMv interfaceC1897500zMv = this.e;
        if (interfaceC1897500zMv != null) {
            interfaceC1897500zMv.LJFF(i);
        }
        InterfaceC1897500zMv interfaceC1897500zMv2 = this.e;
        if (interfaceC1897500zMv2 != null && (chapterDetailLJIIZILJ = interfaceC1897500zMv2.LJIIZILJ()) != null) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable(this) { // from class: X.0Lbu
                public CallbackRunnable _d_p;
                public final /* synthetic */ IChapterListScrollView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1897460zMr interfaceC1897460zMr = this.b.d;
                    if (interfaceC1897460zMr != null) {
                        interfaceC1897460zMr.LJII(2, chapterDetailLJIIZILJ.getTimestamp());
                    }
                    this.b.LIZ(chapterDetailLJIIZILJ);
                }
            }, 10L);
        }
    }

    private final void setEditIconVisible(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (z) {
            if (SmartChapterExperiment.LIZ()) {
                View view = (View) ((LinkedHashMap) this.i).get(this.j);
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxa)) != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    return;
                }
                return;
            }
            return;
        }
        View view2 = (View) ((LinkedHashMap) this.i).get(this.j);
        if (view2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mxa)) == null) {
            return;
        }
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.bro24.IChapterListScrollView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_browse_IChapterListScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ChapterDetail chapterDetail) {
        if (Intrinsics.areEqual(chapterDetail, this.j)) {
            return;
        }
        ChapterDetail chapterDetail2 = this.j;
        if (chapterDetail2 != null) {
            View view = (View) ((LinkedHashMap) this.i).get(chapterDetail2);
            if (view != null) {
                view.setSelected(false);
            }
            setEditIconVisible(false);
        }
        View view2 = (View) ((LinkedHashMap) this.i).get(chapterDetail);
        if (view2 != null) {
            this.j = chapterDetail;
            view2.setSelected(true);
            setEditIconVisible(true);
            smoothScrollTo(0, (view2.getTop() - (getHeight() / 2)) + view2.getHeight());
        }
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
    public IChapterListScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C1897450zMq(this);
        LinearLayout linearLayout = new LinearLayout(context);
        this.g = linearLayout;
        this.i = new LinkedHashMap();
        linearLayout.setOrientation(1);
        if (!SmartChapterExperiment.LIZ()) {
            linearLayout.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        linearLayout.setClipToPadding(false);
        addView(linearLayout, -1, -2);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.h = layoutInflaterFrom;
        linearLayout.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: X.0zMo
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewAdded(View parent, View child) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(child, "child");
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewRemoved(View parent, View child) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(child, "child");
                C1897450zMq c1897450zMq = this.a.f;
                if (((LinkedList) c1897450zMq.LIZIZ).size() < c1897450zMq.LIZ) {
                    ((LinkedList) c1897450zMq.LIZIZ).offer(child);
                }
            }
        });
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        TextView textView;
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        InterfaceC548100LUv interfaceC548100LUv = this.c;
        if (interfaceC548100LUv != null) {
            interfaceC548100LUv.GO();
        }
        View view = (View) ((LinkedHashMap) this.i).get(chapter);
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dc2)) != null) {
            textView.setText(chapter.getDesc());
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
        LIZ(chapter);
    }
}
