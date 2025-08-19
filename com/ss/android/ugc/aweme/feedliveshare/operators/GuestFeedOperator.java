package com.ss.android.ugc.aweme.feedliveshare.operators;

import X.AbstractC1023460cdB;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1482;
import X.C10LS;
import X.C1300030jpG;
import X.C147C;
import X.C147D;
import X.C147P;
import X.C147Q;
import X.C147S;
import X.C148D;
import X.C148S;
import X.C148V;
import X.C202549147c;
import X.C202550147d;
import X.C202556147j;
import X.C777350UUo;
import X.InterfaceC202542146v;
import X.InterfaceC202568147v;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareGuestModel;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.SortedMap;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GuestFeedOperator implements InterfaceC202542146v<C148V>, C148S {
    public final C10LS LIZ;
    public FeedShareFragmentPanel LIZLLL;
    public Fragment LJ;
    public int LJFF;
    public final C148V LIZIZ = new AnonymousClass1482<FeedShareGuestModel>() { // from class: X.148V
        @Override // X.C2244551CmQ
        public final boolean isLoading() {
            return false;
        }
    };
    public final FeedShareGuestModel LIZJ = new FeedShareGuestModel();
    public final Function0<C1300030jpG> LJI = new ALambdaS859S0100000_28(this, 250);
    public final Function1<C202550147d, Unit> LJII = AFLambdaS398S0000000_40.get$arr$(68);

    @Override // X.InterfaceC202542146v
    public final void LJ() {
    }

    @Override // X.InterfaceC202542146v
    public final void LJIIJ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC202542146v
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
    }

    @Override // X.InterfaceC202542146v
    public final String getTag() {
        return "GuestFeedOperator";
    }

    @Override // X.InterfaceC202542146v
    public final BaseListPresenter LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC202542146v
    public final List<Aweme> getItems() {
        return this.LIZJ.getItems();
    }

    @Override // X.InterfaceC202542146v
    public final boolean LIZJ() {
        if (this.LJFF != 9) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC202542146v
    public final void onDestroyView() {
        unBindView();
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LJ(this);
        }
    }

    @Override // X.InterfaceC202542146v
    public final boolean LIZIZ() {
        T t2 = this.LIZIZ.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC202542146v
    public final boolean LJIIIIZZ() {
        if (this.LJFF == 9) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
            if (anonymousClass1478 == null || !anonymousClass1478.LIZIZ()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC202542146v
    public final void apply() {
        bindModel(this.LIZJ);
        if (this.LIZJ.isDataEmpty()) {
            FeedShareFragmentPanel feedShareFragmentPanel = this.LIZLLL;
            if (feedShareFragmentPanel != null) {
                feedShareFragmentPanel.showLoading();
                return;
            }
            return;
        }
        FeedShareGuestModel feedShareGuestModel = this.LIZJ;
        feedShareGuestModel.getClass();
        IMLog.i("GuestSyncAwemeList", "mAwemeIdCache clear");
        feedShareGuestModel.a.clear();
        feedShareGuestModel.b.clear();
    }

    public final void LJIIJJI() {
        Msg msg;
        ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> concurrentSkipListMap;
        String str;
        Msg msg2;
        ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> concurrentSkipListMap2;
        Msg msg3;
        try {
            C10LS c10ls = this.LIZ;
            C202549147c c202549147c = null;
            if (c10ls != null && (str = c10ls.LIZLLL) != null) {
                try {
                    msg2 = (Msg) new Gson().fromJson(str, Msg.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ope6.gue5", "deapre1lod", "java/lang/Exception", ProfileManager.VERSION);
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    C147S c147s = AnonymousClass1477.e;
                    if (c147s != null) {
                        msg2 = (Msg) c147s.LIZ(Msg.class);
                    } else {
                        return;
                    }
                }
                if (msg2 != null) {
                    AnonymousClass1477 anonymousClass14772 = AnonymousClass1477.a;
                    C147S c147s2 = AnonymousClass1477.e;
                    if (c147s2 != null && (c202549147c = (C202549147c) c147s2.LIZ(C202549147c.class)) != null) {
                        c202549147c.d = 2;
                        c202549147c.c = msg2;
                    }
                    C147D c147d = AnonymousClass1477.h;
                    if (c147d != null) {
                        c147d.LIZJ(c202549147c);
                    }
                    C147D c147d2 = AnonymousClass1477.h;
                    if (c147d2 != null && (concurrentSkipListMap2 = c147d2.a) != null && c202549147c != null && (msg3 = c202549147c.c) != null) {
                        msg3.setAweIdSortedMap(new ConcurrentSkipListMap<>((SortedMap) concurrentSkipListMap2));
                    }
                    LJII(msg2);
                    return;
                }
                return;
            }
            AnonymousClass1477 anonymousClass14773 = AnonymousClass1477.a;
            C147S c147s3 = AnonymousClass1477.e;
            if (c147s3 != null && (msg = (Msg) c147s3.LIZ(Msg.class)) != null) {
                C147D c147d3 = AnonymousClass1477.h;
                if (c147d3 != null && (concurrentSkipListMap = c147d3.a) != null) {
                    msg.setAweIdSortedMap(new ConcurrentSkipListMap<>((SortedMap) concurrentSkipListMap));
                }
                LJII(msg);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.ope6.gue5", "deapre1lod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.148V] */
    public GuestFeedOperator(C10LS c10ls) {
        this.LIZ = c10ls;
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LIZJ(-2, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00f2 A[SYNTHETIC] */
    @Override // X.C148S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r15) {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.operators.GuestFeedOperator.LJII(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg):void");
    }

    @Override // X.InterfaceC202542146v
    public final void LJI(InterfaceC202568147v view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJJ(view);
        if (getModel() == 0) {
            bindModel(this.LIZJ);
        }
        LJJJJL(view);
        LJJJJLI(view);
        C148V c148v = this.LIZIZ;
        c148v.getClass();
        c148v.a = view;
        this.LJ = null;
        if (!this.LIZJ.isDataEmpty()) {
            onSuccess();
        } else {
            LJIIJJI();
        }
    }

    @Override // X.InterfaceC202542146v
    public final void LIZLLL(FeedShareFragmentPanel panel, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJJ(panel);
        if (getModel() == 0) {
            bindModel(this.LIZJ);
        }
        C148V c148v = this.LIZIZ;
        c148v.getClass();
        c148v.a = panel;
        LJJJJL(panel);
        LJJJJLI(panel);
        this.LJ = panel.getFragment();
        this.LIZLLL = panel;
        if (!this.LIZJ.isDataEmpty()) {
            onSuccess();
        } else {
            LJIIJJI();
        }
    }

    @Override // X.InterfaceC202542146v
    public final void LJFF(int i, FeedShareExtRequestParams feedShareExtRequestParams) {
        String json;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request requestExt ");
        sb.append(i);
        C147P.LIZ("GuestFeedOperator", StringBuilderCache.release(sb));
        if (i == FeedLiveShareConstants$FeedShareRequestActionType.INSERT.getValue()) {
            if (feedShareExtRequestParams.getExt() instanceof FeedShareInsertRequestParams) {
                json = GsonUtil.toJson(feedShareExtRequestParams.getExt());
            } else {
                json = null;
            }
            EventBusWrapper.post(new C777350UUo(null, Integer.valueOf(i), Long.valueOf(C147Q.LIZIZ()), json, 4));
        }
    }

    public final void LJIIL(int i, C202556147j c202556147j, boolean z) {
        Boolean boolValueOf;
        if (z) {
            Integer numValueOf = Integer.valueOf(i);
            if (c202556147j != null) {
                boolValueOf = Boolean.valueOf(c202556147j.LIZIZ);
            } else {
                boolValueOf = null;
            }
            EventBusWrapper.post(new C777350UUo(boolValueOf, numValueOf, Long.valueOf(C147Q.LIZIZ()), null, 2));
            return;
        }
        IMLog.i("xr/innerpush/fs/guest", "sendRequestWithWrap");
        sendRequest(Integer.valueOf(i), c202556147j);
    }

    @Override // X.InterfaceC202542146v
    public final void LJIIIZ(int i, C202556147j c202556147j, boolean z) {
        if (C148D.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryType:");
            sb.append(i);
            sb.append(", params:");
            sb.append(c202556147j);
            sb.append(", triggerBySelf:");
            sb.append(z);
            IMLog.i("MsgLogger", StringBuilderCache.release(sb));
        }
        if (i != 1 && i != 2) {
            if (i == 4) {
                if (c202556147j != null && c202556147j.LIZIZ) {
                    this.LIZIZ.b = true;
                }
                LJIIL(4, c202556147j, z);
                return;
            }
            return;
        }
        LJIIL(i, c202556147j, z);
    }
}
