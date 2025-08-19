package kotlin.jvm.internal;

import X.AbstractC1465510o8A;
import X.AbstractC1468530oD2;
import X.AbstractC1477020oQj;
import X.AbstractC1478310oSo;
import X.AbstractC1642780sk5;
import X.C1412410mkW;
import X.C1424600n4B;
import X.C1425120n51;
import X.C1459510nyU;
import X.C1459680nyl;
import X.C1459720nyp;
import X.C1459980nzF;
import X.C1465070o7S;
import X.C1465090o7U;
import X.C1465500o89;
import X.C1465520o8B;
import X.C1465530o8C;
import X.C1468580oD7;
import X.C1469600oEl;
import X.C1477010oQi;
import X.C1477030oQk;
import X.C1477040oQl;
import X.C1477050oQm;
import X.C1477060oQn;
import X.C1477070oQo;
import X.C1477080oQp;
import X.C1642770sk4;
import X.C268930AZc;
import X.C909610ZfY;
import X.InterfaceC1162704Zy;
import X.InterfaceC1459660nyj;
import X.InterfaceC1466590o9u;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.live.broadcast.business.InteractionPluginType;
import com.bytedance.android.live.broadcast.business.PluginState;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.broadcast.widget.InteractPluginWidget;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.openplatform.interacttools.DraggableComponentDataStore;
import com.bytedance.android.live.componentsmarket.api.IComponentsMarketService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.impl.base.constant.OpenPlatformConstants$LaunchSource;
import com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextServiceV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.external.AVDraftServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS97S1300000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        super/*com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService*/.openMicroApp(aLambdaS97S1300000_30.s0, (C1412410mkW) aLambdaS97S1300000_30.l2, (Function0) aLambdaS97S1300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        super/*X.0oEk*/.openMiniApp(aLambdaS97S1300000_30.s0, (C1469600oEl) aLambdaS97S1300000_30.l1, (Function0) aLambdaS97S1300000_30.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        int iOptInt;
        try {
            JSONObject jSONObject = (JSONObject) aLambdaS97S1300000_30.l2;
            int iOptInt2 = UserPublishActiveness.INVALID_VALUE;
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("width");
            } else {
                iOptInt = UserPublishActiveness.INVALID_VALUE;
            }
            JSONObject jSONObject2 = (JSONObject) aLambdaS97S1300000_30.l2;
            if (jSONObject2 != null) {
                iOptInt2 = jSONObject2.optInt("height");
            }
            if (C1459680nyl.LIZ(iOptInt, iOptInt2, ((C1459720nyp) aLambdaS97S1300000_30.l3).LIZ.a)) {
                InterfaceC1459660nyj interfaceC1459660nyj = (InterfaceC1459660nyj) aLambdaS97S1300000_30.l1;
                if (interfaceC1459660nyj != null) {
                    interfaceC1459660nyj.LIZ(C1459980nzF.LIZ(172101, 21304, "D", "exceed maximum width or height limit"));
                }
            } else {
                int i = ((int) ((((C1459720nyp) aLambdaS97S1300000_30.l3).LIZ.a.getResources().getDisplayMetrics().density * iOptInt) + 0.5f)) - 1;
                int i2 = ((int) ((((C1459720nyp) aLambdaS97S1300000_30.l3).LIZ.a.getResources().getDisplayMetrics().density * iOptInt2) + 0.5f)) - 1;
                IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
                if (iInteractPluginService != null) {
                    iInteractPluginService.updateCardView(aLambdaS97S1300000_30.s0, i, i2);
                }
                InterfaceC1459660nyj interfaceC1459660nyj2 = (InterfaceC1459660nyj) aLambdaS97S1300000_30.l1;
                if (interfaceC1459660nyj2 != null) {
                    interfaceC1459660nyj2.LIZ(C1459980nzF.LIZIZ(null));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ev.UpdateLiveCardMethod$executeAsync$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1459660nyj interfaceC1459660nyj3 = (InterfaceC1459660nyj) aLambdaS97S1300000_30.l1;
            if (interfaceC1459660nyj3 != null) {
                interfaceC1459660nyj3.LIZ(C1459980nzF.LIZ(0, 0, "D", e.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        IComponentsMarketService iComponentsMarketService;
        Object obj;
        InteractPluginWidget interactPluginWidget = (InteractPluginWidget) aLambdaS97S1300000_30.l3;
        String str = aLambdaS97S1300000_30.s0;
        View view = (View) aLambdaS97S1300000_30.l1;
        String string = null;
        if (!interactPluginWidget.c.containsKey(str)) {
            Rect rectJg = interactPluginWidget.Jg();
            int iWidth = (int) (rectJg.width() * 0.1d);
            int iWidth2 = rectJg.width() - (iWidth * 2);
            if (iWidth2 >= view.getWidth() && rectJg.height() >= view.getHeight() && (iComponentsMarketService = (IComponentsMarketService) ServiceManager.getService(IComponentsMarketService.class)) != null) {
                Context context = interactPluginWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                AbstractC1642780sk5 abstractC1642780sk5CreateDraggableCard = iComponentsMarketService.createDraggableCard(context, view);
                if (abstractC1642780sk5CreateDraggableCard != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iWidth2, rectJg.height());
                    layoutParams.topMargin = rectJg.top;
                    layoutParams.leftMargin = iWidth;
                    layoutParams.rightMargin = iWidth;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abstractC1642780sk5CreateDraggableCard.LJIILL(), layoutParams);
                    DraggableComponentDataStore draggableComponentDataStore = new DraggableComponentDataStore(str, layoutParams, interactPluginWidget.Kg());
                    C1642770sk4 c1642770sk4 = new C1642770sk4(draggableComponentDataStore);
                    MVIBindingImpl mVIBindingImplLJFF = c1642770sk4.LJFF(str, abstractC1642780sk5CreateDraggableCard);
                    if (mVIBindingImplLJFF != null) {
                        mVIBindingImplLJFF.LJFF();
                    }
                    interactPluginWidget.c.put(str, new C1459510nyU(abstractC1642780sk5CreateDraggableCard, draggableComponentDataStore, c1642770sk4, mVIBindingImplLJFF));
                    InteractPluginWidget interactPluginWidget2 = (InteractPluginWidget) aLambdaS97S1300000_30.l3;
                    Map map = (Map) aLambdaS97S1300000_30.l2;
                    String str2 = aLambdaS97S1300000_30.s0;
                    ALogger.e("InteractPluginWidget", "startPlugin addView");
                    interactPluginWidget2.Kg().addView(abstractC1642780sk5CreateDraggableCard.LJIILL());
                    if (map != null) {
                        obj = map.get("start_id");
                    } else {
                        obj = null;
                    }
                    C1459510nyU c1459510nyU = (C1459510nyU) ((LinkedHashMap) interactPluginWidget2.c).get(str2);
                    if (c1459510nyU != null) {
                        if (obj != null) {
                            string = obj.toString();
                        }
                        c1459510nyU.LJ = string;
                    }
                    RxBus.LIZJ().LIZ(new C1425120n51(true, str2));
                    C1424600n4B.LIZ(interactPluginWidget2.d, PluginState.START, str2, InteractionPluginType.INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV.ordinal(), 8);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        C1465090o7U c1465070o7S;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        C1465520o8B c1465520o8B;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl12;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl13;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        Map<String, String> map = null;
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyEl13 = interactGameContextLIZJ.el1()) != null) {
            c1465070o7S = interfaceC1162704ZyEl13.getValue();
        } else {
            c1465070o7S = null;
        }
        AbstractC1465510o8A abstractC1465510o8A = (AbstractC1465510o8A) aLambdaS97S1300000_30.l1;
        if (abstractC1465510o8A instanceof C1465500o89) {
            if (c1465070o7S instanceof C1465070o7S) {
                ((C1465070o7S) c1465070o7S).LIZIZ = true;
            } else {
                c1465070o7S = new C1465070o7S(false, true, false, 5);
            }
            InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ2 != null && (interfaceC1162704ZyEl12 = interactGameContextLIZJ2.el1()) != null) {
                interfaceC1162704ZyEl12.setValue(c1465070o7S);
            }
        } else if (abstractC1465510o8A instanceof C1465530o8C) {
            if (c1465070o7S instanceof C1465070o7S) {
                ((C1465070o7S) c1465070o7S).LIZ = true;
            } else {
                c1465070o7S = new C1465070o7S(true, false, false, 6);
            }
            InteractGameContext interactGameContextLIZJ3 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ3 != null && (interfaceC1162704ZyEl1 = interactGameContextLIZJ3.el1()) != null) {
                interfaceC1162704ZyEl1.setValue(c1465070o7S);
            }
        }
        SIDE_EFFECT side_effect = ((C909610ZfY) aLambdaS97S1300000_30.l2).LIZLLL;
        if (Intrinsics.areEqual(side_effect, C1477050oQm.LIZ)) {
            ((C1477010oQi) aLambdaS97S1300000_30.l3).LIZIZ.launch();
        } else if (Intrinsics.areEqual(side_effect, C1477070oQo.LIZ)) {
            ((C1477010oQi) aLambdaS97S1300000_30.l3).LIZIZ.start();
        } else if (Intrinsics.areEqual(side_effect, C1477080oQp.LIZ)) {
            ((C1477010oQi) aLambdaS97S1300000_30.l3).LIZIZ.stop();
        } else if (Intrinsics.areEqual(side_effect, C1477060oQn.LIZ)) {
            InterfaceC1466590o9u interfaceC1466590o9u = ((C1477010oQi) aLambdaS97S1300000_30.l3).LIZIZ;
            AbstractC1465510o8A abstractC1465510o8A2 = (AbstractC1465510o8A) aLambdaS97S1300000_30.l1;
            if ((abstractC1465510o8A2 instanceof C1465520o8B) && (c1465520o8B = (C1465520o8B) abstractC1465510o8A2) != null) {
                map = c1465520o8B.LIZ;
            }
            interfaceC1466590o9u.show(map);
        } else if (Intrinsics.areEqual(side_effect, C1477040oQl.LIZ)) {
            ((C1477010oQi) aLambdaS97S1300000_30.l3).LIZIZ.hide();
        } else if (Intrinsics.areEqual(side_effect, C1477030oQk.LIZ)) {
            ((C1477010oQi) aLambdaS97S1300000_30.l3).LIZIZ.fail(aLambdaS97S1300000_30.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.app.Dialog, android.app.ProgressDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS97S1300000_30.l2;
        ?? progressDialog = new ProgressDialog((Activity) aLambdaS97S1300000_30.l1);
        progressDialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog);
        objectRef.element = progressDialog;
        AVDraftServiceImpl aVDraftServiceImpl = (AVDraftServiceImpl) aLambdaS97S1300000_30.l3;
        final ProgressDialog progressDialog2 = (ProgressDialog) ((Ref.ObjectRef) aLambdaS97S1300000_30.l2).element;
        final Activity activity = (Activity) aLambdaS97S1300000_30.l1;
        Intrinsics.checkNotNull(activity);
        final String str = aLambdaS97S1300000_30.s0;
        aVDraftServiceImpl.getClass();
        Single singleOnErrorReturn = Single.create(new SingleOnSubscribe() { // from class: X.0IJH
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<DownloadInfo> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                DownloadTask downloadTaskWith = BaseDownloader.with(activity);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://tosv.byted.org/obj/");
                sb.append(str);
                downloadTaskWith.url(StringBuilderCache.release(sb));
                downloadTaskWith.name("download_draft.zip");
                downloadTaskWith.savePath(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(activity).getPath());
                final ProgressDialog progressDialog3 = progressDialog2;
                downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0IJI
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        SingleEmitter<DownloadInfo> singleEmitter = emitter;
                        Intrinsics.checkNotNull(downloadInfo);
                        singleEmitter.onSuccess(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(final DownloadInfo downloadInfo) {
                        if (downloadInfo != null) {
                            final ProgressDialog progressDialog4 = progressDialog3;
                            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0IJJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ProgressDialog progressDialog5 = progressDialog4;
                                    if (progressDialog5 != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(((int) ((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 10000)) / 100.0d);
                                        sb2.append('%');
                                        progressDialog5.setMessage(StringBuilderCache.release(sb2));
                                    }
                                }
                            });
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        SingleEmitter<DownloadInfo> singleEmitter = emitter;
                        Intrinsics.checkNotNull(baseException);
                        singleEmitter.tryOnError(baseException);
                    }
                });
                downloadTaskWith.download();
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS365S0000000_12.get$arr$(248), 54)).onErrorReturn(new Function() { // from class: X.0nPu
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return "download_fail";
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "onErrorReturn(...)");
        singleOnErrorReturn.doOnSuccess(new AConsumerS117S0100000_30((Function1) new ALambdaS902S0100000_18((AVDraftServiceImpl) aLambdaS97S1300000_30.l3, 48), 568)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30((AVDraftServiceImpl) aLambdaS97S1300000_30.l3, (AVDraftServiceImpl) aLambdaS97S1300000_30.l1, (Activity) aLambdaS97S1300000_30.l2, (Ref.ObjectRef<ProgressDialog>) 52), 568), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(314), 568));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS97S1300000_30 aLambdaS97S1300000_30) {
        OpenPlatformConstants$LaunchSource openPlatformConstants$LaunchSource;
        Boolean boolValueOf;
        LiveAnchorLaunchContextService liveAnchorLaunchContextService = (LiveAnchorLaunchContextService) aLambdaS97S1300000_30.l3;
        if (Intrinsics.areEqual(((C1469600oEl) aLambdaS97S1300000_30.l1).LIZIZ, "scan")) {
            openPlatformConstants$LaunchSource = OpenPlatformConstants$LaunchSource.Scan;
        } else {
            openPlatformConstants$LaunchSource = OpenPlatformConstants$LaunchSource.Panel;
        }
        liveAnchorLaunchContextService.launchSource = openPlatformConstants$LaunchSource;
        LiveAnchorLaunchContextService liveAnchorLaunchContextService2 = (LiveAnchorLaunchContextService) aLambdaS97S1300000_30.l3;
        String str = aLambdaS97S1300000_30.s0;
        C1469600oEl c1469600oEl = (C1469600oEl) aLambdaS97S1300000_30.l1;
        boolean zIsSupportLinkCastMiniApp = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportLinkCastMiniApp();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            boolValueOf = Boolean.valueOf(iInteractService.isCurrentSceneSupportShowCastEntrance());
        } else {
            boolValueOf = null;
        }
        boolean zIsMounted = ((AnchorShelfContextService) liveAnchorLaunchContextService2.getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).isMounted();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportLinkCastMiniApp:");
        sb.append(zIsSupportLinkCastMiniApp);
        sb.append(" isCurSceneShowCastMiniAppEntrance:");
        sb.append(boolValueOf);
        sb.append(" isMounted:");
        sb.append(zIsMounted);
        C268930AZc.LIZ("LiveAnchorLaunchContextService", StringBuilderCache.release(sb));
        if (zIsSupportLinkCastMiniApp && Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && zIsMounted) {
            c1469600oEl.LJIIIZ.put("enable_recorder_ability", ProfileManager.VERSION);
            if (liveAnchorLaunchContextService2.shouldLaunchInHostProcess()) {
                c1469600oEl.LJIIIZ.put("anchor_host_process_mode", "true");
            }
        }
        c1469600oEl.LJI.put("projection_user_type", "anchor");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            if (Intrinsics.areEqual(c1469600oEl.LIZJ, "connection_panel")) {
                c1469600oEl.LJI.put("anchor_projection_enter_source", "panel");
            } else {
                c1469600oEl.LJI.put("anchor_projection_enter_source", "bar");
            }
            C1468580oD7 c1468580oD7 = ((AbstractC1468530oD2) liveAnchorLaunchContextService2.getOpenPlatformContext().LIZIZ(AnchorCastContextService.class)).a;
            if (c1468580oD7 != null && (!StringsKt__StringsKt.isBlank(c1468580oD7.LIZIZ))) {
                String str2 = c1468580oD7.LIZIZ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c1469600oEl.LJII = str2;
                c1469600oEl.LJIIIIZZ.putAll(c1468580oD7.LIZJ);
            }
        }
        super/*com.bytedance.android.live.openplatform.impl.miniappanchor.launch.AnchorLaunchContextService*/.openMiniApp(str, c1469600oEl, (Function0) aLambdaS97S1300000_30.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S1300000_30(JSONObject jSONObject, C1459720nyp c1459720nyp, InterfaceC1459660nyj interfaceC1459660nyj, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = jSONObject;
        this.l3 = c1459720nyp;
        this.l1 = interfaceC1459660nyj;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1300000_30(AbstractC1465510o8A abstractC1465510o8A, AbstractC1465510o8A abstractC1465510o8A2, C909610ZfY<? extends AbstractC1478310oSo, ? extends AbstractC1465510o8A, ? extends AbstractC1477020oQj> c909610ZfY, C1477010oQi c1477010oQi, String str) {
        super(0);
        this.$t = str;
        this.l1 = abstractC1465510o8A;
        this.l2 = abstractC1465510o8A2;
        this.l3 = c909610ZfY;
        this.s0 = c1477010oQi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1300000_30(AudienceLaunchContextService audienceLaunchContextService, AudienceLaunchContextService audienceLaunchContextService2, String str, C1469600oEl c1469600oEl, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = audienceLaunchContextService;
        this.s0 = audienceLaunchContextService2;
        this.l1 = str;
        this.l2 = c1469600oEl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1300000_30(LiveAnchorLaunchContextService liveAnchorLaunchContextService, LiveAnchorLaunchContextService liveAnchorLaunchContextService2, C1469600oEl c1469600oEl, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = liveAnchorLaunchContextService;
        this.l1 = liveAnchorLaunchContextService2;
        this.s0 = c1469600oEl;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1300000_30(PreviewAnchorLaunchContextServiceV2 previewAnchorLaunchContextServiceV2, PreviewAnchorLaunchContextServiceV2 previewAnchorLaunchContextServiceV22, String str, C1412410mkW c1412410mkW, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = previewAnchorLaunchContextServiceV2;
        this.s0 = previewAnchorLaunchContextServiceV22;
        this.l2 = str;
        this.l1 = c1412410mkW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1300000_30(InteractPluginWidget interactPluginWidget, InteractPluginWidget interactPluginWidget2, String str, View view, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l3 = interactPluginWidget;
        this.s0 = interactPluginWidget2;
        this.l1 = str;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S1300000_30(Ref.ObjectRef objectRef, Ref.ObjectRef<ProgressDialog> objectRef2, Activity activity, AVDraftServiceImpl aVDraftServiceImpl, String str) {
        super(0);
        this.$t = str;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l3 = activity;
        this.s0 = aVDraftServiceImpl;
    }
}
