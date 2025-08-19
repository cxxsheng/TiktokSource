package com.bytedance.ies.fluent2.net;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface FluentRepository<Item, Response, RequestParam> {

    public interface Cache<Response> {

        public static final class DefaultImpls {
            public static <Response> boolean placeHolder(Cache<Response> cache) {
                Intrinsics.checkNotNullParameter(cache, "this");
                return true;
            }
        }

        void loadCacheData(DataCallback<Response> dataCallback);

        boolean placeHolder();
    }

    public interface Preload<Response> {
        void loadPreloadData(DataCallback<Response> dataCallback);
    }

    List<Item> convert(Response response);

    Response onRequest(RequestType requestType, RequestParam requestparam);

    RequestParam requestParam(RequestType requestType, Response response);
}
