package com.ss.android.ugc.dynamic.bridge;

import X.AbstractC1388270m7a;
import X.AbstractC542220L8f;
import X.C1388250m7Y;
import X.C1388460m7t;
import X.C1395270mIs;
import X.C1G59;
import X.C2317371Fga;
import X.C530450KkS;
import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.dynamic.bridge.SynthesizeTemplateVideoBridge$addAvatarToVideoList$2", f = "SynthesizeTemplateVideoBridge.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class SynthesizeTemplateVideoBridge$addAvatarToVideoList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ List<String> $videoList;
    public int label;
    public final /* synthetic */ C1388460m7t this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SynthesizeTemplateVideoBridge$addAvatarToVideoList$2(C1388460m7t c1388460m7t, Activity activity, List<String> list, Continuation<? super SynthesizeTemplateVideoBridge$addAvatarToVideoList$2> continuation) {
        super(2, continuation);
        this.this$0 = c1388460m7t;
        this.$activity = activity;
        this.$videoList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SynthesizeTemplateVideoBridge$addAvatarToVideoList$2(this.this$0, this.$activity, this.$videoList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UrlModel avatarLarger;
        List<String> urlList;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            C1G59.LJIILJJIL(c530450KkS, "SynthesizeTemplateVideoBridge", "enter addAvatarToVideoList");
            C1388460m7t c1388460m7t = this.this$0;
            User curUser = C2317371Fga.LJIJI.getCurUser();
            c1388460m7t.getClass();
            if (curUser.getAvatarMedium() != null) {
                avatarLarger = curUser.getAvatarMedium();
            } else if (curUser.getAvatarThumb() != null) {
                avatarLarger = curUser.getAvatarThumb();
            } else {
                if (curUser.getAvatarLarger() != null) {
                    avatarLarger = curUser.getAvatarLarger();
                }
                C1G59.LJIILJJIL(C530450KkS.LIZIZ, "SynthesizeTemplateVideoBridge", "exit addAvatarToVideoList");
                return Unit.INSTANCE;
            }
            if (avatarLarger != null && (urlList = avatarLarger.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                C1388460m7t c1388460m7t2 = this.this$0;
                Activity activity = this.$activity;
                this.label = 1;
                c1388460m7t2.getClass();
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                C1G59.LJIILJJIL(c530450KkS, "SynthesizeTemplateVideoBridge", "enter downloadAvatarImage");
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                C1395270mIs.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new ALambdaS303S0300000_29(booleanRef, (Ref.BooleanRef) safeContinuation, (Continuation<? super AbstractC1388270m7a<File>>) atomicBoolean, (AtomicBoolean) 34));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.LIZLLL = activity;
                lightenImageRequestBuilderLoad.callerId("dynamic_record");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0m7X
                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onCompleted(File file) {
                        booleanRef.element = false;
                        C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadAvatarImage onComplete file: ");
                        sb.append(file);
                        C1G59.LJIILJJIL(c530450KkS2, "SynthesizeTemplateVideoBridge", StringBuilderCache.release(sb));
                        if (file == null) {
                            C1388460m7t.LIZJ(safeContinuation, atomicBoolean, new C1388290m7c(-1, "downloadAvatarImage#onCompleted file is null"));
                        } else {
                            C1388460m7t.LIZJ(safeContinuation, atomicBoolean, new C1388250m7Y(file));
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onFailed(Throwable th) {
                        String strStackTraceToString;
                        booleanRef.element = false;
                        C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadAvatarImage failed: ");
                        String strStackTraceToString2 = null;
                        if (th != null) {
                            strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th);
                        } else {
                            strStackTraceToString = null;
                        }
                        sb.append(strStackTraceToString);
                        C1G59.LJIILJJIL(c530450KkS2, "SynthesizeTemplateVideoBridge", StringBuilderCache.release(sb));
                        Continuation<AbstractC1388270m7a<File>> continuation = safeContinuation;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadAvatarImage failed: ");
                        if (th != null) {
                            strStackTraceToString2 = ExceptionsKt__ExceptionsKt.stackTraceToString(th);
                        }
                        sb2.append(strStackTraceToString2);
                        C1388460m7t.LIZJ(continuation, atomicBoolean2, new C1388290m7c(-1, StringBuilderCache.release(sb2)));
                    }
                });
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C1G59.LJIILJJIL(C530450KkS.LIZIZ, "SynthesizeTemplateVideoBridge", "exit addAvatarToVideoList");
            return Unit.INSTANCE;
        }
        AbstractC1388270m7a abstractC1388270m7a = (AbstractC1388270m7a) obj;
        if (abstractC1388270m7a instanceof C1388250m7Y) {
            List<String> list = this.$videoList;
            String absolutePath = ((File) ((C1388250m7Y) abstractC1388270m7a).LIZ).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            list.add(absolutePath);
        }
        C1G59.LJIILJJIL(C530450KkS.LIZIZ, "SynthesizeTemplateVideoBridge", "exit addAvatarToVideoList");
        return Unit.INSTANCE;
    }
}
