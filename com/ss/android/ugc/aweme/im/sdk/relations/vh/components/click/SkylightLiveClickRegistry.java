package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.click;

import X.AbstractC1852350yC6;
import X.C1851790yBC;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightLiveClickRegistry implements SkylightComponentRegistry {
    public static volatile SkylightLiveClickRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightLiveClickRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightLiveClickRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightLiveClickRegistry();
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
        return new C1851790yBC() { // from class: X.0yB5
            @Override // X.C1851790yBC, X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                return new C1852040yBb(c0bii);
            }

            @Override // X.C1851790yBC
            public final C1852040yBb LJLI(C0BII c0bii) {
                return new C1852040yBb(c0bii);
            }

            @Override // X.C1851790yBC, X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                Object obj = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                }
                if ((obj instanceof LiveInfo) && obj != null) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
            @Override // X.AbstractC1851610yAu, X.AbstractC1852350yC6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJLIIIJLJLI(X.C0BII r18) {
                /*
                    r17 = this;
                    r3 = r18
                    boolean r0 = r3 instanceof X.C1852870yCw
                    r1 = 0
                    if (r0 == 0) goto Ld3
                    r0 = r3
                    X.0yCw r0 = (X.C1852870yCw) r0
                    if (r0 == 0) goto Ld3
                    java.lang.Object r11 = r0.LIZJ
                Le:
                    boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo
                    if (r0 == 0) goto Ld0
                    com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r11 = (com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo) r11
                L14:
                    boolean r1 = com.ss.android.ugc.aweme.im.abtest.IMFixFetchUserANRSetting.LIZ()
                    java.lang.String r0 = "SkylightLiveClickComponent-onClick"
                    if (r1 == 0) goto Lbf
                    if (r11 == 0) goto Lcd
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r11.LJIIJJI(r0)
                    if (r0 == 0) goto Lcd
                    boolean r14 = r0.isEnterprise()
                L28:
                    java.lang.Integer r0 = com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment.LIZ()
                    r1 = r17
                    if (r0 == 0) goto L37
                    int r2 = r0.intValue()
                    r0 = 2
                    if (r2 == r0) goto L43
                L37:
                    java.lang.Integer r0 = com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment.LIZ()
                    if (r0 == 0) goto Ld6
                    int r0 = r0.intValue()
                    if (r0 != 0) goto Ld6
                L43:
                    X.0yAO r0 = com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.Companion
                    r0.getClass()
                    com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse r0 = com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.recommendUserResponse
                    java.lang.String r16 = ""
                    if (r0 == 0) goto L5a
                    com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r0.getLogPb()
                    if (r0 == 0) goto L5a
                    java.lang.String r15 = r0.getImprId()
                    if (r15 != 0) goto L5c
                L5a:
                    r15 = r16
                L5c:
                    X.0B7U r0 = r1.LJIILIIL
                    if (r0 == 0) goto L97
                    java.util.List r2 = r0.LLJLILLLLZIIL()
                    if (r2 == 0) goto L97
                    boolean r0 = r2.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L97
                    java.lang.String r3 = ","
                    r4 = 0
                    r6 = 0
                    r9 = 62
                    r5 = r4
                    r7 = r4
                    r8 = r4
                    r10 = r4
                    java.lang.String r3 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
                    if (r3 == 0) goto L97
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 91
                    r2.append(r0)
                    r2.append(r3)
                    r0 = 93
                    r2.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    if (r0 == 0) goto L97
                    r16 = r0
                L97:
                    android.view.View r0 = r1.LJJLIIIIJ()
                    android.content.Context r12 = r0.getContext()
                    java.lang.String r0 = "getContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
                    int r0 = r1.LJJLIIIJ()
                    java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
                    X.C1850580y9F.LIZ(r11, r12, r13, r14, r15, r16)
                    if (r11 == 0) goto Lbe
                    java.lang.Class<X.0yBF> r0 = X.InterfaceC1851820yBF.class
                    X.0mTK r0 = r1.LJJJZ(r0)
                    X.0yBF r0 = (X.InterfaceC1851820yBF) r0
                    if (r0 == 0) goto Lbe
                    r0.LJJJJI(r11)
                Lbe:
                    return
                Lbf:
                    if (r11 == 0) goto Lcd
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r11.LJIIJ(r0)
                    if (r0 == 0) goto Lcd
                    boolean r14 = r0.isEnterprise()
                    goto L28
                Lcd:
                    r14 = 0
                    goto L28
                Ld0:
                    r11 = r1
                    goto L14
                Ld3:
                    r11 = r1
                    goto Le
                Ld6:
                    super.LJJLIIIJLJLI(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1851720yB5.LJJLIIIJLJLI(X.0BII):void");
            }
        };
    }

    public SkylightLiveClickRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJI;
        this.LIZIZ = C1852430yCE.LJFF;
    }
}
