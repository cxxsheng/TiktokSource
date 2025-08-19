package com.ss.android.ugc.aweme.message.redPoint;

import X.AbstractC1861480yQp;
import X.AbstractC1867550yac;
import X.AnonymousClass0356;
import X.AnonymousClass1569;
import X.AnonymousClass1581;
import X.AnonymousClass1582;
import X.AnonymousClass1584;
import X.C037S;
import X.C0G0G;
import X.C0UFR;
import X.C0UOV;
import X.C1008460cEz;
import X.C1295010jhA;
import X.C155900by;
import X.C157A;
import X.C157B;
import X.C157C;
import X.C157H;
import X.C157O;
import X.C157S;
import X.C157W;
import X.C158S;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1849320y7D;
import X.C1857550yKU;
import X.C1858640yMF;
import X.C1866710yZG;
import X.C1867430yaQ;
import X.C1867440yaR;
import X.C20460614v3;
import X.C20461914vG;
import X.C20462114vI;
import X.C205075156g;
import X.C205078156j;
import X.C205081156m;
import X.C205082156n;
import X.C205083156o;
import X.C205084156p;
import X.C205091156w;
import X.C205092156x;
import X.C205096157b;
import X.C205111157q;
import X.C205115157u;
import X.C205137158q;
import X.C216400lj;
import X.C773770UGu;
import X.C789020UqX;
import X.C802302y2;
import X.C970270bFO;
import X.InterfaceC19388710mY;
import X.InterfaceC19439010uf;
import X.InterfaceC20440814rr;
import X.InterfaceC20461314vA;
import X.InterfaceC20462214vJ;
import X.InterfaceC205077156i;
import X.InterfaceC205100157f;
import X.InterfaceC205119157y;
import X.InterfaceC559030LpS;
import Y.ACallableS0S1001100_23;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS56S0201000_41;
import Y.AContinuationS686S0100000_41;
import Y.AObjectS132S0000000_41;
import Y.AObjectS202S0200000_41;
import Y.ARunnableS172S0200000_41;
import Y.ARunnableS377S0100000_41;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.experiment.AwemenoticeDecoupleExp;
import com.ss.android.ugc.aweme.experiment.SocialCountRequestTimeLimitSettings;
import com.ss.android.ugc.aweme.follow.util.FollowFeedLogHelperImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.message.api.NotificationApi;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.NoticeCountMobHelper;
import com.ss.android.ugc.aweme.notice.api.LiveInnerPushManager;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeAbTestManager;
import com.ss.android.ugc.aweme.notification.ab.ShopNoticeSetting;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.notification.sidebar.SceneNoticeCount;
import com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class RedPointManager implements InterfaceC20440814rr, WeakHandler.IHandler, InterfaceC205100157f, InterfaceC19388710mY {
    public static volatile long v;
    public static volatile long w;
    public boolean a;
    public long b;
    public long c;
    public final Keva e;
    public volatile WeakHandler f;
    public PthreadHandlerThreadV2 g;
    public NotificationApi i;
    public final int j;
    public int k;
    public final NoticeRedPointProcessor l;

    /* renamed from: m, reason: collision with root package name */
    public final C773770UGu f11239m;
    public final C205111157q n;
    public boolean o;
    public final AtomicInteger p;
    public final AtomicInteger q;
    public int r;
    public final Keva s;

    /* renamed from: t, reason: collision with root package name */
    public static volatile long f11238t = System.currentTimeMillis();
    public static volatile long u = System.currentTimeMillis();
    public static volatile long x = System.currentTimeMillis();
    public static final RedPointManager y = new RedPointManager();
    public static boolean z = true;
    public final SparseArray<InterfaceC205119157y> d = new SparseArray<>();
    public final Object h = new Object();

    public static String LJIIJ(int i) {
        if (i == 1) {
            return "cold_launch";
        }
        if (i == 2 || i == 3) {
            return "long_link";
        }
        if (i == 4) {
            return "android_refresh";
        }
        if (i == 5) {
            return "hot_launch";
        }
        if (i == 16) {
            return "familiar_apply_friend";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
                return "long_link";
            case 10:
                return "leave_familiar_tab_X_mins";
            default:
                switch (i) {
                    case 19:
                        return "top_familiar_tab_mistake_enter";
                    case 20:
                        return "publish_landing_no_action";
                    case 21:
                        return "push_no_action";
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        return "long_link";
                    default:
                        return "other";
                }
        }
    }

    public static boolean LJIJ(int i) {
        return i == 2 || i == 3 || i == 9 || i == 7;
    }

    /* renamed from: com.ss.android.ugc.aweme.message.redPoint.RedPointManager$7, reason: invalid class name */
    /* loaded from: classes13.dex */
    public class AnonymousClass7 extends BDNetworkTagContextProviderAdapter {
        public final HashMap<String, Object> LIZ = new HashMap<>();
        public final /* synthetic */ int LIZIZ;

        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final Map<String, Object> extra() {
            return this.LIZ;
        }

        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final int triggerType() {
            RedPointManager redPointManager = RedPointManager.this;
            int i = this.LIZIZ;
            redPointManager.getClass();
            if (i != 1 && i != 5) {
                return 1;
            }
            return 0;
        }

        public AnonymousClass7(int i) {
            this.LIZIZ = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v111, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v91, types: [T, kotlin.Unit] */
    public final void LJIL(InterfaceC20462214vJ interfaceC20462214vJ) {
        ArrayList arrayList;
        Long longOrNull;
        Object next;
        Integer numValueOf;
        List<SceneNoticeCount> list;
        int i;
        int i2;
        if (interfaceC20462214vJ instanceof C157C) {
            RedPointManager redPointManager = this;
            if (AwemenoticeDecoupleExp.LIZ()) {
                final C205111157q c205111157q = redPointManager.n;
                C157C message = (C157C) interfaceC20462214vJ;
                c205111157q.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                if (message instanceof C157B) {
                    C157B c157b = (C157B) message;
                    NoticeCountMobHelper.LIZ(c157b);
                    int iLJII = c157b.LJII();
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJIL(c157b.LJII(), "link_type");
                    C1866710yZG.LJFF("receive_long_link", c1849320y7D.builder());
                    c205111157q.LIZ.onRedPointEvent(c157b);
                    if (iLJII != 11) {
                        Iterator it = C205078156j.LIZ().entrySet().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC205077156i) ((Map.Entry) it.next()).getValue()).LLLIIII(c157b);
                        }
                        if (iLJII != 5) {
                            IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("not for notice:");
                            sb.append(iLJII);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                            C205092156x.LIZIZ("error_group");
                        } else if (c157b.LJIILLIIL) {
                            IMLog2.LJIIJ(IMModuleTag.UNREAD, "not for notice: backup", null);
                            C205092156x.LIZIZ("backup");
                        } else {
                            long j = c157b.LJIIZILJ;
                            if (c205111157q.LIZIZ > j) {
                                IMModuleTag iMModuleTag2 = IMModuleTag.UNREAD;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("lastPushTime:");
                                sb2.append(c205111157q.LIZIZ);
                                sb2.append(",pushTime:");
                                sb2.append(j);
                                sb2.append(",reject");
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                C205092156x.LIZIZ("push_time");
                            } else {
                                c205111157q.LIZIZ = j;
                                Collection arrayList2 = c157b.LJIJ;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.addAll(arrayList2);
                                List<SceneNoticeCount> list2 = c157b.LJIJI;
                                C037S c037s = c157b.LJIJJ;
                                if (arrayList3.isEmpty()) {
                                    IMModuleTag iMModuleTag3 = IMModuleTag.UNREAD;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("noticeCountRsp empty:");
                                    sb3.append(arrayList3);
                                    sb3.append(",reject");
                                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                                    IMLog2.LJIIJ(IMModuleTag.UNREAD, "not for notice: no count info", null);
                                    C205092156x.LIZIZ("no_count");
                                } else {
                                    c205111157q.LIZ.LIZ(arrayList3, list2, c037s);
                                    Iterator it2 = C205078156j.LIZ().entrySet().iterator();
                                    while (it2.hasNext()) {
                                        ((InterfaceC205077156i) ((Map.Entry) it2.next()).getValue()).LLLFFI(c157b);
                                    }
                                    if (!c205111157q.LIZ.LIZJ()) {
                                        IMLog2.LJIIJ(IMModuleTag.UNREAD, "redPointManager checkMessagePage not Live，so just return true", null);
                                        return;
                                    } else if (C20462114vI.LIZ(c157b)) {
                                        return;
                                    }
                                }
                            }
                        }
                        AnonymousClass1582.LIZ++;
                        int i3 = AnonymousClass1582.LIZ;
                        C205075156g.LJ(i3);
                        RedPointManager redPointManager2 = y;
                        String strLIZIZ = c157b.LIZIZ();
                        redPointManager2.getClass();
                        final int iLJII2 = LJII(iLJII, strLIZIZ);
                        IMModuleTag iMModuleTag4 = IMModuleTag.UNREAD;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("get WS msg, group: ");
                        sb4.append(iLJII);
                        sb4.append(", source = ");
                        sb4.append(iLJII2);
                        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                        Iterator it3 = C205078156j.LIZ().entrySet().iterator();
                        while (it3.hasNext()) {
                            if (!((InterfaceC205077156i) ((Map.Entry) it3.next()).getValue()).LLLIIIIL(iLJII2, c157b)) {
                                return;
                            }
                        }
                        if (iLJII == 5) {
                            y.LJJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.message.redPoint.RedPointManagerHelper$onMessage$1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    C205111157q c205111157q2 = c205111157q;
                                    int i4 = iLJII2;
                                    c205111157q2.getClass();
                                    if (i4 != 1 && i4 != 5) {
                                        return 1;
                                    }
                                    return 0;
                                }
                            }, false, iLJII2, i3, c157b.LJJ);
                        }
                        Iterator it4 = C205078156j.LIZ().entrySet().iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC205077156i) ((Map.Entry) it4.next()).getValue()).LLLF(iLJII2, c157b);
                        }
                        if (iLJII == 70) {
                            String pushType = c157b.LJIIIZ();
                            Intrinsics.checkNotNull(pushType);
                            LiveInnerPushManager liveInnerPushManager = LiveInnerPushManager.LIZ;
                            Intrinsics.checkNotNullParameter(pushType, "pushType");
                            LiveInnerPushManager.LIZ.getClass();
                            LiveInnerPushManager.LIZ().showReservationLivePush(pushType);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (interfaceC20462214vJ instanceof C157B) {
                C157B c157b2 = (C157B) interfaceC20462214vJ;
                NoticeCountMobHelper.LIZ(c157b2);
                int iLJII3 = c157b2.LJII();
                if (iLJII3 == 50) {
                    PlatformAbility.LIZIZ.getLegacy().LJJIIZI();
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LJIL(c157b2.LJII(), "link_type");
                C1866710yZG.LJFF("receive_long_link", c1849320y7D2.builder());
                redPointManager.onRedPointEvent(c157b2);
                if (iLJII3 == 11) {
                    return;
                }
                C773770UGu c773770UGu = redPointManager.f11239m;
                c773770UGu.getClass();
                JSONObject jSONObject = new JSONObject();
                List<NoticeCount> list3 = c157b2.LJIJ;
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj : list3) {
                        if (PlatformAbility.LIZIZ.getSocialNotice().LJLLL().contains(Integer.valueOf(((NoticeCount) obj).getGroup()))) {
                            arrayList4.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        NoticeCount noticeCount = (NoticeCount) it5.next();
                        arrayList.add(new C802302y2(noticeCount.getGroup(), noticeCount.getCount(), noticeCount.getInteractiveShowType()));
                    }
                } else {
                    arrayList = null;
                }
                try {
                    jSONObject.put("need_back_up", c157b2.LJIILLIIL);
                    if (arrayList != null) {
                        jSONObject.put("count_info", arrayList);
                    }
                    jSONObject.put("enable_interactive_group_update_optimise", true);
                    jSONObject.put("enable_notice_count_optimise", true);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.red1.not15", "lint9grrec3loncon12ms", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1866710yZG.LJI("interactive_group_received_long_connection_msg", jSONObject);
                IMModuleTag iMModuleTag5 = IMModuleTag.UNREAD;
                IMLog2.LJIIJ(iMModuleTag5, "interactive_group_update need back up", MapsKt__MapsKt.mapOf(TuplesKt.to("backUp", Boolean.valueOf(c157b2.LJIILLIIL)), TuplesKt.to("countInfoList", arrayList)));
                if (iLJII3 != 5) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("not for notice:");
                    sb5.append(iLJII3);
                    IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
                    C205092156x.LIZIZ("error_group");
                } else if (c157b2.LJIILLIIL) {
                    IMLog2.LJIIJ(iMModuleTag5, "not for notice: backup", null);
                    C205092156x.LIZIZ("backup");
                } else {
                    long j2 = c157b2.LJIIZILJ;
                    if (c773770UGu.LIZIZ > j2) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("lastPushTime:");
                        sb6.append(c773770UGu.LIZIZ);
                        sb6.append(",pushTime:");
                        sb6.append(j2);
                        sb6.append(",reject");
                        IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb6), null);
                        C205092156x.LIZIZ("push_time");
                    } else {
                        c773770UGu.LIZIZ = j2;
                        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
                        AnonymousClass1584.LJI(c157b2.LJIJI, c157b2.LJIJJ, -1);
                        List arrayList5 = c157b2.LJIJ;
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.addAll(arrayList5);
                        List<SceneNoticeCount> list4 = c157b2.LJIJI;
                        C037S c037s2 = c157b2.LJIJJ;
                        if (arrayList6.isEmpty()) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("noticeCountRsp empty:");
                            sb7.append(arrayList6);
                            sb7.append(",reject");
                            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb7), null);
                            IMLog2.LJIIJ(iMModuleTag5, "not for notice: no count info", null);
                            C205092156x.LIZIZ("no_count");
                        } else {
                            c773770UGu.LIZ.LIZ(arrayList6, list4, c037s2);
                            if (SideBarNoticeExperiment.LIZ() && (list = c157b2.LJIJI) != null) {
                                Intrinsics.checkNotNull(list);
                                arrayList5.addAll(AnonymousClass1584.LIZJ(list));
                            }
                            if (c157b2.LJIJJLI == 1) {
                                EventBusWrapper.post(new C205081156m());
                                IMLog2.LJIIJ(iMModuleTag5, "post clear=1 event", null);
                            } else {
                                if (c157b2.LJIJI != null && (!r0.isEmpty())) {
                                    EventBusWrapper.post(new C205083156o());
                                }
                            }
                            PlatformAbility.LIZIZ.getSocialNotice().LJII(c157b2);
                            if (!c773770UGu.LIZ.LIZJ()) {
                                IMLog2.LJIIJ(iMModuleTag5, "redPointManager checkMessagePage not Live，so just return true", null);
                                return;
                            }
                            Iterable arrayList7 = c157b2.LJIL;
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("countMessage.pushNoticeMessages info: ");
                            sb8.append(arrayList7);
                            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb8), null);
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj2 : arrayList7) {
                                if (((C20461914vG) obj2).LJIIJ()) {
                                    arrayList8.add(obj2);
                                }
                            }
                            Iterator it6 = arrayList8.iterator();
                            while (it6.hasNext()) {
                                List<Integer> listLIZLLL = ((C20461914vG) it6.next()).LIZLLL();
                                if (listLIZLLL == null || listLIZLLL.size() != 1) {
                                    IMModuleTag iMModuleTag6 = IMModuleTag.UNREAD;
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("officialNoticeMessageList meet unexpected data:");
                                    sb9.append(arrayList8);
                                    IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb9), null);
                                    C205092156x.LIZIZ("size");
                                } else {
                                    int iIntValue = listLIZLLL.get(0).intValue();
                                    InterfaceC20461314vA noticeService = IMInternalProxy.get().getNoticeService();
                                    String strLJJJLL = AbstractC1867550yac.LJJJLL(iIntValue);
                                    Intrinsics.checkNotNullExpressionValue(strLJJJLL, "generateSessionId(...)");
                                    AbstractC1861480yQp abstractC1861480yQpLJ = noticeService.LJ(strLJJJLL);
                                    if (abstractC1861480yQpLJ == null || !(abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                                        IMModuleTag iMModuleTag7 = IMModuleTag.UNREAD;
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("officialNoticeMessageList noticeSession not get:");
                                        sb10.append(abstractC1861480yQpLJ);
                                        IMLog2.LJIIJ(iMModuleTag7, StringBuilderCache.release(sb10), null);
                                        SparseArray<InterfaceC205119157y> sparseArray = y.d;
                                        if (sparseArray != null && sparseArray.get(4) != null && SideBarNoticeExperiment.LIZ()) {
                                            EventBusWrapper.post(new C205082156n());
                                        }
                                        C205092156x.LIZIZ("no_session");
                                    }
                                }
                            }
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = Boolean.FALSE;
                            }
                            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
                            Iterator it7 = arrayList8.iterator();
                            while (it7.hasNext()) {
                                C20461914vG c20461914vG = (C20461914vG) it7.next();
                                List<Integer> listLIZLLL2 = c20461914vG.LIZLLL();
                                Intrinsics.checkNotNull(listLIZLLL2);
                                int iIntValue2 = listLIZLLL2.get(0).intValue();
                                Iterator it8 = arrayList5.iterator();
                                while (true) {
                                    if (it8.hasNext()) {
                                        next = it8.next();
                                        if (((NoticeCount) next).getGroup() == iIntValue2) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                NoticeCount noticeCount2 = (NoticeCount) next;
                                if (noticeCount2 == null) {
                                    numValueOf = null;
                                } else {
                                    y.l.LJII(noticeCount2);
                                    numValueOf = Integer.valueOf(C205091156w.LIZIZ(noticeCount2, null));
                                }
                                int i4 = AnonymousClass0356.LIZ;
                                if (iIntValue2 == i4 && IMInternalProxy.get().getB2CService().LIZJ()) {
                                    EventBusWrapper.post(new C205084156p(i4));
                                } else if (ShopNoticeSetting.LIZ() && iIntValue2 == 59) {
                                    EventBusWrapper.post(new C205084156p(59));
                                } else if (zBooleanValue && iIntValue2 == 822) {
                                    EventBusWrapper.post(new C205084156p(822));
                                } else {
                                    BaseNotice baseNotice = new BaseNotice();
                                    baseNotice.setGeneralNoticeStruct(new C205137158q(c20461914vG.LJIIIZ(), null, null, c20461914vG.LJ(), null, null, c20461914vG.LJII(), null, null, null, 0, null, null, null, null, null, null, null));
                                    baseNotice.setNid(c20461914vG.LJFF());
                                    baseNotice.setCreateTime(c20461914vG.LIZJ());
                                    AnonymousClass1569.LIZJ(baseNotice, iIntValue2, numValueOf, null);
                                }
                            }
                            C20460614v3.LJI(arrayList8);
                            int i5 = c157b2.LJJ;
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj3 : arrayList7) {
                                if (!((C20461914vG) obj3).LJIIJ()) {
                                    arrayList9.add(obj3);
                                }
                            }
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            if (platformAbility.getSocialNotice().LJLJLLL()) {
                                IMLog2.LJIIJ(IMModuleTag.UNREAD, "officialNoticeMessageList no need to process detail", null);
                                return;
                            }
                            boolean zIsEmpty = arrayList9.isEmpty();
                            if (zIsEmpty) {
                                IMModuleTag iMModuleTag8 = IMModuleTag.UNREAD;
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("officialNoticeMessageList  ,listIsNullOrEmpty:");
                                sb11.append(zIsEmpty);
                                IMLog2.LJIIJ(iMModuleTag8, StringBuilderCache.release(sb11), null);
                                return;
                            }
                            ArrayList arrayList10 = new ArrayList();
                            if (!platformAbility.getSocialNotice().LIZIZ()) {
                                arrayList10.add(Integer.valueOf(platformAbility.getSocialNotice().LJJJLL()));
                            }
                            arrayList10.add(Integer.valueOf(platformAbility.getSocialNotice().LJJIIJZLJL()));
                            if (platformAbility.getSocialNotice().LJJJJLL()) {
                                arrayList10.add(Integer.valueOf(platformAbility.getSocialNotice().LJJJZ()));
                            }
                            CallScope callScope2 = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope2.getHasMatched()) {
                                callScope2.getCallResult().value = Unit.INSTANCE;
                            }
                            callScope2.getCallResult();
                            if (i5 != 0) {
                                EventBusWrapper.post(new AnonymousClass1581());
                                return;
                            }
                            ArrayList arrayList11 = new ArrayList();
                            Iterator it9 = arrayList9.iterator();
                            while (it9.hasNext()) {
                                C20461914vG c20461914vG2 = (C20461914vG) it9.next();
                                List<Integer> listLIZLLL3 = c20461914vG2.LIZLLL();
                                if (listLIZLLL3 != null) {
                                    String strLJFF = c20461914vG2.LJFF();
                                    Iterator it10 = arrayList10.iterator();
                                    while (true) {
                                        if (it10.hasNext()) {
                                            int iIntValue3 = ((Number) it10.next()).intValue();
                                            if (listLIZLLL3.contains(Integer.valueOf(iIntValue3))) {
                                                Pair pair = TuplesKt.to(strLJFF, new C0G0G((strLJFF == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF)) == null) ? 0L : longOrNull.longValue(), 0, Integer.valueOf(iIntValue3)));
                                                if (pair != null) {
                                                    arrayList11.add(pair);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            Map map = MapsKt__MapsKt.toMap(arrayList11);
                            List noticeIdList = CollectionsKt___CollectionsKt.toList(map.values());
                            if (noticeIdList == null || noticeIdList.isEmpty()) {
                                IMModuleTag iMModuleTag9 = IMModuleTag.UNREAD;
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append("officialNoticeMessageList no group match,raw data :");
                                sb12.append(arrayList9);
                                IMLog2.LJIIJ(iMModuleTag9, StringBuilderCache.release(sb12), null);
                                return;
                            }
                            IMModuleTag iMModuleTag10 = IMModuleTag.UNREAD;
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("start to get detail api :");
                            sb13.append(map);
                            IMLog2.LJIIJ(iMModuleTag10, StringBuilderCache.release(sb13), null);
                            Intrinsics.checkNotNullParameter(noticeIdList, "noticeIdList");
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                ArrayList arrayList12 = new ArrayList();
                                Iterator it11 = noticeIdList.iterator();
                                while (it11.hasNext()) {
                                    Integer num = ((C0G0G) it11.next()).LIZJ;
                                    if (num != null) {
                                        arrayList12.add(num);
                                    }
                                }
                                jSONObject2.put("notice_id_list", arrayList12);
                                jSONObject2.put("enable_interactive_group_update_optimise", true);
                                jSONObject2.put("enable_notice_count_optimise", true);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mes.red1.not15", "lint9grredet", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            C1866710yZG.LJI("interactive_group_request_detail", jSONObject2);
                            IMModuleTag iMModuleTag11 = IMModuleTag.UNREAD;
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("notice detail id list ");
                            sb14.append(noticeIdList);
                            IMLog2.LJIIJ(iMModuleTag11, StringBuilderCache.release(sb14), null);
                            C158S.LIZJ(noticeIdList).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS514S0200000_41(map, (Map<String, C0G0G>) c773770UGu, (C773770UGu) 8), 178), new AConsumerS106S0100000_19(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.message.redPoint.NoticePushHandler$processInteractiveNoticeMessage$3
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                    Throwable th2 = th;
                                    IMModuleTag iMModuleTag12 = IMModuleTag.UNREAD;
                                    StringBuilder sb15 = StringBuilderCache.get();
                                    sb15.append("notice/detail fetch fail, some exception happen ");
                                    sb15.append(th2.getMessage());
                                    IMLog2.LIZJ(iMModuleTag12, StringBuilderCache.release(sb15));
                                    CrashlyticsWrapper.logException(th2);
                                    return Unit.INSTANCE;
                                }
                            }, 178));
                            return;
                        }
                    }
                }
                AnonymousClass1582.LIZ++;
                int i6 = AnonymousClass1582.LIZ;
                C205075156g.LJ(i6);
                final int iLJII4 = LJII(c157b2.LJII(), c157b2.LIZIZ());
                HashMap map2 = new HashMap();
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append(iLJII4);
                sb15.append("");
                map2.put("source", StringBuilderCache.release(sb15));
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(iLJII3);
                sb16.append("");
                map2.put("group", StringBuilderCache.release(sb16));
                IMModuleTag iMModuleTag12 = IMModuleTag.UNREAD;
                IMLog2.LJIIJ(iMModuleTag12, "RedPointManager_onMessage get WS msg", map2);
                if (!PlatformAbility.LIZIZ.getFollowFeed().LJJ() || iLJII4 != 3) {
                    if (iLJII3 == 5) {
                        i = 50;
                        iLJII3 = 5;
                        redPointManager = redPointManager;
                        redPointManager.LJJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.message.redPoint.RedPointManager.6
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                RedPointManager redPointManager3 = RedPointManager.this;
                                int i7 = iLJII4;
                                redPointManager3.getClass();
                                if (i7 != 1 && i7 != 5) {
                                    return 1;
                                }
                                return 0;
                            }
                        }, false, iLJII4, i6, c157b2.LJJ);
                    } else {
                        i = 50;
                    }
                    AnonymousClass7 anonymousClass7 = redPointManager.new AnonymousClass7(iLJII4);
                    if (c157b2.LJIIJ() != null) {
                        anonymousClass7.LIZ.put("socket_extra", c157b2.LJIIJ());
                    }
                    if (c157b2.LIZIZ() != null) {
                        anonymousClass7.LIZ.put("feed_source_type", c157b2.LIZIZ());
                    }
                    int i7 = C1295010jhA.LIZ;
                    if (i7 == 1) {
                        if (!C216400lj.LIZ || c157b2.LJFF()) {
                            HashMap map3 = new HashMap();
                            StringBuilder sb17 = StringBuilderCache.get();
                            sb17.append(c157b2.LJII());
                            sb17.append("");
                            map3.put("group", StringBuilderCache.release(sb17));
                            StringBuilder sb18 = StringBuilderCache.get();
                            sb18.append(iLJII4);
                            sb18.append("");
                            map3.put("source", StringBuilderCache.release(sb18));
                            IMLog2.LJIIJ(iMModuleTag12, "RedPointManager_onMessage need request api", map3);
                            redPointManager.LJJII(anonymousClass7, false, iLJII4);
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D3.LJIL(i2, "is_block");
                        C1866710yZG.LJFF("request_social_count", c1849320y7D3.builder());
                    } else if (i7 == 2 && (iLJII3 == i || iLJII3 == 51)) {
                        redPointManager.LJJII(anonymousClass7, false, iLJII4);
                    }
                    FollowFeedLogHelper followFeedLogHelperLJIIIIZZ = FollowFeedLogHelperImpl.LJIIIIZZ();
                    followFeedLogHelperLJIIIIZZ.LJI(c157b2.LIZ());
                    followFeedLogHelperLJIIIIZZ.LIZ(c157b2.LIZLLL());
                    if (iLJII3 == 70) {
                        String pushType2 = c157b2.LJIIIZ();
                        LiveInnerPushManager liveInnerPushManager2 = LiveInnerPushManager.LIZ;
                        Intrinsics.checkNotNullParameter(pushType2, "pushType");
                        LiveInnerPushManager.LIZ.getClass();
                        LiveInnerPushManager.LIZ().showReservationLivePush(pushType2);
                        return;
                    }
                    if (iLJII3 == i) {
                        EventBusWrapper.post(new C0UOV(c157b2));
                        return;
                    }
                    return;
                }
                IMLog2.LJIIJ(iMModuleTag12, "RedPointManager_onMessage zhaohang.zoro, 来自发文长链，直接不请求接口了", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e4  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(final android.os.Message r33) {
        /*
            Method dump skipped, instructions count: 2861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message.redPoint.RedPointManager.handleMsg(android.os.Message):void");
    }

    @Override // X.InterfaceC205100157f
    public final boolean LIZJ() {
        if (this.d.get(2) == null && this.d.get(3) == null && this.d.get(4) == null) {
            return false;
        }
        return true;
    }

    public final NotificationApi LJIIIIZZ() {
        if (this.i == null) {
            this.i = (NotificationApi) PlatformAbility.LIZIZ.getNetwork().LIZ(NotificationApi.class, "https://aweme.snssdk.com");
        }
        return this.i;
    }

    public final void LJJIFFI() {
        if (C1857550yKU.LIZJ() && !TextUtils.isEmpty(C1857550yKU.LIZIZ())) {
            LJJ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.message.redPoint.RedPointManager.3
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }, true, 5);
        }
    }

    public final Handler LJI() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        if (this.f == null) {
            synchronized (this.h) {
                if (this.f == null) {
                    if (PlatformAbility.LIZIZ.getPerfOpt().LJIIJ()) {
                        looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = this.g.getLooper();
                    } else {
                        looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    }
                    WeakHandler weakHandler = new WeakHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, this);
                    QmiHandler.setName2(weakHandler, "RedPointManager_getHandler_mHandler");
                    this.f = weakHandler;
                }
            }
        }
        return this.f;
    }

    public RedPointManager() {
        int i;
        if (C1295010jhA.LIZ()) {
            i = 2;
        } else {
            i = 1;
        }
        this.j = i;
        this.k = 0;
        NoticeRedPointProcessor noticeRedPointProcessor = new NoticeRedPointProcessor();
        this.l = noticeRedPointProcessor;
        this.f11239m = new C773770UGu(this);
        this.n = new C205111157q(this);
        this.o = false;
        this.p = new AtomicInteger(0);
        this.q = new AtomicInteger(0);
        this.r = 0;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        this.s = repo;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(C1740710vI2.LIZJ(), "red-point-cache", 0);
        this.e = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp;
        ((HashSet) C789020UqX.LIZIZ.LIZ).add(new C0UFR() { // from class: X.157o
            public static final SparseArray<Class> LIZ;

            static {
                SparseArray<Class> sparseArray = new SparseArray<>();
                LIZ = sparseArray;
                sparseArray.put(1, C157B.class);
            }

            @Override // X.C0UFR
            public final Class getClassByMethod(int i2) {
                return LIZ.get(i2);
            }
        });
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFrontier().LIZJ(MessageType.NOTICE, this);
        platformAbility.getAccount().LIZLLL(this);
        if (this.g == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("RedPointManager");
            this.g = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (!SideBarNoticeExperiment.LIZ()) {
            LJIJI();
        }
        if (C1867430yaQ.LIZ()) {
            this.r = repo.getInt("im_msg_tab_unread_count", 0);
        }
        if (C1867440yaR.LIZ()) {
            IMKevaConfig.Companion.getClass();
            Map<Integer, Integer> notificationTabUnreadCountMap = C1750190vXK.LIZ().getNotificationTabUnreadCountMap();
            if (notificationTabUnreadCountMap != null) {
                noticeRedPointProcessor.LIZLLL.clear();
                if (!notificationTabUnreadCountMap.isEmpty()) {
                    noticeRedPointProcessor.LIZLLL.putAll(notificationTabUnreadCountMap);
                }
            }
            List<Integer> notificationTabDowngradeList = C1750190vXK.LIZ().getNotificationTabDowngradeList();
            if (notificationTabDowngradeList != null) {
                noticeRedPointProcessor.LJFF.clear();
                if (!notificationTabDowngradeList.isEmpty()) {
                    noticeRedPointProcessor.LJFF.addAll(notificationTabDowngradeList);
                }
            }
            int i2 = this.r;
            if (AwemeNoticeIssueFixSetting.LIZ()) {
                int msgTabUnreadOnShow = C1750190vXK.LIZ().getMsgTabUnreadOnShow();
                noticeRedPointProcessor.LJI.set(msgTabUnreadOnShow >= 0 ? msgTabUnreadOnShow : i2);
            }
        }
        noticeRedPointProcessor.LIZJ.LIZIZ(102, kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getInt(LJIILIIL(102), 1));
        C157O c157oLJ = C157O.LJ();
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = noticeRedPointProcessor.LIZJ.LIZ;
        if (c157oLJ.a) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "oppo_red_point_managerload from catch", null);
            c157oLJ.c = new ConcurrentHashMap<>(concurrentHashMap);
            platformAbility.getPerfOpt().LJII(new ARunnableS377S0100000_41(c157oLJ, 5));
        }
        platformAbility.getProfile().LIZLLL();
        AwemePaasTargetUtilsKt.call(new AObjectS132S0000000_41(4));
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPointManager_init end cost:");
        sb.append(jUptimeMillis2 - jUptimeMillis);
        sb.append("ms");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LJIJI() {
        int iLJIIL;
        int i;
        int i2;
        if (this.q.get() > 0) {
            return;
        }
        this.q.set(1);
        Set<Integer> setLJIJ = null;
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_loadCountArrayFromSP start", null);
        if (IMOptSubThreadExperiment.optRedPointInit()) {
            setLJIJ = PlatformAbility.LIZIZ.getSocialNotice().LJIJ();
        }
        Map<String, ?> all = this.e.getAll();
        for (String str : all.keySet()) {
            if (str != null && str.startsWith("unread_") && (iLJIIL = LJIIL(str, all)) > 0) {
                try {
                    i = Integer.parseInt(str.split("_")[r1.length - 1]);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.red1.red5", "gtyfk", "java/lang/Exception", ProfileManager.VERSION);
                    i = 0;
                }
                int iLJIIL2 = LJIIL(LJIILJJIL(i), all);
                int iLJIIL3 = LJIIL(LJ(i), all);
                if (!IMOptSubThreadExperiment.optRedPointInit() ? PlatformAbility.LIZIZ.getSocialNotice().LJIJ().contains(Integer.valueOf(i)) : !(setLJIJ == null || !setLJIJ.contains(Integer.valueOf(i)))) {
                    i2 = 0;
                } else {
                    i2 = iLJIIL2;
                    iLJIIL2 = 0;
                }
                this.l.LJII(new NoticeCount(iLJIIL, i, 0, null, i2, null, iLJIIL2, 0, iLJIIL3));
                if (!NoticeHideManager.LIZJ(i, false) && (i != 99 ? (!SideBarNoticeExperiment.LIZ()) || ((i > 99000 && i < 99999) || (setLJIJ != null && setLJIJ.contains(Integer.valueOf(i)))) : (!C1867440yaR.LIZ())) && this.l.LIZJ.LIZ(i) == null) {
                    this.l.LIZJ.LIZIZ(i, iLJIIL);
                    HashMap map = new HashMap();
                    map.put("group", Integer.valueOf(i));
                    map.put("count", Integer.valueOf(iLJIIL));
                    IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_loadCountArrayFromSP set unread", map);
                }
                C205115157u.LIZ.put(Integer.valueOf(i), Integer.valueOf(iLJIIL3));
            }
        }
        if (ABMessageTabUnreadOptExpr2.LIZ().LIZ()) {
            IMKevaConfig.Companion.getClass();
            List<Integer> notificationTabIMGroupList = C1750190vXK.LIZ().getNotificationTabIMGroupList();
            if (notificationTabIMGroupList != null && !notificationTabIMGroupList.isEmpty()) {
                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RedPointManager_loadCountArrayFromSP set im group");
                sb.append(notificationTabIMGroupList.toString());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                this.l.LJIIIZ(notificationTabIMGroupList);
            }
        }
        this.q.set(2);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_loadCountArrayFromSP finish", null);
        Task.delay(PageSessionHandleDelay.DEFAULT).continueWith(new AContinuationS686S0100000_41(this, 0));
    }

    public static String LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dotcount_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LJIILIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unread_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LJIILJJIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_type_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final int LJIIIZ(int i) {
        Integer numLIZ = this.l.LIZJ.LIZ(i);
        if (numLIZ == null) {
            return 0;
        }
        return numLIZ.intValue();
    }

    public static String LJFF(Exception exc) {
        if (exc == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(exc.getMessage());
            sb.append("|");
            sb.append(exc.toString());
            sb.append("|");
            sb.append(exc.getClass().getCanonicalName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.red1.red5", "gexcme", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return sb.toString();
    }

    public final void LJIILLIIL(Message message) {
        ConcurrentHashSet concurrentHashSet;
        if (message.what != 1) {
            return;
        }
        int i = this.k + 1;
        this.k = i;
        if (this.j == i) {
            C157W familiarTab = PlatformAbility.LIZIZ.getFamiliarTab();
            C157S c157sLIZIZ = this.l.LIZIZ(53);
            if (c157sLIZIZ != null) {
                concurrentHashSet = new ConcurrentHashSet();
                concurrentHashSet.addAll(c157sLIZIZ.LIZJ);
            } else {
                concurrentHashSet = null;
            }
            familiarTab.LJIILLIIL(concurrentHashSet);
        }
    }

    public final boolean LJIIZILJ(int i) {
        if (i == 11) {
            int iLJIIIZ = LJIIIZ(i);
            C157A.LIZ(i, iLJIIIZ, null);
            if (iLJIIIZ > 0) {
                int iLJIIIZ2 = LJIIIZ(998);
                C157A.LIZ(998, iLJIIIZ2, null);
                if (iLJIIIZ2 > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        int iLJIIIZ3 = LJIIIZ(i);
        C157A.LIZ(i, iLJIIIZ3, null);
        if (iLJIIIZ3 > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC205100157f
    public void onRedPointEvent(C157B c157b) {
        if (c157b == null) {
            return;
        }
        if (c157b.LJII() == 11) {
            LJJIIJZLJL(c157b.LJII(), c157b.LJI(), true);
        }
        InterfaceC205119157y interfaceC205119157y = this.d.get(2);
        if (interfaceC205119157y != null) {
            interfaceC205119157y.LIZ(c157b);
        }
    }

    public final Map<Integer, Integer> LJIIJJI(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        if (!C1867430yaQ.LIZ()) {
            int iLIZJ = this.l.LIZJ();
            HashMap map = new HashMap();
            map.put("count", Integer.valueOf(iLIZJ));
            map.put("from", str);
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_getNoticeUnReadMap", map);
            C970270bFO.LIZ(this.r, System.currentTimeMillis() - jCurrentTimeMillis, str);
            NoticeRedPointProcessor noticeRedPointProcessor = this.l;
            if (this.q.get() != 2) {
                z2 = false;
            }
            return noticeRedPointProcessor.LIZLLL(z2);
        }
        C970270bFO.LIZ(this.r, System.currentTimeMillis() - jCurrentTimeMillis, str);
        NoticeRedPointProcessor noticeRedPointProcessor2 = this.l;
        if (this.q.get() != 2) {
            z2 = false;
        }
        return noticeRedPointProcessor2.LIZLLL(z2);
    }

    public static void LJIJJ(Exception exc) throws JSONException {
        if (exc == null) {
            return;
        }
        StackTraceElement[] stackTrace = exc.getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (stackTrace != null) {
            for (int i = 0; i < stackTrace.length; i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                sb.append(stackTrace[i].getClassName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTrace[i].getMethodName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTrace[i].getLineNumber());
            }
        }
        if (sb.length() > 1000) {
            sb.substring(0, 999);
        }
        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
        c205096157b.LJJIIZ("error", exc.toString());
        c205096157b.LJJIIZ("error_stack", sb.toString());
        JSONObject jSONObjectLJJIIZI = c205096157b.LJJIIZI();
        if (jSONObjectLJJIIZI == null) {
            jSONObjectLJJIIZI = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty("")) {
                jSONObjectLJJIIZI.put("service", "");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.red1.red5", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog("notice_count_monitor", jSONObjectLJJIIZI);
    }

    public final void LIZIZ(String from) {
        if (!C1867430yaQ.LIZ()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iLIZJ = this.l.LIZJ();
        this.r = iLIZJ;
        this.s.storeInt("im_msg_tab_unread_count", iLIZJ);
        if (C1867440yaR.LIZ()) {
            NoticeRedPointProcessor noticeRedPointProcessor = this.l;
            noticeRedPointProcessor.getClass();
            try {
                ConcurrentHashMap<Integer, Integer> countMap = noticeRedPointProcessor.LIZLLL;
                Intrinsics.checkNotNullParameter(countMap, "countMap");
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setNotificationTabUnreadCountMap(countMap);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mes.red1.not22", "ukeinusear", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "NoticeRedPointProcessor_updateKevaInUseArray", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", String.valueOf(th.getMessage()))));
            }
        } else {
            this.l.LJIIJJI(this.r);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        HashMap map = new HashMap();
        map.put("unreadCount", Integer.valueOf(this.r));
        map.put("time", Long.valueOf(jCurrentTimeMillis2));
        map.put("from", from);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_calculateUnreadCount", map);
        int i = this.r;
        Intrinsics.checkNotNullParameter(from, "from");
        Task.callInBackground(new ACallableS0S1001100_23(from, jCurrentTimeMillis2, i, 0));
    }

    public final boolean LJIJJLI(int i) {
        Iterable iterable;
        NoticeRedPointProcessor noticeRedPointProcessor = this.l;
        noticeRedPointProcessor.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (i == platformAbility.getSocialNotice().LJJIIJZLJL()) {
            C157S c157s = noticeRedPointProcessor.LJII.get(Integer.valueOf(platformAbility.getSocialNotice().LJJIIJZLJL()));
            if (c157s == null || c157s.LIZIZ != 2) {
                return false;
            }
            Pair<Integer, Boolean> pairLIZ = AnonymousClass1569.LIZ();
            int iIntValue = pairLIZ.getFirst().intValue();
            boolean zBooleanValue = pairLIZ.getSecond().booleanValue();
            if (iIntValue < 0 || zBooleanValue) {
                return false;
            }
        } else if (platformAbility.getSocialNotice().LJIIZILJ(i)) {
            C157S c157s2 = noticeRedPointProcessor.LJII.get(Integer.valueOf(i));
            if (c157s2 == null || c157s2.LIZIZ != 2) {
                return false;
            }
        } else {
            if (C1867440yaR.LIZ()) {
                iterable = noticeRedPointProcessor.LJIIJJI;
            } else {
                iterable = noticeRedPointProcessor.LJIIIZ;
            }
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((Number) next).intValue() == i) {
                    if (next != null) {
                        return true;
                    }
                }
            }
            if (C1867440yaR.LIZ() && i == 99) {
                return true;
            }
            if (IMInternalProxy.get().getB2CService().LIZJ() && i == 90) {
                return true;
            }
            C157S c157s3 = noticeRedPointProcessor.LJII.get(Integer.valueOf(i));
            if (c157s3 == null || c157s3.LIZ != 2) {
                return false;
            }
        }
        return true;
    }

    public final void LJJIIZ(int i, int i2) {
        NoticeRedPointProcessor noticeRedPointProcessor = this.l;
        C157S c157s = noticeRedPointProcessor.LJII.get(Integer.valueOf(i));
        if (c157s != null) {
            c157s.LIZ = i2;
            noticeRedPointProcessor.LJII.put(Integer.valueOf(i), c157s);
        }
    }

    public static int LJII(int i, String str) {
        if ("discovery_feed".equals(str)) {
            return 22;
        }
        if (i == 50) {
            return 3;
        }
        if (i == 51) {
            if (!C155900by.LIZ) {
                return 3;
            }
            return 9;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 203) {
            return 15;
        }
        return 7;
    }

    public static int LJIIL(String str, Map map) {
        int iIntValue = 0;
        try {
            Object obj = map.get(str);
            if (!(obj instanceof Integer)) {
                return 0;
            }
            iIntValue = ((Integer) obj).intValue();
            return iIntValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.red1.red5", "getSPIntValue", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.UNREAD, "RedPointManager_getSPIntValue error", e);
            return iIntValue;
        }
    }

    public final boolean LIZLLL(Message message, Looper looper) {
        if (looper != Looper.myLooper()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrong thread access");
            sb.append(ThreadMethodProxy.currentThread());
            IMLog2.LIZJ(IMModuleTag.UNREAD, StringBuilderCache.release(sb));
            TransmitHandler transmitHandler = new TransmitHandler(looper);
            QmiHandler.setName2(transmitHandler, "RedPointManager_checkThreadInvalid");
            transmitHandler.post(new ARunnableS172S0200000_41(this, message, 7));
            return true;
        }
        return false;
    }

    public final void LJJIIJ(final IBDNetworkTagContextProvider iBDNetworkTagContextProvider, final int i) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getFollowFeed().LIZIZ()) {
            return;
        }
        platformAbility.getFollowFeed().LJIL();
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iBDNetworkTagContextProvider);
        final String str = "";
        sb.append("");
        map.put("provider", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        map.put("source", StringBuilderCache.release(sb2));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_queryUnreadSocialCount", map);
        if (iBDNetworkTagContextProvider != null) {
            str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second;
        }
        C1008460cEz.LIZIZ().LIZ(LJI(), new Callable() { // from class: X.157i
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:103:0x02e9  */
            /* JADX WARN: Removed duplicated region for block: B:104:0x02ec  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x02f1  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x02f4  */
            /* JADX WARN: Removed duplicated region for block: B:111:0x030b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0113  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0201  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0210  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x025f  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0289  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x028f  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x02a0  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x02a2  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x02a5  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x02b4  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x02d2  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 1204
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC205103157i.call():java.lang.Object");
            }
        }, i);
    }

    public final void LJJ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z2, int i) {
        int i2;
        if (i == 1) {
            i2 = -2;
        } else {
            i2 = -1;
        }
        LJJI(iBDNetworkTagContextProvider, z2, i, i2, 0);
    }

    @Override // X.InterfaceC205100157f
    public final void LIZ(List<NoticeCount> list, List<SceneNoticeCount> list2, C037S c037s) {
        NoticeList noticeList = new NoticeList(list, list2, null, null, null, null, null, false, false, c037s, null);
        noticeList.setListVersion(-1);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_onGetNoticeCountRsp later will handleMsg by ws result", null);
        LJI().sendMessage(LJI().obtainMessage(8, noticeList));
    }

    public static void LJIILL(Message message, NoticeList noticeList, FollowTabNoticeEvent followTabNoticeEvent) {
        AwemePaasTargetUtilsKt.call(new AObjectS132S0000000_41(2));
        if (!CollectionUtils.isEmpty(followTabNoticeEvent.LIZ())) {
            if (noticeList.getLogPb() != null && !TextUtils.isEmpty(noticeList.getLogPb().getImprId())) {
                String imprId = noticeList.getLogPb().getImprId();
                Intrinsics.checkNotNullParameter(imprId, "<set-?>");
                followTabNoticeEvent.LJFF = imprId;
            }
            int i = message.what;
            boolean z2 = true;
            if (i != 1) {
                z2 = false;
            }
            followTabNoticeEvent.LIZLLL = z2;
            followTabNoticeEvent.LJ = i;
            AwemePaasTargetUtilsKt.call(new AObjectS202S0200000_41(message, followTabNoticeEvent, 0));
        }
    }

    public final void LJJII(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z2, int i) {
        if (C1295010jhA.LIZ() && C1857550yKU.LIZJ() && !TextUtils.isEmpty(C1857550yKU.LIZIZ())) {
            HashMap map = new HashMap();
            map.put("isDelay", Boolean.valueOf(z2));
            map.put("source", Integer.valueOf(i));
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_pullUnReadSocialCount", map);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getFollowFeed();
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            platformAbility.getFollowFeed();
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJIL(i, "source");
            C1866710yZG.LJFF("social_count_request_v2", c1849320y7D.builder());
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z2 || jCurrentTimeMillis >= u + ((Number) SocialCountRequestTimeLimitSettings.LIZ.getValue()).longValue()) {
                if (!LJIJ(i) && ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LIZJ() <= 0) {
                    LJJIIJ(iBDNetworkTagContextProvider, i);
                } else {
                    Task.delay(((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LIZJ()).continueWith(new AContinuationS56S0201000_41(this, iBDNetworkTagContextProvider, i, 0));
                }
                u = jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (i == 4) {
                    if (v != 0) {
                        this.b = jCurrentTimeMillis2 - v;
                    }
                    v = jCurrentTimeMillis2;
                } else {
                    if (i != 3 && i != 7) {
                        return;
                    }
                    if (w != 0) {
                        this.c = jCurrentTimeMillis2 - w;
                    }
                    w = jCurrentTimeMillis2;
                }
            }
        }
    }

    public final void LJJIIJZLJL(int i, int i2, boolean z2) {
        int iLJIIIZ = LJIIIZ(i);
        this.l.LIZJ.LIZIZ(i, i2);
        if (C1867430yaQ.LIZ()) {
            boolean zLJIJJLI = LJIJJLI(i);
            if (z2 && zLJIJJLI && iLJIIIZ != i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RedPointManager#setNoticeUnReadCount_");
                sb.append(i);
                LIZIZ(StringBuilderCache.release(sb));
            } else {
                HashMap map = new HashMap();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(z2);
                sb2.append("");
                map.put("calculateCount", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(i);
                sb3.append("");
                map.put("type", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(iLJIIIZ);
                sb4.append("");
                map.put("preCount", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(i2);
                sb5.append("");
                map.put("newCount", StringBuilderCache.release(sb5));
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_setNoticeUnReadCount no need calculate", map);
            }
        }
        this.e.storeInt(LJIILIIL(i), i2);
        C157O.LJ().LJI(i, i2);
    }

    public final void LJJIII(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, final int i, final int i2, final int i3) {
        final String str;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILJJIL) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Try to fetch notice/count, source = ");
        sb.append(i);
        C157A.LIZIZ(StringBuilderCache.release(sb));
        final int i4 = 0;
        if (C1295010jhA.LIZIZ != 0 && C1295010jhA.LIZ > 0) {
            i4 = 1;
        }
        if (iBDNetworkTagContextProvider == null) {
            str = "";
        } else {
            str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second;
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iBDNetworkTagContextProvider);
        sb2.append("");
        map.put("provider", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i);
        sb3.append("");
        map.put("source", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(i2);
        sb4.append("");
        map.put("listVersion", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(i3);
        sb5.append("");
        map.put("deleteNoticeType", StringBuilderCache.release(sb5));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_queryUnreadNotifyCount", map);
        C1008460cEz.LIZIZ().LIZ(LJI(), new Callable() { // from class: X.157j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer numValueOf;
                NoticeList noticeListBody;
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getSecurityCompliance().isTeenModeON()) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(platformAbility.getContact().LIZIZ());
                }
                int i5 = !NoticeAbTestManager.LIZ.isDefaultFollowTab() ? 1 : 0;
                this.f.getClass();
                new AtomicReference("");
                RedPointManager redPointManager = this.f;
                int i6 = i;
                redPointManager.getClass();
                if (RedPointManager.LJIJ(i6)) {
                    C202447143e c202447143eLIZIZ = FollowFeedLogHelperImpl.LJIIIIZZ().LIZIZ();
                    noticeListBody = this.f.LJIIIIZZ().queryWithPointInfo(str, 1, i, i5, 1, Integer.valueOf(c202447143eLIZIZ.LIZ), Integer.valueOf(c202447143eLIZIZ.LIZIZ), Integer.valueOf(c202447143eLIZIZ.LIZJ), Integer.valueOf(c202447143eLIZIZ.LIZLLL), i4, numValueOf, "").execute().body();
                } else {
                    noticeListBody = this.f.LJIIIIZZ().queryWithPointInfo(str, 1, i, i5, 1, null, null, null, null, i4, numValueOf, "").execute().body();
                }
                noticeListBody.setListVersion(i2);
                if (noticeListBody instanceof NoticeList) {
                    NoticeList noticeList = noticeListBody;
                    List<NoticeCount> items = noticeList.getItems();
                    if (!CollectionUtils.isEmpty(items)) {
                        for (NoticeCount noticeCount : items) {
                            if (noticeCount != null && noticeCount.getGroup() == PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL()) {
                                noticeCount.setDeleteNoticeType(i3);
                            }
                        }
                    }
                    List<SceneNoticeCount> sceneItems = noticeList.getSceneItems();
                    if (!CollectionUtils.isEmpty(sceneItems)) {
                        for (SceneNoticeCount sceneNoticeCount : sceneItems) {
                            if (sceneNoticeCount != null) {
                                RedPointManager redPointManager2 = this.f;
                                List<NoticeCount> items2 = sceneNoticeCount.getItems();
                                int i7 = i;
                                redPointManager2.getClass();
                                if (!CollectionUtils.isEmpty(items2)) {
                                    for (NoticeCount noticeCount2 : items2) {
                                        if (noticeCount2 != null) {
                                            noticeCount2.setSource(i7);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_queryUnreadNotifyCount later will handleMsg by /aweme/v1/notice/count/", null);
                return noticeListBody;
            }
        }, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    @Override // X.InterfaceC19388710mY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAccountResult(int r8, boolean r9, int r10, com.ss.android.ugc.aweme.profile.model.User r11) {
        /*
            r7 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.AwemenoticeDecoupleExp.LIZ()
            r6 = 2
            r4 = 5
            r3 = 0
            if (r0 == 0) goto L4d
            X.157q r0 = r7.n
            r0.getClass()
            if (r9 == 0) goto L4c
            java.util.concurrent.ConcurrentHashMap r0 = X.C205078156j.LIZ()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L1c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            X.156i r0 = (X.InterfaceC205077156i) r0
            r0.LLJLLL(r8)
            goto L1c
        L32:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r0.getAccount()
            r0.LJIIJ()
            if (r8 != r6) goto L4c
            com.ss.android.ugc.aweme.message.redPoint.RedPointManager r1 = com.ss.android.ugc.aweme.message.redPoint.RedPointManager.y
            com.ss.android.ugc.aweme.message.redPoint.RedPointManagerHelper$onAccountResult$1 r0 = new com.ss.android.ugc.aweme.message.redPoint.RedPointManagerHelper$onAccountResult$1
            r0.<init>()
            r1.LJJ(r0, r3, r4)
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r0 = r1.l
            r0.LJI()
        L4c:
            return
        L4d:
            if (r9 != 0) goto L50
            return
        L50:
            com.im.platform.PlatformAbility r5 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r5.getAccount()
            r0.LJIILLIIL()
            r0 = 3
            if (r8 == r0) goto L65
            X.0vPb r0 = r5.getAccount()
            r0.LJIIJ()
            if (r8 != r6) goto L7c
        L65:
            X.157h r0 = r5.getFollowFeed()
            r0.LJIILIIL()
            Y.AObjectS132S0000000_41 r1 = new Y.AObjectS132S0000000_41
            r0 = 3
            r1.<init>(r0)
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r1)
            X.157D r0 = r5.getSocialNotice()
            r0.clear()
        L7c:
            X.0vPb r0 = r5.getAccount()
            r0.LJIIJ()
            r2 = 1
            if (r8 != r6) goto Lab
            X.1584 r0 = X.AnonymousClass1584.LIZ
            X.AnonymousClass1584.LIZ()
            r7.a = r2
            com.ss.android.ugc.aweme.message.redPoint.RedPointManager$1 r0 = new com.ss.android.ugc.aweme.message.redPoint.RedPointManager$1
            r0.<init>()
            r7.LJJ(r0, r3, r4)
            com.ss.android.ugc.aweme.message.redPoint.RedPointManager$2 r1 = new com.ss.android.ugc.aweme.message.redPoint.RedPointManager$2
            r1.<init>()
            r0 = 13
            r7.LJJII(r1, r3, r0)
            X.0yXr r0 = r5.getAwemeMain()
            r0.request()
            com.ss.android.ugc.aweme.message.redPoint.NoticeRedPointProcessor r0 = r7.l
            r0.LJI()
        Lab:
            X.0vPb r0 = r5.getAccount()
            r0.LJIJI()
            if (r8 != r2) goto Lc1
            java.util.concurrent.ExecutorService r2 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            Y.ARunnableS164S0000000_41 r1 = new Y.ARunnableS164S0000000_41
            r0 = 1
            r1.<init>(r0)
            r2.submit(r1)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message.redPoint.RedPointManager.onAccountResult(int, boolean, int, com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void LJJI(final IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z2, final int i, final int i2, final int i3) {
        if (C1857550yKU.LIZJ() && !TextUtils.isEmpty(C1857550yKU.LIZIZ())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z2 || jCurrentTimeMillis >= f11238t + 0) {
                if (!LJIJ(i) && ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LIZJ() <= 0) {
                    LJJIII(iBDNetworkTagContextProvider, i, i2, i3);
                } else {
                    Task.delay(((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LIZJ()).continueWith(new Continuation() { // from class: X.157r
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            this.a.LJJIII(iBDNetworkTagContextProvider, i, i2, i3);
                            return null;
                        }
                    });
                }
                f11238t = jCurrentTimeMillis;
            }
        }
    }
}
