package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog;

import X.C1748690vUu;
import X.C1866710yZG;
import X.C2198808ch;
import X.C2326108xE;
import X.C2326408xH;
import X.C559630LqQ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net.WechatWorkApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExConstraintLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class WechatWorkMasterListDialogFragment extends ImHintDialogFragment {
    public static final C2326108xE Companion = new C2326108xE();
    public C2198808ch adapter;
    public ExConstraintLayout containerView;
    public RecyclerView contentRV;
    public String extString;
    public List<WechatCALink> list;
    public String source;
    public String toSecUid;

    @JvmStatic
    public static final void showDialog(String str, String str2, List<WechatCALink> list, String str3) {
        Companion.getClass();
        C2326108xE.LIZ(str, str2, list, str3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/b2c/wechat/dialog/WechatWorkMasterListDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WechatWorkMasterListDialogFragment";
    }

    public final String getExtString() {
        return this.extString;
    }

    public final List<WechatCALink> getList() {
        return this.list;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getToSecUid() {
        return this.toSecUid;
    }

    private final void limitHeight() {
        ViewTreeObserver viewTreeObserver;
        RecyclerView recyclerView = this.contentRV;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08cj
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int height;
                    RecyclerView recyclerView2 = this.a.contentRV;
                    if (recyclerView2 != null && (height = recyclerView2.getHeight()) > 0) {
                        int screenHeight = (int) ((UIUtils.getScreenHeight(this.a.getContext()) * 0.6f) - UExKt.dp(96));
                        if (height > screenHeight) {
                            if (recyclerView2 != null) {
                                ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.height = screenHeight;
                                }
                                recyclerView2.requestLayout();
                            } else {
                                return;
                            }
                        } else if (recyclerView2 == null) {
                            return;
                        }
                        ViewTreeObserver viewTreeObserver2 = recyclerView2.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        C1866710yZG.LJFF("action_bar_wechat_send_list_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", getEnterFrom())));
    }

    public final String getEnterFrom() {
        String str = this.source;
        if (Intrinsics.areEqual(str, "0")) {
            return "acb";
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return "notice";
        }
        return "";
    }

    private final void adjustNavigationBarColor() {
        Window window;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(window.getContext(), R.color.__res_0x7f060004);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(window.getContext(), R.color.__res_0x7f060123);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
    }

    private final void bindData() {
        RecyclerView recyclerView = this.contentRV;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        C2198808ch c2198808ch = new C2198808ch(this.list, new ALambdaS941S0100000_4(this, 57));
        RecyclerView recyclerView2 = this.contentRV;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c2198808ch);
        }
        this.adapter = c2198808ch;
        RecyclerView recyclerView3 = this.contentRV;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08k3
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.top = (int) UExKt.dp(8);
                        return;
                    }
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition != itemCount - 1) {
                        return;
                    }
                    outRect.bottom = (int) UExKt.dp(8);
                }
            });
        }
        RecyclerView recyclerView4 = this.contentRV;
        if (recyclerView4 != null) {
            TimonTransmit.android_view_View_post(recyclerView4, new Runnable() { // from class: X.08ci
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2198808ch c2198808ch2 = this.a.adapter;
                    if (c2198808ch2 != null) {
                        c2198808ch2.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    public final void setExtString(String str) {
        this.extString = str;
    }

    public final void setList(List<WechatCALink> list) {
        this.list = list;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setToSecUid(String str) {
        this.toSecUid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        C1866710yZG.LJFF("action_bar_wechat_send_list_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", getEnterFrom())));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment$sendInviteCard$1", f = "WechatWorkMasterListDialogFragment.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment$sendInviteCard$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $callback;
        public final /* synthetic */ WechatCALink $wechatLink;
        public int label;
        public final /* synthetic */ WechatWorkMasterListDialogFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WechatCALink wechatCALink, WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$wechatLink = wechatCALink;
            this.this$0 = wechatWorkMasterListDialogFragment;
            this.$callback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$wechatLink, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment$sendInviteCard$1$1", f = "WechatWorkMasterListDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment$sendInviteCard$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function0<Unit> $callback;
            public final /* synthetic */ BaseResponse $response;
            public int label;
            public final /* synthetic */ WechatWorkMasterListDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02681(BaseResponse baseResponse, WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment, Function0<Unit> function0, Continuation<? super C02681> continuation) {
                super(2, continuation);
                this.$response = baseResponse;
                this.this$0 = wechatWorkMasterListDialogFragment;
                this.$callback = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02681(this.$response, this.this$0, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Context context;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (C1748690vUu.LIZ(this.$response.status_msg) && (context = this.this$0.getContext()) != null) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, this.$response.status_msg, null, null, 0, false, null, false, 252, null);
                    }
                    this.$callback.invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment$sendInviteCard$1$2", f = "WechatWorkMasterListDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment$sendInviteCard$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Exception $e;
            public int label;
            public final /* synthetic */ WechatWorkMasterListDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment, Exception exc, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = wechatWorkMasterListDialogFragment;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context context = this.this$0.getContext();
                    if (context != null) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, ((ApiServerException) this.$e).getErrorMsg(), null, null, 0, false, null, false, 252, null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    WechatWorkApi.LIZ.getClass();
                    WechatWorkApi value = WechatWorkApi.Companion.LIZIZ.getValue();
                    String wechatId = this.$wechatLink.getWechatId();
                    if (wechatId == null) {
                        wechatId = "";
                    }
                    C2326408xH c2326408xH = new C2326408xH(wechatId, this.this$0.getToSecUid(), this.this$0.getExtString());
                    this.label = 1;
                    obj = value.sendWechatCard(c2326408xH, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse.status_code != 0) {
                    IMModuleTag iMModuleTag = IMModuleTag.WECHAT_WORK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendInviteCard error ");
                    sb.append(baseResponse);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C02681(baseResponse, this.this$0, this.$callback, null), 3, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.wechat.di.WechatWorkMasterListDialogFragment$sendInviteCard$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                if (!(e instanceof ApiServerException) || !C1748690vUu.LIZ(((ApiServerException) e).getErrorMsg())) {
                    C559630LqQ.LJI(e, false, false, 14);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(this.this$0, e, null), 3, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void sendInviteCard(WechatCALink wechatCALink, Function0<Unit> function0) {
        if (wechatCALink == null) {
            IMLog2.LJIIJ(IMModuleTag.WECHAT_WORK, "WechatWorkMasterListDialog sendInviteCard wechatLink empty", null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(wechatCALink, this, function0, null), 3, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        bindData();
        limitHeight();
        adjustNavigationBarColor();
        C1866710yZG.LJFF("action_bar_wechat_send_list_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", getEnterFrom())));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b74, viewGroup, false);
        this.containerView = (ExConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_view);
        this.contentRV = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e5m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
