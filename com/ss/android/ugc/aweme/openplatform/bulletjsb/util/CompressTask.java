package com.ss.android.ugc.aweme.openplatform.bulletjsb.util;

import X.C20304514Qe;
import X.C20304614Qf;
import X.C527170KfA;
import X.InterfaceC20304814Qh;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import com.bytedance.security.android.polaris.PolarisFile;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.io.FileSystemException;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CompressTask {
    public final C20304514Qe LIZ;
    public final C20304614Qf LIZIZ;
    public final Function1<C20304614Qf, Unit> LIZJ;
    public final Lazy LIZLLL;

    public final void LIZ() {
        Observable.just(0).subscribeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 97), 50), new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 98), 50));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompressTask(C20304514Qe config, C20304614Qf image, Function1<? super C20304614Qf, Unit> callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = config;
        this.LIZIZ = image;
        this.LIZJ = callback;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 198));
    }

    public static File LIZIZ(Context context, File file, String dir, Function1 function1) throws FileSystemException {
        File imageFile = file;
        C527170KfA c527170KfA = new C527170KfA();
        function1.invoke(c527170KfA);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        Intrinsics.checkNotNullParameter(dir, "dir");
        String name = imageFile.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        File safeFileOrNull = PolarisFile.getSafeFileOrNull(dir, name);
        if (safeFileOrNull != null && (!Intrinsics.areEqual(safeFileOrNull.getAbsolutePath(), imageFile.getAbsolutePath()) || !imageFile.exists())) {
            FilesKt.copyTo$default(imageFile, safeFileOrNull, true, 0, 4, null);
            imageFile = safeFileOrNull;
        }
        Iterator it = ((ArrayList) c527170KfA.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20304814Qh interfaceC20304814Qh = (InterfaceC20304814Qh) it.next();
            while (!interfaceC20304814Qh.LIZ(imageFile)) {
                imageFile = interfaceC20304814Qh.LIZIZ(imageFile);
            }
        }
        return imageFile;
    }
}
