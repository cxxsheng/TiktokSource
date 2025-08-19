package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail;

import X.AbstractC336600D1j;
import X.C047S;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1065310dig;
import X.C1392005Qd;
import X.C19K3;
import X.C1EEH;
import X.C1EEM;
import X.C2043807sn;
import X.C21629419e5;
import X.InterfaceC1512505pI;
import X.InterfaceC202620149v;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS35S0100000_49;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget.CommonLoadingStatusView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.AwemeWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.commerce.sdk.widget.TopRoundRelativeLayout;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS463S0000000_49;
import kotlin.jvm.internal.ALambdaS1031S0100000_49;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ECVideoDoubleFeedDetailFragment extends AbstractC336600D1j {
    public final lifecycleAwareLazy d;
    public DoubleFeedAdapter e;
    public RecyclerView f;
    public CommonLoadingStatusView g;
    public TopRoundRelativeLayout h;
    public ImageView j;
    public FrameLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9117m;
    public final boolean n;
    public DialogFragment o;
    public boolean p;
    public boolean q;
    public final C19K3 r;
    public View.OnClickListener s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9118t;
    public boolean u;
    public final C1EEH v;

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/videoexpandcontent/videodoublefeeddetail/ECVideoDoubleFeedDetailFragment";
    }

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECVideoDoubleFeedDetailFragment";
    }

    public final DoubleFeedViewModel uV() {
        return (DoubleFeedViewModel) this.d.getValue();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (uV().q) {
            this.r.tryPlayCurrentAweme();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        CommonLoadingStatusView commonLoadingStatusView = this.g;
        if (commonLoadingStatusView != null && commonLoadingStatusView.b == 0) {
            C1EEM.LIZJ(uV().d, null, null, "quit when loading");
        }
        ((CompositeDisposable) this.f9118t.getValue()).dispose();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1EEH] */
    public ECVideoDoubleFeedDetailFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DoubleFeedViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 153);
        this.d = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS128S0400000_7(this, aLambdaS873S0100000_42, orCreateKotlinClass, AFLambdaS463S0000000_49.get$arr$(1), 36));
        this.f9117m = C047S.LIZ(12);
        this.n = TiktokSkinHelper.isNightMode();
        this.q = true;
        this.r = new C19K3();
        this.s = new ACListenerS40S0100000_2(this, 1651);
        this.f9118t = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(81));
        this.u = true;
        this.v = new InterfaceC202620149v() { // from class: X.1EEH
            @Override // X.InterfaceC202620149v
            public final void LIZ(Aweme exitAweme) {
                List currentList;
                ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment;
                DoubleFeedAdapter doubleFeedAdapter;
                List currentList2;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(exitAweme, "exitAweme");
                DoubleFeedAdapter doubleFeedAdapter2 = this.LIZ.e;
                if (doubleFeedAdapter2 != null && (currentList = DiffableAdapter.DefaultImpls.getCurrentList(doubleFeedAdapter2)) != null) {
                    Iterator it = currentList.iterator();
                    while (true) {
                        String aid = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (next instanceof CommonCard) {
                            AwemeWrapper videoCardInfo = ((CommonCard) next).getVideoCardInfo();
                            if (videoCardInfo != null && (aweme = videoCardInfo.getAweme()) != null) {
                                aid = aweme.getAid();
                            }
                            if (Intrinsics.areEqual(aid, exitAweme.getAid())) {
                                if (next != null && (doubleFeedAdapter = (eCVideoDoubleFeedDetailFragment = this.LIZ).e) != null && (currentList2 = DiffableAdapter.DefaultImpls.getCurrentList(doubleFeedAdapter)) != null) {
                                    int iIndexOf = currentList2.indexOf(next);
                                    RecyclerView recyclerView = eCVideoDoubleFeedDetailFragment.f;
                                    if (recyclerView != null) {
                                        recyclerView.scrollToPosition(iIndexOf);
                                    }
                                }
                            }
                        }
                    }
                }
                this.LIZ.uV().q = false;
                ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment2 = this.LIZ;
                if (!eCVideoDoubleFeedDetailFragment2.p && eCVideoDoubleFeedDetailFragment2.q) {
                    eCVideoDoubleFeedDetailFragment2.r.tryPlayCurrentAweme();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        VideoDoubleFeedParam videoDoubleFeedParam;
        JSONObject jSONObjectLJ;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            obj = arguments.get("param_key");
        }
        if ((obj instanceof VideoDoubleFeedParam) && (videoDoubleFeedParam = (VideoDoubleFeedParam) obj) != null) {
            uV().d = videoDoubleFeedParam;
            Context context = getContext();
            if (context != null) {
                C2043807sn c2043807sn = new C2043807sn();
                C2043807sn.LIZ(c2043807sn, "video_id", videoDoubleFeedParam.getAwemeId());
                C2043807sn.LIZ(c2043807sn, "from_author_id", videoDoubleFeedParam.getAuthorId());
                C2043807sn.LIZ(c2043807sn, "source_page", videoDoubleFeedParam.getEnterFrom());
                C2043807sn.LIZ(c2043807sn, "page_name", "similar_product_homepage");
                String entranceInfo = videoDoubleFeedParam.getEntranceInfo();
                if (entranceInfo != null && (jSONObjectLJ = C1027390cjW.LJ(entranceInfo)) != null) {
                    Iterator<String> itKeys = jSONObjectLJ.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        C2043807sn.LIZ(c2043807sn, next, jSONObjectLJ.optString(next));
                    }
                }
                C1065310dig.LIZ(context, c2043807sn);
            }
        }
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        List currentList;
        String aid;
        String aid2;
        DoubleFeedAdapter doubleFeedAdapter;
        List currentList2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            DoubleFeedAdapter doubleFeedAdapter2 = this.e;
            if (doubleFeedAdapter2 != null && (currentList = DiffableAdapter.DefaultImpls.getCurrentList(doubleFeedAdapter2)) != null) {
                Iterator it = currentList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (next instanceof CommonCard) {
                        AwemeWrapper videoCardInfo = ((CommonCard) next).getVideoCardInfo();
                        if (videoCardInfo != null && (aweme2 = videoCardInfo.getAweme()) != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(aid, aid2)) {
                            if (next != null && (doubleFeedAdapter = this.e) != null && (currentList2 = DiffableAdapter.DefaultImpls.getCurrentList(doubleFeedAdapter)) != null) {
                                int iIndexOf = currentList2.indexOf(next);
                                RecyclerView recyclerView = this.f;
                                if (recyclerView != null) {
                                    recyclerView.scrollToPosition(iIndexOf);
                                }
                            }
                        }
                    }
                }
            }
            uV().q = false;
            if (!this.p && this.q) {
                this.r.tryPlayCurrentAweme();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        VideoDoubleFeedParam videoDoubleFeedParam;
        Integer numValueOf;
        RecyclerView.OnScrollListener eCFpsPerformanceMonitor;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        uV().Zk1(true, false);
        if (getContext() != null) {
            TopRoundRelativeLayout topRoundRelativeLayout = (TopRoundRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ez_res_0x7f0ac570);
            this.h = topRoundRelativeLayout;
            if (topRoundRelativeLayout != null) {
                topRoundRelativeLayout.setBorderRadius(this.f9117m);
            }
            Context context = getContext();
            if (context != null) {
                VideoDoubleFeedParam videoDoubleFeedParam2 = uV().d;
                if (videoDoubleFeedParam2 != null && videoDoubleFeedParam2.getParentEntrance() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    TopRoundRelativeLayout topRoundRelativeLayout2 = this.h;
                    if (topRoundRelativeLayout2 != null) {
                        topRoundRelativeLayout2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f081986));
                    }
                } else if (this.n) {
                    TopRoundRelativeLayout topRoundRelativeLayout3 = this.h;
                    if (topRoundRelativeLayout3 != null) {
                        topRoundRelativeLayout3.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f081987));
                    }
                } else {
                    TopRoundRelativeLayout topRoundRelativeLayout4 = this.h;
                    if (topRoundRelativeLayout4 != null) {
                        topRoundRelativeLayout4.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f081986));
                    }
                }
            }
            VideoDoubleFeedParam videoDoubleFeedParam3 = uV().d;
            if ((videoDoubleFeedParam3 != null && videoDoubleFeedParam3.getParentEntrance() == 0) || ((videoDoubleFeedParam = uV().d) != null && videoDoubleFeedParam.getParentEntrance() == 1)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gb2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vvt);
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.onx);
                this.k = frameLayout;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, this.s);
                }
                this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ony);
                Context context2 = getContext();
                if (context2 != null) {
                    VideoDoubleFeedParam videoDoubleFeedParam4 = uV().d;
                    if (videoDoubleFeedParam4 != null && videoDoubleFeedParam4.getParentEntrance() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ImageView imageView = this.j;
                        if (imageView != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f08196f);
                        }
                        TextView textView = this.l;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f06081f));
                        }
                    } else if (this.n) {
                        ImageView imageView2 = this.j;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f081970);
                        }
                        TextView textView2 = this.l;
                        if (textView2 != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f06088f));
                        }
                    } else {
                        ImageView imageView3 = this.j;
                        if (imageView3 != null) {
                            imageView3.setImageResource(R.drawable.__res_0x7f08196f);
                        }
                        TextView textView3 = this.l;
                        if (textView3 != null) {
                            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f06081f));
                        }
                    }
                }
            }
            CommonLoadingStatusView commonLoadingStatusView = (CommonLoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gxy);
            this.g = commonLoadingStatusView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
            if (commonLoadingStatusView != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(commonLoadingStatusView.getContext()), R.layout.__res_0x7f0d0766, commonLoadingStatusView, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.e0u), new ACListenerS40S0100000_2(commonLoadingStatusView, 1640));
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                CommonLoadingStatusView commonLoadingStatusView2 = this.g;
                if (commonLoadingStatusView2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(commonLoadingStatusView2.getContext()), R.layout.__res_0x7f0d0767, commonLoadingStatusView2, false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mey), new ACListenerS40S0100000_2(commonLoadingStatusView2, 1641));
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                commonLoadingStatusView.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            CommonLoadingStatusView commonLoadingStatusView3 = this.g;
            if (commonLoadingStatusView3 != null) {
                commonLoadingStatusView3.setRetryAction(new ALambdaS880S0100000_49(this, 135));
            }
            CommonLoadingStatusView commonLoadingStatusView4 = this.g;
            if (commonLoadingStatusView4 != null) {
                commonLoadingStatusView4.setEmptyAction(new ALambdaS838S0100000_7(this, 1068));
            }
            this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gxz);
            DoubleFeedAdapter doubleFeedAdapter = new DoubleFeedAdapter(this, (CompositeDisposable) this.f9118t.getValue(), this.f, uV(), this.n, this.v);
            doubleFeedAdapter.o = new InterfaceC1512505pI() { // from class: X.1EEI
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    this.a.uV().Zk1(false, false);
                }
            };
            Context context3 = getContext();
            if (context3 != null) {
                doubleFeedAdapter.LLLLLIL(C1392005Qd.LIZIZ(context3, R.string.__res_0x7f111954, new Object[0]));
            }
            Context context4 = getContext();
            if (context4 != null) {
                doubleFeedAdapter.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f06084d);
            }
            doubleFeedAdapter.resetLoadMoreState();
            this.e = doubleFeedAdapter;
            DoubleFeedViewModel doubleFeedViewModelUV = uV();
            DoubleFeedAdapter doubleFeedAdapter2 = this.e;
            doubleFeedViewModelUV.p = doubleFeedAdapter2;
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                recyclerView.setAdapter(doubleFeedAdapter2);
                recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLg
                    public final int a = C047S.LIZ(Double.valueOf(4.5d));
                    public final int b = C047S.LIZ(12);
                    public final int c = C047S.LIZ(9);

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                        int childAdapterPosition = parent.getChildAdapterPosition(view2);
                        if (childAdapterPosition == -1) {
                            return;
                        }
                        if (layoutParams2.getSpanIndex() % 2 == 0) {
                            outRect.left = this.b;
                            outRect.right = this.a;
                        } else {
                            outRect.left = this.a;
                            outRect.right = this.b;
                        }
                        if (childAdapterPosition != 0 && childAdapterPosition != 1) {
                            outRect.top = this.c;
                        }
                    }
                });
                VideoDoubleFeedParam videoDoubleFeedParam5 = uV().d;
                if (videoDoubleFeedParam5 != null && (numValueOf = Integer.valueOf(videoDoubleFeedParam5.getParentEntrance())) != null && ((numValueOf.intValue() == 0 || numValueOf.intValue() == 1) && (eCFpsPerformanceMonitor = C1027220cjF.LIZIZ().getECFpsPerformanceMonitor("fps_ec_trend_feed")) != null)) {
                    recyclerView.addOnScrollListener(eCFpsPerformanceMonitor);
                }
                recyclerView.addOnScrollListener(new ASListenerS35S0100000_49(this, 7));
            }
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment$initScribe$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DoubleFeedState) obj).getHasMore());
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment$initScribe$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DoubleFeedState) obj).isLoadingMore());
            }
        }, null, new ALambdaS1031S0100000_49(this, 4), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment$initScribe$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DoubleFeedState) obj).getShowError());
            }
        }, null, new ALambdaS985S0100000_49(this, 4), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment$initScribe$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DoubleFeedState) obj).getShowEmpty());
            }
        }, null, new ALambdaS985S0100000_49(this, 5), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment$initScribe$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DoubleFeedState) obj).getDoubleFeedCardList();
            }
        }, null, new ALambdaS985S0100000_49(this, 6), 2, null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return iCommerceServiceLIZIZ.getViewByAsyncInflater(contextRequireContext, R.layout.__res_0x7f0d0d92, viewGroup, false);
    }
}
