package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc;

import X.C1326220kVV;
import X.C1880080yup;
import X.C1881870yxi;
import X.C1881890yxk;
import X.C1898770zOy;
import X.C1FNM;
import X.C1G4O;
import X.C2268221DjV;
import X.C409510Fus;
import X.C540660L2f;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigRequestCacheCount;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.DataRequestManager;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionRecommend;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DataRequestManager {
    public static final ShootPositionRecommend.SicilyImageStruct LIZJ = new ShootPositionRecommend.SicilyImageStruct();
    public static final int LIZLLL = CameraPositionConfigMaxFrameSize.INSTANCE.getSize();
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final C409510Fus<String, C1881890yxk> LIZIZ = new C409510Fus<>(CameraPositionConfigRequestCacheCount.INSTANCE.getCount());

    public final String LIZLLL(C1G4O containerProxy) {
        ShootPositionRecommend.SicilyImageStruct sicilyImageStruct;
        Intrinsics.checkNotNullParameter(containerProxy, "containerProxy");
        C1881890yxk c1881890yxkLIZIZ = this.LIZIZ.LIZIZ(containerProxy.LJ().getUuid());
        if (c1881890yxkLIZIZ != null && (sicilyImageStruct = c1881890yxkLIZIZ.LIZIZ) != null) {
            return sicilyImageStruct.uri;
        }
        return null;
    }

    public static File LIZIZ(String str) {
        File fileLIZ = C1898770zOy.LIZ(C1FNM.LIZLLL.LIZ, false);
        if (!fileLIZ.exists() && !fileLIZ.mkdirs()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".jpeg");
        return C1898770zOy.LIZJ(fileLIZ, StringBuilderCache.release(sb));
    }

    public static C1881870yxi LJ(InfiniPackData infiniPackData) {
        Pair pair;
        File fileLIZIZ = LIZIZ(infiniPackData.getUuid());
        if (fileLIZIZ == null || !fileLIZIZ.exists()) {
            return null;
        }
        String absolutePath = fileLIZIZ.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(absolutePath, options);
        int i = options.outWidth;
        if (i <= 0 || options.outHeight <= 0 || (pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(options.outHeight))) == null) {
            return null;
        }
        String absolutePath2 = fileLIZIZ.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return new C1881870yxi(absolutePath2, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
    }

    public static C1881870yxi LIZ(InfiniPackData infiniPackData, String str) {
        boolean z;
        Bitmap bitmapLJFF;
        File fileLIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (bitmapLJFF = C1880080yup.LJFF(LIZLLL, str, false)) == null || (fileLIZIZ = LIZIZ(infiniPackData.getUuid())) == null) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZIZ);
        int width = bitmapLJFF.getWidth();
        int height = bitmapLJFF.getHeight();
        if (!C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLJFF, fileLIZIZ)) {
            return null;
        }
        bitmapLJFF.recycle();
        String absolutePath = fileLIZIZ.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return new C1881870yxi(absolutePath, width, height);
    }

    public final void LIZJ(final C1G4O containerProxy, Function1<? super C1881870yxi, Unit> callback) {
        Intrinsics.checkNotNullParameter(containerProxy, "containerProxy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: X.0yxl
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C1881870yxi> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DataRequestManager dataRequestManager = this.LIZ;
                InfiniPackData infiniPackDataLJ = containerProxy.LJ();
                dataRequestManager.getClass();
                C1881870yxi c1881870yxiLJ = DataRequestManager.LJ(infiniPackDataLJ);
                if (c1881870yxiLJ == null) {
                    C1881880yxj.LIZ(it, new Throwable("local frame empty"));
                } else {
                    C1881880yxj.LIZIZ(it, c1881870yxiLJ);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(callback, (Function1<? super Exception, Unit>) 582), 49), new AConsumerS124S0100000_37((Function1) new ALambdaS907S0100000_23(callback, (Function1<Object, ? extends Object>) 472), 49));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.add(disposableSubscribe);
    }

    public final void LJFF(C1G4O containerProxy, Function1<? super String, Unit> onStart, Function2<? super String, ? super List<ShootPositionCommon.ShootPosition>, Unit> onSuccess, Function1<? super String, Unit> onFail) {
        ShootPositionRecommend.SicilyImageStruct sicilyImageStruct;
        List<ShootPositionCommon.ShootPosition> list;
        Intrinsics.checkNotNullParameter(containerProxy, "containerProxy");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        final InfiniPackData infiniPackDataLJ = containerProxy.LJ();
        C1881890yxk c1881890yxkLIZIZ = this.LIZIZ.LIZIZ(infiniPackDataLJ.getUuid());
        if (c1881890yxkLIZIZ != null && c1881890yxkLIZIZ.LIZ) {
            return;
        }
        if (!C1326220kVV.LIZ(C2268221DjV.LIZIZ())) {
            onFail.invoke(infiniPackDataLJ.getUuid());
            return;
        }
        C1881890yxk c1881890yxkLIZIZ2 = this.LIZIZ.LIZIZ(infiniPackDataLJ.getUuid());
        if (c1881890yxkLIZIZ2 != null && (list = c1881890yxkLIZIZ2.LIZJ) != null) {
            onSuccess.invoke(infiniPackDataLJ.getUuid(), list);
            return;
        }
        C409510Fus<String, C1881890yxk> c409510Fus = this.LIZIZ;
        String uuid = infiniPackDataLJ.getUuid();
        C1881890yxk c1881890yxkLIZIZ3 = this.LIZIZ.LIZIZ(infiniPackDataLJ.getUuid());
        if (c1881890yxkLIZIZ3 != null) {
            sicilyImageStruct = c1881890yxkLIZIZ3.LIZIZ;
        } else {
            sicilyImageStruct = null;
        }
        c409510Fus.LIZJ(uuid, new C1881890yxk(sicilyImageStruct));
        onStart.invoke(infiniPackDataLJ.getUuid());
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: X.0yxh
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                if (r2 == null) goto L17;
             */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(final io.reactivex.SingleEmitter<com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionRecommend.SicilyImageStruct> r17) {
                /*
                    Method dump skipped, instructions count: 643
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1881860yxh.subscribe(io.reactivex.SingleEmitter):void");
            }
        }).doOnSuccess(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, infiniPackDataLJ, 89), 49)).flatMap(new AFunctionS469S0100000_37((Function1) new ALambdaS921S0100000_37(this, 583), 12)).map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(129), 12)).doOnSuccess(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, infiniPackDataLJ, 90), 49)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS260S0300000_37(this, (DataRequestManager) infiniPackDataLJ, (InfiniPackData) onSuccess, (Function2<? super String, ? super List<ShootPositionCommon.ShootPosition>, Unit>) 26), 49), new AConsumerS124S0100000_37((Function1) new ALambdaS260S0300000_37(this, (DataRequestManager) infiniPackDataLJ, (InfiniPackData) onFail, (Function1<? super String, Unit>) 27), 49));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.add(disposableSubscribe);
    }
}
