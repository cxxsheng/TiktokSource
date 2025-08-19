package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import java.util.Map;

/* loaded from: classes13.dex */
public abstract class ChainNode {
    public ChainNode next;

    public abstract Result doSelf(C802800VUl c802800VUl, Request request, SsResponse ssResponse);

    public static class Result {
        public final boolean addToBody;
        public final boolean needAbort;
        public final boolean needRetry;
        public final Map<String, String> newParameters;

        public Result() {
            this(false, false);
        }

        public Result(boolean z, boolean z2) {
            this(z, z2, null);
        }

        public Result(boolean z, boolean z2, Map<String, String> map) {
            this(z, z2, map, false);
        }

        public Result(boolean z, boolean z2, Map<String, String> map, boolean z3) {
            this.needAbort = z;
            this.needRetry = z2;
            this.newParameters = map;
            this.addToBody = z3;
        }
    }

    public ChainNode(ChainNode chainNode) {
        this.next = chainNode;
    }

    public final Result process(C802800VUl c802800VUl, Request request, SsResponse ssResponse) {
        ChainNode chainNode;
        Result resultDoSelf = doSelf(c802800VUl, request, ssResponse);
        if (!resultDoSelf.needAbort && (chainNode = this.next) != null) {
            return chainNode.process(c802800VUl, request, ssResponse);
        }
        return resultDoSelf;
    }
}
