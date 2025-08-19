package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage;

import X.C972830bJW;
import X.C987810bhg;
import X.C995440btz;
import X.C995480bu3;
import X.C998170byO;
import X.C998180byP;
import X.InterfaceC1178070geY;
import X.InterfaceC998200byR;
import android.app.Activity;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySubpageMobHelper implements InterfaceC1178070geY {
    public final NearbyPageType LIZ;
    public final NearbyOpenSubPageStruct LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    @Override // X.InterfaceC1178070geY
    public final void LIZ() {
    }

    @Override // X.InterfaceC1178070geY
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1178070geY
    public final void onResume() {
    }

    @Override // X.InterfaceC1178070geY
    public final NearbyOpenSubPageStruct LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZLLL() {
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        if (C987810bhg.LIZ(this.LIZ) != null) {
            NearbyHalfDialogMobHelper.LJFF(this.LIZ);
        }
    }

    public final C998180byP LJI() {
        return (C998180byP) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1178070geY
    public final void LJFF() {
        if (this.LJ) {
            return;
        }
        C995440btz c995440btzLIZ = C995480bu3.LIZ(0, new ALambdaS907S0100000_23(this, 100));
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZ);
        if (nearbyHalfDialogMobHelperLIZ != null) {
            NearbyHalfDialogMobHelper.LJI(nearbyHalfDialogMobHelperLIZ, c995440btzLIZ, null, null, null, null, false, 126);
        }
        this.LJ = true;
    }

    @Override // X.InterfaceC1178070geY
    public final void onClose() {
        if (this.LJFF) {
            return;
        }
        C998180byP c998180byPLJI = LJI();
        c998180byPLJI.getClass();
        InterfaceC998200byR interfaceC998200byR = C998170byO.LIZ.get(c998180byPLJI.LIZ);
        if (interfaceC998200byR == null || !interfaceC998200byR.hasData()) {
            LJI().LIZ("default", "close_type", false);
        }
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZ);
        if (nearbyHalfDialogMobHelperLIZ != null) {
            nearbyHalfDialogMobHelperLIZ.LJII();
        }
        C998170byO.LIZLLL("nearby_subpage");
        this.LJFF = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    @Override // X.InterfaceC1178070geY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreated() {
        /*
            r6 = this;
            boolean r0 = r6.LIZLLL
            if (r0 == 0) goto L5
            return
        L5:
            X.0byP r4 = r6.LJI()
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r6.LIZIZ
            r5 = 0
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.getHighlightId()
        L12:
            java.lang.String r1 = X.C547560LSt.LJFF(r0)
            java.lang.String r0 = "attach_view_id"
            r3 = 0
            r4.LIZ(r1, r0, r3)
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r6.LIZIZ
            if (r0 == 0) goto L64
            com.bytedance.locallife.aweme.groupon.struct.ArrowStyleConfigStruct r0 = r0.getArrowStyleConfig()
            if (r0 == 0) goto L64
            java.lang.Integer r1 = r0.getArrowStyle()
        L2a:
            r0 = -1
            int r0 = X.C547560LSt.LIZIZ(r0, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "arrow_style"
            r4.LIZ(r1, r0, r3)
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r6.LIZIZ
            if (r0 == 0) goto L68
            java.util.Map r0 = r0.getTrackParams()
            if (r0 == 0) goto L68
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L4a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r4.LIZ(r0, r1, r3)
            goto L4a
        L64:
            r1 = r5
            goto L2a
        L66:
            r0 = r5
            goto L12
        L68:
            java.lang.String r1 = "half_type"
            java.lang.String r0 = "subpage"
            r2 = 1
            r4.LIZ(r0, r1, r2)
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r6.LIZIZ
            if (r0 == 0) goto Lb3
            java.lang.String r1 = r0.getSubPageURL()
            if (r1 == 0) goto Lb3
            java.lang.String r0 = ":[/]+([a-zA-Z0-9/]+)[?]"
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            java.util.regex.Matcher r1 = r0.matcher(r1)
            boolean r0 = r1.find()
            if (r0 == 0) goto Lb3
            java.lang.String r0 = r1.group(r2)
        L8e:
            java.lang.String r1 = X.C547560LSt.LJFF(r0)
            java.lang.String r0 = "path"
            r4.LIZ(r1, r0, r3)
            com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r0 = r6.LIZIZ
            if (r0 == 0) goto La3
            int r0 = r0.getStyle()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        La3:
            int r0 = X.C547560LSt.LIZIZ(r3, r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "style"
            r4.LIZ(r1, r0, r3)
            r6.LIZLLL = r2
            return
        Lb3:
            r0 = r5
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbySubpageMobHelper.onCreated():void");
    }

    @Override // X.InterfaceC1178070geY
    public final boolean LIZIZ(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return false;
    }

    public NearbySubpageMobHelper(NearbyOpenSubPageStruct nearbyOpenSubPageStruct, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = nearbyOpenSubPageStruct;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(88));
    }

    @Override // X.InterfaceC1178070geY
    public final void LIZJ(TriggerCloseHalfType triggerType, boolean z) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (triggerType == TriggerCloseHalfType.CLICK_CLOSE) {
            if (z) {
                LJI().LIZ("full_close_btn", "close_type", false);
                return;
            } else {
                LJI().LIZ(triggerType.getDescription(), "close_type", false);
                return;
            }
        }
        LJI().LIZ(triggerType.getDescription(), "close_type", false);
    }
}
