package kotlin.jvm.internal;

import X.C084R;
import X.C0FDV;
import X.C0FQE;
import X.C0LUK;
import X.C0LVW;
import X.C0LVX;
import X.C0M1X;
import X.C0MQQ;
import X.C0MZW;
import X.C1702080uHj;
import X.C1709420uTZ;
import X.C1709910uUM;
import X.C1729700v0H;
import X.C1738940vFB;
import X.C1839270xr0;
import X.C1854550yFe;
import X.C20453114tq;
import X.C2199921Awd;
import X.C555430Lje;
import X.C556920Lm3;
import X.C556930Lm4;
import X.C563130Lw4;
import X.C563140Lw5;
import X.C563150Lw6;
import X.C563160Lw7;
import X.C563180Lw9;
import X.C563210LwC;
import X.C565750M0s;
import X.C565760M0t;
import X.C567780M8n;
import X.C569830MGk;
import X.C576640Mcl;
import X.C577150Mda;
import X.InterfaceC551120Lch;
import X.InterfaceC567750M8k;
import X.InterfaceC567830M8s;
import X.InterfaceC576170Mc0;
import Y.ACListenerS14S0300000_13;
import Y.ACListenerS29S0300000_29;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import cn.ever.cloud.android.entity.ToDelAsset;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.Command;
import cn.ever.cloud.android.services.task.entity.ScheduleTaskItemAction;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.android.services.upload.UploadMedia;
import cn.ever.cloud.android.services.upload.UploadSandboxEnv;
import cn.ever.cloud.android.services.upload.Uploader;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bytedance.android.accessibilityLib_Core.config.remote.step.ViewIdReplaceStep;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.creativex.mediaimport.repository.internal.main.CategoryItemInternal;
import com.bytedance.creativex.mediaimport.repository.internal.main.GroupItemInternal;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.collects.CollectsCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteAvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteDescCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareAvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareDescState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCellNewStyle;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.CollectsDetailResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ParticipantUserViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectedUserFlow;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserResponse;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.selects.SelectInstance;

/* loaded from: classes6.dex */
public class ALambdaS236S0300000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(C0FDV c0fdv, BasePickerListLogic basePickerListLogic, DataLoadStatus dataLoadStatus, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0fdv;
        this.l2 = basePickerListLogic;
        this.l1 = dataLoadStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(C556930Lm4 c556930Lm4, C556930Lm4 c556930Lm42, Ref.ObjectRef<Function0<Unit>> objectRef, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = c556930Lm4;
        this.l1 = c556930Lm42;
        this.l0 = objectRef;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS236S0300000_13(X.C0M1X r3, android.view.View r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 6 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l0 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS236S0300000_13.<init>(X.0M1X, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(C577150Mda c577150Mda, GroupInviteCardInfo groupInviteCardInfo, GroupInviteContent groupInviteContent, int i) {
        super(1);
        this.$t = i;
        this.l2 = c577150Mda;
        this.l1 = groupInviteCardInfo;
        this.l0 = groupInviteContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Activity activity, DuxPopupNotice.Builder builder, IMContact iMContact, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
        this.l2 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Activity activity, DuxPopupNotice.Builder builder, IMomentPublishModel iMomentPublishModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = builder;
        this.l1 = iMomentPublishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(TaskService.C2427101 c2427101, Command command, ScheduleTaskItemAction scheduleTaskItemAction, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2427101;
        this.l0 = command;
        this.l1 = scheduleTaskItemAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Uploader uploader, UploadSandboxEnv uploadSandboxEnv, UploadMedia uploadMedia, int i) {
        super(1);
        this.$t = i;
        this.l2 = uploader;
        this.l0 = uploadSandboxEnv;
        this.l1 = uploadMedia;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(ViewIdReplaceStep viewIdReplaceStep, ViewIdReplaceStep viewIdReplaceStep2, Continuation<? super List<C084R>> continuation, List<C084R> list) {
        super(1);
        this.$t = list;
        this.l2 = viewIdReplaceStep;
        this.l0 = viewIdReplaceStep2;
        this.l1 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(DuxPopupNotice.Builder builder, C565760M0t c565760M0t, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l2 = builder;
        this.l0 = c565760M0t;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Conversation conversation, FragmentActivity fragmentActivity, C556930Lm4 c556930Lm4, int i) {
        super(1);
        this.$t = i;
        this.l1 = conversation;
        this.l0 = fragmentActivity;
        this.l2 = c556930Lm4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(C2FeedComponent c2FeedComponent, C2FeedComponent c2FeedComponent2, C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlow, View view) {
        super(1);
        this.$t = view;
        this.l2 = c2FeedComponent;
        this.l0 = c2FeedComponent2;
        this.l1 = c2FeedAbsFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(GroupInviteDescCellLogic groupInviteDescCellLogic, IMUser iMUser, GroupInviteCardInfo groupInviteCardInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = groupInviteDescCellLogic;
        this.l1 = iMUser;
        this.l0 = groupInviteCardInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(TextSireCellNewStyle textSireCellNewStyle, RefMsgHint refMsgHint, C1702080uHj c1702080uHj, int i) {
        super(1);
        this.$t = i;
        this.l2 = textSireCellNewStyle;
        this.l0 = refMsgHint;
        this.l1 = c1702080uHj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(ParticipantUserViewHolder participantUserViewHolder, C569830MGk c569830MGk, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l2 = participantUserViewHolder;
        this.l1 = c569830MGk;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(CompilationCollectedUserFlow compilationCollectedUserFlow, CompilationCollectedUserFlow compilationCollectedUserFlow2, Function1<? super MixCollectedUserResponse, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = compilationCollectedUserFlow;
        this.l1 = compilationCollectedUserFlow2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(Object obj, Object obj2, BufferedChannel<E> bufferedChannel, SelectInstance<?> selectInstance) {
        super(1);
        this.$t = selectInstance;
        this.l0 = obj;
        this.l2 = obj2;
        this.l1 = bufferedChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(Map map, Map<String, ? extends Object> map2, Activity activity, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l2 = map;
        this.l0 = map2;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(Function1 function1, Function1<? super DecorateQrChannel, Unit> function12, DecorateQrChannel decorateQrChannel, Function1<? super DecorateQrChannel, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = decorateQrChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(Function1 function1, Function1<? super E, Unit> function12, E e, CoroutineContext coroutineContext) {
        super(1);
        this.$t = coroutineContext;
        this.l2 = function1;
        this.l1 = function12;
        this.l0 = e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(Function1 function1, Function1<? super List<String>, Unit> function12, Continuation<? super List<C084R>> continuation, List<C084R> list) {
        super(1);
        this.$t = list;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Function2 function2, KProperty1 kProperty1, KProperty1 kProperty12, int i) {
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.l1 = kProperty1;
        this.l2 = kProperty12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Ref.LongRef longRef, C0LVX c0lvx, C0LVW c0lvw, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = c0lvx;
        this.l2 = c0lvw;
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
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$28(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        return ((Function2) aLambdaS236S0300000_13.l0).invoke(((KProperty1) aLambdaS236S0300000_13.l1).get(obj), ((KProperty1) aLambdaS236S0300000_13.l2).get(obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        if (aLambdaS236S0300000_13.l0 != BufferedChannelKt.getCHANNEL_CLOSED()) {
            OnUndeliveredElementKt.callUndeliveredElement(((BufferedChannel) aLambdaS236S0300000_13.l2).onUndeliveredElement, aLambdaS236S0300000_13.l0, ((SelectInstance) aLambdaS236S0300000_13.l1).getContext());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        OnUndeliveredElementKt.callUndeliveredElement((Function1) aLambdaS236S0300000_13.l2, aLambdaS236S0300000_13.l1, (CoroutineContext) aLambdaS236S0300000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        TaskItem taskItem = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        if (taskItem.ableToResume(((Command.TaskItemResumeCommand) ((Command) aLambdaS236S0300000_13.l0)).getReason())) {
            return taskItem.copy(taskItem.id, taskItem.kind, taskItem.itemKey, taskItem.providerKey, taskItem.groupId, taskItem.groupKey, taskItem.params, taskItem.cost, TaskState.Waiting, null, null, taskItem.dependencies);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, cn.ever.cloud.android.services.task.entity.TaskState] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, cn.ever.cloud.android.services.task.entity.TaskItem, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        TaskItem old = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(old, "old");
        ((Ref.ObjectRef) aLambdaS236S0300000_13.l1).element = old.getState();
        ?? r1 = (TaskItem) ((Function1) aLambdaS236S0300000_13.l2).invoke(old);
        ((Ref.ObjectRef) aLambdaS236S0300000_13.l0).element = r1;
        return r1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(((Activity) aLambdaS236S0300000_13.l0).getString(R.string.__res_0x7f112d5c));
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS236S0300000_13.l0, R.color.__res_0x7f060280));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS29S0300000_29((Activity) aLambdaS236S0300000_13.l0, (DuxPopupNotice.Builder) aLambdaS236S0300000_13.l1, (IMContact) aLambdaS236S0300000_13.l2, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        ShareAvatarState setState = (ShareAvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = (String) ((Ref.ObjectRef) aLambdaS236S0300000_13.l0).element;
        UrlModel urlModel = (UrlModel) ((Ref.ObjectRef) aLambdaS236S0300000_13.l1).element;
        GroupInviteAvatarCellLogic groupInviteAvatarCellLogic = (GroupInviteAvatarCellLogic) aLambdaS236S0300000_13.l2;
        return new ShareAvatarState(true, null, str, urlModel, groupInviteAvatarCellLogic.contentClick, groupInviteAvatarCellLogic.attachReportListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        ShareDescState setState = (ShareDescState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, ((GroupInviteDescCellLogic) aLambdaS236S0300000_13.l2).getDescText((IMUser) aLambdaS236S0300000_13.l1, ((GroupInviteCardInfo) aLambdaS236S0300000_13.l0).getGroupName()), Integer.valueOf(((GroupInviteDescCellLogic) aLambdaS236S0300000_13.l2).getTextColor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        String uuid;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Message currentMsg = ((InterfaceC576170Mc0) aLambdaS236S0300000_13.l1).getCurrentMsg();
        if (currentMsg != null) {
            uuid = currentMsg.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(it, uuid)) {
            ((SireCellNewStyleWithTextAndIcon) aLambdaS236S0300000_13.l2).LJIJJLI((Message) aLambdaS236S0300000_13.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        String uuid;
        Message currentMsg;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC576170Mc0 interfaceC576170Mc0 = ((TextSireCellNewStyle) aLambdaS236S0300000_13.l2).e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            uuid = currentMsg.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(it, uuid)) {
            ((TextSireCellNewStyle) aLambdaS236S0300000_13.l2).LIZ((RefMsgHint) aLambdaS236S0300000_13.l0, (C1702080uHj) aLambdaS236S0300000_13.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        long jLIZIZ;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            Conversation conversation = (Conversation) aLambdaS236S0300000_13.l1;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS236S0300000_13.l0;
            String uniqueId = iMUser.getUniqueId();
            if (uniqueId == null) {
                uniqueId = "";
            }
            C556920Lm3 c556920Lm3LJFF = ((C556930Lm4) aLambdaS236S0300000_13.l2).LJFF();
            if (c556920Lm3LJFF != null) {
                jLIZIZ = c556920Lm3LJFF.LIZIZ();
            } else {
                jLIZIZ = 0;
            }
            ConversationExtKt.LLJJJJLIIL(conversation, fragmentActivity, iMUser, uniqueId, null, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLIZIZ)), "media_detail_popup", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        C0MQQ setState = (C0MQQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = ((C0LUK) ((C0FDV) aLambdaS236S0300000_13.l0)).LIZ;
        if (str == null) {
            str = "";
        }
        return C0MQQ.LIZ(setState, str, CollectionsKt___CollectionsKt.toMutableList((Collection) ((BasePickerListLogic) aLambdaS236S0300000_13.l2).getUiModelDataList()), ((C0LUK) ((C0FDV) aLambdaS236S0300000_13.l0)).LJ, (DataLoadStatus) aLambdaS236S0300000_13.l1, 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(((Message) aLambdaS236S0300000_13.l0).getConversationId());
        C1738940vFB c1738940vFB = C1738940vFB.LIZ;
        String strLIZIZ = C0MZW.LIZIZ((BaseContent) aLambdaS236S0300000_13.l1, true);
        Context context = ((IMStoryImageFeedViewHolder) aLambdaS236S0300000_13.l2).q.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1738940vFB.LIZ(strLIZIZ, context, (Message) aLambdaS236S0300000_13.l0, sessionInfoLJJIJ, (BaseContent) aLambdaS236S0300000_13.l1, "im_item_play_page", "detail_page_sticker_shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(((Message) aLambdaS236S0300000_13.l0).getConversationId());
        C1738940vFB c1738940vFB = C1738940vFB.LIZ;
        String strLIZIZ = C0MZW.LIZIZ((BaseContent) aLambdaS236S0300000_13.l1, true);
        Context context = ((IMStoryVideoFeedViewHolder) aLambdaS236S0300000_13.l2).q.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1738940vFB.LIZ(strLIZIZ, context, (Message) aLambdaS236S0300000_13.l0, sessionInfoLJJIJ, (BaseContent) aLambdaS236S0300000_13.l1, "im_item_play_page", "detail_page_sticker_shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Function1 function1 = (Function1) aLambdaS236S0300000_13.l2;
            if (function1 != null) {
                function1.invoke((DecorateQrChannel) aLambdaS236S0300000_13.l0);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS236S0300000_13.l1;
            if (function12 != null) {
                function12.invoke((DecorateQrChannel) aLambdaS236S0300000_13.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        MixCollectedUserResponse mixCollectedUserResponse = (MixCollectedUserResponse) obj;
        if (mixCollectedUserResponse.getStatusCode() == 0) {
            ((CompilationCollectedUserFlow) aLambdaS236S0300000_13.l2).x = mixCollectedUserResponse.getCursor();
            ((Function1) aLambdaS236S0300000_13.l1).invoke(mixCollectedUserResponse);
        } else {
            Integer numValueOf = Integer.valueOf(mixCollectedUserResponse.getStatusCode());
            if (numValueOf.intValue() != 0) {
                ((Function1) aLambdaS236S0300000_13.l0).invoke(new ApiServerException(numValueOf.intValue()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        List list = (List) obj;
        if (list == null) {
            Continuation continuation = (Continuation) aLambdaS236S0300000_13.l0;
            List list2 = (List) aLambdaS236S0300000_13.l1;
            AccessibilityCommonToolExtKt.LJ("download raw_r_accessibility.txt file failed");
            Result.m1866constructorimpl(list2);
            continuation.resumeWith(list2);
        } else {
            ((Function1) aLambdaS236S0300000_13.l2).invoke(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        Function0<Unit> function0;
        ((Ref.LongRef) aLambdaS236S0300000_13.l0).element += ((C0LVX) aLambdaS236S0300000_13.l1).LIZIZ((C0LVW) aLambdaS236S0300000_13.l2);
        C0LVX c0lvx = (C0LVX) aLambdaS236S0300000_13.l1;
        C0LVW taskToken = (C0LVW) aLambdaS236S0300000_13.l2;
        synchronized (c0lvx) {
            Intrinsics.checkNotNullParameter(taskToken, "taskToken");
            c0lvx.LIZ.remove(taskToken);
            if (c0lvx.LIZ.isEmpty() && (function0 = c0lvx.LIZIZ) != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        Function0<Unit> function0;
        ((Ref.LongRef) aLambdaS236S0300000_13.l0).element += ((C0LVX) aLambdaS236S0300000_13.l1).LIZIZ((C0LVW) aLambdaS236S0300000_13.l2);
        C0LVX c0lvx = (C0LVX) aLambdaS236S0300000_13.l1;
        C0LVW taskToken = (C0LVW) aLambdaS236S0300000_13.l2;
        synchronized (c0lvx) {
            Intrinsics.checkNotNullParameter(taskToken, "taskToken");
            c0lvx.LIZ.remove(taskToken);
            if (c0lvx.LIZ.isEmpty() && (function0 = c0lvx.LIZIZ) != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(((Activity) aLambdaS236S0300000_13.l0).getString(R.string.__res_0x7f112d78));
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.__res_0x7f060280));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS14S0300000_13((Activity) aLambdaS236S0300000_13.l0, (DuxPopupNotice.Builder) aLambdaS236S0300000_13.l2, (IMomentPublishModel) aLambdaS236S0300000_13.l1, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aLambdaS236S0300000_13.l2).getPopupNoticeDelegate();
        Long lValueOf = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        if (StringUtilKt.isNotNullOrEmpty(((C565760M0t) aLambdaS236S0300000_13.l0).LIZIZ())) {
            SmartRouter.buildRoute(((TextView) aLambdaS236S0300000_13.l1).getContext(), ((C565760M0t) aLambdaS236S0300000_13.l0).LIZIZ()).open();
        }
        C565750M0s c565750M0s = C565750M0s.LIZ;
        C565760M0t c565760M0t = (C565760M0t) aLambdaS236S0300000_13.l0;
        c565750M0s.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c565760M0t != null) {
            lValueOf = Long.valueOf(c565760M0t.LJ());
        }
        eventMapBuilderNewBuilder.appendParam("to_uid", lValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clue_call_evaluation_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.clue.ClueCallEvaluationNotice", "com.ss.android.ugc.aweme.enterprise.clue.ClueCallEvaluationNotice", "mobClickActionButton", "(Lcom/ss/android/ugc/aweme/enterprise/clue/ClueCallEvaluationBean;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        boolean z;
        boolean z2;
        C1709420uTZ setState = (C1709420uTZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (((List) aLambdaS236S0300000_13.l1) != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        boolean zCanShowMultiShare = ((MultiChooseFuncLogic) aLambdaS236S0300000_13.l2).canShowMultiShare();
        boolean zCanShowSingleShare = ((MultiChooseFuncLogic) aLambdaS236S0300000_13.l2).canShowSingleShare();
        if (((Set) aLambdaS236S0300000_13.l0).size() <= C1709910uUM.LIZ(((MultiChooseFuncLogic) aLambdaS236S0300000_13.l2).getSessionInfo())) {
            z2 = true;
        } else {
            z2 = false;
        }
        return C1709420uTZ.LIZ(setState, false, zCanShowSingleShare, zCanShowMultiShare, true, z, z2, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SharedAlbumDataController sharedAlbumDataController = SharedAlbumDataController.LIZ;
        C556930Lm4 c556930Lm4 = (C556930Lm4) aLambdaS236S0300000_13.l2;
        sharedAlbumDataController.getClass();
        SharedAlbumDataController.LJI(c556930Lm4);
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS236S0300000_13.l1).element;
        if (function0 != null) {
            function0.invoke();
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_location", "remove_from_photo_album"));
        mapMutableMapOf.putAll((Map) aLambdaS236S0300000_13.l0);
        C555430Lje.LIZLLL(String.valueOf(((C556930Lm4) aLambdaS236S0300000_13.l2).LIZIZ()), mapMutableMapOf, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        Throwable th = (Throwable) obj;
        ((Uploader) aLambdaS236S0300000_13.l2).monitorBackup(th, (UploadSandboxEnv) aLambdaS236S0300000_13.l0, (UploadMedia) aLambdaS236S0300000_13.l1);
        if (th == null && ((UploadMedia) aLambdaS236S0300000_13.l1).getDeleteOnEnd()) {
            ((Uploader) aLambdaS236S0300000_13.l2).repo.insert(new ToDelAsset(((UploadMedia) aLambdaS236S0300000_13.l1).getAssetId(), ((UploadMedia) aLambdaS236S0300000_13.l1).getPath(), ((UploadMedia) aLambdaS236S0300000_13.l1).getUri()));
        }
        ((Uploader) aLambdaS236S0300000_13.l2).sandboxManager.cleanUploadSandbox((UploadSandboxEnv) aLambdaS236S0300000_13.l0, (UploadMedia) aLambdaS236S0300000_13.l1, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1839270xr0.LIZIZ.LJIIIZ((C556930Lm4) aLambdaS236S0300000_13.l2);
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS236S0300000_13.l1).element;
        if (function0 != null) {
            function0.invoke();
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_location", "download"));
        mapMutableMapOf.putAll((Map) aLambdaS236S0300000_13.l0);
        C555430Lje.LIZLLL(String.valueOf(((C556930Lm4) aLambdaS236S0300000_13.l2).LIZIZ()), mapMutableMapOf, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        String strLJIIIIZZ;
        IMMember iMMember = (IMMember) obj;
        if (iMMember == null) {
            ((ParticipantUserViewHolder) aLambdaS236S0300000_13.l2).i2((C569830MGk) aLambdaS236S0300000_13.l1);
        } else {
            ImFrescoHelper.LIZ(((ParticipantUserViewHolder) aLambdaS236S0300000_13.l2).a, iMMember.getDisplayAvatar(), "ImFrescoHelper.bindAvatar1");
            DuxTextView duxTextView = ((ParticipantUserViewHolder) aLambdaS236S0300000_13.l2).b;
            if (Intrinsics.areEqual(C0FQE.LIZ(), String.valueOf(((C569830MGk) aLambdaS236S0300000_13.l1).LIZLLL.getUid()))) {
                strLJIIIIZZ = "我";
            } else {
                strLJIIIIZZ = C1729700v0H.LJIIIIZZ(iMMember, ((Conversation) aLambdaS236S0300000_13.l0).getConversationId());
            }
            duxTextView.setText(strLJIIIIZZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        String string = FormatExtensionKtKt.getString((Map) aLambdaS236S0300000_13.l2, "enter_from");
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = FormatExtensionKtKt.getString((Map) aLambdaS236S0300000_13.l2, "toast_enter_method");
        if (string2 != null) {
            str = string2;
        }
        C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
        Activity activity = (Activity) aLambdaS236S0300000_13.l0;
        Intrinsics.checkNotNull(activity);
        Bundle bundle = new Bundle();
        Aweme aweme = (Aweme) aLambdaS236S0300000_13.l1;
        bundle.putString("enter_method", str);
        bundle.putString("previous_page", string);
        bundle.putString("from_group_id", aweme.getGroupIdForMob());
        bundle.putString("aid", aweme.getAid());
        bundle.putString("ancestor_enter_method", str);
        c2199921Awd.LJII(activity, bundle, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        C567780M8n groupKey = (C567780M8n) obj;
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Map<Class<? extends InterfaceC567750M8k>, Map<C567780M8n, GroupItemInternal>> map = ((CategoryItemInternal) aLambdaS236S0300000_13.l0).c;
        Class<? extends InterfaceC567750M8k> cls = (Class) aLambdaS236S0300000_13.l1;
        InterfaceC567830M8s interfaceC567830M8s = (InterfaceC567830M8s) aLambdaS236S0300000_13.l2;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object linkedHashMap2 = linkedHashMap.get(cls);
        if (linkedHashMap2 == null) {
            Comparator<C567780M8n> comparator = interfaceC567830M8s.LIZ(cls).getComparator();
            if (comparator == null || (linkedHashMap2 = MapsKt__MapsJVMKt.sortedMapOf(comparator, new Pair[0])) == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            linkedHashMap.put(cls, linkedHashMap2);
        }
        Map map2 = (Map) linkedHashMap2;
        Object groupItemInternal = map2.get(groupKey);
        if (groupItemInternal == null) {
            groupItemInternal = new GroupItemInternal(groupKey.LIZ, groupKey.LIZIZ);
            map2.put(groupKey, groupItemInternal);
        }
        return (GroupItemInternal) groupItemInternal;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        NavigationParams.Builder openDetailFeed = (NavigationParams.Builder) obj;
        Intrinsics.checkNotNullParameter(openDetailFeed, "$this$openDetailFeed");
        List<Aweme> listNl1 = ((C0M1X) aLambdaS236S0300000_13.l2).nl1();
        if (listNl1 == null) {
            listNl1 = CollectionsKt__CollectionsKt.emptyList();
        }
        openDetailFeed.getClass();
        Intrinsics.checkNotNullParameter(listNl1, "<set-?>");
        openDetailFeed.LIZIZ = listNl1;
        openDetailFeed.LIZJ(new ALambdaS486S0200000_13((View) aLambdaS236S0300000_13.l0, (Aweme) aLambdaS236S0300000_13.l1, 22));
        openDetailFeed.LIZ(new ALambdaS897S0100000_13((C0M1X) aLambdaS236S0300000_13.l2, 74));
        openDetailFeed.LIZIZ(new ALambdaS897S0100000_13((Aweme) aLambdaS236S0300000_13.l1, 75));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        List<Aweme> listEmptyList;
        NavigationParams.Builder openDetailFeed = (NavigationParams.Builder) obj;
        Intrinsics.checkNotNullParameter(openDetailFeed, "$this$openDetailFeed");
        C0M1X c0m1x = (C0M1X) aLambdaS236S0300000_13.l1;
        if (c0m1x == null || (listEmptyList = c0m1x.nl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        openDetailFeed.getClass();
        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
        openDetailFeed.LIZIZ = listEmptyList;
        openDetailFeed.LIZJ(new ALambdaS486S0200000_13((View) aLambdaS236S0300000_13.l2, (Aweme) aLambdaS236S0300000_13.l0, 24));
        openDetailFeed.LIZ(new ALambdaS897S0100000_13((C0M1X) aLambdaS236S0300000_13.l1, 99));
        openDetailFeed.LIZIZ(new ALambdaS897S0100000_13((Aweme) aLambdaS236S0300000_13.l0, 100));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) {
        ShareCollectsContent shareCollectsContent;
        CollectsDetailResponse ret = (CollectsDetailResponse) obj;
        Intrinsics.checkNotNullParameter(ret, "ret");
        List<FavoritesFolderInfo> collectsInfo = ret.getCollectsInfo();
        if (collectsInfo != null) {
            List list = (List) aLambdaS236S0300000_13.l1;
            CollectsCardHandler collectsCardHandler = (CollectsCardHandler) aLambdaS236S0300000_13.l2;
            List list2 = (List) aLambdaS236S0300000_13.l0;
            for (FavoritesFolderInfo favoritesFolderInfo : collectsInfo) {
                collectsCardHandler.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    Message message = (Message) obj2;
                    Intrinsics.checkNotNullParameter(message, "<this>");
                    if (message.getMsgType() == 102) {
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                        Intrinsics.checkNotNullExpressionValue(baseContentLIZ, "content(...)");
                        if ((baseContentLIZ instanceof ShareCollectsContent) && (shareCollectsContent = (ShareCollectsContent) baseContentLIZ) != null && Intrinsics.areEqual(shareCollectsContent.getCollectsId(), favoritesFolderInfo.getId())) {
                            arrayList.add(obj2);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C20453114tq(collectsCardHandler, (Message) it.next(), favoritesFolderInfo, true, 0L, 56));
                }
                list.addAll(arrayList2);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS236S0300000_13 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus r6 = (com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus) r6
            java.lang.String r0 = "status"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int[] r1 = X.C0MDY.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r3 = 0
            r4 = 1
            if (r1 == r4) goto L6b
            r0 = 2
            if (r1 == r0) goto L33
            r0 = 3
            if (r1 != r0) goto L30
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r0
            X.0ME3 r0 = r0.LJIILIIL()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments r0 = r0.getArguments()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig r0 = r0.LIZ
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PageStyleConfig r0 = r0.LIZ
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutConfig r0 = r0.LJI
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy r0 = r0.LIZJ
            r0.LIZIZ()
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r0
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r0 = r0.c
            if (r0 == 0) goto L3e
            r0.setRefreshing(r3)
        L3e:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r0
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r1 = r0.q
            if (r1 == 0) goto L53
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r1.b
            if (r0 == 0) goto L69
            boolean r0 = r0.LJJLIIIJLLLLLLLZ
            if (r0 != 0) goto L69
            r0 = 1
        L4f:
            r4 = r4 ^ r0
            r1.doLoadError(r4)
        L53:
            java.lang.Object r2 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r2 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r2
            boolean r0 = r2.f8809t
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L66
            java.lang.String r0 = "HOME"
            r1.p40(r0, r3)
        L66:
            r2.f8809t = r3
            goto L30
        L69:
            r0 = 0
            goto L4f
        L6b:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r0
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r0 = r0.c
            if (r0 == 0) goto L76
            r0.setRefreshing(r3)
        L76:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow r0 = (com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow) r0
            if (r0 == 0) goto Lcf
            androidx.lifecycle.MutableLiveData r0 = r0.ol1()
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r0.getValue()
            X.0Lhw r0 = (X.C554370Lhw) r0
            if (r0 == 0) goto Lcf
            java.util.List<E> r0 = r0.LIZIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r1 = 0
            java.lang.String r3 = "local_refresh"
            if (r0 == 0) goto La3
            java.lang.String r0 = X.C552300Leb.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        La3:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcf
        Lab:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r0
            X.0ME3 r2 = r0.LJIILIIL()
            X.0MDg r1 = new X.0MDg
            r1.<init>(r3, r4)
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher$EventType r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher.EventType.NONE
            r2.M70(r1, r0)
            java.lang.Object r2 = r5.l1
            android.view.View r2 = (android.view.View) r2
            X.0MDX r1 = new X.0MDX
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r0
            r1.<init>()
            t.TimonTransmit.android_view_View_post(r2, r1)
            goto L30
        Lcf:
            java.lang.String r3 = "refresh"
            goto Lab
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS236S0300000_13.invoke$7(kotlin.jvm.internal.ALambdaS236S0300000_13, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS236S0300000_13 r11, java.lang.Object r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS236S0300000_13.invoke$18(kotlin.jvm.internal.ALambdaS236S0300000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS236S0300000_13 aLambdaS236S0300000_13, Object obj) throws NumberFormatException {
        List<C563160Lw7> list;
        List<String> lines = (List) obj;
        Intrinsics.checkNotNullParameter(lines, "lines");
        ((ViewIdReplaceStep) aLambdaS236S0300000_13.l2).getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (String str : lines) {
            if (!StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) str).toString(), "#", false, 2, null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) str).toString(), new String[]{" "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 3) {
                    Object obj2 = listSplit$default.get(0);
                    Object obj3 = listSplit$default.get(1);
                    int i = Integer.parseInt(StringsKt__StringsKt.removePrefix((String) listSplit$default.get(2), (CharSequence) "0x"), 16);
                    if (Intrinsics.areEqual(obj2, "layout")) {
                        map.put(obj3, Integer.valueOf(i));
                    } else if (Intrinsics.areEqual(obj2, "id")) {
                        map2.put(obj3, Integer.valueOf(i));
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layoutIdMap = ");
        sb.append(map);
        sb.append(" , viewIdMap = ");
        sb.append(map2);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        Pair pair = new Pair(map, map2);
        HashMap map3 = (HashMap) pair.getFirst();
        HashMap map4 = (HashMap) pair.getSecond();
        if (!map3.isEmpty() && !map4.isEmpty()) {
            ViewIdReplaceStep viewIdReplaceStep = (ViewIdReplaceStep) aLambdaS236S0300000_13.l2;
            List list2 = (List) aLambdaS236S0300000_13.l1;
            viewIdReplaceStep.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("before replaceViewId = ");
            sb2.append(list2);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    List<C563210LwC> list3 = ((C084R) it.next()).LIZIZ;
                    if (list3 != null) {
                        for (C563210LwC c563210LwC : list3) {
                            C563130Lw4.LIZ(c563210LwC.LIZIZ, map3, map4);
                            C563140Lw5[] c563140Lw5Arr = c563210LwC.LJIIIZ;
                            if (c563140Lw5Arr != null) {
                                for (C563140Lw5 c563140Lw5 : c563140Lw5Arr) {
                                    C563130Lw4.LIZ(c563140Lw5, map3, map4);
                                }
                            }
                            C563180Lw9 c563180Lw9 = c563210LwC.LJIIJ;
                            if (c563180Lw9 != null && (list = c563180Lw9.LIZ) != null) {
                                for (C563160Lw7 c563160Lw7 : list) {
                                    Iterator<T> it2 = c563160Lw7.LIZ.iterator();
                                    while (it2.hasNext()) {
                                        C563140Lw5 c563140Lw52 = ((C563150Lw6) it2.next()).LIZJ;
                                        if (c563140Lw52 != null) {
                                            C563130Lw4.LIZ(c563140Lw52, map3, map4);
                                        }
                                    }
                                    List<C563140Lw5> list4 = c563160Lw7.LIZIZ;
                                    if (list4 != null) {
                                        Iterator<T> it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            C563130Lw4.LIZ((C563140Lw5) it3.next(), map3, map4);
                                        }
                                    }
                                }
                            }
                            C563140Lw5 c563140Lw53 = c563210LwC.LJIIJJI;
                            if (c563140Lw53 != null) {
                                C563130Lw4.LIZ(c563140Lw53, map3, map4);
                            }
                            C563140Lw5 c563140Lw54 = c563210LwC.LJIIL;
                            if (c563140Lw54 != null) {
                                C563130Lw4.LIZ(c563140Lw54, map3, map4);
                            }
                        }
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("after replaceViewId = ");
            sb3.append(list2);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb3));
            Continuation continuation = (Continuation) aLambdaS236S0300000_13.l0;
            List list5 = (List) aLambdaS236S0300000_13.l1;
            Result.m1866constructorimpl(list5);
            continuation.resumeWith(list5);
        } else {
            AccessibilityCommonToolExtKt.LJ("layoutIdMap or viewIdMap is empty");
            Continuation continuation2 = (Continuation) aLambdaS236S0300000_13.l0;
            List list6 = (List) aLambdaS236S0300000_13.l1;
            Result.m1866constructorimpl(list6);
            continuation2.resumeWith(list6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(List list, List<Message> list2, MultiChooseFuncLogic multiChooseFuncLogic, Set<Message> set) {
        super(1);
        this.$t = set;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = multiChooseFuncLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Ref.ObjectRef objectRef, Function1 function1, Ref.ObjectRef objectRef2, int i) {
        super(1);
        this.$t = i;
        this.l1 = objectRef;
        this.l2 = function1;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(List list, List<C20453114tq> list2, CollectsCardHandler collectsCardHandler, List<Message> list3) {
        super(1);
        this.$t = list3;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = collectsCardHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(InterfaceC576170Mc0 interfaceC576170Mc0, SireCellNewStyleWithTextAndIcon sireCellNewStyleWithTextAndIcon, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC576170Mc0;
        this.l2 = sireCellNewStyleWithTextAndIcon;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<UrlModel> objectRef3, GroupInviteAvatarCellLogic groupInviteAvatarCellLogic) {
        super(1);
        this.$t = groupInviteAvatarCellLogic;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.l2 = objectRef3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Message message, BaseContent baseContent, IMStoryImageFeedViewHolder iMStoryImageFeedViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = baseContent;
        this.l2 = iMStoryImageFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS236S0300000_13(Message message, BaseContent baseContent, IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = baseContent;
        this.l2 = iMStoryVideoFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS236S0300000_13(CategoryItemInternal categoryItemInternal, CategoryItemInternal categoryItemInternal2, Class<? extends InterfaceC567750M8k> cls, InterfaceC567830M8s interfaceC567830M8s) {
        super(1);
        this.$t = interfaceC567830M8s;
        this.l0 = categoryItemInternal;
        this.l1 = categoryItemInternal2;
        this.l2 = cls;
    }
}
