package com.ss.android.ugc.aweme.im.feedguide.friendinteraction;

import X.AbstractC894203Ur;
import X.C846503Ci;
import X.C894103Uq;
import X.C894303Us;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMFastChatFragmentVM extends QViewModel {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(484));
    public final ConcurrentMap<C846503Ci, AbstractC894203Ur> b;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ConcurrentMap) value).clear();
        this.b.clear();
    }

    public IMFastChatFragmentVM() {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(20L);
        ConcurrentMap<C846503Ci, AbstractC894203Ur> concurrentMapAsMap = cacheBuilderNewBuilder.build().asMap();
        Intrinsics.checkNotNullExpressionValue(concurrentMapAsMap, "asMap(...)");
        this.b = concurrentMapAsMap;
    }

    public final AwemeEmojiReplyResponse Yk1(Aweme aweme) {
        String aid;
        boolean z;
        C846503Ci c846503CiZk1 = Zk1(aweme, "friend_feed");
        String desc = null;
        if (c846503CiZk1 == null) {
            return null;
        }
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        AwemeEmojiReplyResponse awemeEmojiReplyResponse = (AwemeEmojiReplyResponse) ((ConcurrentMap) value).get(c846503CiZk1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm findRecEmojiCache  ,scene=");
        sb.append("friend_feed");
        sb.append(" aweme.aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",aweme.name=");
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(",hasCache=");
        if (awemeEmojiReplyResponse != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        return awemeEmojiReplyResponse;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.03Ci] */
    public static C846503Ci Zk1(Aweme aweme, String str) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return new Object(str, aid) { // from class: X.03Ci
                public final String LIZ;
                public final String LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, this.LIZIZ};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C846503Ci) {
                        return CheckNpe.checkEqual(((C846503Ci) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("IMFastChatFragmentVM$CacheKey:%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(str, "scene");
                    Intrinsics.checkNotNullParameter(aid, "awemeId");
                    this.LIZ = str;
                    this.LIZIZ = aid;
                }
            };
        }
        return null;
    }

    public final boolean al1(String scene, Aweme aweme) {
        C846503Ci c846503CiZk1;
        AbstractC894203Ur abstractC894203Ur;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (IMFastChatKeepShowExp.LIZIZ() != 0 && aweme != null && (c846503CiZk1 = Zk1(aweme, scene)) != null && (abstractC894203Ur = this.b.get(c846503CiZk1)) != null && (abstractC894203Ur instanceof C894103Uq)) {
            return true;
        }
        return false;
    }

    public final void bl1(Aweme aweme, AwemeEmojiReplyResponse response) {
        String aid;
        Intrinsics.checkNotNullParameter(response, "response");
        C846503Ci c846503CiZk1 = Zk1(aweme, "friend_feed");
        if (c846503CiZk1 == null) {
            return;
        }
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ConcurrentMap) value).put(c846503CiZk1, response);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm storeRecEmojiCache ,scene=");
        sb.append("friend_feed");
        sb.append(" aweme.aid=");
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",aweme.name=");
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
    }

    public final void cl1(String scene, Aweme aweme, AbstractC894203Ur state) {
        String aid;
        C846503Ci c846503CiZk1;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm storeState instance=");
        sb.append(this);
        sb.append(",scene=");
        sb.append(scene);
        sb.append(", aweme.aid=");
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",aweme.name=");
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(",state= ");
        sb.append(state);
        StringBuilderCache.release(sb);
        if (IMFastChatKeepShowExp.LIZIZ() == 0 || aweme == null || (c846503CiZk1 = Zk1(aweme, scene)) == null) {
            return;
        }
        if (state instanceof C894103Uq) {
            if (((C894103Uq) state).LIZ >= 0) {
                this.b.put(c846503CiZk1, state);
            }
        } else if (Intrinsics.areEqual(state, C894303Us.LIZ)) {
            this.b.remove(c846503CiZk1);
        }
    }
}
