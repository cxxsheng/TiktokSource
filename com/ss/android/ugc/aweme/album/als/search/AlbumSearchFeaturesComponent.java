package com.ss.android.ugc.aweme.album.als.search;

import X.C507490JoW;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC526180KdZ;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public final class AlbumSearchFeaturesComponent extends LogicComponent<InterfaceC526180KdZ> implements InterfaceC526180KdZ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final AlbumSearchFeaturesComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public volatile boolean e;
    public final CompositeDisposable f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumSearchFeaturesComponent.class, "avAlbumModel", "getAvAlbumModel()Lcom/ss/android/ugc/aweme/album/model/AvAlbumModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumSearchFeaturesComponent.class, "chooseMediaViewModel", "getChooseMediaViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.e = false;
        ((ChooseMediaViewModel) this.d.getValue(this, g[1])).q.observe(this, new C507490JoW(new ALambdaS896S0100000_12(this, 115)));
    }

    public AlbumSearchFeaturesComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, AvAlbumModel.class);
        this.d = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.f = new CompositeDisposable();
    }
}
