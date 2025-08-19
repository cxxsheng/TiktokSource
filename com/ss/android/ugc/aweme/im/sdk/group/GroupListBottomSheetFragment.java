package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C0M19;
import X.C1740710vI2;
import X.C1830460xcn;
import X.C1842280xvr;
import X.C1DEC;
import X.C1DED;
import X.InterfaceC1512505pI;
import X.InterfaceC1751310vZ8;
import X.InterfaceC1847080y3b;
import Y.ADListenerS712S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS59S1000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public class GroupListBottomSheetFragment extends BaseSelectFragment<GroupListViewModel> implements InterfaceC1512505pI {

    /* renamed from: t, reason: collision with root package name */
    public LinkedHashSet<IMContact> f10698t;
    public Callback<C1842280xvr> v;
    public ViewGroup w;
    public int s = -1;
    public int u = 10;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 273));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_list";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d181a;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupListBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupListBottomSheetFragment";
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final boolean isNeedTopBar() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.x.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final DmtStatusView getStatusView() {
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        }
        return null;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        UV().loadMore();
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final void executePadAdaptOperation() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.w;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kmg)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final RecyclerView getMemberListView() {
        RecyclerView recyclerView;
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        } else {
            recyclerView = null;
        }
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(R.color.BGPrimary, new C1DED(0.0f, 8.0f, 0.0f, 0.0f), false, 1018);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114925);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        super.initViews();
        getMAdapter().o = this;
        getMAdapter().D = new ALambdaS867S0100000_36(this, 462);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        super.showEmptyView();
        IMViewExtKt.LIZIZ(getStatusView(), (int) DuxUnitExtensionKt.dp2px(400.0f));
        getMAdapter().resetLoadMoreState();
        getMAdapter().clearData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f1140ff);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        EnterRelationParams enterRelationParams;
        super.initParams();
        EnterRelationParams enterRelationParams2 = this.k;
        if (enterRelationParams2 != null) {
            Intrinsics.checkNotNull(enterRelationParams2);
            this.s = enterRelationParams2.z;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.f10698t = enterRelationParams3.x;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.u = enterRelationParams4.f10892O;
            Intrinsics.checkNotNull(this.k);
            Callback<C1842280xvr> callback = this.v;
            if (callback != null && (enterRelationParams = this.k) != null) {
                enterRelationParams.V = callback;
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        if (this.s != -1) {
            UV().vl1(this.s);
        }
        LinkedHashSet<IMContact> linkedHashSet = this.f10698t;
        if (linkedHashSet != null) {
            UV().Ol1(CollectionsKt___CollectionsKt.toList(linkedHashSet), true);
        }
        UV().cl1(this, C0M19.LIZ(new ALambdaS867S0100000_36(this, 460), new ALambdaS920S0100000_36(this, 237), new ALambdaS945S0100000_8(this, 46)), C0M19.LIZ(new ALambdaS867S0100000_36(this, 461), new ALambdaS920S0100000_36(this, 238), new ALambdaS945S0100000_8(this, 47)), null);
        GroupListViewModel groupListViewModelUV = UV();
        groupListViewModelUV.getClass();
        groupListViewModelUV.F = "half_screen";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.GroupListBottomSheetFragment$onViewCreated$1", f = "GroupListBottomSheetFragment.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.GroupListBottomSheetFragment$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BottomSheetDialog $dialog;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BottomSheetDialog bottomSheetDialog, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dialog = bottomSheetDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dialog, continuation);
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
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.$dialog);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 236);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    @Subscribe
    public final void onRefreshEvent(C1830460xcn c1830460xcn) {
        String str;
        ArrayList arrayList;
        String str2;
        FetchGroupListResult fetchGroupListResult;
        List<Conversation> result;
        String str3;
        String str4;
        if (c1830460xcn != null) {
            str = c1830460xcn.LIZ;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, RefreshFrom.EXIT_GROUP.getValue())) {
            if (c1830460xcn != null) {
                str4 = c1830460xcn.LIZ;
            } else {
                str4 = null;
            }
            if (!TextUtils.equals(str4, RefreshFrom.DISSOLVE_GROUP.getValue())) {
                return;
            }
        }
        MutableLiveData<List<IMContact>> mutableLiveData = UV().g;
        List<IMContact> value = UV().g.getValue();
        if (value != null) {
            arrayList = new ArrayList();
            for (Object obj : value) {
                IMContact iMContact = (IMContact) obj;
                if (iMContact instanceof IMConversation) {
                    String conversationId = ((IMConversation) iMContact).getConversationId();
                    if (c1830460xcn != null) {
                        str3 = c1830460xcn.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    if (!TextUtils.equals(conversationId, str3)) {
                    }
                }
                arrayList.add(obj);
            }
        } else {
            arrayList = null;
        }
        mutableLiveData.setValue(arrayList);
        if (c1830460xcn != null && (str2 = c1830460xcn.LIZIZ) != null && (fetchGroupListResult = PreloadGroupListManager.LIZIZ) != null && (result = fetchGroupListResult.getResult()) != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) result, (Function1) new ALambdaS59S1000000_8(str2, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final BottomSheetDialog bottomSheetDialogLJIILIIL;
        Object parent;
        View view2;
        ImTextTitleBar imTextTitleBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.p == 49) {
            InterfaceC1751310vZ8 pad = PlatformAbility.LIZIZ.getPad();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            bottomSheetDialogLJIILIIL = pad.LJIILIIL(this, context, R.style.__res_0x7f1208a0);
        } else {
            InterfaceC1751310vZ8 pad2 = PlatformAbility.LIZIZ.getPad();
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            bottomSheetDialogLJIILIIL = pad2.LJIILIIL(this, context2, R.style.__res_0x7f1208a2);
        }
        Window window = bottomSheetDialogLJIILIIL.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f1208ea);
        }
        ViewGroup viewGroup = this.w;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
        bottomSheetDialogLJIILIIL.setContentView(viewGroup);
        int screenHeight = (UIUtils.getScreenHeight(getContext()) * 3) / 4;
        ViewGroup viewGroup2 = this.w;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.container)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = screenHeight;
        }
        ViewGroup viewGroup3 = this.w;
        if (viewGroup3 != null) {
            parent = viewGroup3.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        BottomSheetBehavior.from(view2).setPeekHeight(screenHeight);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new AnonymousClass1(bottomSheetDialogLJIILIIL, null), 2, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialogLJIILIIL, new ADListenerS712S0100000_28(this, 13));
        ViewGroup viewGroup4 = this.w;
        if (viewGroup4 != null && (imTextTitleBar = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.title_bar)) != null) {
            String title = getTitle();
            if (IMExtensionsKt.isNonNullOrEmpty(title)) {
                imTextTitleBar.LJ(title);
            }
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xwP
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    bottomSheetDialogLJIILIIL.dismiss();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewOnCreateView;
        } else {
            viewGroup2 = null;
        }
        this.w = viewGroup2;
        if (getContext() == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FrameLayout(context);
    }
}
