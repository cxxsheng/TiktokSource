package com.ss.android.ugc.aweme.discover.discuss.shooting;

import X.C0YOB;
import X.C0YSH;
import X.C0Z14;
import X.C0ZHL;
import X.C0ZHW;
import X.C1181120gjT;
import X.C18DH;
import X.C18DM;
import X.C18DO;
import X.C18DQ;
import X.C18DR;
import X.C21629419e5;
import X.C2236221CXp;
import X.C502410JgK;
import X.C874120YAt;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC887880Ylb;
import X.InterfaceC888300YmH;
import X.InterfaceC898080Z4x;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.discover.discuss.shooting.VideoPostingHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.HotSpotPublishCallback;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.SearchTagModuleClickEvent;
import com.ss.android.ugc.aweme.search.mob.SearchTagModuleShowEvent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes48.dex */
public final class VideoPostingHelper implements InterfaceC888300YmH<C21629419e5> {
    public C0ZHL LIZ;
    public Function0<Unit> LIZIZ;
    public Function2<? super FeedModel, ? super Aweme, Unit> LIZJ;
    public BottomBarConfig LIZLLL;
    public IPublishCommonDialogFragment LJFF;
    public ViewGroup LJI;
    public FrameLayout LJII;
    public boolean LJIIIIZZ;
    public final Map<String, String> LJ = new LinkedHashMap();
    public final HotSpotPublishCallback LJIIIZ = new HotSpotPublishCallback();
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(264));
    public final InterestIntentionPublishCallback LJIIJJI = new InterestIntentionPublishCallback();

    /* loaded from: classes40.dex */
    public static final class InterestIntentionPublishCallback implements PublishCallback {
        public static final C18DQ Companion = new Object() { // from class: X.18DQ
        };
        public String currentSearchId;

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "InterestIntentionPublishCallback";
        }

        public final String getCurrentSearchId() {
            return this.currentSearchId;
        }

        public final void setCurrentSearchId(String str) {
            this.currentSearchId = str;
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onNoClickProgress(int i, PublishModel publishModel) {
            PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onFinish(EndResult result, PublishModel model) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            PublishCallback.DefaultImpls.onFinish(this, result, model);
            EventBusWrapper.post(new C18DO(result, model));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onProgress(int i, PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            PublishCallback.DefaultImpls.onProgress(this, i, model);
            EventBusWrapper.post(new C18DM(i, model));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdateV2(String currentStage, float f) {
            Intrinsics.checkNotNullParameter(currentStage, "currentStage");
            PublishCallback.DefaultImpls.onStageUpdateV2(this, currentStage, f);
            EventBusWrapper.post(new C18DH(currentStage, f));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(model, "model");
            PublishCallback.DefaultImpls.onStageUpdate(this, stage, state, model, obj);
            EventBusWrapper.post(new C18DR(stage, state, model, obj));
        }
    }

    @Override // X.InterfaceC888300YmH
    public final Class<C21629419e5> LIZ() {
        return C21629419e5.class;
    }

    public final C0Z14 LJ() {
        Fragment fragment;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (fragment = c0zhl.LIZIZ) != null) {
            return C0YSH.LIZ(fragment);
        }
        return null;
    }

    public final void LJI() {
        Iterator it = ((ArrayList) this.LJIIJ.getValue()).iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).removeOtherParam("topic_search_fake_card_aweme_extra");
        }
    }

    public final void LJIIIIZZ() {
        IModule iModuleLIZ;
        FrameLayout frameLayout;
        C0ZHW c0zhw;
        C874120YAt c874120YAt;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            iModuleLIZ = c874120YAt.LIZ("ViewLayoutModule");
        } else {
            iModuleLIZ = null;
        }
        if ((iModuleLIZ instanceof C0ZHW) && (c0zhw = (C0ZHW) iModuleLIZ) != null) {
            frameLayout = c0zhw.e;
        } else {
            frameLayout = null;
        }
        this.LJI = frameLayout;
        this.LJII = null;
    }

    public final void LIZJ() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentActivity fragmentActivity;
        try {
            C0ZHL c0zhl = this.LIZ;
            if (c0zhl != null && (fragmentActivity = c0zhl.LIZJ) != null) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            Object obj = this.LJFF;
            if (obj != null && (obj instanceof Fragment) && supportFragmentManager != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove((Fragment) obj);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            this.LJFF = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.sho14.vid19", "chaseases", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_feature Exception at ::changeSearchSession: ");
            sb.append(e.getMessage());
            C1181120gjT.LIZJ("VideoPostingUtilsForInterestIntentionPage", StringBuilderCache.release(sb), null);
        }
    }

    public static ComposerType LIZLLL(BottomBarConfig bottomBarConfig) {
        String moduleId;
        if (!C2236221CXp.LIZ) {
            return ComposerType.VIDEO_TYPE;
        }
        if (bottomBarConfig == null) {
            return ComposerType.VIDEO_TYPE;
        }
        ButtonInfo buttonInfo = bottomBarConfig.getButtonInfo();
        if (buttonInfo != null && (moduleId = buttonInfo.getModuleId()) != null && moduleId.length() != 0) {
            ButtonInfo buttonInfo2 = bottomBarConfig.getButtonInfo();
            if (buttonInfo2 != null && buttonInfo2.getModuleType() == 1) {
                return ComposerType.ALBUM_TYPE;
            }
            ButtonInfo buttonInfo3 = bottomBarConfig.getButtonInfo();
            if (buttonInfo3 != null && buttonInfo3.getModuleType() == 2) {
                return ComposerType.ALBUM_TYPE;
            }
            return ComposerType.VIDEO_TYPE;
        }
        return ComposerType.VIDEO_TYPE;
    }

    public final void LJII(String str) {
        String strLIZLLL;
        String strLJIIIIZZ;
        String strLJ;
        SearchTagModuleShowEvent searchTagModuleShowEvent = new SearchTagModuleShowEvent();
        C0ZHL c0zhl = this.LIZ;
        String str2 = "";
        if (c0zhl == null || (strLIZLLL = C897930Z4i.LIZLLL(c0zhl)) == null) {
            strLIZLLL = "";
        }
        searchTagModuleShowEvent.enterFrom(strLIZLLL);
        SearchTagModuleShowEvent searchTagModuleShowEvent2 = searchTagModuleShowEvent;
        C0ZHL c0zhl2 = this.LIZ;
        if (c0zhl2 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl2);
        } else {
            strLJIIIIZZ = null;
        }
        searchTagModuleShowEvent2.LJIL(strLJIIIIZZ);
        searchTagModuleShowEvent2.LJIJJLI(false);
        C0ZHL c0zhl3 = this.LIZ;
        if (c0zhl3 != null && (strLJ = C897930Z4i.LJ(c0zhl3)) != null) {
            str2 = strLJ;
        }
        searchTagModuleShowEvent2.appendCustomParams("search_keyword", str2);
        searchTagModuleShowEvent2.appendCustomParams("btm", "a1128.b9768.c017023.d0");
        searchTagModuleShowEvent2.appendCustomParams("module_type", str);
        searchTagModuleShowEvent2.appendCustomParams("publish_method", "outer");
        searchTagModuleShowEvent2.post();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void publishOnStageUpdate(C18DR event) {
        String strLJIIIIZZ;
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String currentSearchId = this.LJIIJJI.getCurrentSearchId();
            C0ZHL c0zhl = this.LIZ;
            if (c0zhl != null) {
                strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
            } else {
                strLJIIIIZZ = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLJIIIIZZ)) {
                LIZJ();
                return;
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.LJFF;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onStageUpdate(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.sho14.vid19", "pubosta6u", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_feature Exception at ::publishOnStageUpdate: ");
            sb.append(e.getMessage());
            C1181120gjT.LIZJ("VideoPostingUtilsForInterestIntentionPage", StringBuilderCache.release(sb), null);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void publishOnStageUpdateV2(C18DH event) {
        String strLJIIIIZZ;
        IPublishCommonDialogFragment iPublishCommonDialogFragment;
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String currentSearchId = this.LJIIJJI.getCurrentSearchId();
            C0ZHL c0zhl = this.LIZ;
            if (c0zhl != null) {
                strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
            } else {
                strLJIIIIZZ = null;
            }
            if (Intrinsics.areEqual(currentSearchId, strLJIIIIZZ) && (iPublishCommonDialogFragment = this.LJFF) != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onStageUpdateV2(event.LIZ, event.LIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.sho14.vid19", "pubosta6uv2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_feature Exception at ::publishOnStageUpdateV2: ");
            sb.append(e.getMessage());
            C1181120gjT.LIZJ("VideoPostingUtilsForInterestIntentionPage", StringBuilderCache.release(sb), null);
        }
    }

    @Override // X.InterfaceC888300YmH
    public void onReceiveVideoEvent(C21629419e5 event) {
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        Object data;
        String aid;
        TreeEditApi treeEditApi;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 2) {
            return;
        }
        Object obj = event.LIZIZ;
        if (!(obj instanceof String)) {
            obj = null;
        }
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null) {
                for (FeedStructModel feedStructModel : flatList) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    Aweme awemeLJJLL = C0YOB.LJJLL(data);
                    if (awemeLJJLL != null) {
                        aid = awemeLJJLL.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, obj)) {
                        InterfaceC898080Z4x flatListHelper = c898510Z6oH.getFlatListHelper();
                        if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(feedStructModel)) != null) {
                            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void publishOnFinish(C18DO event) {
        String strLJIIIIZZ;
        C874120YAt c874120YAt;
        Object next;
        PublishCallback publishCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.LJIIIZ.onFinish(event.LIZ, event.LIZIZ);
            LJII("publish_success");
            String currentSearchId = this.LJIIJJI.getCurrentSearchId();
            C0ZHL c0zhl = this.LIZ;
            if (c0zhl != null) {
                strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
            } else {
                strLJIIIIZZ = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLJIIIIZZ)) {
                LIZJ();
                this.LJIIIIZZ = false;
                return;
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.LJFF;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onFinish(event.LIZ, event.LIZIZ);
            }
            this.LJFF = null;
            C0ZHL c0zhl2 = this.LIZ;
            if (c0zhl2 != null && (c874120YAt = c0zhl2.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((IModule) next) instanceof InterfaceC887880Ylb) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC887880Ylb)) {
                    next = null;
                }
                InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
                if (interfaceC887880Ylb != null) {
                    EndResult endResult = event.LIZ;
                    if (endResult instanceof C502410JgK) {
                        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                        if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                            Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                            if (aweme != null) {
                                aweme.putOtherParams("topic_search_fake_card_aweme_extra", "publish_fake_aweme");
                            }
                            Function2<? super FeedModel, ? super Aweme, Unit> function2 = this.LIZJ;
                            if (function2 != null) {
                                function2.invoke(interfaceC887880Ylb.h(), ((CreateAwemeResponse) createBaseAwemeResponse).aweme);
                            }
                        }
                    }
                    this.LJIIIIZZ = false;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.sho14.vid19", "pubofin1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_feature Exception at ::publishOnFinish: ");
            sb.append(e.getMessage());
            C1181120gjT.LIZJ("VideoPostingUtilsForInterestIntentionPage", StringBuilderCache.release(sb), null);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void publishOnProgress(C18DM event) {
        String strLJIIIIZZ;
        FragmentManager childFragmentManager;
        PublishCallback publishCallback;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String currentSearchId = this.LJIIJJI.getCurrentSearchId();
            C0ZHL c0zhl = this.LIZ;
            if (c0zhl != null) {
                strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
            } else {
                strLJIIIIZZ = null;
            }
            if (!Intrinsics.areEqual(currentSearchId, strLJIIIIZZ)) {
                LIZJ();
                return;
            }
            if (!this.LJIIIIZZ) {
                Function0<Unit> function0 = this.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
                this.LJIIIIZZ = true;
            }
            C0ZHL c0zhl2 = this.LIZ;
            if (c0zhl2 != null && (fragment = c0zhl2.LIZIZ) != null) {
                childFragmentManager = fragment.getChildFragmentManager();
            } else {
                childFragmentManager = null;
            }
            ViewGroup viewGroup = this.LJI;
            if (this.LJFF == null && viewGroup != null && childFragmentManager != null) {
                LJFF(childFragmentManager, viewGroup, event.LIZIZ);
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragment = this.LJFF;
            if (iPublishCommonDialogFragment != null && (publishCallback = iPublishCommonDialogFragment.getPublishCallback()) != null) {
                publishCallback.onProgress(event.LIZ, event.LIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.sho14.vid19", "pubopro2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_feature Exception at ::publishOnProgress: ");
            sb.append(e.getMessage());
            C1181120gjT.LIZJ("VideoPostingUtilsForInterestIntentionPage", StringBuilderCache.release(sb), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1344930kzg LIZIZ(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType r10) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.discuss.shooting.VideoPostingHelper.LIZIZ(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType):X.0kzg");
    }

    public final void LJFF(FragmentManager fragmentManager, ViewGroup viewGroup, PublishModel publishModel) {
        IPublishCommonDialogFragment iPublishCommonDialogFragment;
        try {
            if (this.LJII == null) {
                this.LJII = new FrameLayout(viewGroup.getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 8388659;
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.setMarginStart((int) UIUtils.dip2Px(context, 17.0f));
                FrameLayout frameLayout = this.LJII;
                if (frameLayout != null) {
                    frameLayout.setId(View.generateViewId());
                    SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.discover.discuss.shooting.VideoPostingHelper.initLoadingFragment()");
                }
                viewGroup.addView(this.LJII, layoutParams);
            }
            IPublishCommonDialogFragment iPublishCommonDialogFragmentCreatePublishCommonDialogFragment = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().legacyPublishService().createPublishCommonDialogFragment();
            this.LJFF = iPublishCommonDialogFragmentCreatePublishCommonDialogFragment;
            if (iPublishCommonDialogFragmentCreatePublishCommonDialogFragment != null) {
                iPublishCommonDialogFragmentCreatePublishCommonDialogFragment.addPublishModel(publishModel);
            }
            FrameLayout frameLayout2 = this.LJII;
            if (frameLayout2 != null && (iPublishCommonDialogFragment = this.LJFF) != null) {
                iPublishCommonDialogFragment.show(fragmentManager, "InterestIntentionPublishCallback", frameLayout2.getId(), new IPublishCommonDialogCallback() { // from class: X.1HIt
                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                    public final void onProgressViewHide() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                    public final void onProgressViewShow() {
                        this.LIZ.LJII("publish_ing");
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback
                    public final void onProgressViewClick() {
                        String strLIZLLL;
                        String strLJIIIIZZ;
                        String strLJ;
                        VideoPostingHelper videoPostingHelper = this.LIZ;
                        videoPostingHelper.getClass();
                        SearchTagModuleClickEvent searchTagModuleClickEvent = new SearchTagModuleClickEvent();
                        C0ZHL c0zhl = videoPostingHelper.LIZ;
                        String str = "";
                        if (c0zhl == null || (strLIZLLL = C897930Z4i.LIZLLL(c0zhl)) == null) {
                            strLIZLLL = "";
                        }
                        searchTagModuleClickEvent.enterFrom(strLIZLLL);
                        SearchTagModuleClickEvent searchTagModuleClickEvent2 = searchTagModuleClickEvent;
                        C0ZHL c0zhl2 = videoPostingHelper.LIZ;
                        if (c0zhl2 != null) {
                            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl2);
                        } else {
                            strLJIIIIZZ = null;
                        }
                        searchTagModuleClickEvent2.LJIL(strLJIIIIZZ);
                        searchTagModuleClickEvent2.LJIJJLI(false);
                        C0ZHL c0zhl3 = videoPostingHelper.LIZ;
                        if (c0zhl3 != null && (strLJ = C897930Z4i.LJ(c0zhl3)) != null) {
                            str = strLJ;
                        }
                        searchTagModuleClickEvent2.appendCustomParams("search_keyword", str);
                        searchTagModuleClickEvent2.appendCustomParams("btm", "a1128.b9768.c017023.d0");
                        searchTagModuleClickEvent2.appendCustomParams("module_type", "publish_ing");
                        searchTagModuleClickEvent2.appendCustomParams("publish_method", "outer");
                        searchTagModuleClickEvent2.post();
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.sho14.vid19", "inloafr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topic_feature Exception at ::initLoadingFragment: ");
            sb.append(e.getMessage());
            C1181120gjT.LIZJ("VideoPostingUtilsForInterestIntentionPage", StringBuilderCache.release(sb), null);
        }
    }
}
