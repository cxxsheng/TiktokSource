package com.ss.android.ugc.aweme.im.share.group;

import X.C0FXG;
import X.C0G0D;
import X.C1723450uqC;
import X.C1737140vCH;
import X.C1838840xqJ;
import X.C1839060xqf;
import X.C1839070xqg;
import X.C1848800y6N;
import X.C1900440zRf;
import X.C20433414qf;
import X.C529220KiT;
import X.C555440Ljf;
import X.InterfaceC1838950xqU;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.action.ShareChainAction;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.group.api.GenGroupNameAndIconResponse;
import com.ss.android.ugc.aweme.im.share.group.api.ShareCreateGroupApi;
import com.ss.android.ugc.aweme.im.share.group.api.ShareCreateGroupApiRepo;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.CoroutineHook;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes31.dex */
public final class CreateGroupShareDialog extends BaseBottomShareDialog {
    public static final C1839060xqf Companion = new Object() { // from class: X.0xqf
    };
    public final ChatEnterParams chatEnterParams;
    public final CreateGroupParams createGroupParams;
    public final Function0<Unit> dismissCaller;
    public Job job;
    public final ShareParams shareParams;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1778;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        initTitleView();
        logGroupWxCommandCopyShow();
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b96), new ACListenerS40S0100000_2(this, 2947));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cdk), new ACListenerS40S0100000_2(this, 2948));
    }

    private final void initTitleView() {
        LifecycleCoroutineScope lifecycleScope;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwnerLIZJ = C0FXG.LIZJ(context);
        Job jobLaunch = null;
        if (lifecycleOwnerLIZJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLIZJ)) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            ConcurrentHashMap<String, CoroutineScope> concurrentHashMap = IMGrowthAsyncExtKt.LIZ;
            EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
            CoroutineStart start = CoroutineStart.DEFAULT;
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            Intrinsics.checkNotNullParameter(start, "start");
            jobLaunch = BuildersKt.launch(lifecycleScope, IMGrowthAsyncExtKt.LJFF("default").plus(coroutineContext), start, anonymousClass1);
        }
        this.job = jobLaunch;
    }

    private final boolean isHost() {
        String uuid;
        Member member;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        CreateGroupParams createGroupParams = this.createGroupParams;
        if (createGroupParams != null) {
            uuid = createGroupParams.getUuid();
        } else {
            uuid = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(uuid);
        if (conversationLJII == null || !conversationLJII.isMember() || (member = conversationLJII.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    private final void logGroupWxCommandCopyShow() {
        String uuid;
        Map<String, String> mobExt;
        String str = C1848800y6N.LIZ;
        CreateGroupParams createGroupParams = this.createGroupParams;
        if (createGroupParams == null || (uuid = createGroupParams.getUuid()) == null) {
            uuid = "";
        }
        boolean zIsHost = isHost();
        CreateGroupParams createGroupParams2 = this.createGroupParams;
        if (createGroupParams2 != null) {
            mobExt = createGroupParams2.getMobExt();
        } else {
            mobExt = null;
        }
        C1848800y6N.LJL("group_wx_command_copy_show", uuid, mobExt, "QR", zIsHost);
    }

    public final void logGroupWxCommandCopyClick() {
        String uuid;
        String str = C1848800y6N.LIZ;
        CreateGroupParams createGroupParams = this.createGroupParams;
        Map<String, String> mobExt = null;
        if (createGroupParams != null) {
            uuid = createGroupParams.getUuid();
        } else {
            uuid = null;
        }
        boolean zIsHost = isHost();
        CreateGroupParams createGroupParams2 = this.createGroupParams;
        if (createGroupParams2 != null) {
            mobExt = createGroupParams2.getMobExt();
        }
        C1848800y6N.LJJJLL("group_wx_command_copy_click", uuid, zIsHost, mobExt, "success", "QR");
    }

    public final void createGroupAndGenerateQrCode() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ActionChain actionChain = new ActionChain(new ALambdaS644S0200000_36(objectRef, (Ref.ObjectRef<String>) this, (CreateGroupShareDialog) 9));
        InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
        String strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f113dc7);
        CreateGroupParams createGroupParams = this.createGroupParams;
        if (createGroupParams != null) {
            createGroupParams.setInviteWeChat(true);
            createGroupParams.addParamsToMobTechnicalExt(MapsKt__MapsKt.hashMapOf(TuplesKt.to("qos_type", "create_group_panel"), TuplesKt.to(UserBox.TYPE, createGroupParams.getUuid()), TuplesKt.to("create_page", "wechat")));
        } else {
            createGroupParams = null;
        }
        actionChain.LIZ(interfaceC1838950xqUCreate.LJIILJJIL(actionChain, this, createGroupParams, null, strLJFF, new ALambdaS945S0100000_8(objectRef, (Ref.ObjectRef<String>) 58)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        actionChain.LIZ(new ShareChainAction(actionChain, context, this.shareParams));
        actionChain.LIZIZ(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initListener();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog$initTitleView$1", f = "CreateGroupShareDialog.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog$initTitleView$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreateGroupShareDialog.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog$initTitleView$1$2", f = "CreateGroupShareDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog$initTitleView$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super GenGroupNameAndIconResponse>, Throwable, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ CreateGroupShareDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(CreateGroupShareDialog createGroupShareDialog, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = createGroupShareDialog;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super GenGroupNameAndIconResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.L$0;
                    this.this$0.setTitleContent(null, null);
                    IMModuleTag iMModuleTag = IMModuleTag.CREATE_GROUP_SHARE_QR_CODE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchShareCreateGroupInfo error: ");
                    sb.append(obj2);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flow = FlowKt.flow(new C02881(CreateGroupShareDialog.this, null));
                C529220KiT c529220KiT = new CoroutineDispatcher() { // from class: X.0KiT
                    public final CoroutineDispatcher a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();

                    @Override // kotlinx.coroutines.CoroutineDispatcher
                    /* renamed from: dispatch */
                    public final void mo3551dispatch(CoroutineContext context, Runnable block) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(block, "block");
                        CoroutineHook.dispatch(this.a, context, block);
                    }
                };
                Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(flow, new CoroutineDispatcher() { // from class: X.0KiT
                    public final CoroutineDispatcher a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();

                    @Override // kotlinx.coroutines.CoroutineDispatcher
                    /* renamed from: dispatch */
                    public final void mo3551dispatch(CoroutineContext context, Runnable block) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(block, "block");
                        CoroutineHook.dispatch(this.a, context, block);
                    }
                }), new AnonymousClass2(CreateGroupShareDialog.this, null));
                final CreateGroupShareDialog createGroupShareDialog = CreateGroupShareDialog.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0KiR
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        GenGroupNameAndIconResponse genGroupNameAndIconResponse = (GenGroupNameAndIconResponse) obj2;
                        if (genGroupNameAndIconResponse != null && genGroupNameAndIconResponse.status_code == 0) {
                            createGroupShareDialog.setTitleContent(genGroupNameAndIconResponse.LJJLIIIJLJLI(), genGroupNameAndIconResponse.LJJLIIIJLLLLLLLZ());
                            return Unit.INSTANCE;
                        }
                        createGroupShareDialog.setTitleContent(null, null);
                        IMLog2.LIZJ(IMModuleTag.CREATE_GROUP_SHARE_QR_CODE, "fetchShareCreateGroupInfo is null");
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog$initTitleView$1$1", f = "CreateGroupShareDialog.kt", i = {}, l = {93, 93}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog$initTitleView$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02881 extends SuspendLambda implements Function2<FlowCollector<? super GenGroupNameAndIconResponse>, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ CreateGroupShareDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02881(CreateGroupShareDialog createGroupShareDialog, Continuation<? super C02881> continuation) {
                super(2, continuation);
                this.this$0 = createGroupShareDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02881 c02881 = new C02881(this.this$0, continuation);
                c02881.L$0 = obj;
                return c02881;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super GenGroupNameAndIconResponse> flowCollector, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0KiU] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FlowCollector flowCollector;
                ArrayList arrayList;
                List<String> memberList;
                long jLongValue;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    flowCollector = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    flowCollector = (FlowCollector) this.L$0;
                    Lazy lazy = ShareCreateGroupApiRepo.LIZ;
                    ShareCreateGroupApi shareCreateGroupApi = (ShareCreateGroupApi) ShareCreateGroupApiRepo.LIZ.getValue();
                    CreateGroupParams createGroupParams = this.this$0.createGroupParams;
                    long jLongValue2 = 0;
                    if (createGroupParams != null && (memberList = createGroupParams.getMemberList()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(memberList, 10));
                        Iterator<T> it = memberList.iterator();
                        while (it.hasNext()) {
                            Long lSafeToLong = ExtKt.safeToLong((String) it.next());
                            if (lSafeToLong != null) {
                                jLongValue = lSafeToLong.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList.add(Boxing.boxLong(jLongValue));
                        }
                    } else {
                        arrayList = null;
                    }
                    final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C0G0D.LIZ(arrayList));
                    Long lSafeToLong2 = ExtKt.safeToLong(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                    if (lSafeToLong2 != null) {
                        jLongValue2 = lSafeToLong2.longValue();
                    }
                    mutableList.add(Boxing.boxLong(jLongValue2));
                    final String str = ProfileManager.VERSION;
                    ?? r1 = new Object(str, mutableList) { // from class: X.0KiU

                        @SerializedName("group_category")
                        public final String LIZ;

                        @SerializedName("user_ids")
                        public final List<Long> LIZIZ;

                        {
                            Intrinsics.checkNotNullParameter(str, "groupCategory");
                            this.LIZ = str;
                            this.LIZIZ = mutableList;
                        }
                    };
                    this.L$0 = flowCollector;
                    this.label = 1;
                    obj = shareCreateGroupApi.fetchShareCreateGroupInfo(r1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.L$0 = null;
                this.label = 2;
                if (flowCollector.emit(obj, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void showCreateGroupShareQrCodeDialog(String str) {
        List<String> memberList;
        SharePackage sharePackage;
        Aweme aweme;
        SharePackage sharePackage2;
        Bundle extras;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("group");
        builder.LIZIZ = str;
        ShareParams shareParams = this.shareParams;
        if (shareParams != null && (sharePackage2 = shareParams.c) != null && (extras = sharePackage2.getExtras()) != null) {
            builder.LJIIJ.putAll(extras);
        }
        ChatEnterParams chatEnterParams = this.chatEnterParams;
        if (chatEnterParams != null) {
            builder.LIZIZ("enter_relation_params", chatEnterParams);
        }
        ShareParams shareParams2 = this.shareParams;
        if (shareParams2 != null && (sharePackage = shareParams2.c) != null) {
            if (!(sharePackage instanceof AwemeSharePackage)) {
                sharePackage = null;
            }
            AwemeSharePackage awemeSharePackage = (AwemeSharePackage) sharePackage;
            if (awemeSharePackage != null && (aweme = awemeSharePackage.a) != null) {
                builder.LIZIZ("aweme_id", aweme);
            }
        }
        CreateGroupParams createGroupParams = this.createGroupParams;
        if (createGroupParams != null && (memberList = createGroupParams.getMemberList()) != null) {
            builder.LJIIJ.putStringArrayList("group_members", new ArrayList<>(memberList));
        }
        SharePackage sharePackage3 = new SharePackage(builder);
        C1839070xqg c1839070xqg = CreateGroupShareQrCodeDialog.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Function0<Unit> function0 = this.dismissCaller;
        c1839070xqg.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CreateGroupShareQrCodeDialog(context, sharePackage3, function0));
    }

    public final void setTitleContent(String str, String str2) {
        TextView textView;
        SharePackage sharePackage;
        String strLJFF;
        TextView textView2;
        SimpleDraweeView simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View bottomSheetView = getBottomSheetView();
        if (bottomSheetView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView, R.id._0od_res_0x7f0aada9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View bottomSheetView2 = getBottomSheetView();
        if (bottomSheetView2 != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView2, R.id._0my_res_0x7f0aad6e)) != null) {
            if (str != null) {
                C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                c555440Ljf.LIZ("cause_CreateGroupShareDialog");
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = str;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            } else {
                simpleDraweeView.setImageResource(R.drawable.im_ic_create_group_share_panel_avatar_default);
            }
        }
        View bottomSheetView3 = getBottomSheetView();
        if (bottomSheetView3 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView3, R.id._0pr_res_0x7f0aaddf)) != null) {
            if (str2 != null) {
                textView2.setText(str2);
            } else {
                textView2.setText(C1900440zRf.LJI(R.string.__res_0x7f113dd6, PlatformAbility.LIZIZ.getAccount().getCurUser().getNickname()));
            }
        }
        View bottomSheetView4 = getBottomSheetView();
        if (bottomSheetView4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView4, R.id._0ob_res_0x7f0aada7)) != null) {
            IShareAbility share = PlatformAbility.LIZIZ.getShare();
            ShareParams shareParams = this.shareParams;
            if (shareParams != null) {
                sharePackage = shareParams.c;
            } else {
                sharePackage = null;
            }
            if (C1737140vCH.LIZ(share.extractAwemeFromSharePackage(sharePackage))) {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f113dd4);
            } else {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f113dd5);
            }
            textView.setText(strLJFF);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateGroupShareDialog(Context context, ShareParams shareParams, CreateGroupParams createGroupParams, ChatEnterParams chatEnterParams, Function0<Unit> function0) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shareParams = shareParams;
        this.createGroupParams = createGroupParams;
        this.chatEnterParams = chatEnterParams;
        this.dismissCaller = function0;
    }
}
