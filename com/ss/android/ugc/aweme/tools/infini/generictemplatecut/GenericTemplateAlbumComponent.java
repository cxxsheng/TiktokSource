package com.ss.android.ugc.aweme.tools.infini.generictemplatecut;

import X.C0QR3;
import X.C1177204cJ;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class GenericTemplateAlbumComponent extends LogicComponent<C0QR3> implements C0QR3, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final Bundle b;
    public final GenericTemplateAlbumComponent c;
    public final C680150QfK d;
    public final C680150QfK e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateAlbumComponent.class, "genericTemplateCutApi", "getGenericTemplateCutApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplatecut/panel/GenericTemplateCutApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateAlbumComponent.class, "mediaItem", "getMediaItem()Lcom/ss/ugc/aweme/pixelplastic/MediaItem;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = f;
        ((GenericTemplateCutApi) c680150QfK.getValue(this, kPropertyArr[0])).TR0((MediaItem) this.e.getValue(this, kPropertyArr[1]), "album_page", GenericTemplateCutApi.CutFrom.GenericTemplate);
        ((GenericTemplateCutApi) this.d.getValue(this, kPropertyArr[0])).LIZLLL().observe(this, new AObjectS286S0100000_16(this, 563));
        ((GenericTemplateCutApi) this.d.getValue(this, kPropertyArr[0])).eP().observe(this, new C1177204cJ(new ALambdaS900S0100000_16(this, 1052)));
    }

    public GenericTemplateAlbumComponent(ObjectContainer diContainer, Bundle bundle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = bundle;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, GenericTemplateCutApi.class);
        this.e = C680170QfM.LIZ(diContainer, MediaItem.class);
    }
}
