package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track;

import X.AbstractC1071370dsS;
import X.C03TP;
import X.C1072130dtg;
import X.C1072200dtn;
import X.C867503Kk;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class SequencePresenter extends AbstractC1071370dsS {
    public final Lazy h = CommonUtilsKt.LJJIIZ(AFLambdaS297S0000000_1.get$arr$(54));
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, BalanceExecutionNormalLow.ID), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        final Aweme awemeLJJIJLIJ = LJJIJLIJ();
        final String aid = awemeLJJIJLIJ.getAid();
        if (aid != null && aid.length() != 0) {
            final String eventType = LJJIJL().getEventType();
            if (eventType == null) {
                eventType = "";
            }
            final C03TP c03tp = new C03TP("", 0L, 0L, MapsKt__MapsKt.emptyMap(), 0, "", MapsKt__MapsKt.emptyMap());
            c03tp.LJIIL(aid);
            C1072130dtg<PlayStateEvent> c1072130dtg = ((C1072200dtn) this.i.getValue()).b;
            ChainLifecycleOwner owner = getOwner();
            ALambdaS52S1000000_1 aLambdaS52S1000000_1 = new ALambdaS52S1000000_1(aid, 2);
            C867503Kk c867503Kk = new C867503Kk(new Function1<PlayStateEvent, Unit>() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SequencePresenter$collectSource$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent r8) {
                    /*
                        r7 = this;
                        com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent r8 = (com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent) r8
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r2 = r8.LIZIZ
                        int r1 = r2.hashCode()
                        r0 = -702473442(0xffffffffd6211b1e, float:-4.428446E13)
                        if (r1 == r0) goto L9c
                        r0 = -79130618(0xfffffffffb489006, float:-1.0413805E36)
                        if (r1 == r0) goto L93
                        r0 = -47290403(0xfffffffffd2e67dd, float:-1.448906E37)
                        if (r1 != r0) goto L4a
                        java.lang.String r0 = "pause_play"
                        boolean r0 = r2.equals(r0)
                        if (r0 == 0) goto L4a
                        X.03TP r0 = r2
                        long r1 = r0.LJII()
                        r5 = 0
                        int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                        java.lang.String r4 = "SequencePresenter: onPausePlay with aid="
                        if (r0 > 0) goto L4d
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r4)
                        java.lang.String r0 = r4
                        r1.append(r0)
                        java.lang.String r0 = ", startPlayTime error, return"
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
                    L4a:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L4d:
                        com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SequencePresenter r0 = r3
                        r0.getClass()
                        long r2 = java.lang.System.currentTimeMillis()
                        X.03TP r0 = r2
                        long r0 = r0.LJII()
                        long r2 = r2 - r0
                        int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                        if (r0 > 0) goto L7a
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r4)
                        java.lang.String r0 = r4
                        r1.append(r0)
                        java.lang.String r0 = ", playTime <= 0"
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
                        goto L4a
                    L7a:
                        X.03TP r0 = r2
                        r0.LJIILIIL(r2)
                        com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SequencePresenter r0 = r3
                        kotlin.Lazy r0 = r0.h
                        java.lang.Object r3 = r0.getValue()
                        X.03Ta r3 = (X.InterfaceC889903Ta) r3
                        java.lang.String r2 = r5
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6
                        X.03TP r0 = r2
                        r3.LJFF(r2, r1, r0)
                        goto L4a
                    L93:
                        java.lang.String r0 = "resume_play"
                        boolean r0 = r2.equals(r0)
                        if (r0 != 0) goto La4
                        goto L4a
                    L9c:
                        java.lang.String r0 = "first_frame"
                        boolean r0 = r2.equals(r0)
                        if (r0 == 0) goto L4a
                    La4:
                        X.03TP r2 = r2
                        com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SequencePresenter r0 = r3
                        r0.getClass()
                        long r0 = java.lang.System.currentTimeMillis()
                        r2.LJIILJJIL(r0)
                        goto L4a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SequencePresenter$collectSource$2.invoke(java.lang.Object):java.lang.Object");
                }
            });
            c1072130dtg.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            c1072130dtg.LIZ(owner, c867503Kk, true, aLambdaS52S1000000_1);
        }
    }
}
