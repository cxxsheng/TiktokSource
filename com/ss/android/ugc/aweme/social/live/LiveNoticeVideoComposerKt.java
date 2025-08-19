package com.ss.android.ugc.aweme.social.live;

import Y.ACallableS19S1200000_12;
import android.content.Context;
import android.graphics.Bitmap;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS52S2200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class LiveNoticeVideoComposerKt {
    public static final void LIZ(Context context, UrlModel imageModel, LiveNoticeStruct liveNoticeStruct, String enterFrom, String shootWay, final Function1<? super VideoComposer, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Intrinsics.checkNotNullParameter(liveNoticeStruct, "liveNoticeStruct");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        final ALambdaS52S2200000_12 aLambdaS52S2200000_12 = new ALambdaS52S2200000_12(whenReadyGoNext, enterFrom, shootWay, liveNoticeStruct, 0);
        Integer width = imageModel.getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        int iIntValue = width.intValue();
        Integer height = imageModel.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        FrescoHelper.loadBitmapSynchronized(imageModel, iIntValue, height.intValue(), new ConsumerC() { // from class: X.0KJm
            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap == null) {
                    whenReadyGoNext.invoke(null);
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(string, DraftResourceType.CANVAS);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append("origin_");
                sb.append(jCurrentTimeMillis);
                sb.append("_live_notice_bg.png");
                final String strRelease = StringBuilderCache.release(sb);
                Task taskCallInBackground = Task.callInBackground(new ACallableS19S1200000_12(bitmap, strRelease, objectRef, 2));
                final Function2<String, String, Unit> function2 = aLambdaS52S2200000_12;
                taskCallInBackground.continueWithTask(new Continuation() { // from class: X.02eQ
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        function2.invoke(strRelease, string);
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    public static final void LIZIZ(Context context, UrlModel imageModel, LiveNoticeStruct liveNoticeStruct, String enterFrom, String shootWay, final Function1<? super Creation, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Intrinsics.checkNotNullParameter(liveNoticeStruct, "liveNoticeStruct");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        final ALambdaS52S2200000_12 aLambdaS52S2200000_12 = new ALambdaS52S2200000_12(whenReadyGoNext, enterFrom, shootWay, liveNoticeStruct, 1);
        Integer width = imageModel.getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        int iIntValue = width.intValue();
        Integer height = imageModel.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        FrescoHelper.loadBitmapSynchronized(imageModel, iIntValue, height.intValue(), new ConsumerC() { // from class: X.0KJn
            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap == null) {
                    whenReadyGoNext.invoke(null);
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(string, DraftResourceType.CANVAS);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append("origin_");
                sb.append(jCurrentTimeMillis);
                sb.append("_live_notice_bg.png");
                final String strRelease = StringBuilderCache.release(sb);
                Task taskCallInBackground = Task.callInBackground(new ACallableS19S1200000_12(bitmap, strRelease, objectRef, 3));
                final Function2<String, String, Unit> function2 = aLambdaS52S2200000_12;
                taskCallInBackground.continueWithTask(new Continuation() { // from class: X.02eR
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        function2.invoke(strRelease, string);
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
    }
}
