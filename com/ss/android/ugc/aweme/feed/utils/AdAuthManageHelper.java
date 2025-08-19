package com.ss.android.ugc.aweme.feed.utils;

import X.C1079480e5X;
import X.C1C2T;
import Y.ACListenerS550S0100000_24;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class AdAuthManageHelper {
    public static final AdAuthManageHelper LIZ = new AdAuthManageHelper();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene DELETE;
        public static final Scene SET_PRIVATE;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("DELETE", 0);
            DELETE = scene;
            Scene scene2 = new Scene("SET_PRIVATE", 1);
            SET_PRIVATE = scene2;
            Scene[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }

    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.isFromAdAuth) {
            return true;
        }
        return false;
    }

    public static void LIZJ(Context context, Scene scene, Function0 afterConfirmDelete) {
        final String str;
        SpannableString spannableString;
        ButtonStyleController.TextColorType textColorType;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(afterConfirmDelete, "afterConfirmDelete");
        if (context == null) {
            return;
        }
        int[] iArr = C1079480e5X.LIZ;
        int i = iArr[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "确认设置";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "确认删除";
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("风险提示");
        int i2 = iArr[scene.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("因你的抖音号/作品的商业合作授权尚在有效期内，");
                sb.append("请谨慎操作权限设置");
                sb.append("。如对该作品权限设置，可能对该作品相关商业投放造成不利影响，引发你与被授权方的纠纷。为维护双方长期友好合作关系，建议权限设置前进行协商，达成一致后再进行操作。");
                spannableString = new SpannableString(StringBuilderCache.release(sb));
                textColorType = null;
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "请谨慎操作权限设置", 0, false, 6, (Object) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), iIndexOf$default, iIndexOf$default + 9, 33);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("因你的抖音号/作品的商业合作授权尚在有效期内，作品删除后无法恢复，");
            sb2.append("请谨慎删除");
            sb2.append("。如删除该作品，可能对该作品相关商业投放造成不利影响，引发你与被授权方的纠纷。为维护双方长期友好合作关系，建议删除前进行协商，达成一致后再进行操作。");
            spannableString = new SpannableString(StringBuilderCache.release(sb2));
            textColorType = null;
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "请谨慎删除", 0, false, 6, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), iIndexOf$default2, iIndexOf$default2 + 5, 33);
        }
        duxAlertDialogBuilder.message(spannableString);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.0e5Y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        }, textColorType, 4, textColorType);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, str, new ACListenerS550S0100000_24(afterConfirmDelete, 5), textColorType, 4, textColorType);
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.feed.utils.AdAuthManageHelper$showConfirmDialog$3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DuxAlertDialog duxAlertDialog;
                if ((dialogInterface instanceof DuxAlertDialog) && (duxAlertDialog = (DuxAlertDialog) dialogInterface) != null) {
                    duxAlertDialog.startBtnCountDown(new C1C2T(PageSessionHandleDelay.DEFAULT, 1000L, new ALambdaS134S1100000_8(duxAlertDialog, str, 2), AFLambdaS345S0000000_47.get$arr$(97), true));
                }
            }
        };
        duxAlertDialogBuilder.getClass();
        duxAlertDialogBuilder.LIZIZ = onShowListener;
        DuxAlertDialog duxAlertDialog = (DuxAlertDialog) duxAlertDialogBuilder.build();
        TextView messageView = duxAlertDialog.getMessageView();
        if (messageView != null) {
            messageView.setGravity(8388611);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
    }

    public static void LIZIZ(Context context, Scene scene, Aweme aweme, Function0 afterConfirmDelete) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(afterConfirmDelete, "afterConfirmDelete");
        if (context == null || aweme == null) {
            return;
        }
        LIZJ(context, scene, afterConfirmDelete);
    }
}
