package com.ss.android.ugc.aweme.face2face.viewmodel;

import X.C780990Uda;
import X.InterfaceC1382050lxY;
import Y.AActionS114S1100000_19;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.setting.F2fFollowWaitDuration;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Completable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes13.dex */
public final class F2fFollowWaitViewModel extends ViewModel implements InterfaceC1382050lxY {
    public static final /* synthetic */ int c = 0;
    public final ConcurrentHashMap<String, Pair<User, Long>> a = new ConcurrentHashMap<>();
    public final long b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
    }

    public F2fFollowWaitViewModel() {
        Lazy lazy = F2fFollowWaitDuration.LIZ;
        this.b = ((Number) F2fFollowWaitDuration.LIZ.getValue()).longValue();
    }

    @Override // X.InterfaceC1382050lxY
    public final void IM(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowSuccess ");
        sb.append(str);
        C780990Uda.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1382050lxY
    public final void uG(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowSuccess ");
        sb.append(str);
        C780990Uda.LIZ(StringBuilderCache.release(sb));
        TypeIntrinsics.asMutableMap(this.a).remove(str);
    }

    public final User Yk1(String str) {
        Pair<User, Long> pair;
        if (str == null || (pair = this.a.get(str)) == null || Math.abs(System.currentTimeMillis() - pair.getSecond().longValue()) >= this.b) {
            return null;
        }
        User first = pair.getFirst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getWaitingFollowResultUser ");
        sb.append(first.getUid());
        sb.append(", follow:");
        sb.append(first.getFollowStatus());
        C780990Uda.LIZ(StringBuilderCache.release(sb));
        return first;
    }

    @Override // X.InterfaceC1382050lxY
    public final void jf1(User user) throws Throwable {
        String uid;
        if (user != null && (uid = user.getUid()) != null && uid.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartFollowOperation ");
            sb.append(uid);
            C780990Uda.LIZ(StringBuilderCache.release(sb));
            Completable.complete().delay(this.b, TimeUnit.MILLISECONDS).subscribe(new AActionS114S1100000_19(this, uid, 2), new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(this, uid, 20), 124));
            this.a.put(uid, TuplesKt.to(user, Long.valueOf(System.currentTimeMillis())));
        }
    }
}
