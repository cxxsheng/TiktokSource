package com.bytedance.android.livesdk.service;

import X.C04VG;
import X.C0AGR;
import X.C1486070ofK;
import X.C14CY;
import X.C14CZ;
import X.C280530AsK;
import X.InterfaceC20267714Ca;
import X.InterfaceC890390Ype;
import Y.AConsumerS127S0100000_40;
import Y.AOSubscribeS774S0100000_29;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.CachalotFeedCheckLiveModule;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class UserSearchServiceV2 implements InterfaceC890390Ype {
    public static ConcurrentHashMap<String, ConcurrentHashSet<C14CZ>> LIZJ;
    public static ConcurrentHashMap<String, InterfaceC20267714Ca> LIZLLL;
    public static boolean LJ;
    public static final UserSearchServiceV2 LIZ = new UserSearchServiceV2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(115));
    public static final CompositeDisposable LJFF = new CompositeDisposable();
    public static long LJI = -1;
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(463));

    public static LruCache LIZLLL() {
        return (LruCache) LIZIZ.getValue();
    }

    @Override // X.InterfaceC890390Ype
    public final void clear() {
        LIZLLL().evictAll();
        ConcurrentHashMap<String, ConcurrentHashSet<C14CZ>> concurrentHashMap = LIZJ;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        ConcurrentHashMap<String, InterfaceC20267714Ca> concurrentHashMap2 = LIZLLL;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.clear();
        }
        LJI = -1L;
        LJ = false;
        LJFF.clear();
        IHostCheckLive iHostCheckLiveLJIIJJI = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LJIIJJI();
        if (iHostCheckLiveLJIIJJI != null) {
            iHostCheckLiveLJIIJJI.unRegisterCallback("search");
        }
        ALogger.d("UserSearchServiceV2", "_Clear");
    }

    @Override // X.InterfaceC890390Ype
    public final void unRegisterCallback(String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        ConcurrentHashMap<String, InterfaceC20267714Ca> concurrentHashMap = LIZLLL;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(sceneType);
        }
    }

    @Override // X.InterfaceC890390Ype
    public final void LIZIZ(List<C14CY> cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (SystemClock.elapsedRealtime() - LJI <= PageSessionHandleDelay.DEFAULT) {
            return;
        }
        Object value = LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            CompositeDisposable compositeDisposable = LJFF;
            compositeDisposable.clear();
            RxUtilKt.LIZIZ(Observable.create(new AOSubscribeS774S0100000_29(cache, 1)).observeOn(Schedulers.single()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS387S0000000_29.get$arr$(6), 3), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(180), 3)), compositeDisposable);
            return;
        }
        LIZJ(LJ(cache));
    }

    public static void LIZJ(Set set) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LIZLLL().size() > 0 || (!set.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : LIZLLL().snapshot().values()) {
                Intrinsics.checkNotNull(obj);
                arrayList.add(obj);
            }
            if (!LJ) {
                LJ = true;
                IHostCheckLive iHostCheckLiveLJIIJJI = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LJIIJJI();
                if (iHostCheckLiveLJIIJJI != null) {
                    iHostCheckLiveLJIIJJI.registerCallback("search", new UserCheckLiveCallbackWrapper());
                }
            }
            IHostCheckLive iHostCheckLiveLJIIJJI2 = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LJIIJJI();
            if (iHostCheckLiveLJIIJJI2 != null) {
                SubscribeRequest subscribeRequest = new SubscribeRequest();
                ArrayList arrayList2 = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = arrayList.iterator();
                while (true) {
                    long j = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Room room = (Room) it.next();
                    if (C280530AsK.LIZIZ(room.getOwnerUserIdString()) && !linkedHashSet.contains(room.getOwnerUserIdString())) {
                        C0AGR c0agr = new C0AGR();
                        linkedHashSet.add(room.getOwnerUserIdString());
                        String ownerUserIdString = room.getOwnerUserIdString();
                        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                        c0agr.LIZ(ownerUserIdString);
                        c0agr.b = 183L;
                        if (room.getRoomId() > 0) {
                            j = 1;
                        }
                        c0agr.c = j;
                        c0agr.d = room.nowTime;
                        c0agr.e = System.currentTimeMillis();
                        c0agr.f = room.getRoomId();
                        arrayList2.add(c0agr);
                    }
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!linkedHashSet.contains(str)) {
                        C0AGR c0agr2 = new C0AGR();
                        linkedHashSet.add(str);
                        c0agr2.LIZ(str);
                        c0agr2.b = 183L;
                        c0agr2.c = 0L;
                        c0agr2.e = System.currentTimeMillis();
                        arrayList2.add(c0agr2);
                    }
                }
                subscribeRequest.a = arrayList2;
                IHostCheckLive.CC.report$default(iHostCheckLiveLJIIJJI2, "search", subscribeRequest, null, 4, null);
            }
            LJI = SystemClock.elapsedRealtime();
        }
        ALogger.d("UserSearchServiceV2", "_Duration=" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static Set LJ(List list) {
        String strOptString;
        boolean z;
        boolean z2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        List<C14CY> listSubList = list;
        int size = listSubList.size();
        C04VG c04vg = new SSettingKey<Integer>() { // from class: X.04VG
        };
        if (size > c04vg.getValue().intValue()) {
            Integer value = c04vg.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            listSubList = listSubList.subList(0, value.intValue());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C14CY c14cy : listSubList) {
            try {
                String str = c14cy.LIZLLL;
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str);
                    Object obj = null;
                    if (jSONObject.has("user_info")) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_info");
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString = jSONObjectOptJSONObject2.optString("room_data");
                        } else {
                            strOptString = null;
                        }
                        String uidStrFromJSONObject = UserIdCompat.Companion.readUidStrFromJSONObject("uid", "0", jSONObjectOptJSONObject2);
                        if (C280530AsK.LIZIZ(uidStrFromJSONObject)) {
                            if (strOptString == null || strOptString.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                GsonUtil.LIZ.getClass();
                                Object objLIZ = GsonUtil.LIZ(strOptString, Room.class);
                                if (((Room) objLIZ).getId() == 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    obj = objLIZ;
                                }
                                Room room = (Room) obj;
                                if (room != null) {
                                    LJFF(uidStrFromJSONObject, room, c14cy, jSONObject);
                                }
                            } else {
                                linkedHashSet.add(uidStrFromJSONObject);
                                LJFF(uidStrFromJSONObject, null, c14cy, jSONObject);
                            }
                        }
                    } else if (jSONObject.has("user_list")) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_list");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                if (jSONObject2 != null) {
                                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("user_info");
                                } else {
                                    jSONObjectOptJSONObject = null;
                                }
                                if (jSONObjectOptJSONObject == null) {
                                    strOptString2 = null;
                                } else {
                                    strOptString2 = jSONObjectOptJSONObject.optString("room_data");
                                }
                                String uidStrFromJSONObject2 = UserIdCompat.Companion.readUidStrFromJSONObject("uid", "0", jSONObjectOptJSONObject);
                                if (C280530AsK.LIZIZ(uidStrFromJSONObject2)) {
                                    if (strOptString2 == null || strOptString2.length() == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        GsonUtil.LIZ.getClass();
                                        Object objLIZ2 = GsonUtil.LIZ(strOptString2, Room.class);
                                        if (((Room) objLIZ2).getId() == 0) {
                                            z4 = false;
                                        } else {
                                            z4 = true;
                                        }
                                        if (!z4) {
                                            objLIZ2 = null;
                                        }
                                        Room room2 = (Room) objLIZ2;
                                        if (room2 != null) {
                                            LJFF(uidStrFromJSONObject2, room2, c14cy, jSONObject);
                                        }
                                    } else {
                                        linkedHashSet.add(uidStrFromJSONObject2);
                                        LJFF(uidStrFromJSONObject2, null, c14cy, jSONObject);
                                    }
                                }
                            }
                        }
                    } else if (IsNotNullOrEmptyKt.isNotNullOrEmpty(c14cy.LJ)) {
                        String str2 = c14cy.LJ;
                        String str3 = c14cy.LIZLLL;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str3.length() <= 0) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            GsonUtil.LIZ.getClass();
                            Object objLIZ3 = GsonUtil.LIZ(str3, Room.class);
                            if (((Room) objLIZ3).getId() == 0) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6) {
                                obj = objLIZ3;
                            }
                            Room room3 = (Room) obj;
                            if (room3 != null) {
                                LJFF(str2, room3, c14cy, jSONObject);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.se.use60", "setRoomCore", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setRoomList_Error +e=");
                sb.append(e);
                ALogger.d("UserSearchServiceV2", StringBuilderCache.release(sb));
            }
        }
        return linkedHashSet;
    }

    @Override // X.InterfaceC890390Ype
    public final void LIZ(String sceneType, CachalotFeedCheckLiveModule callBack) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (LIZLLL == null) {
            LIZLLL = new ConcurrentHashMap<>();
        }
        ConcurrentHashMap<String, InterfaceC20267714Ca> concurrentHashMap = LIZLLL;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(sceneType, callBack);
        }
        if (!LJ) {
            LJ = true;
            IHostCheckLive iHostCheckLiveLJIIJJI = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LJIIJJI();
            if (iHostCheckLiveLJIIJJI != null) {
                iHostCheckLiveLJIIJJI.registerCallback("search", new UserCheckLiveCallbackWrapper());
            }
        }
    }

    public static final class UserCheckLiveCallbackWrapper implements ICheckLiveCallBack {
        /* JADX WARN: Can't wrap try/catch for region: R(11:15|99|16|17|(2:19|(4:21|(1:25)|26|(1:28)))(8:29|(2:31|(8:97|33|(4:101|35|(1:111)(2:39|109)|40)|108|41|(1:45)|46|(1:48)))(7:50|(0)(2:54|55)|57|103|58|107|68)|56|57|103|58|107|68)|49|103|58|107|68|13) */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0121, code lost:
        
            r7 = e;
         */
        @Override // com.bytedance.android.livehostapi.business.ICheckLiveCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(int r19, com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent r20) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 488
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.service.UserSearchServiceV2.UserCheckLiveCallbackWrapper.LIZ(int, com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent):void");
        }
    }

    public static void LJFF(String str, Room room, C14CY c14cy, JSONObject jSONObject) {
        ConcurrentHashSet<C14CZ> concurrentHashSet;
        if (room != null) {
            LIZLLL().put(Long.valueOf(room.getId()), room);
        }
        if (C280530AsK.LIZIZ(str) && !Intrinsics.areEqual(c14cy.LIZIZ, GeckoXAdapter.INVALID_BUCKET_ID)) {
            Integer num = c14cy.LIZJ;
            if (num == null || num.intValue() != -1) {
                if (LIZJ == null) {
                    LIZJ = new ConcurrentHashMap<>();
                }
                ConcurrentHashMap<String, ConcurrentHashSet<C14CZ>> concurrentHashMap = LIZJ;
                if (concurrentHashMap != null) {
                    concurrentHashSet = concurrentHashMap.get(str);
                } else {
                    concurrentHashSet = null;
                }
                long id = 0;
                if (concurrentHashSet != null) {
                    if (room != null) {
                        id = room.getId();
                    }
                    concurrentHashSet.add(new C14CZ(jSONObject, c14cy, id));
                    return;
                }
                ConcurrentHashSet<C14CZ> concurrentHashSet2 = new ConcurrentHashSet<>();
                if (room != null) {
                    id = room.getId();
                }
                concurrentHashSet2.add(new C14CZ(jSONObject, c14cy, id));
                ConcurrentHashMap<String, ConcurrentHashSet<C14CZ>> concurrentHashMap2 = LIZJ;
                if (concurrentHashMap2 == null) {
                    return;
                }
                concurrentHashMap2.put(str, concurrentHashSet2);
            }
        }
    }
}
