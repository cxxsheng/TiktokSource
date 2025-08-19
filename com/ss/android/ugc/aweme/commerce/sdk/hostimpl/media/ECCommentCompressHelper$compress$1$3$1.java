package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import X.C453100Hiz;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper$compress$1$3$1", f = "ECCommentCompressHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ECCommentCompressHelper$compress$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dstDir;
    public final /* synthetic */ ArrayList<String> $images;
    public final /* synthetic */ int $index;
    public final /* synthetic */ HashMap<String, String> $videoInfos;
    public final /* synthetic */ ArrayList<String> $videos;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCommentCompressHelper$compress$1$3$1(ArrayList<String> arrayList, int i, String str, ArrayList<String> arrayList2, HashMap<String, String> map, Continuation<? super ECCommentCompressHelper$compress$1$3$1> continuation) {
        super(2, continuation);
        this.$videos = arrayList;
        this.$index = i;
        this.$dstDir = str;
        this.$images = arrayList2;
        this.$videoInfos = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECCommentCompressHelper$compress$1$3$1(this.$videos, this.$index, this.$dstDir, this.$images, this.$videoInfos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int size;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$videos.get(this.$index);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = str;
            String strLIZ = C453100Hiz.LIZ(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$dstDir);
            sb.append(File.separator);
            sb.append(this.$index);
            ArrayList<String> arrayList = this.$images;
            if (arrayList != null) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            sb.append(size);
            String strRelease = StringBuilderCache.release(sb);
            if (FileHelper.LIZIZ(strLIZ, strRelease)) {
                this.$videoInfos.put(str2, strRelease);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
