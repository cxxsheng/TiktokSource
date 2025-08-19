package com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work;

import X.AbstractC1304410jwK;
import X.C1305470jy2;
import X.C1309370k4K;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.model.AwemeV1MinorSelfPrivateResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenMineWorkAwemeListViewModel extends AbstractC1304410jwK {
    public static final /* synthetic */ int z = 0;

    public final void cl1() {
        Integer value;
        Integer value2 = this.d.getValue();
        int i = -1;
        if ((value2 != null && value2.intValue() == 0) || ((value = this.d.getValue()) != null && value.intValue() == -1)) {
            MutableLiveData<Integer> mutableLiveData = this.d;
            if (!Yk1().isEmpty()) {
                i = 0;
            }
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // X.AbstractC1304410jwK
    public final void al1() {
        Integer value = this.d.getValue();
        if (value != null && value.intValue() == 1) {
            return;
        }
        this.d.setValue(1);
        el1(null);
        this.s = true;
        TeenProfileApi.LIZ.getClass();
        this.y = TeenProfileApi.Companion.LIZ().getPrivateList(this.x, 20).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 521), 115), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 522), 115));
    }

    @Override // X.AbstractC1304410jwK
    public final void Zk1() {
        Integer value = this.d.getValue();
        if (value != null && value.intValue() == 1) {
            return;
        }
        Integer value2 = this.e.getValue();
        if (value2 != null && value2.intValue() == 1) {
            return;
        }
        if (!Intrinsics.areEqual(this.h.getValue(), Boolean.TRUE)) {
            this.e.setValue(-1);
            return;
        }
        this.e.setValue(1);
        TeenProfileApi.LIZ.getClass();
        this.y = TeenProfileApi.Companion.LIZ().getPrivateList(this.x, 10).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 519), 115), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 520), 115));
    }

    public final void el1(AwemeV1MinorSelfPrivateResponse awemeV1MinorSelfPrivateResponse) {
        long cursor;
        if (awemeV1MinorSelfPrivateResponse != null) {
            cursor = awemeV1MinorSelfPrivateResponse.getCursor();
        } else {
            cursor = 0;
        }
        this.x = cursor;
        MutableLiveData<Boolean> mutableLiveData = this.h;
        boolean z2 = false;
        if (awemeV1MinorSelfPrivateResponse != null && awemeV1MinorSelfPrivateResponse.getHasMore() == 1) {
            z2 = true;
        }
        mutableLiveData.setValue(Boolean.valueOf(z2));
    }

    public static void dl1(List list) {
        Long lValueOf;
        Long lValueOf2;
        long jLongValue;
        String str;
        Iterator it = list.iterator();
        Aweme aweme = null;
        while (it.hasNext()) {
            Aweme aweme2 = (Aweme) it.next();
            if (aweme != null) {
                lValueOf = Long.valueOf(aweme.getCreateTime());
            } else {
                lValueOf = null;
            }
            if (aweme2 != null) {
                lValueOf2 = Long.valueOf(aweme2.getCreateTime());
            } else {
                lValueOf2 = null;
            }
            long jLongValue2 = 0;
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            int iLIZ = C1305470jy2.LIZ(timeUnit.toMillis(jLongValue));
            if (lValueOf2 != null) {
                jLongValue2 = lValueOf2.longValue();
            }
            if (iLIZ == C1305470jy2.LIZ(timeUnit.toMillis(jLongValue2))) {
                str = "FALSE";
            } else {
                str = "TRUE";
            }
            if (aweme2 != null) {
                C1309370k4K.LJFF(aweme2, "MINE_WORK_AWEME_LIST_ITEM_SHOW_DATE", str);
            }
            aweme = aweme2;
        }
    }
}
