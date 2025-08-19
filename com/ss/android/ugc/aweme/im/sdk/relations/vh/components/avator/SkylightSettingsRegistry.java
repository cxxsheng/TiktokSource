package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.avator;

import X.AbstractC1851770yBA;
import X.AbstractC1852350yC6;
import X.C1851980yBV;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class SkylightSettingsRegistry implements SkylightComponentRegistry {
    public static volatile SkylightSettingsRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightSettingsRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightSettingsRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightSettingsRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852440yCF getGroup() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852430yCE getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final AbstractC1852350yC6<? extends InterfaceC1852290yC0> create() {
        return new AbstractC1851770yBA<C1851980yBV>() { // from class: X.0yBB
            public final boolean LJIILJJIL = true;
            public CircleImageView LJIILL;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1851770yBA, X.AbstractC1852350yC6
            public final void LJJLIIIJJIZ() {
                super.LJJLIIIJJIZ();
                this.LJIILL = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.bed);
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                Object obj = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                }
                if ((obj instanceof OnlineListPrivacySetting) && obj != null) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                Object obj;
                C1852870yCw c1852870yCw;
                C1851980yBV c1851980yBV = new C1851980yBV();
                BaseInfo baseInfo = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                } else {
                    obj = null;
                }
                if (obj instanceof OnlineListPrivacySetting) {
                    baseInfo = (BaseInfo) obj;
                }
                c1851980yBV.LIZ = baseInfo;
                return c1851980yBV;
            }

            @Override // X.AbstractC1851770yBA, com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
            public final void LJJLIIIJILLIZJL(UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJLIIIJILLIZJL(from);
                CircleImageView circleImageView = this.LJIILL;
                if (circleImageView != null) {
                    float f = 0;
                    circleImageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            public final void LJJZZIII(C1851980yBV state, UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJZZIII(state, from);
                if (state.LIZ != null) {
                    CircleImageView circleImageView = this.LJIILL;
                    if (circleImageView != null) {
                        circleImageView.setVisibility(0);
                    }
                    CircleImageView circleImageView2 = this.LJIILL;
                    if (circleImageView2 != null) {
                        float f = 16;
                        circleImageView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    CircleImageView circleImageView3 = this.LJIILL;
                    if (circleImageView3 != null) {
                        circleImageView3.setImageResource(R.drawable.im_ic_user_active_list_privacy_setting);
                    }
                    C1435805cv.LIZJ(LJJLIIIIJ(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1145ca));
                }
            }
        };
    }

    public SkylightSettingsRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LIZJ;
        this.LIZIZ = C1852430yCE.LIZJ;
    }
}
