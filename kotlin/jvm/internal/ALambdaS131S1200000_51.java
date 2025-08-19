package kotlin.jvm.internal;

import X.AbstractC20719615vj;
import X.C0USW;
import X.C1374070lkg;
import X.C1DFJ;
import X.C1GS9;
import X.C20300514Oq;
import X.C20548215Lx;
import X.C20719515vi;
import X.C20719715vk;
import X.C21327618Rr;
import X.C2238841CdD;
import X.C2336421GQz;
import X.C2340041Gc3;
import X.C2340181GcH;
import X.C2340461Gcj;
import X.C2342271Gfe;
import X.C2342921Ggh;
import X.C2360181HKj;
import X.C621700OJx;
import X.C857530Xdk;
import Y.AConsumerS138S0100000_51;
import android.app.Activity;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelperV2;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xelement.LynxVideoManagerKt;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.bean.AnimateBackground;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.CacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.AutoCollectCouponResponse;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS131S1200000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(DanmuEmojiEditDialog danmuEmojiEditDialog, BackgroundImage backgroundImage, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = danmuEmojiEditDialog;
        this.l1 = backgroundImage;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(String str, C2336421GQz c2336421GQz, IBDXBridgeContext iBDXBridgeContext, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c2336421GQz;
        this.l1 = iBDXBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S1200000_51(String str, String str2, DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = declarativeVideoPlayBoxViewBaseImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S1200000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AbstractC20719615vj> objectRef2, String str, ScanFragment scanFragment) {
        super(1);
        this.$t = scanFragment;
        this.l1 = objectRef;
        this.s0 = objectRef2;
        this.l2 = str;
    }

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TitleSwitchHelperV2) aLambdaS131S1200000_51.l2).LIZJ.invoke(aLambdaS131S1200000_51.s0, ((C621700OJx) aLambdaS131S1200000_51.l1).LIZJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        ((LazyMiniAppService) aLambdaS131S1200000_51.l2).getService().getShareInfo(aLambdaS131S1200000_51.s0, (ShareInfoCallback) aLambdaS131S1200000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        ((LazyMiniAppService) aLambdaS131S1200000_51.l2).getService().initMiniApp((InitType) aLambdaS131S1200000_51.l1, aLambdaS131S1200000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        ((LazyMiniAppService) aLambdaS131S1200000_51.l2).getService().remoteMobV3(aLambdaS131S1200000_51.s0, (JSONObject) aLambdaS131S1200000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TitleSwitchHelperV2) aLambdaS131S1200000_51.l2).LIZJ.invoke(aLambdaS131S1200000_51.s0, ((C621700OJx) aLambdaS131S1200000_51.l1).LIZJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        String str = (String) obj;
        Map<String, String> map = (Map) aLambdaS131S1200000_51.l1;
        if (map == null) {
            map = new HashMap<>();
        }
        if (str != null && !map.containsKey("preload_degrade_reason")) {
            map.put("preload_degrade_reason", str);
        }
        ((LazyMiniAppService) aLambdaS131S1200000_51.l2).getService().preloadMiniApp(aLambdaS131S1200000_51.s0, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        String strRelease;
        XResourceLoadInfo it = (XResourceLoadInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (LynxVideoManagerKt.isNotNullOrEmpty(it.getResourcePath())) {
            if (it.getResourcePath() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(it.getResourcePath());
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = aLambdaS131S1200000_51.s0;
            }
            DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = (DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS131S1200000_51.l2;
            declarativeVideoPlayBoxViewBaseImpl.mVideoUrl = strRelease;
            declarativeVideoPlayBoxViewBaseImpl.initVideoContainer();
            ((DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS131S1200000_51.l2).legacyPlay((Function0) aLambdaS131S1200000_51.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        String toastMsg;
        String strLIZIZ;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            toastMsg = autoCollectCouponResponse.getToastMsg();
        } else {
            toastMsg = null;
        }
        if (C2340461Gcj.LIZJ(toastMsg)) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Activity activity = ((C2342921Ggh) aLambdaS131S1200000_51.l2).b;
            if (autoCollectCouponResponse == null || (strLIZIZ = autoCollectCouponResponse.getToastMsg()) == null) {
                strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115273);
            }
            toastUtils.showToast(activity, strLIZIZ, 1);
        }
        ((C2342921Ggh) aLambdaS131S1200000_51.l2).LIZLLL(aLambdaS131S1200000_51.s0, (Map) aLambdaS131S1200000_51.l1);
        List<Map<String, String>> logExtraList = autoCollectCouponResponse.getLogExtraList();
        if (logExtraList != null) {
            C2342921Ggh c2342921Ggh = (C2342921Ggh) aLambdaS131S1200000_51.l2;
            Iterator<T> it = logExtraList.iterator();
            while (it.hasNext()) {
                C2340041Gc3.LIZIZ(c2342921Ggh.a, "card", "card", "3004", null, null, (Map) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        String toastMsg;
        String strLIZIZ;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            toastMsg = autoCollectCouponResponse.getToastMsg();
        } else {
            toastMsg = null;
        }
        if (C2340461Gcj.LIZJ(toastMsg)) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Activity activity = ((C2342921Ggh) aLambdaS131S1200000_51.l2).b;
            if (autoCollectCouponResponse == null || (strLIZIZ = autoCollectCouponResponse.getToastMsg()) == null) {
                strLIZIZ = C2340461Gcj.LIZIZ(R.string.__res_0x7f115273);
            }
            toastUtils.showToast(activity, strLIZIZ, 1);
        }
        ((C2342921Ggh) aLambdaS131S1200000_51.l2).LIZJ(aLambdaS131S1200000_51.s0, (Map) aLambdaS131S1200000_51.l1);
        List<Map<String, String>> logExtraList = autoCollectCouponResponse.getLogExtraList();
        if (logExtraList != null) {
            C2342921Ggh c2342921Ggh = (C2342921Ggh) aLambdaS131S1200000_51.l2;
            Iterator<T> it = logExtraList.iterator();
            while (it.hasNext()) {
                C2340041Gc3.LIZIZ(c2342921Ggh.a, "card", "button", "3004", null, null, (Map) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerMessage$2] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final String strRelease = aLambdaS131S1200000_51.s0;
        if (!StringsKt__StringsJVMKt.startsWith$default(strRelease, "Webcast", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Webcast");
            sb.append(aLambdaS131S1200000_51.s0);
            strRelease = StringBuilderCache.release(sb);
        }
        final C2336421GQz c2336421GQz = (C2336421GQz) aLambdaS131S1200000_51.l2;
        final IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS131S1200000_51.l1;
        c2336421GQz.getClass();
        final IMessage iMessageLIZ = C1DFJ.LIZ(it, strRelease);
        if (iMessageLIZ != null) {
            String str = c2336421GQz.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Message Method: ");
            sb2.append(strRelease);
            sb2.append(" get Latest, msgId: ");
            sb2.append(iMessageLIZ.getMessageId());
            ALogger.i(str, StringBuilderCache.release(sb2));
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1GQy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2336421GQz c2336421GQz2 = c2336421GQz;
                    IMessage iMessage = iMessageLIZ;
                    String str2 = strRelease;
                    IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                    c2336421GQz2.getClass();
                    C2336421GQz.LIZ(iMessage, str2, iBDXBridgeContext2);
                }
            });
        }
        if (c2336421GQz.f == null) {
            c2336421GQz.f = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.answer.LiveRegisterMessageMethod$registerMessage$2
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    String str2 = c2336421GQz.d;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("receive message msg! key: ");
                    sb3.append(strRelease);
                    sb3.append(", msgId: ");
                    sb3.append(iMessage.getMessageId());
                    sb3.append(", msgMethod: ");
                    sb3.append(iMessage.getMessageMethod());
                    ALogger.i(str2, StringBuilderCache.release(sb3));
                    Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS273S0300000_51(c2336421GQz, iMessage, iBDXBridgeContext, 0), 3));
                }
            };
        }
        String str2 = c2336421GQz.d;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("registerMessage! key: ");
        sb3.append(strRelease);
        sb3.append(", listener ");
        sb3.append(c2336421GQz.f);
        sb3.append(", im ");
        sb3.append(it);
        ALogger.i(str2, StringBuilderCache.release(sb3));
        it.addMessageListener(strRelease, c2336421GQz.f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, X.15vj, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        AVEnigma[] result;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener2;
        ScanSurfaceView scanSurfaceView;
        ?? mediaScanResult = (AbstractC20719615vj) obj;
        Intrinsics.checkNotNullParameter(mediaScanResult, "mediaScanResult");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS131S1200000_51.l1;
        if (objectRef.element == 0) {
            objectRef.element = mediaScanResult;
            if (mediaScanResult instanceof C20719715vk) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scan media source error.filepath:");
                sb.append(aLambdaS131S1200000_51.s0);
                sb.append(",message:");
                sb.append(((C20719715vk) mediaScanResult).LIZLLL);
                sb.append(",type:");
                sb.append(mediaScanResult.LIZIZ);
                sb.append(",status:");
                sb.append(mediaScanResult.LIZ);
                CrashlyticsWrapper.log(5, "MediaQRCodeScanner", StringBuilderCache.release(sb));
                ((ScanFragment) aLambdaS131S1200000_51.l2).LLLJL();
                if (C2360181HKj.LIZ() && (scanSurfaceView = ((ScanFragment) aLambdaS131S1200000_51.l2).q) != null) {
                    scanSurfaceView.f11939m.LIZ("ScanSurfaceView, stopPicScan");
                    IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
                    if (iQRCodeScanner != null) {
                        iQRCodeScanner.stopPicScan();
                    }
                }
                AbstractScanFragment abstractScanFragment = ((ScanFragment) aLambdaS131S1200000_51.l2).l;
                if (abstractScanFragment != null && (qRCodeListener2 = abstractScanFragment.getQRCodeListener()) != null) {
                    qRCodeListener2.onFail(mediaScanResult.LIZIZ);
                }
            } else if (mediaScanResult instanceof C20719515vi) {
                AVEnigmaResult aVEnigmaResultLIZ = C21327618Rr.LIZ(mediaScanResult.LIZIZ, ((C20719515vi) mediaScanResult).LIZLLL);
                if (aVEnigmaResultLIZ.getResult() != null && (result = aVEnigmaResultLIZ.getResult()) != null && result.length > 0) {
                    AbstractScanFragment abstractScanFragment2 = ((ScanFragment) aLambdaS131S1200000_51.l2).l;
                    if (abstractScanFragment2 != null && (qRCodeListener = abstractScanFragment2.getQRCodeListener()) != null) {
                        qRCodeListener.onSuccess(aVEnigmaResultLIZ);
                    }
                } else {
                    ScanSurfaceView scanSurfaceView2 = ((ScanFragment) aLambdaS131S1200000_51.l2).q;
                    if (scanSurfaceView2 != null) {
                        scanSurfaceView2.LJIIJJI(aVEnigmaResultLIZ.zoomFactor);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS131S1200000_51 r11, java.lang.Object r12) {
        /*
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()
            com.google.gson.Gson r5 = r0.getGson()
            java.lang.String r9 = "fail"
            java.lang.String r10 = ""
            java.lang.Object r2 = r11.l2
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r2 = (com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) r2
            r4 = 0
            java.lang.Class<com.ss.android.ugc.aweme.live.model.CollectCouponResponse> r0 = com.ss.android.ugc.aweme.live.model.CollectCouponResponse.class
            java.lang.Object r3 = r5.fromJson(r12, r0)     // Catch: java.lang.Throwable -> L57
            r1 = r3
            com.ss.android.ugc.aweme.live.model.CollectCouponResponse r1 = (com.ss.android.ugc.aweme.live.model.CollectCouponResponse) r1     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L5a
            r2.hl1(r12, r1, r5)     // Catch: java.lang.Throwable -> L5a
            java.lang.Integer r0 = r1.getStatusCode()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L44
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L44
            java.lang.Integer r0 = r1.getResultCode()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L44
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L5a
            r0 = 1
            if (r1 != r0) goto L44
            java.lang.String r9 = "success"
        L44:
            r0 = r3
            com.ss.android.ugc.aweme.live.model.CollectCouponResponse r0 = (com.ss.android.ugc.aweme.live.model.CollectCouponResponse) r0     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L4e
            java.lang.String r10 = r0.getResultMsg()     // Catch: java.lang.Throwable -> L5a
            goto L4f
        L4e:
            r10 = r4
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L55
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L55
            goto L6d
        L55:
            r6 = move-exception
            goto L5b
        L57:
            r6 = move-exception
            r3 = r4
            goto L5b
        L5a:
            r6 = move-exception
        L5b:
            java.lang.String r5 = "c.s.a.u.aw.l.goo1.vie1.LiveGoodsShelvesViewModel$collectCouponInfoV1$1"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r0)
        L6d:
            kotlin.Result.m1869exceptionOrNullimpl(r0)
            java.lang.Object r0 = r11.l2
            com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = (com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel) r0
            java.lang.String r2 = r11.s0
            java.lang.Object r1 = r11.l1
            java.lang.Integer r1 = (java.lang.Integer) r1
            com.ss.android.ugc.aweme.live.model.CollectCouponResponse r3 = (com.ss.android.ugc.aweme.live.model.CollectCouponResponse) r3
            if (r3 == 0) goto L82
            java.util.Map r4 = r3.getExtraLog()
        L82:
            r0.getClass()
            java.lang.String r5 = r0.a
            java.lang.String r6 = "live_life_icon"
            java.lang.String r8 = "3002"
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            if (r2 == 0) goto L97
            java.lang.String r0 = "coupon_id"
            r11.put(r0, r2)
        L97:
            if (r1 == 0) goto La6
            int r0 = r1.intValue()
            java.lang.String r1 = "coupon_type"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r11.put(r1, r0)
        La6:
            if (r4 == 0) goto Lab
            r11.putAll(r4)
        Lab:
            java.lang.String r7 = ""
            X.C2340041Gc3.LIZIZ(r5, r6, r7, r8, r9, r10, r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS131S1200000_51.invoke$8(kotlin.jvm.internal.ALambdaS131S1200000_51, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        int cronetInternalErrorCode;
        String url;
        String strMl1;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) throwable;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            url = cronetIOException.url;
            Intrinsics.checkNotNullExpressionValue(url, "url");
        } else {
            cronetInternalErrorCode = -1;
            url = "/data/life/live/agg/card/detail/";
        }
        if (throwable instanceof NullPointerException) {
            cronetInternalErrorCode = -2;
        }
        if (cronetInternalErrorCode != -2 && (400 > cronetInternalErrorCode || cronetInternalErrorCode >= 500)) {
            C2340181GcH c2340181GcH = C2340181GcH.LIZ;
            if (!c2340181GcH.LIZJ()) {
                if (cronetInternalErrorCode >= 500 && !c2340181GcH.LIZJ()) {
                    c2340181GcH.LIZ();
                }
                ((Map) aLambdaS131S1200000_51.l2).put("from", ProfileManager.VERSION);
                LiveLocalLifeViewModel liveLocalLifeViewModel = (LiveLocalLifeViewModel) aLambdaS131S1200000_51.l1;
                if (liveLocalLifeViewModel != null) {
                    strMl1 = liveLocalLifeViewModel.ml1(aLambdaS131S1200000_51.s0);
                } else {
                    strMl1 = null;
                }
                if (C2340461Gcj.LIZJ(strMl1)) {
                    ((Map) aLambdaS131S1200000_51.l2).put("traffic_level", strMl1);
                }
                C2342271Gfe.LIZJ(cronetInternalErrorCode, url, null, null, true);
                return Boolean.TRUE;
            }
        }
        C2342271Gfe.LIZJ(cronetInternalErrorCode, url, null, null, false);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        int fragmentWidth;
        int fragmentHeight;
        int iRoundToInt;
        Integer numValueOf;
        AnimateBackground animateBackground;
        int fragmentHeight2;
        int iRoundToInt2;
        C1374070lkg c1374070lkg = (C1374070lkg) obj;
        if (c1374070lkg != null) {
            DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2;
            View view = danmuEmojiEditDialog.bottomDialogView;
            if (view != null) {
                fragmentWidth = view.getWidth();
            } else {
                fragmentWidth = danmuEmojiEditDialog.getFragmentWidth();
            }
            if (((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).getDanmuEmojiOptSetting().getEnableAnimateViewLayoutParamOpt()) {
                DanmuEmojiEditDialog danmuEmojiEditDialog2 = (DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2;
                FrameLayout frameLayout = danmuEmojiEditDialog2.rootContainer;
                if (frameLayout != null) {
                    fragmentHeight2 = frameLayout.getHeight();
                } else {
                    fragmentHeight2 = danmuEmojiEditDialog2.getFragmentHeight();
                }
                View view2 = ((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).bottomDialogView;
                if (view2 != null) {
                    iRoundToInt2 = view2.getHeight();
                } else {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 308, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                fragmentHeight = fragmentHeight2 - iRoundToInt2;
                iRoundToInt = StatusBarUtils.getStatusBarHeight(((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).context());
            } else {
                DanmuEmojiEditDialog danmuEmojiEditDialog3 = (DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2;
                View view3 = danmuEmojiEditDialog3.touchOutsideView;
                if (view3 != null) {
                    fragmentHeight = view3.getHeight();
                } else {
                    fragmentHeight = danmuEmojiEditDialog3.getFragmentHeight();
                }
                View view4 = ((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).bottomDialogView;
                if (view4 != null) {
                    iRoundToInt = view4.getHeight();
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 308, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            int i = fragmentHeight - iRoundToInt;
            int i2 = DanmuEmojiUtil.LIZ;
            DanmuEmojiUtil.LJIIL("getDanmuAnimateBitmap result: true, animateViewWidth: " + fragmentWidth + ", animateViewHeight: " + i);
            if (fragmentWidth > 0 && i > 0) {
                if (((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).getDanmuEmojiOptSetting().getEnableAnimateViewLayoutParamOpt()) {
                    ((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).initDanmuEmojiAnimateViewOpt(fragmentWidth, i);
                } else {
                    ((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).initDanmuEmojiAnimateView(fragmentWidth, i);
                }
                EventBusWrapper.post(new C0USW(false));
                DanmuEmojiAnimateView danmuEmojiAnimateView = ((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).danmuEmojiAnimateView;
                if (danmuEmojiAnimateView != null) {
                    BackgroundImage backgroundImage = (BackgroundImage) aLambdaS131S1200000_51.l1;
                    if (backgroundImage != null && (animateBackground = backgroundImage.getAnimateBackground()) != null) {
                        numValueOf = Integer.valueOf(animateBackground.getType());
                    } else {
                        numValueOf = null;
                    }
                    danmuEmojiAnimateView.LJ(c1374070lkg, fragmentWidth, i, numValueOf, true, null);
                }
            }
            if (((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).isFirstEnter) {
                ChatRoomKevaConfig.Companion.getClass();
                C20548215Lx.LIZ().setHasShowDanmuEmojiAnimation(true);
            }
            ((DanmuEmojiEditDialog) aLambdaS131S1200000_51.l2).logPlayBulletComment(aLambdaS131S1200000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS131S1200000_51 aLambdaS131S1200000_51, Object obj) {
        List<LiveGoodsShelvesCard> card_list;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        MutableLiveData<Boolean> mutableLiveData;
        CacheManager cacheManager;
        String str;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
        MutableLiveData<LiveGoodsShelvesResponse> mutableLiveData2;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl13;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl14;
        MutableLiveData<Boolean> mutableLiveData3;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = (LiveGoodsShelvesResponse) obj;
        ((CacheManager) aLambdaS131S1200000_51.l2).LJIIIIZZ = false;
        if (liveGoodsShelvesResponse.getStatus_code() == 0 && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty()) {
            liveGoodsShelvesResponse.setDataType(2);
            ((CacheManager) aLambdaS131S1200000_51.l2).LJIIIZ(liveGoodsShelvesResponse);
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.lif28", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (ABManager.getInstance().getIntValue(true, "life_live_cache_notify_list", 31744, 0) == 1) {
                if (((CacheManager) aLambdaS131S1200000_51.l2).LJIIL(aLambdaS131S1200000_51.s0) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(aLambdaS131S1200000_51.s0)) != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null && (mutableLiveData = liveGoodsShelvesViewModelDl1.d) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (str = (cacheManager = (CacheManager) aLambdaS131S1200000_51.l2).LJI) != null) {
                    String str2 = aLambdaS131S1200000_51.s0;
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(str2);
                    if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl14 = liveLocalLifeViewModelLIZ2.dl1(1)) != null && (mutableLiveData3 = liveGoodsShelvesViewModelDl14.d) != null) {
                        mutableLiveData3.postValue(Boolean.FALSE);
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(str2);
                    if (liveLocalLifeViewModelLIZ3 != null && (liveGoodsShelvesViewModelDl13 = liveLocalLifeViewModelLIZ3.dl1(1)) != null) {
                        liveGoodsShelvesViewModelDl13.sl1(str, cacheManager.LIZ, new C1GS9(), 0, 2);
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(str2);
                    if (liveLocalLifeViewModelLIZ4 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ4.dl1(1)) != null && (mutableLiveData2 = liveGoodsShelvesViewModelDl12.b) != null) {
                        mutableLiveData2.postValue(liveGoodsShelvesResponse);
                    }
                }
            }
            C2238841CdD.LIZ(new C20300514Oq("live_life_shelf_api_success"));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C857530Xdk.LIZ(aLambdaS131S1200000_51.s0);
            if (liveLocalLifeViewModelLIZ5 != null) {
                liveLocalLifeViewModelLIZ5.A = liveGoodsShelvesResponse.getPerfLog();
            }
        }
        String str3 = "0";
        if (liveGoodsShelvesResponse.getStatus_code() == 0) {
            CacheManager cacheManager2 = (CacheManager) aLambdaS131S1200000_51.l2;
            int status_code = liveGoodsShelvesResponse.getStatus_code();
            C1GS9 c1gs9 = new C1GS9();
            String str4 = (String) ((Map) aLambdaS131S1200000_51.l1).get("from");
            if (str4 != null) {
                str3 = str4;
            }
            ServerTimeExtra extra = liveGoodsShelvesResponse.getExtra();
            if (cacheManager2.LJFF > 0) {
                C2342271Gfe.LIZLLL(SystemClock.elapsedRealtime() - cacheManager2.LJFF, "success", status_code, null, false, c1gs9.LIZ, "live_shelf_preload", str3, extra, null, null, null, 3592);
                cacheManager2.LJFF = 0L;
            }
        } else {
            CacheManager cacheManager3 = (CacheManager) aLambdaS131S1200000_51.l2;
            int status_code2 = liveGoodsShelvesResponse.getStatus_code();
            String status_msg = liveGoodsShelvesResponse.getStatus_msg();
            C1GS9 c1gs92 = new C1GS9();
            String str5 = (String) ((Map) aLambdaS131S1200000_51.l1).get("from");
            if (str5 != null) {
                str3 = str5;
            }
            cacheManager3.LJIILIIL(status_code2, status_msg, c1gs92, str3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveGoodsShelvesViewModel;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S1200000_51(C2342921Ggh c2342921Ggh, C2342921Ggh c2342921Ggh2, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = c2342921Ggh;
        this.s0 = c2342921Ggh2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S1200000_51(CacheManager cacheManager, CacheManager cacheManager2, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = cacheManager;
        this.s0 = cacheManager2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(TitleSwitchHelperV2 titleSwitchHelperV2, String str, C621700OJx c621700OJx, int i) {
        super(1);
        this.$t = i;
        this.l2 = titleSwitchHelperV2;
        this.s0 = str;
        this.l1 = c621700OJx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(LazyMiniAppService lazyMiniAppService, String str, ShareInfoCallback shareInfoCallback, int i) {
        super(1);
        this.$t = i;
        this.l2 = lazyMiniAppService;
        this.s0 = str;
        this.l1 = shareInfoCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(LazyMiniAppService lazyMiniAppService, String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = lazyMiniAppService;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S1200000_51(Map map, Map<String, String> map2, LazyMiniAppService lazyMiniAppService, String str) {
        super(1);
        this.$t = str;
        this.l1 = map;
        this.l2 = map2;
        this.s0 = lazyMiniAppService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S1200000_51(LazyMiniAppService lazyMiniAppService, InitType initType, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = lazyMiniAppService;
        this.l1 = initType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S1200000_51(Map map, Map<String, String> map2, LiveLocalLifeViewModel liveLocalLifeViewModel, String str) {
        super(1);
        this.$t = str;
        this.l2 = map;
        this.l1 = map2;
        this.s0 = liveLocalLifeViewModel;
    }
}
