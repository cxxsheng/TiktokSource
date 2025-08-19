package kotlin.jvm.internal;

import X.AbstractC20719615vj;
import X.C1HLD;
import X.C1HLE;
import X.C1HMZ;
import X.C20719515vi;
import X.C20719715vk;
import X.C21327618Rr;
import X.C2360181HKj;
import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSPlayerService$createGestureViewManager$manager$1;
import com.bytedance.classroom.hostapi.dependency.router.ClassroomRouterException;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.router.ClassroomOpenResultCallback;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigma;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVEnigmaResult;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS175S1100000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(super/*X.1H13*/.resetPlayerView(aLambdaS175S1100000_51.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        String str = (String) obj;
        HashMap map = new HashMap();
        if (str != null) {
            map.put("preload_degrade_reason", str);
        }
        ((LazyMiniAppService) aLambdaS175S1100000_51.l1).getService().preloadMiniApp(aLambdaS175S1100000_51.s0, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getAwemeUid())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 8));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getCommentId())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 9));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getCommentText())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 10));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getCommentUid())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 11));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getSource())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 12));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        C1HMZ checkInvokeStatus = (C1HMZ) obj;
        Intrinsics.checkNotNullParameter(checkInvokeStatus, "$this$checkInvokeStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("missed, router url: ");
        sb.append(aLambdaS175S1100000_51.s0);
        sb.append('!');
        ALogService.LIZJ("ClassroomRouterManager", new ClassroomRouterException(StringBuilderCache.release(sb)));
        ((ClassroomOpenResultCallback) aLambdaS175S1100000_51.l1).LIZ.onFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getAwemeText())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 6));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        GifEmojiListState it = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(aLambdaS175S1100000_51.s0, it.getAwemeTitle())) {
            ((GifEmojiListViewModel) aLambdaS175S1100000_51.l1).setState(new ALambdaS100S1000000_51(aLambdaS175S1100000_51.s0, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        String strRelease;
        XResourceLoadInfo it = (XResourceLoadInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getResourcePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(it.getResourcePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS175S1100000_51.s0;
        }
        DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = (DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS175S1100000_51.l1;
        boolean z = !Intrinsics.areEqual(strRelease, declarativeVideoPlayBoxViewBaseImpl.mVideoUrl);
        declarativeVideoPlayBoxViewBaseImpl.detect(z);
        declarativeVideoPlayBoxViewBaseImpl.mNeedVideoReRender = z;
        DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl2 = (DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS175S1100000_51.l1;
        declarativeVideoPlayBoxViewBaseImpl2.mVideoUrl = strRelease;
        declarativeVideoPlayBoxViewBaseImpl2.renderOnceWithParams();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aLambdaS175S1100000_51.l1;
            if (danmuEmojiEditDialog.isKeyboardShow) {
                DanmuEmojiUtil.LJIIL("isKeyboardShow, not playDanmuAnimation");
            } else {
                BackgroundImage backgroundImageLLLLIL = danmuEmojiEditDialog.getDanmuEmojiListAdapter().LLLLIL();
                int i = DanmuEmojiUtil.LIZ;
                DanmuEmojiUtil.LJ(backgroundImageLLLLIL, aLambdaS175S1100000_51.s0, ((DanmuEmojiEditDialog) aLambdaS175S1100000_51.l1).context(), ((DanmuEmojiEditDialog) aLambdaS175S1100000_51.l1).danmuEmojiMaxWidth(), new ALambdaS131S1200000_51((DanmuEmojiEditDialog) aLambdaS175S1100000_51.l1, backgroundImageLLLLIL, aLambdaS175S1100000_51.s0, 4));
                ((DanmuEmojiEditDialog) aLambdaS175S1100000_51.l1).preUploadDanmuEmoji();
            }
        } else {
            DuxToast.showText(((DanmuEmojiEditDialog) aLambdaS175S1100000_51.l1).context(), CommonExtKt.LJIIJJI(R.string.__res_0x7f110466));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS175S1100000_51 r4, java.lang.Object r5) {
        /*
            com.bytedance.android.ec.core.address.api.ReportAddressResponse r5 = (com.bytedance.android.ec.core.address.api.ReportAddressResponse) r5
            r2 = 0
            if (r5 == 0) goto L97
            boolean r1 = r5.isValid()
            r0 = 1
            if (r1 != r0) goto L97
        Lc:
            r3 = 0
            if (r0 == 0) goto L39
            com.bytedance.android.ec.core.address.AddressSDK r0 = com.bytedance.android.ec.core.address.AddressSDK.LIZ
            java.lang.String r0 = "report address success"
            com.bytedance.android.ec.core.address.AddressSDKLog.LIZ(r0, r2)
            com.bytedance.android.ec.core.address.api.AddressItemVO r0 = r5.getAddress()
            if (r0 == 0) goto L29
            com.bytedance.android.ec.core.address.api.RecommendAddressConfig r2 = r0.getConfig()
            if (r2 == 0) goto L29
            long r0 = r5.getServerTime()
            r2.adjustInvalidTime(r0)
        L29:
            java.lang.Object r1 = r4.l1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            if (r1 == 0) goto L36
            com.bytedance.android.ec.core.address.api.AddressItemVO r0 = r5.getAddress()
            r1.invoke(r0, r3)
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            if (r5 == 0) goto L94
            int r0 = r5.getStatusCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r5.getLogId()
        L47:
            java.lang.String r0 = r4.s0
            X.C155P.LIZLLL(r2, r0, r1)
            java.lang.Object r2 = r4.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            if (r2 == 0) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "返回地址为空，status_code="
            r1.append(r0)
            if (r5 == 0) goto L92
            int r0 = r5.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L65:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.invoke(r3, r0)
        L6f:
            com.bytedance.android.ec.core.address.AddressSDK r0 = com.bytedance.android.ec.core.address.AddressSDK.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "report address fail，status_code="
            r1.append(r0)
            if (r5 == 0) goto L90
            int r0 = r5.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L84:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 6
            com.bytedance.android.ec.core.address.AddressSDK.LJ(r1, r3, r0)
            goto L36
        L90:
            r0 = r3
            goto L84
        L92:
            r0 = r3
            goto L65
        L94:
            r2 = r3
            r1 = r3
            goto L47
        L97:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS175S1100000_51.invoke$0(kotlin.jvm.internal.ALambdaS175S1100000_51, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        AVEnigma[] result;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener2;
        ScanSurfaceView scanSurfaceView;
        AbstractC20719615vj mediaScanResult = (AbstractC20719615vj) obj;
        Intrinsics.checkNotNullParameter(mediaScanResult, "mediaScanResult");
        ((C1HLD) aLambdaS175S1100000_51.l1).LLLJL();
        if (mediaScanResult instanceof C20719715vk) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scan media source error.filepath:");
            sb.append(aLambdaS175S1100000_51.s0);
            sb.append(",message:");
            sb.append(((C20719715vk) mediaScanResult).LIZLLL);
            sb.append(",type:");
            sb.append(mediaScanResult.LIZIZ);
            sb.append(",status:");
            sb.append(mediaScanResult.LIZ);
            CrashlyticsWrapper.log(5, "MediaQRCodeScanner", StringBuilderCache.release(sb));
            if (C2360181HKj.LIZ() && (scanSurfaceView = ((C1HLD) aLambdaS175S1100000_51.l1).s) != null) {
                scanSurfaceView.f11939m.LIZ("ScanSurfaceView, stopPicScan");
                IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.stopPicScan();
                }
            }
            AbstractScanFragment abstractScanFragment = ((C1HLD) aLambdaS175S1100000_51.l1).f4976m;
            if (abstractScanFragment != null && (qRCodeListener2 = abstractScanFragment.getQRCodeListener()) != null) {
                qRCodeListener2.onFail(mediaScanResult.LIZIZ);
            }
        } else if (mediaScanResult instanceof C20719515vi) {
            AVEnigmaResult aVEnigmaResultLIZ = C21327618Rr.LIZ(mediaScanResult.LIZIZ, ((C20719515vi) mediaScanResult).LIZLLL);
            if (aVEnigmaResultLIZ.getResult() != null && (result = aVEnigmaResultLIZ.getResult()) != null && result.length > 0) {
                AbstractScanFragment abstractScanFragment2 = ((C1HLD) aLambdaS175S1100000_51.l1).f4976m;
                if (abstractScanFragment2 != null && (qRCodeListener = abstractScanFragment2.getQRCodeListener()) != null) {
                    qRCodeListener.onSuccess(aVEnigmaResultLIZ);
                }
            } else {
                ScanSurfaceView scanSurfaceView2 = ((C1HLD) aLambdaS175S1100000_51.l1).s;
                if (scanSurfaceView2 != null) {
                    scanSurfaceView2.LJIIJJI(aVEnigmaResultLIZ.zoomFactor);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS175S1100000_51 aLambdaS175S1100000_51, Object obj) {
        AVEnigma[] result;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener;
        IQRCodeScanner.OnEnigmaScanListener qRCodeListener2;
        ScanSurfaceView scanSurfaceView;
        AbstractC20719615vj mediaScanResult = (AbstractC20719615vj) obj;
        Intrinsics.checkNotNullParameter(mediaScanResult, "mediaScanResult");
        ((C1HLE) aLambdaS175S1100000_51.l1).LLLJL();
        if (mediaScanResult instanceof C20719715vk) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scan media source error.filepath:");
            sb.append(aLambdaS175S1100000_51.s0);
            sb.append(",message:");
            sb.append(((C20719715vk) mediaScanResult).LIZLLL);
            sb.append(",type:");
            sb.append(mediaScanResult.LIZIZ);
            sb.append(",status:");
            sb.append(mediaScanResult.LIZ);
            CrashlyticsWrapper.log(5, "MediaQRCodeScanner", StringBuilderCache.release(sb));
            if (C2360181HKj.LIZ() && (scanSurfaceView = ((C1HLE) aLambdaS175S1100000_51.l1).s) != null) {
                scanSurfaceView.f11939m.LIZ("ScanSurfaceView, stopPicScan");
                IQRCodeScanner iQRCodeScanner = scanSurfaceView.b;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.stopPicScan();
                }
            }
            AbstractScanFragment abstractScanFragment = ((C1HLE) aLambdaS175S1100000_51.l1).f4978m;
            if (abstractScanFragment != null && (qRCodeListener2 = abstractScanFragment.getQRCodeListener()) != null) {
                qRCodeListener2.onFail(mediaScanResult.LIZIZ);
            }
        } else if (mediaScanResult instanceof C20719515vi) {
            AVEnigmaResult aVEnigmaResultLIZ = C21327618Rr.LIZ(mediaScanResult.LIZIZ, ((C20719515vi) mediaScanResult).LIZLLL);
            if (aVEnigmaResultLIZ.getResult() != null && (result = aVEnigmaResultLIZ.getResult()) != null && result.length > 0) {
                AbstractScanFragment abstractScanFragment2 = ((C1HLE) aLambdaS175S1100000_51.l1).f4978m;
                if (abstractScanFragment2 != null && (qRCodeListener = abstractScanFragment2.getQRCodeListener()) != null) {
                    qRCodeListener.onSuccess(aVEnigmaResultLIZ);
                }
            } else {
                ScanSurfaceView scanSurfaceView2 = ((C1HLE) aLambdaS175S1100000_51.l1).s;
                if (scanSurfaceView2 != null) {
                    scanSurfaceView2.LJIIJJI(aVEnigmaResultLIZ.zoomFactor);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(VSPlayerService$createGestureViewManager$manager$1 vSPlayerService$createGestureViewManager$manager$1, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSPlayerService$createGestureViewManager$manager$1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS175S1100000_51(Function2 function2, Function2<? super AddressItemVO, ? super String, Unit> function22, String str) {
        super(1);
        this.$t = str;
        this.l1 = function2;
        this.s0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(C1HLD c1hld, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1hld;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(LazyMiniAppService lazyMiniAppService, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = lazyMiniAppService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(DanmuEmojiEditDialog danmuEmojiEditDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = danmuEmojiEditDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(C1HLE c1hle, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1hle;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(String str, GifEmojiListViewModel gifEmojiListViewModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = gifEmojiListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(String str, DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = declarativeVideoPlayBoxViewBaseImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS175S1100000_51(String str, ClassroomOpenResultCallback classroomOpenResultCallback, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = classroomOpenResultCallback;
    }
}
