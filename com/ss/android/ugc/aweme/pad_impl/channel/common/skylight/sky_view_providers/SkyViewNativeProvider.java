package com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.sky_view_providers;

import X.C10D0;
import X.C19251410Dd;
import X.C1ER5;
import X.C831450Wcm;
import X.InterfaceC1659530tB6;
import X.InterfaceC19251610Df;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.BaseSkyView;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightOpenMethod;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class SkyViewNativeProvider implements SkyViewProvider {
    public final C19251410Dd a;
    public View b;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final boolean IQ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void WR(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final String fz() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void gF(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void qN() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void vg(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void yo(View view, String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider, X.InterfaceC994480bsR
    public final String f1() {
        return this.a.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final String CR() {
        String strInvoke;
        Function0<String> function0 = this.a.LJ;
        if (function0 == null || (strInvoke = function0.invoke()) == null) {
            return "";
        }
        return strInvoke;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void jT() {
        KeyEvent.Callback callback = this.b;
        if (callback != null) {
            if (callback instanceof InterfaceC19251610Df) {
                C831450Wcm.LIZJ(PadGameSkyLightOpenMethod.MANUAL_CLICK);
                ((InterfaceC19251610Df) callback).a2();
            }
            if (callback instanceof BaseSkyView) {
                if (Intrinsics.areEqual(this.a.LJFF, "homepage_pad_kids")) {
                    C10D0.LIZIZ(false);
                }
                if (Intrinsics.areEqual(this.a.LJFF, "homepage_pad_game")) {
                    C831450Wcm.LIZJ(PadGameSkyLightOpenMethod.MANUAL_CLICK);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final boolean kJ() {
        boolean z;
        KeyEvent.Callback callback = this.b;
        if (callback != null && (((callback instanceof InterfaceC19251610Df) && ((InterfaceC19251610Df) callback).J2()) || ((callback instanceof BaseSkyView) && ((BaseSkyView) callback).isSkyEnterShouldShow()))) {
            z = true;
        } else {
            z = false;
        }
        if (this.a.LJI && z) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Ln(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public SkyViewNativeProvider(C19251410Dd skyLightConfig) {
        Intrinsics.checkNotNullParameter(skyLightConfig, "skyLightConfig");
        this.a = skyLightConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJ(View view) {
        if (view instanceof InterfaceC19251610Df) {
            InterfaceC19251610Df interfaceC19251610Df = (InterfaceC19251610Df) view;
            if (!interfaceC19251610Df.d3()) {
                interfaceC19251610Df.refreshData();
            } else {
                interfaceC19251610Df.u(false);
            }
        }
        if (view instanceof BaseSkyView) {
            BaseSkyView baseSkyView = (BaseSkyView) view;
            if (!baseSkyView.isRefreshFromInit()) {
                baseSkyView.refreshData();
            } else {
                baseSkyView.setRefreshFromInit(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable KQ(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.10Dd r0 = r5.a
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L3b
            X.0qhh r1 = new X.AbstractC1564410qhg() { // from class: X.0qhh
                static {
                    /*
                        X.0qhh r0 = new X.0qhh
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0qhh) X.0qhh.LJFF X.0qhh
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1564420qhh.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        java.lang.String r0 = "aweme_pad_resource_channel"
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1564420qhh.<init>():void");
                }
            }
            boolean r0 = r1.LJ()
            if (r0 == 0) goto L3b
            X.10Dd r0 = r5.a     // Catch: java.lang.Exception -> L20
            java.lang.String r0 = r0.LIZLLL     // Catch: java.lang.Exception -> L20
            android.graphics.drawable.Drawable r1 = r1.LIZJ(r0)     // Catch: java.lang.Exception -> L20
            goto L3c
        L20:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pad.cha1.com.sky.sky6.sky10"
            java.lang.String r2 = "gtopba"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "get gecko resource error : "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "SkyViewNativeProvider"
            X.C109X.LIZIZ(r0, r1)
        L3b:
            r1 = 0
        L3c:
            if (r1 != 0) goto L5c
            X.10Dd r0 = r5.a
            java.lang.String r1 = r0.LJFF
            java.lang.String r0 = "homepage_pad_kids"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5d
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            java.lang.String r0 = "#0F0F0F"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.setColor(r0)
        L5c:
            return r1
        L5d:
            X.10Dd r0 = r5.a
            int r0 = r0.LIZJ
            android.graphics.drawable.Drawable r1 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.sky_view_providers.SkyViewNativeProvider.KQ(android.content.Context):android.graphics.drawable.Drawable");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Gf(C1ER5 controller, View view) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Ot(View view, List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJ(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void II(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view2 = this.b;
        if (view2 != null) {
            if (view2 instanceof InterfaceC19251610Df) {
                C831450Wcm.LIZIZ();
            }
            if (view2 instanceof BaseSkyView) {
                if (Intrinsics.areEqual(this.a.LJFF, "homepage_pad_kids")) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_kids");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "mobSkylightClose", "()V", "0");
                }
                if (Intrinsics.areEqual(this.a.LJFF, "homepage_pad_game")) {
                    C831450Wcm.LIZIZ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final View ec(Context context, InterfaceC1659530tB6 feedContext) throws NoSuchMethodException, SecurityException {
        View viewNewInstance;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Class<? extends View> cls = this.a.LJII;
        View view = null;
        if (cls != null) {
            boolean z = false;
            Constructor<? extends View> constructor = cls.getConstructor(Context.class, AttributeSet.class);
            if (constructor != null && (viewNewInstance = constructor.newInstance(context, null)) != null) {
                Pair<Integer, Integer> pair = this.a.LJIIIIZZ;
                if (pair != null) {
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (pair.getFirst().intValue() > 0) {
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, pair.getFirst().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        z = true;
                    }
                    if (pair.getSecond().intValue() > 0) {
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, pair.getSecond().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else if (z) {
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewNewInstance, layoutParams);
                }
                view = viewNewInstance;
            }
        }
        this.b = view;
        return view;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void CO(Context context, String str, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
