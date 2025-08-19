package kotlin.jvm.internal;

import X.C1053000dOp;
import X.C819590Vyk;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes18.dex */
public class ALambdaS43S0301000_24 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0301000_24 aLambdaS43S0301000_24, Object obj) {
        String aid;
        Throwable th = (Throwable) obj;
        C819590Vyk.LJFF((Context) aLambdaS43S0301000_24.l1, th, R.string.__res_0x7f111cfd);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentProtection => api request failed: aid(");
        Aweme aweme = (Aweme) aLambdaS43S0301000_24.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("), fromMode(");
        sb.append((Integer) aLambdaS43S0301000_24.l2);
        sb.append("), toMode(");
        sb.append(aLambdaS43S0301000_24.i3);
        sb.append("), ex:");
        sb.append(th.getMessage());
        C1053000dOp.LJFF(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0301000_24 aLambdaS43S0301000_24, Object obj) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
        final Activity activity = (Activity) aLambdaS43S0301000_24.l0;
        int i = aLambdaS43S0301000_24.i3;
        final IMContact iMContact = (IMContact) aLambdaS43S0301000_24.l1;
        final Function2 function2 = (Function2) aLambdaS43S0301000_24.l2;
        imSharePanelPopoverHelper.getClass();
        DuxPopover duxPopover = ImSharePanelPopoverHelper.LIZJ;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        Activity currentActivity = PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && iMContact != null) {
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            String string = activity.getString(R.string.__res_0x7f114a58);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = string;
            if (i != 0) {
                if (i == 1) {
                    duxActionSheetBuilder.LJFF = true;
                }
            } else {
                duxActionSheetBuilder.autoSwitchDayNight(true);
            }
            duxActionSheetBuilder.addAction(activity.getString(R.string.__res_0x7f114a57), null, new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper$showDoubleCheckDialog$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(View view, DialogFragment dialogFragment) {
                    View view2 = view;
                    DialogFragment dialog = dialogFragment;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    ImSharePanelPopoverHelper imSharePanelPopoverHelper2 = ImSharePanelPopoverHelper.LIZ;
                    IMContact iMContact2 = iMContact;
                    imSharePanelPopoverHelper2.getClass();
                    ImSharePanelPopoverHelper.LJFF(iMContact2, "double check remove");
                    Context context = activity;
                    IMContact iMContact3 = iMContact;
                    Function2<IMContact, Integer, Unit> function22 = function2;
                    if (iMContact3 != null) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new ImSharePanelPopoverHelper$performRemoveContact$1(iMContact3, context, function22, null), 3, null);
                    }
                    dialog.dismiss();
                    return Unit.INSTANCE;
                }
            });
            duxActionSheetBuilder.build().show(supportFragmentManager, (String) null);
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL_REMOVE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show double check dialog: ");
            sb.append(iMContact.toUidString());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0301000_24(Context context, Aweme aweme, Integer num, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = context;
        this.l0 = aweme;
        this.l2 = num;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0301000_24(Activity activity, Activity activity2, int i, IMContact iMContact, Function2<? super IMContact, ? super Integer, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = activity;
        this.i3 = activity2;
        this.l1 = i;
        this.l2 = iMContact;
    }
}
