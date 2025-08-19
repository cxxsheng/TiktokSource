package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request;

import X.C20217913x0;
import X.C20218813x9;
import X.InterfaceC1020340cY9;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PreprocessingParamsHandler extends FollowFeedFetchHandler {
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws Exception {
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        C20218813x9 c20218813x9Request = interfaceC1020340cY9.request();
        if (!TextUtils.isEmpty(C20217913x0.LIZIZ)) {
            c20218813x9Request.LJIJJ = C20217913x0.LIZIZ;
            c20218813x9Request.LJJII = Boxing.boxInt(C20217913x0.LIZ);
            c20218813x9Request.LJJI = Boxing.boxInt(C20217913x0.LIZ(2));
            c20218813x9Request.LJJIFFI = Boxing.boxInt(C20217913x0.LIZ(1));
            long j = C20217913x0.LIZLLL;
            if (j > 0) {
                c20218813x9Request.LJJIIJZLJL = Boxing.boxLong(j);
            }
            long j2 = C20217913x0.LIZJ;
            if (j2 > 0) {
                c20218813x9Request.LJJIIZ = Boxing.boxLong(j2);
            }
        }
        int alreadyLastView = 0;
        if (c20218813x9Request.LJJIIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            int[] iArr = c20218813x9Request.LJJIIJ;
            Intrinsics.checkNotNull(iArr);
            sb.append(iArr[0]);
            sb.append('_');
            int[] iArr2 = c20218813x9Request.LJJIIJ;
            Intrinsics.checkNotNull(iArr2);
            sb.append(iArr2[1]);
            String userAvatarShrink = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(userAvatarShrink, "userAvatarShrink");
            c20218813x9Request.LJIJJLI = userAvatarShrink;
        }
        if (c20218813x9Request.LJIILL) {
            handleParamForAidCache(c20218813x9Request, followFeedModelV2LIZIZ);
        }
        StringBuilder sb2 = new StringBuilder();
        List<Long> list = c20218813x9Request.LJIIL;
        if (!CollectionUtils.isEmpty(list)) {
            Intrinsics.checkNotNull(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb2.append(list.get(i).longValue());
                if (list.size() > 1 && i < list.size() - 1) {
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        c20218813x9Request.LJJIIZI = sb2;
        if (c20218813x9Request.LIZIZ != 0 && followFeedModelV2LIZIZ.getData() != null) {
            alreadyLastView = followFeedModelV2LIZIZ.getData().getAlreadyLastView();
        }
        c20218813x9Request.LJJIJ = alreadyLastView;
        Object objLIZ = interfaceC1020340cY9.LIZ(c20218813x9Request, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleParamForAidCache(X.C20218813x9 r24, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2 r25) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.PreprocessingParamsHandler.handleParamForAidCache(X.13x9, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2):void");
    }
}
