package com.ss.android.ugc.aweme.shortvideo.scan;

import X.C0QLQ;
import X.C0RBE;
import X.C0RLU;
import X.C0RLV;
import X.C0RLY;
import X.C0RN7;
import X.C684050Qlc;
import X.C698520RLj;
import X.InterfaceC681950QiE;
import X.InterfaceC698430RLa;
import Y.AConsumerS103S0100000_16;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeExp;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.picture.ScanPictureServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.android.vesdk.utils.BitmapLoader;
import defpackage.ScanAlbumPathReadExp;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class CommonScanChosenResultImpl implements C0QLQ {
    public final FragmentActivity a;
    public final Function1<Integer, Unit> b;
    public final InterfaceC681950QiE c;
    public final C0RLV d;
    public Disposable e;
    public final Lazy f;
    public final Lazy g;
    public volatile boolean h;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
        this.h = false;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v9, types: [T, java.lang.Object, java.lang.String] */
    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        String str;
        ScanParam scanParamLJJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.h) {
            return;
        }
        this.h = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ShortVideoContext shortVideoContext = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        String stringExtra = data.getStringExtra("shoot_way");
        if (stringExtra == null) {
            stringExtra = "reality";
        }
        if (shortVideoContext != null && (scanParamLJJ = shortVideoContext.LJJ()) != null) {
            str = scanParamLJJ.k;
        } else {
            str = null;
        }
        ScanMobHelper.LJFF(stringExtra, str);
        if (data.getParcelableArrayListExtra("key_choose_media_data") == null) {
            this.h = false;
            return;
        }
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        if (parcelableArrayListExtra.isEmpty()) {
            return;
        }
        Object obj = parcelableArrayListExtra.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        MediaModel mediaModel = (MediaModel) obj;
        if (shortVideoContext == null) {
            return;
        }
        ((InterfaceC698430RLa) this.g.getValue()).LIZIZ();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (((Boolean) ScanAlbumPathReadExp.LIZ.getValue()).booleanValue()) {
            ?? fileLocalUriPath = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            objectRef.element = fileLocalUriPath;
        } else {
            ?? LJIIJ = FileAdapterUtils.LJIIJ(mediaModel);
            objectRef.element = LJIIJ;
            if (!FileUtils.LIZJ(LJIIJ)) {
                ?? ConvertUriToPath = BdFileUtils.convertUriToPath(this.a, FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath()));
                Intrinsics.checkNotNullExpressionValue(ConvertUriToPath, "convertUriToPath(...)");
                objectRef.element = ConvertUriToPath;
            }
        }
        if (!FileUtils.LIZJ((String) objectRef.element)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116726, this.a);
            this.h = false;
            return;
        }
        ScanParam scanParamLJJ2 = shortVideoContext.LJJ();
        scanParamLJJ2.getClass();
        scanParamLJJ2.d = "upload_scan";
        C684050Qlc.LIZ.getClass();
        scanParamLJJ2.LIZIZ(C684050Qlc.LIZIZ);
        if (Intrinsics.areEqual(shortVideoContext.LJJ().k, "question")) {
            C698520RLj.LIZIZ((String) objectRef.element, Integer.valueOf(mediaModel.getRotateDegree()), new VisualSearchParams(shortVideoContext.getEditReportModel().getEnterFrom(), shortVideoContext.LJJ().b, null, "choose_album", "scan_album", shortVideoContext.m6, null, "result", 0, Float.valueOf(0.6f), null, null, 1, 1, Boolean.FALSE, null, null, 0, Long.valueOf(jCurrentTimeMillis), null, null, null, Boolean.FALSE, null, null, null, "question", null, null, null, null, null, "question", null, null, null, null, null, null, null, 0, null, null), this.a);
            this.h = false;
            return;
        }
        if (SearchMultiQRCodeExp.INSTANCE.isOpen()) {
            Bitmap bitmapLoadBitmapCompat = BitmapLoader.loadBitmapCompat(VERuntime.getInstance().getContext().getContentResolver(), (String) objectRef.element, mediaModel.getWidth(), mediaModel.getHeight());
            ScanPictureServiceImpl scanPictureServiceImplLIZJ = C0RLU.LIZJ();
            int width = mediaModel.getWidth();
            int height = mediaModel.getHeight();
            long fileSize = mediaModel.getFileSize();
            String mimeType = mediaModel.getMimeType();
            ((InterfaceC698430RLa) this.g.getValue()).config();
            C0RN7 c0rn7 = C0RN7.LIZ;
            boolean zLJIJJ = c0rn7.LJIJJ();
            ((InterfaceC698430RLa) this.g.getValue()).config();
            this.e = scanPictureServiceImplLIZJ.LIZIZ("album", null, width, height, fileSize, mimeType, bitmapLoadBitmapCompat, zLJIJJ, c0rn7.LJIILIIL()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).onTerminateDetach().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS28S0500000_16(this, (CommonScanChosenResultImpl) bitmapLoadBitmapCompat, (Bitmap) shortVideoContext, (ShortVideoContext) objectRef, (Ref.ObjectRef<String>) mediaModel, (MediaModel) 7), 31), new AConsumerS103S0100000_16((Function1) new ALambdaS94S0400000_16(this, (CommonScanChosenResultImpl) shortVideoContext, (ShortVideoContext) objectRef, (Ref.ObjectRef<String>) mediaModel, (MediaModel) 26), 31));
        } else {
            this.e = C0RLU.LIZJ().LIZ(mediaModel.getWidth(), mediaModel.getFileSize(), mediaModel.getHeight(), (String) objectRef.element, mediaModel.getMimeType()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).onTerminateDetach().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS94S0400000_16(this, (CommonScanChosenResultImpl) shortVideoContext, (ShortVideoContext) objectRef, (Ref.ObjectRef<String>) mediaModel, (MediaModel) 27), 31), new AConsumerS103S0100000_16((Function1) new ALambdaS94S0400000_16(this, (CommonScanChosenResultImpl) shortVideoContext, (ShortVideoContext) objectRef, (Ref.ObjectRef<String>) mediaModel, (MediaModel) 28), 31));
        }
        ((C0RLY) this.f.getValue()).LIZLLL((String) objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonScanChosenResultImpl(FragmentActivity activity, Function1<? super Integer, Unit> function1, InterfaceC681950QiE interfaceC681950QiE, C0RLV c0rlv) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = function1;
        this.c = interfaceC681950QiE;
        this.d = c0rlv;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(567));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(566));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJ(CommonScanChosenResultImpl commonScanChosenResultImpl, ShortVideoContext shortVideoContext, Ref.ObjectRef objectRef, MediaModel mediaModel) {
        if (C0RBE.LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1177a9, commonScanChosenResultImpl.a);
            commonScanChosenResultImpl.h = false;
            Function1<Integer, Unit> function1 = commonScanChosenResultImpl.b;
            if (function1 != null) {
                function1.invoke(6);
                return;
            }
            return;
        }
        commonScanChosenResultImpl.h = false;
        String str = (String) objectRef.element;
        Integer numValueOf = Integer.valueOf(mediaModel.getRotateDegree());
        FragmentActivity fragmentActivity = commonScanChosenResultImpl.a;
        IScanExtService.Builder builder = new IScanExtService.Builder();
        builder.pageType("result");
        builder.supportPublish(C0RBE.LIZIZ(shortVideoContext) ? 1 : 0);
        builder.pageRatio(0.6f);
        builder.showBg(1);
        String enterFrom = shortVideoContext.getEditReportModel().getEnterFrom();
        if (enterFrom.length() <= 0) {
            enterFrom = shortVideoContext.LJJ().c;
        }
        builder.enterFrom(enterFrom);
        builder.enterFromSecond(shortVideoContext.LJJ().b);
        builder.qrcodeEnterMethod("scan_album");
        builder.groupId(shortVideoContext.m6);
        builder.searchFrom("choose_album");
        String str2 = shortVideoContext.LJJ().k;
        if (str2 == null) {
            str2 = "scan";
        }
        builder.scanTabName(str2);
        builder.showSelector(1);
        builder.clickSearchAt(System.currentTimeMillis());
        ScanHistory scanHistory = new ScanHistory("", 0L, str, CollectionsKt__CollectionsKt.emptyList(), numValueOf);
        IScanExtService.MobBuilder mobBuilder = new IScanExtService.MobBuilder();
        mobBuilder.setEnterFrom(ScanMobHelper.LIZIZ());
        mobBuilder.setScanType(shortVideoContext.LJJ().d);
        C698520RLj.LIZJ(fragmentActivity, builder, scanHistory, mobBuilder, false);
    }
}
