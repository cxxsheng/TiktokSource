package com.ss.android.ugc.aweme.utils;

import X.C0WV8;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ObjectExtKt {
    public static final int toInt(boolean z) {
        return z ? 1 : 0;
    }

    public static final FragmentActivity tryAsFragmentActivity(Context context) {
        Activity activityLIZ = C0WV8.LIZ(context);
        if (activityLIZ instanceof FragmentActivity) {
            return (FragmentActivity) activityLIZ;
        }
        return null;
    }

    public static final int getStatusCode(int i, Throwable th) {
        return getNetStatusCode(i, th);
    }

    public static final <T> void doIfNotNull(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (t2 != null) {
            block.invoke(t2);
        }
    }

    public static final <T> T doIfNull(T t2, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (t2 == null) {
            block.invoke();
        }
        return t2;
    }

    public static final String getErrorMsg(String str, Throwable th) {
        String errorMsg;
        if ((th instanceof ApiServerException) && (errorMsg = ((ApiServerException) th).getErrorMsg()) != null && errorMsg.length() != 0) {
            return errorMsg;
        }
        return str;
    }

    public static final int getErrorCode(int i, Throwable th) {
        if (th instanceof ApiException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() != 0) {
                return cronetIOException.getStatusCode();
            }
            return cronetIOException.getCronetInternalErrorCode();
        }
        if (th instanceof NetworkNotAvailabeException) {
            return ((NetworkNotAvailabeException) th).getCronetInternalErrorCode();
        }
        if (!(th instanceof HttpResponseException)) {
            return i;
        }
        return ((HttpResponseException) th).getStatusCode();
    }

    public static final int getNetStatusCode(int i, Throwable th) {
        if (th instanceof ApiException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof CronetIOException) {
            return ((CronetIOException) th).getStatusCode();
        }
        if (!(th instanceof HttpResponseException)) {
            return i;
        }
        return ((HttpResponseException) th).getStatusCode();
    }
}
