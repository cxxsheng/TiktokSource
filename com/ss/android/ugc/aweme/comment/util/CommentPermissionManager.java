package com.ss.android.ugc.aweme.comment.util;

import X.C01I0;
import X.C1044620dBJ;
import X.C1340590ksg;
import X.C747270TCw;
import Y.ACListenerS6S0500000_24;
import Y.ADListenerS710S0100000_24;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.ui.SettingControlItemDialog;
import com.ss.android.ugc.aweme.common.ui.SettingsItemData;
import com.ss.android.ugc.aweme.experiment.CommentPermissionCopywritingStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class CommentPermissionManager {
    public static final CommentPermissionManager LIZ = new CommentPermissionManager();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, android.app.Dialog, com.ss.android.ugc.aweme.common.ui.SettingControlItemDialog, java.lang.Object] */
    @JvmStatic
    public static final void LIZ(CommentPermissionParam commentPermissionParam) {
        int iLJ;
        CommentPermissionInfo commentPermissionInfo;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(commentPermissionParam, "commentPermissionParam");
        Aweme awemeLIZIZ = commentPermissionParam.LIZIZ();
        if (awemeLIZIZ == null) {
            awemeLIZIZ = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(commentPermissionParam.LIZ());
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ACListenerS6S0500000_24 aCListenerS6S0500000_24 = new ACListenerS6S0500000_24(commentPermissionParam, awemeLIZIZ, commentPermissionParam, MapsKt__MapsKt.mapOf(TuplesKt.to(0, "public"), TuplesKt.to(1, "fans"), TuplesKt.to(2, "friend"), TuplesKt.to(3, "private")), objectRef, 0);
        ArrayList arrayList = new ArrayList();
        SettingsItemData.Builder builder = new SettingsItemData.Builder();
        String string = commentPermissionParam.LIZLLL().getResources().getString(R.string.__res_0x7f110a72);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder.withTitle(string);
        builder.withViewId(R.id.bhp);
        builder.withItemOnClickListener(aCListenerS6S0500000_24);
        builder.withItemValue(0);
        arrayList.add(builder.build());
        SettingsItemData.Builder builder2 = new SettingsItemData.Builder();
        String string2 = commentPermissionParam.LIZLLL().getResources().getString(R.string.__res_0x7f110a73);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        builder2.withTitle(string2);
        builder2.withViewId(R.id.bhq);
        builder2.withItemOnClickListener(aCListenerS6S0500000_24);
        builder2.withItemValue(1);
        arrayList.add(builder2.build());
        SettingsItemData.Builder builder3 = new SettingsItemData.Builder();
        String string3 = commentPermissionParam.LIZLLL().getResources().getString(R.string.__res_0x7f110a74);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        builder3.withTitle(string3);
        builder3.withViewId(R.id.bhr);
        builder3.withItemOnClickListener(aCListenerS6S0500000_24);
        builder3.withItemValue(2);
        arrayList.add(builder3.build());
        SettingsItemData.Builder builder4 = new SettingsItemData.Builder();
        String string4 = commentPermissionParam.LIZLLL().getResources().getString(R.string.__res_0x7f110a75);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        builder4.withTitle(string4);
        builder4.withViewId(R.id.bhs);
        builder4.withItemOnClickListener(aCListenerS6S0500000_24);
        builder4.withItemValue(3);
        arrayList.add(builder4.build());
        CommentPermissionCopywritingStruct commentPermissionCopywritingStruct = C01I0.LIZ;
        String strLJJJJZ = (String) ((Map) C01I0.LIZIZ.LIZJ.getValue()).get("who_can_comment_string");
        if (strLJJJJZ == null) {
            strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a76);
        }
        int i = C747270TCw.LIZ[commentPermissionParam.LJI().ordinal()];
        if (i != 1) {
            if (i == 2) {
                iLJ = commentPermissionParam.LJ();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (awemeLIZIZ != null && (commentPermissionInfo = awemeLIZIZ.commentPermissionInfo) != null) {
            iLJ = commentPermissionInfo.commentPermissionStatus;
        } else {
            iLJ = 0;
        }
        ?? settingControlItemDialog = new SettingControlItemDialog(commentPermissionParam.LIZLLL(), iLJ, arrayList, strLJJJJZ, true, true, R.style.__res_0x7f120b13, LargeFontModeService.LIZ().getFontMode().getFontScale(), AFLambdaS375S0000000_18.get$arr$(15));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(settingControlItemDialog, new ADListenerS710S0100000_24(settingControlItemDialog, 3));
        objectRef.element = settingControlItemDialog;
        settingControlItemDialog.setNeedCancelButton(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) objectRef.element);
        Context contextLIZLLL = commentPermissionParam.LIZLLL();
        if ((contextLIZLLL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZLLL) != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
            audioCommentPlayStateModel.LJIIIZ("jump_other_page");
            commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
        }
    }
}
