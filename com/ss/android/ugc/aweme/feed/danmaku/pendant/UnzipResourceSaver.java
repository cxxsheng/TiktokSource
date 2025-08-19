package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C527430Kfa;
import X.C527480Kff;
import com.GlobalProxyLancet;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes5.dex */
public final class UnzipResourceSaver extends AbstractResourceSaver {
    @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
    public final String LIZIZ(RemoteResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return "zip";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
    public final boolean LIZLLL(RemoteResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return StringsKt__StringsJVMKt.endsWith$default(resource.LIZ, ".zip", false, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnzipResourceSaver(C527480Kff c527480Kff, C527430Kfa mapper) {
        super(c527480Kff, mapper);
        Intrinsics.checkNotNullParameter(mapper, "mapper");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
    public final Object LJFF(RemoteResource remoteResource, File file, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new UnzipResourceSaver$savePackageInternal$2(this, remoteResource, file, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
