package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx;

import X.AbstractC1078480e3v;
import X.AbstractC1678190tfC;
import X.C1078470e3u;
import X.C21629419e5;
import X.C986603mf;
import X.C986703mg;
import X.InterfaceC972203kL;
import X.InterfaceC986203mb;
import X.InterfaceC986403md;
import X.InterfaceC987503mo;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class Story2HunterDetailPresenter extends AbstractC1078480e3v {
    public String n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 171));

    @Override // X.AbstractC1078480e3v
    public final boolean W() {
        return true;
    }

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        EventCenter.unregisterJsEventSubscriber("storyLiveCardEnterDetail", (C986603mf) this.o.getValue());
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y8_);
    }

    @Override // X.AbstractC1078480e3v, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        EventCenter.registerJsEventSubscriber("storyLiveCardEnterDetail", (C986603mf) this.o.getValue());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onExitDetail(C21629419e5 event) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (aid = aweme.getAid()) != null) {
                X(aid);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveExitEvent(C986703mg event) {
        String aid;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = event.LIZ;
        if (room != null && (lValueOf = Long.valueOf(room.getRoomId())) != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue != 0) {
                X(String.valueOf(jLongValue));
            }
        } else {
            String str = this.n;
            if (str != null) {
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLiveExitEvent: Scroll To EnterID ");
                sb.append(str);
                socialLog.LIZLLL("Story2HunterDetailPtr", StringBuilderCache.release(sb));
                X(str);
            }
        }
        String str2 = this.n;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str2, aid)) {
            this.n = null;
        }
    }

    public final void X(String str) {
        String aid;
        InterfaceC987503mo interfaceC987503mo;
        MutableLiveData mutableLiveDataZQ0;
        InterfaceC986203mb interfaceC986203mb;
        List<FamiliarFeed> items;
        InterfaceC972203kL interfaceC972203kL;
        InterfaceC986403md interfaceC986403mdLJLLLL;
        String aid2;
        Aweme aweme = this.j;
        View viewK50 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str) && (interfaceC987503mo = this.k) != null && (mutableLiveDataZQ0 = interfaceC987503mo.zQ0()) != null && Intrinsics.areEqual(mutableLiveDataZQ0.getValue(), Boolean.TRUE) && (interfaceC986203mb = this.l) != null && (items = interfaceC986203mb.getItems()) != null) {
            Iterator<FamiliarFeed> it = items.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme aweme2 = it.next().getAweme();
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid2, str)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() >= 0) {
                numValueOf.intValue();
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scrollToAid: ");
                sb.append(str);
                socialLog.LIZLLL("Story2HunterDetailPtr", StringBuilderCache.release(sb));
                InterfaceC986203mb interfaceC986203mb2 = this.l;
                if (interfaceC986203mb2 != null) {
                    InterfaceC987503mo interfaceC987503mo2 = this.k;
                    if (interfaceC987503mo2 != null) {
                        viewK50 = interfaceC987503mo2.K50();
                    }
                    interfaceC986203mb2.eV(viewK50);
                }
                C1078470e3u c1078470e3u = this.g;
                AbstractC1678190tfC abstractC1678190tfC = c1078470e3u.k;
                if (abstractC1678190tfC != null && (interfaceC972203kL = c1078470e3u.i) != null && (interfaceC986403mdLJLLLL = interfaceC972203kL.LJLLLL()) != null) {
                    interfaceC986403mdLJLLLL.LIZIZ(abstractC1678190tfC);
                }
            }
        }
    }
}
