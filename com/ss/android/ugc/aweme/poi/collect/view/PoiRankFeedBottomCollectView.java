package com.ss.android.ugc.aweme.poi.collect.view;

import X.AbstractC20743315zY;
import X.C0XNL;
import X.C1002310c54;
import X.C1006140cBF;
import X.C20744015zf;
import X.C20745815zx;
import X.C20745915zy;
import X.InterfaceC20742415zP;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class PoiRankFeedBottomCollectView extends AbstractC20743315zY {
    public Map<Integer, View> i;
    public InterfaceC20742415zP j;
    public SimplePoiInfoStruct k;
    public PoiStruct l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11676m;
    public FeedParam n;
    public Aweme o;
    public HashMap<String, String> p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiRankFeedBottomCollectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC20743415zZ
    public int getLayoutId() {
        return R.layout.__res_0x7f0d29d9;
    }

    public final Aweme getCurrentAweme() {
        return this.o;
    }

    public final FeedParam getFeedParam() {
        return this.n;
    }

    public final HashMap<String, String> getMobParams() {
        return this.p;
    }

    public final PoiStruct getPoiStruct() {
        return this.l;
    }

    public final SimplePoiInfoStruct getSimplePoiInfoStruct() {
        return this.k;
    }

    @Override // X.AbstractC20743315zY
    public final void V1() {
        super.V1();
        setCollectUi(this.e);
    }

    public final void Z1() {
        InterfaceC20742415zP interfaceC20742415zP = this.j;
        if (interfaceC20742415zP != null && interfaceC20742415zP.isShowing()) {
            interfaceC20742415zP.dismiss();
        }
    }

    @Override // X.AbstractC20743415zZ
    public String getAwemeId() {
        Aweme aweme = this.o;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // X.AbstractC20743415zZ
    public CheckableImageView getCollectImageView() {
        return (CheckableImageView) X1(R.id.t47);
    }

    @Override // X.AbstractC20743415zZ
    public DmtTextView getCollectTextView() {
        return (DmtTextView) X1(R.id.t49);
    }

    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ
    public final void D1() {
        float alpha;
        CheckableImageView collectImageView = getCollectImageView();
        if (collectImageView != null) {
            CheckableImageView collectImageView2 = getCollectImageView();
            if (collectImageView2 != null) {
                alpha = collectImageView2.getAlpha();
            } else {
                alpha = 0.0f;
            }
            collectImageView.LJIIL(alpha);
        }
        setCollectUi(!this.e);
    }

    private final String getCurrentSearchParams() {
        String searchParams;
        JsonObject asJsonObject;
        String aid;
        FeedParam feedParam = this.n;
        String str = "";
        if (feedParam == null || (searchParams = feedParam.getSearchParams()) == null) {
            return "";
        }
        JsonObject jsonObject = null;
        if (!StringUtilKt.isNotNullOrEmpty(searchParams)) {
            return "";
        }
        JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), searchParams);
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            Aweme aweme = this.o;
            if (aweme != null && (aid = aweme.getAid()) != null) {
                str = aid;
            }
            asJsonObject.addProperty("list_item_id", str);
            jsonObject = asJsonObject;
        }
        return String.valueOf(jsonObject);
    }

    @Override // X.AbstractC20743415zZ
    public final C20745915zy E1() {
        String poiId;
        String aid;
        String authorUid;
        String str;
        PoiAddress poiAddress;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        String code;
        C20745815zx c20745815zx = new C20745815zx();
        SimplePoiInfoStruct simplePoiInfoStruct = this.k;
        String str2 = null;
        if (simplePoiInfoStruct != null) {
            poiId = simplePoiInfoStruct.getPoiId();
        } else {
            poiId = null;
        }
        c20745815zx.LJI = poiId;
        c20745815zx.LIZLLL = this.p.get("enter_from");
        Aweme aweme = this.o;
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c20745815zx.LJIIIZ = aid;
        Aweme aweme2 = this.o;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        c20745815zx.LJIJ = authorUid;
        Aweme aweme3 = this.o;
        if (aweme3 != null && (poiStruct = aweme3.getPoiStruct()) != null && (poiBackendType = poiStruct.poiBackendType) != null && (code = poiBackendType.getCode()) != null) {
            str3 = code;
        }
        c20745815zx.LIZ(str3);
        c20745815zx.LJJIL = this.p.get("is_important_poi");
        String strLIZJ = C1006140cBF.LIZJ();
        SimplePoiInfoStruct simplePoiInfoStruct2 = this.k;
        if (simplePoiInfoStruct2 != null && (poiAddress = simplePoiInfoStruct2.getPoiAddress()) != null) {
            str2 = poiAddress.cityCode;
        }
        if (Intrinsics.areEqual(strLIZJ, str2)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c20745815zx.LJIL = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("search_params", getCurrentSearchParams());
        c20745815zx.LJJIZ = linkedHashMap;
        return new C20745915zy(c20745815zx);
    }

    public final void setCurrentAweme(Aweme aweme) {
        this.o = aweme;
    }

    public final void setFeedParam(FeedParam feedParam) {
        this.n = feedParam;
    }

    public final void setShowCollectBubble(boolean z) {
        this.f11676m = z;
    }

    public final void setSimplePoiInfoStruct(SimplePoiInfoStruct simplePoiInfoStruct) {
        this.k = simplePoiInfoStruct;
    }

    public final void setMobParams(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.p = map;
    }

    public final void setPoiStruct(PoiStruct poiStruct) {
        Intrinsics.checkNotNullParameter(poiStruct, "<set-?>");
        this.l = poiStruct;
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectImage(boolean z) {
        if (z) {
            CheckableImageView collectImageView = getCollectImageView();
            if (collectImageView != null) {
                collectImageView.setImageResource(R.drawable.__res_0x7f08156a);
                return;
            }
            return;
        }
        CheckableImageView collectImageView2 = getCollectImageView();
        if (collectImageView2 == null) {
            return;
        }
        collectImageView2.setImageResource(R.drawable.__res_0x7f081569);
    }

    public final View X1(int i) {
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

    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.PoiRankFeedBottomCollectView", "com_ss_android_ugc_aweme_poi_collect_view_PoiRankFeedBottomCollectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectTxt(boolean z) {
        FeedParam feedParam;
        PoiFeedParam poiFeedParam;
        CollectTextConfig collectConfig;
        String before;
        FeedParam feedParam2;
        PoiFeedParam poiFeedParam2;
        CollectTextConfig collectConfig2;
        String after;
        DmtTextView collectTextView = getCollectTextView();
        if (collectTextView != null) {
            collectTextView.setTextColor(ResUtilKt.getColor(R.color.white));
        }
        if (z) {
            DmtTextView collectTextView2 = getCollectTextView();
            if (collectTextView2 != null && (feedParam2 = this.n) != null && (poiFeedParam2 = feedParam2.getPoiFeedParam()) != null && (collectConfig2 = poiFeedParam2.getCollectConfig()) != null && (after = collectConfig2.getAfter()) != null) {
                collectTextView2.setText(after);
                return;
            }
            return;
        }
        DmtTextView collectTextView3 = getCollectTextView();
        if (collectTextView3 == null || (feedParam = this.n) == null || (poiFeedParam = feedParam.getPoiFeedParam()) == null || (collectConfig = poiFeedParam.getCollectConfig()) == null || (before = collectConfig.getBefore()) == null) {
            return;
        }
        collectTextView3.setText(before);
    }

    @Override // X.AbstractC20743415zZ
    public final void L1(boolean z, PoiCollectResponse response) {
        InterfaceC20742415zP interfaceC20742415zP;
        Intrinsics.checkNotNullParameter(response, "response");
        setCollectUi(z);
        setCollect(z);
        if (z) {
            SimplePoiInfoStruct simplePoiInfoStruct = this.k;
            if (simplePoiInfoStruct != null) {
                simplePoiInfoStruct.setCollectStatus(1L);
            }
            this.l.setCollectStatus(1);
            if (this.f11676m && ((interfaceC20742415zP = this.j) == null || !interfaceC20742415zP.isShowing())) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.ss.android.ugc.aweme.poi.collect.view.PoiRankFeedBottomCollectView$onCollectSuccess$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String poiBackendType;
                        String poiId;
                        String cityCode;
                        String poiBackendType2;
                        PoiFeedParam poiFeedParam;
                        Context context = this.a.getContext();
                        if (context instanceof Activity) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_rank_aweme_page");
                            eventMapBuilderNewBuilder.appendParam("poi_id", this.a.getPoiStruct().poiId);
                            SimplePoiInfoStruct simplePoiInfoStruct2 = this.a.getSimplePoiInfoStruct();
                            CollectTextConfig collectConfig = null;
                            if (simplePoiInfoStruct2 != null) {
                                poiBackendType = simplePoiInfoStruct2.getPoiBackendType();
                            } else {
                                poiBackendType = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("show_personal_favourite_info", mapBuilder);
                            PoiRankFeedBottomCollectView poiRankFeedBottomCollectView = this.a;
                            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                            Activity activity = (Activity) context;
                            PoiRankFeedBottomCollectView poiRankFeedBottomCollectView2 = this.a;
                            PoiBundle poiBundle = new PoiBundle();
                            PoiRankFeedBottomCollectView poiRankFeedBottomCollectView3 = this.a;
                            SimplePoiInfoStruct simplePoiInfoStruct3 = poiRankFeedBottomCollectView3.getSimplePoiInfoStruct();
                            if (simplePoiInfoStruct3 != null) {
                                poiId = simplePoiInfoStruct3.getPoiId();
                            } else {
                                poiId = null;
                            }
                            poiBundle.poiId = poiId;
                            SimplePoiInfoStruct simplePoiInfoStruct4 = poiRankFeedBottomCollectView3.getSimplePoiInfoStruct();
                            if (simplePoiInfoStruct4 != null) {
                                cityCode = simplePoiInfoStruct4.getCityCode();
                            } else {
                                cityCode = null;
                            }
                            poiBundle.cityCode = cityCode;
                            SimplePoiInfoStruct simplePoiInfoStruct5 = poiRankFeedBottomCollectView3.getSimplePoiInfoStruct();
                            if (simplePoiInfoStruct5 != null) {
                                poiBackendType2 = simplePoiInfoStruct5.getPoiBackendType();
                            } else {
                                poiBackendType2 = null;
                            }
                            poiBundle.backendType = poiBackendType2;
                            poiBundle.bubbleFrom = "poi_rank_aweme_page";
                            FeedParam feedParam = this.a.getFeedParam();
                            if (feedParam != null && (poiFeedParam = feedParam.getPoiFeedParam()) != null) {
                                collectConfig = poiFeedParam.getCollectConfig();
                            }
                            poiRankFeedBottomCollectView.j = iPoiServiceLLJJJJLIIL.LLJIJIL(activity, poiRankFeedBottomCollectView2, poiBundle, collectConfig, AFLambdaS377S0000000_19.get$arr$(432));
                        }
                    }
                });
            }
            EventBusWrapper.post(new C20744015zf(1, this.l, 3));
        } else {
            SimplePoiInfoStruct simplePoiInfoStruct2 = this.k;
            if (simplePoiInfoStruct2 != null) {
                simplePoiInfoStruct2.setCollectStatus(0L);
            }
            this.l.setCollectStatus(0);
            EventBusWrapper.post(new C20744015zf(0, this.l, 3));
            Z1();
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f111bb3).show();
        }
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        PoiStruct poiStruct = this.l;
        String str = poiStruct.poiId;
        if (str == null) {
            str = "";
        }
        iPoiServiceLLJJJJLIIL.LLJILJILJ(poiStruct.getCollectStatus(), str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRankFeedBottomCollectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new LinkedHashMap();
        this.l = new PoiStruct();
        this.f11676m = true;
        this.p = new HashMap<>();
    }

    public /* synthetic */ PoiRankFeedBottomCollectView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // X.AbstractC20743315zY
    public final void Q1(PoiFeedCollectViewModel collectViewModel, String poiId, boolean z, String source, String fToken, String fSceneName) {
        Intrinsics.checkNotNullParameter(collectViewModel, "collectViewModel");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(fToken, "fToken");
        Intrinsics.checkNotNullParameter(fSceneName, "fSceneName");
        setCollectViewModel(collectViewModel);
        setPoiId(poiId);
        setCollect(z);
        setSource(source);
        setFToken(fToken);
        setFSceneName(fSceneName);
        Z1();
        setCollectUi(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 598));
    }
}
