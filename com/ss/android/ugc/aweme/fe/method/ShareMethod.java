package com.ss.android.ugc.aweme.fe.method;

import X.AbstractC20673315oG;
import X.C1089300eLN;
import X.C1280360jJX;
import X.C1571260qsj;
import X.C20662215mT;
import X.C20667515nK;
import X.C20682015pf;
import X.C20686315qM;
import X.C20686615qP;
import X.C587502As;
import X.InterfaceC1087550eIY;
import X.InterfaceC1093650eSO;
import X.InterfaceC1094210eTI;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.share.JsbQrCodeChannel;
import com.ss.android.ugc.aweme.feed.share.command.WebCommandParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.OpenInBrowserAction;
import com.ss.android.ugc.aweme.setting.ShareMethodQrcodeImSettings;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.setting.model.WebShareModeOrder;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareMethod extends BaseCommonJavaMethod {
    public final List<String> a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public ShareMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = CollectionsKt__CollectionsKt.mutableListOf("copylink", "qrcode", "browser", "refresh");
    }

    public static final class JsbShareImChannel extends ForwardChannel {
        public final WebSharePackage b;
        public final String c;
        public final BaseCommonJavaMethod.IReturn d;

        public /* synthetic */ JsbShareImChannel() {
            throw null;
        }

        @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
        public final boolean LJI(Context context, AbstractC20673315oG content) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(context, "context");
            C20682015pf.LIZ(C1280360jJX.LIZIZ(context), this.b, this.c, this.d);
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsbShareImChannel(ImChannel channel, WebSharePackage sharePackage, String str, BaseCommonJavaMethod.IReturn iReturn) {
            super(channel);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            this.b = sharePackage;
            this.c = str;
            this.d = iReturn;
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        String url;
        WebView webView;
        WeakReference<Context> mContextRef = this.mContextRef;
        Intrinsics.checkNotNullExpressionValue(mContextRef, "mContextRef");
        IESJsBridge iESJsBridge = this.mJsBridge;
        if (iESJsBridge != null && (webView = iESJsBridge.getWebView()) != null) {
            url = webView.getUrl();
        } else {
            url = null;
        }
        LJIIIIZZ(mContextRef, jSONObject, url, new JSONObject(), iReturn);
    }

    public static InterfaceC1094210eTI LJIIIZ(IntentChannel intentChannel, WebSharePackage webSharePackage, List list, BaseCommonJavaMethod.IReturn iReturn) {
        Object next;
        Integer numValueOf;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((WebShareMode) next).LIZLLL(), intentChannel.key())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            WebShareMode webShareMode = (WebShareMode) next;
            if (webShareMode != null && (numValueOf = Integer.valueOf(webShareMode.LIZJ())) != null) {
                if (numValueOf.intValue() == 3) {
                    ShareService shareService = ShareProxyService.shareService();
                    String strLIZ = webShareMode.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    InterfaceC1094210eTI interfaceC1094210eTIProvideAwemeShareChannel = shareService.provideAwemeShareChannel(strLIZ, intentChannel);
                    if (interfaceC1094210eTIProvideAwemeShareChannel == null) {
                        return intentChannel;
                    }
                    return interfaceC1094210eTIProvideAwemeShareChannel;
                }
                if (numValueOf.intValue() == 5) {
                    return new CommandSharePlatformChannel(11, webSharePackage, intentChannel, (C20662215mT) null, WebCommandParams.INSTANCE);
                }
            }
        }
        return new JsbQrCodeChannel(intentChannel, webSharePackage, iReturn, null, 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIIIZZ(WeakReference<Context> weakReference, JSONObject jSONObject, final String str, final JSONObject jSONObject2, final BaseCommonJavaMethod.IReturn iReturn) {
        Context context;
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        final WebSharePackage webInfo;
        InterfaceC1094210eTI interfaceC1094210eTILIZ;
        InterfaceC537170KvI interfaceC537170KvI;
        SheetAction sheetActionLJJJJJ;
        List list;
        if (jSONObject == null || (context = weakReference.get()) == null) {
            return false;
        }
        String strOptString = jSONObject.optString("platform");
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        String strOptString3 = jSONObject.optString("desc");
        String strOptString4 = jSONObject.optString("image");
        String strOptString5 = jSONObject.optString("url");
        String strOptString6 = jSONObject.optString("web_url_v2");
        String strOptString7 = jSONObject.optString("web_url_v2_version");
        String strOptString8 = jSONObject.optString("report_url");
        String strOptString9 = jSONObject.optString("report_schema");
        String strOptString10 = jSONObject.optString("ui_extra");
        String strOptString11 = jSONObject.optString("awe_type");
        String strOptString12 = jSONObject.optString("msg_track");
        String strOptString13 = jSONObject.optString("bg_url");
        String strOptString14 = jSONObject.optString("hint");
        String strOptString15 = jSONObject.optString("imagePath");
        String strOptString16 = jSONObject.optString("type");
        String strOptString17 = jSONObject.optString("innerUrl");
        String strOptString18 = jSONObject.optString("tips");
        String strOptString19 = jSONObject.optString("shareitems");
        boolean z2 = false;
        if (jSONObject.optInt("hideContacts", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (jSONObject.optInt("hideShareItems", 0) > 0) {
            z2 = true;
        }
        List list2 = (List) GsonProtectorUtils.fromJson(new Gson(), jSONObject.optString("shareChannels"), new TypeToken<List<? extends WebShareMode>>() { // from class: X.101I
        }.getType());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("resource", "h5");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_jsb_method_used", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.ShareMethod", "com.ss.android.ugc.aweme.fe.method.ShareMethod", "sendIsUsedMob", "()V", "0");
        Intrinsics.checkNotNull(strOptString19);
        if (!TextUtils.isEmpty(strOptString19) && (list = (List) GsonProtectorUtils.fromJson(new Gson(), strOptString19, new TypeToken<List<? extends String>>() { // from class: X.088M
        }.getType())) != null) {
            this.a.clear();
            this.a.addAll(list);
        }
        if (jSONObject.optInt("qrcode") == 0) {
            this.a.remove("qrcode");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("shareEntriesForbidList");
        AhaUtil.Companion.getClass();
        List listLIZIZ = C587502As.LIZIZ(jSONArrayOptJSONArray);
        if (jSONObject.has("logArgs")) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("logArgs");
        } else {
            jSONObjectOptJSONObject = null;
        }
        final String strOptString20 = jSONObject.optString("activity_name");
        WebShareInfo webShareInfo = new WebShareInfo(strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString18, strOptString15);
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        FrescoHelper.LJIJJ(webShareInfo.getImage(), null);
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        if (z) {
            builder.supportIm(false);
        }
        int i = 6;
        if (TextUtils.equals(strOptString16, "sandbox_img")) {
            WebSharePackage.Companion companion = WebSharePackage.Companion;
            Intrinsics.checkNotNull(strOptString17);
            webInfo = companion.parseLocalImage(context, webShareInfo, strOptString17);
            Bundle extras = webInfo.getExtras();
            extras.putString("hint", strOptString14);
            extras.putString("uiExtra", strOptString10);
            extras.putString("aweType", strOptString11);
            extras.putString("msgTrack", strOptString12);
            extras.putString("bgUrl", strOptString13);
            extras.putString("activity_name", strOptString20);
            C20686615qP.LIZ(webInfo, jSONObject);
            builder.addChannel(new JsbShareImChannel(new ImChannel(i, webInfo, null, 0), webInfo, str, null));
        } else if (TextUtils.equals(strOptString16, "local_img")) {
            WebSharePackage.Companion companion2 = WebSharePackage.Companion;
            Intrinsics.checkNotNull(strOptString17);
            webInfo = companion2.parseLocalImage(context, webShareInfo, strOptString17);
        } else {
            WebSharePackage.Companion companion3 = WebSharePackage.Companion;
            Intrinsics.checkNotNull(strOptString17);
            webInfo = companion3.parseWebInfo(context, webShareInfo, strOptString17);
            Bundle extras2 = webInfo.getExtras();
            extras2.putString("hint", strOptString14);
            extras2.putString("uiExtra", strOptString10);
            extras2.putString("aweType", strOptString11);
            extras2.putString("msgTrack", strOptString12);
            extras2.putString("bgUrl", strOptString13);
            extras2.putString("activity_name", strOptString20);
            C20686615qP.LIZ(webInfo, jSONObject);
            builder.addChannel(new JsbShareImChannel(new ImChannel(6, webInfo, null, 0), webInfo, str, null));
        }
        String strOptString21 = jSONObject.optString("belong");
        Intrinsics.checkNotNull(strOptString21);
        if (strOptString21.length() > 0) {
            webInfo.getExtras().putString("shorturl_belong", strOptString21);
        }
        builder.sharePackage(webInfo);
        builder.addChannel(LJIIIZ(new WechatChannel(), webInfo, list2, iReturn));
        builder.addChannel(LJIIIZ(new WechatMomentChannel(), webInfo, list2, iReturn));
        builder.addChannel(LJIIIZ(new QQChannel(), webInfo, list2, iReturn));
        builder.addChannel(LJIIIZ(new QzoneChannel(), webInfo, list2, iReturn));
        builder.addChannel(LJIIIZ(new WeiboChannel(C1280360jJX.LIZIZ(context), null, 2, null), webInfo, list2, iReturn));
        builder.shareTitle(R.string.__res_0x7f1181c2);
        builder.cancelTitle(R.string.__res_0x7f110cca);
        builder.channelComparator(new WebShareModeOrder(list2));
        builder.hideNotInstalledChannel(true);
        if (!z2) {
            if (this.a.contains("browser")) {
                builder.addSheetAction(new OpenInBrowserAction());
            }
            if (this.a.contains("refresh")) {
                builder.addSheetAction(new C1571260qsj(this.mJsBridge, null));
            }
            if (this.a.contains("copylink")) {
                builder.addSheetAction(new C20686315qM());
            }
            if (this.a.contains("qrcode")) {
                builder.addSheetAction(new C20667515nK(jSONObject2, null));
            }
            if (this.a.contains("report_component") && EnterpriseServiceImpl.LJJJJLL().LJJIFFI() && (sheetActionLJJJJJ = EnterpriseServiceImpl.LJJJJLL().LJJJJJ(strOptString8, strOptString9)) != null) {
                builder.addSheetAction(sheetActionLJJJJJ);
            }
        }
        Iterator it = ((ArrayList) listLIZIZ).iterator();
        while (it.hasNext()) {
            builder.banChannel((String) it.next());
        }
        if (TextUtils.equals(strOptString, "share_qrcode")) {
            Context context2 = weakReference.get();
            if (context2 != null) {
                Intrinsics.checkNotNull(strOptString4);
                Intrinsics.checkNotNull(strOptString15);
                if (!ShareMethodQrcodeImSettings.INSTANCE.supportImChannel()) {
                    ALog.i("shareH5Method", "experiment is refuse");
                } else if (FormatExtensionKtKt.toJSONString(jSONObject).length() > 128000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("json length is ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).length());
                    ALog.i("shareH5Method", StringBuilderCache.release(sb));
                } else {
                    ShareExtService shareExtServiceLJJIJL = ShareExtServiceImpl.LJJIJL();
                    interfaceC537170KvI = null;
                    final ImChannel imChannel = new ImChannel(6, webInfo, 0 == true ? 1 : 0, 0);
                    shareExtServiceLJJIJL.LJIILLIIL(new DecorateQrChannel(imChannel) { // from class: com.ss.android.ugc.aweme.fe.method.ShareMethod$injectJsbQrImChannel$1
                        @Override // com.ss.android.ugc.aweme.share.DecorateQrChannel
                        public final void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, Context context3, Bitmap.CompressFormat compressFormat, Function1 listener) {
                            Intrinsics.checkNotNullParameter(context3, "context");
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            C20682015pf.LIZ(C1280360jJX.LIZIZ(context3), webInfo, str, iReturn);
                            listener.invoke(Boolean.TRUE);
                        }
                    });
                    new C20667515nK(jSONObject2, interfaceC537170KvI).execute(context2, webInfo);
                    return true;
                }
                interfaceC537170KvI = null;
                new C20667515nK(jSONObject2, interfaceC537170KvI).execute(context2, webInfo);
                return true;
            }
            return false;
        }
        if (!TextUtils.equals(strOptString, "share_native")) {
            if (Intrinsics.areEqual(ImChannel.k, strOptString)) {
                interfaceC1094210eTILIZ = new JsbShareImChannel(new ImChannel(6, webInfo, null, 0), webInfo, str, iReturn);
            } else {
                Intrinsics.checkNotNull(strOptString);
                interfaceC1094210eTILIZ = C1089300eLN.LIZ(strOptString, C1280360jJX.LIZIZ(context));
                if (interfaceC1094210eTILIZ == null) {
                    return false;
                }
            }
            if (webInfo.intercept(interfaceC1094210eTILIZ, context)) {
                return true;
            }
            return interfaceC1094210eTILIZ.LJI(context, webInfo.selectContent(interfaceC1094210eTILIZ));
        }
        final JSONObject jSONObject3 = jSONObjectOptJSONObject;
        builder.listener(new InterfaceC1093650eSO() { // from class: X.0eIp
            @Override // X.InterfaceC1093650eSO
            public final void LIZ(Context context3, SharePackage sharePackage) throws JSONException {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context3, "context");
                JSONObject jSONObject4 = jSONObject2;
                if (jSONObject4 != null) {
                    jSONObject4.put("code", 0);
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("msg", "cancel");
                    jSONObject4.put("data", jSONObject5);
                    jSONObject4.put("button", "");
                }
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZIZ(Context context3, SharePackage sharePackage) throws JSONException {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context3, "context");
                JSONObject jSONObject4 = jSONObject2;
                if (jSONObject4 != null) {
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (!jSONObject4.has("code")) {
                        C779890Ubo.LIZIZ(null, jSONObject4);
                    }
                    if (iReturn2 != null) {
                        iReturn2.onRawSuccess(jSONObject4);
                    }
                }
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context3) throws JSONException {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context3, "context");
                if (TextUtils.equals(action.key(), "copy")) {
                    C779890Ubo.LIZ("copy", jSONObject2);
                }
            }

            @Override // X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z3, SharePackage sharePackage, Context context3) throws JSONException {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context3, "context");
                if (jSONObject3 != null) {
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName(jSONObject3.optString("tag"));
                    mobClickObtain.setLabelName(channel.key());
                    mobClickObtain.setValue(jSONObject3.optString("value"));
                    mobClickObtain.setJsonObject(jSONObject3.optJSONObject("extras"));
                    MobClickHelper.onEvent(mobClickObtain);
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "h5_page");
                eventMapBuilderNewBuilder2.appendParam("platform", channel.key());
                eventMapBuilderNewBuilder2.appendParam("activity_name", strOptString20);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("h5_share", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.fe.method.ShareMethod", "com.ss.android.ugc.aweme.fe.method.ShareMethod$directlyShare$6", "onChannelShare", "(Lcom/ss/android/ugc/aweme/sharer/Channel;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                if (z3) {
                    C779890Ubo.LIZ(channel.key(), jSONObject2);
                } else {
                    C779890Ubo.LIZIZ(channel.key(), jSONObject2);
                }
            }
        });
        Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
        builder.imHooker(new InterfaceC1087550eIY() { // from class: X.0eIq
            @Override // X.InterfaceC1087550eIY
            public final void LIZJ(boolean z3) {
            }

            @Override // X.InterfaceC1087550eIY
            @Deprecated(message = "建议使用 onShareSuccessWithUser")
            public final void LIZ(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareCancel(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // X.InterfaceC1087550eIY
            @Deprecated(message = "建议使用 onShareFailedWithUser")
            public final void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // X.InterfaceC1087550eIY
            public final boolean onPreShare(SharePackage sharePackage) throws JSONException {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                C779890Ubo.LIZ("chat_merge", jSONObject2);
                return true;
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list3) {
                C1087630eIg.LIZJ(this, sharePackage, list3);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onChannelShare(String str2, SharePackage sharePackage) {
                C1087630eIg.LIZ(str2, sharePackage);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                C1087630eIg.LIZIZ(sharePackage, function1);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> list3) {
                C1087630eIg.LIZLLL(this, sharePackage, list3);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonShareDialog(activityLIZIZ, builder.build(), R.style.__res_0x7f120718));
        return true;
    }
}
