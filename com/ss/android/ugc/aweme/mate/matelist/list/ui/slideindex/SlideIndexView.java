package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C370730EYq;
import X.C370820EYz;
import X.C372560EcN;
import X.InterfaceC379540End;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class SlideIndexView extends LinearLayout {
    public final CoroutineScope a;
    public final MutableStateFlow<List<C370820EYz>> b;
    public List<C370820EYz> c;
    public final MutableStateFlow<C370730EYq> d;
    public Function1<? super C370820EYz, Unit> e;
    public C370820EYz f;

    public MutableStateFlow<C370730EYq> getCurrentIndexEntryFlow() {
        return this.d;
    }

    public MutableStateFlow<List<C370820EYz>> getSlideIndexEntryFlow() {
        return this.b;
    }

    public final void setOnTouchStateChange(Function1<? super C370820EYz, Unit> touchChange) {
        Intrinsics.checkNotNullParameter(touchChange, "touchChange");
        this.e = touchChange;
    }

    public final C370820EYz LIZIZ(MotionEvent motionEvent) {
        if (motionEvent != null) {
            float y = motionEvent.getY();
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                int childCount2 = (getChildCount() - i) - 1;
                if (y >= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount2).getTop()) {
                    Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount2).getTag();
                    if (!(tag instanceof C370820EYz)) {
                        return null;
                    }
                    return (C370820EYz) tag;
                }
            }
        }
        return null;
    }

    public final void LIZ(List<C370820EYz> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (C370820EYz c370820EYz : list) {
            InterfaceC379540End interfaceC379540End = c370820EYz.LIZIZ;
            if (interfaceC379540End != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZIZ = interfaceC379540End.LIZIZ(context, new LinearLayout.LayoutParams(-2, -2));
                if (viewLIZIZ != null) {
                    viewLIZIZ.setTag(c370820EYz);
                    addView(viewLIZIZ);
                }
            }
            InterfaceC379540End interfaceC379540End2 = c370820EYz.LIZIZ;
            if (interfaceC379540End2 != null) {
                interfaceC379540End2.LIZJ(Intrinsics.areEqual(this.f, c370820EYz));
            }
        }
        if (getChildCount() == 1 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
        }
        this.c = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            r12 = this;
            r5 = 1
            if (r13 == 0) goto L5a
            int r0 = r13.getAction()
            if (r0 != 0) goto L5f
            r0 = 1
        La:
            r7 = 0
            if (r0 == 0) goto L25
            X.0EYz r1 = r12.LIZIZ(r13)
            if (r1 == 0) goto L25
            kotlinx.coroutines.CoroutineScope r6 = r12.a
            com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$dealTouchDown$1 r9 = new com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$dealTouchDown$1
            r9.<init>(r12, r1, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function1<? super X.0EYz, kotlin.Unit> r0 = r12.e
            r0.invoke(r1)
        L25:
            if (r13 == 0) goto L5a
            int r1 = r13.getAction()
            r0 = 2
            if (r1 != r0) goto L48
            X.0EYz r1 = r12.LIZIZ(r13)
            if (r1 == 0) goto L46
            kotlinx.coroutines.CoroutineScope r6 = r12.a
            com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$dealTouchMove$1 r9 = new com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$dealTouchMove$1
            r9.<init>(r12, r1, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function1<? super X.0EYz, kotlin.Unit> r0 = r12.e
            r0.invoke(r1)
        L46:
            if (r13 == 0) goto L5a
        L48:
            int r1 = r13.getAction()
            r0 = 3
            if (r1 == r0) goto L55
            int r0 = r13.getAction()
            if (r0 != r5) goto L5a
        L55:
            kotlin.jvm.functions.Function1<? super X.0EYz, kotlin.Unit> r0 = r12.e
            r0.invoke(r7)
        L5a:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto L85
            goto L61
        L5f:
            r0 = 0
            goto La
        L61:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)     // Catch: java.lang.Exception -> L78
            defpackage.v2.LIZJ(r5, r13, r12)     // Catch: java.lang.Exception -> L78
            return r5
        L78:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.mat1.mat32.lis.ui.slideindex.SlideIndexView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_mate_matelist_list_ui_slideindex_SlideIndexView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L84:
            return r5
        L85:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideIndexView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        CoroutineScope coroutineScopeLIZ = C372560EcN.LIZ(null, "SlideIndexView");
        this.a = coroutineScopeLIZ;
        this.b = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = StateFlowKt.MutableStateFlow(null);
        this.e = AFLambdaS360S0000000_8.get$arr$(273);
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeLIZ, null, null, new SlideIndexView$observeCurrentSourceListFlow$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeLIZ, null, null, new SlideIndexView$observeCurrentEntityListFlow$1(this, null), 3, null);
        setClickable(true);
    }
}
