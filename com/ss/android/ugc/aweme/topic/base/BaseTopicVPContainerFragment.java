package com.ss.android.ugc.aweme.topic.base;

import X.AbstractC1023460cdB;
import X.AbstractC900370ZDs;
import X.C0LOC;
import X.C0Y11;
import X.C0Y1C;
import X.C0Y1L;
import X.C0YVD;
import X.C0YWM;
import X.C0Z7G;
import X.C0ZDU;
import X.C0ZF3;
import X.C1317404yv;
import X.C21629419e5;
import X.C873440Y8d;
import X.C882390Yck;
import X.C882410Ycm;
import X.C890840YqN;
import X.C898510Z6o;
import X.InterfaceC1324000kRv;
import X.InterfaceC890040Yp5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.network.request.TabContainerRequest;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailTabViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public abstract class BaseTopicVPContainerFragment extends AbstractC900370ZDs implements InterfaceC1324000kRv, C0Z7G, C0Y11, InterfaceC890040Yp5 {
    public boolean h;
    public TabContainerRequest k;
    public FeedModel l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f13635m;
    public a0 n;
    public C882410Ycm o;
    public boolean p;
    public boolean q;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f13636t;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1039));
    public int j = 1;
    public boolean r = true;
    public final int s = 5;

    public abstract MutableLiveData<C898510Z6o> CV();

    public abstract void EV();

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
    }

    @Override // X.C0Z7G
    public final boolean d0() {
        return true;
    }

    @Override // X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/topic/base/BaseTopicVPContainerFragment";
    }

    @Override // X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTopicVPContainerFragment";
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    public final TopicDetailTabViewModel AV() {
        return (TopicDetailTabViewModel) this.g.getValue();
    }

    @Override // X.AbstractC900370ZDs, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.p = false;
        JV();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.p = true;
        JV();
    }

    public final void FV() {
        this.h = false;
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(false);
        }
        if (this.j == 1) {
            DmtStatusView dmtStatusView = this.f13635m;
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
                return;
            }
            return;
        }
        C0ZF3 c0zf32 = this.e;
        if (c0zf32 == null) {
            return;
        }
        c0zf32.LJJJJL();
    }

    @Override // X.C0Z7G
    public final void loadMore() {
        if (isViewValid() && !this.h) {
            if (!this.r) {
                C0ZF3 c0zf3 = this.e;
                if (c0zf3 != null) {
                    c0zf3.LJJIJ(false);
                    return;
                }
                return;
            }
            EV();
        }
    }

    public final TabContainerRequest BV() {
        int i;
        ChallengeDetailParam challengeDetailParamUV = uV();
        TabContainerRequest tabContainerRequest = new TabContainerRequest();
        if (challengeDetailParamUV.isHashTag()) {
            tabContainerRequest.hashtagName = challengeDetailParamUV.getCid();
            tabContainerRequest.queryType = 1;
        } else {
            tabContainerRequest.challengeId = challengeDetailParamUV.getCid();
            tabContainerRequest.queryType = 0;
        }
        tabContainerRequest.enterFrom = challengeDetailParamUV.getEnterFrom();
        tabContainerRequest.fromGroupId = challengeDetailParamUV.getAwemeId();
        if (C0ZDU.LIZ()) {
            i = 12;
        } else {
            i = 10;
        }
        tabContainerRequest.count = i;
        return tabContainerRequest;
    }

    public final void GV() {
        if (!isViewValid()) {
            return;
        }
        this.h = false;
        if (this.j == 1) {
            DmtStatusView dmtStatusView = this.f13635m;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
                return;
            }
            return;
        }
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 == null) {
            return;
        }
        c0zf3.showLoadMoreError(new Exception("load error"));
    }

    public final void JV() {
        if (this.p) {
            if (this.q) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ZDo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        a0 a0Var = this.a.n;
                        if (a0Var != null) {
                            a0Var.LJIILL();
                        }
                    }
                });
            }
        } else {
            if (!this.q) {
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ZDp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var = this.a.n;
                    if (a0Var != null) {
                        a0Var.LJIILJJIL();
                    }
                }
            });
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // X.InterfaceC890040Yp5
    public final AbstractC1023460cdB<Object, Object> LJIIZILJ() {
        CachalotContext cachalotContext;
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
        } else {
            cachalotContext = null;
        }
        TabContainerRequest tabContainerRequest = this.k;
        if (cachalotContext != null && tabContainerRequest != null) {
            AV().getClass();
            Map mapCl1 = TopicDetailTabViewModel.cl1(tabContainerRequest);
            Intrinsics.checkNotNull(mapCl1, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
            return new C882390Yck(cachalotContext, TypeIntrinsics.asMutableMap(mapCl1)).f2612m;
        }
        return new C0YWM(cachalotContext);
    }

    public final int zV() {
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        FeedModel feedModel = this.l;
        if (feedModel != null && (businessConfigJson = feedModel.getBusinessConfigJson()) != null && (asJsonObject = businessConfigJson.getAsJsonObject("next_page")) != null && (jsonElement = asJsonObject.get("cursor")) != null) {
            return jsonElement.getAsInt();
        }
        return 0;
    }

    @Override // X.AbstractC900370ZDs
    public final void onLoadSuccess() {
        List<FeedStructModel> flatList;
        if (!isViewValid()) {
            return;
        }
        super.onLoadSuccess();
        this.h = false;
        DmtStatusView dmtStatusView = this.f13635m;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (this.j == 1) {
            C0ZF3 c0zf3 = this.e;
            if (c0zf3 != null) {
                c0zf3.LJJJJJL(true);
            }
            TopicDetailTabViewModel topicDetailTabViewModelAV = AV();
            String labelName = o2();
            topicDetailTabViewModelAV.getClass();
            Intrinsics.checkNotNullParameter(labelName, "labelName");
            FeedModel feedModelBl1 = topicDetailTabViewModelAV.bl1(labelName);
            if (feedModelBl1 == null || (flatList = feedModelBl1.getFlatList()) == null || flatList.isEmpty()) {
                FV();
            }
        }
        TopicDetailTabViewModel topicDetailTabViewModelAV2 = AV();
        String labelName2 = o2();
        topicDetailTabViewModelAV2.getClass();
        Intrinsics.checkNotNullParameter(labelName2, "labelName");
        FeedModel feedModelBl12 = topicDetailTabViewModelAV2.bl1(labelName2);
        if (feedModelBl12 != null && feedModelBl12.hasMore()) {
            C0ZF3 c0zf32 = this.e;
            if (c0zf32 != null) {
                c0zf32.LJJJJLI();
                return;
            }
            return;
        }
        C0ZF3 c0zf33 = this.e;
        if (c0zf33 == null) {
            return;
        }
        c0zf33.LJJJJL();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Ycm] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0YlG] */
    @Override // X.AbstractC900370ZDs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xV() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment.xV():void");
    }

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment
    public final void setUserVisibleHintCompat(boolean z) {
        if (z) {
            this.p = true;
            JV();
        } else {
            this.p = false;
            JV();
        }
        super.setUserVisibleHintCompat(z);
    }

    @Override // X.AbstractC900410ZDw
    public void initView(View view) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._022_res_0x7f0ab00a);
        this.f13635m = dmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d31f7, this.f13635m, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d31f8, this.f13635m, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS40S0100000_2(this, 4338));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            builderCreateDefaultBuilder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        Context context = getContext();
        if (context != null && C0ZDU.LIZ != 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ey4);
            final int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618aa)};
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new Drawable(iArr) { // from class: X.04As
                public final int[] LIZ;
                public final int LIZIZ;
                public final Paint LIZJ;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -2;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i) {
                    this.LIZJ.setAlpha(i);
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                    this.LIZJ.setColorFilter(colorFilter);
                }

                {
                    Intrinsics.checkNotNullParameter(iArr, "colors");
                    this.LIZ = iArr;
                    this.LIZIZ = 0;
                    this.LIZJ = new Paint();
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    float[] fArr;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Rect bounds = getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    int i = bounds.left;
                    float f = i;
                    float f2 = bounds.top;
                    float f3 = i;
                    float f4 = bounds.bottom;
                    int[] iArr2 = this.LIZ;
                    if (iArr2.length == 3) {
                        fArr = new float[]{0.0f, (this.LIZIZ - r5) / (r4 - r5), 1.0f};
                    } else {
                        fArr = new float[]{0.0f, 1.0f};
                    }
                    this.LIZJ.setShader(new LinearGradient(f, f2, f3, f4, iArr2, fArr, Shader.TileMode.MIRROR));
                    canvas.drawRect(bounds, this.LIZJ);
                }
            });
        }
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_");
            sb.append(o2());
            searchFluencyMonitorLIZ.gl1(StringBuilderCache.release(sb));
        }
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 event) {
        FragmentActivity activity;
        String str;
        int i;
        C0ZF3 c0zf3;
        FeedModel feedModel;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem;
        Object data;
        Integer type;
        String aid;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getView() != null && isViewValid() && isVisible() && getUserVisibleHint() && (activity = getActivity()) != null && activity.hashCode() == event.LJIJJ && event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj;
                if (event.LJIIJ && (c0zf3 = this.e) != null && (feedModel = c0zf3.s) != null && (flatList = feedModel.getFlatList()) != null) {
                    Iterator<T> it = flatList.iterator();
                    while (it.hasNext() && (businessDataItem = (feedStructModel = (FeedStructModel) it.next()).getBusinessDataItem()) != null && (data = businessDataItem.getData()) != null) {
                        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem2 != null && (type = businessDataItem2.getType()) != null && type.intValue() == 1) {
                            TopicVideoCardStruct topicVideoCardStruct = (TopicVideoCardStruct) GsonUtil.fromJson(GsonUtil.toJson(data), TopicVideoCardStruct.class);
                            if (topicVideoCardStruct == null) {
                                break;
                            }
                            if (topicVideoCardStruct.getAweme() != null) {
                                Aweme aweme2 = topicVideoCardStruct.getAweme();
                                if (aweme2 != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                                    HV(event.LIZLLL, event.LJIJJ, feedStructModel);
                                }
                            } else if (topicVideoCardStruct.getAwemeList() != null && (awemeList = topicVideoCardStruct.getAwemeList()) != null) {
                                Iterator<T> it2 = awemeList.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    } else if (Intrinsics.areEqual(((Aweme) it2.next()).getAid(), aweme.getAid())) {
                                        HV(event.LIZLLL, event.LJIJJ, feedStructModel);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean z = !event.LJIIIZ;
                String str2 = event.LIZLLL;
                long j = event.LJFF;
                if (!TextUtils.equals(str2, "general_search") && !TextUtils.equals(str2, "challenge")) {
                    IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
                    C0Y1L.LIZIZ().LIZLLL(null);
                    if (iPlayerManagerLIZ != null) {
                        iPlayerManagerLIZ.release();
                    }
                    int i2 = C0YVD.LIZJ;
                    C0LOC.LIZ.LIZIZ(iPlayerManagerLIZ);
                    return;
                }
                if (aweme != null) {
                    if (this.o != null) {
                        str = "key_container_challenge";
                    } else {
                        str = null;
                    }
                    String strLIZ = p.LIZ(str, aweme.getAid());
                    q qVar = q.a.LIZ;
                    p pVarLIZJ = qVar.LIZJ(strLIZ);
                    if (pVarLIZJ == null) {
                        pVarLIZJ = new p(aweme, new C0Y1C(1), strLIZ);
                    }
                    pVarLIZJ.LJI = C0Y1L.LIZIZ().LIZ();
                    C0Y1L.LIZIZ().LIZLLL(null);
                    if (z) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                    pVarLIZJ.LIZIZ = i;
                    pVarLIZJ.LIZLLL = j;
                    qVar.LIZLLL(pVarLIZJ, strLIZ);
                }
            }
        }
    }

    public final void KV(String str, a0 a0Var) {
        C0ZF3 c0zf3;
        if (a0Var != null && (c0zf3 = this.e) != null && c0zf3.b != null) {
            View viewLJJI = LJJI();
            Intrinsics.checkNotNullExpressionValue(viewLJJI, "getScrollableView(...)");
            a0Var.LJII = new SearchHittingArea(viewLJJI, a0Var);
        }
    }

    public final void IV(int i, TabContainerRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.j = i;
        this.k = request;
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                AV().getClass();
                cachalotContext.LIZJ("requestMap", TopicDetailTabViewModel.cl1(request));
            }
        }
        AV().dl1(o2(), request);
    }

    @Override // X.AbstractC900370ZDs, X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AV().Yk1().observe(this, new C1317404yv(new ALambdaS905S0100000_21(this, 216)));
        ((LiveData) AV().e.getValue()).observe(this, new C1317404yv(new ALambdaS905S0100000_21(this, 217)));
        CV().observe(this, new C1317404yv(new ALambdaS905S0100000_21(this, 218)));
    }

    public final void HV(String str, int i, FeedStructModel feedStructModel) {
        C0ZF3 c0zf3;
        FragmentActivity activity;
        if (this.e != null) {
            if (!C873440Y8d.LIZ || i == -1 || ((activity = getActivity()) != null && activity.hashCode() == i)) {
                if ((TextUtils.equals(str, "general_search") || TextUtils.equals(str, "challenge")) && (c0zf3 = this.e) != null) {
                    c0zf3.h(feedStructModel);
                }
            }
        }
    }
}
