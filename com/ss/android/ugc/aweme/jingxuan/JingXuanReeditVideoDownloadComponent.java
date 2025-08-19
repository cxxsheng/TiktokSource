package com.ss.android.ugc.aweme.jingxuan;

import X.C05VS;
import X.C0TF3;
import X.C1237304m0;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C758430TiI;
import X.C758650Tie;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC748900TJd;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.jingxuan.JingXuanReeditVideoDownloadComponent;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class JingXuanReeditVideoDownloadComponent extends UISlotComponent<InterfaceC748900TJd, ReeditVideoDownLoadScene, C05VS, C1237304m0> implements InterfaceC748900TJd, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final C758650Tie d;
    public Disposable e;
    public Function0<Unit> f;
    public final C0TF3 g;
    public final String h;
    public volatile boolean i;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C05VS> getDefaultStates() {
        return new ALambdaS849S0100000_18(this, 18);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1237304m0> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 23);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ReeditVideoDownLoadScene> getSceneInstance() {
        return AFLambdaS298S0000000_2.get$arr$(148);
    }

    public final C758430TiI s0() {
        return (C758430TiI) this.c.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(JingXuanReeditVideoDownloadComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        C758650Tie c758650Tie = this.d;
        c758650Tie.LIZIZ = null;
        c758650Tie.LIZJ = null;
        c758650Tie.LIZLLL = null;
    }

    @Override // X.InterfaceC748900TJd
    public final void q7() {
        show();
        if (!t0()) {
            C758650Tie c758650Tie = this.d;
            if (!c758650Tie.LJ) {
                c758650Tie.LIZIZ();
            }
        }
    }

    public final boolean t0() {
        if (!s0().LJI) {
            return false;
        }
        if (FileUtils.LIZJ(s0().LJ)) {
            this.e = Single.create(new SingleOnSubscribe() { // from class: X.0TiH
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<CreationData> it) {
                    PaymentReeditData paymentReeditData;
                    String decryptionKey;
                    PaymentReeditData paymentReeditData2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.LIZ.g.LIZJ("prepareMediaData start");
                    String str = this.LIZ.s0().LJ;
                    JingXuanReeditVideoDownloadComponent jingXuanReeditVideoDownloadComponent = this.LIZ;
                    C680150QfK c680150QfK = jingXuanReeditVideoDownloadComponent.b;
                    KProperty<?>[] kPropertyArr = JingXuanReeditVideoDownloadComponent.j;
                    ReeditData reeditData = ((PublishPageParams) c680150QfK.getValue(jingXuanReeditVideoDownloadComponent, kPropertyArr[0])).a.getReeditData();
                    if (reeditData != null && (paymentReeditData = reeditData.e) != null && paymentReeditData.isPaidVideo()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.LIZ.g.LIZJ("prepareMediaData: decrypt video start");
                        JingXuanReeditVideoDownloadComponent jingXuanReeditVideoDownloadComponent2 = this.LIZ;
                        ReeditData reeditData2 = ((PublishPageParams) jingXuanReeditVideoDownloadComponent2.b.getValue(jingXuanReeditVideoDownloadComponent2, kPropertyArr[0])).a.getReeditData();
                        if (reeditData2 != null && (paymentReeditData2 = reeditData2.e) != null) {
                            decryptionKey = paymentReeditData2.getDecryptionKey();
                        } else {
                            decryptionKey = null;
                        }
                        if (VEUtils.decryptVideo(this.LIZ.s0().LJ, this.LIZ.s0().LJFF, VEUtils.decodeSpade(decryptionKey)) == 0) {
                            str = this.LIZ.s0().LJFF;
                        }
                        C0TF3 c0tf3 = this.LIZ.g;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepareMediaData: decrypt video end, cost:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        c0tf3.LIZJ(StringBuilderCache.release(sb));
                    }
                    IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
                    Activity activityLJ = C2274291DtI.LJ(this.LIZ);
                    JingXuanReeditVideoDownloadComponent jingXuanReeditVideoDownloadComponent3 = this.LIZ;
                    BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(activityLJ, jingXuanReeditVideoDownloadComponent3.a, ((PublishPageParams) jingXuanReeditVideoDownloadComponent3.b.getValue(jingXuanReeditVideoDownloadComponent3, kPropertyArr[0])).a.getCreationId(), CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str, 2)), false);
                    if (!(baseShortVideoContextImportMediaToCreationData instanceof CreationData)) {
                        C0GEE.LIZ(it, new ClassCastException());
                    } else {
                        C0GEE.LIZIZ(it, baseShortVideoContextImportMediaToCreationData);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 50), 7), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 51), 7));
            return true;
        }
        this.g.LIZ("prepareMediaData downloadFile not exists");
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        hide();
        C0TF3 c0tf3 = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo: ");
        sb.append(s0());
        sb.append(" isUsable: ");
        sb.append(s0().LJI);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        if (!t0()) {
            if (s0().LJI) {
                C758650Tie c758650Tie = this.d;
                c758650Tie.LIZ(s0().LIZ, s0().LIZIZ, s0().LIZJ);
                c758650Tie.LIZIZ = new ALambdaS849S0100000_18(this, 20);
                c758650Tie.LIZJ = new ALambdaS849S0100000_18(this, 21);
                c758650Tie.LIZLLL = new ALambdaS902S0100000_18(this, 49);
            }
            if (NetworkUtils.getNetworkType(C2274291DtI.LJ(this)) == NetworkUtils.NetworkType.WIFI && !t0()) {
                C758650Tie c758650Tie2 = this.d;
                if (!c758650Tie2.LJ) {
                    c758650Tie2.LIZIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC748900TJd
    public final void y5(Function0<Unit> function0) {
        this.f = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JingXuanReeditVideoDownloadComponent(JingXuanVideoPublishRoot parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 19));
        this.d = new C758650Tie();
        this.g = new C0TF3("ReeditVideoDownloadComponent");
        this.h = "ReeditVideoDownloadComponent";
    }
}
