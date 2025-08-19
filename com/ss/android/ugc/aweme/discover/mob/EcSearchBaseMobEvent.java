package com.ss.android.ugc.aweme.discover.mob;

import X.AbstractC20793016Ib;
import X.C888350YmM;
import com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class EcSearchBaseMobEvent<T extends EcSearchBaseMobEvent<T>> extends AbstractC20793016Ib<T> implements EcSearchChannelLog<T> {
    public final HashMap<String, String> LJIJJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIILJJIL() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcSearchBaseMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJIJJ = new HashMap<>();
    }

    public final void LJIJJLI(String str) {
        this.LIZJ = str;
        appendCustomParams("enter_from", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent");
    }

    public final T enterFromSecond(String str) {
        appendCustomParams("enter_from_second", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent");
        return this;
    }

    public final T enterMethod(String str) {
        appendCustomParams("enter_method", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent");
        return this;
    }

    public final T searchKeyword(String str) {
        appendCustomParams("search_keyword", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent");
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.mob.EcSearchChannelLog
    public final Object setChannelLogData(ChannelLogData channelLogData) {
        Map<String, String> map = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(map, "getParams(...)");
        C888350YmM.LIZ(map, channelLogData);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent");
        return this;
    }

    public final T appendCustomParams(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            this.LJIJJ.put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.mob.EcSearchBaseMobEvent");
        return this;
    }
}
