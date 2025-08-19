package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$resizeBitmap$3", f = "PhotoMvGoNextImpl.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PhotoMvGoNextImpl$resizeBitmap$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AlbumPreMusicComponent $preDownloadMusicComponent;
    public final /* synthetic */ Triple<Integer, Integer, Integer> $triple;
    public final /* synthetic */ MvCreateVideoData $videoData;
    public int label;
    public final /* synthetic */ PhotoMvGoNextImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMvGoNextImpl$resizeBitmap$3(PhotoMvGoNextImpl photoMvGoNextImpl, MvCreateVideoData mvCreateVideoData, Triple<Integer, Integer, Integer> triple, AlbumPreMusicComponent albumPreMusicComponent, Continuation<? super PhotoMvGoNextImpl$resizeBitmap$3> continuation) {
        super(2, continuation);
        this.this$0 = photoMvGoNextImpl;
        this.$videoData = mvCreateVideoData;
        this.$triple = triple;
        this.$preDownloadMusicComponent = albumPreMusicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoMvGoNextImpl$resizeBitmap$3(this.this$0, this.$videoData, this.$triple, this.$preDownloadMusicComponent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ShortVideoContext shortVideoContext = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PhotoMvGoNextImpl photoMvGoNextImpl = this.this$0;
            MvCreateVideoData mvCreateVideoData = this.$videoData;
            Triple<Integer, Integer, Integer> triple = this.$triple;
            this.label = 1;
            photoMvGoNextImpl.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2(photoMvGoNextImpl, mvCreateVideoData, triple, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long jLIZ = this.this$0.LJIJJ.LIZ("resize image", "success");
        PhotoMvGoNextImpl photoMvGoNextImpl2 = this.this$0;
        int i2 = (int) jLIZ;
        int imageCount = this.$videoData.getImageCount();
        photoMvGoNextImpl2.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", i2);
            jSONObject.put("pictureCount", imageCount);
            String str = "";
            if (!photoMvGoNextImpl2.LJIJ) {
                ShortVideoContext shortVideoContext2 = photoMvGoNextImpl2.LJIIL;
                if (shortVideoContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                } else {
                    shortVideoContext = shortVideoContext2;
                }
                if (shortVideoContext.I5) {
                    str = "imageEdit";
                }
            }
            jSONObject.put("from", str);
            TerminalMonitor.monitorDuration("aweme_photomv_generate_duration", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.cho2.nex.pho30", "mophmvres9ti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        PhotoMvGoNextImpl photoMvGoNextImpl3 = this.this$0;
        MvCreateVideoData mvCreateVideoData2 = this.$videoData;
        photoMvGoNextImpl3.LIZIZ(mvCreateVideoData2, new ALambdaS239S0300000_16(photoMvGoNextImpl3, this.$preDownloadMusicComponent, mvCreateVideoData2, 320));
        return Unit.INSTANCE;
    }
}
