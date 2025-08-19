package com.bytedance.ies.ui_for_d.view.publish;

import X.C05GP;
import X.C0HDS;
import X.C20547715Ls;
import X.C2186281Aad;
import X.C2186471Aaw;
import X.C2186491Aay;
import X.C2186601Ab9;
import X.C2186681AbH;
import X.C2186731AbM;
import X.C439090H3o;
import X.InterfaceC1763240vsN;
import X.InterfaceC439100H3p;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.customView.SpinnerProgressDialog;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.clonex.IShare;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ProfileNaviPublishFragment extends Fragment implements JediView, CoroutineScope, SceneInterface {
    public static final /* synthetic */ int x = 0;
    public String d;
    public String e;
    public SpinnerProgressDialog g;
    public CompositeDisposable h;
    public C2186491Aay j;
    public Dialog k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7822m;
    public String n;
    public boolean o;
    public int q;
    public boolean r;
    public Map<Integer, View> c = new LinkedHashMap();
    public final MainCoroutineDispatcher f = Dispatchers.getMain();
    public final C2186601Ab9 p = new C2186601Ab9("publish");
    public final C20547715Ls s = new InterfaceC439100H3p() { // from class: X.15Ls
        @Override // X.InterfaceC439100H3p
        public final void onChange(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            final ProfileNaviPublishFragment profileNaviPublishFragment = this.LIZ;
            Dialog dialog = profileNaviPublishFragment.k;
            if (dialog != null && dialog.isShowing()) {
                return;
            }
            CreativeMonitorExperiment.LJII("avatar_screenshot", AFLambdaS365S0000000_12.get$arr$(106));
            TimonTransmit.android_view_View_post(profileNaviPublishFragment._$_findCachedViewById(R.id.u7e), new Runnable() { // from class: X.15Lt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NaviRenderView naviRenderView = (NaviRenderView) profileNaviPublishFragment._$_findCachedViewById(R.id.u7e);
                    if (naviRenderView != null) {
                        final ProfileNaviPublishFragment profileNaviPublishFragment2 = profileNaviPublishFragment;
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(naviRenderView.getMeasuredWidth(), naviRenderView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        C1671700tUj.LIZ(naviRenderView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new InterfaceC1671720tUl() { // from class: X.15JR
                            @Override // X.InterfaceC1671720tUl
                            public final void onFailure() {
                            }

                            @Override // X.InterfaceC1671720tUl
                            public final void onSuccess() {
                                ImageView imageView = (ImageView) profileNaviPublishFragment2._$_findCachedViewById(R.id.mo2);
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                ImageView imageView2 = (ImageView) profileNaviPublishFragment2._$_findCachedViewById(R.id.mo2);
                                if (imageView2 != null) {
                                    imageView2.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                }
                                ProfileNaviPublishFragment profileNaviPublishFragment3 = profileNaviPublishFragment2;
                                ProfileNaviService profileNaviService = ProfileNaviService.LIZ;
                                IShare iShare = ProfileNaviService.LJI;
                                Dialog dialogShare = null;
                                String string = null;
                                if (iShare != null) {
                                    FragmentActivity fragmentActivityRequireActivity = profileNaviPublishFragment3.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                                    ProfileNaviPublishViewModel profileNaviPublishViewModelUV = profileNaviPublishFragment2.uV();
                                    FragmentActivity fragmentActivityRequireActivity2 = profileNaviPublishFragment2.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                                    Bitmap bodyPicBitmap = profileNaviPublishViewModelUV.Yk1(fragmentActivityRequireActivity2).getBodyPicBitmap();
                                    Bundle arguments = profileNaviPublishFragment2.getArguments();
                                    if (arguments != null) {
                                        string = arguments.getString("enter_from");
                                    }
                                    dialogShare = iShare.share(fragmentActivityRequireActivity, bodyPicBitmap, "avatar_post_page", "screenshot", string);
                                }
                                profileNaviPublishFragment3.k = dialogShare;
                                View view_$_findCachedViewById = profileNaviPublishFragment2._$_findCachedViewById(R.id.mo2);
                                if (view_$_findCachedViewById != null) {
                                    final ProfileNaviPublishFragment profileNaviPublishFragment4 = profileNaviPublishFragment2;
                                    TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0wAA
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ImageView imageView3 = (ImageView) profileNaviPublishFragment4._$_findCachedViewById(R.id.mo2);
                                            if (imageView3 != null) {
                                                imageView3.setVisibility(8);
                                            }
                                        }
                                    }, 200L);
                                }
                            }
                        });
                    }
                }
            });
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7823t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 126));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 125));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 124));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 123));

    static {
        new C2186731AbM();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ui_for_d/view/publish/ProfileNaviPublishFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileNaviPublishFragment";
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final ProfileNaviEditorViewModel getEditorViewModel() {
        return (ProfileNaviEditorViewModel) this.w.getValue();
    }

    public final ProfileNaviViewModel getNaviViewModel() {
        return (ProfileNaviViewModel) this.v.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ProfileNaviPublishViewModel uV() {
        return (ProfileNaviPublishViewModel) this.f7823t.getValue();
    }

    public final void dismissDialog() {
        SpinnerProgressDialog spinnerProgressDialog = this.g;
        if (spinnerProgressDialog != null) {
            if (spinnerProgressDialog.isShowing()) {
                spinnerProgressDialog.finishLoading(null);
            }
            this.g = null;
        }
    }

    public final void finishActivity() {
        this.p.LIZJ(1, null, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void vV() {
        _$_findCachedViewById(R.id.u7c).setVisibility(8);
        C2186491Aay c2186491Aay = this.j;
        if (c2186491Aay != null) {
            c2186491Aay.LIZ();
        }
    }

    public final void CV() {
        SharedPreferences preferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        FragmentActivity activity = getActivity();
        if (activity != null && (preferences = activity.getPreferences(0)) != null && (editorEdit = preferences.edit()) != null && (editorPutInt = editorEdit.putInt("key_daily_check_count", this.q + 1)) != null) {
            editorPutInt.apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ProfileNaviPublishState profileNaviPublishState = (ProfileNaviPublishState) uV().getState();
        profileNaviPublishState.setAvatarPicLocalPath("");
        profileNaviPublishState.setBodyPicBitmap(null);
        profileNaviPublishState.setVideoPath("");
        profileNaviPublishState.setEmotionIconUrl("");
        profileNaviPublishState.setEmotionText("");
        profileNaviPublishState.setOtherUserId("");
        profileNaviPublishState.setOtherUserSecId("");
        profileNaviPublishState.setOtherNickname(null);
        profileNaviPublishState.setBackgroundName(null);
        profileNaviPublishState.setActionName(null);
        profileNaviPublishState.setMusicId(null);
        profileNaviPublishState.setEnterFrom(0);
        profileNaviPublishState.setEnterPublishPage(false);
        profileNaviPublishState.setEffectList(null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.p.LIZIZ();
        dismissDialog();
        C439090H3o c439090H3o = C0HDS.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0HDS.LIZIZ(contextRequireContext);
        getEditorViewModel().a = false;
        getEditorViewModel().getClass();
        C2186471Aaw.LIZ.clear();
        C2186471Aaw.LIZIZ = null;
        this.l = false;
        this.f7822m = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.p.LJ();
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.u7e), new Runnable() { // from class: X.1AbD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProfileNaviEditorViewModel editorViewModel = this.a.getEditorViewModel();
                int screenWidth = UIUtils.getScreenWidth(this.a.getContext());
                int screenHeight = UIUtils.getScreenHeight(this.a.getContext());
                editorViewModel.getClass();
                editorViewModel.e = new C20300714Os(screenWidth, screenHeight);
            }
        });
        xV(true);
        ((NaviRenderView) _$_findCachedViewById(R.id.u7e)).LJFF();
        C439090H3o c439090H3o = C0HDS.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0HDS.LIZ(contextRequireContext, this.s);
    }

    public final void showLoadingDialog() {
        if (this.g == null) {
            if (getContext() == null) {
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.g = new SpinnerProgressDialog(context, R.style.__res_0x7f120999);
        }
        SpinnerProgressDialog spinnerProgressDialog = this.g;
        if (spinnerProgressDialog != null) {
            spinnerProgressDialog.startLoading(99, 4000L, new C05GP() { // from class: X.1AbF
                @Override // X.C05GP
                public final void onClose() {
                    ProfileNaviPublishFragment profileNaviPublishFragment = this.LIZ;
                    profileNaviPublishFragment.l = false;
                    profileNaviPublishFragment.f7822m = false;
                    profileNaviPublishFragment.xV(true);
                }
            });
        }
    }

    public final void zV() {
        C2186281Aad.LIZ("开始录制");
        C2186681AbH c2186681AbH = this.p.LIZJ;
        c2186681AbH.getClass();
        c2186681AbH.LIZIZ = System.currentTimeMillis();
        NaviRenderView naviRenderView = (NaviRenderView) _$_findCachedViewById(R.id.u7e);
        if (naviRenderView != null) {
            naviRenderView.LJIIIZ(new InterfaceC1763240vsN() { // from class: com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment$startRecordVideo$1
                @Override // X.InterfaceC1763240vsN
                public final void LIZ(int i, String mediaPath) {
                    Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
                    if (i != 0) {
                        this.LIZ.dismissDialog();
                        C2186601Ab9 c2186601Ab9 = this.LIZ.p;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start record failed: ");
                        sb.append(i);
                        String errorMsg = StringBuilderCache.release(sb);
                        c2186601Ab9.getClass();
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        C2186681AbH c2186681AbH2 = c2186601Ab9.LIZJ;
                        c2186681AbH2.getClass();
                        EventHelper.LJIIIIZZ(c2186681AbH2.LIZ, null, errorMsg, 2);
                        return;
                    }
                    this.LIZ.getEditorViewModel().Ml1();
                    ProfileNaviPublishFragment profileNaviPublishFragment = this.LIZ;
                    BuildersKt__Builders_commonKt.launch$default(profileNaviPublishFragment, null, null, new ProfileNaviPublishFragment$startRecordVideo$1$onDone$1(profileNaviPublishFragment, null), 3, null);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        SharedPreferences preferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        super.onDestroyView();
        CompositeDisposable compositeDisposable = null;
        this.p.LIZJ(0, null, null);
        FragmentActivity activity = getActivity();
        if (activity != null && (preferences = activity.getPreferences(0)) != null && (editorEdit = preferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("key_daily_check_last_option", ((CompoundButton) _$_findCachedViewById(R.id.rzk)).isChecked())) != null) {
            editorPutBoolean.apply();
        }
        final NaviRenderView naviRenderView = (NaviRenderView) _$_findCachedViewById(R.id.u7e);
        naviRenderView.l = true;
        if (naviRenderView.f7816m) {
            naviRenderView.getRecorder().LJIIZILJ(new VEListener.VECallListener() { // from class: com.bytedance.ies.ui_for_d.view.customView.NaviRenderView$tryToStopRecordAndDestroy$1

                @DebugMetadata(c = "com.bytedance.ies.ui_for_d.view.customView.NaviRenderView$tryToStopRecordAndDestroy$1$1", f = "NaviRenderView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.bytedance.ies.ui_for_d.view.customView.NaviRenderView$tryToStopRecordAndDestroy$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ NaviRenderView this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(NaviRenderView naviRenderView, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = naviRenderView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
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
                            this.this$0.LJ();
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i) {
                    naviRenderView.f7816m = false;
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(naviRenderView, null), 2, null);
                }
            });
        } else if (!naviRenderView.k) {
            naviRenderView.LJ();
        }
        CompositeDisposable compositeDisposable2 = this.h;
        if (compositeDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDisposables");
        } else {
            compositeDisposable = compositeDisposable2;
        }
        compositeDisposable.clear();
        ((LinkedHashMap) this.c).clear();
    }

    public final void wV() {
        Long uid;
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ProfileNaviUserConfigureModel selfUserConfig = naviViewModel.Yk1(fragmentActivityRequireActivity).getSelfUserConfig();
        if (selfUserConfig != null && (uid = selfUserConfig.getUid()) != null) {
            long jLongValue = uid.longValue();
            String str = this.d;
            if (str != null) {
                uV().getClass();
                ProfileNaviPublishViewModel.fl1(3, jLongValue, str);
                this.d = null;
            }
            String str2 = this.e;
            if (str2 != null) {
                uV().getClass();
                ProfileNaviPublishViewModel.fl1(2, jLongValue, str2);
                this.e = null;
            }
        }
    }

    public final void AV() {
        ProfileNaviPublishViewModel profileNaviPublishViewModelUV = uV();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (profileNaviPublishViewModelUV.Yk1(fragmentActivityRequireActivity).getVideoPath().length() == 0) {
            this.f7822m = true;
            return;
        }
        this.p.LIZJ(1, null, null);
        Function1<? super NaviPublishMediaInfo, Unit> function1 = ProfileNaviService.LJ;
        if (function1 == null) {
            return;
        }
        ProfileNaviViewModel naviViewModel = getNaviViewModel();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        boolean zIsFirstCreate = naviViewModel.Yk1(fragmentActivityRequireActivity2).isFirstCreate();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ProfileNaviPublishViewModel profileNaviPublishViewModelUV2 = uV();
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        ProfileNaviPublishState profileNaviPublishStateYk1 = profileNaviPublishViewModelUV2.Yk1(fragmentActivityRequireActivity3);
        ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
        FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
        ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel.Yk1(fragmentActivityRequireActivity4);
        BaseJediViewModel baseJediViewModel = (BaseJediViewModel) this.u.getValue();
        FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity5, "requireActivity(...)");
        ProfileNaviOnboardingState profileNaviOnboardingState = (ProfileNaviOnboardingState) baseJediViewModel.Yk1(fragmentActivityRequireActivity5);
        ProfileNaviPublishViewModel profileNaviPublishViewModelUV3 = uV();
        FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity6, "requireActivity(...)");
        Boolean landingFriendPageFlag = profileNaviPublishViewModelUV3.Yk1(fragmentActivityRequireActivity6).getLandingFriendPageFlag();
        uV().getClass();
        function1.invoke(C2186731AbM.LIZ(contextRequireContext, profileNaviPublishStateYk1, profileNaviEditorStateYk1, profileNaviOnboardingState, zIsFirstCreate, false, landingFriendPageFlag, null, ProfileNaviPublishViewModel.dl1(), 128));
    }

    public final void BV() {
        if (_$_findCachedViewById(R.id.rzj).getVisibility() == 0 && ((CompoundButton) _$_findCachedViewById(R.id.rzk)).isChecked()) {
            ProfileNaviPublishViewModel profileNaviPublishViewModelUV = uV();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (profileNaviPublishViewModelUV.Yk1(fragmentActivityRequireActivity).getVideoPath().length() == 0) {
                showLoadingDialog();
                this.l = true;
                return;
            }
            dismissDialog();
            this.p.LIZJ(1, null, null);
            Function1<? super NaviPublishMediaInfo, Unit> function1 = ProfileNaviService.LJFF;
            if (function1 != null) {
                ProfileNaviViewModel naviViewModel = getNaviViewModel();
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                boolean zIsFirstCreate = naviViewModel.Yk1(fragmentActivityRequireActivity2).isFirstCreate();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                ProfileNaviPublishViewModel profileNaviPublishViewModelUV2 = uV();
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                ProfileNaviPublishState profileNaviPublishStateYk1 = profileNaviPublishViewModelUV2.Yk1(fragmentActivityRequireActivity3);
                ProfileNaviEditorViewModel editorViewModel = getEditorViewModel();
                FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
                ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel.Yk1(fragmentActivityRequireActivity4);
                BaseJediViewModel baseJediViewModel = (BaseJediViewModel) this.u.getValue();
                FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity5, "requireActivity(...)");
                ProfileNaviOnboardingState profileNaviOnboardingState = (ProfileNaviOnboardingState) baseJediViewModel.Yk1(fragmentActivityRequireActivity5);
                uV().getClass();
                function1.invoke(C2186731AbM.LIZ(contextRequireContext, profileNaviPublishStateYk1, profileNaviEditorStateYk1, profileNaviOnboardingState, zIsFirstCreate, true, null, null, ProfileNaviPublishViewModel.dl1(), 192));
            }
            ProfileNaviPublishViewModel profileNaviPublishViewModelUV3 = uV();
            FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity6, "requireActivity(...)");
            if (!Intrinsics.areEqual(profileNaviPublishViewModelUV3.Yk1(fragmentActivityRequireActivity6).getLandingFriendPageFlag(), Boolean.FALSE)) {
                return;
            }
            finishActivity();
            return;
        }
        ProfileNaviPublishViewModel profileNaviPublishViewModelUV4 = uV();
        FragmentActivity fragmentActivityRequireActivity7 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity7, "requireActivity(...)");
        if (profileNaviPublishViewModelUV4.Yk1(fragmentActivityRequireActivity7).getBodyPicBitmap() == null) {
            showLoadingDialog();
            this.l = true;
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.rzk);
            if (view_$_findCachedViewById == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.1AbE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissDialog();
                    this.a.finishActivity();
                }
            }, 7000L);
            return;
        }
        finishActivity();
    }

    public final void xV(boolean z) {
        ((TextView) _$_findCachedViewById(R.id.rzn)).setEnabled(z);
        _$_findCachedViewById(R.id.uz7).setEnabled(z);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x030c  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2b80, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
