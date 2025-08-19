package com.bytedance.android.shopping.anchorv3.commentv2.taglist.list;

import X.AbstractC20568415Tr;
import X.C02YV;
import X.C0DMN;
import X.C0DU7;
import X.C0O52;
import X.C0O54;
import X.C15PC;
import X.C15PS;
import X.C15PV;
import X.C15PY;
import X.C15R4;
import X.C15R6;
import X.C15RA;
import X.C15RD;
import X.C15SJ;
import X.C20556415Pb;
import X.C20568015Tn;
import X.C344460DVp;
import X.C357840Dtj;
import X.InterfaceC20558415Pv;
import X.InterfaceC549920Lal;
import Y.AObjectS179S0100000_42;
import Y.ASListenerS14S0200000_42;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.shopping.anchorv3.comment.WrapContentGridLayoutManager;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentDataManagerNew;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentNpsVersion;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.model.EcCommentNpsExitReason;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI;
import com.bytedance.android.shopping.commentgallery.view.newcommentgallery.NewCommentGalleryViewer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentListUI extends BaseCommentUI<C20556415Pb, CommentListLogic> implements C15PS {
    public static final /* synthetic */ int s = 0;
    public RecyclerView j;
    public CommentAdapter k;
    public String l = "default";

    /* renamed from: m, reason: collision with root package name */
    public final Function0<Unit> f7017m = new ALambdaS873S0100000_42(this, 39);
    public final C15R6 n = new IECJsEventSubscriber() { // from class: X.15R6
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            String successString;
            Context context;
            Intrinsics.checkNotNullParameter(params, "params");
            if (params.optInt("version", CommentNpsVersion.DEFAULT.getVersion()) == CommentNpsVersion.NEW_NPS.getVersion()) {
                CommentListUI commentListUI = this.LIZ;
                commentListUI.getClass();
                int iOptInt = params.optInt(MiPushCommandMessage.KEY_REASON, EcCommentNpsExitReason.INVALID_REASON.getReason());
                if (iOptInt == EcCommentNpsExitReason.SUBMIT.getReason() || iOptInt == EcCommentNpsExitReason.CLOSE.getReason()) {
                    C359160Dvr.LIZIZ(0);
                    CommentViewModelV2 commentViewModelV2 = commentListUI.f;
                    if (commentViewModelV2 != null) {
                        commentViewModelV2.l = false;
                        CommentParams commentParams = commentViewModelV2.u;
                        if (commentParams != null && commentParams.enableTagRevision()) {
                            CommentDataManagerNew commentDataManagerNew = commentViewModelV2.s;
                            if (commentDataManagerNew != null) {
                                commentDataManagerNew.LIZ(CommentRefreshFrom.REMOVE_NPS);
                                return;
                            }
                            return;
                        }
                        commentViewModelV2.r.LJII(CommentRefreshFrom.REMOVE_NPS);
                        return;
                    }
                    return;
                }
                return;
            }
            CommentListUI commentListUI2 = this.LIZ;
            commentListUI2.getClass();
            int iOptInt2 = params.optInt("action", 0);
            if (iOptInt2 != 1) {
                if (iOptInt2 != 2) {
                    if (iOptInt2 != 3) {
                        if (iOptInt2 != 4) {
                            return;
                        }
                        CommentAdapter commentAdapter = commentListUI2.k;
                        if (commentAdapter != null) {
                            commentAdapter.F = null;
                            commentAdapter.f7003t.LJIJJ();
                        }
                        C344710DWo.LIZIZ(0);
                        return;
                    }
                    View view = commentListUI2.d;
                    if (view != null && (context = view.getContext()) != null) {
                        successString = ResourceHelper.Companion.getString(context, R.string.__res_0x7f112768, new Object[0]);
                    } else {
                        successString = "";
                    }
                    CommentAdapter commentAdapter2 = commentListUI2.k;
                    if (commentAdapter2 == null) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(successString, "successString");
                    PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO = commentAdapter2.E;
                    if (promotionProductCommentSurveyDTO == null) {
                        return;
                    }
                    commentAdapter2.f7003t.LJJ(params, promotionProductCommentSurveyDTO, false, successString);
                    commentAdapter2.F = null;
                    commentAdapter2.f7003t.LJIJJ();
                    return;
                }
                CommentAdapter commentAdapter3 = commentListUI2.k;
                if (commentAdapter3 == null) {
                    return;
                }
                commentAdapter3.F = null;
                return;
            }
            CommentAdapter commentAdapter4 = commentListUI2.k;
            if (commentAdapter4 == null) {
                return;
            }
            commentAdapter4.F = params;
        }
    };
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 37));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 38));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(106));
    public final int r = 10;

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI
    public final int LJJJJZI() {
        return R.layout.__res_0x7f0d0c7b;
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ
    public final C15PC LJJJJJL() {
        return new C20556415Pb(null, false);
    }

    @Override // X.C15QJ, X.C15QK
    public final void onPause() {
        super.onPause();
        CommentAdapter commentAdapter = this.k;
        if (commentAdapter != null) {
            commentAdapter.LLLLLLJ();
        }
    }

    @Override // X.C15QJ, X.C15QK
    public final void onResume() {
        super.onResume();
        CommentAdapter commentAdapter = this.k;
        if (commentAdapter != null) {
            commentAdapter.z = false;
        }
    }

    @Override // X.C15PS
    public final void LJFF() {
        CommentParams commentParams;
        CommentViewModelV2 commentViewModelV2 = this.f;
        if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && commentParams.enableTagRevision()) {
            LJJLIIIIJ();
        }
    }

    @Override // X.C15QJ, X.C15QK
    public final void onDestroy() {
        JSONObject jSONObject;
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO;
        super.onDestroy();
        CommentAdapter commentAdapter = this.k;
        if (commentAdapter != null) {
            commentAdapter.LLLLLLL();
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber("nps_data_sync", this.n);
        CommentAdapter commentAdapter2 = this.k;
        if (commentAdapter2 != null && (jSONObject = commentAdapter2.F) != null && (promotionProductCommentSurveyDTO = commentAdapter2.E) != null) {
            commentAdapter2.f7003t.LJJ(jSONObject, promotionProductCommentSurveyDTO, true, "");
        }
        if (C15RD.LIZ()) {
            C0DMN.LIZ.getClass();
            if (C0DMN.LIZIZ()) {
                FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                String sceneName = MonitorScenes.EC_PRODUCT_COMMENT_PAGE.getSceneName();
                companion.getClass();
                Intrinsics.checkNotNullParameter(sceneName, "sceneName");
                FpsMonitorFactory.LIZIZ.remove(sceneName);
                return;
            }
            FpsMonitorFactory.Companion companion2 = FpsMonitorFactory.Companion;
            String sceneName2 = MonitorScenes.EC_SHOP_COMMENT_PAGE.getSceneName();
            companion2.getClass();
            Intrinsics.checkNotNullParameter(sceneName2, "sceneName");
            FpsMonitorFactory.LIZIZ.remove(sceneName2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ() {
        /*
            r6 = this;
            com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter r0 = r6.k
            r1 = 0
            r4 = 0
            if (r0 == 0) goto L59
            java.util.List<X.0DU7> r0 = r0.x
            if (r0 == 0) goto L59
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r5 = r0.iterator()
            r3 = 0
        L11:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r2 = r5.next()
            X.0DU7 r2 = (X.C0DU7) r2
            boolean r0 = r2 instanceof X.C20566015St
            if (r0 != 0) goto L4d
            boolean r0 = r2 instanceof X.C20566115Su
            if (r0 != 0) goto L4d
            boolean r0 = r2 instanceof X.C0DU5
            if (r0 == 0) goto L34
            r0 = r2
            X.0DU5 r0 = (X.C0DU5) r0
            com.bytedance.android.ec.model.response.LynxCellData r0 = r0.a
            boolean r0 = r0.isAiSummary()
            if (r0 != 0) goto L4d
        L34:
            boolean r0 = r2 instanceof X.C15SL
            if (r0 == 0) goto L41
            r0 = r2
            X.15SL r0 = (X.C15SL) r0
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L4d
        L41:
            boolean r0 = r2 instanceof X.C20565815Sr
            if (r0 == 0) goto L93
            X.15Sr r2 = (X.C20565815Sr) r2
            com.bytedance.android.shopping.anchorv3.comment.model.CommentMeaninglessUiVersion r2 = r2.j
            com.bytedance.android.shopping.anchorv3.comment.model.CommentMeaninglessUiVersion r0 = com.bytedance.android.shopping.anchorv3.comment.model.CommentMeaninglessUiVersion.VERSION_V2
            if (r2 != r0) goto L93
        L4d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            if (r3 == 0) goto L59
            int r0 = r3.intValue()
            if (r0 > 0) goto L5d
        L59:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
        L5d:
            com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter r0 = r6.k
            if (r0 == 0) goto L91
            java.util.List<X.0DU7> r0 = r0.x
            if (r0 == 0) goto L91
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
        L6b:
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r4, r0)
            int r0 = r3.intValue()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L90
            androidx.recyclerview.widget.RecyclerView r0 = r6.j
            if (r0 == 0) goto L81
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
        L81:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L90
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            if (r1 == 0) goto L90
            int r0 = r3.intValue()
            r1.scrollToPositionWithOffset(r0, r4)
        L90:
            return
        L91:
            r0 = 0
            goto L6b
        L93:
            int r3 = r3 + 1
            goto L11
        L97:
            r3 = -1
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI.LJJLIIIIJ():void");
    }

    @Override // com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentUI, X.C15QJ, X.C15QK
    public final void onCreate() throws JSONException {
        String commentScene;
        RecyclerView recyclerView;
        Context context;
        final CommentViewModelV2 commentViewModelV2;
        boolean z;
        RecyclerView.LayoutManager wrapContentGridLayoutManager;
        RecyclerView recyclerView2;
        CommentParams commentParams;
        CommentExtras commentExtras;
        super.onCreate();
        CommentViewModelV2 commentViewModelV22 = this.f;
        if (commentViewModelV22 == null || (commentParams = commentViewModelV22.u) == null || (commentExtras = commentParams.getCommentExtras()) == null || (commentScene = commentExtras.getCommentScene()) == null) {
            commentScene = "default";
        }
        this.l = commentScene;
        View view = this.d;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eal);
        } else {
            recyclerView = null;
        }
        this.j = recyclerView;
        View view2 = this.d;
        if (view2 != null && (context = view2.getContext()) != null && (commentViewModelV2 = this.f) != null) {
            CommentParams commentParams2 = commentViewModelV2.u;
            if (commentParams2 != null && commentParams2.isTagRevisionPlusStyle3()) {
                z = true;
                RecyclerView recyclerView3 = this.j;
                if (recyclerView3 != null) {
                    recyclerView3.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f060ad3));
                }
            } else {
                z = false;
                RecyclerView recyclerView4 = this.j;
                if (recyclerView4 != null) {
                    recyclerView4.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.transparent));
                }
            }
            int iLIZ = C15PY.LIZ(context);
            RecyclerView recyclerView5 = this.j;
            if (recyclerView5 != null) {
                if (C02YV.LIZ()) {
                    wrapContentGridLayoutManager = new OffsetGridLayoutManager(context, recyclerView5);
                } else {
                    wrapContentGridLayoutManager = new WrapContentGridLayoutManager(context, 3);
                }
                recyclerView5.setLayoutManager(wrapContentGridLayoutManager);
                if (C15RD.LIZ()) {
                    C0DMN.LIZ.getClass();
                    if (C0DMN.LIZIZ()) {
                        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                        MonitorScenes monitorScenes = MonitorScenes.EC_PRODUCT_COMMENT_PAGE;
                        companion.getClass();
                        FpsMonitorFactory.Companion.LIZLLL(monitorScenes).startRecyclerView(recyclerView5);
                    } else {
                        FpsMonitorFactory.Companion companion2 = FpsMonitorFactory.Companion;
                        MonitorScenes monitorScenes2 = MonitorScenes.EC_SHOP_COMMENT_PAGE;
                        companion2.getClass();
                        FpsMonitorFactory.Companion.LIZLLL(monitorScenes2).startRecyclerView(recyclerView5);
                    }
                }
                CommentAdapter commentAdapter = new CommentAdapter(commentViewModelV2, recyclerView5, (C15PV) this.o.getValue(), (InterfaceC20558415Pv) this.p.getValue());
                commentAdapter.B = iLIZ;
                commentAdapter.resetLoadMoreState();
                commentAdapter.r = new ALambdaS316S0300000_42(this, commentAdapter, commentViewModelV2, 1);
                commentAdapter.g = PluginResourcesKt.pluginResources(context).getDimensionPixelSize(R.dimen.__res_0x7f070521);
                commentAdapter.C = new InterfaceC549920Lal() { // from class: com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI$createItemClickListener$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC549920Lal
                    public final void LIZ(AbstractC20568415Tr mediaInfo, int i, View view3, String commentId) {
                        View view4;
                        Context context2;
                        Object value;
                        Object value2;
                        MutableLiveData adapterData;
                        C15SJ c15sj;
                        List<C0DU7> list;
                        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                        Intrinsics.checkNotNullParameter(view3, "view");
                        Intrinsics.checkNotNullParameter(commentId, "commentId");
                        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("itemClickListener(),enter galleryViewer,position：");
                        sb.append(i);
                        sb.append(" commentId: ");
                        sb.append(commentId);
                        eCommerceLogUtil.iForCommentScene("BaseUI", StringBuilderCache.release(sb));
                        ArrayList arrayList = new ArrayList();
                        CommentViewModelV2 commentViewModelV23 = this.LIZ.f;
                        boolean z2 = false;
                        if (commentViewModelV23 != null && (adapterData = commentViewModelV23.getAdapterData()) != null && (c15sj = (C15SJ) adapterData.getValue()) != null && (list = c15sj.LIZ) != null) {
                            int i2 = 0;
                            for (Object obj : list) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (obj instanceof CommentNodeVO) {
                                    arrayList.add(obj);
                                }
                                i2 = i3;
                            }
                        }
                        CommentListUI commentListUI = this.LIZ;
                        CommentViewModelV2 commentViewModelV24 = commentListUI.f;
                        if (commentViewModelV24 != null && (view4 = commentListUI.d) != null && (context2 = view4.getContext()) != null) {
                            CommentListUI commentListUI2 = this.LIZ;
                            Object hostSettings = 0;
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_big_pic_opt", hostSettings, true)) == null) {
                                    value2 = hostSettings;
                                }
                                hostSettings = OptSettingManager.getHostSettings("ec_comment_big_pic_opt", value2, hostSettings);
                            } else {
                                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_big_pic_opt", hostSettings, true)) != null) {
                                    hostSettings = value;
                                }
                            }
                            if (((Number) hostSettings).intValue() == 1) {
                                z2 = true;
                            }
                            NewCommentGalleryViewer newCommentGalleryViewer = new NewCommentGalleryViewer(context2, commentListUI2, commentViewModelV24, z2);
                            CommentListUI commentListUI3 = this.LIZ;
                            newCommentGalleryViewer.setEnterMultipicModeCb(commentListUI3.f7017m);
                            newCommentGalleryViewer.setNotifyCommentLikeListener(new ALambdaS873S0100000_42(commentListUI3, 40));
                            newCommentGalleryViewer.showToPosition(arrayList, commentId, i, mediaInfo.LJIIJ(), view3);
                        }
                    }
                };
                Integer num = 12;
                commentAdapter.f1515m = num;
                TextView textView = commentAdapter.e;
                if (textView != null) {
                    Intrinsics.checkNotNull(num);
                    textView.setTextSize(num.intValue());
                }
                commentAdapter.LLLLJI(ResourceHelper.Companion.getString(context, R.string.__res_0x7f115426, new Object[0]));
                commentAdapter.LLLLLIL(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
                this.k = commentAdapter;
                recyclerView5.setAdapter(commentAdapter);
                RecyclerView.ItemAnimator itemAnimator = recyclerView5.getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.setChangeDuration(0L);
                    itemAnimator.setAddDuration(0L);
                    itemAnimator.setRemoveDuration(0L);
                    itemAnimator.setMoveDuration(0L);
                }
                if (C02YV.LIZ() && (recyclerView2 = this.j) != null) {
                    recyclerView2.addOnScrollListener(new ASListenerS14S0200000_42(recyclerView5, this, 3));
                }
                C0DMN.LIZ.getClass();
                if (C0DMN.LIZIZ()) {
                    RecyclerView recyclerView6 = this.j;
                    if (recyclerView6 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Scene.SCENE_SERVICE, this.l);
                        recyclerView6.addOnScrollListener(new RecyclerViewPerformanceMonitor(new MonitorSceneWrapper("ec_anchor_v3_goods_comment_page", jSONObject)));
                    }
                } else {
                    RecyclerView recyclerView7 = this.j;
                    if (recyclerView7 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(Scene.SCENE_SERVICE, this.l);
                        recyclerView7.addOnScrollListener(new RecyclerViewPerformanceMonitor(new MonitorSceneWrapper("ec_anchor_v3_shop_comment_page", jSONObject2)));
                    }
                }
                RecyclerView recyclerView8 = this.j;
                if (recyclerView8 != null) {
                    recyclerView8.addItemDecoration(new C20568015Tn(new C15R4() { // from class: X.15Qy
                        @Override // X.C15R4
                        public final boolean LIZ() {
                            return commentViewModelV2.LJIIL();
                        }
                    }, ScreenUtils.getScreenWidth(context), C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(8), iLIZ, C357840Dtj.LIZIZ(12), z));
                }
                recyclerView5.addOnScrollListener(new ASListenerS30S0100000_42(this, 3));
                C344460DVp.LIZ.getClass();
                if (C344460DVp.LIZJ) {
                    recyclerView5.getRecycledViewPool().setMaxRecycledViews(3, 50);
                    recyclerView5.getRecycledViewPool().setMaxRecycledViews(1, 9);
                }
            }
        }
        this.c.observe(this, new AObjectS179S0100000_42(this, 35));
        ECLiveHybridUtil.registerJsEventSubscriber("nps_data_sync", this.n);
        FragmentActivity fragmentActivityLJJL = LJJL();
        if (fragmentActivityLJJL != null) {
            Window window = fragmentActivityLJJL.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C0O52.LIZIZ(window, new C0O54() { // from class: X.15Qt
                /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
                @Override // X.C0O54
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r8) {
                    /*
                        r7 = this;
                        com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI r0 = r7.LIZ
                        com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter r0 = r0.k
                        r4 = 0
                        r6 = -1
                        if (r0 == 0) goto L77
                        java.util.List<X.0DU7> r1 = r0.x
                        if (r1 == 0) goto L77
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                        r5.<init>(r0)
                        java.util.ArrayList r1 = (java.util.ArrayList) r1
                        java.util.Iterator r3 = r1.iterator()
                        r2 = 0
                    L1e:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L3b
                        java.lang.Object r0 = r3.next()
                        int r1 = r2 + 1
                        if (r2 >= 0) goto L2f
                        kotlin.collections.CollectionsKt.throwIndexOverflow()
                    L2f:
                        boolean r0 = r0 instanceof X.C15RE
                        if (r0 == 0) goto L34
                        r6 = r2
                    L34:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        r5.add(r0)
                        r2 = r1
                        goto L1e
                    L3b:
                        if (r6 < 0) goto L77
                        com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI r0 = r7.LIZ
                        androidx.recyclerview.widget.RecyclerView r1 = r0.j
                        r3 = 1
                        if (r1 == 0) goto L75
                        int r0 = r6 + 1
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r1.findViewHolderForAdapterPosition(r0)
                    L4a:
                        r0 = 2
                        int[] r1 = new int[r0]
                        if (r2 == 0) goto L73
                        android.view.View r0 = r2.itemView
                        if (r0 == 0) goto L56
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r1)
                    L56:
                        android.view.View r0 = r2.itemView
                        if (r0 == 0) goto L73
                        int r0 = r0.getHeight()
                    L5e:
                        r2 = r1[r3]
                        int r2 = r2 + r0
                        int r1 = X.C0D1R.LIZIZ
                        int r0 = r1 - r8
                        if (r2 <= r0) goto L72
                        com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI r0 = r7.LIZ
                        androidx.recyclerview.widget.RecyclerView r0 = r0.j
                        if (r0 == 0) goto L72
                        int r2 = r2 - r1
                        int r2 = r2 + r8
                        r0.scrollBy(r4, r2)
                    L72:
                        return
                    L73:
                        r0 = 0
                        goto L5e
                    L75:
                        r2 = 0
                        goto L4a
                    L77:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20560815Qt.LIZ(int):void");
                }
            });
        }
    }

    @Override // X.C15PS
    public final void LJJIFFI(C15RA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.q.getValue()).add(listener);
    }

    @Override // X.C15PS
    public final void LJJJJ(boolean z) {
        AppBarLayout.ScrollingViewBehavior scrollingViewBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (z) {
            scrollingViewBehavior = new AppBarLayout.ScrollingViewBehavior();
        } else {
            scrollingViewBehavior = null;
        }
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            layoutParams2 = recyclerView.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setBehavior(scrollingViewBehavior);
        }
    }
}
