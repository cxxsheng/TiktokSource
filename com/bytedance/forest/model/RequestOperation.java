package com.bytedance.forest.model;

import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.ResourceFetcherChain;
import com.bytedance.forest.chain.fetchers.ResourceFetcher;

/* loaded from: classes26.dex */
public class RequestOperation {
    public final RequestParams LIZ;
    public final String LIZIZ;
    public final Forest LIZJ;
    public volatile ResourceFetcherChain LIZLLL;
    public volatile Status LJ;

    public Response execute() {
        if (this.LJ != Status.PENDING) {
            return null;
        }
        this.LJ = Status.FETCHING;
        return this.LIZJ.fetchSync$forest_release(this);
    }

    public final void LIZ() {
        if (this.LJ == Status.FETCHING || this.LJ == Status.PENDING) {
            this.LJ = Status.CANCELED;
            ResourceFetcherChain resourceFetcherChain = this.LIZLLL;
            if (resourceFetcherChain != null && !resourceFetcherChain.LIZIZ) {
                resourceFetcherChain.LIZIZ = true;
                ResourceFetcher resourceFetcher = resourceFetcherChain.LIZ;
                if (resourceFetcher != null) {
                    resourceFetcher.cancel();
                }
            }
        }
    }

    public RequestOperation(RequestParams requestParams, String str, Forest forest, ResourceFetcherChain resourceFetcherChain, Status status) {
        this.LIZ = requestParams;
        this.LIZIZ = str;
        this.LIZJ = forest;
        this.LIZLLL = resourceFetcherChain;
        this.LJ = status;
    }
}
