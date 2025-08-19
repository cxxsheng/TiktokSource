package com.ss.android.ugc.aweme.im.share.postscriptpanel;

import X.AbstractC1844090xym;
import X.C01G4;
import X.C1034450cuu;
import X.C1066630dko;
import X.C1846430y2Y;
import X.C1846600y2p;
import X.C1847230y3q;
import X.C21629419e5;
import X.C225900nG;
import X.InterfaceC1090110eMg;
import X.InterfaceC1754250vds;
import X.InterfaceC2238708j8;
import X.ViewTreeObserverOnGlobalLayoutListenerC2283031EHq;
import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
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
public final class IMSharePostscriptComponent implements InterfaceC1090110eMg {
    public final C1846430y2Y LIZ;
    public C1034450cuu LIZIZ;
    public IMSharePostscriptPanel LIZJ;
    public boolean LIZLLL;
    public Boolean LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC1090110eMg
    public final void LIZJ() {
        IMSharePostscriptPanel iMSharePostscriptPanel = this.LIZJ;
        if (iMSharePostscriptPanel != null) {
            iMSharePostscriptPanel.P1();
        }
    }

    @Override // X.InterfaceC1090110eMg
    public final boolean onBackPressed() {
        C1034450cuu c1034450cuu = this.LIZIZ;
        if (c1034450cuu == null || !c1034450cuu.d) {
            return false;
        }
        IMSharePostscriptPanel iMSharePostscriptPanel = this.LIZJ;
        if (iMSharePostscriptPanel != null) {
            IMSharePostscriptPanel.E1(iMSharePostscriptPanel);
        }
        return true;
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
            IMSharePostscriptPanel iMSharePostscriptPanel = this.LIZJ;
            if (iMSharePostscriptPanel == null) {
                return;
            }
            IMSharePostscriptPanel.E1(iMSharePostscriptPanel);
            return;
        }
        CrashlyticsWrapper.log("IMSharePostscriptComponent", "outSideClickState value true removeAllSelectedContacts");
        C1034450cuu c1034450cuu4 = this.LIZIZ;
        if (c1034450cuu4 == null) {
            return;
        }
        c1034450cuu4.bl1();
    }

    @Override // X.InterfaceC1090110eMg
    public final void onDestroy() {
        ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        IMSharePostscriptPanel iMSharePostscriptPanel = this.LIZJ;
        if (iMSharePostscriptPanel != null) {
            if (((Number) IMSharePanelEmojiLeakSetting.LIZ.getValue()).intValue() == 1 && (shareEmojiPanelComponent = iMSharePostscriptPanel.j) != null) {
                shareEmojiPanelComponent.onDestroy();
            }
            if (C01G4.LIZ(9)) {
                InterfaceC1754250vds legacy = PlatformAbility.LIZIZ.getLegacy();
                C1846430y2Y c1846430y2Y = iMSharePostscriptPanel.b;
                if (c1846430y2Y != null) {
                    interfaceC2238708j8 = c1846430y2Y.LJIL;
                } else {
                    interfaceC2238708j8 = null;
                }
                legacy.LJJJIL(interfaceC2238708j8);
            }
            C1847230y3q c1847230y3q = iMSharePostscriptPanel.k;
            if (c1847230y3q != null && C225900nG.LIZ && (viewTreeObserverOnGlobalLayoutListenerC2283031EHq = c1847230y3q.LIZJ) != null) {
                viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 1604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptComponent.LJ():void");
    }

    @Override // X.InterfaceC1090110eMg
    public final void LIZLLL(int i) {
        IMSharePostscriptPanel iMSharePostscriptPanel = this.LIZJ;
        if (iMSharePostscriptPanel != null) {
            iMSharePostscriptPanel.setSendAndCreateButtonBottomMargin(i);
        }
    }

    @Override // X.InterfaceC1090110eMg
    public final void LIZIZ(View rootView) {
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        IMSharePostscriptPanel iMSharePostscriptPanel = this.LIZJ;
        if (iMSharePostscriptPanel != null && (shareEmojiPanelComponent = iMSharePostscriptPanel.j) != null) {
            C1846600y2p.LIZ(shareEmojiPanelComponent, rootView);
        }
    }

    public IMSharePostscriptComponent(C1846430y2Y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 803));
        Fragment fragment = config.LIZIZ;
        if (fragment != null) {
            C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(fragment);
            this.LIZIZ = c1034450cuuLIZ;
            if (c1034450cuuLIZ != null) {
                c1034450cuuLIZ.al1(fragment, new AObjectS173S0100000_36(this, 70));
            }
        }
        if (config.LJIJ) {
            LJ();
        }
    }
}
