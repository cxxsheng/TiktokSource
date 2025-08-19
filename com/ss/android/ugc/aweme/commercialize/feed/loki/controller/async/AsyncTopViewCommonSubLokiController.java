package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C146D;
import X.C14HE;
import X.C1673720tXz;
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
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.loki_api.component.IComponentView;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AsyncTopViewCommonSubLokiController extends AbstractC1673680tXv implements InterfaceC21376618eP {
    public volatile InterfaceC21510018zv d;
    public final Lazy e;
    public final AObjectS170S0100000_33 f;

    @Override // X.AbstractC1673680tXv
    public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIII() {
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIIJ() {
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
        ViewModelProvider viewModelProviderLIZ;
        C1673720tXz c1673720tXz;
        QArchLiveData<Map<String, Rect>> qArchLiveData;
        Fragment fragment = this.a.getFragment();
        if (fragment == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (qArchLiveData = c1673720tXz.d) == null || qArchLiveData.getValue() == null) {
            return false;
        }
        return true;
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
        InterfaceC21510018zv interfaceC21510018zv = this.d;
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
        this.d = null;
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

    @Override // X.AbstractC1673680tXv
    public final void LJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        this.d = lokiComponent;
    }

    @Override // X.InterfaceC21376618eP
    public final Rect LJIJ(C2234208iP c2234208iP) {
        return new Rect();
    }

    @Override // X.AbstractC1673680tXv
    public final void LJI(InterfaceC21510018zv lokiComponent) {
        String str;
        FragmentActivity activity;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        String string;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (CommonAdDataBaseUtils.LJJJI(this.a.getAweme())) {
            str = "feed";
        } else {
            str = "splash";
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLokiComponentStartLoad display_from:");
        sb.append(str);
        splashAdLogger.i("TopViewCommonSubLoki", StringBuilderCache.release(sb));
        linkedHashMap.put("display_from", str);
        Aweme aweme = this.a.getAweme();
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

    @Override // X.AbstractC1673680tXv
    public final void LIZJ(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LIZJ(lokiComponent, error);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
            CleanModeCommand lastCommand = CleanModeServiceImpl.LJJIIJ().getLastCommand(fragment, "homepage_hot");
            if (lastCommand != null && lastCommand.LIZ && Intrinsics.areEqual(lastCommand.LIZIZ, "loki_jsb")) {
                iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, "homepage_hot", lastCommand.LJ());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC374620Efh r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws org.json.JSONException, java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController$onLifecycle$1
            if (r0 == 0) goto L7d
            r4 = r7
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController$onLifecycle$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController$onLifecycle$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L6d
            if (r1 != r0) goto L83
            java.lang.Object r6 = r4.L$1
            X.0Efh r6 = (X.InterfaceC374620Efh) r6
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController r2 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            boolean r0 = r6 instanceof X.C21337418Vl
            if (r0 == 0) goto L3c
            kotlin.Lazy r0 = r2.e
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.Observer r0 = (androidx.lifecycle.Observer) r0
            r0.onChanged(r6)
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            boolean r0 = r6 instanceof X.C1673710tXy
            if (r0 == 0) goto L4e
            Y.AObjectS170S0100000_33 r1 = r2.f
            X.0tXy r6 = (X.C1673710tXy) r6
            int r0 = r6.LIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.onChanged(r0)
            goto L39
        L4e:
            boolean r0 = r6 instanceof X.C215148191r
            r1 = 2
            if (r0 == 0) goto L5e
            r2.getClass()
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2 r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashServiceV2()
            r0.LJIJ(r2, r1)
            goto L39
        L5e:
            boolean r0 = r6 instanceof X.C215149191s
            if (r0 == 0) goto L39
            r2.getClass()
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2 r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashServiceV2()
            r0.LJIIZILJ(r1)
            goto L39
        L6d:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L7b
            return r2
        L7b:
            r2 = r5
            goto L2a
        L7d:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController$onLifecycle$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController$onLifecycle$1
            r4.<init>(r5, r7)
            goto L12
        L83:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewCommonSubLokiController.LIZIZ(X.0Efh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncTopViewCommonSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(lokiProvider, 191));
        this.f = new AObjectS170S0100000_33(lokiProvider, 90);
    }
}
