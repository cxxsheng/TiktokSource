package com.bytedance.ug.sdk.luckydog.base.pagerelease;

import X.C539401wj;
import android.net.Uri;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ContainerInfo {
    public final Uri LIZ;
    public final String LIZIZ;
    public final WeakReference<IBulletContainer> LIZJ;
    public boolean LIZLLL = true;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContainerInfo) {
            return CheckNpe.checkEqual(((ContainerInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerInfo:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZJ() {
        IBulletContainer iBulletContainer = this.LIZJ.get();
        if (iBulletContainer instanceof BulletCardView) {
            if (((BulletCardView) iBulletContainer).hasKitView()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeKitView() success: ");
                sb.append(this.LIZIZ);
                LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
                final ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(this, iBulletContainer, 64);
                TransmitHandler transmitHandler = C539401wj.LIZ;
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    aLambdaS566S0200000_41.invoke();
                    return true;
                }
                C539401wj.LIZ.post(new Runnable() { // from class: X.07nk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        Intrinsics.checkExpressionValueIsNotNull(aLambdaS566S0200000_41.invoke(), "invoke(...)");
                    }
                });
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeKitView() fail: ");
            sb2.append(this.LIZIZ);
            LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb2));
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("removeKitView() fail: ");
        sb3.append(this.LIZIZ);
        sb3.append(", not BulletCardView");
        LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb3));
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x015d, code lost:
    
        if (r4 != false) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.base.pagerelease.ContainerInfo.LIZIZ(boolean, boolean):boolean");
    }

    public ContainerInfo(Uri uri, String str, WeakReference weakReference) {
        this.LIZ = uri;
        this.LIZIZ = str;
        this.LIZJ = weakReference;
    }
}
