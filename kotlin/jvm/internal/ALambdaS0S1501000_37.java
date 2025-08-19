package kotlin.jvm.internal;

import X.C1911370zjI;
import X.C1911470zjS;
import X.C1912680zlP;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes32.dex */
public class ALambdaS0S1501000_37 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1501000_37 aLambdaS0S1501000_37) {
        ViewGroup viewGroupLIZ;
        DitoStickPlugin ditoStickPlugin = (DitoStickPlugin) aLambdaS0S1501000_37.l5;
        if (!ditoStickPlugin.f && !ditoStickPlugin.e) {
            DitoStickLayout ditoStickLayout = (DitoStickLayout) aLambdaS0S1501000_37.l2;
            View view = (View) aLambdaS0S1501000_37.l4;
            int i = aLambdaS0S1501000_37.i6;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(view.getWidth(), view.getHeight());
            layoutParams.leftMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            viewGroupLIZ = ditoStickLayout.LIZ(view, aLambdaS0S1501000_37.s0, 1, ((DitoStickPlugin) aLambdaS0S1501000_37.l5).LJ());
        } else {
            DitoStickLayout ditoStickLayout2 = (DitoStickLayout) aLambdaS0S1501000_37.l2;
            View view2 = (View) aLambdaS0S1501000_37.l4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(view2.getWidth(), view2.getHeight()));
            final String tag = aLambdaS0S1501000_37.s0;
            final DitoViewModel ditoViewModel = ((DitoStickPlugin) aLambdaS0S1501000_37.l5).LJ();
            final BaseDitoView baseDitoView = (BaseDitoView) aLambdaS0S1501000_37.l1;
            int i2 = aLambdaS0S1501000_37.i6;
            int width = ((View) aLambdaS0S1501000_37.l4).getWidth();
            ditoStickLayout2.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
            final LinearLayout linearLayout = new LinearLayout(ditoStickLayout2.getContext());
            linearLayout.setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            final Context context = ditoStickLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Dito dito = Dito.LIZ;
            final boolean enableNewStickClick = Dito.LIZJ().getEnableNewStickClick();
            final boolean z = ditoStickLayout2.e;
            LinearLayout linearLayout2 = new LinearLayout(context, baseDitoView, enableNewStickClick, z) { // from class: X.08eg
                public final BaseDitoView<?> a;
                public final boolean b;
                public final boolean c;

                @Override // android.view.ViewGroup, android.view.View
                public final boolean dispatchTouchEvent(MotionEvent ev) {
                    BaseDitoView<?> baseDitoView2;
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (this.b && (baseDitoView2 = this.a) != null) {
                        baseDitoView2.LJJIJLIJ(ev);
                    }
                    return super.dispatchTouchEvent(ev);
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
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.baseview.DitoSubStickItem", "com_bytedance_ies_ugc_aweme_dito_baseview_DitoSubStickItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i3, int i4) {
                    View view3;
                    if (this.c && (view3 = (View) SequencesKt___SequencesKt.firstOrNull(ViewGroupKt.getChildren(this))) != null && view3.getLayoutParams() != null) {
                        view3.getLayoutParams().height = view3.getMeasuredHeight();
                    }
                    super.onMeasure(i3, i4);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.a = baseDitoView;
                    this.b = enableNewStickClick;
                    this.c = z;
                }
            };
            linearLayout2.setOrientation(1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(width, -2);
            layoutParams2.leftMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
            linearLayout2.addView(view2);
            linearLayout.addView(linearLayout2);
            if (Dito.LIZJ().getEnableFixStickOrder()) {
                ditoStickLayout2.LIZIZ(linearLayout, tag, ditoViewModel);
            } else {
                ditoStickLayout2.addView(linearLayout);
            }
            if (ditoStickLayout2.e) {
                linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0zlg
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        int i11 = i10 - i8;
                        int i12 = i6 - i4;
                        if (i12 != i11 && i11 > 0 && baseDitoView != null) {
                            ditoViewModel.g.LJLJI().postValue(new C1912840zlf(linearLayout, baseDitoView, tag, i12));
                        }
                    }
                });
            }
            ditoStickLayout2.a.put(tag, new C1911470zjS(1, view2, linearLayout));
            viewGroupLIZ = linearLayout;
        }
        ((ViewGroup) aLambdaS0S1501000_37.l3).setTag("stick_temp");
        return viewGroupLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1501000_37 aLambdaS0S1501000_37) {
        ViewGroup viewGroupLIZ;
        com.bytedance.locallife.dito.plugin.DitoStickPlugin ditoStickPlugin = (com.bytedance.locallife.dito.plugin.DitoStickPlugin) aLambdaS0S1501000_37.l5;
        if (!ditoStickPlugin.f && !ditoStickPlugin.e) {
            com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayout = (com.bytedance.locallife.dito.baseview.DitoStickLayout) aLambdaS0S1501000_37.l2;
            View view = (View) aLambdaS0S1501000_37.l4;
            int i = aLambdaS0S1501000_37.i6;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(view.getWidth(), view.getHeight());
            layoutParams.leftMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            viewGroupLIZ = ditoStickLayout.LIZ(view, aLambdaS0S1501000_37.s0, 1, ((com.bytedance.locallife.dito.plugin.DitoStickPlugin) aLambdaS0S1501000_37.l5).LJI());
        } else {
            com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayout2 = (com.bytedance.locallife.dito.baseview.DitoStickLayout) aLambdaS0S1501000_37.l2;
            View view2 = (View) aLambdaS0S1501000_37.l4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(view2.getWidth(), view2.getHeight()));
            final String tag = aLambdaS0S1501000_37.s0;
            final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel = ((com.bytedance.locallife.dito.plugin.DitoStickPlugin) aLambdaS0S1501000_37.l5).LJI();
            final com.bytedance.locallife.dito.core.BaseDitoView baseDitoView = (com.bytedance.locallife.dito.core.BaseDitoView) aLambdaS0S1501000_37.l1;
            int i2 = aLambdaS0S1501000_37.i6;
            int width = ((View) aLambdaS0S1501000_37.l4).getWidth();
            ditoStickLayout2.getClass();
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
            final LinearLayout linearLayout = new LinearLayout(ditoStickLayout2.getContext());
            linearLayout.setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            final Context context = ditoStickLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
            final boolean enableNewStickClick = C1912680zlP.LJIIJ().getEnableNewStickClick();
            final boolean z = ditoStickLayout2.e;
            LinearLayout linearLayout2 = new LinearLayout(context, baseDitoView, enableNewStickClick, z) { // from class: X.08eh
                public final com.bytedance.locallife.dito.core.BaseDitoView<?> a;
                public final boolean b;
                public final boolean c;

                @Override // android.view.ViewGroup, android.view.View
                public final boolean dispatchTouchEvent(MotionEvent ev) {
                    com.bytedance.locallife.dito.core.BaseDitoView<?> baseDitoView2;
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (this.b && (baseDitoView2 = this.a) != null) {
                        baseDitoView2.LJJIIZI(ev);
                    }
                    return super.dispatchTouchEvent(ev);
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
                            CatcherTrace.reportThrowable(e, "c.b.lo.dit.baseview.DitoSubStickItem", "com_bytedance_locallife_dito_baseview_DitoSubStickItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i3, int i4) {
                    View view3;
                    if (this.c && (view3 = (View) SequencesKt___SequencesKt.firstOrNull(ViewGroupKt.getChildren(this))) != null && view3.getLayoutParams() != null) {
                        view3.getLayoutParams().height = view3.getMeasuredHeight();
                    }
                    super.onMeasure(i3, i4);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.a = baseDitoView;
                    this.b = enableNewStickClick;
                    this.c = z;
                }
            };
            linearLayout2.setOrientation(1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(width, -2);
            layoutParams2.leftMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
            linearLayout2.addView(view2);
            linearLayout.addView(linearLayout2);
            if (C1912680zlP.LJIIJ().getEnableFixStickOrder()) {
                ditoStickLayout2.LIZIZ(linearLayout, tag, ditoViewModel);
            } else {
                ditoStickLayout2.addView(linearLayout);
            }
            if (ditoStickLayout2.e) {
                linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0zli
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        int i11 = i10 - i8;
                        int i12 = i6 - i4;
                        if (i12 != i11 && i11 > 0 && baseDitoView != null) {
                            ditoViewModel.g.LJLJJI().postValue(new C1912860zlh(linearLayout, baseDitoView, tag, i12));
                        }
                    }
                });
            }
            ditoStickLayout2.a.put(tag, new C1911370zjI(1, view2, linearLayout));
            viewGroupLIZ = linearLayout;
        }
        ((ViewGroup) aLambdaS0S1501000_37.l3).setTag("stick_temp");
        return viewGroupLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1501000_37(DitoStickPlugin ditoStickPlugin, DitoStickPlugin ditoStickPlugin2, DitoStickLayout ditoStickLayout, View view, String str, BaseDitoView<?> baseDitoView, int i, ViewGroup viewGroup) {
        super(0);
        this.$t = viewGroup;
        this.l5 = ditoStickPlugin;
        this.l2 = ditoStickPlugin2;
        this.l4 = ditoStickLayout;
        this.s0 = view;
        this.l1 = str;
        this.i6 = baseDitoView;
        this.l3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1501000_37(com.bytedance.locallife.dito.plugin.DitoStickPlugin ditoStickPlugin, com.bytedance.locallife.dito.plugin.DitoStickPlugin ditoStickPlugin2, com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayout, View view, String str, com.bytedance.locallife.dito.core.BaseDitoView<?> baseDitoView, int i, ViewGroup viewGroup) {
        super(0);
        this.$t = viewGroup;
        this.l5 = ditoStickPlugin;
        this.l2 = ditoStickPlugin2;
        this.l4 = ditoStickLayout;
        this.s0 = view;
        this.l1 = str;
        this.i6 = baseDitoView;
        this.l3 = i;
    }
}
