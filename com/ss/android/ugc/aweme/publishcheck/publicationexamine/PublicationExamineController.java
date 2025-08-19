package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import X.C01ZR;
import X.C0GHI;
import X.C0TDB;
import X.C1DRD;
import X.C1G59;
import X.C2260271DSc;
import X.C763310TqA;
import X.C763320TqB;
import X.C765500Tth;
import X.InterfaceC679930Qey;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS6S0310000_18;
import android.app.Activity;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.CancelExamineStoreModel;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.ExamineBeforePublishResult;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineMob;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.Anchor;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS46S0210000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class PublicationExamineController {
    public static final PublicationExamineController LIZ = new PublicationExamineController();

    public static PublicationExamineConfig LJFF() {
        C763310TqA.LIZ();
        PublicationExamineConfigStoreModel publicationExamineConfigStoreModel = C763310TqA.LIZLLL;
        if (publicationExamineConfigStoreModel != null) {
            return publicationExamineConfigStoreModel.getConfig();
        }
        return null;
    }

    static {
        NetworkStateManager.getInstance().registerChangeListener(new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0TqE
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                if (networkType.isAvailable()) {
                    PublicationExamineController.LIZ.getClass();
                    PublicationExamineController.LJIILIIL();
                }
            }
        });
    }

    public static void LJIILIIL() {
        CancelExamineStoreModel cancelExamineStoreModel = C763320TqB.LIZIZ;
        if (cancelExamineStoreModel != null) {
            PublicationExamineController publicationExamineController = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancelWaitExamine creationId:");
            sb.append(cancelExamineStoreModel.getCreationId());
            sb.append(" cancelToken:");
            sb.append(cancelExamineStoreModel.getCancelToken());
            String strRelease = StringBuilderCache.release(sb);
            publicationExamineController.getClass();
            LJIIIZ(strRelease);
            LIZ(cancelExamineStoreModel.getCreationId(), cancelExamineStoreModel.getCancelToken());
        }
    }

    public static void LIZLLL(BaseShortVideoContext baseShortVideoContext) {
        baseShortVideoContext.getPublishModel().setOpenPublicationExamineType(-1);
    }

    public static void LJIIIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublicationExamine ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean LJII(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext == null) {
            return false;
        }
        LIZ.getClass();
        PublicationExamineConfig publicationExamineConfigLJFF = LJFF();
        if (publicationExamineConfigLJFF == null || publicationExamineConfigLJFF.getShowType() == 0 || !LJIIIIZZ(baseShortVideoContext, publicationExamineConfigLJFF)) {
            return false;
        }
        PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.Private);
        CreativeStyleToastFactory.LIZLLL(C765500Tth.LIZIZ(), publicationExamineConfigLJFF.getPrivateNotAllowText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
        LIZLLL(baseShortVideoContext);
        return true;
    }

    public static void LJIIJ(final Function1 function1) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((PublicationExamineApi) CreativeNetworkFactory.LIZ(strLIZIZ, PublicationExamineApi.class, 1313, null)).getPublicationExamineConfig().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PublicationExamineConfig>() { // from class: X.0TqC
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(PublicationExamineConfig publicationExamineConfig) {
                PublicationExamineConfig t2 = publicationExamineConfig;
                Intrinsics.checkNotNullParameter(t2, "t");
                PublicationExamineController.LIZ.getClass();
                PublicationExamineController.LJIIIZ("requestPublicationExamineConfig success");
                C763310TqA.LIZIZ(t2);
                function1.invoke(t2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestPublicationExamineConfig error:");
                sb.append(e.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                publicationExamineController.getClass();
                PublicationExamineController.LJIIIZ(strRelease);
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    if (apiServerException.getRawResponse() instanceof PublicationExamineConfig) {
                        Function1<PublicationExamineConfig, Unit> function12 = function1;
                        Object rawResponse = apiServerException.getRawResponse();
                        Intrinsics.checkNotNull(rawResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig");
                        function12.invoke(rawResponse);
                        return;
                    }
                }
                function1.invoke(null);
            }
        });
    }

    @JvmStatic
    public static final void LJ(Function2<? super Boolean, ? super PublicationExamineConfig, Unit> onResult) {
        long storeTime;
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        LIZ.getClass();
        LJIILIIL();
        C763310TqA.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PublicationExamineConfigStoreModel publicationExamineConfigStoreModel = C763310TqA.LIZLLL;
        if (publicationExamineConfigStoreModel != null && jCurrentTimeMillis - publicationExamineConfigStoreModel.getStoreTime() <= C763310TqA.LIZJ) {
            if (jCurrentTimeMillis - publicationExamineConfigStoreModel.getStoreTime() > C763310TqA.LIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sync fetch config gap:");
                sb.append(jCurrentTimeMillis - publicationExamineConfigStoreModel.getStoreTime());
                LJIIIZ(StringBuilderCache.release(sb));
                onResult.invoke(Boolean.TRUE, publicationExamineConfigStoreModel.getConfig());
                LJIIJ(AFLambdaS375S0000000_18.get$arr$(37));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sync fetch config gap:");
            sb2.append(jCurrentTimeMillis - publicationExamineConfigStoreModel.getStoreTime());
            LJIIIZ(StringBuilderCache.release(sb2));
            onResult.invoke(Boolean.TRUE, publicationExamineConfigStoreModel.getConfig());
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sync fetch config gap:");
        if (publicationExamineConfigStoreModel != null) {
            storeTime = publicationExamineConfigStoreModel.getStoreTime();
        } else {
            storeTime = 0;
        }
        sb3.append(jCurrentTimeMillis - storeTime);
        LJIIIZ(StringBuilderCache.release(sb3));
        LJIIJ(new ALambdaS491S0200000_18((Function2) onResult, (Function2<? super Boolean, ? super PublicationExamineConfig, Unit>) publicationExamineConfigStoreModel, (PublicationExamineConfigStoreModel) 22));
    }

    @JvmStatic
    public static final void LJIIL(BaseShortVideoContext baseShortVideoContext) {
        Integer numValueOf;
        boolean z;
        LIZ.getClass();
        PublicationExamineConfig publicationExamineConfigLJFF = LJFF();
        if (publicationExamineConfigLJFF != null && baseShortVideoContext != null && LJIIIIZZ(baseShortVideoContext, publicationExamineConfigLJFF)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume AnchorType:");
            Anchor anchor = baseShortVideoContext.getCommerceModel().getAnchor();
            if (anchor != null) {
                numValueOf = Integer.valueOf(anchor.getType());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" starAtlasOrderId:");
            sb.append(baseShortVideoContext.getCommerceModel().getStarAtlasOrderId());
            LJIIIZ(StringBuilderCache.release(sb));
            boolean z2 = true;
            if (publicationExamineConfigLJFF.getRemainCount() <= 0) {
                z = true;
            } else {
                z = false;
            }
            boolean zLJI = LJI(baseShortVideoContext, publicationExamineConfigLJFF);
            if (publicationExamineConfigLJFF.getAllowStarAtlas() || baseShortVideoContext.getCommerceModel().getStarAtlasOrderId() == 0) {
                z2 = false;
            }
            if (z) {
                CreativeStyleToastFactory.LIZLLL(C765500Tth.LIZIZ(), publicationExamineConfigLJFF.getCountOverText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.CountOver);
                LIZLLL(baseShortVideoContext);
            } else if (zLJI) {
                CreativeStyleToastFactory.LIZLLL(C765500Tth.LIZIZ(), publicationExamineConfigLJFF.getShoppingNotAllowText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.Shop);
                LIZLLL(baseShortVideoContext);
            } else {
                if (!z2) {
                    return;
                }
                CreativeStyleToastFactory.LIZLLL(C765500Tth.LIZIZ(), publicationExamineConfigLJFF.getStarAtlasNotAllowText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.StarAtlas);
                LIZLLL(baseShortVideoContext);
            }
        }
    }

    public static boolean LJI(BaseShortVideoContext baseShortVideoContext, PublicationExamineConfig publicationExamineConfig) {
        Anchor anchor;
        if (publicationExamineConfig.getAllowShopping() || (anchor = baseShortVideoContext.getCommerceModel().getAnchor()) == null || anchor.getType() != 3) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(BaseShortVideoContext baseShortVideoContext, PublicationExamineConfig config) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (baseShortVideoContext.getPublishModel().getOpenPublicationExamineType() != null) {
            Integer openPublicationExamineType = baseShortVideoContext.getPublishModel().getOpenPublicationExamineType();
            if (openPublicationExamineType == null || openPublicationExamineType.intValue() != -1) {
                Integer openPublicationExamineType2 = baseShortVideoContext.getPublishModel().getOpenPublicationExamineType();
                int itemType = config.getItemType();
                if (openPublicationExamineType2 != null && openPublicationExamineType2.intValue() == itemType) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(final String str, final String str2) {
        final PublicationExamineConfig publicationExamineConfigLJFF = LJFF();
        if (str2 != null && str2.length() != 0) {
            String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
            ((PublicationExamineApi) CreativeNetworkFactory.LIZ(strLIZIZ, PublicationExamineApi.class, 1313, null)).cancelExamine(str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.0Tq9
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseResponse baseResponse) {
                    BaseResponse t2 = baseResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelExamineSuccess code:");
                    sb.append(t2.status_code);
                    sb.append(" msg:");
                    sb.append(t2.status_msg);
                    String strRelease = StringBuilderCache.release(sb);
                    publicationExamineController.getClass();
                    PublicationExamineController.LJIIIZ(strRelease);
                    PublicationExamineMob.LIZIZ(str, publicationExamineConfigLJFF, "", true);
                    Keva keva = C763320TqB.LIZ;
                    String cancelToken = str2;
                    Intrinsics.checkNotNullParameter(cancelToken, "cancelToken");
                    CancelExamineStoreModel cancelExamineStoreModel = C763320TqB.LIZIZ;
                    if (cancelExamineStoreModel != null) {
                        Intrinsics.checkNotNull(cancelExamineStoreModel);
                        if (Intrinsics.areEqual(cancelExamineStoreModel.getCancelToken(), cancelToken)) {
                            C763320TqB.LIZIZ = null;
                            C763320TqB.LIZ.storeString("CancelExamineStoreKey", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), C763320TqB.LIZIZ));
                        }
                    }
                    PublicationExamineController.LJIIJ(AFLambdaS375S0000000_18.get$arr$(35));
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    String creationId;
                    Intrinsics.checkNotNullParameter(e, "e");
                    boolean zLIZ = NetworkStateManager.getInstance().LIZ();
                    PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelExamineFailed error:");
                    sb.append(e.getMessage());
                    sb.append(" networkAvailable:");
                    sb.append(zLIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    publicationExamineController.getClass();
                    PublicationExamineController.LJIIIZ(strRelease);
                    if (zLIZ) {
                        String str3 = str;
                        PublicationExamineConfig publicationExamineConfig = publicationExamineConfigLJFF;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        PublicationExamineMob.LIZIZ(str3, publicationExamineConfig, message, true);
                        return;
                    }
                    Keva keva = C763320TqB.LIZ;
                    String str4 = str;
                    String cancelToken = str2;
                    Intrinsics.checkNotNullParameter(cancelToken, "cancelToken");
                    if (C763320TqB.LIZIZ != null) {
                        CancelExamineStoreModel cancelExamineStoreModel = C763320TqB.LIZIZ;
                        if (cancelExamineStoreModel != null) {
                            creationId = cancelExamineStoreModel.getCreationId();
                        } else {
                            creationId = null;
                        }
                        PublicationExamineMob.LIZIZ(creationId, PublicationExamineController.LJFF(), "new_cancel_failed", false);
                    }
                    C763320TqB.LIZIZ = new CancelExamineStoreModel(str4, cancelToken);
                    C763320TqB.LIZ.storeString("CancelExamineStoreKey", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), C763320TqB.LIZIZ));
                }
            });
            return;
        }
        PublicationExamineMob.LIZIZ(str, publicationExamineConfigLJFF, "null_token", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJIIJJI(BaseShortVideoContext shortVideoContext, LinkedHashMap<String, String> fieldmap) {
        String itemInfo;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        LIZ.getClass();
        PublicationExamineConfig publicationExamineConfigLJFF = LJFF();
        if (publicationExamineConfigLJFF != null && publicationExamineConfigLJFF.getShowType() != 0 && LJIIIIZZ(shortVideoContext, publicationExamineConfigLJFF) && (itemInfo = publicationExamineConfigLJFF.getItemInfo()) != null && itemInfo.length() != 0) {
            try {
                Map mapLJ = C01ZR.LJ(new JSONObject(itemInfo));
                if (mapLJ != null && !mapLJ.isEmpty()) {
                    for (Map.Entry entry : mapLJ.entrySet()) {
                        fieldmap.put(entry.getKey(), entry.getValue().toString());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pub12.pub13.pub46", "tracawpar29tma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LJIILJJIL(final CommonItemView commonItemView, final BaseShortVideoContext baseShortVideoContext, boolean z, boolean z2) {
        MicroAppModel microAppModel;
        String appId;
        final boolean z3;
        final boolean z4;
        float f;
        T t2;
        String str;
        Intrinsics.checkNotNullParameter(commonItemView, "commonItemView");
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        boolean z5 = false;
        if (z2) {
            return false;
        }
        boolean z6 = true;
        String appId2 = null;
        Boolean boolValueOf = null;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
            if (videoPublishEditModel.microAppModel != null || (((str = videoPublishEditModel.microAppId) != null && !StringsKt__StringsKt.isBlank(str)) || Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getShootWay(), "mp_record"))) {
                PublicationExamineController publicationExamineController = LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not add item, micro app, id:");
                sb.append(videoPublishEditModel.microAppId);
                sb.append(" shootWay:");
                sb.append(videoPublishEditModel.getEditReportModel().getShootWay());
                String strRelease = StringBuilderCache.release(sb);
                publicationExamineController.getClass();
                LJIIIZ(strRelease);
                return false;
            }
        } else if (baseShortVideoContext instanceof CreationData) {
            CreationData creationData = (CreationData) baseShortVideoContext;
            if (creationData.getMiniAppModel().getMicroAppModel() != null || (((microAppModel = creationData.getMiniAppModel().getMicroAppModel()) != null && (appId = microAppModel.getAppId()) != null && appId.length() != 0) || Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "mp_record"))) {
                PublicationExamineController publicationExamineController2 = LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not add item, micro app, id:");
                MicroAppModel microAppModel2 = creationData.getMiniAppModel().getMicroAppModel();
                if (microAppModel2 != null) {
                    appId2 = microAppModel2.getAppId();
                }
                sb2.append(appId2);
                sb2.append(" shootWay:");
                sb2.append(creationData.getEditReportModel().getShootWay());
                String strRelease2 = StringBuilderCache.release(sb2);
                publicationExamineController2.getClass();
                LJIIIZ(strRelease2);
                return false;
            }
        }
        PublicationExamineController publicationExamineController3 = LIZ;
        publicationExamineController3.getClass();
        final PublicationExamineConfig publicationExamineConfigLJFF = LJFF();
        if (publicationExamineConfigLJFF != null && publicationExamineConfigLJFF.getShowType() != 0) {
            commonItemView.setVisibility(0);
            commonItemView.setLeftIcon(R.drawable.__res_0x7f082a1a);
            commonItemView.setLeftText(publicationExamineConfigLJFF.getTitle());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                TextView tvwLeft = commonItemView.getTvwLeft();
                if (tvwLeft != null) {
                    tvwLeft.setTypeface(Typeface.DEFAULT_BOLD);
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                callResult.value = t2;
            }
            callScope.getCallResult();
            commonItemView.setDesc(publicationExamineConfigLJFF.getSubtitle());
            if (publicationExamineConfigLJFF.getRemainCount() <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            final boolean zLJFF = C0TDB.LJFF(baseShortVideoContext, null);
            final boolean zLJI = LJI(baseShortVideoContext, publicationExamineConfigLJFF);
            if (!publicationExamineConfigLJFF.getAllowStarAtlas() && baseShortVideoContext.getCommerceModel().getStarAtlasOrderId() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 || zLJFF || zLJI || z4) {
                z5 = true;
                if (LJIIIIZZ(baseShortVideoContext, publicationExamineConfigLJFF)) {
                    LJIIIZ("Error: Need update examine type before");
                    LIZLLL(baseShortVideoContext);
                }
            }
            publicationExamineController3.getClass();
            commonItemView.setChecked(LJIIIIZZ(baseShortVideoContext, publicationExamineConfigLJFF));
            boolean zLJIIIIZZ = LJIIIIZZ(baseShortVideoContext, publicationExamineConfigLJFF);
            Function1<? super Boolean, Unit> function1 = PublishCheck.LJIIIIZZ;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zLJIIIIZZ));
            }
            if (z5) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            commonItemView.setAlpha(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new View.OnClickListener() { // from class: X.0Tq8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC763290Tq8.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC763290Tq8 viewOnClickListenerC763290Tq8, View view) {
                    String simpleName;
                    if (!NoDoubleClickUtils.isDoubleClick(commonItemView)) {
                        if (z3) {
                            CreativeStyleToastFactory.LIZLLL(commonItemView.getContext(), publicationExamineConfigLJFF.getCountOverText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                            PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.CountOver);
                        } else if (zLJFF) {
                            CreativeStyleToastFactory.LIZLLL(commonItemView.getContext(), publicationExamineConfigLJFF.getPrivateNotAllowText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                            PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.Private);
                        } else if (zLJI) {
                            CreativeStyleToastFactory.LIZLLL(commonItemView.getContext(), publicationExamineConfigLJFF.getShoppingNotAllowText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                            PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.Shop);
                        } else if (z4) {
                            CreativeStyleToastFactory.LIZLLL(commonItemView.getContext(), publicationExamineConfigLJFF.getStarAtlasNotAllowText(), CreativeStyleToastFactory.ToastScene.PUBLISH);
                            PublicationExamineMob.LIZJ(baseShortVideoContext, publicationExamineConfigLJFF, PublicationExamineMob.BlockType.StarAtlas);
                        } else {
                            PublicationExamineController publicationExamineController4 = PublicationExamineController.LIZ;
                            BaseShortVideoContext baseShortVideoContext2 = baseShortVideoContext;
                            PublicationExamineConfig config = publicationExamineConfigLJFF;
                            publicationExamineController4.getClass();
                            if (PublicationExamineController.LJIIIIZZ(baseShortVideoContext2, config)) {
                                PublicationExamineController.LIZLLL(baseShortVideoContext2);
                            } else {
                                Intrinsics.checkNotNullParameter(config, "config");
                                CreativeMonitorExperiment.LJII("item_check_click", new ALambdaS491S0200000_18(baseShortVideoContext2, config, 23));
                                baseShortVideoContext2.getPublishModel().setOpenPublicationExamineType(Integer.valueOf(config.getItemType()));
                            }
                            CommonItemView commonItemView2 = commonItemView;
                            BaseShortVideoContext baseShortVideoContext3 = baseShortVideoContext;
                            PublicationExamineConfig publicationExamineConfig = publicationExamineConfigLJFF;
                            publicationExamineController4.getClass();
                            commonItemView2.setChecked(PublicationExamineController.LJIIIIZZ(baseShortVideoContext3, publicationExamineConfig));
                            boolean zLJIIIIZZ2 = PublicationExamineController.LJIIIIZZ(baseShortVideoContext3, publicationExamineConfig);
                            Function1<? super Boolean, Unit> function12 = PublishCheck.LJIIIIZZ;
                            if (function12 != null) {
                                function12.invoke(Boolean.valueOf(zLJIIIIZZ2));
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(viewOnClickListenerC763290Tq8.toString());
                            sb3.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pub12.pub13.PublicationExamineController$tryRenderPublicationExamineItem$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_publishcheck_publicationexamine_PublicationExamineController$tryRenderPublicationExamineItem$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("什么是");
                sb3.append(publicationExamineConfigLJFF.getTitle());
                XiguaVideoSyncHelper.LIZ(commonItemView, StringBuilderCache.release(sb3), new ACListenerS4S0300000_2(baseShortVideoContext, publicationExamineConfigLJFF, commonItemView, 143));
            }
            CreativeMonitorExperiment.LJII("item_check_enter_show", new ALambdaS491S0200000_18(baseShortVideoContext, publicationExamineConfigLJFF, 24));
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not add item, config:");
        if (publicationExamineConfigLJFF != null) {
            if (publicationExamineConfigLJFF.getShowType() == 0) {
                z6 = false;
            }
            boolValueOf = Boolean.valueOf(z6);
        }
        sb4.append(boolValueOf);
        LJIIIZ(StringBuilderCache.release(sb4));
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, X.0Qey] */
    @JvmStatic
    public static final void LIZIZ(final Activity activity, final BaseShortVideoContext shortVideoContext, boolean z, final Function0<Unit> goOnPublish, final Function0<Unit> stopPublish) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(goOnPublish, "goOnPublish");
        Intrinsics.checkNotNullParameter(stopPublish, "stopPublish");
        LIZ.getClass();
        final PublicationExamineConfig publicationExamineConfigLJFF = LJFF();
        if (publicationExamineConfigLJFF != null && LJIIIIZZ(shortVideoContext, publicationExamineConfigLJFF)) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (z && !activity.isFinishing()) {
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder.LIZ.LIZJ = activity.getString(R.string.__res_0x7f116cb7);
                    ?? LIZ2 = CreativeStyleProgressFactory.LIZ(activity, 1005, creativeStyleProgressBuilder);
                    LIZ2.show();
                    objectRef.element = LIZ2;
                } else {
                    TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.08wy
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0Qey] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Ref.ObjectRef<InterfaceC679930Qey> objectRef2 = objectRef;
                            Activity activity2 = activity;
                            CreativeStyleProgressBuilder creativeStyleProgressBuilder2 = new CreativeStyleProgressBuilder();
                            creativeStyleProgressBuilder2.LIZ.LIZJ = activity.getString(R.string.__res_0x7f116cb7);
                            ?? LIZ3 = CreativeStyleProgressFactory.LIZ(activity2, 1005, creativeStyleProgressBuilder2);
                            LIZ3.show();
                            objectRef2.element = LIZ3;
                        }
                    });
                }
            }
            Integer openPublicationExamineType = shortVideoContext.getPublishModel().getOpenPublicationExamineType();
            Intrinsics.checkNotNull(openPublicationExamineType);
            int iIntValue = openPublicationExamineType.intValue();
            final Function1<ExamineBeforePublishResult, Unit> function1 = new Function1<ExamineBeforePublishResult, Unit>() { // from class: com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController$checkAndUseExamineBeforePublish$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ExamineBeforePublishResult examineBeforePublishResult) {
                    ExamineBeforePublishResult examineBeforePublishResult2 = examineBeforePublishResult;
                    PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dismiss loadingDialog ");
                    sb.append(objectRef.element);
                    String strRelease = StringBuilderCache.release(sb);
                    publicationExamineController.getClass();
                    PublicationExamineController.LJIIIZ(strRelease);
                    InterfaceC679930Qey interfaceC679930Qey = objectRef.element;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                    if (examineBeforePublishResult2 == null) {
                        PublicationExamineController.LIZJ(activity, shortVideoContext, goOnPublish, publicationExamineConfigLJFF.getNetworkErrMsg(), publicationExamineConfigLJFF, false, new ALambdaS849S0100000_18(stopPublish, (Function0<Unit>) 34));
                    } else if (examineBeforePublishResult2.isExamineSuccess()) {
                        shortVideoContext.getPublishModel().setOpenPublicationExamineToken(examineBeforePublishResult2.getToken());
                        PublicationExamineController.LJIIJ(AFLambdaS375S0000000_18.get$arr$(36));
                        goOnPublish.invoke();
                    } else {
                        Keva keva = C763310TqA.LIZ;
                        PublicationExamineConfig publicationExamineConfig = publicationExamineConfigLJFF;
                        publicationExamineConfig.setShowType(examineBeforePublishResult2.getShowType());
                        publicationExamineConfig.setRemainCount(examineBeforePublishResult2.getRemainCount());
                        publicationExamineConfig.setSubtitle(examineBeforePublishResult2.getSubtitle());
                        C763310TqA.LIZIZ(publicationExamineConfig);
                        PublicationExamineController.LIZJ(activity, shortVideoContext, goOnPublish, examineBeforePublishResult2.getFailToast(), publicationExamineConfigLJFF, true, new ALambdaS543S0200000_18(shortVideoContext, (BaseShortVideoContext) stopPublish, (Function0<Unit>) 5));
                    }
                    return Unit.INSTANCE;
                }
            };
            LJIIIZ("requestExamineBeforePublish start");
            String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
            ((PublicationExamineApi) CreativeNetworkFactory.LIZ(strLIZIZ, PublicationExamineApi.class, 1313, null)).checkAndUseExamineBeforePublish(iIntValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ExamineBeforePublishResult>() { // from class: X.0TqD
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(ExamineBeforePublishResult t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    function1.invoke(t2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestExamineBeforePublish error:");
                    sb.append(e.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    publicationExamineController.getClass();
                    PublicationExamineController.LJIIIZ(strRelease);
                    if (e instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) e;
                        if (apiServerException.getRawResponse() instanceof ExamineBeforePublishResult) {
                            Function1<ExamineBeforePublishResult, Unit> function12 = function1;
                            Object rawResponse = apiServerException.getRawResponse();
                            Intrinsics.checkNotNull(rawResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.publishcheck.publicationexamine.ExamineBeforePublishResult");
                            function12.invoke(rawResponse);
                            return;
                        }
                    }
                    function1.invoke(null);
                }
            });
            return;
        }
        LIZLLL(shortVideoContext);
        goOnPublish.invoke();
    }

    public static final void LIZJ(Activity activity, BaseShortVideoContext baseShortVideoContext, Function0<Unit> function0, String str, PublicationExamineConfig config, boolean z, Function0<Unit> function02) {
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIILL = false;
        c2260271DSc.LIZ = str;
        c1drd.LIZIZ("继续发布", new ACListenerS6S0310000_18(config, baseShortVideoContext, function0, z, 0));
        c1drd.LIZ("暂不发布", new ACListenerS6S0310000_18(config, baseShortVideoContext, function02, z, 1));
        CreativeStyleDialogFactory.LIZ(activity, 1801, c1drd).show();
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeMonitorExperiment.LJII("item_check_pop_release_show", new ALambdaS46S0210000_18(baseShortVideoContext, config, z, 0));
    }
}
