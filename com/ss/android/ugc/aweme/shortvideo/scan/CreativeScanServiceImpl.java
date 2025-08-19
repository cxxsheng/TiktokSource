package com.ss.android.ugc.aweme.shortvideo.scan;

import X.C0RLU;
import X.C0RN7;
import X.C3057010i;
import X.C423120Gbj;
import X.C697550RHq;
import X.C698490RLg;
import X.InterfaceC698430RLa;
import X.InterfaceC698510RLi;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.ab.ScanQuestionEnableExp;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.IVisualSearchService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.history.ScanHistoryRepo;
import com.ss.android.ugc.aweme.shortvideo.scan.picture.ScanPictureServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.QRCodeResultHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS4S3200000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS8S2300000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CreativeScanServiceImpl implements InterfaceC698510RLi {
    public final InterfaceC698430RLa LIZ;

    @Override // X.InterfaceC698510RLi
    public final boolean isEnable() {
        return C3057010i.LIZ();
    }

    @Override // X.InterfaceC698510RLi
    public final boolean LJ() {
        if (C3057010i.LIZ() && ScanQuestionEnableExp.isOpen()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC698510RLi
    public final Class<? extends FragmentActivity> LIZJ() {
        IVisualSearchService iVisualSearchServiceG;
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
        if (iSearchService != null && (iVisualSearchServiceG = iSearchService.g()) != null) {
            return iVisualSearchServiceG.LIZ();
        }
        return null;
    }

    public CreativeScanServiceImpl() {
        C698490RLg scanContext = C698490RLg.LIZ;
        Intrinsics.checkNotNullParameter(scanContext, "scanContext");
        if (!C0RLU.LIZLLL) {
            C0RLU.LIZIZ = scanContext;
            C0RLU.LIZLLL = true;
            C0RLU.LIZ = new ScanPictureServiceImpl();
            C0RLU.LIZJ = new ScanHistoryRepo();
        }
        this.LIZ = C0RLU.LIZ();
    }

    @Override // X.InterfaceC698510RLi
    public final Observable<List<ScanHistory>> LIZ() {
        Observable map = C0RLU.LIZIZ().LIZ().map(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(ReportExperiment.MASK_REPORT), 8));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC698510RLi
    public final Observable<Unit> LIZIZ(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return C0RLU.LIZIZ().LIZIZ(ids);
    }

    @Override // X.InterfaceC698510RLi
    public final void LJI(FragmentActivity activity, Object result, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        new QRCodeResultHandler(activity, C697550RHq.LIZ, null, null, null, null).SK((QRCodeItem) result, false, enterFrom, enterMethod, true);
    }

    @Override // X.InterfaceC698510RLi
    public final Observable<ArrayList<?>> LJFF(FragmentActivity activity, final String str, String enterFrom, final String enterMethod, final Bitmap bitmap, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Observable<ArrayList<?>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.CreativeScanServiceImpl$scanOnlyQrCode$result$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<ArrayList<?>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ScanPictureServiceImpl scanPictureServiceImplLIZJ = C0RLU.LIZJ();
                String str2 = enterMethod;
                String str3 = str;
                Bitmap bitmap2 = bitmap;
                boolean z2 = z;
                this.LIZ.config();
                scanPictureServiceImplLIZJ.LIZIZ(str2, str3, 0, 0, 0L, null, bitmap2, z2, C0RN7.LIZ.LJIILIIL()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS98S1200000_16(enterMethod, (String) emitter, (ObservableEmitter<ArrayList<?>>) bitmap, (Bitmap) 11), 32), new AConsumerS103S0100000_16((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.CreativeScanServiceImpl$scanOnlyQrCode$result$1$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        emitter.tryOnError(th);
                        return Unit.INSTANCE;
                    }
                }, 32));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC698510RLi
    public final Observable<Unit> LJII(FragmentActivity activity, final String str, final String enterFrom, final String enterMethod, final Bitmap bitmap, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        final QRCodeResultHandler qRCodeResultHandler = new QRCodeResultHandler(activity, C697550RHq.LIZ, null, null, null, null);
        Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.CreativeScanServiceImpl$scanQrCode$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0RLU.LIZJ().LIZIZ(enterMethod, str, 0, 0, 0L, null, bitmap, z, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS8S2300000_16(enterMethod, (String) qRCodeResultHandler, (QRCodeResultHandler) enterFrom, (String) emitter, (ObservableEmitter<Unit>) bitmap, (Bitmap) 3), 32), new AConsumerS103S0100000_16((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 563), 32));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC698510RLi
    public final void LIZLLL(Activity activity, String picPath, String scanId, String str, List<ScanResultCrop> list, ShortVideoContext shortVideoContext, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(picPath, "picPath");
        Intrinsics.checkNotNullParameter(scanId, "scanId");
        IVideoComposerService.DefaultImpls.preview$default(VideoComposerServiceImpl.LIZ(), activity, VideoComposerDslKt.videoComposer(new ALambdaS4S3200000_12(shortVideoContext, (ShortVideoContext) picPath, scanId, str, (String) list, (List<ScanResultCrop>) 2)), new ALambdaS44S0210000_16(this, shortVideoContext, z, 9), null, 8, null);
    }
}
