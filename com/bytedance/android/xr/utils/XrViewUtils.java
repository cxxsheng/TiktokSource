package com.bytedance.android.xr.utils;

import X.C1828450xZY;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatarQueueViewV2WithClip;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public final class XrViewUtils {
    public static final XrViewUtils LIZ = new XrViewUtils();
    public static WeakReference<C1828450xZY> LIZIZ;

    public static C1828450xZY LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1828450xZY(context);
    }

    public static C1828450xZY LIZIZ(Context context) {
        C1828450xZY c1828450xZY;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference<C1828450xZY> weakReference = LIZIZ;
        if (weakReference == null || weakReference.get() == null) {
            LIZIZ = new WeakReference<>(LJ(context));
        }
        WeakReference<C1828450xZY> weakReference2 = LIZIZ;
        if (weakReference2 == null || (c1828450xZY = weakReference2.get()) == null) {
            return LJ(context);
        }
        return c1828450xZY;
    }

    public static void LIZLLL(DuxAvatarQueueViewV2WithClip view, List userDataList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(userDataList, "userDataList");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new XrViewUtils$loadUserListAvatar$1(userDataList, view, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1816190xFm r12, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.bytedance.android.xr.utils.XrViewUtils$getBitmap$1
            if (r0 == 0) goto La3
            r7 = r13
            com.bytedance.android.xr.utils.XrViewUtils$getBitmap$1 r7 = (com.bytedance.android.xr.utils.XrViewUtils$getBitmap$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La3
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            java.lang.String r6 = "CallingMember"
            r5 = 3
            r3 = 2
            r4 = 0
            r10 = 1
            if (r0 == 0) goto L2e
            if (r0 == r10) goto L46
            if (r0 == r3) goto L82
            if (r0 != r5) goto Laa
            kotlin.ResultKt.throwOnFailure(r1)
        L2b:
            if (r1 == 0) goto Lb2
            return r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo r0 = r12.LIZJ
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getAvatar()
            if (r0 == 0) goto L50
            r7.L$0 = r12
            r7.label = r10
            java.lang.Object r1 = LIZJ(r0, r6, r7)
            if (r1 != r8) goto L4d
            return r8
        L46:
            java.lang.Object r12 = r7.L$0
            X.0xFm r12 = (X.C1816190xFm) r12
            kotlin.ResultKt.throwOnFailure(r1)
        L4d:
            if (r1 == 0) goto L50
            return r1
        L50:
            java.lang.Long r0 = r12.LIZ
            if (r0 == 0) goto Lb2
            long r1 = r0.longValue()
            java.lang.String r9 = r12.LIZIZ
            r7.L$0 = r4
            r7.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r7)
            r3.<init>(r0, r10)
            r3.initCancellability()
            X.0xT3 r0 = new X.0xT3
            r0.<init>()
            com.bytedance.android.xr.business.user.XrUserManager.LJI(r1, r9, r0)
            java.lang.Object r1 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L7f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L7f:
            if (r1 != r8) goto L85
            return r8
        L82:
            kotlin.ResultKt.throwOnFailure(r1)
        L85:
            X.0xTV r1 = (X.C1824700xTV) r1
            X.082t r0 = r1.LIZ()
            if (r0 == 0) goto Lb2
            java.lang.String r1 = r0.LIZ()
            if (r1 == 0) goto Lb2
            int r0 = r1.length()
            if (r0 != 0) goto L9a
            return r4
        L9a:
            r7.label = r5
            java.lang.Object r1 = LIZJ(r1, r6, r7)
            if (r1 != r8) goto L2b
            return r8
        La3:
            com.bytedance.android.xr.utils.XrViewUtils$getBitmap$1 r7 = new com.bytedance.android.xr.utils.XrViewUtils$getBitmap$1
            r7.<init>(r11, r13)
            goto L12
        Laa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.utils.XrViewUtils.LIZ(X.0xFm, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LIZJ(String str, String str2, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrViewUtils-");
        sb.append(str2);
        imagePipeline.fetchDecodedImage(imageRequestBuild, StringBuilderCache.release(sb)).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3t
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause;
                if (dataSource != null && (failureCause = dataSource.getFailureCause()) != null) {
                    CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(failureCause);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (bitmap != null) {
                    CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Result.m1866constructorimpl(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    cancellableContinuation.resumeWith(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            }
        }, CallerThreadExecutor.getInstance());
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
