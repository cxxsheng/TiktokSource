package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;

/* loaded from: classes6.dex */
public final class FetchThemeUseCase extends UseCase<String, ChatTheme> {
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    @Override // com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r10, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase$execute$1
            if (r0 == 0) goto La1
            r6 = r11
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase$execute$1 r6 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase$execute$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L3d
            if (r0 != r3) goto Lcf
            kotlin.ResultKt.throwOnFailure(r5)
        L23:
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeResponse r5 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeResponse) r5
            int r0 = r5.status_code
            if (r0 != 0) goto Lb0
            com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r1 = r5.LJJLIIIJLJLI()
            if (r1 == 0) goto L36
            com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r0 = r5.LJJLIIIJLLLLLLLZ()
            r1.setDegradeTheme(r0)
        L36:
            com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r0 = r5.LJJLIIIJLJLI()
            if (r0 == 0) goto La8
            return r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetch theme case "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r4)
            r6.L$0 = r10
            r6.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r8 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r6)
            r8.<init>(r0, r3)
            r8.initCancellability()
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi$Companion r0 = com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi r0 = com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi.Companion.LIZ()
            io.reactivex.Observable r5 = r0.fetchTheme(r10)
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 390(0x186, float:5.47E-43)
            r1.<init>(r8, r0)
            Y.AConsumerS100S0100000_13 r3 = new Y.AConsumerS100S0100000_13
            r0 = 52
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 204(0xcc, float:2.86E-43)
            r2.<init>(r8, r0)
            Y.AConsumerS100S0100000_13 r1 = new Y.AConsumerS100S0100000_13
            r0 = 52
            r1.<init>(r2, r0)
            r5.subscribe(r3, r1)
            java.lang.Object r5 = r8.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r0) goto L9e
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L9e:
            if (r5 != r7) goto L23
            return r7
        La1:
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase$execute$1 r6 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase$execute$1
            r6.<init>(r9, r11)
            goto L12
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "theme key null"
            r1.<init>(r0)
            throw r1
        Lb0:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetch theme case fail "
            r1.append(r0)
            int r0 = r5.status_code
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r4)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "net work fail"
            r1.<init>(r0)
            throw r1
        Lcf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
