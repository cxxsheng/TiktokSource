package com.ss.android.ugc.aweme.collect.component;

import X.C015N;
import X.C0XNL;
import X.C1002310c54;
import X.C1008170cEW;
import X.C163C;
import X.C207521162i;
import X.C207527162o;
import X.C207528162p;
import X.C929003dN;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.PoiCollectLargeFontModeUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectCardNew;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class DitoPoiCollectCardNew extends BaseDitoView<C929003dN> {
    public AnimatorSet A;
    public WeakReference<View> B;
    public final Map<String, Boolean> C;
    public final Lazy D;
    public Map<Integer, View> v;
    public boolean w;
    public boolean x;
    public int y;
    public AnimatorSet z;

    /* JADX WARN: Removed duplicated region for block: B:114:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x052d  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.collect.component.DitoPoiCollectCardNew.LJJJJI():void");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        LJJJLIIL();
    }

    private final String getTabName() {
        return (String) this.D.getValue();
    }

    private final String getEnterMethod() {
        C207527162o c207527162oLIZJ;
        C929003dN model = getModel();
        if (model != null && (c207527162oLIZJ = model.LIZJ()) != null && c207527162oLIZJ.LIZJ() == 4) {
            return "click_like_video_label";
        }
        return "click_poi_list";
    }

    public final void LJJJLIIL() {
        View view;
        AnimatorSet animatorSet = this.z;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.A;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        WeakReference<View> weakReference = this.B;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        SimplePoiInfoStruct simplePoiInfoStructLJI;
        C207527162o c207527162oLIZJ;
        C207527162o c207527162oLIZJ2;
        Map<String, Object> params = getParams();
        int position = getPosition();
        DitoViewModel ditoViewModel = getDitoViewModel();
        C929003dN model = getModel();
        Map<String, String> mapLJ = null;
        if (model != null && (c207527162oLIZJ2 = model.LIZJ()) != null) {
            simplePoiInfoStructLJI = c207527162oLIZJ2.LJI();
        } else {
            simplePoiInfoStructLJI = null;
        }
        Map<String, String> mapBuilder = C207521162i.LJ(position, ditoViewModel, simplePoiInfoStructLJI, getTabName(), new ALambdaS926S0100000_42(this, 157)).builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C929003dN model2 = getModel();
        if (model2 != null && (c207527162oLIZJ = model2.LIZJ()) != null) {
            mapLJ = c207527162oLIZJ.LJ();
        }
        C207528162p.LIZ(mapBuilder, mapLJ);
        params.put("component_mob_map", mapBuilder);
        super.onResume();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        C207527162o c207527162o;
        String strLJJIZ;
        boolean zBooleanValue;
        int i;
        super.LJJIL();
        BaseDitoModel model = getModel();
        if (model != null && (c207527162o = (C207527162o) model.LIZJ()) != null) {
            if (!c207527162o.LJIIJJI()) {
                LJJJLIIL();
                return;
            }
            SimplePoiInfoStruct simplePoiInfoStructLJI = c207527162o.LJI();
            if (simplePoiInfoStructLJI == null || (strLJJIZ = simplePoiInfoStructLJI.getPoiId()) == null) {
                strLJJIZ = LJJIZ();
            }
            Boolean bool = (Boolean) ((LinkedHashMap) this.C).get(strLJJIZ);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showHighlight tag ");
            sb.append(strLJJIZ);
            sb.append(" hasShow ");
            sb.append(((LinkedHashMap) this.C).get(strLJJIZ));
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            if (zBooleanValue) {
                return;
            }
            this.C.put(strLJJIZ, Boolean.TRUE);
            if (this.w) {
                Context context = getContext();
                if (TiktokSkinHelper.isNightMode()) {
                    i = R.color.__res_0x7f060080;
                } else {
                    i = R.color.__res_0x7f0615b8;
                }
                Drawable colorDrawable = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                final Drawable background = getBackground();
                setBackground(colorDrawable);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(ObjectAnimator.ofInt(colorDrawable, "alpha", 255, 0));
                animatorSet.setDuration(500L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03dV
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        this.a.setBackground(background);
                    }
                });
                this.A = animatorSet;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(ObjectAnimator.ofInt(colorDrawable, "alpha", 0, 255));
                animatorSet2.setDuration(500L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0lHp
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        final DitoPoiCollectCardNew ditoPoiCollectCardNew = this.a;
                        TimonTransmit.android_view_View_postDelayed(ditoPoiCollectCardNew, new Runnable() { // from class: X.0lHo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnimatorSet animatorSet3 = ditoPoiCollectCardNew.A;
                                if (animatorSet3 != null) {
                                    animatorSet3.start();
                                }
                            }
                        }, 2000L);
                    }
                });
                this.z = animatorSet2;
                animatorSet2.start();
                return;
            }
            if (!c207527162o.LJIIJJI()) {
                return;
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context2, null, 6, 0);
            roundFrameLayout.setBackgroundColor(0);
            roundFrameLayout.LJIJJ(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Float.valueOf(1.0f));
            roundFrameLayout.setRadius(this.y);
            this.B = new WeakReference<>(roundFrameLayout);
            addView(roundFrameLayout);
            if (TiktokSkinHelper.isNightMode()) {
                roundFrameLayout.setAlpha(0.3f);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.play(ObjectAnimator.ofFloat(roundFrameLayout, "alpha", 1.0f, 0.0f));
            animatorSet3.setDuration(500L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0lHl
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, roundFrameLayout);
                }
            });
            this.A = animatorSet3;
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.play(ObjectAnimator.ofFloat(roundFrameLayout, "alpha", 0.0f, 1.0f));
            animatorSet4.setDuration(500L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0lHm
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    final DitoPoiCollectCardNew ditoPoiCollectCardNew = this.a;
                    TimonTransmit.android_view_View_postDelayed(ditoPoiCollectCardNew, new Runnable() { // from class: X.0lHn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnimatorSet animatorSet5 = ditoPoiCollectCardNew.A;
                            if (animatorSet5 != null) {
                                animatorSet5.start();
                            }
                        }
                    }, 2000L);
                }
            });
            this.z = animatorSet4;
            animatorSet4.start();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout
    public void setRadius(int i) {
        super.setRadius(i);
        this.y = i;
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.dit35", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectCardNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int LJJJLL(boolean z) {
        int i;
        int i2;
        int i3;
        if (z) {
            i = 25;
        } else {
            i = 38;
        }
        if (!this.w && !PoiCollectLargeFontModeUtil.LIZ()) {
            return DimensUtilKt.LIZ(Integer.valueOf(i));
        }
        if (this.w && !C015N.LIZ()) {
            return DimensUtilKt.LIZ(Integer.valueOf(i));
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (this.w) {
            i2 = 4;
        } else {
            i2 = 6;
        }
        int iLIZ = iRoundToInt + DimensUtilKt.LIZ(Integer.valueOf(i2));
        if (z) {
            i3 = 0;
        } else {
            i3 = 13;
        }
        return iLIZ + DimensUtilKt.LIZ(Integer.valueOf(i3));
    }

    public final void LJJJLZIJ(Function1<? super EventMapBuilder, Unit> function1) {
        C207527162o c207527162oLIZJ;
        SimplePoiInfoStruct simplePoiInfoStructLJI;
        Map<String, String> mapLJ;
        C207527162o c207527162oLIZJ2;
        C929003dN model = getModel();
        if (model != null && (c207527162oLIZJ = model.LIZJ()) != null && (simplePoiInfoStructLJI = c207527162oLIZJ.LJI()) != null) {
            EventMapBuilder eventMapBuilderLJ = C207521162i.LJ(getPosition(), getDitoViewModel(), simplePoiInfoStructLJI, getTabName(), new ALambdaS926S0100000_42(this, 157), function1);
            C207521162i.LIZIZ(eventMapBuilderLJ, getDitoViewModel());
            C207521162i.LIZ(eventMapBuilderLJ, getDitoViewModel());
            Map<String, String> mapBuilder = eventMapBuilderLJ.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C929003dN model2 = getModel();
            if (model2 != null && (c207527162oLIZJ2 = model2.LIZJ()) != null) {
                mapLJ = c207527162oLIZJ2.LJ();
            } else {
                mapLJ = null;
            }
            C207528162p.LIZ(mapBuilder, mapLJ);
            C1002310c54.LIZJ("click_personal_collection", mapBuilder);
        }
    }

    public final void LJJJZ(String str) {
        C207527162o c207527162oLIZJ;
        SimplePoiInfoStruct simplePoiInfoStructLJI;
        String openUrl;
        String openUrl2;
        Object obj;
        Map<String, String> mapLJ;
        C207527162o c207527162oLIZJ2;
        C207527162o c207527162oLIZJ3;
        DitoNode ditoNode;
        Map<String, Object> btmParams;
        PoiSchema ditoSchema;
        C929003dN model = getModel();
        if (model != null && (c207527162oLIZJ = model.LIZJ()) != null && (simplePoiInfoStructLJI = c207527162oLIZJ.LJI()) != null) {
            PoiSchema ditoSchema2 = simplePoiInfoStructLJI.getDitoSchema();
            Map<String, String> mapLJ2 = null;
            if (ditoSchema2 != null) {
                openUrl = ditoSchema2.getOpenUrl();
            } else {
                openUrl = null;
            }
            if (!TextUtils.isEmpty(openUrl) && (ditoSchema = simplePoiInfoStructLJI.getDitoSchema()) != null && ditoSchema.getType() == 1) {
                PoiSchema ditoSchema3 = simplePoiInfoStructLJI.getDitoSchema();
                if (ditoSchema3 != null) {
                    openUrl2 = ditoSchema3.getOpenUrl();
                } else {
                    openUrl2 = null;
                }
            } else {
                openUrl2 = "//poi/detail";
            }
            C929003dN model2 = getModel();
            if (model2 == null || (ditoNode = model2.LIZIZ.LIZ) == null || (btmParams = ditoNode.getBtmParams()) == null || (obj = btmParams.get("btm")) == null) {
                obj = "";
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), C1008170cEW.LIZ(this, openUrl2, obj.toString()));
            PoiBundle poiBundle = new PoiBundle();
            poiBundle.poiId = simplePoiInfoStructLJI.getPoiId();
            poiBundle.poiBackendTypeCode = simplePoiInfoStructLJI.getPoiBackendType();
            poiBundle.poiName = simplePoiInfoStructLJI.getPoiName();
            poiBundle.from = C163C.LIZJ(getDitoViewModel());
            poiBundle.enterMethod = getEnterMethod();
            poiBundle.filterOption = C207521162i.LJFF(getDitoViewModel());
            poiBundle.sortOption = C207521162i.LJIIIIZZ(getDitoViewModel());
            poiBundle.collectRank = String.valueOf(getPosition());
            Pair<String, String> pairLJII = C207521162i.LJII(getDitoViewModel());
            poiBundle.quickFilterTypeService = pairLJII.getFirst();
            poiBundle.quickFilterTypeClass = pairLJII.getSecond();
            C163C.LIZIZ(getDitoViewModel(), poiBundle);
            poiBundle.tabName = getTabName();
            poiBundle.rankIndex = String.valueOf(getPosition());
            poiBundle.contentType = "poi";
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObject = new JSONObject();
            C929003dN model3 = getModel();
            if (model3 != null && (c207527162oLIZJ3 = model3.LIZJ()) != null) {
                mapLJ = c207527162oLIZJ3.LJ();
            } else {
                mapLJ = null;
            }
            C207528162p.LIZ(map, mapLJ);
            DitoViewModel ditoViewModel = getDitoViewModel();
            jSONObject.put("poi_list_scene", "personal_favourite_page");
            C163C.LIZ(jSONObject, ditoViewModel);
            if (!TextUtils.isEmpty(ditoViewModel.y.get("life_homepage_fresh_type"))) {
                map.put("life_homepage_fresh_type", ditoViewModel.y.get("life_homepage_fresh_type"));
                try {
                    jSONObject.put("life_homepage_fresh_type", ditoViewModel.y.get("life_homepage_fresh_type"));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.dit35", "aphomfre2mpar", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            map.put("tab_city", ditoViewModel.y.get("tab_city"));
            String str2 = getDitoViewModel().y.get("life_track_params");
            if (str2 != null) {
                C163C.LJIILIIL(str2, map);
            }
            C929003dN model4 = getModel();
            if (model4 != null && (c207527162oLIZJ2 = model4.LIZJ()) != null) {
                mapLJ2 = c207527162oLIZJ2.LJ();
            }
            C207528162p.LIZIZ(mapLJ2, jSONObject);
            map.put("tab_name", getTabName());
            map.put("content_type", "poi");
            map.put("click_area", str);
            if (jSONObject.length() > 0) {
                map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            poiBundle.extraSessionParams = map;
            smartRouteBuildRoute.withParam("poi_bundle", poiBundle);
            smartRouteBuildRoute.open();
            LJJJLZIJ(new ALambdaS167S1100000_42(str, this, 4));
        }
    }

    public final void LJJL(int i, Paint paint) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, i, z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoPoiCollectCardNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.C = new LinkedHashMap();
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, NitaOptAB.OPEN_ALL));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, X.InterfaceC1910530zhw
    public final void setRadius(int i, int i2, int i3, int i4) {
        super.setRadius(i, i2, i3, i4);
        this.y = i;
    }
}
