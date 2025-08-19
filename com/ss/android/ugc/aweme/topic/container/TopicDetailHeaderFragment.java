package com.ss.android.ugc.aweme.topic.container;

import X.AbstractC1329820kbJ;
import X.AbstractC900370ZDs;
import X.C0Z68;
import X.C0ZF3;
import X.C1220130hkO;
import X.C1286704ty;
import X.C1329740kbB;
import X.C513210Jxk;
import X.C900420ZDx;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.topic.base.BaseTopicViewModel;
import com.ss.android.ugc.aweme.topic.network.request.HeaderContainerRequest;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailHeaderViewModel;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class TopicDetailHeaderFragment extends AbstractC900370ZDs {
    public static final /* synthetic */ int l = 0;
    public FrameLayout g;
    public Map<String, String> h;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1041));
    public final List<AbstractC1329820kbJ> k = new ArrayList();

    @Override // X.AbstractC900370ZDs
    public final String getContainerId() {
        return "detail";
    }

    @Override // X.AbstractC900410ZDw
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d31fb;
    }

    @Override // X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/topic/container/TopicDetailHeaderFragment";
    }

    @Override // X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TopicDetailHeaderFragment";
    }

    @Override // X.AbstractC900410ZDw
    public final String o2() {
        return "detail";
    }

    @Override // X.AbstractC900370ZDs
    public final int vV() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.AbstractC900370ZDs
    public final void xV() {
        super.xV();
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(false);
        }
    }

    @Override // X.AbstractC900370ZDs, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            Iterator it = c0zf3.U(C0Z68.class).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJJIJIL();
            }
        }
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            Iterator it = c0zf3.U(C0Z68.class).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJIL();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            Iterator it = c0zf3.U(C0Z68.class).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJIJJLI();
            }
        }
    }

    @Subscribe
    public final void onHeaderRetryEvent(C1286704ty event) {
        View view;
        Map<String, String> map;
        NextLiveData<Challenge> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(event, "event");
        TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(getActivity());
        if ((topicDetailViewModelLIZ == null || (nextLiveDataYk1 = topicDetailViewModelLIZ.Yk1()) == null || nextLiveDataYk1.getValue() == null) && (view = getView()) != null && view.getVisibility() == 0 && (map = this.h) != null) {
            ((TopicDetailHeaderViewModel) this.j.getValue()).bl1(map);
        }
    }

    @Override // X.AbstractC900410ZDw
    public final void initView(View view) throws Resources.NotFoundException {
        float dimension;
        Resources resources;
        NextLiveData<Challenge> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_t_res_0x7f0a19cf);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klk);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((ArrayList) this.k).add(new C1329740kbB(this.g, activity));
            Iterator it = ((ArrayList) this.k).iterator();
            while (it.hasNext()) {
                getLifecycle().addObserver((AbstractC1329820kbJ) it.next());
            }
            TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ != null && (nextLiveDataYk1 = topicDetailViewModelLIZ.Yk1()) != null) {
                nextLiveDataYk1.observe(activity, new AObjectS159S0100000_21(this, 354));
            }
        }
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            dimension = resources.getDimension(R.dimen.__res_0x7f070a18);
        } else {
            dimension = 0.0f;
        }
        view.setMinimumHeight((int) (dimension + C1220130hkO.LIZIZ(getContext())));
    }

    @Override // X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TopicDetailViewModel topicDetailViewModelLIZ;
        NextLiveData<Boolean> nextLiveDataAl1;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            c0zf3.LJJIL(false);
        }
        ((BaseTopicViewModel) this.j.getValue()).Yk1().observe(this, new C513210Jxk(new ALambdaS905S0100000_21(this, 219)));
        ((LiveData) ((BaseTopicViewModel) this.j.getValue()).e.getValue()).observe(this, new C513210Jxk(new ALambdaS905S0100000_21(this, 220)));
        ((LiveData) ((TopicDetailHeaderViewModel) this.j.getValue()).f.getValue()).observe(this, new C513210Jxk(new ALambdaS905S0100000_21(this, 221)));
        ChallengeDetailParam challengeDetailParamUV = uV();
        HeaderContainerRequest headerContainerRequest = new HeaderContainerRequest();
        if (challengeDetailParamUV.isHashTag()) {
            headerContainerRequest.hashtagName = challengeDetailParamUV.getCid();
            headerContainerRequest.queryType = 1;
        } else {
            headerContainerRequest.challengeId = challengeDetailParamUV.getCid();
            headerContainerRequest.queryType = 0;
        }
        headerContainerRequest.enterFrom = challengeDetailParamUV.getEnterFrom();
        headerContainerRequest.recAgeStage = AccountProxyService.userService().getCurUser().recommendAgeStage;
        headerContainerRequest.clickReason = challengeDetailParamUV.getClickReason();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), headerContainerRequest);
        Iterator<String> itKeys = jSONObjectAnyToJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObjectAnyToJSONObject.get(next).toString());
        }
        this.h = linkedHashMap;
        ((TopicDetailHeaderViewModel) this.j.getValue()).bl1(linkedHashMap);
        C0ZF3 c0zf32 = this.e;
        if (c0zf32 != null && (view2 = c0zf32.b) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cj)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (topicDetailViewModelLIZ = C900420ZDx.LIZ(activity)) != null && (nextLiveDataAl1 = topicDetailViewModelLIZ.al1()) != null) {
            nextLiveDataAl1.observe(this, new AObjectS159S0100000_21(this, 355));
        }
    }

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
