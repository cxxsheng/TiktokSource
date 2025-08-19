package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0ME3;
import X.C1229730hzs;
import X.C1B8J;
import X.C1BI9;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressConditionGuideExp;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2HomePageLongPressGuideComponent;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class C2HomePageLongPressGuideComponent extends C1B8J {
    public long b;
    public int c;
    public boolean d;

    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iLJFF = C2HomePageLongPressConditionGuideExp.LIZ().LJFF();
        Keva keva = C1BI9.LIZ;
        int i = 0;
        if (keva != null) {
            i = keva.getInt("condition_guide_version", 0);
        }
        if (iLJFF > i && keva != null) {
            keva.clear();
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 156));
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BIB
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    boolean z;
                    int i2;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && this.a.d) {
                        if (System.currentTimeMillis() - this.a.b < C2HomePageLongPressConditionGuideExp.LIZ().LIZIZ() * 1000) {
                            C2HomePageLongPressGuideComponent c2HomePageLongPressGuideComponent = this.a;
                            c2HomePageLongPressGuideComponent.c++;
                            if (C2HomePageLongPressConditionGuideExp.LIZ().LIZJ() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                Keva keva2 = C1BI9.LIZ;
                                if (keva2 != null) {
                                    i2 = keva2.getInt("condition_guide_show_times", 0);
                                } else {
                                    i2 = 0;
                                }
                                if (i2 < C2HomePageLongPressConditionGuideExp.LIZ().LJ() && c2HomePageLongPressGuideComponent.c == C2HomePageLongPressConditionGuideExp.LIZ().LIZLLL()) {
                                    String strLIZ = C2HomePageLongPressConditionGuideExp.LIZ().LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_home", "长按设置单击首页操作", 5);
                                    c1022180cb7.LIZIZ = strLIZ;
                                    c1022180cb7.LIZLLL = true;
                                    c1022180cb7.LJI = Integer.valueOf(R.color.BGReverse);
                                    c1022180cb7.LJII = Integer.valueOf(R.color.TextReverse);
                                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                                    if (mPFHomeTabBubbleAbility != null) {
                                        mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BIG
                                            @Override // X.InterfaceC1005100c9Z
                                            public final void LIZ() {
                                            }

                                            @Override // X.InterfaceC1005100c9Z
                                            public final void onDismiss() {
                                            }

                                            @Override // X.InterfaceC1005100c9Z
                                            public final void onFail(String failMessage) {
                                                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                            }

                                            @Override // X.InterfaceC1005100c9Z
                                            public final void onShow() {
                                            }
                                        });
                                    }
                                    c2HomePageLongPressGuideComponent.c = 0;
                                    Keva keva3 = C1BI9.LIZ;
                                    if (keva3 != null) {
                                        keva3.storeInt("condition_guide_show_times", keva3.getInt("condition_guide_show_times", 0) + 1);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        this.a.c = 0;
                    }
                }
            }, "homepage_hot_container");
        }
    }
}
