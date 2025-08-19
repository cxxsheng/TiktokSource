package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C058K;
import X.C06SA;
import X.C0K4F;
import X.C1708430uRy;
import X.C1723450uqC;
import X.C1750380vXd;
import X.C1831510xeU;
import X.InterfaceC1834850xjs;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS71S0100000_34;
import Y.AObjectS146S0100000_6;
import Y.AObjectS171S0100000_34;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.detail.adapter.BadMemberListAdapterOld;
import com.ss.android.ugc.aweme.im.sdk.detail.model.FansGroupBadMemberResponse;
import com.ss.android.ugc.aweme.im.sdk.detail.view.GroupMembersManagerTitleBar;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FansGroupBadMembersManageFragmentOld extends IMBaseFragment {
    public Map<Integer, View> g;
    public String h;
    public Conversation j;
    public CountDownTimer k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10674m;
    public boolean n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "FansGroupBadMembersManageFragmentOld";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1815;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/FansGroupBadMembersManageFragmentOld";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FansGroupBadMembersManageFragmentOld";
    }

    public FansGroupBadMembersManageFragmentOld() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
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

    public final C1708430uRy zV() {
        return (C1708430uRy) this.f10674m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        _$_findCachedViewById(R.id.vv7);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String strValueOf = String.valueOf(arguments.getString("conversation_id"));
            this.h = strValueOf;
            if (strValueOf.length() == 0) {
                this.h = String.valueOf(arguments.getString("cid"));
            }
            this.o = arguments.getBoolean("live_half_screen", false);
        }
        this.j = C1723450uqC.LIZ().LJII(this.h);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        View leftView;
        DmtTextView titleTextView;
        GroupMembersManagerTitleBar groupMembersManagerTitleBar = (GroupMembersManagerTitleBar) _$_findCachedViewById(R.id.vv7);
        if (groupMembersManagerTitleBar != null) {
            groupMembersManagerTitleBar.P0.setVisibility(8);
        }
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) _$_findCachedViewById(R.id.vv7);
        if (imTextTitleBar != null && (titleTextView = imTextTitleBar.getTitleTextView()) != null) {
            titleTextView.setText(getString(R.string.__res_0x7f114b22));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vq4);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.vq4);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter((RecyclerView.Adapter) this.l.getValue());
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.dui);
        if (textView != null) {
            textView.setEnabled(false);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.dui);
        if (textView2 != null) {
            textView2.setText(getString(R.string.__res_0x7f1140ab));
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
            builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
            builderCreateDefaultBuilder.setErrorViewStatus(builder2.build());
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        ImTextTitleBar imTextTitleBar2 = (ImTextTitleBar) _$_findCachedViewById(R.id.vv7);
        if (imTextTitleBar2 != null && (leftView = imTextTitleBar2.getLeftView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftView, new ACListenerS43S0100000_6(this, 507));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.dui);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS71S0100000_34(this, 40));
        }
        BadMemberListAdapterOld badMemberListAdapterOld = (BadMemberListAdapterOld) this.l.getValue();
        C058K c058k = new C058K() { // from class: X.0uS0
            @Override // X.C058K
            public final void LIZ(int i) {
                C1708440uRz c1708440uRz;
                BadMemberListAdapterOld badMemberListAdapterOld2 = (BadMemberListAdapterOld) this.LIZ.l.getValue();
                C1708440uRz c1708440uRz2 = badMemberListAdapterOld2.LLLLIL().get(i);
                if (c1708440uRz2 != null) {
                    c1708440uRz2.LJII = !c1708440uRz2.LJII;
                }
                badMemberListAdapterOld2.notifyItemChanged(i);
                List<C1708440uRz> value = this.LIZ.zV().e.getValue();
                if (value != null && (c1708440uRz = value.get(i)) != null && c1708440uRz.LJII) {
                    this.LIZ.zV().Yk1(1);
                } else {
                    this.LIZ.zV().Yk1(-1);
                }
            }
        };
        badMemberListAdapterOld.getClass();
        badMemberListAdapterOld.a = c058k;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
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

    public FansGroupBadMembersManageFragmentOld(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        super(c06sa, interfaceC1834850xjs);
        this.g = new LinkedHashMap();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(636));
        this.f10674m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 894));
        this.n = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        zV().c.observe(this, new AObjectS171S0100000_34(this, 128));
        zV().d.observe(this, new AObjectS171S0100000_34(this, 129));
        zV().e.observe(this, new AObjectS146S0100000_6(this, 124));
        zV().f.observe(this, new AObjectS146S0100000_6(this, 125));
        zV().g.observe(this, new AObjectS146S0100000_6(this, 126));
        zV().a.observe(this, new AObjectS171S0100000_34(this, 130));
        zV().b.observe(this, new AObjectS171S0100000_34(this, 131));
        zV().h.observe(this, new AObjectS146S0100000_6(this, NitaOptAB.OPEN_ALL));
        final Conversation conversation = this.j;
        final C1708430uRy c1708430uRyZV = zV();
        c1708430uRyZV.a.setValue(Boolean.TRUE);
        if (conversation != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(0);
            C1831510xeU.LIZJ(C1750380vXd.LIZ.getGroupBadMemberList(conversation.getConversationShortId(), C0K4F.LIZJ(arrayList)), new ApiObserver<FansGroupBadMemberResponse>() { // from class: X.0uS4
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    c1708430uRyZV.b.setValue(Boolean.TRUE);
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(FansGroupBadMemberResponse fansGroupBadMemberResponse) {
                    List<C20431414qL> listLJJLIIIJLJLI;
                    Long lLIZIZ;
                    Message messageLJII;
                    FansGroupBadMemberResponse fansGroupBadMemberResponse2 = fansGroupBadMemberResponse;
                    c1708430uRyZV.a.setValue(Boolean.FALSE);
                    C1708430uRy c1708430uRy = c1708430uRyZV;
                    Conversation conversation2 = conversation;
                    if (fansGroupBadMemberResponse2 != null) {
                        c1708430uRy.getClass();
                        List<C1708500uS5> listLJJLIIJ = fansGroupBadMemberResponse2.LJJLIIJ();
                        if (listLJJLIIJ != null) {
                            for (C1708500uS5 c1708500uS5 : listLJJLIIJ) {
                                C20431414qL c20431414qLLIZ = c1708500uS5.LIZ();
                                if (c20431414qLLIZ != null) {
                                    lLIZIZ = c20431414qLLIZ.LIZIZ();
                                } else {
                                    lLIZIZ = null;
                                }
                                String conversationId = conversation2.getConversationId();
                                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                C1708440uRz c1708440uRzZk1 = C1708430uRy.Zk1(lLIZIZ, conversationId);
                                if (c1708440uRzZk1 != null) {
                                    String strLIZIZ = c1708500uS5.LIZIZ();
                                    if (strLIZIZ != null && (messageLJII = C1745320vPT.LIZ().LJII(conversation2.getConversationId(), strLIZIZ)) != null) {
                                        if (messageLJII.getMsgType() == 7) {
                                            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(messageLJII, true);
                                            if (messageLJII.getDeleted() == 0 && (baseContentLJLIL instanceof TextContent)) {
                                                String text = ((TextContent) baseContentLJLIL).getText();
                                                if (text == null) {
                                                    text = C0FEA.LIZ(R.string.__res_0x7f114b78);
                                                }
                                                c1708440uRzZk1.LJ = text;
                                            }
                                        } else if (messageLJII.getMsgType() != 2 && messageLJII.getMsgType() != 27) {
                                            c1708440uRzZk1.LJ = C0FEA.LIZ(R.string.__res_0x7f114b78);
                                        } else {
                                            c1708440uRzZk1.LJ = C0FEA.LIZ(R.string.__res_0x7f114b71);
                                        }
                                        c1708440uRzZk1.LJFF = Long.valueOf(messageLJII.getCreatedAt());
                                    }
                                    List<Integer> listLIZJ = c1708500uS5.LIZJ();
                                    if (listLIZJ != null) {
                                        if (listLIZJ.contains(0) && listLIZJ.contains(1)) {
                                            c1708440uRzZk1.LJI = 3;
                                        } else if (listLIZJ.contains(0)) {
                                            c1708440uRzZk1.LJI = 1;
                                        } else {
                                            c1708440uRzZk1.LJI = 2;
                                        }
                                    }
                                    ((ArrayList) c1708430uRy.j).add(c1708440uRzZk1);
                                }
                            }
                        }
                    }
                    c1708430uRy.l = ((ArrayList) c1708430uRy.j).size();
                    if (fansGroupBadMemberResponse2 != null && (listLJJLIIIJLJLI = fansGroupBadMemberResponse2.LJJLIIIJLJLI()) != null) {
                        Iterator<T> it = listLJJLIIIJLJLI.iterator();
                        while (it.hasNext()) {
                            Long lLIZIZ2 = ((C20431414qL) it.next()).LIZIZ();
                            String conversationId2 = conversation2.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                            C1708440uRz c1708440uRzZk12 = C1708430uRy.Zk1(lLIZIZ2, conversationId2);
                            if (c1708440uRzZk12 != null) {
                                c1708440uRzZk12.LJI = 0;
                                ((ArrayList) c1708430uRy.i).add(c1708440uRzZk12);
                            }
                        }
                    }
                    c1708430uRy.k = ((ArrayList) c1708430uRy.i).size();
                    if ((!((ArrayList) c1708430uRy.j).isEmpty()) || (!((ArrayList) c1708430uRy.i).isEmpty())) {
                        c1708430uRy.h.setValue(Boolean.TRUE);
                    }
                    c1708430uRy.c.setValue(1);
                }
            }, null);
        }
    }
}
