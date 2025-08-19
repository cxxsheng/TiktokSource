package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright;

import X.AbstractC1852350yC6;
import X.C1851940yBR;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightConfigLowerRightViewRegistry implements SkylightComponentRegistry {
    public static volatile SkylightConfigLowerRightViewRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightConfigLowerRightViewRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightConfigLowerRightViewRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightConfigLowerRightViewRegistry();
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
        return new SkylightVHComponent<C1851940yBR>() { // from class: X.0yAy
            public final boolean LJIIJJI = true;
            public ImageView LJIIL;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIIJJI;
            }

            @Override // X.AbstractC1852350yC6
            public final void LJJLIIIJJIZ() {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.m_b_res_0x7f0a58e7);
                this.LJIIL = imageView;
                if (imageView != null) {
                    imageView.setBackgroundResource(R.drawable.im_bg_session_list_user_avatar_icon);
                }
                String str = C1720520ulT.LIZ;
                C1720520ulT.LIZJ(this.LJIIL);
                C1720520ulT.LJ(4.0f, this.LJIIL);
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            public final void LJJZZI(int i) {
                if (i == 2) {
                    IMExtKt.LJIIL(UnitUtils.dp2px(14.5d), this.LJIIL);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
            public final void LJJLIIIJILLIZJL(UpdateStateFrom from) {
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJLIIIJILLIZJL(from);
                ImageView imageView = this.LJIIL;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                Object obj = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                }
                if ((obj instanceof IconInfo) && obj != null) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                Object obj;
                C1852870yCw c1852870yCw;
                C1851940yBR c1851940yBR = new C1851940yBR();
                IconInfo iconInfo = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                } else {
                    obj = null;
                }
                if (obj instanceof IconInfo) {
                    iconInfo = (IconInfo) obj;
                }
                c1851940yBR.LIZ = iconInfo;
                return c1851940yBR;
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x016b  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x01bf  */
            @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJZZIII(X.C1851940yBR r10, com.ss.android.ugc.aweme.vh.UpdateStateFrom r11) {
                /*
                    Method dump skipped, instructions count: 462
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1851650yAy.LJJZZIII(X.0yBR, com.ss.android.ugc.aweme.vh.UpdateStateFrom):void");
            }
        };
    }

    public SkylightConfigLowerRightViewRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJ;
        this.LIZIZ = C1852430yCE.LIZJ;
    }
}
