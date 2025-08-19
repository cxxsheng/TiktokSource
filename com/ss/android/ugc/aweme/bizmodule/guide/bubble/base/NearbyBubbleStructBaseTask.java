package com.ss.android.ugc.aweme.bizmodule.guide.bubble.base;

import X.C1003980c7l;
import X.C1004100c7x;
import X.C1004730c8y;
import X.C1004810c96;
import X.C1021840caZ;
import X.C112J;
import X.C1D5G;
import X.C2401111IsM;
import X.C972830bJW;
import X.C979750bUg;
import X.C983070ba2;
import X.InterfaceC1021830caY;
import X.InterfaceC1676750tcs;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.basic.utils.BubbleClickAnalyzeMobHelper;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyDotCacheManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleUploadImpressionScene;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class NearbyBubbleStructBaseTask extends NearbyBaseBubbleTask implements ViewPager.OnPageChangeListener {
    public NearbyBubbleStruct d;
    public WeakReference<InterfaceC1676750tcs> e;

    public void LJIILIIL() {
    }

    public String LJIILJJIL() {
        return "";
    }

    public int LJIILL() {
        return 0;
    }

    public abstract boolean LJIJ(FragmentActivity fragmentActivity);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final int LJFF() {
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null) {
            return nearbyBubbleStruct.getAttributeSafety();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final int LJII() {
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null) {
            return nearbyBubbleStruct.getTypeSafety();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final NearbyGeneralBubbleStruct LJIIIIZZ() {
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null) {
            return nearbyBubbleStruct.nearbyGeneralBubbleStruct;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final NearbyPageType LJIIIZ() {
        NearbyPageType nearbyPageTypeLIZJ;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct == null || (nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct) == null || (nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType()))) == null) {
            nearbyPageTypeLIZJ = NearbyPageType.TAB_NEARBY;
        }
        return C979750bUg.LJFF(nearbyPageTypeLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final String LJI() {
        String bubbleText;
        String str;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        String bubbleText2;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2;
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct2 = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null) {
            bubbleText = nearbyGeneralBubbleStruct2.getBubbleText();
        } else {
            bubbleText = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(bubbleText)) {
            NearbyBubbleStruct nearbyBubbleStruct2 = this.d;
            if (nearbyBubbleStruct2 == null || (nearbyGeneralBubbleStruct = nearbyBubbleStruct2.nearbyGeneralBubbleStruct) == null || (bubbleText2 = nearbyGeneralBubbleStruct.getBubbleText()) == null) {
                return "";
            }
            return bubbleText2;
        }
        NearbyBubbleStruct nearbyBubbleStruct3 = this.d;
        if (nearbyBubbleStruct3 == null || (str = nearbyBubbleStruct3.nearbyTabBubbleText) == null) {
            return "";
        }
        return str;
    }

    public final int LJIILLIIL() {
        Integer dotStyle;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null) {
            dotStyle = nearbyGeneralBubbleStruct.getDotStyle();
        } else {
            dotStyle = null;
        }
        int value = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
        if (dotStyle != null && dotStyle.intValue() == value) {
            return 1;
        }
        int value2 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
        if (dotStyle != null && dotStyle.intValue() == value2) {
            return 2;
        }
        return 0;
    }

    public final void LJIIZILJ() {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJIIIIZZ = LJIIIIZZ();
        NearbyPageType pageType = LJIIIZ();
        boolean z = !this.b;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (z) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LIZLLL(nearbyGeneralBubbleStructLJIIIIZZ);
        }
        if (nearbyGeneralBubbleStructLJIIIIZZ != null && nearbyGeneralBubbleStructLJIIIIZZ.getRebootRecoverDot() == 1) {
            NearbyDotCacheManager.LIZIZ(pageType, nearbyGeneralBubbleStructLJIIIIZZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask, X.AbstractC19821912aE
    public final void dismiss() {
        InterfaceC1676750tcs interfaceC1676750tcs;
        super.dismiss();
        WeakReference<InterfaceC1676750tcs> weakReference = this.e;
        if (weakReference != null && (interfaceC1676750tcs = weakReference.get()) != null) {
            interfaceC1676750tcs.removeOnPageChangeListener(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss Pop view with (");
        sb.append(LJII());
        sb.append(')');
        CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        FragmentActivity fragmentActivityLIZJ;
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJIIIIZZ = LJIIIIZZ();
        if (nearbyGeneralBubbleStructLJIIIIZZ != null && nearbyGeneralBubbleStructLJIIIIZZ.getBubbleShowOutClick() == 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video change to dismiss pop view with (");
        sb.append(LJII());
        sb.append(')');
        CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
        C112J c112j = this.c;
        if (c112j != null && (fragmentActivityLIZJ = c112j.LIZJ()) != null) {
            PopViewManager.LJIIIIZZ(fragmentActivityLIZJ, new String[]{"close_from"}, AFLambdaS321S0000000_23.get$arr$(380));
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1(C1004810c96.LIZIZ(LJIIIZ()));
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public void LJIIL(C112J context) {
        boolean z;
        boolean z2;
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        String bubbleId;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.d == null) {
            return;
        }
        Context contextLIZLLL = context.LIZLLL();
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJIIIIZZ = LJIIIIZZ();
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        int iLJII = LJII();
        if (LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (LJFF() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1004730c8y.LIZLLL(contextLIZLLL, nearbyGeneralBubbleStructLJIIIIZZ, nearbyBubbleStruct, iLJII, z, z2, LJIIIZ());
        NearbyBubbleStruct nearbyBubbleStruct2 = this.d;
        if (nearbyBubbleStruct2 != null) {
            int typeSafety = nearbyBubbleStruct2.getTypeSafety();
            Keva keva = C1003980c7l.LIZ;
            C1003980c7l.LJIILLIIL(typeSafety, LJIIIZ());
            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(LJIIIZ());
            if (nearbyTabDotInfoLJIIIZ != null) {
                NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                int value = NearbyDotRemoveEvent.NEW_BUBBLE.getValue();
                NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                NearbyPageType nearbyPageTypeLJIIIZ = LJIIIZ();
                nearbyGeneralDotManager.getClass();
                NearbyGeneralDotManager.LIZLLL(value, nearbyPageTypeLJIIIZ, nearbyGeneralBubble2);
                NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                NearbyGeneralBubbleStruct nearbyGeneralBubble3 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                if (nearbyGeneralBubble3 != null) {
                    bubbleId = nearbyGeneralBubble3.getBubbleId();
                } else {
                    bubbleId = null;
                }
                NearbyGeneralBubbleManager.LIZIZ(bubbleId);
                NearbyGeneralBubbleStruct nearbyGeneralBubble4 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                if (nearbyGeneralBubble4 != null) {
                    numValueOf = Integer.valueOf(nearbyGeneralBubble4.getUploadImpressionScene());
                } else {
                    numValueOf = null;
                }
                int value2 = NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    NearbyGeneralBubbleManager.LJIJI(nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble());
                }
            }
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            NearbyPageType nearbyPageTypeLJIIIZ2 = LJIIIZ();
            if (nearbyTabDotInfoLJIIIZ != null) {
                nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            } else {
                nearbyGeneralBubble = null;
            }
            C1021840caZ.LIZJ(nearbyPageTypeLJIIIZ2, nearbyGeneralBubble, this.b, NearbyDotRemoveEvent.NEW_BUBBLE.getValue());
            C1003980c7l.LJ(LJIIIZ());
            C2401111IsM.LIZIZ.LJJJJLL(LJI(), LJIILJJIL(), nearbyBubbleStruct2, LJIIIIZZ(), LJIIIZ());
            LJIIJ(null, true);
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LIZ(LJIIIZ(), "bubble_show");
        }
        Object obj = C983070ba2.LIZ;
        C983070ba2.LJFF(LJII());
        C972830bJW<BubbleClickAnalyzeMobHelper> c972830bJW = BubbleClickAnalyzeMobHelper.LJ;
        BubbleClickAnalyzeMobHelper bubbleClickAnalyzeMobHelperLIZ = C1004100c7x.LIZ(LJIIIZ());
        if (bubbleClickAnalyzeMobHelperLIZ != null) {
            int iLJII2 = LJII();
            NearbyBubbleStruct nearbyBubbleStruct3 = this.d;
            bubbleClickAnalyzeMobHelperLIZ.LIZIZ = System.currentTimeMillis();
            bubbleClickAnalyzeMobHelperLIZ.LIZJ = iLJII2;
            bubbleClickAnalyzeMobHelperLIZ.LIZLLL = nearbyBubbleStruct3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f7  */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0c9K] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0c9Z, com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask$showPopView$bubbleListener$1] */
    @Override // X.InterfaceC19820312Zy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showPopView(final X.C112J r35, X.C856600XcF r36) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask.showPopView(X.112J, X.0XcF):void");
    }
}
