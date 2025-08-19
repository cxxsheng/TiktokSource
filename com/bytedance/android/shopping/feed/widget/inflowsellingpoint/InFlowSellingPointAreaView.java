package com.bytedance.android.shopping.feed.widget.inflowsellingpoint;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C0D55;
import X.C0DCA;
import X.C0DE8;
import X.C0DU9;
import X.C0XNL;
import X.C337470D4s;
import X.C337480D4t;
import X.C337490D4u;
import X.C337520D4x;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC339800DDr;
import android.content.Context;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesFirstAreaStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesTextConfigStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SellingPointInfoStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InFlowSellingPointAreaView extends LinearLayout implements InterfaceC339800DDr {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public Float e;
    public int f;
    public boolean g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InFlowSellingPointAreaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    public final boolean getShowMoreService() {
        return this.a;
    }

    private final int getDefaultColor() {
        if (this.d != 0) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return companion.getColor(context, this.d);
        }
        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return companion2.getColor(context2, R.color.__res_0x7f060858);
    }

    private final View getSeparatorView() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        float f = 6;
        C0DU9.LJ(view, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        view.setBackgroundColor(getDefaultColor());
        return view;
    }

    public void setContentColor(int i) {
        this.d = i;
    }

    public void setLogisticsTextViewBold(boolean z) {
        this.g = z;
    }

    public void setSellTextStyle(int i) {
        this.f = i;
    }

    public final void setShowMoreService(boolean z) {
        this.a = z;
    }

    public void setSellTextSize(float f) {
        this.e = Float.valueOf(f);
    }

    public void setViewMaxWidth(int i) {
        if (this.c != -1 && C0DCA.LJIJ()) {
            i = Math.min(this.c, i);
        }
        this.c = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.inf122.inf123", "com_bytedance_android_shopping_feed_widget_inflowsellingpoint_InFlowSellingPointAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        if (getChildCount() > 0 && Intrinsics.areEqual(ViewKt.getChildren(this).get(getChildCount() - 1).getTag(), "dot")) {
            ViewKt.getChildren(this).get(getChildCount() - 1).setVisibility(8);
        }
        int screenWidth = this.c;
        if (screenWidth == -1) {
            screenWidth = ScreenUtils.getScreenWidth(getContext()) - C357840Dtj.LIZ(24);
        }
        int i5 = 0;
        int i6 = 0;
        for (View view : ViewKt.getChildren(this)) {
            int i7 = i5 + 1;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            measureChild(view, i, i2);
            int measuredWidth = view.getMeasuredWidth();
            if (marginLayoutParams != null) {
                i3 = marginLayoutParams.leftMargin;
            } else {
                i3 = 0;
            }
            int i8 = measuredWidth + i3;
            if (marginLayoutParams != null) {
                i4 = marginLayoutParams.rightMargin;
            } else {
                i4 = 0;
            }
            i6 += i8 + i4;
            if (i6 > screenWidth) {
                view.setVisibility(8);
                if (i5 > 1) {
                    int i9 = i5 - 1;
                    if (Intrinsics.areEqual(ViewKt.getChildren(this).get(i9).getTag(), "dot")) {
                        ViewKt.getChildren(this).get(i9).setVisibility(8);
                    }
                }
            }
            i5 = i7;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InFlowSellingPointAreaView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = true;
        this.c = -1;
        this.f = -1;
        this.g = true;
        setOrientation(0);
        setGravity(16);
    }

    public final View LIZIZ(Boolean bool, String str, String str2) {
        Object objCreateFailure;
        int defaultColor;
        float fFloatValue;
        TextView textView = new TextView(getContext());
        textView.setIncludeFontPadding(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            float f = 2;
            C0DU9.LJ(textView, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        if (str2 != null) {
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.inf122.inf123", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                defaultColor = num.intValue();
            } else {
                defaultColor = getDefaultColor();
            }
        } else {
            defaultColor = getDefaultColor();
        }
        textView.setTextColor(defaultColor);
        Float f2 = this.e;
        float fFloatValue2 = 13.0f;
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 13.0f;
        }
        textView.setTextSize(1, fFloatValue);
        textView.setText(str);
        textView.setSingleLine();
        TextPaint paint = textView.getPaint();
        int i = this.f;
        if (i < 0) {
            i = LivePhotoEditExperiments.DEFAULT;
        }
        C337470D4s.LJFF(textView, paint, i);
        float f3 = C0D55.LIZ;
        Float f4 = this.e;
        if (f4 != null) {
            fFloatValue2 = f4.floatValue();
        }
        C0D55.LIZJ(textView, 1, fFloatValue2);
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C0DE8 anchorInflowFeedItem, PromotionProductStruct promotion, final AnchorV3Param anchorV3Param) {
        PromotionProductPrivilegesTextConfigStruct textConfig;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        PromotionProductLogisticsStruct logistics;
        List<String> logisticText;
        String str;
        float fFloatValue;
        PromotionProductLogisticsStruct logistics2;
        String str2;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductServiceStruct> services;
        String title;
        List<PromotionProductServiceStruct> services2;
        String title2;
        List<SellingPointInfoStruct> sellingPointInfo;
        String content;
        C337490D4u c337490D4u;
        PromotionProductAuthorEntriesStruct entryInfo;
        ProductLeaderBoardEntryStruct leaderBoardEntry2;
        final String str3;
        int iIntValue;
        ProductFeedViewModel productFeedViewModel;
        PromotionProductPrivilegesFirstAreaStruct privilegeFirstAreaInfo;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        PromotionProductPrivilegesStruct privilegeInfo2 = promotion.getPrivilegeInfo();
        if (privilegeInfo2 != null && (privilegeFirstAreaInfo = privilegeInfo2.getPrivilegeFirstAreaInfo()) != null) {
            textConfig = privilegeFirstAreaInfo.getTextConfig();
        } else {
            textConfig = null;
        }
        String str4 = "";
        if (textConfig != null && C337620D5h.LIZJ(textConfig.getText())) {
            String text = textConfig.getText();
            if (text == null) {
                text = "";
            }
            addView(LIZIZ(Boolean.FALSE, text, textConfig.getTextColor()));
            View separatorView = getSeparatorView();
            separatorView.setTag("dot");
            addView(separatorView);
            this.b = true;
            this.a = false;
        }
        PromotionProductAuthorEntriesStruct entryInfo2 = promotion.getEntryInfo();
        if (entryInfo2 != null) {
            leaderBoardEntry = entryInfo2.getLeaderBoardEntry();
        } else {
            leaderBoardEntry = null;
        }
        int i = 2;
        if (leaderBoardEntry != null) {
            if ((C0DCA.LJIIL() == 0 && ((productFeedViewModel = anchorInflowFeedItem.LJIJ) == null || !productFeedViewModel.Zk1())) || ((entryInfo = promotion.getEntryInfo()) != null && (leaderBoardEntry2 = entryInfo.getLeaderBoardEntry()) != null && leaderBoardEntry2.isShowProductLeaderBoard())) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final C337480D4t c337480D4t = new C337480D4t(context);
                if (anchorInflowFeedItem.LJIJJLI) {
                    str3 = "c3865.d58821";
                } else {
                    str3 = "c4701.d20783";
                }
                c337480D4t.setTextSize(this.e);
                c337480D4t.setTextStyle(this.f);
                PromotionProductAuthorEntriesStruct entryInfo3 = promotion.getEntryInfo();
                Intrinsics.checkNotNull(entryInfo3);
                ProductLeaderBoardEntryStruct leaderBoardEntry3 = entryInfo3.getLeaderBoardEntry();
                Intrinsics.checkNotNull(leaderBoardEntry3);
                Intrinsics.checkNotNullParameter(leaderBoardEntry3, "leaderBoardEntry");
                c337480D4t.a = leaderBoardEntry3.getSchema();
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c337480D4t, R.id.aqh);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c337480D4t, R.id.aq8);
                if (textView != null) {
                    c337480D4t.LIZ(textView);
                    String content2 = leaderBoardEntry3.getContent();
                    if (content2 != null) {
                        str4 = content2;
                    }
                    textView.setText(str4);
                }
                Integer rank = leaderBoardEntry3.getRank();
                if (rank != null && (iIntValue = rank.intValue()) > 0 && C337620D5h.LIZJ(leaderBoardEntry3.getSchema())) {
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c337480D4t, R.id.aq6);
                    if (textView2 != null) {
                        c337480D4t.LIZ(textView2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((char) 31532);
                        sb.append(iIntValue);
                        sb.append((char) 21517);
                        textView2.setText(StringBuilderCache.release(sb));
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c337480D4t, R.id.aq7);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c337480D4t, R.id.aq9);
                    if (textView3 != null) {
                        c337480D4t.LIZ(textView3);
                        textView3.setVisibility(0);
                    }
                }
                if (C337620D5h.LIZJ(leaderBoardEntry3.getSchema())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c337480D4t, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0D3J
                        @Override // X.AbstractViewOnClickListenerC324150CgU
                        public final void LIZ(View v) {
                            String entranceInfo;
                            String strCreateJumpSourceBtmToken;
                            Intrinsics.checkNotNullParameter(v, "v");
                            C337480D4t c337480D4t2 = c337480D4t;
                            ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                            String str5 = c337480D4t2.a;
                            if (str5 == null) {
                                str5 = "";
                            }
                            c337480D4t2.a = eCUrlUtil.replaceOrAppend(str5, "enter_from", "product_flow_page");
                            AnchorV3Param anchorV3Param2 = anchorV3Param;
                            String string = null;
                            if (anchorV3Param2 != null) {
                                entranceInfo = anchorV3Param2.getEntranceInfo();
                            } else {
                                entranceInfo = null;
                            }
                            C337480D4t c337480D4t3 = c337480D4t;
                            try {
                                JSONObject jSONObject = new JSONObject(entranceInfo);
                                String str6 = c337480D4t3.a;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String strOptString = jSONObject.optString("carrier_source", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(str6, "previous_page", strOptString);
                                c337480D4t3.a = strReplaceOrAppend;
                                if (strReplaceOrAppend == null) {
                                    strReplaceOrAppend = "";
                                }
                                String strOptString2 = jSONObject.optString("search_params", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                c337480D4t3.a = eCUrlUtil.replaceOrAppend(strReplaceOrAppend, "search_params", strOptString2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.InFlowRankLayout$bind$4", "docl", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            String str7 = str3;
                            if (str7 != null) {
                                BtmSDK btmSDK = BtmSDK.INSTANCE;
                                PageFinder pageFinderVia = PageFinder.via((View) c337480D4t);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str7, pageFinderVia, null);
                            } else {
                                strCreateJumpSourceBtmToken = null;
                            }
                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                            Context context2 = c337480D4t.getContext();
                            C337480D4t c337480D4t4 = c337480D4t;
                            String str8 = c337480D4t4.a;
                            c337480D4t4.getClass();
                            if (str8 != null) {
                                if (strCreateJumpSourceBtmToken == null) {
                                    string = str8;
                                } else {
                                    Uri.Builder builderBuildUpon = Uri.parse(str8).buildUpon();
                                    builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                                    string = builderBuildUpon.toString();
                                }
                            }
                            eCRouterService.openSchema(context2, string);
                            Function0<Unit> function0 = c337480D4t.d;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null, null, 3);
                        }
                    });
                    c337490D4u = c337480D4t;
                } else {
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c337480D4t, null);
                    c337490D4u = c337480D4t;
                }
                addView(c337490D4u);
                this.b = true;
                View separatorView2 = getSeparatorView();
                separatorView2.setTag("dot");
                addView(separatorView2);
                this.b = true;
                this.a = false;
            }
        } else {
            PromotionProductPrivilegesStruct privilegeInfo3 = promotion.getPrivilegeInfo();
            if (privilegeInfo3 != null && (logistics = privilegeInfo3.getLogistics()) != null && (logisticText = logistics.getLogisticText()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) logisticText)) != null && str.length() > 0) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C337490D4u c337490D4u2 = new C337490D4u(context2);
                PromotionProductPrivilegesStruct privilegeInfo4 = promotion.getPrivilegeInfo();
                if (privilegeInfo4 != null && (logistics2 = privilegeInfo4.getLogistics()) != null) {
                    List<String> logisticText2 = logistics2.getLogisticText();
                    if (logisticText2 != null) {
                        str2 = logisticText2.get(0);
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        c337490D4u2.b.setText(str2);
                        ECUrlModel prefixIcon = logistics2.getPrefixIcon();
                        if (prefixIcon != null) {
                            c337490D4u2.a.setVisibility(0);
                            ECFrescoHelper.bindImage(c337490D4u2.a, prefixIcon);
                        }
                    }
                }
                Float f = this.e;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 13.0f;
                }
                boolean z = this.g;
                c337490D4u2.b.setTextSize(fFloatValue);
                if (z) {
                    c337490D4u2.b.setTypeface(null, 1);
                } else {
                    c337490D4u2.b.setTypeface(null, 0);
                }
                float f2 = C0D55.LIZ;
                C0D55.LIZJ(c337490D4u2.b, 2, fFloatValue);
                int i2 = this.f;
                if (i2 < 0) {
                    i2 = LivePhotoEditExperiments.DEFAULT;
                }
                c337490D4u2.setFontWeight(i2);
                c337490D4u2.setTextColor(getDefaultColor());
                PromotionProductPrivilegesStruct privilegeInfo5 = promotion.getPrivilegeInfo();
                c337490D4u = c337490D4u2;
                if (privilegeInfo5 != null) {
                    PromotionProductLogisticsStruct logistics3 = privilegeInfo5.getLogistics();
                    c337490D4u = c337490D4u2;
                    if (logistics3 != null) {
                        String extraLog = logistics3.getExtraLog();
                        c337490D4u = c337490D4u2;
                        if (extraLog != null) {
                            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(extraLog);
                            c337490D4u = c337490D4u2;
                            if (jSONObjectLJIJI != null) {
                                String strOptString = jSONObjectLJIJI.optString("product_promise_info");
                                c337490D4u = c337490D4u2;
                                if (strOptString != null) {
                                    anchorInflowFeedItem.LJJIII.put("product_promise_info", strOptString);
                                    c337490D4u = c337490D4u2;
                                }
                            }
                        }
                    }
                }
                addView(c337490D4u);
                this.b = true;
                View separatorView22 = getSeparatorView();
                separatorView22.setTag("dot");
                addView(separatorView22);
                this.b = true;
                this.a = false;
            }
        }
        if (C337520D4x.LJ(C337520D4x.LIZJ()) || C337520D4x.LJ(C337520D4x.LIZLLL())) {
            ArrayList arrayList = new ArrayList();
            if (this.a) {
                i = 4;
            }
            if (C337520D4x.LJ(C337520D4x.LIZJ())) {
                PromotionProductBaseStruct baseInfo = promotion.getBaseInfo();
                if (baseInfo != null && (sellingPointInfo = baseInfo.getSellingPointInfo()) != null) {
                    for (SellingPointInfoStruct sellingPointInfoStruct : sellingPointInfo) {
                        if (arrayList.size() < i && (content = sellingPointInfoStruct.getContent()) != null) {
                            arrayList.add(content);
                        }
                    }
                }
                PromotionProductPrivilegesStruct privilegeInfo6 = promotion.getPrivilegeInfo();
                if (privilegeInfo6 != null && (services2 = privilegeInfo6.getServices()) != null) {
                    for (PromotionProductServiceStruct promotionProductServiceStruct : services2) {
                        if (arrayList.size() < i && (title2 = promotionProductServiceStruct.getTitle()) != null) {
                            arrayList.add(title2);
                        }
                    }
                }
            }
            if (C337520D4x.LJ(C337520D4x.LIZLLL()) && (privilegeInfo = promotion.getPrivilegeInfo()) != null && (services = privilegeInfo.getServices()) != null) {
                for (PromotionProductServiceStruct promotionProductServiceStruct2 : services) {
                    if (arrayList.size() < i && (title = promotionProductServiceStruct2.getTitle()) != null) {
                        arrayList.add(title);
                    }
                }
            }
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    addView(LIZIZ(Boolean.FALSE, (String) it.next(), null));
                    this.b = true;
                    View separatorView3 = getSeparatorView();
                    separatorView3.setTag("dot");
                    addView(separatorView3);
                    this.b = true;
                }
            }
        }
    }
}
