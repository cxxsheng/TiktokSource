package com.ixigua.create.publish.video.coverpick.other;

import X.C548210LVg;
import X.C548230LVi;
import X.C548240LVj;
import X.C548310LVq;
import X.InterfaceC548220LVh;
import X.InterfaceC548260LVl;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public final class VideoFrameCache implements CoroutineScope, InterfaceC548260LVl {
    public final CoroutineContext a;
    public final C548210LVg b;
    public final AtomicBoolean c;
    public final List<InterfaceC548220LVh> d;
    public final LinkedList<C548240LVj> e;
    public int f;
    public final LinkedList<List<C548230LVi>> g;
    public int h;
    public boolean i;

    @Override // X.InterfaceC548260LVl
    public final boolean LIZIZ() {
        return this.i;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    public VideoFrameCache(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new C548210LVg();
        this.c = new AtomicBoolean(false);
        this.d = new ArrayList();
        this.e = new LinkedList<>();
        this.g = new LinkedList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.create.publish.video.coverpick.other.VideoFrameCache.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC548260LVl
    public final void LIZ(C548310LVq key, Bitmap b) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(b, "b");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$onCompleted$1(this, key, b, null), 2, null);
    }
}
