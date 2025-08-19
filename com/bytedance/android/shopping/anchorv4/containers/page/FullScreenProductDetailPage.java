package com.bytedance.android.shopping.anchorv4.containers.page;

import X.C0B0T;
import X.C0DVZ;
import X.C328960CoF;
import X.C331160Crn;
import X.C331740Csj;
import X.C331890Csy;
import X.C332600Cu7;
import X.C333640Cvn;
import X.C333840Cw7;
import X.C333910CwE;
import X.C335180CyH;
import X.InterfaceC327630Cm6;
import X.InterfaceC331830Css;
import X.InterfaceC331900Csz;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ec.core.frontier.WsConnectionManager;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.jedi.arch.ISubscriber;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class FullScreenProductDetailPage extends BaseProductDetailPage {
    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void LJIIL() {
        LJIILL();
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C328960CoF.LIZ.getClass();
        SceneInfo sceneInfo = C328960CoF.LIZJ;
        C0DVZ c0dvz = C328960CoF.LIZIZ;
        if (sceneInfo != null && c0dvz != null) {
            WsConnectionManager.INSTANCE.unregister(sceneInfo, c0dvz);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.FullScreenProductDetailPage$subscribeViewModelAsync$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getSearchSuggest();
            }
        }, null, new ALambdaS944S0100000_7(this, 89), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.FullScreenProductDetailPage$subscribeViewModelAsync$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getComponentVOS();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.FullScreenProductDetailPage$subscribeViewModelAsync$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getLastPageState();
            }
        }, null, new ALambdaS995S0100000_7(this, 9), 4, null);
    }

    public final void LJIILL() {
        View viewLIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZ = C332600Cu7.LIZ();
        C331740Csj c331740Csj = this.k;
        if (c331740Csj != null && (viewLIZ = c331740Csj.LIZ()) != null) {
            ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                C335180CyH.LIZ.getClass();
                if (C335180CyH.LIZIZ()) {
                    if (C331160Crn.LJ || !LJIIIIZZ().M) {
                        iLIZ = 0;
                    }
                } else {
                    C333840Cw7.LIZ.getClass();
                    if (C333840Cw7.LIZ()) {
                        iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4);
                    }
                }
                marginLayoutParams.topMargin = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, marginLayoutParams);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage
    public final void onCreate() throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        C331740Csj c331740Csj;
        View view;
        ViewGroup.LayoutParams layoutParams;
        super.onCreate();
        if (ECAppInfoService.INSTANCE.fontLargeScale() && (c331740Csj = this.k) != null && (view = c331740Csj.LJIIIZ) != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = (int) (layoutParams.width * 1.13d);
            layoutParams.height = (int) (layoutParams.height * 1.13d);
        }
        InterfaceC331830Css interfaceC331830CssLJI = this.r.LJI();
        if (interfaceC331830CssLJI != null) {
            interfaceC331830CssLJI.LJIILIIL(0, true);
        }
        InterfaceC331900Csz interfaceC331900Csz = (InterfaceC331900Csz) this.r.LIZ.LJI.LIZ(InterfaceC331900Csz.class);
        if (interfaceC331900Csz != null) {
            interfaceC331900Csz.LJJJJL();
        }
        LJIILL();
        LJIIIIZZ().lm1(true);
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LIZIZ(1.0f);
        }
        EventBusWrapper.post(new C331890Csy());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenProductDetailPage(FragmentActivity context, C0B0T lifecycleOwner, ViewModelStore viewModelStore, String viewModelKey, AnchorV4Param anchorV4Param, Bundle bundle, C333910CwE containerAbility) {
        super(context, lifecycleOwner, viewModelStore, viewModelKey, anchorV4Param, bundle, containerAbility);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
    }
}
