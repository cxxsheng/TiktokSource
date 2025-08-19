package com.bytedance.ies.ugc.aweme.photos.service;

import X.InterfaceC1656550t6I;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.scale.PhotosScaleServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosScaleService implements IPhotosScaleService {
    public static final PhotosScaleService INSTANCE = new PhotosScaleService();
    public final /* synthetic */ IPhotosScaleService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LIZIZ(LifecycleOwner lifecycle, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LIZIZ(lifecycle, observer);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LIZJ(Aweme aweme, Integer num, String str) {
        return this.LIZ.LIZJ(aweme, num, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LIZLLL(Map<String, Object> messgeMap) {
        Intrinsics.checkNotNullParameter(messgeMap, "messgeMap");
        this.LIZ.LIZLLL(messgeMap);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJ(boolean z, PhotoScaleScene scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LJ(z, scene, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJFF(boolean z) {
        this.LIZ.LJFF(z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    @Deprecated(message = "优先使用上面的函数，拿不到 aweme 才调用这个")
    public final boolean LJI(PhotoScaleScene scene, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        return this.LIZ.LJI(scene, callBack);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJII(boolean z) {
        this.LIZ.LJII(z);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJIIIIZZ(Observer<Pair<Integer, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJIIIIZZ(observer);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIJ(PhotoScaleScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJIIJ(scene);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIILIIL(Integer num, String str) {
        return this.LIZ.LJIILIIL(num, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final InterfaceC1656550t6I LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final int LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIZILJ(int i) {
        return this.LIZ.LJIIZILJ(i);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIJ(Aweme aweme, PhotoScaleScene scene, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        return this.LIZ.LJIJ(aweme, scene, callBack);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public boolean isFlexibleScreen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.isFlexibleScreen(context);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void resetState() {
        this.LIZ.resetState();
    }

    public PhotosScaleService() {
        IPhotosScaleService iPhotosScaleServiceLJIJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotosScaleService.class, false);
        if (serviceFromMap != null) {
            iPhotosScaleServiceLJIJI = (IPhotosScaleService) serviceFromMap;
        } else {
            iPhotosScaleServiceLJIJI = PhotosScaleServiceImpl.LJIJI();
        }
        this.LIZ = iPhotosScaleServiceLJIJI;
    }
}
