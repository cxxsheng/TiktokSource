package com.ss.android.ugc.aweme.topic.search.inflow;

import X.C0LMC;
import X.C1024360ced;
import X.C1344930kzg;
import X.C1350040l7v;
import X.C16EO;
import X.C18DL;
import X.C18DT;
import X.C19516511Hc;
import X.C1979607iR;
import X.C1HIY;
import X.C1HIZ;
import X.C1HJ7;
import X.C2285191EPy;
import X.C2359791HIw;
import X.C502410JgK;
import X.C779800Ubf;
import X.C781250Ue0;
import X.C861760XkZ;
import X.InterfaceC675460QUr;
import Y.AContinuationS695S0100000_51;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LazySuspend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.shoot.ShootAlbumCallback;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.discover.model.global.ChallengeInfo;
import com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig;
import com.ss.android.ugc.aweme.favorites.api.UserFavoritesApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.topic.ab.SearchChallengeInnerShootTemplateAB;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagModuleClickEvent;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagModuleShowEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class GeneralSearchTopicFragmentPanel extends C0LMC {
    public final Bundle C2;
    public final String C3;
    public IPublishCommonDialogFragment G2;
    public final String G3;
    public FrameLayout H2;
    public final String H3;
    public C1HJ7 P2;
    public final Integer P3;
    public final InflowTopicBottomBarSchemaConfig T2;
    public final BottomBarConfig V2;
    public final String V3;
    public final String b4;
    public final boolean k4;
    public final boolean l4;
    public final List<String> m4;
    public final Lazy n4;
    public final String o3;
    public final Lazy o4;
    public final Map<String, String> p4;
    public int q4;
    public C2285191EPy r4;
    public C19516511Hc s4;
    public final Lazy t4;
    public final String u4;
    public final ShootAlbumCallback v4;
    public PublishCallback w4;
    public final LazySuspend<ICallbackService> x4;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC
    public final void g() {
        super.g();
        C1HJ7 c1hj7 = this.P2;
        if (c1hj7 != null) {
            c1hj7.initContainer();
        }
    }

    public final void B() {
        try {
            if (y() == ComposerType.ALBUM_TYPE) {
                C1344930kzg c1344930kzgV = v(ComposerType.ALBUM_TYPE);
                u(c1344930kzgV);
                C2359791HIw c2359791HIw = C2359791HIw.LIZJ;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c2359791HIw.LJIIJ(context, c1344930kzgV);
                return;
            }
            C1344930kzg c1344930kzgV2 = v(ComposerType.VIDEO_TYPE);
            C2359791HIw c2359791HIw2 = C2359791HIw.LIZJ;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c2359791HIw2.LIZ(context2, c1344930kzgV2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.inf6.gen11", "stpub", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final String w() {
        String title;
        BottomBarConfig bottomBarConfig = this.V2;
        if (bottomBarConfig != null && (title = bottomBarConfig.getTitle()) != null) {
            if (title.length() > 0 && StringsKt__StringsJVMKt.startsWith$default(title, "#", false, 2, null)) {
                String strSubstring = title.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return StringsKt__StringsKt.trim((CharSequence) strSubstring).toString();
            }
            return title;
        }
        return "";
    }

    public final ComposerType y() {
        Aweme currentAweme;
        Integer publishType;
        BottomBarConfig bottomBarConfig = this.V2;
        Integer publishTypeForce = null;
        if (bottomBarConfig != null) {
            ButtonInfo buttonInfo = bottomBarConfig.getButtonInfo();
            if (buttonInfo != null && (publishTypeForce = buttonInfo.getPublishTypeForce()) != null && publishTypeForce.intValue() == 2) {
                return ComposerType.ALBUM_TYPE;
            }
            if (publishTypeForce != null && publishTypeForce.intValue() == 1) {
                return ComposerType.VIDEO_TYPE;
            }
            if (bottomBarConfig != null && (publishType = bottomBarConfig.getPublishType()) != null && publishType.intValue() == 1) {
                return ComposerType.ALBUM_TYPE;
            }
        }
        if (((Boolean) SearchChallengeInnerShootTemplateAB.LIZ.getValue()).booleanValue() && (currentAweme = getCurrentAweme()) != null) {
            C1350040l7v.LIZ.getClass();
            if (C1350040l7v.LJ(currentAweme) != null) {
                return ComposerType.ALBUM_TYPE;
            }
        }
        return ComposerType.VIDEO_TYPE;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        String strLIZJ;
        String strLIZIZ;
        super.onDestroy();
        SearchTagButtonClickEvent searchTagButtonClickEvent = new SearchTagButtonClickEvent();
        searchTagButtonClickEvent.enterFrom(getEventType());
        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(getCurrentAweme()))) {
            strLIZJ = C16EO.LIZJ(getCurrentAweme());
        } else {
            strLIZJ = this.V3;
        }
        searchTagButtonClickEvent.appendCustomParams("author_id", strLIZJ);
        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(getCurrentAweme()))) {
            strLIZIZ = C16EO.LIZIZ(getCurrentAweme());
        } else {
            strLIZIZ = this.b4;
        }
        searchTagButtonClickEvent.groupId(strLIZIZ);
        searchTagButtonClickEvent.appendCustomParams("search_keyword", this.C3);
        SearchTagButtonClickEvent searchTagButtonClickEvent2 = searchTagButtonClickEvent;
        searchTagButtonClickEvent2.LJIL(this.H3);
        searchTagButtonClickEvent2.LJJ(this.o3);
        String strLIZ = C861760XkZ.LIZ(getCurrentAweme());
        if (strLIZ == null) {
            strLIZ = this.G3;
        }
        searchTagButtonClickEvent2.appendCustomParams("token_type", strLIZ);
        searchTagButtonClickEvent2.rank(this.P3);
        searchTagButtonClickEvent2.LJIJJLI(true);
        searchTagButtonClickEvent2.appendCustomParams("button_type", "back");
        searchTagButtonClickEvent2.post();
        CoroutinesUtilsKt.LJIIJJI(new C2434051(null));
        Iterator it = ((ArrayList) this.t4.getValue()).iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).removeOtherParam("topic_search_fake_card_aweme_extra");
        }
    }

    public final void x() {
        String challengeId;
        String challengeId2;
        String challengeId3 = null;
        if (this.q4 == 0) {
            C1HJ7 c1hj7 = this.P2;
            if (c1hj7 != null) {
                c1hj7.LIZ();
            }
            this.q4 = 1;
            BottomBarConfig bottomBarConfig = this.V2;
            if (bottomBarConfig != null) {
                challengeId2 = bottomBarConfig.getChallengeId();
            } else {
                challengeId2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(challengeId2)) {
                try {
                    UserFavoritesApi.RetrofitApi retrofitApi = UserFavoritesApi.LIZ;
                    BottomBarConfig bottomBarConfig2 = this.V2;
                    if (bottomBarConfig2 != null) {
                        challengeId3 = bottomBarConfig2.getChallengeId();
                    }
                    retrofitApi.collectChallenge(challengeId3, 1).continueWith(new AContinuationS695S0100000_51(this, 15), Task.UI_THREAD_EXECUTOR);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.inf6.gen11", "col1", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        C1HJ7 c1hj72 = this.P2;
        if (c1hj72 != null) {
            c1hj72.LIZLLL();
        }
        this.q4 = 0;
        BottomBarConfig bottomBarConfig3 = this.V2;
        if (bottomBarConfig3 != null) {
            challengeId = bottomBarConfig3.getChallengeId();
        } else {
            challengeId = null;
        }
        if (StringExtKt.isNotNullOrEmpty(challengeId)) {
            try {
                UserFavoritesApi.RetrofitApi retrofitApi2 = UserFavoritesApi.LIZ;
                BottomBarConfig bottomBarConfig4 = this.V2;
                if (bottomBarConfig4 != null) {
                    challengeId3 = bottomBarConfig4.getChallengeId();
                }
                retrofitApi2.collectChallenge(challengeId3, 0).continueWith(new AContinuationS695S0100000_51(this, 16), Task.UI_THREAD_EXECUTOR);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.top6.sea.inf6.gen11", "unc1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStageUpdate(C18DT event) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        IPublishCommonDialogFragment iPublishCommonDialogFragment = this.G2;
        if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
            publishCallback.onStageUpdate(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStageUpdateV2(C18DL event) {
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        IPublishCommonDialogFragment iPublishCommonDialogFragment = this.G2;
        if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
            publishCallback.onStageUpdateV2(event.LIZ, event.LIZIZ);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$onCreate$1", f = "GeneralSearchTopicFragmentPanel.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GeneralSearchTopicFragmentPanel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = GeneralSearchTopicFragmentPanel.this;
                this.label = 1;
                if (generalSearchTopicFragmentPanel.A(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$onDestroy$1", f = "GeneralSearchTopicFragmentPanel.kt", i = {}, l = {858}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$onDestroy$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2434051 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int label;

        public C2434051(Continuation<? super C2434051> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GeneralSearchTopicFragmentPanel.this.new C2434051(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = GeneralSearchTopicFragmentPanel.this;
                this.label = 1;
                if (generalSearchTopicFragmentPanel.A(false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        Integer numValueOf;
        int i;
        ChallengeInfo challengeInfo;
        super.onCreate(bundle);
        BottomBarConfig bottomBarConfig = this.V2;
        if (bottomBarConfig != null && (challengeInfo = bottomBarConfig.getChallengeInfo()) != null) {
            numValueOf = Integer.valueOf(challengeInfo.isFavorited());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() != 0 && numValueOf.intValue() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        this.q4 = i;
        Bundle bundle2 = this.C2;
        if (bundle2 != null && bundle2.getInt("topic_collect_ui_type", 0) == 1) {
            this.P2 = new C1HIZ(this);
        } else {
            this.P2 = new C1HIY(this);
        }
        CoroutinesUtilsKt.LJIIJJI(new AnonymousClass1(null));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProgressEvent(C779800Ubf event) {
        PublishCallback publishCallback;
        int id;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.G2 == null) {
            IPublishCommonDialogFragment iPublishCommonDialogFragmentCreatePublishCommonDialogFragment = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().legacyPublishService().createPublishCommonDialogFragment();
            this.G2 = iPublishCommonDialogFragmentCreatePublishCommonDialogFragment;
            if (iPublishCommonDialogFragmentCreatePublishCommonDialogFragment != null) {
                iPublishCommonDialogFragmentCreatePublishCommonDialogFragment.addPublishModel(event.LIZIZ);
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.G2;
            if (iPublishCommonDialogFragment != null) {
                FragmentManager childFragmentManager = getFragment().getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                FrameLayout frameLayout = this.H2;
                if (frameLayout != null) {
                    id = frameLayout.getId();
                } else {
                    id = 0;
                }
                iPublishCommonDialogFragment.show(childFragmentManager, "GeneralSearchTopicFragmentPanel", id, new IPublishCommonDialogCallback() { // from class: X.1HIa
                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                    public final void onProgressViewHide() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                    public final void onProgressViewClick() {
                        String strLIZJ;
                        String strLIZIZ;
                        SearchTagModuleClickEvent searchTagModuleClickEvent = new SearchTagModuleClickEvent();
                        searchTagModuleClickEvent.enterFrom(this.LIZ.getEventType());
                        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(this.LIZ.getCurrentAweme()))) {
                            strLIZJ = C16EO.LIZJ(this.LIZ.getCurrentAweme());
                        } else {
                            strLIZJ = this.LIZ.V3;
                        }
                        searchTagModuleClickEvent.appendCustomParams("author_id", strLIZJ);
                        searchTagModuleClickEvent.appendCustomParams("btm", "a1128.b7947.c048162.d0");
                        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(this.LIZ.getCurrentAweme()))) {
                            strLIZIZ = C16EO.LIZIZ(this.LIZ.getCurrentAweme());
                        } else {
                            strLIZIZ = this.LIZ.b4;
                        }
                        searchTagModuleClickEvent.groupId(strLIZIZ);
                        searchTagModuleClickEvent.appendCustomParams("search_keyword", this.LIZ.C3);
                        SearchTagModuleClickEvent searchTagModuleClickEvent2 = searchTagModuleClickEvent;
                        searchTagModuleClickEvent2.LJIL(this.LIZ.H3);
                        searchTagModuleClickEvent2.LJJ(this.LIZ.o3);
                        String strLIZ = C861760XkZ.LIZ(this.LIZ.getCurrentAweme());
                        if (strLIZ == null) {
                            strLIZ = this.LIZ.G3;
                        }
                        searchTagModuleClickEvent2.appendCustomParams("token_type", strLIZ);
                        searchTagModuleClickEvent2.rank(this.LIZ.P3);
                        searchTagModuleClickEvent2.LJIJJLI(true);
                        searchTagModuleClickEvent2.appendCustomParams("module_type", "publish_ing");
                        searchTagModuleClickEvent2.appendCustomParams("publish_method", "inner");
                        searchTagModuleClickEvent2.post();
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                    public final void onProgressViewShow() {
                        String strLIZJ;
                        String strLIZIZ;
                        String challengeId;
                        SearchTagModuleShowEvent searchTagModuleShowEvent = new SearchTagModuleShowEvent();
                        searchTagModuleShowEvent.enterFrom(this.LIZ.getEventType());
                        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(this.LIZ.getCurrentAweme()))) {
                            strLIZJ = C16EO.LIZJ(this.LIZ.getCurrentAweme());
                        } else {
                            strLIZJ = this.LIZ.V3;
                        }
                        searchTagModuleShowEvent.appendCustomParams("author_id", strLIZJ);
                        searchTagModuleShowEvent.appendCustomParams("btm", "a1128.b7947.c048162.d0");
                        if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(this.LIZ.getCurrentAweme()))) {
                            strLIZIZ = C16EO.LIZIZ(this.LIZ.getCurrentAweme());
                        } else {
                            strLIZIZ = this.LIZ.b4;
                        }
                        searchTagModuleShowEvent.groupId(strLIZIZ);
                        searchTagModuleShowEvent.appendCustomParams("search_keyword", this.LIZ.C3);
                        BottomBarConfig bottomBarConfig = this.LIZ.V2;
                        String title = null;
                        if (bottomBarConfig != null) {
                            challengeId = bottomBarConfig.getChallengeId();
                        } else {
                            challengeId = null;
                        }
                        searchTagModuleShowEvent.appendCustomParams("hashtag_id", challengeId);
                        BottomBarConfig bottomBarConfig2 = this.LIZ.V2;
                        if (bottomBarConfig2 != null) {
                            title = bottomBarConfig2.getTitle();
                        }
                        searchTagModuleShowEvent.appendCustomParams("hashtag_name", title);
                        SearchTagModuleShowEvent searchTagModuleShowEvent2 = searchTagModuleShowEvent;
                        searchTagModuleShowEvent2.LJIL(this.LIZ.H3);
                        searchTagModuleShowEvent2.LJJ(this.LIZ.o3);
                        String strLIZ = C861760XkZ.LIZ(this.LIZ.getCurrentAweme());
                        if (strLIZ == null) {
                            strLIZ = this.LIZ.G3;
                        }
                        searchTagModuleShowEvent2.appendCustomParams("token_type", strLIZ);
                        searchTagModuleShowEvent2.rank(this.LIZ.P3);
                        searchTagModuleShowEvent2.LJIJJLI(true);
                        searchTagModuleShowEvent2.appendCustomParams("module_type", "publish_ing");
                        searchTagModuleShowEvent2.appendCustomParams("publish_method", "inner");
                        searchTagModuleShowEvent2.post();
                    }
                });
            }
        }
        IPublishCommonDialogFragment iPublishCommonDialogFragment2 = this.G2;
        if (iPublishCommonDialogFragment2 != null && (publishCallback = iPublishCommonDialogFragment2.getPublishCallback()) != null) {
            publishCallback.onProgress(event.LIZ, event.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(C1344930kzg c1344930kzg) {
        BottomBarConfig bottomBarConfig = this.V2;
        if (bottomBarConfig == null) {
            return;
        }
        final String hashtagAlbumCellCameraIcon = bottomBarConfig.getHashtagAlbumCellCameraIcon();
        if (hashtagAlbumCellCameraIcon != null && !StringsKt__StringsKt.isBlank(hashtagAlbumCellCameraIcon)) {
            c1344930kzg.LJJIIJ = CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(903));
            final C1344930kzg c1344930kzgV = v(ComposerType.VIDEO_TYPE);
            Map<String, String> map = c1344930kzgV.LJJIII;
            Pair pair = TuplesKt.to("is_hashtag_camera_kit", ProfileManager.VERSION);
            map.put(pair.getFirst(), pair.getSecond());
            this.v4.setCallbackAlbumFirstItemView(new InterfaceC675460QUr(hashtagAlbumCellCameraIcon, c1344930kzgV) { // from class: com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$appendAlbumCustomCellConfig$2
                public final String LIZ;
                public final /* synthetic */ C1344930kzg LIZIZ;

                @Override // X.InterfaceC675460QUr
                public final String getIconUrl() {
                    return this.LIZ;
                }

                {
                    this.LIZIZ = c1344930kzgV;
                    this.LIZ = hashtagAlbumCellCameraIcon;
                }

                @Override // X.InterfaceC675460QUr
                public final void LIZ(Activity activity, Creation outCreation) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outCreation, "outCreation");
                    this.LIZIZ.LJJIIJ = CreationDslKt.flowConfig(new ALambdaS896S0100000_12(outCreation, 1082));
                    C2359791HIw.LIZJ.LIZ(activity, this.LIZIZ);
                }
            });
            return;
        }
        this.v4.setCallbackAlbumFirstItemView(null);
    }

    public final void z(int i) {
        String str;
        String challengeId;
        JSONObject jSONObjectLJJIIJZLJL;
        if (i != 0) {
            if (i != 1) {
                return;
            } else {
                str = "cancel_favourite_challenge";
            }
        } else {
            str = "favourite_challenge";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String searchParams = this.param.getSearchParams();
        String title = null;
        if (searchParams != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(searchParams)) != null) {
            CommonUtilsKt.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"from_ugc_hashtag_bank", "from_ugc_hashtag_page"}), jSONObjectLJJIIJZLJL, eventMapBuilderNewBuilder, null);
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_inner_bar");
        BottomBarConfig bottomBarConfig = this.V2;
        if (bottomBarConfig != null) {
            challengeId = bottomBarConfig.getChallengeId();
        } else {
            challengeId = null;
        }
        eventMapBuilderNewBuilder.appendParam("challenge_id", challengeId);
        BottomBarConfig bottomBarConfig2 = this.V2;
        if (bottomBarConfig2 != null) {
            title = bottomBarConfig2.getTitle();
        }
        eventMapBuilderNewBuilder.appendParam("tag_name", title);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel", "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel", "mobFavouriteChallenge", "(I)V", "0");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFinishEvent(C781250Ue0 event) {
        String strLIZJ;
        String strLIZIZ;
        String challengeId;
        Aweme aweme;
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            EndResult endResult = event.LIZ;
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.G2;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onFinish(event.LIZ, event.LIZIZ);
            }
            FrameLayout frameLayout = this.H2;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            String title = null;
            this.G2 = null;
            if (endResult instanceof C502410JgK) {
                SearchTagModuleShowEvent searchTagModuleShowEvent = new SearchTagModuleShowEvent();
                searchTagModuleShowEvent.enterFrom(getEventType());
                SearchTagModuleShowEvent searchTagModuleShowEvent2 = searchTagModuleShowEvent;
                if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(getCurrentAweme()))) {
                    strLIZJ = C16EO.LIZJ(getCurrentAweme());
                } else {
                    strLIZJ = this.V3;
                }
                searchTagModuleShowEvent2.appendCustomParams("author_id", strLIZJ);
                SearchTagModuleShowEvent searchTagModuleShowEvent3 = searchTagModuleShowEvent2;
                searchTagModuleShowEvent3.appendCustomParams("btm", "a1128.b7947.c515765.d0");
                SearchTagModuleShowEvent searchTagModuleShowEvent4 = searchTagModuleShowEvent3;
                if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(getCurrentAweme()))) {
                    strLIZIZ = C16EO.LIZIZ(getCurrentAweme());
                } else {
                    strLIZIZ = this.b4;
                }
                searchTagModuleShowEvent4.groupId(strLIZIZ);
                SearchTagModuleShowEvent searchTagModuleShowEvent5 = searchTagModuleShowEvent4;
                searchTagModuleShowEvent5.appendCustomParams("search_keyword", this.C3);
                SearchTagModuleShowEvent searchTagModuleShowEvent6 = searchTagModuleShowEvent5;
                BottomBarConfig bottomBarConfig = this.V2;
                if (bottomBarConfig != null) {
                    challengeId = bottomBarConfig.getChallengeId();
                } else {
                    challengeId = null;
                }
                searchTagModuleShowEvent6.appendCustomParams("hashtag_id", challengeId);
                SearchTagModuleShowEvent searchTagModuleShowEvent7 = searchTagModuleShowEvent6;
                BottomBarConfig bottomBarConfig2 = this.V2;
                if (bottomBarConfig2 != null) {
                    title = bottomBarConfig2.getTitle();
                }
                searchTagModuleShowEvent7.appendCustomParams("hashtag_name", title);
                SearchTagModuleShowEvent searchTagModuleShowEvent8 = searchTagModuleShowEvent7;
                searchTagModuleShowEvent8.LJIL(this.H3);
                searchTagModuleShowEvent8.LJJ(this.o3);
                String strLIZ = C861760XkZ.LIZ(getCurrentAweme());
                if (strLIZ == null) {
                    strLIZ = this.G3;
                }
                searchTagModuleShowEvent8.appendCustomParams("token_type", strLIZ);
                searchTagModuleShowEvent8.rank(this.P3);
                SearchTagModuleShowEvent searchTagModuleShowEvent9 = searchTagModuleShowEvent8;
                searchTagModuleShowEvent9.LJIJJLI(true);
                searchTagModuleShowEvent9.appendCustomParams("module_type", "publish_success");
                SearchTagModuleShowEvent searchTagModuleShowEvent10 = searchTagModuleShowEvent9;
                searchTagModuleShowEvent10.appendCustomParams("publish_method", "inner");
                searchTagModuleShowEvent10.post();
                CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme) != null) {
                    aweme.putOtherParams("topic_search_fake_card_aweme_extra", "publish_fake_aweme");
                    ((ArrayList) this.t4.getValue()).add(aweme);
                    if (gA(0, CollectionsKt__CollectionsKt.arrayListOf(aweme))) {
                        TimonTransmit.android_view_View_post(this.mViewPager, new Runnable() { // from class: X.0LUR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.mViewPager.LJJIL(0, false);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.inf6.gen11", "ofin1e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1344930kzg v(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType r12) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel.v(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType):X.0kzg");
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        super.onLoadMoreResult(list, z);
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onRefreshResult(List<?> list, boolean z) throws NumberFormatException {
        super.onRefreshResult(list, z);
        Iterator it = ((ArrayList) this.t4.getValue()).iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).removeOtherParam("topic_search_fake_card_aweme_extra");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$registerCreationCallback$1
            if (r0 == 0) goto L6b
            r5 = r8
            com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$registerCreationCallback$1 r5 = (com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$registerCreationCallback$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6b
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L3d
            if (r0 == r1) goto L35
            if (r0 != r2) goto L71
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = (com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L29:
            com.ss.android.ugc.aweme.services.composer.ICallbackService r4 = (com.ss.android.ugc.aweme.services.composer.ICallbackService) r4
            if (r4 == 0) goto L32
            java.lang.String r0 = r0.u4
            r4.removeCallback(r0)
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = (com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L50
        L3d:
            kotlin.ResultKt.throwOnFailure(r4)
            if (r7 == 0) goto L5c
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend<com.ss.android.ugc.aweme.services.composer.ICallbackService> r0 = r6.x4
            r5.L$0 = r6
            r5.label = r1
            java.lang.Object r4 = r0.LIZ(r5)
            if (r4 != r3) goto L4f
            return r3
        L4f:
            r0 = r6
        L50:
            com.ss.android.ugc.aweme.services.composer.ICallbackService r4 = (com.ss.android.ugc.aweme.services.composer.ICallbackService) r4
            if (r4 == 0) goto L32
            java.lang.String r1 = r0.u4
            com.ss.android.ugc.aweme.challenge.shoot.ShootAlbumCallback r0 = r0.v4
            r4.setCallback(r1, r0)
            goto L32
        L5c:
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend<com.ss.android.ugc.aweme.services.composer.ICallbackService> r0 = r6.x4
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r4 = r0.LIZ(r5)
            if (r4 != r3) goto L69
            return r3
        L69:
            r0 = r6
            goto L29
        L6b:
            com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$registerCreationCallback$1 r5 = new com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$registerCreationCallback$1
            r5.<init>(r6, r8)
            goto L12
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel.A(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        if (this.k4) {
            this.H2 = new FrameLayout(this.p.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388659;
            UIUtils uIUtils = UIUtils.INSTANCE;
            Context context = this.p.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.topMargin = (int) uIUtils.dip2Px(context, 100.0f);
            Context context2 = this.p.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.setMarginStart((int) uIUtils.dip2Px(context2, 17.0f));
            FrameLayout frameLayout = this.H2;
            if (frameLayout != null) {
                frameLayout.setId(View.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel.initProgressDialog()");
            }
            ViewGroup viewGroup = this.p;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup.addView(this.H2, layoutParams);
        }
        getViewPager().LJIIIZ(new C1979607iR() { // from class: X.1HIp
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
            
                if (r1.contains(r3) != false) goto L24;
             */
            @Override // X.C1979607iR, X.InterfaceC2287261EXx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCurrentPageDataChanged() {
                /*
                    r5 = this;
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "GeneralSearchTopicFragmentPanel.onCurrentPageDataChanged: currentAweme.moduleid="
                    r1.append(r0)
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = r5.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentAweme()
                    r4 = 0
                    r3 = 0
                    if (r0 == 0) goto L9a
                    java.util.List<com.ss.ugc.aweme.MvInfo> r0 = r0.mvInfo
                    if (r0 == 0) goto L9a
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
                    com.ss.ugc.aweme.MvInfo r0 = (com.ss.ugc.aweme.MvInfo) r0
                    if (r0 == 0) goto L9a
                    java.lang.String r0 = r0.id
                L21:
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 1
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = r5.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentAweme()
                    if (r0 == 0) goto L98
                    java.lang.String r1 = r0.getAid()
                L36:
                    java.lang.String r0 = "aweme_id"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r2[r4] = r0
                    org.json.JSONObject r1 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJIIZILJ(r2)
                    java.lang.String r0 = "search_on_active_aweme_id_change"
                    com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJI(r0, r1)
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = r5.a
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r2 = r0.getViewPager()
                    if (r2 == 0) goto L59
                    X.1HJ8 r1 = new X.1HJ8
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = r5.a
                    r1.<init>()
                    t.TimonTransmit.android_view_View_post(r2, r1)
                L59:
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r2 = r5.a
                    r2.getClass()
                    X.1HIq r1 = X.C2359731HIq.LIZIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getCurrentAweme()
                    boolean r0 = r1.LIZLLL(r0)
                    if (r0 == 0) goto L8e
                    java.util.List<java.lang.String> r0 = r2.m4
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L84
                    java.util.List<java.lang.String> r1 = r2.m4
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getCurrentAweme()
                    if (r0 == 0) goto L7e
                    java.lang.String r3 = r0.getAid()
                L7e:
                    boolean r0 = r1.contains(r3)
                    if (r0 == 0) goto L8e
                L84:
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = r5.a
                    X.1HJ7 r0 = r0.P2
                    if (r0 == 0) goto L8d
                    r0.LJ()
                L8d:
                    return
                L8e:
                    com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel r0 = r5.a
                    X.1HJ7 r0 = r0.P2
                    if (r0 == 0) goto L8d
                    r0.LIZJ()
                    return
                L98:
                    r1 = r3
                    goto L36
                L9a:
                    r0 = r3
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2359721HIp.onCurrentPageDataChanged():void");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GeneralSearchTopicFragmentPanel(com.ss.android.ugc.aweme.feed.param.FeedParam r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel.<init>(com.ss.android.ugc.aweme.feed.param.FeedParam, android.os.Bundle):void");
    }
}
