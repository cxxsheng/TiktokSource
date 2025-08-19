package com.ss.android.ugc.aweme.aigc.net;

import X.C0GYD;
import X.C1G59;
import X.C372800Ecl;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.ab.AigcPreUploadOpt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCPreUploader {
    public static final AIGCPreUploader LIZ = new AIGCPreUploader();
    public static final ConcurrentHashMap<String, C0GYD> LIZIZ = new ConcurrentHashMap<>();

    public static boolean LJ() {
        if (((Boolean) AigcPreUploadOpt.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static int[] LIZLLL(String str, String str2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(options.outWidth);
        sb.append('*');
        sb.append(options.outHeight);
        String strRelease = StringBuilderCache.release(sb);
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pre-upload adjustImageSize ");
        sb2.append(str2);
        sb2.append(' ');
        sb2.append(strRelease);
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb2));
        return new int[]{options.outWidth, options.outHeight};
    }

    public static void LIZIZ(Effect effect, List uploadFileList, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(uploadFileList, "uploadFileList");
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!LJ()) {
            return;
        }
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre-upload start:");
        ArrayList arrayList = (ArrayList) uploadFileList;
        sb.append(arrayList.size());
        sb.append(' ');
        sb.append(uploadFileList);
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
        if (arrayList.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C372800Ecl(CoroutineExceptionHandler.Key))), null, null, new AIGCPreUploader$doPreUpload$2(creationId, uploadFileList, effect, "effect_aigc", null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r9, java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUploadImpl$1
            if (r0 == 0) goto L69
            r7 = r11
            com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUploadImpl$1 r7 = (com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUploadImpl$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r4 = 3
            r3 = 2
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 == r0) goto L39
            if (r1 == r3) goto L77
            if (r1 != r4) goto L6f
            kotlin.ResultKt.throwOnFailure(r6)
        L28:
            return r6
        L29:
            kotlin.ResultKt.throwOnFailure(r6)
            r7.L$0 = r10
            r7.L$1 = r9
            r7.label = r0
            java.lang.Object r6 = com.ss.android.ugc.aweme.aigc.net.AigcCoreUpload.LIZ(r9, r7)
            if (r6 != r5) goto L44
            return r5
        L39:
            java.lang.Object r9 = r7.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r7.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r6)
        L44:
            com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig r6 = (com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig) r6
            int r2 = r10.size()
            r1 = 10
            r0 = 0
            if (r2 > r1) goto L5c
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r3
            java.lang.Object r6 = com.ss.android.ugc.aweme.aigc.net.AigcCoreUpload.LIZIZ(r9, r10, r6, r7)
            if (r6 != r5) goto L7a
            return r5
        L5c:
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r4
            java.lang.Object r6 = com.ss.android.ugc.aweme.aigc.net.AigcCoreUpload.LIZJ(r9, r10, r6, r7)
            if (r6 != r5) goto L28
            return r5
        L69:
            com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUploadImpl$1 r7 = new com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUploadImpl$1
            r7.<init>(r8, r11)
            goto L12
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L77:
            kotlin.ResultKt.throwOnFailure(r6)
        L7a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader.LIZJ(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0104  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00b3 -> B:11:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<java.lang.String> r16, java.lang.String r17, com.ss.android.ugc.effectmanager.effect.model.Effect r18, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r19) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader.LIZ(java.util.List, java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
