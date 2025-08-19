package com.bytedance.sdk.xbridge.cn.registry.core.model.idl;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;

/* loaded from: classes26.dex */
public interface CompletionBlock<S extends XBaseResultModel> {
    void onFailure(int i, String str, S s);

    @Deprecated(level = DeprecationLevel.WARNING, message = "just for compatibility with old bridge")
    void onRawSuccess(S s);

    void onSuccess(S s, String str);

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void onSuccess$default(CompletionBlock completionBlock, XBaseResultModel xBaseResultModel, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = "";
                }
                completionBlock.onSuccess(xBaseResultModel, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onFailure$default(CompletionBlock completionBlock, int i, String str, XBaseResultModel xBaseResultModel, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    str = "";
                }
                if ((i2 & 4) != 0) {
                    xBaseResultModel = null;
                }
                completionBlock.onFailure(i, str, xBaseResultModel);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
        }
    }
}
