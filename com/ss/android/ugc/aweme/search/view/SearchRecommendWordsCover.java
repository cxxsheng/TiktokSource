package com.ss.android.ugc.aweme.search.view;

import X.C0XNL;
import X.C884810Yge;
import X.InterfaceC884800Ygd;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchRecommendWordsCover extends FrameLayout {
    public final View a;
    public BlurOverlapSimpleDraweeView b;
    public View c;
    public View d;
    public final Set<View> e;
    public LinearLayout f;
    public boolean g;
    public ItemMobParam h;
    public C884810Yge i;
    public int j;
    public boolean k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC884800Ygd f12151m;

    public final InterfaceC884800Ygd getOnCloseListener() {
        return this.f12151m;
    }

    public final void LIZ() {
        setVisibility(8);
        Iterator it = ((HashSet) this.e).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(0);
        }
        ((HashSet) this.e).clear();
    }

    public final void setOnCloseListener(InterfaceC884800Ygd interfaceC884800Ygd) {
        this.f12151m = interfaceC884800Ygd;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.dispatchTouchEvent(ev);
        if (this.g) {
            return true;
        }
        if (this.c != null && ev.getY() >= r2.getTop()) {
            return true;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.SearchRecommendWordsCover", "com_ss_android_ugc_aweme_search_view_SearchRecommendWordsCover_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIsFullCover(boolean z) {
        this.g = z;
        if (!z) {
            this.l = getResources().getDrawable(R.drawable.__res_0x7f085425);
            View view = this.a;
            Intrinsics.checkNotNull(view);
            view.setBackground(this.l);
            return;
        }
        this.l = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060181));
        View view2 = this.a;
        Intrinsics.checkNotNull(view2);
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060181));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRecommendWordsCover(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new HashSet();
        View view = new View(context);
        this.a = view;
        Intrinsics.checkNotNull(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        addView(view);
    }
}
