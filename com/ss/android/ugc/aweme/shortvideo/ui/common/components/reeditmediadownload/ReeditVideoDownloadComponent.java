package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C0GEE;
import X.C0T54;
import X.C0TF3;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C758440TiJ;
import X.C758650Tie;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC748900TJd;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.als.LogicComponent;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ReeditVideoDownloadComponent extends LogicComponent<InterfaceC748900TJd> implements InterfaceC748900TJd, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public InterfaceC679930Qey d;
    public final C758650Tie e;
    public Disposable f;
    public final C0TF3 g;
    public final String h;
    public volatile boolean i;
    public volatile Function0<Unit> j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC748900TJd
    public final boolean L0() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.InterfaceC748900TJd
    public final void q7() {
        if (!u0()) {
            C758650Tie c758650Tie = this.e;
            if (!c758650Tie.LJ) {
                c758650Tie.LIZIZ();
            }
        }
    }

    public final C758440TiJ s0() {
        return (C758440TiJ) this.c.getValue();
    }

    public final PublishPageParams t0() {
        return (PublishPageParams) this.b.getValue(this, k[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReeditVideoDownloadComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC679930Qey interfaceC679930Qey = this.d;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        C758650Tie c758650Tie = this.e;
        c758650Tie.LIZIZ = null;
        c758650Tie.LIZJ = null;
        c758650Tie.LIZLLL = null;
    }

    public final boolean u0() {
        if (!s0().LJI) {
            return false;
        }
        if (FileUtils.LIZJ(s0().LJ)) {
            this.f = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditVideoDownloadComponent$prepareMediaData$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<CreationData> it) {
                    boolean z;
                    InfiniPackData infiniPackData;
                    UrlModel urlModel;
                    List<String> urlList;
                    String str;
                    String coverUrl;
                    PaymentReeditData paymentReeditData;
                    PaymentReeditData paymentReeditData2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.LIZ.g.LIZJ("prepareMediaData start");
                    String str2 = this.LIZ.s0().LJ;
                    ReeditData reeditData = this.LIZ.t0().a.getReeditData();
                    if (reeditData != null && (paymentReeditData2 = reeditData.e) != null && paymentReeditData2.isPaidVideo()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String decryptionKey = null;
                    if (z) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.LIZ.g.LIZJ("prepareMediaData: decrypt video start");
                        ReeditData reeditData2 = this.LIZ.t0().a.getReeditData();
                        if (reeditData2 != null && (paymentReeditData = reeditData2.e) != null) {
                            decryptionKey = paymentReeditData.getDecryptionKey();
                        }
                        if (VEUtils.decryptVideo(this.LIZ.s0().LJ, this.LIZ.s0().LJFF, VEUtils.decodeSpade(decryptionKey)) == 0) {
                            str2 = this.LIZ.s0().LJFF;
                        }
                        C0TF3 c0tf3 = this.LIZ.g;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepareMediaData: decrypt video end, cost:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        c0tf3.LIZJ(StringBuilderCache.release(sb));
                    }
                    IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
                    Activity activityLJ = C2274291DtI.LJ(this.LIZ);
                    ReeditVideoDownloadComponent reeditVideoDownloadComponent = this.LIZ;
                    BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(activityLJ, reeditVideoDownloadComponent.a, reeditVideoDownloadComponent.t0().a.getCreationId(), CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str2, 2)), false);
                    if (!(baseShortVideoContextImportMediaToCreationData instanceof CreationData)) {
                        C0GEE.LIZ(it, new ClassCastException());
                        return;
                    }
                    ReeditVideoDownloadComponent reeditVideoDownloadComponent2 = this.LIZ;
                    CreationData creationData = (CreationData) baseShortVideoContextImportMediaToCreationData;
                    ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18((SingleEmitter) it, (SingleEmitter<CreationData>) baseShortVideoContextImportMediaToCreationData, (BaseShortVideoContext) 16);
                    reeditVideoDownloadComponent2.getClass();
                    if (CoverFusionExperiment.INSTANCE.enable() && reeditVideoDownloadComponent2.t0().a.getBusinessType().LIZIZ && C0T54.LJ(reeditVideoDownloadComponent2.t0().a) && ((infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) == null || (coverUrl = infiniPackData.getCoverUrl()) == null || coverUrl.length() == 0)) {
                        ReeditData reeditData3 = reeditVideoDownloadComponent2.t0().a.getReeditData();
                        if (reeditData3 != null && (urlModel = reeditData3.b) != null && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                            final ALambdaS241S0300000_18 aLambdaS241S0300000_18 = new ALambdaS241S0300000_18(reeditVideoDownloadComponent2, (ReeditVideoDownloadComponent) creationData, (CreationData) aLambdaS543S0200000_18, (Function0<Unit>) 38);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                            lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
                            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08ZR
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    Function1<Bitmap, Unit> function1 = aLambdaS241S0300000_18;
                                    if (function1 != null) {
                                        function1.invoke(bitmap);
                                    }
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                    Function1<Bitmap, Unit> function1 = aLambdaS241S0300000_18;
                                    if (function1 != null) {
                                        function1.invoke(null);
                                    }
                                }
                            });
                            return;
                        }
                        aLambdaS543S0200000_18.invoke();
                        return;
                    }
                    aLambdaS543S0200000_18.invoke();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 289), 26), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 290), 26));
            return true;
        }
        this.g.LIZ("prepareMediaData downloadFile not exists");
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C0TF3 c0tf3 = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo: ");
        sb.append(s0());
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        if (!u0() && s0().LJI) {
            Context contextLJFF = C2274291DtI.LJFF(this);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZIZ = true;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.GONE);
            creativeStyleProgressBuilder.LIZ.LIZJ = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11b53b);
            this.d = CreativeStyleProgressFactory.LIZ(contextLJFF, 1306, creativeStyleProgressBuilder);
            C758650Tie c758650Tie = this.e;
            c758650Tie.LIZ(s0().LIZ, s0().LIZIZ, s0().LIZJ);
            c758650Tie.LIZIZ = new ALambdaS849S0100000_18(this, 210);
            c758650Tie.LIZLLL = new ALambdaS902S0100000_18(this, 288);
            c758650Tie.LIZJ = new ALambdaS849S0100000_18(this, 211);
        }
    }

    @Override // X.InterfaceC748900TJd
    public final void y5(Function0<Unit> function0) {
        this.j = function0;
    }

    public ReeditVideoDownloadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 209));
        this.e = new C758650Tie();
        this.g = new C0TF3("ReeditVideoDownloadComponent");
        this.h = "ReeditVideoDownloadComponent";
    }
}
