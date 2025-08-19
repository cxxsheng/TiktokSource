package kotlin.jvm.internal;

import X.AbstractC550300LbN;
import X.C0MW7;
import X.C1305390jxu;
import X.C1305400jxv;
import X.C1748140vU1;
import X.C2203208dP;
import X.C2203408dR;
import X.C500380Jd3;
import X.C548730LXg;
import X.C570170MHs;
import X.C576240Mc7;
import X.InterfaceC550290LbM;
import X.InterfaceC568000M9j;
import android.content.DialogInterface;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.ever.cloud.android.services.task.TaskProvider;
import cn.ever.cloud.android.services.task.entity.EventBagWrapper;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.preview.internal.main.PreviewView;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.operation.BottomInputComponentOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shoottogether.ShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$realDeleteQR$1;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete.TeenDetailFeedMineWorkDeleteFragmentVM;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.activity.ElderModeSettingFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public class ALambdaS589S0200000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(C548730LXg c548730LXg, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l1 = c548730LXg;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(Message message, C576240Mc7 c576240Mc7, int i) {
        super(2);
        this.$t = i;
        this.l0 = message;
        this.l1 = c576240Mc7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(BottomInputComponentOperation bottomInputComponentOperation, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = bottomInputComponentOperation;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(ChangeQRStyleFragmentVM changeQRStyleFragmentVM, QRStyleItemBean qRStyleItemBean, int i) {
        super(2);
        this.$t = i;
        this.l1 = changeQRStyleFragmentVM;
        this.l0 = qRStyleItemBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS589S0200000_13(Function1 function1, Function1<? super InterfaceC568000M9j, ? extends View> function12, PreviewView previewView) {
        super(2);
        this.$t = previewView;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS589S0200000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<Job> objectRef2, InterestAlbumFragment interestAlbumFragment) {
        super(2);
        this.$t = interestAlbumFragment;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(NewShootTogetherCellUI newShootTogetherCellUI, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = newShootTogetherCellUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(ShootTogetherCellUI shootTogetherCellUI, FrameLayout frameLayout, int i) {
        super(2);
        this.$t = i;
        this.l1 = shootTogetherCellUI;
        this.l0 = frameLayout;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.ies.bullet.service.base.ResourceInfo, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        ?? info = (ResourceInfo) obj;
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(info, "info");
        ((Ref.ObjectRef) aLambdaS589S0200000_13.l1).element = info;
        ((CountDownLatch) aLambdaS589S0200000_13.l0).countDown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(ElderModeSettingFragment elderModeSettingFragment, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = elderModeSettingFragment;
        this.l0 = fragmentActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        TaskState oldState = (TaskState) obj;
        TaskItem newTaskItem = (TaskItem) obj2;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newTaskItem, "newTaskItem");
        TaskProvider taskProvider = (TaskProvider) aLambdaS589S0200000_13.l1;
        if (taskProvider != null) {
            taskProvider.onItemStateChanged(oldState, newTaskItem);
            ((EventBagWrapper) aLambdaS589S0200000_13.l0).sendTaskItemEvent(taskProvider, newTaskItem);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Pair pair = TuplesKt.to(((Function1) aLambdaS589S0200000_13.l0).invoke((InterfaceC568000M9j) obj2), Boolean.valueOf(((PreviewView) aLambdaS589S0200000_13.l1).LJIJJLI));
        if (zBooleanValue) {
            ((PreviewView) aLambdaS589S0200000_13.l1).LJIJJLI = false;
        }
        return pair;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShootTogetherCellUI shootTogetherCellUI = (ShootTogetherCellUI) aLambdaS589S0200000_13.l1;
        Message currentMessage = shootTogetherCellUI.getCurrentMessage();
        ShootTogetherCellUI shootTogetherCellUI2 = (ShootTogetherCellUI) aLambdaS589S0200000_13.l1;
        shootTogetherCellUI.invokeClickListener(currentMessage, shootTogetherCellUI2.content, (FrameLayout) aLambdaS589S0200000_13.l0, new ALambdaS844S0100000_13(shootTogetherCellUI2, 549));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShootTogetherCellUI shootTogetherCellUI = (ShootTogetherCellUI) aLambdaS589S0200000_13.l1;
        Message currentMessage = shootTogetherCellUI.getCurrentMessage();
        ShootTogetherCellUI shootTogetherCellUI2 = (ShootTogetherCellUI) aLambdaS589S0200000_13.l1;
        shootTogetherCellUI.invokeClickListener(currentMessage, shootTogetherCellUI2.content, (FrameLayout) aLambdaS589S0200000_13.l0, new ALambdaS844S0100000_13(shootTogetherCellUI2, 550));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShootTogetherCellUI shootTogetherCellUI = (ShootTogetherCellUI) aLambdaS589S0200000_13.l1;
        Message currentMessage = shootTogetherCellUI.getCurrentMessage();
        ShootTogetherCellUI shootTogetherCellUI2 = (ShootTogetherCellUI) aLambdaS589S0200000_13.l1;
        shootTogetherCellUI.invokeClickListener(currentMessage, shootTogetherCellUI2.content, (FrameLayout) aLambdaS589S0200000_13.l0, new ALambdaS844S0100000_13(shootTogetherCellUI2, 551));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ChangeQRStyleFragmentVM changeQRStyleFragmentVM = (ChangeQRStyleFragmentVM) aLambdaS589S0200000_13.l1;
        BuildersKt__Builders_commonKt.launch$default(changeQRStyleFragmentVM.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ChangeQRStyleFragmentVM$realDeleteQR$1(changeQRStyleFragmentVM, (QRStyleItemBean) aLambdaS589S0200000_13.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        TeenDetailFeedMineWorkDeleteFragmentVM teenDetailFeedMineWorkDeleteFragmentVM;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C548730LXg c548730LXg = (C548730LXg) aLambdaS589S0200000_13.l1;
        Aweme aweme = (Aweme) aLambdaS589S0200000_13.l0;
        c548730LXg.getClass();
        String aid = aweme.getAid();
        if (aid != null && (teenDetailFeedMineWorkDeleteFragmentVM = (TeenDetailFeedMineWorkDeleteFragmentVM) c548730LXg.c.getValue()) != null) {
            teenDetailFeedMineWorkDeleteFragmentVM.Yk1(aid);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        List listEmptyList;
        Set<String> setKl1;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BaseListFragment baseListFragment = (BaseListFragment) aLambdaS589S0200000_13.l1;
        WatchLaterDataFlow watchLaterDataFlow = baseListFragment.getWatchLaterDataFlow();
        if (watchLaterDataFlow == null || (setKl1 = watchLaterDataFlow.kl1()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(setKl1)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        BaseListFragment.SV(baseListFragment, 0, null, listEmptyList, (Function1) aLambdaS589S0200000_13.l0, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        TrackerAttributionWrapper.LIZLLL("elder_pattern_ready_dialog_confirm_click", "com.ss.ugc.aweme.large_font_mode_impl.activity.ElderModeSettingFragment", "com.ss.ugc.aweme.large_font_mode_impl.activity.ElderModeSettingFragment$showRestartImmediatelyDialog$1", "invoke", "(Landroid/content/DialogInterface;I)V", "0");
        final ElderModeSettingFragment elderModeSettingFragment = (ElderModeSettingFragment) aLambdaS589S0200000_13.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS589S0200000_13.l0;
        ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0LvS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) elderModeSettingFragment.d.getValue();
                if (iLargeFontModeService != null) {
                    iLargeFontModeService.restartApp(fragmentActivity);
                }
            }
        });
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        Message token = (Message) obj2;
        Intrinsics.checkNotNullParameter((C576240Mc7) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(token, "token");
        if (((Message) aLambdaS589S0200000_13.l0).getMsgId() == token.getMsgId()) {
            ((C576240Mc7) aLambdaS589S0200000_13.l1).LJIJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!NoDoubleClickUtils.isDoubleClick(it)) {
            NewShootTogetherCellUI newShootTogetherCellUI = (NewShootTogetherCellUI) aLambdaS589S0200000_13.l1;
            Message currentMessage = newShootTogetherCellUI.getCurrentMessage();
            NewShootTogetherCellUI newShootTogetherCellUI2 = (NewShootTogetherCellUI) aLambdaS589S0200000_13.l1;
            newShootTogetherCellUI.invokeClickListener(currentMessage, newShootTogetherCellUI2.content, (View) aLambdaS589S0200000_13.l0, new ALambdaS844S0100000_13(newShootTogetherCellUI2, 543));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!NoDoubleClickUtils.isDoubleClick(it)) {
            String strLIZ = C500380Jd3.LIZ();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            NewShootTogetherCellUI newShootTogetherCellUI = (NewShootTogetherCellUI) aLambdaS589S0200000_13.l1;
            Message currentMessage = newShootTogetherCellUI.getCurrentMessage();
            NewShootTogetherCellUI newShootTogetherCellUI2 = (NewShootTogetherCellUI) aLambdaS589S0200000_13.l1;
            newShootTogetherCellUI.invokeClickListener(currentMessage, newShootTogetherCellUI2.content, (View) aLambdaS589S0200000_13.l0, new ALambdaS142S1200000_13(newShootTogetherCellUI2, (NewShootTogetherCellUI) objectRef, (Ref.ObjectRef<IMNewShootTogetherDetailDialog>) strLIZ, (String) 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS589S0200000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<ResourceInfo> objectRef2, CountDownLatch countDownLatch) {
        super(2);
        this.$t = countDownLatch;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        Function2 function2;
        String str = (String) obj;
        String str2 = (String) obj2;
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        ((C570170MHs) aLambdaS589S0200000_13.l1).getClass();
        sb.append(FlowModuleTag.SELECT_PANEL.getValue());
        sb.append(", asyncRecordShare, activityId=");
        sb.append(str);
        sb.append(", jumpSchema=");
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (StringExtKt.isNotNullOrEmpty(str) && (function2 = (Function2) aLambdaS589S0200000_13.l0) != null) {
            function2.invoke(str, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        Boolean boolValueOf;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Job job = (Job) ((Ref.ObjectRef) aLambdaS589S0200000_13.l0).element;
        if (job != null) {
            boolValueOf = Boolean.valueOf(job.isActive());
        } else {
            boolValueOf = null;
        }
        if (CommonUtilsKt.LJIILL(boolValueOf)) {
            Job job2 = (Job) ((Ref.ObjectRef) aLambdaS589S0200000_13.l0).element;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            ((InterestAlbumFragment) aLambdaS589S0200000_13.l1).showToast("上传已取消");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        Boolean boolValueOf;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Job job = (Job) ((Ref.ObjectRef) aLambdaS589S0200000_13.l0).element;
        if (job != null) {
            boolValueOf = Boolean.valueOf(job.isActive());
        } else {
            boolValueOf = null;
        }
        if (CommonUtilsKt.LJIILL(boolValueOf)) {
            Job job2 = (Job) ((Ref.ObjectRef) aLambdaS589S0200000_13.l0).element;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            ((InterestAlbumFragment) aLambdaS589S0200000_13.l1).showToast("下载已取消");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        Object next;
        Aweme aweme = (Aweme) obj;
        View rootView = (View) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        BottomInputComponentOperation bottomInputComponentOperation = (BottomInputComponentOperation) aLambdaS589S0200000_13.l1;
        Iterator<T> it = bottomInputComponentOperation.LJI.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC550290LbM) next).LIZ(aweme, bottomInputComponentOperation.LIZ.LJJIL())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BottomInputComponentOperation bottomInputComponentOperation2 = (BottomInputComponentOperation) aLambdaS589S0200000_13.l1;
        List<AbstractC550300LbN> listLJIIJ = bottomInputComponentOperation2.LJIIJ(rootView, (InterfaceC550290LbM) next);
        ((Ref.BooleanRef) aLambdaS589S0200000_13.l0).element = ((ArrayList) listLJIIJ).isEmpty();
        bottomInputComponentOperation2.LJIIIZ(listLJIIJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS589S0200000_13(BasicViewHolder basicViewHolder, BasicViewHolder<SplitDataEx<? extends BaseContent>> basicViewHolder2, ViewGroup viewGroup) {
        super(2);
        this.$t = viewGroup;
        this.l1 = basicViewHolder;
        this.l0 = basicViewHolder2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        FragmentManager fragmentManager;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C548730LXg c548730LXg = (C548730LXg) aLambdaS589S0200000_13.l1;
        Aweme aweme = (Aweme) aLambdaS589S0200000_13.l0;
        Fragment fragment = c548730LXg.getFragment();
        if (fragment != null && (fragmentManager = fragment.getFragmentManager()) != null) {
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118878);
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = strLJIILJJIL;
            duxActionSheetBuilder.addHighlightAction(UiExtKt.LJIILJJIL(R.string.__res_0x7f118877), new ALambdaS589S0200000_13(c548730LXg, aweme, 16));
            DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
            Intrinsics.checkNotNullParameter(duxActionSheetBuild, "<this>");
            duxActionSheetBuild.getLifecycle().addObserver(new C1305400jxv(duxActionSheetBuild));
            duxActionSheetBuild.getLifecycle().addObserver(new C1305390jxu(duxActionSheetBuild));
            duxActionSheetBuild.show(fragmentManager, "MORE_ACTION_DELETE_CONFIRM_SHEET_TAG");
        }
        C2203208dP.LIZ(view, C2203208dP.LIZJ(new ALambdaS888S0100000_4((Aweme) aLambdaS589S0200000_13.l0, 729)));
        C2203408dR.LIZ(view);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS589S0200000_13 aLambdaS589S0200000_13, Object obj, Object obj2) {
        ViewGroup viewGroup;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String source = (String) obj2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (zBooleanValue) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            Integer numLJI = ChatBubbleHelper.LJI(((BasicViewHolder) aLambdaS589S0200000_13.l1).Z2());
            if (numLJI != null) {
                ((BasicViewHolder) aLambdaS589S0200000_13.l1).k4(numLJI.intValue());
            }
        } else {
            ((BasicViewHolder) aLambdaS589S0200000_13.l1).U3((ViewGroup) aLambdaS589S0200000_13.l0);
            BasicViewHolder basicViewHolder = (BasicViewHolder) aLambdaS589S0200000_13.l1;
            basicViewHolder.getClass();
            BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
            bubbleSkinHelper.getClass();
            Integer numLJFF = BubbleSkinHelper.LJFF(basicViewHolder);
            if (numLJFF != null) {
                int iIntValue = numLJFF.intValue();
                View view = basicViewHolder.n;
                ViewParent parent = null;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iIntValue)) != null) {
                    parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                }
                boolean zLIZ = C0MW7.LIZ(basicViewHolder.Z2(), basicViewHolder.y3(), basicViewHolder.n4);
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    if (!basicViewHolder.y3() && !Intrinsics.areEqual(MsgExtKt.LIZ(basicViewHolder.Z2()), Boolean.TRUE)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(basicViewHolder.itemView, R.id.e4w);
                    RecyclerView recyclerView = basicViewHolder.q4;
                    Message messageZ2 = basicViewHolder.Z2();
                    View view2 = basicViewHolder.itemView;
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    bubbleSkinHelper.getClass();
                    BubbleSkinHelper.LJIIIIZZ(viewGroup, z, iIntValue, numValueOf, 1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, recyclerView, zLIZ, messageZ2, view2, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS589S0200000_13(TaskProvider taskProvider, EventBagWrapper eventBagWrapper, int i) {
        super(2);
        this.$t = i;
        this.l1 = taskProvider;
        this.l0 = eventBagWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS589S0200000_13(BaseListFragment baseListFragment, BaseListFragment baseListFragment2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = baseListFragment;
        this.l0 = baseListFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS589S0200000_13(C570170MHs c570170MHs, C570170MHs c570170MHs2, Function2<? super String, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = c570170MHs;
        this.l0 = c570170MHs2;
    }
}
