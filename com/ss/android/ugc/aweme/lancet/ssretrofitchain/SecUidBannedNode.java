package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import X.C802810VUm;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SecUidBannedNode extends ChainNode {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecUidBannedNode(ChainNode next) {
        super(next);
        Intrinsics.checkNotNullParameter(next, "next");
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(final C802800VUl c802800VUl, Request request, SsResponse<?> ssResponse) {
        C802810VUm c802810VUm;
        String str;
        if (c802800VUl != null && (c802810VUm = c802800VUl.LIZ) != null && c802810VUm.LIZ == 3003001) {
            C802810VUm c802810VUm2 = c802800VUl.LIZ;
            if (c802810VUm2 != null) {
                str = c802810VUm2.LIZIZ;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.SecUidBannedNode.doSelf.1
                    @Override // java.util.concurrent.Callable
                    public final Void call() {
                        Context topActivity = ActivityStack.getTopActivity();
                        if (topActivity == null) {
                            topActivity = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        DmtToast.makeNeutralToast(topActivity, c802800VUl.LIZ.LIZIZ).show();
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }
        ChainNode.Result IGNORE_RESULT = ChainManager.IGNORE_RESULT;
        Intrinsics.checkNotNullExpressionValue(IGNORE_RESULT, "IGNORE_RESULT");
        return IGNORE_RESULT;
    }
}
