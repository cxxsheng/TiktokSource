package com.bytedance.forest.chain;

import X.C1530670ppG;
import X.C1530850ppY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.ResourceFetcher;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.postprocessor.ResourceProcessChain;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResourceFetcherChain {
    public ResourceFetcher LIZ;
    public volatile boolean LIZIZ;
    public final Request LIZJ;
    public final Response LIZLLL;
    public final LinkedList<Class<? extends ResourceFetcher>> LJ;
    public final ResourceProcessChain LJFF;
    public final C1530850ppY LJI;

    public final void LIZJ(Function1<? super Response, Unit> function1) {
        try {
            ResourceFetcher resourceFetcherLIZ = LIZ(this.LIZJ);
            resourceFetcherLIZ.fetchAsync(this.LIZJ, this.LIZLLL, new ALambdaS254S0300000_31(this, function1, resourceFetcherLIZ, 3));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.cha5.ResourceFetcherChain", "fetchAsync", "java/lang/Throwable", ProfileManager.VERSION);
            C1530670ppG.LIZ(this.LJI.LJI, 6, "ResourceFetcherChain", " onException ", false, th, null, 40);
            if (!this.LJ.isEmpty()) {
                LIZJ(function1);
                return;
            }
            Response response = this.LIZLLL;
            ErrorInfo errorInfo = response.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.Pipeline;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceFetcherChain# ");
            sb.append(th.getMessage());
            errorInfo.LIZJ(type, 3, StringBuilderCache.release(sb));
            function1.invoke(response);
        }
    }

    public final ResourceFetcher LIZ(Request request) {
        Class<? extends ResourceFetcher> fetcherClz = this.LJ.pop();
        C1530670ppG c1530670ppG = this.LJI.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to create fetcher by class ");
        Intrinsics.checkExpressionValueIsNotNull(fetcherClz, "fetcherClz");
        sb.append(fetcherClz.getSimpleName());
        C1530670ppG.LIZ(c1530670ppG, 4, "ResourceFetcherChain", StringBuilderCache.release(sb), true, null, "create_fetcher", 16);
        try {
            try {
                C1530850ppY c1530850ppY = this.LJI;
                StringBuilder sb2 = new StringBuilder();
                String simpleName = fetcherClz.getSimpleName();
                Intrinsics.checkExpressionValueIsNotNull(simpleName, "fetcherClz.simpleName");
                Locale locale = Locale.ENGLISH;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ENGLISH");
                String lowerCase = simpleName.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                sb2.append(lowerCase);
                sb2.append("_create_start");
                c1530850ppY.LIZIZ(null, new String[]{sb2.toString()});
                ResourceFetcher resourceFetcherNewInstance = fetcherClz.getConstructor(Forest.class).newInstance(request.getForest());
                resourceFetcherNewInstance.setContext$forest_release(this.LJI);
                this.LIZ = resourceFetcherNewInstance;
                C1530850ppY c1530850ppY2 = this.LJI;
                StringBuilder sb3 = new StringBuilder();
                String simpleName2 = fetcherClz.getSimpleName();
                Intrinsics.checkExpressionValueIsNotNull(simpleName2, "fetcherClz.simpleName");
                String lowerCase2 = simpleName2.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                sb3.append(lowerCase2);
                sb3.append("_create_finish");
                c1530850ppY2.LIZIZ(null, new String[]{sb3.toString()});
                return resourceFetcherNewInstance;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.for2.cha5.ResourceFetcherChain", "createFetcher", "java/lang/Exception", ProfileManager.VERSION);
                throw new IllegalStateException("create fetcher failed", e);
            }
        } catch (Throwable th) {
            C1530850ppY c1530850ppY3 = this.LJI;
            StringBuilder sb4 = new StringBuilder();
            String simpleName3 = fetcherClz.getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName3, "fetcherClz.simpleName");
            Locale locale2 = Locale.ENGLISH;
            Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.ENGLISH");
            String lowerCase3 = simpleName3.toLowerCase(locale2);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase3, "(this as java.lang.String).toLowerCase(locale)");
            sb4.append(lowerCase3);
            sb4.append("_create_finish");
            c1530850ppY3.LIZIZ(null, new String[]{sb4.toString()});
            throw th;
        }
    }

    public final void LIZIZ(Function1<? super Response, Unit> function1) {
        boolean z;
        Function1<? super Response, Unit> aLambdaS504S0200000_31;
        String simpleName = null;
        this.LJI.LJI.LIZIZ(4, "ResourceFetcherChain", true, null, "res_pipeline", new ALambdaS862S0100000_31(this, 104));
        if (!this.LIZJ.getFetcherSequence().contains(FetcherType.GECKO)) {
            this.LIZLLL.getErrorInfo().LIZJ(ErrorInfo.Type.Gecko, 1, "disabled_by_config");
        }
        if (this.LJ.isEmpty()) {
            ErrorInfo errorInfo = this.LIZLLL.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.Pipeline;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceFetcherChain# no fetcher for url:");
            sb.append(this.LIZJ.getOriginUrl());
            sb.append(" geckoModel:");
            sb.append(this.LIZJ.getGeckoModel());
            errorInfo.LIZJ(type, 1, StringBuilderCache.release(sb));
            function1.invoke(this.LIZLLL);
            return;
        }
        if (this.LJFF == null) {
            z = true;
        } else {
            z = false;
        }
        String message = null;
        if (!z || (aLambdaS504S0200000_31 = function1) == null) {
            aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(this, function1, 15);
        }
        if (this.LIZJ.isASync()) {
            LIZJ(aLambdaS504S0200000_31);
            return;
        }
        while (true) {
            if (!(!this.LJ.isEmpty())) {
                break;
            }
            try {
                ResourceFetcher resourceFetcherLIZ = LIZ(this.LIZJ);
                resourceFetcherLIZ.fetchSync(this.LIZJ, this.LIZLLL);
                if (this.LIZLLL.isSucceed()) {
                    Response response = this.LIZLLL;
                    String simpleName2 = resourceFetcherLIZ.getClass().getSimpleName();
                    Intrinsics.checkExpressionValueIsNotNull(simpleName2, "fetcher.javaClass.simpleName");
                    response.LJIJI = simpleName2;
                    aLambdaS504S0200000_31.invoke(this.LIZLLL);
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.cha5.ResourceFetcherChain", "fetchSync", "java/lang/Throwable", ProfileManager.VERSION);
                if (this.LJ.isEmpty()) {
                    ErrorInfo errorInfo2 = this.LIZLLL.getErrorInfo();
                    ErrorInfo.Type type2 = ErrorInfo.Type.Pipeline;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("catch error on ");
                    ResourceFetcher resourceFetcher = this.LIZ;
                    if (resourceFetcher != null) {
                        simpleName = resourceFetcher.getClass().getSimpleName();
                    }
                    sb2.append(simpleName);
                    sb2.append(", error:");
                    sb2.append(th.getMessage());
                    sb2.append(' ');
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        message = cause.getMessage();
                    }
                    sb2.append(message);
                    errorInfo2.LIZJ(type2, 3, StringBuilderCache.release(sb2));
                } else {
                    this.LJI.LJI.LIZIZ(6, "ResourceFetcherChain", true, th, "fetcher_load_error", new ALambdaS833S0100000_2(th, 151));
                }
            }
            if (this.LIZIZ) {
                Response response2 = this.LIZLLL;
                response2.LIZ = true;
                response2.getErrorInfo().LIZJ(ErrorInfo.Type.Pipeline, 2, "ResourceFetcherChain# on cancel load");
                break;
            }
        }
        aLambdaS504S0200000_31.invoke(this.LIZLLL);
    }

    public ResourceFetcherChain(Request request, Response response, LinkedList<Class<? extends ResourceFetcher>> linkedList, ResourceProcessChain resourceProcessChain, C1530850ppY c1530850ppY) {
        this.LIZJ = request;
        this.LIZLLL = response;
        this.LJ = linkedList;
        this.LJFF = resourceProcessChain;
        this.LJI = c1530850ppY;
    }
}
