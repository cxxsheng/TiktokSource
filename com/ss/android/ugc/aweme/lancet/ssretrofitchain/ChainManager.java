package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;

/* loaded from: classes13.dex */
public class ChainManager extends ChainNode {
    public static final ChainNode.Result IGNORE_RESULT = new ChainNode.Result();
    public static volatile ChainManager sInst;

    public static ChainNode init() {
        return ChainManagerUtils.initChainManager();
    }

    public static ChainManager inst() {
        if (sInst == null) {
            synchronized (ChainManager.class) {
                if (sInst == null) {
                    sInst = new ChainManager(init());
                }
            }
        }
        return sInst;
    }

    public ChainManager(ChainNode chainNode) {
        super(chainNode);
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse ssResponse) {
        return IGNORE_RESULT;
    }
}
