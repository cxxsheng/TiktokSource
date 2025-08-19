package com.ss.android.ugc.pendant_base.quick.ecom;

import X.C1125620fHx;
import X.C1129430fO6;
import X.C1130850fQO;
import X.C1130930fQW;
import X.C1131490fRQ;
import X.C1131790fRu;
import X.C779860Ubl;
import X.C811380VlV;
import X.C811390VlW;
import X.C811400VlX;
import X.C920303by;
import X.C920403bz;
import X.C920503c0;
import X.C920603c1;
import X.C993903nq;
import X.InterfaceC1130790fQI;
import X.ViewOnClickListenerC1126890fK0;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.IEcomPendant;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.MainPendantStyle;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class EcomPendantImpl implements IEcomPendant {
    public static volatile EcomPendantImpl LJI;
    public C1130850fQO LIZ;
    public Function0<? extends QUIModule> LIZIZ;
    public MainPendantStyle LIZJ = MainPendantStyle.WATCH_VIDEO;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public static EcomPendantImpl LJIILIIL() {
        if (LJI == null) {
            synchronized (EcomPendantImpl.class) {
                if (LJI == null) {
                    LJI = new EcomPendantImpl();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void release() {
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final boolean isInitialized() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final C1130850fQO LJFF() {
        C1130850fQO c1130850fQO = this.LIZ;
        if (c1130850fQO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            return null;
        }
        return c1130850fQO;
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final MutableLiveData<Boolean> LJIIJ() {
        C811390VlW c811390VlWLIZ = C920403bz.LIZ();
        if (c811390VlWLIZ != null) {
            return c811390VlWLIZ.c;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void startPendantCount() {
        C993903nq c993903nqLIZ = C920303by.LIZ();
        if (c993903nqLIZ != null) {
            C1131790fRu.LIZIZ(c993903nqLIZ.a);
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void stopPendantCount() {
        C993903nq c993903nqLIZ = C920303by.LIZ();
        if (c993903nqLIZ != null) {
            c993903nqLIZ.a.LIZJ();
        }
    }

    public static IEcomPendant LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEcomPendant.class, false);
        if (serviceFromMap != null) {
            return (IEcomPendant) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final QUIModule LIZIZ() {
        Function0<? extends QUIModule> function0 = this.LIZIZ;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendantUIModuleProvider");
            function0 = null;
        }
        return function0.invoke();
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LJ() {
        IPendant iPendantLIZ;
        if (C1131490fRQ.LIZIZ() && !this.LJ && (iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchVideo")) != null) {
            iPendantLIZ.tryHideArrowAndShowPendant();
        }
        this.LIZLLL = true;
        if (!LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            LuckyBirdServiceImpl.LIZ().LJIJJ("ECOM", false);
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LJIIIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILJJIL(activity).setVisibility(8);
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void setProgress(float f) {
        C993903nq c993903nqLIZ = C920303by.LIZ();
        if (c993903nqLIZ != null) {
            c993903nqLIZ.c.setValue(Float.valueOf(f));
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final boolean LIZ(Aweme aweme) {
        if (aweme != null && RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdRewardPendant(aweme) && this.LIZJ == MainPendantStyle.ECOM) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LIZLLL(String text) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(text, "text");
        C920603c1 c920603c1LIZ = C920503c0.LIZ();
        if (c920603c1LIZ != null && (mutableLiveData = c920603c1LIZ.a) != null) {
            mutableLiveData.postValue(text);
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LJIIJJI(IEcomPendant.ExtendAreaUIStyle style) {
        MutableLiveData<IEcomPendant.ExtendAreaUIStyle> mutableLiveData;
        Intrinsics.checkNotNullParameter(style, "style");
        C811390VlW c811390VlWLIZ = C920403bz.LIZ();
        if (c811390VlWLIZ != null && (mutableLiveData = c811390VlWLIZ.d) != null) {
            mutableLiveData.postValue(style);
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void show(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewOnClickListenerC1126890fK0 viewOnClickListenerC1126890fK0LJIILJJIL = LJIILJJIL(activity);
        viewOnClickListenerC1126890fK0LJIILJJIL.LLZZZZ(VideoPendantPosition.LIZJ, VideoPendantPosition.LIZIZ);
        viewOnClickListenerC1126890fK0LJIILJJIL.setVisibility(0);
        viewOnClickListenerC1126890fK0LJIILJJIL.LJJLJ(false);
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ != null && this.LIZLLL) {
            iVideoPendantLIZIZ.enableCountDownWhenHide(true);
            iVideoPendantLIZIZ.onShowEcomPendantOrTopViewPendant();
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LJII(Function0<? extends QUIModule> pendantCenterUIModuleProvider) {
        Intrinsics.checkNotNullParameter(pendantCenterUIModuleProvider, "pendantCenterUIModuleProvider");
        this.LJFF = true;
        this.LIZIZ = pendantCenterUIModuleProvider;
        C1129430fO6 watchVideoDefaultConfig = PendantConfigImpl.LIZ().getWatchVideoDefaultConfig(AFLambdaS323S0000000_25.get$arr$(625), PendantType.VIDEO);
        Intrinsics.checkNotNull(watchVideoDefaultConfig);
        C1130850fQO c1130850fQO = watchVideoDefaultConfig.LIZ;
        Intrinsics.checkNotNullParameter(c1130850fQO, "<set-?>");
        this.LIZ = c1130850fQO;
        C1130850fQO c1130850fQO2 = null;
        c1130850fQO.LJFF = VideoPendantPosition.LIZJ;
        C1130850fQO c1130850fQO3 = this.LIZ;
        if (c1130850fQO3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c1130850fQO3 = null;
        }
        c1130850fQO3.LJI = VideoPendantPosition.LIZIZ;
        C1130850fQO c1130850fQO4 = this.LIZ;
        if (c1130850fQO4 != null) {
            c1130850fQO2 = c1130850fQO4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        PendantType pendantType = PendantType.ECOM;
        c1130850fQO2.getClass();
        Intrinsics.checkNotNullParameter(pendantType, "<set-?>");
        c1130850fQO2.LIZ = pendantType;
    }

    public static ViewOnClickListenerC1126890fK0 LJIILJJIL(Activity activity) {
        ViewOnClickListenerC1126890fK0 viewOnClickListenerC1126890fK0;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup rootView = (ViewGroup) activity.findViewById(R.id.content);
        Intrinsics.checkNotNull(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Object tag = rootView.getTag(com.ss.android.ugc.aweme.R.id.hdx);
        if ((tag instanceof ViewOnClickListenerC1126890fK0) && (viewOnClickListenerC1126890fK0 = (ViewOnClickListenerC1126890fK0) tag) != null) {
            return viewOnClickListenerC1126890fK0;
        }
        final ViewOnClickListenerC1126890fK0 viewOnClickListenerC1126890fK02 = new ViewOnClickListenerC1126890fK0(activity, false);
        IPendantGrayService iPendantGrayService = (IPendantGrayService) ServiceManagerExt.getOrNull(IPendantGrayService.class);
        if (iPendantGrayService != null && iPendantGrayService.isPendantSetGray()) {
            C1125620fHx.LIZ(viewOnClickListenerC1126890fK02, true);
        }
        EcomPendantRootUIModule ecomPendantRootUIModule = new EcomPendantRootUIModule(viewOnClickListenerC1126890fK02, false);
        QUIManager qUIManager = new QUIManager();
        qUIManager.init((QUIModule) ecomPendantRootUIModule, (Context) activity, true);
        qUIManager.bind(EcomPendantRootUIModule.class, new C1130930fQW());
        rootView.addView(ecomPendantRootUIModule.a, -2, -2);
        final C1130850fQO c1130850fQOLJFF = LJIIL().LJFF();
        viewOnClickListenerC1126890fK02.LLZZZIL(c1130850fQOLJFF.LJII, c1130850fQOLJFF.LJIIIZ, c1130850fQOLJFF.LJIIIIZZ, c1130850fQOLJFF.LJIIJ);
        viewOnClickListenerC1126890fK02.LLZZZZ(c1130850fQOLJFF.LJFF, c1130850fQOLJFF.LJI);
        viewOnClickListenerC1126890fK02.setCanDrag(c1130850fQOLJFF.LIZLLL);
        viewOnClickListenerC1126890fK02.setStaySide(FloatStaySide.SideAuto);
        viewOnClickListenerC1126890fK02.setOnDragUpListener(new InterfaceC1130790fQI() { // from class: X.0fQS
            @Override // X.InterfaceC1130790fQI
            public final void LIZLLL(float f, float f2, View view) {
                C1130850fQO c1130850fQO = c1130850fQOLJFF;
                c1130850fQO.LJFF = f;
                c1130850fQO.LJI = f2;
                viewOnClickListenerC1126890fK02.LLZZZZ(f, f2);
                VideoPendantPosition.LIZJ = f;
                VideoPendantPosition.LIZIZ = f2;
            }
        });
        rootView.setTag(com.ss.android.ugc.aweme.R.id.hdx, viewOnClickListenerC1126890fK02);
        return viewOnClickListenerC1126890fK02;
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LIZJ(MainPendantStyle style, Activity activity) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (style == this.LIZJ) {
            C779860Ubl.LIZJ("EcomPendant", "ecomPendant style not change");
            return;
        }
        if ((activity != null || (activity = AppMonitor.INSTANCE.getCurrentActivity()) != null) && (activity instanceof FragmentActivity)) {
            this.LIZJ = style;
            if (style == MainPendantStyle.ECOM) {
                this.LJ = true;
                show(activity);
                if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                    IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
                    if (iVideoPendantLIZIZ != null) {
                        iVideoPendantLIZIZ.hidePendant(false, false);
                        return;
                    }
                    return;
                }
                LuckyBirdServiceImpl.LIZ().LJIJJ("ECOM", false);
                return;
            }
            this.LJ = false;
            LJIIIZ(activity);
            if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                IVideoPendant iVideoPendantLIZIZ2 = PendantFactoryImpl.LJII().LIZIZ();
                if (iVideoPendantLIZIZ2 == null) {
                    return;
                }
                iVideoPendantLIZIZ2.showPendant(false, false);
                return;
            }
            LuckyBirdServiceImpl.LIZ().LJIJJ("ECOM", true);
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LJIIIIZZ(CharSequence title, CharSequence subTitle, IEcomPendant.ExtendAreaTextUpdateAnimationType animationType) {
        MutableLiveData<C811400VlX> mutableLiveData;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        C811390VlW c811390VlWLIZ = C920403bz.LIZ();
        if (c811390VlWLIZ != null && (mutableLiveData = c811390VlWLIZ.b) != null) {
            mutableLiveData.postValue(new C811400VlX(title, subTitle, animationType));
        }
    }

    @Override // com.ss.android.ugc.pendant.IEcomPendant
    public final void LJI(CharSequence title, CharSequence subTitle, int i, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        C811390VlW c811390VlWLIZ = C920403bz.LIZ();
        if (c811390VlWLIZ != null) {
            c811390VlWLIZ.a.postValue(new C811380VlV(title, subTitle, i, z));
        }
    }
}
