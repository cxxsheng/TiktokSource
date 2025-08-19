package com.bytedance.locallife.poi.newdetail.component.feed.coi;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiCoiDynamicInfoView extends ConstraintLayout {
    public final View a;
    public final PoiCoiDynamicView b;
    public final PoiCoiDynamicView c;
    public final DuxTextView d;
    public final PoiCoiDynamicView e;
    public final View f;
    public final PoiCoiDynamicView g;
    public final PoiCoiDynamicView h;
    public final boolean i;
    public final boolean j;
    public boolean k;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicInfoView", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setItemsLongClickListener(final Function1<? super View, Unit> function1) {
        final PoiCoiDynamicView name = this.b;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(name, new View.OnLongClickListener() { // from class: X.051D
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051D.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051D c051d, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicInfoView$setItemLongClickListener$1", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicInfoView$setItemLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(name);
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        final PoiCoiDynamicView tags = this.c;
        Intrinsics.checkNotNullExpressionValue(tags, "tags");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(tags, new View.OnLongClickListener() { // from class: X.051D
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051D.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051D c051d, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicInfoView$setItemLongClickListener$1", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicInfoView$setItemLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(tags);
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        final PoiCoiDynamicView rank = this.e;
        Intrinsics.checkNotNullExpressionValue(rank, "rank");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(rank, new View.OnLongClickListener() { // from class: X.051D
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051D.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051D c051d, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicInfoView$setItemLongClickListener$1", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicInfoView$setItemLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(rank);
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        final PoiCoiDynamicView spu = this.g;
        Intrinsics.checkNotNullExpressionValue(spu, "spu");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(spu, new View.OnLongClickListener() { // from class: X.051D
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051D.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051D c051d, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicInfoView$setItemLongClickListener$1", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicInfoView$setItemLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(spu);
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        final PoiCoiDynamicView rating = this.h;
        Intrinsics.checkNotNullExpressionValue(rating, "rating");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(rating, new View.OnLongClickListener() { // from class: X.051D
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051D.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051D c051d, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiDynamicInfoView$setItemLongClickListener$1", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiDynamicInfoView$setItemLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(rating);
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiCoiDynamicInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCoiDynamicInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2d07, this);
        this.a = viewInflate;
        float fDip2Px = UIUtils.dip2Px(context, 6.0f);
        float fDip2Px2 = UIUtils.dip2Px(context, 10.0f);
        this.b = (PoiCoiDynamicView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt6);
        PoiCoiDynamicView poiCoiDynamicView = (PoiCoiDynamicView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt__res_0x7f0a8247);
        this.c = poiCoiDynamicView;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt3);
        this.d = duxTextView;
        PoiCoiDynamicView poiCoiDynamicView2 = (PoiCoiDynamicView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt7);
        this.e = poiCoiDynamicView2;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt4);
        this.g = (PoiCoiDynamicView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt9);
        this.h = (PoiCoiDynamicView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tt8);
        this.i = true;
        this.j = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409c3, R.attr.__res_0x7f0409da, R.attr.__res_0x7f0409dd, R.attr.__res_0x7f0409e9, R.attr.__res_0x7f0409ea});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…le.PoiCoiDynamicInfoView)");
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(4, fDip2Px);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(1, fDip2Px);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(0, fDip2Px2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.i = z;
        this.j = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup.LayoutParams layoutParams = poiCoiDynamicView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = dimension;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiCoiDynamicView, marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = dimension;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams2);
        ViewGroup.LayoutParams layoutParams3 = poiCoiDynamicView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams3.topMargin = dimension2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiCoiDynamicView2, marginLayoutParams3);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.LJI(R.id.tt4, dimension3);
        constraintSet.applyTo(this);
        requestLayout();
        duxTextView.setVisibility(z ? 0 : 8);
    }
}
