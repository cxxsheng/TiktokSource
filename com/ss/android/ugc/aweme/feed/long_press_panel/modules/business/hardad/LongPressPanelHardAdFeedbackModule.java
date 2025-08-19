package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad;

import X.AnonymousClass1454;
import X.C0G0D;
import X.C1090430eNC;
import X.C1090680eNb;
import X.C193I;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C19C0;
import X.C21541519By;
import X.InterfaceC841560Wt5;
import Y.ACListenerS81S0100000_44;
import Y.ACallableS16S0210000_44;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import android.widget.TextView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.service.IAdViewTagService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.LPPHardAdFeedbackReasonUIManagerV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.reasonlist.HardAdFeedbackMobHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundNestedScrollView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightRelativeLayout;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackCategoryTag;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class LongPressPanelHardAdFeedbackModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int z = 0;
    public final ViewGroup g;
    public final AwemeRawAd h;
    public final View i;
    public final DampReboundNestedScrollView j;
    public final View k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final View f9899m;
    public View n;
    public View o;
    public View p;
    public View q;
    public C21541519By r;
    public LPPHardAdFeedbackReasonUIManagerV2 s;

    /* renamed from: t, reason: collision with root package name */
    public List<AdFeedbackTag> f9900t;
    public List<AdFeedbackTag> u;
    public boolean v;
    public final Lazy w;
    public int x;
    public final LPPPanelSpace y;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelHardAdFeedbackModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.y;
    }

    public final boolean LJJIZ() {
        return ((Boolean) this.w.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags;
        boolean z2;
        List<AdFeedbackTag> adFeedbackTags;
        String string;
        IAdViewTagService iAdViewTagServiceLIZJ;
        User author;
        Integer numValueOf;
        AwemeAdData awemeAdData;
        Integer filterWordsType;
        List<AdFeedbackTag> listLIZJ;
        List<AdFeedbackCategoryTag> adNewFeedbackTags;
        List<AdFeedbackTag> subAdFeedbackTag;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags2;
        AwemeAdData awemeAdData2;
        Integer filterWordsType2;
        List<AdFeedbackTag> listLIZJ2;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags3;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags4;
        AwemeRawAd awemeRawAd = this.h;
        String uid = null;
        if (awemeRawAd != null) {
            adFeedbackCategoryTags = awemeRawAd.getAdFeedbackCategoryTags();
        } else {
            adFeedbackCategoryTags = null;
        }
        if ((adFeedbackCategoryTags != null || C193I.LJIIJJI(LJIL().b)) && !LJJIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v = z2;
        if (z2) {
            ArrayList arrayList = new ArrayList();
            AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
            adFeedbackTag.setItemType(0);
            adFeedbackTag.setName("喜欢原因");
            adFeedbackTag.setIcon(Integer.valueOf(R.drawable.__res_0x7f08139e));
            arrayList.add(adFeedbackTag);
            this.f9900t = arrayList;
            this.u = new ArrayList();
            AdFeedbackTag adFeedbackTag2 = new AdFeedbackTag();
            adFeedbackTag2.setItemType(0);
            adFeedbackTag2.setName("我不想看");
            adFeedbackTag2.setIcon(Integer.valueOf(R.drawable.__res_0x7f08139d));
            AwemeRawAd awemeRawAd2 = this.h;
            if (awemeRawAd2 != null && (adFeedbackCategoryTags4 = awemeRawAd2.getAdFeedbackCategoryTags()) != null) {
                numValueOf = Integer.valueOf(adFeedbackCategoryTags4.size());
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) > 0) {
                ((ArrayList) this.u).add(adFeedbackTag2);
            }
            AwemeRawAd awemeRawAd3 = this.h;
            if (awemeRawAd3 != null && (adFeedbackCategoryTags3 = awemeRawAd3.getAdFeedbackCategoryTags()) != null) {
                for (AdFeedbackTag adFeedbackTag3 : adFeedbackCategoryTags3) {
                    if (!adFeedbackTag3.isPositive()) {
                        ((ArrayList) this.u).add(adFeedbackTag3);
                        this.x++;
                    }
                    adFeedbackTag3.setSelect(false);
                }
            }
            AdFeedbackTag adFeedbackTag4 = new AdFeedbackTag();
            adFeedbackTag4.setName("重复出现");
            adFeedbackTag4.setItemType(0);
            adFeedbackTag4.setIcon(Integer.valueOf(R.drawable.__res_0x7f08139f));
            AwemeRawAd awemeRawAd4 = this.h;
            if (awemeRawAd4 != null && (awemeAdData2 = awemeRawAd4.adData) != null && (filterWordsType2 = awemeAdData2.getFilterWordsType()) != null && filterWordsType2.intValue() == 2 && (listLIZJ2 = AwemeRawAdDataSyncExtKt.LIZJ(this.h)) != null && (!listLIZJ2.isEmpty())) {
                ((ArrayList) this.u).add(adFeedbackTag4);
                List<AdFeedbackTag> listLIZJ3 = AwemeRawAdDataSyncExtKt.LIZJ(this.h);
                if (listLIZJ3 != null) {
                    ((ArrayList) this.u).addAll(listLIZJ3);
                }
            }
            AdFeedbackTag adFeedbackTag5 = new AdFeedbackTag();
            AwemeRawAd awemeRawAd5 = this.h;
            if ((awemeRawAd5 == null || awemeRawAd5.getAdFeedbackCategoryTags() == null || ((adFeedbackCategoryTags2 = this.h.getAdFeedbackCategoryTags()) != null && adFeedbackCategoryTags2.size() == 0)) && C193I.LJIIJJI(LJIL().b)) {
                adFeedbackTag5.setName("广告反馈");
            } else {
                adFeedbackTag5.setName("反馈内容问题");
            }
            adFeedbackTag5.setItemType(0);
            adFeedbackTag5.setIcon(Integer.valueOf(R.drawable.__res_0x7f0813a0));
            ((ArrayList) this.u).add(adFeedbackTag5);
            AwemeRawAd awemeRawAd6 = this.h;
            if (awemeRawAd6 != null && (adNewFeedbackTags = awemeRawAd6.getAdNewFeedbackTags()) != null) {
                int i = 0;
                for (AdFeedbackTag adFeedbackTag6 : adNewFeedbackTags) {
                    if (!adFeedbackTag6.isPositive()) {
                        i++;
                        adFeedbackTag6.setDisLikeReasonPosition(Integer.valueOf(i));
                        ((ArrayList) this.u).add(adFeedbackTag6);
                    } else {
                        ((ArrayList) this.f9900t).add(adFeedbackTag6);
                    }
                    if (adFeedbackTag6.getSubAdFeedbackTag() != null && (!r0.isEmpty()) && (subAdFeedbackTag = adFeedbackTag6.getSubAdFeedbackTag()) != null) {
                        Iterator<T> it = subAdFeedbackTag.iterator();
                        while (it.hasNext()) {
                            ((AdFeedbackTag) it.next()).setSelect(false);
                        }
                    }
                    adFeedbackTag6.setSelect(false);
                }
            }
            AwemeRawAd awemeRawAd7 = this.h;
            if (awemeRawAd7 != null && (awemeAdData = awemeRawAd7.adData) != null && (filterWordsType = awemeAdData.getFilterWordsType()) != null && filterWordsType.intValue() == 1 && (listLIZJ = AwemeRawAdDataSyncExtKt.LIZJ(this.h)) != null && (!listLIZJ.isEmpty())) {
                ((ArrayList) this.u).add(adFeedbackTag4);
                List<AdFeedbackTag> listLIZJ4 = AwemeRawAdDataSyncExtKt.LIZJ(this.h);
                if (listLIZJ4 != null) {
                    ((ArrayList) this.u).addAll(listLIZJ4);
                }
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            AdFeedbackTag adFeedbackTag7 = new AdFeedbackTag();
            adFeedbackTag7.setName(LJIJJLI().LIZIZ.LIZIZ().getString(R.string.__res_0x7f111a9d));
            arrayList2.add(adFeedbackTag7);
            this.f9900t = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            AdFeedbackTag adFeedbackTag8 = new AdFeedbackTag();
            adFeedbackTag8.setName(LJIJJLI().LIZIZ.LIZIZ().getString(R.string.__res_0x7f111a9c));
            arrayList3.add(adFeedbackTag8);
            this.u = arrayList3;
            AwemeRawAd awemeRawAd8 = this.h;
            if (awemeRawAd8 != null && (adFeedbackTags = awemeRawAd8.getAdFeedbackTags()) != null) {
                for (AdFeedbackTag adFeedbackTag9 : adFeedbackTags) {
                    if (adFeedbackTag9 != null) {
                        if (adFeedbackTag9.isPositive()) {
                            ((ArrayList) this.f9900t).add(adFeedbackTag9);
                        } else {
                            ((ArrayList) this.u).add(adFeedbackTag9);
                        }
                    }
                }
            }
        }
        if (this.v) {
            LinearLayout reasonListParent = this.l;
            Intrinsics.checkNotNullExpressionValue(reasonListParent, "reasonListParent");
            this.s = new LPPHardAdFeedbackReasonUIManagerV2(reasonListParent, LJIJJLI());
        } else {
            this.r = new C21541519By(this.l, LJIJJLI());
        }
        LongPressPanelParams params = LJIL();
        AwemeRawAd awemeRawAd9 = this.h;
        HardAdFeedbackMobHelper hardAdFeedbackMobHelper = HardAdFeedbackMobHelper.LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle extras = params.getExtras();
        if (extras == null || (string = extras.getString("tag")) == null) {
            string = "draw_ad";
        }
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ(string, "othershow", awemeRawAd9, null, Boolean.FALSE, null);
        HardAdFeedbackMobHelper hardAdFeedbackMobHelper2 = HardAdFeedbackMobHelper.LIZ;
        String strLIZJ = params.LIZJ();
        hardAdFeedbackMobHelper2.getClass();
        c19818112ZcLIZIZ.LIZLLL(HardAdFeedbackMobHelper.LIZ(strLIZJ), "refer");
        Aweme aweme = params.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        c19818112ZcLIZIZ.LIZJ(uid, "author_id");
        c19818112ZcLIZIZ.LJIIIZ();
        if (this.k != null && (iAdViewTagServiceLIZJ = AdViewTagService.LIZJ()) != null) {
            iAdViewTagServiceLIZJ.LIZIZ(this.k, getAweme(), "feedback_panel", "long_press_card");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1090430eNC.LIZ(getAweme(), params.b)) {
            return 0;
        }
        return 8;
    }

    public final void LJJJJI(final C19C0 c19c0) {
        Runnable runnable = new Runnable() { // from class: X.19Bx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup viewGroup;
                int size;
                final int measuredHeight = this.a.k.getMeasuredHeight();
                int bottom = this.a.g.getBottom() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (this.a.LJJIZ()) {
                    float fLIZ = C292320BRb.LIZ(this.a.LJIJJLI().LIZIZ.LIZIZ(), (c19c0.LIZJ.size() * 52) + 72);
                    float f = bottom + fLIZ;
                    float f2 = measuredHeight;
                    if (f > f2) {
                        View view = this.a.k;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightRelativeLayout");
                        ((MaxHeightRelativeLayout) view).setMaxHeight((int) f);
                        final float f3 = f - f2;
                        final LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule = this.a;
                        Animation animation = new Animation() { // from class: X.19C2
                            @Override // android.view.animation.Animation
                            public final void applyTransformation(float f4, Transformation transformation) {
                                longPressPanelHardAdFeedbackModule.k.getLayoutParams().height = measuredHeight + ((int) (f3 * f4));
                                ((MeasureOnceRelativeLayout2) longPressPanelHardAdFeedbackModule.k).requestLayout();
                            }
                        };
                        animation.setDuration(300L);
                        this.a.k.startAnimation(animation);
                    }
                    if (((ArrayList) this.a.f9900t).size() > ((ArrayList) this.a.u).size()) {
                        size = ((ArrayList) this.a.f9900t).size();
                    } else {
                        size = ((ArrayList) this.a.u).size();
                    }
                    float fLIZ2 = C292320BRb.LIZ(this.a.LJIJJLI().LIZIZ.LIZIZ(), (size * 52) + 72);
                    if (fLIZ > fLIZ2) {
                        c19c0.LIZ = (int) fLIZ;
                    } else {
                        c19c0.LIZ = (int) fLIZ2;
                    }
                    c19c0.LIZIZ = bottom;
                } else {
                    C19C0 c19c02 = c19c0;
                    c19c02.LIZ = measuredHeight - bottom;
                    c19c02.LIZIZ = bottom;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("totalHeight ");
                    sb.append(measuredHeight);
                    sb.append(" topMargin ");
                    sb.append(bottom);
                    ALog.i("HardAdHeightMsg", StringBuilderCache.release(sb));
                }
                C21541519By c21541519By = this.a.r;
                if (c21541519By != null) {
                    C19C0 state = c19c0;
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (Intrinsics.areEqual(c21541519By.LIZJ, C19C5.LIZ) && (viewGroup = c21541519By.LIZ) != null) {
                        View view2 = c21541519By.LIZLLL;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
                            view2 = null;
                        }
                        if (viewGroup.indexOfChild(view2) == -1) {
                            ViewGroup viewGroup2 = c21541519By.LIZ;
                            View view3 = c21541519By.LIZLLL;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
                                view3 = null;
                            }
                            viewGroup2.addView(view3);
                        }
                    }
                    ViewGroup viewGroup3 = c21541519By.LIZ;
                    if (viewGroup3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(viewGroup3);
                        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.height = state.LIZ;
                            marginLayoutParams.topMargin = state.LIZIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
                        }
                    }
                    C1478305jm c1478305jm = c21541519By.LJ;
                    if (c1478305jm != null) {
                        List<AdFeedbackTag> list = state.LIZJ;
                        Function1<AdFeedbackTag, Unit> function1 = state.LIZLLL;
                        Intrinsics.checkNotNullParameter(list, "list");
                        c1478305jm.b = list;
                        c1478305jm.c = -1;
                        c1478305jm.a = function1;
                        c1478305jm.notifyDataSetChanged();
                    }
                    c21541519By.LJFF = state.LJFF;
                    c21541519By.LJI = state.LJ;
                    c21541519By.LIZIZ.LIZIZ.LIZ(c21541519By.LJII);
                    c21541519By.LIZJ = state;
                }
                LPPHardAdFeedbackReasonUIManagerV2 lPPHardAdFeedbackReasonUIManagerV2 = this.a.s;
                if (lPPHardAdFeedbackReasonUIManagerV2 != null) {
                    lPPHardAdFeedbackReasonUIManagerV2.LIZJ(c19c0);
                }
            }
        };
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.j) != 0) {
            this.j.scrollTo(0, 0);
            TimonTransmit.android_view_View_post(this.j, runnable);
        } else {
            runnable.run();
        }
        this.j.setEnableTouchEvent(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.khx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS81S0100000_44(this, 21));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.kh0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS81S0100000_44(this, 22));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.khy);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.kh1);
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZ()) {
            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                View view = this.n;
                longPressPanelUtils.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils, view, null, null, Integer.valueOf(LongPressPanelUtils.LJII()), 6);
                LongPressPanelUtils.LJIJ(longPressPanelUtils, this.p, null, null, Integer.valueOf(LongPressPanelUtils.LJII()), 6);
                View view2 = this.o;
                Lazy lazy = LongPressPanelUtils.LJIJ;
                LongPressPanelUtils.LJIJ(longPressPanelUtils, view2, Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils, this.q, Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
            } else {
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                View view3 = this.n;
                longPressPanelUtils2.getClass();
                Lazy lazy2 = LongPressPanelUtils.LJJII;
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, view3, null, null, Integer.valueOf(((Number) lazy2.getValue()).intValue()), 6);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, this.p, null, null, Integer.valueOf(((Number) lazy2.getValue()).intValue()), 6);
                View view4 = this.o;
                Lazy lazy3 = LongPressPanelUtils.LJIIZILJ;
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, view4, Integer.valueOf(((Number) lazy3.getValue()).intValue()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, this.q, Integer.valueOf(((Number) lazy3.getValue()).intValue()), null, null, 12);
            }
            LongPressPanelUtils longPressPanelUtils3 = LongPressPanelUtils.LIZ;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.khz);
            longPressPanelUtils3.getClass();
            LongPressPanelUtils.LJIILLIIL(textView, null);
            LongPressPanelUtils.LJIILLIIL((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.kh2), null);
        }
        return this.g;
    }

    public final void LJJIL(Aweme aweme, String str, String str2) {
        if (CommonAdUtilsKt.LJIIJJI(LJIL().getAweme())) {
            AnonymousClass1454.LIZIZ.LJII(LJIJJLI().LIZIZ.LIZIZ(), aweme);
            return;
        }
        Aweme aweme2 = LJIL().getAweme();
        if (aweme2 != null && aweme2.isSeriesContinueAdAweme()) {
            EventBusWrapper.post(new Object() { // from class: X.0uAk
            });
        } else {
            EventBusWrapper.post(new DeleteAwemeEvent(aweme, str, str2));
        }
    }

    public final void LJJJIL(List list, final boolean z2, boolean z3) throws JSONException {
        String str;
        String name;
        AdFeedbackTag adFeedbackTag;
        Task.callInBackground(new ACallableS16S0210000_44(this, list, z2, 1)).continueWith(new Continuation() { // from class: X.0hsB
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task != null && !TextUtils.isEmpty((CharSequence) task.getResult())) {
                    Aweme aweme = this.a.getAweme();
                    if (aweme != null) {
                        aweme.hasSubmitAdFeedback = true;
                    }
                    if (!z2) {
                        LongPressPanelHardAdFeedbackModule longPressPanelHardAdFeedbackModule = this.a;
                        longPressPanelHardAdFeedbackModule.LJJIL(longPressPanelHardAdFeedbackModule.getAweme(), this.a.LJIL().b, "hardad-feedback.submit");
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        if (z3) {
            if (z2) {
                str = "feelgood";
            } else {
                str = "dislike";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("tag", "draw_ad");
            eventMapBuilder.appendParam("refer", "long_press_card");
            JSONObject jSONObject = new JSONObject();
            if (list == null || (adFeedbackTag = (AdFeedbackTag) CollectionsKt___CollectionsKt.first(list)) == null || (name = adFeedbackTag.getName()) == null) {
                name = "";
            }
            jSONObject.put("interact_reason_name", name);
            eventMapBuilder.appendParam("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule", "requestAdFeedback", "(ZLjava/util/List;Z)V", "0");
        }
    }

    public LongPressPanelHardAdFeedbackModule(ViewGroup root, AwemeRawAd awemeRawAd, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.h = awemeRawAd;
        this.b = pUIManager;
        this.d = params;
        View view = pUIManager.LIZIZ.LIZ;
        this.i = view;
        this.j = (DampReboundNestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p3b);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p28);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p2__res_0x7f0a6aa6);
        this.f9899m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p3s);
        this.f9900t = new ArrayList();
        this.u = new ArrayList();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(params, 317));
        this.y = LPPPanelSpace.PRIORITY_HARD_AD_FEEDBACK;
    }
}
