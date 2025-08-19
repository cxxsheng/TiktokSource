package com.ss.android.ugc.aweme.poi.ui.detail;

import X.C0W7D;
import X.C0XNL;
import X.C1002310c54;
import X.C1914620zoX;
import X.C1IWJ;
import X.C2226408h9;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.commerce.uikit.flowlayout.FlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpression;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcImpressionSentiment;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcTag;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcImpressionItemView;
import com.ss.android.ugc.aweme.poi.ugc.ui.PoiUgcTagItemView;
import com.ss.android.ugc.aweme.poi.ui.detail.PoiUgcCommentTagLayout;
import com.ss.android.ugc.aweme.poi.ui.detail.component.SmartHorizontalScrollView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiUgcCommentTagLayout extends LinearLayout {
    public final FrameLayout a;
    public final PoiRepeatTextureBgView b;
    public final FlowLayout c;
    public final View d;
    public final FrameLayout e;
    public final LinearLayout f;
    public final SmartHorizontalScrollView g;
    public final FlowLayout h;
    public final LinearLayout i;
    public final List<PoiUgcTagItemView> j;
    public int k;
    public PoiBundle l;

    /* renamed from: m, reason: collision with root package name */
    public C2226408h9 f11759m;
    public Map<String, ? extends Object> n;
    public PoiUgcFeedHead o;
    public Function2<? super Integer, ? super Boolean, Unit> p;
    public Function2<? super Integer, ? super Boolean, Unit> q;
    public Function1<? super View, Unit> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, Boolean> f11760t;

    public final Function2<Integer, Boolean, Unit> getImpressionClick() {
        return this.p;
    }

    public final Function1<View, Unit> getMoreTagClick() {
        return this.r;
    }

    public final Function2<Integer, Boolean, Unit> getTagClick() {
        return this.q;
    }

    public final int getUgcTagScrollX() {
        return this.k;
    }

    public final int getImpressionsShowCount() {
        int childCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        FlowLayout flowLayout = this.c;
        if (flowLayout != null) {
            childCount = flowLayout.getChildCount();
        } else {
            childCount = 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            FlowLayout flowLayout2 = this.c;
            if (flowLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout2, i2)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() > 0) {
                i++;
            }
        }
        return i;
    }

    public final void LJ() {
        LinearLayout linearLayout = this.f;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0zoP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PoiUgcTag poiUgcTag;
                        Rect rect = new Rect();
                        this.a.getGlobalVisibleRect(rect);
                        LinearLayout linearLayout3 = this.a.i;
                        if (linearLayout3 != null) {
                            int childCount = linearLayout3.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                PoiUgcTagItemView poiUgcTagItemView = (PoiUgcTagItemView) ((ArrayList) this.a.j).get(i);
                                Rect rect2 = new Rect();
                                poiUgcTagItemView.getGlobalVisibleRect(rect2);
                                if (rect.contains(rect2) && (poiUgcTag = poiUgcTagItemView.getPoiUgcTag()) != null) {
                                    PoiUgcCommentTagLayout poiUgcCommentTagLayout = this.a;
                                    String displayText = poiUgcTag.getDisplayText();
                                    if (((LinkedHashMap) poiUgcCommentTagLayout.f11760t).get(displayText) == null || Intrinsics.areEqual(((LinkedHashMap) poiUgcCommentTagLayout.f11760t).get(displayText), Boolean.FALSE)) {
                                        poiUgcCommentTagLayout.LIZLLL("show_poi_comment_tag", poiUgcTag, "");
                                        poiUgcCommentTagLayout.f11760t.put(displayText, Boolean.TRUE);
                                    }
                                }
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            PoiUgcTag poiUgcTag = ((PoiUgcTagItemView) it.next()).getPoiUgcTag();
            if (poiUgcTag != null) {
                String displayText = poiUgcTag.getDisplayText();
                if (((LinkedHashMap) this.f11760t).get(displayText) == null || Intrinsics.areEqual(((LinkedHashMap) this.f11760t).get(displayText), Boolean.FALSE)) {
                    LIZLLL("show_poi_comment_tag", poiUgcTag, "");
                    this.f11760t.put(displayText, Boolean.TRUE);
                }
            }
        }
    }

    public final void setImpressionClick(Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.p = function2;
    }

    public final void setMoreTagClick(Function1<? super View, Unit> function1) {
        this.r = function1;
    }

    public final void setTagClick(Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.q = function2;
    }

    public final void setUgcTagScrollX(int i) {
        this.k = i;
    }

    public final void LJI(Integer num) {
        int i = 0;
        for (PoiUgcTagItemView poiUgcTagItemView : this.j) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PoiUgcTagItemView poiUgcTagItemView2 = poiUgcTagItemView;
            if (num == null || i != num.intValue()) {
                poiUgcTagItemView2.LJJI();
            }
            i = i2;
        }
    }

    public final void LJIIIZ(int i) {
        final PoiUgcTagItemView poiUgcTagItemView = (PoiUgcTagItemView) CollectionsKt___CollectionsKt.getOrNull(this.j, i);
        if (poiUgcTagItemView != null) {
            TimonTransmit.android_view_View_post(poiUgcTagItemView, new Runnable() { // from class: X.0zoS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII(poiUgcTagItemView, true);
                }
            });
            poiUgcTagItemView.LJIL();
        }
        LJI(Integer.valueOf(i));
        LJFF(null);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.poi58", "com_ss_android_ugc_aweme_poi_ui_detail_PoiUgcCommentTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List<PoiUgcTagItemView> LIZ(PoiUgcFeedHead poiUgcFeedHead) {
        List<PoiUgcTag> tags;
        ((ArrayList) this.j).clear();
        if (poiUgcFeedHead != null && (tags = poiUgcFeedHead.getTags()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
            final int i = 0;
            for (Object obj : tags) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final PoiUgcTag poiUgcTag = (PoiUgcTag) obj;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final PoiUgcTagItemView poiUgcTagItemView = new PoiUgcTagItemView(context, null, 0);
                poiUgcTagItemView.LJJ(this.l, poiUgcTag, this.f11759m);
                poiUgcTagItemView.setContentDescription(poiUgcTagItemView.getContext().getString(R.string.__res_0x7f116b03, poiUgcTag.getDisplayText()));
                poiUgcTagItemView.LJJI();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiUgcTagItemView, new View.OnClickListener() { // from class: X.0zoN
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1914520zoN.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1914520zoN viewOnClickListenerC1914520zoN, View view) {
                        String str;
                        String simpleName;
                        boolean z = !poiUgcTagItemView.d;
                        if (poiUgcTag.getOptionType() != PoiUgcSearchOptionType.SORT_BY.getValue() && poiUgcTag.getCount() <= 0) {
                            DmtToast.makeNeutralToast(poiUgcTagItemView.getContext(), R.string.__res_0x7f116b00).show();
                        } else {
                            PoiUgcCommentTagLayout poiUgcCommentTagLayout = this;
                            PoiUgcTag poiUgcTag2 = poiUgcTag;
                            if (z) {
                                str = "choose";
                            } else {
                                str = "cancel";
                            }
                            poiUgcCommentTagLayout.LIZLLL("choose_poi_comment_tag", poiUgcTag2, str);
                            Function2<Integer, Boolean, Unit> tagClick = this.getTagClick();
                            if (tagClick != null) {
                                tagClick.invoke(Integer.valueOf(i), Boolean.valueOf(z));
                            }
                        }
                        PoiUgcCommentTagLayout poiUgcCommentTagLayout2 = this;
                        Intrinsics.checkNotNull(view);
                        poiUgcCommentTagLayout2.LJII(view, z);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1914520zoN.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.PoiUgcCommentTagLayout$generateTagViews$1$tagTextView$1$1", "com_ss_android_ugc_aweme_poi_ui_detail_PoiUgcCommentTagLayout$generateTagViews$1$tagTextView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                arrayList.add(Boolean.valueOf(((ArrayList) this.j).add(poiUgcTagItemView)));
                i = i2;
            }
        }
        return this.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcCommentTagLayout(Context context) throws Throwable {
        FrameLayout frameLayout;
        PoiRepeatTextureBgView poiRepeatTextureBgView;
        FlowLayout flowLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout2;
        LinearLayout linearLayout;
        SmartHorizontalScrollView smartHorizontalScrollView;
        FlowLayout flowLayout2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new ArrayList();
        this.f11760t = new LinkedHashMap();
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d295a, this, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            frameLayout = null;
        }
        this.a = frameLayout;
        if (frameLayout != null) {
            poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._0fc_res_0x7f0aac3c);
        } else {
            poiRepeatTextureBgView = null;
        }
        this.b = poiRepeatTextureBgView;
        addView(frameLayout);
        if (frameLayout != null) {
            flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.lnx);
        } else {
            flowLayout = null;
        }
        this.c = flowLayout;
        if (frameLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.ln0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (frameLayout != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._3qq_res_0x7f0ac100);
        } else {
            frameLayout2 = null;
        }
        this.e = frameLayout2;
        if (frameLayout != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rjo);
        } else {
            linearLayout = null;
        }
        this.f = linearLayout;
        if (frameLayout != null) {
            smartHorizontalScrollView = (SmartHorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.fn);
        } else {
            smartHorizontalScrollView = null;
        }
        this.g = smartHorizontalScrollView;
        if (frameLayout != null) {
            flowLayout2 = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.i_0_res_0x7f0a3fcc);
        } else {
            flowLayout2 = null;
        }
        this.h = flowLayout2;
        this.i = frameLayout != null ? (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.zwy) : null;
        if (smartHorizontalScrollView != null) {
            smartHorizontalScrollView.setOnOverScroll(new Function4<Integer, Integer, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.poi.ui.detail.PoiUgcCommentTagLayout.1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2) {
                    int iIntValue = num.intValue();
                    num2.intValue();
                    bool.booleanValue();
                    bool2.booleanValue();
                    PoiUgcCommentTagLayout.this.LJ();
                    PoiUgcCommentTagLayout.this.setUgcTagScrollX(iIntValue);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LIZJ(String str) {
        String str2;
        String str3;
        Integer numValueOf;
        HashMap map;
        String mobParams;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.l;
        HashMap<String, String> map2 = null;
        if (poiBundle != null) {
            str2 = poiBundle.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        PoiBundle poiBundle2 = this.l;
        if (poiBundle2 != null) {
            str3 = poiBundle2.from;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str3);
        PoiUgcFeedHead poiUgcFeedHead = this.o;
        if (poiUgcFeedHead != null) {
            numValueOf = Integer.valueOf(poiUgcFeedHead.getValidCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("valid_comment_cnt", numValueOf);
        PoiBundle poiBundle3 = this.l;
        if (poiBundle3 != null) {
            map2 = poiBundle3.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
        try {
            PoiUgcFeedHead poiUgcFeedHead2 = this.o;
            if (poiUgcFeedHead2 == null || (mobParams = poiUgcFeedHead2.getMobParams()) == null) {
                mobParams = "";
            }
            Map<String, Object> map3 = JsonExtKt.toMap(new JSONObject(mobParams));
            if (!(map3 instanceof HashMap) || (map = (HashMap) map3) == null) {
                map = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.poi58", "mmoric", "java/lang/Exception", ProfileManager.VERSION);
            map = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LJFF(Integer num) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Drawable drawable;
        FlowLayout flowLayout = this.c;
        if (flowLayout != null) {
            int childCount = flowLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                FlowLayout flowLayout2 = this.c;
                PoiUgcImpressionItemView poiUgcImpressionItemView = null;
                if (flowLayout2 != null) {
                    callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout2, i);
                } else {
                    callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                }
                if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiUgcImpressionItemView) {
                    poiUgcImpressionItemView = (PoiUgcImpressionItemView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
                if ((num == null || i != num.intValue()) && poiUgcImpressionItemView != null) {
                    poiUgcImpressionItemView.D1(R.id.ln1).setVisibility(0);
                    poiUgcImpressionItemView.D1(R.id.ln2).setVisibility(4);
                    poiUgcImpressionItemView.D1(R.id.lny).setVisibility(0);
                    poiUgcImpressionItemView.D1(R.id.lnz).setVisibility(4);
                    PoiBundle poiBundle = poiUgcImpressionItemView.a;
                    if (poiBundle == null || poiBundle.ugcSceneType != UgcSceneType.SPU_UGC_LIST.getValue() || C1914620zoX.LIZIZ()) {
                        View viewD1 = poiUgcImpressionItemView.D1(R.id.root);
                        PoiUgcImpression poiUgcImpression = poiUgcImpressionItemView.c;
                        if (poiUgcImpression != null && poiUgcImpression.getSentiment() == PoiUgcImpressionSentiment.POI_UGC_IMPRESSION_SENTIMENT_POS.getValue()) {
                            drawable = poiUgcImpressionItemView.g;
                        } else {
                            drawable = poiUgcImpressionItemView.h;
                        }
                        viewD1.setBackground(drawable);
                    }
                }
            }
        }
    }

    public final void LJIIIIZZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        PoiUgcImpressionItemView poiUgcImpressionItemView;
        String strLJI;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String strLJI2;
        C1IWJ c1iwj;
        C1IWJ c1iwj2;
        UrlModel iconLightSel;
        FlowLayout flowLayout = this.c;
        if (flowLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout, i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiUgcImpressionItemView) && (poiUgcImpressionItemView = (PoiUgcImpressionItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            poiUgcImpressionItemView.D1(R.id.ln2).setVisibility(0);
            poiUgcImpressionItemView.D1(R.id.ln1).setVisibility(4);
            poiUgcImpressionItemView.D1(R.id.lnz).setVisibility(0);
            poiUgcImpressionItemView.D1(R.id.lny).setVisibility(4);
            if (poiUgcImpressionItemView.d) {
                PoiUgcImpression poiUgcImpression = poiUgcImpressionItemView.c;
                if (poiUgcImpression != null) {
                    iconLightSel = poiUgcImpression.getIconLightSel();
                } else {
                    iconLightSel = null;
                }
                FrescoHelper.LJIIJJI(iconLightSel, (RemoteImageView) poiUgcImpressionItemView.D1(R.id.f58));
            }
            PoiBundle poiBundle = poiUgcImpressionItemView.a;
            if (poiBundle == null || poiBundle.ugcSceneType != UgcSceneType.SPU_UGC_LIST.getValue() || C1914620zoX.LIZIZ()) {
                poiUgcImpressionItemView.D1(R.id.root).setBackground(poiUgcImpressionItemView.f);
                C2226408h9 c2226408h9 = poiUgcImpressionItemView.e;
                if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
                    strLJI = c1iwj2.LJI();
                } else {
                    strLJI = null;
                }
                if (!TextUtils.isEmpty(strLJI)) {
                    C2226408h9 c2226408h92 = poiUgcImpressionItemView.e;
                    if (c2226408h92 != null && (c1iwj = c2226408h92.LIZJ) != null) {
                        strLJI2 = c1iwj.LJI();
                    } else {
                        strLJI2 = null;
                    }
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C0W7D.LIZ(strLJI2);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(poiUgcImpressionItemView.getContext(), R.color.__res_0x7f060156);
                }
                ((TextView) poiUgcImpressionItemView.D1(R.id.ln2)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ((TextView) poiUgcImpressionItemView.D1(R.id.lnz)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
        LJFF(Integer.valueOf(i));
        LJI(null);
    }

    public final void LJII(View view, boolean z) {
        PoiBundle poiBundle = this.l;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            return;
        }
        Rect rect = new Rect();
        SmartHorizontalScrollView smartHorizontalScrollView = this.g;
        if (smartHorizontalScrollView != null && smartHorizontalScrollView.getGlobalVisibleRect(rect)) {
            if (z) {
                if (!view.getGlobalVisibleRect(rect)) {
                    smartHorizontalScrollView.smoothScrollTo(rect.left, 0);
                    return;
                }
                int screenWidth = UIUtils.getScreenWidth(getContext());
                int width = view.getWidth() - rect.width();
                if (width <= 0) {
                    return;
                }
                if (rect.left < screenWidth / 2) {
                    smartHorizontalScrollView.smoothScrollBy(-width, 0);
                    return;
                } else {
                    smartHorizontalScrollView.smoothScrollBy(width, 0);
                    return;
                }
            }
            smartHorizontalScrollView.smoothScrollTo(0, 0);
        }
    }

    public final void LIZIZ(String str, PoiUgcImpression poiUgcImpression, String str2) {
        String str3;
        String str4;
        Integer numValueOf;
        HashMap map;
        String mobParams;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.l;
        HashMap<String, String> map2 = null;
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        PoiBundle poiBundle2 = this.l;
        if (poiBundle2 != null) {
            str4 = poiBundle2.from;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str4);
        eventMapBuilderNewBuilder.appendParam("impression_title", poiUgcImpression.getText());
        eventMapBuilderNewBuilder.appendParam("impression_level", poiUgcImpression.getSentiment());
        PoiUgcFeedHead poiUgcFeedHead = this.o;
        if (poiUgcFeedHead != null) {
            numValueOf = Integer.valueOf(poiUgcFeedHead.getValidCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("valid_comment_cnt", numValueOf);
        eventMapBuilderNewBuilder.appendParam("choose_type", str2);
        PoiBundle poiBundle3 = this.l;
        if (poiBundle3 != null) {
            map2 = poiBundle3.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
        try {
            PoiUgcFeedHead poiUgcFeedHead2 = this.o;
            if (poiUgcFeedHead2 == null || (mobParams = poiUgcFeedHead2.getMobParams()) == null) {
                mobParams = "";
            }
            Map<String, Object> map3 = JsonExtKt.toMap(new JSONObject(mobParams));
            if (!(map3 instanceof HashMap) || (map = (HashMap) map3) == null) {
                map = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.poi58", "mimp2", "java/lang/Exception", ProfileManager.VERSION);
            map = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LIZLLL(String str, PoiUgcTag poiUgcTag, String str2) {
        String str3;
        String str4;
        Integer numValueOf;
        HashMap map;
        String mobParams;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.l;
        HashMap<String, String> map2 = null;
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        PoiBundle poiBundle2 = this.l;
        if (poiBundle2 != null) {
            str4 = poiBundle2.from;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str4);
        eventMapBuilderNewBuilder.appendParam("tag_name", poiUgcTag.getDisplayText());
        PoiUgcFeedHead poiUgcFeedHead = this.o;
        if (poiUgcFeedHead != null) {
            numValueOf = Integer.valueOf(poiUgcFeedHead.getValidCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("valid_comment_cnt", numValueOf);
        eventMapBuilderNewBuilder.appendParam("choose_type", str2);
        PoiBundle poiBundle3 = this.l;
        if (poiBundle3 != null) {
            map2 = poiBundle3.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
        try {
            PoiUgcFeedHead poiUgcFeedHead2 = this.o;
            if (poiUgcFeedHead2 == null || (mobParams = poiUgcFeedHead2.getMobParams()) == null) {
                mobParams = "";
            }
            Map<String, Object> map3 = JsonExtKt.toMap(new JSONObject(mobParams));
            if (!(map3 instanceof HashMap) || (map = (HashMap) map3) == null) {
                map = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.poi58", "mtag", "java/lang/Exception", ProfileManager.VERSION);
            map = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }
}
