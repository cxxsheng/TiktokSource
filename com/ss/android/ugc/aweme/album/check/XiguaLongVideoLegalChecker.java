package com.ss.android.ugc.aweme.album.check;

import X.C0K3V;
import X.C1G59;
import X.C418110GKw;
import X.C501650Jf6;
import X.InterfaceC501660Jf7;
import Y.ACallableS109S0200000_12;
import android.content.Context;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS5S0500100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class XiguaLongVideoLegalChecker implements InterfaceC501660Jf7 {
    public final Lazy LIZ;

    @Override // X.InterfaceC501660Jf7
    public final void LIZ() {
    }

    public XiguaLongVideoLegalChecker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(61));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(Function1 function1, Ref.ObjectRef objectRef, long j, int i) {
        function1.invoke(new C0K3V(false, "XiguaLongVideoLegalChecker", j, (String) objectRef.element, i, ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
    @Override // X.InterfaceC501660Jf7
    public final void LIZIZ(MediaModel mediaModel, long j, long j2, boolean z, HashMap<String, VEUtils.VEVideoFileInfo> map, Function1<? super C0K3V, Unit> onSuccess, Function1<? super C0K3V, Unit> onError) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "error_path";
        String fileLocalUriPath = mediaModel.getFileLocalUriPath();
        if (fileLocalUriPath != null) {
            objectRef.element = C501650Jf6.LIZ(fileLocalUriPath);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!FileUtils.LIZJ(mediaModel.getFileLocalUriPath())) {
            LIZJ(onError, objectRef, System.currentTimeMillis() - jCurrentTimeMillis, -4);
            return;
        }
        String mimeType = mediaModel.getMimeType();
        if (mimeType != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            lowerCase = mimeType.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        if (!TextUtils.isEmpty(mediaModel.getMimeType()) && TextUtils.equals("video/mp4", lowerCase)) {
            if (mediaModel.getDuration() < PageSessionHandleDelay.DEFAULT) {
                LIZJ(onError, objectRef, System.currentTimeMillis() - jCurrentTimeMillis, -10);
                return;
            } else {
                if (mediaModel.getDuration() > 3600000) {
                    LIZJ(onError, objectRef, System.currentTimeMillis() - jCurrentTimeMillis, -11);
                    return;
                }
                final ALambdaS5S0500100_12 aLambdaS5S0500100_12 = new ALambdaS5S0500100_12(mediaModel, (MediaModel) this, (XiguaLongVideoLegalChecker) jCurrentTimeMillis, (long) onSuccess, (Function1<? super C0K3V, Unit>) objectRef, (Ref.ObjectRef<String>) onError, (Function1<? super C0K3V, Unit>) 0);
                final Ref.IntRef intRef = new Ref.IntRef();
                Task.call(new ACallableS109S0200000_12(intRef, mediaModel, 3), (Executor) this.LIZ.getValue()).continueWith(new Continuation() { // from class: X.02e8
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Function2<Integer, Integer, Unit> function2 = aLambdaS5S0500100_12;
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        function2.invoke(result, Integer.valueOf(intRef.element));
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XiguaLongVideoLegalChecker");
        sb.append(" ImportVideoTypeError:");
        sb.append(lowerCase);
        C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
        onError.invoke(new C0K3V(false, "XiguaLongVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, (String) objectRef.element, -2, lowerCase));
    }
}
