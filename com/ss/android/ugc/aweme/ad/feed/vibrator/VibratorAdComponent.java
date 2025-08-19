package com.ss.android.ugc.aweme.ad.feed.vibrator;

import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1828710xZy;
import X.C193I;
import X.C19779812Kj;
import X.C951810alc;
import X.InterfaceC1572150quA;
import X.InterfaceC942810aX6;
import X.InterfaceC944310aZW;
import Y.AObjectS173S0100000_36;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VibratorAdComponent extends BaseAdFeedComponent {
    public final Lazy<C1828710xZy> A;
    public int B;
    public String C;
    public boolean D;
    public final AObjectS173S0100000_36 E;
    public final AObjectS173S0100000_36 F;
    public final AObjectS173S0100000_36 G;
    public final AObjectS173S0100000_36 H;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.VIBRATOR_AD;
    }

    public static long LJJLIIIJJIZ() {
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            return interfaceC1572150quALIZ.LIZJ();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.B = 0;
        LJJLIIIJL().LIZ();
    }

    public final C1828710xZy LJJLIIIJL() {
        return this.A.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C951810alc> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        super.LJJJJL();
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA4 = adFeedPlayerVM.l) != null) {
            c1673830tYA4.removeObserver(this.E);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = this.d;
        if (adFeedPlayerVM2 != null && (c1673830tYA3 = adFeedPlayerVM2.i) != null) {
            c1673830tYA3.removeObserver(this.F);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
            c1673830tYA2.removeObserver(this.G);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null) {
            c1673830tYA.removeObserver(this.H);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent.LJJIJLIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        LJJLIIIJLJLI(str, false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJ(String str) {
        if (!Intrinsics.areEqual(this.C, str)) {
            return;
        }
        this.B = 2;
        LJJLIIIJL().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        if (!Intrinsics.areEqual(this.C, str)) {
            return;
        }
        this.B = 1;
        LJJLIIJ(LJJLIIIJJIZ(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VibratorAdComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 145));
        this.C = "";
        this.E = new AObjectS173S0100000_36(this, 10);
        this.F = new AObjectS173S0100000_36(this, 11);
        this.G = new AObjectS173S0100000_36(this, 9);
        this.H = new AObjectS173S0100000_36(this, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJLLLLLLLZ(com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent r10) {
        /*
            java.lang.String r6 = "othershow"
            X.146D r0 = r10.a
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
            r9 = 0
            if (r3 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L17
            java.lang.String r7 = r0.getCreativeIdStr()
            if (r7 != 0) goto L19
        L17:
            java.lang.String r7 = ""
        L19:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r4 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            java.lang.String r5 = "draw_ad"
            if (r0 == 0) goto L50
            java.lang.String r8 = r0.getLogExtra()
            java.lang.Long r0 = r0.getGroupId()
            if (r0 == 0) goto L2f
            java.lang.String r9 = r0.toString()
        L2f:
            r10 = 0
            X.12Zc r2 = r4.LIZ(r5, r6, r7, r8, r9, r10)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "additional_ads"
            r2.LIZLLL(r0, r1)
            if (r3 == 0) goto L4e
            boolean r0 = r3.isAd()
        L41:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_ads"
            r2.LIZJ(r1, r0)
            r2.LJIIIZ()
            return
        L4e:
            r0 = 0
            goto L41
        L50:
            r8 = r9
            goto L2f
        L52:
            r0 = r9
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent.LJJLIIIJLLLLLLLZ(com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent):void");
    }

    public final void LJJLIIIJLJLI(String str, boolean z) {
        long jLJJLIIIJJIZ;
        if (str == null) {
            str = "";
        }
        this.C = str;
        this.B = 1;
        if (z) {
            jLJJLIIIJJIZ = 0;
        } else {
            jLJJLIIIJJIZ = LJJLIIIJJIZ();
        }
        LJJLIIJ(jLJJLIIIJJIZ, false);
        LJJLIIIJLLLLLLLZ(this);
    }

    public final void LJJLIIJ(long j, boolean z) {
        AwemeSplashInfo awemeSplashInfoLIZJ;
        if (z) {
            LJJLIIIJL().LIZJ(j);
            LJJLIIIJL().LIZLLL();
            return;
        }
        ComponentCallbacks2 topActivity = ActivityStack.getTopActivity();
        Aweme aweme = this.a.getAweme();
        if (topActivity instanceof InterfaceC942810aX6) {
            ((InterfaceC942810aX6) topActivity).g1();
            return;
        }
        AwemeSplashInfo awemeSplashInfoLIZJ2 = C193I.LIZJ(aweme);
        if (awemeSplashInfoLIZJ2 != null && !TextUtils.isEmpty(awemeSplashInfoLIZJ2.getAwesomeSplashId()) && ((awemeSplashInfoLIZJ = C193I.LIZJ(aweme)) == null || !awemeSplashInfoLIZJ.isShown())) {
            return;
        }
        LJJLIIIJL().LIZJ(j);
        LJJLIIIJL().LIZLLL();
    }
}
