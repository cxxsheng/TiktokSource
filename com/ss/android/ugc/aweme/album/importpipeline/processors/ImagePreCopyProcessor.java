package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C0UAS;
import X.C1879630yu6;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C1893310zGA;
import X.C1898770zOy;
import X.C1G59;
import X.C2268221DjV;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.TarotDraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS45S0200100_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class ImagePreCopyProcessor extends SyncProcessor<C1879630yu6> {
    public final String LJ;
    public final ReentrantLock LJFF;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.ImagePreCopyProcessorScene;
    }

    public final void LJIIIIZZ() {
        if (this.LJFF.isLocked()) {
            try {
                this.LJFF.unlock();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.processors.ImagePreCopyProcessor", "relloc2", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0UAS.LIZIZ, e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(C1880290yvA c1880290yvA) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreCopyProcessor(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.ImagePreCopyProcessorScene.getScene();
        this.LJFF = new ReentrantLock();
    }

    public final Uri LJI(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(c1880220yv3.LIZ);
        String str = c1880220yv3.LIZ;
        String str2 = c1879630yu6.LJI().LIZ;
        Intrinsics.checkNotNull(str2);
        DraftResourceType draftResourceType = DraftResourceType.INFINI_PREVIEW;
        String strLIZ = C1893310zGA.LIZ(str, str2, draftResourceType.getNameSpace());
        File fileLIZ = C1898770zOy.LIZ(strLIZ, true);
        if (fileLIZ.exists()) {
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyFile: ");
            sb.append(strLIZ);
            sb.append(", has cache jump this copy task ");
            C1G59.LIZJ(c0uas, StringBuilderCache.release(sb));
            Uri uriFromFile = Uri.fromFile(fileLIZ);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return uriFromFile;
        }
        C0UAS c0uas2 = C0UAS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("copyFile: ");
        sb2.append(strLIZ);
        sb2.append(", no cache hit, start copy");
        C1G59.LIZJ(c0uas2, StringBuilderCache.release(sb2));
        String str3 = c1879630yu6.LJI().LIZ;
        Intrinsics.checkNotNull(str3);
        File fileLIZJ = draftPathServiceLJ.LIZJ(str3, strLIZ, draftResourceType);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("copyFile: ");
        sb3.append(strLIZ);
        sb3.append(", srcFilePath:");
        String str4 = c1879630yu6.LJI().LIZ;
        Intrinsics.checkNotNull(str4);
        sb3.append(str4);
        sb3.append(", newFileName:");
        sb3.append(strLIZ);
        sb3.append(" cost time: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1G59.LIZJ(c0uas2, StringBuilderCache.release(sb3));
        if (fileLIZJ != null) {
            CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS45S0200100_37(jCurrentTimeMillis, this, fileLIZJ, 1));
            Uri uriFromFile2 = Uri.fromFile(fileLIZJ);
            Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
            return uriFromFile2;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("copyFile: ");
        sb4.append(strLIZ);
        sb4.append(", copy file failed");
        C1G59.LJI(c0uas2, StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("copyFile: ");
        sb5.append(strLIZ);
        sb5.append(", copy file failed");
        throw new TarotDraftCopyException(StringBuilderCache.release(sb5));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C1880290yvA r12, X.C1880220yv3 r13, X.C1879630yu6 r14, X.InterfaceC376400EiZ<X.C1879630yu6> r15, kotlin.coroutines.Continuation<? super X.C1879630yu6> r16) {
        /*
            r11 = this;
            r3 = r16
            r8 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$1
            r6 = r11
            if (r0 == 0) goto L5a
            r4 = r3
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$1 r4 = (com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5a
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L60
            java.lang.Object r8 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            return r8
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            if (r8 != 0) goto L2f
            return r8
        L2f:
            X.0Ted r0 = r8.LIZIZ
            boolean r0 = r0.LJIIL
            r9 = r13
            if (r0 != 0) goto L40
            X.0yvG r1 = r9.LJFF
            if (r1 == 0) goto L3f
            java.lang.String r0 = r6.LJ
            r1.LIZIZ(r9, r0)
        L3f:
            return r8
        L40:
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZJ()
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.ExecutorsKt.from(r0)
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$2 r5 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$2
            r10 = 0
            r7 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r8
            r4.label = r1
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r0 != r2) goto L28
            return r2
        L5a:
            com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$1 r4 = new com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$1
            r4.<init>(r6, r3)
            goto L16
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor.LIZLLL(X.0yvA, X.0yv3, X.0yu6, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
