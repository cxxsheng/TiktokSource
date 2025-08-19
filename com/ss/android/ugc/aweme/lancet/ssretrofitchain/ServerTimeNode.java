package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import X.C802830VUo;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;

/* loaded from: classes13.dex */
public class ServerTimeNode extends ChainNode {
    public ServerTimeNode(ChainNode chainNode) {
        super(chainNode);
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse ssResponse) {
        long j = c802800VUl.LIZIZ;
        if (j > 0) {
            C802830VUo.LIZ = j;
            C802830VUo.LIZIZ = System.currentTimeMillis();
        }
        return ChainManager.IGNORE_RESULT;
    }
}
