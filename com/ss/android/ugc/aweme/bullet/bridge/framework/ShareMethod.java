package com.ss.android.ugc.aweme.bullet.bridge.framework;

import X.AbstractC1506330pC0;
import X.AbstractC20673315oG;
import X.C1280360jJX;
import X.C20662215mT;
import X.C20682215ph;
import X.InterfaceC1094210eTI;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.method.share.JsbQrCodeChannel;
import com.ss.android.ugc.aweme.feed.share.command.WebCommandParams;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShareMethod extends AbstractC1506330pC0 {
    public static final List<String> d = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"qq", "qzone", "weixin", "weixin_moments", "weibo", "share_native"});
    public final List<String> a;
    public final String b;
    public IBridgeMethod.Access c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.c = access;
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException {
        jSONObject.put("code", 0);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msg", "cancel");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("button", "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = CollectionsKt__CollectionsKt.mutableListOf("copylink", "qrcode", "browser", "refresh");
        this.b = "share";
        this.c = IBridgeMethod.Access.PRIVATE;
    }

    public static int LIZJ(WebSharePackage webSharePackage) {
        CommandShareParams commandShareParams;
        if (webSharePackage.getExtras().getDouble("version", 0.0d) >= 1.0d) {
            Serializable serializable = webSharePackage.getExtras().getSerializable("extra_command_share_params");
            if ((serializable instanceof CommandShareParams) && (commandShareParams = (CommandShareParams) serializable) != null) {
                return commandShareParams.getSchemaType();
            }
            return 11;
        }
        return 11;
    }

    public static final class JsbShareImChannel extends ForwardChannel {
        public final WebSharePackage b;
        public final String c;
        public final InterfaceC537170KvI d;
        public final ShareMethod e;
        public final ITipParams f;

        @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
        public final String key() {
            return "JsbShareImChannel";
        }

        @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
        public final boolean LJI(Context context, AbstractC20673315oG content) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(context, "context");
            C20682215ph.LIZ(C1280360jJX.LIZIZ(context), this.b, this.c, null, this.d, this.e, this.f);
            return true;
        }

        public /* synthetic */ JsbShareImChannel(ImChannel imChannel, WebSharePackage webSharePackage, String str, ITipParams iTipParams) {
            this(imChannel, webSharePackage, str, null, null, iTipParams);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsbShareImChannel(ImChannel channel, WebSharePackage sharePackage, String str, InterfaceC537170KvI interfaceC537170KvI, ShareMethod shareMethod, ITipParams iTipParams) {
            super(channel);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            this.b = sharePackage;
            this.c = str;
            this.d = interfaceC537170KvI;
            this.e = shareMethod;
            this.f = iTipParams;
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        View viewRealView;
        String url;
        IKitViewService kitView;
        View viewRealView2;
        WebView webView;
        IKitViewService kitView2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        int i = 1;
        View rootView = null;
        int i2 = 0;
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(params, "im_extra");
            if (jSONObject2 != null && JSONObjectProtectorUtils.getBoolean(jSONObject2, "change_snackbar_bottom_offset")) {
                i2 = JSONObjectProtectorUtils.getInt(jSONObject2, "snackbar_bottom_offset");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.fra1.ShareMethod", "snackBarBottomOffset", "java/lang/Throwable", ProfileManager.VERSION);
        }
        WeakReference<Context> weakReference = new WeakReference<>(getContext());
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (kitView2 = kitContainerApi.getKitView()) != null) {
            viewRealView = kitView2.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            url = webView.getUrl();
        } else {
            url = null;
        }
        IBulletContainer kitContainerApi2 = getKitContainerApi();
        if (kitContainerApi2 != null && (kitView = kitContainerApi2.getKitView()) != null && (viewRealView2 = kitView.realView()) != null) {
            rootView = viewRealView2.getRootView();
        }
        boolean zLIZIZ = LIZIZ(weakReference, params, url, jSONObject, iReturn, this, new FloatingTipsParams(rootView, null, Integer.valueOf(i2), null, null, null, 58));
        if (!jSONObject.has("tricky_flag")) {
            if (!zLIZIZ) {
                i = -1;
            }
            jSONObject.put("code", i);
            iReturn.onRawSuccess(jSONObject);
        }
    }

    public static InterfaceC1094210eTI LJI(IntentChannel intentChannel, WebSharePackage webSharePackage, List list, InterfaceC537170KvI interfaceC537170KvI) {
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
                    return new CommandSharePlatformChannel(LIZJ(webSharePackage), webSharePackage, intentChannel, (C20662215mT) null, WebCommandParams.INSTANCE);
                }
            }
        }
        return new JsbQrCodeChannel(intentChannel, webSharePackage, null, interfaceC537170KvI, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.ref.WeakReference<android.content.Context> r57, org.json.JSONObject r58, final java.lang.String r59, final org.json.JSONObject r60, final X.InterfaceC537170KvI r61, final com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod r62, com.ss.android.ugc.aweme.sharer.ui.ITipParams r63) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod.LIZIZ(java.lang.ref.WeakReference, org.json.JSONObject, java.lang.String, org.json.JSONObject, X.0KvI, com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod, com.ss.android.ugc.aweme.sharer.ui.ITipParams):boolean");
    }
}
