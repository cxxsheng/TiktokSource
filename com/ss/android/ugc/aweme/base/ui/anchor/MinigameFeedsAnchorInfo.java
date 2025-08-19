package com.ss.android.ugc.aweme.base.ui.anchor;

import X.AnonymousClass1980;
import X.C1075300dyn;
import X.C12EV;
import X.C19818112Zc;
import X.C19KS;
import X.C1IUN;
import X.C21629519e6;
import X.C788130Up6;
import X.C941070aUI;
import X.InterfaceC1678570tfo;
import X.InterfaceC1682730tmW;
import X.InterfaceC878110YQc;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AdMiniGameFeedsAnchorAB;
import com.ss.android.ugc.aweme.experiment.MiniGameFeedsAnchorAB;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorMob$Utils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class MinigameFeedsAnchorInfo extends BaseAnimateAnchor {
    public final Activity F;
    public final String G;
    public final VideoItemParams H;
    public C19KS I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f8673J;
    public final DuxTextView K;
    public final DuxTextView L;
    public final View M;
    public final View N;

    /* renamed from: O, reason: collision with root package name */
    public final RemoteImageView f8674O;
    public long P;
    public C1075300dyn Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public String V;
    public List<String> W;

    /* renamed from: X, reason: collision with root package name */
    public String f8675X;

    public final String LJJIIZ() {
        if (Intrinsics.areEqual(UGFileUtilsKt.getContext().getString(R.string.__res_0x7f115876), this.f8675X)) {
            return "2";
        }
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor
    public final void LJJIII() {
        EventMapBuilder eventMapBuilderLJJIIZI = LJJIIZI();
        eventMapBuilderLJJIIZI.appendParam("is_friend_info_show", ProfileManager.VERSION);
        eventMapBuilderLJJIIZI.appendParam("friend_info_show_time", this.S);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_friend_info_show_result", eventMapBuilderLJJIIZI.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "mobAnchorChangeRealImpl", "()V", "0");
        this.T = true;
    }

    public final Map<String, String> LJJIJIIJI() {
        C1IUN c1iun = C1IUN.LIZJ;
        InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = c1iun.LLZZJLIL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strE = c1iun.E();
        if (strE != null) {
            linkedHashMap.put("search_keyword", strE);
        }
        JSONObject jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(this.F, this.l);
        if (jSONObjectLIZLLL == null) {
            return linkedHashMap;
        }
        linkedHashMap.put("search_id", jSONObjectLIZLLL.optString("search_id", ""));
        linkedHashMap.put("search_result_id", jSONObjectLIZLLL.optString("search_result_id", ""));
        return linkedHashMap;
    }

    public final int LJJIJLIJ() {
        Fragment fragment;
        VideoItemParams videoItemParams = this.H;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1678570tfo.class, fragment);
            if (interfaceC1682730tmW != null && interfaceC1682730tmW.q11(this.l) == 0) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        super.LJ();
        if (this.f8673J) {
            this.f8673J = false;
            LJJIJIL("play_time_limit", false);
        }
        if (this.U) {
            LJJIJL();
        }
        this.U = false;
        C1075300dyn c1075300dyn = this.Q;
        if (c1075300dyn != null) {
            c1075300dyn.LIZ(TuplesKt.to(this.f8675X, null), "anchor_break", "anchor_break", "feed_anchor_ad", this.P, null);
        }
        C1075300dyn c1075300dyn2 = this.Q;
        if (c1075300dyn2 != null) {
            c1075300dyn2.LJFF = 0L;
        }
        this.P = 0L;
        RemoteImageView remoteImageView = this.c;
        Intrinsics.checkNotNull(remoteImageView, "null cannot be cast to non-null type android.widget.ImageView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, null);
        DuxTextView duxTextView = this.L;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, null);
        }
    }

    public final boolean LJJIIJZLJL() {
        String strCurrentShowTab;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        Aweme aweme;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentShowTab2 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab2 = topTabAbility.currentShowTab();
            }
            if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_follow") && (qUIModuleBusinessScene = this.v) != QUIModuleBusinessScene.COMMENT && qUIModuleBusinessScene != QUIModuleBusinessScene.FOLLOW_NEW_FEED && !this.R && ((aweme = this.l) == null || !aweme.isAd() || !AdMiniGameFeedsAnchorAB.LIZJ())) {
                return false;
            }
        }
        return true;
    }

    public final String LJJIJ() {
        String name;
        AnchorInfo anchorInfo;
        String extra;
        MicroAppInfo microAppInfo;
        Aweme aweme = this.l;
        if (aweme != null && (microAppInfo = aweme.getMicroAppInfo()) != null) {
            name = microAppInfo.getName();
        } else {
            name = null;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                String strOptString = new JSONObject(extra).optString("original_name");
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.min28", "gori1na", "org/json/JSONException", ProfileManager.VERSION);
                return name;
            }
        }
        return name;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String str;
        String strLJ;
        String strLIZJ;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        C941070aUI.LIZLLL(this.F, this.l, this.G);
        EventMapBuilder eventMapBuilderLJJIIZI = LJJIIZI();
        if (this.R) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLJJIIZI.appendParam("is_friend_info", str);
        eventMapBuilderLJJIIZI.appendParam("is_outer", LJJIJLIJ());
        C19KS c19ks = this.I;
        if (c19ks != null) {
            strLJ = c19ks.LJ();
        } else {
            strLJ = null;
        }
        eventMapBuilderLJJIIZI.appendParam("user_type", strLJ);
        C19KS c19ks2 = this.I;
        if (c19ks2 != null) {
            strLIZJ = c19ks2.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderLJJIIZI.appendParam("is_double_info", strLIZJ);
        eventMapBuilderLJJIIZI.appendParam("double_info_type", LJJIIZ());
        eventMapBuilderLJJIIZI.appendParam("info_content", this.f8675X);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderLJJIIZI.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "reportMpShow", "()V", "0");
        Aweme aweme = this.l;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getStock_type() == 1) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ2, "othershow", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
        C1075300dyn c1075300dyn = this.Q;
        if (c1075300dyn != null) {
            c1075300dyn.LIZ(TuplesKt.to(this.f8675X, null), "anchor_entrance_show", "anchor_ad_entrance_show", "feed_anchor_ad", this.P, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        final boolean z;
        int iLIZ;
        FrameLayout.LayoutParams layoutParams;
        Video video;
        RemoteImageView remoteImageView;
        int iIntValue;
        List<ImageUrlStruct> list;
        Integer numValueOf;
        super.LIZLLL();
        this.P = SystemClock.elapsedRealtime();
        ViewParent viewParent = this.a;
        if (viewParent instanceof View.OnClickListener) {
            RemoteImageView remoteImageView2 = this.c;
            Intrinsics.checkNotNull(remoteImageView2, "null cannot be cast to non-null type android.widget.ImageView");
            View.OnClickListener onClickListener = (View.OnClickListener) viewParent;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, onClickListener);
            DuxTextView duxTextView = this.L;
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, onClickListener);
            }
        }
        boolean z2 = true;
        if (MiniGameFeedsAnchorAB.LIZLLL() != 5 && MiniGameFeedsAnchorAB.LIZLLL() != 6) {
            if (this.j.getVisibility() != 0) {
                z2 = false;
            }
            LJJIJIL(this.V, z2);
            return;
        }
        Aweme aweme = this.l;
        final List<String> list2 = this.W;
        C19KS c19ks = this.I;
        final String strLIZLLL = null;
        if (c19ks != null) {
            strLIZLLL = c19ks.LIZLLL();
        }
        if (LJJIIJZLJL() || TextUtils.isEmpty(this.f8675X)) {
            return;
        }
        final boolean zLIZIZ = MiniGameFeedsAnchorAB.LIZIZ();
        if (MiniGameFeedsAnchorAB.LIZJ() && !TextUtils.isEmpty(strLIZLLL)) {
            z = true;
        } else {
            z = false;
        }
        if (aweme != null && aweme.isAd()) {
            iLIZ = AdMiniGameFeedsAnchorAB.LIZ();
        } else {
            iLIZ = MiniGameFeedsAnchorAB.LIZ();
        }
        long j = iLIZ * 1000;
        if (j > 0) {
            if (aweme == null || (video = aweme.getVideo()) == null) {
                return;
            }
            long duration = video.getDuration();
            if (C21629519e6.LJJJIL(aweme)) {
                PhotosService photosService = PhotosService.LIZIZ;
                long jLJIIJ = photosService.LJIIJ(this.l) + photosService.getSlidesPhotoScrollAnimationDuration(this.l, 700L);
                Aweme aweme2 = this.l;
                if (aweme2 != null && (list = aweme2.images) != null && (numValueOf = Integer.valueOf(list.size())) != null && numValueOf.intValue() != 0) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 1;
                }
                duration = iIntValue * jLJIIJ;
            }
            if (duration < j) {
                j = duration;
            }
            this.f8673J = true;
            if (z && (remoteImageView = this.f8674O) != null) {
                FrescoHelper.bindImage(remoteImageView, strLIZLLL);
            }
            LJIL().setHeartBeat(500L);
            registerTask(duration, new Runnable(list2, zLIZIZ, z, strLIZLLL) { // from class: X.0O9K
                public CallbackRunnable _d_p;
                public final /* synthetic */ List<String> b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ boolean d;

                @Override // java.lang.Runnable
                public final void run() {
                    final MinigameFeedsAnchorInfo minigameFeedsAnchorInfo = this.a;
                    minigameFeedsAnchorInfo.U = true;
                    final boolean z3 = this.c;
                    final boolean z4 = this.d;
                    minigameFeedsAnchorInfo.getClass();
                    if (z3 || z4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(minigameFeedsAnchorInfo.a, R.id.t5__res_0x7f0a8427).setBackgroundResource(R.drawable.__res_0x7f08473a);
                    }
                    DuxTextView duxTextView2 = minigameFeedsAnchorInfo.L;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(minigameFeedsAnchorInfo.f8675X);
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 17.0f);
                    valueAnimatorOfFloat.setDuration(350L);
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O9J
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            LinearLayout.LayoutParams layoutParams2;
                            FrameLayout.LayoutParams layoutParams3;
                            LinearLayout.LayoutParams layoutParams4;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                            if (z4) {
                                float f = (fFloatValue * 350.0f) / 150.0f;
                                float f2 = 1.0f;
                                if (f > 1.0f) {
                                    f = 1.0f;
                                }
                                minigameFeedsAnchorInfo.c.setAlpha(1 - f);
                                minigameFeedsAnchorInfo.c.requestLayout();
                                if (fFloatValue > 0.5714286f) {
                                    float f3 = ((fFloatValue - 0.5714286f) * 350.0f) / 150.0f;
                                    if (f3 < 1.0f) {
                                        f2 = f3;
                                    }
                                } else {
                                    f2 = 0.0f;
                                }
                                RemoteImageView remoteImageView3 = minigameFeedsAnchorInfo.f8674O;
                                if (remoteImageView3 != null) {
                                    remoteImageView3.setVisibility(0);
                                    remoteImageView3.setAlpha(f2);
                                    float f4 = 20 + (12 * fFloatValue);
                                    IMViewExtKt.LJIIIZ(remoteImageView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    IMViewExtKt.LIZIZ(remoteImageView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    remoteImageView3.requestLayout();
                                }
                            }
                            if (z3) {
                                MinigameFeedsAnchorInfo minigameFeedsAnchorInfo2 = minigameFeedsAnchorInfo;
                                View view = minigameFeedsAnchorInfo2.N;
                                if (view != null) {
                                    view.setVisibility(0);
                                    view.setAlpha(fFloatValue);
                                    ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                                    if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                                        layoutParams4.width = (int) UIUtils.sp2px(minigameFeedsAnchorInfo2.a.getContext(), 48.0f * fFloatValue);
                                    }
                                    view.requestLayout();
                                }
                                ViewGroup.LayoutParams layoutParams6 = minigameFeedsAnchorInfo.c.getLayoutParams();
                                if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams6) != null) {
                                    MinigameFeedsAnchorInfo minigameFeedsAnchorInfo3 = minigameFeedsAnchorInfo;
                                    layoutParams3.gravity = 16;
                                    layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(minigameFeedsAnchorInfo3.c, layoutParams3);
                                }
                            }
                            MinigameFeedsAnchorInfo minigameFeedsAnchorInfo4 = minigameFeedsAnchorInfo;
                            ViewGroup viewGroup = minigameFeedsAnchorInfo4.j;
                            if (viewGroup != null) {
                                if (viewGroup.getVisibility() != 0) {
                                    viewGroup.setVisibility(0);
                                }
                                ViewGroup.LayoutParams layoutParams7 = viewGroup.getLayoutParams();
                                Context context = minigameFeedsAnchorInfo4.a.getContext();
                                Object animatedValue2 = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                                layoutParams7.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                                viewGroup.setAlpha(fFloatValue);
                                ViewGroup.LayoutParams layoutParams8 = viewGroup.getLayoutParams();
                                if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams8) != null) {
                                    layoutParams2.setMargins(0, layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                                }
                                viewGroup.requestLayout();
                            }
                        }
                    });
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0O9L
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
                            MinigameFeedsAnchorInfo minigameFeedsAnchorInfo2 = minigameFeedsAnchorInfo;
                            minigameFeedsAnchorInfo2.f8673J = false;
                            minigameFeedsAnchorInfo2.LJJIJIL("", true);
                        }
                    });
                    valueAnimatorOfFloat.start();
                }
            }, Integer.valueOf((int) j), Boolean.FALSE);
            return;
        }
        if (z || zLIZIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427).setBackgroundResource(R.drawable.__res_0x7f08473a);
            if (z) {
                RemoteImageView remoteImageView3 = this.f8674O;
                if (remoteImageView3 != null) {
                    FrescoHelper.bindImage(remoteImageView3, strLIZLLL);
                }
                this.c.setVisibility(8);
                RemoteImageView remoteImageView4 = this.f8674O;
                if (remoteImageView4 != null) {
                    float f = 32;
                    IMViewExtKt.LJIIIZ(remoteImageView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    IMViewExtKt.LIZIZ(remoteImageView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    remoteImageView4.setVisibility(0);
                }
            }
            if (zLIZIZ) {
                View view = this.N;
                if (view != null) {
                    view.setVisibility(0);
                }
                ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.gravity = 16;
                    layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
                }
            }
        }
        DuxTextView duxTextView2 = this.L;
        if (duxTextView2 != null) {
            duxTextView2.setText(this.f8675X);
        }
        this.j.setVisibility(0);
        LJJIJIL("", true);
    }

    public final void LJJIJL() {
        LinearLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        FrameLayout.LayoutParams layoutParams4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427).setBackgroundResource(R.drawable.__res_0x7f0812dc);
        if (this.v == QUIModuleBusinessScene.FOLLOW_NEW_FEED) {
            ViewGroup.LayoutParams layoutParams5 = this.c.getLayoutParams();
            if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams4 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                layoutParams4.gravity = 16;
                layoutParams4.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams4);
            }
            ViewGroup.LayoutParams layoutParams6 = this.b.getLayoutParams();
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                float f = 0;
                layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams3);
            }
        } else {
            ViewGroup.LayoutParams layoutParams7 = this.c.getLayoutParams();
            if ((layoutParams7 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams7) != null) {
                layoutParams2.gravity = 48;
                layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams2);
            }
            ViewGroup.LayoutParams layoutParams8 = this.b.getLayoutParams();
            if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams8) != null) {
                float f2 = 6;
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
            }
        }
        this.c.setVisibility(0);
        this.c.setAlpha(1.0f);
        View view = this.N;
        if (view != null) {
            view.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.f8674O;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
            float f3 = 20;
            IMViewExtKt.LJIIIZ(remoteImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            IMViewExtKt.LIZIZ(remoteImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.icon_micro_game_comment);
        }
        this.j.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LJJIIZI() {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo.LJJIIZI():com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public final void LJJIJIIJIL(JSONObject jSONObject) {
        String strLIZ;
        AnchorInfo anchorInfo;
        String title;
        if (LJJIIJZLJL()) {
            return;
        }
        String strOptString = jSONObject.optString("app_name");
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (title = anchorInfo.getTitle()) != null && (!StringsKt__StringsKt.isBlank(title)) && !Intrinsics.areEqual(title, strOptString)) {
            this.f8675X = title;
        }
        switch (MiniGameFeedsAnchorAB.LIZLLL()) {
            case 1:
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.f.setText(strOptString);
                }
                DuxTextView duxTextView = this.K;
                if (duxTextView != null) {
                    duxTextView.setVisibility(8);
                    break;
                }
                break;
            case 2:
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.f.setText(strOptString);
                }
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.W, 0);
                if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                    DuxTextView duxTextView2 = this.K;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 183);
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    DuxTextView duxTextView3 = this.K;
                    if (duxTextView3 != null) {
                        duxTextView3.setText(strRelease);
                        break;
                    }
                }
                break;
            case 3:
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.d.setText(strOptString);
                }
                String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(this.W, 0);
                if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                    this.f.setText(str2);
                }
                DuxTextView duxTextView4 = this.K;
                if (duxTextView4 != null) {
                    duxTextView4.setVisibility(8);
                    break;
                }
                break;
            case 4:
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.d.setText(strOptString);
                }
                this.f.setText("点击即玩");
                DuxTextView duxTextView5 = this.K;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(8);
                    break;
                }
                break;
            case 5:
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.f.setText(strOptString);
                }
                DuxTextView duxTextView6 = this.K;
                if (duxTextView6 != null) {
                    duxTextView6.setVisibility(8);
                    break;
                }
                break;
            case 6:
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.f.setText(strOptString);
                }
                String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(this.W, 0);
                if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
                    DuxTextView duxTextView7 = this.K;
                    if (duxTextView7 != null) {
                        duxTextView7.setVisibility(0);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((char) 183);
                    sb2.append(str3);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    DuxTextView duxTextView8 = this.K;
                    if (duxTextView8 != null) {
                        duxTextView8.setText(strRelease2);
                        break;
                    }
                }
                break;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && aweme2.isAd()) {
            if (AdMiniGameFeedsAnchorAB.LIZIZ()) {
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    this.d.setText(strOptString);
                }
                this.f.setText("点击即玩");
            }
            C19KS c19ks = this.I;
            if (c19ks == null || (strLIZ = c19ks.LIZ()) == null || !(!StringsKt__StringsKt.isBlank(strLIZ))) {
                strLIZ = this.f8675X;
            }
            this.f8675X = strLIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String str;
        String str2;
        String strLJ;
        String strLIZJ;
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        C941070aUI.LIZJ(this.F, this.l, this.G);
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(this.l);
        EventMapBuilder eventMapBuilderLJJIIZI = LJJIIZI();
        boolean z = this.R;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderLJJIIZI.appendParam("is_friend_info", str);
        if (!this.T) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderLJJIIZI.appendParam("is_friend_info_show", str2);
        eventMapBuilderLJJIIZI.appendParam("is_outer", LJJIJLIJ());
        C19KS c19ks = this.I;
        String str4 = null;
        if (c19ks != null) {
            strLJ = c19ks.LJ();
        } else {
            strLJ = null;
        }
        eventMapBuilderLJJIIZI.appendParam("user_type", strLJ);
        C19KS c19ks2 = this.I;
        if (c19ks2 != null) {
            strLIZJ = c19ks2.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderLJJIIZI.appendParam("is_double_info", strLIZJ);
        if (this.j.getVisibility() != 0) {
            str3 = "0";
        }
        eventMapBuilderLJJIIZI.appendParam("is_double_info_show", str3);
        eventMapBuilderLJJIIZI.appendParam("double_info_type", LJJIIZ());
        eventMapBuilderLJJIIZI.appendParam("info_content", this.f8675X);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderLJJIIZI.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
        if (zLJJJJL) {
            AnonymousClass1980.LJJIIZ(this.F, this.l, "draw_ad", null);
        }
        Aweme aweme = this.l;
        if (aweme != null && aweme.isAd()) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "realtime_click", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
        C1075300dyn c1075300dyn = this.Q;
        if (c1075300dyn != null) {
            Pair<String, String> pair = TuplesKt.to(this.f8675X, null);
            long j = this.P;
            if (num != null) {
                if (num.intValue() == this.c.getId()) {
                    str4 = "icon";
                } else {
                    if (num.intValue() == this.f.getId()) {
                        str4 = MiPushMessage.KEY_TITLE;
                    } else {
                        DuxTextView duxTextView = this.L;
                        if (duxTextView != null) {
                            numValueOf = Integer.valueOf(duxTextView.getId());
                        } else {
                            numValueOf = null;
                        }
                        if (Intrinsics.areEqual(num, numValueOf)) {
                            str4 = "second_text";
                        }
                    }
                }
            }
            c1075300dyn.LIZ(pair, "anchor_entrance_click", "anchor_ad_entrance_click", "feed_anchor_ad", j, str4);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) throws JSONException {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        ExtraParams extraParamsBuild;
        String openUrl;
        String strValueOf;
        String strValueOf2;
        String str;
        String str2;
        String str3;
        String str4;
        String strLJ;
        String strLIZJ;
        String str5;
        String schema;
        String strValueOf3;
        String schema2;
        String creativeIdStr;
        Object obj;
        super.onClick(view);
        boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(this.l);
        boolean z2 = true;
        if (CommonAdDataBaseUtils.LJIIIZ(this.l) == 2) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme = this.l;
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        String miniGamePosition = MiniGameEventUtils.INSTANCE.getMiniGamePosition(this.l, "", this.G, "in_video_tag");
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            String str6 = "";
            if (zLJJJJL) {
                ExtraParams.Builder builder = new ExtraParams.Builder();
                builder.enterFrom("ad");
                builder.position(miniGamePosition);
                String aid = aweme2.getAid();
                if (aid == null) {
                    aid = "";
                }
                builder.groupId(aid);
                builder.scene(MicroConstants.Scene.AD);
                extraParamsBuild = builder.build();
            } else if (z) {
                ExtraParams.Builder builder2 = new ExtraParams.Builder();
                builder2.enterFrom("ad");
                builder2.position(miniGamePosition);
                String aid2 = aweme2.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                builder2.groupId(aid2);
                builder2.scene(MicroConstants.Scene.AD);
                extraParamsBuild = builder2.build();
            } else {
                ExtraParams.Builder builder3 = new ExtraParams.Builder();
                builder3.enterFrom(this.G);
                builder3.position(miniGamePosition);
                String aid3 = aweme2.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                builder3.groupId(aid3);
                builder3.scene(MicroConstants.Scene.FEED_DETAIL);
                extraParamsBuild = builder3.build();
            }
            AnchorInfo anchorInfo = aweme2.getAnchorInfo();
            if (anchorInfo != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                String strLIZIZ = C12EV.LIZIZ(aweme2, openUrl);
                AnchorMob$Utils.LIZ.getClass();
                SchemaInfo.Builder builder4 = new SchemaInfo.Builder(AnchorMob$Utils.LIZIZ(aweme2, strLIZIZ));
                if (awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getAdId() == null) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(awemeRawAdLIZIZ.getAdId());
                }
                builder4.bdpLogField("ad_id", strValueOf);
                if (awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getCreativeId() == null) {
                    strValueOf2 = "";
                } else {
                    strValueOf2 = String.valueOf(awemeRawAdLIZIZ.getCreativeId());
                }
                builder4.bdpLogField("cid", strValueOf2);
                String authorUid = aweme2.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                builder4.bdpLogField("author_id", authorUid);
                builder4.bdpLogField("is_outer", String.valueOf(LJJIJLIJ()));
                LinkedHashMap linkedHashMap = (LinkedHashMap) LJJIJIIJI();
                for (String str7 : linkedHashMap.keySet()) {
                    String str8 = (String) linkedHashMap.get(str7);
                    if (str8 == null) {
                        str8 = "";
                    }
                    builder4.bdpLogField(str7, str8);
                }
                String miniGameLaunchFrom = MiniGameEventUtils.INSTANCE.getMiniGameLaunchFrom(aweme2, this.G);
                String str9 = "ad_special";
                if (zLJJJJL) {
                    str = "ad_special";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                builder4.bdpLogField("entrance_form", str);
                if (!zLJJJJL && (str9 = this.G) == null) {
                    str9 = "";
                }
                builder4.bdpLogField("enter_from_merge", str9);
                if (!zLJJJJL) {
                    str2 = "in_video_tag";
                } else {
                    str2 = "ad_40001_dou+";
                }
                builder4.bdpLogField("enter_position", str2);
                int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme2);
                if (iLJIIIZ != 1) {
                    if (iLJIIIZ != 2) {
                        str3 = "natural";
                    } else {
                        str3 = "effective_ad";
                    }
                } else {
                    str3 = "dou_plus";
                }
                builder4.bdpLogField("is_ad_channel", str3);
                String requestId = aweme2.getRequestId();
                if (requestId == null) {
                    requestId = "";
                }
                builder4.bdpLogField("impr_id", requestId);
                if (awemeRawAdLIZIZ == null || !(!awemeRawAdLIZIZ.isHardAd())) {
                    z2 = false;
                }
                String str10 = "0";
                if (!z2) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                builder4.bdpLogField("is_soft_ad", str4);
                C19KS c19ks = this.I;
                if (c19ks == null || (strLJ = c19ks.LJ()) == null) {
                    strLJ = "";
                }
                builder4.bdpLogField("user_type", strLJ);
                C19KS c19ks2 = this.I;
                if (c19ks2 == null || (strLIZJ = c19ks2.LIZJ()) == null) {
                    strLIZJ = "";
                }
                builder4.bdpLogField("is_double_info", strLIZJ);
                if (this.j.getVisibility() != 0) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                builder4.bdpLogField("is_double_info_show", str5);
                builder4.bdpLogField("double_info_type", LJJIIZ());
                builder4.bdpLogField("info_content", this.f8675X);
                builder4.bdpLogField("launch_from", miniGameLaunchFrom);
                builder4.customField("launch_from", miniGameLaunchFrom);
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    if (!this.R) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    jSONObject2.put("is_friend_info", obj);
                    if (this.T) {
                        str10 = ProfileManager.VERSION;
                    }
                    jSONObject2.put("is_friend_info_show", str10);
                    jSONObject.put("event_extra", jSONObject2);
                    builder4.customField(MiPushMessage.KEY_EXTRA, jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.min28", "ocl", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                String strLJJIJ = LJJIJ();
                if (strLJJIJ == null) {
                    strLJJIJ = "";
                }
                builder4.bdpLogField("mp_name", strLJJIJ);
                AnchorInfo anchorInfo2 = aweme2.getAnchorInfo();
                Intrinsics.checkNotNull(anchorInfo2);
                String titleTag = anchorInfo2.getTitleTag();
                if (titleTag == null) {
                    titleTag = "";
                }
                builder4.bdpLogField("transform_mp_name", titleTag);
                SchemaInfo schemaInfoBuild = builder4.build();
                if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
                    schema = "";
                }
                try {
                    Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_cooperation_partner_center_ad_id_config", Boolean.TRUE);
                    Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
                    if (((Boolean) liveSettingValue).booleanValue()) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
                        if (schemaInfo != null && Intrinsics.areEqual(schemaInfo.getAppId(), "ttacffda4233d51d45")) {
                            Aweme aweme3 = this.l;
                            if (aweme3 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || awemeRawAdLIZIZ2.getAdId() == null) {
                                strValueOf3 = "";
                            } else {
                                strValueOf3 = String.valueOf(awemeRawAdLIZIZ2.getAdId());
                            }
                            linkedHashMap2.put("ad_plan_id", strValueOf3);
                            linkedHashMap2.put("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.l));
                            if (awemeRawAdLIZIZ2 != null && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
                                str6 = creativeIdStr;
                            }
                            linkedHashMap2.put("ad_value", str6);
                            Map<String, String> startPageQuery = schemaInfo.getStartPageQuery();
                            if (startPageQuery != null) {
                                linkedHashMap2.putAll(startPageQuery);
                            }
                            SchemaInfo.Builder builder5 = new SchemaInfo.Builder(schema);
                            String startPagePath = schemaInfo.getStartPagePath();
                            if (startPagePath != null) {
                                builder5.startPageAndQuery(startPagePath, linkedHashMap2);
                            }
                            SchemaInfo schemaInfoBuild2 = builder5.build();
                            if (schemaInfoBuild2 != null && (schema2 = schemaInfoBuild2.toSchema()) != null) {
                                schema = schema2;
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.an.min28", "gapro6adidsw", "java/lang/Exception", ProfileManager.VERSION);
                }
                service.openMiniApp(this.F, schema, extraParamsBuild);
            }
        }
    }

    public final void LJJIJIL(String str, boolean z) {
        String strLJ;
        String strLIZJ;
        String str2;
        if (this.f8673J) {
            return;
        }
        EventMapBuilder eventMapBuilderLJJIIZI = LJJIIZI();
        C19KS c19ks = this.I;
        if (c19ks != null) {
            strLJ = c19ks.LJ();
        } else {
            strLJ = null;
        }
        eventMapBuilderLJJIIZI.appendParam("user_type", strLJ);
        C19KS c19ks2 = this.I;
        if (c19ks2 != null) {
            strLIZJ = c19ks2.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderLJJIIZI.appendParam("is_double_info", strLIZJ);
        if (this.j.getVisibility() == 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderLJJIIZI.appendParam("is_double_info_show", str2);
        eventMapBuilderLJJIIZI.appendParam("double_info_type", LJJIIZ());
        eventMapBuilderLJJIIZI.appendParam("info_content", this.f8675X);
        if (!z) {
            eventMapBuilderLJJIIZI.appendParam("fail_reason", str);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_double_info_show_result", eventMapBuilderLJJIIZI.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MinigameFeedsAnchorInfo", "reportDoubleInfoShowResult", "(ZLjava/lang/String;)V", "0");
        C1075300dyn c1075300dyn = this.Q;
        if (c1075300dyn == null) {
            return;
        }
        c1075300dyn.LIZ(TuplesKt.to(this.f8675X, null), "anchor_second_line_show", "othershow", "second_text", this.P, null);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        String extra;
        boolean z;
        AnchorInfo anchorInfo;
        String extra2;
        String strLIZIZ;
        IMiniAppService service;
        super.LJIILLIIL(jSONObject, aweme);
        String schemaFromAweme = MiniGameEventUtils.getSchemaFromAweme(aweme);
        if (schemaFromAweme != null && (service = MiniAppServiceProxy.inst().getService()) != null) {
            service.preloadMiniApp(schemaFromAweme);
        }
        boolean z2 = false;
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null && (extra = anchorInfo2.getExtra()) != null) {
                    String strOptString = new JSONObject(extra).optString("title_change_time", "0");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    int i = Integer.parseInt(strOptString);
                    this.S = i;
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.R = z;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.min28", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.T = false;
        LJJIJL();
        if (aweme != null) {
            try {
                anchorInfo = aweme.getAnchorInfo();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ba.ui.an.min28", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (anchorInfo != null && (extra2 = anchorInfo.getExtra()) != null) {
                JSONObject jSONObject2 = new JSONObject(extra2);
                String strOptString2 = jSONObject2.optString(MiPushMessage.KEY_EXTRA);
                if (!TextUtils.isEmpty(strOptString2)) {
                    Gson gson = new Gson();
                    Intrinsics.checkNotNull(strOptString2);
                    Object objFromJson = gson.fromJson(strOptString2, C19KS.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    C19KS c19ks = (C19KS) objFromJson;
                    this.I = c19ks;
                    if (c19ks != null && (strLIZIZ = c19ks.LIZIZ()) != null && !TextUtils.isEmpty(strLIZIZ)) {
                        Object objFromJson2 = new Gson().fromJson(strLIZIZ, new TypeToken<List<? extends String>>() { // from class: X.01mU
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                        this.W = (List) objFromJson2;
                        z2 = true;
                    }
                }
                LJJIJIIJIL(jSONObject2);
                if (!z2) {
                }
            }
            this.V = "network";
        } else {
            this.V = "network";
        }
        C1075300dyn c1075300dyn = new C1075300dyn();
        String str = this.G;
        ViewGroup viewGroup = this.j;
        DuxTextView duxTextView = this.K;
        c1075300dyn.LIZ = aweme;
        c1075300dyn.LIZIZ = str;
        c1075300dyn.LIZJ = viewGroup;
        c1075300dyn.LIZLLL = true;
        c1075300dyn.LJ = duxTextView;
        this.Q = c1075300dyn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinigameFeedsAnchorInfo(ViewGroup parent, Activity activity, String str, VideoItemParams videoItemParams) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.F = activity;
        this.G = str;
        this.H = videoItemParams;
        this.K = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ir9);
        this.L = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhr);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f___res_0x7f0a2ce4);
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.al1);
        this.f8674O = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.kw7);
        if (TextUtils.isEmpty(str)) {
            this.G = "video_page";
        }
        this.V = "";
        this.W = CollectionsKt__CollectionsKt.emptyList();
        String string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f115876);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f8675X = string;
    }
}
