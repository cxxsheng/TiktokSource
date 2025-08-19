package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C041T;
import X.C21237017wz;
import X.C519880KKh;
import X.C520030KKw;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EditorResource;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod$handleImages$4$imageDeferreds$1$1", f = "XPoiCreationPublishMethod.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XPoiCreationPublishMethod$handleImages$4$imageDeferreds$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dir;
    public final /* synthetic */ ConcurrentHashMap<Integer, C519880KKh> $downloadList;
    public final /* synthetic */ Map.Entry<Integer, C519880KKh> $it;
    public final /* synthetic */ Vector<EditorResource> $resultList;
    public int label;
    public final /* synthetic */ XPoiCreationPublishMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationPublishMethod$handleImages$4$imageDeferreds$1$1(Map.Entry<Integer, C519880KKh> entry, String str, Vector<EditorResource> vector, XPoiCreationPublishMethod xPoiCreationPublishMethod, ConcurrentHashMap<Integer, C519880KKh> concurrentHashMap, Continuation<? super XPoiCreationPublishMethod$handleImages$4$imageDeferreds$1$1> continuation) {
        super(2, continuation);
        this.$it = entry;
        this.$dir = str;
        this.$resultList = vector;
        this.this$0 = xPoiCreationPublishMethod;
        this.$downloadList = concurrentHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XPoiCreationPublishMethod$handleImages$4$imageDeferreds$1$1(this.$it, this.$dir, this.$resultList, this.this$0, this.$downloadList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(this.$it.getKey().intValue());
            String strRelease = StringBuilderCache.release(sb);
            String str = this.$it.getValue().LIZ;
            String str2 = this.$dir;
            this.label = 1;
            obj = PoiImageDownloadHelper.LIZIZ(str, str2, strRelease, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C520030KKw c520030KKw = (C520030KKw) obj;
        if (C041T.LIZ(c520030KKw.LIZIZ)) {
            this.$resultList.get(this.$it.getKey().intValue()).setUrl(c520030KKw.LIZIZ);
            this.$resultList.get(this.$it.getKey().intValue()).setLocal(Boxing.boxBoolean(true));
            long jCurrentTimeMillis = System.currentTimeMillis();
            XPoiCreationPublishMethod xPoiCreationPublishMethod = this.this$0;
            XPoiCreationPublishMethod.LIZIZ(xPoiCreationPublishMethod, this.$downloadList.size(), this.$it.getValue().LIZ, Boxing.boxLong(jCurrentTimeMillis - xPoiCreationPublishMethod.e), null, 8);
        }
        String str3 = c520030KKw.LIZIZ;
        if (str3 == null || str3.length() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url: ");
            sb2.append(this.$it.getValue().LIZ);
            sb2.append(", errorMsg: ");
            BaseException baseException = c520030KKw.LIZJ;
            Integer numBoxInt = null;
            if (baseException != null) {
                message = baseException.getMessage();
            } else {
                message = null;
            }
            sb2.append(message);
            String strRelease2 = StringBuilderCache.release(sb2);
            XPoiCreationPublishMethod xPoiCreationPublishMethod2 = this.this$0;
            BaseException baseException2 = c520030KKw.LIZJ;
            if (baseException2 != null) {
                numBoxInt = Boxing.boxInt(C21237017wz.LIZ(baseException2));
            }
            xPoiCreationPublishMethod2.LIZJ(103, numBoxInt, strRelease2);
        }
        return Unit.INSTANCE;
    }
}
