package com.ss.android.ugc.aweme.im.sdk.videofileplay;

import X.C015D;
import X.C1752000vaF;
import android.util.LruCache;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.BatchVideoInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.VideoReqInfoItem;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.VideoReqInfoList;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EncryptedVideoApiManager {
    public static final String LIZ;
    public static EncryptedApi LIZIZ;
    public static final Lazy LIZJ;

    public static final EncryptedApi LIZJ() {
        if (LIZIZ == null) {
            LIZIZ = (EncryptedApi) PlatformAbility.LIZIZ.getNetwork().LIZ(EncryptedApi.class, LIZ);
        }
        return LIZIZ;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(PlatformAbility.LIZIZ.getApplication().LJIIIZ());
        sb.append('/');
        LIZ = StringBuilderCache.release(sb);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(712));
    }

    public static String LIZIZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(final String str, final Function1 function1, final boolean z) {
        if (LIZJ() != null && LIZJ() != null) {
            IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBatchVideoInfo supportSecondTranscode ");
            sb.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new VideoReqInfoItem(null, str, 2));
            EncryptedApi encryptedApiLIZJ = LIZJ();
            Intrinsics.checkNotNull(encryptedApiLIZJ);
            Task<BatchVideoInfoResponse> videoInfoByNewApi = encryptedApiLIZJ.getVideoInfoByNewApi(new VideoReqInfoList(listListOf, true, z));
            if (videoInfoByNewApi != null) {
                videoInfoByNewApi.continueWith(new Continuation() { // from class: X.0cCK
                    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
                    @Override // bolts.Continuation
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object then(bolts.Task r12) {
                        /*
                            Method dump skipped, instructions count: 290
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1006810cCK.then(bolts.Task):java.lang.Object");
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public static void LIZLLL(String tosKey, Message message, Function1 callBack) {
        Integer numValueOf;
        Integer numValueOf2;
        C1752000vaF videoPlayInfo;
        Intrinsics.checkNotNullParameter(tosKey, "tosKey");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (message != null) {
            numValueOf = Integer.valueOf(message.getMsgType());
        } else {
            numValueOf = null;
        }
        boolean zLIZ = C015D.LIZ(numValueOf);
        IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EncryptedVideoApiManager supportSecondTranscode ");
        sb.append(zLIZ);
        sb.append(" msgType ");
        if (message != null) {
            numValueOf2 = Integer.valueOf(message.getMsgType());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(callBack, (Function1<Object, ? extends Object>) 423);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EncryptedVideoApiManager tosKey is ");
        sb2.append(tosKey);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        BatchVideoInfoResponse batchVideoInfoResponse = (BatchVideoInfoResponse) ((LruCache) LIZJ.getValue()).get(LIZIZ(tosKey, zLIZ));
        if (batchVideoInfoResponse != null && (videoPlayInfo = batchVideoInfoResponse.getVideoPlayInfo()) != null) {
            EncryptModel encryptModelLIZIZ = videoPlayInfo.LIZIZ();
            if (encryptModelLIZIZ != null && !encryptModelLIZIZ.isExpired()) {
                IMLog2.LJIIJ(iMModuleTag, "EncryptedVideoApiManager not expired cache hit", null);
                videoPlayInfo.LJ = true;
                aLambdaS907S0100000_23.invoke(batchVideoInfoResponse);
                return;
            } else {
                IMLog2.LJIIJ(iMModuleTag, "EncryptedVideoApiManager expired fetch new ", null);
                LIZ(tosKey, aLambdaS907S0100000_23, zLIZ);
                return;
            }
        }
        IMLog2.LJIIJ(iMModuleTag, "EncryptedVideoApiManager cached is null fetch new ", null);
        LIZ(tosKey, aLambdaS907S0100000_23, zLIZ);
    }
}
