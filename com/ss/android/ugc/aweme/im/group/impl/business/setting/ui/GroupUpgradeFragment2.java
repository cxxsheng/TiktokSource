package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC397400FbL;
import X.C0CV3;
import X.C0FDY;
import X.C0K4F;
import X.C1723450uqC;
import X.C1831510xeU;
import X.C396080FYd;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class GroupUpgradeFragment2 extends AbstractC397400FbL {
    public C0FDY l;

    /* renamed from: m, reason: collision with root package name */
    public String f10626m;
    public GroupUpgradeInfoResponse n;
    public boolean p;
    public int q;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 365));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 367));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 366));
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_upgrade";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupUpgradeFragment2";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupUpgradeFragment2";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        JV();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final void showError() {
        this.o.setValue(Boolean.FALSE);
        C0FDY c0fdy = this.l;
        if (c0fdy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy = null;
        }
        c0fdy.LJJIIJ(8);
        getStatusView().setVisibility(0);
        getStatusView().showError(false);
    }

    public final void JV() {
        Long lValueOf;
        long conversationShortId;
        this.o.setValue(Boolean.TRUE);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f10626m);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("upgrade_member_limit_target", String.valueOf(this.q));
        String strLIZJ = C0K4F.LIZJ(linkedHashMap);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGroupUpgradeInfo conversationShortId: ");
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", bizExt:");
        sb.append(strLIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ImGroupSettingApi.LIZ.getClass();
        ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        C1831510xeU.LIZJ(imGroupSettingApiLIZ.getGroupUpgradeInfoResponse(Long.valueOf(conversationShortId), strLIZJ), new ApiObserver<GroupUpgradeInfoResponse>() { // from class: X.0xfe
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("group upgrade onError: ");
                sb2.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                this.d.showError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
            /* JADX WARN: Type inference failed for: r0v39, types: [X.05n2] */
            /* JADX WARN: Type inference failed for: r1v9, types: [X.0vfW, X.0xfm, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block] */
            /* JADX WARN: Type inference failed for: r2v3, types: [X.0vfW, X.0xfm, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block] */
            /* JADX WARN: Type inference failed for: r2v6, types: [X.0xfm] */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX WARN: Type inference failed for: r2v9 */
            /* JADX WARN: Type inference failed for: r5v3, types: [X.0xfm] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v6 */
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse r18) {
                /*
                    Method dump skipped, instructions count: 535
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1832230xfe.LIZJ(java.lang.Object):void");
            }
        }, null);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        this.f10626m = string;
        if (string != null && string.length() != 0) {
            this.q = GroupConfigsManager.LJJJJJ(C1723450uqC.LIZ().LJII(this.f10626m));
            return;
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "conversationId Is NullOrEmpty");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Subscribe
    public final void onGroupUpgradeSuccess(C0CV3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.f10626m)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "onGroupUpgradeSuccess", null);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f06011b;
        } else {
            i = R.color.__res_0x7f060123;
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.root)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
        }
        ((ImTextTitleBar) this.j.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xfg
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
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        ((ImTextTitleBar) this.j.getValue()).setTitle(GroupConfigsManager.LJJJJJL(C1723450uqC.LIZ().LJII(this.f10626m), Integer.valueOf(this.q)));
        this.o.observe(getViewLifecycleOwner(), new AObjectS173S0100000_36(this, 26));
        C0FDY c0fdy = new C0FDY();
        this.l = c0fdy;
        Context context = ((View) this.h.getValue()).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C396080FYd c396080FYd = new C396080FYd(c0fdy, context);
        c396080FYd.LIZLLL = this;
        c396080FYd.LIZIZ();
        C0FDY c0fdy2 = this.l;
        C0FDY c0fdy3 = null;
        if (c0fdy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy2 = null;
        }
        c0fdy2.LJIILLIIL().LJI("conversation_id", this.f10626m);
        C0FDY c0fdy4 = this.l;
        if (c0fdy4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
            c0fdy4 = null;
        }
        c0fdy4.LJJIIJ(0);
        ViewGroup viewGroup = (ViewGroup) this.h.getValue();
        C0FDY c0fdy5 = this.l;
        if (c0fdy5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBlockGroup");
        } else {
            c0fdy3 = c0fdy5;
        }
        View viewLJJIJIIJIL = c0fdy3.LJJIJIIJIL();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, 0);
        layoutParams.topToBottom = R.id.title_bar;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.bottomToBottom = 0;
        viewGroup.addView(viewLJJIJIIJIL, layoutParams);
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f11455a);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2629));
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        IV();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1823, viewGroup, false);
    }
}
