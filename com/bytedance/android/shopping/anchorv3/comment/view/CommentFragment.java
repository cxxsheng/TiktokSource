package com.bytedance.android.shopping.anchorv3.comment.view;

import X.AbstractC616150NzO;
import X.C02YB;
import X.C02YD;
import X.C0D3C;
import X.C0DFG;
import X.C0DMN;
import X.C0DMW;
import X.C0DS6;
import X.C0DU7;
import X.C0DU9;
import X.C0O52;
import X.C0O54;
import X.C15PE;
import X.C15PL;
import X.C15PX;
import X.C15Q7;
import X.C15R1;
import X.C15R4;
import X.C15R5;
import X.C15R9;
import X.C15SE;
import X.C15SJ;
import X.C15UM;
import X.C1886380z4z;
import X.C20560515Qq;
import X.C20561215Qx;
import X.C20565815Sr;
import X.C20566015St;
import X.C20568015Tn;
import X.C20568915Tw;
import X.C2399551Ipq;
import X.C326420Ck9;
import X.C332270Cta;
import X.C335400Cyd;
import X.C344460DVp;
import X.C357840Dtj;
import X.C359080Dvj;
import X.C359220Dvx;
import X.C680502eO;
import X.InterfaceC549920Lal;
import X.InterfaceC616160NzP;
import Y.ACListenerS79S0100000_42;
import Y.ACListenerS8S0500000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS68S0200000_7;
import Y.ASListenerS30S0100000_42;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.legacy.AbsFragment;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.AnchorV3OptExperiment;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.WrapContentGridLayoutManager;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.data.CommentCacheManagerOld;
import com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentInteractiveView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentSkuPanelView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentStatsLayout;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTitleBarView;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.android.shopping.commentgallery.view.CommentGalleryViewer;
import com.bytedance.android.shopping.commentgallery.view.newcommentgallery.NewCommentGalleryViewer;
import com.bytedance.android.shopping.widget.flow.TagFlowLayout;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CommentFragment extends AbsFragment {
    public int D;
    public boolean E;
    public View F;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final C20561215Qx f7005J;
    public final Function0<Unit> K;
    public final C15PX L;
    public final Function0<Unit> M;
    public final Function0<Unit> N;

    /* renamed from: O, reason: collision with root package name */
    public final C15R9 f7006O;
    public final C20560515Qq P;
    public View c;
    public View d;
    public RecyclerView e;
    public ViewGroup f;
    public CommentQuestionnaireLayout g;
    public View h;
    public DoubleColorBallStatusView j;
    public CommentSkuPanelView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f7007m;
    public CommentStatsLayout n;
    public CoordinatorLayout o;
    public AppBarLayout p;
    public TagFlowLayout q;
    public TagFlowLayout r;
    public CommentTitleBarView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageButton f7008t;
    public CommentAdapter v;
    public CommentParams w;
    public long x;
    public boolean y;
    public boolean z;
    public final CommentViewModel u = new CommentViewModel();
    public final List<TextView> A = new ArrayList();
    public final List<StatTagItem> B = new ArrayList();
    public int C = -1;
    public String G = "default";
    public final Function0<Unit> H = new ALambdaS873S0100000_42(this, 17);

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/comment/view/CommentFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentFragment";
    }

    static {
        new Object() { // from class: X.0CQZ
        };
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        wV(false, false);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Context context = getContext();
        if (context != null) {
            ImageCallerContextRegistry.LIZJ(context);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        wV(true, false);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.15R9] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.15Qq] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.15Qx] */
    public CommentFragment() {
        new ALambdaS873S0100000_42(this, 13);
        this.I = "CommentFragment";
        this.f7005J = new C15R4() { // from class: X.15Qx
            @Override // X.C15R4
            public final boolean LIZ() {
                return this.LIZ.u.LJIIL();
            }
        };
        this.K = new ALambdaS873S0100000_42(this, 16);
        this.L = new C15PX(this);
        this.M = new ALambdaS873S0100000_42(this, 14);
        this.N = new ALambdaS873S0100000_42(this, 15);
        this.f7006O = new InterfaceC549920Lal() { // from class: X.15R9
            @Override // X.InterfaceC549920Lal
            public final void LIZ(AbstractC20568415Tr mediaInfo, int i, View view, String commentId) {
                KeyEvent.Callback newCommentGalleryViewer;
                C15SJ value;
                List<C0DU7> list;
                Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(commentId, "commentId");
                ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
                String str = this.LIZ.I;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("itemClickListener(),enter galleryViewer,position：");
                sb.append(i);
                sb.append(" commentId: ");
                sb.append(commentId);
                eCommerceLogUtil.iForCommentScene(str, StringBuilderCache.release(sb));
                ArrayList arrayList = new ArrayList();
                MutableLiveData<C15SJ> mutableLiveData = this.LIZ.u.z.LJI;
                if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null && (list = value.LIZ) != null) {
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
                Context context = this.LIZ.getContext();
                if (context != null) {
                    CommentFragment commentFragment = this.LIZ;
                    if (!C359080Dvj.LJIIIIZZ()) {
                        newCommentGalleryViewer = new CommentGalleryViewer(context, commentFragment, commentFragment.u);
                    } else {
                        newCommentGalleryViewer = new NewCommentGalleryViewer(context, commentFragment, commentFragment.u, false);
                    }
                    CommentFragment commentFragment2 = this.LIZ;
                    if (newCommentGalleryViewer instanceof NewCommentGalleryViewer) {
                        NewCommentGalleryViewer newCommentGalleryViewer2 = (NewCommentGalleryViewer) newCommentGalleryViewer;
                        newCommentGalleryViewer2.setEnterMultipicModeCb(commentFragment2.M);
                        newCommentGalleryViewer2.setNotifyCommentLikeListener(commentFragment2.N);
                        newCommentGalleryViewer2.showToPosition(arrayList, commentId, i, mediaInfo.LJIIJ(), view);
                    }
                    if (newCommentGalleryViewer instanceof CommentGalleryViewer) {
                        CommentGalleryViewer commentGalleryViewer = (CommentGalleryViewer) newCommentGalleryViewer;
                        commentGalleryViewer.setEnterMultipicModeCb(commentFragment2.M);
                        commentGalleryViewer.setNotifyCommentLikeListener(commentFragment2.N);
                        commentGalleryViewer.showToPosition(arrayList, commentId, i, mediaInfo.LJIIJ(), view);
                    }
                }
            }
        };
        this.P = new IECJsEventSubscriber() { // from class: X.15Qq
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("action", 0);
                if (iOptInt != 1) {
                    if (iOptInt != 2) {
                        if (iOptInt != 3) {
                            if (iOptInt == 4) {
                                CommentAdapter commentAdapter = this.LIZ.v;
                                if (commentAdapter != null) {
                                    commentAdapter.F = null;
                                    commentAdapter.f7003t.LJIJJ();
                                }
                                C344710DWo.LIZIZ(0);
                                return;
                            }
                            return;
                        }
                        CommentFragment commentFragment = this.LIZ;
                        CommentAdapter commentAdapter2 = commentFragment.v;
                        if (commentAdapter2 == null) {
                            return;
                        }
                        String string = commentFragment.getString(R.string.__res_0x7f112768);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO = commentAdapter2.E;
                        if (promotionProductCommentSurveyDTO == null) {
                            return;
                        }
                        commentAdapter2.f7003t.LJJ(params, promotionProductCommentSurveyDTO, false, string);
                        commentAdapter2.F = null;
                        commentAdapter2.f7003t.LJIJJ();
                        return;
                    }
                    CommentAdapter commentAdapter3 = this.LIZ.v;
                    if (commentAdapter3 == null) {
                        return;
                    }
                    commentAdapter3.F = null;
                    return;
                }
                CommentAdapter commentAdapter4 = this.LIZ.v;
                if (commentAdapter4 == null) {
                    return;
                }
                commentAdapter4.F = params;
            }
        };
    }

    public final void vV() {
        Integer numValueOf;
        int size;
        LinearLayoutManager linearLayoutManager;
        List<C0DU7> list;
        List<C0DU7> list2;
        CommentAdapter commentAdapter = this.v;
        if (commentAdapter != null && (list2 = commentAdapter.x) != null) {
            Iterator it = ((ArrayList) list2).iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if ((next instanceof C20566015St) || (next instanceof C20565815Sr)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        CommentAdapter commentAdapter2 = this.v;
        if (commentAdapter2 != null && (list = commentAdapter2.x) != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, size);
        if (numValueOf != null && intRangeUntil.contains(numValueOf.intValue())) {
            ViewGroup viewGroup = this.f;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerStickyContainer");
                viewGroup = null;
            }
            int height = viewGroup.getHeight();
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                RecyclerView recyclerView = this.e;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
                    recyclerView = null;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iIntValue, height);
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        JSONObject jSONObject;
        PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO;
        ViewGroup viewGroup;
        IECVideoHostService iECHostVideoService;
        IECVideoPlayerPoolManager eCVideoPlayerPoolManager;
        super.onDestroyView();
        C344460DVp.LIZ.getClass();
        ShoppingAsyncCacheInflater shoppingAsyncCacheInflater = C344460DVp.LIZIZ;
        if (shoppingAsyncCacheInflater != null) {
            shoppingAsyncCacheInflater.destroy();
        }
        CommentPublishHelper.LIZ.getClass();
        ViewParent parent = null;
        CommentPublishHelper.LIZIZ = null;
        CommentPublishHelper.LIZJ = false;
        EventBusWrapper.unregister(this);
        CommentAdapter commentAdapter = this.v;
        if (commentAdapter != null) {
            commentAdapter.LLLLLLL();
        }
        if (C0DS6.LIZ()) {
            String strAvSceneConvert2String = AVScene.Companion.avSceneConvert2String(AVScene.CONTENT_COMMENT_ITEM);
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null && (iECHostVideoService = iEShoppingHostService.getIECHostVideoService()) != null && (eCVideoPlayerPoolManager = iECHostVideoService.getECVideoPlayerPoolManager()) != null) {
                eCVideoPlayerPoolManager.releaseSomeScene(strAvSceneConvert2String);
            }
        }
        ((CompositeDisposable) this.u.a.getValue()).dispose();
        CommentViewModel commentViewModel = this.u;
        commentViewModel.getClass();
        C0DMN.LIZ.getClass();
        commentViewModel.c = C0DMN.LIZ();
        C15SE c15se = this.u.z;
        if (c15se != null) {
            CommentCacheManagerOld commentCacheManagerOld = c15se.LIZIZ;
            commentCacheManagerOld.getClass();
            if (!C359220Dvx.LIZ()) {
                commentCacheManagerOld.LIZLLL.clear();
                commentCacheManagerOld.LJI = true;
                commentCacheManagerOld.LJFF = true;
                commentCacheManagerOld.LJ = true;
            }
        }
        View view = this.F;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.F);
        }
        if (C0DMN.LIZIZ()) {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitorFactory.Companion.LIZ("ec_anchor_v3_goods_comment_page");
        } else {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitorFactory.Companion.LIZ("ec_anchor_v3_shop_comment_page");
        }
        C335400Cyd.LIZ.getClass();
        C335400Cyd.LIZIZ.clear();
        C335400Cyd.LIZJ.clear();
        ECLiveHybridUtil.unregisterJsEventSubscriber("nps_data_sync", this.P);
        CommentAdapter commentAdapter2 = this.v;
        if (commentAdapter2 != null && (jSONObject = commentAdapter2.F) != null && (promotionProductCommentSurveyDTO = commentAdapter2.E) != null) {
            commentAdapter2.f7003t.LJJ(jSONObject, promotionProductCommentSurveyDTO, true, "");
        }
    }

    public final void AV(boolean z) {
        AppBarLayout.ScrollingViewBehavior scrollingViewBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        if (z) {
            scrollingViewBehavior = new AppBarLayout.ScrollingViewBehavior();
        } else {
            scrollingViewBehavior = null;
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView = null;
        }
        ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setBehavior(scrollingViewBehavior);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void hideSkuPanel(C15R5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CommentTitleBarView commentTitleBarView = this.s;
        CommentSkuPanelView commentSkuPanelView = null;
        if (commentTitleBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
            commentTitleBarView = null;
        }
        Context context = commentTitleBarView.getContext();
        if (context != null) {
            commentTitleBarView.f.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06073c));
        }
        CommentSkuPanelView commentSkuPanelView2 = commentTitleBarView.d;
        if (commentSkuPanelView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentSkuPanel");
            commentSkuPanelView2 = null;
        }
        commentSkuPanelView2.setVisibility(8);
        CommentSkuPanelView commentSkuPanelView3 = commentTitleBarView.d;
        if (commentSkuPanelView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentSkuPanel");
        } else {
            commentSkuPanelView = commentSkuPanelView3;
        }
        commentSkuPanelView.LIZIZ();
    }

    public final void xV(boolean z) {
        DoubleColorBallStatusView doubleColorBallStatusView = null;
        if (z) {
            DoubleColorBallStatusView doubleColorBallStatusView2 = this.j;
            if (doubleColorBallStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentLoadingView");
                doubleColorBallStatusView2 = null;
            }
            doubleColorBallStatusView2.reset();
            DoubleColorBallStatusView doubleColorBallStatusView3 = this.j;
            if (doubleColorBallStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentLoadingView");
            } else {
                doubleColorBallStatusView = doubleColorBallStatusView3;
            }
            doubleColorBallStatusView.showLoading();
            return;
        }
        DoubleColorBallStatusView doubleColorBallStatusView4 = this.j;
        if (doubleColorBallStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentLoadingView");
        } else {
            doubleColorBallStatusView = doubleColorBallStatusView4;
        }
        doubleColorBallStatusView.reset();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object obj;
        String commentScene;
        CommentExtras commentExtras;
        super.onCreate(bundle);
        CommentInteractiveView.k.getValue().clear();
        if (C359080Dvj.LJIIIZ(C359080Dvj.LIZ()) != 0) {
            Iterator<T> it = C359080Dvj.LIZ().iterator();
            while (it.hasNext()) {
                C680502eO.LIZ((String) it.next());
            }
        }
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ == null) {
            activityLIZ = ECAppInfoService.INSTANCE.getCurrentActivity();
        }
        C344460DVp c344460DVp = C344460DVp.LIZ;
        boolean zLIZ = C02YB.LIZ();
        c344460DVp.getClass();
        C344460DVp.LIZJ = zLIZ;
        if (activityLIZ != null) {
            C344460DVp.LIZ(activityLIZ);
        }
        Bundle arguments = getArguments();
        CommentParams commentParams = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if (obj instanceof CommentParams) {
            commentParams = (CommentParams) obj;
        }
        this.w = commentParams;
        if (commentParams != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0DFG.LIZ(contextRequireContext, C0DMW.LIZ(commentParams));
        }
        CommentParams commentParams2 = this.w;
        if (commentParams2 == null || (commentExtras = commentParams2.getCommentExtras()) == null || (commentScene = commentExtras.getCommentScene()) == null) {
            commentScene = "default";
        }
        this.G = commentScene;
        this.u.f7001t = getContext();
        EventBusWrapper.register(this);
        Context context2 = getContext();
        if (context2 != null) {
            ImageCallerContextRegistry.LIZIZ(context2, (C1886380z4z) this.u.B.getValue());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C0O52.LIZIZ(window, new C0O54() { // from class: X.15Qs
                /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
                @Override // X.C0O54
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r11) {
                    /*
                        r10 = this;
                        com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment r0 = r10.LIZ
                        com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter r0 = r0.v
                        r6 = 0
                        r9 = -1
                        if (r0 == 0) goto L3b
                        java.util.List<X.0DU7> r1 = r0.x
                        if (r1 == 0) goto L3b
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                        r4.<init>(r0)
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
                        r9 = r2
                    L34:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        r4.add(r0)
                        r2 = r1
                        goto L1e
                    L3b:
                        com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment r0 = r10.LIZ
                        androidx.recyclerview.widget.RecyclerView r1 = r0.e
                        r5 = 0
                        java.lang.String r8 = "commentRecyclerView"
                        if (r1 != 0) goto L48
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
                        r1 = r5
                    L48:
                        r7 = 1
                        int r0 = r9 + 1
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r1.findViewHolderForAdapterPosition(r0)
                        r0 = 2
                        int[] r4 = new int[r0]
                        if (r1 == 0) goto L80
                        android.view.View r0 = r1.itemView
                        if (r0 == 0) goto L5b
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r4)
                    L5b:
                        android.view.View r0 = r1.itemView
                        if (r0 == 0) goto L80
                        int r3 = r0.getHeight()
                    L63:
                        r2 = r4[r7]
                        int r2 = r2 + r3
                        int r1 = X.C0D1R.LIZIZ
                        int r0 = r1 - r11
                        if (r2 <= r0) goto L7d
                        com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment r0 = r10.LIZ
                        androidx.recyclerview.widget.RecyclerView r0 = r0.e
                        if (r0 != 0) goto L7e
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
                    L75:
                        r0 = r4[r7]
                        int r0 = r0 + r3
                        int r0 = r0 - r1
                        int r0 = r0 + r11
                        r5.scrollBy(r6, r0)
                    L7d:
                        return
                    L7e:
                        r5 = r0
                        goto L75
                    L80:
                        r3 = 0
                        goto L63
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20560715Qs.LIZ(int):void");
                }
            });
        }
    }

    public final void uV(C15Q7 c15q7) {
        boolean z;
        String strLJJJJIZL;
        boolean z2;
        String strLJJJJIZL2;
        if ((!c15q7.LIZJ.isEmpty()) || (!c15q7.LIZLLL.isEmpty())) {
            HashMap<String, Boolean> map = this.u.c;
            C0DMN.LIZ.getClass();
            if (!Intrinsics.areEqual(map.get(C0DMN.LIZIZ), Boolean.TRUE)) {
                Iterator<T> it = c15q7.LIZJ.iterator();
                int i = 0;
                while (true) {
                    String str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StatTagItem statTagItem = (StatTagItem) next;
                    C15UM c15um = C15UM.LIZ;
                    Context context = getContext();
                    if (c15q7.LIZIZ.getId() != -1 && statTagItem.getId() == c15q7.LIZIZ.getId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    CommentViewModel commentViewModel = this.u;
                    if (commentViewModel != null && (strLJJJJIZL2 = commentViewModel.LJJJJIZL()) != null) {
                        str = strLJJJJIZL2;
                    }
                    c15um.getClass();
                    C15UM.LJIL(context, statTagItem, i2, z2, "", false, "0", str, null);
                    C0D3C c0d3c = C0D3C.LIZ;
                    CommentParams commentParams = this.u.b;
                    c0d3c.getClass();
                    C0D3C.LIZJ(commentParams);
                    i = i2;
                }
                int i3 = 0;
                for (Object obj : c15q7.LIZLLL) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StatTagItem statTagItem2 = (StatTagItem) obj;
                    C15UM c15um2 = C15UM.LIZ;
                    Context context2 = getContext();
                    if (c15q7.LIZIZ.getId() != -1 && statTagItem2.getId() == c15q7.LIZIZ.getId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    CommentViewModel commentViewModel2 = this.u;
                    if (commentViewModel2 == null || (strLJJJJIZL = commentViewModel2.LJJJJIZL()) == null) {
                        strLJJJJIZL = "";
                    }
                    c15um2.getClass();
                    C15UM.LJIL(context2, statTagItem2, i4, z, "", false, "0", strLJJJJIZL, null);
                    C0D3C c0d3c2 = C0D3C.LIZ;
                    CommentParams commentParams2 = this.u.b;
                    c0d3c2.getClass();
                    C0D3C.LIZJ(commentParams2);
                    i3 = i4;
                }
                HashMap<String, Boolean> map2 = this.u.c;
                C0DMN.LIZ.getClass();
                map2.put(C0DMN.LIZIZ, Boolean.TRUE);
            }
        }
    }

    public final void zV(final C15Q7 headVO) {
        Intrinsics.checkNotNullParameter(headVO, "headVO");
        View view = null;
        if ((!headVO.LIZLLL.isEmpty()) && (!headVO.LIZJ.isEmpty()) && !this.u.LJIIL()) {
            AV(true);
            AppBarLayout appBarLayout = this.p;
            if (appBarLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
                appBarLayout = null;
            }
            appBarLayout.setExpanded(true);
            TagFlowLayout tagFlowLayout = this.q;
            if (tagFlowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                tagFlowLayout = null;
            }
            tagFlowLayout.setVisibility(0);
            if (headVO.LIZJ.isEmpty()) {
                AppBarLayout appBarLayout2 = this.p;
                if (appBarLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
                    appBarLayout2 = null;
                }
                appBarLayout2.setVisibility(8);
                TagFlowLayout tagFlowLayout2 = this.q;
                if (tagFlowLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                    tagFlowLayout2 = null;
                }
                tagFlowLayout2.setVisibility(8);
            } else if (!headVO.LIZJ.isEmpty()) {
                ((ArrayList) this.A).clear();
                AppBarLayout appBarLayout3 = this.p;
                if (appBarLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
                    appBarLayout3 = null;
                }
                appBarLayout3.setVisibility(0);
                TagFlowLayout tagFlowLayout3 = this.q;
                if (tagFlowLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                    tagFlowLayout3 = null;
                }
                tagFlowLayout3.setVisibility(0);
                final Context context = getContext();
                if (context != null) {
                    TagFlowLayout tagFlowLayout4 = this.q;
                    if (tagFlowLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                        tagFlowLayout4 = null;
                    }
                    final List<StatTagItem> list = headVO.LIZJ;
                    tagFlowLayout4.setAdapter(new AbstractC616150NzO<StatTagItem>(list) { // from class: X.15Q5
                        @Override // X.AbstractC616150NzO
                        public final View LIZ(C10813044q parent, Object obj) {
                            StatTagItem t2 = (StatTagItem) obj;
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(t2, "t");
                            TextView textViewLIZ = C15PL.LIZ(context, t2, headVO.LIZIZ);
                            ((ArrayList) this.A).add(textViewLIZ);
                            return textViewLIZ;
                        }
                    });
                    TagFlowLayout tagFlowLayout5 = this.q;
                    if (tagFlowLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                        tagFlowLayout5 = null;
                    }
                    tagFlowLayout5.setOnTagClickListener(new InterfaceC616160NzP() { // from class: X.15P4
                        @Override // X.InterfaceC616160NzP
                        public final void LIZ(int i) {
                            C15UM c15um = C15UM.LIZ;
                            StatTagItem statTagItem = headVO.LIZJ.get(i);
                            Context context2 = context;
                            int i2 = i + 1;
                            String strLJJJJIZL = this.u.LJJJJIZL();
                            if (strLJJJJIZL == null) {
                                strLJJJJIZL = "";
                            }
                            c15um.getClass();
                            C15UM.LJIJJ(statTagItem, context2, i2, "", false, "0", strLJJJJIZL, null);
                            this.L.LIZ(headVO.LIZJ.get(i));
                        }
                    });
                }
            } else if (((ArrayList) this.A).size() == headVO.LIZJ.size()) {
                AppBarLayout appBarLayout4 = this.p;
                if (appBarLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
                    appBarLayout4 = null;
                }
                appBarLayout4.setVisibility(0);
                TagFlowLayout tagFlowLayout6 = this.q;
                if (tagFlowLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                    tagFlowLayout6 = null;
                }
                tagFlowLayout6.setVisibility(0);
                Iterator it = ((ArrayList) this.A).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C15PL.LIZLLL((TextView) next, headVO.LIZJ.get(i), headVO.LIZIZ);
                    i = i2;
                }
            }
            TagFlowLayout tagFlowLayout7 = this.q;
            if (tagFlowLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                tagFlowLayout7 = null;
            }
            TimonTransmit.android_view_View_post(tagFlowLayout7, new Runnable() { // from class: X.15Q1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final Context context2;
                    int iIntValue;
                    TextView textView;
                    CharSequence text;
                    final CommentFragment commentFragment = this.a;
                    final C15Q7 c15q7 = headVO;
                    commentFragment.getClass();
                    TagFlowLayout tagFlowLayout8 = null;
                    if (!c15q7.LIZIZ.isStat() && !c15q7.LIZLLL.isEmpty()) {
                        for (Object obj : c15q7.LIZJ) {
                            if (C15PL.LIZJ((StatTagItem) obj, c15q7.LIZIZ)) {
                                if (obj != null) {
                                    int iIndexOf = c15q7.LIZJ.indexOf(obj) / 3;
                                    if (iIndexOf != commentFragment.C) {
                                        TagFlowLayout tagFlowLayout9 = commentFragment.r;
                                        if (tagFlowLayout9 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                                            tagFlowLayout9 = null;
                                        }
                                        tagFlowLayout9.setVisibility(8);
                                        ((ArrayList) commentFragment.B).clear();
                                        ArrayList arrayList = new ArrayList();
                                        TagFlowLayout tagFlowLayout10 = commentFragment.q;
                                        if (tagFlowLayout10 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                                            tagFlowLayout10 = null;
                                        }
                                        List<List<View>> allViews = tagFlowLayout10.getAllViews();
                                        Intrinsics.checkNotNullExpressionValue(allViews, "getAllViews(...)");
                                        List<View> list2 = (List) CollectionsKt___CollectionsKt.getOrNull(allViews, iIndexOf);
                                        if (list2 != null) {
                                            for (View view2 : list2) {
                                                Intrinsics.checkNotNull(view2);
                                                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ViewKt.getChildren(view2));
                                                if ((objFirstOrNull instanceof TextView) && (textView = (TextView) objFirstOrNull) != null && (text = textView.getText()) != null) {
                                                    arrayList.add(text);
                                                }
                                            }
                                        }
                                        int size = arrayList.size() * iIndexOf;
                                        int size2 = arrayList.size() + size;
                                        if (size >= 0 && size2 <= c15q7.LIZJ.size()) {
                                            ((ArrayList) commentFragment.B).addAll(c15q7.LIZJ.subList(size, size2));
                                        }
                                        commentFragment.C = iIndexOf;
                                        commentFragment.D = 0;
                                        for (int i3 = 0; i3 < iIndexOf; i3++) {
                                            int i4 = commentFragment.D;
                                            TagFlowLayout tagFlowLayout11 = commentFragment.q;
                                            if (tagFlowLayout11 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                                                tagFlowLayout11 = null;
                                            }
                                            List<Integer> lineHeight = tagFlowLayout11.getLineHeight();
                                            Intrinsics.checkNotNullExpressionValue(lineHeight, "getLineHeight(...)");
                                            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(lineHeight, i3);
                                            if (num != null) {
                                                iIntValue = num.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            commentFragment.D = i4 + iIntValue;
                                        }
                                    }
                                    if (((ArrayList) commentFragment.B).isEmpty()) {
                                        TagFlowLayout tagFlowLayout12 = commentFragment.r;
                                        if (tagFlowLayout12 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                                        } else {
                                            tagFlowLayout8 = tagFlowLayout12;
                                        }
                                        tagFlowLayout8.setVisibility(8);
                                        return;
                                    }
                                    if ((!((ArrayList) commentFragment.B).isEmpty()) && (context2 = commentFragment.getContext()) != null) {
                                        TagFlowLayout tagFlowLayout13 = commentFragment.r;
                                        if (tagFlowLayout13 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                                            tagFlowLayout13 = null;
                                        }
                                        final List<StatTagItem> list3 = commentFragment.B;
                                        tagFlowLayout13.setAdapter(new AbstractC616150NzO<StatTagItem>(list3) { // from class: X.15Q6
                                            @Override // X.AbstractC616150NzO
                                            public final View LIZ(C10813044q parent, Object obj2) {
                                                StatTagItem t2 = (StatTagItem) obj2;
                                                Intrinsics.checkNotNullParameter(parent, "parent");
                                                Intrinsics.checkNotNullParameter(t2, "t");
                                                return C15PL.LIZ(context2, t2, c15q7.LIZIZ);
                                            }
                                        });
                                        TagFlowLayout tagFlowLayout14 = commentFragment.r;
                                        if (tagFlowLayout14 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                                        } else {
                                            tagFlowLayout8 = tagFlowLayout14;
                                        }
                                        tagFlowLayout8.setOnTagClickListener(new InterfaceC616160NzP() { // from class: X.15P3
                                            @Override // X.InterfaceC616160NzP
                                            public final void LIZ(int i5) {
                                                C15UM c15um = C15UM.LIZ;
                                                StatTagItem statTagItem = (StatTagItem) ((ArrayList) commentFragment.B).get(i5);
                                                Context context3 = context2;
                                                int i6 = i5 + 1;
                                                String strLJJJJIZL = commentFragment.u.LJJJJIZL();
                                                if (strLJJJJIZL == null) {
                                                    strLJJJJIZL = "";
                                                }
                                                c15um.getClass();
                                                C15UM.LJIJJ(statTagItem, context3, i6, "", false, "0", strLJJJJIZL, null);
                                                CommentFragment commentFragment2 = commentFragment;
                                                commentFragment2.L.LIZ((StatTagItem) ((ArrayList) commentFragment2.B).get(i5));
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    TagFlowLayout tagFlowLayout15 = commentFragment.r;
                    if (tagFlowLayout15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                        tagFlowLayout15 = null;
                    }
                    tagFlowLayout15.setVisibility(8);
                    TagFlowLayout tagFlowLayout16 = commentFragment.r;
                    if (tagFlowLayout16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                    } else {
                        tagFlowLayout8 = tagFlowLayout16;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tagFlowLayout8);
                }
            });
            TagFlowLayout tagFlowLayout8 = this.q;
            if (tagFlowLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                tagFlowLayout8 = null;
            }
            tagFlowLayout8.setVisibility(0);
            TagFlowLayout tagFlowLayout9 = this.q;
            if (tagFlowLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
                tagFlowLayout9 = null;
            }
            C0DU9.LJ(tagFlowLayout9, false, C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(4));
            AppBarLayout appBarLayout5 = this.p;
            if (appBarLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
            } else {
                view = appBarLayout5;
            }
            view.setVisibility(0);
            return;
        }
        AV(false);
        AppBarLayout appBarLayout6 = this.p;
        if (appBarLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
            appBarLayout6 = null;
        }
        appBarLayout6.setExpanded(false);
        TagFlowLayout tagFlowLayout10 = this.q;
        if (tagFlowLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
            tagFlowLayout10 = null;
        }
        C0DU9.LJ(tagFlowLayout10, false, C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
        TagFlowLayout tagFlowLayout11 = this.q;
        if (tagFlowLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
            tagFlowLayout11 = null;
        }
        tagFlowLayout11.setVisibility(8);
        AppBarLayout appBarLayout7 = this.p;
        if (appBarLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
            appBarLayout7 = null;
        }
        appBarLayout7.setVisibility(8);
        TagFlowLayout tagFlowLayout12 = this.r;
        if (tagFlowLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
        } else {
            view = tagFlowLayout12;
        }
        view.setVisibility(8);
    }

    public final void wV(boolean z, boolean z2) {
        boolean z3;
        ECAdLogExtra adLogExtra;
        CommentLogParams logParams;
        String searchId;
        CommentLogParams logParams2;
        String productId = null;
        adLogExtra = null;
        ECAdLogExtra adLogExtra2 = null;
        if (z) {
            this.x = SystemClock.uptimeMillis();
            if (!this.y && C15R1.LIZ()) {
                C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                CommentParams commentParams = this.w;
                if (commentParams != null) {
                    searchId = commentParams.getSearchId();
                } else {
                    searchId = null;
                }
                CommentParams commentParams2 = this.w;
                if (commentParams2 != null && (logParams2 = commentParams2.getLogParams()) != null) {
                    adLogExtra2 = logParams2.getAdLogExtra();
                }
                Context context = getContext();
                c335400Cyd.getClass();
                C335400Cyd.LJII(searchId, adLogExtra2, context);
                this.y = true;
            }
            CommentAdapter commentAdapter = this.v;
            if (commentAdapter != null) {
                commentAdapter.z = false;
                return;
            }
            return;
        }
        if (!z2) {
            C15UM c15um = C15UM.LIZ;
            long j = this.x;
            Context context2 = getContext();
            c15um.getClass();
            C15UM.LIZJ(j, context2, null);
        }
        C0D3C c0d3c = C0D3C.LIZ;
        CommentParams commentParams3 = this.w;
        if (commentParams3 != null && commentParams3.isLuban()) {
            z3 = true;
        } else {
            z3 = false;
        }
        CommentParams commentParams4 = this.w;
        if (commentParams4 != null && (logParams = commentParams4.getLogParams()) != null) {
            adLogExtra = logParams.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        CommentParams commentParams5 = this.w;
        if (commentParams5 != null) {
            productId = commentParams5.getProductId();
        }
        String strValueOf = String.valueOf(SystemClock.uptimeMillis() - this.x);
        String str = C20568915Tw.r;
        String str2 = C20568915Tw.p;
        c0d3c.getClass();
        C0D3C.LIZIZ(z3, adLogExtra, productId, strValueOf, str, str2);
        CommentAdapter commentAdapter2 = this.v;
        if (commentAdapter2 == null) {
            return;
        }
        commentAdapter2.LLLLLLJ();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException, Resources.NotFoundException {
        String commentMonitorName;
        int marginBottom;
        int dimensionPixelSize;
        Resources resourcesPluginResources;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewParent parent;
        ViewGroup viewGroup;
        ConstraintLayout.LayoutParams layoutParams;
        int iLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        Resources resources;
        CommentExtras commentExtras;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CommentViewModel commentViewModel = this.u;
        commentViewModel.b = this.w;
        C15SE c15se = commentViewModel.z;
        CommentCacheManagerOld commentCacheManagerOld = c15se.LIZIZ;
        CommentParams commentParams = c15se.LIZ.b;
        RecyclerView recyclerView = null;
        if (commentParams == null || (commentExtras = commentParams.getCommentExtras()) == null || (commentMonitorName = commentExtras.getCommentMonitorName()) == null) {
            commentMonitorName = "";
        }
        commentCacheManagerOld.getClass();
        commentCacheManagerOld.LJII = commentMonitorName;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        CommentParams commentParams2 = this.w;
        if (commentParams2 != null) {
            marginBottom = commentParams2.getMarginBottom();
        } else {
            marginBottom = 0;
        }
        layoutParams3.bottomMargin = marginBottom;
        this.c = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ct1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ed4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.s = (CommentTitleBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (getParentFragment() instanceof AnchorV4Fragment) {
            CommentTitleBarView commentTitleBarView = this.s;
            if (commentTitleBarView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
                commentTitleBarView = null;
            }
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(commentTitleBarView.getContext());
            ConstraintLayout constraintLayout = commentTitleBarView.a;
            ViewGroup.LayoutParams layoutParams4 = constraintLayout.getLayoutParams();
            Context context = commentTitleBarView.getContext();
            if (context != null && (resources = context.getResources()) != null) {
                iLIZIZ = MathKt__MathJVMKt.roundToInt(resources.getDimension(R.dimen.__res_0x7f0702d0));
            } else {
                iLIZIZ = C357840Dtj.LIZIZ(80);
            }
            layoutParams4.height = iLIZIZ - statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams4);
            View view2 = commentTitleBarView.h;
            ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
            if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) == null) {
                marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(49) - statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
            FrameLayout frameLayout = commentTitleBarView.i;
            ViewGroup.LayoutParams layoutParams6 = frameLayout.getLayoutParams();
            if (!(layoutParams6 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6) == null) {
                marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams3.topMargin = C357840Dtj.LIZIZ(43) - statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vqo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gta);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (CommentQuestionnaireLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ar_res_0x7f0abe77);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cc9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f7007m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gxo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (CommentStatsLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gv9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.o = (CoordinatorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gv7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.p = (AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gv8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.q = (TagFlowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.r = (TagFlowLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
        TagFlowLayout tagFlowLayout = this.q;
        if (tagFlowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagLayout");
            tagFlowLayout = null;
        }
        c2399551Ipq.setViewGroupNoZoom(tagFlowLayout, 2);
        TagFlowLayout tagFlowLayout2 = this.r;
        if (tagFlowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
            tagFlowLayout2 = null;
        }
        c2399551Ipq.setViewGroupNoZoom(tagFlowLayout2, 2);
        CommentStatsLayout commentStatsLayout = this.n;
        if (commentStatsLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentStatusLayout");
            commentStatsLayout = null;
        }
        commentStatsLayout.setVisibility(0);
        AppBarLayout appBarLayout = this.p;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
            appBarLayout = null;
        }
        appBarLayout.setVisibility(0);
        CoordinatorLayout coordinatorLayout = this.o;
        if (coordinatorLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinatorContainer");
            coordinatorLayout = null;
        }
        ViewGroup.LayoutParams layoutParams7 = coordinatorLayout.getLayoutParams();
        if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams7) != null) {
            layoutParams.topToBottom = R.id.gxo;
        }
        AppBarLayout appBarLayout2 = this.p;
        if (appBarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTagContainer");
            appBarLayout2 = null;
        }
        appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.15QA
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                int iAbs = Math.abs(i);
                CommentFragment commentFragment = this.a;
                TagFlowLayout tagFlowLayout3 = null;
                if (iAbs > commentFragment.D) {
                    if (!commentFragment.E) {
                        TagFlowLayout tagFlowLayout4 = commentFragment.r;
                        if (tagFlowLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                        } else {
                            tagFlowLayout3 = tagFlowLayout4;
                        }
                        tagFlowLayout3.setVisibility(0);
                        this.a.E = true;
                        return;
                    }
                    return;
                }
                if (!commentFragment.E) {
                    return;
                }
                TagFlowLayout tagFlowLayout5 = commentFragment.r;
                if (tagFlowLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commentTagStickyLayout");
                } else {
                    tagFlowLayout3 = tagFlowLayout5;
                }
                tagFlowLayout3.setVisibility(8);
                this.a.E = false;
            }
        });
        TextView textView = this.f7007m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lookAllCommentsBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS79S0100000_42(this, 6));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.j = (DoubleColorBallStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        CommentTitleBarView commentTitleBarView2 = this.s;
        if (commentTitleBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
            commentTitleBarView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentTitleBarView2.getBackView(), new ACListenerS79S0100000_42(this, 7));
        if (getParentFragment() instanceof C15PE) {
            ActivityResultCaller parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.ICommentTopViewsAbility");
            this.F = ((C15PE) parentFragment).provideTopRightViews();
        } else if (getActivity() instanceof C15PE) {
            KeyEventDispatcher.Component activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.ICommentTopViewsAbility");
            this.F = ((C15PE) activity).provideTopRightViews();
        }
        View view3 = this.F;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams8 = view3.getLayoutParams();
            if (!(layoutParams8 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams8) == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            }
            marginLayoutParams.setMarginEnd(C357840Dtj.LIZIZ(22));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
            View view4 = this.F;
            if (view4 != null) {
                parent = view4.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.F);
            }
            CommentTitleBarView commentTitleBarView3 = this.s;
            if (commentTitleBarView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
                commentTitleBarView3 = null;
            }
            commentTitleBarView3.getTopRightControlsArea().addView(this.F);
            View view5 = this.F;
            if (view5 != null) {
                view5.setVisibility(0);
            }
        }
        CommentQuestionnaireLayout commentQuestionnaireLayout = this.g;
        if (commentQuestionnaireLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("questionnaireView");
            commentQuestionnaireLayout = null;
        }
        CommentViewModel commentViewModel2 = this.u;
        commentQuestionnaireLayout.b = commentViewModel2;
        if (commentViewModel2 != null) {
            ComponentCallbacks2 activity2 = PluginHelper.getActivity(commentQuestionnaireLayout.getContext());
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            commentViewModel2.LJIL((LifecycleOwner) activity2, new AObjectS68S0200000_7(commentQuestionnaireLayout, commentViewModel2, 1));
        }
        int screenWidth = ((ScreenUtils.getScreenWidth(getContext()) - (C357840Dtj.LIZIZ(16) * 2)) - (C357840Dtj.LIZIZ(4) * 2)) / 3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.e = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView2 = null;
        }
        Context context2 = recyclerView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        recyclerView2.setLayoutManager(new WrapContentGridLayoutManager(context2, 3));
        CommentAdapter commentAdapter = new CommentAdapter(this.u, recyclerView2, null, null);
        commentAdapter.B = screenWidth;
        commentAdapter.resetLoadMoreState();
        commentAdapter.r = new ALambdaS567S0200000_42(this, commentAdapter, 2);
        Context context3 = recyclerView2.getContext();
        if (context3 != null && (resourcesPluginResources = PluginResourcesKt.pluginResources(context3)) != null) {
            dimensionPixelSize = resourcesPluginResources.getDimensionPixelSize(R.dimen.__res_0x7f070521);
        } else {
            dimensionPixelSize = 0;
        }
        commentAdapter.g = dimensionPixelSize;
        commentAdapter.C = this.f7006O;
        Integer num = 12;
        commentAdapter.f1515m = num;
        TextView textView2 = commentAdapter.e;
        if (textView2 != null) {
            Intrinsics.checkNotNull(num);
            textView2.setTextSize(num.intValue());
        }
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context4 = recyclerView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        commentAdapter.LLLLJI(companion.getString(context4, R.string.__res_0x7f115426, new Object[0]));
        commentAdapter.LLLLLIL(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
        this.v = commentAdapter;
        recyclerView2.setAdapter(commentAdapter);
        RecyclerView.ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setAddDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            itemAnimator.setMoveDuration(0L);
        }
        C0DMN.LIZ.getClass();
        if (C0DMN.LIZIZ()) {
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
                recyclerView3 = null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, this.G);
            recyclerView3.addOnScrollListener(new RecyclerViewPerformanceMonitor(new MonitorSceneWrapper("ec_anchor_v3_goods_comment_page", jSONObject)));
        } else {
            RecyclerView recyclerView4 = this.e;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
                recyclerView4 = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Scene.SCENE_SERVICE, this.G);
            recyclerView4.addOnScrollListener(new RecyclerViewPerformanceMonitor(new MonitorSceneWrapper("ec_anchor_v3_shop_comment_page", jSONObject2)));
        }
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
        } else {
            recyclerView = recyclerView5;
        }
        recyclerView.addItemDecoration(new C20568015Tn(this.f7005J, ScreenUtils.getScreenWidth(recyclerView2.getContext()), C326420Ck9.LIZ(16.0d), C326420Ck9.LIZ(4.0d), C326420Ck9.LIZ(4.0d), screenWidth, C326420Ck9.LIZ(12.0d), false));
        recyclerView2.addOnScrollListener(new ASListenerS30S0100000_42(this, 2));
        C344460DVp.LIZ.getClass();
        if (C344460DVp.LIZJ) {
            recyclerView2.getRecycledViewPool().setMaxRecycledViews(3, 50);
            recyclerView2.getRecycledViewPool().setMaxRecycledViews(1, 9);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ec0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.k = (CommentSkuPanelView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        CommentTitleBarView commentTitleBarView4 = this.s;
        if (commentTitleBarView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
            commentTitleBarView4 = null;
        }
        CommentViewModel viewModel = this.u;
        Function0<Unit> showLoadingCB = this.H;
        Function0<Unit> recyclerViewScrollToHeadCB = this.K;
        CommentSkuPanelView commentSkuPanel = this.k;
        if (commentSkuPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentSkuPanel");
            commentSkuPanel = null;
        }
        commentTitleBarView4.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(showLoadingCB, "showLoadingCB");
        Intrinsics.checkNotNullParameter(recyclerViewScrollToHeadCB, "recyclerViewScrollToHeadCB");
        Intrinsics.checkNotNullParameter(commentSkuPanel, "commentSkuPanel");
        commentTitleBarView4.l = viewModel;
        commentTitleBarView4.d = commentSkuPanel;
        TextView textView3 = commentTitleBarView4.b;
        commentTitleBarView4.getCommentTitleText();
        textView3.setText(commentTitleBarView4.getCommentTitleText());
        if (viewModel.getDataType() != 1) {
            textView3.setMaxWidth(((int) (ScreenUtils.getScreenWidth(textView3.getContext()) * 0.4d)) - C357840Dtj.LIZIZ(12));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentTitleBarView4.e, new ACListenerS8S0500000_42(commentTitleBarView4, commentSkuPanel, viewModel, showLoadingCB, recyclerViewScrollToHeadCB, 0));
        xV(true);
        ImageButton imageButton = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rhe);
        this.f7008t = imageButton;
        if (imageButton != null) {
            imageButton.setVisibility(0);
        }
        ImageButton imageButton2 = this.f7008t;
        if (imageButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton2, new ACListenerS79S0100000_42(this, 8));
        }
        ImageButton imageButton3 = this.f7008t;
        if (imageButton3 != null) {
            imageButton3.setVisibility(8);
        }
        CommentViewModel commentViewModel3 = this.u;
        commentViewModel3.o = this.H;
        commentViewModel3.x = C02YD.LIZ();
        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
        String str = this.I;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initViewModel() 多图模式AB：key is ec_product_detail_comment_enable_multipic_mode,value is ");
        sb.append(this.u.x);
        eCommerceLogUtil.iForCommentScene(str, StringBuilderCache.release(sb));
        this.u.v = SettingKeys.getEC_COMMERCE_COMMENT_LOAD_MORE();
        CommentViewModel commentViewModel4 = this.u;
        AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 26);
        commentViewModel4.getClass();
        commentViewModel4.g.observe(this, aObjectS179S0100000_42);
        MutableLiveData<C15SJ> mutableLiveData = this.u.z.LJI;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this, new AObjectS179S0100000_42(this, 27));
        }
        CommentViewModel commentViewModel5 = this.u;
        AObjectS179S0100000_42 aObjectS179S0100000_422 = new AObjectS179S0100000_42(this, 28);
        commentViewModel5.getClass();
        commentViewModel5.h.observe(this, aObjectS179S0100000_422);
        ECLiveHybridUtil.registerJsEventSubscriber("nps_data_sync", this.P);
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag(this.I).i("评价列表 开始发起请求");
        CommentParams commentParams3 = this.w;
        if (commentParams3 != null) {
            String str2 = C20568915Tw.p;
            String tagName = commentParams3.getEnterClickTagItem().getTagName();
            Intrinsics.checkNotNullParameter(tagName, "<set-?>");
            C20568915Tw.p = tagName;
            this.K.invoke();
            ECLogService.ECLogger eCLoggerTag = eCLogService.tag(this.I);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("评价列表 发起请求的tag：");
            sb2.append(commentParams3.getEnterClickTagItem().getTagName());
            eCLoggerTag.i(StringBuilderCache.release(sb2));
            CommentViewModel commentViewModel6 = this.u;
            StatTagItem curCheckedTagItem = commentParams3.getEnterClickTagItem();
            commentViewModel6.getClass();
            Intrinsics.checkNotNullParameter(curCheckedTagItem, "curCheckedTagItem");
            commentViewModel6.z.LJI(curCheckedTagItem, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Lazy lazy = AnchorV3OptExperiment.LIZ;
        if (((Number) AnchorV3OptExperiment.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return companion.get(contextRequireContext).getView(R.layout.__res_0x7f0d0d71, viewGroup, true);
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        return PluginResourcesKt.inflate(contextRequireContext2, R.layout.__res_0x7f0d0d71, viewGroup, false);
    }
}
