package com.ss.android.ugc.aweme.ml.video.channel.pad;

import X.C02HD;
import X.C1259950imc;
import X.C18QS;
import X.C21331418Td;
import X.C504450Jjc;
import X.C969220bDh;
import X.C997103oM;
import Y.AConsumerS99S0100000_12;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPreloadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MPFMLVideoTabLandingComponentExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PadChannelCoverExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheReadFromTypeV2;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class MLVideoTabLandingRouterListener implements IRouteListener {
    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, io.reactivex.disposables.Disposable] */
    public final void LIZ(boolean z) {
        if (!TextUtils.isEmpty(DeviceRegisterManager.getDeviceId())) {
            LIZIZ(z);
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS41S0210000_12(this, (MLVideoTabLandingRouterListener) z, (boolean) objectRef, (Ref.ObjectRef<Disposable>) 8), 70));
        }
    }

    public final void LIZIZ(boolean z) {
        if (MLChannelPreloadOpt.LIZ().LIZ() && z) {
            PreloadRepository.LIZ.getClass();
            PreloadRepository.LIZJ(true);
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (!c1259950imc.LJ || !c1259950imc.LJIIIZ("feed_boot_to_feed_request")) {
            return;
        }
        c1259950imc.LJI("feed_boot_to_feed_request", true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(tabId, "homepage_mediumvideo") && MPFMLVideoTabLandingComponentExperiment.LIZ().LJFF() == 1) {
            Lazy lazy = CacheRepository.LIZ;
            CacheRepository.LIZIZ(CacheReadFromTypeV2.PRELOAD_TASK);
            if (!C02HD.LIZ) {
                ((CopyOnWriteArrayList) C02HD.LJFF).add(new C504450Jjc(this));
            } else {
                LIZ(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle params, String tabId, String scene) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(tabId, "homepage_mediumvideo")) {
            return;
        }
        if (MPFMLVideoTabLandingComponentExperiment.LIZ().LJFF() == 0) {
            Lazy lazy = CacheRepository.LIZ;
            CacheRepository.LIZIZ(CacheReadFromTypeV2.PRELOAD_TASK);
            if (!C02HD.LIZ) {
                ((CopyOnWriteArrayList) C02HD.LJFF).add(new C504450Jjc(this));
            } else {
                LIZ(true);
            }
        }
        if (((Boolean) PadChannelCoverExperiment.LIZ.getValue()).booleanValue()) {
            Lazy lazy2 = CacheRepository.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            CacheRepository.LIZ().getClass();
            try {
                C21331418Td.LIZIZ("预加载Coverlist");
                List<String> listLIZ = ((C969220bDh) C18QS.LIZ(C18QS.LIZ).fromJson(BaseCacheRepository.LJ().getString("last_cover_list", ""), C969220bDh.class)).LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadCache 解析Coverlist, size: ");
                    sb.append(listLIZ.size());
                    sb.append(", cost: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                    if (MLChannelCacheCategoryOpt.LIZ().LJIIJJI() == 1) {
                        BaseCacheRepository.LJIIJ(listLIZ);
                    } else if (MLChannelCacheCategoryOpt.LIZ().LJIIJJI() == 2) {
                        CoverUtil.LIZ.getClass();
                        if (!CoverUtil.LJFF(listLIZ)) {
                            BaseCacheRepository.LJIIJ(listLIZ);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.BaseCacheRepository", "gcovliandpretbit", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("预加载Coverlist, error, ");
                sb2.append(th);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
    }
}
