package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import X.C1AOH;
import X.C1AOI;
import X.C1C7T;
import X.C1DW8;
import X.C2268221DjV;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$updateMusicInfo$2", f = "MusicInfoStickerHandler.kt", i = {0, 1, 1, 1}, l = {196, 227}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "duration", "playRangeLocation"}, s = {"L$0", "L$0", "D$0", "D$1"})
/* loaded from: classes44.dex */
public final class MusicInfoStickerHandler$updateMusicInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AVMusic $music;
    public final /* synthetic */ int $musicStart;
    public double D$0;
    public double D$1;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MusicInfoStickerHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInfoStickerHandler$updateMusicInfo$2(AVMusic aVMusic, MusicInfoStickerHandler musicInfoStickerHandler, int i, Continuation<? super MusicInfoStickerHandler$updateMusicInfo$2> continuation) {
        super(2, continuation);
        this.$music = aVMusic;
        this.this$0 = musicInfoStickerHandler;
        this.$musicStart = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MusicInfoStickerHandler$updateMusicInfo$2 musicInfoStickerHandler$updateMusicInfo$2 = new MusicInfoStickerHandler$updateMusicInfo$2(this.$music, this.this$0, this.$musicStart, continuation);
        musicInfoStickerHandler$updateMusicInfo$2.L$0 = obj;
        return musicInfoStickerHandler$updateMusicInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$updateMusicInfo$2$1", f = "MusicInfoStickerHandler.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$updateMusicInfo$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1DW8>, Object> {
        public final /* synthetic */ double $duration;
        public final /* synthetic */ AVMusic $musicWithLyric;
        public final /* synthetic */ double $playRangeLocation;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ MusicInfoStickerHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MusicInfoStickerHandler musicInfoStickerHandler, AVMusic aVMusic, double d, double d2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = musicInfoStickerHandler;
            this.$musicWithLyric = aVMusic;
            this.$duration = d;
            this.$playRangeLocation = d2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$musicWithLyric, this.$duration, this.$playRangeLocation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1DW8> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C1C7T c1c7t;
            List<String> urlList;
            List<String> urlList2;
            List<String> urlList3;
            List<String> urlList4;
            String singer;
            Object orThrow = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    singer = (String) this.L$1;
                    c1c7t = (C1C7T) this.L$0;
                    ResultKt.throwOnFailure(orThrow);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(orThrow);
                MusicInfoStickerHandler musicInfoStickerHandler = this.this$0;
                orThrow = null;
                musicInfoStickerHandler.g.setValue(musicInfoStickerHandler, MusicInfoStickerHandler.f12856t[0], null);
                UrlModel urlModel = this.$musicWithLyric.coverThumb;
                if (urlModel != null) {
                    urlList = urlModel.getUrlList();
                } else {
                    urlList = null;
                }
                UrlModel urlModel2 = this.$musicWithLyric.coverMedium;
                if (urlModel2 != null) {
                    urlList2 = urlModel2.getUrlList();
                } else {
                    urlList2 = null;
                }
                UrlModel urlModel3 = this.$musicWithLyric.coverLarge;
                if (urlModel3 != null) {
                    urlList3 = urlModel3.getUrlList();
                } else {
                    urlList3 = null;
                }
                UrlModel urlModel4 = this.$musicWithLyric.coverHd;
                if (urlModel4 != null) {
                    urlList4 = urlModel4.getUrlList();
                } else {
                    urlList4 = null;
                }
                c1c7t = new C1C7T(urlList, urlList2, urlList3, urlList4);
                singer = this.$musicWithLyric.getSinger();
                final MusicInfoStickerHandler musicInfoStickerHandler2 = this.this$0;
                final AVMusic aVMusic = this.$musicWithLyric;
                this.L$0 = c1c7t;
                this.L$1 = singer;
                this.label = 1;
                musicInfoStickerHandler2.getClass();
                String lrcUrl = aVMusic.getLrcUrl();
                if (lrcUrl != null && lrcUrl.length() != 0) {
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                    String lrcUrl2 = aVMusic.getLrcUrl();
                    Intrinsics.checkNotNullExpressionValue(lrcUrl2, "getLrcUrl(...)");
                    c1aohLJLJLLL.LJJJJ(lrcUrl2, aVMusic.getLrcType(), new C1AOI() { // from class: X.1DW5
                        @Override // X.C1AOI
                        public final void LIZ(int i2, JSONArray jSONArray) {
                            Float fLIZ;
                            if (jSONArray != null) {
                                if (!jSONArray.isNull(0)) {
                                    Duration.Companion companion = Duration.Companion;
                                    double dM3384toDoubleimpl = Duration.m3384toDoubleimpl(DurationKt.toDuration(aVMusic.duration, DurationUnit.MILLISECONDS), DurationUnit.SECONDS);
                                    ArrayList arrayList = new ArrayList();
                                    int length = jSONArray.length();
                                    MusicInfoStickerHandler musicInfoStickerHandler3 = musicInfoStickerHandler2;
                                    AVMusic aVMusic2 = aVMusic;
                                    for (int i3 = 0; i3 < length; i3++) {
                                        C1DW6 c1dw6 = (C1DW6) GsonProtectorUtils.fromJson(musicInfoStickerHandler3.e, jSONArray.optString(i3), C1DW6.class);
                                        if (c1dw6 != null && (fLIZ = c1dw6.LIZ()) != null) {
                                            float fFloatValue = fLIZ.floatValue() - aVMusic2.getPreviewStartTime();
                                            if (fFloatValue > 0.0f && fFloatValue < dM3384toDoubleimpl) {
                                                c1dw6.LIZIZ(Float.valueOf(fFloatValue));
                                                arrayList.add(c1dw6);
                                            }
                                        }
                                    }
                                    Continuation<List<C1DW6>> continuation = safeContinuation;
                                    Result.m1866constructorimpl(arrayList);
                                    continuation.resumeWith(arrayList);
                                    return;
                                }
                            }
                            Continuation<List<C1DW6>> continuation2 = safeContinuation;
                            Result.m1866constructorimpl(null);
                            continuation2.resumeWith(null);
                        }
                    });
                    orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new C1DW8(c1c7t, singer, (List) orThrow, this.$musicWithLyric.getName(), this.$musicWithLyric.getMusicId(), Boxing.boxDouble(this.$duration), null, null, Boxing.boxDouble(this.$duration - this.$playRangeLocation), Boxing.boxDouble(this.$playRangeLocation));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$updateMusicInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
