package com.ss.android.ugc.aweme.im.group.impl.business.collect.view;

import X.C0BIK;
import X.C1019740cXB;
import X.C1723450uqC;
import X.C1731790v3e;
import X.C1745320vPT;
import X.C1847060y3Z;
import X.C563850LxE;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC398260Fcj;
import X.InterfaceC549900Laj;
import Y.ACListenerS43S0100000_6;
import Y.ASListenerS10S0200000_34;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatContentListFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.AccessibilityTouchRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.widget.WrapGridLayoutManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatContentListFragment extends AmeBaseFragment implements InterfaceC1512505pI, InterfaceC1017920cUF, InterfaceC398260Fcj, InterfaceC549900Laj {
    public static final List<Integer> l = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 12, 105, 77, 27, 30, 2, 141, 153, 150});
    public AccessibilityTouchRecyclerView d;
    public DmtStatusView e;
    public Message h;
    public final /* synthetic */ C1847060y3Z c = new C1847060y3Z(0);
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 487));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 790));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 791));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 792));

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.c.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/collect/view/ChatContentListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChatContentListFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @Override // X.InterfaceC549900Laj
    public final String q7() {
        return "chat_content";
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        ChatContentViewModel chatContentViewModelWV = wV();
        if (chatContentViewModelWV != null) {
            return chatContentViewModelWV.w;
        }
        return false;
    }

    public final C1731790v3e vV() {
        return (C1731790v3e) this.j.getValue();
    }

    public final ChatContentViewModel wV() {
        return (ChatContentViewModel) this.k.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        ChatContentViewModel chatContentViewModelWV = wV();
        if (chatContentViewModelWV != null && !chatContentViewModelWV.u && chatContentViewModelWV.w) {
            chatContentViewModelWV.u = true;
            chatContentViewModelWV.el1().LIZLLL(chatContentViewModelWV.p);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        ChatContentViewModel chatContentViewModelWV = wV();
        if (chatContentViewModelWV != null && !chatContentViewModelWV.u && chatContentViewModelWV.w) {
            chatContentViewModelWV.u = true;
            chatContentViewModelWV.el1().LIZLLL(chatContentViewModelWV.p);
        }
    }

    public final void initData() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<String> mutableLiveData4;
        ChatContentViewModel chatContentViewModelWV = wV();
        if (chatContentViewModelWV != null) {
            chatContentViewModelWV.init();
        }
        ChatContentViewModel chatContentViewModelWV2 = wV();
        if (chatContentViewModelWV2 != null && (mutableLiveData4 = chatContentViewModelWV2.d) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new C0BIK(new ALambdaS918S0100000_34(this, 755)));
        }
        ChatContentViewModel chatContentViewModelWV3 = wV();
        if (chatContentViewModelWV3 != null && (mutableLiveData3 = chatContentViewModelWV3.h) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C0BIK(new ALambdaS918S0100000_34(this, 756)));
        }
        ChatContentViewModel chatContentViewModelWV4 = wV();
        if (chatContentViewModelWV4 != null && (mutableLiveData2 = chatContentViewModelWV4.f) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C0BIK(new ALambdaS918S0100000_34(this, 757)));
        }
        ChatContentViewModel chatContentViewModelWV5 = wV();
        if (chatContentViewModelWV5 != null && (mutableLiveData = chatContentViewModelWV5.g) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C0BIK(new ALambdaS918S0100000_34(this, 758)));
        }
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ChatContentViewModel chatContentViewModelWV = wV();
        if (chatContentViewModelWV != null) {
            chatContentViewModelWV.y = enterFrom;
        }
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ChatContentViewModel chatContentViewModelWV = wV();
        if (chatContentViewModelWV != null) {
            chatContentViewModelWV.z = enterMethod;
        }
    }

    public final View uV(int i, boolean z) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d1b3b, null, false);
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText(i);
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText("暂无内容");
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1a8e, viewGroup, false);
        ChatContentViewModel chatContentViewModelWV = wV();
        String str = "";
        if (chatContentViewModelWV != null) {
            Bundle arguments = getArguments();
            if (arguments == null || (string2 = arguments.getString("enter_from")) == null) {
                string2 = "";
            }
            chatContentViewModelWV.y = string2;
        }
        ChatContentViewModel chatContentViewModelWV2 = wV();
        if (chatContentViewModelWV2 != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("enter_method")) != null) {
                str = string;
            }
            chatContentViewModelWV2.z = str;
        }
        wV();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dfc);
        AccessibilityTouchRecyclerView accessibilityTouchRecyclerView = (AccessibilityTouchRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        accessibilityTouchRecyclerView.setLayoutManager(new WrapGridLayoutManager(accessibilityTouchRecyclerView.getContext(), 3));
        accessibilityTouchRecyclerView.addItemDecoration(new C563850LxE());
        accessibilityTouchRecyclerView.setAdapter(vV());
        Intrinsics.checkNotNull(accessibilityTouchRecyclerView);
        accessibilityTouchRecyclerView.addOnScrollListener(new C1019740cXB(accessibilityTouchRecyclerView, this, 3));
        accessibilityTouchRecyclerView.addOnScrollListener(new ASListenerS10S0200000_34(accessibilityTouchRecyclerView, this, 3));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.d = accessibilityTouchRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        View viewUV = uV(R.string.__res_0x7f115413, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewUV, new ACListenerS43S0100000_6(this, 501));
        builderCreateDefaultBuilder.setErrorView(viewUV);
        builderCreateDefaultBuilder.setEmptyView(uV(R.string.__res_0x7f114274, false));
        DmtStatusView dmtStatusView = this.e;
        Message lastMessage = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII((String) this.f.getValue());
        String str2 = (String) this.g.getValue();
        if (str2 != null && str2.length() != 0) {
            C1745320vPT.LIZ().LJIIIIZZ((String) this.f.getValue(), (String) this.g.getValue(), new IRequestListener<Message>() { // from class: X.0v3f
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    ChatContentListFragment chatContentListFragment = this.a;
                    chatContentListFragment.h = message;
                    ChatContentViewModel chatContentViewModelWV3 = chatContentListFragment.wV();
                    if (chatContentViewModelWV3 != null) {
                        chatContentViewModelWV3.o = this.a.h;
                    }
                    this.a.initData();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Message lastMessage2;
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_COLLECT;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get current message from uuid: ");
                    sb.append((String) this.a.g.getValue());
                    sb.append(" failed: ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    ChatContentViewModel chatContentViewModelWV3 = this.a.wV();
                    if (chatContentViewModelWV3 != null) {
                        Conversation conversation = conversationLJII;
                        if (conversation != null) {
                            lastMessage2 = conversation.getLastMessage();
                        } else {
                            lastMessage2 = null;
                        }
                        chatContentViewModelWV3.o = lastMessage2;
                    }
                    this.a.initData();
                }
            });
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        ChatContentViewModel chatContentViewModelWV3 = wV();
        if (chatContentViewModelWV3 != null) {
            if (conversationLJII != null) {
                lastMessage = conversationLJII.getLastMessage();
            }
            chatContentViewModelWV3.o = lastMessage;
        }
        initData();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
