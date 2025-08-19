package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1695630u7K;
import X.C1695640u7L;
import X.C1700320uEt;
import X.C818150VwQ;
import X.C870303Lm;
import X.RunnableC1695650u7M;
import Y.AObserverS238S0100000_4;
import Y.AObserverS263S0100000_33;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlaySelectPresenter extends C818150VwQ {
    public RunnableC1695650u7M c;
    public boolean e;
    public final RenamedLruCache<String, C1695640u7L> a = new RenamedLruCache<>(4);
    public final C1695630u7K b = new QIManagerBindListener() { // from class: X.0u7K
        @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
        public final void onBindInnerFinish() {
            String aid;
            Aweme aweme;
            String aid2;
            Aweme aweme2;
            PlaySelectPresenter playSelectPresenter = this.LIZ;
            RenamedLruCache<String, C1695640u7L> renamedLruCache = playSelectPresenter.a;
            VideoItemParams videoItemParams = playSelectPresenter.videoItemParams;
            String str = "";
            if (videoItemParams == null || (aweme2 = videoItemParams.getAweme()) == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            C1695640u7L c1695640u7L = renamedLruCache.get(aid);
            if (c1695640u7L == null) {
                c1695640u7L = new C1695640u7L();
            }
            c1695640u7L.LIZ = true;
            PlaySelectPresenter playSelectPresenter2 = this.LIZ;
            RenamedLruCache<String, C1695640u7L> renamedLruCache2 = playSelectPresenter2.a;
            VideoItemParams videoItemParams2 = playSelectPresenter2.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            renamedLruCache2.put(str, c1695640u7L);
            this.LIZ.Y();
        }
    };
    public final C1700320uEt d = new C1700320uEt(true);

    public final void X() {
        Aweme aweme;
        String eventType;
        HashMap<String, String> mobParams;
        String str;
        String str2;
        String str3;
        VideoItemParams videoItemParams = this.videoItemParams;
        String string = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && aweme.isSeriesAweme()) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            Map mapLJ = MobTrackerChain.Companion.LJ(aweme, eventType);
            if (aweme != null) {
                mobParams = aweme.getMobParams();
            } else {
                mobParams = null;
            }
            if (mobParams != null) {
                str = mobParams.get("from_group_item_panytype");
            } else {
                str = null;
            }
            U("from_group_item_panytype", str, (String) mapLJ.get("ce_item_pany_type"), true);
            if (mobParams != null) {
                str2 = mobParams.get("from_group_item_succtype");
            } else {
                str2 = null;
            }
            U("from_group_item_succtype", str2, (String) mapLJ.get("ce_item_succ_type"), true);
            if (mobParams != null) {
                str3 = mobParams.get("from_group_item_index");
            } else {
                str3 = null;
            }
            if (aweme != null) {
                string = Long.valueOf(aweme.getSeriesCurrentEpisode()).toString();
            }
            U("from_group_item_index", str3, string, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            r2 = 0
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L36
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 != r0) goto L36
        L1c:
            java.lang.String r4 = ""
            java.lang.String r3 = "__temp_long_video_from_group_id"
            java.lang.String r5 = "getEventType(...)"
            if (r0 != 0) goto L38
            com.ss.android.ugc.aweme.playlet.mob.MobTracker r1 = com.ss.android.ugc.aweme.playlet.mob.MobTracker.INSTANCE
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            java.lang.String r0 = r0.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r1.getClass()
            com.ss.android.ugc.aweme.playlet.mob.MobTracker.LIZ(r0, r3, r4)
            return
        L36:
            r0 = 0
            goto L1c
        L38:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getLongVideoFromGroupId()
        L46:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            if (r1 == 0) goto L67
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L64
            java.lang.String r2 = r0.getAid()
        L64:
            r1.setLongVideoFromGroupId(r2)
        L67:
            com.ss.android.ugc.aweme.playlet.mob.MobTracker r2 = com.ss.android.ugc.aweme.playlet.mob.MobTracker.INSTANCE
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            java.lang.String r1 = r0.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.getLongVideoFromGroupId()
            if (r0 == 0) goto L83
            r4 = r0
        L83:
            r2.getClass()
            com.ss.android.ugc.aweme.playlet.mob.MobTracker.LIZ(r1, r3, r4)
            return
        L8a:
            r0 = r2
            goto L46
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter.T():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y() {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter.Y():void");
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
    }

    public final void V(String str) {
        String eventType;
        MobTracker mobTracker = MobTracker.INSTANCE;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        mobTracker.getClass();
        MobTracker.LJIIJ(eventType, str);
    }

    public final void W(String str) {
        String eventType;
        VideoItemParams videoItemParams;
        Aweme aweme;
        MobTracker mobTracker = MobTracker.INSTANCE;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        mobTracker.getClass();
        String strLJI = MobTracker.LJI(eventType, str);
        if (StringExtKt.isNotNullOrEmpty(strLJI) && (videoItemParams = this.videoItemParams) != null && (aweme = videoItemParams.getAweme()) != null) {
            aweme.appendMobParam(str, strLJI);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QUIManager uiManager;
        QUIManager uiManager2;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        QContext qContext = getQContext();
        if (qContext != null && (uiManager2 = qContext.getUiManager()) != null) {
            uiManager2.removeBindFinishListener(this.b);
        }
        QContext qContext2 = getQContext();
        if (qContext2 != null && (uiManager = qContext2.getUiManager()) != null) {
            uiManager.addBindFinishListener(this.b);
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        QLiveData<Boolean> qLiveData = feedItemFragmentVM.b;
        if (qLiveData != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 158));
        }
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.S;
        if (qLiveData2 != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 159));
        }
        QLiveData<Float> qLiveData3 = feedItemFragmentVM.u2;
        if (qLiveData3 != null) {
            qLiveData3.observe(fragment, new AObserverS238S0100000_4(this, 97));
        }
        QLiveData<Integer> qLiveData4 = feedItemFragmentVM.e;
        if (qLiveData4 != null) {
            qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, BalanceExecutionNormalLow.ID));
        }
        if (ViewLeakFixV3.LIZ()) {
            feedItemFragmentVM.Yk1().observe(fragment, new C870303Lm(new ALambdaS917S0100000_33(this, 548)));
        }
    }

    public final void U(String str, String str2, String str3, boolean z) {
        String str4 = "";
        if (!z) {
            if (str2 != null && str2.length() != 0) {
                MobTracker mobTracker = MobTracker.INSTANCE;
                String eventType = this.videoItemParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                mobTracker.getClass();
                MobTracker.LIZJ(eventType, str, str2);
                String eventType2 = this.videoItemParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                if (str2 == null) {
                    str2 = "";
                }
                MobTracker.LIZLLL(eventType2, str, str2);
                return;
            }
            return;
        }
        if (str2 == null || str2.length() == 0) {
            str2 = str3;
        }
        MobTracker mobTracker2 = MobTracker.INSTANCE;
        String eventType3 = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType3, "getEventType(...)");
        mobTracker2.getClass();
        MobTracker.LIZJ(eventType3, str, str2);
        String eventType4 = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType4, "getEventType(...)");
        if (str2 != null) {
            str4 = str2;
        }
        MobTracker.LIZLLL(eventType4, str, str4);
    }
}
