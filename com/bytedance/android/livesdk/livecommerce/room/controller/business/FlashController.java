package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import O.O;
import X.C0OP7;
import X.C0OWP;
import X.C0OWQ;
import X.C0OXR;
import X.C15YC;
import X.C2345671Gl8;
import X.C622230OLy;
import X.C625110OXa;
import X.InterfaceC1902420zUr;
import X.InterfaceC2351691Guq;
import X.InterfaceC625260OXp;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashPermissionInfoResponse;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashResponse;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.ui.ec.widget.loading.ECLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS183S0400000_42;
import kotlin.jvm.internal.ALambdaS60S0500000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class FlashController extends C0OXR {
    public static final /* synthetic */ int f = 0;
    public boolean c;
    public C0OWQ d;
    public C2345671Gl8 e;

    public final C0OWQ LJJIJL() {
        return this.d;
    }

    public final boolean LJJJI() {
        return this.c;
    }

    @JvmStatic
    public static final FlashController LJJIJIL() {
        return ControllerCenter.LJII(null, null);
    }

    public final String LJJIZ() {
        C2345671Gl8 c2345671Gl8 = this.e;
        if (c2345671Gl8 != null) {
            return c2345671Gl8.LIZJ;
        }
        return null;
    }

    public final boolean LJJJ() {
        C2345671Gl8 c2345671Gl8 = this.e;
        if (c2345671Gl8 == null || !c2345671Gl8.LJFF) {
            return false;
        }
        return true;
    }

    public final void LJJJJJ(C0OWQ c0owq) {
        this.d = c0owq;
    }

    public final void LJJJJJL(boolean z) {
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashController(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
    }

    public final void LJJJLL(ECFlashResponse ecFlashResponse) {
        boolean z;
        Intrinsics.checkNotNullParameter(ecFlashResponse, "ecFlashResponse");
        this.c = ecFlashResponse.isOpen();
        C2345671Gl8 c2345671Gl8 = new C2345671Gl8();
        this.e = c2345671Gl8;
        if (ecFlashResponse.getHasAuth() != 0) {
            z = true;
        } else {
            z = false;
        }
        c2345671Gl8.LJFF = z;
        c2345671Gl8.LIZJ = ecFlashResponse.getShopId();
        c2345671Gl8.LJI = ecFlashResponse.getProperties_adapt_multi();
        c2345671Gl8.LJ = ecFlashResponse.getIds();
        c2345671Gl8.LIZLLL = ecFlashResponse.getNames();
        c2345671Gl8.LIZ = ecFlashResponse.isNeedBarCode();
        c2345671Gl8.LIZIZ = ecFlashResponse.getLastBarCodeState();
        c2345671Gl8.LJI = ecFlashResponse.getProperties_adapt_multi();
    }

    @JvmStatic
    public static final FlashController LJJJIL(String str, String str2) {
        return ControllerCenter.LJII(str, str2);
    }

    public final void LJJIJLIJ(final Context context, final Function2<? super String, ? super String, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (context == null) {
            context = LJIIIZ();
        }
        C0OWP c0owpLJIILJJIL = LJIILJJIL();
        if (context == null) {
            cb.invoke(null, "no context");
        } else if (c0owpLJIILJJIL != null) {
            c0owpLJIILJJIL.LIZJ(new InterfaceC2351691Guq<String, String>() { // from class: X.02Qu
                @Override // com.bytedance.android.ec.adapter.api.handler.observe.ECConfigObserver, X.InterfaceC2351701Gur
                public final Object getConfig() {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "/live/ecscreenshot");
                        if (!file.exists() && !file.mkdirs()) {
                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECScreenshotUtils");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("return ");
                            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
                            eCLoggerTag.i(StringBuilderCache.release(sb));
                            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                        }
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ECScreenshotUtils");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("return ");
                        sb2.append(file.getAbsolutePath());
                        eCLoggerTag2.i(StringBuilderCache.release(sb2));
                        return file.getAbsolutePath();
                    }
                    ECLogService.INSTANCE.tag("ECScreenshotUtils").i("return no path");
                    return "";
                }

                @Override // com.bytedance.android.ec.adapter.api.handler.observe.ECConfigObserver, X.InterfaceC2351701Gur
                public final void onChanged(Object obj) {
                    final String str = (String) obj;
                    if (TextUtils.isEmpty(str)) {
                        cb.invoke(null, "no path");
                        return;
                    }
                    final Function2<String, String, Unit> function2 = cb;
                    Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.02Qf
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<String> emitter) throws InterruptedException {
                            List listSortedWith;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            try {
                                File[] fileArrListFiles = new File(str).listFiles();
                                if (fileArrListFiles != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: X.02QL
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t2, T t3) {
                                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t3).lastModified()), Long.valueOf(((File) t2).lastModified()));
                                    }
                                })) != null && (!listSortedWith.isEmpty()) && ((File) listSortedWith.get(0)).isFile()) {
                                    String path = ((File) listSortedWith.get(0)).getPath();
                                    Intrinsics.checkNotNull(path);
                                    long length = new File(path).length();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    while (true) {
                                        Thread.sleep(300L);
                                        long length2 = new File(path).length();
                                        if (length == length2 || System.currentTimeMillis() - jCurrentTimeMillis > 15000) {
                                            break;
                                        } else {
                                            length = length2;
                                        }
                                    }
                                    System.currentTimeMillis();
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
                                    Bitmap bitmapLIZ = C707702im.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() - 1, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                    if (bitmapLIZ != null) {
                                        C707702im.LIZIZ(bitmapLIZ, path);
                                    }
                                    emitter.onNext(path);
                                    return;
                                }
                                throw new RuntimeException(O.C("folder has no image , path：", str));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ECScreenshotUtils$screenshotAndCutSquare$1$onChanged$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                                function2.invoke(null, "folder has no image");
                            }
                        }
                    }).observeOn(AndroidSchedulers.mainThread());
                    final Function2<String, String, Unit> function22 = cb;
                    final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.utils.ECScreenshotUtils$screenshotAndCutSquare$1$onChanged$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                            Function2<String, String, Unit> function23 = function22;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file://");
                            sb.append(str2);
                            function23.invoke(StringBuilderCache.release(sb), null);
                            return Unit.INSTANCE;
                        }
                    };
                    Disposable disposableSubscribe = observableObserveOn.subscribe(new Consumer(function1) { // from class: X.02Qv
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(function1, "function");
                            this.a = function1;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final /* synthetic */ void accept(Object obj2) {
                            this.a.invoke(obj2);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C0OGU.LIZIZ(disposableSubscribe);
                }
            });
        } else {
            cb.invoke(null, "no liveRoomProvider");
        }
    }

    public final DialogFragment LJJJJL(Context context, Bundle bundle, Long l) {
        String string;
        long jCurrentTimeMillis;
        C2345671Gl8 c2345671Gl8 = this.e;
        if (c2345671Gl8 != null && (context instanceof FragmentActivity)) {
            String string2 = "";
            ECLoadingDialog eCLoadingDialogLJIILL = C0OP7.LJIILL(context, "");
            C15YC c15yc = LiveFlashNewFragment.Companion;
            String strLJJII = LJJII();
            String strLJJIII = LJJIII();
            String strLJJIIJZLJL = LJJIIJZLJL();
            String str = c2345671Gl8.LIZLLL;
            String str2 = c2345671Gl8.LJ;
            if (bundle == null) {
                string = "";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                string = bundle.getString("target_id");
                jCurrentTimeMillis = bundle.getLong("click_time", System.currentTimeMillis());
            }
            String str3 = c2345671Gl8.LIZJ;
            Map<String, ? extends List<String>> map = c2345671Gl8.LJI;
            if (bundle != null) {
                string2 = bundle.getString("target_name");
            }
            boolean z = c2345671Gl8.LIZ;
            int i = c2345671Gl8.LIZIZ;
            c15yc.getClass();
            LiveFlashNewFragment liveFlashNewFragmentLIZ = C15YC.LIZ(strLJJII, strLJJIII, strLJJIIJZLJL, str, str2, string, jCurrentTimeMillis, str3, map, string2, z, i, this);
            LJJIJLIJ(context, new ALambdaS183S0400000_42(eCLoadingDialogLJIILL, liveFlashNewFragmentLIZ, context, l, 0));
            this.d = liveFlashNewFragmentLIZ;
            return liveFlashNewFragmentLIZ;
        }
        return new DialogFragment();
    }

    private final void LJJJJ(Context context, Bundle bundle, Long l) {
        String string;
        String string2;
        String str;
        String str2;
        String str3;
        String str4;
        ECLogService.INSTANCE.tag("FlashController").d("openNewFlashPanel");
        if (context == null) {
            return;
        }
        if (bundle == null || (string = bundle.getString("enter_from", "sg_nickname")) == null) {
            string = "sg_nickname";
        }
        boolean zAreEqual = Intrinsics.areEqual(string, "sg_nickname");
        String str5 = "";
        if (bundle == null || (string2 = bundle.getString("target_id", "")) == null) {
            string2 = "";
        }
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(ECLiveABUtils.INSTANCE.getEC_LIVE_ANCHOR_FLASH_PURCHASE_PUBLISH_URL());
        urlBuilderV2.addOrReplaceParam("enter_from", string);
        urlBuilderV2.addOrReplaceParam("room_id", LJJIIJZLJL());
        urlBuilderV2.addOrReplaceParam("room_unique_key", LJJIIZI());
        urlBuilderV2.addOrReplaceParam("anchor_id", LJJII());
        C2345671Gl8 c2345671Gl8 = this.e;
        if (c2345671Gl8 == null || (str = c2345671Gl8.LIZJ) == null) {
            str = "";
        }
        urlBuilderV2.addOrReplaceParam("shop_id", str);
        urlBuilderV2.addOrReplaceParam("target_uid", string2);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas()) {
            str2 = "";
        } else {
            str2 = "7386";
        }
        urlBuilderV2.addOrReplaceParam("ecom_appid", str2);
        String eCAppHostId = eCAppInfoService.getECAppHostId();
        if (eCAppHostId != null) {
            str5 = eCAppHostId;
        }
        urlBuilderV2.addOrReplaceParam("host_app_id", str5);
        urlBuilderV2.addOrReplaceParam("ecom_sdk_version", String.valueOf(39600));
        C0OP7.LJIIIZ(1);
        C625110OXa.LIZIZ(context, urlBuilderV2.build());
        LiveRoomParams liveRoomParamsLJII = LJII();
        if (liveRoomParamsLJII != null) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_click_button", liveRoomParamsLJII);
            if (zAreEqual) {
                str3 = "定向闪购";
            } else {
                str3 = "全量闪购";
            }
            c622230OLy.LIZJ("button_for", str3);
            if (zAreEqual) {
                str4 = "user_detail";
            } else {
                str4 = "live_stream";
            }
            c622230OLy.LIZJ("page_name", str4);
            c622230OLy.LIZJ("entrance_name", "flash_buy");
            c622230OLy.LJII(null);
        }
    }

    public final DialogFragment LJJJJLL(Context context, Bundle bundle, Long l) {
        String string;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(context, "context");
        C2345671Gl8 c2345671Gl8 = this.e;
        if (c2345671Gl8 != null && (context instanceof FragmentActivity)) {
            String string2 = "";
            ECLoadingDialog eCLoadingDialogLJIILL = C0OP7.LJIILL(context, "");
            C15YC c15yc = LiveFlashNewFragment.Companion;
            String strLJJII = LJJII();
            String strLJJIII = LJJIII();
            String strLJJIIJZLJL = LJJIIJZLJL();
            String str = c2345671Gl8.LIZLLL;
            String str2 = c2345671Gl8.LJ;
            if (bundle == null) {
                string = "";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                string = bundle.getString("target_id");
                jCurrentTimeMillis = bundle.getLong("click_time", System.currentTimeMillis());
            }
            String str3 = c2345671Gl8.LIZJ;
            Map<String, ? extends List<String>> map = c2345671Gl8.LJI;
            if (bundle != null) {
                string2 = bundle.getString("target_name");
            }
            boolean z = c2345671Gl8.LIZ;
            int i = c2345671Gl8.LIZIZ;
            c15yc.getClass();
            LiveFlashNewFragment liveFlashNewFragmentLIZ = C15YC.LIZ(strLJJII, strLJJIII, strLJJIIJZLJL, str, str2, string, jCurrentTimeMillis, str3, map, string2, z, i, this);
            LJJIJLIJ(context, new ALambdaS183S0400000_42(eCLoadingDialogLJIILL, liveFlashNewFragmentLIZ, context, l, 1));
            this.d = liveFlashNewFragmentLIZ;
            Intrinsics.checkNotNull(liveFlashNewFragmentLIZ, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            return liveFlashNewFragmentLIZ;
        }
        return new DialogFragment();
    }

    public final void LJJJJIZL(String str, String str2, Map<String, ? extends List<String>> map, int i) {
        C2345671Gl8 c2345671Gl8 = this.e;
        if (c2345671Gl8 != null) {
            c2345671Gl8.LIZLLL = str;
            c2345671Gl8.LJ = str2;
            c2345671Gl8.LJI = map;
            c2345671Gl8.LIZIZ = i;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.15Z6] */
    public final void LJJJJZI(final Context context, Bundle bundle, Long l, Function1<? super DialogFragment, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_USE_NEW_ANCHOR_FLASH_SALE().booleanValue()) {
            LJJJJ(context, bundle, l);
            return;
        }
        final ALambdaS60S0500000_32 aLambdaS60S0500000_32 = new ALambdaS60S0500000_32(context, (Context) this, (FlashController) bundle, (Bundle) l, (Long) function1, (Function1<? super DialogFragment, Unit>) 2);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        CoreRequests.LJII(new InterfaceC1902420zUr<ECFlashPermissionInfoResponse>() { // from class: X.15Z6
            @Override // X.InterfaceC1902420zUr
            public final void onError(Throwable th) {
                aLambdaS60S0500000_32.invoke();
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
            
                if (r2.intValue() == r1) goto L18;
             */
            @Override // X.InterfaceC1902420zUr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.bytedance.android.livesdk.livecommerce.network.response.ECFlashPermissionInfoResponse r9) throws org.json.JSONException {
                /*
                    r8 = this;
                    com.bytedance.android.livesdk.livecommerce.network.response.ECFlashPermissionInfoResponse r9 = (com.bytedance.android.livesdk.livecommerce.network.response.ECFlashPermissionInfoResponse) r9
                    r6 = 0
                    if (r9 == 0) goto L91
                    com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo r0 = r9.getPopupInfo()
                    if (r0 == 0) goto L91
                    java.lang.Integer r2 = r9.getStatus()
                    com.bytedance.android.livesdk.livecommerce.network.response.FlashPermissionStatus r0 = com.bytedance.android.livesdk.livecommerce.network.response.FlashPermissionStatus.NOT_OPEN_YET
                    int r1 = r0.getStatus()
                    if (r2 == 0) goto L1d
                    int r0 = r2.intValue()
                    if (r0 == r1) goto L41
                L1d:
                    java.lang.Integer r2 = r9.getStatus()
                    com.bytedance.android.livesdk.livecommerce.network.response.FlashPermissionStatus r0 = com.bytedance.android.livesdk.livecommerce.network.response.FlashPermissionStatus.OFF
                    int r1 = r0.getStatus()
                    if (r2 == 0) goto L2f
                    int r0 = r2.intValue()
                    if (r0 == r1) goto L41
                L2f:
                    java.lang.Integer r2 = r9.getStatus()
                    com.bytedance.android.livesdk.livecommerce.network.response.FlashPermissionStatus r0 = com.bytedance.android.livesdk.livecommerce.network.response.FlashPermissionStatus.PAUSED
                    int r1 = r0.getStatus()
                    if (r2 == 0) goto L91
                    int r0 = r2.intValue()
                    if (r0 != r1) goto L91
                L41:
                    android.content.Context r2 = r1
                    if (r2 == 0) goto L51
                    X.15YD r1 = X.C15YD.LIZ
                    com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo r0 = r9.getPopupInfo()
                    r1.getClass()
                    X.C15YD.LIZ(r2, r0)
                L51:
                    org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L64
                    r2.<init>()     // Catch: java.lang.Throwable -> L64
                    java.lang.String r1 = "log_id"
                    java.lang.String r0 = r9.getRequestId()     // Catch: java.lang.Throwable -> L64
                    org.json.JSONObject r1 = r2.put(r1, r0)     // Catch: java.lang.Throwable -> L64
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L64
                    goto L77
                L64:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.li.liv.ut.FlashBuyCheckHelp$doCheckPermission$1"
                    java.lang.String r0 = "osu"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L77:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                    if (r0 != 0) goto L7e
                    r6 = r1
                L7e:
                    org.json.JSONObject r6 = (org.json.JSONObject) r6
                    com.bytedance.android.ec.core.monitor.process.ProcessDomain r2 = com.bytedance.android.ec.core.monitor.process.ProcessDomain.LIVE
                    java.lang.String r3 = "闪购点击被拦截"
                    long r4 = android.os.SystemClock.elapsedRealtime()
                    long r0 = r3
                    long r4 = r4 - r0
                    r7 = 16
                    X.C15Z7.LIZLLL(r2, r3, r4, r6, r7)
                    return
                L91:
                    kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2
                    r0.invoke()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C15Z6.onSuccess(java.lang.Object):void");
            }
        });
    }
}
