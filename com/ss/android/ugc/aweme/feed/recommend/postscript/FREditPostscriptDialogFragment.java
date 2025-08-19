package com.ss.android.ugc.aweme.feed.recommend.postscript;

import X.C0LS7;
import X.C1212730hYS;
import X.C1883100yzh;
import X.C1D2F;
import X.C967230bAU;
import X.InterfaceC1180430giM;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186150gra;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment;
import com.ss.android.ugc.aweme.feed.recommend.postscript.repo.FRPostscriptRepo;
import com.ss.android.ugc.aweme.feed.recommend.postscript.repo.FRPostscriptSubmitResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class FREditPostscriptDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1212730hYS Companion = new Object() { // from class: X.0hYS
    };
    public static final Map<String, String> draftCache = new LinkedHashMap();
    public Aweme aweme;
    public boolean callCancel;
    public boolean dismissBySubmit;
    public PopupWindow fakePopupWindow;
    public EditText input;
    public ValueAnimator keyboardOpenAnimator;
    public C1D2F mobParams;
    public boolean stopped;
    public View submit;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/recommend/postscript/FREditPostscriptDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FREditPostscriptDialogFragment";
    }

    public int layoutId() {
        return R.layout.__res_0x7f0d10ba;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final C1D2F getMobParams() {
        return this.mobParams;
    }

    public final View getSubmit() {
        return this.submit;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hYS] */
    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0hYN
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FREditPostscriptDialogFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 3 || i == 5) {
                        FREditPostscriptDialogFragment.Companion.getClass();
                        FREditPostscriptDialogFragment.draftCache.clear();
                    }
                }
            }
        });
    }

    public String getPostscriptText() {
        Editable text;
        String string;
        String string2;
        EditText editText = this.input;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null || (string2 = StringsKt__StringsKt.trim((CharSequence) string).toString()) == null) {
            return "";
        }
        return string2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        if (this.stopped && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Llp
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

    public void initKeyboardListener() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46)) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = new ViewTreeObserverOnGlobalLayoutListenerC1186150gra(contextRequireContext, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.h = new InterfaceC1180430giM() { // from class: X.0gwp
                @Override // X.InterfaceC1180430giM
                public final void onClosed() {
                    ValueAnimator valueAnimator = this.LIZ.keyboardOpenAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    this.LIZ.dismissAllowingStateLoss();
                }

                @Override // X.InterfaceC1180430giM
                public final void onOpened(int i) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View view2 = this.LIZ.getView();
                    if (view2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.space);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    }
                    FREditPostscriptDialogFragment fREditPostscriptDialogFragment = this.LIZ;
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
                    valueAnimatorOfInt.setDuration(50L);
                    valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 153));
                    fREditPostscriptDialogFragment.keyboardOpenAnimator = valueAnimatorOfInt;
                    ValueAnimator valueAnimator = this.LIZ.keyboardOpenAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            };
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZIZ();
            this.fakePopupWindow = viewTreeObserverOnGlobalLayoutListenerC1186150gra;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.postscript.FREditPostscriptDialogFragment", "osto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.stopped = true;
        super.onStop();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onShow() {
        /*
            r6 = this;
            android.app.Dialog r1 = r6.getDialog()
            r5 = 0
            if (r1 == 0) goto L6d
            r0 = 2131370403(0x7f0a21a3, float:1.8360812E38)
            android.view.View r4 = r1.findViewById(r0)
            if (r4 == 0) goto L6e
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
        L14:
            boolean r0 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L6a
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r3
            if (r3 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.recommend.postscript.UntouchableBottomSheetBehavior r2 = new com.ss.android.ugc.aweme.feed.recommend.postscript.UntouchableBottomSheetBehavior
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1, r5)
            r3.setBehavior(r2)
        L2d:
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = com.google.android.material.bottomsheet.BottomSheetBehavior.from(r4)
            java.lang.String r0 = "from(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r4.getHeight()
            r1.setPeekHeight(r0)
            r0 = 1
            r1.setSkipCollapsed(r0)
            r0 = 0
            r1.setHideable(r0)
            r0 = 3
            r1.setState(r0)
        L49:
            android.widget.EditText r0 = r6.input
            if (r0 == 0) goto L53
            r0.requestFocus()
            com.ss.android.ugc.aweme.base.utils.KeyboardUtils.openKeyboardImplicit(r0)
        L53:
            boolean r0 = X.C1212710hYQ.LIZ()
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptGuideBeatV2 r0 = com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptGuideBeatV2.LJ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptGuideBeatV2.LJII
            java.lang.Object r0 = r0.getValue()
            X.1D5L r0 = (X.C1D5L) r0
            r0.trigger()
        L69:
            return
        L6a:
            if (r4 == 0) goto L49
            goto L2d
        L6d:
            r4 = r5
        L6e:
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment.onShow():void");
    }

    public final void submitPostscript() {
        String aid;
        String postscriptText = getPostscriptText();
        if (!StringsKt__StringsKt.isBlank(postscriptText)) {
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context2 = getContext();
                if (context2 == null) {
                    context2 = AppContextManager.INSTANCE.getApplicationContext();
                }
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, AppContextManager.INSTANCE.getApplicationContext().getString(R.string.network_unavailable), null, null, 0, false, null, false, 252, null);
                return;
            }
            Aweme aweme = this.aweme;
            if (aweme != null && (aid = aweme.getAid()) != null) {
                draftCache.remove(aid);
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(postscriptText, null), 3, null);
        }
        this.dismissBySubmit = true;
        dismissAllowingStateLoss();
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setMobParams(C1D2F c1d2f) {
        this.mobParams = c1d2f;
    }

    public final void setSubmit(View view) {
        this.submit = view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.callCancel = true;
        super.onCancel(dialog);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment$submitPostscript$2", f = "FREditPostscriptDialogFragment.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment$submitPostscript$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $postscriptText;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$postscriptText = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FREditPostscriptDialogFragment.this.new AnonymousClass2(this.$postscriptText, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment$submitPostscript$2$1", f = "FREditPostscriptDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment$submitPostscript$2$1, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super FRPostscriptSubmitResponse>, Throwable, Continuation<? super Unit>, Object> {
            public int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super FRPostscriptSubmitResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass1(continuation).invokeSuspend(Unit.INSTANCE);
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
                Aweme aweme = FREditPostscriptDialogFragment.this.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C0LS7 c0ls7 = new C0LS7(aid, this.$postscriptText);
                fRPostscriptRepo.getClass();
                Flow flowM3542catch = FlowKt.m3542catch(FRPostscriptRepo.LIZIZ(c0ls7), new AnonymousClass1(null));
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0LQX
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0hYR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onShow();
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(53);
        }
        return dialogOnCreateDialog;
    }

    public void initInputView(View rootView) {
        String aid;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jcf);
        this.input = editText;
        if (editText != null) {
            editText.setHint(C967230bAU.LIZ());
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0hYP
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        if (i != 6) {
                            return false;
                        }
                        this.a.dismissAllowingStateLoss();
                        return true;
                    }
                    this.a.submitPostscript();
                    return true;
                }
            });
            editText.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0hYO
                @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    CharSequence charSequenceTrim;
                    super.afterTextChanged(editable);
                    if (editable == null || (charSequenceTrim = StringsKt__StringsKt.trim(editable)) == null) {
                        charSequenceTrim = "";
                    }
                    View submit = this.a.getSubmit();
                    if (submit != null) {
                        submit.setEnabled(!StringsKt__StringsKt.isBlank(charSequenceTrim));
                    }
                }
            });
            editText.setFilters(new C1883100yzh[]{new C1883100yzh(80, new ALambdaS885S0100000_1(editText, 171))});
            Map<String, String> map = draftCache;
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String str = map.get(aid);
            if (str != null) {
                editText.setText(str);
                editText.setSelection(str.length());
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        final WeakReference weakReference;
        Activity activity;
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Window window3;
        Window window4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewFindFocus;
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.dismissBySubmit && (aweme = this.aweme) != null && (aid = aweme.getAid()) != null) {
            draftCache.put(aid, getPostscriptText());
        }
        EditText editText = this.input;
        if (editText != null) {
            editText.clearFocus();
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window4 = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4)) != null && (viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus()) != null) {
            viewFindFocus.clearFocus();
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window3 = dialog3.getWindow()) != null) {
            window3.setSoftInputMode(3);
        }
        FragmentActivity activity2 = getActivity();
        Integer numValueOf = null;
        if (activity2 != null) {
            weakReference = new WeakReference(activity2);
            Activity activity3 = (Activity) weakReference.get();
            if (activity3 != null && (window2 = activity3.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
                numValueOf = Integer.valueOf(attributes.softInputMode);
            }
        } else {
            weakReference = null;
        }
        KeyboardUtils.dismissKeyboard(this.input);
        PopupWindow popupWindow = this.fakePopupWindow;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        ValueAnimator valueAnimator = this.keyboardOpenAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(3);
        }
        if (numValueOf != null) {
            final int iIntValue = numValueOf.intValue();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FREditPostscriptDialogFragment_onDismiss");
            transmitHandler.postDelayed(new Runnable() { // from class: X.04vv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity4;
                    Window window5;
                    WeakReference<Activity> weakReference2 = weakReference;
                    if (weakReference2 != null && (activity4 = weakReference2.get()) != null && (window5 = activity4.getWindow()) != null) {
                        window5.setSoftInputMode(iIntValue);
                    }
                }
            }, 500L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        UrlModel avatarThumb;
        User curUser;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        View view2 = null;
        if (remoteImageView != null) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                avatarThumb = curUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            FrescoHelper.LJIIJJI(avatarThumb, remoteImageView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.submit);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS910S0100000_26(this, 203));
            view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        this.submit = view2;
        initInputView(view);
        initKeyboardListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
    }
}
