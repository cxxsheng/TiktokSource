package com.ss.android.ugc.aweme.aicreation.lora;

import O.O;
import X.C1898770zOy;
import X.C1DWT;
import X.C1FEY;
import X.C1G59;
import X.C418370GLw;
import X.C765500Tth;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationCreateProcessOptSettings;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionLoraRefImageLocalCheckEffectId;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOpt;
import com.ss.android.ugc.aweme.property.AICreationLoraLocalCheckEffectId;
import com.ss.android.ugc.aweme.property.AICreationLoraRefImageLocalCheckEffectId;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.io.File;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AICreationLoraPreDownloader {
    public static final AICreationLoraPreDownloader LIZ = new AICreationLoraPreDownloader();
    public static final String LIZIZ = (String) AigcUgcFusionLoraRefImageLocalCheckEffectId.LIZ.getValue();
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final Map<String, Effect> LJ;
    public static final String LJFF;
    public static final String LJI;

    static {
        String strLIZJ;
        if (AICreationCreateProcessOpt.LIZ()) {
            strLIZJ = AICreationCreateProcessOptSettings.LIZ().LIZJ();
        } else {
            strLIZJ = (String) AICreationLoraLocalCheckEffectId.LIZ.getValue();
        }
        LIZJ = strLIZJ;
        LIZLLL = (String) AICreationLoraRefImageLocalCheckEffectId.LIZ.getValue();
        LJ = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LJIIIIZZ);
        sb.append("lora_image_cache/");
        LJFF = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res://");
        sb2.append(C765500Tth.LIZIZ().getPackageName());
        sb2.append('/');
        sb2.append(R.drawable.__res_0x7f080368);
        String string = Uri.parse(StringBuilderCache.release(sb2)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJI = string;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    public static Effect LJFF(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return (Effect) ((LinkedHashMap) LJ).get(effectId);
    }

    public static void LIZ(File file) {
        if (!file.isDirectory()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationLoraPreDownloader$clearCachedImages$1(file, null), 3, null);
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ailora-");
        sb.append(str);
        sb.append("-finished.png");
        return StringBuilderCache.release(sb);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$1", f = "AICreationLoraPreDownloader.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
                String strLJ = AICreationCreateProcessOptSettings.LIZ().LJ();
                this.label = 1;
                if (aICreationLoraPreDownloader.LJII(strLJ, true, false, "/effect", true, new AICreationLoraPreDownloader$loadImage$2(aICreationLoraPreDownloader), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ConcurrentHashMap<AICreationRemoteImageHelper.AICreationRemoteImageInfo, String> concurrentHashMap = AICreationRemoteImageHelper.LIZ;
            return Unit.INSTANCE;
        }
    }

    public static String LJI(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF);
        sb.append(LJ(str));
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            return null;
        }
        return strRelease;
    }

    public static void LJIILIIL(AiPortraitModelStruct aiPortraitModelStruct) {
        String modeIdImpl;
        UrlStruct coverImpl;
        List<String> urlListImpl;
        if (aiPortraitModelStruct == null || (modeIdImpl = aiPortraitModelStruct.getModeIdImpl()) == null || (coverImpl = aiPortraitModelStruct.getCoverImpl()) == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || urlListImpl.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationLoraPreDownloader$preloadPortraitImage$1(aiPortraitModelStruct, modeIdImpl, urlListImpl, null), 3, null);
    }

    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            new StringBuilder();
            File fileLIZ = C1898770zOy.LIZ(O.C(LJFF, LJ(str)), false);
            if (!fileLIZ.exists()) {
                return;
            }
            try {
                Result.m1866constructorimpl(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationLoraPreDownloader", "clearPreloadedPortraitImage", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIIL(final String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Effect effect = (Effect) ((LinkedHashMap) LJ).get(effectId);
        if (effect != null) {
            AICreationEffectDownloader.LIZ.getClass();
            if (AICreationEffectDownloader.LJFF().LJIJJ(effect)) {
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadEffectModel ");
                sb.append(effectId);
                sb.append(" cache available");
                C1G59.LJIILJJIL(c1dwt, "AICreationLoraPreDownloader", StringBuilderCache.release(sb));
                return;
            }
        }
        AICreationEffectDownloader.LIZ.getClass();
        AICreationEffectDownloader.LJFF().LIZ(CollectionsKt__CollectionsKt.arrayListOf(effectId), null, new IFetchEffectListByIdsListener() { // from class: X.0G44
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadEffectModel ");
                sb2.append(effectId);
                sb2.append(" onFail");
                C1G59.LJII(c1dwt2, "AICreationLoraPreDownloader", StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                List<Effect> data;
                Effect effect2;
                EffectListResponse effectListResponse2 = effectListResponse;
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadEffectModel ");
                sb2.append(effectId);
                sb2.append(" onSuccess");
                C1G59.LJIILJJIL(c1dwt2, "AICreationLoraPreDownloader", StringBuilderCache.release(sb2));
                if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect2 = data.get(0)) != null) {
                    String str = effectId;
                    AICreationLoraPreDownloader.LIZ.getClass();
                    AICreationLoraPreDownloader.LJ.put(str, effect2);
                    AICreationEffectDownloader.LIZ.getClass();
                    AICreationEffectDownloader.LIZIZ(effect2, null);
                }
            }
        });
    }

    public static String LJIILJJIL(String url) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = url.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt__StringsKt.padStart(string, 32, '0');
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.lor.AICreationLoraPreDownloader", "urlToHashedFilename$tools_creative_internal_runtime_release", "java/lang/Exception", ProfileManager.VERSION);
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) url, new char[]{'?', '#'}, false, 0, 6, (Object) null));
            if (str == null) {
                return "default";
            }
            return new Regex("[^a-zA-Z0-9_.-]").replace(StringsKt__StringsKt.substringBeforeLast(str, '.', str), "_");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x007b -> B:11:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String[] r15, kotlin.coroutines.Continuation<? super X.C418370GLw> r16) {
        /*
            r14 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$findFirstResult$1
            if (r0 == 0) goto L7e
            r13 = r3
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$findFirstResult$1 r13 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$findFirstResult$1) r13
            int r2 = r13.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7e
            int r2 = r2 - r1
            r13.label = r2
        L14:
            java.lang.Object r5 = r13.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r2 = 1
            if (r0 == 0) goto L57
            if (r0 != r2) goto L84
            int r3 = r13.I$1
            int r0 = r13.I$0
            java.lang.Object r7 = r13.L$2
            java.lang.Object r15 = r13.L$1
            java.lang.String[] r15 = (java.lang.String[]) r15
            java.lang.Object r6 = r13.L$0
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r6 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader) r6
            kotlin.ResultKt.throwOnFailure(r5)
        L32:
            X.0GLw r5 = (X.C418370GLw) r5
            java.lang.String r1 = r5.LIZ
            boolean r1 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r1 == 0) goto L54
            X.0GTR r0 = com.ss.android.ugc.aweme.aicreation.AICreationCreateProcessOptSettings.LIZ()
            java.lang.String r0 = r0.LJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L53
            java.lang.String r1 = r5.LIZ
            int r0 = r5.LIZIZ
            X.0GLw r5 = new X.0GLw
            r5.<init>(r1, r0, r2)
        L53:
            return r5
        L54:
            int r0 = r0 + 1
            goto L5d
        L57:
            kotlin.ResultKt.throwOnFailure(r5)
            int r3 = r15.length
            r6 = r14
            r0 = 0
        L5d:
            if (r0 >= r3) goto L8c
            r7 = r15[r0]
            r13.L$0 = r6
            r13.L$1 = r15
            r13.L$2 = r7
            r13.I$0 = r0
            r13.I$1 = r3
            r13.label = r2
            r8 = 0
            r9 = 1
            java.lang.String r10 = "/effect"
            r11 = 1
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2 r12 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2
            r12.<init>(r6)
            java.lang.Object r5 = r6.LJII(r7, r8, r9, r10, r11, r12, r13)
            if (r5 != r4) goto L32
            return r4
        L7e:
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$findFirstResult$1 r13 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$findFirstResult$1
            r13.<init>(r14, r3)
            goto L14
        L84:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8c:
            X.0GLw r0 = X.C418370GLw.LIZLLL
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZLLL(java.lang.String[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(java.lang.String[] r14, kotlin.coroutines.Continuation<? super X.C418370GLw> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImagesFromCache$1
            if (r0 == 0) goto L7f
            r12 = r15
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImagesFromCache$1 r12 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImagesFromCache$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7f
            int r2 = r2 - r1
            r12.label = r2
        L12:
            java.lang.Object r2 = r12.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L34
            if (r0 == r1) goto L4a
            if (r0 != r3) goto L85
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            X.0GLw r2 = (X.C418370GLw) r2
            java.lang.String r1 = r2.LIZ
            int r0 = r2.LIZJ
            r2.getClass()
            X.0GLw r2 = new X.0GLw
            r2.<init>(r1, r3, r0)
            return r2
        L34:
            kotlin.ResultKt.throwOnFailure(r2)
            int r0 = r14.length
            if (r0 != 0) goto L3d
            X.0GLw r0 = X.C418370GLw.LIZLLL
            return r0
        L3d:
            r12.L$0 = r13
            r12.label = r1
            java.lang.Object r2 = r13.LIZLLL(r14, r12)
            if (r2 != r4) goto L48
            return r4
        L48:
            r5 = r13
            goto L51
        L4a:
            java.lang.Object r5 = r12.L$0
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r5 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader) r5
            kotlin.ResultKt.throwOnFailure(r2)
        L51:
            X.0GLw r2 = (X.C418370GLw) r2
            java.lang.String r0 = r2.LIZ
            if (r0 == 0) goto L5e
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != r1) goto L5e
            return r2
        L5e:
            X.0GEl r2 = X.C416440GEl.LIZIZ
            java.lang.String r1 = "AICreationLoraPreDownloader"
            java.lang.String r0 = "loadImage default cover"
            X.C1G59.LJIILJJIL(r2, r1, r0)
            java.lang.String r6 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJI
            r8 = 0
            r0 = 0
            r12.L$0 = r0
            r12.label = r3
            r7 = 1
            java.lang.String r9 = "/effect"
            r10 = 1
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2 r11 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2
            r11.<init>(r5)
            java.lang.Object r2 = r5.LJII(r6, r7, r8, r9, r10, r11, r12)
            if (r2 != r4) goto L25
            return r4
        L7f:
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImagesFromCache$1 r12 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImagesFromCache$1
            r12.<init>(r13, r15)
            goto L12
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJIIJ(java.lang.String[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0141 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r17, kotlin.coroutines.Continuation<? super java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJIIJJI(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C418370GLw LJIIIZ(java.io.File r13, java.lang.String r14, boolean r15) {
        /*
            java.lang.String r2 = "AICreationLoraPreDownloader"
            java.lang.String r5 = "c.s.a.u.aw.aic.lor.AICreationLoraPreDownloader"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Throwable"
            r12 = 4
            r11 = 0
            r7 = 0
            r9 = r13
            boolean r0 = com.bytedance.lighten.core.LightenHelper.isImageDownloaded(r14)     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L65
            java.lang.String r1 = com.bytedance.lighten.core.LightenHelper.getImageFilePath(r14)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "getImageFilePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L6a
            r10 = 1
            java.io.File r8 = X.C1898770zOy.LIZ(r1, r10)     // Catch: java.lang.Throwable -> L6a
            boolean r0 = r8.exists()     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L62
            boolean r0 = r8.isFile()     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L62
            X.0GEl r1 = X.C416440GEl.LIZIZ     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "loadImage from lighten disk cache, imageUrl "
            r6.append(r0)     // Catch: java.lang.Throwable -> L6a
            r6.append(r14)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = ", path "
            r6.append(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = r8.getAbsolutePath()     // Catch: java.lang.Throwable -> L68
            r6.append(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)     // Catch: java.lang.Throwable -> L68
            X.C1G59.LJIILJJIL(r1, r2, r0)     // Catch: java.lang.Throwable -> L68
            X.0GLw r1 = new X.0GLw     // Catch: java.lang.Throwable -> L68
            if (r15 == 0) goto L59
            java.lang.String r0 = r8.getAbsolutePath()     // Catch: java.lang.Throwable -> L68
        L55:
            r1.<init>(r0, r10, r11, r12)     // Catch: java.lang.Throwable -> L68
            goto L84
        L59:
            r13 = 0
            kotlin.io.FilesKt.copyTo$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> L68
            goto L55
        L62:
            X.0GLw r1 = X.C418370GLw.LIZLLL     // Catch: java.lang.Throwable -> L68
            goto L84
        L65:
            X.0GLw r1 = X.C418370GLw.LIZLLL     // Catch: java.lang.Throwable -> L68
            goto L84
        L68:
            r1 = move-exception
            goto L6b
        L6a:
            r1 = move-exception
        L6b:
            java.lang.String r0 = "loadImageFromLightenDiskCache"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L7e
            r1 = r7
        L7e:
            java.lang.Void r1 = (java.lang.Void) r1
            if (r1 == 0) goto L8d
            X.0GLw r1 = (X.C418370GLw) r1
        L84:
            java.lang.String r0 = r1.LIZ
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != 0) goto Lde
            goto L90
        L8d:
            X.0GLw r1 = X.C418370GLw.LIZLLL
            goto L84
        L90:
            X.0hbk r1 = com.bytedance.lighten.core.Lighten.LIZ()     // Catch: java.lang.Throwable -> Lc3
            android.net.Uri r0 = android.net.Uri.parse(r14)     // Catch: java.lang.Throwable -> Lc3
            android.graphics.Bitmap r6 = r1.LIZJ(r0)     // Catch: java.lang.Throwable -> Lc3
            if (r6 == 0) goto Lc0
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> Lc3
            r0 = 100
            boolean r0 = X.C1120920fAN.LIZLLL(r0, r1, r6, r9)     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto Lbd
            X.0GEl r1 = X.C416440GEl.LIZIZ     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "loadImage from lighten memory cache"
            X.C1G59.LJIILJJIL(r1, r2, r0)     // Catch: java.lang.Throwable -> Lc3
            X.0GLw r2 = new X.0GLw     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> Lc3
            r0 = 3
            r2.<init>(r1, r0, r11, r12)     // Catch: java.lang.Throwable -> Lc3
        Lb9:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> Lc3
            goto Ld0
        Lbd:
            X.0GLw r2 = X.C418370GLw.LIZLLL     // Catch: java.lang.Throwable -> Lc3
            goto Lb9
        Lc0:
            X.0GLw r2 = X.C418370GLw.LIZLLL     // Catch: java.lang.Throwable -> Lc3
            goto Lb9
        Lc3:
            r1 = move-exception
            java.lang.String r0 = "loadImageFromLightenMemoryCache"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r2)
        Ld0:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto Ld7
            r7 = r2
        Ld7:
            r1 = r7
            X.0GLw r1 = (X.C418370GLw) r1
            if (r1 != 0) goto Lde
            X.0GLw r1 = X.C418370GLw.LIZLLL
        Lde:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJIIIZ(java.io.File, java.lang.String, boolean):X.0GLw");
    }

    public static Object LIZJ(String str, final File file, boolean z, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (str.length() == 0) {
            C418370GLw c418370GLw = C418370GLw.LIZLLL;
            Result.m1866constructorimpl(c418370GLw);
            safeContinuation.resumeWith(c418370GLw);
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.LJJJJIZL = z;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0GMj
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    Unit unit;
                    C416440GEl c416440GEl = C416440GEl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadImage fail, throwable: ");
                    if (th != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    sb.append(unit);
                    C1G59.LJIILJJIL(c416440GEl, "AICreationLoraPreDownloader", StringBuilderCache.release(sb));
                    Continuation<C418370GLw> continuation2 = safeContinuation;
                    C418370GLw c418370GLw2 = new C418370GLw(null, 0, -3, 3);
                    Result.m1866constructorimpl(c418370GLw2);
                    continuation2.resumeWith(c418370GLw2);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        File file2 = file;
                        Continuation<C418370GLw> continuation2 = safeContinuation;
                        if (C1120920fAN.LIZLLL(80, Bitmap.CompressFormat.PNG, bitmap, file2)) {
                            C1G59.LJIILJJIL(C416440GEl.LIZIZ, "AICreationLoraPreDownloader", "downloadImage save succeed");
                            C418370GLw c418370GLw2 = new C418370GLw(file2.getAbsolutePath(), 0, 0, 4);
                            Result.m1866constructorimpl(c418370GLw2);
                            continuation2.resumeWith(c418370GLw2);
                            return;
                        }
                        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "AICreationLoraPreDownloader", "downloadImage save fail");
                        C418370GLw c418370GLw3 = new C418370GLw(null, 0, -1, 3);
                        Result.m1866constructorimpl(c418370GLw3);
                        continuation2.resumeWith(c418370GLw3);
                        return;
                    }
                    Continuation<C418370GLw> continuation3 = safeContinuation;
                    C1G59.LJIILJJIL(C416440GEl.LIZIZ, "AICreationLoraPreDownloader", "downloadImage bitmap null");
                    C418370GLw c418370GLw4 = new C418370GLw(null, 0, -2, 3);
                    Result.m1866constructorimpl(c418370GLw4);
                    continuation3.resumeWith(c418370GLw4);
                }
            });
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(java.lang.String r12, boolean r13, boolean r14, java.lang.String r15, boolean r16, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.io.File, ? extends java.io.File> r17, kotlin.coroutines.Continuation<? super X.C418370GLw> r18) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJII(java.lang.String, boolean, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
