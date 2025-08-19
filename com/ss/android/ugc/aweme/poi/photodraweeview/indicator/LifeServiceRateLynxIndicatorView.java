package com.ss.android.ugc.aweme.poi.photodraweeview.indicator;

import X.C0XNL;
import X.C790550Ut0;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifeServiceRateLynxIndicatorView extends ConstraintLayout implements IIndicatorView {
    public String a;
    public int b;
    public int c;
    public String d;
    public String e;
    public C790550Ut0 f;
    public final View g;
    public DmtTextView h;
    public View i;
    public BulletContainerView j;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final String getLynxUrl() {
        return this.d;
    }

    public final C790550Ut0 getPerfMonitor() {
        return this.f;
    }

    public final int getPosition() {
        return this.c;
    }

    public final String getRateId() {
        return this.a;
    }

    public final String getRawData() {
        return this.e;
    }

    public final int getSize() {
        return this.b;
    }

    public final void D1() {
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.g;
        BulletContainerView bulletContainerView = null;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgd);
        } else {
            dmtTextView = null;
        }
        this.h = dmtTextView;
        View view2 = this.g;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xz__res_0x7f0a9c9d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(-1);
            String str = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.c + 1), Integer.valueOf(this.b)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView2.setText(str);
            dmtTextView2.setTextSize(12.0f);
            dmtTextView2.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(342)));
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(54)));
        }
        View view4 = this.g;
        if (view4 != null) {
            bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b_p_res_0x7f0a12b7);
        }
        this.j = bulletContainerView;
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    public final void setLynxUrl(String str) {
        this.d = str;
    }

    public final void setPerfMonitor(C790550Ut0 c790550Ut0) {
        this.f = c790550Ut0;
    }

    public final void setPosition(int i) {
        this.c = i;
    }

    public final void setRateId(String str) {
        this.a = str;
    }

    public final void setRawData(String str) {
        this.e = str;
    }

    public final void setSize(int i) {
        this.b = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifeServiceRateLynxIndicatorView(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) throws JSONException {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        E1("close");
        BulletContainerView bulletContainerView = this.j;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        C790550Ut0 c790550Ut0;
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
        if (i != 0 || (c790550Ut0 = this.f) == null) {
            return;
        }
        c790550Ut0.LIZ("animation_start");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.LifeServiceRateLynxIndicatorView", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_LifeServiceRateLynxIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(String str) throws JSONException {
        BulletContainerView bulletContainerView = this.j;
        if (bulletContainerView != null && bulletContainerView.isLoadSuccess()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_from", "native_rate_preview_picture");
            String str2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("rate_id", str2);
            jSONObject.put("action_type", str);
            jSONObject.put("index", this.c);
            EventCenter.enqueueEvent(new Event("poi_photo_detail_operation_rate", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        String str;
        BulletContainerView bulletContainerView;
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
        if (i != 0) {
            return;
        }
        C790550Ut0 c790550Ut0 = this.f;
        if (c790550Ut0 != null) {
            c790550Ut0.LIZ("animation_end");
        }
        C790550Ut0 c790550Ut02 = this.f;
        if (c790550Ut02 != null) {
            c790550Ut02.LIZIZ();
        }
        String str2 = this.d;
        if (str2 == null || str2.length() == 0 || (str = this.e) == null || str.length() == 0 || (bulletContainerView = this.j) == null) {
            return;
        }
        Uri uri = Uri.parse(this.d);
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        String bid = bulletContainerView.getBid();
        Intrinsics.checkNotNull(uri);
        BulletContext orCreateContext = companion.getOrCreateContext(bid, uri, null, false, null);
        ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = this.e;
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("raw_data", str3);
        bulletContainerView.loadUri(uri, null, orCreateContext, iCubeServiceCreateICubeServicebyMonsterPlugin.getContextProviderFactory(linkedHashMap), null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifeServiceRateLynxIndicatorView(Context context, int i) {
        this(context, (Object) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeServiceRateLynxIndicatorView(Context context, Object obj) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d21a6, this);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) throws JSONException {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            String str = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.b)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView.setText(str);
        }
        if (z) {
            E1("slide");
        }
    }
}
