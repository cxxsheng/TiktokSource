package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.name;

import X.AbstractC1851870yBK;
import X.AbstractC1852350yC6;
import X.C1851960yBT;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightConfigTitleRegistry implements SkylightComponentRegistry {
    public static volatile SkylightConfigTitleRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightConfigTitleRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightConfigTitleRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightConfigTitleRegistry();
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
        return new AbstractC1851870yBK<C1851960yBT>() { // from class: X.0yBJ
            public final boolean LJIIL = true;

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLI() {
                return this.LJIIL;
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                Object obj = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                }
                if (!(obj instanceof IconInfo) && !(obj instanceof OnlineListPrivacySetting)) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                Object obj;
                C1852870yCw c1852870yCw;
                BaseInfo baseInfo = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                } else {
                    obj = null;
                }
                if (obj instanceof BaseInfo) {
                    baseInfo = (BaseInfo) obj;
                }
                return new C1851960yBT(baseInfo);
            }

            @Override // X.AbstractC1851870yBK, com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
            /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
            public final void LJJZZIII(C1851960yBT state, UpdateStateFrom from) {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(from, "from");
                super.LJJZZIII(state, from);
                BaseInfo baseInfo = state.LIZ;
                if (baseInfo != null && this.LJIIIIZZ) {
                    if (baseInfo instanceof IconInfo) {
                        strLIZIZ = ((IconInfo) baseInfo).LJJ();
                    } else if (!(baseInfo instanceof OnlineListPrivacySetting)) {
                        return;
                    } else {
                        strLIZIZ = C963060b3l.LIZ().LIZIZ();
                    }
                    if (strLIZIZ != null) {
                        DuxTextView duxTextView = this.LJIIJJI;
                        if (duxTextView != null) {
                            duxTextView.setText(strLIZIZ);
                        }
                        DuxTextView duxTextView2 = this.LJIIJJI;
                        if (duxTextView2 != null) {
                            duxTextView2.setBackgroundDrawable(null);
                        }
                        C1435805cv.LIZJ(LJJLIIIIJ(), strLIZIZ);
                    }
                }
            }
        };
    }

    public SkylightConfigTitleRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LIZLLL;
        this.LIZIZ = C1852430yCE.LIZLLL;
    }
}
