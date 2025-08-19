package com.ss.android.ugc.aweme.share;

import X.AbstractC20647815k9;
import X.AbstractC20650215kX;
import X.C20648215kD;
import X.C20648415kF;
import X.C20650515ka;
import X.C20650815kd;
import X.C2226908hE;
import X.InterfaceC20650615kb;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV1;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS89S0201000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class ShareQrCodeManager {
    public static long LIZIZ;
    public static final ShareQrCodeManager LIZ = new ShareQrCodeManager();
    public static final Map<Integer, QRCodeInfo> LIZJ = new LinkedHashMap();
    public static final Map<Integer, List<InterfaceC20650615kb>> LIZLLL = new LinkedHashMap();

    public static void LJIIIZ(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("isCache", !z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.ShareQrCodeManager", "com.ss.android.ugc.aweme.share.ShareQrCodeManager", "mobQrcodeCached", "(Z)V", "0");
    }

    public static QRCodeInfo LIZLLL(QrCodeMessage qrMessage) {
        Intrinsics.checkNotNullParameter(qrMessage, "qrMessage");
        QRCodeInfo qRCodeInfo = (QRCodeInfo) ((LinkedHashMap) LIZJ).get(Integer.valueOf(qrMessage.hashCode()));
        if (qRCodeInfo != null) {
            LJIIIZ(true);
            return qRCodeInfo;
        }
        LJIIIZ(false);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap] */
    public static Bitmap LJ(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZ2 = config.LJ.LIZ(config);
        objectRef.element = LIZ2;
        if (LIZ2 != 0) {
            C20648215kD.LJ(config.LJIIL, "share_qr_code_gen_bitmap", null, 6);
            return (Bitmap) objectRef.element;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20648215kD c20648215kD = config.LJIIL;
        c20648215kD.LIZJ("share_qr_code_gen_bitmap", c20648215kD.toString());
        ViewGroup viewGroupLIZIZ = config.LJ.LIZIZ(config);
        if (viewGroupLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get save view time ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb));
            ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewGroupLIZIZ.getWidth(), viewGroupLIZIZ.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            viewGroupLIZIZ.draw(canvas);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create bitmap time ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb2));
        } else {
            viewGroupLIZIZ = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("get save bitmap time ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb3));
        if (objectRef.element == 0) {
            C20648215kD.LIZIZ(config.LJIIL, "share_qr_code_gen_bitmap", null, 6);
        } else {
            C20648215kD.LJ(config.LJIIL, "share_qr_code_gen_bitmap", null, 6);
        }
        config.getDymModel().LIZLLL = viewGroupLIZIZ;
        return (Bitmap) objectRef.element;
    }

    public static void LJFF(final Function1 listener, final ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIIIZZ(config, new AbstractC20650215kX() { // from class: X.0eTl
            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load view time ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb));
                    listener.invoke(ShareQrCodeManager.LJ(config));
                }
            }
        });
    }

    public static void LIZIZ(ShareQrcodeConfig config, AbstractC20650215kX listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ = System.currentTimeMillis();
        LJI(config, "all");
        config.getDymModel().LJFF = false;
        config.LJ.LJ(config);
        LJIIIIZZ(config, listener);
    }

    public static ViewGroup LJI(ShareQrcodeConfig config, String viewType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        if (!Intrinsics.areEqual(viewType, "all") && ((LinkedHashMap) config.getDymModel().LIZIZ).get(viewType) != null) {
            return (ViewGroup) ((LinkedHashMap) config.getDymModel().LIZIZ).get(viewType);
        }
        LJII(config, viewType, new ALambdaS926S0100000_42(config, 480));
        if (!Intrinsics.areEqual(viewType, "all")) {
            return (ViewGroup) ((LinkedHashMap) config.getDymModel().LIZIZ).get(viewType);
        }
        return null;
    }

    public final synchronized boolean LIZ(QrCodeMessage qrMessage, InterfaceC20650615kb listener) {
        boolean z;
        Intrinsics.checkNotNullParameter(qrMessage, "qrMessage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<Integer, List<InterfaceC20650615kb>> map = LIZLLL;
        z = !map.containsKey(Integer.valueOf(qrMessage.hashCode()));
        if (z) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(listener);
            map.put(Integer.valueOf(qrMessage.hashCode()), arrayList);
        } else {
            List arrayList2 = (List) ((LinkedHashMap) map).get(Integer.valueOf(qrMessage.hashCode()));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            arrayList2.add(listener);
        }
        return z;
    }

    public final void LJIIJ(QrCodeMessage qrMessage, QRCodeInfo qrInfo) {
        List<InterfaceC20650615kb> arrayList;
        Intrinsics.checkNotNullParameter(qrMessage, "qrMessage");
        Intrinsics.checkNotNullParameter(qrInfo, "qrInfo");
        UrlModel urlModelLJJLJ = qrInfo.LJJLJ();
        List<String> urlList = null;
        if (urlModelLJJLJ != null) {
            urlList = urlModelLJJLJ.getUrlList();
        }
        synchronized (this) {
            Map<Integer, List<InterfaceC20650615kb>> map = LIZLLL;
            arrayList = (List) ((LinkedHashMap) map).get(Integer.valueOf(qrMessage.hashCode()));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            map.remove(Integer.valueOf(qrMessage.hashCode()));
        }
        if (urlList == null) {
            CrashlyticsWrapper.log("ShareQrCodeManger", "qr data load fail");
            for (InterfaceC20650615kb interfaceC20650615kb : arrayList) {
                CrashlyticsWrapper.log("ShareQrCodeManger", "qr data sub load fail");
                interfaceC20650615kb.onFailed();
            }
            return;
        }
        Iterator<String> it = urlList.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                qrInfo.e = PlatformAbility.LIZIZ.getSpecAct().getServerTime() * 1000;
                LIZJ.put(Integer.valueOf(qrMessage.hashCode()), qrInfo);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC20650615kb) it2.next()).LIZ(qrInfo);
                }
                return;
            }
        }
        CrashlyticsWrapper.log("ShareQrCodeManger", "qr data load fail");
        for (InterfaceC20650615kb interfaceC20650615kb2 : arrayList) {
            CrashlyticsWrapper.log("ShareQrCodeManger", "qr data sub load fail");
            interfaceC20650615kb2.onFailed();
        }
    }

    public static void LJIIIIZZ(ShareQrcodeConfig shareQrcodeConfig, final AbstractC20650215kX listener) throws JSONException {
        final int i;
        final int iIntValue;
        final int iIntValue2;
        final ShareQrcodeConfig config = shareQrcodeConfig;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C20648215kD c20648215kD = config.LJIIL;
        c20648215kD.LIZJ("share_qr_code_load_view", c20648215kD.toString());
        QrCodeDynamicModel dymModel = config.getDymModel();
        if (dymModel.LJFF) {
            C20648415kF.LIZLLL(config.LIZIZ, System.currentTimeMillis() - LIZIZ, "qrcode", "qrcode_cache");
            listener.LIZIZ(-1, true);
            return;
        }
        final C20648215kD c20648215kD2 = config.LJIIL;
        final AbstractC20650215kX abstractC20650215kX = new AbstractC20650215kX() { // from class: X.15kY
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i2, boolean z) {
                listener.LIZ(i2, z);
                if (z) {
                    C20648215kD.LIZIZ(c20648215kD2, "share_qr_code_load_view", null, 6);
                }
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i2, boolean z) {
                listener.LIZIZ(i2, z);
                if (z) {
                    C20648215kD.LJ(c20648215kD2, "share_qr_code_load_view", null, 6);
                }
            }
        };
        dymModel.LJFF = true;
        Map<C20650815kd, Integer> map = config.LJFF;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final int size = map.size() + (config.LJIIIZ.LIZ ? 1 : 0);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (config.LJIIIZ.LIZ) {
            C20648215kD c20648215kD3 = config.LJIIL;
            c20648215kD3.LIZJ("share_qr_code_load_outer_img", c20648215kD3.toString());
            C20650515ka c20650515ka = config.LJIIIZ;
            intRef = intRef;
            intRef2 = intRef2;
            abstractC20650215kX = abstractC20650215kX;
            config = config;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.share.ShareQrCodeManager$loadImageFromUrl$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Ref.IntRef intRef3 = intRef;
                    int i2 = intRef3.element + 1;
                    intRef3.element = i2;
                    if (i2 + intRef2.element == size) {
                        abstractC20650215kX.LIZIZ(0, true);
                    }
                    C20648215kD.LJ(config.LJIIL, "share_qr_code_load_outer_img", null, 6);
                    return Unit.INSTANCE;
                }
            };
            i = size;
            Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.share.ShareQrCodeManager$loadImageFromUrl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    CrashlyticsWrapper.log("ShareQrCodeManger", "outside load fail");
                    int i2 = intRef.element;
                    Ref.IntRef intRef3 = intRef2;
                    int i3 = intRef3.element + 1;
                    intRef3.element = i3;
                    if (i2 + i3 == size) {
                        abstractC20650215kX.LIZ(0, true);
                    }
                    C20648215kD.LIZIZ(config.LJIIL, "share_qr_code_load_outer_img", null, 6);
                    booleanRef.element = true;
                    return Unit.INSTANCE;
                }
            };
            synchronized (c20650515ka) {
                if (!c20650515ka.LIZ) {
                    function0.invoke();
                } else {
                    Boolean bool = c20650515ka.LIZIZ;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            function0.invoke();
                        } else {
                            function02.invoke();
                        }
                    } else {
                        c20650515ka.LIZJ = function0;
                        c20650515ka.LIZLLL = function02;
                    }
                }
            }
        } else {
            i = size;
        }
        for (C20650815kd c20650815kd : map.keySet()) {
            final List<String> list = c20650815kd.LIZ;
            Integer num = map.get(c20650815kd);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.15ke
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<String> it) {
                    QRCodeInfo qRCodeInfo;
                    String shareScene;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list2 = list;
                    if (list2 != null && !list2.isEmpty()) {
                        if (Intrinsics.areEqual(list, C20652715kw.LIZ.LIZ)) {
                            C20648215kD c20648215kD4 = config.LJIIL;
                            c20648215kD4.LIZJ("share_qr_code_request_qr_info", c20648215kD4.toString());
                            ShareQrCodeManager shareQrCodeManager = ShareQrCodeManager.LIZ;
                            final ShareQrcodeConfig shareQrcodeConfig2 = config;
                            final int i2 = iIntValue;
                            InterfaceC20650615kb interfaceC20650615kb = new InterfaceC20650615kb() { // from class: X.15kQ
                                @Override // X.InterfaceC20650615kb
                                public final void onFailed() {
                                    C20648215kD.LIZIZ(shareQrcodeConfig2.LJIIL, "share_qr_code_request_qr_info", null, 6);
                                    it.onError(new Throwable("qrcode_info_error"));
                                }

                                @Override // X.InterfaceC20650615kb
                                public final void LIZ(QRCodeInfo qrCodeInfo) {
                                    List<String> urlList;
                                    String str;
                                    Intrinsics.checkNotNullParameter(qrCodeInfo, "qrCodeInfo");
                                    UrlModel urlModelLJJLJ = qrCodeInfo.LJJLJ();
                                    if (urlModelLJJLJ != null) {
                                        urlList = urlModelLJJLJ.getUrlList();
                                    } else {
                                        urlList = null;
                                    }
                                    C20648215kD.LJ(shareQrcodeConfig2.LJIIL, "share_qr_code_request_qr_info", null, 6);
                                    if (urlList == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) == null) {
                                        str = "";
                                    }
                                    C2226908hE c2226908hE = new C2226908hE(str, urlList);
                                    int i3 = i2;
                                    ShareQrcodeConfig shareQrcodeConfig3 = shareQrcodeConfig2;
                                    ObservableEmitter<String> observableEmitter = it;
                                    Intrinsics.checkNotNull(observableEmitter);
                                    ShareQrCodeManager.LIZJ(c2226908hE, i3, shareQrcodeConfig3, observableEmitter);
                                }
                            };
                            QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(shareQrcodeConfig2.LIZJ);
                            if (qRCodeInfoLIZLLL != null) {
                                interfaceC20650615kb.LIZ(qRCodeInfoLIZLLL);
                                return;
                            }
                            if (!shareQrCodeManager.LIZ(shareQrcodeConfig2.LIZJ, interfaceC20650615kb)) {
                                return;
                            }
                            QRCodeInfo qRCodeInfo2 = shareQrcodeConfig2.LJI;
                            if (qRCodeInfo2 != null && qRCodeInfo2.LJJLJ() != null) {
                                shareQrCodeManager.LJIIJ(shareQrcodeConfig2.LIZJ, qRCodeInfo2);
                                return;
                            }
                            QrCodeMessage qrCodeMessage = shareQrcodeConfig2.LIZJ;
                            try {
                                if (qrCodeMessage instanceof QrCodeMessageV2) {
                                    int i3 = shareQrcodeConfig2.LIZIZ;
                                    String objectId = qrCodeMessage.getObjectId();
                                    String strLIZIZ = C022I.LIZIZ(((QrCodeMessageV2) qrCodeMessage).getMetaParams());
                                    int qrCodeType = ((QrCodeMessageV2) qrCodeMessage).getQrCodeType();
                                    HashMap<String, String> activityInfo = ((QrCodeMessageV2) qrCodeMessage).getActivityInfo();
                                    String shareScene2 = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                                    if (shareScene2 != null && shareScene2.length() != 0) {
                                        shareScene = ((QrCodeMessageV2) qrCodeMessage).getShareScene();
                                    } else {
                                        shareScene = null;
                                    }
                                    qRCodeInfo = QRCodeApi.LIZIZ(i3, objectId, qrCodeType, strLIZIZ, shareScene, activityInfo);
                                } else {
                                    int i4 = shareQrcodeConfig2.LIZIZ;
                                    String objectId2 = qrCodeMessage.getObjectId();
                                    Intrinsics.checkNotNull(qrCodeMessage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.config.QrCodeMessageV1");
                                    qRCodeInfo = QRCodeApi.LIZ(i4, objectId2, ((QrCodeMessageV1) qrCodeMessage).getEditionId());
                                }
                                Intrinsics.checkNotNull(qRCodeInfo);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.sha112", "gqrcodi", "java/lang/Exception", ProfileManager.VERSION);
                                qRCodeInfo = new QRCodeInfo();
                            }
                            shareQrcodeConfig2.LJI = qRCodeInfo;
                            shareQrCodeManager.LJIIJ(qrCodeMessage, qRCodeInfo);
                            return;
                        }
                        String str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                        if (str == null) {
                            str = "";
                        }
                        ShareQrCodeManager.LIZJ(new C2226908hE(str, list), iIntValue, config, it);
                        return;
                    }
                    it.onError(new Throwable("url_empty"));
                }
            }).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Observable observableObserveOn2 = observableObserveOn.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Integer num2 = map.get(c20650815kd);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = -1;
            }
            final AbstractC20650215kX abstractC20650215kX2 = abstractC20650215kX;
            final Ref.IntRef intRef3 = intRef;
            final Ref.IntRef intRef4 = intRef2;
            final ShareQrcodeConfig shareQrcodeConfig2 = config;
            final Function2<Integer, String, Unit> function2 = new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.share.ShareQrCodeManager$loadImageFromUrl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num3, String str) {
                    boolean z;
                    int iIntValue3 = num3.intValue();
                    String errorMsg = str;
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cover pic load fail ");
                    sb.append(iIntValue3);
                    CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb));
                    AbstractC20650215kX abstractC20650215kX3 = abstractC20650215kX2;
                    int i2 = intRef3.element;
                    Ref.IntRef intRef5 = intRef4;
                    int i3 = intRef5.element + 1;
                    intRef5.element = i3;
                    if (i2 + i3 == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    abstractC20650215kX3.LIZ(iIntValue3, z);
                    if (intRef3.element + intRef4.element == i) {
                        C20648415kF.LIZJ(shareQrcodeConfig2.LIZIZ, System.currentTimeMillis() - ShareQrCodeManager.LIZIZ, errorMsg, "qrcode");
                    }
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (!booleanRef2.element) {
                        booleanRef2.element = true;
                    }
                    return Unit.INSTANCE;
                }
            };
            final AbstractC20650215kX abstractC20650215kX3 = abstractC20650215kX;
            final Ref.IntRef intRef5 = intRef;
            final Ref.IntRef intRef6 = intRef2;
            final int i2 = i;
            final ShareQrcodeConfig shareQrcodeConfig3 = config;
            final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.share.ShareQrCodeManager$loadImageFromUrl$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num3) throws JSONException {
                    int iIntValue3 = num3.intValue();
                    boolean z = false;
                    if (booleanRef.element) {
                        AbstractC20650215kX abstractC20650215kX4 = abstractC20650215kX3;
                        Ref.IntRef intRef7 = intRef5;
                        int i3 = intRef7.element + 1;
                        intRef7.element = i3;
                        if (i3 + intRef6.element == i2) {
                            z = true;
                        }
                        abstractC20650215kX4.LIZ(iIntValue3, z);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cover pic load success: num: ");
                        sb.append(intRef5.element + 1);
                        sb.append(" sumNum: ");
                        sb.append(i2);
                        CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb));
                        AbstractC20650215kX abstractC20650215kX5 = abstractC20650215kX3;
                        Ref.IntRef intRef8 = intRef5;
                        int i4 = intRef8.element + 1;
                        intRef8.element = i4;
                        if (i4 == i2) {
                            z = true;
                        }
                        abstractC20650215kX5.LIZIZ(iIntValue3, z);
                        if (intRef5.element == i2) {
                            C20648415kF.LIZLLL(shareQrcodeConfig3.LIZIZ, System.currentTimeMillis() - ShareQrCodeManager.LIZIZ, "qrcode", "");
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            observableObserveOn2.subscribe(new Observer<String>() { // from class: X.02Ky
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    function1.invoke(Integer.valueOf(iIntValue2));
                }

                @Override // io.reactivex.Observer
                public final void onNext(String t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function2<Integer, String, Unit> function22 = function2;
                    Integer numValueOf = Integer.valueOf(iIntValue2);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    function22.invoke(numValueOf, message);
                }
            });
        }
    }

    public static void LJII(ShareQrcodeConfig shareQrcodeConfig, String str, Function1 function1) {
        List<String> listListOf;
        if (Intrinsics.areEqual(str, "all")) {
            listListOf = shareQrcodeConfig.LJIIIIZZ;
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        }
        Iterator<String> it = listListOf.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public static void LIZJ(final C2226908hE c2226908hE, final int i, final ShareQrcodeConfig shareQrcodeConfig, final ObservableEmitter observableEmitter) {
        final QrCodeDynamicModel dymModel = shareQrcodeConfig.getDymModel();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        shareQrcodeConfig.LJIIL.LIZJ("share_qr_code_load_url_to_img", c2226908hE.toString());
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
        lightenImageRequestBuilderLoad.loadBitmap(new AbstractC20647815k9() { // from class: X.15kA
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                if (!booleanRef.element) {
                    C20648215kD.LIZIZ(shareQrcodeConfig.LJIIL, "share_qr_code_load_url_to_img", c2226908hE.toString(), 4);
                    observableEmitter.onError(new Throwable("download_error"));
                    booleanRef.element = true;
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap == null) {
                    observableEmitter.onError(new Throwable("download_error"));
                    C20648215kD.LIZIZ(shareQrcodeConfig.LJIIL, "share_qr_code_load_url_to_img", c2226908hE.toString(), 4);
                    return;
                }
                dymModel.LIZ.put(Integer.valueOf(i), bitmap);
                int i2 = i;
                ShareQrcodeConfig shareQrcodeConfig2 = shareQrcodeConfig;
                ShareQrCodeManager.LJII(shareQrcodeConfig2, "all", new ALambdaS89S0201000_42(shareQrcodeConfig2, i2, bitmap, 1));
                booleanRef.element = true;
                C20648215kD.LJ(shareQrcodeConfig.LJIIL, "share_qr_code_load_url_to_img", c2226908hE.toString(), 4);
                observableEmitter.onComplete();
            }
        });
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShareQrCodeManager_downloadImage");
        transmitHandler.postDelayed(new Runnable() { // from class: X.023G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!booleanRef.element) {
                    observableEmitter.onError(new Throwable("下载超时"));
                    booleanRef.element = true;
                }
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }
}
