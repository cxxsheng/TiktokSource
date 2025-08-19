package com.bytedance.novel;

import X.C1571260qsj;
import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelMethodProxy;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.novel.novelevent.NovelJSEventCenter;
import com.bytedance.novel.novelevent.NovelJsEventSubscriber;
import com.bytedance.novel.open_novel_api.container.INovelJSBService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.OpenInBrowserAction;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.improve.UniversalConfigKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class NovelJSBService implements INovelJSBService {
    public static volatile NovelJSBService LIZ;

    public static NovelJSBService LIZIZ() {
        if (LIZ == null) {
            synchronized (NovelJSBService.class) {
                if (LIZ == null) {
                    LIZ = new NovelJSBService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelJSBService
    public final void registerJsEvent(String eventName) {
        if (eventName != null && eventName.length() != 0) {
            NovelJSEventCenter.LIZ.getClass();
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (eventName.length() > 0) {
                Lazy lazy = NovelJSEventCenter.LIZIZ;
                if (!((ConcurrentHashMap) lazy.getValue()).containsKey(eventName)) {
                    NovelJsEventSubscriber novelJsEventSubscriber = new NovelJsEventSubscriber();
                    EventCenter.registerJsEventSubscriber(eventName, novelJsEventSubscriber);
                    ((ConcurrentHashMap) lazy.getValue()).put(eventName, novelJsEventSubscriber);
                }
            }
        }
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelJSBService
    public final void LIZ(Context context, WebView webView, Function1 function1, JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (context == null) {
            return;
        }
        NovelMethodProxy.LIZ.getClass();
        Activity activityLIZ = NovelMethodProxy.LIZ(context);
        WebSharePackage webInfo = WebSharePackage.Companion.parseWebInfo(activityLIZ, new WebShareInfo(params.optString(MiPushMessage.KEY_TITLE), params.optString(MiPushMessage.KEY_CONTENT), params.optString("image_url"), params.optString("url"), "", "", "", ""), "");
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        UniversalConfigKt.injectUniversal(builder, activityLIZ);
        builder.sharePackage(webInfo);
        builder.addSheetAction(new OpenInBrowserAction());
        builder.addSheetAction(new C1571260qsj(null, webView));
        builder.addSheetAction(new BaseCopyAction(11, "", true));
        SharePanelConfig sharePanelConfigBuild = builder.build();
        if (!activityLIZ.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonShareDialog(activityLIZ, sharePanelConfigBuild, R.style.__res_0x7f120718));
            function1.invoke(null);
        }
    }
}
