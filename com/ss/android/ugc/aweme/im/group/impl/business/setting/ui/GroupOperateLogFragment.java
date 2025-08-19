package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C06SA;
import X.C1723450uqC;
import X.C1724940usb;
import X.C1835450xkq;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C2288108r6;
import X.C522410KUa;
import X.InterfaceC1512505pI;
import X.InterfaceC1834850xjs;
import X.InterfaceC1847080y3b;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupOperateLogFragment;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.OperateInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupOperateLogFragment extends IMBaseFragment implements InterfaceC1512505pI {
    public Map<Integer, View> g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10624m;
    public boolean n;
    public String o;
    public String p;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupOperateLogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1820;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupOperateLogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupOperateLogFragment";
    }

    public GroupOperateLogFragment() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
    }

    public final C1835450xkq AV() {
        return (C1835450xkq) this.l.getValue();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        C06SA c06sa = this.c;
        if (c06sa != null) {
            c06sa.x(-9999, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final C1724940usb zV() {
        return (C1724940usb) this.f10624m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            z = arguments.getBoolean("live_half_screen", false);
        }
        this.n = z;
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString("cid")) == null) {
            string = "";
        }
        this.o = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("enter_from")) != null) {
            str = string2;
        }
        this.p = str;
        C1835450xkq c1835450xkqAV = AV();
        if (c1835450xkqAV != null) {
            boolean z2 = this.n;
            Long lValueOf = Long.valueOf(C522410KUa.LJ(this.o));
            c1835450xkqAV.c = z2;
            c1835450xkqAV.b = lValueOf;
            c1835450xkqAV.d = C1723450uqC.LIZ().LJI(lValueOf);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1835450xkq c1835450xkqAV = AV();
        if (c1835450xkqAV != null && c1835450xkqAV.f) {
            C1835450xkq c1835450xkqAV2 = AV();
            if (c1835450xkqAV2 != null) {
                c1835450xkqAV2.i.setValue(Boolean.TRUE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch more hasMore ");
                sb.append(c1835450xkqAV2.f);
                sb.append(" cursor ");
                sb.append(c1835450xkqAV2.e);
                IMLog.i(StringBuilderCache.release(sb));
                c1835450xkqAV2.cl1(1);
                return;
            }
            return;
        }
        C1724940usb c1724940usbZV = zV();
        if (c1724940usbZV != null) {
            c1724940usbZV.LLLLJI();
        }
        zV().resetLoadMoreState();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<List<OperateInfo>> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = (RecyclerView) this.j.getValue();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        zV().o = this;
        RecyclerView recyclerView2 = (RecyclerView) this.j.getValue();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(zV());
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f11455a);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 350));
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) this.h.getValue();
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xkp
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
                    FragmentManager childFragmentManager;
                    GroupOperateLogFragment groupOperateLogFragment = this.LIZ;
                    if (groupOperateLogFragment.n) {
                        Fragment parentFragment = groupOperateLogFragment.getParentFragment();
                        if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null) {
                            childFragmentManager.popBackStack();
                            return;
                        }
                        return;
                    }
                    C06SA c06sa = groupOperateLogFragment.c;
                    if (c06sa == null) {
                        return;
                    }
                    c06sa.x(-1, null);
                }
            });
        }
        ComponentActivity componentActivity = (ComponentActivity) getContext();
        if (componentActivity != null) {
            C1835450xkq c1835450xkqAV = AV();
            if (c1835450xkqAV != null && (mutableLiveData6 = c1835450xkqAV.h) != null) {
                mutableLiveData6.observe(componentActivity, new C2288108r6(new ALambdaS920S0100000_36(this, CameraPositionSearchWaitTime.DEFAULT)));
            }
            C1835450xkq c1835450xkqAV2 = AV();
            if (c1835450xkqAV2 != null && (mutableLiveData5 = c1835450xkqAV2.i) != null) {
                mutableLiveData5.observe(componentActivity, new C2288108r6(new ALambdaS920S0100000_36(this, 201)));
            }
            C1835450xkq c1835450xkqAV3 = AV();
            if (c1835450xkqAV3 != null && (mutableLiveData4 = c1835450xkqAV3.k) != null) {
                mutableLiveData4.observe(componentActivity, new C2288108r6(new ALambdaS920S0100000_36(this, 202)));
            }
            C1835450xkq c1835450xkqAV4 = AV();
            if (c1835450xkqAV4 != null && (mutableLiveData3 = c1835450xkqAV4.j) != null) {
                mutableLiveData3.observe(componentActivity, new C2288108r6(new ALambdaS920S0100000_36(this, 203)));
            }
            C1835450xkq c1835450xkqAV5 = AV();
            if (c1835450xkqAV5 != null && (mutableLiveData2 = c1835450xkqAV5.f3804m) != null) {
                mutableLiveData2.observe(componentActivity, new C2288108r6(new ALambdaS920S0100000_36(this, 204)));
            }
            C1835450xkq c1835450xkqAV6 = AV();
            if (c1835450xkqAV6 != null && (mutableLiveData = c1835450xkqAV6.l) != null) {
                mutableLiveData.observe(componentActivity, new C2288108r6(new ALambdaS920S0100000_36(this, 205)));
            }
        }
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

    public GroupOperateLogFragment(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        super(c06sa, interfaceC1834850xjs);
        this.g = new LinkedHashMap();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 358));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 356));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 357));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 353));
        this.f10624m = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(472));
        this.o = "";
        this.p = "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int role;
        Member member;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.o);
        if (!TextUtils.equals(this.p, "chat_more_setting")) {
            String str = this.p;
            String str2 = this.o;
            String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                role = member.getRole();
            } else {
                role = -1;
            }
            String strLJJIJIIJIL = C1854550yFe.LJJIJIIJIL(role);
            HashMap map = new HashMap();
            map.put("enter_from", str);
            map.put("conversation_id", str2);
            map.put("group_type", strLJJJLZIJ);
            map.put("user_role", strLJJIJIIJIL);
            C1866710yZG.LJFF("enter_group_manage_log", map);
        }
        C1835450xkq c1835450xkqAV = AV();
        if (c1835450xkqAV != null) {
            c1835450xkqAV.h.setValue(Boolean.TRUE);
            IMLog.i("fetch update");
            c1835450xkqAV.cl1(0);
        }
    }
}
