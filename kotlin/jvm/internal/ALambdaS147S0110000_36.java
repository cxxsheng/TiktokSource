package kotlin.jvm.internal;

import X.AbstractC1811940x8v;
import X.C0P0B;
import X.C1752820vbZ;
import X.C1822560xQ3;
import X.C1823980xSL;
import X.C1824140xSb;
import X.C1829490xbE;
import X.C1829600xbP;
import X.C1851050yA0;
import X.C1851220yAH;
import X.C1859880yOF;
import X.C1863730yUS;
import X.C20460614v3;
import X.C490510J5i;
import X.InterfaceC1811570x8K;
import X.InterfaceC1818530xJY;
import X.InterfaceC1819490xL6;
import X.InterfaceC1822590xQ6;
import X.InterfaceC1823600xRj;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.XrBaseManager;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxHelper;
import com.ss.android.ugc.aweme.im.sdk.csbbox.ICSBBoxApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.CameraId;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.VideoCaptureConfig;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS147S0110000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(XrAvCallActivity xrAvCallActivity, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrAvCallActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(boolean z, C1829490xbE c1829490xbE, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1829490xbE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(boolean z, XrCallingCoreImpl xrCallingCoreImpl, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = xrCallingCoreImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(boolean z, AvCallViewDelegate avCallViewDelegate, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = avCallViewDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(boolean z, SessionListUserActiveViewModel sessionListUserActiveViewModel, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = sessionListUserActiveViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(boolean z, CSBBoxSessionInteract cSBBoxSessionInteract, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = cSBBoxSessionInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(boolean z, DuoshanNoticePushBannerLogic duoshanNoticePushBannerLogic, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = duoshanNoticePushBannerLogic;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        ((AbstractC1811940x8v) aLambdaS147S0110000_36.l0).LIZIZ(aLambdaS147S0110000_36.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        if (!aLambdaS147S0110000_36.z1) {
            C490510J5i.LIZ(((AvCallViewDelegate) aLambdaS147S0110000_36.l0).a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        if (!aLambdaS147S0110000_36.z1) {
            C490510J5i.LIZ(((AvCallViewDelegate) aLambdaS147S0110000_36.l0).a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        XrFusionTextureViewController xrFusionTextureViewController = ((XrBaseManager) aLambdaS147S0110000_36.l0).f7370m;
        if (xrFusionTextureViewController != null) {
            xrFusionTextureViewController.LJFF(String.valueOf(XrUserManager.LIZJ()), !aLambdaS147S0110000_36.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        InterfaceC1811570x8K interfaceC1811570x8K = ((AvCallViewDelegate) aLambdaS147S0110000_36.l0).I;
        if (interfaceC1811570x8K != null) {
            interfaceC1811570x8K.LIZIZ(AFLambdaS334S0000000_36.get$arr$(63), true, aLambdaS147S0110000_36.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        AvCallViewDelegate avCallViewDelegate = (AvCallViewDelegate) aLambdaS147S0110000_36.l0;
        avCallViewDelegate.LJJJJLI(new ALambdaS147S0110000_36(avCallViewDelegate, aLambdaS147S0110000_36.z1, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = ((XrAvCallActivity) aLambdaS147S0110000_36.l0).a;
        if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
            iXrFeedShareEventCallbackLJJ.onFeedVideoTypeChange(aLambdaS147S0110000_36.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        SessionListUserActiveViewModel sessionListUserActiveViewModel = (SessionListUserActiveViewModel) aLambdaS147S0110000_36.l0;
        boolean z = aLambdaS147S0110000_36.z1;
        sessionListUserActiveViewModel.f = z;
        if (z) {
            sessionListUserActiveViewModel.onSessionListFragmentResume();
        } else {
            sessionListUserActiveViewModel.onSessionListFragmentStop();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        if (aLambdaS147S0110000_36.z1) {
            ((DuoshanNoticePushBannerLogic) aLambdaS147S0110000_36.l0).requestToShow();
        } else {
            ((DuoshanNoticePushBannerLogic) aLambdaS147S0110000_36.l0).requestToHide();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        AudioRoute audioRoute;
        C0P0B c0p0b;
        if (aLambdaS147S0110000_36.z1) {
            audioRoute = AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
        } else {
            audioRoute = AudioRoute.AUDIO_ROUTE_EARPIECE;
        }
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            c0p0b.LIZLLL(audioRoute, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        String str;
        Map<String, String> extras = ((ServerRoomParticipant) aLambdaS147S0110000_36.l0).getExtras();
        if (extras != null) {
            if (aLambdaS147S0110000_36.z1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            extras.put("camera_off", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        XrSceneEnum xrSceneEnum;
        XrAvCallManager xrAvCallManager = (XrAvCallManager) aLambdaS147S0110000_36.l0;
        XrFusionTextureViewController xrFusionTextureViewController = xrAvCallManager.f7370m;
        if (xrFusionTextureViewController != null) {
            InterfaceC1818530xJY interfaceC1818530xJY = xrAvCallManager.K;
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL() && aLambdaS147S0110000_36.z1 && XrFeedShareSceneManager.LJJIIJ()) {
                xrSceneEnum = XrSceneEnum.FEED_SHARE_FLOAT_WINDOW;
            } else {
                xrSceneEnum = XrSceneEnum.CALLING_FLOAT_WINDOW;
            }
            xrFusionTextureViewController.LIZ(interfaceC1818530xJY, xrSceneEnum);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        XrSceneEnum xrSceneEnum;
        XrAvCallManager xrAvCallManager = (XrAvCallManager) aLambdaS147S0110000_36.l0;
        XrFusionTextureViewController xrFusionTextureViewController = xrAvCallManager.f7370m;
        if (xrFusionTextureViewController != null) {
            InterfaceC1818530xJY interfaceC1818530xJY = xrAvCallManager.K;
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL() && aLambdaS147S0110000_36.z1 && XrFeedShareSceneManager.LJJIIJ()) {
                xrSceneEnum = XrSceneEnum.FEED_SHARE_FLOAT_WINDOW;
            } else {
                xrSceneEnum = XrSceneEnum.CALLING_FLOAT_WINDOW;
            }
            xrFusionTextureViewController.LIZ(interfaceC1818530xJY, xrSceneEnum);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        String str;
        IMLog2.LJIIJ(IMModuleTag.CSBBox, "click csb box top popover", null);
        C1752820vbZ c1752820vbZ = new C1752820vbZ("");
        c1752820vbZ.LJI("inner_message");
        if (!aLambdaS147S0110000_36.z1) {
            str = "on";
        } else {
            str = "off";
        }
        c1752820vbZ.LIZJ("to_status", str);
        c1752820vbZ.report();
        ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
        boolean z = aLambdaS147S0110000_36.z1;
        CSBBoxHelper.LJI(new ALambdaS125S0110000_12((CSBBoxSessionInteract) aLambdaS147S0110000_36.l0, z, 1), !z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        IMLog2.LJIIJ(IMModuleTag.CSBBox, "click csb box delete popover", null);
        ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
        CSBBoxHelper.LIZIZ(((CSBBoxSessionInteract) aLambdaS147S0110000_36.l0).l.LJIIIIZZ(), aLambdaS147S0110000_36.z1);
        C1859880yOF.LIZIZ("CSBBoxSessionInteract_delete_op");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        C20460614v3.LIZIZ((C1863730yUS) aLambdaS147S0110000_36.l0);
        Function1<Boolean, Unit> function1 = ((C1863730yUS) aLambdaS147S0110000_36.l0).n;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(aLambdaS147S0110000_36.z1));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close session with long click > ");
        sb.append(aLambdaS147S0110000_36.z1);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        C0P0B c0p0b;
        CameraId cameraId;
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            if (!aLambdaS147S0110000_36.z1) {
                cameraId = CameraId.CAMERA_ID_FRONT;
            } else {
                cameraId = CameraId.CAMERA_ID_BACK;
            }
            if (c0p0b.LIZ != null) {
                c0p0b.LIZ.switchCamera(cameraId);
            }
        }
        ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).LJJIIJ("switchCamera", !aLambdaS147S0110000_36.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行Change动画(isNeedAnim=");
        sb.append(aLambdaS147S0110000_36.z1);
        sb.append(")  old:");
        RecyclerView.ViewHolder viewHolder = ((C1829490xbE) aLambdaS147S0110000_36.l0).LJ;
        String strLIZIZ2 = null;
        if (viewHolder != null) {
            strLIZIZ = C1829600xbP.LIZIZ(viewHolder);
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append("   new:");
        RecyclerView.ViewHolder viewHolder2 = ((C1829490xbE) aLambdaS147S0110000_36.l0).LJFF;
        if (viewHolder2 != null) {
            strLIZIZ2 = C1829600xbP.LIZIZ(viewHolder2);
        }
        sb.append(strLIZIZ2);
        sb.append("    ");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        TopOnlineLogic topOnlineLogic = (TopOnlineLogic) aLambdaS147S0110000_36.l0;
        boolean z = aLambdaS147S0110000_36.z1;
        topOnlineLogic.isSessionListVisible = z;
        if (z) {
            MutableLiveData<String> onHiddenChange = topOnlineLogic.getOnHiddenChange();
            if (onHiddenChange != null) {
                onHiddenChange.setValue("hidden");
            }
            ((TopOnlineLogic) aLambdaS147S0110000_36.l0).tryHideOnlineList();
            ((TopOnlineLogic) aLambdaS147S0110000_36.l0).refresh(false, "visibleChange");
        } else {
            C1851220yAH.LIZ.getClass();
            C1851220yAH.LIZIZ.clear();
        }
        C1851050yA0 closeFriendsController = ((TopOnlineLogic) aLambdaS147S0110000_36.l0).getCloseFriendsController();
        Boolean boolValueOf = Boolean.valueOf(aLambdaS147S0110000_36.z1);
        if (boolValueOf != null) {
            closeFriendsController.getClass();
            closeFriendsController.LIZJ = boolValueOf.booleanValue();
        } else {
            closeFriendsController.LIZIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        C0P0B c0p0b;
        IVideoEffect videoEffectInterface;
        C0P0B c0p0b2;
        IVideoEffect videoEffectInterface2;
        XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS147S0110000_36.l0;
        if (xrCallingCoreImpl.b.LJI != null) {
            C1824140xSb c1824140xSb = xrCallingCoreImpl.f7374m;
            if (c1824140xSb != null && (c0p0b2 = c1824140xSb.LIZ) != null) {
                Object obj = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).b.LJI;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.ResourceFinder");
                long jCreateNativeResourceFinder = ((IAVEffectService.ResourceFinder) obj).createNativeResourceFinder(0L);
                if (c0p0b2.LIZ != null && (videoEffectInterface2 = c0p0b2.LIZ.getVideoEffectInterface()) != null) {
                    videoEffectInterface2.setAlgoModelResourceFinder(jCreateNativeResourceFinder, 0L);
                }
            }
            C1824140xSb c1824140xSb2 = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7374m;
            if (c1824140xSb2 != null && (c0p0b = c1824140xSb2.LIZ) != null && c0p0b.LIZ != null && (videoEffectInterface = c0p0b.LIZ.getVideoEffectInterface()) != null) {
                videoEffectInterface.enableVideoEffect();
            }
            Iterator<InterfaceC1823600xRj> it = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7375t.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().LJLJL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        if (!((AvCallViewDelegate) aLambdaS147S0110000_36.l0).U) {
            ((AvCallViewDelegate) aLambdaS147S0110000_36.l0).U = true;
            XrAvCallActivity activity = ((AvCallViewDelegate) aLambdaS147S0110000_36.l0).a;
            boolean z = !aLambdaS147S0110000_36.z1;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setAlpha(1.0f);
            }
            C490510J5i.LIZ(activity);
            if (aLambdaS147S0110000_36.z1) {
                InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                XrHostUtils.LIZ(true, AFLambdaS334S0000000_36.get$arr$(114));
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallViewDelegate", "endWatch by delay", 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS147S0110000_36 aLambdaS147S0110000_36) {
        C0P0B c0p0b;
        C0P0B c0p0b2;
        C0P0B c0p0b3;
        if (((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).U) {
            if (((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).T) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeLiveCorePreview stopVideoCapture pause = ");
                sb.append(aLambdaS147S0110000_36.z1);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrCallingCoreImpl", StringBuilderCache.release(sb), 1);
                IMLog.i("xr/innerpush/camera, changeLiveCorePreview stop");
                C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7374m;
                if (c1824140xSb != null && (c0p0b3 = c1824140xSb.LIZ) != null && c0p0b3.LIZ != null) {
                    c0p0b3.LIZ.stopVideoCapture();
                }
            } else {
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeLiveCorePreview startVideoCapture pause = ");
                sb2.append(aLambdaS147S0110000_36.z1);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrCallingCoreImpl", StringBuilderCache.release(sb2), 1);
                C1823980xSL c1823980xSLLJIILLIIL = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).LJIILLIIL();
                C1824140xSb c1824140xSb2 = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7374m;
                if (c1824140xSb2 != null && (c0p0b2 = c1824140xSb2.LIZ) != null) {
                    VideoCaptureConfig videoCaptureConfig = new VideoCaptureConfig(c1823980xSLLJIILLIIL.LIZ, c1823980xSLLJIILLIIL.LIZIZ, c1823980xSLLJIILLIIL.LIZJ);
                    if (c0p0b2.LIZ != null) {
                        c0p0b2.LIZ.setVideoCaptureConfig(videoCaptureConfig);
                    }
                }
                XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS147S0110000_36.l0;
                xrCallingCoreImpl.LJJIIJ("changePreview", xrCallingCoreImpl.isFrontCamera());
                C1824140xSb c1824140xSb3 = ((XrCallingCoreImpl) aLambdaS147S0110000_36.l0).f7374m;
                if (c1824140xSb3 != null && (c0p0b = c1824140xSb3.LIZ) != null && c0p0b.LIZ != null) {
                    c0p0b.LIZ.startVideoCapture();
                }
                IMLog.i("xr/innerpush/camera, changeLiveCorePreview start");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(ServerRoomParticipant serverRoomParticipant, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = serverRoomParticipant;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(AvCallViewDelegate avCallViewDelegate, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = avCallViewDelegate;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(C1863730yUS c1863730yUS, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1863730yUS;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(XrAvCallManager xrAvCallManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrAvCallManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(TopOnlineLogic topOnlineLogic, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = topOnlineLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(XrBaseManager xrBaseManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrBaseManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(AbstractC1811940x8v abstractC1811940x8v, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1811940x8v;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0110000_36(XrCallingCoreImpl xrCallingCoreImpl, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrCallingCoreImpl;
        this.z1 = z;
    }
}
