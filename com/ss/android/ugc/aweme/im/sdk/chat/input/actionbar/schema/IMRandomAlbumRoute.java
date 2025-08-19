package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1728280uxz;
import X.C1744080vNT;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMRandomAlbumRoute extends BaseActionbarRoute {
    public String actionBarTitle;
    public String conversationId;
    public String enterFrom;
    public String entrance;
    public String fromClass;

    private final void checkAndStartExchangePage(final Context context) {
        Activity topActivity;
        if (((context instanceof Activity) && (topActivity = (Activity) context) != null) || (topActivity = ActivityStack.getTopActivity()) != null) {
            PhotoPermissionChecker.newInstance().LIZIZ(topActivity, "bpea-im_open_random_album", new Callback() { // from class: X.0uy7
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        this.LIZ.startExchangePage(context);
                    }
                }
            });
        }
    }

    public final void startExchangePage(Context context) {
        if (context == null) {
            return;
        }
        if (Intrinsics.areEqual(getParam("entrance"), "feature_panel")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feature_panel_");
            sb.append(this.actionBarTitle);
            this.entrance = StringBuilderCache.release(sb);
        }
        Intent intent = new Intent(context, (Class<?>) ImPictureSwitchCameraActivity.class);
        String str = this.enterFrom;
        if (str == null) {
            str = "chat";
        }
        intent.putExtra("enter_from", str);
        intent.putExtra("conversation_id", this.conversationId);
        String strRelease = this.entrance;
        if (strRelease == null) {
            if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("action_bar_");
                sb2.append(this.actionBarTitle);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "action_bar";
            }
        }
        intent.putExtra("entrance", strRelease);
        intent.putExtra("goto_chat_room", Intrinsics.areEqual(getParam("goto_chat_room"), ProfileManager.VERSION));
        intent.putExtra("entrance_mode", 2);
        appendMsgResponseMobParams(intent);
        intent.putExtra("from_photo_exchange_type", getParam("from_photo_exchange_type"));
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        String str2 = this.conversationId;
        if (str2 != null) {
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LIZ(intent, str2, linkScene);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.conversationId);
            sb3.append(":switch:0");
            C1744080vNT.LJIIJ(intent, StringBuilderCache.release(sb3), linkScene);
        }
        ToolsServiceHelper.LIZJ(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        String conversationId;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Lazy lazy = ImStoryChangeShowExperiment.LIZ;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        return ImStoryChangeShowExperiment.LIZ(conversationId, 2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        this.conversationId = getParam("conversation_id");
        this.enterFrom = getParam("enter_from");
        this.entrance = getParam("entrance");
        this.fromClass = getParam("from_class");
        this.actionBarTitle = getParam("action_bar_title");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRandomAlbumRoute from class ");
        sb.append(this.fromClass);
        sb.append(" conversationId ");
        sb.append(this.conversationId);
        sb.append(" enterFrom ");
        sb.append(this.enterFrom);
        sb.append(" entrance ");
        sb.append(this.entrance);
        IMLog.i(StringBuilderCache.release(sb));
        if (!C1728280uxz.LJII(this.conversationId)) {
            String string = context.getResources().getString(R.string.__res_0x7f113c50);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DmtToast.makeNeutralToast(context, string).show();
            return Boolean.FALSE;
        }
        if (!RtcChatCallHelper.LJII() && !RtcChatCallHelper.LJI()) {
            checkAndStartExchangePage(context);
            return Boolean.TRUE;
        }
        UIUtils.displayToast(context, R.string.__res_0x7f11babb);
        return Boolean.FALSE;
    }
}
