package kotlin.jvm.internal;

import X.C0G8Q;
import X.C1811500x8D;
import X.C1817910xIY;
import X.C1818020xIj;
import X.C1818250xJ6;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824690xTU;
import X.C1825690xV6;
import X.C1826830xWw;
import X.C1827020xXF;
import X.C1827040xXH;
import X.C419701dQ;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xferrari.network.utils.XQExceptionMonitor;
import com.bytedance.android.xferrari.network.utils.XQNetException;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.sticker.favorite.FavoriteSticker;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS60S0210000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        ((FavoriteSticker) aLambdaS60S0210000_36.l1).e.LIZJ((Effect) aLambdaS60S0210000_36.l0, !aLambdaS60S0210000_36.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        C1824690xTU c1824690xTULIZLLL;
        Throwable th = (Throwable) obj;
        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            c1824690xTULIZLLL = C1827020xXF.LIZIZ(th);
        } else {
            c1824690xTULIZLLL = C1827020xXF.LIZLLL(th);
        }
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS60S0210000_36.l0, c1824690xTULIZLLL, null, aLambdaS60S0210000_36.z2);
        String str = c1824690xTULIZLLL.LIZIZ;
        Intrinsics.checkNotNull(th);
        XQExceptionMonitor.LIZIZ(str, new XQNetException(th));
        ((BehaviorSubject) aLambdaS60S0210000_36.l1).onNext(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        ((CombinedLoader) aLambdaS60S0210000_36.l1).LJIIJJI.put((Loader) aLambdaS60S0210000_36.l0, ProfileManager.VERSION);
        ((CombinedLoader) aLambdaS60S0210000_36.l1).LJIIJ.put((Loader) aLambdaS60S0210000_36.l0, (List) obj);
        ((CombinedLoader) aLambdaS60S0210000_36.l1).LJFF(aLambdaS60S0210000_36.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        Throwable th = (Throwable) obj;
        ((CombinedLoader) aLambdaS60S0210000_36.l1).LJIIJJI.put((Loader) aLambdaS60S0210000_36.l0, "0");
        ((CombinedLoader) aLambdaS60S0210000_36.l1).LJFF(aLambdaS60S0210000_36.z2);
        CombinedLoader combinedLoader = (CombinedLoader) aLambdaS60S0210000_36.l1;
        Intrinsics.checkNotNull(th);
        combinedLoader.LIZJ(th, aLambdaS60S0210000_36.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS60S0210000_36.l0);
        GenericEffectPanelMob.LIZ(((GenericEffectPanelMobHelper) aLambdaS60S0210000_36.l1).a, creativeMobEvent);
        creativeMobEvent.appendParam("is_tab_click", Boolean.valueOf(aLambdaS60S0210000_36.z2));
        creativeMobEvent.appendParam("panel_type", "main_panel");
        ((GenericEffectPanelMobHelper) aLambdaS60S0210000_36.l1).LJIILJJIL(creativeMobEvent);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((GenericEffectPanelMobHelper) aLambdaS60S0210000_36.l1).d);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS60S0210000_36 r11, java.lang.Object r12) {
        /*
            X.0xXH r12 = (X.C1827040xXH) r12
            int r1 = r12.LIZ
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 == r0) goto L1c
            kotlin.Lazy r0 = com.bytedance.android.xferrari.network.XQNetworkUtils.LIZ
            java.lang.Object r3 = r11.l0
            com.bytedance.android.xferrari.network.INetworkCallBack r3 = (com.bytedance.android.xferrari.network.INetworkCallBack) r3
            X.0xTU r2 = X.C1827020xXF.LIZ(r1)
            java.util.List<com.bytedance.android.xferrari.network.XQNameValuePair> r1 = r12.LIZIZ
            boolean r0 = r11.z2
            com.bytedance.android.xferrari.network.XQNetworkUtils.LIZ(r3, r2, r1, r0)
        L19:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1c:
            kotlin.Lazy r0 = com.bytedance.android.xferrari.network.XQNetworkUtils.LIZ     // Catch: java.lang.Throwable -> L74
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.lang.Throwable -> L74
            java.lang.Object r1 = r11.l0     // Catch: java.lang.Throwable -> L74
            com.bytedance.android.xferrari.network.INetworkCallBack r1 = (com.bytedance.android.xferrari.network.INetworkCallBack) r1     // Catch: java.lang.Throwable -> L74
            java.lang.Object r0 = r11.l1     // Catch: java.lang.Throwable -> L74
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0     // Catch: java.lang.Throwable -> L74
            java.lang.Object r4 = com.bytedance.android.xferrari.network.XQNetworkUtils.LJI(r12, r1, r0)     // Catch: java.lang.Throwable -> L74
            boolean r0 = r4 instanceof com.bytedance.android.xferrari.network.ResultData
            if (r0 == 0) goto L5c
            r1 = r4
            com.bytedance.android.xferrari.network.ResultData r1 = (com.bytedance.android.xferrari.network.ResultData) r1
            int r0 = r1.getErr_no()
            if (r0 == 0) goto L5c
            java.lang.Object r2 = r11.l0
            com.bytedance.android.xferrari.network.INetworkCallBack r2 = (com.bytedance.android.xferrari.network.INetworkCallBack) r2
            X.0xTU r3 = new X.0xTU
            int r4 = r1.getErr_no()
            java.lang.String r5 = r1.getMessage()
            java.lang.String r6 = r1.getErr_tips()
            r7 = 0
            r8 = 0
            r10 = 56
            r9 = r8
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.util.List<com.bytedance.android.xferrari.network.XQNameValuePair> r1 = r12.LIZIZ
            boolean r0 = r11.z2
            com.bytedance.android.xferrari.network.XQNetworkUtils.LIZ(r2, r3, r1, r0)
            goto L19
        L5c:
            java.lang.Object r3 = r11.l0
            com.bytedance.android.xferrari.network.INetworkCallBack r3 = (com.bytedance.android.xferrari.network.INetworkCallBack) r3
            java.util.List<com.bytedance.android.xferrari.network.XQNameValuePair> r2 = r12.LIZIZ
            boolean r0 = r11.z2
            if (r0 == 0) goto L70
            kotlin.jvm.internal.ALambdaS310S0300000_36 r1 = new kotlin.jvm.internal.ALambdaS310S0300000_36
            r0 = 2
            r1.<init>(r3, r4, r2, r0)
            X.C1822620xQ9.LIZLLL(r1)
            goto L19
        L70:
            r3.onSuccess(r4, r2)
            goto L19
        L74:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.xf.n.XQNetworkUtils$executeGet$2"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0xTU r3 = X.C1827020xXF.LIZJ(r4)
            kotlin.Lazy r0 = com.bytedance.android.xferrari.network.XQNetworkUtils.LIZ
            java.lang.Object r2 = r11.l0
            com.bytedance.android.xferrari.network.INetworkCallBack r2 = (com.bytedance.android.xferrari.network.INetworkCallBack) r2
            java.util.List<com.bytedance.android.xferrari.network.XQNameValuePair> r1 = r12.LIZIZ
            boolean r0 = r11.z2
            com.bytedance.android.xferrari.network.XQNetworkUtils.LIZ(r2, r3, r1, r0)
            java.lang.String r1 = r3.LIZIZ
            com.bytedance.android.xferrari.network.utils.XQNetException r0 = new com.bytedance.android.xferrari.network.utils.XQNetException
            r0.<init>(r4)
            com.bytedance.android.xferrari.network.utils.XQExceptionMonitor.LIZIZ(r1, r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS60S0210000_36.invoke$0(kotlin.jvm.internal.ALambdaS60S0210000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        ResultData resultData;
        int err_no;
        C1827040xXH c1827040xXH = (C1827040xXH) obj;
        int i = c1827040xXH.LIZ;
        if (i != 200) {
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS60S0210000_36.l0, C1827020xXF.LIZ(i), c1827040xXH.LIZIZ, aLambdaS60S0210000_36.z2);
        } else {
            try {
                Lazy lazy2 = XQNetworkUtils.LIZ;
                Intrinsics.checkNotNull(c1827040xXH);
                Object objLJI = XQNetworkUtils.LJI(c1827040xXH, (INetworkCallBack) aLambdaS60S0210000_36.l0, (Type) aLambdaS60S0210000_36.l1);
                if ((objLJI instanceof ResultData) && (err_no = (resultData = (ResultData) objLJI).getErr_no()) != 0) {
                    INetworkCallBack iNetworkCallBack = (INetworkCallBack) aLambdaS60S0210000_36.l0;
                    int err_no2 = resultData.getErr_no();
                    String message = resultData.getMessage();
                    String err_tips = resultData.getErr_tips();
                    String check_msg = resultData.getCheck_msg();
                    if (check_msg == null) {
                        check_msg = "";
                    }
                    XQNetworkUtils.LIZ(iNetworkCallBack, new C1824690xTU(err_no2, message, err_tips, 0, null, check_msg, 24), c1827040xXH.LIZIZ, aLambdaS60S0210000_36.z2);
                    XQNetworkUtils.LJIIIIZZ(err_no, resultData.getSchema());
                } else {
                    INetworkCallBack iNetworkCallBack2 = (INetworkCallBack) aLambdaS60S0210000_36.l0;
                    List<XQNameValuePair> list = c1827040xXH.LIZIZ;
                    if (aLambdaS60S0210000_36.z2) {
                        C1822620xQ9.LIZLLL(new ALambdaS310S0300000_36(iNetworkCallBack2, (INetworkCallBack<Object>) objLJI, list, (List<? extends XQNameValuePair>) 2));
                    } else {
                        iNetworkCallBack2.onSuccess(objLJI, list);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.xf.n.XQNetworkUtils$executePost$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C1824690xTU c1824690xTULIZJ = C1827020xXF.LIZJ(th);
                Lazy lazy3 = XQNetworkUtils.LIZ;
                XQNetworkUtils.LIZ((INetworkCallBack) aLambdaS60S0210000_36.l0, c1824690xTULIZJ, c1827040xXH.LIZIZ, aLambdaS60S0210000_36.z2);
                XQExceptionMonitor.LIZIZ(c1824690xTULIZJ.LIZIZ, new XQNetException(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        ServerRoom serverRoom;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inLiveBroadCast = ");
        sb.append(zBooleanValue);
        sb.append(", isXrNotificatiionSupposeShow = ");
        sb.append(((XrBaseRingManager) aLambdaS60S0210000_36.l1).LJ);
        sb.append(", enablePreJoinRoom = ");
        sb.append(aLambdaS60S0210000_36.z2);
        String roomId = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", StringBuilderCache.release(sb), 1);
        if (((XrBaseRingManager) aLambdaS60S0210000_36.l1).LJ) {
            if (!zBooleanValue) {
                C1818020xIj c1818020xIj = C1818020xIj.LIZIZ;
                boolean z = aLambdaS60S0210000_36.z2;
                String callerId = String.valueOf(((C1811500x8D) aLambdaS60S0210000_36.l0).LIZ);
                c1818020xIj.getClass();
                Intrinsics.checkNotNullParameter(callerId, "callerId");
                C1818250xJ6 c1818250xJ6 = c1818020xIj.LIZ;
                c1818250xJ6.getClass();
                if (z) {
                    XRLiveCoreController.a.LJIIIIZZ(callerId, true);
                    QmiHandler.removeCallbacks2(c1818250xJ6.LIZ, c1818250xJ6.LIZIZ);
                }
                if (aLambdaS60S0210000_36.z2) {
                    XRLiveCoreController.a.getClass();
                    IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                    if (iXRLiveCore != null) {
                        iXRLiveCore.registerLiveCoreListener((C1817910xIY) ((XrBaseRingManager) aLambdaS60S0210000_36.l1).LJIIL.getValue());
                    }
                } else if (C419701dQ.LIZ()) {
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseRingManager", "onRing: enablePreInitRtcEngine = true", 1);
                    XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
                    XrRoomInfo xrRoomInfo = ((XrBaseRingManager) aLambdaS60S0210000_36.l1).LJFF;
                    if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                        roomId = serverRoom.getRoomId();
                    }
                    xRLiveCoreController.LJI(roomId);
                    AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = AFLambdaS394S0000000_36.get$arr$(4);
                    xRLiveCoreController.getClass();
                    XRLiveCoreController.LJIIIZ("initInRingManager", aFLambdaS394S0000000_36);
                }
                ((XrBaseRingManager) aLambdaS60S0210000_36.l1).LJI = true;
            } else {
                ((XrBaseRingManager) aLambdaS60S0210000_36.l1).LJI = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS60S0210000_36 aLambdaS60S0210000_36, Object obj) {
        Effect effect;
        ArrayList arrayList;
        CKGenericTemplateModel genericTemplateModel;
        Map<String, Object> mapEmptyMap;
        CKGenericTemplateModel genericTemplateModel2;
        FavoriteGenericEffectViewModel favoriteGenericEffectViewModel = (FavoriteGenericEffectViewModel) aLambdaS60S0210000_36.l1;
        GenericEffectPanelModel genericEffectPanelModel = (GenericEffectPanelModel) aLambdaS60S0210000_36.l0;
        boolean z = aLambdaS60S0210000_36.z2;
        favoriteGenericEffectViewModel.getClass();
        if (genericEffectPanelModel instanceof C1826830xWw) {
            C1826830xWw c1826830xWw = (C1826830xWw) genericEffectPanelModel;
            GenericTemplate genericTemplate = c1826830xWw.LJIIIIZZ;
            if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GenericTemplate genericTemplate2 = c1826830xWw.LJIIIIZZ;
                if (genericTemplate2 == null || (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) == null || (mapEmptyMap = genericTemplateModel2.getBusiness_data()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
                linkedHashMap.put("is_collected", Boolean.valueOf(z));
                genericTemplateModel.setBusiness_data(linkedHashMap);
            }
        } else if ((genericEffectPanelModel instanceof C0G8Q) && (effect = ((C0G8Q) genericEffectPanelModel).LJIIIIZZ) != null) {
            effect.set_collected(z);
        }
        favoriteGenericEffectViewModel.clearData();
        if (z) {
            arrayList = new ArrayList();
            GenericEffectPanelModel genericEffectPanelModelBl1 = FavoriteGenericEffectViewModel.bl1(genericEffectPanelModel);
            genericEffectPanelModelBl1.LJII = "favorite";
            arrayList.add(genericEffectPanelModelBl1);
            List<GenericEffectPanelModel> value = favoriteGenericEffectViewModel.u.getValue();
            if (value == null) {
                value = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(value);
        } else {
            arrayList = new ArrayList();
            List<GenericEffectPanelModel> value2 = favoriteGenericEffectViewModel.u.getValue();
            if (value2 != null) {
                for (GenericEffectPanelModel genericEffectPanelModel2 : value2) {
                    if (!Intrinsics.areEqual(genericEffectPanelModel2.getEffectId(), genericEffectPanelModel.getEffectId())) {
                        arrayList.add(genericEffectPanelModel2);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<GenericEffectPanelModel> value3 = favoriteGenericEffectViewModel.s.getValue();
        if (value3 != null && !value3.isEmpty()) {
            arrayList2.add(new C1825690xV6("title_used_sticker", 6));
            List<GenericEffectPanelModel> value4 = favoriteGenericEffectViewModel.s.getValue();
            if (value4 == null) {
                value4 = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList2.addAll(value4);
            if (!arrayList.isEmpty()) {
                arrayList2.add(new C1825690xV6("title_favorite_sticker", 6));
            }
        }
        arrayList2.addAll(arrayList);
        favoriteGenericEffectViewModel.f13300t.setValue(arrayList);
        favoriteGenericEffectViewModel.Zk1(arrayList2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0210000_36(Map map, Map<String, String> map2, GenericEffectPanelMobHelper genericEffectPanelMobHelper, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = map;
        this.l1 = map2;
        this.z2 = genericEffectPanelMobHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0210000_36(CombinedLoader combinedLoader, CombinedLoader<Object> combinedLoader2, Loader<?, Object> loader, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = combinedLoader;
        this.l0 = combinedLoader2;
        this.z2 = loader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0210000_36(INetworkCallBack iNetworkCallBack, INetworkCallBack<Object> iNetworkCallBack2, boolean z, Type type) {
        super(1);
        this.$t = type;
        this.l0 = iNetworkCallBack;
        this.z2 = iNetworkCallBack2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0210000_36(FavoriteSticker favoriteSticker, Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = favoriteSticker;
        this.l0 = effect;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0210000_36(FavoriteGenericEffectViewModel favoriteGenericEffectViewModel, GenericEffectPanelModel genericEffectPanelModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = favoriteGenericEffectViewModel;
        this.l0 = genericEffectPanelModel;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0210000_36(XrBaseRingManager xrBaseRingManager, boolean z, C1811500x8D c1811500x8D, int i) {
        super(1);
        this.$t = i;
        this.l1 = xrBaseRingManager;
        this.z2 = z;
        this.l0 = c1811500x8D;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0210000_36(INetworkCallBack iNetworkCallBack, INetworkCallBack<Object> iNetworkCallBack2, boolean z, BehaviorSubject<Boolean> behaviorSubject) {
        super(1);
        this.$t = behaviorSubject;
        this.l0 = iNetworkCallBack;
        this.z2 = iNetworkCallBack2;
        this.l1 = z;
    }
}
