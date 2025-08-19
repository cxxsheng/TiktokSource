package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.AnonymousClass1454;
import X.C0XNL;
import X.C1022980ccP;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1229410hzM;
import X.C1240960iHz;
import X.C1656390t62;
import X.C1669500tRB;
import X.C1690690tzM;
import X.C1897280zMZ;
import X.C1972707hK;
import X.C840710Wri;
import X.C841600Wt9;
import X.C882420Ycn;
import X.InterfaceC1036180cxh;
import X.InterfaceC1668290tPE;
import X.InterfaceC1669460tR7;
import X.InterfaceC841560Wt5;
import Y.ACListenerS1S0201000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchOuterLongPressAddPlaybackRate;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExpV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS34S0500000_24;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class LPPControlSpeedModule extends LongPressPanelAbsModule {
    public static final List<Float> j;
    public static final List<Float> k;
    public static final LPPFeedbackAndControlSpace l;
    public boolean h;
    public String g = "";
    public final LPPFeedbackAndControlSpace i = l;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPControlSpeedModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    static {
        List<Float> listLIZ = LongPressPanelSpeedOptimize.LIZ();
        j = listLIZ;
        k = CollectionsKt___CollectionsKt.reversed(listLIZ);
        l = LPPFeedbackAndControlSpace.PRIORITY_CONTROL_SPEED;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        Lazy lazy = SearchOuterLongPressAddPlaybackRate.LIZ;
        if (SearchOuterLongPressAddPlaybackRate.LIZ(LJIL().getAweme())) {
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ != null) {
                iSearchServiceLIZIZ.LLF();
            }
        }
    }

    public final void LJJJJIZL() {
        String uid;
        Integer numValueOf;
        User author;
        JSONObject jSONObject = new JSONObject();
        Aweme aweme = getAweme();
        String aid = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        C1022980ccP.LIZ("author_id", uid, jSONObject);
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        } else {
            numValueOf = null;
        }
        C1022980ccP.LIZ("aweme_type", numValueOf, jSONObject);
        C1022980ccP.LIZ("enter_from", LJIL().b, jSONObject);
        C1022980ccP.LIZ("enter_method", LJIL().LIZJ(), jSONObject);
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            aid = aweme3.getAid();
        }
        C1022980ccP.LIZ("group_id", aid, jSONObject);
        C1022980ccP.LIZ("speed_position", "general_search_result_page", jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode_show", jSONObject, "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule", "searchMobShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        if (Intrinsics.areEqual(LJIL().i, "search_result_all_cover") && SearchLongPressPanelExp.LIZ() && SearchOuterLongPressAddPlaybackRate.LIZIZ()) {
            LJJJJIZL();
            return;
        }
        if (SearchOuterLongPressAddPlaybackRate.LIZIZ()) {
            if ((LJIL().j == LongPressPanelOccasion.EXTRA_PREVIEW_CARD || LJIL().j == LongPressPanelOccasion.EXTRA_XIGUA) && Intrinsics.areEqual(LJIL().i, "search_result_all_cover")) {
                LJJJJIZL();
            }
        }
    }

    public final float LJJIZ() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        String aid = null;
        if (Intrinsics.areEqual(LJIL().i, "search_result_all_cover") && SearchLongPressPanelExp.LIZ() && SearchOuterLongPressAddPlaybackRate.LIZIZ()) {
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ != null) {
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                Float fLLILZIL = iSearchServiceLIZIZ.LLILZIL(aid);
                if (fLLILZIL != null) {
                    return fLLILZIL.floatValue();
                }
                return 1.0f;
            }
            return 1.0f;
        }
        if (LJIL().j == LongPressPanelOccasion.EXTRA_DPP_CARD) {
            C1690690tzM.LIZJ().getClass();
            ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
            if (iSimPlayerLJI != null && (videoInfoProvider2 = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                return videoInfoProvider2.getSpeed();
            }
            return 1.0f;
        }
        if ((LJIL().j == LongPressPanelOccasion.EXTRA_PREVIEW_CARD || LJIL().j == LongPressPanelOccasion.EXTRA_XIGUA) && Intrinsics.areEqual(LJIL().i, "search_result_all_cover") && SearchOuterLongPressAddPlaybackRate.LIZIZ()) {
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ2 = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ2 != null) {
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                Float fLLILZIL2 = iSearchServiceLIZIZ2.LLILZIL(aid);
                if (fLLILZIL2 != null) {
                    return fLLILZIL2.floatValue();
                }
                return 1.0f;
            }
            return 1.0f;
        }
        if (FeedLiveShareServiceImpl.LJIIL().LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            this.g = "call_co_play";
            return FeedLiveShareServiceImpl.LJIIL().LJII().LLLILZLLLI();
        }
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI2 = DPlayerFeedUtilsKt.LJI();
        if (iSimPlayerLJI2 != null && (videoInfoProvider = iSimPlayerLJI2.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getSpeed();
        }
        return 1.0f;
    }

    public final boolean LJJJJLI(Context context) {
        if (LJIL().LIZ()) {
            int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(context);
            LongPressPanelUtils.LIZ.getClass();
            if (fixedScreenWidth > ((Number) LongPressPanelUtils.LJJIJIIJI.getValue()).intValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJJLL(float f) {
        String aid;
        if (SearchOuterLongPressAddPlaybackRate.LIZIZ()) {
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ != null) {
                Aweme aweme = getAweme();
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                iSearchServiceLIZIZ.LLLILZ(f, aid);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(final Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        List<Float> list = k;
        Integer numValueOf = Integer.valueOf(LJJIL(LJJIZ(), list));
        int iIntValue = numValueOf.intValue();
        final int iIntValue2 = 1;
        if (iIntValue >= 0 && iIntValue < list.size()) {
            iIntValue2 = numValueOf.intValue();
        }
        final C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "倍速";
        }
        c1090720eNfLIZ.L1(itemTitle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C840710Wri.LIZ(list.get(iIntValue2).floatValue()));
        sb.append('x');
        c1090720eNfLIZ.I1(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1090720eNfLIZ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule$onCreateViewNavMini$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LPPControlSpeedModule$onCreateViewNavMini$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Type inference failed for: r1v7, types: [T, com.bytedance.dux.popover.DuxPopover] */
            public static void LIZ(LPPControlSpeedModule$onCreateViewNavMini$1$1 lPPControlSpeedModule$onCreateViewNavMini$1$1, View view) {
                String simpleName;
                boolean z;
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                lPPControlSpeedModule$onCreateViewNavMini$1$1.getClass();
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                FragmentActivity activity = lPPControlSpeedModule$onCreateViewNavMini$1$1.a.LJIJ().LIZIZ();
                C1090720eNf anchorView = c1090720eNfLIZ;
                List<Float> list2 = LPPControlSpeedModule.k;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C840710Wri.LIZ(fFloatValue));
                    sb2.append('x');
                    arrayList.add(StringBuilderCache.release(sb2));
                }
                int i = iIntValue2;
                ALambdaS493S0200000_20 aLambdaS493S0200000_20 = new ALambdaS493S0200000_20(lPPControlSpeedModule$onCreateViewNavMini$1$1.a, context, 50);
                longPressPanelUtils.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 49, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (i == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    TextView textView = new TextView(activity);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt2));
                    textView.setGravity(17);
                    textView.setTextSize(1, 15.0f);
                    if (z) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
                    }
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    String str = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                    if (str == null) {
                        str = "1x";
                    }
                    textView.setText(str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0201000_2(i2, objectRef, aLambdaS493S0200000_20, 26));
                    linearLayout.addView(textView);
                    if (i2 < arrayList.size() - 1) {
                        View view2 = new View(activity);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"));
                        linearLayout.addView(view2);
                    }
                }
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(false);
                builder.setView(linearLayout);
                builder.LJFF = false;
                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                builder.setBgColor(Color.argb(242, 80, 80, 80));
                builder.setAutoDismissDelayMillis(0L);
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0Wrh
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                builder.setOutSideTouchable(true);
                builder.LIZIZ = true;
                ?? Build = builder.build();
                objectRef.element = Build;
                Build.show(anchorView, 48, true);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(lPPControlSpeedModule$onCreateViewNavMini$1$1.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPPControlSpeedModule$onCreateViewNavMini$1$1", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_homepage_LPPControlSpeedModule$onCreateViewNavMini$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return c1090720eNfLIZ;
    }

    public final void LJJJJI(String str) {
        String uid;
        Integer numValueOf;
        User author;
        JSONObject jSONObject = new JSONObject();
        Aweme aweme = getAweme();
        String aid = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        C1022980ccP.LIZ("author_id", uid, jSONObject);
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        } else {
            numValueOf = null;
        }
        C1022980ccP.LIZ("aweme_type", numValueOf, jSONObject);
        C1022980ccP.LIZ("enter_from", LJIL().b, jSONObject);
        C1022980ccP.LIZ("enter_method", LJIL().LIZJ(), jSONObject);
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            aid = aweme3.getAid();
        }
        C1022980ccP.LIZ("group_id", aid, jSONObject);
        C1022980ccP.LIZ("speed_method", "click", jSONObject);
        C1022980ccP.LIZ("speed_position", "general_search_result_page", jSONObject);
        C1022980ccP.LIZ("to_status", str, jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode_click", jSONObject, "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule", "searchMobClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1669500tRB.LIZJ(getAweme(), getEnterFrom()) || Intrinsics.areEqual("search_result_video_cover", params.i)) {
            return 8;
        }
        if (Intrinsics.areEqual("search_result_all_cover", params.i)) {
            Lazy lazy = SearchOuterLongPressAddPlaybackRate.LIZ;
            if (!SearchOuterLongPressAddPlaybackRate.LIZ(params.getAweme())) {
                return 8;
            }
        }
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme aweme = params.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid)) {
            return 8;
        }
        LongPressPanelOccasion longPressPanelOccasion = params.j;
        if ((longPressPanelOccasion == LongPressPanelOccasion.EXTRA_PREVIEW_CARD || longPressPanelOccasion == LongPressPanelOccasion.EXTRA_XIGUA) && Intrinsics.areEqual(params.i, "search_result_all_cover")) {
            Lazy lazy2 = SearchOuterLongPressAddPlaybackRate.LIZ;
            if (!SearchOuterLongPressAddPlaybackRate.LIZ(params.getAweme())) {
                return 8;
            }
        }
        if (FeedPinchService.INSTANCE.isFromPinchStableView(LJIJ().LIZIZ(), params.b, params.getAweme()) == 1 && ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIL().LIZIZ) {
            return 8;
        }
        return 0;
    }

    public static int LJJIL(float f, Collection collection) {
        int i = 0;
        for (Object obj : collection) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Math.abs(f - ((Number) obj).floatValue()) < 0.001f) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        boolean z;
        T list;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("倍速");
        if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082ef3;
        } else if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082ef4;
        } else {
            i = R.drawable.__res_0x7f082eec;
        }
        longPressPanelCommonItemViewLIZ.T1(i, false);
        boolean z2 = true;
        if (UIUtils.px2dip(context, ScreenUtils.getScreenWidth(context)) < 360.0f) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (LJIL().H0.LIZIZ != LongPressPanelParams.Companion.StyleMode.DarkMode.DARK || !LJIL().H0.LIZIZ()) {
            z2 = false;
        }
        if (z2) {
            List<Float> list2 = j;
            list = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                float fFloatValue = ((Number) it.next()).floatValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C840710Wri.LIZ(fFloatValue));
                sb.append('x');
                list.add(StringBuilderCache.release(sb));
            }
        } else {
            List<Float> list3 = j;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((Number) it2.next()).floatValue() * 1.0d));
            }
            list = CollectionsKt___CollectionsKt.toList(arrayList);
        }
        objectRef.element = list;
        longPressPanelCommonItemViewLIZ.o = false;
        longPressPanelCommonItemViewLIZ.setForeground(null);
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct != null) {
            lPPModuleItemStruct.getItemId();
        }
        longPressPanelCommonItemViewLIZ.P1(new ALambdaS34S0500000_24(this, (LPPControlSpeedModule) context, (Context) viewGroup, (ViewGroup) objectRef, (Ref.ObjectRef<List<String>>) longPressPanelCommonItemViewLIZ, (LongPressPanelCommonItemView) 3));
        return longPressPanelCommonItemViewLIZ;
    }

    public final void LJJJJL(Context context, int i, C1897280zMZ c1897280zMZ) {
        boolean z;
        int iIntValue;
        FrameLayout.LayoutParams layoutParams;
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        int iRoundToInt = 0;
        if (LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt((250 / 375.0f) * i), -1);
            if (this.h) {
                f2 = 6;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f2 = 12;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2)));
        } else {
            if (LJJJJLI(context)) {
                LppAdaptLargeFontModeExp.LIZ.getClass();
                if (LppAdaptLargeFontModeExp.LIZLLL()) {
                    LongPressPanelUtils.LIZ.getClass();
                    iIntValue = ((Number) LongPressPanelUtils.LJII.getValue()).intValue();
                } else {
                    LongPressPanelUtils.LIZ.getClass();
                    iIntValue = ((Number) LongPressPanelUtils.LIZIZ.getValue()).intValue();
                }
            } else {
                iIntValue = 0;
            }
            Lazy lazy = LppAdaptLargeFontModeExpV2.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                if (this.h) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    LppAdaptLargeFontModeExp.LIZ.getClass();
                    float fLIZIZ = LppAdaptLargeFontModeExp.LIZIZ();
                    if (fLIZIZ == 1.15f) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else if (fLIZIZ == 1.3f) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
            }
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 96, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iIntValue + iRoundToInt;
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
            layoutParams.setMarginStart(iRoundToInt2);
            if (((Boolean) lazy.getValue()).booleanValue()) {
                f = 12;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 14;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1897280zMZ, layoutParams);
    }

    public final void LJJJIL(Context context, final float f, int i) {
        String aid;
        String uid;
        Integer numValueOf;
        boolean z;
        boolean z2;
        String str;
        String str2;
        FragmentActivity fragmentActivity;
        String aid2;
        C1656390t62 c1656390t62;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        final String aid3;
        Video video;
        int duration;
        String requestId;
        User author;
        InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
        if (interfaceC1668290tPELJII.LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()) && !interfaceC1668290tPELJII.LLLIIIL(true)) {
            LJJII();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", LJIL().b);
        jSONObject.put("previous_page", LJIL().d);
        Aweme aweme = getAweme();
        String aid4 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("group_id", aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("author_id", uid);
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getAwemeType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("aweme_type", numValueOf);
        String strLIZJ = LJIL().P;
        if (strLIZJ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "click_share_button";
        if (z) {
            strLIZJ = LJIL().LIZJ();
            if (Intrinsics.areEqual(strLIZJ, "more_button")) {
                strLIZJ = "click_share_button";
            }
        }
        jSONObject.put("enter_method", strLIZJ);
        jSONObject.put("to_status", String.valueOf(f));
        Aweme aweme4 = getAweme();
        if (aweme4 != null && aweme4.isStory()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            str = "";
        } else {
            str = "fast_video";
        }
        jSONObject.put("fast_type", str);
        jSONObject.put("speed_method", "click");
        jSONObject.put("speed_position", "long_press_panel");
        jSONObject.put("watch_type", this.g);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        String strLJIIJ = feedPinchService.getSpeedService().LJIIJ(getAweme(), LJIL().b);
        if (strLJIIJ != null) {
            jSONObject.put("ad_type", strLJIIJ);
        }
        if (feedPinchService.isPinchStableView(context, LJIL().b)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObject.put("pinch_zoom", str2);
        if (Intrinsics.areEqual(LJIL().b, "recommend_page")) {
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            Aweme aweme5 = getAweme();
            if (aweme5 != null) {
                requestId = aweme5.getRequestId();
            } else {
                requestId = null;
            }
            jSONObject.put("log_pb", c882420Ycn.LIZIZ(requestId));
        }
        Aweme aweme6 = getAweme();
        if (aweme6 != null && (video = aweme6.getVideo()) != null && (duration = video.getDuration()) > 0) {
            jSONObject.put("item_duration", duration / 1000);
        }
        MusicCardExtKt.LIZ(jSONObject, getAweme());
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
            jSONObject.put("hotzone_dismiss", iPadCommonServiceLIZJ.LJJII());
        }
        Aweme aweme7 = getAweme();
        if (aweme7 != null && aweme7.isSeriesAweme()) {
            jSONObject.put("current_video", "playlet");
            Map mapLJJIJIIJI = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIIJI(getAweme(), LJIL().b);
            if (mapLJJIJIIJI != null && (!mapLJJIJIIJI.isEmpty())) {
                for (Map.Entry entry : mapLJJIJIIJI.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", jSONObject, "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule", "onPlaySpeedClick", "(Landroid/content/Context;FI)V", "0");
        String strValueOf = String.valueOf(f);
        if (Intrinsics.areEqual(LJIL().i, "search_result_all_cover") && SearchLongPressPanelExp.LIZ() && SearchOuterLongPressAddPlaybackRate.LIZIZ()) {
            LJJJJI(strValueOf);
        } else if (SearchOuterLongPressAddPlaybackRate.LIZIZ() && ((LJIL().j == LongPressPanelOccasion.EXTRA_PREVIEW_CARD || LJIL().j == LongPressPanelOccasion.EXTRA_XIGUA) && Intrinsics.areEqual(LJIL().i, "search_result_all_cover"))) {
            LJJJJI(strValueOf);
        }
        if (Intrinsics.areEqual(LJIL().i, "search_result_all_cover") && SearchLongPressPanelExp.LIZ()) {
            LJJJJLL(f);
        } else if (LJIL().j == LongPressPanelOccasion.EXTRA_DPP_CARD) {
            LJIL().getClass();
            DetailPagePanelViewModel detailPagePanelViewModelLIZ = C1229410hzM.LIZ(null);
            if (detailPagePanelViewModelLIZ != null) {
                Aweme aweme8 = getAweme();
                if (aweme8 == null || (aid3 = aweme8.getAid()) == null) {
                    aid3 = "";
                }
                Object obj = new Object(aid3, f) { // from class: X.03Oi
                    public final String LIZ;
                    public final float LIZIZ;
                    public final String LIZJ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), this.LIZJ};
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 instanceof C877703Oi) {
                            return CheckNpe.checkEqual(((C877703Oi) obj2).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("TriggerSpeedChangeAction:%s,%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(aid3, "aid");
                        this.LIZ = aid3;
                        this.LIZIZ = f;
                        this.LIZJ = "long_press";
                    }
                };
                if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                    detailPagePanelViewModelLIZ.z.setValue(obj);
                } else {
                    detailPagePanelViewModelLIZ.z.postValue(obj);
                }
            }
        } else if ((LJIL().j == LongPressPanelOccasion.EXTRA_PREVIEW_CARD || LJIL().j == LongPressPanelOccasion.EXTRA_XIGUA) && Intrinsics.areEqual(LJIL().i, "search_result_all_cover")) {
            LJJJJLL(f);
        } else {
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLIZ;
            } else {
                fragmentActivity = null;
            }
            Aweme awemeLIZ = anonymousClass1454.LIZ(fragmentActivity, LJIL().getAweme(), LJIL().b);
            if (awemeLIZ == null || (aid2 = awemeLIZ.getAid()) == null) {
                Aweme aweme9 = getAweme();
                if (aweme9 != null) {
                    aid2 = aweme9.getAid();
                } else {
                    aid2 = null;
                }
            }
            C1240960iHz c1240960iHz = C1240960iHz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LPP change speed: ");
            Aweme aweme10 = getAweme();
            if (aweme10 != null) {
                aid4 = aweme10.getAid();
            }
            sb.append(aid4);
            sb.append(", ");
            sb.append(LJIL().b);
            sb.append(' ');
            sb.append(f);
            c1240960iHz.i("LPPControlSpeedModule", StringBuilderCache.release(sb));
            Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(context);
            if (activityIfNecessary != null && (activityIfNecessary instanceof FragmentActivity) && (c1656390t62 = (C1656390t62) ViewModelProviders.of((FragmentActivity) activityIfNecessary).get(C1656390t62.class)) != null && (nextLiveData = c1656390t62.a) != null) {
                nextLiveData.setValue(new Triple<>(aid2, LJIL().b, Float.valueOf(f)));
            }
            InterfaceC1669460tR7 speedService = FeedPinchService.INSTANCE.getSpeedService();
            String str4 = LJIL().P;
            if (str4.length() == 0) {
                String strLIZJ2 = LJIL().LIZJ();
                if (!Intrinsics.areEqual(strLIZJ2, "more_button")) {
                    str3 = strLIZJ2;
                }
                str4 = str3;
            }
            speedService.LJIILLIIL(str4);
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        List<Float> list = j;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("已切换至 ");
            sb2.append(C840710Wri.LIZ(fFloatValue));
            sb2.append(" 倍速播放");
            arrayList.add(StringBuilderCache.release(sb2));
        }
        String str5 = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
        if (str5 != null) {
            DuxToast.showText(context, str5, 48, 0, iRoundToInt);
        }
    }
}
