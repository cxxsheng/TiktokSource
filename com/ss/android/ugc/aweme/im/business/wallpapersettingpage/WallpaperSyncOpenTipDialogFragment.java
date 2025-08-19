package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C553440LgR;
import X.C553490LgW;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperSyncOpenTipDialogFragment extends ImHintDialogFragment {
    public static final C553490LgW Companion = new C553490LgW();
    public String conversationId;
    public String switchResult = "cancel";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/wallpapersettingpage/WallpaperSyncOpenTipDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WallpaperSyncOpenTipDialogFragment";
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getSwitchResult() {
        return this.switchResult;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        mobResult();
    }

    public final void mobResult() {
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("switch", this.switchResult);
            if (conversationLJII.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
            if (conversationLJII.isGroupChat()) {
                String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationLJII);
                if (strLJJIJIIJIL == null) {
                    strLJJIJIIJIL = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                c1849320y7D.LJJIFFI("group_type", strLJJIJIIJIL);
            }
            C1866710yZG.LJFF("click_autosyn_chat_background_popup_confirm", c1849320y7D.builder());
        }
    }

    public final void onClickOpen() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            dismissAllowingStateLoss();
            return;
        }
        this.switchResult = "on";
        ChatWallpaperApi.LIZ.getClass();
        C553440LgR.LIZ().updateSync(conversationLJII.getConversationShortId(), true).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(141), 71), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(142), 71));
        dismissAllowingStateLoss();
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setSwitchResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.switchResult = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("conversation_id")) != null) {
            this.conversationId = string;
        }
        if (this.conversationId == null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (C1723450uqC.LIZ().LJII(this.conversationId) == null) {
            dismissAllowingStateLoss();
            return;
        }
        C1754050vdY.LJ().LIZ.storeBoolean("key_wallpaper_sync_open_guide_showed", true);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content)).setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cf6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_left), new ACListenerS40S0100000_2(this, 2540));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_right), new ACListenerS40S0100000_2(this, 2541));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17bb, viewGroup, false);
    }
}
