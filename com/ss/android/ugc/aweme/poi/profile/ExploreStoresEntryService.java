package com.ss.android.ugc.aweme.poi.profile;

import X.C10W6;
import X.C19315810an;
import X.C19408410pj;
import X.C194837114m;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.profile.ExploreStoresEntryService;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ExploreStoresEntryService implements InterfaceC19407610pb {
    public static final ExploreStoresEntryService a = new ExploreStoresEntryService();
    public static IProfileCardEntryView b;
    public static Integer c;
    public static String d;
    public static boolean e;
    public static String f;
    public static final C194837114m g;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.114m] */
    static {
        Intrinsics.checkNotNullExpressionValue(Keva.getRepo("ExploreStoresEntryService"), "getRepo(...)");
        g = new JsEventSubscriber() { // from class: X.114m
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Integer numValueOf;
                String strOptString;
                IProfileCardEntryView iProfileCardEntryView;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "updateProductCount")) {
                    ExploreStoresEntryService exploreStoresEntryService = ExploreStoresEntryService.a;
                    XReadableMap params = jsEvent.getParams();
                    String strOptString2 = null;
                    if (params != null) {
                        numValueOf = Integer.valueOf(XCollectionsKt.optInt(params, "productCount", 0));
                    } else {
                        numValueOf = null;
                    }
                    ExploreStoresEntryService.c = numValueOf;
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        strOptString = XCollectionsKt.optString(params2, "secUserId", "");
                    } else {
                        strOptString = null;
                    }
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null) {
                        strOptString2 = XCollectionsKt.optString(params3, "cardSubTitle", "");
                    }
                    Integer num = ExploreStoresEntryService.c;
                    if (num != null) {
                        num.intValue();
                        boolean zEquals = TextUtils.equals(ExploreStoresEntryService.d, AccountProxyService.userService().getCurUserId());
                        if (TextUtils.equals(strOptString, ExploreStoresEntryService.d)) {
                            Integer num2 = ExploreStoresEntryService.c;
                            if (num2 != null && num2.intValue() == 0 && !zEquals) {
                                IProfileCardEntryView iProfileCardEntryView2 = ExploreStoresEntryService.b;
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            if (strOptString2 != null && (iProfileCardEntryView = ExploreStoresEntryService.b) != null) {
                                iProfileCardEntryView.LJIIIZ(strOptString2);
                            }
                        }
                    }
                }
            }
        };
    }

    public static String LIZLLL(C19408410pj c19408410pj) {
        Object obj;
        Aweme aweme;
        Integer type;
        PoiStruct poiStruct;
        Map<String, Object> map;
        if (c19408410pj != null && (map = c19408410pj.LJ) != null) {
            obj = map.get("PARAM_AWEME");
        } else {
            obj = null;
        }
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            return null;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        int type2 = AnchorBusinessType.POI.getTYPE();
        if (type == null || type.intValue() != type2 || (poiStruct = aweme.getPoiStruct()) == null) {
            return null;
        }
        return poiStruct.getPoiId();
    }

    public static String LJ(C19408410pj c19408410pj) {
        Object obj;
        Aweme aweme;
        Integer type;
        Object objCreateFailure;
        String extra;
        Map<String, Object> map;
        Object obj2 = null;
        if (c19408410pj != null && (map = c19408410pj.LJ) != null) {
            obj = map.get("PARAM_AWEME");
        } else {
            obj = null;
        }
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        if (aweme == null) {
            return null;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        int type2 = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE();
        if (type == null || type.intValue() != type2) {
            return null;
        }
        try {
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                extra = anchorInfo2.getExtra();
            } else {
                extra = null;
            }
            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
            if (poiTradeGoodsLifeComment != null) {
                objCreateFailure = poiTradeGoodsLifeComment.getSpuId();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pr.exp7", "gpro5idfaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (String) obj2;
    }

    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, C19408410pj c19408410pj) {
        String uid;
        String str;
        User user;
        Map<String, Object> map;
        User user2;
        Object obj = null;
        if (c19408410pj != null && (user2 = c19408410pj.LIZJ) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("author_id", uid);
        if (c19408410pj != null && (map = c19408410pj.LJ) != null) {
            obj = map.get("PARAM_AWEME_ID");
        }
        eventMapBuilder.appendParam("item_id", obj);
        eventMapBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilder.appendParam("poi_id", LIZLLL(c19408410pj));
        eventMapBuilder.appendParam("product_id", LJ(c19408410pj));
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null && C19315810an.LIZIZ(user)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_fans", str);
        return eventMapBuilder;
    }

    public static void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        Object objCreateFailure;
        boolean zOptBoolean;
        String str;
        String str2 = "";
        if (e) {
            return;
        }
        try {
            CardEntry cardEntry = c19408410pj.LIZLLL;
            if (cardEntry == null || (str = cardEntry.cardData) == null) {
                str = "";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pr.exp7", "giandtrsreddot", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            zOptBoolean = jSONObject.optBoolean("show_red_dot");
            String strOptString = jSONObject.optString("sub_title");
            if (strOptString != null) {
                str2 = strOptString;
            }
        } else {
            zOptBoolean = false;
        }
        LJII(c19408410pj, iProfileCardEntryView, zOptBoolean, str2);
    }

    public static void LJFF(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        Object objCreateFailure;
        String str;
        if (iProfileCardEntryView != null && !C10W6.LJIL(c19408410pj.LIZJ)) {
            Object obj = null;
            try {
                CardEntry cardEntry = c19408410pj.LIZLLL;
                if (cardEntry != null) {
                    str = cardEntry.cardData;
                } else {
                    str = null;
                }
                JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
                if (jSONObjectOrNull != null) {
                    objCreateFailure = jSONObjectOrNull.optString("release_title");
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pr.exp7", "set3reltit", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            String str2 = (String) obj;
            if (str2 != null && str2.length() != 0) {
                f = str2;
                iProfileCardEntryView.LJIIIZ(str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C19408410pj r7, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r8, boolean r9) {
        /*
            r6 = 0
            if (r7 == 0) goto L61
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.LIZJ
        L5:
            boolean r0 = X.C10W6.LJIL(r0)
            if (r0 != 0) goto L13
            r5 = 0
            if (r9 == 0) goto L14
            if (r8 == 0) goto L13
            r8.LJIILLIIL(r5)
        L13:
            return
        L14:
            if (r7 == 0) goto L17
            goto L19
        L17:
            r0 = r6
            goto L1f
        L19:
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.cardData     // Catch: java.lang.Throwable -> L35
        L1f:
            org.json.JSONObject r1 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L33
            java.lang.String r0 = "favoured_red_dot"
            int r0 = r1.optInt(r0)     // Catch: java.lang.Throwable -> L35
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L35
        L2f:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L35
            goto L48
        L33:
            r1 = r6
            goto L2f
        L35:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.pr.exp7"
            java.lang.String r2 = "uotproreddot"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L48:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4f
            r6 = r1
        L4f:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r8 == 0) goto L13
            if (r6 == 0) goto L5d
            int r1 = r6.intValue()
            r0 = 1
            if (r1 != r0) goto L5d
            r5 = 1
        L5d:
            r8.LJIILLIIL(r5)
            return
        L61:
            r0 = r6
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.profile.ExploreStoresEntryService.LJI(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, boolean):void");
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String secUid;
        b = iProfileCardEntryView;
        User user = c19408410pj.LIZJ;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        d = secUid;
        final JSONObject jSONObject = (JSONObject) IMExtKt.LJIJJLI(new ALambdaS869S0100000_38(c19408410pj, 502), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e2 = exc;
                Intrinsics.checkNotNullParameter(e2, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return Unit.INSTANCE;
            }
        });
        if (iProfileCardEntryView != null) {
            f = c19408410pj.LIZLLL.subtitle;
            iProfileCardEntryView.LIZJ(c19408410pj);
            LIZIZ(iProfileCardEntryView, c19408410pj);
            int iOptInt = 0;
            LJI(c19408410pj, iProfileCardEntryView, false);
            if (jSONObject != null) {
                try {
                    iOptInt = jSONObject.optInt("product_cnt");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pr.exp7", "incarent1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            c = Integer.valueOf(iOptInt);
            Result.m1866constructorimpl(Unit.INSTANCE);
            LJFF(iProfileCardEntryView, c19408410pj);
        }
        return new InterfaceC19408910po(jSONObject) { // from class: X.114l
            public boolean a;

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                ExploreStoresEntryService.b = null;
                EventCenter.unregisterJsEventSubscriber("updateProductCount", ExploreStoresEntryService.g);
            }

            {
                Object objValueOf;
                boolean zBooleanValue;
                if (jSONObject == null) {
                    objValueOf = null;
                } else {
                    try {
                        objValueOf = Boolean.valueOf(jSONObject.optBoolean("enable_preload"));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pr.ExploreStoresEntryService$initCardEntry$3", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        objValueOf = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objValueOf);
                    }
                }
                Result.m1866constructorimpl(objValueOf);
                Boolean bool = (Boolean) (Result.m1872isFailureimpl(objValueOf) ? null : objValueOf);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.a = zBooleanValue;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                Object objCreateFailure;
                String str;
                iProfileCardEntryView2.LIZJ(c19408410pj2);
                ExploreStoresEntryService exploreStoresEntryService = ExploreStoresEntryService.a;
                ExploreStoresEntryService.LIZIZ(iProfileCardEntryView2, c19408410pj2);
                boolean zBooleanValue = false;
                ExploreStoresEntryService.LJI(c19408410pj2, iProfileCardEntryView2, false);
                Object obj = null;
                try {
                    CardEntry cardEntry = c19408410pj2.LIZLLL;
                    if (cardEntry != null) {
                        str = cardEntry.cardData;
                    } else {
                        str = null;
                    }
                    JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
                    if (jSONObjectOrNull != null) {
                        objCreateFailure = Boolean.valueOf(jSONObjectOrNull.optBoolean("enable_preload"));
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pr.ExploreStoresEntryService$initCardEntry$3", "oucarep", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                this.a = zBooleanValue;
                ExploreStoresEntryService exploreStoresEntryService2 = ExploreStoresEntryService.a;
                ExploreStoresEntryService.LJFF(iProfileCardEntryView2, c19408410pj2);
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZLLL(X.C19408410pj r7, com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int[] r1 = X.C0UIO.LIZ
                    int r0 = r8.ordinal()
                    r1 = r1[r0]
                    r0 = 1
                    r5 = 0
                    if (r1 != r0) goto L48
                    if (r7 == 0) goto L14
                    goto L16
                L14:
                    r0 = r5
                    goto L1c
                L16:
                    com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> L2e
                    if (r0 == 0) goto L14
                    java.lang.String r0 = r0.cardData     // Catch: java.lang.Throwable -> L2e
                L1c:
                    org.json.JSONObject r1 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> L2e
                    if (r1 == 0) goto L2c
                    java.lang.String r0 = "favoured_red_dot_show"
                    java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L2e
                L28:
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2e
                    goto L41
                L2c:
                    r1 = r5
                    goto L28
                L2e:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.p.pr.ExploreStoresEntryService$initCardEntry$3"
                    java.lang.String r2 = "getCardReportData"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L41:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                    if (r0 != 0) goto L48
                    return r1
                L48:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C194836114l.LIZLLL(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent):java.lang.Object");
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                String uid;
                String str;
                String str2;
                String uid2;
                String str3;
                Object obj;
                String str4;
                User user2;
                Map<String, Object> map;
                User user3;
                CardEntry cardEntry;
                User user4;
                CardEntry cardEntry2;
                User user5;
                if (z) {
                    ExploreStoresEntryService exploreStoresEntryService = ExploreStoresEntryService.a;
                    String uid3 = null;
                    if (c19408410pj2 != null && (user5 = c19408410pj2.LIZJ) != null) {
                        uid = user5.getUid();
                    } else {
                        uid = null;
                    }
                    if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("entrance_location", str);
                    eventMapBuilderNewBuilder.appendParam("entrance_type", "card");
                    if (c19408410pj2 != null && (cardEntry2 = c19408410pj2.LIZLLL) != null) {
                        str2 = cardEntry2.subtitle;
                    } else {
                        str2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("notice_name", str2);
                    if (c19408410pj2 != null && (user4 = c19408410pj2.LIZJ) != null) {
                        uid2 = user4.getUid();
                    } else {
                        uid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", uid2);
                    if (c19408410pj2 != null && (cardEntry = c19408410pj2.LIZLLL) != null) {
                        str3 = cardEntry.title;
                    } else {
                        str3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("title_name", str3);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("show_tandian_entrance", mapBuilder);
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", str);
                    if (c19408410pj2 != null && (user3 = c19408410pj2.LIZJ) != null) {
                        uid3 = user3.getUid();
                    }
                    eventMapBuilderNewBuilder2.appendParam("to_user_id", uid3);
                    eventMapBuilderNewBuilder2.appendParam("product_cnt", ExploreStoresEntryService.c);
                    String str5 = "";
                    if (c19408410pj2 == null || (map = c19408410pj2.LJ) == null || (obj = map.get("PARAM_ENTER_FROM")) == null) {
                        obj = "";
                    }
                    eventMapBuilderNewBuilder2.appendParam("personal_enter_page", obj);
                    if (ExploreStoresEntryService.e) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    eventMapBuilderNewBuilder2.appendParam("has_red_point", str4);
                    String str6 = ExploreStoresEntryService.f;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    eventMapBuilderNewBuilder2.appendParam("text_content", str5);
                    ExploreStoresEntryService.LIZ(eventMapBuilderNewBuilder2, c19408410pj2);
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    C1002310c54.LIZJ("life_homepage_showcase_show", mapBuilder2);
                    if (this.a && c19408410pj2 != null && (user2 = c19408410pj2.LIZJ) != null && !C10W6.LJIL(user2)) {
                        IHunterPreActiveService.LIZ.getClass();
                        C1561810qdU.LIZIZ.LIZ("poi_shopwindow_show", "homepage_card_entry", new ArrayList());
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:74:0x011d  */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJFF(final X.C19408410pj r18, final com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r19, androidx.fragment.app.FragmentActivity r20) {
                /*
                    Method dump skipped, instructions count: 662
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C194836114l.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                User user2;
                if (this.a) {
                    if (z2) {
                        if (z) {
                            ExploreStoresEntryService exploreStoresEntryService = ExploreStoresEntryService.a;
                            if (c19408410pj2 != null && (user2 = c19408410pj2.LIZJ) != null && !C10W6.LJIL(user2)) {
                                IHunterPreActiveService.LIZ.getClass();
                                C1561810qdU.LIZIZ.LIZ("poi_shopwindow_show", "homepage_card_entry", new ArrayList());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else if (z2) {
                    return;
                }
                ExploreStoresEntryService.LJII(c19408410pj2, iProfileCardEntryView2, false, "");
            }
        };
    }

    public static void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, String str) {
        User user;
        String str2;
        CardEntry cardEntry;
        CardEntry cardEntry2;
        String str3 = null;
        if (c19408410pj != null) {
            user = c19408410pj.LIZJ;
        } else {
            user = null;
        }
        if (C10W6.LJIL(user)) {
            e = z;
            if (z) {
                str2 = str;
            } else if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
                str2 = cardEntry.subtitle;
            } else {
                str2 = null;
            }
            f = str2;
            if (z) {
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.LJIIIZ(str);
                    iProfileCardEntryView.LJIILLIIL(true);
                    return;
                }
                return;
            }
            if (iProfileCardEntryView == null) {
                return;
            }
            if (c19408410pj != null && (cardEntry2 = c19408410pj.LIZLLL) != null) {
                str3 = cardEntry2.subtitle;
            }
            iProfileCardEntryView.LJIIIZ(str3);
            iProfileCardEntryView.LJIILLIIL(false);
        }
    }
}
