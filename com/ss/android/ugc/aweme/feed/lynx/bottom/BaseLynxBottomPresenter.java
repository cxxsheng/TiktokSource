package com.ss.android.ugc.aweme.feed.lynx.bottom;

import X.C1321400kNj;
import X.C16EO;
import X.C1972707hK;
import Y.ACListenerS65S0100000_28;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter;
import com.ss.android.ugc.aweme.feed.lynx.bottom.BaseRawData;
import com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletRawData;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class BaseLynxBottomPresenter<T extends BaseRawData> extends VideoBottomFeedPresenter {
    public IBulletContainer p;
    public String q;
    public IKitViewService s;

    /* renamed from: t, reason: collision with root package name */
    public String f9914t;

    /* renamed from: m, reason: collision with root package name */
    public final String f9913m = "";
    public final C1321400kNj n = new IBulletLifeCycle.Base(this) { // from class: X.0kNj
        public final /* synthetic */ BaseLynxBottomPresenter<T> a;

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion params) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        {
            this.a = this;
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onKitViewCreate(uri, iKitViewService);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLoadFail(uri, e);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            String sessionId;
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadStart(uri, iBulletContainer);
            BaseLynxBottomPresenter<T> baseLynxBottomPresenter = this.a;
            baseLynxBottomPresenter.p = iBulletContainer;
            if (iBulletContainer != null) {
                sessionId = iBulletContainer.getSessionId();
            } else {
                sessionId = null;
            }
            baseLynxBottomPresenter.q = sessionId;
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onRuntimeReady(Uri uri, final IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onRuntimeReady(uri, iKitViewService);
            Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
            final BaseLynxBottomPresenter<T> baseLynxBottomPresenter = this.a;
            handlerLIZIZ.post(new Runnable() { // from class: X.0kNl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String sessionId;
                    BaseLynxBottomPresenter<T> baseLynxBottomPresenter2 = baseLynxBottomPresenter;
                    IKitViewService iKitViewService2 = iKitViewService;
                    baseLynxBottomPresenter2.s = iKitViewService2;
                    if (iKitViewService2 != null) {
                        sessionId = iKitViewService2.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    baseLynxBottomPresenter2.f9914t = sessionId;
                    baseLynxBottomPresenter.LJJIZ();
                }
            });
        }
    };
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new Function0<BulletContainerView>(this) { // from class: com.ss.android.ugc.aweme.feed.lynx.bottom.BaseLynxBottomPresenter$bulletContainerView$2
        public final /* synthetic */ BaseLynxBottomPresenter<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ BulletContainerView invoke() {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getView(), R.id.ifg);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
            return (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    });
    public final List<IEvent> r = new ArrayList();

    public abstract void LJJJ();

    public Bundle LJJJIL() {
        return null;
    }

    public abstract String LJJJJ();

    public abstract PlayletRawData LJJJJI();

    public abstract void LJJJJIZL();

    public abstract void LJJJJJL();

    public String LJJJI() {
        return this.f9913m;
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    public final void LJJIJL() {
        QExecutor.INSTANCE.main().post(new Runnable(this) { // from class: X.0kNf
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseLynxBottomPresenter<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = this.a.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final BaseLynxBottomPresenter<T> baseLynxBottomPresenter = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0kNe
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            Object obj;
                            String aid;
                            Long l;
                            baseLynxBottomPresenter.getClass();
                            baseLynxBottomPresenter.LJJJJJL();
                            BaseLynxBottomPresenter<T> baseLynxBottomPresenter2 = baseLynxBottomPresenter;
                            String str = "";
                            if (!Intrinsics.areEqual(baseLynxBottomPresenter2.LJJJI(), "")) {
                                String strLJJIIZ = C16EO.LJJIIZ(0, baseLynxBottomPresenter2.g);
                                if (strLJJIIZ == null) {
                                    strLJJIIZ = "";
                                }
                                String str2 = baseLynxBottomPresenter2.h;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                String strLJJJI = baseLynxBottomPresenter2.LJJJI();
                                Aweme aweme = baseLynxBottomPresenter2.g;
                                if (aweme == null || (aid = aweme.getAid()) == null) {
                                    aid = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                Aweme aweme2 = baseLynxBottomPresenter2.g;
                                if (aweme2 != null) {
                                    l = aweme2.authorUserId;
                                } else {
                                    l = null;
                                }
                                C1320800kMl.LJ(str2, strLJJJI, aid, String.valueOf(l), "2", strLJJIIZ, null, new ALambdaS912S0100000_28(baseLynxBottomPresenter2, (BaseLynxBottomPresenter<BaseRawData>) 112));
                            }
                            BaseLynxBottomPresenter<T> baseLynxBottomPresenter3 = baseLynxBottomPresenter;
                            JSONObject jSONObject = new JSONObject();
                            VideoBottomFeedPresenter videoBottomFeedPresenter = baseLynxBottomPresenter;
                            MobTracker mobTracker = MobTracker.INSTANCE;
                            String str3 = videoBottomFeedPresenter.h;
                            if (str3 != null) {
                                str = str3;
                            }
                            Aweme aweme3 = videoBottomFeedPresenter.g;
                            mobTracker.getClass();
                            Map mapLJII = MobTracker.LJII(aweme3, str, false);
                            if (mapLJII == null || (obj = mapLJII.get("play_video_method")) == null) {
                                obj = "top1";
                            }
                            jSONObject.put("data", obj);
                            baseLynxBottomPresenter3.getClass();
                            ((ArrayList) baseLynxBottomPresenter3.r).add(new C1321390kNi("page_selected", jSONObject));
                            baseLynxBottomPresenter3.LJJIZ();
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    public final void LJJIJLIJ() {
        QExecutor.INSTANCE.main().post(new Runnable(this) { // from class: X.0kNh
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseLynxBottomPresenter<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = this.a.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final BaseLynxBottomPresenter<T> baseLynxBottomPresenter = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0kNg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            BaseLynxBottomPresenter<T> baseLynxBottomPresenter2 = baseLynxBottomPresenter;
                            baseLynxBottomPresenter2.getClass();
                            ((ArrayList) baseLynxBottomPresenter2.r).add(new C1321390kNi("page_unselected", null));
                            baseLynxBottomPresenter2.LJJIZ();
                        }
                    });
                }
            }
        });
    }

    public final void LJJIZ() throws JSONException {
        if (this.f9914t != null && this.s != null) {
            for (IEvent iEvent : this.r) {
                IKitViewService iKitViewService = this.s;
                if (iKitViewService != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("event_name", iEvent.getName());
                    if (iEvent.getParams() != null) {
                        jSONObject.put("data", iEvent.getParams());
                    }
                    iKitViewService.sendEvent("notification", jSONObject);
                }
            }
            ((ArrayList) this.r).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    public final void LJJIJIIJIL(Fragment fragment) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0kNk
                public final /* synthetic */ BaseLynxBottomPresenter<T> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ((BulletCardView) this.a.o.getValue()).release();
                }

                {
                    this.a = this;
                }
            });
        }
    }

    public final void LJJJJL(final JSONObject jsonObject) {
        IBulletContainer iBulletContainer;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (this.q != null && (iBulletContainer = this.p) != null) {
            iBulletContainer.onEvent(new IEvent(jsonObject) { // from class: X.0kNm
                public final String LIZ = "notification";
                public final JSONObject LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    this.LIZIZ = jsonObject;
                }
            });
        }
    }

    public final void LJJIL(BaseRawData baseRawData) {
        String authorUid;
        String groupId;
        String aid;
        boolean z;
        Intrinsics.checkNotNullParameter(baseRawData, "<this>");
        Aweme aweme = this.g;
        Integer numValueOf = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        baseRawData.setAuthorId(authorUid);
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            groupId = aweme2.getGroupId();
        } else {
            groupId = null;
        }
        baseRawData.setGroupId(groupId);
        Aweme aweme3 = this.g;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        baseRawData.setOutAid(aid);
        baseRawData.setPreviousPage(this.h);
        Aweme aweme4 = this.g;
        if (aweme4 != null) {
            numValueOf = Integer.valueOf(aweme4.getAwemeType());
        }
        baseRawData.setAwemeType(numValueOf);
        VideoItemParams videoItemParams = this.i;
        if (videoItemParams != null) {
            z = videoItemParams.isInFlowFeed;
        } else {
            z = false;
        }
        baseRawData.setMini(z);
        baseRawData.setLogPb(C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.g)));
        baseRawData.setFrom(this.h);
    }

    @Override // com.ss.android.ugc.aweme.feed.lynx.bottom.VideoBottomFeedPresenter
    public void LJJIJIL(QModel qModel) {
        String aid;
        String json;
        String authorUid = null;
        this.f9914t = null;
        this.s = null;
        Uri.Builder builderBuildUpon = Uri.parse(LJJJJ()).buildUpon();
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("gid", aid).appendQueryParameter("from", this.h);
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("author_id", authorUid).appendQueryParameter("previous_page", this.h);
        BulletCardView bulletCardView = (BulletCardView) this.o.getValue();
        try {
            Gson gson = new Gson();
            PlayletRawData playletRawDataLJJJJI = LJJJJI();
            Intrinsics.checkNotNull(playletRawDataLJJJJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.lynx.bottom.BaseRawData");
            LJJIL(playletRawDataLJJJJI);
            json = gson.toJson(playletRawDataLJJJJI);
            json.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ly.bot.bas64", "gtem", "java/lang/Exception", ProfileManager.VERSION);
            Gson gson2 = new GsonHolder().LIZ;
            PlayletRawData playletRawDataLJJJJI2 = LJJJJI();
            Intrinsics.checkNotNull(playletRawDataLJJJJI2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.lynx.bottom.BaseRawData");
            LJJIL(playletRawDataLJJJJI2);
            json = GsonProtectorUtils.toJson(gson2, playletRawDataLJJJJI2);
            json.toString();
        }
        LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(json);
        Uri uriOldToNew = BulletUriBuilder.oldToNew(String.valueOf(builderAppendQueryParameter2));
        Bundle bundleLJJJIL = LJJJIL();
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
        bulletCardView.loadUri(uriOldToNew, bundleLJJJIL, contextProviderFactory, this.n);
        VideoItemParams videoItemParams = this.i;
        if (videoItemParams != null && videoItemParams.isInFlowFeed) {
            LJJIJL();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.o.getValue(), new ACListenerS65S0100000_28(this, 37));
    }
}
