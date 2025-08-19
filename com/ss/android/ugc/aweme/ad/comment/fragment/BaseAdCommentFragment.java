package com.ss.android.ugc.aweme.ad.comment.fragment;

import X.AbstractC1060640db9;
import X.AnonymousClass1200;
import X.C01XS;
import X.C0B0Z;
import X.C1007470cDO;
import X.C1044600dBH;
import X.C1044610dBI;
import X.C1051840dMx;
import X.C1055500dSr;
import X.C1060580db3;
import X.C1060600db5;
import X.C1060680dbD;
import X.C12KN;
import X.C12KO;
import X.C12KP;
import X.C1318760kJT;
import X.C19818112Zc;
import X.InterfaceC1060610db6;
import X.InterfaceC1060620db7;
import Y.ASListenerS15S0100000_24;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.auto_tracker.config.TrackShowMode;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.AdCommentViewServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.CommentAdWidget;
import com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.ad.experiment.AdCommentRefreshDisableExp;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.comment.ConvertFeedbackDetailModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class BaseAdCommentFragment extends AbstractC1060640db9 {
    public RecyclerView h;
    public AdCommentFragmentAdapter j;
    public DmtStatusView k;
    public C1318760kJT l;

    /* renamed from: m, reason: collision with root package name */
    public WidgetManager f8470m;
    public int n;
    public String o;
    public ICommentListPageContainer p;
    public final int q = 10;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public C1044600dBH f8471t;
    public boolean u;
    public View v;
    public int w;

    public Map<String, Object> AV() {
        return null;
    }

    public void CV(CommentStruct it, List<C1060600db5> newList) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(newList, "newList");
    }

    public abstract void doLoadMore();

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/comment/fragment/BaseAdCommentFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseAdCommentFragment";
    }

    @Override // X.AbstractC1060640db9
    public final int uV() {
        return 9;
    }

    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            return null;
        }
        return recyclerView;
    }

    public final AdCommentFragmentAdapter xV() {
        AdCommentFragmentAdapter adCommentFragmentAdapter = this.j;
        if (adCommentFragmentAdapter != null) {
            return adCommentFragmentAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final String zV() {
        AdConvertCommentModel adConvertCommentModelLIZ;
        int type;
        Aweme aweme = this.c;
        if (aweme == null || (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme)) == null || (type = adConvertCommentModelLIZ.getType()) == 1) {
            return "service_tab";
        }
        if (type != 2) {
            if (type != 3) {
                return "service_tab";
            }
            return "product_tab";
        }
        return "app_tab";
    }

    @Override // X.AbstractC1060640db9
    public final void onTabUnSelected() {
        InterfaceC1060610db6 interfaceC1060610db6;
        this.s += System.currentTimeMillis() - this.r;
        AdCommentFragmentAdapter adCommentFragmentAdapterXV = xV();
        int basicItemCount = adCommentFragmentAdapterXV.getBasicItemCount();
        for (int i = 0; i < basicItemCount; i++) {
            Object objFindViewHolderForLayoutPosition = adCommentFragmentAdapterXV.b.findViewHolderForLayoutPosition(i);
            if ((objFindViewHolderForLayoutPosition instanceof InterfaceC1060610db6) && (interfaceC1060610db6 = (InterfaceC1060610db6) objFindViewHolderForLayoutPosition) != null) {
                interfaceC1060610db6.X1();
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        AdConvertCommentModel adConvertCommentModelLIZ;
        AdConvertCommentModel adConvertCommentModelLIZ2;
        Aweme aweme = this.c;
        if (aweme != null && (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            Aweme aweme2 = this.c;
            String convertFeedbackTagName = "服务评价";
            if (aweme2 != null && (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme2)) != null) {
                if (StringExtKt.isNotNullOrEmpty(adConvertCommentModelLIZ2.getConvertFeedbackTagName())) {
                    convertFeedbackTagName = adConvertCommentModelLIZ2.getConvertFeedbackTagName();
                } else {
                    int type = adConvertCommentModelLIZ2.getType();
                    if (type != 2) {
                        if (type == 3) {
                            convertFeedbackTagName = "商品评价";
                        }
                    } else {
                        convertFeedbackTagName = "应用评价";
                    }
                }
            }
            sb.append(convertFeedbackTagName);
            sb.append(' ');
            sb.append(CommentDisplayHelper.getDisplayCount(Long.valueOf(adConvertCommentModelLIZ.getConvertFeedbackCount())));
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "默认评价";
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        super.onCommentRootChange(commentRoot);
        this.w = 0;
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.p = commentListPageContainer;
    }

    public final void FV(String str) {
        long convertFeedbackCount;
        AdConvertCommentModel adConvertCommentModelLIZ;
        C1007470cDO c1007470cDO = new C1007470cDO();
        c1007470cDO.LJFF("tab_name", zV());
        Aweme aweme = this.c;
        if (aweme != null && (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme)) != null) {
            convertFeedbackCount = adConvertCommentModelLIZ.getConvertFeedbackCount();
        } else {
            convertFeedbackCount = 0;
        }
        c1007470cDO.LIZIZ(convertFeedbackCount, "feedback_num");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, c1007470cDO.LIZ, "com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment", "com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment", "sendUserMob", "(Ljava/lang/String;)V", "0");
    }

    public final void GV(boolean z) {
        if (z) {
            C1060580db3 c1060580db3 = xV().i;
            if (c1060580db3 != null) {
                c1060580db3.c.setVisibility(8);
            }
            getStatusView().reset();
            getStatusView().showLoading();
            return;
        }
        getStatusView().reset();
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        AnonymousClass1200 anonymousClass1200;
        Map<String, Object> map;
        Aweme aweme = this.c;
        if (aweme != null && aweme.isAd()) {
            EV(this, "otherclick", 0L, null, 6);
        } else {
            FV("ad_comment_click");
        }
        View view = this.v;
        if (view != null) {
            C12KN.LIZ();
            C0B0Z c0b0z = C12KN.LIZ;
            c0b0z.getClass();
            WeakReference<AnonymousClass1200> weakReference = c0b0z.LIZIZ.get(String.valueOf(view.hashCode()));
            if (weakReference != null && (anonymousClass1200 = weakReference.get()) != null) {
                C12KP c12kp = anonymousClass1200.LIZLLL;
                if (c12kp != null) {
                    map = c12kp.LJI;
                } else {
                    map = null;
                }
                HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                map2.put("auto_track_type", "click");
                map2.put("auto_track_version", "v2");
                C01XS.LIZ(map2);
            }
        }
        this.r = System.currentTimeMillis();
        if (this.u) {
            this.u = false;
            xV().LLLLJI(new ArrayList());
            refresh();
        }
    }

    public final void BV(int i, List newList) {
        AwemeRawAd awemeRawAdLIZIZ;
        CommentStruct commentArea;
        Intrinsics.checkNotNullParameter(newList, "newList");
        Aweme aweme = this.c;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (commentArea = awemeRawAdLIZIZ.getCommentArea()) != null) {
            CV(commentArea, newList);
            if (i == 1) {
                C1318760kJT c1318760kJT = this.l;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(new Pair(this.c, null), "comment_aweme_and_params");
                }
                C1318760kJT c1318760kJT2 = this.l;
                if (c1318760kJT2 != null) {
                    c1318760kJT2.bl1(commentArea, "comment_ad_struct");
                }
            }
            this.n = commentArea.getShowButtonNumber();
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        long jCurrentTimeMillis = this.s + (System.currentTimeMillis() - this.r);
        this.s = jCurrentTimeMillis;
        EV(this, "stay_page", jCurrentTimeMillis, null, 4);
        if (!AdCommentRefreshDisableExp.LIZ(Boolean.TRUE)) {
            this.u = true;
        }
        View view = this.v;
        if (view != null) {
            C12KN.LIZJ(view);
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        C12KO c12ko;
        Map<String, Object> map;
        this.s = 0L;
        Aweme aweme = this.c;
        if (aweme != null && aweme.isAd()) {
            EV(this, "othershow", 0L, null, 6);
        } else {
            FV("ad_comment_show");
        }
        View view = this.v;
        if (view != null) {
            C12KN.LIZ();
            C0B0Z c0b0z = C12KN.LIZ;
            c0b0z.getClass();
            WeakReference<C12KO> weakReference = c0b0z.LIZ.get(String.valueOf(view.hashCode()));
            if (weakReference != null && (c12ko = weakReference.get()) != null) {
                C12KP c12kp = c12ko.b;
                if (c12kp != null) {
                    map = c12kp.LJFF;
                } else {
                    map = null;
                }
                HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                map2.put("auto_track_type", "show");
                map2.put("auto_track_version", "v2");
                C01XS.LIZ(map2);
            }
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        String eventType;
        super.onPageParamChange(videoCommentPageParam, z);
        if (this.j == null) {
            return;
        }
        xV().f8467m = this.c;
        xV().n = zV();
        AdCommentFragmentAdapter adCommentFragmentAdapterXV = xV();
        C1044600dBH c1044600dBH = null;
        if (videoCommentPageParam != null) {
            eventType = videoCommentPageParam.getEventType();
        } else {
            eventType = null;
        }
        adCommentFragmentAdapterXV.k = eventType;
        C1044600dBH c1044600dBH2 = this.f8471t;
        if (c1044600dBH2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentWidgetParams");
        } else {
            c1044600dBH = c1044600dBH2;
        }
        c1044600dBH.LIZIZ = zV();
        if (videoCommentPageParam != null) {
            AdCommentFragmentAdapter adCommentFragmentAdapterXV2 = xV();
            adCommentFragmentAdapterXV2.getClass();
            C1051840dMx c1051840dMx = adCommentFragmentAdapterXV2.q;
            if (c1051840dMx != null) {
                c1051840dMx.LJII.setValue(videoCommentPageParam);
            }
        }
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        long convertFeedbackCount;
        String creativeIdStr;
        String creativeIdStr2;
        String logExtra;
        AdConvertCommentModel adConvertCommentModelLIZ;
        Long groupId;
        AdConvertCommentModel adConvertCommentModelLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.k = dmtStatusView;
        boolean zLIZIZ = C1055500dSr.LIZIZ();
        RecyclerView recyclerView = this.h;
        C1044600dBH c1044600dBH = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        this.j = new AdCommentFragmentAdapter(this, recyclerView, zLIZIZ, this.d, null, null);
        xV().k = this.o;
        xV().f8467m = this.c;
        xV().n = zV();
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(xV());
        getStatusView().setBuilder(null);
        HashMap map = new HashMap();
        Aweme aweme = this.c;
        long jLongValue = 0;
        if (aweme != null && (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme)) != null) {
            convertFeedbackCount = adConvertCommentModelLIZ2.getConvertFeedbackCount();
        } else {
            convertFeedbackCount = 0;
        }
        map.put("feedback_num", Long.valueOf(convertFeedbackCount));
        map.put("tab_name", zV());
        map.put("track_type", "ad_comment_fragment");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tag", "draw_ad");
        linkedHashMap.put("label", "auto_othershow");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.c);
        Comparable comparableValueOf = "";
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        linkedHashMap.put("creative_id", creativeIdStr);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.c);
        if (awemeRawAdLIZIZ2 == null || (creativeIdStr2 = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr2 = "";
        }
        linkedHashMap.put("value", creativeIdStr2);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.c);
        if (awemeRawAdLIZIZ3 == null || (logExtra = awemeRawAdLIZIZ3.getLogExtra()) == null) {
            logExtra = "";
        }
        linkedHashMap.put("log_extra", logExtra);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.c);
        if (awemeRawAdLIZIZ4 != null && (groupId = awemeRawAdLIZIZ4.getGroupId()) != null) {
            jLongValue = groupId.longValue();
        }
        linkedHashMap.put("group_id", Long.valueOf(jLongValue));
        Aweme aweme2 = this.c;
        if (aweme2 != null && (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme2)) != null) {
            comparableValueOf = Long.valueOf(adConvertCommentModelLIZ.getProductId());
        }
        linkedHashMap.put("product_id", comparableValueOf);
        String json = GsonProtectorUtils.toJson(new Gson(), map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        linkedHashMap.put("ad_extra_data", json);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        linkedHashMap2.put("label", "auto_otherclick");
        View view2 = this.v;
        if (view2 != null) {
            C1060680dbD c1060680dbD = new C1060680dbD();
            c1060680dbD.LJ = linkedHashMap;
            TrackShowMode mode = TrackShowMode.ONCE;
            Intrinsics.checkNotNullParameter(mode, "mode");
            c1060680dbD.LIZJ = mode;
            c1060680dbD.LJFF = linkedHashMap2;
            C12KN.LIZIZ(view2, c1060680dbD.LIZ());
        }
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addOnScrollListener(new ASListenerS15S0100000_24(this, 2));
        xV().j = new InterfaceC1060620db7() { // from class: X.0dbA
            @Override // X.InterfaceC1060620db7
            public final void LIZ(int i) {
                AwemeRawAd awemeRawAdLIZIZ5;
                C1318760kJT c1318760kJT;
                Aweme aweme3 = this.LIZ.c;
                if (aweme3 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ5.isCommentAreaSwitch()) {
                    BaseAdCommentFragment baseAdCommentFragment = this.LIZ;
                    if (baseAdCommentFragment.n == i && (c1318760kJT = baseAdCommentFragment.l) != null) {
                        c1318760kJT.bl1(1, "comment_ad_view_state");
                    }
                }
            }
        };
        this.l = C1318760kJT.Yk1(ViewModelProviders.of(this), this);
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        this.f8470m = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(this.l);
        }
        AFLambdaS322S0000000_24 aFLambdaS322S0000000_24 = AFLambdaS322S0000000_24.get$arr$(44);
        C1044610dBI c1044610dBI = new C1044610dBI();
        c1044610dBI.LIZ = aFLambdaS322S0000000_24;
        String strZV = zV();
        c1044610dBI.LIZIZ = strZV;
        C1044600dBH c1044600dBH2 = new C1044600dBH();
        c1044600dBH2.LIZ = c1044610dBI.LIZ;
        c1044600dBH2.LIZIZ = strZV;
        this.f8471t = c1044600dBH2;
        IAdCommentViewService iAdCommentViewServiceLJI = AdCommentViewServiceImpl.LJI();
        C1044600dBH c1044600dBH3 = this.f8471t;
        if (c1044600dBH3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentWidgetParams");
        } else {
            c1044600dBH = c1044600dBH3;
        }
        CommentAdWidget commentAdWidgetLJ = iAdCommentViewServiceLJI.LJ(c1044600dBH);
        WidgetManager widgetManager = this.f8470m;
        if (widgetManager != null) {
            widgetManager.load(R.id.eys, commentAdWidgetLJ);
        }
        C1318760kJT c1318760kJT = this.l;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(0, "comment_ad_view_state");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d126b, viewGroup, false);
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void EV(BaseAdCommentFragment baseAdCommentFragment, String label, long j, String str, int i) {
        ConvertFeedbackDetailModel convertFeedbackDetailModel;
        long convertFeedbackCount;
        Object objValueOf;
        Object objValueOf2;
        AdConvertCommentModel adConvertCommentModelLIZ;
        AdConvertCommentModel adConvertCommentModelLIZ2;
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        baseAdCommentFragment.getClass();
        Intrinsics.checkNotNullParameter(label, "label");
        Aweme aweme = baseAdCommentFragment.c;
        if (aweme != null && (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme)) != null) {
            convertFeedbackDetailModel = adConvertCommentModelLIZ2.getConvertFeedbackDetailModel();
        } else {
            convertFeedbackDetailModel = null;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(baseAdCommentFragment.c), label, null);
        Aweme aweme2 = baseAdCommentFragment.c;
        if (aweme2 != null && (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme2)) != null) {
            convertFeedbackCount = adConvertCommentModelLIZ.getConvertFeedbackCount();
        } else {
            convertFeedbackCount = 0;
        }
        c19818112ZcLJ.LIZJ(Long.valueOf(convertFeedbackCount), "feedback_num");
        c19818112ZcLJ.LJ(baseAdCommentFragment.AV());
        c19818112ZcLJ.LIZJ(baseAdCommentFragment.zV(), "tab_name");
        if (convertFeedbackDetailModel != null) {
            objValueOf = Double.valueOf(convertFeedbackDetailModel.getApplauseRate());
        } else {
            objValueOf = 0;
        }
        c19818112ZcLJ.LIZJ(objValueOf, "grade_rate");
        if (convertFeedbackDetailModel != null) {
            objValueOf2 = Double.valueOf(convertFeedbackDetailModel.getNegativeRate());
        } else {
            objValueOf2 = 0;
        }
        c19818112ZcLJ.LIZJ(objValueOf2, "neg_rate");
        if (j > 0) {
            c19818112ZcLJ.LIZJ(Long.valueOf(j), "duration");
        }
        if (str != null) {
            c19818112ZcLJ.LIZLLL(str, "refer");
        }
        c19818112ZcLJ.LJIIIZ();
    }
}
