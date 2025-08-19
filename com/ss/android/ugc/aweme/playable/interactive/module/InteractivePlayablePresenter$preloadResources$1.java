package com.ss.android.ugc.aweme.playable.interactive.module;

import X.C19I5;
import X.C19IM;
import X.C19IT;
import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.interactive.module.InteractivePlayablePresenter$preloadResources$1", f = "InteractivePlayablePresenter.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InteractivePlayablePresenter$preloadResources$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InteractivePlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractivePlayablePresenter$preloadResources$1(InteractivePlayablePresenter interactivePlayablePresenter, Continuation<? super InteractivePlayablePresenter$preloadResources$1> continuation) {
        super(2, continuation);
        this.this$0 = interactivePlayablePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractivePlayablePresenter$preloadResources$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.playable.interactive.module.InteractivePlayablePresenter$preloadResources$1$1", f = "InteractivePlayablePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.playable.interactive.module.InteractivePlayablePresenter$preloadResources$1$1, reason: invalid class name */
    /* loaded from: classes40.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<InteractiveVideo> $nextGroupVideos;
        public int label;
        public final /* synthetic */ InteractivePlayablePresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<InteractiveVideo> list, InteractivePlayablePresenter interactivePlayablePresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$nextGroupVideos = list;
            this.this$0 = interactivePlayablePresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$nextGroupVideos, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
            Aweme aweme;
            Function2<Aweme, Long, Unit> function2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<InteractiveVideo> list = this.$nextGroupVideos;
                InteractivePlayablePresenter interactivePlayablePresenter = this.this$0;
                for (InteractiveVideo interactiveVideo : list) {
                    Video video = interactiveVideo.getVideo();
                    if (video != null && (aweme = interactivePlayablePresenter.c) != null) {
                        Aweme awemeM838clone = aweme.m838clone();
                        Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                        awemeM838clone.setVideo(video);
                        C19IT c19it = interactivePlayablePresenter.a;
                        if (c19it != null && (function2 = c19it.g) != null) {
                            function2.invoke(awemeM838clone, 819200L);
                        }
                    }
                    final Aweme aweme2 = interactivePlayablePresenter.c;
                    final String strLJII = C19IM.LJII(interactiveVideo);
                    if (strLJII != null && !C19IM.LIZJ.containsKey(strLJII)) {
                        try {
                            MediaPlayer mediaPlayer = new MediaPlayer();
                            mediaPlayer.reset();
                            mediaPlayer.setDataSource(strLJII);
                            mediaPlayer.prepareAsync();
                            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.19IQ
                                @Override // android.media.MediaPlayer.OnErrorListener
                                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) throws JSONException {
                                    if (mediaPlayer2 != null) {
                                        mediaPlayer2.release();
                                    }
                                    C19I5 c19i5LIZIZ = C19IM.LIZIZ(aweme2);
                                    if (c19i5LIZIZ != null) {
                                        c19i5LIZIZ.LJIIIZ("failed");
                                        return false;
                                    }
                                    return false;
                                }
                            });
                            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.19IP
                                @Override // android.media.MediaPlayer.OnPreparedListener
                                public final void onPrepared(MediaPlayer mediaPlayer2) throws JSONException {
                                    C19I5 c19i5LIZIZ = C19IM.LIZIZ(aweme2);
                                    if (c19i5LIZIZ != null) {
                                        c19i5LIZIZ.LJIIIZ("prepared");
                                    }
                                    C19IM.LIZJ.put(strLJII, mediaPlayer2);
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.int5.ut.int41", "preau", "java/lang/Exception", ProfileManager.VERSION);
                            C19I5 c19i5LIZIZ = C19IM.LIZIZ(aweme2);
                            if (c19i5LIZIZ != null) {
                                c19i5LIZIZ.LJIIIZ("failed");
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listEmptyList;
        String aid;
        Map map;
        InteractiveVideo interactiveVideo;
        List<String> nextGroupIds;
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
            InteractivePlayablePresenter interactivePlayablePresenter = this.this$0;
            Aweme aweme = interactivePlayablePresenter.c;
            String str = interactivePlayablePresenter.d;
            if (aweme == null || (aid = aweme.getAid()) == null || str == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                Map<String, Map<String, InteractiveVideo>> map2 = C19IM.LIZIZ;
                if (map2.containsKey(aid) && (map = (Map) ((LinkedHashMap) map2).get(aid)) != null && (interactiveVideo = (InteractiveVideo) map.get(str)) != null && (nextGroupIds = interactiveVideo.getNextGroupIds()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (nextGroupIds.contains(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Map.Entry) it.next()).getValue());
                    }
                    listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(listEmptyList, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
