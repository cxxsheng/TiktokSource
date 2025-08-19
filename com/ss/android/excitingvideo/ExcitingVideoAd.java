package com.ss.android.excitingvideo;

import X.C0JXO;
import X.C1099300ebV;
import X.C1778280wGd;
import X.C18O4;
import X.C19813312Xg;
import X.C21435118nq;
import X.C21451218qR;
import X.C21451418qT;
import X.C21452118qa;
import X.C21453018qj;
import X.C21453618qp;
import X.C21456118rE;
import X.C21458518rc;
import X.C21460718ry;
import X.C21469018tJ;
import X.C412480Fzf;
import X.C440450H8u;
import X.HandlerC1098210eZk;
import X.InterfaceC1561020qcD;
import X.InterfaceC19874012id;
import X.InterfaceC21436718o6;
import X.InterfaceC21449618qB;
import X.InterfaceC21452518qe;
import X.InterfaceC21453418qn;
import X.InterfaceC21453518qo;
import X.InterfaceC21453818qr;
import X.InterfaceC21454918r2;
import X.InterfaceC21460018rr;
import X.InterfaceC21461618s7;
import X.InterfaceC21467218t1;
import X.InterfaceC21481718vM;
import X.InterfaceC21481818vN;
import X.InterfaceC21488618wT;
import X.InterfaceC440460H8v;
import X.InterfaceC547880LTz;
import Y.ARunnableS363S0100000_27;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.download.InnerDownloader;
import com.bytedance.android.ad.rewarded.draw.IRewardAdDrawFragmentFactory;
import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.bytedance.android.ad.rewarded.pitaya.RewardAdPitayaManager$queryPackage$1;
import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ILynxEmojiAdapterFactory;
import com.ss.android.ad.lynx.geckox.RewardAdGeckoUtils;
import com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService;
import com.ss.android.ad.lynx.template.url.ITemplateDataFetcher;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IAdEventListener;
import com.ss.android.excitingvideo.IImageLoadFactory;
import com.ss.android.excitingvideo.IImageLoadListener;
import com.ss.android.excitingvideo.IOpenLiveListener;
import com.ss.android.excitingvideo.ImageLoadCallback;
import com.ss.android.excitingvideo.depend.IRouterDepend;
import com.ss.android.excitingvideo.draw.RewardAdEnvManager;
import com.ss.android.excitingvideo.dynamicad.DynamicAdManager;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.live.ILiveStatusListener;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.AdEventModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.network.ArmorParamsManager;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import com.ss.android.excitingvideo.sdk.ExcitingVideoFragment;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.sdk.ICustomDialogListener;
import com.ss.android.excitingvideo.sdk.ICustomToastListener;
import com.ss.android.excitingvideo.sdk.IDialogInfoListener;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListener;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.sdk.PreloadRequestManager;
import com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper;
import com.ss.android.excitingvideo.track.ITrackerListener;
import com.ss.android.excitingvideo.track.TrackEventModel;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.excitingvideo.view.LoadingDialogFragment;
import com.ss.android.mannor.mannorarmor.MannorArmorCallApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ExcitingVideoAd {
    public static /* synthetic */ Context LIZ(Context context) {
        lambda$setGlobalContext$0(context);
        return context;
    }

    public static /* synthetic */ Context lambda$setGlobalContext$0(Context context) {
        return context;
    }

    public static void initActivityLifecycleMonitor() {
        C440450H8u c440450H8u = C440450H8u.a;
        C21460718ry listener = new InterfaceC440460H8v() { // from class: X.18ry
            @Override // X.InterfaceC440460H8v
            public final void onAppBackground() {
                C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk() { // from class: X.18rz
                    @Override // X.AbstractC21459318rk
                    public final JSONObject LIZ() {
                        return new JSONObject();
                    }
                });
            }

            @Override // X.InterfaceC440460H8v
            public final void onAppForeground() {
                C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk() { // from class: X.18s0
                    @Override // X.AbstractC21459318rk
                    public final JSONObject LIZ() {
                        return new JSONObject();
                    }
                });
            }
        };
        Intrinsics.checkNotNullParameter(listener, "listener");
        C440450H8u.b.add(listener);
    }

    public static void initDefaultInnerService() {
        IGeckoTemplateService iGeckoTemplateService;
        BDAServiceManager.registerService(IAppContextDepend.class, new IAppContextDepend() { // from class: X.18qz
            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getAppId() {
                LIZ();
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getAppName() {
                LIZ();
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getChannel() {
                LIZ();
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getDeviceId() {
                LIZ();
                return TeaAgent.getServerDeviceId();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getInstallId() {
                return AppLog.getInstallId();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getLanguage() {
                return IAppContextDepend.DefaultImpls.getLanguage(this);
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getLaunchModel() {
                return IAppContextDepend.DefaultImpls.getLaunchModel(this);
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getManifestVersionCode() {
                return IAppContextDepend.DefaultImpls.getManifestVersionCode(this);
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getOpenUdid() {
                return IAppContextDepend.DefaultImpls.getOpenUdid(this);
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getPackageName() {
                LIZ();
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getUpdateVersionCode() {
                LIZ();
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getUuid() {
                return IAppContextDepend.DefaultImpls.getUuid(this);
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getVersionCode() {
                LIZ();
                return null;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getVersionName() {
                LIZ();
                return null;
            }

            public static C21453618qp LIZ() {
                return (C21453618qp) BDAServiceManager.getService(C21453618qp.class, null);
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final Context getApplicationContext() {
                C0JXO c0jxo = (C0JXO) BDAServiceManager.getService(C0JXO.class, null);
                if (c0jxo == null) {
                    return null;
                }
                return c0jxo.getContext();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getUserId() {
                InterfaceC21436718o6 interfaceC21436718o6 = (InterfaceC21436718o6) BDAServiceManager.getService(InterfaceC21436718o6.class, null);
                if (interfaceC21436718o6 == null) {
                    return null;
                }
                return interfaceC21436718o6.getUserId();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final boolean isDebug() {
                return DynamicAdManager.getInstance().isDebug();
            }

            @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
            public final String getMacAddress() {
                C13E7 c13e7LJI;
                if (BDAServiceManager.getService(AbstractC21454518qy.class, null) == null || (c13e7LJI = AbstractC21454518qy.LJI()) == null) {
                    return null;
                }
                return c13e7LJI.LIZ();
            }
        });
        BDAServiceManager.registerService(INetworkListenerCompat.class, new C21435118nq());
        BDAServiceManager.registerService(IAdImageDepend.class, new IAdImageDepend() { // from class: X.18li
            @Override // com.bytedance.android.ad.sdk.api.IAdImageDepend
            public final IAdImageView createAdImageView(Context context) {
                IImageLoadFactory iImageLoadFactory;
                IImageLoadListener iImageLoadListenerCreateImageLoad;
                if (context == null || (iImageLoadFactory = (IImageLoadFactory) BDAServiceManager.getService(IImageLoadFactory.class, null)) == null || (iImageLoadListenerCreateImageLoad = iImageLoadFactory.createImageLoad()) == null) {
                    return null;
                }
                return new IAdImageView(context, iImageLoadListenerCreateImageLoad) { // from class: X.18eE
                    public final Context LIZ;
                    public final IImageLoadListener LIZIZ;
                    public final View LIZJ;

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void LIZIZ(C2312151FVq adImageStyleParams) {
                        Intrinsics.checkNotNullParameter(adImageStyleParams, "adImageStyleParams");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final View getView() {
                        return this.LIZJ;
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void setCornersRadius(float f) {
                        this.LIZIZ.setRadius(this.LIZ, f, f, f, f);
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void setScaleType(ImageView.ScaleType scaleType) {
                        ImageView imageView;
                        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                        View view = this.LIZJ;
                        if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                            imageView.setScaleType(scaleType);
                        }
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void LIZ(float f, float f2) {
                        this.LIZIZ.setRadius(this.LIZ, f, 0.0f, 0.0f, f2);
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void LIZJ(InterfaceC21372118dg interfaceC21372118dg, AdImageParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        display(params, interfaceC21372118dg);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(iImageLoadListenerCreateImageLoad, "imageLoadListener");
                        this.LIZ = context;
                        this.LIZIZ = iImageLoadListenerCreateImageLoad;
                        View viewCreateImageView = iImageLoadListenerCreateImageLoad.createImageView(context, 0.0f);
                        Intrinsics.checkNotNullExpressionValue(viewCreateImageView, "imageLoadListener.createImageView(context, 0f)");
                        this.LIZJ = viewCreateImageView;
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void display(final AdImageParams params, final IAdImageDisplayListener iAdImageDisplayListener) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZIZ.setUrl(this.LIZ, params.LIZ, params.LIZLLL, params.LJ, new ImageLoadCallback() { // from class: X.18Zr
                            @Override // com.ss.android.excitingvideo.ImageLoadCallback
                            public final void onFail() {
                                IAdImageDisplayListener iAdImageDisplayListener2 = iAdImageDisplayListener;
                                if (iAdImageDisplayListener2 != null) {
                                    iAdImageDisplayListener2.onFailed(null, null);
                                }
                            }

                            @Override // com.ss.android.excitingvideo.ImageLoadCallback
                            public final void onSuccess() {
                                IAdImageDisplayListener iAdImageDisplayListener2 = iAdImageDisplayListener;
                                if (iAdImageDisplayListener2 != null) {
                                    AdImageParams adImageParams = params;
                                    iAdImageDisplayListener2.onSuccess(new AdImageInfo(adImageParams.LIZLLL, adImageParams.LJ));
                                }
                            }
                        });
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageView
                    public final void download(AdImageParams params, final IAdImageDownloadListener iAdImageDownloadListener) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZIZ.setUrl(this.LIZ, params.LIZ, params.LIZLLL, params.LJ, new ImageLoadCallback() { // from class: X.18eF
                            @Override // com.ss.android.excitingvideo.ImageLoadCallback
                            public final void onFail() {
                                IAdImageDownloadListener iAdImageDownloadListener2 = iAdImageDownloadListener;
                                if (iAdImageDownloadListener2 != null) {
                                    iAdImageDownloadListener2.onFailed();
                                }
                            }

                            @Override // com.ss.android.excitingvideo.ImageLoadCallback
                            public final void onSuccess() {
                                IAdImageDownloadListener iAdImageDownloadListener2 = iAdImageDownloadListener;
                                if (iAdImageDownloadListener2 != null) {
                                    iAdImageDownloadListener2.onSuccess();
                                }
                            }
                        });
                    }
                };
            }
        });
        BDAServiceManager.registerService(IAdEventDepend.class, new IAdEventDepend() { // from class: X.18qf
            @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
            public final void onEventV3(String eventName, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Context applicationContext = null;
                IAdEventListener iAdEventListener = (IAdEventListener) BDAServiceManager.getService(IAdEventListener.class, null);
                if (iAdEventListener != null) {
                    IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
                    if (iAppContextDepend != null) {
                        applicationContext = iAppContextDepend.getApplicationContext();
                    }
                    iAdEventListener.onAdEventV3(applicationContext, eventName, jSONObject);
                }
            }

            @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
            public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
                Context applicationContext = null;
                IAdEventListener iAdEventListener = (IAdEventListener) BDAServiceManager.getService(IAdEventListener.class, null);
                if (iAdEventListener != null) {
                    IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
                    if (iAppContextDepend != null) {
                        applicationContext = iAppContextDepend.getApplicationContext();
                    }
                    iAdEventListener.onAdEvent(applicationContext, str, str2, j, j2, null, jSONObject, 0);
                }
            }
        });
        BDAServiceManager.registerService(IAdTrackerDepend.class, new IAdTrackerDepend() { // from class: X.18nY
            @Override // com.bytedance.android.ad.sdk.api.IAdTrackerDepend
            public void onC2SEvent(AdTrackEventModel eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                ITrackerListener iTrackerListener = (ITrackerListener) BDAServiceManager.getService(ITrackerListener.class, null);
                if (iTrackerListener != null) {
                    C21433218nX c21433218nX = new C21433218nX();
                    c21433218nX.LJ = eventModel.getTrackLabel();
                    c21433218nX.LIZIZ = eventModel.getUrls();
                    c21433218nX.LIZ = eventModel.getAdId();
                    c21433218nX.LIZJ = eventModel.getLogExtra();
                    c21433218nX.LIZLLL = eventModel.getAdExtJson();
                    iTrackerListener.onTrackEvent(new TrackEventModel(c21433218nX));
                }
            }
        });
        BDAServiceManager.registerService(IALogDepend.class, new IALogDepend() { // from class: X.18qg
            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void d(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void v(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void w(String tag, String str, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void i(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                InterfaceC21488618wT interfaceC21488618wT = (InterfaceC21488618wT) BDAServiceManager.getService(InterfaceC21488618wT.class, null);
                if (interfaceC21488618wT != null) {
                    interfaceC21488618wT.LIZIZ();
                }
            }

            @Override // com.bytedance.android.ad.sdk.api.IALogDepend
            public final void e(String tag, String str, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                InterfaceC21488618wT interfaceC21488618wT = (InterfaceC21488618wT) BDAServiceManager.getService(InterfaceC21488618wT.class, null);
                if (interfaceC21488618wT != null) {
                    interfaceC21488618wT.LIZ();
                }
            }
        });
        BDAServiceManager.registerService(IAdSDKMonitorDepend.class, new IAdSDKMonitorDepend() { // from class: X.18qq
            @Override // com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend
            public final SDKMonitor registerSDKMonitor(int i, String sdkVersion, Map<String, String> map, List<String> list, List<String> list2) throws JSONException {
                Context applicationContext;
                IAppContextDepend iAppContextDepend;
                JSONObject jSONObject;
                List<String> listEmptyList = list;
                List<String> listEmptyList2 = list2;
                Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
                IAppContextDepend iAppContextDepend2 = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
                if (iAppContextDepend2 == null || (applicationContext = iAppContextDepend2.getApplicationContext()) == null) {
                    return null;
                }
                String strValueOf = String.valueOf(i);
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                SDKMonitorUtils.setConfigUrl(strValueOf, listEmptyList2);
                String strValueOf2 = String.valueOf(i);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                SDKMonitorUtils.setDefaultReportUrl(strValueOf2, listEmptyList);
                String strValueOf3 = String.valueOf(i);
                if (BDAServiceManager.getService(C21453618qp.class, null) == null || (iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null)) == null) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("device_id", iAppContextDepend.getDeviceId());
                        jSONObject.put("host_aid", iAppContextDepend.getAppId());
                        jSONObject.put("channel", iAppContextDepend.getChannel());
                        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, iAppContextDepend.getVersionName());
                        jSONObject.put("update_version_code", iAppContextDepend.getUpdateVersionCode());
                        jSONObject.put(Constants.PACKAGE_NAME, iAppContextDepend.getPackageName());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.ru.AdSDKMonitorDependCompat", "ghea", "org/json/JSONException", ProfileManager.VERSION);
                        RewardLogUtils.debug("getHeader() e: " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                SDKMonitorUtils.initMonitor(applicationContext, strValueOf3, jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.13KV
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final Map<String, String> getCommonParams() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final String getSessionId() {
                        return null;
                    }
                });
                JSONObject jSONObject2 = new JSONObject();
                try {
                    IAppContextDepend iAppContextDepend3 = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
                    jSONObject2.put("sdk_aid", i);
                    jSONObject2.put("sdk_version", "3.8.3");
                    jSONObject2.put("os_version", Build.VERSION.RELEASE);
                    if (iAppContextDepend3 != null) {
                        jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, iAppContextDepend3.getVersionName());
                        jSONObject2.put("update_version_code", iAppContextDepend3.getUpdateVersionCode());
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ad.rewarded.ru.AdSDKMonitorDependCompat", "logSdkSessionLaunch", "org/json/JSONException", ProfileManager.VERSION);
                    RewardLogUtils.debug("logSdkSessionLaunch() e: " + e2);
                }
                AdLog.Log log = AdLog.get();
                log.event("sdk_session_launch");
                log.param(jSONObject2);
                log.sendV3(applicationContext, false);
                InterfaceC21453818qr interfaceC21453818qr = (InterfaceC21453818qr) BDAServiceManager.getService(InterfaceC21453818qr.class, null);
                if (interfaceC21453818qr != null) {
                    interfaceC21453818qr.LIZ();
                }
                return SDKMonitorUtils.getInstance(String.valueOf(i));
            }
        });
        BDAServiceManager.registerService(InterfaceC21461618s7.class, new InterfaceC21461618s7() { // from class: X.18qi
            @Override // X.InterfaceC21461618s7
            public final void LIZJ(Activity activity) {
                UIUtils.hideStatusBar(activity);
            }

            @Override // X.InterfaceC21461618s7
            public final void LIZLLL(Activity activity) {
                UIUtils.showStatusBar(activity);
            }
        });
        final InterfaceC1561020qcD interfaceC1561020qcD = (InterfaceC1561020qcD) BDASdkServiceManager.Companion.getService(InterfaceC1561020qcD.class, null);
        BDARSettingsModel bDARSettingsModel = BDARSettingsManager.INSTANCE.get();
        if (bDARSettingsModel != null && bDARSettingsModel.LJJIJIIJI() && interfaceC1561020qcD != null) {
            iGeckoTemplateService = new IGeckoTemplateService(interfaceC1561020qcD) { // from class: X.0qhW
                public final InterfaceC1561020qcD LIZ;
                public InterfaceC1561080qcJ LIZIZ;
                public int LIZJ;

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final void checkUpdate() {
                    InterfaceC1561080qcJ interfaceC1561080qcJ = this.LIZIZ;
                    if (interfaceC1561080qcJ != null) {
                        interfaceC1561080qcJ.LIZJ();
                    }
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final int getTemplateVersion() throws IOException {
                    if (!isPackageActive()) {
                        return 1;
                    }
                    if (this.LIZJ == 1) {
                        LIZ();
                    }
                    return this.LIZJ;
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final boolean isPackageActive() {
                    InterfaceC1561080qcJ interfaceC1561080qcJ;
                    String channel = RewardAdGeckoUtils.INSTANCE.getChannel();
                    if (channel == null || (interfaceC1561080qcJ = this.LIZIZ) == null || !interfaceC1561080qcJ.LIZ(channel)) {
                        return false;
                    }
                    return true;
                }

                public final void LIZ() throws IOException {
                    InterfaceC1561080qcJ interfaceC1561080qcJ;
                    InputStream inputStream;
                    BufferedReader bufferedReader;
                    String channel = RewardAdGeckoUtils.INSTANCE.getChannel();
                    if (channel != null && (interfaceC1561080qcJ = this.LIZIZ) != null && (inputStream = interfaceC1561080qcJ.getInputStream(channel, "package.json")) != null) {
                        String str = AdGeckoUtils.LIZ;
                        try {
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                            if (inputStreamReader instanceof BufferedReader) {
                                bufferedReader = (BufferedReader) inputStreamReader;
                            } else {
                                bufferedReader = new BufferedReader(inputStreamReader, 8192);
                            }
                            JSONObject jSONObject = new JSONObject(TextStreamsKt.readText(bufferedReader));
                            inputStream.close();
                            this.LIZJ = jSONObject.optInt("version");
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.api.ge.AdGeckoUtils", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                            } finally {
                                inputStream.close();
                            }
                        }
                    }
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final void initGeckoClient() throws IOException {
                    List listEmptyList;
                    C2060707vW c2060707vWLJIL;
                    RewardLogUtils.debug("GeckoServiceImplNG begin initGeckoClient");
                    if (this.LIZIZ != null) {
                        return;
                    }
                    InterfaceC1561020qcD interfaceC1561020qcD2 = this.LIZ;
                    String channel = RewardAdGeckoUtils.INSTANCE.getChannel();
                    boolean zLIZIZ = false;
                    if (channel != null && channel.length() != 0) {
                        listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(channel);
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    BDARSettingsModel bDARSettingsModel2 = BDARSettingsManager.INSTANCE.get();
                    if (bDARSettingsModel2 != null && (c2060707vWLJIL = bDARSettingsModel2.LJIL()) != null) {
                        zLIZIZ = c2060707vWLJIL.LIZIZ();
                    }
                    this.LIZIZ = interfaceC1561020qcD2.LIZ("reward", new C1560990qcA(listEmptyList, zLIZIZ, true));
                    LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC1561020qcD, "geckoDepend");
                    this.LIZ = interfaceC1561020qcD;
                    this.LIZJ = 1;
                    initGeckoClient();
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final byte[] getTemplateDataByUrl(String str) throws IOException {
                    InterfaceC1561080qcJ interfaceC1561080qcJ;
                    InputStream inputStream;
                    RewardAdGeckoUtils rewardAdGeckoUtils = RewardAdGeckoUtils.INSTANCE;
                    String channel = rewardAdGeckoUtils.getChannel();
                    byte[] bytes = null;
                    if (channel != null && (interfaceC1561080qcJ = this.LIZIZ) != null && (inputStream = interfaceC1561080qcJ.getInputStream(channel, rewardAdGeckoUtils.getBundleFromUrl(str))) != null) {
                        String str2 = AdGeckoUtils.LIZ;
                        try {
                            bytes = ByteStreamsKt.readBytes(inputStream);
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.api.ge.AdGeckoUtils", "tbytar", "java/lang/Throwable", ProfileManager.VERSION);
                                return bytes;
                            } finally {
                                inputStream.close();
                            }
                        }
                    }
                    return bytes;
                }
            };
        } else {
            iGeckoTemplateService = new IGeckoTemplateService() { // from class: X.0qhV
                public Context LIZ;
                public volatile boolean LIZIZ;
                public int LIZJ = 1;
                public String LIZLLL;
                public String LJ;
                public long LJFF;
                public C1564280qhT LJI;

                public final String LIZIZ() {
                    String str = C1564280qhT.LIZJ;
                    Context context = this.LIZ;
                    Intrinsics.checkNotNull(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "webofflinex").getAbsolutePath());
                    sb.append(C1564280qhT.LIZJ);
                    return StringBuilderCache.release(sb);
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final void checkUpdate() {
                    C1564280qhT c1564280qhT;
                    C1564280qhT c1564280qhT2 = this.LJI;
                    if (c1564280qhT2 != null && c1564280qhT2.LIZIZ != null && this.LIZIZ && (c1564280qhT = this.LJI) != null) {
                        String str = this.LJ;
                        String str2 = C1564280qhT.LIZJ;
                        if (str != null && c1564280qhT.LIZ()) {
                            HashMap map = new HashMap();
                            String[] strArr = c1564280qhT.LIZ.LIZJ;
                            String[] strArr2 = null;
                            if (strArr == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("accessKeys");
                                strArr = null;
                            }
                            if (strArr.length != 0) {
                                String[] strArr3 = c1564280qhT.LIZ.LIZJ;
                                if (strArr3 != null) {
                                    strArr2 = strArr3;
                                } else {
                                    Intrinsics.throwUninitializedPropertyAccessException("accessKeys");
                                }
                                String str3 = strArr2[0];
                                if (str3 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(new CheckRequestBodyModel.TargetChannel(str));
                                    map.put(str3, arrayList);
                                }
                            }
                            GeckoClient geckoClient = c1564280qhT.LIZIZ;
                            if (geckoClient != null) {
                                geckoClient.checkUpdateMulti(map);
                            }
                        }
                    }
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final boolean isPackageActive() {
                    if (this.LIZIZ && this.LJI != null && !TextUtils.isEmpty(this.LIZLLL) && !TextUtils.isEmpty(this.LJ)) {
                        C1564280qhT c1564280qhT = this.LJI;
                        Intrinsics.checkNotNull(c1564280qhT);
                        String str = this.LJ;
                        String str2 = this.LIZLLL;
                        c1564280qhT.getClass();
                        if (str != null && str2 != null) {
                            String str3 = c1564280qhT.LIZ.LJ;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                str3 = null;
                            }
                            return ResLoadUtils.checkExist(new File(str3), str2, str);
                        }
                        throw new IllegalArgumentException("channel and accessKey can not be null using geckox.");
                    }
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[Catch: Exception -> 0x00c5, TRY_ENTER, TryCatch #4 {Exception -> 0x00c5, blocks: (B:8:0x0016, B:10:0x003d, B:12:0x0059, B:38:0x00b2, B:39:0x00b5, B:35:0x00ac, B:42:0x00bc, B:44:0x00c1, B:45:0x00c4, B:17:0x0073, B:18:0x007d, B:20:0x0083, B:21:0x0087, B:33:0x00a4), top: B:53:0x0016, inners: #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int getTemplateVersion() throws java.lang.Throwable {
                    /*
                        r11 = this;
                        boolean r0 = r11.isPackageActive()
                        r1 = 1
                        if (r0 != 0) goto L8
                        return r1
                    L8:
                        int r0 = r11.LIZJ
                        if (r0 != r1) goto Lcc
                        java.lang.String r8 = "updateTemplateVersionFromFile error"
                        java.lang.String r7 = "1"
                        java.lang.String r6 = "java/lang/Exception"
                        java.lang.String r5 = "utemveffi"
                        java.lang.String r4 = "c.s.a.ad.ly.gec5.gec6"
                        java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc5
                        java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r0 = r11.LIZIZ()     // Catch: java.lang.Exception -> Lc5
                        r2.<init>(r0)     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r1 = r11.LIZLLL     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r0 = r11.LJ     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r0 = com.bytedance.geckox.utils.ResLoadUtils.getChannelPath(r2, r1, r0)     // Catch: java.lang.Exception -> Lc5
                        r3.append(r0)     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Exception -> Lc5
                        r3.append(r0)     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)     // Catch: java.lang.Exception -> Lc5
                        boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Lc5
                        if (r0 != 0) goto Lcc
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc5
                        r1.<init>()     // Catch: java.lang.Exception -> Lc5
                        r1.append(r2)     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r0 = "package.json"
                        r1.append(r0)     // Catch: java.lang.Exception -> Lc5
                        java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> Lc5
                        java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> Lc5
                        r3.<init>(r0)     // Catch: java.lang.Exception -> Lc5
                        boolean r0 = r3.exists()     // Catch: java.lang.Exception -> Lc5
                        if (r0 == 0) goto Lcc
                        long r9 = r3.length()     // Catch: java.lang.Exception -> Lc5
                        r1 = 0
                        int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                        if (r0 == 0) goto Lcc
                        r1 = 0
                        java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
                        r9.<init>(r3)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
                        java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> L9d
                        r0.<init>(r9)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> L9d
                        java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> L9d
                        r3.<init>(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> L9d
                        kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        r0.<init>()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        r2.<init>()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                    L7d:
                        java.lang.String r0 = r3.readLine()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        if (r0 == 0) goto L87
                        r2.append(r0)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        goto L7d
                    L87:
                        org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        r1.<init>(r0)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        java.lang.String r0 = "version"
                        int r0 = r1.optInt(r0)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        r11.LIZJ = r0     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb9
                        goto Lb2
                    L99:
                        r0 = move-exception
                        goto La4
                    L9b:
                        r0 = move-exception
                        goto Lc1
                    L9d:
                        r0 = move-exception
                        goto La3
                    L9f:
                        r0 = move-exception
                        goto Lc4
                    La1:
                        r0 = move-exception
                        r9 = r1
                    La3:
                        r3 = r1
                    La4:
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Lb9
                        com.ss.android.excitingvideo.utils.RewardLogUtils.aLogError(r8, r0)     // Catch: java.lang.Throwable -> Lb9
                        if (r3 == 0) goto Laf
                        r3.close()     // Catch: java.lang.Exception -> Lc5
                    Laf:
                        if (r9 == 0) goto Lcc
                        goto Lb5
                    Lb2:
                        r3.close()     // Catch: java.lang.Exception -> Lc5
                    Lb5:
                        r9.close()     // Catch: java.lang.Exception -> Lc5
                        goto Lcc
                    Lb9:
                        r0 = move-exception
                        if (r3 == 0) goto Lbf
                        r3.close()     // Catch: java.lang.Exception -> Lc5
                    Lbf:
                        if (r9 == 0) goto Lc4
                    Lc1:
                        r9.close()     // Catch: java.lang.Exception -> Lc5
                    Lc4:
                        throw r0     // Catch: java.lang.Exception -> Lc5
                    Lc5:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                        com.ss.android.excitingvideo.utils.RewardLogUtils.aLogError(r8, r0)
                    Lcc:
                        int r0 = r11.LIZJ
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1564300qhV.getTemplateVersion():int");
                }

                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                public final void initGeckoClient() {
                    IAppContextDepend iAppContextDepend;
                    String deviceId;
                    long jLongValue;
                    C2060707vW c2060707vWLJIL;
                    Long longOrNull;
                    if (!this.LIZIZ && (iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null)) != null && (deviceId = iAppContextDepend.getDeviceId()) != null && deviceId.length() != 0) {
                        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
                        String channel = RewardAdGeckoUtils.INSTANCE.getChannel();
                        if (channel != null && channel.length() != 0) {
                            this.LIZ = iAppContextDepend.getApplicationContext();
                            String geckoAccessKey = DynamicAdManager.getInstance().getGeckoAccessKey();
                            this.LIZLLL = geckoAccessKey;
                            this.LJ = channel;
                            if (this.LIZ != null && !TextUtils.isEmpty(geckoAccessKey) && !TextUtils.isEmpty(channel)) {
                                try {
                                    C1564290qhU c1564290qhU = new C1564290qhU();
                                    String str = this.LIZLLL;
                                    Intrinsics.checkNotNull(str);
                                    c1564290qhU.LIZJ = new String[]{str};
                                    String str2 = this.LIZLLL;
                                    Intrinsics.checkNotNull(str2);
                                    c1564290qhU.LJIIIIZZ = new String[]{str2};
                                    Context context = this.LIZ;
                                    Intrinsics.checkNotNull(context);
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    c1564290qhU.LIZIZ = context;
                                    String versionName = iAppContextDepend.getVersionName();
                                    if (versionName == null) {
                                        versionName = "";
                                    }
                                    c1564290qhU.LIZLLL = versionName;
                                    c1564290qhU.LIZ = iAppContextDepend.getDeviceId();
                                    String path = LIZIZ();
                                    Intrinsics.checkNotNullParameter(path, "path");
                                    c1564290qhU.LJ = path;
                                    new GeckoUpdateListener() { // from class: X.0qhY
                                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                                        public final void onUpdateStart(UpdatePackage updatePackage) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("gecko update start updatePackage=");
                                            sb.append(updatePackage);
                                            RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
                                        }

                                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                                        public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("gecko update success updatePackage=");
                                            sb.append(updatePackage);
                                            RewardLogUtils.aLogError(StringBuilderCache.release(sb), th);
                                        }

                                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                                        public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("gecko update success updatePackage=");
                                            sb.append(updatePackage);
                                            sb.append(" version=");
                                            sb.append(j);
                                            RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
                                        }
                                    };
                                    ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                                    Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor()");
                                    c1564290qhU.LJI = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
                                    ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
                                    Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool, "newCachedThreadPool()");
                                    c1564290qhU.LJII = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
                                    String appId = iAppContextDepend.getAppId();
                                    if (appId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(appId)) != null) {
                                        jLongValue = longOrNull.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    c1564290qhU.LJFF = jLongValue;
                                    C1564280qhT c1564280qhT = new C1564280qhT(c1564290qhU);
                                    this.LJI = c1564280qhT;
                                    Intrinsics.checkNotNull(c1564280qhT);
                                    if (c1564280qhT.LIZ()) {
                                        this.LIZIZ = true;
                                        if (settings != null && (c2060707vWLJIL = settings.LJIL()) != null && c2060707vWLJIL.LIZIZ()) {
                                            checkUpdate();
                                        }
                                    }
                                    String str3 = C1564280qhT.LIZJ;
                                    Context context2 = this.LIZ;
                                    Intrinsics.checkNotNull(context2);
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                    BDARExecutors.INSTANCE.background().execute(new ARunnableS363S0100000_27(context2, 86));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.ad.ly.gec5.gec6", "ingeccli", "java/lang/Throwable", ProfileManager.VERSION);
                                    RewardLogUtils.aLogError("initGeckoClient error", th);
                                }
                            }
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x000e A[Catch: IOException -> 0x0026, TryCatch #0 {IOException -> 0x0026, blocks: (B:2:0x0000, B:4:0x0006, B:9:0x000e, B:11:0x001c), top: B:16:0x0000 }] */
                @Override // com.ss.android.ad.lynx.template.gecko.IGeckoTemplateService
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final byte[] getTemplateDataByUrl(java.lang.String r7) throws java.lang.Throwable {
                    /*
                        r6 = this;
                        byte[] r5 = r6.LIZ(r7)     // Catch: java.io.IOException -> L26
                        if (r5 == 0) goto Le
                        int r0 = r5.length     // Catch: java.io.IOException -> L26
                        if (r0 != 0) goto Lb
                        r0 = 1
                        goto Lc
                    Lb:
                        r0 = 0
                    Lc:
                        if (r0 == 0) goto L25
                    Le:
                        long r3 = java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L26
                        long r0 = r6.LJFF     // Catch: java.io.IOException -> L26
                        long r3 = r3 - r0
                        r1 = 300000(0x493e0, double:1.482197E-318)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L25
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L26
                        r6.LJFF = r0     // Catch: java.io.IOException -> L26
                        r6.checkUpdate()     // Catch: java.io.IOException -> L26
                    L25:
                        return r5
                    L26:
                        r4 = move-exception
                        java.lang.String r3 = "java/io/IOException"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.ad.ly.gec5.gec6"
                        java.lang.String r0 = "gtemdbur"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.String r0 = "getTmeplateDataByUrl error"
                        com.ss.android.excitingvideo.utils.RewardLogUtils.aLogError(r0, r4)
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1564300qhV.getTemplateDataByUrl(java.lang.String):byte[]");
                }

                /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final byte[] LIZ(java.lang.String r10) throws java.lang.Throwable {
                    /*
                        r9 = this;
                        android.content.Context r7 = r9.LIZ
                        r4 = 0
                        if (r7 == 0) goto Lab
                        java.lang.String r0 = r9.LIZLLL
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto Lab
                        X.0qhT r8 = r9.LJI
                        java.lang.String r6 = "1"
                        if (r8 == 0) goto L6c
                        java.lang.String r5 = r9.LIZLLL
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = r9.LJ
                        r1.append(r0)
                        java.lang.String r0 = java.io.File.separator
                        r1.append(r0)
                        com.ss.android.ad.lynx.geckox.RewardAdGeckoUtils r0 = com.ss.android.ad.lynx.geckox.RewardAdGeckoUtils.INSTANCE
                        java.lang.String r0 = r0.getBundleFromUrl(r10)
                        r1.append(r0)
                        java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "relativePath"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        if (r5 == 0) goto L5a
                        java.lang.String r0 = ""
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                        if (r0 != 0) goto L5a
                        X.0q5M r2 = new X.0q5M     // Catch: java.lang.Throwable -> L62
                        java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L62
                        X.0qhU r0 = r8.LIZ     // Catch: java.lang.Throwable -> L62
                        java.lang.String r0 = r0.LJ     // Catch: java.lang.Throwable -> L62
                        if (r0 != 0) goto L4f
                        java.lang.String r0 = "path"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L62
                        r0 = r4
                    L4f:
                        r1.<init>(r0)     // Catch: java.lang.Throwable -> L62
                        r2.<init>(r7, r1, r5)     // Catch: java.lang.Throwable -> L62
                        java.io.InputStream r3 = r2.LIZ(r3)     // Catch: java.lang.Throwable -> L62
                        goto L6d
                    L5a:
                        java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                        java.lang.String r0 = "geckox getFileInputStream accessKey can not be null or empty string"
                        r1.<init>(r0)
                        throw r1
                    L62:
                        r3 = move-exception
                        java.lang.String r2 = "java/lang/Throwable"
                        java.lang.String r1 = "c.s.a.ad.ly.gec5.GeckoxAdapter"
                        java.lang.String r0 = "getGeckoxInputStream"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r6)
                    L6c:
                        r3 = r4
                    L6d:
                        if (r3 == 0) goto Lab
                        java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L8d
                        r5.<init>()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> L8d
                        r0 = 4096(0x1000, float:5.74E-42)
                        byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> L89 java.lang.Throwable -> La3
                    L78:
                        int r1 = r3.read(r2)     // Catch: java.io.IOException -> L89 java.lang.Throwable -> La3
                        r0 = -1
                        if (r1 == r0) goto L84
                        r0 = 0
                        r5.write(r2, r0, r1)     // Catch: java.io.IOException -> L89 java.lang.Throwable -> La3
                        goto L78
                    L84:
                        byte[] r4 = r5.toByteArray()     // Catch: java.io.IOException -> L89 java.lang.Throwable -> La3
                        goto L9f
                    L89:
                        r3 = move-exception
                        goto L8f
                    L8b:
                        r0 = move-exception
                        goto La5
                    L8d:
                        r3 = move-exception
                        r5 = r4
                    L8f:
                        java.lang.String r2 = "c.s.a.ad.ly.gec5.gec6"
                        java.lang.String r1 = "gbytfinpstr1"
                        java.lang.String r0 = "java/io/IOException"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r6)     // Catch: java.lang.Throwable -> La3
                        java.lang.String r0 = "getByteFromInputStream error"
                        com.ss.android.excitingvideo.utils.RewardLogUtils.aLogError(r0, r3)     // Catch: java.lang.Throwable -> La3
                        if (r5 == 0) goto La2
                    L9f:
                        r5.close()
                    La2:
                        return r4
                    La3:
                        r0 = move-exception
                        r4 = r5
                    La5:
                        if (r4 == 0) goto Laa
                        r4.close()
                    Laa:
                        throw r0
                    Lab:
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1564300qhV.LIZ(java.lang.String):byte[]");
                }
            };
        }
        BDAServiceManager.registerService(IGeckoTemplateService.class, iGeckoTemplateService);
        initActivityLifecycleMonitor();
        if (ExtensionsKt.isMainProcess() && (BDAServiceManager.getService(IDownloadListener.class) == null || InnerDownloader.Companion.enableInnerDownloader())) {
            InnerDownloader.Companion.setupInnerDownloader();
        }
        if (BDAServiceManager.getService(IOpenWebListener.class) == null && BDAServiceManager.getService(IRouterDepend.class) != null) {
            BDAServiceManager.registerService(IOpenWebListener.class, new IOpenWebListener() { // from class: X.18o7
                @Override // com.ss.android.excitingvideo.IOpenWebListener
                public final void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
                    IRouterDepend iRouterDepend;
                    if (context != null && (iRouterDepend = (IRouterDepend) BDAServiceManager.getService(IRouterDepend.class, null)) != null) {
                        iRouterDepend.open(context, new RouterParams(baseAd, str, str2, null, str3, null, null, null, null, null, null, Boolean.TRUE, null));
                    }
                }
            });
        }
    }

    public static void onClickVideoEvent(Context context) {
        InnerVideoAd.inst().onAdClickVideoEvent(context);
    }

    public static void setALogDepend(InterfaceC21488618wT interfaceC21488618wT) {
        BDAServiceManager.registerService(InterfaceC21488618wT.class, interfaceC21488618wT);
    }

    public static void setAdPlayableWrapperFactory(InterfaceC21481718vM interfaceC21481718vM) {
        BDAServiceManager.registerService(InterfaceC21481718vM.class, interfaceC21481718vM);
    }

    public static void setCommonWebViewWrapperFactory(InterfaceC21481818vN interfaceC21481818vN) {
        BDAServiceManager.registerService(InterfaceC21481818vN.class, interfaceC21481818vN);
    }

    public static void setCustomDialogListener(ICustomDialogListener iCustomDialogListener) {
        BDAServiceManager.registerService(ICustomDialogListener.class, iCustomDialogListener);
    }

    public static void setCustomToastListener(ICustomToastListener iCustomToastListener) {
        BDAServiceManager.registerService(ICustomToastListener.class, iCustomToastListener);
    }

    public static void setDialogInfoListener(IDialogInfoListener iDialogInfoListener) {
        BDAServiceManager.registerService(IDialogInfoListener.class, iDialogInfoListener);
    }

    public static void setDownloadInfoListener(InterfaceC21454918r2 interfaceC21454918r2) {
        BDAServiceManager.registerService(InterfaceC21454918r2.class, interfaceC21454918r2);
    }

    public static void setFeedAdMonitorListener(InterfaceC21453418qn interfaceC21453418qn) {
        BDAServiceManager.registerService(InterfaceC21453418qn.class, interfaceC21453418qn);
    }

    public static void setIRewardFeedbackListener(InterfaceC21436718o6 interfaceC21436718o6) {
        BDAServiceManager.registerService(InterfaceC21436718o6.class, interfaceC21436718o6);
    }

    public static void setInspireListener(InterfaceC21453518qo interfaceC21453518qo) {
        BDAServiceManager.registerService(InterfaceC21453518qo.class, interfaceC21453518qo);
    }

    public static void setLynxEmojiAdapterFactory(ILynxEmojiAdapterFactory iLynxEmojiAdapterFactory) {
        BDAServiceManager.registerService(ILynxEmojiAdapterFactory.class, iLynxEmojiAdapterFactory);
    }

    public static void setResourcePreloadListener(IResourcePreloadListener iResourcePreloadListener) {
        BDAServiceManager.registerService(IResourcePreloadListener.class, iResourcePreloadListener);
    }

    public static void setRewardActivityLifecycleListener(InterfaceC21467218t1 interfaceC21467218t1) {
        BDAServiceManager.registerService(InterfaceC21467218t1.class, interfaceC21467218t1);
    }

    public static void setRewardAdEventBusImpl(InterfaceC21460018rr interfaceC21460018rr) {
        C21458518rc c21458518rc = C21458518rc.LIZ;
        C21458518rc.LIZIZ = interfaceC21460018rr;
    }

    public static void setRouterDepend(IRouterDepend iRouterDepend) {
        BDAServiceManager.registerService(IRouterDepend.class, iRouterDepend);
    }

    public static void setStatusBarController(InterfaceC21461618s7 interfaceC21461618s7) {
        BDAServiceManager.registerService(InterfaceC21461618s7.class, interfaceC21461618s7);
    }

    public static void setTrackerListener(ITrackerListener iTrackerListener) {
        BDAServiceManager.registerService(ITrackerListener.class, iTrackerListener);
    }

    public static void setUseAdFromCache(boolean z) {
        InnerVideoAd.inst().setUseAdFromCache(z);
    }

    public static void setVideoCreativeListener(IVideoCreativeListener iVideoCreativeListener) {
        BDAServiceManager.registerService(IVideoCreativeListener.class, iVideoCreativeListener);
    }

    public static boolean hasAdCache(String str) {
        return InnerVideoAd.inst().hasVideoCacheModel(str, null);
    }

    public static Map<String, String> getInspireVideoRequestParams(ExcitingAdParamsModel excitingAdParamsModel) {
        if (excitingAdParamsModel != null) {
            return new C21451218qR(new BaseRequestModel(excitingAdParamsModel)).buildRequestMap();
        }
        throw new NullPointerException("paramsModel is not allow null");
    }

    public static boolean hasAdCache(ExcitingAdParamsModel excitingAdParamsModel) {
        if (excitingAdParamsModel != null) {
            return InnerVideoAd.inst().hasVideoCacheModel(excitingAdParamsModel.getAdFrom(), excitingAdParamsModel.getCreatorId());
        }
        return false;
    }

    public static void setGlobalContext(final Context context) {
        if (context == null) {
            return;
        }
        BDAServiceManager.registerService(C0JXO.class, new C0JXO() { // from class: X.18qh
            @Override // X.C0JXO
            public final Context getContext() {
                Context context2 = context;
                ExcitingVideoAd.LIZ(context2);
                return context2;
            }
        });
        initActivityLifecycleMonitor();
    }

    public static void setOpenLiveListener(final IOpenLiveListener iOpenLiveListener) {
        if (BDAServiceManager.getService(ILiveService.class) == null) {
            BDAServiceManager.registerService(ILiveService.class, new ILiveService(iOpenLiveListener) { // from class: X.18vj
                public final IOpenLiveListener LIZ;

                @Override // com.ss.android.excitingvideo.live.ILiveService
                public final boolean isLiveAvailable() {
                    IOpenLiveListener iOpenLiveListener2 = this.LIZ;
                    if (iOpenLiveListener2 == null || !iOpenLiveListener2.isLivePluginEnable()) {
                        return false;
                    }
                    return true;
                }

                {
                    this.LIZ = iOpenLiveListener;
                }

                @Override // com.ss.android.excitingvideo.live.ILiveService
                public final void preloadPreviewStream(C21484718vq c21484718vq, RawLive rawLive) {
                    ILiveService.DefaultImpls.preloadPreviewStream(this, c21484718vq, rawLive);
                }

                @Override // com.ss.android.excitingvideo.live.ILiveService
                public final void sendEvent2Live(String str, JSONObject jSONObject) {
                    ILiveService.DefaultImpls.sendEvent2Live(this, str, jSONObject);
                }

                @Override // com.ss.android.excitingvideo.live.ILiveService
                public final View createLivePlayerView(Context context, JSONObject jSONObject) {
                    return ILiveService.DefaultImpls.createLivePlayerView(this, context, jSONObject);
                }

                @Override // com.ss.android.excitingvideo.live.ILiveService
                public final ILiveMessageManager createCustomSceneMessageManager(Context context, long j, String str, Map<String, String> map) {
                    return ILiveService.DefaultImpls.createCustomSceneMessageManager(this, context, j, str, map);
                }

                @Override // com.ss.android.excitingvideo.live.ILiveService
                public final boolean openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject, ILiveStatusListener iLiveStatusListener, List<? extends IJsBridgeMethod> list, View view) {
                    IOpenLiveListener iOpenLiveListener2 = this.LIZ;
                    if (iOpenLiveListener2 != null) {
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        iOpenLiveListener2.openLive(activity, liveAd, jSONObject);
                        return true;
                    }
                    return true;
                }
            });
        }
    }

    public static void preloadRewardVideoNG(ExcitingAdParamsModel excitingAdParamsModel, InterfaceC547880LTz interfaceC547880LTz) {
        preloadRewardVideoNG(excitingAdParamsModel, interfaceC547880LTz, null);
    }

    public static void startExcitingVideo(ExcitingVideoConfig excitingVideoConfig, IRewardCompleteListener iRewardCompleteListener) {
        startExcitingVideo(excitingVideoConfig, null, iRewardCompleteListener);
    }

    public static void requestExcitingVideo(ExcitingAdParamsModel excitingAdParamsModel, ExcitingVideoListener excitingVideoListener) {
        if (excitingAdParamsModel != null) {
            RewardAdEnvManager.LIZ();
            C21451418qT.LIZJ(new BaseRequestModel(excitingAdParamsModel), excitingVideoListener, null, null);
            return;
        }
        throw new NullPointerException("paramsModel is not allow null");
    }

    public static ExcitingVideoFragment createRewardVideoAdFragment(ExcitingVideoConfig excitingVideoConfig, IRewardCompleteListener iRewardCompleteListener) {
        RewardAdEnvManager.LIZ();
        ExcitingAdParamsModel excitingAdParamsModel = excitingVideoConfig.LIZ;
        VideoCacheModel videoCacheModel = InnerVideoAd.inst().getVideoCacheModel(excitingAdParamsModel.getAdFrom(), excitingAdParamsModel.getCreatorId());
        if (videoCacheModel != null) {
            videoCacheModel.setRewardCompleteListener(iRewardCompleteListener);
            videoCacheModel.setNextRewardListener(excitingVideoConfig.LIZJ);
            ExcitingVideoFragment excitingVideoFragment = new ExcitingVideoFragment();
            excitingVideoFragment.setParamsModel(excitingAdParamsModel);
            IFragmentCloseListener iFragmentCloseListener = excitingVideoConfig.LJ;
            if (iFragmentCloseListener != null) {
                excitingVideoFragment.setFragmentCloseListener(iFragmentCloseListener);
            }
            return excitingVideoFragment;
        }
        RewardLogUtils.error("cacheModel should not be null");
        return null;
    }

    public static void initDynamicAd(ITemplateDataFetcher iTemplateDataFetcher, boolean z) {
        try {
            BDAServiceManager.registerService(ITemplateDataFetcher.class, iTemplateDataFetcher);
            DynamicAdManager.getInstance().setDebug(z);
            DynamicAdManager.getInstance().initGeckox();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.exc6", "indyad", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("init dynamic ad error", e);
        }
    }

    public static void loadDrawRewardAd(ExcitingAdParamsModel excitingAdParamsModel, final InterfaceC21452518qe interfaceC21452518qe) {
        RewardAdEnvManager.LIZ();
        BaseRequestModel baseRequestModel = new BaseRequestModel(excitingAdParamsModel);
        final C21452118qa c21452118qa = new C21452118qa(baseRequestModel, new C412480Fzf(0, null));
        final ExcitingAdParamsModel adParamsModel = baseRequestModel.getAdParamsModel();
        LoadingDialogFragment.Companion.getClass();
        C21456118rE.LIZJ(adParamsModel);
        c21452118qa.setAdRequestListener(new IAdRequestListener() { // from class: X.18qc
            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void success(List<BaseAd> list, Response response) throws JSONException {
                LoadingDialogFragment.Companion.getClass();
                C21456118rE.LIZ();
                VideoCacheModel videoCacheModelLIZ = C21451418qT.LIZ(c21452118qa, adParamsModel, list, null, response);
                videoCacheModelLIZ.setLoadMoreDraw(true);
                videoCacheModelLIZ.getPreSendCount().addAndGet(c21452118qa.LIZIZ);
                IRewardAdDrawFragmentFactory iRewardAdDrawFragmentFactory = (IRewardAdDrawFragmentFactory) BDAServiceManager.getService(IRewardAdDrawFragmentFactory.class);
                if (iRewardAdDrawFragmentFactory != null && iRewardAdDrawFragmentFactory.LIZ(videoCacheModelLIZ)) {
                    interfaceC21452518qe.onSuccess();
                } else {
                    interfaceC21452518qe.onError(-1, "data is not support draw reward");
                }
            }

            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void error(int i, String str, JSONObject jSONObject, Response response) throws JSONException {
                LoadingDialogFragment.Companion.getClass();
                C21456118rE.LIZ();
                ExcitingSdkMonitorUtils.monitorAdRequestError(c21452118qa, i, str, jSONObject, 1, false);
                interfaceC21452518qe.onError(i, str);
            }
        });
        c21452118qa.execute();
    }

    public static boolean prepareRewardVideoWithInspireData(ExcitingAdParamsModel excitingAdParamsModel, JSONObject jSONObject) {
        int length;
        try {
            RewardAdEnvManager.LIZ();
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_item");
            int i = 0;
            while (true) {
                if (jSONArrayOptJSONArray != null) {
                    length = jSONArrayOptJSONArray.length();
                } else {
                    length = 0;
                }
                if (i < length) {
                    arrayList.add(C21469018tJ.LIZ(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i)));
                    i++;
                } else {
                    VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
                    builder.videoAdList(arrayList);
                    InnerVideoAd.inst().saveVideoCacheModel(excitingAdParamsModel.getAdFrom(), excitingAdParamsModel.getCreatorId(), builder.build());
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.exc6", "prepareRewardVideoWithInspireData", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("prepareRewardVideoWithInspireData", e);
            return false;
        }
    }

    public static void showDrawRewardAd(C19813312Xg c19813312Xg, InterfaceC19874012id interfaceC19874012id) {
        if (c19813312Xg.LIZJ == null) {
            RewardLogUtils.error("context must not be null !!!");
            return;
        }
        RewardAdEnvManager.LIZ();
        ExcitingAdParamsModel excitingAdParamsModel = c19813312Xg.LIZ;
        String adFrom = excitingAdParamsModel.getAdFrom();
        String creatorId = excitingAdParamsModel.getCreatorId();
        VideoCacheModel videoCacheModel = InnerVideoAd.inst().getVideoCacheModel(adFrom, creatorId);
        if (videoCacheModel != null) {
            videoCacheModel.setDrawRewardAdShowListener(interfaceC19874012id);
            videoCacheModel.setJsEventListener(null);
            videoCacheModel.setDrawBizInfo(c19813312Xg.LIZIZ);
            videoCacheModel.setClientDrawLifeCycleDepend(null);
        }
        VideoAd videoAd = InnerVideoAd.inst().getVideoAd(adFrom, creatorId);
        if (videoAd == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取广告缓存失败，可能原因是adFrom参数值[");
            sb.append(adFrom);
            sb.append("]错误或缓存失效");
            String strRelease = StringBuilderCache.release(sb);
            interfaceC19874012id.onError(11, strRelease, null);
            RewardLogUtils.aLogInfo(strRelease);
            return;
        }
        CoroutineScope coroutineScope = RewardVideoAdOpenHelper.LIZ;
        RewardVideoAdOpenHelper.LIZJ(c19813312Xg.LIZJ, videoCacheModel, videoAd, excitingAdParamsModel, interfaceC19874012id);
    }

    public static void startExcitingVideo(Context context, AdEventModel adEventModel) throws JSONException {
        RewardAdEnvManager.LIZ();
        VideoAd videoAd = InnerVideoAd.inst().getVideoAd(null, null);
        if (videoAd == null) {
            RewardLogUtils.error("VideoAd data is null!!");
            return;
        }
        if (videoAd.getMonitorParams() != null) {
            videoAd.getMonitorParams().setStartExcitingVideoCurTime(System.currentTimeMillis());
        }
        if (adEventModel != null) {
            AdLog.Log log = AdLog.get(videoAd);
            log.tag(adEventModel.getTag());
            log.label(adEventModel.getLabel());
            log.refer(adEventModel.getRefer());
            log.sendV1(context);
        } else {
            AdLog.Log log2 = AdLog.get(videoAd);
            log2.tag("game_ad");
            log2.label("otherclick");
            log2.refer("game");
            log2.sendV1(context);
        }
        try {
            Intent intent = new Intent(context, (Class<?>) ExcitingVideoActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.exc6", "stexc4vi", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("startExcitingVideo", e);
            ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 22, "startExcitingVideo error", e, 1);
        }
    }

    public static void preloadRewardVideoNG(ExcitingAdParamsModel excitingAdParamsModel, InterfaceC547880LTz interfaceC547880LTz, C18O4 c18o4) {
        RewardAdEnvManager.LIZ();
        if (c18o4 == null) {
            c18o4 = new C18O4();
        }
        PreloadRequestManager.LIZIZ(excitingAdParamsModel, interfaceC547880LTz, c18o4);
    }

    public static void initSDKMonitor(Context context, C21453618qp c21453618qp, InterfaceC21453818qr interfaceC21453818qr) {
        BDAServiceManager.registerService(C21453618qp.class, c21453618qp);
        BDAServiceManager.registerService(InterfaceC21453818qr.class, interfaceC21453818qr);
        C21453018qj c21453018qj = C21453018qj.LIZJ;
        if (!c21453018qj.LIZ) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.add("https://mon.zijieapi.com/monitor/appmonitor/v2/settings");
            arrayList.add("https://monsetting.toutiao.com/monitor/appmonitor/v2/settings");
            arrayList2.add("https://mon.zijieapi.com/monitor/collect/");
            try {
                IAdSDKMonitorDepend iAdSDKMonitorDepend = (IAdSDKMonitorDepend) BDAServiceManager.getService(IAdSDKMonitorDepend.class);
                if (iAdSDKMonitorDepend != null) {
                    c21453018qj.LIZIZ = iAdSDKMonitorDepend.registerSDKMonitor(4263, "3.8.3", new HashMap(), arrayList2, arrayList);
                    c21453018qj.LIZ = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mon.ExcitingAdSdkMonitor", "initSDKMonitor", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initSDKMonitor Exception e: ");
                sb.append(e);
                RewardLogUtils.debug(StringBuilderCache.release(sb));
            }
        }
    }

    public static void startExcitingVideo(ExcitingVideoConfig excitingVideoConfig, AdEventModel adEventModel, IRewardCompleteListener iRewardCompleteListener) {
        VideoCacheModel videoCacheModelBuild;
        RewardAdEnvManager.LIZ();
        if (excitingVideoConfig.LIZIZ == null) {
            RewardLogUtils.error("context must not be null !!!");
            return;
        }
        ExcitingAdParamsModel excitingAdParamsModel = excitingVideoConfig.LIZ;
        if (excitingAdParamsModel == null) {
            RewardLogUtils.error("ExcitingAdParamsModel must not be null !!!");
            return;
        }
        VideoAd videoAd = excitingVideoConfig.LIZLLL;
        String adFrom = excitingAdParamsModel.getAdFrom();
        String creatorId = excitingAdParamsModel.getCreatorId();
        VideoCacheModel videoCacheModel = InnerVideoAd.inst().getVideoCacheModel(adFrom, creatorId);
        if (videoAd != null) {
            if (!videoAd.isValid()) {
                iRewardCompleteListener.onError(11, "VideoAd is inValid");
                RewardLogUtils.error("VideoAd is inValid");
                return;
            }
            VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
            builder.videoAd(videoAd);
            builder.rewardCompleteListener(iRewardCompleteListener);
            builder.nextRewardListener(excitingVideoConfig.LIZJ);
            builder.changeRewardListener(null);
            builder.currentRewardInfoListener(null);
            builder.sendRewardInTime(excitingVideoConfig.LJFF);
            builder.jsEventListener(null);
            videoCacheModelBuild = builder.build();
            if (videoCacheModel != null) {
                videoCacheModelBuild.setVideoListener(videoCacheModel.getVideoListener());
            }
            InnerVideoAd.inst().saveVideoCacheModel(excitingAdParamsModel.getAdFrom(), excitingAdParamsModel.getCreatorId(), videoCacheModelBuild);
            InnerVideoAd.inst().setVideoCacheModel(videoCacheModelBuild);
        } else {
            if (videoCacheModel != null) {
                videoCacheModel.setRewardCompleteListener(iRewardCompleteListener);
                videoCacheModel.setNextRewardListener(excitingVideoConfig.LIZJ);
                videoCacheModel.setChangeRewardListener(null);
                videoCacheModel.setCurrentRewardInfoListener(null);
                videoCacheModel.setSendRewardInTime(excitingVideoConfig.LJFF);
                videoCacheModel.setJsEventListener(null);
            }
            videoAd = InnerVideoAd.inst().getVideoAd(adFrom, creatorId);
            videoCacheModelBuild = videoCacheModel;
        }
        if (videoAd == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取广告缓存失败，可能原因是adFrom参数值[");
            sb.append(adFrom);
            sb.append("]错误或缓存失效");
            String strRelease = StringBuilderCache.release(sb);
            iRewardCompleteListener.onError(11, strRelease);
            RewardLogUtils.aLogInfo(strRelease);
            return;
        }
        Context context = excitingVideoConfig.LIZIZ;
        if (adEventModel != null) {
            AdLog.Log log = AdLog.get(videoAd);
            log.tag(adEventModel.getTag());
            log.label(adEventModel.getLabel());
            log.refer(adEventModel.getRefer());
            log.sendV1(context);
        }
        RewardVideoAdOpenHelper.LIZLLL(context, videoCacheModelBuild, videoAd, excitingAdParamsModel, excitingVideoConfig, iRewardCompleteListener);
    }

    public static void init(INetworkListener iNetworkListener, IImageLoadFactory iImageLoadFactory, IDownloadListener iDownloadListener, IOpenWebListener iOpenWebListener, IAdEventListener iAdEventListener) {
        IAppContextDepend iAppContextDepend;
        Context applicationContext;
        BDAServiceManager.registerService(INetworkListener.class, iNetworkListener);
        BDAServiceManager.registerService(IImageLoadFactory.class, iImageLoadFactory);
        BDAServiceManager.registerService(IDownloadListener.class, iDownloadListener);
        BDAServiceManager.registerService(IOpenWebListener.class, iOpenWebListener);
        BDAServiceManager.registerService(IAdEventListener.class, iAdEventListener);
        initDefaultInnerService();
        if (((Boolean) ArmorParamsManager.LIZ.getValue()).booleanValue() && (iAppContextDepend = (IAppContextDepend) com.bytedance.android.ad.sdk.utils.ExtensionsKt.LIZ(IAppContextDepend.class)) != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null) {
            if (!C1778280wGd.LIZ) {
                synchronized (MannorArmorCallApi.class) {
                    if (!C1778280wGd.LIZ) {
                        MannorArmorCallApi.LIZ = applicationContext;
                        if (!C1778280wGd.LIZ) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("mannorarmor");
                                C1778280wGd.LIZ = true;
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                C1778280wGd.LIZ = false;
                            }
                        }
                        Runnable runnable = new Runnable() { // from class: X.0wGV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    C1778190wGU.LIZ(MannorArmorCallApi.LIZ);
                                    C1778270wGc.LIZ(MannorArmorCallApi.LIZ);
                                    MannorArmorCallApi.LIZ(1012, null, null);
                                } catch (Throwable unused) {
                                }
                            }
                        };
                        HandlerC1098210eZk handlerC1098210eZkLIZ = C1099300ebV.LIZ();
                        if (handlerC1098210eZkLIZ != null) {
                            handlerC1098210eZkLIZ.post(runnable);
                        }
                    }
                }
            }
            ArmorParamsManager.LIZ();
        }
        IAdPitayaDepend iAdPitayaDepend = (IAdPitayaDepend) BDASdkServiceManager.Companion.getService(IAdPitayaDepend.class, null);
        if (iAdPitayaDepend != null) {
            iAdPitayaDepend.registerOnSetupCallback(new InterfaceC21449618qB() { // from class: X.0I1U
                @Override // X.InterfaceC21449618qB
                public final void LIZ() {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RewardAdPitayaManager$queryPackage$1(null), 2, null);
                }
            });
        }
    }
}
