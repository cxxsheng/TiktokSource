package com.ss.android.ugc.aweme.feed.ui;

import X.C1BH2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntrySinglePanelEditExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2LongClickFrameLayout extends FrameLayout {
    public float a;
    public float b;
    public Function2<? super Float, ? super Float, Unit> c;
    public Function0<Unit> d;
    public Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> e;
    public C1BH2 f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public boolean k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f10085m;
    public View.OnTouchListener n;

    public final void setDragAfterLongPressListener(Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    public final void setLongPressListener(Function2<? super Float, ? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public final void setLongPressReleaseListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void setOnTouchListenerInDrag(C1BH2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    public final void setTouchListener(View.OnTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g && (C2RecommendNewEntryLongPressDragExp.LIZJ() || C2RecommendEntrySinglePanelEditExp.LIZ())) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2LongClickFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1.0f;
        this.b = -1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.0B7h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC287180B7h.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC287180B7h viewOnLongClickListenerC287180B7h, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC287180B7h.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.C2LongClickFrameLayout$1", "com_ss_android_ugc_aweme_feed_ui_C2LongClickFrameLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC287180B7h.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("x: ");
                sb2.append(viewOnLongClickListenerC287180B7h.a.a);
                sb2.append(", y: ");
                sb2.append(viewOnLongClickListenerC287180B7h.a.b);
                Log.d("C2LongClickFrameLayout", StringBuilderCache.release(sb2));
                viewOnLongClickListenerC287180B7h.a.setHapticFeedbackEnabled(false);
                C2LongClickFrameLayout c2LongClickFrameLayout = viewOnLongClickListenerC287180B7h.a;
                c2LongClickFrameLayout.g = true;
                Function2<? super Float, ? super Float, Unit> function2 = c2LongClickFrameLayout.c;
                if (function2 != null) {
                    function2.invoke(Float.valueOf(c2LongClickFrameLayout.a), Float.valueOf(viewOnLongClickListenerC287180B7h.a.b));
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        this.i = -1.0f;
        this.j = -1.0f;
        this.l = -1.0f;
        this.f10085m = -1.0f;
    }
}
