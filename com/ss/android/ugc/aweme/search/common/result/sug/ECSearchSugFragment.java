package com.ss.android.ugc.aweme.search.common.result.sug;

import X.C0G0D;
import X.C0K2F;
import X.C0YJD;
import X.C0YNH;
import X.C1164630gIs;
import X.C1164640gIt;
import X.C1166120gLH;
import X.C1166130gLI;
import X.C1166140gLJ;
import X.C1166150gLK;
import X.C1166170gLM;
import X.C1166180gLN;
import X.C1166240gLT;
import X.C1166260gLV;
import X.C1166290gLY;
import X.C1166310gLa;
import X.C1166320gLb;
import X.C1166330gLc;
import X.C1166930gMa;
import X.C1166950gMc;
import X.C1167010gMi;
import X.C1168140gOX;
import X.C1181180gjZ;
import X.C1182480glf;
import X.C1972707hK;
import X.C1IUN;
import X.C2038507rw;
import X.C2045007sz;
import X.C877210YMq;
import X.C882420Ycn;
import X.InterfaceC1164620gIr;
import X.InterfaceC1166190gLO;
import X.InterfaceC1992507kW;
import Y.ACListenerS63S0100000_26;
import Y.ASListenerS7S0000000_26;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchSugResponse;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.init.EcomSearchSliceHelper;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.settings.EcSearchSliceSugAb;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SugExtra;
import com.ss.android.ugc.aweme.settings.ECPredictPrefetchSugNumber;
import com.ss.android.ugc.aweme.settings.ECSearchPredictAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictEntranceAB;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ECSearchSugFragment extends AmeBaseFragment implements InterfaceC1164620gIr, InterfaceC1166190gLO {
    public RecyclerView c;
    public ViewGroup d;
    public TextView e;
    public String f;
    public C1166170gLM g;
    public ECSearchViewModel h;
    public C1181180gjZ j;
    public C1166240gLT k;
    public ECSearchSugViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f12063m;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/result/sug/ECSearchSugFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECSearchSugFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public ECSearchSugFragment() {
        ComplianceServiceProvider.businessService().isGuestMode();
    }

    public final ECSearchParam vV() {
        ECSearchViewModel eCSearchViewModel = this.h;
        if (eCSearchViewModel != null) {
            return eCSearchViewModel.j;
        }
        return null;
    }

    @Override // X.InterfaceC1166190gLO
    public final void D1() {
        C1166240gLT c1166240gLTXV;
        if (isViewValid() && (c1166240gLTXV = xV()) != null) {
            c1166240gLTXV.LLLLIL(this.c, null);
        }
    }

    public final C1166240gLT xV() {
        C1166240gLT c1166240gLT;
        if (this.k == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                c1166240gLT = new C1166240gLT(activity, this);
            } else {
                c1166240gLT = null;
            }
            this.k = c1166240gLT;
        }
        return this.k;
    }

    public final void BV() {
        String str;
        String str2;
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        C1166240gLT c1166240gLTXV = xV();
        String str3 = "";
        if (c1166240gLTXV != null) {
            str = c1166240gLTXV.b;
            if (str == null) {
                str = "";
            }
        } else {
            str = null;
        }
        String strLIZIZ = c882420Ycn.LIZIZ(str);
        String strWV = wV();
        ECSearchViewModel eCSearchViewModel = this.h;
        if (eCSearchViewModel != null && (str2 = eCSearchViewModel.b) != null) {
            str3 = str2;
        }
        ECSearchSugMobEvent eCSearchSugMobEvent = new ECSearchSugMobEvent();
        eCSearchSugMobEvent.LJJJJI("show");
        eCSearchSugMobEvent.LJJI("sug_keyword", str3);
        eCSearchSugMobEvent.LJJLIIIJL(strLIZIZ);
        eCSearchSugMobEvent.LJLIIIL(strWV);
        eCSearchSugMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1166950gMc.LIZIZ();
        C1166240gLT c1166240gLTXV = xV();
        if (c1166240gLTXV != null && c1166240gLTXV.h) {
            Lazy lazy = EcomSearchSliceHelper.LIZ;
            SlcRenderContext slcRenderContext = c1166240gLTXV.f;
            ISlcTemplateLoader iSlcTemplateLoader = c1166240gLTXV.g;
            if (slcRenderContext != null) {
                slcRenderContext.destroy();
            }
            if (iSlcTemplateLoader != null) {
                iSlcTemplateLoader.release();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ECSearchContentType value;
        C1166240gLT c1166240gLTXV;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        super.onResume();
        ECSearchViewModel eCSearchViewModel = this.h;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        if (value == ECSearchContentType.SUG && (c1166240gLTXV = xV()) != null && c1166240gLTXV.getItemCount() > 0) {
            BV();
        }
    }

    public final String wV() {
        int iIntValue;
        TabFeedModel tabFeedModelYk1;
        NextLiveData<Integer> nextLiveDataYk1;
        Integer value;
        if (getActivity() != null) {
            ECSearchTabViewModel eCSearchTabViewModelLIZ = C2038507rw.LIZ(getParentFragment());
            if (eCSearchTabViewModelLIZ != null && (nextLiveDataYk1 = eCSearchTabViewModelLIZ.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(getParentFragment());
            if (eCTabFeedManagerLIZ == null || (tabFeedModelYk1 = eCTabFeedManagerLIZ.Yk1(iIntValue)) == null) {
                return null;
            }
            return tabFeedModelYk1.getTabType();
        }
        return "goods";
    }

    public final void AV() {
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        ECSearchContentType value;
        String str;
        boolean z;
        String str2;
        String sugSource;
        String groupId;
        String enterFrom;
        String enterFromSecond;
        String sugServerExtra;
        List<C1166310gLa> listLIZJ;
        String str3;
        SearchEnterParam searchEnterParam;
        SugExtra sugExtra;
        SearchEnterParam searchEnterParam2;
        SearchEnterParam searchEnterParam3;
        SugExtra sugExtra2;
        ECSearchParam eCSearchParam;
        ECSearchParam eCSearchParam2;
        String sugHint;
        String str4;
        String enterFrom2;
        String enterFrom3;
        C1166240gLT c1166240gLTXV;
        ECSearchContentType eCSearchContentType;
        if (!isViewValid()) {
            return;
        }
        ECSearchViewModel eCSearchViewModel = this.h;
        String enterFromSecond2 = null;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null && (value = nextLiveDataZk1.getValue()) != null && C1166150gLK.LIZ[value.ordinal()] == 1) {
            ECSearchViewModel eCSearchViewModel2 = this.h;
            String str5 = "";
            if (eCSearchViewModel2 == null || (str = eCSearchViewModel2.b) == null) {
                str = "";
            }
            if (TextUtils.equals(str, this.f)) {
                ECSearchViewModel eCSearchViewModel3 = this.h;
                if (eCSearchViewModel3 != null) {
                    eCSearchContentType = eCSearchViewModel3.h;
                } else {
                    eCSearchContentType = null;
                }
                if (eCSearchContentType == ECSearchContentType.SUG || str.length() == 0) {
                    return;
                }
            }
            this.f = str;
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1166240gLT c1166240gLTXV2 = xV();
                if (c1166240gLTXV2 != null && c1166240gLTXV2.getItemCount() > 0 && (c1166240gLTXV = xV()) != null) {
                    c1166240gLTXV.LLLLIL(this.c, null);
                }
                this.f = null;
                ViewGroup viewGroup = this.d;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                RecyclerView recyclerView = this.c;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                ECSearchViewModel eCSearchViewModel4 = this.h;
                if (eCSearchViewModel4 == null) {
                    return;
                }
                eCSearchViewModel4.Yk1(ECSearchContentType.MIDDLE, false);
                return;
            }
            ECSearchViewModel eCSearchViewModel5 = this.h;
            if (eCSearchViewModel5 != null && (eCSearchParam = eCSearchViewModel5.j) != null && eCSearchParam.getHideSug() == 1) {
                RecyclerView recyclerView2 = this.c;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(8);
                }
                ECSearchViewModel eCSearchViewModel6 = this.h;
                if (eCSearchViewModel6 != null && (eCSearchParam2 = eCSearchViewModel6.j) != null && (sugHint = eCSearchParam2.getSugHint()) != null && sugHint.length() != 0) {
                    ViewGroup viewGroup2 = this.d;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    ECSearchViewModel eCSearchViewModel7 = this.h;
                    if (eCSearchViewModel7 != null) {
                        str4 = eCSearchViewModel7.b;
                    } else {
                        str4 = null;
                    }
                    TextView textView = this.e;
                    if (textView != null) {
                        textView.setText(sugHint);
                    }
                    C1166180gLN c1166180gLN = new C1166180gLN("linking_words_show");
                    c1166180gLN.LIZJ("raw_query", str4);
                    ECSearchParam eCSearchParamVV = vV();
                    if (eCSearchParamVV != null) {
                        enterFrom2 = eCSearchParamVV.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    c1166180gLN.LIZJ("enter_from", enterFrom2);
                    ECSearchParam eCSearchParamVV2 = vV();
                    if (eCSearchParamVV2 != null) {
                        enterFrom3 = eCSearchParamVV2.getEnterFrom();
                    } else {
                        enterFrom3 = null;
                    }
                    c1166180gLN.LIZJ("search_position", enterFrom3);
                    ECSearchParam eCSearchParamVV3 = vV();
                    if (eCSearchParamVV3 != null) {
                        enterFromSecond2 = eCSearchParamVV3.getEnterFromSecond();
                    }
                    c1166180gLN.LIZJ("enter_from_second", enterFromSecond2);
                    c1166180gLN.LIZLLL();
                    ViewGroup viewGroup3 = this.d;
                    if (viewGroup3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new View.OnClickListener() { // from class: X.04jm
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1223504jm.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1223504jm viewOnClickListenerC1223504jm, View view) {
                                String simpleName;
                                viewOnClickListenerC1223504jm.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1223504jm.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.sug1.ECSearchSugFragment$showSugHint$1", "com_ss_android_ugc_aweme_search_common_result_sug_ECSearchSugFragment$showSugHint$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    TextView textView2 = this.e;
                    if (textView2 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS63S0100000_26(this, 50));
                    return;
                }
                ViewGroup viewGroup4 = this.d;
                if (viewGroup4 == null) {
                    return;
                }
                viewGroup4.setVisibility(8);
                return;
            }
            if (this.f12063m == null) {
                this.f12063m = Boolean.TRUE;
            }
            ECSearchViewModel eCSearchViewModel8 = this.h;
            if (eCSearchViewModel8 == null || (str2 = eCSearchViewModel8.b) == null) {
                str2 = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1167010gMi c1167010gMi = new C1167010gMi(str2);
            c1167010gMi.LIZIZ = jCurrentTimeMillis;
            ((HashMap) C1166930gMa.LIZ).put(str2, c1167010gMi);
            C1166950gMc.LIZJ(getContext());
            SearchSugRequest searchSugRequest = new SearchSugRequest();
            searchSugRequest.keyword = str2;
            ECSearchParam eCSearchParamVV4 = vV();
            if (eCSearchParamVV4 == null || (searchEnterParam3 = eCSearchParamVV4.getSearchEnterParam()) == null || (sugExtra2 = searchEnterParam3.getSugExtra()) == null || (sugSource = sugExtra2.getSugSource()) == null) {
                sugSource = "ecom_order";
            }
            searchSugRequest.source = sugSource;
            ECSearchParam eCSearchParamVV5 = vV();
            if (eCSearchParamVV5 == null || (searchEnterParam2 = eCSearchParamVV5.getSearchEnterParam()) == null || (groupId = searchEnterParam2.getGroupId()) == null) {
                groupId = "";
            }
            searchSugRequest.gid = groupId;
            searchSugRequest.sessionInfoJson = GsonUtil.toJson(C1166260gLV.LIZ);
            ECSearchParam eCSearchParamVV6 = vV();
            if (eCSearchParamVV6 == null || (enterFrom = eCSearchParamVV6.getEnterFrom()) == null) {
                enterFrom = "";
            }
            searchSugRequest.enterFrom = enterFrom;
            ECSearchParam eCSearchParamVV7 = vV();
            if (eCSearchParamVV7 == null || (enterFromSecond = eCSearchParamVV7.getEnterFromSecond()) == null) {
                enterFromSecond = "";
            }
            searchSugRequest.enterFromSecond = enterFromSecond;
            ECSearchParam eCSearchParamVV8 = vV();
            if (eCSearchParamVV8 == null || (searchEnterParam = eCSearchParamVV8.getSearchEnterParam()) == null || (sugExtra = searchEnterParam.getSugExtra()) == null || (sugServerExtra = sugExtra.getSugServerExtra()) == null) {
                sugServerExtra = "";
            }
            searchSugRequest.sugServerExtra = sugServerExtra;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LJJJJZI(getActivity()) != null && (str3 = C1164630gIs.g) != null) {
                str5 = str3;
            }
            searchSugRequest.pitayaUploadInfo = str5;
            C1166170gLM c1166170gLM = this.g;
            if (c1166170gLM != null) {
                c1166170gLM.f = searchSugRequest;
                QmiHandler.removeCallbacks2(c1166170gLM.a, c1166170gLM.g);
                c1166170gLM.a.post(c1166170gLM.g);
            }
            C1166290gLY c1166290gLY = C1166260gLV.LIZ;
            if (c1166290gLY == null || (listLIZJ = c1166290gLY.LIZJ()) == null) {
                return;
            }
            listLIZJ.add(new C1166310gLa(str2, String.valueOf(System.currentTimeMillis())));
        }
    }

    @Override // X.InterfaceC1164620gIr
    public final void rH(String str) {
        String str2;
        ECSearchViewModel eCSearchViewModel = this.h;
        if (eCSearchViewModel != null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            eCSearchViewModel.cl1(str2, false);
        }
        ECSearchViewModel eCSearchViewModel2 = this.h;
        if (eCSearchViewModel2 != null) {
            eCSearchViewModel2.b = str;
        }
        AV();
    }

    @Override // X.InterfaceC1166190gLO
    public final void QL0(ECSearchSugResponse eCSearchSugResponse) {
        Unit unit;
        if (!isViewValid()) {
            return;
        }
        if (eCSearchSugResponse == null) {
            unit = null;
        } else {
            try {
                CV(eCSearchSugResponse);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.sug1.ecs14", "ogseasuglisu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(unit);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ECSearchParam eCSearchParam;
        String strLIZJ;
        C1181180gjZ c1181180gjZ;
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        super.onCreate(bundle);
        String sourceBtmToken = null;
        if (getActivity() != null) {
            getActivity();
            this.h = C0YJD.LIZ(getParentFragment());
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            if (fragmentActivityRequireActivity != null) {
                c1181180gjZ = (C1181180gjZ) new ViewModelProvider(fragmentActivityRequireActivity).get(C1181180gjZ.class);
            } else {
                c1181180gjZ = null;
            }
            this.j = c1181180gjZ;
            ECSearchViewModel eCSearchViewModel = this.h;
            if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
                nextLiveDataZk1.observe(this, new C0K2F(new ALambdaS910S0100000_26(this, 412)));
            }
        }
        ECSearchViewModel eCSearchViewModel2 = this.h;
        if (eCSearchViewModel2 != null && (eCSearchParam = eCSearchViewModel2.j) != null) {
            String enterFrom = eCSearchParam.getEnterFrom();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            C1166120gLH[] c1166120gLHArrLIZIZ = C1166130gLI.LIZIZ();
            int length = c1166120gLHArrLIZIZ.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                C1166120gLH c1166120gLH = c1166120gLHArrLIZIZ[i];
                List<String> listLIZ = c1166120gLH.LIZ();
                if (listLIZ != null && listLIZ.contains(enterFrom)) {
                    C1166140gLJ c1166140gLJLIZIZ = c1166120gLH.LIZIZ();
                    if (c1166140gLJLIZIZ != null && (strLIZJ = c1166140gLJLIZIZ.LIZJ()) != null && strLIZJ.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setBtm sug is ");
                        sb.append(strLIZJ);
                        CrashlyticsWrapper.log("ECSearchSugFragment", StringBuilderCache.release(sb));
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        SearchEnterParam searchEnterParam = eCSearchParam.getSearchEnterParam();
                        if (searchEnterParam != null) {
                            sourceBtmToken = searchEnterParam.getSourceBtmToken();
                        }
                        btmSDK.registerBtmPageOnCreate(this, strLIZJ, sourceBtmToken);
                        return;
                    }
                } else {
                    i++;
                }
            }
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            SearchEnterParam searchEnterParam2 = eCSearchParam.getSearchEnterParam();
            if (searchEnterParam2 != null) {
                sourceBtmToken = searchEnterParam2.getSourceBtmToken();
            }
            btmSDK2.registerBtmPageOnCreate(this, "a1128.b37436", sourceBtmToken);
        }
    }

    public final void CV(final ECSearchSugResponse eCSearchSugResponse) throws JSONException {
        SearchEnterParam searchEnterParam;
        String str;
        String info;
        String imprId;
        String enterSearchFrom;
        Integer num;
        String keyword;
        SearchEnterParam searchEnterParam2;
        String strLIZ;
        Integer numValueOf;
        String wordsSource;
        String queryId;
        String poiId;
        ECSearchSugViewModel eCSearchSugViewModelLIZ;
        SearchSugEntity searchSugEntity;
        String enterGroupId;
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        String previousPage = null;
        if (CollectionUtils.isEmpty(eCSearchSugResponse.LJJLIIIJLJLI())) {
            C1166240gLT c1166240gLTXV = xV();
            if (c1166240gLTXV != null) {
                c1166240gLTXV.LLLLIL(this.c, null);
                return;
            }
            return;
        }
        C1166240gLT c1166240gLTXV2 = xV();
        if (c1166240gLTXV2 != null) {
            c1166240gLTXV2.c = eCSearchSugResponse.h;
            c1166240gLTXV2.b = eCSearchSugResponse.getRequestId();
            c1166240gLTXV2.LLLLIL(this.c, eCSearchSugResponse.LJJLIIIJLJLI());
        }
        if (!CollectionUtils.isEmpty(eCSearchSugResponse.LJJLIIIJLJLI())) {
            BV();
            ECSearchParam eCSearchParamVV = vV();
            if (eCSearchParamVV != null) {
                searchEnterParam = eCSearchParamVV.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            C1166240gLT c1166240gLTXV3 = xV();
            if (c1166240gLTXV3 != null) {
                str = c1166240gLTXV3.b;
                if (str == null) {
                    str = "";
                }
            } else {
                str = null;
            }
            String strLIZIZ = c882420Ycn.LIZIZ(str);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("raw_query", eCSearchSugResponse.h);
            RecommendWordMob recommendWordMob = eCSearchSugResponse.getRecommendWordMob();
            if (recommendWordMob != null) {
                info = recommendWordMob.getInfo();
            } else {
                info = null;
            }
            eventMapBuilderNewBuilder.appendParam("info", info);
            eventMapBuilderNewBuilder.appendParam("sug_session_id", C1166260gLV.LIZ());
            LogPbBean logPb = eCSearchSugResponse.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
            eventMapBuilderNewBuilder.appendParam("log_pb", strLIZIZ);
            if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                enterSearchFrom = "search_order_center";
            }
            eventMapBuilderNewBuilder.appendParam("search_position", enterSearchFrom);
            if (searchEnterParam != null && (enterGroupId = searchEnterParam.getEnterGroupId()) != null && enterGroupId.length() != 0) {
                eventMapBuilderNewBuilder.appendParam("enter_group_id", enterGroupId);
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            int size = C0G0D.LIZ(eCSearchSugResponse.LJJLIIIJLJLI()).size();
            for (int i = 0; i < size; i++) {
                List<SearchSugEntity> listLJJLIIIJLJLI = eCSearchSugResponse.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI != null && (searchSugEntity = listLJJLIIIJLJLI.get(i)) != null) {
                    searchSugEntity.LJIIJJI(mapBuilder);
                }
            }
            if (this.l == null) {
                if (getActivity() != null) {
                    eCSearchSugViewModelLIZ = C2045007sz.LIZ(getParentFragment());
                } else {
                    eCSearchSugViewModelLIZ = null;
                }
                this.l = eCSearchSugViewModelLIZ;
            }
            ECSearchSugViewModel eCSearchSugViewModel = this.l;
            if (eCSearchSugViewModel != null) {
                num = eCSearchSugViewModel.b;
            } else {
                num = null;
            }
            ECSearchParam eCSearchParamVV2 = vV();
            if (eCSearchParamVV2 != null) {
                keyword = eCSearchParamVV2.getKeyword();
            } else {
                keyword = null;
            }
            String searchSessionId = C1IUN.LIZJ.getSearchSessionId();
            ECSearchParam eCSearchParamVV3 = vV();
            if (eCSearchParamVV3 != null) {
                searchEnterParam2 = eCSearchParamVV3.getSearchEnterParam();
            } else {
                searchEnterParam2 = null;
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LJJJJZI(getActivity()) != null) {
                strLIZ = C1168140gOX.LIZ();
            } else {
                strLIZ = null;
            }
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            List<SearchSugEntity> listLJJLIIIJLJLI2 = eCSearchSugResponse.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI2 != null) {
                numValueOf = Integer.valueOf(listLJJLIIIJLJLI2.size());
            } else {
                numValueOf = null;
            }
            trendingShowMobEvent.LLIIJI(numValueOf);
            RecommendWordMob recommendWordMob2 = eCSearchSugResponse.getRecommendWordMob();
            if (recommendWordMob2 != null) {
                wordsSource = recommendWordMob2.getWordsSource();
            } else {
                wordsSource = null;
            }
            trendingShowMobEvent.LLIIL(wordsSource);
            RecommendWordMob recommendWordMob3 = eCSearchSugResponse.getRecommendWordMob();
            if (recommendWordMob3 != null) {
                queryId = recommendWordMob3.getQueryId();
            } else {
                queryId = null;
            }
            trendingShowMobEvent.LJLLLLLL(queryId);
            if (searchEnterParam2 != null) {
                poiId = searchEnterParam2.getPoiId();
            } else {
                poiId = null;
            }
            trendingShowMobEvent.LJJLIIIJLLLLLLLZ(poiId);
            trendingShowMobEvent.LLD(num);
            trendingShowMobEvent.LJLLL(keyword);
            trendingShowMobEvent.LJLLJ(C1164640gIt.LIZ(getActivity()));
            if (searchEnterParam2 != null) {
                previousPage = searchEnterParam2.getPreviousPage();
            }
            trendingShowMobEvent.LJJJ(previousPage);
            trendingShowMobEvent.LLIIIJ("0");
            trendingShowMobEvent.LJLJLLL();
            trendingShowMobEvent.appendExtraParams(mapBuilder);
            TrendingShowMobEvent trendingShowMobEvent2 = trendingShowMobEvent;
            trendingShowMobEvent2.LLIIIILZ(strLIZ);
            trendingShowMobEvent2.LJ("search_session_id", searchSessionId, InterfaceC1992507kW.LIZ);
            trendingShowMobEvent2.post();
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0gNV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str2;
                String str3;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                Integer numValueOf5;
                Integer numValueOf6;
                Integer numValueOf7;
                C1167550gNa c1167550gNa;
                String str4;
                C1167550gNa c1167550gNa2;
                String str5;
                C1167550gNa c1167550gNa3;
                String str6;
                C1167550gNa c1167550gNa4;
                String str7;
                C1167550gNa c1167550gNa5;
                String str8;
                C1167550gNa c1167550gNa6;
                String str9;
                C1167550gNa c1167550gNa7;
                String str10;
                String keyword2 = eCSearchSugResponse.h;
                Intrinsics.checkNotNullExpressionValue(keyword2, "keyword");
                C1167010gMi c1167010gMiLIZ = C1166930gMa.LIZ(keyword2);
                c1167010gMiLIZ.getClass();
                if (!Intrinsics.areEqual(c1167010gMiLIZ, C1166940gMb.LIZ)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1167010gMiLIZ.LJFF = (int) (jCurrentTimeMillis - c1167010gMiLIZ.LIZIZ);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cost", c1167010gMiLIZ.LJFF);
                    jSONObject.put("is_ecom_search", 1);
                    if (EcSearchSliceSugAb.LIZ()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    jSONObject.put("is_slice", str2);
                    InterfaceC1167540gNZ interfaceC1167540gNZ = c1167010gMiLIZ.LJ;
                    if (interfaceC1167540gNZ != null) {
                        Intrinsics.checkNotNull(interfaceC1167540gNZ);
                        C1167510gNW requestLog = interfaceC1167540gNZ.getRequestLog();
                        if (requestLog != null) {
                            C1167520gNX c1167520gNX = requestLog.LIZ;
                            Integer numValueOf8 = null;
                            if (c1167520gNX != null) {
                                str3 = c1167520gNX.LIZ;
                            } else {
                                str3 = null;
                            }
                            jSONObject.put("libcore", str3);
                            C1167530gNY c1167530gNY = requestLog.LIZIZ;
                            if (c1167530gNY != null && (c1167550gNa7 = c1167530gNY.LIZ) != null && (str10 = c1167550gNa7.LIZ) != null) {
                                numValueOf2 = Integer.valueOf(Integer.parseInt(str10));
                            } else {
                                numValueOf2 = null;
                            }
                            jSONObject.put("body_recv", numValueOf2);
                            C1167530gNY c1167530gNY2 = requestLog.LIZIZ;
                            if (c1167530gNY2 != null && (c1167550gNa6 = c1167530gNY2.LIZ) != null && (str9 = c1167550gNa6.LIZIZ) != null) {
                                numValueOf3 = Integer.valueOf(Integer.parseInt(str9));
                            } else {
                                numValueOf3 = null;
                            }
                            jSONObject.put("dns", numValueOf3);
                            C1167530gNY c1167530gNY3 = requestLog.LIZIZ;
                            if (c1167530gNY3 != null && (c1167550gNa5 = c1167530gNY3.LIZ) != null && (str8 = c1167550gNa5.LIZJ) != null) {
                                numValueOf4 = Integer.valueOf(Integer.parseInt(str8));
                            } else {
                                numValueOf4 = null;
                            }
                            jSONObject.put("inner", numValueOf4);
                            C1167530gNY c1167530gNY4 = requestLog.LIZIZ;
                            if (c1167530gNY4 != null && (c1167550gNa4 = c1167530gNY4.LIZ) != null && (str7 = c1167550gNa4.LIZLLL) != null) {
                                numValueOf5 = Integer.valueOf(Integer.parseInt(str7));
                            } else {
                                numValueOf5 = null;
                            }
                            jSONObject.put("rtt", numValueOf5);
                            C1167530gNY c1167530gNY5 = requestLog.LIZIZ;
                            if (c1167530gNY5 != null && (c1167550gNa3 = c1167530gNY5.LIZ) != null && (str6 = c1167550gNa3.LJI) != null) {
                                numValueOf6 = Integer.valueOf(Integer.parseInt(str6));
                            } else {
                                numValueOf6 = null;
                            }
                            jSONObject.put("send", numValueOf6);
                            C1167530gNY c1167530gNY6 = requestLog.LIZIZ;
                            if (c1167530gNY6 != null && (c1167550gNa2 = c1167530gNY6.LIZ) != null && (str5 = c1167550gNa2.LJIIIIZZ) != null) {
                                numValueOf7 = Integer.valueOf(Integer.parseInt(str5));
                            } else {
                                numValueOf7 = null;
                            }
                            jSONObject.put("tcp", numValueOf7);
                            C1167530gNY c1167530gNY7 = requestLog.LIZIZ;
                            if (c1167530gNY7 != null && (c1167550gNa = c1167530gNY7.LIZ) != null && (str4 = c1167550gNa.LJIIIZ) != null) {
                                numValueOf8 = Integer.valueOf(Integer.parseInt(str4));
                            }
                            jSONObject.put("ttfb", numValueOf8);
                        }
                        InterfaceC1167540gNZ interfaceC1167540gNZ2 = c1167010gMiLIZ.LJ;
                        Intrinsics.checkNotNull(interfaceC1167540gNZ2);
                        BaseHttpRequestInfo requestInfo = interfaceC1167540gNZ2.getRequestInfo();
                        if (requestInfo != null) {
                            long j = requestInfo.totalTime;
                            if (j > 0) {
                                jSONObject.put("timing_total", j);
                                int iOptInt = jSONObject.optInt("inner");
                                if (iOptInt > 0) {
                                    jSONObject.put("timing_net", requestInfo.totalTime - iOptInt);
                                }
                                jSONObject.put("triggerNetCost", c1167010gMiLIZ.LIZJ - c1167010gMiLIZ.LIZIZ);
                                jSONObject.put("timing_gap_start", requestInfo.requestStart - c1167010gMiLIZ.LIZJ);
                                jSONObject.put("timing_gap_end", c1167010gMiLIZ.LIZLLL - requestInfo.requestEnd);
                                jSONObject.put("client_cost", c1167010gMiLIZ.LJFF - requestInfo.totalTime);
                                jSONObject.put("view_draw_cost", jCurrentTimeMillis - c1167010gMiLIZ.LIZLLL);
                            }
                        }
                    }
                    jSONObject.put("is_saas", ProfileManager.VERSION);
                    JsonObject jsonObject = c1167010gMiLIZ.LJI;
                    if (jsonObject != null) {
                        try {
                            Set<String> setKeySet = jsonObject.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                            for (String str11 : setKeySet) {
                                JsonPrimitive asJsonPrimitive = jsonObject.get(str11).getAsJsonPrimitive();
                                if (asJsonPrimitive.isNumber()) {
                                    jSONObject.put(str11, asJsonPrimitive.getAsNumber());
                                } else if (asJsonPrimitive.isBoolean()) {
                                    jSONObject.put(str11, asJsonPrimitive.getAsBoolean());
                                } else if (asJsonPrimitive.isString()) {
                                    jSONObject.put(str11, asJsonPrimitive.getAsString());
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mob.ecs42", "puser1ticos", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        Object obj = jSONObject.get(itKeys.next());
                        if (((obj instanceof Integer) && ((Number) obj).intValue() < 0) || ((obj instanceof Long) && ((Number) obj).longValue() < 0)) {
                            itKeys.remove();
                        }
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_trigger_sug_monitor", jSONObject, "com.ss.android.ugc.aweme.search.common.mob.ECSearchSugShowEvent", "com.ss.android.ugc.aweme.search.common.mob.ECSearchSugShowEvent", "end", "()V", "0");
                    TerminalMonitor.monitorCommonLog("search_trigger_sug_monitor", jSONObject);
                    HashMap map = (HashMap) C1166930gMa.LIZ;
                    if (Intrinsics.areEqual(map.get(c1167010gMiLIZ.LIZ), c1167010gMiLIZ)) {
                        map.remove(c1167010gMiLIZ.LIZ);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1166170gLM c1166170gLM = new C1166170gLM(this);
        this.g = c1166170gLM;
        c1166170gLM.LJJ(this);
        AV();
    }

    public final void zV(View view, View view2) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        Context context = getContext();
        if (context != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, android.R.color.white);
            float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
            float fDip2Px2 = UIUtils.dip2Px(getContext(), 8.0f);
            float fDip2Px3 = UIUtils.dip2Px(getContext(), 6.0f);
            float[] fArr = {fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f};
            if (SearchNewDesignEraAB.INSTANCE.enable()) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                RecyclerView recyclerView2 = this.c;
                if (recyclerView2 != null) {
                    recyclerView2.setPadding(0, (int) fDip2Px2, 0, 0);
                }
                if (view2 != null) {
                    ViewExtensionKt.setMargin(view2, 0, (int) fDip2Px3, 0, 0);
                }
                RecyclerView recyclerView3 = this.c;
                if (recyclerView3 != null) {
                    recyclerView3.setBackground(gradientDrawable);
                }
            } else {
                RecyclerView recyclerView4 = this.c;
                if (recyclerView4 != null) {
                    recyclerView4.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
            }
        }
        C1166240gLT c1166240gLTXV = xV();
        if (c1166240gLTXV != null) {
            c1166240gLTXV.d = this;
        }
        RecyclerView recyclerView5 = this.c;
        if (recyclerView5 != null) {
            recyclerView5.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
            recyclerView5.addOnScrollListener(new ASListenerS7S0000000_26(1));
            recyclerView5.setItemAnimator(null);
            recyclerView5.setAdapter(xV());
            C1166240gLT c1166240gLTXV2 = xV();
            if (c1166240gLTXV2 != null) {
                if (c1166240gLTXV2.h) {
                    C1166320gLb.LIZ.getClass();
                    Iterator it = C1166320gLb.LIZ().iterator();
                    while (it.hasNext()) {
                        C1166330gLc c1166330gLc = (C1166330gLc) it.next();
                        recyclerView5.getRecycledViewPool().setMaxRecycledViews(c1166330gLc.LJ(), c1166330gLc.LIZLLL());
                    }
                } else {
                    recyclerView5.getRecycledViewPool().setMaxRecycledViews(0, 10);
                }
            }
        }
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fud);
        Context context2 = getContext();
        if (context2 != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, android.R.color.white);
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
        }
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fue);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0165 A[Catch: Exception -> 0x01cc, TryCatch #1 {Exception -> 0x01cc, blocks: (B:64:0x0141, B:66:0x0152, B:68:0x0158, B:77:0x0174, B:79:0x017a, B:80:0x017e, B:90:0x019c, B:92:0x01aa, B:93:0x01ae, B:95:0x01b7, B:96:0x01bb, B:86:0x018b, B:88:0x0191, B:89:0x0195, B:69:0x015d, B:71:0x0165, B:72:0x0169), top: B:137:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0174 A[Catch: Exception -> 0x01cc, TRY_ENTER, TryCatch #1 {Exception -> 0x01cc, blocks: (B:64:0x0141, B:66:0x0152, B:68:0x0158, B:77:0x0174, B:79:0x017a, B:80:0x017e, B:90:0x019c, B:92:0x01aa, B:93:0x01ae, B:95:0x01b7, B:96:0x01bb, B:86:0x018b, B:88:0x0191, B:89:0x0195, B:69:0x015d, B:71:0x0165, B:72:0x0169), top: B:137:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018b A[Catch: Exception -> 0x01cc, TRY_ENTER, TryCatch #1 {Exception -> 0x01cc, blocks: (B:64:0x0141, B:66:0x0152, B:68:0x0158, B:77:0x0174, B:79:0x017a, B:80:0x017e, B:90:0x019c, B:92:0x01aa, B:93:0x01ae, B:95:0x01b7, B:96:0x01bb, B:86:0x018b, B:88:0x0191, B:89:0x0195, B:69:0x015d, B:71:0x0165, B:72:0x0169), top: B:137:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01aa A[Catch: Exception -> 0x01cc, TryCatch #1 {Exception -> 0x01cc, blocks: (B:64:0x0141, B:66:0x0152, B:68:0x0158, B:77:0x0174, B:79:0x017a, B:80:0x017e, B:90:0x019c, B:92:0x01aa, B:93:0x01ae, B:95:0x01b7, B:96:0x01bb, B:86:0x018b, B:88:0x0191, B:89:0x0195, B:69:0x015d, B:71:0x0165, B:72:0x0169), top: B:137:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b7 A[Catch: Exception -> 0x01cc, TryCatch #1 {Exception -> 0x01cc, blocks: (B:64:0x0141, B:66:0x0152, B:68:0x0158, B:77:0x0174, B:79:0x017a, B:80:0x017e, B:90:0x019c, B:92:0x01aa, B:93:0x01ae, B:95:0x01b7, B:96:0x01bb, B:86:0x018b, B:88:0x0191, B:89:0x0195, B:69:0x015d, B:71:0x0165, B:72:0x0169), top: B:137:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.search.model.SearchResultParam uV(com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment r11, com.ss.android.ugc.aweme.discover.model.SearchSugEntity r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment.uV(com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment, com.ss.android.ugc.aweme.discover.model.SearchSugEntity):com.ss.android.ugc.aweme.search.model.SearchResultParam");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r0 = X.C877210YMq.LIZIZ()
            r1 = 2131570545(0x7f0d2f71, float:1.8766748E38)
            if (r0 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            android.view.View r5 = r0.LJJJJJ(r1, r9)
            if (r5 == 0) goto L1d
            goto L22
        L1d:
            r0 = 0
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r8, r1, r9, r0)
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L6b
            r7.zV(r5, r9)     // Catch: java.lang.Throwable -> L6b
            android.content.Context r6 = r5.getContext()     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L5d
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L6b
            r4.<init>()     // Catch: java.lang.Throwable -> L6b
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r3 = r7.vV()     // Catch: java.lang.Throwable -> L6b
            if (r3 == 0) goto L62
            java.lang.String r1 = "ecom_scene_id"
            java.lang.String r0 = r3.getEcomSceneId()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r2 = ""
            if (r0 != 0) goto L44
            r0 = r2
        L44:
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r3.getEnterFrom()     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L50
            r0 = r2
        L50:
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "enter_from_second"
            java.lang.String r0 = r3.getEnterFromSecond()     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L5f
            r2 = r0
            goto L5f
        L5d:
            r0 = 0
            goto L67
        L5f:
            r4.put(r1, r2)     // Catch: java.lang.Throwable -> L6b
        L62:
            X.C1166950gMc.LIZ(r6, r4)     // Catch: java.lang.Throwable -> L6b
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6b
        L67:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6b
            return r5
        L6b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.com.res.sug1.ecs14"
            java.lang.String r2 = "ocv"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // X.InterfaceC1164620gIr
    public final void qK(int i, SearchSugEntity entity, String requestId) throws JSONException {
        boolean zAreEqual;
        String str;
        String strLIZLLL;
        String str2;
        ECSearchFragment eCSearchFragment;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        C1181180gjZ c1181180gjZ = this.j;
        if (c1181180gjZ != null && (mutableLiveData = c1181180gjZ.c) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && DefaultPathUtils.INSTANCE.isNotNullOrEmpty(entity.LIZ())) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c627258.d47330_i");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            PageFinder pageFinderVia = PageFinder.via((Fragment) this);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, null);
            Fragment parentFragment = getParentFragment();
            if ((parentFragment instanceof ECSearchFragment) && (eCSearchFragment = (ECSearchFragment) parentFragment) != null) {
                String strLIZ = entity.LIZ();
                if (strLIZ != null) {
                    ECSearchFragment.openPageAi$default(eCSearchFragment, strLIZ, "ai_edit_view_sug", strCreateJumpSourceBtmToken, false, 8, null);
                    return;
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            return;
        }
        SearchResultParam searchResultParamUV = uV(this, entity);
        ECSearchViewModel eCSearchViewModel = this.h;
        if (eCSearchViewModel != null) {
            eCSearchViewModel.i = searchResultParamUV;
        }
        C1182480glf.LJI(C1182480glf.LIZ, 1, null, null, 6);
        ECSearchViewModel eCSearchViewModel2 = this.h;
        if (eCSearchViewModel2 != null) {
            eCSearchViewModel2.Yk1(ECSearchContentType.RESULT, false);
        }
        boolean zAreEqual2 = Intrinsics.areEqual(searchResultParamUV.targetTab, "goods");
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(requestId);
        String strWV = wV();
        ECSearchViewModel eCSearchViewModel3 = this.h;
        if (eCSearchViewModel3 == null || (str = eCSearchViewModel3.b) == null) {
            str = "";
        }
        ECSearchSugMobEvent eCSearchSugMobEvent = new ECSearchSugMobEvent();
        eCSearchSugMobEvent.LJJJJI("click");
        eCSearchSugMobEvent.LJJLIIIJLJLI(Integer.valueOf(i));
        eCSearchSugMobEvent.LJJI("sug_keyword", str);
        eCSearchSugMobEvent.LJJLIIIJL(strLIZIZ);
        eCSearchSugMobEvent.LJLIIIL(strWV);
        eCSearchSugMobEvent.LJJZ(entity.LIZ());
        int iLJIIIZ = entity.LJIIIZ();
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                strLIZLLL = SugGoodsKt.LIZLLL(entity);
            } else {
                strLIZLLL = "user_enrich_sug";
            }
        } else {
            strLIZLLL = "enrich_sug";
        }
        eCSearchSugMobEvent.LJJI("sug_type", strLIZLLL);
        if (SugGoodsKt.LIZ(entity) && zAreEqual2) {
            str2 = "jump_goods";
        } else if (SugGoodsKt.LIZ(entity)) {
            str2 = "jump_general";
        } else {
            str2 = "other";
        }
        eCSearchSugMobEvent.LJJI("sug_click_area", str2);
        eCSearchSugMobEvent.post();
    }

    @Override // X.InterfaceC1164620gIr
    public final void Dh(int i, SearchSugEntity entity, String requestId, String predictId) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        if (!ECSearchPredictAB.isOpen() || !ECSearchPredictEntranceAB.isEntranceEnable("search_sug") || i > ((Number) ECPredictPrefetchSugNumber.LIZ.getValue()).intValue()) {
            return;
        }
        SearchResultParam searchResultParamUV = uV(this, entity);
        ECSearchViewModel eCSearchViewModel = this.h;
        if (eCSearchViewModel != null) {
            eCSearchViewModel.bl1(searchResultParamUV);
        }
    }
}
