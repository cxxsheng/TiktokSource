package com.ss.android.ugc.aweme.feed.cocreate.panel;

import X.AbstractC1023460cdB;
import X.C1693110u3G;
import X.C1EAQ;
import X.C1HGI;
import X.C21618719cM;
import X.C21620219cb;
import X.C21643819gP;
import X.C21644019gR;
import X.C2227308hI;
import X.C411260Fxh;
import X.C562600LvD;
import X.C810740VkT;
import Y.ACListenerS13S0101000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.ChapterCoCreatorCompatPadExp;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorProfileWorkItem;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.CoCreateProfileSceneDataManager;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.SceneUserModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CoCreatorProfileWorkItem extends C21620219cb {
    public final CoCreateActionPresenter a;
    public final FragmentActivity b;
    public CoCreatorStruct c;
    public int d;
    public final ArrayList<C810740VkT> e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public boolean j;
    public final ArrayList<C411260Fxh> k;
    public final C21644019gR l;

    /* renamed from: m, reason: collision with root package name */
    public final CoCreateProfileSceneDataManager f9813m;

    public final LinearLayout i2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u13);
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = (int) (this.d / 0.7530662305805397d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        return linearLayout;
    }

    public final void k2() {
        Aweme aweme;
        ArrayList<C411260Fxh> arrayList;
        if (this.j && ((arrayList = this.k) == null || arrayList.isEmpty())) {
            ViewExtensionsKt.LJIIJJI(i2(), false);
            return;
        }
        ViewExtensionsKt.LJIIJJI(i2(), true);
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            C810740VkT c810740VkT = this.e.get(i);
            Intrinsics.checkNotNullExpressionValue(c810740VkT, "get(...)");
            C810740VkT c810740VkT2 = c810740VkT;
            View view = c810740VkT2.itemView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.d;
            layoutParams.width = i2;
            layoutParams.height = (int) (i2 / 0.7530662305805397d);
            Intrinsics.checkNotNull(view);
            CJPayViewExtensionsKt.setMargins(view, 0, 0, UnitUtils.dp2px(4.0d), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            if (i == 3) {
                if (this.i > 4) {
                    ViewExtensionsKt.LJIIJJI(c810740VkT2.d, true);
                } else {
                    ViewExtensionsKt.LJIIJJI(c810740VkT2.d, false);
                }
                ViewExtensionsKt.LJIIJJI(c810740VkT2.b, false);
                ViewExtensionsKt.LJIIJJI(c810740VkT2.c, false);
            } else {
                ViewExtensionsKt.LJIIJJI(c810740VkT2.d, false);
                ViewExtensionsKt.LJIIJJI(c810740VkT2.b, true);
                ViewExtensionsKt.LJIIJJI(c810740VkT2.c, true);
            }
            ViewExtensionsKt.LJIIJJI(c810740VkT2.e, false);
            DuxTextView duxTextView = c810740VkT2.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1HGI.LIZ(this.i));
            sb.append("个作品");
            duxTextView.setText(StringBuilderCache.release(sb));
            C411260Fxh c411260Fxh = (C411260Fxh) CollectionsKt___CollectionsKt.getOrNull(this.k, i);
            if (c411260Fxh != null) {
                aweme = c411260Fxh.LIZJ;
            } else {
                aweme = null;
            }
            C1693110u3G.LIZIZ.LIZLLL(c810740VkT2.f, aweme, false, null);
            if (i >= this.k.size()) {
                if (this.j) {
                    View itemView = c810740VkT2.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewExtensionsKt.LJIIJJI(itemView, false);
                }
            } else {
                View itemView2 = c810740VkT2.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                ViewExtensionsKt.LJIIJJI(itemView2, true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c810740VkT2.itemView, new ACListenerS13S0101000_20(this, i, 2));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(this.k.get(i).LIZIZ));
                int i3 = this.d;
                lightenImageRequestBuilderLoad.resize(i3, (int) (i3 / 0.7530662305805397d));
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(UnitUtils.dp2px(4.0d));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.into(c810740VkT2.a);
                lightenImageRequestBuilderLoad.display();
                DuxTextView duxTextView2 = c810740VkT2.c;
                String strLIZ = C1HGI.LIZ(this.k.get(i).LIZ);
                if (strLIZ == null) {
                    strLIZ = "0";
                }
                duxTextView2.setText(strLIZ);
                ViewExtensionsKt.LJIIJJI(c810740VkT2.e, true);
            }
        }
    }

    @Override // X.C21620219cb
    public final void h2(C21618719cM data, boolean z) {
        Map<String, Object> map;
        Integer num;
        Intrinsics.checkNotNullParameter(data, "data");
        if (ChapterCoCreatorCompatPadExp.LIZ() && (map = data.LJFF) != null && map.containsKey("panel_width")) {
            Object obj = map.get("panel_width");
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                this.d = (num.intValue() - UnitUtils.dp2px(44.0d)) / 4;
            }
        }
        this.c = data.LIZJ;
        k2();
    }

    public final void j2(View view, Aweme aweme) {
        String parentAid;
        String str;
        String str2;
        String str3;
        BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter;
        if (!Intrinsics.areEqual(aweme.getAid(), this.a.LIZIZ.getAid())) {
            String aid = aweme.getAid();
            VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(this.a.LIZIZ);
            AbstractC1023460cdB<Aweme, FeedItemList> model = null;
            if (videoHighLightIdsLIZ != null) {
                parentAid = videoHighLightIdsLIZ.getParentAid();
            } else {
                parentAid = null;
            }
            if (!Intrinsics.areEqual(aid, parentAid)) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNeutralToast(this.b, R.string.network_unavailable).show();
                    return;
                }
                C21644019gR c21644019gR = this.l;
                if (c21644019gR != null && (baseListPresenter = c21644019gR.c) != null) {
                    model = baseListPresenter.getModel();
                }
                C562600LvD.LIZ = model;
                if (c21644019gR == null || (str = c21644019gR.e) == null) {
                    str = "";
                }
                aweme.setProfileUid(str);
                AwemeService.LJIJI().LLIIIZ(aweme);
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                detailFeedParam.setAid(String.valueOf(aweme.getAid()));
                detailFeedParam.setFrom("from_co_create_panel_post");
                detailFeedParam.setEnterFrom("others_homepage");
                detailFeedParam.setNeedScroll(false);
                detailFeedParam.setFromPostList(false);
                if (c21644019gR == null || (str2 = c21644019gR.e) == null) {
                    str2 = "";
                }
                detailFeedParam.setUid(str2);
                if (c21644019gR == null || (str3 = c21644019gR.f) == null) {
                    str3 = "";
                }
                detailFeedParam.setSecUid(str3);
                detailFeedParam.setEnterMethodValue("co_publish_panel_click");
                String eventType = this.a.LIZLLL.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                detailFeedParam.setPreviousPage(eventType);
                detailFeedParam.setPreviousPagePosition("co_publish_panel_video");
                detailFeedParam.setLikeEnterMethod("");
                detailFeedParam.setContentSource("");
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(this.b);
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
                detailFeedRouterBuildRoute.open();
                VideoPreLoadHelper.LIZ(aweme);
                return;
            }
        }
        DuxBasicPanel duxBasicPanel = this.a.LJI;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        DmtToast.makeNeutralToast(this.b, "该作品正在播放中").show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorProfileWorkItem(LayoutInflater inflater, ViewGroup parent, CoCreateActionPresenter presenter) throws Throwable {
        super(R.layout.__res_0x7f0d081b, inflater, parent);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        FragmentActivity fragmentActivity = presenter.LIZ;
        this.b = fragmentActivity;
        this.d = (UIUtils.getScreenWidth(fragmentActivity) - UnitUtils.dp2px(44.0d)) / 4;
        ArrayList<C810740VkT> arrayList = new ArrayList<>();
        this.e = arrayList;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 300));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 299));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 298));
        this.k = new ArrayList<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(i2());
        arrayList.clear();
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), R.layout.__res_0x7f0d081c, i2(), false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C810740VkT c810740VkT = new C810740VkT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.e.add(c810740VkT);
            i2().addView(c810740VkT.itemView);
            i++;
        } while (i < 4);
        C21643819gP c21643819gP = (C21643819gP) this.f.getValue();
        FragmentActivity fragmentActivity2 = this.b;
        String aid = this.a.LIZIZ.getAid();
        CoCreateActionPresenter coCreateActionPresenter = this.a;
        final C21644019gR c21644019gRZk1 = c21643819gP.Zk1(fragmentActivity2, aid, coCreateActionPresenter.LJII, coCreateActionPresenter.LJIIIIZZ);
        this.l = c21644019gRZk1;
        if (c21644019gRZk1 != null) {
            if (!c21644019gRZk1.g) {
                c21644019gRZk1.LIZIZ();
                this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.19gM
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        QLiveData<Boolean> qLiveData = c21644019gRZk1.b;
                        CoCreatorProfileWorkItem coCreatorProfileWorkItem = this;
                        qLiveData.observe(coCreatorProfileWorkItem.b, (Observer) coCreatorProfileWorkItem.g.getValue());
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        c21644019gRZk1.b.removeObserver((Observer) this.g.getValue());
                    }
                });
            } else {
                ArrayList<C411260Fxh> arrayList2 = c21644019gRZk1.h;
                this.k.clear();
                this.k.addAll(arrayList2);
                this.j = true;
            }
        }
        C21643819gP c21643819gP2 = (C21643819gP) this.f.getValue();
        FragmentActivity fragmentActivity3 = this.b;
        String aid2 = this.a.LIZIZ.getAid();
        CoCreateActionPresenter coCreateActionPresenter2 = this.a;
        final CoCreateProfileSceneDataManager coCreateProfileSceneDataManagerYk1 = c21643819gP2.Yk1(fragmentActivity3, aid2, coCreateActionPresenter2.LJII, coCreateActionPresenter2.LJIIIIZZ);
        this.f9813m = coCreateProfileSceneDataManagerYk1;
        if (coCreateProfileSceneDataManagerYk1 != null) {
            if (!coCreateProfileSceneDataManagerYk1.d) {
                coCreateProfileSceneDataManagerYk1.LIZIZ();
                this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.19gN
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        QLiveData<Boolean> qLiveData = coCreateProfileSceneDataManagerYk1.b;
                        CoCreatorProfileWorkItem coCreatorProfileWorkItem = this;
                        qLiveData.observe(coCreatorProfileWorkItem.b, (Observer) coCreatorProfileWorkItem.h.getValue());
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        coCreateProfileSceneDataManagerYk1.b.removeObserver((Observer) this.h.getValue());
                    }
                });
            } else {
                SceneUserModel sceneUserModel = coCreateProfileSceneDataManagerYk1.f;
                this.i = sceneUserModel != null ? sceneUserModel.getAwemeCount() : 0;
            }
        }
    }
}
