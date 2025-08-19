package com.bytedance.xbridge.cn.gen;

import X.C0LFV;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.DownloadType;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.PrivateStatus;
import com.ss.android.ugc.aweme.openplatform.openentity.publish.ToastTypeAfterPublish;
import com.ss.android.ugc.aweme.openplatform.share.ShareRespHelper;
import com.ss.android.ugc.aweme.openplatform.share.base.ShareFrom;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_openPlatform_showOpenShare {
    public static IDLXBridgeMethod create() {
        return new C0LFV() { // from class: X.0LFT
            public final String d = "ShowOpenShareMethod";

            /* JADX WARN: Type inference failed for: r0v47, types: [X.0LFt] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                int iIntValue;
                int iIntValue2;
                List<String> urlList;
                String uri;
                Integer numValueOf;
                String urlKey;
                Number height;
                Number width;
                C0LFU params = (C0LFU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final FragmentActivity fragmentActivity = (FragmentActivity) bridgeContext.getOwnerActivity();
                if (fragmentActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                    return;
                }
                Share$Request share$Request = new Share$Request();
                share$Request.mClientKey = params.getClientKey();
                share$Request.mMediaContent = new C544140LFp();
                Number type = params.getMediaContent().getType();
                int iIntValue3 = 0;
                int iValueOf = 0;
                if (Intrinsics.areEqual((Object) type, (Object) 0)) {
                    C544010LFc c544010LFc = new C544010LFc();
                    c544010LFc.LIZ = new ArrayList<>();
                    List<String> path = params.getMediaContent().getPath();
                    if (path != null) {
                        c544010LFc.LIZ.addAll(path);
                    }
                    share$Request.mMediaContent.LIZ = c544010LFc;
                } else if (Intrinsics.areEqual((Object) type, (Object) 1)) {
                    C544090LFk c544090LFk = new C544090LFk();
                    List<String> path2 = params.getMediaContent().getPath();
                    if (path2 != null) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        c544090LFk.LIZ = arrayList;
                        arrayList.addAll(path2);
                    }
                    share$Request.mMediaContent.LIZ = c544090LFk;
                } else if (Intrinsics.areEqual((Object) type, (Object) 2)) {
                    C543990LFa c543990LFa = new C543990LFa();
                    List<String> path3 = params.getMediaContent().getPath();
                    if (path3 != null) {
                        ArrayList<String> arrayList2 = new ArrayList<>();
                        c543990LFa.LIZ = arrayList2;
                        arrayList2.addAll(path3);
                    }
                    share$Request.mMediaContent.LIZ = c543990LFa;
                } else if (Intrinsics.areEqual((Object) type, (Object) 3)) {
                    C544130LFo c544130LFo = new C544130LFo();
                    c544130LFo.LIZ = params.getMediaContent().getMusicId();
                    share$Request.mMediaContent.LIZ = c544130LFo;
                } else if (Intrinsics.areEqual((Object) type, (Object) 4)) {
                    C544120LFn c544120LFn = new C544120LFn();
                    c544120LFn.LIZ = params.getMediaContent().getVideoId();
                    share$Request.mMediaContent.LIZ = c544120LFn;
                } else if (Intrinsics.areEqual((Object) type, (Object) 5)) {
                    C0LDH c0ldh = new C0LDH();
                    c0ldh.LIZ = params.getMediaContent().getText();
                    share$Request.mMediaContent.LIZ = c0ldh;
                }
                share$Request.mState = params.getState();
                share$Request.shareToType = params.getShareToType().intValue();
                share$Request.shareToPublish = Intrinsics.areEqual((Object) params.getShareToPublish(), (Object) 1);
                share$Request.feature = params.getFeature();
                InterfaceC544030LFe microAppInfo = params.getMicroAppInfo();
                if (microAppInfo != null) {
                    C0LEP c0lep = new C0LEP();
                    c0lep.LJ(microAppInfo.getAppId());
                    c0lep.LJFF(microAppInfo.getAppTitle());
                    c0lep.LJII(microAppInfo.getDesc());
                    c0lep.LJI(microAppInfo.getAppUrl());
                    c0lep.LJ = microAppInfo.getThirdAppSchema();
                    share$Request.mMicroAppInfo = c0lep;
                }
                InterfaceC544020LFd anchorInfo = params.getAnchorInfo();
                if (anchorInfo != null) {
                    C544110LFm c544110LFm = new C544110LFm();
                    Number anchorBusinessType = anchorInfo.getAnchorBusinessType();
                    if (anchorBusinessType != null) {
                        iIntValue3 = anchorBusinessType.intValue();
                    }
                    c544110LFm.LIZ = iIntValue3;
                    c544110LFm.LIZIZ = anchorInfo.getAnchorTitle();
                    c544110LFm.LIZLLL = anchorInfo.getAnchorContent();
                    UrlModel urlModel = new UrlModel();
                    C0LFY anchorIcon = anchorInfo.getAnchorIcon();
                    if (anchorIcon != null) {
                        urlList = anchorIcon.getUrlList();
                    } else {
                        urlList = null;
                    }
                    urlModel.setUrlList(urlList);
                    C0LFY anchorIcon2 = anchorInfo.getAnchorIcon();
                    if (anchorIcon2 != null) {
                        uri = anchorIcon2.getUri();
                    } else {
                        uri = null;
                    }
                    urlModel.setUri(uri);
                    C0LFY anchorIcon3 = anchorInfo.getAnchorIcon();
                    if (anchorIcon3 != null && (width = anchorIcon3.getWidth()) != null) {
                        numValueOf = Integer.valueOf(width.intValue());
                    } else {
                        numValueOf = 0;
                    }
                    urlModel.setWidth(numValueOf);
                    C0LFY anchorIcon4 = anchorInfo.getAnchorIcon();
                    if (anchorIcon4 != null && (height = anchorIcon4.getHeight()) != null) {
                        iValueOf = Integer.valueOf(height.intValue());
                    }
                    urlModel.setHeight(iValueOf);
                    C0LFY anchorIcon5 = anchorInfo.getAnchorIcon();
                    if (anchorIcon5 != null) {
                        urlKey = anchorIcon5.getUrlKey();
                    } else {
                        urlKey = null;
                    }
                    urlModel.setUrlKey(urlKey);
                    c544110LFm.LIZJ = urlModel;
                    share$Request.mAnchorInfo = c544110LFm;
                }
                C0LFH c0lfh = new C0LFH();
                C543140LBt c543140LBt = new C543140LBt();
                c543140LBt.LIZ = true;
                c543140LBt.LIZIZ = ToastTypeAfterPublish.DisableSnackbar;
                c0lfh.LJIILIIL = c543140LBt;
                InterfaceC544000LFb titleObject = params.getTitleObject();
                if (titleObject != null) {
                    C543700LDx c543700LDx = new C543700LDx();
                    c0lfh.LIZIZ = c543700LDx;
                    c543700LDx.LIZIZ = titleObject.getTitle();
                    c0lfh.LIZIZ.LIZJ = titleObject.getShortTitle();
                    List<InterfaceC544060LFh> hashtagTitleMarkers = titleObject.getHashtagTitleMarkers();
                    if (hashtagTitleMarkers != null) {
                        for (InterfaceC544060LFh interfaceC544060LFh : hashtagTitleMarkers) {
                            C543700LDx c543700LDx2 = c0lfh.LIZIZ;
                            C543660LDt c543660LDt = new C543660LDt();
                            c543660LDt.LIZIZ = interfaceC544060LFh.getName();
                            Number start = interfaceC544060LFh.getStart();
                            if (start != null) {
                                iIntValue2 = start.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            c543660LDt.LIZ = iIntValue2;
                            c543700LDx2.LIZ(c543660LDt);
                        }
                    }
                    List<InterfaceC544070LFi> mentionTitleMarkers = titleObject.getMentionTitleMarkers();
                    if (mentionTitleMarkers != null) {
                        for (InterfaceC544070LFi interfaceC544070LFi : mentionTitleMarkers) {
                            C543700LDx c543700LDx3 = c0lfh.LIZIZ;
                            C543620LDp c543620LDp = new C543620LDp();
                            c543620LDp.LIZIZ = interfaceC544070LFi.getOpenid();
                            Number start2 = interfaceC544070LFi.getStart();
                            if (start2 != null) {
                                iIntValue = start2.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            c543620LDp.LIZ = iIntValue;
                            c543700LDx3.LIZ(c543620LDp);
                        }
                    }
                }
                C0LFZ stickersObject = params.getStickersObject();
                if (stickersObject != null) {
                    C543710LDy c543710LDy = new C543710LDy();
                    c0lfh.LIZ = c543710LDy;
                    Map<String, Object> poiSticker = stickersObject.getPoiSticker();
                    if (poiSticker != null) {
                        try {
                            c543710LDy.LIZLLL = (C543680LDv) GsonUtil.fromJson(GsonUtil.toJson(poiSticker), C543680LDv.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                            C535900KtF.LIZJ(this.d, "poiSticker json parse error", e);
                        }
                    }
                    Map<String, Object> quickFlashSticker = stickersObject.getQuickFlashSticker();
                    if (quickFlashSticker != null) {
                        try {
                            c543710LDy.LJ = (C543690LDw) GsonUtil.fromJson(GsonUtil.toJson(quickFlashSticker), C543690LDw.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                            C535900KtF.LIZJ(this.d, "quickFlashSticker json parse error", e2);
                        }
                    }
                    List<Object> hashtagStickers = stickersObject.getHashtagStickers();
                    if (hashtagStickers != null) {
                        Iterator<T> it = hashtagStickers.iterator();
                        while (it.hasNext()) {
                            try {
                                c543710LDy.LIZ((C0LE0) GsonUtil.fromJson(GsonUtil.toJson(it.next()), C543650LDs.class));
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                                C535900KtF.LIZJ(this.d, "hashtagStickers json parse error", e3);
                            }
                        }
                    }
                    List<Object> mentionStickers = stickersObject.getMentionStickers();
                    if (mentionStickers != null) {
                        Iterator<T> it2 = mentionStickers.iterator();
                        while (it2.hasNext()) {
                            try {
                                c543710LDy.LIZ((C0LE0) GsonUtil.fromJson(GsonUtil.toJson(it2.next()), C543630LDq.class));
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                                C535900KtF.LIZJ(this.d, "mentionStickers json parse error", e4);
                            }
                        }
                    }
                    List<Object> customStickers = stickersObject.getCustomStickers();
                    if (customStickers != null) {
                        Iterator<T> it3 = customStickers.iterator();
                        while (it3.hasNext()) {
                            try {
                                c543710LDy.LIZ((C0LE0) GsonUtil.fromJson(GsonUtil.toJson(it3.next()), C543640LDr.class));
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                                C535900KtF.LIZJ(this.d, "customStickers json parse error", e5);
                            }
                        }
                    }
                }
                InterfaceC544050LFg musicParamObject = params.getMusicParamObject();
                if (musicParamObject != null) {
                    C0LFG c0lfg = new C0LFG();
                    String musicId = musicParamObject.getMusicId();
                    Intrinsics.checkNotNullParameter(musicId, "<set-?>");
                    c0lfg.LIZ = musicId;
                    Number start3 = musicParamObject.getStart();
                    if (start3 != null) {
                        c0lfg.LIZIZ = start3.intValue();
                    }
                    c0lfh.LIZJ = c0lfg;
                }
                Number downloadType = params.getDownloadType();
                if (downloadType != null) {
                    c0lfh.LJIIJ = DownloadType.getDownloadType(downloadType.intValue());
                }
                Number privateStatus = params.getPrivateStatus();
                if (privateStatus != null) {
                    c0lfh.LJIIIZ = PrivateStatus.getPrivateStatus(privateStatus.intValue());
                }
                c0lfh.LJII = params.getPoiId();
                InterfaceC544100LFl effectObject = params.getEffectObject();
                if (effectObject != null) {
                    C0LDZ c0ldz = new C0LDZ();
                    c0ldz.LIZ = effectObject.getEffectId();
                    c0lfh.LJIIL = c0ldz;
                }
                InterfaceC544040LFf dailyParam = params.getDailyParam();
                if (dailyParam != null) {
                    c0lfh.LIZLLL = dailyParam.getShareDailyH5Path();
                    c0lfh.LJ = dailyParam.getShareDailyBGUrl();
                    if (dailyParam.getDailyScale() != null) {
                        Number dailyScale = dailyParam.getDailyScale();
                        Intrinsics.checkNotNull(dailyScale);
                        c0lfh.LJIIIIZZ = Float.valueOf(dailyScale.floatValue());
                    }
                    if (dailyParam.getShareDailyBGBaseColor() != null) {
                        try {
                            c0lfh.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dailyParam.getShareDailyBGBaseColor());
                        } catch (Exception e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                            C535900KtF.LIZJ(this.d, "shareDailyBGBaseColor parse error", e6);
                        }
                    }
                    if (dailyParam.getShareDailyBGComplementaryColor() != null) {
                        try {
                            c0lfh.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dailyParam.getShareDailyBGComplementaryColor());
                        } catch (Exception e7) {
                            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.o.web14.xb.sho17", "bushre", "java/lang/Exception", ProfileManager.VERSION);
                            C535900KtF.LIZJ(this.d, "shareDailyBGComplementaryColor parse error", e7);
                        }
                    }
                    if (dailyParam.getDailyContentType() != null) {
                        Number dailyContentType = dailyParam.getDailyContentType();
                        Intrinsics.checkNotNull(dailyContentType);
                        c0lfh.LJIIJJI = dailyContentType.intValue();
                    }
                }
                share$Request.shareParam = c0lfh;
                Bundle bundle = new Bundle();
                share$Request.toBundle(bundle);
                Intent intent = new Intent();
                intent.putExtras(bundle);
                final C544080LFj c544080LFj = new C544080LFj(new C0LFF(fragmentActivity, intent, ShareFrom.JSB, 0L, true, 8), new C0LGZ() { // from class: X.0LFt
                    @Override // X.C0LGZ, X.InterfaceC544500LGz
                    public final void LJ(Activity activity, OpenShareResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        CompletionBlock<InterfaceC544170LFs> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC544170LFs.class);
                        InterfaceC544170LFs interfaceC544170LFs = (InterfaceC544170LFs) xBaseModelCreateXModel;
                        interfaceC544170LFs.setCode(1);
                        interfaceC544170LFs.setErrorCode(Integer.valueOf(((ShareRespHelper.ThirdShareError) result.LJI.getValue()).LIZ()));
                        interfaceC544170LFs.setErrorMsg(((ShareRespHelper.ThirdShareError) result.LJI.getValue()).LIZIZ());
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                });
                C535900KtF.LJ(c544080LFj.LIZJ, "share");
                C0LGZ c0lgz = new C0LGZ() { // from class: X.0LH0
                    @Override // X.C0LGZ, X.InterfaceC544500LGz
                    public final void LJII(C0LFF shareData) {
                        Intrinsics.checkNotNullParameter(shareData, "shareData");
                        C544080LFj c544080LFj2 = c544080LFj;
                        c544080LFj2.getClass();
                        ThreadUtils.runOnUiThread(new C0LH6(c544080LFj2));
                        InterfaceC544500LGz interfaceC544500LGz = c544080LFj.LIZIZ;
                        if (interfaceC544500LGz != null) {
                            interfaceC544500LGz.LJII(shareData);
                        }
                    }

                    @Override // X.C0LGZ, X.InterfaceC544500LGz
                    public final void LJIIIIZZ(C0LFF shareData) {
                        Intrinsics.checkNotNullParameter(shareData, "shareData");
                        final C544080LFj c544080LFj2 = c544080LFj;
                        final FragmentActivity fragmentActivity2 = fragmentActivity;
                        c544080LFj2.getClass();
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LH1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ToastDialog toastDialog;
                                final C544080LFj c544080LFj3 = c544080LFj2;
                                c544080LFj3.LIZLLL = DuxToast.showDoubleBallLoadingToast(fragmentActivity2, "正在加载", new DuxToast.onLoadingCancelListener() { // from class: X.0LH7
                                    @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                                    public final void LIZ(PopupToast popupToast) {
                                        C544480LGx c544480LGx;
                                        popupToast.onDestroy();
                                        C544080LFj c544080LFj4 = c544080LFj3;
                                        C544480LGx c544480LGx2 = c544080LFj4.LJ;
                                        if (c544480LGx2 != null && !c544480LGx2.isDisposed() && (c544480LGx = c544080LFj4.LJ) != null) {
                                            c544480LGx.dispose();
                                        }
                                    }
                                });
                                final C544080LFj c544080LFj4 = c544080LFj2;
                                PopupToast popupToast = c544080LFj4.LIZLLL;
                                if (popupToast != null && (toastDialog = popupToast.LIZLLL) != null) {
                                    GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(toastDialog, new DialogInterface.OnCancelListener() { // from class: X.0LH8
                                        @Override // android.content.DialogInterface.OnCancelListener
                                        public final void onCancel(DialogInterface dialogInterface) {
                                            C544480LGx c544480LGx;
                                            C544080LFj c544080LFj5 = c544080LFj4;
                                            C544480LGx c544480LGx2 = c544080LFj5.LJ;
                                            if (c544480LGx2 != null && !c544480LGx2.isDisposed() && (c544480LGx = c544080LFj5.LJ) != null) {
                                                c544480LGx.dispose();
                                            }
                                        }
                                    });
                                }
                            }
                        });
                        InterfaceC544500LGz interfaceC544500LGz = c544080LFj.LIZIZ;
                        if (interfaceC544500LGz != null) {
                            interfaceC544500LGz.LJIIIIZZ(shareData);
                        }
                    }

                    @Override // X.C0LGZ, X.InterfaceC544500LGz
                    public final void LJ(Activity activity, OpenShareResult result) {
                        int i;
                        ShareContext shareContext;
                        Integer numValueOf2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        C544080LFj c544080LFj2 = c544080LFj;
                        c544080LFj2.getClass();
                        ThreadUtils.runOnUiThread(new C0LH6(c544080LFj2));
                        if (activity != null && result.LIZJ == 1 && (i = result.LIZ) != 20000 && i != 20015 && (shareContext = result.LIZLLL) != null && (numValueOf2 = Integer.valueOf(shareContext.shareExtensionType & 15)) != null && numValueOf2.intValue() == 2) {
                            String className = activity.getComponentName().getClassName();
                            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                            if (!TextUtils.equals(className, "com.ss.android.ugc.aweme.main.MainActivity") && !TextUtils.equals(className, "com.ss.android.ugc.aweme.splash.SplashActivity")) {
                                C535900KtF.LJ(c544080LFj.LIZJ, "sendResponse finish SystemShareActivity");
                                activity.finish();
                            }
                        }
                        InterfaceC544500LGz interfaceC544500LGz = c544080LFj.LIZIZ;
                        if (interfaceC544500LGz != null) {
                            interfaceC544500LGz.LJ(activity, result);
                        }
                    }
                };
                SharePipeline sharePipeline = new SharePipeline();
                sharePipeline.LIZLLL(new C544260LGb());
                sharePipeline.LIZLLL(new C0LH3());
                sharePipeline.LIZLLL(c0lgz);
                c544080LFj.LJ = sharePipeline.LJIIJJI(fragmentActivity, c544080LFj.LIZ, true, null);
            }
        };
    }
}
