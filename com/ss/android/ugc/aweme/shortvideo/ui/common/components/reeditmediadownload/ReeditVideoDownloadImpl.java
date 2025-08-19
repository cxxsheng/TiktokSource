package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C0GEE;
import X.C1883160yzn;
import X.C758410TiG;
import X.C758650Tie;
import X.InterfaceC679930Qey;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseJumpResultListener;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ReeditVideoDownloadImpl implements IDiagnoseVideoDownloadService {
    public static volatile ReeditVideoDownloadImpl LJIIIZ;
    public ReeditData LIZ;
    public Activity LIZIZ = ActivityStack.getTopActivity();
    public final String LIZJ;
    public Disposable LIZLLL;
    public final C758650Tie LJ;
    public String LJFF;
    public ICoverChooseJumpResultListener LJI;
    public final Lazy LJII;
    public InterfaceC679930Qey LJIIIIZZ;

    public static ReeditVideoDownloadImpl LIZJ() {
        if (LJIIIZ == null) {
            synchronized (ReeditVideoDownloadImpl.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new ReeditVideoDownloadImpl();
                }
            }
        }
        return LJIIIZ;
    }

    public final C758410TiG LIZLLL() {
        return (C758410TiG) this.LJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService
    public final void onDestroy() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        this.LJI = null;
        C758650Tie c758650Tie = this.LJ;
        c758650Tie.LIZIZ = null;
        c758650Tie.LIZJ = null;
        c758650Tie.LIZLLL = null;
    }

    public ReeditVideoDownloadImpl() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = string;
        this.LJ = new C758650Tie();
        this.LJFF = "";
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 238));
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = "加载中";
        c1883160yzn.LIZIZ = false;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(topActivity, 1806, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        this.LJIIIIZZ = interfaceC679930QeyLIZ;
    }

    public final boolean LJ() {
        if (!LIZLLL().LJI || !FileUtils.LIZJ(LIZLLL().LJ)) {
            return false;
        }
        this.LIZLLL = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditVideoDownloadImpl$prepareMediaData$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<CreationData> it) {
                UrlModel urlModel;
                List<String> urlList;
                String str;
                PaymentReeditData paymentReeditData;
                String decryptionKey;
                PaymentReeditData paymentReeditData2;
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = this.LIZ.LIZLLL().LJ;
                ReeditData reeditData = this.LIZ.LIZ;
                if (reeditData != null && (paymentReeditData = reeditData.e) != null && paymentReeditData.isPaidVideo()) {
                    ReeditData reeditData2 = this.LIZ.LIZ;
                    if (reeditData2 != null && (paymentReeditData2 = reeditData2.e) != null) {
                        decryptionKey = paymentReeditData2.getDecryptionKey();
                    } else {
                        decryptionKey = null;
                    }
                    if (VEUtils.decryptVideo(this.LIZ.LIZLLL().LJ, this.LIZ.LIZLLL().LJFF, VEUtils.decodeSpade(decryptionKey)) == 0) {
                        str2 = this.LIZ.LIZLLL().LJFF;
                    }
                }
                IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
                ReeditVideoDownloadImpl reeditVideoDownloadImpl = this.LIZ;
                BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(reeditVideoDownloadImpl.LIZIZ, null, reeditVideoDownloadImpl.LIZJ, CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str2, 2)), false);
                if (!(baseShortVideoContextImportMediaToCreationData instanceof CreationData)) {
                    C0GEE.LIZ(it, new ClassCastException());
                    return;
                }
                ReeditVideoDownloadImpl reeditVideoDownloadImpl2 = this.LIZ;
                CreationData creationData = (CreationData) baseShortVideoContextImportMediaToCreationData;
                ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18((SingleEmitter) it, (SingleEmitter<CreationData>) baseShortVideoContextImportMediaToCreationData, (BaseShortVideoContext) 17);
                reeditVideoDownloadImpl2.getClass();
                if (CoverFusionExperiment.INSTANCE.enable()) {
                    ReeditData reeditData3 = reeditVideoDownloadImpl2.LIZ;
                    if (reeditData3 != null && (urlModel = reeditData3.b) != null && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                        final ALambdaS232S0300000_9 aLambdaS232S0300000_9 = new ALambdaS232S0300000_9(reeditVideoDownloadImpl2, (ReeditVideoDownloadImpl) creationData, (CreationData) aLambdaS543S0200000_18, (Function0<Unit>) 47);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                        lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
                        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08ZS
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                Function1<Bitmap, Unit> function1 = aLambdaS232S0300000_9;
                                if (function1 != null) {
                                    function1.invoke(bitmap);
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                Function1<Bitmap, Unit> function1 = aLambdaS232S0300000_9;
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
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 291), 27), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 292), 27));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService
    public final void LIZ(ReeditData reeditData) {
        this.LIZ = reeditData;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService
    public final void setContext(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IDiagnoseVideoDownloadService
    public final void LIZIZ(String str, ICoverChooseJumpResultListener iCoverChooseJumpResultListener) {
        this.LJI = iCoverChooseJumpResultListener;
        this.LJFF = str;
        if (this.LJIIIIZZ == null) {
            Activity context = this.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = "加载中";
            c1883160yzn.LIZIZ = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1806, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.LJIIIIZZ = interfaceC679930QeyLIZ;
        }
        InterfaceC679930Qey interfaceC679930Qey = this.LJIIIIZZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
        if (LIZLLL().LJI) {
            C758650Tie c758650Tie = this.LJ;
            c758650Tie.LIZ(LIZLLL().LIZ, LIZLLL().LIZIZ, LIZLLL().LIZJ);
            c758650Tie.LIZIZ = new ALambdaS849S0100000_18(this, 212);
            c758650Tie.LIZJ = new ALambdaS849S0100000_18(this, 213);
        }
        if (!LJ()) {
            C758650Tie c758650Tie2 = this.LJ;
            if (!c758650Tie2.LJ) {
                c758650Tie2.LIZIZ();
            }
        }
    }
}
