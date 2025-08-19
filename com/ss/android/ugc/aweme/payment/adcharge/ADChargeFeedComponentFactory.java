package com.ss.android.ugc.aweme.payment.adcharge;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1693780u4L;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ADChargeFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static ADChargeFeedComponentFactory LJJIIJ() {
        return new ADChargeFeedComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u2L] */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ADChargeFeedComponent(context, new InterfaceC1693780u4L() { // from class: X.0u2L
            @Override // X.InterfaceC1693780u4L
            public final String LJI() {
                return "";
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJII(Aweme aweme) {
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final String LJIIIZ() {
                return "";
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZ(FeedParam feedParam) {
                String eventType;
                if (feedParam != null) {
                    eventType = feedParam.getEventType();
                } else {
                    eventType = null;
                }
                return Intrinsics.areEqual(eventType, "playlet");
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZIZ(Aweme aweme) {
                if (C1692470u2E.LJ(aweme)) {
                    if (aweme == null || aweme.adChargeConfig == null) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZJ(Aweme aweme) {
                if (LIZLLL(aweme) && !C1693090u3E.LJ(aweme) && !C1693090u3E.LJIL(aweme) && !C1693090u3E.LJIJJ(aweme)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LIZLLL(Aweme aweme) {
                if (C1693080u3D.LJIILJJIL(aweme) || C1693080u3D.LJIILL(aweme) || C1692470u2E.LJ(aweme) || (aweme != null && C1693090u3E.LJIIL(aweme))) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIJJI(Aweme aweme) {
                if (LIZLLL(aweme)) {
                    if (C1693090u3E.LJ(aweme) || C1693090u3E.LJIL(aweme) || C1693090u3E.LJIJJ(aweme)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
            @Override // X.InterfaceC1693780u4L
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
                /*
                    r3 = this;
                    boolean r0 = X.C1693080u3D.LJIILL(r4)
                    r2 = 1
                    if (r0 == 0) goto L1d
                    boolean r0 = X.C1693090u3E.LJJ(r4)
                    if (r0 != 0) goto L13
                    boolean r0 = X.C1693090u3E.LJFF(r4)
                    if (r0 == 0) goto L4b
                L13:
                    r1 = 1
                L14:
                    boolean r0 = r3.LIZLLL(r4)
                    if (r0 == 0) goto L4d
                    if (r1 == 0) goto L4d
                    return r2
                L1d:
                    boolean r0 = X.C1692470u2E.LJ(r4)
                    if (r0 == 0) goto L28
                    boolean r1 = X.C1693090u3E.LJFF(r4)
                    goto L14
                L28:
                    if (r4 == 0) goto L40
                    boolean r0 = X.C1693090u3E.LJIIL(r4)
                    if (r0 != r2) goto L40
                    boolean r0 = X.C1693080u3D.LJFF(r4)
                    if (r0 == 0) goto L3b
                    boolean r1 = X.C1693080u3D.LJII(r4)
                    goto L14
                L3b:
                    boolean r1 = X.C1693090u3E.LJFF(r4)
                    goto L14
                L40:
                    boolean r0 = X.C1693080u3D.LJIILJJIL(r4)
                    if (r0 == 0) goto L4b
                    boolean r1 = X.C1693090u3E.LJIJJLI(r4)
                    goto L14
                L4b:
                    r1 = 0
                    goto L14
                L4d:
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1692540u2L.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
            @Override // X.InterfaceC1693780u4L
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
                /*
                    r3 = this;
                    boolean r0 = X.C1693080u3D.LJIILL(r4)
                    r2 = 1
                    if (r0 == 0) goto L1d
                    boolean r0 = X.C1693090u3E.LJJ(r4)
                    if (r0 != 0) goto L13
                    boolean r0 = X.C1693090u3E.LJFF(r4)
                    if (r0 == 0) goto L4b
                L13:
                    r1 = 1
                L14:
                    boolean r0 = r3.LIZLLL(r4)
                    if (r0 == 0) goto L4d
                    if (r1 != 0) goto L4d
                    return r2
                L1d:
                    boolean r0 = X.C1692470u2E.LJ(r4)
                    if (r0 == 0) goto L28
                    boolean r1 = X.C1693090u3E.LJFF(r4)
                    goto L14
                L28:
                    if (r4 == 0) goto L40
                    boolean r0 = X.C1693090u3E.LJIIL(r4)
                    if (r0 != r2) goto L40
                    boolean r0 = X.C1693080u3D.LJFF(r4)
                    if (r0 == 0) goto L3b
                    boolean r1 = X.C1693080u3D.LJII(r4)
                    goto L14
                L3b:
                    boolean r1 = X.C1693090u3E.LJFF(r4)
                    goto L14
                L40:
                    boolean r0 = X.C1693080u3D.LJIILJJIL(r4)
                    if (r0 == 0) goto L4b
                    boolean r1 = X.C1693090u3E.LJIJJLI(r4)
                    goto L14
                L4b:
                    r1 = 0
                    goto L14
                L4d:
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1692540u2L.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJFF(Aweme aweme, FeedParam feedParam) {
                if (feedParam != null && feedParam.getInspireTypeByGoldTask() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1693780u4L
            public final boolean LJIIJ(Aweme aweme, FeedParam feedParam) {
                String eventType;
                if (feedParam != null) {
                    eventType = feedParam.getEventType();
                } else {
                    eventType = null;
                }
                if (Intrinsics.areEqual(eventType, "playlet")) {
                    return C1693080u3D.LJIILL(aweme);
                }
                if (!C1693090u3E.LJJ(aweme)) {
                    return true;
                }
                return false;
            }
        });
    }
}
