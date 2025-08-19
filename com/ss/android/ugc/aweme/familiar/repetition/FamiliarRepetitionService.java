package com.ss.android.ugc.aweme.familiar.repetition;

import X.C018Z;
import X.C087900Eo;
import X.C1023890cds;
import X.C1024380cef;
import X.C1024400ceh;
import X.C1D9U;
import X.C21629519e6;
import Y.AObserverS274S0100000_48;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionService;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.familiar.repetition.data.db.VideoRecordDatabaseHelper;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarRepetitionService implements IFamiliarRepetitionService {
    public static final FamiliarRepetitionService LIZ = new FamiliarRepetitionService();
    public static final List<Observer<C1024400ceh>> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final String LJIIIIZZ() {
        return VideoRecordDataSource.LJFF(C018Z.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final String LJIJJ() {
        String strLJFF = VideoRecordDataSource.LJFF(C087900Eo.LIZ);
        if (strLJFF == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final void LJIILIIL() {
        C1D9U c1d9u = VideoRecordDatabaseHelper.b;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        c1d9u.LIZ(curUserId).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final String LJIIL() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        List listLJI = VideoRecordDataSource.LJI(true, true);
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        MobClickHelper.getExecutorService().execute(new Runnable() { // from class: X.03CE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("request_type", "get_recent_id");
                eventMapBuilder.appendParam("request_ms", jCurrentTimeMillis2 - jCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_api_methods_execution", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource", "com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource$getRecentReadAids$1", "run", "()V", "0");
            }
        });
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (strJoinToString$default == null) {
            return "";
        }
        return strJoinToString$default;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final boolean LJIJI(String str) {
        if (str == null) {
            return false;
        }
        return VideoRecordDataSource.LJFF.contains(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final boolean LJIILLIIL(Aweme aweme) {
        if (aweme != null && !C21629519e6.LJJLIIIJLJLI(aweme)) {
            return C1023890cds.LIZJ(aweme, "homepage_follow", SetsKt__SetsJVMKt.setOf("homepage_familiar"), false, C1023890cds.LIZIZ(aweme, "homepage_follow"));
        }
        return false;
    }

    public final void LIZ(Observer<C1024400ceh> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS854S0100000_23(listener, (Observer<C1024400ceh>) 358));
        } else {
            ((ArrayList) LIZIZ).add(listener);
        }
    }

    public final void LIZIZ(AObserverS274S0100000_48 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS854S0100000_23(listener, (Observer<C1024400ceh>) 359));
        } else {
            ((ArrayList) LIZIZ).remove(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final void LJIJ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                if (C1023890cds.LIZJ(aweme, "homepage_hot", SetsKt__SetsJVMKt.setOf("homepage_familiar"), C21629519e6.LJJLIIIJLJLI(aweme), C1023890cds.LIZIZ(aweme, "homepage_hot"))) {
                    arrayList.add(obj);
                }
            }
            list.removeAll(arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final List<String> LJIILL(boolean z, boolean z2) {
        return VideoRecordDataSource.LJI(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final void LJIILJJIL(int i, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (i2 > i && C1023890cds.LIZJ(aweme, "homepage_hot", SetsKt__SetsJVMKt.setOf("homepage_familiar"), C21629519e6.LJJLIIIJLJLI(aweme), C1023890cds.LIZIZ(aweme, "homepage_hot"))) {
                    arrayList.add(obj);
                }
                i2 = i3;
            }
            list.removeAll(arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final void setAwemeRead(final Aweme aweme, final String str) {
        String aid;
        String aid2 = null;
        if (Intrinsics.areEqual(str, "homepage_familiar")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAwemeRead: aid = ");
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            CrashlyticsWrapper.log("FamiliarFeedDistinct: FamiliarTabServiceImpl", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("设置视频已读");
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        sb2.append(aid2);
        StringBuilderCache.release(sb2);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ceg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer num;
                C1D9S next;
                List<Observer<C1024400ceh>> list = FamiliarRepetitionService.LIZIZ;
                Aweme aweme2 = aweme;
                String str2 = str;
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((Observer) it.next()).onChanged(new C1024400ceh(aweme2, str2));
                }
                Set<String> set = C778870UaA.LIZ;
                C1D9S c1d9sLIZ = C1D9R.LIZ(aweme, str);
                if (StoryExpManager.LIZ()) {
                    C986103ma.LIZ("FamiliarDotRepetitionManager", "瀑布流无需消重");
                } else if (c1d9sLIZ != null && !Intrinsics.areEqual("homepage_familiar", c1d9sLIZ.LIZIZ)) {
                    Set setLJFF = NoticeManager.LJFF();
                    String str3 = c1d9sLIZ.LIZ;
                    if (str3 != null && setLJFF != null && setLJFF.contains(str3)) {
                        C778870UaA.LIZ.add(str3);
                    }
                    if (!Intrinsics.areEqual("homepage_hot", c1d9sLIZ.LIZIZ) || c1d9sLIZ.LIZLLL) {
                        String awemeId = c1d9sLIZ.LIZ;
                        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                        if (NoticeManager.LIZJ().removeReadAwemeId(53, awemeId)) {
                            EventBusWrapper.post(new C1024410cei());
                        }
                    }
                }
                C1D9S c1d9sLIZ2 = C1D9R.LIZ(aweme, str);
                if (c1d9sLIZ2 != null) {
                    NetworkUtils.getServerTime();
                    if (Intrinsics.areEqual(c1d9sLIZ2.LIZIZ, "homepage_familiar")) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("setFamiliarRead: aweme = ");
                        sb3.append(c1d9sLIZ2);
                        CrashlyticsWrapper.log("FamiliarFeedDistinct: VideoRecordDataSource", StringBuilderCache.release(sb3));
                        VideoRecordDataSource.LJIIIZ(VideoRecordDataSource.LIZIZ, c1d9sLIZ2);
                    } else {
                        String id = c1d9sLIZ2.LIZ;
                        String str4 = c1d9sLIZ2.LIZIZ;
                        Intrinsics.checkNotNullParameter(id, "id");
                        Iterator<C1D9S> it2 = VideoRecordDataSource.LIZIZ.iterator();
                        while (true) {
                            num = null;
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(next.LIZ, id)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1D9S c1d9s = next;
                        if (c1d9s != null) {
                            num = c1d9s.LJIIIZ;
                        }
                        if ((Intrinsics.areEqual(str4, "homepage_follow") || Intrinsics.areEqual(str4, "homepage_hot")) && num != null) {
                            num.intValue();
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("enter_from", str4);
                            eventMapBuilder.appendParam("group_id", id);
                            eventMapBuilder.appendParam("history_or_rec", num.toString());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("duplicate_with_familiar", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarDuplicateStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarDuplicateStatistics", "mobOtherPagesDuplicateIfNeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
                        }
                        VideoRecordDataSource.LJIIIZ(VideoRecordDataSource.LIZLLL, c1d9sLIZ2);
                    }
                }
                Aweme aweme3 = aweme;
                String str5 = str;
                FamiliarFeedPreloadManager.f.LJJIJIIJI(aweme3, str5);
                FamiliarFeedUnreadRecommendManager.f.LJJIJIIJI(aweme3, str5);
                C2253641D2p.LIZIZ.setAwemeRead(aweme, str);
            }
        });
        if (C1024380cef.LIZ && ABManager.getInstance().getBooleanValue(true, "familiar_feed_preload_manager_pre_init_opt", 31744, false)) {
            FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
            C1024380cef.LIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService
    public final List LJIIZILJ(int i, List list, List list2) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i != 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!C1023890cds.LJ((Aweme) obj, list2, "homepage_hot", SetsKt__SetsJVMKt.setOf("homepage_familiar"))) {
                arrayList.add(obj);
            }
        }
        arrayList.size();
        list.size();
        return arrayList;
    }
}
