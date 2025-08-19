package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment;

import X.C0LU6;
import X.C0LUG;
import X.C0MQE;
import X.C0MR6;
import X.C0MR9;
import X.C1056600dUd;
import X.C1749830vWk;
import X.C1833540xhl;
import X.C1837960xot;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841570xui;
import X.C1841760xv1;
import X.C1841790xv4;
import X.C1841830xv8;
import X.C1842060xvV;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C572400MQh;
import X.C572480MQp;
import X.InterfaceC1841320xuJ;
import X.InterfaceC572490MQq;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.api.SelfFansGroup;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.api.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatPanelLauncher;
import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import com.ss.android.ugc.aweme.im.picker.params.TitleLeftRenderState;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS491S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes31.dex */
public final class CommentGroupChatPanelLauncher extends C1841170xu4 {
    public final Context d;
    public final C1833540xhl e;
    public final CommentSelectPublicGroupOtherGroupItemView f;
    public final int g;
    public final C1056600dUd h;
    public final Function0<Unit> i;
    public final Function0<Unit> j;
    public final SharedFlow<String> k;

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        return null;
    }

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final InterfaceC1841320xuJ LJIIJ() {
        return new InterfaceC1841320xuJ() { // from class: X.0xuI
            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1101400eet LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final C0MQ5 LJ() {
                return null;
            }

            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1841800xv5 LIZJ() {
                final CommentGroupChatPanelLauncher commentGroupChatPanelLauncher = this.LIZ;
                return new InterfaceC1841800xv5() { // from class: X.0xrg
                    @Override // X.InterfaceC1841800xv5
                    public final void onDismiss(DialogInterface dialog) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        commentGroupChatPanelLauncher.j.invoke();
                        InterfaceC1839630xra interfaceC1839630xra = commentGroupChatPanelLauncher.h.LJ;
                        if (interfaceC1839630xra != null) {
                            interfaceC1839630xra.LIZJ();
                        }
                    }

                    @Override // X.InterfaceC1841800xv5
                    public final void onShow(DialogInterface dialog) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        commentGroupChatPanelLauncher.i.invoke();
                        InterfaceC1839630xra interfaceC1839630xra = commentGroupChatPanelLauncher.h.LJ;
                        if (interfaceC1839630xra != null) {
                            interfaceC1839630xra.LIZ(dialog);
                        }
                    }
                };
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJFF(List<C1842120xvb> selectedDataList) {
                Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJII(InterfaceC1838040xp1 pickerContext) {
                Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
            }
        };
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        final ALambdaS973S0100000_36 aLambdaS973S0100000_36 = new ALambdaS973S0100000_36(this, 11);
        return new C1749830vWk(aLambdaS973S0100000_36) { // from class: X.0vWl
            public final Function2<Context, IMConversation, Unit> LJ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS973S0100000_36, "onCellClick");
                this.LJ = aLambdaS973S0100000_36;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0MR9
            public final void LJIIJ(View view, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(model, "model");
                Function2<Context, IMConversation, Unit> function2 = this.LJ;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Object obj = model.LIZJ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                function2.invoke(context, obj);
            }
        };
    }

    @Override // X.C1841170xu4
    public final C1841830xv8 LJIJJLI() {
        C1841830xv8 c1841830xv8 = new C1841830xv8(true);
        c1841830xv8.LIZ = false;
        return c1841830xv8;
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZ = new ALambdaS973S0100000_36(this, 12);
        c572480MQp.LIZJ = new ALambdaS920S0100000_36(this, 177);
        c1841790xv4.LIZ = c572480MQp;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = true;
        c0mr6.LIZIZ = this.f;
        c0mr6.LIZJ = -2;
        c0mr6.LIZLLL = new ALambdaS920S0100000_36(this, 178);
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.C1841170xu4
    public final C1841760xv1 LJIIL() {
        PickerTheme pickerTheme;
        C1841760xv1 c1841760xv1 = new C1841760xv1();
        C1056600dUd c1056600dUd = this.h;
        String str = c1056600dUd.LIZ;
        if (c1056600dUd.LIZJ) {
            pickerTheme = PickerTheme.LIGHT;
        } else {
            pickerTheme = PickerTheme.AUTO;
        }
        c1841760xv1.LIZ = CollectionsKt__CollectionsJVMKt.listOf(new C1837960xot(str, pickerTheme));
        c1841760xv1.LIZIZ = true;
        return c1841760xv1;
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        return new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new C0LU6<IMContact>() { // from class: X.0xlt
            @Override // X.C0LU6
            public final void onInit() {
            }

            @Override // X.C0LU6
            public final void onRelease() {
            }

            @Override // X.C0LU6
            public final Unit LIZIZ() {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Unit LIZJ() {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Object LIZLLL(List list, Continuation continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LU6
            public final Object LJ(String str, List<? extends IMContact> list, Continuation<? super C0LUF<IMContact>> continuation) throws Exception {
                C0MQB.LIZIZ();
                throw null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
            @Override // X.C0LU6
            public final Object LJFF(int i, long j, Continuation continuation) throws ExecutionException, InterruptedException {
                Integer numBoxInt;
                String str;
                Integer numBoxInt2;
                Long nextCursor;
                Boolean hasMore;
                ?? EmptyList;
                Long lLIZIZ;
                String strLIZLLL;
                String strLIZJ;
                int iIntValue;
                String strLIZ;
                String string;
                String strLIZ2;
                Integer numLJ;
                List<SelfFansGroup> groupList;
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                CreatorFansGroupApi.LIZ.getClass();
                CreatorFansGroupApi value = CreatorFansGroupApi.Companion.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                SelfFansGroupResponse selfFansGroupResponse = value.getSelfFansGroup(Boxing.boxLong(j), "MyPublicGroupDataSource", null, null, null, Boxing.boxInt(2)).get();
                IMModuleTag iMModuleTag = IMModuleTag.COMMENT_GROUP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOriginPageList getSelfFansGroup rsp statusCode:");
                if (selfFansGroupResponse != null) {
                    numBoxInt = Boxing.boxInt(selfFansGroupResponse.status_code);
                } else {
                    numBoxInt = null;
                }
                sb.append(numBoxInt);
                sb.append(", statusMsg:");
                if (selfFansGroupResponse != null) {
                    str = selfFansGroupResponse.status_msg;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(", groupListSize:");
                if (selfFansGroupResponse != null && (groupList = selfFansGroupResponse.getGroupList()) != null) {
                    numBoxInt2 = Boxing.boxInt(groupList.size());
                } else {
                    numBoxInt2 = null;
                }
                sb.append(numBoxInt2);
                sb.append(", nextCursor:");
                if (selfFansGroupResponse != null) {
                    nextCursor = selfFansGroupResponse.getNextCursor();
                } else {
                    nextCursor = null;
                }
                sb.append(nextCursor);
                sb.append(", hasMore:");
                if (selfFansGroupResponse != null) {
                    hasMore = selfFansGroupResponse.getHasMore();
                } else {
                    hasMore = null;
                }
                sb.append(hasMore);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                long jLongValue = 0;
                boolean zBooleanValue = false;
                if (selfFansGroupResponse != null) {
                    List<SelfFansGroup> groupList2 = selfFansGroupResponse.getGroupList();
                    if (groupList2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : groupList2) {
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        }
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            SelfFansGroup selfFansGroup = (SelfFansGroup) it.next();
                            IMConversation iMConversation = new IMConversation();
                            if (selfFansGroup != null) {
                                lLIZIZ = selfFansGroup.LIZIZ();
                            } else {
                                lLIZIZ = null;
                            }
                            iMConversation.setConversationId(String.valueOf(lLIZIZ));
                            iMConversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                            if (selfFansGroup != null) {
                                strLIZLLL = selfFansGroup.LIZLLL();
                            } else {
                                strLIZLLL = null;
                            }
                            iMConversation.setConversationName(strLIZLLL);
                            UrlModel urlModel = new UrlModel();
                            String[] strArr = new String[1];
                            if (selfFansGroup != null) {
                                strLIZJ = selfFansGroup.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            strArr[0] = strLIZJ;
                            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strArr));
                            iMConversation.setConversationAvatar(urlModel);
                            if (selfFansGroup != null && (numLJ = selfFansGroup.LJ()) != null) {
                                iIntValue = numLJ.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            iMConversation.setConversationMemberCount(iIntValue);
                            if (selfFansGroup != null) {
                                strLIZ = selfFansGroup.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            if (!TextUtils.isEmpty(strLIZ)) {
                                Context contextLIZJ = C1740710vI2.LIZJ();
                                Object[] objArr = new Object[1];
                                if (selfFansGroup != null) {
                                    strLIZ2 = selfFansGroup.LIZ();
                                } else {
                                    strLIZ2 = null;
                                }
                                objArr[0] = strLIZ2;
                                string = contextLIZJ.getString(R.string.__res_0x7f114696, objArr);
                            } else {
                                string = "";
                            }
                            iMConversation.setGroupLimitDetail(string);
                            EmptyList.add(iMConversation);
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Boolean hasMore2 = selfFansGroupResponse.getHasMore();
                    if (hasMore2 != null) {
                        zBooleanValue = hasMore2.booleanValue();
                    }
                    Long nextCursor2 = selfFansGroupResponse.getNextCursor();
                    if (nextCursor2 != null) {
                        jLongValue = nextCursor2.longValue();
                    }
                    C0LUA c0lua = new C0LUA(EmptyList, zBooleanValue, jLongValue);
                    Result.m1866constructorimpl(c0lua);
                    safeContinuation.resumeWith(c0lua);
                } else {
                    C0LUA c0lua2 = new C0LUA(CollectionsKt__CollectionsKt.emptyList(), false, 0L);
                    Result.m1866constructorimpl(c0lua2);
                    safeContinuation.resumeWith(c0lua2);
                }
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return orThrow;
            }

            @Override // X.C0LU6
            public final Object LIZ(int i, String str, long j, Continuation continuation) throws Exception {
                C0MQB.LIZ();
                throw null;
            }
        }, null, null, new C1842060xvV(false, true, (Function3) AFLambdaS491S0000000_36.get$arr$(0), (Function1) null, 24), 0, 0, 118)), null, null, 12)), null, 14);
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        Context contextLIZ;
        PickerTheme pickerTheme;
        if (this.h.LIZJ) {
            contextLIZ = ThemeHelperKt.LIZ(this.d);
        } else {
            contextLIZ = this.d;
        }
        if (this.h.LIZJ) {
            pickerTheme = PickerTheme.LIGHT;
        } else {
            pickerTheme = PickerTheme.AUTO;
        }
        return new C1841250xuC(pickerTheme, Integer.valueOf(this.g), new C1841570xui(contextLIZ.getDrawable(R.drawable.im_bg_comment_group_panel), null, 14), null, 950);
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        TitleLeftRenderState titleLeftRenderState = TitleLeftRenderState.LEFT_EMPTY;
        C1841570xui c1841570xui = new C1841570xui(null, null, 15);
        c1841570xui.LIZ = ContextCompat.getDrawable(this.d, R.color.transparent);
        return new C1843620xy1("选择公开群", new InterfaceC572490MQq() { // from class: X.0xr2
            public final MutableStateFlow LIZ = StateFlowKt.MutableStateFlow(new C1839300xr3());

            @Override // X.InterfaceC572490MQq
            public final MutableStateFlow getStyle() {
                return this.LIZ;
            }

            @Override // X.InterfaceC572490MQq
            public final void LIZ(InterfaceC1838040xp1 interfaceC1838040xp1, List<C1842120xvb> selectedList) {
                InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
                Dialog dialog;
                Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
                    C1451405fR.LIZIZ(dialog);
                }
            }
        }, c1841570xui, titleLeftRenderState, 448);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatPanelLauncher$onCreate$1", f = "CommentGroupChatPanelLauncher.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatPanelLauncher$onCreate$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommentGroupChatPanelLauncher.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final CommentGroupChatPanelLauncher commentGroupChatPanelLauncher = CommentGroupChatPanelLauncher.this;
                SharedFlow<String> sharedFlow = commentGroupChatPanelLauncher.k;
                if (sharedFlow != null) {
                    FlowCollector<? super String> flowCollector = new FlowCollector() { // from class: X.0LkQ
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            InterfaceC555920LkR interfaceC555920LkRLIZ;
                            InterfaceC1838040xp1 interfaceC1838040xp1 = commentGroupChatPanelLauncher.b;
                            if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
                                interfaceC555920LkRLIZ.forceRefresh();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public CommentGroupChatPanelLauncher(FragmentActivity context, C1833540xhl emptyView, CommentSelectPublicGroupOtherGroupItemView moreOtherGroupView, int i, C1056600dUd p, Function0 showCallback, Function0 dismissCallback, MutableSharedFlow mutableSharedFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(emptyView, "emptyView");
        Intrinsics.checkNotNullParameter(moreOtherGroupView, "moreOtherGroupView");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        this.d = context;
        this.e = emptyView;
        this.f = moreOtherGroupView;
        this.g = i;
        this.h = p;
        this.i = showCallback;
        this.j = dismissCallback;
        this.k = mutableSharedFlow;
    }
}
