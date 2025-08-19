package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C1892360zEd;
import X.InterfaceC1892800zFL;
import android.net.Uri;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader;

/* loaded from: classes25.dex */
public final class c implements InterfaceC1892800zFL {
    public long LIZ = -1;
    public RecentlyAppImageLoader.ImageFromSource LIZIZ = RecentlyAppImageLoader.ImageFromSource.UNKNOWN;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;

    @Override // X.InterfaceC1892800zFL
    public final void onRequestCancellation(String str) {
        RecentlyAppImageLoader.LIZ(this.LIZ, this.LIZJ, -2, "", this.LIZIZ, this.LIZLLL);
    }

    public c(String str, String str2) {
        this.LIZJ = str;
        this.LIZLLL = str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    @Override // X.InterfaceC1892800zFL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUltimateProducerReached(java.lang.String r2, java.lang.String r3, boolean r4) {
        /*
            r1 = this;
            if (r3 == 0) goto L9
            int r0 = r3.hashCode()
            switch(r0) {
                case -1683996557: goto Le;
                case -1307634203: goto L19;
                case -1224383234: goto L22;
                case 656304759: goto L2d;
                case 957714404: goto L38;
                default: goto L9;
            }
        L9:
            com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader$ImageFromSource r0 = com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader.ImageFromSource.UNKNOWN
        Lb:
            r1.LIZIZ = r0
            return
        Le:
            java.lang.String r0 = "LocalResourceFetchProducer"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader$ImageFromSource r0 = com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader.ImageFromSource.LOCAL
            goto Lb
        L19:
            java.lang.String r0 = "EncodedMemoryCacheProducer"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L41
            goto L9
        L22:
            java.lang.String r0 = "NetworkFetchProducer"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader$ImageFromSource r0 = com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader.ImageFromSource.NETWORK
            goto Lb
        L2d:
            java.lang.String r0 = "DiskCacheProducer"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9
            com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader$ImageFromSource r0 = com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader.ImageFromSource.DISK_CACHE
            goto Lb
        L38:
            java.lang.String r0 = "BitmapMemoryCacheProducer"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L41
            goto L9
        L41:
            com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader$ImageFromSource r0 = com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppImageLoader.ImageFromSource.MEMORY_CACHE
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.c.onUltimateProducerReached(java.lang.String, java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC1892800zFL
    public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
        RecentlyAppImageLoader.LIZ(this.LIZ, this.LIZJ, 1, "", this.LIZIZ, this.LIZLLL);
    }

    @Override // X.InterfaceC1892800zFL
    public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
        this.LIZ = SystemClock.uptimeMillis();
        this.LIZIZ = RecentlyAppImageLoader.ImageFromSource.UNKNOWN;
    }

    @Override // X.InterfaceC1892800zFL
    public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
        RecentlyAppImageLoader.LIZ(this.LIZ, this.LIZJ, -1, String.valueOf(th), this.LIZIZ, this.LIZLLL);
    }
}
