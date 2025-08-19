package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C527370KfU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuFileDownloader;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager$downloadAndSaveResource$2$runnable$1", f = "ResourceManager.kt", i = {0}, l = {156, 163}, m = "invokeSuspend", n = {"tmpFile"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ResourceManager$downloadAndSaveResource$2$runnable$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ RemoteResource $resource;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$downloadAndSaveResource$2$runnable$1(RemoteResource remoteResource, Continuation<? super ResourceManager$downloadAndSaveResource$2$runnable$1> continuation) {
        super(1, continuation);
        this.$resource = remoteResource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ResourceManager$downloadAndSaveResource$2$runnable$1(this.$resource, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        String strLIZ;
        File file;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C527370KfU c527370KfU = ResourceManager.LIZIZ.LIZ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download start: ");
                sb.append(this.$resource.LIZ);
                C527370KfU.LIZ(c527370KfU, StringBuilderCache.release(sb));
                AbstractResourceSaver abstractResourceSaver = ResourceManager.LJII;
                if (abstractResourceSaver != null) {
                    strLIZ = abstractResourceSaver.LIZ(this.$resource);
                } else {
                    strLIZ = null;
                }
                try {
                    File file2 = ResourceManager.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(UUID.randomUUID());
                    sb2.append('.');
                    sb2.append(strLIZ);
                    file = new File(file2, StringBuilderCache.release(sb2));
                    Keva keva = DanmakuFileDownloader.LIZ;
                    RemoteResource remoteResource = this.$resource;
                    String str = remoteResource.LIZ;
                    String str2 = remoteResource.LIZIZ;
                    this.L$0 = file;
                    this.label = 1;
                    obj = DanmakuFileDownloader.LIZ(str, file, str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.pen1.ResourceManager$downloadAndSaveResource$2$runnable$1", "invokeSuspend", "java/io/IOException", ProfileManager.VERSION);
                    C527370KfU c527370KfU2 = ResourceManager.LIZIZ.LIZ.LIZ;
                    c527370KfU2.getClass();
                    c527370KfU2.LIZIZ(6, "Creating temp file failed.", e);
                    throw e;
                }
            }
            DownloadInfo downloadInfo = (DownloadInfo) obj;
            if (file.exists()) {
                if (file.length() <= 0) {
                    z = false;
                }
                if (z) {
                    AbstractResourceSaver abstractResourceSaver2 = ResourceManager.LJII;
                    if (abstractResourceSaver2 == null) {
                        return null;
                    }
                    RemoteResource remoteResource2 = this.$resource;
                    this.L$0 = null;
                    this.label = 2;
                    if (abstractResourceSaver2.LJ(remoteResource2, file, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Downloaded Nothing. ");
                sb3.append(downloadInfo);
                String strRelease = StringBuilderCache.release(sb3);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Downloaded nothing. ");
            sb4.append(downloadInfo);
            String strRelease2 = StringBuilderCache.release(sb4);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.dan.pen1.ResourceManager$downloadAndSaveResource$2$runnable$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C527370KfU c527370KfU3 = ResourceManager.LIZIZ.LIZ.LIZ;
            c527370KfU3.getClass();
            c527370KfU3.LIZIZ(6, "Downloading file failed", e2);
            throw e2;
        }
    }
}
