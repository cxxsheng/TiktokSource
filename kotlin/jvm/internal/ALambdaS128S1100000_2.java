package kotlin.jvm.internal;

import X.C052X;
import X.C06ZD;
import X.C1295704vQ;
import X.C12M5;
import X.C1389190m94;
import X.C1463640o59;
import X.C1740710vI2;
import X.C1745020vOz;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryEditFragment;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.format.utils.FormatFunDescDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.profile.ui.widget.PublishStoryDialog;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS128S1100000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS128S1100000_2(String str, String str2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        ((TextView) aLambdaS128S1100000_2.l1).setText(aLambdaS128S1100000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        ((TextView) aLambdaS128S1100000_2.l1).setText(aLambdaS128S1100000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS128S1100000_2.s0, (Map) aLambdaS128S1100000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS128S1100000_2.s0, (Map) aLambdaS128S1100000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS128S1100000_2.s0, (Map) aLambdaS128S1100000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS128S1100000_2.s0, (Map) aLambdaS128S1100000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        View viewFindViewById;
        PublishStoryDialog view = (PublishStoryDialog) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        FrescoHelper.bindImage((SimpleDraweeView) view.findViewById(R.id.u65), Uri.fromFile(new File(aLambdaS128S1100000_2.s0)).toString());
        if (!((CropActivity) aLambdaS128S1100000_2.l1).z && (viewFindViewById = view.findViewById(R.id.u63)) != null) {
            viewFindViewById.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        HashMap<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C1389190m94 viewModel = ((PaymentSettingKeyboardFragment) aLambdaS128S1100000_2.l1).getViewModel();
        if (viewModel != null && (map = viewModel.j) != null) {
            creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        creativeMobEvent.appendParam("page_name", aLambdaS128S1100000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        boolean z;
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == ((UCTable) aLambdaS128S1100000_2.l1) && Intrinsics.areEqual(aLambdaS128S1100000_2.s0, AccountProxyService.userService().getCurUserId())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HostProxy.getHostService().getActionHandleService().handle((Context) aLambdaS128S1100000_2.l1, aLambdaS128S1100000_2.s0);
        DialogFragment dialogFragment = (DialogFragment) it.get();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114d8d, 0, 12);
            ((FeedVoipShareInviteViewHolder) aLambdaS128S1100000_2.l1).o4(false);
            FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder = (FeedVoipShareInviteViewHolder) aLambdaS128S1100000_2.l1;
            ContentViewContainer contentViewContainer = feedVoipShareInviteViewHolder.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZLLL(new ACListenerS40S0100000_2(feedVoipShareInviteViewHolder, 2445));
            }
        } else {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), aLambdaS128S1100000_2.s0, 0, 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        C1463640o59 c1463640o59;
        C12M5 c12m5 = (C12M5) obj;
        PreviewCategoryEditFragment previewCategoryEditFragment = (PreviewCategoryEditFragment) aLambdaS128S1100000_2.l1;
        if (c12m5 != null) {
            c1463640o59 = (C1463640o59) c12m5.LIZJ;
        } else {
            c1463640o59 = null;
        }
        String str = aLambdaS128S1100000_2.s0;
        if (c1463640o59 != null) {
            previewCategoryEditFragment.getClass();
            if (!c1463640o59.LIZ) {
                ((LiveData) ((PreviewCategoryViewModel) previewCategoryEditFragment.d.getValue()).q.getValue()).postValue(str);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11a159);
            }
        } else {
            ((LiveData) ((PreviewCategoryViewModel) previewCategoryEditFragment.d.getValue()).q.getValue()).postValue(null);
            ToastUtil.centerToast(R.string.__res_0x7f119117);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        HashMap<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PaymentSettingEnterParam paymentSettingEnterParam = ((PaymentInfoSettingActivity) aLambdaS128S1100000_2.l1).e;
        if (paymentSettingEnterParam != null && (map = paymentSettingEnterParam.r) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        creativeMobEvent.appendParam("click_area", aLambdaS128S1100000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<String, String> map = ((PaymentInfoSettingActivity) aLambdaS128S1100000_2.l1).j4().j;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        creativeMobEvent.appendParam("page_name", aLambdaS128S1100000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS128S1100000_2 aLambdaS128S1100000_2, Object obj) {
        FragmentManager supportFragmentManager;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            Context context = (Context) aLambdaS128S1100000_2.l1;
            String str = aLambdaS128S1100000_2.s0;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            Fragment formatFunDescDialog = null;
            if (fragmentActivityLIZIZ != null) {
                supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            if (supportFragmentManager != null) {
                formatFunDescDialog = supportFragmentManager.findFragmentByTag("FormatFunDescDialog");
            }
            if (!(formatFunDescDialog instanceof FormatFunDescDialog) || formatFunDescDialog == null) {
                C052X c052x = FormatFunDescDialog.Companion;
                Bundle bundle = new Bundle();
                c052x.getClass();
                formatFunDescDialog = new FormatFunDescDialog();
                formatFunDescDialog.setArguments(bundle);
            }
            if (supportFragmentManager != null && !supportFragmentManager.isStateSaved() && !formatFunDescDialog.isAdded()) {
                C052X c052x2 = FormatFunDescDialog.Companion;
                Bundle bundle2 = new Bundle();
                c052x2.getClass();
                FormatFunDescDialog formatFunDescDialog2 = new FormatFunDescDialog();
                formatFunDescDialog2.setArguments(bundle2);
                WeakReference weakReference = new WeakReference(formatFunDescDialog2);
                FormatFunDescDialog formatFunDescDialog3 = (FormatFunDescDialog) weakReference.get();
                if (formatFunDescDialog3 != null) {
                    String displayName = iMUser.getDisplayName();
                    if (displayName == null) {
                        displayName = "";
                    }
                    formatFunDescDialog3.setParams(displayName, str);
                }
                DialogFragment dialogFragment = (DialogFragment) weakReference.get();
                if (dialogFragment != null) {
                    dialogFragment.show(supportFragmentManager, "FormatFunDescDialog");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(UCTable uCTable, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = uCTable;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVoipShareInviteViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(PaymentSettingKeyboardFragment paymentSettingKeyboardFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = paymentSettingKeyboardFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(PaymentInfoSettingActivity paymentInfoSettingActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = paymentInfoSettingActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(PreviewCategoryEditFragment previewCategoryEditFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewCategoryEditFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(TextView textView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = textView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS128S1100000_2(String str, CropActivity cropActivity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = cropActivity;
    }
}
