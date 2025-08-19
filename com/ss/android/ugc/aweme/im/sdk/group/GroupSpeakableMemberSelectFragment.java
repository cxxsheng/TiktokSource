package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.AbstractC399230FeI;
import X.C0FE9;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.detail.viewmodel.GroupSpeakPermissionManageViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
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
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes54.dex */
public final class GroupSpeakableMemberSelectFragment extends BaseSelectFragment<C0FE9> {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10705t = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 276));
    public String u;
    public Integer v;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_speakable_member_select";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupSpeakableMemberSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupSpeakableMemberSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        getParentFragmentManager().popBackStack();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f114b23);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        String str;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && (str = enterRelationParams.A) != null) {
            this.u = str;
        } else {
            IMLog2.LIZJ(IMModuleTag.SPEAK_PERMISSION, "conversationId is null, exit");
            cW();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Integer num = this.v;
        if (num != null) {
            int iIntValue = num.intValue();
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColorInt(iIntValue);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
        GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel = (GroupSpeakPermissionManageViewModel) this.f10705t.getValue();
        if (groupSpeakPermissionManageViewModel == null) {
            IMLog2.LIZJ(IMModuleTag.SPEAK_PERMISSION, "speakPermissionManageViewModel got null, exit");
            cW();
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(groupSpeakPermissionManageViewModel, this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        Integer numValueOf;
        Window window;
        super.initViews();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            numValueOf = Integer.valueOf(window.getStatusBarColor());
        } else {
            numValueOf = null;
        }
        this.v = numValueOf;
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        _$_findCachedViewById(R.id.bqj).setBackgroundResource(R.color.__res_0x7f060004);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder.title(R.string.__res_0x7f114546);
        float f = 80;
        builder.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.LIZLLL(R.drawable.__res_0x7f083487);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        gW();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (IMContact iMContact : UV().pl1()) {
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
            linkedHashSet.add(Long.valueOf(((IMMember) iMContact).getUid()));
        }
        for (IMContact iMContact2 : UV().w) {
            Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
            linkedHashSet.add(Long.valueOf(((IMMember) iMContact2).getUid()));
        }
        GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel = (GroupSpeakPermissionManageViewModel) this.f10705t.getValue();
        if (groupSpeakPermissionManageViewModel != null) {
            groupSpeakPermissionManageViewModel.bl1(linkedHashSet);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        ViewGroup rightView;
        super.updateTitleBar();
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null && (rightView = titleBar.getRightView()) != null) {
            rightView.setEnabled(true);
        }
        ImTextTitleBar titleBar2 = getTitleBar();
        if (titleBar2 != null) {
            titleBar2.setRightTextColor(ImResUtilKt.getColor(R.color.__res_0x7f060156));
        }
        ImTextTitleBar titleBar3 = getTitleBar();
        if (titleBar3 != null) {
            titleBar3.setRightText(getString(R.string.__res_0x7f114b70, Integer.valueOf(UV().ql1() + 1)));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupSpeakableMemberSelectFragment$initViewModel$1", f = "GroupSpeakableMemberSelectFragment.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.GroupSpeakableMemberSelectFragment$initViewModel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ GroupSpeakPermissionManageViewModel $viewModel;
        public int label;
        public final /* synthetic */ GroupSpeakableMemberSelectFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel, GroupSpeakableMemberSelectFragment groupSpeakableMemberSelectFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$viewModel = groupSpeakPermissionManageViewModel;
            this.this$0 = groupSpeakableMemberSelectFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$viewModel, this.this$0, continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<AbstractC399230FeI> mutableSharedFlow = this.$viewModel.d;
                final GroupSpeakableMemberSelectFragment groupSpeakableMemberSelectFragment = this.this$0;
                FlowCollector<? super AbstractC399230FeI> flowCollector = new FlowCollector() { // from class: X.0Fax
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (obj2 instanceof C399220FeH) {
                            C1745020vOz.LJIIIIZZ(groupSpeakableMemberSelectFragment.getContext(), "操作成功", 0, 12);
                            groupSpeakableMemberSelectFragment.cW();
                        } else {
                            C1745020vOz.LJII(groupSpeakableMemberSelectFragment.getContext(), R.string.__res_0x7f1145f0, 0, 12);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 255);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(C0FE9.class.getName(), (Class<ViewModel>) C0FE9.class);
        aLambdaS892S0100000_8.invoke(viewModel);
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
