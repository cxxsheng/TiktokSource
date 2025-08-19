package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1182104d6;
import X.C1200530hEm;
import X.C1201890hGy;
import X.C1202540hI1;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1202670hIE;
import X.C1204110hKY;
import X.C895680YyB;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiDeepModeChangeToastOnSevenSplitExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputParamPresenter extends QFragmentPresenter {
    public C1200530hEm a;
    public final Lazy b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputParamPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 581));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 582));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C1202560hI3 c1202560hI3Yk1;
        MutableLiveData<C1202560hI3> mutableLiveData;
        this.a = C895680YyB.LIZ(getQContext().activity());
        C1202670hIE c1202670hIE = (C1202670hIE) getQContext().vmOfManager(C1202670hIE.class);
        C1200530hEm c1200530hEm = this.a;
        String str = null;
        if (c1200530hEm != null) {
            c1202560hI3Yk1 = c1200530hEm.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        LLJJL(c1202670hIE, c1202560hI3Yk1);
        C1200530hEm c1200530hEm2 = this.a;
        if (c1200530hEm2 != null && (mutableLiveData = c1200530hEm2.a) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C1182104d6(new ALambdaS499S0200000_26(this, c1202670hIE, 49)));
        }
        if (c1202670hIE != null) {
            c1202670hIE.e = "ai_chat";
            C1201890hGy c1201890hGy = (C1201890hGy) this.b.getValue();
            if (c1201890hGy != null) {
                str = c1201890hGy.b;
            }
            c1202670hIE.f = str;
            c1202670hIE.g = "a1128.b91781.c16225";
        }
    }

    public final void LLJJL(C1202670hIE c1202670hIE, C1202560hI3 c1202560hI3) {
        String enterFrom;
        String enterFromSecond;
        String enterMethod;
        C1202610hI8 c1202610hI8;
        Integer numValueOf;
        C1202610hI8 c1202610hI82;
        Integer numValueOf2;
        C1202610hI8 c1202610hI83;
        Integer numValueOf3;
        C1202610hI8 c1202610hI84;
        String str;
        C1202540hI1 c1202540hI1;
        EnterMobParams enterMobParams;
        EnterMobParams enterMobParams2;
        EnterMobParams enterMobParams3;
        NextLiveData<Boolean> nextLiveData;
        Boolean value;
        C1204110hKY c1204110hKY = (C1204110hKY) this.c.getValue();
        if (c1204110hKY != null && (nextLiveData = c1204110hKY.d) != null && (value = nextLiveData.getValue()) != null && value.booleanValue()) {
            Lazy lazy = AiDeepModeChangeToastOnSevenSplitExt.LIZ;
            ((Boolean) AiDeepModeChangeToastOnSevenSplitExt.LIZ.getValue()).booleanValue();
        }
        if (c1202670hIE != null) {
            c1202670hIE.h = false;
            Boolean boolValueOf = null;
            if (c1202670hIE != null) {
                if (c1202560hI3 != null && (enterMobParams3 = c1202560hI3.LIZ) != null) {
                    enterFrom = enterMobParams3.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                c1202670hIE.b = enterFrom;
                if (c1202560hI3 != null && (enterMobParams2 = c1202560hI3.LIZ) != null) {
                    enterFromSecond = enterMobParams2.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                c1202670hIE.c = enterFromSecond;
                if (c1202560hI3 != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                    enterMethod = enterMobParams.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                c1202670hIE.d = enterMethod;
                NextLiveData<String> nextLiveData2 = c1202670hIE.f3064m;
                if (nextLiveData2 != null) {
                    if (c1202560hI3 != null && (c1202540hI1 = c1202560hI3.LIZIZ) != null) {
                        str = c1202540hI1.LJ;
                    } else {
                        str = null;
                    }
                    nextLiveData2.setValue(str);
                }
                NextLiveData<Integer> nextLiveData3 = c1202670hIE.j;
                if (nextLiveData3 != null) {
                    if (c1202560hI3 != null && (c1202610hI84 = c1202560hI3.LIZJ) != null) {
                        numValueOf3 = Integer.valueOf(c1202610hI84.LJII);
                    } else {
                        numValueOf3 = null;
                    }
                    nextLiveData3.setValue(numValueOf3);
                }
                NextLiveData<Integer> nextLiveData4 = c1202670hIE.k;
                if (nextLiveData4 != null) {
                    if (c1202560hI3 != null && (c1202610hI83 = c1202560hI3.LIZJ) != null) {
                        numValueOf2 = Integer.valueOf(c1202610hI83.LJIILIIL);
                    } else {
                        numValueOf2 = null;
                    }
                    nextLiveData4.setValue(numValueOf2);
                }
                NextLiveData<Integer> nextLiveData5 = c1202670hIE.l;
                if (nextLiveData5 != null) {
                    if (c1202560hI3 != null && (c1202610hI82 = c1202560hI3.LIZJ) != null) {
                        numValueOf = Integer.valueOf(c1202610hI82.LJIILJJIL);
                    } else {
                        numValueOf = null;
                    }
                    nextLiveData5.setValue(numValueOf);
                }
                NextLiveData<Boolean> nextLiveData6 = c1202670hIE.i;
                if (nextLiveData6 != null) {
                    if (c1202560hI3 != null && (c1202610hI8 = c1202560hI3.LIZJ) != null) {
                        boolValueOf = Boolean.valueOf(c1202610hI8.LJIIIIZZ);
                    }
                    nextLiveData6.setValue(boolValueOf);
                }
            }
        }
    }
}
