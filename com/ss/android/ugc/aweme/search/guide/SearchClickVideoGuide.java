package com.ss.android.ugc.aweme.search.guide;

import X.C0YWQ;
import X.C862640Xlz;
import X.C864610XpA;
import X.C867260XtR;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.search.mob.SearchVideoGuideEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchClickVideoGuide implements WeakHandler.IHandler {
    public final ViewGroup a;
    public C864610XpA<String> b;
    public View c;
    public boolean d;
    public boolean e;
    public AnimationImageView f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public C862640Xlz k;

    public final Rect LIZ() {
        return (Rect) this.h.getValue();
    }

    public SearchClickVideoGuide(ViewGroup mContainer) {
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.a = mContainer;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(525));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(526));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 980));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 979));
    }

    @Subscribe
    public final void onEvent(C867260XtR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0) {
            QmiHandler.removeMessages2((Handler) this.j.getValue(), 1);
            QmiHandler.removeMessages2((Handler) this.j.getValue(), 2);
            ((Handler) this.j.getValue()).sendEmptyMessageDelayed(2, 0L);
            C862640Xlz c862640Xlz = this.k;
            if (c862640Xlz != null) {
                String disappearWay = event.LIZIZ;
                Intrinsics.checkNotNullParameter(disappearWay, "disappearWay");
                SearchVideoGuideEvent searchVideoGuideEvent = new SearchVideoGuideEvent("search_result_guide_disappear");
                c862640Xlz.LIZ(searchVideoGuideEvent);
                searchVideoGuideEvent.LJJI("position", "search_result_page");
                searchVideoGuideEvent.LJJI("disappear_way", disappearWay);
                searchVideoGuideEvent.post();
            }
            if (EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.unregister(this);
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws Throwable {
        boolean z;
        ViewParent parent;
        long jLongValue;
        if (message != null) {
            if (message.what == 1) {
                z = true;
            } else {
                z = false;
            }
            String str = null;
            if (z) {
                Object obj = message.obj;
                if (obj instanceof Long) {
                    jLongValue = ((Number) obj).longValue();
                } else {
                    C864610XpA<String> c864610XpA = this.b;
                    if (c864610XpA != null) {
                        jLongValue = c864610XpA.LIZIZ;
                    } else {
                        jLongValue = 0;
                    }
                }
                if (!this.d) {
                    View view = this.c;
                    if (view != null) {
                        if (Intrinsics.areEqual(view.getParent(), this.a)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, this.c);
                        }
                        this.c = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d320f, this.a, false);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
                        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        this.d = true;
                        this.f = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w93);
                    }
                }
                AnimationImageView animationImageView = this.f;
                if (animationImageView != null) {
                    C864610XpA<String> c864610XpA2 = this.b;
                    if (c864610XpA2 != null) {
                        str = c864610XpA2.LIZLLL;
                    }
                    animationImageView.setAnimation(str);
                }
                AnimationImageView animationImageView2 = this.f;
                if (animationImageView2 != null) {
                    this.e = true;
                    if (jLongValue > 0) {
                        QmiHandler.removeMessages2((Handler) this.j.getValue(), 1);
                        QmiHandler.removeMessages2((Handler) this.j.getValue(), 2);
                        ((Handler) this.j.getValue()).sendEmptyMessageDelayed(2, jLongValue);
                    }
                    animationImageView2.setRepeatCount(-1);
                    animationImageView2.playAnimation();
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                C0YWQ.LIZIZ();
                C862640Xlz c862640Xlz = this.k;
                if (c862640Xlz != null) {
                    SearchVideoGuideEvent searchVideoGuideEvent = new SearchVideoGuideEvent("search_result_guide_show");
                    c862640Xlz.LIZ(searchVideoGuideEvent);
                    searchVideoGuideEvent.LJJI("position", "search_result_page");
                    searchVideoGuideEvent.post();
                    return;
                }
                return;
            }
            if (message == null || message.what != 2 || !this.e) {
                return;
            }
            AnimationImageView animationImageView3 = this.f;
            if (animationImageView3 != null) {
                animationImageView3.pauseAnimation();
            }
            View view3 = this.c;
            if (view3 != null) {
                parent = view3.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(parent, this.a)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, view3);
            }
            this.c = null;
        }
    }

    public final boolean LIZIZ(long j, long j2) {
        boolean z;
        boolean z2;
        C864610XpA<String> c864610XpA = this.b;
        if (c864610XpA != null && c864610XpA.LIZ) {
            z = true;
        } else {
            z = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, (int[]) this.g.getValue());
        LIZ().left = ((int[]) this.g.getValue())[0];
        LIZ().top = ((int[]) this.g.getValue())[1];
        LIZ().right = ((int[]) this.g.getValue())[0] + this.a.getWidth();
        LIZ().bottom = ((int[]) this.g.getValue())[1] + this.a.getHeight();
        int i = (LIZ().right - LIZ().left) * (LIZ().bottom - LIZ().top);
        int iMax = Math.max(LIZ().left, ((Rect) this.i.getValue()).left);
        int iMax2 = Math.max(LIZ().top, ((Rect) this.i.getValue()).top);
        int iMin = Math.min(LIZ().right, ((Rect) this.i.getValue()).right);
        int iMin2 = Math.min(LIZ().bottom, ((Rect) this.i.getValue()).bottom);
        if (iMax < iMin && iMax2 < iMin2 && ((iMin - iMax) * (iMin2 - iMax2)) / i > 0.8f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2 || this.e) {
            return false;
        }
        QmiHandler.removeMessages2((Handler) this.j.getValue(), 1);
        QmiHandler.removeMessages2((Handler) this.j.getValue(), 2);
        Message messageObtainMessage = ((Handler) this.j.getValue()).obtainMessage(1);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = Long.valueOf(j2);
        ((Handler) this.j.getValue()).sendMessageDelayed(messageObtainMessage, j);
        EventBusWrapper.register(this);
        return true;
    }
}
