package com.ss.android.ugc.aweme.search.components.media.normal;

import X.C03WS;
import X.C0XNL;
import X.C433901fi;
import X.C871260Xzt;
import X.C871270Xzu;
import X.C871280Xzv;
import X.C871290Xzw;
import X.C872770Y5o;
import X.InterfaceC1312030k8c;
import X.InterfaceC871300Xzx;
import X.InterfaceC872790Y5q;
import Y.ATListenerS627S0100000_21;
import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchTouchActionView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchTouchActionView extends FrameLayout implements WeakHandler.IHandler {
    public MotionEvent a;
    public MotionEvent b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public C871260Xzt g;
    public final C03WS h;
    public final C871280Xzv i;
    public final Lazy j;

    public final InterfaceC1312030k8c getOnLongPressAwemeListener() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    private final List<InterfaceC871300Xzx> getMActionListenerList() {
        return (List) this.d.getValue();
    }

    private final DiggLayout getMDiggLayout() {
        return (DiggLayout) this.f.getValue();
    }

    private final LongPressLayout getMLongPressLayout() {
        return (LongPressLayout) this.e.getValue();
    }

    public final WeakHandler getMHandler() {
        return (WeakHandler) this.j.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final void LIZ(InterfaceC871300Xzx... listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        for (InterfaceC871300Xzx interfaceC871300Xzx : listeners) {
            getMActionListenerList().add(interfaceC871300Xzx);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.med.nor.SearchTouchActionView", "com_ss_android_ugc_aweme_search_components_media_normal_SearchTouchActionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C871270Xzu c871270Xzu) {
        Context context;
        ImageView imageView;
        if (this.g == null) {
            C871260Xzt c871260Xzt = new C871260Xzt(getMDiggLayout());
            this.g = c871260Xzt;
            LIZ(c871260Xzt);
        }
        C871260Xzt c871260Xzt2 = this.g;
        if (c871260Xzt2 != null) {
            c871260Xzt2.LIZIZ = c871270Xzu;
            C03WS diggAwemeListener = this.h;
            Intrinsics.checkNotNullParameter(diggAwemeListener, "diggAwemeListener");
            C871270Xzu c871270Xzu2 = c871260Xzt2.LIZIZ;
            if (c871270Xzu2 != null && (context = c871270Xzu2.LIZ) != null) {
                TextView textView = c871270Xzu2.LJ;
                if (C433901fi.LIZIZ(c871270Xzu2.LIZJ)) {
                    textView = new TextView(context);
                }
                C871270Xzu c871270Xzu3 = c871260Xzt2.LIZIZ;
                Aweme aweme = null;
                if (c871270Xzu3 != null) {
                    imageView = c871270Xzu3.LIZLLL;
                } else {
                    imageView = null;
                }
                C872770Y5o c872770Y5o = new C872770Y5o(context, imageView, textView, diggAwemeListener, false);
                c871260Xzt2.LIZJ = c872770Y5o;
                C871270Xzu c871270Xzu4 = c871260Xzt2.LIZIZ;
                if (c871270Xzu4 != null) {
                    aweme = c871270Xzu4.LIZIZ;
                }
                c872770Y5o.LIZIZ(aweme);
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C871290Xzw c871290Xzw;
        Object obj = null;
        if (message != null) {
            obj = message.obj;
        }
        if ((obj instanceof C871290Xzw) && (c871290Xzw = (C871290Xzw) obj) != null) {
            View view = c871290Xzw.LIZ;
            float f = c871290Xzw.LIZIZ;
            float f2 = c871290Xzw.LIZJ;
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Iterator<T> it = getMActionListenerList().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC871300Xzx) it.next()).LIZIZ(view);
                        }
                        return;
                    }
                    return;
                }
                Iterator<T> it2 = getMActionListenerList().iterator();
                while (it2.hasNext()) {
                    ((InterfaceC871300Xzx) it2.next()).LIZJ(f, f2, view);
                }
                return;
            }
            LIZJ(f, f2, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.03WS] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Xzv, X.0k8c] */
    public SearchTouchActionView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(499));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 931));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 929));
        this.h = new InterfaceC872790Y5q() { // from class: X.03WS
            @Override // X.InterfaceC872790Y5q
            public final void LJJJZ(long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ String LLILLL() {
                return null;
            }

            @Override // X.InterfaceC872790Y5q
            public final void LLLLIL(String str, int i, long j, Aweme aweme) {
                EventBusWrapper.post(new Object(str, i, j, aweme) { // from class: X.03WR
                    public final Aweme LIZ;
                    public final int LIZIZ;
                    public final String LIZJ;
                    public final long LIZLLL;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C03WR)) {
                            return false;
                        }
                        C03WR c03wr = (C03WR) obj;
                        return Intrinsics.areEqual(this.LIZ, c03wr.LIZ) && this.LIZIZ == c03wr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c03wr.LIZJ) && this.LIZLLL == c03wr.LIZLLL;
                    }

                    public final int hashCode() {
                        Aweme aweme2 = this.LIZ;
                        int iHashCode = (((aweme2 == null ? 0 : aweme2.hashCode()) * 31) + this.LIZIZ) * 31;
                        String str2 = this.LIZJ;
                        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                        long j2 = this.LIZLLL;
                        return iHashCode2 + ((int) (j2 ^ (j2 >>> 32)));
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DiggEvent(aweme=");
                        sb.append(this.LIZ);
                        sb.append(", diggType=");
                        sb.append(this.LIZIZ);
                        sb.append(", enterMethod=");
                        sb.append(this.LIZJ);
                        sb.append(", duration=");
                        sb.append(this.LIZLLL);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = aweme;
                        this.LIZIZ = i;
                        this.LIZJ = str;
                        this.LIZLLL = j;
                    }
                });
            }

            @Override // X.InterfaceC872790Y5q
            public final void P(Aweme aweme, int i, String str, long j, Map map) {
                LLLLIL(str, i, j, aweme);
            }
        };
        ATListenerS627S0100000_21 aTListenerS627S0100000_21 = new ATListenerS627S0100000_21(this, 5);
        ?? r4 = new InterfaceC1312030k8c() { // from class: X.0Xzv
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                QmiHandler.removeMessages2(this.LIZ.getMHandler(), 0);
                QmiHandler.removeMessages2(this.LIZ.getMHandler(), 1);
                Message messageObtainMessage = this.LIZ.getMHandler().obtainMessage(2);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.obj = new C871290Xzw(this.LIZ, f, f2);
                this.LIZ.getMHandler().sendMessage(messageObtainMessage);
            }
        };
        this.i = r4;
        View.AccessibilityDelegate accessibilityDelegate = new View.AccessibilityDelegate() { // from class: X.0Y0M
            public boolean LIZ;

            @Override // android.view.View.AccessibilityDelegate
            public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                SearchTouchActionView searchTouchActionView;
                MotionEvent motionEvent;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                if (!this.LIZ && event.getContentDescription() != null) {
                    this.LIZIZ.getClass();
                    event.setContentDescription(event.getContentDescription());
                    this.LIZIZ.setContentDescription(event.getContentDescription());
                    this.LIZ = true;
                }
                if (event.getContentDescription() != null && (motionEvent = (searchTouchActionView = this.LIZIZ).a) != null && event.getEventType() == 1) {
                    searchTouchActionView.LIZJ(motionEvent.getX(), motionEvent.getY(), searchTouchActionView);
                }
                return super.dispatchPopulateAccessibilityEvent(host, event);
            }
        };
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 930));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f93, this, true);
        LongPressLayout mLongPressLayout = getMLongPressLayout();
        if (mLongPressLayout != null) {
            mLongPressLayout.setTapListener(aTListenerS627S0100000_21);
        }
        LongPressLayout mLongPressLayout2 = getMLongPressLayout();
        if (mLongPressLayout2 != 0) {
            mLongPressLayout2.setListener(r4);
        }
        setAccessibilityDelegate(accessibilityDelegate);
    }

    public final void LIZJ(float f, float f2, View view) {
        if (h.LIZ()) {
            Iterator<T> it = getMActionListenerList().iterator();
            while (it.hasNext()) {
                ((InterfaceC871300Xzx) it.next()).LIZ(view);
            }
        }
    }
}
