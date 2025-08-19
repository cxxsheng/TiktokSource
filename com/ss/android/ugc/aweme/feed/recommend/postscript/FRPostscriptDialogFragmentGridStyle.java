package com.ss.android.ugc.aweme.feed.recommend.postscript;

import X.C03XQ;
import X.C0LS7;
import X.C1212710hYQ;
import X.C1D2D;
import X.C1D2E;
import X.C1D2F;
import X.C1D2K;
import X.C1D2U;
import X.C207520162h;
import X.C2253531D2e;
import X.C2253591D2k;
import X.C2253641D2p;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.android.ugc.aweme.feed.recommend.manager.FamiliarRecommendRequestManager;
import com.ss.android.ugc.aweme.feed.recommend.postscript.repo.FRPostscriptDeleteResponse;
import com.ss.android.ugc.aweme.feed.recommend.postscript.repo.FRPostscriptRepo;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FRPostscriptDialogFragmentGridStyle extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1D2E Companion = new Object() { // from class: X.1D2E
    };
    public Aweme aweme;
    public boolean callCancel;
    public FriendRecommendLabelUserStruct frInfo;
    public C1D2U inputController;
    public C1D2F mobParams;
    public boolean stopped;
    public final Lazy enterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 141));
    public final Lazy tabName$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 144));
    public final Lazy enterMethod$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 142));
    public final Lazy previousPage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 143));
    public final C03XQ listener = new C03XQ("FRPostscriptDialogFragmentGridStyle", new ALambdaS932S0100000_48(this, BuildConfig.VERSION_CODE));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/recommend/postscript/FRPostscriptDialogFragmentGridStyle";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FRPostscriptDialogFragmentGridStyle";
    }

    private final String getEnterMethod() {
        return (String) this.enterMethod$delegate.getValue();
    }

    private final String getTabName() {
        return (String) this.tabName$delegate.getValue();
    }

    public final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue();
    }

    public final String getPreviousPage() {
        return (String) this.previousPage$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AccountProxyService.userService().removeUserChangeListener(this.listener);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        RelationLabelUser relationLabelUser;
        View view;
        super.onStart();
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = this.frInfo;
        if (friendRecommendLabelUserStruct != null) {
            relationLabelUser = friendRecommendLabelUserStruct.user;
        } else {
            relationLabelUser = null;
        }
        if (!C2253591D2k.LIZIZ(relationLabelUser)) {
            dismissAllowingStateLoss();
            return;
        }
        if (this.stopped && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Llq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f12091f);
                    }
                }
            }, 50L);
        }
        this.stopped = false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        if (!this.callCancel) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.postscript.FRPostscriptDialogFragmentGridStyle", "osto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.stopped = true;
        super.onStop();
    }

    public final void openIMPage() {
        FragmentActivity fragmentActivity;
        Aweme aweme = this.aweme;
        if (aweme == null) {
            return;
        }
        Set<String> set = FRPostscriptUtils.LIZ;
        User userLJFF = FRPostscriptUtils.LJFF(this.frInfo);
        if (userLJFF == null) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            FRPostscriptUtils.LJIIIIZZ(fragmentActivity, aweme, userLJFF, getEnterFrom(), getEnterMethod());
        }
    }

    public final void cancelRecommend() {
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        boolean zLJJLIIIJ = c2253641D2p.LJJLIIIJ(this.aweme, getEnterFrom());
        C2253531D2e c2253531D2e = new C2253531D2e();
        c2253531D2e.LIZ = this.aweme;
        c2253531D2e.LIZIZ = getPreviousPage();
        c2253531D2e.LIZJ = "click";
        c2253531D2e.LIZLLL = "view_self_postscript";
        c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
        c2253531D2e.LJFF = getTabName();
        c2253641D2p.LJJIJIIJIL(c2253531D2e);
        FamiliarRecommendRequestManager.LIZ.LIZJ(c2253531D2e);
        dismissAllowingStateLoss();
    }

    public final void deletePostscript() {
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, AppContextManager.INSTANCE.getApplicationContext().getString(R.string.network_unavailable), null, null, 0, false, null, false, 252, null);
            return;
        }
        FamiliarRecommendMobUtils.LJIIJ(this.aweme, this.frInfo, "delete", getPreviousPage(), getTabName(), "postscript_browse_panel");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
        dismissAllowingStateLoss();
    }

    public final void onShow() {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
            GradientDrawable gradientDrawable = new GradientDrawable();
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060121));
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f});
            viewFindViewById.setBackground(gradientDrawable);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.callCancel = true;
        super.onCancel(dialog);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptDialogFragmentGridStyle$deletePostscript$1", f = "FRPostscriptDialogFragmentGridStyle.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptDialogFragmentGridStyle$deletePostscript$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FRPostscriptDialogFragmentGridStyle.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptDialogFragmentGridStyle$deletePostscript$1$1", f = "FRPostscriptDialogFragmentGridStyle.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptDialogFragmentGridStyle$deletePostscript$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes45.dex */
        public static final class C02521 extends SuspendLambda implements Function3<FlowCollector<? super FRPostscriptDeleteResponse>, Throwable, Continuation<? super Unit>, Object> {
            public int label;

            public C02521(Continuation<? super C02521> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super FRPostscriptDeleteResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new C02521(continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String aid;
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
                FRPostscriptRepo fRPostscriptRepo = FRPostscriptRepo.LIZ;
                Aweme aweme = FRPostscriptDialogFragmentGridStyle.this.aweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C0LS7 c0ls7 = new C0LS7(aid, "");
                fRPostscriptRepo.getClass();
                Flow flowM3542catch = FlowKt.m3542catch(FRPostscriptRepo.LIZ(c0ls7), new C02521(null));
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0LQY
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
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
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1D2G
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onShow();
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewAsView;
        ViewGroup viewGroup;
        C1D2D c1d2dLJ;
        String str;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        UrlModel avatarThumb;
        RelationLabelUser relationLabelUser;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS932S0100000_48(this, 122));
        }
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        C1D2D c1d2d = null;
        if (avatarImageView != null) {
            FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 = this.frInfo;
            if (friendRecommendLabelUserStruct2 != null && (relationLabelUser = friendRecommendLabelUserStruct2.user) != null) {
                avatarThumb = relationLabelUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            FrescoHelper.LJIIJJI(avatarThumb, avatarImageView);
            ViewExtensionFunctionsKt.onDebounceClick(500L, avatarImageView, new ALambdaS511S0200000_38(this, avatarImageView, 42));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.time);
        if (textView != null && (friendRecommendLabelUserStruct = this.frInfo) != null) {
            Long lValueOf = Long.valueOf(friendRecommendLabelUserStruct.recommendTime);
            if (lValueOf.longValue() > 0) {
                textView.setText(C207520162h.LJ(lValueOf.longValue() * 1000, textView.getContext()));
            }
        }
        MaterialButton materialButton = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.button);
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJII(this.frInfo)) {
            if (C1212710hYQ.LIZ()) {
                materialButton.setText("删除留言");
                materialButton.setIcon(ContextCompat.getDrawable(materialButton.getContext(), R.drawable.__res_0x7f082e13));
            } else {
                materialButton.setText("取消推荐");
                materialButton.setIcon(null);
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                boolean zLJJLIIIJ = c2253641D2p.LJJLIIIJ(this.aweme, getEnterFrom());
                C2253531D2e c2253531D2e = new C2253531D2e();
                c2253531D2e.LIZ = this.aweme;
                c2253531D2e.LIZIZ = getPreviousPage();
                c2253531D2e.LIZJ = "show";
                c2253531D2e.LIZLLL = "view_self_postscript";
                c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
                c2253531D2e.LJFF = getTabName();
                c2253641D2p.LJJIJIIJIL(c2253531D2e);
            }
        } else {
            materialButton.setText("发私信");
            materialButton.setIcon(ContextCompat.getDrawable(materialButton.getContext(), R.drawable.__res_0x7f082ab2));
        }
        Intrinsics.checkNotNull(materialButton);
        ViewExtensionFunctionsKt.onDebounceClick(500L, materialButton, new ALambdaS932S0100000_48(this, 123));
        Context context = getContext();
        if (context != null && (c1d2dLJ = C1D2K.LIZIZ.LJ(FRPostscriptUtils.LIZIZ(context, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 4), FRPostscriptUtils.LIZJ(context), context)) != null) {
            FriendRecommendLabelUserStruct friendRecommendLabelUserStruct3 = this.frInfo;
            if (friendRecommendLabelUserStruct3 == null || (str = friendRecommendLabelUserStruct3.recommendPostscript) == null) {
                str = "";
            }
            c1d2dLJ.setContent(str);
            c1d2d = c1d2dLJ;
        }
        this.inputController = c1d2d;
        if (c1d2d != null && (viewAsView = c1d2d.asView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_i_res_0x7f0a5fae)) != null) {
            viewGroup.addView(viewAsView, new FrameLayout.LayoutParams(-2, -2, 17));
        }
        AccountProxyService.userService().addUserChangeListener(this.listener);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d10bb, viewGroup, false);
    }
}
