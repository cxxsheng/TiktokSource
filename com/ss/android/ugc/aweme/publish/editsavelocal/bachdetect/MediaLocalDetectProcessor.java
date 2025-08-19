package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect;

import X.C419420GPx;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class MediaLocalDetectProcessor {
    public final Context LIZ;
    public final CreationData LIZIZ;

    public final void LIZIZ(Function1<? super C419420GPx, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MediaLocalDetectProcessor$detect$1(this, callback, null), 2, null);
    }

    public MediaLocalDetectProcessor(CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = context;
        this.LIZIZ = creationData;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.io.File r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            kotlinx.coroutines.CancellableContinuationImpl r4 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r7)
            r0 = 1
            r4.<init>(r1, r0)
            r4.initCancellability()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.SaveLocalBachDebugTool.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L37
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result.m1866constructorimpl(r0)
            r4.resumeWith(r0)
        L23:
            java.lang.Object r1 = r4.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L30
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L30:
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L93
            return r1
        L37:
            android.app.Application r0 = X.C2268221DjV.LIZIZ()
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
            java.lang.String r0 = "getCacheDir(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "bach_frames_debug"
            java.io.File r1 = kotlin.io.FilesKt.resolve(r1, r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.services.external.IAVDraftService r2 = r0.draftService()
            if (r2 == 0) goto L8a
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.String r0 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "bach_frames"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.String r3 = r2.packFiles(r1, r0)
            if (r3 == 0) goto L8a
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto L8a
            com.ss.android.ugc.aweme.upload.UploadScene r2 = com.ss.android.ugc.aweme.upload.UploadScene.SmartStickPoint
            com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.MediaLocalDetectProcessor$debugUploadFrames$2$1 r1 = new com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.MediaLocalDetectProcessor$debugUploadFrames$2$1
            r1.<init>()
            r0 = 569(0x239, float:7.97E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            X.C1374160lkp.LIZ(r1, r2, r3, r0)
            goto L23
        L8a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result.m1866constructorimpl(r0)
            r4.resumeWith(r0)
            goto L23
        L93:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.MediaLocalDetectProcessor.LIZ(java.io.File, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
