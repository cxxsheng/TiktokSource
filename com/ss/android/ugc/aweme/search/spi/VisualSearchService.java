package com.ss.android.ugc.aweme.search.spi;

import Y.ACallableS397S0100000_10;
import Y.AFunctionS459S0100000_26;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.IVisualSearchService;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class VisualSearchService implements IVisualSearchService {
    @Override // com.ss.android.ugc.aweme.search.IVisualSearchService
    public final Class<? extends FragmentActivity> LIZ() {
        return VisualSearchActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.search.IVisualSearchService
    public final Observable<HashMap<String, Object>> requestMultiSearchPageData(final Context context, final Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final HashMap map = new HashMap();
        return Observable.fromCallable(new Callable() { // from class: X.0HQg
            /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.concurrent.FutureTask] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure;
                Ref.ObjectRef<FutureTask<HashMap<String, Object>>> objectRef2 = objectRef;
                final Context context2 = context;
                final Map<String, Object> map2 = params;
                final HashMap<String, Object> map3 = map;
                objectRef2.element = new FutureTask(new Runnable() { // from class: X.0gye
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Bitmap bitmapLJ;
                        Context context3 = context2;
                        Map<String, Object> params2 = map2;
                        HashMap<String, Object> result = map3;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        Intrinsics.checkNotNullParameter(params2, "params");
                        Intrinsics.checkNotNullParameter(result, "result");
                        try {
                            if (params2.containsKey("image_path")) {
                                Object obj = params2.get("image_path");
                                if ((obj instanceof String) && (str = (String) obj) != null && !StringsKt__StringsKt.isBlank(str) && (bitmapLJ = C1218180hhF.LJ(Uri.parse(C526720KeR.LIZ(str)), context3)) != null) {
                                    C1190510gyc.LIZ(C1218180hhF.LIZJ(95, bitmapLJ), params2, result);
                                    return;
                                }
                                return;
                            }
                            if (params2.containsKey("image")) {
                                C1190510gyc.LIZ((byte[]) params2.get("image"), params2, result);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ut.vis9", "re", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, map3);
                Task.callInBackground(new ACallableS397S0100000_10(objectRef, 17));
                try {
                    FutureTask<HashMap<String, Object>> futureTask = objectRef.element;
                    if (futureTask != null) {
                        objCreateFailure = (HashMap) futureTask.get();
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.spi.VisualSearchService$requestMultiSearchPageData$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                HashMap map4 = new HashMap();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    return map4;
                }
                return objCreateFailure;
            }
        }).onErrorResumeNext(new AFunctionS459S0100000_26((AnonymousClass2) new Function1<Throwable, ObservableSource<? extends HashMap<String, Object>>>() { // from class: com.ss.android.ugc.aweme.search.spi.VisualSearchService.requestMultiSearchPageData.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends HashMap<String, Object>> invoke(Throwable th) {
                Throwable t2 = th;
                Intrinsics.checkNotNullParameter(t2, "t");
                return Observable.empty();
            }
        }, 7));
    }
}
