package kotlin.jvm.internal;

import X.C2361021HNp;
import X.C2361071HNu;
import X.C2361091HNw;
import com.bytedance.android.ec.model.response.CancelAction;
import com.bytedance.android.ec.model.response.IconShowStrategy;
import com.bytedance.android.ec.model.response.LocalIconState;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchMusicListState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.PlayletState;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaPlayletListState;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStructV2;
import com.tt.miniapp.monitor.thread.CollectInfo;
import com.tt.miniapp.monitor.thread.DurationStatistics;
import com.tt.miniapp.monitor.thread.LooperMonitorHolder;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class AFLambdaS465S0000000_51 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(9);
    public final int $t;

    public static AFLambdaS465S0000000_51 get$arr$(int i) {
        AFLambdaS465S0000000_51 aFLambdaS465S0000000_51 = (AFLambdaS465S0000000_51) arr$.get(i);
        if (aFLambdaS465S0000000_51 != null) {
            return aFLambdaS465S0000000_51;
        }
        arr$.compareAndSet(i, null, new AFLambdaS465S0000000_51(i));
        return (AFLambdaS465S0000000_51) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS465S0000000_51(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        SearchMusicListState inject = (SearchMusicListState) obj;
        ListState<SearchMusic, C2361091HNw> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(it, inject.searchParam);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        MediaMixAndNewMixState inject = (MediaMixAndNewMixState) obj;
        ListState<Object, C2361071HNu> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(inject.enterFrom, inject.enterMethod, inject.searchKeyword, it, inject.lastSeenMix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        MediaMixState inject = (MediaMixState) obj;
        ListState<MixStruct, C2361021HNp> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(inject.enterFrom, inject.enterMethod, inject.searchKeyword, it, inject.lastSeenMix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        PlayletState inject = (PlayletState) obj;
        ListState<SeriesStructV2, C2361021HNp> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(inject.enterFrom, inject.enterMethod, inject.searchKeyword, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        MediaPlayletListState inject = (MediaPlayletListState) obj;
        ListState<SeriesStructV2, C2361021HNp> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(inject.uid, inject.suid, inject.enterFrom, inject.mediaMixOfFirstPage, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        final IMergeMiniGameService service = (IMergeMiniGameService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: X.1HJg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                service.reportMicroGameLocalCache();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        GifEmojiListState inject = (GifEmojiListState) obj;
        ListState<GifEmoji, Payload> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(inject.keyword, inject.awemeId, inject.source, inject.requestProxy, inject.awemeUid, inject.awemeTitle, inject.awemeText, inject.refreshGifEmojiList, inject.hasMore, inject.logPb, inject.cursor, inject.commentId, inject.commentUid, inject.commentText, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        LocalIconState localIconState = (LocalIconState) obj;
        IconShowStrategy showStrategy = (IconShowStrategy) obj2;
        Intrinsics.checkNotNullParameter(localIconState, "localIconState");
        Intrinsics.checkNotNullParameter(showStrategy, "showStrategy");
        List<CancelAction> cancelActions = showStrategy.getCancelActions();
        if (cancelActions != null) {
            for (CancelAction cancelAction : cancelActions) {
                if (cancelAction.getActionType() == 1) {
                    if (cancelAction.isSingleRoom()) {
                        Lazy lazy = EnterRequestHandler.LIZ;
                        localIconState.setCurRoomSkipTimestamp(EnterRequestHandler.LJ(cancelAction.getCancelScope()));
                    } else {
                        Lazy lazy2 = EnterRequestHandler.LIZ;
                        localIconState.setSkipTimestamp(EnterRequestHandler.LJ(cancelAction.getCancelScope()));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, com.bytedance.bdp.appbase.base.bdptask.BdpTask] */
    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS465S0000000_51 aFLambdaS465S0000000_51, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap(ThreadMonitor.mBdpTaskStatisticsMap);
        HashMap map4 = new HashMap();
        HashMap<String, LooperMonitorHolder> map5 = ThreadMonitor.mLooperMap;
        synchronized (map5) {
            for (Map.Entry<String, LooperMonitorHolder> entry : map5.entrySet()) {
                if (entry.getValue().allowAppContext()) {
                    map4.put(entry.getKey(), entry.getValue());
                }
            }
        }
        HashMap map6 = new HashMap();
        for (Map.Entry entry2 : map3.entrySet()) {
            DurationStatistics durationStatisticsSnap = ((DurationStatistics) entry2.getValue()).snap();
            ((DurationStatistics) entry2.getValue()).clear();
            String strName = ((BdpTask.TaskType) entry2.getKey()).name();
            CollectInfo collectInfo = new CollectInfo(((BdpTask.TaskType) entry2.getKey()).name(), durationStatisticsSnap);
            Object key = entry2.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "entry.key");
            collectInfo.maxConcurrent = BdpPool.getMaxConcurrentAndReset((BdpTask.TaskType) key);
            map2.put(strName, collectInfo);
            if (durationStatisticsSnap.getScheduleCount() == 0) {
                Object key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "entry.key");
                map6.put(key2, durationStatisticsSnap);
            }
        }
        CollectInfo collectInfo2 = new CollectInfo("IPC", new DurationStatistics());
        collectInfo2.ipcCollectInfo = ThreadMonitor.ipcMonitor.collectInfoAndReset();
        map2.put("IPC", collectInfo2);
        PuppetValue puppetValueSuspendChain = map.suspendChain();
        AtomicInteger atomicInteger = new AtomicInteger(map6.size() + map4.size());
        if (atomicInteger.get() != 0) {
            for (Map.Entry entry3 : map6.entrySet()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.group(ThreadMonitor.mCollectBeatGroupId);
                builder.taskType((BdpTask.TaskType) entry3.getKey());
                builder.runnable(AFLambdaS349S0000000_51.get$arr$(ReportExperiment.MASK_REPORT));
                builder.stageListener(new ALambdaS46S0500000_51(objectRef, (Ref.ObjectRef<BdpTask>) entry3, (Map.Entry<BdpTask.TaskType, DurationStatistics>) atomicInteger, (AtomicInteger) puppetValueSuspendChain, (PuppetValue<HashMap<String, CollectInfo>>) map2, (HashMap<String, CollectInfo>) 1));
                ?? Build = builder.build();
                objectRef.element = Build;
                Build.start();
            }
            for (Map.Entry entry4 : map4.entrySet()) {
                DurationStatistics durationStatisticsSnap2 = ((LooperMonitorHolder) entry4.getValue()).statistics.snap();
                ((LooperMonitorHolder) entry4.getValue()).statistics.clear();
                if (!((LooperMonitorHolder) entry4.getValue()).monitor.beat(new ALambdaS46S0500000_51(durationStatisticsSnap2, (DurationStatistics) map2, (HashMap<String, CollectInfo>) entry4, (Map.Entry<String, LooperMonitorHolder>) atomicInteger, (AtomicInteger) puppetValueSuspendChain, (PuppetValue<HashMap<String, CollectInfo>>) 2))) {
                    atomicInteger.decrementAndGet();
                    ((LooperMonitorHolder) entry4.getValue()).release();
                }
            }
            return (HashMap) puppetValueSuspendChain.suspend();
        }
        return map2;
    }
}
