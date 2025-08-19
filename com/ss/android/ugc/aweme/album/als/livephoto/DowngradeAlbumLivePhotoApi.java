package com.ss.android.ugc.aweme.album.als.livephoto;

import X.C525900Kd7;
import X.C526040KdL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC526000KdH;
import X.InterfaceC526010KdI;
import X.InterfaceC676920Qa7;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public final class DowngradeAlbumLivePhotoApi extends LogicComponent<InterfaceC526000KdH> implements InterfaceC526000KdH, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final Lazy e;
    public final AtomicBoolean f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DowngradeAlbumLivePhotoApi.class, "viewModel", "getViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DowngradeAlbumLivePhotoApi.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/album/als/eventDispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DowngradeAlbumLivePhotoApi.class, "albumFolderViewModel", "getAlbumFolderViewModel()Lcom/ss/android/ugc/aweme/album/ui/fragment/folder/AlbumFolderViewModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = h;
        ((ChooseMediaViewModel) c680150QfK.getValue(this, kPropertyArr[0])).q.observe(this, new C525900Kd7(new ALambdaS896S0100000_12(this, 111)));
        ((InterfaceC676920Qa7) this.c.getValue(this, kPropertyArr[1])).O4().LIZ(new InterfaceC526010KdI() { // from class: com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$onCreate$listener$1
            @Override // X.InterfaceC676910Qa6
            public final void getPriority() {
            }

            @Override // X.InterfaceC526010KdI
            public final void onFinish() {
                AlbumLivePhotoRepo.LIZ();
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS537S0200000_12(this.a, this, 20));
            }
        });
    }

    public DowngradeAlbumLivePhotoApi(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC676920Qa7.class);
        this.d = C680170QfM.LIZIZ(diContainer, C526040KdL.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(58));
        this.f = new AtomicBoolean(false);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 44));
    }
}
