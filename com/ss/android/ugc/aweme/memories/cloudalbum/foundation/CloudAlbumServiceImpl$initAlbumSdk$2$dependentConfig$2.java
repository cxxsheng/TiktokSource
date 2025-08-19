package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import cn.ever.cloud.sdk.depend.AuthDelegate;

/* loaded from: classes5.dex */
public final class CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2 implements AuthDelegate {
    public final /* synthetic */ CloudAlbumServiceImpl LIZ;

    public CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2(CloudAlbumServiceImpl cloudAlbumServiceImpl) {
        this.LIZ = cloudAlbumServiceImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    @Override // cn.ever.cloud.sdk.depend.AuthDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshUserInfo(kotlin.coroutines.Continuation<? super cn.ever.cloud.sdk.entity.EpUserInfo> r8) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1
            if (r0 == 0) goto L71
            r4 = r8
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1 r4 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L71
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L5f
            if (r0 != r2) goto L7f
            kotlin.ResultKt.throwOnFailure(r5)
        L22:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model.EcTokenBean r5 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model.EcTokenBean) r5
            java.lang.String r6 = r5.getToken()
            long r3 = r5.getEpUid()
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L77
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L77
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            java.lang.String r5 = r0.getCurrentUserID()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            java.lang.String r2 = r0.getCurrentSecUserID()
            if (r2 != 0) goto L54
            java.lang.String r2 = ""
        L54:
            cn.ever.cloud.sdk.entity.EpUserInfo r1 = new cn.ever.cloud.sdk.entity.EpUserInfo
            cn.ever.cloud.sdk.entity.EpUser r0 = new cn.ever.cloud.sdk.entity.EpUser
            r0.<init>(r5, r2, r3)
            r1.<init>(r0, r6)
            return r1
        L5f:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl r1 = r7.LIZ
            java.lang.String r0 = r1.LIZIZ()
            r4.label = r2
            java.lang.Object r5 = r1.LJ(r0, r4)
            if (r5 != r3) goto L22
            return r3
        L71:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1 r4 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1
            r4.<init>(r7, r8)
            goto L12
        L77:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = r5.status_msg
            r1.<init>(r0)
            throw r1
        L7f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2.refreshUserInfo(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
