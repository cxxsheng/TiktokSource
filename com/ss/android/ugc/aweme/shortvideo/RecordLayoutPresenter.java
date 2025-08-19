package com.ss.android.ugc.aweme.shortvideo;

import X.C0R00;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordLayoutPresenter {
    public final ObjectContainer LIZ;
    public final FragmentActivity LIZIZ;
    public final InterfaceC687550QrG LIZJ;
    public final Function0<InterfaceC692890Qzs> LIZLLL;
    public final ShortVideoContext LJ;
    public final C0R00 LJFF;
    public final Function1<View, Unit> LJI;
    public final CameraShootSource LJII;
    public final Lazy LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public RecordListenerImpl LJIIJ;

    public final void LIZ() {
        this.LJFF.setCameraShootSource(this.LJII);
        RecordListenerImpl recordListenerImpl = new RecordListenerImpl(this.LIZ, this.LJFF, this.LJ, this.LIZLLL, this.LIZJ, this.LJI);
        this.LJFF.setRecordListener(recordListenerImpl);
        this.LJIIJ = recordListenerImpl;
        ObjectContainerExtensionsKt.LIZIZ(this.LIZ, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 407));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordLayoutPresenter(ObjectContainer diContainer, FragmentActivity fragmentActivity, InterfaceC687550QrG cameraApi, Function0<? extends InterfaceC692890Qzs> recordControlApi, ShortVideoContext shortVideoContext, C0R00 recordLayout, Function1<? super View, Unit> takePhotoListener, CameraShootSource cameraShootSource) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(recordLayout, "recordLayout");
        Intrinsics.checkNotNullParameter(takePhotoListener, "takePhotoListener");
        this.LIZ = diContainer;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = cameraApi;
        this.LIZLLL = recordControlApi;
        this.LJ = shortVideoContext;
        this.LJFF = recordLayout;
        this.LJI = takePhotoListener;
        this.LJII = cameraShootSource;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(475));
        this.LJIIIZ = new CompositeDisposable();
    }
}
