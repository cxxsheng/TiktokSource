package com.bytedance.android.shopping.abscontainer.arch.platform.yata;

import X.AbstractC355830DqU;
import X.C1830000xc3;
import X.C2075707xw;
import X.C350150DhK;
import X.C355560Dq3;
import X.C355810DqS;
import X.C356000Dql;
import X.C356200Dr5;
import X.C363220E5t;
import X.C363330E6e;
import X.InterfaceC1896300zKz;
import X.InterfaceC355980Dqj;
import X.InterfaceC356010Dqm;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.abscontainer.arch.core.ability.impl.DefaultFetcherAbility;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.QueryFetcher;
import com.bytedance.android.shopping.abscontainer.arch.platform.slice.PlatformSliceSDK;
import com.bytedance.android.shopping.yata.init.YataBuilderManager;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class PlatformYataBuilder {
    /* JADX WARN: Multi-variable type inference failed */
    public static Pair LIZ(C355810DqS props, C355560Dq3 layoutStruct, AbstractC355830DqU uplinkApiProtocol, InterfaceC355980Dqj platformContainerDelegate, C356200Dr5 tracker, DefaultFetcherAbility fetcherAbility) {
        YataSliceRenderInfo yataSliceRenderInfoCreate;
        Context context;
        SlcRenderContext slcRenderContext;
        InterfaceC356010Dqm interfaceC356010Dqm;
        C350150DhK c350150DhKLIZIZ;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(layoutStruct, "layoutStruct");
        Intrinsics.checkNotNullParameter(uplinkApiProtocol, "uplinkApiProtocol");
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(fetcherAbility, "fetcherAbility");
        PlatformYataAbilityProvider platformYataAbilityProvider = new PlatformYataAbilityProvider(props, uplinkApiProtocol, platformContainerDelegate, tracker);
        platformContainerDelegate.getPlatformContainer();
        C363220E5t c363220E5t = null;
        if ((platformContainerDelegate instanceof Fragment) && (fragment = (Fragment) platformContainerDelegate) != null) {
            YataSliceRenderInfo.Companion companion = YataSliceRenderInfo.Companion;
            String bizCode = props.LIZ.getBizCode();
            companion.getClass();
            Context contextRequireContext = fragment.requireContext();
            Intrinsics.checkExpressionValueIsNotNull(contextRequireContext, "fragment.requireContext()");
            yataSliceRenderInfoCreate = YataSliceRenderInfo.Companion.LIZ(contextRequireContext, fragment, bizCode);
        } else if ((platformContainerDelegate instanceof Context) && (context = (Context) platformContainerDelegate) != null) {
            yataSliceRenderInfoCreate = YataSliceRenderInfo.Companion.create(context, props.LIZ.getBizCode());
        } else {
            yataSliceRenderInfoCreate = null;
        }
        if (yataSliceRenderInfoCreate != null) {
            slcRenderContext = yataSliceRenderInfoCreate.getSlcRenderContext();
        } else {
            slcRenderContext = null;
        }
        C356000Dql sliceSwitch = props.LIZJ.LIZ;
        Intrinsics.checkNotNullParameter(sliceSwitch, "sliceSwitch");
        if (slcRenderContext != null) {
            slcRenderContext.setEnableLynxTypeface(sliceSwitch.LJI);
            slcRenderContext.setEnableHitSlop(sliceSwitch.LJII);
            slcRenderContext.setClickDebounceDefaultValue(sliceSwitch.LIZIZ);
            slcRenderContext.setClickInterval(sliceSwitch.LIZJ);
            slcRenderContext.setCustomGlobalProps(sliceSwitch.LIZLLL);
            slcRenderContext.setDisplayMetrics(PlatformSliceSDK.LIZ(sliceSwitch));
        }
        final View activityDecorView = platformContainerDelegate.getActivityDecorView();
        if (slcRenderContext != null) {
            slcRenderContext.setOnBlurAdapterInfo(new SlcOnBlurAdapterInfo(sliceSwitch.LJIIIIZZ, activityDecorView, true, new InterfaceC1896300zKz() { // from class: X.0zM7
                @Override // X.InterfaceC1896300zKz
                public final void LIZ(OnApplyWindowInsetsListener listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    ViewCompat.setOnApplyWindowInsetsListener(activityDecorView, null);
                }

                @Override // X.InterfaceC1896300zKz
                public final void LIZIZ(final C1896530zLM listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    ViewCompat.setOnApplyWindowInsetsListener(activityDecorView, new OnApplyWindowInsetsListener() { // from class: X.0zM8
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            Intrinsics.checkNotNullParameter(insets, "insets");
                            listener.onApplyWindowInsets(v, insets);
                            return ViewCompat.onApplyWindowInsets(v, insets);
                        }
                    });
                }
            }));
        }
        String bizCode2 = props.LIZ.getBizCode();
        QueryFetcher queryFetcher = fetcherAbility.LIZIZ;
        if (queryFetcher != null && (interfaceC356010Dqm = queryFetcher.LIZ) != null && (c350150DhKLIZIZ = interfaceC356010Dqm.LIZIZ()) != null) {
            c363220E5t = c350150DhKLIZIZ.LIZ;
        }
        C363330E6e c363330E6eLIZ = YataBuilderManager.LIZ(bizCode2, platformYataAbilityProvider, yataSliceRenderInfoCreate, c363220E5t, new ALambdaS891S0100000_7(layoutStruct, 62));
        C363330E6e.LIZIZ(c363330E6eLIZ, layoutStruct.LIZ);
        FrameLayout frameLayout = layoutStruct.LIZJ;
        if (frameLayout != null) {
            c363330E6eLIZ.LJI(frameLayout);
        }
        for (Map.Entry<String, LinearLayout> entry : layoutStruct.LIZIZ.entrySet()) {
            c363330E6eLIZ.LJ(entry.getKey(), entry.getValue(), null, new C1830000xc3(0));
        }
        YaTaInstance yaTaInstanceLIZ = c363330E6eLIZ.LIZ();
        List<String> list = props.LIZLLL.LIZ;
        Lazy lazy = yaTaInstanceLIZ.LJIIIZ;
        KProperty[] kPropertyArr = IYaTaInstance.LJIILLIIL;
        ((C2075707xw) lazy.getValue()).LIZ = list;
        return TuplesKt.to(yaTaInstanceLIZ, platformYataAbilityProvider);
    }
}
