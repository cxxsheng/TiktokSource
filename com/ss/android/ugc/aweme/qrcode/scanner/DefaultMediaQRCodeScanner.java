package com.ss.android.ugc.aweme.qrcode.scanner;

import X.AbstractC20719615vj;
import X.C21327418Rp;
import X.InterfaceC20719915vm;
import android.content.Context;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DefaultMediaQRCodeScanner implements InterfaceC20719915vm {
    public final Context LIZ;
    public final IQRCodeScanner LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC20719915vm
    public final void LIZIZ(final String filePath, final C21327418Rp settings, Function1<? super AbstractC20719615vj, Unit> listener) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final DefaultMediaQRCodeScanner$scan$postResultOnMain$1 defaultMediaQRCodeScanner$scan$postResultOnMain$1 = new DefaultMediaQRCodeScanner$scan$postResultOnMain$1(listener);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start scan,path:");
        sb.append(filePath);
        CrashlyticsWrapper.log(4, "MediaQRCodeScanner", StringBuilderCache.release(sb));
        Task.call(new Callable() { // from class: X.15vl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object next;
                File file = new File(filePath);
                if (!file.exists()) {
                    defaultMediaQRCodeScanner$scan$postResultOnMain$1.LIZ(C21327618Rr.LIZIZ(0, 12, filePath, "Error,file not existed!"));
                } else {
                    List list = (List) this.LJ.getValue();
                    C21327418Rp c21327418Rp = settings;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((InterfaceC20720015vn) next).LIZ(file, c21327418Rp)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC20719915vm interfaceC20719915vm = (InterfaceC20719915vm) next;
                    if (interfaceC20719915vm != null) {
                        interfaceC20719915vm.LIZIZ(filePath, settings, defaultMediaQRCodeScanner$scan$postResultOnMain$1);
                    } else {
                        defaultMediaQRCodeScanner$scan$postResultOnMain$1.LIZ(C21327618Rr.LIZIZ(0, 12, filePath, "no available media scanner handle found"));
                    }
                }
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public DefaultMediaQRCodeScanner(Context context, IQRCodeScanner iQRCodeScanner, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = iQRCodeScanner;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 501));
    }
}
