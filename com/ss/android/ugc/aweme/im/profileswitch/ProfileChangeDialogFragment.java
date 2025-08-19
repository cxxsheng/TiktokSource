package com.ss.android.ugc.aweme.im.profileswitch;

import X.C0FF8;
import X.C0X1W;
import X.C393680FOx;
import X.C801500VPl;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes54.dex */
public final class ProfileChangeDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C393680FOx Companion = new C393680FOx();
    public static WeakReference<DuxAlertDialog> currentAlertDialogRef;
    public static ProfileChangeDialogFragment currentDialogFragment;
    public boolean callCallbackOnDismiss;
    public Function2<? super Boolean, ? super Boolean, Unit> callback;
    public boolean callbackCalled;
    public final User currentUser;
    public int fromAppIDInInteger;
    public DoubleBallLoadingDialog loadingDialog;
    public WeakReference<DoubleBallLoadingDialog> loadingDialogRef;
    public String targetSecUIDInStr;
    public String targetUIDInStr = "";

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment", f = "ProfileChangeDialog.kt", i = {0, 0}, l = {292}, m = "quickSwitch", n = {"this", "switchResult"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$quickSwitch$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileChangeDialogFragment.this.quickSwitch(this);
        }
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/profileswitch/ProfileChangeDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileChangeDialogFragment";
    }

    public ProfileChangeDialogFragment() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        this.currentUser = curUser;
        this.callCallbackOnDismiss = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120495);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IMModuleTag iMModuleTag = IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG;
        IMLog2.LJIIJ(iMModuleTag, "onDismiss", null);
        WeakReference<DoubleBallLoadingDialog> weakReference = this.loadingDialogRef;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialogRef");
            weakReference = null;
        }
        C0X1W.LIZ(weakReference.get());
        if (this.callCallbackOnDismiss) {
            IMLog2.LJIIJ(iMModuleTag, "用户点击上方空间关闭面板", null);
            callCallback(false, true);
        }
        currentDialogFragment = null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$onViewCreated$3", f = "ProfileChangeDialog.kt", i = {}, l = {206, 218}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$onViewCreated$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $view;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(View view, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileChangeDialogFragment.this.new AnonymousClass3(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$onViewCreated$3$1", f = "ProfileChangeDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$onViewCreated$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IMUser $targetIMUser;
            public final /* synthetic */ View $view;
            public int label;
            public final /* synthetic */ ProfileChangeDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ProfileChangeDialogFragment profileChangeDialogFragment, View view, IMUser iMUser, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = profileChangeDialogFragment;
                this.$view = view;
                this.$targetIMUser = iMUser;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$view, this.$targetIMUser, continuation);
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
                    ProfileChangeDialogFragment profileChangeDialogFragment = this.this$0;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$view, R.id.mlw);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    UrlModel avatarThumb = this.$targetIMUser.getAvatarThumb();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$view, R.id._2r__res_0x7f0abaed);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    profileChangeDialogFragment.bindAvatarAndNickname((SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, avatarThumb, (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.$targetIMUser.getNickname());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strLJII;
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
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                IMModuleTag iMModuleTag = IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开始获取对端信息. uid: ");
                sb.append(ProfileChangeDialogFragment.this.targetUIDInStr);
                sb.append(" , secUid: ");
                String str = ProfileChangeDialogFragment.this.targetSecUIDInStr;
                String str2 = "null";
                if (str == null) {
                    str = "null";
                }
                sb.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                ProfileChangeDialogFragment profileChangeDialogFragment = ProfileChangeDialogFragment.this;
                if (profileChangeDialogFragment.targetSecUIDInStr == null) {
                    C801500VPl c801500VPlFindSignificanUserInfo = AccountProxyService.userService().findSignificanUserInfo(ProfileChangeDialogFragment.this.targetUIDInStr);
                    if (c801500VPlFindSignificanUserInfo != null) {
                        strLJII = c801500VPlFindSignificanUserInfo.LJII();
                    } else {
                        strLJII = null;
                    }
                    profileChangeDialogFragment.targetSecUIDInStr = strLJII;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("获取secUid: ");
                    String str3 = ProfileChangeDialogFragment.this.targetSecUIDInStr;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    sb2.append(str2);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                }
                C0FF8 c0ff8 = new C0FF8();
                ProfileChangeDialogFragment profileChangeDialogFragment2 = ProfileChangeDialogFragment.this;
                String str4 = profileChangeDialogFragment2.targetUIDInStr;
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = str4;
                userRequestParam.LIZIZ = profileChangeDialogFragment2.targetSecUIDInStr;
                UserRequestParam userRequestParam2 = c0ff8.LIZ;
                userRequestParam2.LJ = "ProfileChangeDialog-onViewCreated-0";
                this.label = 1;
                obj = IMUserRepository.LJIJJLI(userRequestParam2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IMUser iMUser = (IMUser) obj;
            if (iMUser == null) {
                IMLog2.LJIIJ(IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG, "获取对端信息失败", null);
                return Unit.INSTANCE;
            }
            IMLog2.LJIIJ(IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG, "绑定对端头像&昵称", null);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ProfileChangeDialogFragment.this, this.$view, iMUser, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private final void setListener(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cpa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS892S0100000_8(this, 224));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cpc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS892S0100000_8(this, 225));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ct__res_0x7f0a16be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS892S0100000_8(this, 226));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object quickSwitch(kotlin.coroutines.Continuation<? super kotlinx.coroutines.CompletableDeferred<java.lang.Boolean>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment.AnonymousClass1
            if (r0 == 0) goto L7b
            r7 = r9
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$quickSwitch$1 r7 = (com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment.AnonymousClass1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7b
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r3 = 1
            r6 = 0
            if (r0 == 0) goto L48
            if (r0 != r3) goto L8e
            java.lang.Object r4 = r7.L$1
            kotlinx.coroutines.CompletableDeferred r4 = (kotlinx.coroutines.CompletableDeferred) r4
            java.lang.Object r5 = r7.L$0
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment r5 = (com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment) r5
            kotlin.ResultKt.throwOnFailure(r1)
        L2b:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r5.targetUIDInStr
            X.0VPl r3 = r1.findSignificanUserInfo(r0)
            X.0FOw r2 = new X.0FOw
            r2.<init>()
            if (r3 == 0) goto L81
            com.ss.android.ugc.aweme.account.service.ILoginService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            android.content.Context r0 = r5.requireContext()
            r1.LIZIZ(r0, r3, r6, r2)
            return r4
        L48:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CompletableDeferred r4 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r6, r3, r6)
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog> r0 = r8.loadingDialogRef
            if (r0 != 0) goto L59
            java.lang.String r0 = "loadingDialogRef"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r6
        L59:
            java.lang.Object r2 = r0.get()
            com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog r2 = (com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog) r2
            if (r2 == 0) goto L79
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$quickSwitch$2$1 r0 = new com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$quickSwitch$2$1
            r0.<init>(r2, r6)
            r7.L$0 = r8
            r7.L$1 = r4
            r7.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r0 != r5) goto L77
            return r5
        L77:
            r5 = r8
            goto L2b
        L79:
            r5 = r8
            goto L2b
        L7b:
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$quickSwitch$1 r7 = new com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$quickSwitch$1
            r7.<init>(r9)
            goto L12
        L81:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            boolean r0 = r4.complete(r0)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r4
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment.quickSwitch(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void callCallback(boolean z, boolean z2) {
        IMModuleTag iMModuleTag = IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try call callback : ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!this.callbackCalled) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("callback called : ");
            sb2.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            this.callbackCalled = true;
            Function2<? super Boolean, ? super Boolean, Unit> function2 = this.callback;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), Boolean.valueOf(z2));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.loadingDialog = new DoubleBallLoadingDialog(fragmentActivityRequireActivity);
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.loadingDialog;
        if (doubleBallLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
            doubleBallLoadingDialog = null;
        }
        this.loadingDialogRef = new WeakReference<>(doubleBallLoadingDialog);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(0);
            window.setBackgroundDrawable(new ColorDrawable(0));
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundResource(android.R.color.transparent);
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0FRc
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    View viewFindViewById;
                    View view2;
                    Dialog dialog3 = this.a.getDialog();
                    if (dialog3 != null && (viewFindViewById = dialog3.findViewById(R.id.ehu)) != null) {
                        Object parent = viewFindViewById.getParent();
                        if ((parent instanceof CoordinatorLayout) && (view2 = (View) parent) != null) {
                            BottomSheetBehavior.from(viewFindViewById).setState(3);
                            ViewParent parent2 = view2.getParent();
                            if (parent2 != null) {
                                parent2.requestLayout();
                            }
                        }
                    }
                }
            });
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass3(view, null), 2, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ml0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        UrlModel avatarThumb = this.currentUser.getAvatarThumb();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2sa_res_0x7f0abaee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        bindAvatarAndNickname((SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, avatarThumb, (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.currentUser.getNickname());
        setListener(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d1b92, viewGroup);
    }

    public final void bindAvatarAndNickname(SmartAvatarImageView smartAvatarImageView, UrlModel urlModel, DuxTextView duxTextView, String str) {
        if (urlModel != null) {
            ImFrescoHelper.LIZ(smartAvatarImageView, urlModel, "ProfileChangeDialogFragment");
        }
        if (str != null) {
            duxTextView.setText(str);
        }
    }

    public final void init(String str, String str2, int i, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.targetUIDInStr = str;
        this.targetSecUIDInStr = str2;
        this.fromAppIDInInteger = i;
        this.callback = function2;
    }

    private final void bindAvatarAndNickname(SmartAvatarImageView smartAvatarImageView, String str, DuxTextView duxTextView, String str2) {
        if (str != null) {
            ImFrescoHelper.LIZIZ(smartAvatarImageView, str, "ProfileChangeDialogFragment");
        }
        if (str2 != null) {
            duxTextView.setText(str2);
        }
    }
}
