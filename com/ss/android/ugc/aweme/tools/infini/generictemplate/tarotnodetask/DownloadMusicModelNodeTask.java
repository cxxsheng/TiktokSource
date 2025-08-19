package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask;

import X.C0R93;
import X.C0REJ;
import X.C0T42;
import X.C1875430ynK;
import X.C1876340yon;
import Y.AConsumerS124S0100000_37;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.property.EnableClip12830Feature;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DownloadMusicModelNodeTask extends C0REJ {
    public final InfiniMusicPreloadApi a;
    public final CompositeDisposable b;

    public DownloadMusicModelNodeTask(InfiniMusicPreloadApi infiniMusicPreloadApi) {
        Intrinsics.checkNotNullParameter(infiniMusicPreloadApi, "infiniMusicPreloadApi");
        this.a = infiniMusicPreloadApi;
        this.b = new CompositeDisposable();
    }

    @Override // X.C0REJ, X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Object obj;
        Object next;
        String json;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        super.LIZJ(args, nodeCallback);
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1875430ynK) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C1875430ynK) {
            obj = next;
        }
        C1875430ynK c1875430ynK = (C1875430ynK) obj;
        if (c1875430ynK != null && (!c1875430ynK.LIZIZ.isEmpty())) {
            boolean zLIZ = EnableClip12830Feature.LIZ();
            Gson instance = GsonUtils.LIZIZ.getINSTANCE();
            List<MaterialFeatureBean> list = c1875430ynK.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (MaterialFeatureBean materialFeatureBean : list) {
                C1876340yon c1876340yon = new C1876340yon(materialFeatureBean.getAsset());
                FeatureInfo featureInfo = materialFeatureBean.getVeFeatureInfoWrapper().getFeatureInfo();
                if (featureInfo != null) {
                    if (materialFeatureBean.getVeFeatureInfoWrapper().getNeedExtract()) {
                        c1876340yon.LIZ(featureInfo);
                    }
                    if (materialFeatureBean.getVeFeatureInfoWrapper().getNeedC3Extract()) {
                        c1876340yon.LIZJ(featureInfo);
                    }
                }
                List<ILAScanResult> scanResultList = materialFeatureBean.getIlaFeatureInfoWrapper().getScanResultList();
                if (scanResultList != null) {
                    if (materialFeatureBean.getIlaFeatureInfoWrapper().getNeedILAClip128() && !zLIZ) {
                        c1876340yon.LIZLLL(scanResultList);
                    }
                    if (materialFeatureBean.getIlaFeatureInfoWrapper().getNeedILAC3300()) {
                        c1876340yon.LIZIZ(scanResultList);
                    }
                    if (zLIZ) {
                        c1876340yon.LJ(scanResultList);
                    }
                }
                c1876340yon.LJFF();
                arrayList.add(c1876340yon.LIZIZ);
            }
            json = GsonProtectorUtils.toJson(instance, arrayList);
        } else {
            json = "";
        }
        Observable<AVMusic> observableQp0 = this.a.Qp0("AUTO_LOAD_FIRST", json);
        if (observableQp0 != null && (disposableSubscribe = observableQp0.subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(nodeCallback, 536), 46), new AConsumerS124S0100000_37((Function1) new ALambdaS913S0100000_29(nodeCallback, 923), 46))) != null) {
            this.b.add(disposableSubscribe);
        }
    }
}
