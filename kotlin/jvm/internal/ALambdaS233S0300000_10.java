package kotlin.jvm.internal;

import X.C0IIU;
import X.C0IIY;
import X.C0IIZ;
import X.C20673115oE;
import X.C2305421F5t;
import X.C463080Hz5;
import X.C468330IIa;
import Y.ACListenerS11S0300000_10;
import android.content.ComponentName;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.byted.mgl.merge.service.api.shortcut.OnMiniGameWidgetStatusListener;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutEventReporter;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.GeckoCDNSource;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.widget.add.ability.AppDialogAbility;
import com.sina.weibo.sdk.api.TextObject;
import com.sina.weibo.sdk.api.WebpageObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.share.WbShareHandler;
import com.sina.weibo.sdk.utils.Utility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public class ALambdaS233S0300000_10 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS233S0300000_10 aLambdaS233S0300000_10, Object obj) {
        ((Boolean) obj).booleanValue();
        try {
            C0IIY.LIZ.LIZ(new C0IIU(((GeckoCDNSource) aLambdaS233S0300000_10.l2).LIZ()), new ALambdaS947S0100000_10((C468330IIa) aLambdaS233S0300000_10.l1, 3));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.ann1.GeckoCDNSource$provide$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((C0IIZ) aLambdaS233S0300000_10.l0).onError(th);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS233S0300000_10 aLambdaS233S0300000_10, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C463080Hz5.LIZ(((AppDialogAbility) aLambdaS233S0300000_10.l2).n, "user dismiss the dialog");
        ((AppDialogAbility) aLambdaS233S0300000_10.l2).LJIILLIIL("close");
        ((AppDialogAbility) aLambdaS233S0300000_10.l2).LIZ((ComponentName) aLambdaS233S0300000_10.l1, 2, "user dismissed the dialog", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS233S0300000_10 aLambdaS233S0300000_10, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f081844);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS11S0300000_10((Ref.ObjectRef) aLambdaS233S0300000_10.l2, (FragmentActivity) aLambdaS233S0300000_10.l0, (IPushPermissionGuideData) aLambdaS233S0300000_10.l1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS233S0300000_10 aLambdaS233S0300000_10, Object obj) {
        WbShareHandler wbShareHandler = (WbShareHandler) aLambdaS233S0300000_10.l1;
        WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
        WeiboChannel weiboChannel = (WeiboChannel) aLambdaS233S0300000_10.l2;
        C20673115oE c20673115oE = (C20673115oE) aLambdaS233S0300000_10.l0;
        WebpageObject webpageObject = new WebpageObject();
        webpageObject.identify = Utility.generateGUID();
        webpageObject.title = c20673115oE.LIZJ;
        webpageObject.description = c20673115oE.LJ;
        webpageObject.thumbData = (byte[]) obj;
        webpageObject.actionUrl = c20673115oE.LIZLLL;
        webpageObject.defaultText = c20673115oE.LIZIZ;
        weiboMultiMessage.mediaObject = webpageObject;
        weiboChannel.getClass();
        TextObject textObject = new TextObject();
        textObject.text = c20673115oE.LJ;
        weiboMultiMessage.textObject = textObject;
        wbShareHandler.shareMessage(weiboMultiMessage, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS233S0300000_10 aLambdaS233S0300000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (DebugUtil.isLocalTest()) {
                ToastUtils.INSTANCE.showToast(((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).getContext().getApplicationContext(), "local:添加1*1widget...", 0);
            }
            ShortcutEventReporter.reportClick(((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).getAppContext(), ShortcutEventReporter.getTriggerType(((ShortcutRequest) aLambdaS233S0300000_10.l1).getRequestCaller()));
            BdpShortcutService bdpShortcutService = (BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class);
            String appId = ((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).getAppContext().getAppInfo().getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            String icon = ((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).getAppContext().getAppInfo().getIcon();
            String appName = ((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).getAppContext().getAppInfo().getAppName();
            SchemaInfo.Builder builder = new SchemaInfo.Builder();
            builder.host(SchemaInfo.Host.MICROGAME);
            String appId2 = ((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).getAppContext().getAppInfo().getAppId();
            if (appId2 != null) {
                str = appId2;
            }
            builder.appId(str);
            builder.bdpLogLaunchFrom("desktop");
            builder.bdpLogLocation("widget");
            builder.scene(SettingsHelper.INSTANCE.getHostSettingsScene("desktop"));
            String strValueOf = String.valueOf(builder.build());
            String enterFrom = ((ShortcutRequest) aLambdaS233S0300000_10.l1).getEnterFrom();
            Intrinsics.checkNotNullExpressionValue(enterFrom, "request.enterFrom");
            final ShortcutServiceImpl shortcutServiceImpl = (ShortcutServiceImpl) aLambdaS233S0300000_10.l2;
            final ShortcutRequest shortcutRequest = (ShortcutRequest) aLambdaS233S0300000_10.l1;
            final ShortcutResultCallback shortcutResultCallback = (ShortcutResultCallback) aLambdaS233S0300000_10.l0;
            bdpShortcutService.showDesktopGuide(appId, icon, appName, strValueOf, "micro_game", enterFrom, new OnMiniGameWidgetStatusListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutServiceImpl$addShortcutNew$1$1
                @Override // com.byted.mgl.merge.service.api.shortcut.OnMiniGameWidgetStatusListener
                public void onDenied() {
                    ShortcutEventReporter.reportResult(shortcutServiceImpl.getAppContext(), "fail", "user cancel", ShortcutEventReporter.getTriggerType(shortcutRequest.getRequestCaller()), "widget");
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onFail(ShortcutResultCallback.ShortcutError.USER_CANCEL);
                    }
                }

                @Override // com.byted.mgl.merge.service.api.shortcut.OnMiniGameWidgetStatusListener
                public void onWidgetInstalled() {
                    ShortcutToastView.Companion.showAddDesktopSuccessToast(shortcutServiceImpl.getContext());
                    ShortcutEventReporter.reportResult(shortcutServiceImpl.getAppContext(), "success", "", ShortcutEventReporter.getTriggerType(shortcutRequest.getRequestCaller()), "widget");
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onSuccess(null);
                    }
                }

                @Override // com.byted.mgl.merge.service.api.shortcut.OnMiniGameWidgetStatusListener
                public void onFailed(String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    ShortcutEventReporter.reportResult(shortcutServiceImpl.getAppContext(), "fail", errMsg, ShortcutEventReporter.getTriggerType(shortcutRequest.getRequestCaller()), "widget");
                    ShortcutResultCallback shortcutResultCallback2 = shortcutResultCallback;
                    if (shortcutResultCallback2 != null) {
                        shortcutResultCallback2.onFail(ShortcutResultCallback.ShortcutError.FAIL);
                    }
                }
            });
        } else {
            ((ShortcutServiceImpl) aLambdaS233S0300000_10.l2).addShortcutOld((ShortcutRequest) aLambdaS233S0300000_10.l1, (ShortcutResultCallback) aLambdaS233S0300000_10.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS233S0300000_10(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxPopupNotice> objectRef2, FragmentActivity fragmentActivity, IPushPermissionGuideData iPushPermissionGuideData) {
        super(1);
        this.$t = iPushPermissionGuideData;
        this.l2 = objectRef;
        this.l0 = objectRef2;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS233S0300000_10(GeckoCDNSource geckoCDNSource, GeckoCDNSource geckoCDNSource2, C0IIZ<C2305421F5t> c0iiz, C468330IIa c468330IIa) {
        super(1);
        this.$t = c468330IIa;
        this.l2 = geckoCDNSource;
        this.l0 = geckoCDNSource2;
        this.l1 = c0iiz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS233S0300000_10(ShortcutServiceImpl shortcutServiceImpl, ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortcutServiceImpl;
        this.l1 = shortcutRequest;
        this.l0 = shortcutResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS233S0300000_10(WbShareHandler wbShareHandler, WeiboChannel weiboChannel, C20673115oE c20673115oE, int i) {
        super(1);
        this.$t = i;
        this.l1 = wbShareHandler;
        this.l2 = weiboChannel;
        this.l0 = c20673115oE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS233S0300000_10(AppDialogAbility appDialogAbility, AppDialogAbility appDialogAbility2, ComponentName componentName, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = appDialogAbility;
        this.l1 = appDialogAbility2;
        this.l0 = componentName;
    }
}
