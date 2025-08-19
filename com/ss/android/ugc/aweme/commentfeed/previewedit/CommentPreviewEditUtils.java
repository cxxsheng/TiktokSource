package com.ss.android.ugc.aweme.commentfeed.previewedit;

import X.C0KK8;
import X.C1053070dOw;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CommentEditOutData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1410000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CommentPreviewEditUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0KK8 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("startCommentPreviewEdit");
        commentLoggerBuilderLIZIZ.LJ("CommentPreviewEditUtils", "startCommentPreviewEdit");
        commentLoggerBuilderLIZIZ.LIZ("params", params.toString());
        commentLoggerBuilderLIZIZ.LIZLLL();
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(params.LIZJ);
        Creation creation = CreationDslKt.creation(new ALambdaS82S0110000_12(zIsNotNullOrEmpty, params, 8));
        FragmentActivity fragmentActivity = params.LIZ;
        Function0<Unit> function0 = params.LIZLLL;
        Function1<CommentEditOutData, Unit> function1 = params.LJ;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(fragmentActivity);
        asyncServiceAsyncSpi.execute(new ALambdaS1S1410000_12((Activity) fragmentActivity, (Activity) "CommentPreviewEditFlowControl.CallbackTAG", (String) zIsNotNullOrEmpty, (boolean) creation, (Creation) function1, (Function1<? super CommentEditOutData, Unit>) function0, (Function0<Unit>) 0));
    }
}
