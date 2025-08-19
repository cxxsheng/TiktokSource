package com.ss.android.ugc.aweme.rank.impl.service;

import X.C13EO;
import X.C13G9;
import X.C13GK;
import X.C13GQ;
import X.C20022813Fv;
import X.C20023913Gg;
import X.InterfaceC20019413En;
import X.InterfaceC20023513Gc;
import X.InterfaceC890620Yq1;
import X.InterfaceC938120aPX;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ad.AdExtra;
import com.bytedance.android.live.base.model.ad.LiveAdRawData;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankCommonDelegate;
import com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.api.TransformType;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeActionDataRecorder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoInnerFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoOutFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService;
import com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.VideoTagStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class UniversalFeedRankService implements IUniversalFeedRankService {
    public static volatile UniversalFeedRankService LJIIIIZZ;
    public volatile boolean LIZ;
    public final Set<String> LIZIZ = new LinkedHashSet();
    public final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LIZLLL = new ConcurrentHashMap<>();
    public final TransmitHandler LJ;
    public final ConcurrentHashMap<String, List<WeakReference<InterfaceC20019413En>>> LJFF;
    public final CopyOnWriteArrayList<String> LJI;
    public C20022813Fv<?> LJII;

    public static UniversalFeedRankService LJII() {
        if (LJIIIIZZ == null) {
            synchronized (UniversalFeedRankService.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new UniversalFeedRankService();
                }
            }
        }
        return LJIIIIZZ;
    }

    /* loaded from: classes16.dex */
    public static final class AdRecorderUploadModel implements Serializable {

        @SerializedName("ad_id")
        public String adId;

        @SerializedName("item_id")
        public String itemId;

        @SerializedName("item_type")
        public String itemType;

        public final String getAdId() {
            return this.adId;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final String getItemType() {
            return this.itemType;
        }

        public AdRecorderUploadModel() {
            this.adId = "";
            this.itemId = "";
            this.itemType = "";
        }

        public final void setAdId(String str) {
            this.adId = str;
        }

        public final void setItemId(String str) {
            this.itemId = str;
        }

        public final void setItemType(String str) {
            this.itemType = str;
        }

        public AdRecorderUploadModel(FeedItem feedItem) {
            Room room;
            String idStr;
            AdExtra adExtra;
            LiveAdRawData rawAdData;
            Long l;
            String string;
            this();
            String str = "NULL";
            this.adId = (feedItem == null || (adExtra = feedItem.adExtra) == null || (rawAdData = adExtra.getRawAdData()) == null || (l = rawAdData.adId) == null || (string = l.toString()) == null) ? "NULL" : string;
            if (feedItem != null && (room = feedItem.getRoom()) != null && (idStr = room.getIdStr()) != null) {
                str = idStr;
            }
            this.itemId = str;
            this.itemType = "101";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AdRecorderUploadModel(Aweme aweme) {
            String string;
            Long adId;
            this();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
                string = adId.toString();
            } else {
                string = null;
            }
            this.adId = string;
            this.itemId = aweme.getAid();
            this.itemType = String.valueOf(aweme.getAwemeType());
        }
    }

    public static IUniversalFeedRankService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUniversalFeedRankService.class, false);
        if (serviceFromMap != null) {
            return (IUniversalFeedRankService) serviceFromMap;
        }
        return LJII();
    }

    public UniversalFeedRankService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UniversalFeedRankService_<init>_mainHandler");
        this.LJ = transmitHandler;
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new CopyOnWriteArrayList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getRecentItems() {
        /*
            r13 = this;
            com.google.gson.JsonArray r10 = new com.google.gson.JsonArray
            r10.<init>()
            X.13Gl r0 = X.C20024413Gl.LIZ
            com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel r0 = r0.getPanelRef()
            r12 = 0
            if (r0 == 0) goto La2
            java.util.List r9 = r0.B2()
        L12:
            X.13Gj r0 = com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb.LIZ()
            int r1 = r0.LJ()
            X.0LNU r0 = X.C20024413Gl.LJ
            double[] r8 = r0.LIZ
            if (r9 == 0) goto Laa
            int r0 = r9.size()
            if (r0 >= r1) goto L9c
            r0 = 0
        L27:
            int r7 = r9.size()
        L2b:
            if (r0 >= r7) goto Laa
            java.lang.Object r2 = r9.get(r0)
            if (r2 == 0) goto L95
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r1 == 0) goto L3f
            com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$AdRecorderUploadModel r11 = new com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$AdRecorderUploadModel
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            r11.<init>(r2)
            goto L4c
        L3f:
            boolean r1 = r2 instanceof com.bytedance.android.live.base.model.feed.FeedItem
            if (r1 == 0) goto L4b
            com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$AdRecorderUploadModel r11 = new com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$AdRecorderUploadModel
            com.bytedance.android.live.base.model.feed.FeedItem r2 = (com.bytedance.android.live.base.model.feed.FeedItem) r2
            r11.<init>(r2)
            goto L4c
        L4b:
            r11 = r12
        L4c:
            com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend r1 = com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl.LJFF()     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> La5
            com.google.gson.Gson r1 = r1.getGson()     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> La5
            if (r1 == 0) goto L5c
            com.google.gson.JsonElement r6 = r1.toJsonTree(r11)     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> La5
            if (r6 != 0) goto L73
        L5c:
            com.google.gson.JsonObject r6 = new com.google.gson.JsonObject     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> La5
            r6.<init>()     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> La5
            goto L73
        L62:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.ra.im.se.uni2"
            java.lang.String r3 = "cjtrewtrcat1"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r2, r1)     // Catch: java.lang.Throwable -> La5
            com.google.gson.JsonObject r6 = new com.google.gson.JsonObject     // Catch: java.lang.Throwable -> La5
            r6.<init>()     // Catch: java.lang.Throwable -> La5
        L73:
            com.ss.android.ugc.aweme.experiment.PreloadParseAdapterAB.LIZ(r11)
            int r1 = r8.length
            if (r0 >= r1) goto L9a
            r4 = r8[r0]
            r2 = 0
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r4 = 1
            if (r1 != 0) goto L98
            r1 = 1
        L83:
            if (r1 != 0) goto L9a
        L85:
            com.google.gson.JsonObject r3 = r6.getAsJsonObject()
            java.lang.String r2 = "h_s"
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r3.addProperty(r2, r1)
            r10.add(r6)
        L95:
            int r0 = r0 + 1
            goto L2b
        L98:
            r1 = 0
            goto L83
        L9a:
            r4 = 0
            goto L85
        L9c:
            int r0 = r9.size()
            int r0 = r0 - r1
            goto L27
        La2:
            r9 = r12
            goto L12
        La5:
            r0 = move-exception
            com.ss.android.ugc.aweme.experiment.PreloadParseAdapterAB.LIZ(r11)
            throw r0
        Laa:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService.getRecentItems():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C13G9.LIZIZ.cancelAllRankTaskWithScene(scene);
    }

    public static int LJIIJ(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((BaseRankModel) list.get(i)).getFeedStatus() == FeedStatus.NOT_SHOW) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void updateLastServerSideParam(String str) {
        if (str != null && str.length() != 0) {
            this.LIZJ.put("webcast_inner_feed", str);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void updateUserSideParam(String str) {
        if (str != null && str.length() != 0) {
            this.LIZLLL.put("webcast_inner_feed", str);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void LIZ(C20023913Gg handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            String strLIZIZ = handler.LIZIZ();
            if (strLIZIZ != null) {
                List<WeakReference<InterfaceC20019413En>> arrayList = this.LJFF.get(strLIZIZ);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((WeakReference) it.next()).get(), handler)) {
                        return;
                    }
                }
                arrayList.add(new WeakReference<>(handler));
                this.LJFF.put(strLIZIZ, arrayList);
                if (!this.LJI.contains(strLIZIZ)) {
                    PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerApplogRunEventCallback(strLIZIZ, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$registerAppLogRunEventCallback$1$2
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r4
                          0x0028: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String), (r4v3 java.lang.String) binds: [B:37:0x00a2, B:11:0x001e, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
                        @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void onResult(boolean r7, com.bytedance.pitaya.api.bean.PTYError r8, com.bytedance.pitaya.api.bean.PTYTaskData r9, com.bytedance.pitaya.api.bean.PTYPackageInfo r10) {
                            /*
                                r6 = this;
                                r2 = 0
                                if (r9 == 0) goto La1
                                org.json.JSONObject r1 = r9.getParams()
                                if (r1 == 0) goto La1
                                java.lang.String r0 = "trigger_from"
                                java.lang.String r4 = r1.optString(r0)
                            Lf:
                                org.json.JSONObject r1 = r9.getParams()
                                if (r1 == 0) goto L1a
                                java.lang.String r0 = "function_name"
                                r1.optString(r0)
                            L1a:
                                org.json.JSONObject r1 = r9.getParams()
                                if (r1 == 0) goto L28
                                java.lang.String r0 = "message_trigger"
                                org.json.JSONObject r5 = r1.optJSONObject(r0)
                                if (r5 != 0) goto L2d
                            L28:
                                org.json.JSONObject r5 = new org.json.JSONObject
                                r5.<init>()
                            L2d:
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "onResult success -> "
                                r1.append(r0)
                                r1.append(r7)
                                java.lang.String r0 = ", errorMsg -> "
                                r1.append(r0)
                                if (r8 == 0) goto L9f
                                java.lang.String r0 = r8.getSummary()
                            L44:
                                r1.append(r0)
                                java.lang.String r0 = ", name = "
                                r1.append(r0)
                                if (r10 == 0) goto L52
                                java.lang.String r2 = r10.getName()
                            L52:
                                r1.append(r2)
                                java.lang.String r0 = "， fromType = "
                                r1.append(r0)
                                r1.append(r4)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                                if (r10 == 0) goto La6
                                java.lang.String r3 = r10.getName()
                                if (r3 == 0) goto La6
                                com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService r0 = r6.this$0
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<java.lang.ref.WeakReference<X.13En>>> r0 = r0.LJFF
                                java.lang.Object r0 = r0.get(r3)
                                java.util.List r0 = (java.util.List) r0
                                if (r0 == 0) goto La6
                                java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
                                if (r0 == 0) goto La6
                                java.util.Iterator r2 = r0.iterator()
                            L7e:
                                boolean r0 = r2.hasNext()
                                if (r0 == 0) goto La6
                                java.lang.Object r0 = r2.next()
                                java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
                                java.lang.Object r1 = r0.get()
                                X.13En r1 = (X.InterfaceC20019413En) r1
                                if (r1 == 0) goto L7e
                                X.13Em r0 = new X.13Em
                                r0.<init>(r7, r3)
                                r0.LIZJ = r4
                                r0.LIZLLL = r5
                                r1.LIZ(r0)
                                goto L7e
                            L9f:
                                r0 = r2
                                goto L44
                            La1:
                                r4 = r2
                                if (r9 == 0) goto L28
                                goto Lf
                            La6:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$registerAppLogRunEventCallback$1$2.onResult(boolean, com.bytedance.pitaya.api.bean.PTYError, com.bytedance.pitaya.api.bean.PTYTaskData, com.bytedance.pitaya.api.bean.PTYPackageInfo):void");
                        }
                    });
                    this.LJI.add(strLIZIZ);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.se.uni2", "regapplruecal1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void LIZIZ(C20023913Gg handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            String strLIZIZ = handler.LIZIZ();
            if (strLIZIZ != null) {
                ConcurrentHashMap<String, List<WeakReference<InterfaceC20019413En>>> concurrentHashMap = this.LJFF;
                if (concurrentHashMap != null) {
                    for (Map.Entry<String, List<WeakReference<InterfaceC20019413En>>> entry : concurrentHashMap.entrySet()) {
                        ConcurrentHashMap<String, List<WeakReference<InterfaceC20019413En>>> concurrentHashMap2 = this.LJFF;
                        String key = entry.getKey();
                        List<WeakReference<InterfaceC20019413En>> value = entry.getValue();
                        ArrayList arrayList = new ArrayList();
                        boolean z = false;
                        for (Object obj : value) {
                            if (z) {
                                arrayList.add(obj);
                            } else if (!Intrinsics.areEqual(((WeakReference) obj).get(), handler)) {
                                arrayList.add(obj);
                                z = true;
                            }
                        }
                        concurrentHashMap2.put(key, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                    }
                }
                List<WeakReference<InterfaceC20019413En>> list = this.LJFF.get(strLIZIZ);
                if (list != null && list.size() <= 0) {
                    PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).removeApplogRunEventCallback(strLIZIZ);
                    this.LJI.remove(strLIZIZ);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.se.uni2", "remapplruecal1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final <T> C20022813Fv<T> LJIIIIZZ(String str) {
        String strLIZJ;
        float fLIZIZ;
        int i;
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        int iHashCode = str.hashCode();
        if (iHashCode == -2100110466 ? !str.equals("hotsoon_inner_feed") || (strLIZJ = HotsoonVideoInnerFeedReRankAb.LIZ().LIZJ()) == null : iHashCode == -187095789 ? !str.equals("webcast_inner_feed") || (strLIZJ = LiveWebcastFeedReRankAb.LIZ().LIZJ()) == null : iHashCode != -65220794 || !str.equals("hotsoon_out_feed") || (strLIZJ = HotsoonVideoOutFeedReRankAb.LIZ().LIZJ()) == null) {
            strLIZJ = "";
        }
        int iHashCode2 = str.hashCode();
        if (iHashCode2 != -2100110466) {
            if (iHashCode2 != -187095789) {
                if (iHashCode2 == -65220794 && str.equals("hotsoon_out_feed")) {
                    fLIZIZ = HotsoonVideoOutFeedReRankAb.LIZ().LIZIZ();
                    i = (int) fLIZIZ;
                }
                i = 1;
            } else {
                if (str.equals("webcast_inner_feed")) {
                    fLIZIZ = LiveWebcastFeedReRankAb.LIZ().LIZIZ();
                    i = (int) fLIZIZ;
                }
                i = 1;
            }
        } else {
            if (str.equals("hotsoon_inner_feed")) {
                fLIZIZ = HotsoonVideoInnerFeedReRankAb.LIZ().LIZIZ();
                i = (int) fLIZIZ;
            }
            i = 1;
        }
        C20022813Fv<T> c20022813Fv = new C20022813Fv<>(-1, strValueOf, strLIZJ, "adjust_aweme_list", "", i, null, null, 448);
        c20022813Fv.LIZLLL = new C13GK<T>() { // from class: X.13HT
            @Override // X.C13GK
            public final List<C13G7<T>> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C13GK
            public final void onEventV3(String str2, JSONObject jSONObject) throws JSONException {
                C12ZV.LIZ(str2, jSONObject);
            }

            @Override // X.C13GK
            public final JSONObject LIZ(TransformType transformType, Object obj) throws JSONException {
                long id;
                String ownerUserIdString;
                String str2;
                String title;
                String str3;
                boolean z;
                JSONArray jSONArray;
                String realNickName;
                int liveRoomType;
                LiveAdRawData rawAdData;
                LabelInfo labelInfo;
                String extra;
                Integer type;
                long j;
                String uid;
                Long lValueOf;
                Object itemExplicitInfo;
                boolean zBooleanValue;
                long diggCount;
                long shareCount;
                long commentCount;
                int duration;
                String logExtra;
                String strOptString;
                String productType;
                String logExtra2;
                String strOptString2;
                boolean zBooleanValue2;
                String titleTag;
                Boolean bool;
                IRoom iRoom;
                IRoom iRoom2;
                ILabelInfo dynamicLabel;
                Intrinsics.checkNotNullParameter(transformType, "transformType");
                if (C20023813Gf.LIZ[transformType.ordinal()] == 1) {
                    Gson gson = C1918640zv1.LIZ;
                    long labelType = 0;
                    if (obj instanceof Aweme) {
                        Aweme aweme = (Aweme) obj;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            AnchorInfo anchorInfo = aweme.getAnchorInfo();
                            if (anchorInfo == null || (extra = anchorInfo.getExtra()) == null) {
                                extra = "";
                            }
                            jSONObject2.put(MiPushMessage.KEY_EXTRA, extra);
                            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                            if (anchorInfo2 != null) {
                                type = anchorInfo2.getType();
                            } else {
                                type = null;
                            }
                            jSONObject2.put("type", type);
                            jSONObject.put("anchor_info", jSONObject2);
                            JSONObject jSONObject3 = new JSONObject();
                            User author = aweme.getAuthor();
                            if (author != null) {
                                j = author.roomId;
                            } else {
                                j = 0;
                            }
                            jSONObject3.put("room_id", j);
                            User author2 = aweme.getAuthor();
                            if (author2 == null || (uid = author2.getUid()) == null) {
                                uid = "";
                            }
                            jSONObject3.put("uid", uid);
                            jSONObject.put("author", jSONObject3);
                            jSONObject.put("aweme_id", aweme.getAid());
                            jSONObject.put("aweme_type", aweme.getAwemeType());
                            JSONObject jSONObject4 = new JSONObject();
                            JSONObject jSONObject5 = new JSONObject();
                            JSONObject jSONObject6 = new JSONObject();
                            RoomFeedCellStruct roomFeedCellStruct = aweme.getRoomFeedCellStruct();
                            if (roomFeedCellStruct != null && (iRoom2 = roomFeedCellStruct.rawRoom) != null && (dynamicLabel = iRoom2.getDynamicLabel()) != null) {
                                lValueOf = Long.valueOf(dynamicLabel.getLabelType());
                            } else {
                                lValueOf = null;
                            }
                            jSONObject6.put("label_type", lValueOf);
                            jSONObject5.put("dynamic_label", jSONObject6);
                            RoomFeedCellStruct roomFeedCellStruct2 = aweme.getRoomFeedCellStruct();
                            if (roomFeedCellStruct2 != null && (iRoom = roomFeedCellStruct2.rawRoom) != null) {
                                itemExplicitInfo = iRoom.getItemExplicitInfo();
                            } else {
                                itemExplicitInfo = null;
                            }
                            jSONObject5.put("item_explicit_info", itemExplicitInfo);
                            jSONObject4.put("rawdata", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                            jSONObject.put("cell_room", jSONObject4);
                            jSONObject.put("desc", aweme.getDesc());
                            jSONObject.put("extra_info", aweme.extraInfo);
                            jSONObject.put("item_pitaya_param", aweme.itemPitayaParam);
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ != null) {
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("ad_id", awemeRawAdLIZIZ.getAdId());
                                jSONObject7.put("ad_source_type", awemeRawAdLIZIZ.getAdSourceType());
                                jSONObject7.put("system_origin", awemeRawAdLIZIZ.getSystemOrigin());
                                jSONObject7.put("original_system_origin", awemeRawAdLIZIZ.getOriginalSystemOrigin());
                                jSONObject.put("raw_ad_data", jSONObject7);
                            }
                            JSONObject jSONObject8 = new JSONObject();
                            AwemeStatus status = aweme.getStatus();
                            if (status != null && (bool = status.withGoods) != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            jSONObject8.put("with_fusion_goods", zBooleanValue);
                            jSONObject.put("status", jSONObject8);
                            JSONObject jSONObject9 = new JSONObject();
                            AwemeStatistics statistics = aweme.getStatistics();
                            if (statistics != null) {
                                diggCount = statistics.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            jSONObject9.put("digg_count", diggCount);
                            AwemeStatistics statistics2 = aweme.getStatistics();
                            if (statistics2 != null) {
                                shareCount = statistics2.getShareCount();
                            } else {
                                shareCount = 0;
                            }
                            jSONObject9.put("share_count", shareCount);
                            AwemeStatistics statistics3 = aweme.getStatistics();
                            if (statistics3 != null) {
                                commentCount = statistics3.getCommentCount();
                            } else {
                                commentCount = 0;
                            }
                            jSONObject9.put("comment_count", commentCount);
                            AwemeStatistics statistics4 = aweme.getStatistics();
                            if (statistics4 != null) {
                                labelType = statistics4.getCollectCount();
                            }
                            jSONObject9.put("collect_count", labelType);
                            jSONObject.put("statistics", jSONObject9);
                            JSONObject jSONObject10 = new JSONObject();
                            Video video = aweme.getVideo();
                            if (video != null) {
                                duration = video.getDuration();
                            } else {
                                duration = 0;
                            }
                            jSONObject10.put("duration", duration);
                            jSONObject.put(UGCMonitor.TYPE_VIDEO, jSONObject10);
                            JSONArray jSONArray2 = new JSONArray();
                            List<VideoTagStruct> list = aweme.videoTag;
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    jSONArray2.put(C1918640zv1.LIZ.toJson((VideoTagStruct) it.next()));
                                }
                            }
                            if (jSONArray2.length() != 0) {
                                jSONObject.put("video_tag", jSONArray2);
                            }
                            jSONObject.put("is_life_item", aweme.isLifeItem);
                            AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
                            if (anchorInfo3 == null || (logExtra = anchorInfo3.getLogExtra()) == null) {
                                strOptString = null;
                            } else {
                                strOptString = new JSONObject(logExtra).optString("life_anchor_type");
                            }
                            jSONObject.put("life_anchor_type", strOptString);
                            jSONObject.put("poi_backend_type", aweme.getPoiStruct().poiBackendType);
                            PoiExtJsonStruct poiExtJsonStruct = aweme.getPoiStruct().poiJsonStruct;
                            if (poiExtJsonStruct != null) {
                                productType = poiExtJsonStruct.getProductType();
                            } else {
                                productType = null;
                            }
                            jSONObject.put("product_type", productType);
                            AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
                            if (anchorInfo4 == null || (logExtra2 = anchorInfo4.getLogExtra()) == null) {
                                strOptString2 = null;
                            } else {
                                strOptString2 = new JSONObject(logExtra2).optString("product_category_id");
                            }
                            jSONObject.put("product_category_id", strOptString2);
                            jSONObject.put("is_from_ad", aweme.isAd());
                            Boolean boolIsEcomLive = aweme.isEcomLive();
                            if (boolIsEcomLive != null) {
                                zBooleanValue2 = boolIsEcomLive.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            jSONObject.put("is_ecom_live", zBooleanValue2);
                            AnchorInfo anchorInfo5 = aweme.getAnchorInfo();
                            if (anchorInfo5 != null) {
                                titleTag = anchorInfo5.getTitleTag();
                            } else {
                                titleTag = null;
                            }
                            jSONObject.put("anchor_title_tag", titleTag);
                            jSONObject.put("dolphin_id", aweme.getAid());
                            return jSONObject;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.ut.ran2", "fil1dwawmod", "java/lang/Exception", ProfileManager.VERSION);
                            return jSONObject;
                        }
                    }
                    if (obj instanceof FeedItem) {
                        FeedItem feedItem = (FeedItem) obj;
                        JSONObject jSONObject11 = new JSONObject();
                        try {
                            JSONObject jSONObject12 = new JSONObject();
                            Room room = feedItem.getRoom();
                            long id2 = -1;
                            if (room != null) {
                                id = room.getId();
                            } else {
                                id = -1;
                            }
                            jSONObject12.put("room_id", id);
                            Room room2 = feedItem.getRoom();
                            if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                                ownerUserIdString = "";
                            }
                            jSONObject12.put("uid", ownerUserIdString);
                            jSONObject11.put("author", jSONObject12);
                            Room room3 = feedItem.getRoom();
                            if (room3 != null) {
                                id2 = room3.getId();
                            }
                            jSONObject11.put("room_id", id2);
                            JSONObject jSONObject13 = new JSONObject();
                            JSONObject jSONObject14 = new JSONObject();
                            JSONObject jSONObject15 = new JSONObject();
                            Room room4 = feedItem.getRoom();
                            if (room4 != null && (labelInfo = room4.dynamicLabel) != null) {
                                labelType = labelInfo.getLabelType();
                            }
                            jSONObject15.put("label_type", labelType);
                            jSONObject14.put("dynamic_label", jSONObject15);
                            Room room5 = feedItem.getRoom();
                            if (room5 == null || (str2 = room5.itemExplicitInfo) == null) {
                                str2 = "";
                            }
                            jSONObject14.put("item_explicit_info", str2);
                            jSONObject13.put("rawdata", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject14));
                            jSONObject11.put("cell_room", jSONObject13);
                            Room room6 = feedItem.getRoom();
                            if (room6 == null || (title = room6.getTitle()) == null) {
                                title = "undefined";
                            }
                            jSONObject11.put("desc", title);
                            jSONObject11.put("item_pitaya_param", feedItem.itemPitayaParam);
                            AdExtra adExtra = feedItem.adExtra;
                            if (adExtra != null && (rawAdData = adExtra.getRawAdData()) != null) {
                                JSONObject jSONObject16 = new JSONObject();
                                jSONObject16.put("ad_id", rawAdData.adId);
                                jSONObject16.put("ad_source_type", rawAdData.adSourceType);
                                jSONObject16.put("system_origin", rawAdData.systemOrigin);
                                jSONObject16.put("original_system_origin", rawAdData.originalSystemOrigin);
                                jSONObject11.put("raw_ad_data", jSONObject16);
                            }
                            Room room7 = feedItem.getRoom();
                            if (room7 == null || (str3 = room7.contentTag) == null) {
                                str3 = "";
                            }
                            jSONObject11.put("content_tag", str3);
                            jSONObject11.put("is_from_ad", feedItem.isAd);
                            Room room8 = feedItem.getRoom();
                            if (room8 != null) {
                                z = room8.hasCommerceGoods;
                            } else {
                                z = false;
                            }
                            jSONObject11.put("is_ecom_live", z);
                            Room room9 = feedItem.getRoom();
                            if (room9 != null) {
                                C20024413Gl c20024413Gl = C20024413Gl.LIZ;
                                IReRankWebcastRoomFragmentPanel panelRef = c20024413Gl.getPanelRef();
                                if (panelRef == null || (jSONArray = panelRef.RM(room9.getId())) == null) {
                                    jSONArray = new JSONArray();
                                }
                                jSONObject11.put("room_tag", jSONArray);
                                com.bytedance.android.live.base.model.user.User owner = room9.getOwner();
                                if (owner == null || (realNickName = owner.getRealNickName()) == null) {
                                    realNickName = "";
                                }
                                jSONObject11.put("anchor_nickname", realNickName);
                                String location = room9.getLocation();
                                if (location == null) {
                                    location = "";
                                }
                                jSONObject11.put("g_loc", location);
                                ILiveReRankCommonDelegate liveReRankCommonDelegate = c20024413Gl.getLiveReRankCommonDelegate();
                                if (liveReRankCommonDelegate != null) {
                                    liveRoomType = liveReRankCommonDelegate.getLiveRoomType(feedItem);
                                } else {
                                    liveRoomType = 0;
                                }
                                jSONObject11.put("live_room_type", String.valueOf(liveRoomType));
                            }
                            jSONObject11.put("content_category_tag", feedItem.contentCategory);
                            return jSONObject11;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ra.im.ut.ran2", "fil1dwfeitmod", "java/lang/Exception", ProfileManager.VERSION);
                            return jSONObject11;
                        }
                    }
                    return null;
                }
                return null;
            }
        };
        c20022813Fv.LJ = new C13EO() { // from class: X.13EN
            @Override // X.C13EO
            public final void LIZJ(C13G5 taskParams, C13G8 callback) {
                Intrinsics.checkNotNullParameter(taskParams, "taskParams");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // X.C13EO
            public final void LIZ(String appId, String business, C13EP messageHandler) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(business, "business");
                Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
            }

            @Override // X.C13EO
            public final void LIZLLL(String appId, String business, C13EK c13ek) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(business, "business");
            }

            @Override // X.C13EO
            public final void LIZIZ(C13EQ runTaskModel, JSONObject param, final C13GF callback) {
                Intrinsics.checkNotNullParameter(runTaskModel, "runTaskModel");
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                String str2 = runTaskModel.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                PTYTaskData pTYTaskData = new PTYTaskData(param);
                PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
                final UniversalFeedRankService universalFeedRankService = this.LIZ;
                core.runTask(str2, pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService$createRankSceneConfig$config$1$2$runTask$1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                        JSONObject params;
                        Object objCreateFailure;
                        if (pTYError != null && pTYError.getCode() != 0) {
                            InterfaceC938120aPX interfaceC938120aPX = callback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PTY error ");
                            sb.append(pTYError);
                            interfaceC938120aPX.onFailed(new Exception(StringBuilderCache.release(sb)));
                            return;
                        }
                        InterfaceC938120aPX interfaceC938120aPX2 = callback;
                        universalFeedRankService.getClass();
                        JsonObject jsonObject = new JsonObject();
                        if (pTYTaskData2 != null && (params = pTYTaskData2.getParams()) != null) {
                            try {
                                jsonObject.add("rst", new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)));
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.se.uni2", "glerst", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                        if (pTYError != null) {
                            jsonObject.addProperty("err_info", pTYError.toString());
                        }
                        interfaceC938120aPX2.LIZ(jsonObject);
                    }
                });
            }
        };
        return c20022813Fv;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.String r10) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r9.LIZ
            if (r0 != 0) goto L79
            com.bytedance.ies.ugc.appcontext.AppContextManager r2 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r2.getApplicationContext()
            java.lang.String r7 = com.ss.android.deviceregister.DeviceRegisterManager.getDeviceId()
            java.lang.String r0 = "getDeviceId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            int r0 = r2.getAppId()
            java.lang.String r6 = java.lang.String.valueOf(r0)
            java.lang.String r5 = r2.getChannel()
            java.lang.String r4 = r2.getVersionName()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "hostAppID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r8 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r8)
            java.lang.String r0 = "appVersion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "https://mon.snssdk.com/monitor/appmonitor/v2/settings"
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.String r3 = "546423"
            com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils.setConfigUrl(r3, r0)
            java.lang.String r0 = "https://mon.snssdk.com/monitor/collect/"
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils.setDefaultReportUrl(r3, r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "device_id"
            r2.put(r0, r7)
            java.lang.String r0 = "host_aid"
            r2.put(r0, r6)
            r2.put(r8, r5)
            java.lang.String r0 = "app_version"
            r2.put(r0, r4)
            android.content.Context r1 = r1.getApplicationContext()
            X.0D49 r0 = new X.0D49
            r0.<init>()
            com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils.initMonitor(r1, r3, r2, r0)
            com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils.getInstance(r3)
            r0 = 1
            r9.LIZ = r0
        L79:
            java.util.Set<java.lang.String> r0 = r9.LIZIZ
            boolean r0 = r0.contains(r10)
            if (r0 == 0) goto L82
            return
        L82:
            int r1 = r10.hashCode()
            r0 = -2100110466(0xffffffff82d2db7e, float:-3.098271E-37)
            if (r1 == r0) goto Lce
            r0 = -187095789(0xfffffffff4d92513, float:-1.3763188E32)
            if (r1 == r0) goto Lc1
            r0 = -65220794(0xfffffffffc1ccf46, float:-3.2568093E36)
            if (r1 != r0) goto L9d
            java.lang.String r0 = "hotsoon_out_feed"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Ld6
        L9d:
            r1 = 0
        L9e:
            r9.LJII = r1
            if (r1 == 0) goto Lc0
            X.13G9 r0 = X.C13G9.LIZIZ
            r0.registerScene(r10, r1)
            java.util.Set<java.lang.String> r0 = r9.LIZIZ
            r0.add(r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "REGISTER -> "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", success"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lc0:
            return
        Lc1:
            java.lang.String r0 = "webcast_inner_feed"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L9d
            X.13Fv r1 = r9.LJIIIIZZ(r10)
            goto L9e
        Lce:
            java.lang.String r0 = "hotsoon_inner_feed"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L9d
        Ld6:
            X.13Fv r1 = r9.LJIIIIZZ(r10)
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService.LJIIJJI(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void LIZJ(int i, final InterfaceC890620Yq1 interfaceC890620Yq1) throws JSONException {
        List<Aweme> items;
        String aid;
        FeedStatus feedStatus;
        Aweme aweme;
        if (!HotsoonVideoInnerFeedReRankAb.LIZ().LIZ()) {
            return;
        }
        LJIIJJI("hotsoon_inner_feed");
        if (interfaceC890620Yq1 != null && (items = interfaceC890620Yq1.getItems()) != null) {
            final ArrayList arrayList = new ArrayList(items);
            double[] dArrLJJIJ = interfaceC890620Yq1.LJJIJ();
            if (dArrLJJIJ == null) {
                dArrLJJIJ = new double[16];
                int i2 = 0;
                do {
                    dArrLJJIJ[i2] = -1.0d;
                    i2++;
                } while (i2 < 16);
            }
            IAwemeActionDataRecorder iAwemeActionDataRecorderLIZ = AwemeActionDataRecorder.LIZ();
            final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme2 = (Aweme) next;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                if (i3 < dArrLJJIJ.length && dArrLJJIJ[i3] != 0.0d) {
                    feedStatus = FeedStatus.ALREADY_SHOW;
                } else {
                    feedStatus = FeedStatus.NOT_SHOW;
                }
                if (aweme2 == null) {
                    aweme = new Aweme();
                } else {
                    aweme = aweme2;
                }
                JSONObject jSONObjectLJJJZ = iAwemeActionDataRecorderLIZ.LJJJZ(iAwemeActionDataRecorderLIZ.LJJJLZIJ(aweme2));
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    jSONObjectLJJJZ.put("show_time", Math.abs(dArrLJJIJ[i3]));
                    jSONObjectLJJJZ.put("cur_index", interfaceC890620Yq1.getCurrentIndex());
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.se.uni2", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                    arrayList2.add(new BaseRankModel(aid, feedStatus, jSONObjectLJJJZ, "hidden", aweme));
                    i3 = i4;
                }
                arrayList2.add(new BaseRankModel(aid, feedStatus, jSONObjectLJJJZ, "hidden", aweme));
                i3 = i4;
            }
            C13G9.LIZIZ.startRankTask("hotsoon_inner_feed", LJIIIZ(this, "hotsoon_inner_feed", i, null, 12), arrayList2, new C13GQ<Aweme>() { // from class: X.13GZ
                @Override // X.C13GQ
                public final void onFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C13GQ
                public final void LIZ(C20022913Fw<Aweme> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    List<BaseRankModel<Aweme>> list = result.LIZ;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((BaseRankModel) it2.next()).getOriginItem());
                    }
                    if (arrayList3.isEmpty()) {
                        return;
                    }
                    UniversalFeedRankService universalFeedRankService = this.LIZ;
                    List<BaseRankModel<Aweme>> list2 = arrayList2;
                    universalFeedRankService.getClass();
                    int iLJIIJ = UniversalFeedRankService.LJIIJ(list2);
                    final ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(arrayList.subList(0, iLJIIJ));
                    arrayList4.addAll(arrayList3);
                    if (arrayList4.isEmpty()) {
                        return;
                    }
                    TransmitHandler transmitHandler = this.LIZ.LJ;
                    final InterfaceC890620Yq1 interfaceC890620Yq12 = interfaceC890620Yq1;
                    transmitHandler.post(new Runnable() { // from class: X.0Yq2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC890620Yq1 interfaceC890620Yq13 = interfaceC890620Yq12;
                            if (interfaceC890620Yq13 != null) {
                                interfaceC890620Yq13.LIZ(arrayList4);
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    public final void LJ(int i, final List originList, final InterfaceC20023513Gc interfaceC20023513Gc) throws JSONException {
        double[] visibleStatus;
        String aid;
        FeedStatus feedStatus;
        Aweme aweme;
        int iIntValue;
        Integer curIndex;
        Intrinsics.checkNotNullParameter(originList, "originList");
        if (!HotsoonVideoOutFeedReRankAb.LIZ().LIZ()) {
            return;
        }
        LJIIJJI("hotsoon_out_feed");
        if (interfaceC20023513Gc == null || (visibleStatus = interfaceC20023513Gc.getVisibleStatus()) == null) {
            visibleStatus = new double[16];
            int i2 = 0;
            do {
                visibleStatus[i2] = -1.0d;
                i2++;
            } while (i2 < 16);
        }
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originList, 10));
        Iterator it = originList.iterator();
        int i3 = 0;
        while (true) {
            String aid2 = null;
            if (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme2 = (Aweme) next;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                if (i3 < visibleStatus.length && visibleStatus[i3] != 0.0d) {
                    feedStatus = FeedStatus.ALREADY_SHOW;
                } else {
                    feedStatus = FeedStatus.NOT_SHOW;
                }
                if (aweme2 == null) {
                    aweme = new Aweme();
                } else {
                    aweme = aweme2;
                }
                IAwemeActionDataRecorder iAwemeActionDataRecorderLIZ = AwemeActionDataRecorder.LIZ();
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                JSONObject jSONObjectLJJJZ = iAwemeActionDataRecorderLIZ.LJJJZ(aid2);
                try {
                    jSONObjectLJJJZ.put("show_time", Math.abs(visibleStatus[i3]));
                    if (interfaceC20023513Gc != null && (curIndex = interfaceC20023513Gc.getCurIndex()) != null) {
                        iIntValue = curIndex.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    jSONObjectLJJJZ.put("cur_index", iIntValue);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.se.uni2", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                }
                arrayList.add(new BaseRankModel(aid, feedStatus, jSONObjectLJJJZ, "hidden", aweme));
                i3 = i4;
            } else {
                C13G9.LIZIZ.startRankTask("hotsoon_out_feed", LJIIIZ(this, "hotsoon_out_feed", i, null, 12), arrayList, new C13GQ<Aweme>() { // from class: X.13Ga
                    public final /* synthetic */ String LJ = "hotsoon_out_feed";

                    @Override // X.C13GQ
                    public final void onFailed(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.C13GQ
                    public final void LIZ(C20022913Fw<Aweme> result) {
                        List<Aweme> listEmptyList;
                        Intrinsics.checkNotNullParameter(result, "result");
                        List<BaseRankModel<Aweme>> list = result.LIZ;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((BaseRankModel) it2.next()).getOriginItem());
                        }
                        if (arrayList2.isEmpty()) {
                            return;
                        }
                        UniversalFeedRankService universalFeedRankService = this.LIZ;
                        List<BaseRankModel<Aweme>> list2 = arrayList;
                        universalFeedRankService.getClass();
                        List<Aweme> listSubList = originList.subList(0, UniversalFeedRankService.LJIIJ(list2));
                        final ArrayList arrayList3 = new ArrayList();
                        if (!listSubList.isEmpty()) {
                            arrayList3.addAll(listSubList);
                        }
                        arrayList3.addAll(arrayList2);
                        if (arrayList3.isEmpty()) {
                            return;
                        }
                        UniversalFeedRankService universalFeedRankService2 = this.LIZ;
                        List<BaseRankModel<Aweme>> list3 = arrayList;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(((BaseRankModel) it3.next()).getOriginItem());
                        }
                        InterfaceC20023513Gc interfaceC20023513Gc2 = interfaceC20023513Gc;
                        if (interfaceC20023513Gc2 == null || (listEmptyList = interfaceC20023513Gc2.LIZ()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        universalFeedRankService2.getClass();
                        if ((!arrayList4.isEmpty()) && (!listEmptyList.isEmpty()) && arrayList4.size() != listEmptyList.size()) {
                            return;
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it4 = arrayList4.iterator();
                        while (true) {
                            String str = "";
                            if (!it4.hasNext()) {
                                break;
                            }
                            String aid3 = ((Aweme) it4.next()).getAid();
                            if (aid3 != null) {
                                str = aid3;
                            }
                            linkedHashSet.add(str);
                        }
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        Iterator<Aweme> it5 = listEmptyList.iterator();
                        while (it5.hasNext()) {
                            String aid4 = it5.next().getAid();
                            if (aid4 == null) {
                                aid4 = "";
                            }
                            linkedHashSet2.add(aid4);
                        }
                        if (!Intrinsics.areEqual(linkedHashSet, linkedHashSet2)) {
                            return;
                        }
                        final UniversalFeedRankService universalFeedRankService3 = this.LIZ;
                        TransmitHandler transmitHandler = universalFeedRankService3.LJ;
                        final InterfaceC20023513Gc interfaceC20023513Gc3 = interfaceC20023513Gc;
                        final String str2 = this.LJ;
                        transmitHandler.post(new Runnable(arrayList3, universalFeedRankService3, str2) { // from class: X.13Gb
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ ArrayList<Aweme> b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC20023513Gc interfaceC20023513Gc4 = this.a;
                                if (interfaceC20023513Gc4 != null) {
                                    interfaceC20023513Gc4.LIZIZ();
                                }
                            }
                        });
                    }
                });
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00af A[Catch: Exception -> 0x00c5, TryCatch #2 {Exception -> 0x00c5, blocks: (B:39:0x009f, B:41:0x00a2, B:42:0x00a4, B:44:0x00af, B:45:0x00b3, B:47:0x00ba, B:48:0x00bc), top: B:97:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba A[Catch: Exception -> 0x00c5, TryCatch #2 {Exception -> 0x00c5, blocks: (B:39:0x009f, B:41:0x00a2, B:42:0x00a4, B:44:0x00af, B:45:0x00b3, B:47:0x00ba, B:48:0x00bc), top: B:97:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r28, final java.lang.ref.WeakReference r29, X.C0LNU r30, org.json.JSONObject r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService.LJFF(int, java.lang.ref.WeakReference, X.0LNU, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C13GR LJIIIZ(com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService r14, java.lang.String r15, int r16, java.lang.String r17, int r18) {
        /*
            r8 = r16
            r0 = r18 & 2
            if (r0 == 0) goto L7
            r8 = -1
        L7:
            r0 = r18 & 4
            if (r0 == 0) goto Ld
            r17 = 0
        Ld:
            r13 = 0
            r14.getClass()
            X.13GR r7 = new X.13GR
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r14.LIZJ
            java.lang.Object r10 = r0.get(r15)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r12 = ""
            if (r10 != 0) goto L20
            r10 = r12
        L20:
            int r0 = r15.hashCode()
            java.lang.String r6 = "hotsoon_out_feed"
            java.lang.String r5 = "webcast_inner_feed"
            java.lang.String r4 = "hotsoon_inner_feed"
            r3 = -65220794(0xfffffffffc1ccf46, float:-3.2568093E36)
            r2 = -187095789(0xfffffffff4d92513, float:-1.3763188E32)
            r1 = -2100110466(0xffffffff82d2db7e, float:-3.098271E-37)
            if (r0 == r1) goto La8
            if (r0 == r2) goto L91
            if (r0 != r3) goto L4f
            boolean r0 = r15.equals(r6)
            if (r0 == 0) goto L4f
            X.13Gh r0 = com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoOutFeedReRankAb.LIZ()
            com.google.gson.JsonObject r0 = r0.LIZLLL()
            if (r0 == 0) goto L4f
            java.lang.String r11 = r0.toString()
            if (r11 != 0) goto L50
        L4f:
            r11 = r12
        L50:
            int r0 = r15.hashCode()
            if (r0 == r1) goto L7f
            if (r0 == r2) goto L70
            if (r0 != r3) goto L8e
            boolean r0 = r15.equals(r6)
            if (r0 == 0) goto L8e
            X.13Gh r0 = com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoOutFeedReRankAb.LIZ()
            int r9 = r0.LJ()
        L68:
            if (r17 == 0) goto L6c
            r12 = r17
        L6c:
            r7.<init>(r8, r9, r10, r11, r12, r13)
            return r7
        L70:
            boolean r0 = r15.equals(r5)
            if (r0 == 0) goto L8e
            X.13Gj r0 = com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb.LIZ()
            int r9 = r0.LJ()
            goto L68
        L7f:
            boolean r0 = r15.equals(r4)
            if (r0 == 0) goto L8e
            X.13Gh r0 = com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoInnerFeedReRankAb.LIZ()
            int r9 = r0.LJ()
            goto L68
        L8e:
            r9 = 30
            goto L68
        L91:
            boolean r0 = r15.equals(r5)
            if (r0 == 0) goto L4f
            X.13Gj r0 = com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb.LIZ()
            com.google.gson.JsonObject r0 = r0.LIZLLL()
            if (r0 == 0) goto L4f
            java.lang.String r11 = r0.toString()
            if (r11 != 0) goto L50
            goto L4f
        La8:
            boolean r0 = r15.equals(r4)
            if (r0 == 0) goto L4f
            X.13Gh r0 = com.ss.android.ugc.aweme.rank.api.ab.HotsoonVideoInnerFeedReRankAb.LIZ()
            com.google.gson.JsonObject r0 = r0.LIZLLL()
            if (r0 == 0) goto L4f
            java.lang.String r11 = r0.toString()
            if (r11 != 0) goto L50
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService.LJIIIZ(com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService, java.lang.String, int, java.lang.String, int):X.13GR");
    }
}
