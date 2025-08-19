package com.bytedance.ies.ugc.aweme.photos.service.scale;

import X.C144100a4;
import X.C145400aH;
import X.C145600aJ;
import X.C1660490tCe;
import X.C21629519e6;
import X.C284370AyW;
import X.C395500FVx;
import X.InterfaceC1656550t6I;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.ab.PhotoScaleStackOptAB;
import com.bytedance.ies.ugc.aweme.ab.PinchScaleConfig;
import com.bytedance.ies.ugc.aweme.ab.PinchScaleScene;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.config.ProductPhotoSupportScaling;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosScaleServiceImpl implements IPhotosScaleService {
    public static volatile PhotosScaleServiceImpl LJFF;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LIZLLL;
    public final C395500FVx<Pair<Integer, Boolean>> LIZ = new C395500FVx<>();
    public final Map<Integer, Boolean> LJ = new LinkedHashMap();

    public static PhotosScaleServiceImpl LJIJI() {
        if (LJFF == null) {
            synchronized (PhotosScaleServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new PhotosScaleServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final InterfaceC1656550t6I LJIILJJIL() {
        return PinchGuideManager.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIJJI() {
        PinchScaleConfig pinchScaleConfig = C284370AyW.LIZ;
        return C284370AyW.LIZ.getQuitOneStep();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final int LJIILL() {
        PinchScaleConfig pinchScaleConfig = C284370AyW.LIZ;
        return C284370AyW.LIZ.getBottomBarStyle();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIILLIIL() {
        PinchScaleConfig pinchScaleConfig = C284370AyW.LIZ;
        return C284370AyW.LIZ.getEnterOneStep();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void resetState() {
        this.LIZLLL = null;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZ.postValue(TuplesKt.to(0, Boolean.FALSE));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJFF(boolean z) {
        this.LIZIZ = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LIZLLL(Map<String, Object> messgeMap) {
        Intrinsics.checkNotNullParameter(messgeMap, "messgeMap");
        CrashlyticsWrapper.logExcludePoorDevice("OnPhotoPinchScaleLog", messgeMap.toString());
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJIIIIZZ(Observer<Pair<Integer, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.removeObserver(observer);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean isFlexibleScreen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIJ(PhotoScaleScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PhotoScaleScene.UNKNOWN) {
            return false;
        }
        int i = C145400aH.LIZ;
        if ((i == 1 || i == 3) && scene == PhotoScaleScene.POI) {
            return true;
        }
        if (i == 2 || i == 3) {
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIZILJ(int i) {
        Boolean bool = (Boolean) ((LinkedHashMap) this.LJ).get(Integer.valueOf(i));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LIZ(Aweme aweme) {
        if (aweme == null || aweme.isMixAweme() || aweme.isAd() || C21629519e6.LJJJJJ(aweme) || aweme.isStory() || aweme.isOriginText || C21629519e6.LJJIJIIJIL(aweme)) {
            return false;
        }
        if ((!C21629519e6.LJJJIL(aweme) && !C21629519e6.LJJIFFI(aweme)) || C1660490tCe.LJII(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIIL(Aweme aweme) {
        SimplePromotion promotion;
        boolean z = false;
        if (aweme == null) {
            return false;
        }
        if (ProductPhotoSupportScaling.LIZ() && C21629519e6.LJJJJJ(aweme) && (promotion = aweme.getPromotion()) != null && promotion.getEnableImageAnchorZoom()) {
            return true;
        }
        if (!C144100a4.LIZ) {
            return false;
        }
        if (C21629519e6.LJJJIL(aweme) && !C21629519e6.LJJIJIIJIL(aweme)) {
            if (C1660490tCe.LJII(aweme)) {
                z = !C145600aJ.LIZ;
            }
        } else {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJII(boolean z) {
        Function0<Unit> function0;
        if (((Boolean) PhotoScaleStackOptAB.LIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.logExcludePoorDevice(4, "PhotosScaleServiceImpl", "setViewpagerScrolling:[mScrolling:" + this.LIZJ + ",scrolling:" + z + ",mCallback:" + this.LIZLLL + "],stack trace:" + Log.getStackTraceString(new Throwable()));
        }
        this.LIZJ = z;
        if (!z && (function0 = this.LIZLLL) != null) {
            try {
                function0.invoke();
                this.LIZLLL = null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.se.sca16.pho42", "sevie7scr10", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logExcludePoorDevice(4, "PhotosScaleServiceImpl", " mCallback?.invoke() error: + t.message");
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LIZIZ(LifecycleOwner lifecycle, AObjectS170S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(lifecycle, observer);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJI(PhotoScaleScene scene, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (C144100a4.LIZ) {
            return false;
        }
        if (((Boolean) PhotoScaleStackOptAB.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setViewpagerScrolling:[mScrolling:");
            sb.append(this.LIZJ);
            sb.append(",mCallback:");
            sb.append(this.LIZLLL);
            sb.append("],stack trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.logExcludePoorDevice(4, "PhotosScaleServiceImpl", StringBuilderCache.release(sb));
        }
        if (!PhotosScaleService.INSTANCE.LJIIJ(scene)) {
            return false;
        }
        boolean z = this.LIZJ;
        if (z) {
            this.LIZLLL = callBack;
        }
        return z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIILIIL(Integer num, String str) {
        String str2;
        PinchScaleConfig pinchScaleConfig = C284370AyW.LIZ;
        if (!pinchScaleConfig.getEnable() || num == null) {
            return false;
        }
        if (num.intValue() == 0) {
            str2 = "feed";
        } else if (num.intValue() == 1) {
            str2 = "fullpage";
        } else {
            if (num.intValue() != 6) {
                return false;
            }
            str2 = "ins";
        }
        PinchScaleScene pinchScaleScene = new PinchScaleScene(str2, str);
        if (!C284370AyW.LIZ(pinchScaleConfig.getSceneWhitelist(), pinchScaleScene) || C284370AyW.LIZ(pinchScaleConfig.getSceneBlackList(), pinchScaleScene)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LIZJ(Aweme aweme, Integer num, String str) {
        if (LJIILIIL(num, str) && LIZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final void LJ(boolean z, PhotoScaleScene scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (i == 0) {
            return;
        }
        if (z && !this.LJ.containsKey(Integer.valueOf(i))) {
            this.LJ.put(Integer.valueOf(i), Boolean.valueOf(z));
        } else {
            this.LJ.remove(Integer.valueOf(i));
        }
        this.LIZ.postValue(TuplesKt.to(Integer.valueOf(i), Boolean.valueOf(z)));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosScaleService
    public final boolean LJIJ(Aweme aweme, PhotoScaleScene scene, Function0<Unit> callBack) {
        String aid;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (LJIIL(aweme)) {
            return false;
        }
        if (((Boolean) PhotoScaleStackOptAB.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setViewpagerScrolling:[mScrolling:");
            sb.append(this.LIZJ);
            sb.append(",awemeId:");
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(",mCallback:");
            sb.append(this.LIZLLL);
            sb.append("],stack trace:");
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.logExcludePoorDevice(4, "PhotosScaleServiceImpl", StringBuilderCache.release(sb));
        }
        if (!C21629519e6.LJJJIL(aweme) || !PhotosScaleService.INSTANCE.LJIIJ(scene)) {
            return false;
        }
        boolean z = this.LIZJ;
        if (z) {
            this.LIZLLL = callBack;
        }
        return z;
    }
}
