package com.ss.android.ugc.aweme.live.feedpage;

import X.C03AO;
import X.C0AG6;
import X.C0G0D;
import X.C1293420jeb;
import X.C786510UmU;
import X.C924940a4H;
import X.C938420aQ1;
import X.C938600aQJ;
import X.InterfaceC1659530tB6;
import X.InterfaceC910970Zhk;
import X.InterfaceC912590ZkM;
import X.InterfaceC938730aQW;
import Y.AConsumerS106S0100000_19;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;
import com.ss.android.ugc.aweme.experiment.LiveCachePoolOpt;
import com.ss.android.ugc.aweme.experiment.LiveMultiDeviceExperiment;
import com.ss.android.ugc.aweme.experiment.LiveUnreadGenTImeOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.api.LivePartialRefreshApi;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.cache.LiveCacheManager;
import com.ss.android.ugc.aweme.live.cache.LiveCachePoolHelper;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.ALambdaS87S2100000_19;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveFeedHelper {
    public static final /* synthetic */ int LJIIJ = 0;
    public final InterfaceC1659530tB6 LIZ;
    public final String LIZIZ;
    public final HashSet<String> LIZJ;
    public final Lazy LIZLLL;
    public volatile boolean LJ;
    public boolean LJFF;
    public Disposable LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Set<Integer> LJIIIZ;

    public final ICheckLiveStateService LJI() {
        return (ICheckLiveStateService) this.LJII.getValue();
    }

    public final List<Pair<Integer, Aweme>> LJIIIIZZ() {
        List<Aweme> listV3 = this.LIZ.feedDataContext().v3();
        int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
        int i = currentPosition + 1;
        int size = listV3.size();
        while (true) {
            int i2 = currentPosition;
            currentPosition = i;
            if (i < size) {
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i);
                if (aweme != null && aweme.isLive() && !CollectionsKt___CollectionsKt.contains(this.LIZJ, aweme.getAid())) {
                    break;
                }
                i++;
            } else {
                currentPosition = i2;
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        int size2 = listV3.size();
        while (currentPosition < size2) {
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, currentPosition);
            if (aweme2 != null && aweme2.isLive() && !aweme2.isAd()) {
                arrayList.add(new Pair(Integer.valueOf(currentPosition), aweme2));
            }
            currentPosition++;
        }
        return arrayList;
    }

    public final void LJIL() {
        if (Intrinsics.areEqual(this.LIZIZ, "homepage_hot") && CheckLiveStatusOpt.LIZIZ().LJIILJJIL() >= 0) {
            this.LJI = ((Observable) this.LJIIIIZZ.getValue()).throttleFirst(CheckLiveStatusOpt.LIZIZ().LJIILJJIL(), TimeUnit.SECONDS).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 598), 169), new AConsumerS106S0100000_19((Function1) AFLambdaS380S0000000_22.get$arr$(229), 169));
        }
    }

    public final String LJII() {
        List<Aweme> listV3 = this.LIZ.feedDataContext().v3();
        if (!listV3.isEmpty()) {
            int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
            int i = currentPosition + 1;
            int size = listV3.size();
            while (true) {
                int i2 = currentPosition;
                currentPosition = i;
                if (i < size) {
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i);
                    if (aweme != null && aweme.isLive() && !CollectionsKt___CollectionsKt.contains(this.LIZJ, aweme.getAid())) {
                        break;
                    }
                    i++;
                } else {
                    currentPosition = i2;
                    break;
                }
            }
            if (currentPosition < listV3.size()) {
                ArrayList arrayList = new ArrayList();
                int size2 = listV3.size();
                while (currentPosition < size2) {
                    Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, currentPosition);
                    if (aweme2 != null && aweme2.isLive() && !aweme2.isAd()) {
                        String aid = aweme2.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        arrayList.add(aid);
                    }
                    currentPosition++;
                }
                if (!arrayList.isEmpty()) {
                    return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
            }
        }
        return null;
    }

    public static void LJIIL(User user) {
        long jLongValue;
        if (user == null) {
            return;
        }
        C786510UmU c786510UmU = new C786510UmU();
        String uid = user.getUid();
        if (uid != null && uid.length() != 0) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            c786510UmU.LIZIZ = jLongValue;
            c786510UmU.LIZ = user.roomId;
            EventBusWrapper.post(c786510UmU);
        }
    }

    public final List<String> LIZJ(List<Aweme> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Aweme> it = list.iterator();
        while (it.hasNext()) {
            Aweme next = it.next();
            if (CollectionsKt___CollectionsKt.contains(this.LIZJ, next.getAid())) {
                it.remove();
            } else {
                String aid = next.getAid();
                if (aid == null) {
                    aid = "";
                }
                arrayList.add(aid);
            }
        }
        return arrayList;
    }

    public final void LJIILJJIL(C03AO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (CheckLiveStatusOpt.LIZIZ().LJIILJJIL() < 0) {
            LJIILL(event.LIZIZ, event.LIZ);
        } else {
            ((PublishSubject) this.LJIIIIZZ.getValue()).onNext(event);
        }
    }

    public final void LJ(Aweme aweme) {
        LJIIIZ(aweme);
        User author = aweme.getAuthor();
        if (author == null) {
            return;
        }
        long j = author.roomId;
        long jLongValue = 0;
        author.roomId = 0L;
        author.liveStatus = 0L;
        author.setRoom(null);
        if (Intrinsics.areEqual(aweme, this.LIZ.feedDataContext().getCurrentItem())) {
            LJIIL(author);
        }
        String uid = author.getUid();
        if (uid != null) {
            ICheckLiveStateService iCheckLiveStateServiceLJI = LJI();
            C924940a4H c924940a4H = C924940a4H.LIZ;
            String str = this.LIZIZ;
            c924940a4H.getClass();
            int iLIZ = C924940a4H.LIZ(aweme, str);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            }
            iCheckLiveStateServiceLJI.LJIIJ(iLIZ, jLongValue);
        }
        EventBusWrapper.post(new C938600aQJ(j, "", true));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            boolean r0 = r13.isAd()
            if (r0 != 0) goto L7
            return
        L7:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r13)
            if (r5 != 0) goto Le
            return
        Le:
            int r1 = r5.getGroupType()
            com.ss.android.ugc.aweme.feed.model.AdGroupType r0 = com.ss.android.ugc.aweme.feed.model.AdGroupType.FEEDS_LIVE
            int r0 = r0.getType()
            if (r1 == r0) goto L27
            int r1 = r5.getGroupType()
            com.ss.android.ugc.aweme.feed.model.AdGroupType r0 = com.ss.android.ugc.aweme.feed.model.AdGroupType.VIDEO_LIVE
            int r0 = r0.getType()
            if (r1 == r0) goto L27
            return
        L27:
            boolean r0 = r13.isLive()
            if (r0 == 0) goto L75
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r13)
            if (r0 == 0) goto L82
            long r0 = r0.getId()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L3b:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r6 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            java.lang.String r7 = "draw_ad"
            java.lang.String r8 = "live_end"
            java.lang.String r9 = r5.getCreativeIdStr()
            java.lang.String r10 = r5.getLogExtra()
            java.lang.String r11 = r13.getGroupIdForMob()
            r12 = 0
            X.12Zc r2 = r6.LIZ(r7, r8, r9, r10, r11, r12)
            int r0 = r5.getGroupType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "group_type"
            r2.LIZJ(r1, r0)
            java.lang.String r0 = "room_id"
            r2.LIZJ(r3, r0)
            r2.LJIIIZ()
            X.197g r0 = X.C215293197g.LIZIZ
            X.0jeP r7 = r0.LJJIIJ()
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            goto L84
        L75:
            com.ss.android.ugc.aweme.profile.model.User r0 = r13.getAuthor()
            if (r0 == 0) goto L82
            long r0 = r0.roomId
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L3b
        L82:
            r3 = 0
            goto L3b
        L84:
            java.lang.String r1 = "group_id"
            java.lang.String r0 = r13.getGroupIdForMob()     // Catch: org.json.JSONException -> L8e
            r6.putOpt(r1, r0)     // Catch: org.json.JSONException -> L8e
            goto L9a
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.l.fee9.liv235"
            java.lang.String r2 = "hadlivend"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L9a:
            java.lang.String r0 = "live_end"
            r7.u0(r0, r6)
            r0 = 1
            r5.setLiveEnd(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZ(String scene, InterfaceC938730aQW callBack) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LJI().LLIIIJ(scene, callBack);
    }

    public final void LJIILIIL(final Aweme aweme, final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveFeedHelper_postDeleteEvent");
        transmitHandler.post(new Runnable() { // from class: X.0ZqG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0LNJ c0lnj = new C0LNJ(this.LIZIZ, -1, aweme, str);
                if (Intrinsics.areEqual(c0lnj.LIZJ, "draw")) {
                    C779660UbR c779660UbR = LivePreviewEndLiveCardExp.LIZ;
                    if (LivePreviewEndLiveCardExp.LIZ(this.LIZIZ)) {
                        EventBusWrapper.post(new C0LNR(aweme, c0lnj));
                        return;
                    }
                }
                EventBusWrapper.post(c0lnj);
            }
        });
    }

    public final void LIZLLL(C0AG6 c0ag6, Aweme aweme) {
        String str;
        long roomId;
        LJIIIZ(aweme);
        int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
        int awemePosition = this.LIZ.feedDataContext().getAwemePosition(aweme.getAid());
        if (this.LIZ.getFeedParamP().isDetailPreviewLiveViewHolder.booleanValue()) {
            RoomStatusEvent roomStatusEvent = new RoomStatusEvent();
            roomStatusEvent.d = true;
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null) {
                roomId = roomLIZ.getRoomId();
            } else {
                User author = aweme.getAuthor();
                if (author != null) {
                    roomId = author.roomId;
                } else {
                    roomId = 0;
                }
            }
            roomStatusEvent.a = roomId;
            EventBusWrapper.post(roomStatusEvent);
            return;
        }
        if (awemePosition == currentPosition) {
            LJIILIIL(aweme, "draw");
            return;
        }
        if (awemePosition < currentPosition) {
            if (!CheckLiveStatusOpt.LIZIZ().LJIIIZ()) {
                return;
            }
            LJIILIIL(aweme, "boost");
        } else {
            if (LiveCachePoolOpt.LIZ() && LiveCachePoolOpt.LIZIZ().LIZ()) {
                LJIIJ(aweme, false);
                return;
            }
            Map<String, String> map = c0ag6.g;
            if (map != null) {
                str = map.get("close_live_hot_update");
            } else {
                str = null;
            }
            LJIIJ(aweme, TextUtils.equals(str, "true"));
        }
    }

    public final void LJIIJ(Aweme aweme, boolean z) {
        List<String> listEmptyList;
        if (TextUtils.equals("homepage_hot", this.LIZIZ)) {
            if (CheckLiveStatusOpt.LIZIZ().LJIIIIZZ()) {
                LJIILL(aweme, "hot_update_server");
                return;
            }
            if (z && CheckLiveStatusOpt.LIZIZ().LJFF()) {
                if (CheckLiveStatusOpt.LIZIZ().LIZ()) {
                    LJIILL(aweme, "hot_update_server");
                    return;
                } else {
                    LJIILJJIL(new C03AO("stop", null));
                    return;
                }
            }
            if (LiveCachePoolOpt.LIZ() && LiveCachePoolOpt.LIZIZ().LIZJ()) {
                if (LiveCachePoolOpt.LIZIZ().LJIIJJI() == 2) {
                    LiveCacheManager liveCacheManager = LiveCacheManager.INSTANCE;
                    Lazy lazy = LiveCachePoolHelper.LIZ;
                    String strLJII = LJII();
                    if (strLJII == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) strLJII, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    liveCacheManager.obtainAllWithAsync(listEmptyList, new ALambdaS959S0100000_22(this, 34));
                    return;
                }
                if (LiveCachePoolOpt.LIZIZ().LJIIJJI() != 1) {
                    return;
                }
                if (LiveCachePoolOpt.LIZJ()) {
                    LiveCacheManager.INSTANCE.obtainAllWithAsync(null, new ALambdaS595S0200000_19(aweme, this, 13));
                    return;
                } else {
                    LiveCacheManager.INSTANCE.obtainOneWithAsync(null, new ALambdaS595S0200000_19(aweme, this, 14));
                    return;
                }
            }
            if (CheckLiveStatusOpt.LIZIZ().LIZLLL()) {
                LJIILL(aweme, "hot_update_server");
                return;
            } else {
                if (!CheckLiveStatusOpt.LIZIZ().LJII()) {
                    return;
                }
                LJIILIIL(aweme, "boost");
                return;
            }
        }
        LJIILIIL(aweme, "boost");
    }

    public final void LJIILL(Aweme aweme, String str) {
        List<String> listEmptyList;
        if (!TextUtils.equals("homepage_hot", this.LIZIZ)) {
            return;
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && !iHostBusiness.isEnablePersonalRecommend()) {
            return;
        }
        if (aweme != null) {
            if (this.LIZ.feedDataContext().v3().indexOf(aweme) != -1 && aweme.isLive()) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                if (LiveCachePoolOpt.LIZ() && LiveCachePoolOpt.LIZIZ().LIZLLL() && Intrinsics.areEqual(str, "wormhole_preview_check")) {
                    LiveCacheManager.INSTANCE.obtainOneWithAsync(aid, new ALambdaS87S2100000_19(this, str, aid, 4));
                    return;
                } else {
                    LJI().LJJJJZ(3, str, aid, "homepage_hot");
                    return;
                }
            }
            return;
        }
        String strLJII = LJII();
        if (strLJII == null) {
            return;
        }
        if (LiveCachePoolOpt.LIZ() && LiveCachePoolOpt.LIZIZ().LIZJ() && Intrinsics.areEqual(str, "interval")) {
            LiveCacheManager liveCacheManager = LiveCacheManager.INSTANCE;
            Lazy lazy = LiveCachePoolHelper.LIZ;
            String strLJII2 = LJII();
            if (strLJII2 == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) strLJII2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            liveCacheManager.obtainAllWithAsync(listEmptyList, new ALambdaS959S0100000_22(this, 35));
            return;
        }
        LJI().LJJJJZ(2, str, strLJII, "homepage_hot");
    }

    public final void LJFF(LiveStatusPushEvent event, Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
        int awemePosition = this.LIZ.feedDataContext().getAwemePosition(aweme.getAid());
        long j = event.b;
        long roomId = 0;
        String str = null;
        if (j == ICheckLiveStateService.LiveState.FINISH.getValue()) {
            if (event.c == ICheckLiveStateService.NotifyType.PUSH.getValue()) {
                LJIIIZ(aweme);
                if (this.LIZ.getFeedParamP().isDetailPreviewLiveViewHolder.booleanValue()) {
                    RoomStatusEvent roomStatusEvent = new RoomStatusEvent();
                    roomStatusEvent.d = true;
                    Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                    if (roomLIZ != null) {
                        roomId = roomLIZ.getRoomId();
                    } else {
                        User author = aweme.getAuthor();
                        if (author != null) {
                            roomId = author.roomId;
                        }
                    }
                    roomStatusEvent.a = roomId;
                    EventBusWrapper.post(roomStatusEvent);
                    return;
                }
                if (awemePosition == currentPosition) {
                    LJIILIIL(aweme, "draw");
                    return;
                }
                if (awemePosition < currentPosition) {
                    if (!CheckLiveStatusOpt.LIZIZ().LJIIIZ()) {
                        return;
                    }
                    LJIILIIL(aweme, "boost");
                    return;
                } else {
                    if (LiveCachePoolOpt.LIZ() && LiveCachePoolOpt.LIZIZ().LIZ()) {
                        LJIIJ(aweme, false);
                        return;
                    }
                    Map<String, String> map = event.d;
                    if (map != null) {
                        str = map.get("disable_hot_update");
                    }
                    LJIIJ(aweme, TextUtils.equals(str, "false"));
                    return;
                }
            }
            return;
        }
        if (j == ICheckLiveStateService.LiveState.START.getValue()) {
            if (awemePosition == currentPosition || awemePosition == -1 || event.a == 0 || (aid = aweme.getAid()) == null) {
                return;
            }
            LJI().Z(event.a, this.LIZIZ, aid);
            return;
        }
        if (j != ICheckLiveStateService.LiveState.NOTRENDER.getValue()) {
            return;
        }
        int iLIZ = ((C938420aQ1) LiveMultiDeviceExperiment.LIZIZ.getValue()).LIZ();
        if (iLIZ != 1) {
            if (iLIZ != 2 || awemePosition <= currentPosition) {
                return;
            }
            LJIILIIL(aweme, "boost");
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LiveFeedHelper$dealwithLiveCell$3(event, null), 3, null);
    }

    public LiveFeedHelper(InterfaceC1659530tB6 feedContext, String eventType, HashSet<String> consumedLiveSet) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(consumedLiveSet, "consumedLiveSet");
        this.LIZ = feedContext;
        this.LIZIZ = eventType;
        this.LIZJ = consumedLiveSet;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(924));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(925));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(926));
        this.LJIIIZ = SetsKt__SetsKt.hashSetOf(9, 4, 5, 8, 12, 16);
    }

    public final void LIZIZ(Aweme aweme, Function1<? super UserLiveStatus, Unit> function1, Function1<? super Throwable, Unit> function12) {
        Integer numValueOf;
        IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
        ICheckLiveStateService iCheckLiveStateServiceLJI = LJI();
        String authorUid = aweme.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        C924940a4H c924940a4H = C924940a4H.LIZ;
        String str = this.LIZIZ;
        c924940a4H.getClass();
        int iLIZ = C924940a4H.LIZ(aweme, str);
        Integer numValueOf2 = null;
        if (iAdSupportServiceLJIJ != null) {
            numValueOf = Integer.valueOf(iAdSupportServiceLJIJ.LJIIIIZZ(aweme));
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (iAdSupportServiceLJIJ != null) {
            numValueOf2 = Integer.valueOf(iAdSupportServiceLJIJ.LJIIL(aweme));
        }
        iCheckLiveStateServiceLJI.LJJIIZI(authorUid, iLIZ, strValueOf, String.valueOf(numValueOf2), aweme.getRequestId(), aweme.getAid(), function1, function12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    public final void LJIJJ(final String str, String str2, final String str3, final List list) throws JSONException {
        final long roomId;
        final String requestId;
        IRoom liveRoom;
        final int awemePosition = this.LIZ.feedDataContext().getAwemePosition(str2);
        int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
        final Aweme item = this.LIZ.feedDataContext().getItem(awemePosition);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list.get(0);
        final Ref.IntRef intRef = new Ref.IntRef();
        long roomId2 = -1;
        if (item != null && (liveRoom = item.getLiveRoom()) != null) {
            roomId = liveRoom.getRoomId();
        } else {
            roomId = -1;
        }
        String str4 = "";
        if (item == null || (requestId = item.getRequestId()) == null) {
            requestId = "";
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        IRoom liveRoom2 = ((Aweme) objectRef.element).getLiveRoom();
        if (liveRoom2 != null) {
            roomId2 = liveRoom2.getRoomId();
        }
        longRef.element = roomId2;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String requestId2 = ((Aweme) objectRef.element).getRequestId();
        T t2 = str4;
        if (requestId2 != null) {
            t2 = requestId2;
        }
        objectRef2.element = t2;
        Function1<List<Aweme>, Unit> function1 = new Function1<List<Aweme>, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$singleReplace$replaceAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Aweme> list2) {
                int i;
                String authorUid;
                List<Aweme> sortList = list2;
                Intrinsics.checkNotNullParameter(sortList, "sortList");
                int i2 = 0;
                objectRef.element = sortList.get(0);
                LiveFeedHelper liveFeedHelper = this;
                int i3 = awemePosition;
                Aweme aweme = item;
                Ref.ObjectRef<Aweme> objectRef3 = objectRef;
                liveFeedHelper.LJIJI(i3, aweme, objectRef3.element, new ALambdaS130S0400000_9(longRef, (Ref.LongRef) objectRef3, (Ref.ObjectRef<Aweme>) objectRef2, (Ref.ObjectRef<String>) intRef, (Ref.IntRef) 1), new ALambdaS486S0200000_13(this, (LiveFeedHelper) objectRef, (Ref.ObjectRef<Aweme>) 112));
                if (intRef.element > 0) {
                    i = -1;
                } else {
                    i = 1;
                }
                if (LiveCachePoolOpt.LIZJ()) {
                    if (intRef.element > 0) {
                        i2 = 1;
                    }
                    if (i2 < sortList.size()) {
                        LiveCacheManager.INSTANCE.put(sortList.subList(i2, sortList.size()), "data_come_from_unspent");
                    }
                }
                Aweme aweme2 = item;
                if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                    authorUid = "";
                }
                String authorUid2 = objectRef.element.getAuthorUid();
                LiveFeedHelper liveFeedHelper2 = this;
                int size = list.size();
                int i4 = intRef.element;
                String str5 = str;
                String strValueOf = String.valueOf(roomId);
                String str6 = requestId;
                String strValueOf2 = String.valueOf(longRef.element);
                String str7 = objectRef2.element;
                String str8 = str3;
                Intrinsics.checkNotNull(authorUid2);
                liveFeedHelper2.getClass();
                LiveFeedHelper.LJIIZILJ(1, size, i4, i, str5, strValueOf, str6, strValueOf2, str7, str8, authorUid, authorUid2);
                return Unit.INSTANCE;
            }
        };
        if (item != null && awemePosition != currentPosition) {
            LJIJJLI(CollectionsKt__CollectionsKt.mutableListOf(item), function1, str, list);
        }
    }

    public final void LJJ(String str, String str2, List<Aweme> list, boolean z) {
        long roomId;
        String requestId;
        int i;
        IRoom liveRoom;
        Aweme aweme = list.get(0);
        int awemePosition = this.LIZ.feedDataContext().getAwemePosition(str2);
        int currentPosition = this.LIZ.feedDataContext().getCurrentPosition();
        Aweme item = this.LIZ.feedDataContext().getItem(awemePosition);
        long roomId2 = -1;
        if (item != null && (liveRoom = item.getLiveRoom()) != null) {
            roomId = liveRoom.getRoomId();
        } else {
            roomId = -1;
        }
        String str3 = "";
        if (item == null || (requestId = item.getRequestId()) == null) {
            requestId = "";
        }
        IRoom liveRoom2 = aweme.getLiveRoom();
        if (liveRoom2 != null) {
            roomId2 = liveRoom2.getRoomId();
        }
        String requestId2 = aweme.getRequestId();
        if (requestId2 != null) {
            str3 = requestId2;
        }
        if (awemePosition != currentPosition) {
            if (!z || !this.LIZJ.contains(str2)) {
                LivePartialRefreshApi livePartialRefreshApi = C1293420jeb.LIZ;
                C1293420jeb.LIZ(aweme, item, "update_room");
                ReplaceResult replaceResultLJIILJJIL = this.LIZ.feedDataContext().LJIILJJIL("updateReplace", aweme, awemePosition);
                int i2 = 1;
                if (replaceResultLJIILJJIL != null && replaceResultLJIILJJIL.LIZ == 0) {
                    i = 1;
                    i2 = -1;
                } else {
                    LJIILIIL(aweme, "boost");
                    i = 0;
                }
                int size = list.size();
                String strValueOf = String.valueOf(roomId);
                String strValueOf2 = String.valueOf(roomId2);
                getClass();
                LJIIZILJ(i, size, i, i2, str, strValueOf, requestId, strValueOf2, str3, "", "", "");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.lang.String r35, int r36, java.lang.String r37, com.ss.android.ugc.aweme.feed.model.FeedItemList r38) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper.LJIILLIIL(java.lang.String, int, java.lang.String, com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
    }

    public final void LJIJJLI(List list, final Function1 function1, String str, final List list2) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Integer numValueOf;
        Long lValueOf;
        int i;
        boolean z;
        Long lValueOf2;
        Long lValueOf3;
        Integer numValueOf2;
        IFollowInfo followInfo;
        IFollowInfo followInfo2;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        IRoomCart roomCart;
        IFollowInfo followInfo3;
        JSONObject jSONObject;
        InterfaceC912590ZkM featureManager;
        List<String> listLJIILL = CheckLiveStatusOpt.LIZIZ().LJIILL();
        if (listLJIILL != null && listLJIILL.contains(str)) {
            final ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            arrayList.addAll(list2);
            if (list.isEmpty()) {
                jSONArray = null;
            } else {
                jSONArray = new JSONArray();
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("position", aweme.awemePosition);
                    jSONObject2.put("feed_fetch_count", aweme.getFeedFetchCount());
                    jSONObject2.put("item_pitaya_param", aweme.itemPitayaParam);
                    jSONArray.put(jSONObject2);
                    i2 = i3;
                }
            }
            boolean z2 = true;
            if (arrayList.isEmpty()) {
                jSONArray2 = null;
            } else {
                jSONArray2 = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Aweme aweme2 = (Aweme) it.next();
                    IRoom liveRoom = aweme2.getLiveRoom();
                    if (liveRoom != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("enter_from_merge", this.LIZIZ);
                        jSONObject3.put("enter_method", LiveRoomEventParamUtils.getLiveRoomEnterMethod());
                        jSONObject3.put("room_id", String.valueOf(liveRoom.getRoomId()));
                        jSONObject3.put("room_user_count", liveRoom.getUserCount());
                        IRoomStats stats = liveRoom.getStats();
                        if (stats != null) {
                            numValueOf = Integer.valueOf(stats.getTotalUser());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject3.put("room_total_user_count", numValueOf);
                        IBaseUser owner = liveRoom.getOwner();
                        if (owner != null && (followInfo3 = owner.getFollowInfo()) != null) {
                            lValueOf = Long.valueOf(followInfo3.getFollowStatus());
                        } else {
                            lValueOf = null;
                        }
                        jSONObject3.put("follow_status", lValueOf);
                        if (TextUtils.equals(liveRoom.isEcomCart(), ProfileManager.VERSION) || ((roomCart = liveRoom.getRoomCart()) != null && roomCart.getShowCartExt() == z2)) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        IRoomSpecificSceneTypeInfo sceneTypeInfo = liveRoom.getSceneTypeInfo();
                        if (sceneTypeInfo != null && sceneTypeInfo.isLife() == z2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z || (liveRoom.getBusinessLive() == z2 && (((roomAuthStatus = liveRoom.getRoomAuthStatus()) != null && roomAuthStatus.getCommerceCard() == 0) || ((roomAuthStatus2 = liveRoom.getRoomAuthStatus()) != null && roomAuthStatus2.getCommerceCard() == 1)))) {
                            i = 1;
                        }
                        if (liveRoom.getHasGamePromote() == 1 || liveRoom.isGameRoom() == z2) {
                            i = 2;
                        }
                        Map<String, Long> linkMap = liveRoom.getLinkMap();
                        if (linkMap != null && !linkMap.isEmpty()) {
                            Iterator<Integer> it2 = this.LJIIIZ.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (liveRoom.getLinkMap().containsKey(String.valueOf(it2.next().intValue()))) {
                                        i = 3;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        jSONObject3.put("live_room_type", i);
                        jSONObject3.put("live_recommend_info", liveRoom.getItemExplicitInfo());
                        jSONObject3.put("live_mode", liveRoom.getStreamType().sceneName);
                        jSONObject3.put("live_is_ad", aweme2.isAd());
                        IBaseUser owner2 = liveRoom.getOwner();
                        if (owner2 != null && (followInfo2 = owner2.getFollowInfo()) != null) {
                            lValueOf2 = Long.valueOf(followInfo2.getFollowerCount());
                        } else {
                            lValueOf2 = null;
                        }
                        jSONObject3.put("anchor_fans_count", lValueOf2);
                        IBaseUser owner3 = liveRoom.getOwner();
                        if (owner3 != null && (followInfo = owner3.getFollowInfo()) != null) {
                            lValueOf3 = Long.valueOf(followInfo.getFollowingCount());
                        } else {
                            lValueOf3 = null;
                        }
                        jSONObject3.put("anchor_follow_count", lValueOf3);
                        IBaseUser owner4 = liveRoom.getOwner();
                        if (owner4 != null) {
                            numValueOf2 = Integer.valueOf(owner4.getGender());
                        } else {
                            numValueOf2 = null;
                        }
                        jSONObject3.put("anchor_gender", numValueOf2);
                        jSONObject3.put("anchor_id", liveRoom.getAnchorId());
                        jSONArray2.put(jSONObject3);
                        z2 = true;
                    }
                }
            }
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                jSONObject = new JSONObject();
                jSONObject.put("user_gender", featureManager.getFeature("user_features_user_gender", ""));
                jSONObject.put("user_city", featureManager.getFeature("user_features_user_city", ""));
                jSONObject.put("user_location_city", featureManager.getFeature("user_features_user_location_city", ""));
                jSONObject.put("user_age_range", featureManager.getFeature("user_features_user_age_range", ""));
            } else {
                jSONObject = null;
            }
            if (jSONArray != null && jSONArray2 != null && jSONObject != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("predict_type", 3);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("aweme_params_list", jSONArray);
                jSONObject5.put("room_params_list", jSONArray2);
                jSONObject5.put("user_params", jSONObject);
                jSONObject4.put("predict_params", jSONObject5);
                Lazy lazy = ServiceCache.LIZ;
                IAiService iAiService = (IAiService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAiService.class);
                if (iAiService != null) {
                    iAiService.runPredict((String) this.LIZLLL.getValue(), jSONObject4, new InterfaceC910970Zhk() { // from class: X.0Bge
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC910970Zhk
                        public final void LIZ(JSONObject jSONObject6) {
                            JSONArray jSONArrayOptJSONArray;
                            List<String> stringList;
                            if (jSONObject6 != null && (jSONArrayOptJSONArray = jSONObject6.optJSONArray("room_ids")) != null && (stringList = IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray)) != null && !stringList.isEmpty()) {
                                List<Aweme> list3 = arrayList;
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
                                for (Object obj2 : list3) {
                                    linkedHashMap.put(((Aweme) obj2).getAid(), obj2);
                                }
                                arrayList.clear();
                                List<Aweme> list4 = arrayList;
                                Iterator<T> it3 = stringList.iterator();
                                while (it3.hasNext()) {
                                    Object obj3 = linkedHashMap.get(it3.next());
                                    if (obj3 != null) {
                                        list4.add(obj3);
                                    }
                                }
                                function1.invoke(arrayList);
                                return;
                            }
                            function1.invoke(list2);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        function1.invoke(list2);
    }

    public final void LJIJI(int i, Aweme aweme, Aweme aweme2, Function0<Unit> function0, Function1<? super Integer, Unit> function1) {
        int i2 = -1;
        if (i != -1 && aweme != null && aweme2 != null) {
            LivePartialRefreshApi livePartialRefreshApi = C1293420jeb.LIZ;
            C1293420jeb.LIZ(aweme2, aweme, "close_check_homepage_hot");
            ReplaceResult replaceResultLJIILJJIL = this.LIZ.feedDataContext().LJIILJJIL("live_hot_update", aweme2, i);
            if (replaceResultLJIILJJIL != null) {
                if (replaceResultLJIILJJIL.LIZ == 0) {
                    function0.invoke();
                    return;
                }
                i2 = replaceResultLJIILJJIL.LIZ;
            }
            function1.invoke(Integer.valueOf(i2));
        }
    }

    public final void LJIIJJI(final String str, final FeedItemList feedItemList, final int i, final boolean z, final String str2) throws JSONException {
        final List<Aweme> listV3 = this.LIZ.feedDataContext().v3();
        if (!listV3.isEmpty()) {
            List<Aweme> listLIZIZ = C0G0D.LIZIZ(feedItemList.getItems());
            final int size = listLIZIZ.size();
            LIZJ(listLIZIZ);
            List<Pair<Integer, Aweme>> listLJIIIIZZ = LJIIIIZZ();
            ArrayList arrayList = (ArrayList) listLJIIIIZZ;
            if (arrayList.isEmpty()) {
                getClass();
                LJIIZILJ(-1, -1, -1, 4, "", "", "", "", "", "", "", "");
                return;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Pair) it.next()).getSecond());
            }
            LJIJJLI(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), new Function1<List<Aweme>, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$multipleReplace$replaceAction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<Aweme> list) throws JSONException {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    List<Aweme> items;
                    Aweme aweme;
                    boolean z2;
                    long localCreateTime;
                    Ref.IntRef intRef;
                    List<Aweme> sortList = list;
                    Intrinsics.checkNotNullParameter(sortList, "sortList");
                    List<String> listLIZJ = this.this$0.LIZJ(sortList);
                    final List<Pair<Integer, Aweme>> listLJIIIIZZ2 = this.this$0.LJIIIIZZ();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ2, 10));
                    ArrayList arrayList4 = (ArrayList) listLJIIIIZZ2;
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((Pair) it2.next()).getSecond());
                    }
                    if (sortList.size() < arrayList3.size()) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                        Iterator it3 = mutableList.iterator();
                        while (it3.hasNext()) {
                            if (CollectionsKt___CollectionsKt.contains(listLIZJ, ((Aweme) it3.next()).getAid())) {
                                it3.remove();
                            }
                        }
                        sortList.addAll(mutableList);
                    }
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    final ArrayList arrayList5 = new ArrayList();
                    final ArrayList arrayList6 = new ArrayList();
                    final ArrayList arrayList7 = new ArrayList();
                    final ArrayList arrayList8 = new ArrayList();
                    final ArrayList arrayList9 = new ArrayList();
                    final ArrayList arrayList10 = new ArrayList();
                    final LinkedHashSet linkedHashSet = new LinkedHashSet();
                    final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        String str3 = "";
                        if (i3 >= size2) {
                            break;
                        }
                        i2++;
                        if (i3 >= sortList.size()) {
                            break;
                        }
                        final Aweme aweme2 = sortList.get(i3);
                        if (((Number) ((Pair) arrayList4.get(i3)).getFirst()).intValue() >= listV3.size()) {
                            break;
                        }
                        final Aweme aweme3 = listV3.get(((Number) ((Pair) arrayList4.get(i3)).getFirst()).intValue());
                        if (aweme2.isLive() && aweme3.isLive() && !Intrinsics.areEqual(aweme3.getAid(), aweme2.getAid())) {
                            intRef = intRef2;
                            final int i4 = i3;
                            final Ref.IntRef intRef3 = intRef2;
                            final int i5 = i3;
                            this.this$0.LJIJI(((Number) ((Pair) arrayList4.get(i3)).getFirst()).intValue(), aweme3, aweme2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$multipleReplace$replaceAction$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    intRef3.element++;
                                    List<String> list2 = arrayList5;
                                    String aid = aweme3.getAid();
                                    String str4 = "";
                                    if (aid == null) {
                                        aid = "";
                                    }
                                    list2.add(aid);
                                    List<String> list3 = arrayList6;
                                    String authorUid = aweme3.getAuthorUid();
                                    if (authorUid == null) {
                                        authorUid = "";
                                    }
                                    list3.add(authorUid);
                                    List<String> list4 = arrayList9;
                                    String requestId = aweme3.getRequestId();
                                    if (requestId == null) {
                                        requestId = "";
                                    }
                                    list4.add(requestId);
                                    List<String> list5 = arrayList7;
                                    String aid2 = aweme2.getAid();
                                    if (aid2 == null) {
                                        aid2 = "";
                                    }
                                    list5.add(aid2);
                                    List<String> list6 = arrayList8;
                                    String authorUid2 = aweme2.getAuthorUid();
                                    if (authorUid2 == null) {
                                        authorUid2 = "";
                                    }
                                    list6.add(authorUid2);
                                    List<String> list7 = arrayList10;
                                    String requestId2 = aweme2.getRequestId();
                                    if (requestId2 == null) {
                                        requestId2 = "";
                                    }
                                    list7.add(requestId2);
                                    Set<String> set = linkedHashSet;
                                    String aid3 = listLJIIIIZZ2.get(i4).getSecond().getAid();
                                    if (aid3 == null) {
                                        aid3 = "";
                                    }
                                    set.add(aid3);
                                    Set<String> set2 = linkedHashSet2;
                                    String aid4 = aweme2.getAid();
                                    if (aid4 != null) {
                                        str4 = aid4;
                                    }
                                    set2.add(str4);
                                    return Unit.INSTANCE;
                                }
                            }, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$multipleReplace$replaceAction$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                    num.intValue();
                                    Set<String> set = linkedHashSet;
                                    String aid = aweme2.getAid();
                                    String str4 = "";
                                    if (aid == null) {
                                        aid = "";
                                    }
                                    set.add(aid);
                                    Set<String> set2 = linkedHashSet2;
                                    String aid2 = listLJIIIIZZ2.get(i5).getSecond().getAid();
                                    if (aid2 != null) {
                                        str4 = aid2;
                                    }
                                    set2.add(str4);
                                    return Unit.INSTANCE;
                                }
                            });
                        } else {
                            intRef = intRef2;
                            String aid = aweme2.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            linkedHashSet.add(aid);
                            String aid2 = ((Aweme) ((Pair) arrayList4.get(i3)).getSecond()).getAid();
                            if (aid2 != null) {
                                str3 = aid2;
                            }
                            linkedHashSet2.add(str3);
                        }
                        i3++;
                        intRef2 = intRef;
                    }
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    if (i2 < sortList.size()) {
                        int size3 = sortList.size();
                        while (i2 < size3) {
                            String aid3 = sortList.get(i2).getAid();
                            if (aid3 == null) {
                                aid3 = "";
                            }
                            linkedHashSet.add(aid3);
                            String aid4 = sortList.get(i2).getAid();
                            if (aid4 == null) {
                                aid4 = "";
                            }
                            linkedHashSet3.add(aid4);
                            i2++;
                        }
                    }
                    int i6 = 1;
                    if (z) {
                        Lazy lazy = LiveCachePoolHelper.LIZ;
                        String triggerReason = str;
                        FeedItemList list2 = feedItemList;
                        List<Aweme> data = listV3;
                        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                        Intrinsics.checkNotNullParameter(list2, "list");
                        Intrinsics.checkNotNullParameter(data, "data");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Aweme aweme4 : data) {
                            linkedHashMap.put(String.valueOf(aweme4.getAid()), aweme4);
                        }
                        List<Aweme> items2 = list2.getItems();
                        if (items2 != null) {
                            for (Aweme aweme5 : items2) {
                                linkedHashMap.put(String.valueOf(aweme5.getAid()), aweme5);
                            }
                        }
                        if (LiveCachePoolOpt.LIZIZ().LJIIIIZZ() && LiveCachePoolOpt.LIZIZ().LJIIJJI() == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            linkedHashSet.addAll(linkedHashSet3);
                            Set setSubtract = CollectionsKt___CollectionsKt.subtract(linkedHashSet, linkedHashSet2);
                            ArrayList arrayList11 = new ArrayList();
                            Iterator it4 = setSubtract.iterator();
                            while (it4.hasNext()) {
                                Object obj = linkedHashMap.get(it4.next());
                                if (obj != null) {
                                    arrayList11.add(obj);
                                }
                            }
                            if (!Intrinsics.areEqual(triggerReason, "interval")) {
                                LiveCacheManager.INSTANCE.put(arrayList11, "data_come_from_reflow");
                            }
                        } else {
                            Set setSubtract2 = CollectionsKt___CollectionsKt.subtract(linkedHashSet, linkedHashSet2);
                            long j = 1000;
                            long jLIZJ = list2.getExtra().LIZJ() / j;
                            if (LiveUnreadGenTImeOpt.LIZ()) {
                                Aweme aweme6 = (Aweme) linkedHashMap.get(CollectionsKt___CollectionsKt.firstOrNull(setSubtract2));
                                if (aweme6 != null) {
                                    localCreateTime = aweme6.getLocalCreateTime();
                                } else {
                                    localCreateTime = 0;
                                }
                                jLIZJ = localCreateTime / j;
                            }
                            ArrayList arrayList12 = new ArrayList();
                            Iterator it5 = linkedHashSet3.iterator();
                            while (it5.hasNext()) {
                                Object obj2 = linkedHashMap.get(it5.next());
                                if (obj2 != null) {
                                    arrayList12.add(obj2);
                                }
                            }
                            if (!Intrinsics.areEqual(triggerReason, "interval")) {
                                LiveCacheManager.INSTANCE.put(arrayList12, "data_come_from_unspent");
                                setSubtract2 = CollectionsKt___CollectionsKt.subtract(setSubtract2, linkedHashSet3);
                            }
                            LiveCachePoolHelper.LIZ(jLIZJ, CollectionsKt___CollectionsKt.toList(setSubtract2));
                        }
                    } else {
                        linkedHashSet.addAll(linkedHashSet3);
                        Set setSubtract3 = CollectionsKt___CollectionsKt.subtract(linkedHashSet, linkedHashSet2);
                        if (!setSubtract3.isEmpty()) {
                            try {
                                if (i == 4) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = feedItemList.getExtra().LIZIZ();
                                } else {
                                    long j2 = 1000;
                                    long jLIZJ2 = feedItemList.getExtra().LIZJ() / j2;
                                    if (LiveUnreadGenTImeOpt.LIZ() && (items = feedItemList.getItems()) != null && (aweme = items.get(0)) != null) {
                                        jLIZJ2 = aweme.getLocalCreateTime() / j2;
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("channel_id", 0);
                                    jSONObject.put("req_from", "aweme_video_feed");
                                    jSONObject.put("gen_time", jLIZJ2);
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                }
                                this.this$0.LJI().LJLZ(CollectionsKt___CollectionsKt.joinToString$default(setSubtract3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.LiveFeedHelper$multipleReplace$replaceAction$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                ALog.i("LiveFeedHelper", "sss");
                            }
                        }
                    }
                    if (intRef2.element > 0) {
                        i6 = -1;
                    }
                    LiveFeedHelper liveFeedHelper = this.this$0;
                    int size4 = arrayList3.size();
                    int i7 = size;
                    int i8 = intRef2.element;
                    String str4 = str;
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList9, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String strJoinToString$default4 = CollectionsKt___CollectionsKt.joinToString$default(arrayList10, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String str5 = str2;
                    String strJoinToString$default5 = CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    String strJoinToString$default6 = CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    liveFeedHelper.getClass();
                    LiveFeedHelper.LJIIZILJ(size4, i7, i8, i6, str4, strJoinToString$default, strJoinToString$default2, strJoinToString$default3, strJoinToString$default4, str5, strJoinToString$default5, strJoinToString$default6);
                    return Unit.INSTANCE;
                }
            }, str, listLIZIZ);
            return;
        }
        getClass();
        LJIIZILJ(-1, -1, -1, 3, "", "", "", "", "", "", "", "");
    }

    public static void LJIIZILJ(int i, int i2, int i3, int i4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LiveFeedHelper$reportLog$1(i, i2, i3, i4, str, str2, str3, str4, str5, str6, str7, str8, null), 3, null);
    }
}
