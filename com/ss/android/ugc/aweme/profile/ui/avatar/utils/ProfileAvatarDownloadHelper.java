package com.ss.android.ugc.aweme.profile.ui.avatar.utils;

import android.app.Activity;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProfileAvatarDownloadHelper {
    public final Activity LIZ;
    public final CompositeDisposable LIZIZ;

    public ProfileAvatarDownloadHelper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = new CompositeDisposable();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1 A[PHI: r0
      0x00c1: PHI (r0v25 java.lang.String) = (r0v24 java.lang.String), (r0v26 java.lang.String) binds: [B:29:0x00c0, B:19:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C08NJ r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto Lc3
            com.facebook.imagepipeline.request.ImageRequest[] r1 = r7.LIZIZ
        L5:
            java.lang.String r2 = ""
            if (r1 == 0) goto L43
            int r0 = r1.length
            if (r0 == 0) goto L43
            java.util.Iterator r1 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r1)
        L10:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r3 = r1.next()
            com.facebook.imagepipeline.request.ImageRequest r3 = (com.facebook.imagepipeline.request.ImageRequest) r3
            if (r3 == 0) goto L10
            android.net.Uri r5 = r3.getSourceUri()
            java.lang.String r0 = "getSourceUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            java.lang.String r1 = "file"
            java.lang.String r0 = r5.getScheme()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L87
            java.io.File r0 = r3.getSourceFile()
            if (r0 == 0) goto Lc0
            java.io.File r0 = r3.getSourceFile()
            java.lang.String r0 = r0.getAbsolutePath()
        L41:
            if (r0 != 0) goto Lc1
        L43:
            Y.AOSubscribeS33S1000000_12 r1 = new Y.AOSubscribeS33S1000000_12
            r0 = 3
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r1)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            java.lang.String r0 = "subscribeOn(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS921S0100000_37 r2 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 450(0x1c2, float:6.3E-43)
            r2.<init>(r6, r0)
            Y.AConsumerS124S0100000_37 r1 = new Y.AConsumerS124S0100000_37
            r0 = 38
            r1.<init>(r2, r0)
            io.reactivex.Observable r2 = r3.doOnSubscribe(r1)
            Y.AActionS597S0100000_37 r1 = new Y.AActionS597S0100000_37
            r0 = 1
            r1.<init>(r8, r0)
            io.reactivex.Observable r1 = r2.doFinally(r1)
            X.0hX3 r0 = new X.0hX3
            r0.<init>()
            r1.subscribe(r0)
            return
        L87:
            com.facebook.imagepipeline.cache.DefaultCacheKeyFactory r0 = com.facebook.imagepipeline.cache.DefaultCacheKeyFactory.getInstance()
            com.facebook.cache.common.CacheKey r1 = r0.getEncodedCacheKey(r3, r4)
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.cache.disk.FileCache r0 = r0.getMainFileCache()
            boolean r0 = r0.hasKey(r1)
            if (r0 == 0) goto Lc0
            com.facebook.imagepipeline.cache.DefaultCacheKeyFactory r0 = com.facebook.imagepipeline.cache.DefaultCacheKeyFactory.getInstance()
            com.facebook.cache.common.CacheKey r1 = r0.getEncodedCacheKey(r3, r4)
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.cache.disk.FileCache r0 = r0.getMainFileCache()
            com.facebook.binaryresource.BinaryResource r0 = r0.getResource(r1)
            if (r0 == 0) goto Lc0
            com.facebook.binaryresource.FileBinaryResource r0 = (com.facebook.binaryresource.FileBinaryResource) r0
            java.io.File r0 = r0.getFile()
            if (r0 == 0) goto Lc0
            java.lang.String r0 = r0.getAbsolutePath()
            goto L41
        Lc0:
            r0 = r2
        Lc1:
            r2 = r0
            goto L43
        Lc3:
            r1 = r4
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.avatar.utils.ProfileAvatarDownloadHelper.LIZ(X.08NJ, kotlin.jvm.functions.Function0):void");
    }
}
