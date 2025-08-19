package com.ss.android.ugc.aweme.sticker.preset;

import X.C1G59;
import X.C970540bFp;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.sticker.handler.EffectUGCDataHandler;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import java.util.List;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1", f = "RecordPresetResourceLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $effectSocialData;
    public final /* synthetic */ RecordPresetResource $resource;
    public int label;
    public final /* synthetic */ RecordPresetResourceLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1(RecordPresetResource recordPresetResource, RecordPresetResourceLoader recordPresetResourceLoader, String str, Continuation<? super RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1> continuation) {
        super(2, continuation);
        this.$resource = recordPresetResource;
        this.this$0 = recordPresetResourceLoader;
        this.$effectSocialData = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1(this.$resource, this.this$0, this.$effectSocialData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> compatEffectIds = this.$resource.getCompatEffectIds();
            if (compatEffectIds != null) {
                str = compatEffectIds.get(0);
            } else {
                str = null;
            }
            Intrinsics.checkNotNull(str);
            EffectUGCDownloader effectUGCDownloaderInvoke = this.this$0.l.invoke();
            String str2 = this.$effectSocialData;
            CoroutineScope coroutineScope = (CoroutineScope) this.this$0.D.getValue();
            Function2<String, String, Unit> function2 = new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4) {
                    String ugcId = str3;
                    String savePath = str4;
                    Intrinsics.checkNotNullParameter(ugcId, "ugcId");
                    Intrinsics.checkNotNullParameter(savePath, "savePath");
                    String effectId = str;
                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                    if (!TextUtils.isEmpty(effectId)) {
                        Map<String, String> map = EffectUGCDataHandler.k;
                        map.put(effectId, savePath);
                        EffectUGCDataHandler.l.postValue(map);
                    }
                    C970540bFp c970540bFp = C970540bFp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("effect ugc data handle success!, effectId = ");
                    sb.append(str);
                    sb.append(", ugcId = ");
                    sb.append(ugcId);
                    C1G59.LJIILIIL(c970540bFp, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            };
            final String str3 = this.$effectSocialData;
            EffectUGCDownloader.LIZ(effectUGCDownloaderInvoke, str2, str, coroutineScope, false, function2, new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader$checkEffectUGCDataAndLoad$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str4) {
                    int iIntValue = num.intValue();
                    String msg = str4;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C970540bFp c970540bFp = C970540bFp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("callback errCode = ");
                    sb.append(iIntValue);
                    sb.append(", msg = ");
                    sb.append(msg);
                    sb.append(", ugcData = ");
                    sb.append(str3);
                    sb.append(", effectId = ");
                    sb.append(str);
                    C1G59.LJI(c970540bFp, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
