package kotlin.jvm.internal;

import X.AnonymousClass0594;
import X.C1356305Ck;
import X.C1455405g5;
import X.C1AGN;
import X.C1AY4;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.State;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.LiveProductCard;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerComplianceDialog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class AFLambdaS415S0000000_2 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(52);
    public final int $t;

    public static AFLambdaS415S0000000_2 get$arr$(int i) {
        AFLambdaS415S0000000_2 aFLambdaS415S0000000_2 = (AFLambdaS415S0000000_2) arr$.get(i);
        if (aFLambdaS415S0000000_2 != null) {
            return aFLambdaS415S0000000_2;
        }
        arr$.compareAndSet(i, null, new AFLambdaS415S0000000_2(i));
        return (AFLambdaS415S0000000_2) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS415S0000000_2(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        return TuplesKt.to(obj, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        return Boolean.valueOf(!Intrinsics.areEqual(obj, obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        LiveProductCard info = (LiveProductCard) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual((C1455405g5) obj, (C1455405g5) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual((C1455405g5) obj, (C1455405g5) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        C1AGN error = (C1AGN) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, error, 219));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        C1AGN error = (C1AGN) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, error, 224));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        final Function0 callback = (Function0) obj2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StickerComplianceDialog stickerComplianceDialog = new StickerComplianceDialog((Context) obj);
        stickerComplianceDialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(stickerComplianceDialog);
        stickerComplianceDialog.setOnConfirmedListener(new AnonymousClass0594() { // from class: X.05QS
            @Override // X.AnonymousClass0594
            public final void LIZ() {
                callback.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118a82).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (iIntValue == data.size()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C1356305Ck.LIZ("cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        final Function0 callback = (Function0) obj2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StickerComplianceDialog stickerComplianceDialog = new StickerComplianceDialog((Context) obj);
        stickerComplianceDialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(stickerComplianceDialog);
        stickerComplianceDialog.setOnConfirmedListener(new AnonymousClass0594() { // from class: X.05QT
            @Override // X.AnonymousClass0594
            public final void LIZ() {
                callback.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        String str = (String) obj;
        String itemInList = (String) obj2;
        Intrinsics.checkNotNullParameter(itemInList, "itemInList");
        boolean z = true;
        if (!(!StringsKt__StringsKt.isBlank(itemInList)) || Intrinsics.areEqual(itemInList, str)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        layoutParams.leftMargin = iIntValue;
        layoutParams.rightMargin = iIntValue2;
        return layoutParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        layoutParams.leftMargin = iIntValue;
        layoutParams.rightMargin = iIntValue2;
        return layoutParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        layoutParams.leftMargin = iIntValue;
        layoutParams.rightMargin = iIntValue2;
        return layoutParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        Throwable error = (Throwable) obj;
        Integer retryCount = (Integer) obj2;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(retryCount, "retryCount");
        return new Pair(error, retryCount);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        String name = (String) obj;
        HashMap params = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        MiddlewareLiveLogger.inst().sendLog(name, params, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        List data = (List) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = false;
        try {
            if (data.size() > iIntValue) {
                if (data.get(iIntValue) instanceof C1AY4) {
                    z = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailHeaderViewHolder$Companion$getRegister$matcher$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        RecyclerView.Adapter adapter = (RecyclerView.Adapter) obj2;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        boolean z2 = true;
        if (iIntValue == adapter.getItemCount() - 1) {
            z = true;
        } else {
            z = false;
        }
        int itemViewType = adapter.getItemViewType(iIntValue);
        if (!z || itemViewType != Integer.MIN_VALUE) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS415S0000000_2 aFLambdaS415S0000000_2, Object obj, Object obj2) {
        boolean z;
        Pair left = (Pair) obj;
        Pair right = (Pair) obj2;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        if (Intrinsics.areEqual(left.getFirst(), right.getFirst()) && Intrinsics.areEqual(left.getSecond(), right.getSecond())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
