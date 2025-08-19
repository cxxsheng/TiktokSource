package com.ss.android.ugc.aweme.teen.profile.awemelist.work;

import X.AbstractC1304410jwK;
import X.C1305070jxO;
import X.C1305130jxU;
import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenWorkAwemeListViewModel extends AbstractC1304410jwK {
    public User z;

    @Override // X.AbstractC1304410jwK
    public final void Zk1() {
        String value = this.u.getValue();
        if (value == null) {
            return;
        }
        TeenProfileApi.LIZ.getClass();
        this.y = TeenProfileApi.Companion.LIZ().getWorkList(value, Long.valueOf(this.x), 12).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 523), 116), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 524), 116));
    }

    @Override // X.AbstractC1304410jwK
    public final void al1() {
        this.x = 0L;
        this.s = true;
        String value = this.u.getValue();
        if (value == null) {
            return;
        }
        TeenProfileApi.LIZ.getClass();
        this.y = TeenProfileApi.Companion.LIZ().getWorkList(value, Long.valueOf(this.x), 12).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 525), 116), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 526), 116));
    }

    public final void onChangeCollectEvent(C1305070jxO event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Aweme> it = Yk1().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                String aid2 = it.next().getAid();
                Aweme aweme = event.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(Yk1(), i);
        if (aweme2 == null) {
            return;
        }
        if (Intrinsics.areEqual(aweme2, event.LIZ)) {
            bl1(new C1305130jxU<>(1, Yk1(), Integer.valueOf(i), 8));
        } else {
            ModelExtKt.LJIIL(aweme2, event.LIZIZ);
            bl1(new C1305130jxU<>(1, Yk1(), Integer.valueOf(i), 8));
        }
    }

    public final void onSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        User user;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Aweme> listYk1 = Yk1();
        if (listYk1.isEmpty() || event.getBlock() || (user = this.z) == null || (uid = user.getUid()) == null || !Intrinsics.areEqual(uid, event.getUid())) {
            return;
        }
        boolean subscribe = event.getSubscribe();
        Iterator<T> it = listYk1.iterator();
        while (it.hasNext()) {
            User author = ((Aweme) it.next()).getAuthor();
            if (author != null) {
                author.setMinorSubscribeStatus(subscribe ? 1 : 0);
            }
        }
    }

    public final void onVideoDiggEvent(DiggChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Aweme> it = Yk1().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getAid(), event.getAweme().getAid())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(Yk1(), i);
        if (aweme == null) {
            return;
        }
        if (Intrinsics.areEqual(aweme, event.getAweme())) {
            bl1(new C1305130jxU<>(1, Yk1(), Integer.valueOf(i), 8));
        } else {
            ModelExtKt.LJIILIIL(aweme, event.getType());
            bl1(new C1305130jxU<>(1, Yk1(), Integer.valueOf(i), 8));
        }
    }
}
