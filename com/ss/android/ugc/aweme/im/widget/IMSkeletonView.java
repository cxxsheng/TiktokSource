package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.C2233401CMt;
import X.C2233411CMu;
import X.InterpolatorC827910WTa;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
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
import com.ss.android.ugc.aweme.im.widget.IMSkeletonView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.Reference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class IMSkeletonView extends FrameLayout {
    public View a;
    public final View b;
    public final C2233401CMt c;

    public final View getSkeletonLayout() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.a;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WOC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMSkeletonView iMSkeletonView = this.a;
                    iMSkeletonView.c.LIZ(CollectionsKt__CollectionsJVMKt.listOf(iMSkeletonView.b), null);
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2233401CMt c2233401CMt = this.c;
        c2233401CMt.LIZIZ = false;
        c2233401CMt.LIZLLL.cancel();
        for (Map.Entry entry : ((LinkedHashMap) c2233401CMt.LJ).entrySet()) {
            Reference reference = (Reference) entry.getKey();
            Drawable drawable = (Drawable) entry.getValue();
            View view = (View) reference.get();
            if (view != null) {
                view.setBackground(drawable);
            }
        }
        ((LinkedHashMap) c2233401CMt.LJ).clear();
    }

    public final void setSkeletonLayout(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (view != null) {
            addView(view);
        }
        addView(this.b);
        this.a = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.IMSkeletonView", "com_ss_android_ugc_aweme_im_widget_IMSkeletonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSkeletonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bdb, R.attr.__res_0x7f040c5e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        View view = new View(context);
        this.b = view;
        if (resourceId == 0) {
            addView(view);
        } else {
            setSkeletonLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), resourceId, this, false));
        }
        this.c = new C2233401CMt(new C2233411CMu(1000L, new InterpolatorC827910WTa(0.0d, 0.0d, 1.0d), 120));
    }
}
