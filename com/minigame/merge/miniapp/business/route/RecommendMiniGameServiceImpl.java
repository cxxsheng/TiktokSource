package com.minigame.merge.miniapp.business.route;

import X.C06UI;
import X.C06UJ;
import X.C0BLQ;
import X.C0JCD;
import X.C1783500wP3;
import X.C1C60;
import X.C1C63;
import X.C1C65;
import X.C1C67;
import X.C1C7M;
import X.C473260IaP;
import X.C482310Ip0;
import X.C492110JBm;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.view.RecommendGameView;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS104S1300000_47;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RecommendMiniGameServiceImpl extends AbsRecommendMiniGameService {
    public static final C1C67 Companion = new Object() { // from class: X.1C67
    };

    public final boolean LIZJ() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMiniGameServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final String getCountFromType(String str) {
        if (Intrinsics.areEqual(str, "one_style_type")) {
            return ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(str, "four_style_type")) {
            return "4";
        }
        return GeckoXAdapter.DEFAULT_BUCKET_ID;
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService
    public void destroyRecommendGame(String str) {
        if (!LIZJ()) {
            BdpPool.runOnMain(new ALambdaS221S1100000_47(this, str, 8));
            return;
        }
        if (str == null) {
            C1C60 c1c60LIZ = LIZ("one_style_type");
            if (c1c60LIZ != null) {
                c1c60LIZ.onDestroy();
            }
            C1C60 c1c60LIZ2 = LIZ("four_style_type");
            if (c1c60LIZ2 != null) {
                c1c60LIZ2.onDestroy();
            }
            C1C60 c1c60LIZ3 = LIZ("nine_style_type");
            if (c1c60LIZ3 != null) {
                c1c60LIZ3.onDestroy();
                return;
            }
            return;
        }
        C1C60 c1c60LIZ4 = LIZ(str);
        if (c1c60LIZ4 != null) {
            c1c60LIZ4.onDestroy();
        }
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService
    public void hideRecommendGame(String str) {
        if (!LIZJ()) {
            BdpPool.runOnMain(new ALambdaS221S1100000_47(this, str, 9));
            return;
        }
        if (str == null) {
            C1C60 c1c60LIZ = LIZ("one_style_type");
            if (c1c60LIZ != null) {
                c1c60LIZ.hide();
            }
            C1C60 c1c60LIZ2 = LIZ("four_style_type");
            if (c1c60LIZ2 != null) {
                c1c60LIZ2.hide();
            }
            C1C60 c1c60LIZ3 = LIZ("nine_style_type");
            if (c1c60LIZ3 != null) {
                c1c60LIZ3.hide();
                return;
            }
            return;
        }
        C1C60 c1c60LIZ4 = LIZ(str);
        if (c1c60LIZ4 != null) {
            c1c60LIZ4.hide();
        }
    }

    public final C1C60 LIZ(String str) {
        ViewGroup viewGroup;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            viewGroup = (ViewGroup) currentActivity.findViewById(R.id.q12);
        } else {
            viewGroup = null;
        }
        if (viewGroup instanceof ViewGroup) {
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (viewGroup != null) {
                        callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    } else {
                        callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    }
                    if (Intrinsics.areEqual(str, "nine_style_type") && (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0BLQ)) {
                        return (C1C60) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    }
                    if (Intrinsics.areEqual(str, "four_style_type") && (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1C7M)) {
                        return (C1C60) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    }
                    if (Intrinsics.areEqual(str, "one_style_type") && (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C0JCD)) {
                        return (C1C60) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    }
                }
            }
        }
        return null;
    }

    public final List<C492110JBm> loadData(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            String appId = jSONObject.optString(Constants.APP_ID);
            String name = jSONObject.optString("name");
            String icon = jSONObject.optString("icon");
            String schema = jSONObject.optString("schema");
            String ttid = jSONObject.optString("ttid");
            long jOptLong = jSONObject.optLong("player_count");
            String sourceStr = jSONObject.optString("source");
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            Intrinsics.checkNotNullExpressionValue(schema, "schema");
            Intrinsics.checkNotNullExpressionValue(ttid, "ttid");
            Intrinsics.checkNotNullExpressionValue(sourceStr, "sourceStr");
            arrayList.add(new C492110JBm(appId, name, icon, schema, jOptLong, ttid, sourceStr));
        }
        return arrayList;
    }

    public final void loadDataToView(List<C492110JBm> list, String str) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (list != null && !list.isEmpty() && currentActivity != null) {
            LIZIZ(currentActivity, str).setData(list);
        }
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService
    public void fetchRecommendGame(String recommendGameStyle, C1C63 c1c63) {
        Intrinsics.checkNotNullParameter(recommendGameStyle, "recommendGameStyle");
        C1C60 c1c60LIZ = LIZ(recommendGameStyle);
        if (c1c60LIZ != null && c1c60LIZ.isShowing()) {
            failCallback(c1c63, -1, 7, "D", "Grid game panel has been showed");
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS171S1200000_47(this, recommendGameStyle, c1c63, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0JCD] */
    public final C1C60 LIZIZ(final Activity activity, String str) {
        ViewGroup viewGroup;
        RecommendGameView c0jcd;
        Activity currentActivity = getAppContext().getCurrentActivity();
        ViewGroup viewGroup2 = null;
        if (currentActivity != null) {
            viewGroup = (ViewGroup) currentActivity.findViewById(R.id.q12);
        } else {
            viewGroup = null;
        }
        if (viewGroup instanceof ViewGroup) {
            viewGroup2 = viewGroup;
        }
        C1C60 c1c60LIZ = LIZ(str);
        C1C60 c1c60 = c1c60LIZ;
        if (c1c60LIZ == null) {
            if (Intrinsics.areEqual(str, "nine_style_type")) {
                c0jcd = new RecommendGameView(activity) { // from class: X.0BLQ
                    public Map<Integer, View> i;

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView, X.C1C64
                    public String getRecommendType() {
                        return "nine_style_type";
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public RecyclerView.ItemDecoration getCurrentItemDecoration() {
                        return new RecyclerView.ItemDecoration() { // from class: X.0BLT
                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                Triple triple;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                super.getItemOffsets(outRect, view, parent, state);
                                int childAdapterPosition = parent.getChildAdapterPosition(view);
                                if (isLandScape()) {
                                    getContext();
                                    int iLIZIZ = (int) C496360JRv.LIZIZ(14.0f);
                                    getContext();
                                    int iLIZIZ2 = (int) C496360JRv.LIZIZ(15.0f);
                                    triple = new Triple(Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZIZ2), Integer.valueOf(iLIZIZ2));
                                } else {
                                    getContext();
                                    int iLIZIZ3 = (int) C496360JRv.LIZIZ(18.0f);
                                    getContext();
                                    int iLIZIZ4 = (int) C496360JRv.LIZIZ(15.0f);
                                    triple = new Triple(Integer.valueOf(iLIZIZ3), Integer.valueOf(iLIZIZ4), Integer.valueOf(iLIZIZ4));
                                }
                                int iIntValue = ((Number) triple.getFirst()).intValue();
                                int iIntValue2 = ((Number) triple.getSecond()).intValue();
                                int iIntValue3 = ((Number) triple.getThird()).intValue();
                                outRect.left = iIntValue2;
                                outRect.top = 0;
                                outRect.bottom = iIntValue;
                                outRect.right = iIntValue3;
                                if (childAdapterPosition >= 6) {
                                    outRect.bottom = 0;
                                }
                            }
                        };
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public GridLayoutManager getLayoutManager() {
                        return new GridLayoutManager(getContext(), 3);
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public final void LJ() {
                        FrameLayout.LayoutParams layoutParams;
                        FrameLayout.LayoutParams layoutParams2;
                        FrameLayout.LayoutParams layoutParams3;
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/exit_popup/mgl_m_recommend_background3.png");
                        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0BLR
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                            public final void onFail(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                            public final void onSuccess() {
                            }
                        });
                        bdpLoadImageOptions.fitXY();
                        bdpLoadImageOptions.into(LIZIZ(R.id.qwp));
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
                        if (getContext().getResources().getConfiguration().orientation == 2) {
                            ViewGroup.LayoutParams layoutParams4 = LIZIZ(R.id.qus).getLayoutParams();
                            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                                layoutParams2 = (FrameLayout.LayoutParams) layoutParams4;
                            } else {
                                layoutParams2 = null;
                            }
                            if (layoutParams2 != null) {
                                layoutParams2.gravity = 17;
                                layoutParams2.bottomMargin = 0;
                                getContext();
                                layoutParams2.width = (int) C496360JRv.LIZIZ(252.0f);
                            }
                            ViewGroup.LayoutParams layoutParams5 = LIZIZ(R.id.qwp).getLayoutParams();
                            if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                                getContext();
                                layoutParams3.width = (int) C496360JRv.LIZIZ(252.0f);
                            }
                            requestLayout();
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams6 = LIZIZ(R.id.qus).getLayoutParams();
                        if (!(layoutParams6 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams6) == null) {
                            return;
                        }
                        layoutParams.gravity = 17;
                        layoutParams.bottomMargin = 0;
                        requestLayout();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(activity, null, 0);
                        Intrinsics.checkNotNullParameter(activity, "context");
                        this.i = new LinkedHashMap();
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public final View LIZIZ(int i) {
                        if (this.i == null) {
                            this.i = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.i.get(Integer.valueOf(i));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.i.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.NineRecommendGameView", "com_minigame_merge_miniapp_view_NineRecommendGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public final void LIZJ(List<C492110JBm> list) {
                        FrameLayout.LayoutParams layoutParams;
                        FrameLayout.LayoutParams layoutParams2;
                        Intrinsics.checkNotNullParameter(list, "list");
                        getContext();
                        int iLIZIZ = (int) C496360JRv.LIZIZ(62.0f);
                        LIZIZ(R.id.qws).setBackgroundDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0845f5));
                        ((TextView) LIZIZ(R.id.qwr)).setTextSize(1, 16.0f);
                        ViewGroup.LayoutParams layoutParams3 = LIZIZ(R.id.qwr).getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            layoutParams = (FrameLayout.LayoutParams) layoutParams3;
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams != null) {
                            layoutParams.gravity = 17;
                            layoutParams.setMarginStart(0);
                        }
                        ViewGroup.LayoutParams layoutParams4 = LIZIZ(R.id.qws).getLayoutParams();
                        if (layoutParams4 != null) {
                            layoutParams4.height = iLIZIZ;
                        }
                        ViewGroup.LayoutParams layoutParams5 = LIZIZ(R.id.qwk).getLayoutParams();
                        if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                            getContext();
                            layoutParams2.topMargin = (int) C496360JRv.LIZIZ(8.0f);
                            getContext();
                            layoutParams2.setMarginEnd((int) C496360JRv.LIZIZ(8.0f));
                        }
                        LIZIZ(R.id.qvh).setBackgroundDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0845fe));
                        View viewLIZIZ = LIZIZ(R.id.qvh);
                        getContext();
                        int iLIZIZ2 = (int) C496360JRv.LIZIZ(20.0f);
                        getContext();
                        viewLIZIZ.setPadding(0, iLIZIZ2, 0, (int) C496360JRv.LIZIZ(18.0f));
                    }
                };
            } else if (Intrinsics.areEqual(str, "one_style_type")) {
                c0jcd = new C0JCD(activity);
            } else {
                c0jcd = new RecommendGameView(activity) { // from class: X.1C7M
                    public Map<Integer, View> i;

                    private final float getBottomMargin() {
                        return 4.0f;
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView, X.C1C64
                    public String getRecommendType() {
                        return "four_style_type";
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public RecyclerView.ItemDecoration getCurrentItemDecoration() {
                        return new RecyclerView.ItemDecoration() { // from class: X.1C7P
                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                super.getItemOffsets(outRect, view, parent, state);
                                getContext();
                                int iLIZIZ = (int) C496360JRv.LIZIZ(RecommendGameView.g.LIZJ);
                                outRect.left = iLIZIZ;
                                getContext();
                                outRect.top = (int) C496360JRv.LIZIZ(RecommendGameView.g.LJI);
                                outRect.bottom = 0;
                                outRect.right = iLIZIZ;
                            }
                        };
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public GridLayoutManager getLayoutManager() {
                        return new GridLayoutManager(getContext(), 4);
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public final void LJ() {
                        FrameLayout.LayoutParams layoutParams;
                        FrameLayout.LayoutParams layoutParams2;
                        FrameLayout.LayoutParams layoutParams3;
                        ViewGroup.LayoutParams layoutParams4 = LIZIZ(R.id.qus).getLayoutParams();
                        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                            layoutParams3.gravity = 81;
                            getContext();
                            layoutParams3.bottomMargin = (int) C496360JRv.LIZIZ(getBottomMargin());
                            getContext();
                            layoutParams3.height = (int) C496360JRv.LIZIZ(RecommendGameView.g.LIZ);
                            getContext();
                            layoutParams3.width = (int) C496360JRv.LIZIZ(RecommendGameView.g.LIZIZ);
                        }
                        LIZIZ(R.id.qus).setBackgroundDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0845fe));
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/mgl_four_view_recommend_background.png");
                        bdpLoadImageOptions.bitmapLoadCallback(null);
                        bdpLoadImageOptions.fitXY();
                        bdpLoadImageOptions.into(LIZIZ(R.id.qwp));
                        getContext();
                        bdpLoadImageOptions.angle(C496360JRv.LIZIZ(8.0f));
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
                        ViewGroup.LayoutParams layoutParams5 = LIZIZ(R.id.qwk).getLayoutParams();
                        if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                            getContext();
                            layoutParams2.height = (int) C496360JRv.LIZIZ(16.0f);
                            getContext();
                            layoutParams2.width = (int) C496360JRv.LIZIZ(16.0f);
                        }
                        ViewGroup.LayoutParams layoutParams6 = LIZIZ(R.id.qwp).getLayoutParams();
                        if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams6) != null) {
                            getContext();
                            layoutParams.height = (int) C496360JRv.LIZIZ(RecommendGameView.g.LIZ);
                            getContext();
                            layoutParams.width = (int) C496360JRv.LIZIZ(RecommendGameView.g.LIZIZ);
                        }
                        requestLayout();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(activity, null, 0);
                        Intrinsics.checkNotNullParameter(activity, "context");
                        this.i = new LinkedHashMap();
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public final View LIZIZ(int i) {
                        if (this.i == null) {
                            this.i = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.i.get(Integer.valueOf(i));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.i.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.FourRecommendGameView", "com_minigame_merge_miniapp_view_FourRecommendGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // com.minigame.merge.miniapp.view.RecommendGameView
                    public final void LIZJ(List<C492110JBm> list) {
                        FrameLayout.LayoutParams layoutParams;
                        FrameLayout.LayoutParams layoutParams2;
                        Intrinsics.checkNotNullParameter(list, "list");
                        getContext();
                        int iLIZIZ = (int) C496360JRv.LIZIZ(28.0f);
                        ((TextView) LIZIZ(R.id.qwr)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                        ((TextView) LIZIZ(R.id.qwr)).setTextSize(1, 11.0f);
                        ViewGroup.LayoutParams layoutParams3 = LIZIZ(R.id.qwr).getLayoutParams();
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams2.gravity = 8388627;
                            getContext();
                            layoutParams2.setMarginStart((int) C496360JRv.LIZIZ(16.0f));
                        }
                        ViewGroup.LayoutParams layoutParams4 = LIZIZ(R.id.qws).getLayoutParams();
                        if (layoutParams4 != null) {
                            layoutParams4.height = iLIZIZ;
                        }
                        ViewGroup.LayoutParams layoutParams5 = LIZIZ(R.id.qwk).getLayoutParams();
                        if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams5) != null) {
                            getContext();
                            layoutParams.topMargin = (int) C496360JRv.LIZIZ(1.0f);
                            getContext();
                            layoutParams.setMarginEnd((int) C496360JRv.LIZIZ(4.0f));
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
                    @Override // com.minigame.merge.miniapp.view.RecommendGameView, X.C1C60
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C492120JBn r9, X.C1C62 r10, com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel r11) {
                        /*
                            r8 = this;
                            java.lang.String r0 = "clickListener"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            java.lang.String r0 = "closeListener"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            if (r11 == 0) goto L7a
                            java.lang.String r2 = r11.oneGameSize
                            if (r2 == 0) goto L7a
                            int r1 = r2.hashCode()
                            r0 = -1078030475(0xffffffffbfbe8f75, float:-1.488753)
                            if (r1 == r0) goto L5f
                            r0 = 102742843(0x61fbb3b, float:3.0042132E-35)
                            if (r1 == r0) goto L43
                            r0 = 109548807(0x6879507, float:5.100033E-35)
                            if (r1 != r0) goto L7a
                            java.lang.String r0 = "small"
                            boolean r0 = r2.equals(r0)
                            if (r0 == 0) goto L7a
                            X.1C7N r0 = new X.1C7N
                            r1 = 1118568448(0x42ac0000, float:86.0)
                            r2 = 1132068864(0x437a0000, float:250.0)
                            r3 = 1093664768(0x41300000, float:11.0)
                            r4 = 1108344832(0x42100000, float:36.0)
                            r5 = 1108869120(0x42180000, float:38.0)
                            r6 = 1088421888(0x40e00000, float:7.0)
                            r7 = 0
                            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                        L3d:
                            com.minigame.merge.miniapp.view.RecommendGameView.g = r0
                            super.LIZ(r9, r10, r11)
                            return
                        L43:
                            java.lang.String r0 = "large"
                            boolean r0 = r2.equals(r0)
                            if (r0 == 0) goto L7a
                            X.1C7N r0 = new X.1C7N
                            r1 = 1121452032(0x42d80000, float:108.0)
                            r2 = 1134297088(0x439c0000, float:312.0)
                            r3 = 1095761920(0x41500000, float:13.0)
                            r4 = 1111490560(0x42400000, float:48.0)
                            r5 = 1112014848(0x42480000, float:50.0)
                            r6 = 1092091904(0x41180000, float:9.5)
                            r7 = 1082130432(0x40800000, float:4.0)
                            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                            goto L3d
                        L5f:
                            java.lang.String r0 = "medium"
                            boolean r0 = r2.equals(r0)
                            if (r0 == 0) goto L7a
                            X.1C7N r0 = new X.1C7N
                            r1 = 1120010240(0x42c20000, float:97.0)
                            r2 = 1133248512(0x438c0000, float:280.0)
                            r3 = 1094713344(0x41400000, float:12.0)
                            r4 = 1109917696(0x42280000, float:42.0)
                            r5 = 1110966272(0x42380000, float:46.0)
                            r6 = 1091043328(0x41080000, float:8.5)
                            r7 = 0
                            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                            goto L3d
                        L7a:
                            X.1C7N r0 = new X.1C7N
                            r1 = 1121452032(0x42d80000, float:108.0)
                            r2 = 1134297088(0x439c0000, float:312.0)
                            r3 = 1095761920(0x41500000, float:13.0)
                            r4 = 1111490560(0x42400000, float:48.0)
                            r5 = 1112014848(0x42480000, float:50.0)
                            r6 = 1092091904(0x41180000, float:9.5)
                            r7 = 1082130432(0x40800000, float:4.0)
                            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                            goto L3d
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1C7M.LIZ(X.0JBn, X.1C62, com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel):void");
                    }
                };
            }
            c0jcd.setCurrentAppContext(getAppContext());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup2 != null) {
                viewGroup2.addView(c0jcd, layoutParams);
            }
            c0jcd.hide();
            c1c60 = c0jcd;
        }
        return c1c60;
    }

    public final void realRequest(final String str, final C1C63 c1c63) {
        String adId;
        String str2;
        String adId2;
        if (c1c63 != null) {
            adId = c1c63.getAdId();
        } else {
            adId = null;
        }
        if (TextUtils.isEmpty(adId)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        String appId = getAppContext().getAppInfo().getAppId();
        Uri.Builder builderBuildUpon = Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/game_jumping/list").buildUpon();
        builderBuildUpon.appendQueryParameter(Constants.APP_ID, appId).appendQueryParameter("js_sdk_version", ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundleVerString()).appendQueryParameter("grid_count", getCountFromType(str)).appendQueryParameter(Scene.SCENE_SERVICE, str2);
        if (c1c63 != null && (adId2 = c1c63.getAdId()) != null) {
            builderBuildUpon.appendQueryParameter("ad_id", adId2);
        }
        BdpAppContext appContext = getAppContext();
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.build().toString()");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(appContext, string, BdpFromSource.merge);
        builder.addHostCommonParams(true);
        builder.get();
        BdpNetworkManager.Companion.with(getAppContext().getApplicationContext()).queueRequest(builder.build(), new BdpRequestCallback() { // from class: com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl.realRequest.2
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onStart(int i) {
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public final void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                JSONArray jSONArray;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful()) {
                    RecommendMiniGameServiceImpl.this.failCallback(c1c63, -1, 91, "F", null);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(response.stringBody());
                    int iOptInt = jSONObject.optInt("err_no");
                    String strOptString = jSONObject.optString("err_tips");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null || (jSONArray = jSONObjectOptJSONObject.optJSONArray("apps")) == null) {
                        jSONArray = new JSONArray();
                    }
                    if (iOptInt == 0) {
                        BdpPool.runOnMain(new ALambdaS104S1300000_47(RecommendMiniGameServiceImpl.this, (RecommendMiniGameServiceImpl) RecommendMiniGameServiceImpl.this.loadData(jSONArray), (List<C492110JBm>) str, (String) c1c63, (C1C63) 2));
                    } else {
                        RecommendMiniGameServiceImpl.this.failCallback(c1c63, iOptInt, 91, "F", strOptString);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.rou.RecommendMiniGameServiceImpl$realRequest$2", "ofin1", "org/json/JSONException", ProfileManager.VERSION);
                    RecommendMiniGameServiceImpl.this.failCallback(c1c63, -1, 91, "F", "network error");
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService
    public void showRecommendGame(final String recommendGameStyle, final GamePanelModel recommendExtraInfo, final C1C63 c1c63) {
        Intrinsics.checkNotNullParameter(recommendGameStyle, "recommendGameStyle");
        Intrinsics.checkNotNullParameter(recommendExtraInfo, "recommendExtraInfo");
        if (((MiniGameLiveCastService) getAppContext().getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            if (c1c63 != null) {
                c1c63.onFailed(21101, 21101, "F", "forbid in live");
            }
        } else {
            if (!LIZJ()) {
                BdpPool.runOnMain(new ALambdaS104S1300000_47(this, recommendGameStyle, recommendExtraInfo, c1c63, 3));
                return;
            }
            C1C60 c1c60LIZ = LIZ(recommendGameStyle);
            if (c1c60LIZ != null && c1c60LIZ.hasData()) {
                showView(c1c63, recommendGameStyle, recommendExtraInfo);
            } else {
                fetchRecommendGame(recommendGameStyle, new C1C63() { // from class: X.1C61
                    @Override // X.C1C63
                    public final void onClose() {
                    }

                    @Override // X.C1C63
                    public final String getAdId() {
                        C1C63 c1c632 = c1c63;
                        if (c1c632 != null) {
                            return c1c632.getAdId();
                        }
                        return null;
                    }

                    @Override // X.C1C65
                    public final void onSucceed() {
                        this.LIZ.showView(c1c63, recommendGameStyle, recommendExtraInfo);
                    }

                    @Override // X.C1C63
                    public void onclick(String str) {
                        C1C63 c1c632 = c1c63;
                        if (c1c632 != null) {
                            c1c632.onclick(null);
                        }
                    }

                    @Override // X.C1C65
                    public final void onFailed(int i, int i2, String errorType, String str) {
                        Intrinsics.checkNotNullParameter(errorType, "errorType");
                        C1C63 c1c632 = c1c63;
                        if (c1c632 != null) {
                            c1c632.onFailed(i, i2, errorType, str);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0JBn] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.1C62] */
    public final void showView(final C1C63 c1c63, String str, final GamePanelModel gamePanelModel) {
        if (!LIZJ()) {
            BdpPool.runOnMain(new ALambdaS104S1300000_47(this, c1c63, str, gamePanelModel, 4));
            return;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            if (c1c63 != null) {
                c1c63.onFailed(-1, 91, "F", "internal error");
                return;
            }
            return;
        }
        C1C60 c1c60LIZ = LIZ(str);
        if (c1c60LIZ != null && c1c60LIZ.isShowing()) {
            if (c1c63 != null) {
                c1c63.onFailed(-1, 7, "D", "Grid game panel has been showed");
                return;
            }
            return;
        }
        BdpAppContext appContext = getAppContext();
        String location = gamePanelModel.getLocation();
        Intrinsics.checkNotNullExpressionValue(location, "recommendExtraInfo.location");
        String str2 = gamePanelModel.type;
        Intrinsics.checkNotNullExpressionValue(str2, "recommendExtraInfo.type");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        long jLIZLLL = C1783500wP3.LIZLLL(appContext, C1783500wP3.LIZJ(location, str2)) + 1;
        C1783500wP3.LIZIZ(appContext).edit().putLong(C1783500wP3.LIZJ(location, str2), jLIZLLL).apply();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLimit:  ");
        sb.append(location);
        sb.append("  ");
        sb.append(str2);
        sb.append("   ");
        sb.append(jLIZLLL);
        BdpLogger.d("GameLimitManager", StringBuilderCache.release(sb));
        ?? r5 = new C06UI() { // from class: X.1C62
            @Override // X.C06UI
            public final void LIZ(View v, String recommendGameStyle) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(recommendGameStyle, "recommendGameStyle");
                this.LIZ.hideRecommendGame(recommendGameStyle);
                C1C63 c1c632 = c1c63;
                if (c1c632 != null) {
                    c1c632.onClose();
                }
            }
        };
        ?? r4 = new C06UJ() { // from class: X.0JBn
            @Override // X.C06UJ
            public final void LIZ(View view, C492110JBm item, String recommendGameStyle, int i) throws JSONException {
                boolean z;
                String str3;
                IApiRuntimeBase jSCoreApiRuntime;
                JsBridge jsBridge;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(recommendGameStyle, "recommendGameStyle");
                JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mgl_recommend_jump");
                if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optInt("jump_way", 1) != 1) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    BdpAppContext appContext2 = this.LIZ.getAppContext();
                    GamePanelModel recommendExtraInfo = gamePanelModel;
                    item.getClass();
                    Intrinsics.checkNotNullParameter(appContext2, "appContext");
                    Intrinsics.checkNotNullParameter(recommendExtraInfo, "recommendExtraInfo");
                    String location2 = recommendExtraInfo.getLocation();
                    Intrinsics.checkNotNullExpressionValue(location2, "recommendExtraInfo.getLocation()");
                    String query = recommendExtraInfo.getQuery(item.LIZ);
                    Intrinsics.checkNotNullExpressionValue(query, "recommendExtraInfo.getQuery(appId)");
                    C483820IrR.LJFF(item.LIZ(appContext2, location2, i, query, recommendGameStyle), true, this.LIZ.getAppContext());
                    this.LIZ.hideRecommendGame(recommendGameStyle);
                } else {
                    BdpAppContext appContext3 = this.LIZ.getAppContext();
                    GamePanelModel recommendExtraInfo2 = gamePanelModel;
                    item.getClass();
                    Intrinsics.checkNotNullParameter(appContext3, "appContext");
                    Intrinsics.checkNotNullParameter(recommendExtraInfo2, "recommendExtraInfo");
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    C0J4I boxHelper = ((MoreGameManager) appContext3.getService(MoreGameManager.class)).getBoxHelper();
                    C0J4H setting = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getSetting();
                    if (!TextUtils.isEmpty(setting.LJII)) {
                        str3 = setting.LJII;
                    } else {
                        MetaInfo boxMetaInfo = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getBoxMetaInfo();
                        if (boxMetaInfo != null) {
                            str3 = boxMetaInfo.appId;
                        } else {
                            str3 = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getSetting().LIZIZ;
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(str3, "mContext.getService(More…r().findBoxGameCenterId()");
                    jSONObject.put("appId", str3);
                    jSONObject.put("startPage", "pages/online-game-page/index");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("appName", item.LIZIZ);
                    jSONObject2.put("icon", item.LIZJ);
                    jSONObject2.put("appId", item.LIZ);
                    jSONObject2.put("ttid", item.LJFF);
                    jSONObject2.put("playerNum", item.LJ);
                    String location3 = recommendExtraInfo2.getLocation();
                    Intrinsics.checkNotNullExpressionValue(location3, "recommendExtraInfo.getLocation()");
                    String query2 = recommendExtraInfo2.getQuery(item.LIZ);
                    Intrinsics.checkNotNullExpressionValue(query2, "recommendExtraInfo.getQuery(appId)");
                    jSONObject2.put("schema", item.LIZ(appContext3, location3, i, query2, recommendGameStyle));
                    jSONObject2.put("query", recommendExtraInfo2.query);
                    jSONObject2.put("call_from", "game_panel");
                    jSONObject.put("extraData", jSONObject2);
                    jSONArray.put(jSONObject);
                    ((MGDataManager) this.LIZ.getAppContext().getService(MGDataManager.class)).initLaunchOptions(jSONArray);
                    JsRuntime orNull = ((JsRuntimeService) this.LIZ.getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
                    if (orNull != null && (jsBridge = orNull.jsBridge) != null) {
                        jSCoreApiRuntime = jsBridge.getJSCoreApiRuntime();
                    } else {
                        jSCoreApiRuntime = null;
                    }
                    IApiRuntime apiRuntime = ((CpApiService) this.LIZ.getAppContext().getService(CpApiService.class)).getApiRuntime();
                    if (jSCoreApiRuntime != null) {
                        RecommendMiniGameServiceImpl recommendMiniGameServiceImpl = this.LIZ;
                        ((MoreGameManager) recommendMiniGameServiceImpl.getAppContext().getService(MoreGameManager.class)).onV2EntranceTrigger(gamePanelModel.getLocation(), new C492590JDi(apiRuntime, jSCoreApiRuntime));
                        recommendMiniGameServiceImpl.hideRecommendGame(recommendGameStyle);
                    }
                }
                C1C63 c1c632 = c1c63;
                if (c1c632 != null) {
                    c1c632.onclick(item.LIZIZ);
                }
                BdpAppContext appContext4 = this.LIZ.getAppContext();
                String str4 = item.LIZ;
                String str5 = item.LJFF;
                String str6 = item.LIZIZ;
                Integer numValueOf = Integer.valueOf(i + 1);
                String str7 = gamePanelModel.callFrom;
                String countFromType = this.LIZ.getCountFromType(recommendGameStyle);
                String str8 = item.LJI;
                int i2 = C482310Ip0.LIZIZ;
                IAppInfo appInfo = appContext4.getAppInfo();
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_grid_icon_click", appContext4, null, null);
                c473260IaPLIZ.LIZ.kv("order", numValueOf);
                c473260IaPLIZ.LIZ.kv("style", countFromType);
                c473260IaPLIZ.LIZ.kv("start_type", str7);
                c473260IaPLIZ.LIZ.kv("source_mp_id", appInfo.getAppId());
                c473260IaPLIZ.LIZ.kv("source_mp_gid", appInfo.getTtId());
                c473260IaPLIZ.LIZ.kv("source_mp_name", appInfo.getAppName());
                c473260IaPLIZ.LIZ.kv("icon_mp_type", str8);
                c473260IaPLIZ.LIZ.kv("mp_id", str4);
                c473260IaPLIZ.LIZ.kv("mp_name", str6);
                c473260IaPLIZ.LIZ.kv("mp_gid", str5);
                c473260IaPLIZ.LIZ();
            }
        };
        C1C60 c1c60LIZIZ = LIZIZ(currentActivity, str);
        BdpAppContext appContext2 = getAppContext();
        String str3 = gamePanelModel.callFrom;
        String countFromType = getCountFromType(str);
        List<C492110JBm> dataList = c1c60LIZIZ.getDataList();
        JSONArray jSONArray = new JSONArray();
        Iterator<C492110JBm> it = dataList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().LIZ);
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_grid_window_show", appContext2, null, null);
        c473260IaP.LIZ.kv("start_type", str3);
        c473260IaP.LIZ.kv("style", countFromType);
        c473260IaP.LIZ.kv("mp_id_list", string);
        c473260IaP.LIZ();
        c1c60LIZIZ.setCurrentAppContext(getAppContext());
        c1c60LIZIZ.LIZ(r4, r5, gamePanelModel);
        setHasShowed(true);
        if (c1c63 != null) {
            c1c63.onSucceed();
        }
    }

    public final void failCallback(final C1C65 c1c65, final int i, final int i2, final String str, final String str2) {
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl.failCallback.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1C65 c1c652 = c1c65;
                if (c1c652 != null) {
                    c1c652.onFailed(i, i2, str, str2);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
