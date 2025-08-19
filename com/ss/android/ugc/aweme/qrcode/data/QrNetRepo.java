package com.ss.android.ugc.aweme.qrcode.data;

import X.C0LXS;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QrNetRepo {
    public static final QrNetRepo LIZ = new QrNetRepo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(845));

    public static C0LXS LIZIZ(GetQRStyleListResponse listResp) {
        AiQRCodeStruct aiQRCodeStruct;
        Intrinsics.checkNotNullParameter(listResp, "listResp");
        C0LXS c0lxs = new C0LXS();
        List<AiQRCodeStruct> listLJJLIIIJLLLLLLLZ = listResp.LJJLIIIJLLLLLLLZ();
        Object next = null;
        if (listLJJLIIIJLLLLLLLZ != null) {
            aiQRCodeStruct = (AiQRCodeStruct) CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIJLLLLLLLZ, listResp.LJJLJ());
        } else {
            aiQRCodeStruct = null;
        }
        c0lxs.LIZ = aiQRCodeStruct;
        c0lxs.LIZJ = listResp.LJJLIIJ();
        AvatarInfo avatarInfo = new AvatarInfo();
        avatarInfo.setAvatarThumb(listResp.LJJLIIIJLJLI());
        c0lxs.LIZLLL = avatarInfo;
        List<AiQRCodeStruct> listLJJLIIIJLLLLLLLZ2 = listResp.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ2 != null) {
            Iterator<T> it = listLJJLIIIJLLLLLLLZ2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long createAt = ((AiQRCodeStruct) next).getCreateAt();
                    do {
                        Object next2 = it.next();
                        long createAt2 = ((AiQRCodeStruct) next2).getCreateAt();
                        if (createAt < createAt2) {
                            next = next2;
                            createAt = createAt2;
                        }
                    } while (it.hasNext());
                }
            }
            AiQRCodeStruct aiQRCodeStruct2 = (AiQRCodeStruct) next;
            if (aiQRCodeStruct2 != null) {
                c0lxs.LIZIZ = aiQRCodeStruct2;
            }
        }
        return c0lxs;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r6, kotlin.coroutines.Continuation<? super X.C0LXS> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.qrcode.data.QrNetRepo$getMyAigcCode$1
            if (r0 == 0) goto L46
            r4 = r7
            com.ss.android.ugc.aweme.qrcode.data.QrNetRepo$getMyAigcCode$1 r4 = (com.ss.android.ugc.aweme.qrcode.data.QrNetRepo$getMyAigcCode$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L46
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2e
            if (r1 != r0) goto L4c
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse r3 = (com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse) r3
            r0.getClass()
            X.0LXS r0 = LIZIZ(r3)
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.qrcode.data.QrNetRepo.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.qrcode.data.QRNetApi r0 = (com.ss.android.ugc.aweme.qrcode.data.QRNetApi) r0
            java.lang.Object r3 = r0.getAigcCodeList(r6, r4)
            if (r3 != r2) goto L44
            return r2
        L44:
            r0 = r5
            goto L24
        L46:
            com.ss.android.ugc.aweme.qrcode.data.QrNetRepo$getMyAigcCode$1 r4 = new com.ss.android.ugc.aweme.qrcode.data.QrNetRepo$getMyAigcCode$1
            r4.<init>(r5, r7)
            goto L12
        L4c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.data.QrNetRepo.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
