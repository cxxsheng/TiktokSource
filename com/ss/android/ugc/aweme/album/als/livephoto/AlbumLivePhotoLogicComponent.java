package com.ss.android.ugc.aweme.album.als.livephoto;

import X.C099G;
import X.C1868270ybm;
import X.C525890Kd6;
import X.C526040KdL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC526000KdH;
import X.InterfaceC526010KdI;
import X.InterfaceC676920Qa7;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS5S1410000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public final class AlbumLivePhotoLogicComponent extends LogicComponent<InterfaceC526000KdH> implements InterfaceC526000KdH, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final Lazy e;
    public final Lazy f;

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

    public final ChooseMediaViewModel t0() {
        return (ChooseMediaViewModel) this.b.getValue(this, g[0]);
    }

    public final boolean x0() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumLivePhotoLogicComponent.class, "viewModel", "getViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumLivePhotoLogicComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/album/als/eventDispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AlbumLivePhotoLogicComponent.class, "albumFolderViewModel", "getAlbumFolderViewModel()Lcom/ss/android/ugc/aweme/album/ui/fragment/folder/AlbumFolderViewModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().q.observe(this, new C525890Kd6(new ALambdaS896S0100000_12(this, 109)));
        ((InterfaceC676920Qa7) this.c.getValue(this, g[1])).O4().LIZ(new InterfaceC526010KdI() { // from class: com.ss.android.ugc.aweme.album.als.livephoto.AlbumLivePhotoLogicComponent$onCreate$listener$1
            @Override // X.InterfaceC676910Qa6
            public final void getPriority() {
            }

            @Override // X.InterfaceC526010KdI
            public final void onFinish() {
                AlbumLivePhotoRepo.LIZ();
                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS537S0200000_12(this.a, this, 18));
            }
        });
    }

    public AlbumLivePhotoLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC676920Qa7.class);
        this.d = C680170QfM.LIZIZ(diContainer, C526040KdL.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(56));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 43));
    }

    public static int s0(int i) {
        if (i > 10000) {
            return LivePhotoEditExperiments.DEFAULT;
        }
        if (i > 5000) {
            return 400;
        }
        if (i > 1000) {
            return CameraPositionSearchWaitTime.DEFAULT;
        }
        if (i > 500) {
            return 100;
        }
        if (i > 100) {
            return 40;
        }
        return Math.min(20, i);
    }

    public final void u0(C099G c099g, String str, ArrayList<MyMediaModel> arrayList, boolean z) {
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[innerUpdateLivePhotoMediaList] folder:");
        String str2 = null;
        if (c099g != null) {
            str2 = c099g.LIZ;
        }
        sb.append(str2);
        sb.append(" folderKey:");
        sb.append(str);
        sb.append(" livePhotoList:");
        sb.append(arrayList.size());
        c1868270ybm.LIZIZ("AlbumLivePhotoApi", StringBuilderCache.release(sb));
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS5S1410000_12(this, c099g, this, str, arrayList, z, 0));
    }
}
