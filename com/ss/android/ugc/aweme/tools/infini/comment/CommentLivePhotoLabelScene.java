package com.ss.android.ugc.aweme.tools.infini.comment;

import X.AbstractC2274651Dts;
import X.C1373360ljX;
import X.C1373370ljY;
import X.C1373740lk9;
import X.InterfaceC419010GOi;
import X.InterfaceC764920Tsl;
import Y.ACListenerS22S0200000_9;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CommentLivePhotoLabelScene extends UIScene<C1373370ljY, C1373360ljX> {
    public static final /* synthetic */ int h = 0;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public View c;
    public ImageView d;
    public TextView e;
    public final CreationData f;
    public int g;

    public CommentLivePhotoLabelScene(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.f = (CreationData) diContainer.LJII(null, CreationData.class);
    }

    public final void LLJJIJIIJIL(Integer num, Integer num2) {
        View view;
        if (num != null && num2 != null && (view = this.c) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = num2.intValue();
            marginLayoutParams.leftMargin = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData mutableLiveDataDj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m8_);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2lv_res_0x7f0ab9ea);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS22S0200000_9(view, this, 30));
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC764920Tsl interfaceC764920Tsl = (InterfaceC764920Tsl) ((InterfaceC419010GOi) objLJII).B41(InterfaceC764920Tsl.class);
        if (interfaceC764920Tsl != null && (mutableLiveDataDj = interfaceC764920Tsl.dj()) != null) {
            mutableLiveDataDj.observe(this.a, new C1373740lk9(new ALambdaS913S0100000_29(this, 708)));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d8c, container, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
