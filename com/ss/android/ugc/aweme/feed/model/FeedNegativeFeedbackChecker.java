package com.ss.android.ugc.aweme.feed.model;

import X.C0UOU;
import X.C14KM;
import X.C182500gG;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedNegativeFeedbackChecker {
    public final BiConsumer<Set<Aweme>, Set<Aweme>> action;
    public final Set<Aweme> dislikedAwemes;
    public final C0UOU feedNegativeFeedbackData;
    public long lastVVTime;
    public final Set<Aweme> skipedAwemes;
    public final Queue<Aweme> vvQueue;
    public static final Companion Companion = new Companion();
    public static final CopyOnWriteArrayList<String> skippedIdList = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<String> dislikedIdList = new CopyOnWriteArrayList<>();

    /* loaded from: classes12.dex */
    public static final class Companion {
    }

    public final void LIZ() {
        if (this.skipedAwemes.size() >= this.feedNegativeFeedbackData.LIZIZ() || this.dislikedAwemes.size() >= this.feedNegativeFeedbackData.LIZ()) {
            this.action.accept(this.skipedAwemes, this.dislikedAwemes);
            this.skipedAwemes.clear();
            this.dislikedAwemes.clear();
            this.vvQueue.clear();
        }
    }

    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C182500gG.LIZ()) {
            return;
        }
        this.vvQueue.add(aweme);
        this.dislikedAwemes.add(aweme);
        dislikedIdList.add(aweme.aid);
        LIZ();
    }

    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C182500gG.LIZ()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastVVTime <= this.feedNegativeFeedbackData.LIZLLL() * 1000) {
            if (C182500gG.LIZ()) {
                this.vvQueue.add(aweme);
                this.skipedAwemes.add(aweme);
                skippedIdList.add(aweme.aid);
                LIZ();
            }
        } else {
            this.vvQueue.add(aweme);
        }
        this.lastVVTime = jCurrentTimeMillis;
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.model.FeedNegativeFeedbackChecker$1, reason: invalid class name */
    /* loaded from: classes27.dex */
    public final class AnonymousClass1<T1, T2> implements BiConsumer {
        public static final AnonymousClass1<T1, T2> INSTANCE = new AnonymousClass1<>();

        @Override // io.reactivex.functions.BiConsumer
        public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) {
        }
    }

    public FeedNegativeFeedbackChecker(C0UOU feedNegativeFeedbackData, C14KM action) {
        Intrinsics.checkNotNullParameter(feedNegativeFeedbackData, "feedNegativeFeedbackData");
        Intrinsics.checkNotNullParameter(action, "action");
        this.feedNegativeFeedbackData = feedNegativeFeedbackData;
        this.action = action;
        this.skipedAwemes = new LinkedHashSet();
        this.dislikedAwemes = new LinkedHashSet();
        this.lastVVTime = System.currentTimeMillis();
        this.vvQueue = new LimitedQueue(feedNegativeFeedbackData.LJ(), new Consumer() { // from class: com.ss.android.ugc.aweme.feed.model.FeedNegativeFeedbackChecker.2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeedNegativeFeedbackChecker.this.skipedAwemes.remove(obj);
                FeedNegativeFeedbackChecker.this.dislikedAwemes.remove(obj);
            }
        });
    }
}
