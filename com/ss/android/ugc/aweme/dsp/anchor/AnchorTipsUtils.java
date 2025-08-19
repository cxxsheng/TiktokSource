package com.ss.android.ugc.aweme.dsp.anchor;

import X.C1098904Bk;
import X.C2190371AhE;
import X.C2190381AhF;
import android.app.Dialog;
import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class AnchorTipsUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.dux.dialog.base.AbstractDialog] */
    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2190371AhE c2190371AhE = (C2190371AhE) SettingsManager.getInstance().getValueSafely("publisher_playlist_anchor_config", C2190371AhE.class, C2190381AhF.LIZIZ);
        if (c2190371AhE == null) {
            c2190371AhE = C2190381AhF.LIZ;
        }
        String strLIZLLL = c2190371AhE.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "歌单视频扶持政策：\n- 音乐类视频添加优质歌单后，将获得平台流量扶持。\n- 歌单也可能被汽水音乐推荐，在汽水获得的粉丝也将同步到抖音。\n\n优质歌单标准：\n- 视频内容、歌单名、歌曲皆与歌单主题相关。";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(R.string.__res_0x7f1171b8);
        duxAlertDialogBuilder.LJI(strLIZLLL);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1171b7, new ALambdaS939S0100000_2(objectRef, (Ref.ObjectRef<DuxAlertDialog>) 27));
        duxAlertDialogBuilder.cancelable(true);
        ?? Build = duxAlertDialogBuilder.build();
        objectRef.element = Build;
        TextView messageView = ((DuxAlertDialog) Build).getMessageView();
        if (messageView != null) {
            messageView.setGravity(8388611);
            messageView.setMovementMethod(ScrollingMovementMethod.getInstance());
            messageView.setMaxHeight(C1098904Bk.LIZIZ(252));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) objectRef.element);
    }

    public static void LIZ(String enterFrom, String clickPage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickPage, "clickPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("click_page", clickPage);
        eventMapBuilderNewBuilder.appendParam("is_new_create", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_anchor_details_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.anchor.AnchorTipsUtils", "com.ss.android.ugc.aweme.dsp.anchor.AnchorTipsUtils", "logPlaylistActivityBannerShow", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
