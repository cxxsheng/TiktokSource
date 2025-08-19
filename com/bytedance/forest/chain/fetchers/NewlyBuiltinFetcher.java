package com.bytedance.forest.chain.fetchers;

import X.C1530670ppG;
import X.C1530830ppW;
import X.C1532000prP;
import X.C526370Kds;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NewlyBuiltinFetcher extends ResourceFetcher {
    public static final C1530830ppW Companion = new Object() { // from class: X.0ppW
    };
    public static final String TAG = "BuiltinFetcher";

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    public NewlyBuiltinFetcher(Forest forest) {
        super(forest);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        fetchAsync(request, response, AFLambdaS389S0000000_31.get$arr$(22));
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, Unit> function1) {
        boolean z;
        Object objCreateFailure;
        long jLongValue;
        getContext$forest_release().LIZIZ(null, new String[]{"builtin_start"});
        C1530670ppG.LIZ(getContext$forest_release().LJI, 4, "BuiltinFetcher", "start to fetch from builtin", true, null, "builtin_start", 16);
        GeckoModel geckoModel = request.getGeckoModel();
        if (geckoModel.getAccessKey().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !geckoModel.LIZIZ()) {
            try {
                objCreateFailure = C1532000prP.LJI(getContext$forest_release().LIZJ, geckoModel.getAccessKey(), geckoModel.getChannel(), geckoModel.getBundle());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.cha5.fetchers.NewlyBuiltinFetcher", "fetchAsync", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1530670ppG c1530670ppG = getContext$forest_release().LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get builtin path from gecko failed, ");
                sb.append(thM1869exceptionOrNullimpl);
                C1530670ppG.LIZ(c1530670ppG, 5, "BuiltinFetcher", StringBuilderCache.release(sb), true, thM1869exceptionOrNullimpl, null, 32);
                ErrorInfo errorInfo = response.getErrorInfo();
                ErrorInfo.Type type = ErrorInfo.Type.Builtin;
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "";
                }
                errorInfo.LIZJ(type, 2, message);
                getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
                function1.invoke(response);
                return;
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C526370Kds c526370Kds = (C526370Kds) objCreateFailure;
            if (c526370Kds == null) {
                response.getErrorInfo().LIZJ(ErrorInfo.Type.Builtin, 2, "builtin info from gecko is NULL");
                getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
                function1.invoke(response);
                return;
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(c526370Kds.LIZJ)) {
                ErrorInfo errorInfo2 = response.getErrorInfo();
                ErrorInfo.Type type2 = ErrorInfo.Type.Builtin;
                String str = c526370Kds.LIZJ;
                if (str == null) {
                    str = "";
                }
                errorInfo2.LIZJ(type2, 2, str);
                getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
                function1.invoke(response);
                return;
            }
            String str2 = c526370Kds.LIZ;
            if (str2 != null && str2.length() != 0) {
                String str3 = c526370Kds.LIZ;
                if (str3 == null) {
                    Intrinsics.throwNpe();
                }
                Uri it = Uri.parse(str3);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (Intrinsics.areEqual(it.getScheme(), "file")) {
                    String path = it.getPath();
                    if (!new File(path).exists()) {
                        ErrorInfo errorInfo3 = response.getErrorInfo();
                        ErrorInfo.Type type3 = ErrorInfo.Type.Builtin;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("builtin file ");
                        sb2.append(path);
                        sb2.append(" not exists");
                        errorInfo3.LIZJ(type3, 3, StringBuilderCache.release(sb2));
                        getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
                        function1.invoke(response);
                        return;
                    }
                }
                response.LJIILL(true);
                response.LJIIJJI(c526370Kds.LIZ);
                Long l = c526370Kds.LIZIZ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                response.LJIILLIIL(jLongValue);
                response.LJIIL(ResourceFrom.BUILTIN);
                response.LJIIJ(true);
                response.LJIILIIL(getContext$forest_release().LIZ(new NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1(this, c526370Kds, it), request));
                getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
                function1.invoke(response);
                return;
            }
            response.getErrorInfo().LIZJ(ErrorInfo.Type.Builtin, 2, "builtin path info from gecko is null or empty");
            getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
            function1.invoke(response);
            return;
        }
        response.getErrorInfo().LIZJ(ErrorInfo.Type.Builtin, 1, "ak/channel/bundle is empty");
        getContext$forest_release().LIZIZ(null, new String[]{"builtin_finish"});
        function1.invoke(response);
    }
}
