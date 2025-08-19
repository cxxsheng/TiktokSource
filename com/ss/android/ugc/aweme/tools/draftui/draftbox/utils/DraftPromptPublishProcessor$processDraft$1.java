package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C0GFS;
import X.C1G59;
import X.C426070GgU;
import android.app.Activity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$processDraft$1", f = "DraftPromptPublishProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftPromptPublishProcessor$processDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ List<BriefAwemeDraft> $drafts;
    public int label;
    public final /* synthetic */ C426070GgU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftPromptPublishProcessor$processDraft$1(List<? extends BriefAwemeDraft> list, C426070GgU c426070GgU, Activity activity, Continuation<? super DraftPromptPublishProcessor$processDraft$1> continuation) {
        super(2, continuation);
        this.$drafts = list;
        this.this$0 = c426070GgU;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftPromptPublishProcessor$processDraft$1(this.$drafts, this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strRelease;
        List<BriefAwemeDraft> list;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (C426070GgU.LJFF.isEmpty() && (list = this.$drafts) != null && !list.isEmpty()) {
                C426070GgU c426070GgU = this.this$0;
                List<BriefAwemeDraft> list2 = this.$drafts;
                c426070GgU.getClass();
                C1G59.LJIILIIL(C0GFS.LIZIZ, "DraftPromptPublishProcessor calculateDraftMapper");
                List<BriefAwemeDraft> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10)), 16));
                for (BriefAwemeDraft briefAwemeDraft : mutableList) {
                    Pair pair = TuplesKt.to(briefAwemeDraft.LIZIZ(), Long.valueOf(briefAwemeDraft.LIZJ()));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                ConcurrentHashMap<String, Long> concurrentHashMap = C426070GgU.LJFF;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(linkedHashMap);
            }
            C426070GgU c426070GgU2 = this.this$0;
            Activity activity = this.$activity;
            c426070GgU2.getClass();
            if (activity != null) {
                ConcurrentHashMap<String, Long> concurrentHashMap2 = C426070GgU.LJFF;
                if (!concurrentHashMap2.isEmpty()) {
                    Intrinsics.checkNotNullExpressionValue(concurrentHashMap2.values(), "<get-values>(...)");
                    float fSumOfLong = CollectionsKt___CollectionsKt.sumOfLong(r1) / 1048576.0f;
                    int iCeil = (int) Math.ceil(DeviceInfo.LJI(activity) / 1.07374182E9f);
                    C0GFS c0gfs = C0GFS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DraftPromptPublishProcessor determineShowPrompt draftSpace=");
                    sb.append(fSumOfLong);
                    sb.append(" deviceFreeSpace=");
                    sb.append(iCeil);
                    C1G59.LJIILIIL(c0gfs, StringBuilderCache.release(sb));
                    if (iCeil <= SettingsManager.getInstance().getIntValue("free_disk_space_minimum", 5) && fSumOfLong > 50.0f) {
                        if (fSumOfLong < 1024.0f) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(MathKt__MathJVMKt.roundToInt(fSumOfLong));
                            sb2.append(" MB");
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            DecimalFormat decimalFormat = new DecimalFormat("#.#");
                            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(decimalFormat.format(Float.valueOf(fSumOfLong / 1024)));
                            sb3.append(" GB");
                            strRelease = StringBuilderCache.release(sb3);
                        }
                        BuildersKt__Builders_commonKt.launch$default(c426070GgU2.LIZ, Dispatchers.getMain(), null, new DraftPromptPublishProcessor$determineShowPrompt$1(c426070GgU2, activity, fSumOfLong, iCeil, strRelease, null), 2, null);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
