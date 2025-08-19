package com.ss.android.ugc.aweme.album.check;

import X.C0K3V;
import X.C1G59;
import X.C418110GKw;
import X.C501650Jf6;
import X.InterfaceC501660Jf7;
import Y.ACallableS399S0100000_12;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ExtractMusicVideoLegalChecker implements InterfaceC501660Jf7 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(59));
    public final HashSet<String> LIZIZ;

    @Override // X.InterfaceC501660Jf7
    public final void LIZ() {
    }

    public ExtractMusicVideoLegalChecker() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("video/mp4");
        hashSet.add("video/quicktime");
        this.LIZIZ = hashSet;
    }

    @Override // X.InterfaceC501660Jf7
    public final void LIZIZ(MediaModel mediaModel, long j, long j2, boolean z, HashMap<String, VEUtils.VEVideoFileInfo> map, final Function1<? super C0K3V, Unit> onSuccess, final Function1<? super C0K3V, Unit> onError) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!FileUtils.LIZJ(mediaModel.getFileLocalUriPath())) {
            onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, "error_path", -4, ""));
            return;
        }
        String fileLocalUriPath = mediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        final String strLIZ = C501650Jf6.LIZ(fileLocalUriPath);
        String mimeType = mediaModel.getMimeType();
        if (mimeType != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = mimeType.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        if (!TextUtils.isEmpty(mediaModel.getMimeType()) && this.LIZIZ.contains(lowerCase)) {
            if (mediaModel.getDuration() < j) {
                onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, -1, ""));
                return;
            } else if (j2 != -1 && mediaModel.getDuration() > j2) {
                onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, -6, ""));
                return;
            } else {
                Task.call(new ACallableS399S0100000_12(mediaModel, 4), (Executor) this.LIZ.getValue()).continueWith(new Continuation() { // from class: X.0Jdn
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Integer num = (Integer) task.getResult();
                        if (num != null && num.intValue() == 0) {
                            Function1<C0K3V, Unit> function1 = onSuccess;
                            this.getClass();
                            function1.invoke(new C0K3V(true, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, 0, ""));
                        } else {
                            Function1<C0K3V, Unit> function12 = onError;
                            this.getClass();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            String str = strLIZ;
                            Object result = task.getResult();
                            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                            function12.invoke(new C0K3V(false, "LocalVideoLegalChecker", jCurrentTimeMillis2, str, ((Number) result).intValue(), ""));
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalVideoLegalChecker");
        sb.append(" ImportVideoTypeError:");
        sb.append(lowerCase);
        C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
        onError.invoke(new C0K3V(false, "LocalVideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, -2, lowerCase));
    }
}
