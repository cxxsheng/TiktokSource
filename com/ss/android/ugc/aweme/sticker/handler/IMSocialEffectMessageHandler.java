package com.ss.android.ugc.aweme.sticker.handler;

import X.AbstractC533250Koy;
import X.C1G59;
import X.C533270Kp0;
import X.C533280Kp1;
import X.C539780KzV;
import X.C699550RPi;
import X.C970110bF8;
import X.C970550bFq;
import X.InterfaceC690800QwV;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class IMSocialEffectMessageHandler extends AbstractC533250Koy {
    public static final /* synthetic */ int LJIIJ = 0;
    public final LifecycleOwner LIZIZ;
    public final ShortVideoContext LIZJ;
    public final InterfaceC692890Qzs LIZLLL;
    public final InterfaceC690800QwV LJ;
    public final Function0<Effect> LJFF;
    public final Function0<EffectUGCDownloader> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC714720Rtz
    public final String LIZ() {
        return "im_social_effect";
    }

    public final CoroutineScope LJIIJJI() {
        return (CoroutineScope) this.LJIIIZ.getValue();
    }

    public final ImSocialEffectModel LJIIL() {
        return (ImSocialEffectModel) this.LJIIIIZZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[Catch: all -> 0x00cf, TryCatch #2 {all -> 0x00cf, blocks: (B:22:0x0069, B:24:0x0073, B:26:0x0082, B:27:0x0088, B:31:0x0092, B:33:0x009a, B:34:0x00a0, B:36:0x00ad, B:38:0x00b7, B:39:0x00bf, B:41:0x00c8, B:40:0x00c2), top: B:86:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler.LJI():void");
    }

    @Override // X.InterfaceC714720Rtz
    public final boolean LIZJ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(AbstractC533250Koy.LIZLLL(message), "IMSocialEffect");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo] */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // X.InterfaceC714720Rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C533270Kp0 r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler.LIZIZ(X.0Kp0):void");
    }

    public final JSONObject LJIIIIZZ(MediaUserInfo mediaUserInfo, String str) throws JSONException {
        String curUid;
        JSONObject jSONObject = new JSONObject();
        String strValueOf = String.valueOf(mediaUserInfo.getUid());
        ImSocialEffectModel imSocialEffectModelLJIIL = LJIIL();
        if (imSocialEffectModelLJIIL != null) {
            curUid = imSocialEffectModelLJIIL.getCurUid();
        } else {
            curUid = null;
        }
        int i = 1;
        jSONObject.put("role_type", !Intrinsics.areEqual(strValueOf, curUid) ? 1 : 0);
        jSONObject.put("uid", mediaUserInfo.getUid());
        jSONObject.put("user_name", mediaUserInfo.getUserName());
        jSONObject.put("avatar", str);
        String gender = mediaUserInfo.getGender();
        if (!Intrinsics.areEqual(gender, "男")) {
            if (Intrinsics.areEqual(gender, "女")) {
                i = 2;
            } else {
                i = 0;
            }
        }
        jSONObject.put("gender", i);
        jSONObject.put("desc", mediaUserInfo.getDesc());
        jSONObject.put("birthday", mediaUserInfo.getBirthday());
        jSONObject.put("city", mediaUserInfo.getCity());
        jSONObject.put("age", mediaUserInfo.getAge());
        jSONObject.put("zodiac", mediaUserInfo.getZodiac());
        jSONObject.put("cn_zodiac", mediaUserInfo.getCnZodiac());
        jSONObject.put("school_name", mediaUserInfo.getSchoolName());
        return jSONObject;
    }

    public static JSONObject LJII(int i, int i2, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("interface", "IMSocialEffect");
        jSONObject2.put("request_type", i);
        jSONObject2.put("status", i2);
        if (jSONObject != null) {
            jSONObject2.put("body", jSONObject);
        }
        return jSONObject2;
    }

    public static Object LJIIJ(String str, final ImSocialRequestType imSocialRequestType, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C539780KzV c539780KzV = C533280Kp1.LIZ;
        FileUrlModel fileUrlModel = new FileUrlModel(0, CollectionsKt__CollectionsKt.arrayListOf(str));
        Bundle bundle = new Bundle();
        bundle.putInt("parse_query", 1);
        C533280Kp1.LIZ(fileUrlModel, bundle, new DownloadCallback() { // from class: X.0RJQ
            @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
            public final void onProgress(int i) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
            public final void onFailed(Throwable throwable, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C970550bFq c970550bFq = C970550bFq.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download  ");
                sb.append(imSocialRequestType.name());
                sb.append(" onFailed, cause = ");
                sb.append(throwable);
                C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
                Continuation<String> continuation2 = safeContinuation;
                Result.m1866constructorimpl("");
                continuation2.resumeWith("");
            }

            @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
            public final void onSuccess(String filePath, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                C970550bFq c970550bFq = C970550bFq.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download ");
                sb.append(imSocialRequestType.name());
                sb.append(" avatar onSuccess, path = ");
                sb.append(filePath);
                C1G59.LJIILIIL(c970550bFq, StringBuilderCache.release(sb));
                if (FileUtils.LIZJ(filePath)) {
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(filePath);
                    continuation2.resumeWith(filePath);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download  ");
                sb2.append(imSocialRequestType.name());
                sb2.append(" failed! path = ");
                sb2.append(filePath);
                C1G59.LJI(c970550bFq, StringBuilderCache.release(sb2));
                Continuation<String> continuation3 = safeContinuation;
                Result.m1866constructorimpl("");
                continuation3.resumeWith("");
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(java.util.List<java.lang.String> r16, java.util.Map<java.lang.Long, com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo> r17, kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.String, java.lang.String>> r18) {
        /*
            r15 = this;
            r3 = r18
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$1
            if (r0 == 0) goto L95
            r7 = r3
            com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$1 r7 = (com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L95
            int r2 = r2 - r1
            r7.label = r2
        L14:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L46
            if (r0 != r5) goto L9d
            java.lang.Object r4 = r7.L$0
            java.util.HashMap r4 = (java.util.HashMap) r4
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r2 = r1.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r2.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r4.put(r1, r0)
            goto L2e
        L46:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Iterator r8 = r16.iterator()
        L57:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r2 = r8.next()
            java.lang.String r2 = (java.lang.String) r2
            long r0 = java.lang.Long.parseLong(r2)
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r1 = r17
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo r0 = (com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo) r0
            if (r0 == 0) goto L57
            kotlinx.coroutines.CoroutineScope r9 = r15.LJIIJJI()
            r10 = 0
            com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1 r12 = new com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1
            r12.<init>(r15, r0, r2, r10)
            r13 = 3
            r11 = r10
            r14 = r10
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r9, r10, r11, r12, r13, r14)
            r3.add(r0)
            goto L57
        L8a:
            r7.L$0 = r4
            r7.label = r5
            java.lang.Object r1 = kotlinx.coroutines.AwaitKt.awaitAll(r3, r7)
            if (r1 != r6) goto L28
            return r6
        L95:
            com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$1 r7 = new com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$1
            r7.<init>(r15, r3)
            goto L14
        L9c:
            return r4
        L9d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler.LJIIIZ(java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIILIIL(ImSocialRequestType imSocialRequestType, long j, C970110bF8 c970110bF8, Function1 function1) {
        C970550bFq c970550bFq = C970550bFq.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSocialEffectCallback isSuc ");
        sb.append(c970110bF8.LIZIZ());
        ToolsLogUtil.i(c970550bFq, StringBuilderCache.release(sb));
        if (c970110bF8.LIZIZ()) {
            ImSocialBaseData imSocialBaseDataLIZ = c970110bF8.LIZ(imSocialRequestType);
            if (imSocialBaseDataLIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(imSocialRequestType.name());
                sb2.append(" get data success");
                C1G59.LJIILIIL(c970550bFq, StringBuilderCache.release(sb2));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJII(imSocialRequestType.getValue(), 0, (JSONObject) function1.invoke(imSocialBaseDataLIZ)));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                AbstractC533250Koy.LJFF(this, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(imSocialRequestType.name());
            sb3.append(" get data null");
            C1G59.LJI(c970550bFq, StringBuilderCache.release(sb3));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJII(imSocialRequestType.getValue(), 1, null));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            AbstractC533250Koy.LJFF(this, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, false, 9);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(imSocialRequestType.name());
        sb4.append(" get data failed");
        C1G59.LJI(c970550bFq, StringBuilderCache.release(sb4));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJII(imSocialRequestType.getValue(), 1, null));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
        AbstractC533250Koy.LJFF(this, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, false, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSocialEffectMessageHandler(C699550RPi genericEffectMessageSender, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, InterfaceC692890Qzs recordControlApi, InterfaceC690800QwV interfaceC690800QwV, Function0 currentEffect, Function0 effectUGCDownloader) {
        super(genericEffectMessageSender);
        Intrinsics.checkNotNullParameter(genericEffectMessageSender, "genericEffectMessageSender");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        Intrinsics.checkNotNullParameter(effectUGCDownloader, "effectUGCDownloader");
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = recordControlApi;
        this.LJ = interfaceC690800QwV;
        this.LJFF = currentEffect;
        this.LJI = effectUGCDownloader;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 827));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 435));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(608));
        recordControlApi.DK().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 386));
        recordControlApi.wH().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 387));
    }
}
