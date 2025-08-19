package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root;

import X.AbstractC2274651Dts;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC763980TrF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ChapterParentScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterParentScene.class, "naviApiComponent", "getNaviApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostActivityCreated() {
        super.onPostActivityCreated();
        ((InterfaceC763980TrF) this.b.getValue(this, c[0])).Ss0();
    }

    public ChapterParentScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC763980TrF.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2274291DtI.LIZIZ(this, false, AFLambdaS375S0000000_18.get$arr$(45), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS933S0100000_49(this, 238));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f0d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
