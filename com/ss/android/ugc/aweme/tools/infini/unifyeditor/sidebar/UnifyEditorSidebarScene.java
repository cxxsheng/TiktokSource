package com.ss.android.ugc.aweme.tools.infini.unifyeditor.sidebar;

import X.AbstractC767960Txf;
import X.C767930Txc;
import X.C767980Txh;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class UnifyEditorSidebarScene extends AbstractC767960Txf implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final StateContainer<C767930Txc> b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.sidebar.UnifyEditorSidebarScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C767930Txc) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 904), 2, null);
        UIScene.observe$default(this, this.b, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.sidebar.UnifyEditorSidebarScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C767930Txc) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 905), 2, null);
    }

    public UnifyEditorSidebarScene(ObjectContainer diContainer, MutableStateContainer sidebarUIState, C767980Txh sidebarUIAction) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(sidebarUIState, "sidebarUIState");
        Intrinsics.checkNotNullParameter(sidebarUIAction, "sidebarUIAction");
        this.a = diContainer;
        this.b = sidebarUIState;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 875));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eba, container, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            try {
                iDip2Px = requireActivity().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e91);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.si.uni14", "ocv", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                iDip2Px = (int) UIUtils.dip2Px(8.0f);
            }
            marginLayoutParams.topMargin = iDip2Px;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
