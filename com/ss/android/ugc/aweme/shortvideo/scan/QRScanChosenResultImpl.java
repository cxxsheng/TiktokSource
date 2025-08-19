package com.ss.android.ugc.aweme.shortvideo.scan;

import X.C0QLQ;
import X.C0RLU;
import X.C0RLV;
import X.C0RLY;
import X.C0RN7;
import X.C684050Qlc;
import X.InterfaceC684570QmS;
import X.InterfaceC698430RLa;
import Y.AConsumerS103S0100000_16;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeExp;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.picture.ScanPictureServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.android.vesdk.utils.BitmapLoader;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class QRScanChosenResultImpl implements C0QLQ {
    public final FragmentActivity a;
    public final Function1<Integer, Unit> b;
    public final C0RLV c;
    public final InterfaceC684570QmS d;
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

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        String str;
        ScanParam scanParamLJJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.h) {
            return;
        }
        this.h = true;
        System.currentTimeMillis();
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
        String strLJIIJ = FileAdapterUtils.LJIIJ(mediaModel);
        if (!FileUtils.LIZJ(strLJIIJ)) {
            strLJIIJ = BdFileUtils.convertUriToPath(this.a, FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath()));
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "convertUriToPath(...)");
        }
        if (!FileUtils.LIZJ(strLJIIJ)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116726, this.a);
            this.h = false;
            return;
        }
        ScanParam scanParamLJJ2 = shortVideoContext.LJJ();
        if (scanParamLJJ2 != null) {
            scanParamLJJ2.d = "upload_scan";
            C684050Qlc.LIZ.getClass();
            scanParamLJJ2.LIZIZ(C684050Qlc.LIZIZ);
        }
        if (SearchMultiQRCodeExp.INSTANCE.isOpen()) {
            Bitmap bitmapLoadBitmapCompat = BitmapLoader.loadBitmapCompat(VERuntime.getInstance().getContext().getContentResolver(), strLJIIJ, mediaModel.getWidth(), mediaModel.getHeight());
            ScanPictureServiceImpl scanPictureServiceImplLIZJ = C0RLU.LIZJ();
            int width = mediaModel.getWidth();
            int height = mediaModel.getHeight();
            long fileSize = mediaModel.getFileSize();
            String mimeType = mediaModel.getMimeType();
            ((InterfaceC698430RLa) this.g.getValue()).config();
            C0RN7 c0rn7 = C0RN7.LIZ;
            boolean zLJIJJ = c0rn7.LJIJJ();
            ((InterfaceC698430RLa) this.g.getValue()).config();
            this.e = scanPictureServiceImplLIZJ.LIZIZ("album", null, width, height, fileSize, mimeType, bitmapLoadBitmapCompat, zLJIJJ, c0rn7.LJIILIIL()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).onTerminateDetach().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(this, bitmapLoadBitmapCompat, 216), 33), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 548), 33));
        } else {
            this.e = C0RLU.LIZJ().LIZ(mediaModel.getWidth(), mediaModel.getFileSize(), mediaModel.getHeight(), strLJIIJ, mediaModel.getMimeType()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).onTerminateDetach().subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 549), 33), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 550), 33));
        }
        ((C0RLY) this.f.getValue()).LIZLLL(strLJIIJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QRScanChosenResultImpl(FragmentActivity activity, Function1<? super Integer, Unit> function1, C0RLV c0rlv, InterfaceC684570QmS interfaceC684570QmS) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = function1;
        this.c = c0rlv;
        this.d = interfaceC684570QmS;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(569));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(568));
    }
}
