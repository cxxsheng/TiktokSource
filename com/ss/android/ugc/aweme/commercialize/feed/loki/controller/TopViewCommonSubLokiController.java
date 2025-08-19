package com.ss.android.ugc.aweme.commercialize.feed.loki.controller;

import X.AbstractC1673700tXx;
import X.C03HC;
import X.C146D;
import X.C14HE;
import X.C1567730qn2;
import X.C1567820qnB;
import X.C1573140qvl;
import X.C1673720tXz;
import X.C1673740tY1;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C2234208iP;
import X.C920003bv;
import X.C951690alQ;
import X.InterfaceC1673490tXc;
import X.InterfaceC21376618eP;
import X.InterfaceC21510018zv;
import Y.AObjectS170S0100000_33;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class TopViewCommonSubLokiController extends AbstractC1673700tXx implements InterfaceC21376618eP {
    public final AObjectS170S0100000_33 A;
    public InterfaceC21510018zv y;
    public final Lazy z;

    @Override // X.InterfaceC21376618eP
    public final void LJJIII() {
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIIJ() {
    }

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJ() {
        ViewModelProvider viewModelProviderLIZ;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Boolean value;
        Fragment fragment = this.a.getFragment();
        if (fragment == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (c1673830tYA = c1673720tXz.e) == null || (value = c1673830tYA.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJLI() {
        C1673830tYA<C1573140qvl> c1673830tYA;
        C1573140qvl value;
        C1673720tXz c1673720tXz;
        QArchLiveData<Map<String, Rect>> qArchLiveData;
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return false;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (qArchLiveData = c1673720tXz.d) == null || qArchLiveData.getValue() == null) {
            Set<String> set = C1567820qnB.g;
            C1567820qnB c1567820qnBLIZ = C1567730qn2.LIZ(fragment);
            if (c1567820qnBLIZ == null || (c1673830tYA = c1567820qnBLIZ.d) == null || (value = c1673830tYA.getValue()) == null || value.LIZ == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Integer> c1673830tYA;
        SplashAdServices.getSplashServiceV2().LJIJ(this, 2);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.observe(fragment, (Observer) this.z.getValue(), false);
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null && (c1673740tY1 = (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class)) != null && (c1673830tYA = c1673740tY1.f3616m) != null) {
                c1673830tYA.observe(fragment, this.A, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        ViewModelProvider viewModelProviderLIZ;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Integer> c1673830tYA;
        SplashAdServices.getSplashServiceV2().LJIIZILJ(2);
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LIZIZ.removeObserver((Observer) this.z.getValue());
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1673740tY1 = (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class)) != null && (c1673830tYA = c1673740tY1.f3616m) != null) {
            c1673830tYA.removeObserver(this.A);
        }
    }

    @Override // X.InterfaceC21376618eP
    public final Map LJIL() {
        View viewRealView;
        int left;
        Map<String, Rect> mapEmptyMap;
        C1673720tXz c1673720tXz;
        QArchLiveData<Map<String, Rect>> qArchLiveData;
        IComponentView iComponentViewLJIIJ;
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        InterfaceC21510018zv interfaceC21510018zv = this.y;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            viewRealView = iComponentViewLJIIJ.realView();
        } else {
            viewRealView = null;
        }
        int top = 0;
        if (viewRealView != null) {
            left = viewRealView.getLeft();
            top = viewRealView.getTop();
        } else {
            left = 0;
        }
        this.y = null;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("containerLeftOffset:");
        sb.append(left);
        sb.append(",containerTopOffset:");
        sb.append(top);
        splashAdLogger.d("getViewRectMap", StringBuilderCache.release(sb));
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (qArchLiveData = c1673720tXz.d) == null || (mapEmptyMap = qArchLiveData.getValue()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Iterator<Map.Entry<String, Rect>> it = mapEmptyMap.entrySet().iterator();
        while (it.hasNext()) {
            Rect value = it.next().getValue();
            SplashAdLogger splashAdLogger2 = SplashAdLogger.COMMON;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rect:");
            sb2.append(value);
            splashAdLogger2.d("getViewRectMap", StringBuilderCache.release(sb2));
            value.top += top;
            value.left += left;
            value.right += left;
            value.bottom += top;
        }
        return mapEmptyMap;
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        this.y = lokiComponent;
    }

    @Override // X.InterfaceC21376618eP
    public final Rect LJIJ(C2234208iP c2234208iP) {
        View viewRealView;
        int left;
        int right;
        int top;
        IComponentView iComponentViewLJIIJ;
        InterfaceC21510018zv interfaceC21510018zv = this.y;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            viewRealView = iComponentViewLJIIJ.realView();
        } else {
            viewRealView = null;
        }
        Rect rect = new Rect();
        int bottom = 0;
        if (viewRealView != null) {
            left = viewRealView.getLeft();
        } else {
            left = 0;
        }
        rect.left = left;
        if (viewRealView != null) {
            right = viewRealView.getRight();
        } else {
            right = 0;
        }
        rect.right = right;
        if (viewRealView != null) {
            top = viewRealView.getTop();
        } else {
            top = 0;
        }
        rect.top = top;
        if (viewRealView != null) {
            bottom = viewRealView.getBottom();
        }
        rect.bottom = bottom;
        return rect;
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJJI(InterfaceC21510018zv lokiComponent) {
        String str;
        FragmentActivity activity;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        String string;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.a.getAweme();
        if (CommonAdDataBaseUtils.LJJJI(aweme)) {
            str = "feed";
        } else {
            str = "splash";
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLokiComponentStartLoad display_from:");
        sb.append(str);
        splashAdLogger.i("BaseAdFeedComponent", StringBuilderCache.release(sb));
        linkedHashMap.put("display_from", str);
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            Long l = splashInfo.creativeId;
            String str2 = "";
            if (l == null || (string = l.toString()) == null) {
                string = "";
            }
            linkedHashMap.put("splash_cid", string);
            String str3 = splashInfo.logExtra;
            if (str3 != null) {
                str2 = str3;
            }
            linkedHashMap.put("splash_log_extra", str2);
        }
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        linkedHashMap.put("top_space", Integer.valueOf(c14he.LIZLLL));
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        linkedHashMap.put("bottom_space", Integer.valueOf(c14he.LJIILJJIL(activity)));
        lokiComponent.setGlobalProps(linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopViewCommonSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(lokiProvider, 187));
        this.A = new AObjectS170S0100000_33(lokiProvider, 87);
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJJLI(lokiComponent, error);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
            CleanModeCommand lastCommand = CleanModeServiceImpl.LJJIIJ().getLastCommand(fragment, "homepage_hot");
            if (lastCommand != null && lastCommand.LIZ && Intrinsics.areEqual(lastCommand.LIZIZ, "loki_jsb")) {
                iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, "homepage_hot", lastCommand.LJ());
            }
        }
    }
}
