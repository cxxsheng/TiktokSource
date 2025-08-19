package com.ss.android.ugc.closefriends.recorder.extractor;

import X.C03AS;
import X.C1769910w38;
import X.C1770010w3I;
import X.C1770040w3L;
import X.InterfaceC1769620w2f;
import android.graphics.Bitmap;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.recorder.extractor.MomentFrameItem;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentFrameExtractor$buildExtractTask$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1770010w3I a;
    public final /* synthetic */ int b;

    public MomentFrameExtractor$buildExtractTask$1(C1770010w3I c1770010w3I, int i) {
        this.a = c1770010w3I;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        final String strRelease;
        int i;
        int[] iArr;
        int i2;
        System.currentTimeMillis();
        if (!this.a.LJ) {
            C1770010w3I c1770010w3I = this.a;
            String str = c1770010w3I.LJIIIIZZ;
            if (str != null) {
                Intrinsics.checkNotNull(str);
                MomentExtractFramesModel model = c1770010w3I.LJFF;
                Intrinsics.checkNotNullParameter(model, "model");
                C03AS.LIZ.put(str, TuplesKt.to(model, Boolean.FALSE));
                c1770010w3I.LJ = false;
                MomentExtractFramesModel momentExtractFramesModel = new MomentExtractFramesModel();
                momentExtractFramesModel.setExtractType(c1770010w3I.LIZ);
                c1770010w3I.LJFF = momentExtractFramesModel;
                ScheduledExecutorService scheduledExecutorService = c1770010w3I.LJI;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdown();
                    return;
                }
                return;
            }
            return;
        }
        int i3 = this.b;
        if (i3 == 2 || i3 == 4) {
            this.a.LJIIJJI.set(true);
        }
        if (this.a.LJIIJJI.get() && this.a.LJIIL) {
            z = true;
        } else {
            z = false;
        }
        C1769910w38 c1769910w38 = this.a.LIZLLL;
        c1769910w38.getClass();
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1769910w38.LIZIZ);
            sb.append(File.separator);
            sb.append("moment-extract-frame-");
            sb.append(System.currentTimeMillis());
            sb.append("_hq.jpg");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1769910w38.LIZIZ);
            sb2.append(File.separator);
            sb2.append("moment-extract-frame-");
            sb2.append(System.currentTimeMillis());
            sb2.append(".jpg");
            strRelease = StringBuilderCache.release(sb2);
        }
        this.a.LJII = System.currentTimeMillis();
        C1770010w3I c1770010w3I2 = this.a;
        if (z) {
            int i4 = c1770010w3I2.LJIIJ;
            int i5 = c1770010w3I2.LJIIIZ;
            if (i4 > i5) {
                i2 = OpenOptimizeTakePhotoMaxW.OPTION_W;
            } else {
                i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
            iArr = new int[2];
            if (i5 > 720) {
                iArr[0] = i2;
                iArr[1] = (int) ((i4 / i5) * i2);
            } else {
                iArr[0] = i5;
                iArr[1] = i4;
            }
        } else {
            int i6 = c1770010w3I2.LJIIJ;
            int i7 = c1770010w3I2.LJIIIZ;
            if (i6 > i7) {
                i = C1770040w3L.LIZ[0];
            } else {
                i = C1770040w3L.LIZ[1];
            }
            iArr = new int[]{i, (int) ((i6 / i7) * i)};
        }
        c1770010w3I2.LJIIJJI.set(false);
        final C1770010w3I c1770010w3I3 = this.a;
        InterfaceC1769620w2f interfaceC1769620w2f = c1770010w3I3.LIZIZ;
        int i8 = iArr[0];
        int i9 = iArr[1];
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        final int i10 = this.b;
        interfaceC1769620w2f.LJIJI(strRelease, i8, i9, compressFormat, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.closefriends.recorder.extractor.MomentFrameExtractor$buildExtractTask$1.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int i11;
                final int iIntValue = num.intValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                final C1770010w3I c1770010w3I4 = c1770010w3I3;
                long j = jCurrentTimeMillis - c1770010w3I4.LJII;
                final String str2 = strRelease;
                Task.call(new Callable() { // from class: X.0w3J
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        if (iIntValue == 0) {
                            c1770010w3I4.LJFF.addFrameAtLastSegment(new MomentFrameItem(str2, 1, -1));
                            return null;
                        }
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                C1770010w3I c1770010w3I5 = c1770010w3I3;
                int i12 = i10 + 1;
                c1770010w3I5.getClass();
                MomentFrameExtractor$buildExtractTask$1 momentFrameExtractor$buildExtractTask$1 = new MomentFrameExtractor$buildExtractTask$1(c1770010w3I5, i12);
                if (j > 2000) {
                    i11 = 0;
                } else {
                    i11 = (int) (Constants.ASSEMBLE_PUSH_RETRY_INTERVAL - j);
                }
                c1770010w3I5.LIZ(i11, momentFrameExtractor$buildExtractTask$1);
                return Unit.INSTANCE;
            }
        });
    }
}
