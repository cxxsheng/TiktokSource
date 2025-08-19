package com.ss.android.ugc.aweme.recuser.core.item.view.vertical;

import X.C0XNL;
import X.C100K;
import X.C104P;
import X.C105O;
import X.C1758910vlO;
import X.C192249102y;
import X.C192250102z;
import X.C192285104i;
import X.C19323110by;
import android.text.format.DateUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendCampaignBanner;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RecommendStaticActionLayout;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class RecUserCampaignItemView extends AbsRecUserItemView<C192250102z> {
    public final RelationItemViewMobParams e;
    public final String f;
    public final C19323110by g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11949m;
    public C192250102z n;

    private final RecommendStaticActionLayout getActionLayout() {
        return (RecommendStaticActionLayout) this.l.getValue();
    }

    private final View getContainerView() {
        return (View) this.h.getValue();
    }

    private final View getIconBgView() {
        return (View) this.f11949m.getValue();
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.i.getValue();
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.k.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.j.getValue();
    }

    public final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.g.getValue();
    }

    public final void LIZLLL() {
        RecommendCampaignBanner recommendCampaignBanner;
        C192250102z c192250102z = this.n;
        if (c192250102z != null && (recommendCampaignBanner = c192250102z.b) != null) {
            String schema = recommendCampaignBanner.getSchema();
            if (schema == null || schema.length() <= 0) {
                schema = null;
            }
            C192249102y c192249102y = new C192249102y(recommendCampaignBanner);
            String scene = this.f;
            Intrinsics.checkNotNullParameter(scene, "scene");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rememberClickCell, scene=");
            sb.append(scene);
            RelationLog.i("recommend_campaign", StringBuilderCache.release(sb));
            c192249102y.LIZ().storeLong("enter_time", System.currentTimeMillis());
            SmartRouter.buildRoute(getContext(), schema).open();
            LJ("check");
        }
    }

    public final void LJ(String str) {
        String activityVersion;
        RecommendCampaignBanner recommendCampaignBanner;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C192250102z c192250102z = this.n;
        if (c192250102z == null || (recommendCampaignBanner = c192250102z.b) == null || (activityVersion = recommendCampaignBanner.getActivityVersion()) == null) {
            activityVersion = "";
        }
        eventMapBuilderNewBuilder.appendParam("activity_name", activityVersion);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card_activity", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserCampaignItemView", "com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserCampaignItemView", "mobCell", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.RecUserCampaignItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserCampaignItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setThemeMode(int i) {
        RecommendStaticActionLayout actionLayout = getActionLayout();
        if (actionLayout != null) {
            actionLayout.setThemeMode(i);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    TextView tvTitle = getTvTitle();
                    if (tvTitle != null) {
                        tvTitle.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                    }
                    TextView tvSubtitle = getTvSubtitle();
                    if (tvSubtitle != null) {
                        tvSubtitle.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                    }
                    View iconBgView = getIconBgView();
                    if (iconBgView != null) {
                        iconBgView.setBackgroundResource(R.drawable.__res_0x7f082147);
                        return;
                    }
                    return;
                }
                return;
            }
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                tvTitle2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            }
            TextView tvSubtitle2 = getTvSubtitle();
            if (tvSubtitle2 != null) {
                tvSubtitle2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
            }
            View iconBgView2 = getIconBgView();
            if (iconBgView2 == null) {
                return;
            }
            iconBgView2.setBackgroundResource(R.drawable.__res_0x7f082148);
            return;
        }
        View iconBgView3 = getIconBgView();
        if (iconBgView3 == null) {
            return;
        }
        iconBgView3.setBackgroundResource(R.drawable.__res_0x7f082146);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserCampaignItemView(C192285104i recUserContext) {
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        C104P c104p = recUserContext.b;
        RelationItemViewMobParams relationItemViewMobParams = c104p.LIZLLL;
        this.e = relationItemViewMobParams;
        C105O c105o = c104p.LJ.LIZLLL;
        this.f = C1758910vlO.LIZ(relationItemViewMobParams.LJJ, c104p.LJFF.LJII.LIZ);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecUserViewModel.class);
        this.g = new C19323110by(orCreateKotlinClass, new ALambdaS869S0100000_38(orCreateKotlinClass, 684), new ALambdaS869S0100000_38(recUserContext, 685), new ALambdaS869S0100000_38(recUserContext, 686), null);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 662));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 664));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 666));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 665));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 661));
        this.f11949m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 663));
        View.inflate(getContext(), R.layout.__res_0x7f0d2cca, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, ViewExtensionFunctionsKt.matchWrapLayoutParams());
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS922S0100000_38(this, 822));
        RecommendStaticActionLayout actionLayout = getActionLayout();
        if (actionLayout != null) {
            actionLayout.setRightBtnClick(new ALambdaS869S0100000_38(this, 659));
        }
        RecommendStaticActionLayout actionLayout2 = getActionLayout();
        if (actionLayout2 != null) {
            actionLayout2.setLeftBtnClick(new ALambdaS869S0100000_38(this, 660));
        }
        int iRoundToInt = c105o.LJ;
        if (iRoundToInt <= 0) {
            Integer num = 56;
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._39__res_0x7f0ac412);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UtilsKt.LJII(iRoundToInt, iRoundToInt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        setThemeMode(recUserContext.b.LJ.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZ(C100K c100k) {
        RecommendCampaignBanner recommendCampaignBanner;
        C192250102z data = (C192250102z) c100k;
        Intrinsics.checkNotNullParameter(data, "data");
        this.n = data;
        RecommendCampaignBanner recommendCampaignBanner2 = data.b;
        if (recommendCampaignBanner2 != null) {
            String str = "";
            if (StringUtilsKt.isNonNullOrEmpty(recommendCampaignBanner2.getIconUrl()) && getIvIcon() != null) {
                String iconUrl = recommendCampaignBanner2.getIconUrl();
                if (iconUrl == null) {
                    iconUrl = "";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.intoImageView(getIvIcon());
                lightenImageRequestBuilderLoad.display();
            }
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                tvTitle.setText(recommendCampaignBanner2.getTitle());
            }
            TextView tvSubtitle = getTvSubtitle();
            if (tvSubtitle != null) {
                tvSubtitle.setText(recommendCampaignBanner2.getSubtitle());
            }
            RecommendStaticActionLayout actionLayout = getActionLayout();
            if (actionLayout != null) {
                String mainBtnText = recommendCampaignBanner2.getMainBtnText();
                if (mainBtnText == null) {
                    mainBtnText = "";
                }
                actionLayout.setRightBtnText(mainBtnText);
            }
            RecommendStaticActionLayout actionLayout2 = getActionLayout();
            if (actionLayout2 != null) {
                String removeBtnText = recommendCampaignBanner2.getRemoveBtnText();
                if (removeBtnText == null) {
                    removeBtnText = "";
                }
                actionLayout2.setLeftBtnText(removeBtnText);
            }
            StringBuilder sb = StringBuilderCache.get();
            String title = recommendCampaignBanner2.getTitle();
            if (title == null) {
                title = "";
            }
            sb.append(title);
            String subtitle = recommendCampaignBanner2.getSubtitle();
            if (subtitle != null) {
                str = subtitle;
            }
            sb.append(str);
            setContentDescription(StringBuilderCache.release(sb));
            String schema = recommendCampaignBanner2.getSchema();
            if (schema != null && schema.length() != 0) {
                TypedValue typedValue = new TypedValue();
                getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
                View containerView = getContainerView();
                if (containerView != null) {
                    containerView.setBackgroundResource(typedValue.resourceId);
                }
            } else {
                View containerView2 = getContainerView();
                if (containerView2 != null) {
                    containerView2.setBackgroundColor(0);
                }
            }
        }
        if (this.e.LJJIFFI.add(data.id()) && (recommendCampaignBanner = data.b) != null) {
            C192249102y c192249102y = new C192249102y(recommendCampaignBanner);
            String scene = this.f;
            Intrinsics.checkNotNullParameter(scene, "scene");
            long j = c192249102y.LIZ().getLong("show_time", 0L);
            int i = c192249102y.LIZ().getInt("show_days", 0);
            if (!DateUtils.isToday(j)) {
                i++;
                c192249102y.LIZ().storeInt("show_days", i);
            }
            c192249102y.LIZ().storeLong("show_time", System.currentTimeMillis());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rememberShow scene=");
            sb2.append(scene);
            sb2.append(", showDays=");
            sb2.append(i);
            sb2.append(", lastShowTime=");
            sb2.append(j);
            sb2.append(", showTime=");
            sb2.append(System.currentTimeMillis());
            RelationLog.i("recommend_campaign", StringBuilderCache.release(sb2));
            LJ("show");
        }
        RecommendCampaignBanner recommendCampaignBanner3 = data.b;
        if (recommendCampaignBanner3 != null) {
            recommendCampaignBanner3.getActivityType();
        }
    }
}
