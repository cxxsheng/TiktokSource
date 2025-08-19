package com.bytedance.android.livesdk.schema;

import X.C1419490mvw;
import X.C1419580mw5;
import X.C1419590mw6;
import X.C1566205xx;
import X.C1621630sBy;
import X.InterfaceC1419550mw2;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.LIVE_CHAT_MATCH_LYNX_URL;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartTalkRoomMatchActionHandler implements IBaseSchemaHandler<C1419580mw5> {
    public static final C1419590mw6 Companion = new Object() { // from class: X.0mw6
    };
    public CompositeDisposable mCheckPermissionDisposable = new CompositeDisposable();
    public Disposable mDisposable;

    public final void onLoginFailed() {
        ToastUtil.centerToast("登录失败，请登录后再使用该功能");
    }

    private final float getScreenRatio() {
        return (C1621630sBy.LJJIFFI() * 1.0f) / (C1621630sBy.LJJ() * 1.0f);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual("webcast_start_talkroom_match", host);
    }

    private final Map<String, String> getSchemaParams(String str) {
        Uri uri;
        Set<String> queryParameterNames;
        HashMap map = new HashMap();
        if (str == null || str.length() == 0 || (queryParameterNames = (uri = Uri.parse(str)).getQueryParameterNames()) == null) {
            return map;
        }
        for (String str2 : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter == null) {
                queryParameter = "";
            }
            map.put(str2, queryParameter);
        }
        return map;
    }

    private final void permissionCheck(final Context context, final C1419580mw5 c1419580mw5) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
            if (!(topActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) topActivity) == null) {
                return;
            }
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null) {
            LiveMode liveMode = LiveMode.AUDIO;
            C1419490mvw c1419490mvw = new C1419490mvw();
            c1419490mvw.LIZ = "chat_match";
            iBroadcastService.checkAndRequestBroadcastPermission(fragmentActivity, liveMode, "group_chat", c1419490mvw, new InterfaceC1419550mw2() { // from class: com.bytedance.android.livesdk.schema.StartTalkRoomMatchActionHandler.permissionCheck.2
                @Override // X.InterfaceC1419550mw2
                public final void onSuccess() {
                    StartTalkRoomMatchActionHandler.this.mCheckPermissionDisposable.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).checkOpenChatRoomPermission().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(StartTalkRoomMatchActionHandler.this, context, c1419580mw5, 48), 553), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(StartTalkRoomMatchActionHandler.this, 1167), 553)));
                }

                @Override // X.InterfaceC1419550mw2
                public final void onFail(int i) {
                    switch (i) {
                        case -4003062:
                        case 20054:
                        case 20061:
                        case 30010:
                        case 4003029:
                        case 4003060:
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11935b));
                            break;
                        case -4003061:
                        case -20054:
                        case 4003031:
                        case 4003061:
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11935c));
                            break;
                        case 4003025:
                        case 4003033:
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11935a));
                            break;
                        default:
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11935a));
                            break;
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(android.content.Context r7, X.C1419580mw5 r8) {
        /*
            r6 = this;
            r5 = 1
            if (r7 != 0) goto Lb
            java.lang.String r1 = "StartDoubleBattleActionHandler"
            java.lang.String r0 = "error, context is null"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            return r5
        Lb:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            r3 = 0
            if (r0 == 0) goto L77
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto L77
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L77
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            if (r0 == 0) goto L75
            X.0oe3 r2 = r0.user()
            if (r2 == 0) goto L75
            com.bytedance.android.livesdk.user.MiddlewareLoginParams$Builder r1 = com.bytedance.android.livesdk.user.MiddlewareLoginParams.builder()
            r0 = 2131862071(0x7f11a237, float:1.9358033E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setMsg(r0)
            java.lang.String r0 = "interact"
            r1.setSource(r0)
            r1.setFromType(r3)
            com.bytedance.android.livesdk.user.MiddlewareLoginParams r0 = r1.build()
            io.reactivex.Observable r4 = r2.login(r7, r0)
            if (r4 == 0) goto L75
            kotlin.jvm.internal.ALambdaS253S0300000_30 r1 = new kotlin.jvm.internal.ALambdaS253S0300000_30
            r0 = 44
            r1.<init>(r6, r7, r8, r0)
            Y.AConsumerS117S0100000_30 r3 = new Y.AConsumerS117S0100000_30
            r0 = 553(0x229, float:7.75E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS914S0100000_30 r2 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 1165(0x48d, float:1.633E-42)
            r2.<init>(r6, r0)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 553(0x229, float:7.75E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
        L72:
            r6.mDisposable = r0
            return r5
        L75:
            r0 = 0
            goto L72
        L77:
            r6.onLoginSuccess(r7, r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.StartTalkRoomMatchActionHandler.handle(android.content.Context, X.0mw5):boolean");
    }

    public final void onLoginSuccess(Context context, C1419580mw5 c1419580mw5) {
        this.mCheckPermissionDisposable = new CompositeDisposable();
        if (new SSettingKey<Boolean>() { // from class: X.0Oln
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            permissionCheck(context, c1419580mw5);
        } else {
            this.mCheckPermissionDisposable.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).checkOpenChatRoomPermission().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, context, c1419580mw5, 45), 553), new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(context, this, c1419580mw5, 47), 553)));
        }
    }

    public final boolean startMatch(Context context, C1419580mw5 c1419580mw5, String str) {
        String string;
        Uri uri;
        if (c1419580mw5 != null && (uri = c1419580mw5.getUri()) != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        Map<String, String> schemaParams = getSchemaParams(string);
        String str2 = schemaParams.get("drawer_page");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = schemaParams.get("source_page");
        if (str4 == null) {
            str4 = str;
        }
        String str5 = schemaParams.get("tab_source");
        if (str5 == null) {
            str5 = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = str4;
        }
        float screenRatio = getScreenRatio();
        String value = LIVE_CHAT_MATCH_LYNX_URL.INSTANCE.getValue();
        if (value != null) {
            str3 = value;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_lynxview?type=fullscreen&hide_nav_bar=1&hide_status_bar=1&enable_pad_adapter=1&pad_ratio=");
        sb.append(screenRatio);
        sb.append("&url=");
        sb.append(str3);
        sb.append("&drawer_page=");
        sb.append(str2);
        sb.append("&source_page=");
        sb.append(str);
        sb.append("&tab_source=");
        sb.append(str5);
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, Uri.parse(StringBuilderCache.release(sb)));
    }
}
