package com.ss.android.ugc.aweme.im.face2face.group.model;

import X.InterfaceC1382080lxb;
import Y.AActionS114S1100000_19;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.face2face.group.setting.F2fFollowWaitDuration;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Completable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S1100000_19;

/* loaded from: classes13.dex */
public final class F2fFollowWaitViewModel extends ViewModel implements InterfaceC1382080lxb {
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

    public final void jf1(User user) {
        String uid;
        if (user != null && (uid = user.getUid()) != null && uid.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartFollowOperation ");
            sb.append(uid);
            IMLog.LIZ(StringBuilderCache.release(sb));
            Completable.complete().delay(this.b, TimeUnit.MILLISECONDS).subscribe(new AActionS114S1100000_19(this, uid, 3), new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(this, uid, 22), 157));
            this.a.put(uid, TuplesKt.to(user, Long.valueOf(System.currentTimeMillis())));
        }
    }
}
