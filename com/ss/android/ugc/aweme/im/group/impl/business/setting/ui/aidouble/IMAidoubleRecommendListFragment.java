package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0XH9;
import X.C1723450uqC;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class IMAidoubleRecommendListFragment extends IMBaseFragment implements C0XH9<AIDoubleShowModel> {
    public final Lazy g;
    public final Lazy h;
    public View j;
    public View k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10628m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Conversation f10629t;
    public HashMap<String, String> u;
    public boolean v;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "IMAidoubleRecommendListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1876;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/aidouble/IMAidoubleRecommendListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMAidoubleRecommendListFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<AIDoubleShowModel> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<AIDoubleShowModel> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<AIDoubleShowModel> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        initData();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = (DmtStatusView) this.g.getValue();
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public IMAidoubleRecommendListFragment() {
        super(null, null);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 218));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 217));
        this.l = "";
        this.f10628m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
    }

    public final void initData() {
        long conversationShortId;
        String conversationId;
        showLoading();
        Conversation conversation = this.f10629t;
        if (conversation != null) {
            conversationShortId = conversation.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        Conversation conversation2 = this.f10629t;
        if (conversation2 == null || (conversationId = conversation2.getConversationId()) == null) {
            conversationId = "";
        }
        AIDoubleManageUtils.LIZJ(conversationShortId, conversationId, this.f10628m, this.n, null, new ALambdaS892S0100000_8(this, 209));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("enter_from");
            String str = "";
            if (string == null) {
                string = "";
            }
            this.f10628m = string;
            String string2 = arguments.getString("enter_method");
            if (string2 == null) {
                string2 = "";
            }
            this.n = string2;
            String string3 = arguments.getString("source");
            if (string3 == null) {
                string3 = "";
            }
            this.o = string3;
            String string4 = arguments.getString(MiPushMessage.KEY_CONTENT);
            if (string4 == null) {
                string4 = "";
            }
            this.p = string4;
            String string5 = arguments.getString("task_id");
            if (string5 == null) {
                string5 = "";
            }
            this.q = string5;
            String string6 = arguments.getString("task_token");
            if (string6 == null) {
                string6 = "";
            }
            this.r = string6;
            String string7 = arguments.getString("task_group");
            if (string7 == null) {
                string7 = "";
            }
            this.s = string7;
            String string8 = arguments.getString("conversation_id");
            if (string8 != null) {
                str = string8;
            }
            this.l = str;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", this.f10628m);
        map.put("enter_method", this.n);
        map.put("source", this.o);
        map.put(MiPushMessage.KEY_CONTENT, this.p);
        map.put("task_id", this.q);
        map.put("task_token", this.r);
        map.put("task_group", this.s);
        map.put("conversation_id", this.l);
        this.u = map;
        this.f10629t = C1723450uqC.LIZ().LJII(this.l);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(contextRequireContext);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) this.g.getValue();
        if (dmtStatusView != null) {
            dmtStatusView.reset();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
