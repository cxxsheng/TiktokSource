package com.ss.android.ugc.aweme.ml.video.channel.debug;

import X.C022P;
import X.C1261570ipE;
import X.C1972707hK;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class ShowTextDebugDialog extends Dialog {
    public final Aweme aweme;

    public void com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final Map<String, String> getInfos() {
        String str;
        String uid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String aid = this.aweme.getAid();
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("aid(group_id视频唯一标识)", aid);
        ChanFeedVideoStruct chanFeedVideoStruct = this.aweme.chanFeedVideo;
        if (chanFeedVideoStruct == null || (str = chanFeedVideoStruct.source) == null) {
            str = "";
        }
        linkedHashMap.put("video_source(视频来源)", str);
        User author = this.aweme.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str2 = uid;
        }
        linkedHashMap.put("user_id", str2);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(this.aweme.getRequestId());
        if (strLIZIZ == null) {
            strLIZIZ = this.aweme.getRequestId();
        }
        linkedHashMap.put("logpb", strLIZIZ);
        linkedHashMap.put("chan_feed(频道相关字段)", C022P.LIZ(GsonUtil.toJson(this.aweme.chanFeedVideo)));
        linkedHashMap.put("related_video_extra", C022P.LIZ(GsonUtil.toJson(this.aweme.relatedVideoExtra)));
        try {
            linkedHashMap.put("extra(server Debug信息)", C022P.LIZ(GsonUtil.toJson(new JSONObject(this.aweme.getExtra()))));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.deb.ShowTextDebugDialog", "getInfos", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShowTextDebugDialog showTextDebugDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(showTextDebugDialog, false);
        }
        showTextDebugDialog.com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShowTextDebugDialog showTextDebugDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(showTextDebugDialog, true);
        }
        showTextDebugDialog.com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShowTextDebugDialog showTextDebugDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(showTextDebugDialog, false);
        }
        showTextDebugDialog.com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog__onStop$___twin___();
    }

    private final void bindClick(Context context) {
        View viewFindViewById = findViewById(R.id.rgg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS4S0300000_2(viewFindViewById, context, this, 123));
    }

    private final void bindInfos(LinearLayout linearLayout) {
        Iterator<T> it = getInfos().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            appCompatTextView.setPadding(UtilityKotlinExtentionsKt.getDpInt(10), 0, UtilityKotlinExtentionsKt.getDpInt(10), UtilityKotlinExtentionsKt.getDpInt(5));
            appCompatTextView.setText((CharSequence) entry.getValue());
            AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.getDpInt(10), UtilityKotlinExtentionsKt.getDpInt(10));
            layoutParams.gravity = 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams);
            appCompatImageView.setPadding(UtilityKotlinExtentionsKt.getDpInt(2), 0, 0, 0);
            appCompatImageView.setImageResource(R.drawable.__res_0x7f082acb);
            AppCompatTextView appCompatTextView2 = new AppCompatTextView(getContext());
            appCompatTextView2.setText((CharSequence) entry.getKey());
            AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext());
            appCompatImageView2.setPadding(0, 0, UtilityKotlinExtentionsKt.getDpInt(2), 0);
            appCompatImageView2.setImageResource(R.drawable.__res_0x7f082bc2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView2, new ACListenerS16S0200000_2(appCompatImageView2, entry, 807));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(2);
            linearLayout2.setPadding(UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(5), UtilityKotlinExtentionsKt.getDpInt(2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS16S0200000_2(appCompatTextView, appCompatImageView, 808));
            linearLayout2.addView(appCompatImageView2);
            linearLayout2.addView(appCompatTextView2);
            linearLayout2.addView(appCompatImageView);
            linearLayout.addView(linearLayout2);
            linearLayout.addView(appCompatTextView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowTextDebugDialog(Context context, Aweme aweme) {
        super(context);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNull(context);
        this.aweme = aweme;
        setContentView(R.layout.__res_0x7f0d25ee);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.rgf);
        Intrinsics.checkNotNull(linearLayout);
        bindInfos(linearLayout);
        bindClick(context);
        setCanceledOnTouchOutside(true);
    }
}
