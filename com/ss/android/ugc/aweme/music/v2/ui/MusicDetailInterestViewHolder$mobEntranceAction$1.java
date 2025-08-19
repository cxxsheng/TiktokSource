package com.ss.android.ugc.aweme.music.v2.ui;

import X.C0G0D;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.utils.TrendsType;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder$mobEntranceAction$1", f = "MusicDetailInterestViewHolder.kt", i = {}, l = {659}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class MusicDetailInterestViewHolder$mobEntranceAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $eventName;
    public final /* synthetic */ Map<String, String> $extras;
    public final /* synthetic */ int $materialType;
    public final /* synthetic */ MusicDetailFragmentData $pageData;
    public final /* synthetic */ int $rank;
    public final /* synthetic */ Aweme $sourceAweme;
    public int label;
    public final /* synthetic */ MusicDetailInterestViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailInterestViewHolder$mobEntranceAction$1(MusicDetailInterestViewHolder musicDetailInterestViewHolder, String str, MusicDetailFragmentData musicDetailFragmentData, Aweme aweme, int i, int i2, Map<String, String> map, Continuation<? super MusicDetailInterestViewHolder$mobEntranceAction$1> continuation) {
        super(2, continuation);
        this.this$0 = musicDetailInterestViewHolder;
        this.$eventName = str;
        this.$pageData = musicDetailFragmentData;
        this.$sourceAweme = aweme;
        this.$materialType = i;
        this.$rank = i2;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicDetailInterestViewHolder$mobEntranceAction$1(this.this$0, this.$eventName, this.$pageData, this.$sourceAweme, this.$materialType, this.$rank, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder$mobEntranceAction$1$1", f = "MusicDetailInterestViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder$mobEntranceAction$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long lBoxLong;
        TrendsType trendsType;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Boolean boolValueOf = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Boolean> mutableStateFlow = this.this$0.g.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            if (FlowKt.first(mutableStateFlow, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String eventName = this.$eventName;
        String awemeId = this.$pageData.getAwemeId();
        Music musicO2 = this.this$0.o2();
        if (musicO2 != null) {
            lBoxLong = Boxing.boxLong(musicO2.getId());
        } else {
            lBoxLong = null;
        }
        Aweme aweme = this.$sourceAweme;
        int i2 = this.$materialType;
        int i3 = this.$rank;
        Map<String, String> extras = this.$extras;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (aweme != null && (unifiedMusicGroupStruct = aweme.unifiedMusicGroup) != null) {
            boolValueOf = Boolean.valueOf(TrendsDetailMobUtils.LJIIIIZZ(unifiedMusicGroupStruct));
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            trendsType = TrendsType.UGID;
        } else {
            trendsType = TrendsType.MUSIC;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", "music_detail");
        if (awemeId != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
        }
        if (lBoxLong != null) {
            eventMapBuilderNewBuilder.appendParam("music_id", lBoxLong.longValue());
        }
        eventMapBuilderNewBuilder.appendParam("trends_type", trendsType.getTypeName());
        eventMapBuilderNewBuilder.appendParam("material_type", i2);
        eventMapBuilderNewBuilder.appendParam("rank", i3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : extras.entrySet()) {
            String value = entry.getValue();
            if (value != null && !StringsKt__StringsKt.isBlank(value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.mob.MusicDetailMobUtils", "com.ss.android.ugc.aweme.music.mob.MusicDetailMobUtils", "mobMimicEntranceAction", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/ss/android/ugc/aweme/feed/model/Aweme;IILjava/util/Map;)V", "0");
        return Unit.INSTANCE;
    }
}
