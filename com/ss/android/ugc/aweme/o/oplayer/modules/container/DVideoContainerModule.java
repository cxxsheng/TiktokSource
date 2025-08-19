package com.ss.android.ugc.aweme.o.oplayer.modules.container;

import X.C1683880toN;
import X.C1683890toO;
import X.C1683920toR;
import X.C1683940toT;
import X.C1683950toU;
import X.C1683980toX;
import X.C1684210tou;
import X.C1684970tq8;
import X.C2292708rq;
import X.C2293008rt;
import X.C2293108ru;
import X.C909210Zeu;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.control.OControlCleanModePresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.control.playpause.OPlayPauseIconModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.control.seekbar.ONoTouchSeekBarModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.cover.OCoverViewModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.gesture.DVideoGestureModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.gesture.OVideoContainerGesturePresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.live.OLiveModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.multispeed.OMultiSpeedTipsModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.multispeed.OVideoMultiSpeedPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OBrightnessControlPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalTipModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OVolumeControlPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.render.ORenderViewModule;
import com.ss.android.ugc.aweme.o.oplayer.presenter.OFullScreenPresenter;
import com.ss.android.ugc.aweme.o.oplayer.presenter.OPlayerLifecyclePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DVideoContainerModule extends QUIModule {
    public final DClientConfig a;
    public final List<? extends QUIModule> b;
    public final QGroupPresenter2 c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DVideoContainerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QUIManager uiManager = getUiManager();
        DClientConfig config = this.a;
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(config, "config");
        C1684210tou.LIZIZ(String.valueOf(System.identityHashCode(uiManager)), config);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        DClientConfig dClientConfig = this.a;
        Function2<? super Context, ? super ViewGroup, ? extends View> function2 = dClientConfig.LJII;
        if (function2 != null) {
            View viewInvoke = function2.invoke(context, viewGroup);
            ViewGroup.LayoutParams layoutParams = this.a.LJFF;
            if (layoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInvoke, layoutParams);
            }
            return viewInvoke;
        }
        Integer num = dClientConfig.LJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d2753;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), iIntValue, viewGroup, false);
        ViewGroup.LayoutParams layoutParams2 = this.a.LJFF;
        if (layoutParams2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DVideoContainerModule(DClientConfig config, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        C2293008rt c2293008rt;
        C2292708rq c2292708rq;
        super(i, layoutParams);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        ArrayList arrayList = new ArrayList();
        C909210Zeu c909210Zeu = config.LJIIZILJ;
        if (c909210Zeu != null && c909210Zeu.LIZ) {
            arrayList.add(new OLiveModule(config));
        } else if (config.LJIILJJIL.LIZ) {
            arrayList.add(new ORenderViewModule(config));
        }
        if (config.LJIIJJI != null) {
            arrayList.add(new DVideoGestureModule(config));
        }
        List list = (List) ((LinkedHashMap) config.LIZJ).get(DVideoContainerModule.class);
        if (list != null) {
            arrayList.addAll(list);
        }
        C1683940toT c1683940toT = config.LJIILL;
        if (c1683940toT.LIZ) {
            arrayList.add(new OCoverViewModule(config, config.LIZ, c1683940toT));
        }
        C1683890toO c1683890toO = config.LJIILLIIL;
        if (c1683890toO != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (c1683890toO != null && (c2292708rq = c1683890toO.LIZ) != null && c2292708rq.LIZ) {
                arrayList.add(new OPlayPauseIconModule(c2292708rq));
            }
            C1683890toO c1683890toO2 = config.LJIILLIIL;
            if (c1683890toO2 != null && (c2293008rt = c1683890toO2.LIZIZ) != null && c2293008rt.LIZ) {
                arrayList.add(new ONoTouchSeekBarModule(c2293008rt));
            }
        }
        config.LJIILJJIL.getClass();
        C1683950toU c1683950toU = config.LJIJ;
        if (c1683950toU != null && c1683950toU.LIZ) {
            arrayList.add(new OPhysicalTipModule());
        }
        C1683920toR c1683920toR = config.LJIILIIL;
        if (c1683920toR != null && c1683920toR.LIZJ) {
            arrayList.add(new OMultiSpeedTipsModule(config, c1683920toR));
        }
        this.b = arrayList;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1683880toN(config));
        qGroupPresenter2.add(new OBasePlayerPresenter() { // from class: X.091J
            public final boolean b = false;

            @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                ConstraintLayout.LayoutParams layoutParams2;
                super.onBind(qModel);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.smv);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                    if (!this.b) {
                        layoutParams2.topToTop = 0;
                        layoutParams2.bottomToBottom = 0;
                        layoutParams2.startToStart = 0;
                        layoutParams2.endToEnd = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                    } else {
                        layoutParams2.topToTop = R.id.sm7;
                        layoutParams2.bottomToBottom = R.id.sm7;
                        layoutParams2.startToStart = R.id.sm7;
                        layoutParams2.endToEnd = R.id.sm7;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
            }
        });
        if (config.LJIJI != null) {
            qGroupPresenter2.add(new OPlayerLifecyclePresenter(config));
        }
        C1683890toO c1683890toO3 = config.LJIILLIIL;
        if (c1683890toO3 != null) {
            qGroupPresenter2.add(new OControlCleanModePresenter(c1683890toO3 != null ? c1683890toO3.LIZJ : null));
        }
        C2293108ru c2293108ru = config.LJIIL;
        if (c2293108ru != null) {
            qGroupPresenter2.add(new OFullScreenPresenter(c2293108ru));
        }
        C1683950toU c1683950toU2 = config.LJIJ;
        if (c1683950toU2 != null) {
            if (c1683950toU2.LIZIZ) {
                qGroupPresenter2.add(new OVolumeControlPresenter(c1683950toU2));
            }
            if (c1683950toU2.LIZJ) {
                qGroupPresenter2.add(new OBrightnessControlPresenter(c1683950toU2));
            }
            if (c1683950toU2.LIZIZ || c1683950toU2.LIZJ) {
                qGroupPresenter2.add(new C1684970tq8(c1683950toU2));
            }
        }
        C1683980toX c1683980toX = config.LJIIJJI;
        if (c1683980toX != null && c1683980toX.LIZIZ) {
            qGroupPresenter2.add(new OVideoContainerGesturePresenter(c1683980toX));
        }
        if (config.LJIILIIL != null) {
            qGroupPresenter2.add(new OVideoMultiSpeedPresenter(config));
        }
        List list2 = (List) ((LinkedHashMap) config.LIZLLL).get(DVideoContainerModule.class);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                qGroupPresenter2.add((QIPresenter) it.next());
            }
        }
        this.c = qGroupPresenter2;
    }
}
