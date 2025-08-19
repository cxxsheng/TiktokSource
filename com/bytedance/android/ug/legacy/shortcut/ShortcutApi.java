package com.bytedance.android.ug.legacy.shortcut;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;

/* loaded from: classes19.dex */
public final class ShortcutApi {
    public static final ShortcutApi LIZ = new ShortcutApi();
    public static final IShortcutApi LIZIZ = (IShortcutApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IShortcutApi.class);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r8, kotlin.coroutines.Continuation<? super X.C21027085m> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.android.ug.legacy.shortcut.ShortcutApi$shortcutProfitDetail$1
            if (r0 == 0) goto L20
            r4 = r9
            com.bytedance.android.ug.legacy.shortcut.ShortcutApi$shortcutProfitDetail$1 r4 = (com.bytedance.android.ug.legacy.shortcut.ShortcutApi$shortcutProfitDetail$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2e
            if (r1 != r0) goto L26
            goto L52
        L20:
            com.bytedance.android.ug.legacy.shortcut.ShortcutApi$shortcutProfitDetail$1 r4 = new com.bytedance.android.ug.legacy.shortcut.ShortcutApi$shortcutProfitDetail$1
            r4.<init>(r7, r9)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.bytedance.android.ug.legacy.shortcut.IShortcutApi r2 = com.bytedance.android.ug.legacy.shortcut.ShortcutApi.LIZIZ     // Catch: java.lang.Exception -> L58
            r4.label = r0     // Catch: java.lang.Exception -> L58
            X.0fJs r0 = X.InterfaceC518780KGb.LIZ     // Catch: java.lang.Exception -> L58
            r0.getClass()     // Catch: java.lang.Exception -> L58
            X.0KGb r1 = X.C1126810fJs.LIZ()     // Catch: java.lang.Exception -> L58
            if (r1 == 0) goto L4f
            java.lang.String r0 = "client_local_cache"
            com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService r1 = (com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService) r1     // Catch: java.lang.Exception -> L58
            java.lang.String r0 = r1.LIZ(r0)     // Catch: java.lang.Exception -> L58
        L48:
            java.lang.Object r6 = r2.shortcutProfitDetail(r8, r0, r4)     // Catch: java.lang.Exception -> L58
            if (r6 != r3) goto L55
            goto L51
        L4f:
            r0 = 0
            goto L48
        L51:
            return r3
        L52:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L58
        L55:
            X.085m r6 = (X.C21027085m) r6     // Catch: java.lang.Exception -> L58
            return r6
        L58:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ug.leg.sho2.ShortcutApi"
            java.lang.String r2 = "shortcutProfitDetail"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get shortcut profit detail failed, "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            X.085m r6 = new X.085m
            r5 = 0
            r4 = -1
            java.lang.String r3 = ""
            X.085l r2 = new X.085l
            X.085k r1 = new X.085k
            java.lang.String r0 = ""
            r1.<init>(r5, r0)
            r2.<init>(r1)
            r6.<init>(r4, r3, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.shortcut.ShortcutApi.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
