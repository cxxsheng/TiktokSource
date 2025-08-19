package com.ss.android.ugc.aweme.im.share.postscriptpanel;

import X.AbstractC1844090xym;
import X.C1034450cuu;
import X.C1066630dko;
import X.C1846430y2Y;
import X.C1846600y2p;
import X.C1847230y3q;
import X.C225900nG;
import X.InterfaceC1090110eMg;
import X.ViewTreeObserverOnGlobalLayoutListenerC2283031EHq;
import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.abtest.IMSharePanelEmojiLeakSetting;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMSharePostscriptComponentV2 implements InterfaceC1090110eMg {
    public final C1846430y2Y LIZ;
    public C1034450cuu LIZIZ;
    public IMSharePostscriptPanelV2 LIZJ;
    public boolean LIZLLL;
    public Boolean LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC1090110eMg
    public final void LIZJ() {
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = this.LIZJ;
        if (iMSharePostscriptPanelV2 != null) {
            iMSharePostscriptPanelV2.L1();
        }
    }

    @Override // X.InterfaceC1090110eMg
    public final boolean onBackPressed() {
        C1034450cuu c1034450cuu = this.LIZIZ;
        if (c1034450cuu == null || !c1034450cuu.d) {
            return false;
        }
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = this.LIZJ;
        if (iMSharePostscriptPanelV2 != null) {
            IMSharePostscriptPanelV2.D1(iMSharePostscriptPanelV2);
        }
        return true;
    }

    @Override // X.InterfaceC1090110eMg
    public final void onDestroy() {
        ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = this.LIZJ;
        if (iMSharePostscriptPanelV2 != null) {
            if (((Number) IMSharePanelEmojiLeakSetting.LIZ.getValue()).intValue() == 1 && (shareEmojiPanelComponent = iMSharePostscriptPanelV2.j) != null) {
                shareEmojiPanelComponent.onDestroy();
            }
            C1847230y3q c1847230y3q = iMSharePostscriptPanelV2.k;
            if (c1847230y3q != null && C225900nG.LIZ && (viewTreeObserverOnGlobalLayoutListenerC2283031EHq = c1847230y3q.LIZJ) != null) {
                viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZIZ();
            }
        }
    }

    @Override // X.InterfaceC1090110eMg
    public final void LIZ() {
        Boolean boolValueOf;
        List<IMContact> listZk1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOutSideClick onclick imm is active is keyboard show ");
        C1034450cuu c1034450cuu = this.LIZIZ;
        if (c1034450cuu != null) {
            boolValueOf = Boolean.valueOf(c1034450cuu.d);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        CrashlyticsWrapper.log("IMSharePostscriptComponent", StringBuilderCache.release(sb));
        C1034450cuu c1034450cuu2 = this.LIZIZ;
        if (c1034450cuu2 != null && (listZk1 = c1034450cuu2.Zk1()) != null && listZk1.size() == 0) {
            AbstractC1844090xym abstractC1844090xym = this.LIZ.LJIIIZ;
            if (abstractC1844090xym != null) {
                abstractC1844090xym.LIZLLL();
                return;
            }
            return;
        }
        C1034450cuu c1034450cuu3 = this.LIZIZ;
        if (c1034450cuu3 != null && c1034450cuu3.d) {
            IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = this.LIZJ;
            if (iMSharePostscriptPanelV2 == null) {
                return;
            }
            IMSharePostscriptPanelV2.D1(iMSharePostscriptPanelV2);
            return;
        }
        CrashlyticsWrapper.log("IMSharePostscriptComponent", "outSideClickState value true removeAllSelectedContacts");
        C1034450cuu c1034450cuu4 = this.LIZIZ;
        if (c1034450cuu4 == null) {
            return;
        }
        c1034450cuu4.bl1();
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 1281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptComponentV2.LJ():void");
    }

    @Override // X.InterfaceC1090110eMg
    public final void LIZLLL(int i) {
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = this.LIZJ;
        if (iMSharePostscriptPanelV2 != null) {
            iMSharePostscriptPanelV2.setSendAndCreateButtonBottomMargin(i);
        }
    }

    @Override // X.InterfaceC1090110eMg
    public final void LIZIZ(View rootView) {
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2 = this.LIZJ;
        if (iMSharePostscriptPanelV2 != null && (shareEmojiPanelComponent = iMSharePostscriptPanelV2.j) != null) {
            C1846600y2p.LIZ(shareEmojiPanelComponent, rootView);
        }
    }

    public IMSharePostscriptComponentV2(C1846430y2Y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 804));
        Fragment fragment = config.LIZIZ;
        if (fragment != null) {
            C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(fragment);
            this.LIZIZ = c1034450cuuLIZ;
            if (c1034450cuuLIZ != null) {
                c1034450cuuLIZ.al1(fragment, new AObjectS173S0100000_36(this, 71));
            }
        }
        if (config.LJIJ) {
            LJ();
        }
    }
}
