package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC859590Xh4;
import X.C03GJ;
import X.C1046840dEt;
import X.C1077840e2t;
import X.C1077930e32;
import X.C1077980e37;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C859370Xgi;
import X.C859460Xgr;
import X.C859720XhH;
import X.InterfaceC1214170ham;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.appbar.AppBarLayout;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageInputGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.GrayFrameLayout;
import com.ss.android.ugc.aweme.common.widget.GrayLinearLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotflow.view.HotSpotAppBarLayout;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentFragment;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.NoScrollViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class HotSearchCommentActivity extends AmeSSActivity {
    public static final /* synthetic */ int G = 0;
    public long A;
    public GrayLinearLayout a;
    public ViewGroup b;
    public TextView c;
    public View d;
    public TextView e;
    public DuxTextView f;
    public GrayFrameLayout g;
    public View h;
    public HotSpotAppBarLayout i;
    public AbstractC859590Xh4 j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f10418m;
    public GrayLinearLayout n;
    public TextView o;
    public View p;
    public GrayFrameLayout q;
    public DmtTabLayout r;
    public NoScrollViewPager s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f10419t;
    public HotSearchCommentParam u;
    public Integer x;
    public int y;
    public boolean z;
    public int v = CameraPositionSearchWaitTime.DEFAULT;
    public boolean w = true;
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 608));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 607));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 458));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 609));
    public final C1077840e2t F = new AppBarLayout.OnOffsetChangedListener() { // from class: X.0e2t
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            HotSearchCommentFragment hotSearchCommentFragment;
            C859370Xgi c859370XgiUV;
            View view;
            HotSearchCommentParam hotSearchCommentParam;
            HotSearchCommentActivity hotSearchCommentActivity = this.a;
            if (i != hotSearchCommentActivity.y) {
                hotSearchCommentActivity.y = i;
                int i2 = hotSearchCommentActivity.v;
                GrayFrameLayout grayFrameLayout = hotSearchCommentActivity.g;
                if (grayFrameLayout != null) {
                    grayFrameLayout.setTranslationY(i);
                }
                this.a.X3().h.postValue(Integer.valueOf(i));
                float f = 1;
                float f2 = f - (((-1.0f) / i2) * i);
                this.a.getClass();
                double d = f2;
                float f3 = 0.0f;
                if (d > 0.9d) {
                    f2 = 1.0f;
                } else if (d < 0.1d) {
                    f2 = 0.0f;
                }
                float fIntValue = f - ((i2 + i) / ((Number) this.a.B.getValue()).intValue());
                double d2 = fIntValue;
                if (d2 > 0.9d) {
                    f3 = 1.0f;
                } else if (d2 >= 0.1d) {
                    f3 = fIntValue;
                }
                GrayFrameLayout grayFrameLayout2 = this.a.g;
                if (grayFrameLayout2 != null) {
                    grayFrameLayout2.setAlpha(f2);
                }
                GrayLinearLayout grayLinearLayout = this.a.a;
                if (grayLinearLayout != null) {
                    grayLinearLayout.setAlpha(f3);
                }
                View view2 = this.a.d;
                if (view2 != null) {
                    view2.setAlpha(f3);
                }
                View viewFindViewById = this.a.findViewById(R.id.ce3);
                if (viewFindViewById != null) {
                    viewFindViewById.setAlpha(f2);
                }
                DuxTextView duxTextView = this.a.f;
                if (duxTextView != null) {
                    duxTextView.setAlpha(f2);
                }
                View viewFindViewById2 = this.a.findViewById(R.id.bj8);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setAlpha(f3);
                }
                NoScrollViewPager noScrollViewPager = this.a.s;
                Object fragment = null;
                if (noScrollViewPager != null) {
                    fragment = BtmExtKt.getFragment(noScrollViewPager, 0);
                }
                if ((fragment instanceof HotSearchCommentFragment) && (hotSearchCommentFragment = (HotSearchCommentFragment) fragment) != null && ((c859370XgiUV = hotSearchCommentFragment.uV()) == null || (hotSearchCommentParam = c859370XgiUV.c) == null || !Intrinsics.areEqual(hotSearchCommentParam.getHasViewPoint(), Boolean.TRUE))) {
                    View view3 = hotSearchCommentFragment.g;
                    if (view3 != null) {
                        view3.setAlpha(f3);
                    }
                    if (hotSearchCommentFragment.h && (view = hotSearchCommentFragment.c) != null) {
                        view.setAlpha(f2);
                    }
                }
                AbstractC859590Xh4 abstractC859590Xh4 = this.a.j;
                if (abstractC859590Xh4 != null) {
                    abstractC859590Xh4.setHeadViewAlpha(f2);
                }
                DmtTabLayout dmtTabLayout = this.a.r;
                if (dmtTabLayout != null) {
                    ViewExtensionFunctionsKt.updateLayoutSize((int) (DuxUnitExtensionKt.dp2px(280) + (((Number) this.a.C.getValue()).intValue() * (f - f2))), -1, dmtTabLayout);
                }
                DmtTabLayout dmtTabLayout2 = this.a.r;
                if (dmtTabLayout2 != null) {
                    dmtTabLayout2.setSelectedTabIndicatorWidth((int) (DuxUnitExtensionKt.dp2px(140) + (((Number) this.a.C.getValue()).intValue() * (f - f2))));
                }
                if (f2 <= 0.1d) {
                    AbstractC859590Xh4 abstractC859590Xh42 = this.a.j;
                    if (abstractC859590Xh42 != null) {
                        abstractC859590Xh42.setVisibility(4);
                    }
                    HotSearchCommentActivity hotSearchCommentActivity2 = this.a;
                    if (hotSearchCommentActivity2.z) {
                        Integer value = hotSearchCommentActivity2.X3().a.getValue();
                        if ((value == null || value.intValue() != 11) && !this.a.Z3()) {
                            GrayFrameLayout grayFrameLayout3 = this.a.q;
                            if (grayFrameLayout3 != null) {
                                grayFrameLayout3.setVisibility(4);
                            }
                            NoScrollViewPager noScrollViewPager2 = this.a.s;
                            if (noScrollViewPager2 != null) {
                                noScrollViewPager2.setPagingEnabled(false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                AbstractC859590Xh4 abstractC859590Xh43 = this.a.j;
                if (abstractC859590Xh43 != null) {
                    abstractC859590Xh43.setVisibility(0);
                }
                HotSearchCommentActivity hotSearchCommentActivity3 = this.a;
                if (!hotSearchCommentActivity3.z || hotSearchCommentActivity3.Z3()) {
                    return;
                }
                GrayFrameLayout grayFrameLayout4 = this.a.q;
                if (grayFrameLayout4 != null) {
                    grayFrameLayout4.setVisibility(0);
                }
                NoScrollViewPager noScrollViewPager3 = this.a.s;
                if (noScrollViewPager3 == null) {
                    return;
                }
                noScrollViewPager3.setPagingEnabled(true);
            }
        }
    };

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        this.w = true;
    }

    public final C859370Xgi X3() {
        return (C859370Xgi) this.D.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
        C1077980e37.LIZ.clear();
        C1077980e37.LIZIZ = false;
    }

    public final String Y3() {
        Integer value = X3().b.getValue();
        if (value != null && value.intValue() == 1) {
            return "latest";
        }
        return "general";
    }

    public final boolean Z3() {
        String previousPage;
        HotSearchCommentParam hotSearchCommentParam = this.u;
        if (hotSearchCommentParam != null) {
            previousPage = hotSearchCommentParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        return Intrinsics.areEqual(previousPage, "search_discussion_tab");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int i;
        Resources resources = super.getResources();
        if (this.w) {
            if (TiktokSkinHelper.isNightMode()) {
                i = -419430401;
            } else {
                i = -15329245;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary) != i) {
                this.w = false;
                TiktokSkinHelper.supportResourceNightMode(resources, true);
            }
        }
        Intrinsics.checkNotNull(resources);
        return resources;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.hot1.com4.HotSearchCommentActivity", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_HotSearchCommentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.hot.hot1.com4.HotSearchCommentActivity", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_HotSearchCommentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam r0 = r9.u
            r3 = 0
            if (r0 == 0) goto Ld0
            java.lang.String r4 = r0.getBackTo()
        L9:
            java.lang.String r6 = "notification"
            r7 = 2
            r5 = 1
            r2 = 0
            if (r4 == 0) goto L67
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r6, r2, r7, r3)
            if (r0 != r5) goto L83
            boolean r8 = X.C205160159n.LIZIZ()
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "_"
            r1.<init>(r0)
            java.util.List r1 = r1.split(r4, r2)
            java.lang.String[] r0 = new java.lang.String[r2]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.String[] r1 = (java.lang.String[]) r1
            int r0 = r1.length
            if (r0 != r7) goto L80
            r5 = r1[r5]
        L32:
            r2 = 64
            if (r8 != 0) goto L7d
            int r1 = r5.hashCode()
            r0 = 3123(0xc33, float:4.376E-42)
            if (r1 == r0) goto L75
            r0 = 3083301(0x2f0c25, float:4.320625E-39)
            if (r1 == r0) goto L6b
            r0 = 950398559(0x38a5ee5f, float:7.912213E-5)
            if (r1 != r0) goto L7d
            java.lang.String r0 = "comment"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L7d
            r7 = 3
        L51:
            boolean r0 = android.text.TextUtils.equals(r4, r6)
            if (r0 != 0) goto L58
            r2 = r7
        L58:
            X.158s r1 = X.C205139158s.LIZIZ
            com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam r0 = r9.u
            if (r0 == 0) goto L62
            java.lang.String r3 = r0.getNoticeId()
        L62:
            java.lang.String r0 = "click_message_push"
            r1.LJJIJIL(r2, r3, r0)
        L67:
            super.finish()
            return
        L6b:
            java.lang.String r0 = "digg"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L7d
            r7 = 1
            goto L51
        L75:
            java.lang.String r0 = "at"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L51
        L7d:
            r7 = 64
            goto L51
        L80:
            java.lang.String r5 = ""
            goto L32
        L83:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0)
            android.net.Uri r2 = android.net.Uri.parse(r4)
            java.lang.String r0 = r2.getScheme()
            java.lang.String r1 = "sslocal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbd
            kotlin.text.Regex r2 = new kotlin.text.Regex
            r2.<init>(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "snssdk"
            r1.append(r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = r2.replaceFirst(r4, r0)
            android.net.Uri r2 = android.net.Uri.parse(r0)
        Lbd:
            r3.setData(r2)
            java.lang.String r0 = r9.getPackageName()
            r3.setPackage(r0)
            java.lang.String r0 = "android.intent.category.BROWSABLE"
            r3.addCategory(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r9, r3)
            goto L67
        Ld0:
            r4 = r3
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity.finish():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String str;
        String str2;
        String str3;
        HashMap<String, String> logData;
        HashMap<String, String> logData2;
        HashMap<String, String> logData3;
        HashMap<String, String> logData4;
        super.onPause();
        C1077930e32 c1077930e32 = (C1077930e32) this.E.getValue();
        if (c1077930e32.LIZ != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c1077930e32.LIZ;
            if (jCurrentTimeMillis > 0) {
                c1077930e32.LIZIZ.LIZ(jCurrentTimeMillis);
            }
            c1077930e32.LIZ = -1L;
        }
        if (Z3()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.A;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            HotSearchCommentParam hotSearchCommentParam = this.u;
            String str4 = null;
            if (hotSearchCommentParam != null && (logData4 = hotSearchCommentParam.getLogData()) != null) {
                str = logData4.get("search_id");
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("search_id", str);
            HotSearchCommentParam hotSearchCommentParam2 = this.u;
            if (hotSearchCommentParam2 != null && (logData3 = hotSearchCommentParam2.getLogData()) != null) {
                str2 = logData3.get("search_result_id");
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("search_result_id", str2);
            HotSearchCommentParam hotSearchCommentParam3 = this.u;
            if (hotSearchCommentParam3 != null && (logData2 = hotSearchCommentParam3.getLogData()) != null) {
                str3 = logData2.get("query");
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("query", str3);
            eventMapBuilderNewBuilder.appendParam("result_type", "douyin_hotspot_discuss_viewpoint");
            eventMapBuilderNewBuilder.appendParam("token_type", "douyin_hotspot_discuss_viewpoint");
            HotSearchCommentParam hotSearchCommentParam4 = this.u;
            if (hotSearchCommentParam4 != null && (logData = hotSearchCommentParam4.getLogData()) != null) {
                str4 = logData.get("rank");
            }
            eventMapBuilderNewBuilder.appendParam("rank", str4);
            eventMapBuilderNewBuilder.appendParam("duration", Float.valueOf(jCurrentTimeMillis2 / 1000.0f));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "reportStayTime", "(J)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String previousPage;
        String hotspotParam;
        String searchParam;
        String str;
        String searchParam2;
        String previousPage2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1077930e32 c1077930e32 = (C1077930e32) this.E.getValue();
        c1077930e32.getClass();
        c1077930e32.LIZ = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
        HotSearchCommentParam hotSearchCommentParam = X3().c;
        String hotspotParam2 = null;
        if (hotSearchCommentParam != null) {
            previousPage = hotSearchCommentParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        HotSearchCommentParam hotSearchCommentParam2 = X3().c;
        if (hotSearchCommentParam2 != null) {
            hotspotParam = hotSearchCommentParam2.getHotspotParam();
        } else {
            hotspotParam = null;
        }
        eventMapBuilderNewBuilder.appendParam("hotspot_params", hotspotParam);
        HotSearchCommentParam hotSearchCommentParam3 = X3().c;
        if (hotSearchCommentParam3 != null) {
            searchParam = hotSearchCommentParam3.getSearchParam();
        } else {
            searchParam = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
        Integer value = X3().a.getValue();
        if (value != null && value.intValue() == 11) {
            str = "ai_summary";
        } else {
            Integer value2 = X3().b.getValue();
            if (value2 != null && value2.intValue() == 1) {
                str = "latest";
            } else {
                str = "general";
            }
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_discussion_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_HotSearchCommentActivity__onResume$___twin___", "()V", "0");
        View view = this.k;
        if (view != null && view.getVisibility() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            HotSearchCommentParam hotSearchCommentParam4 = X3().c;
            if (hotSearchCommentParam4 != null) {
                searchParam2 = hotSearchCommentParam4.getSearchParam();
            } else {
                searchParam2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("search_params", searchParam2);
            eventMapBuilderNewBuilder2.appendParam("enter_from", "hotspot_discussion");
            HotSearchCommentParam hotSearchCommentParam5 = X3().c;
            if (hotSearchCommentParam5 != null) {
                previousPage2 = hotSearchCommentParam5.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("previous_page", previousPage2);
            HotSearchCommentParam hotSearchCommentParam6 = X3().c;
            if (hotSearchCommentParam6 != null) {
                hotspotParam2 = hotSearchCommentParam6.getHotspotParam();
            }
            eventMapBuilderNewBuilder2.appendParam("hotspot_params", hotspotParam2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_desc_module_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_HotSearchCommentActivity__onResume$___twin___", "()V", "0");
        }
        if (Z3()) {
            this.A = System.currentTimeMillis();
        }
    }

    public final void a4(int i) {
        String sentenceId;
        String aid;
        HotSearchCommentParam hotSearchCommentParam = this.u;
        String str = "";
        if (hotSearchCommentParam == null || (sentenceId = hotSearchCommentParam.getSentenceId()) == null) {
            sentenceId = "";
        }
        HotSearchCommentParam hotSearchCommentParam2 = this.u;
        if (hotSearchCommentParam2 != null && (aid = hotSearchCommentParam2.getAid()) != null) {
            str = aid;
        }
        HotSpotPageInputGroupData hotSpotPageInputGroupData = new HotSpotPageInputGroupData(sentenceId, str);
        if (hotSpotPageInputGroupData.getGroupId().length() == 0) {
            return;
        }
        final CommentRoot commentRoot = new CommentRoot(hotSpotPageInputGroupData.getGroupId(), "101");
        commentRoot.setGroupData(hotSpotPageInputGroupData);
        commentRoot.setGroupDataAccessor(hotSpotPageInputGroupData.createGroupDataAccessor());
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        final Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments);
        if (fragment != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            fragment.hashCode();
            CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0ddQ
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return null;
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return null;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return "trending_page";
                }

                @Override // X.AbstractC1055390dSg
                public final CommentRoot<?> LIZLLL() {
                    return commentRoot;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    return 2;
                }
            }, CommentPublishScene.HOT_SPOT, null);
            commentInputManagerLLJLLIL.LJIILJJIL();
            commentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0de9
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    if (commentInputParam != null) {
                        commentInputParam.setCustomKeyBoardTag("hot_spot");
                        HintConfig hintConfig = new HintConfig();
                        hintConfig.customAllHint("说说我的看法");
                        commentInputParam.setHint(hintConfig);
                        C1054510dRG c1054510dRG = commentInputParam.LJFF;
                        if (c1054510dRG != null) {
                            final HotSearchCommentActivity hotSearchCommentActivity = this.LIZ;
                            c1054510dRG.LIZ(new InterfaceC1051350dMA() { // from class: X.0dmM
                                @Override // X.InterfaceC1051350dMA
                                public final InterfaceC1051350dMA SE() {
                                    return null;
                                }

                                @Override // X.InterfaceC1051350dMA
                                public final ITrackContext mh() {
                                    return null;
                                }

                                @Override // X.InterfaceC1051350dMA
                                public final InterfaceC1051350dMA referrerTrackNode() {
                                    return null;
                                }

                                @Override // X.InterfaceC1051350dMA
                                public final void nh(C03B7 params, String eventName) {
                                    String hotspotParam;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    HotSearchCommentParam hotSearchCommentParam3 = hotSearchCommentActivity.X3().c;
                                    String searchParam = null;
                                    if (hotSearchCommentParam3 != null) {
                                        hotspotParam = hotSearchCommentParam3.getHotspotParam();
                                    } else {
                                        hotspotParam = null;
                                    }
                                    params.LIZJ(hotspotParam, "hotspot_params", false, "default");
                                    HotSearchCommentParam hotSearchCommentParam4 = hotSearchCommentActivity.X3().c;
                                    if (hotSearchCommentParam4 != null) {
                                        searchParam = hotSearchCommentParam4.getSearchParam();
                                    }
                                    params.LIZJ(searchParam, "search_params", false, "default");
                                    params.LIZJ("trending_topic", "comment_object", false, "default");
                                }
                            });
                        }
                    }
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0XhJ
                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    String previousPage;
                    String str2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.LJIIJJI = "hotspot_discussion";
                    HotSearchCommentParam hotSearchCommentParam3 = this.LIZ.X3().c;
                    if (hotSearchCommentParam3 != null) {
                        previousPage = hotSearchCommentParam3.getPreviousPage();
                    } else {
                        previousPage = null;
                    }
                    param.LJJLIIIJLLLLLLLZ = previousPage;
                    param.LJIL = "click_text_bar";
                    param.LJJLIIIJ = "click_comment_icon";
                    Integer value = this.LIZ.X3().b.getValue();
                    if (value != null && value.intValue() == 1) {
                        str2 = "latest";
                    } else {
                        str2 = "general";
                    }
                    param.setTabName(str2);
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    int iHashCode;
                    DuxToast.showToast(fragment.getContext(), "发布成功", (Drawable) null);
                    this.LIZ.w = true;
                    HotFlowCardItem hotFlowCardItem = new HotFlowCardItem();
                    HotFlowCardInfoStruct hotFlowCardInfoStruct = new HotFlowCardInfoStruct();
                    hotFlowCardInfoStruct.setComment(commentResponse.comment);
                    hotFlowCardItem.setData(hotFlowCardInfoStruct);
                    hotFlowCardItem.setCardType(6);
                    this.LIZ.X3().k = true;
                    this.LIZ.X3().b.postValue(1);
                    FragmentActivity activity = fragment.getActivity();
                    if (activity != null) {
                        iHashCode = activity.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    EventBusWrapper.post(new C859400Xgl(hotFlowCardItem, iHashCode));
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dmN
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                    String previousPage;
                    String str2;
                    String hotspotParam;
                    Integer value;
                    HotSearchCommentActivity hotSearchCommentActivity = this.LIZ;
                    hotSearchCommentActivity.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
                    HotSearchCommentParam hotSearchCommentParam3 = hotSearchCommentActivity.X3().c;
                    String searchParam = null;
                    if (hotSearchCommentParam3 != null) {
                        previousPage = hotSearchCommentParam3.getPreviousPage();
                    } else {
                        previousPage = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                    MutableLiveData<Integer> mutableLiveData = hotSearchCommentActivity.X3().b;
                    if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
                        str2 = "latest";
                    } else {
                        str2 = "general";
                    }
                    eventMapBuilderNewBuilder.appendParam("tab_name", str2);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_text_bar");
                    eventMapBuilderNewBuilder.appendParam("comment_category", "original");
                    HotSearchCommentParam hotSearchCommentParam4 = hotSearchCommentActivity.X3().c;
                    if (hotSearchCommentParam4 != null) {
                        hotspotParam = hotSearchCommentParam4.getHotspotParam();
                    } else {
                        hotspotParam = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("hotspot_params", hotspotParam);
                    HotSearchCommentParam hotSearchCommentParam5 = hotSearchCommentActivity.X3().c;
                    if (hotSearchCommentParam5 != null) {
                        searchParam = hotSearchCommentParam5.getSearchParam();
                    }
                    eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
                    eventMapBuilderNewBuilder.appendParam("comment_object", "trending_topic");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "mobEnterText", "()V", "0");
                }
            });
            commentInputManagerLLJLLIL.build();
            commentInputManagerLLJLLIL.LIZLLL(5);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        commentInputManagerLLJLLIL.LJII(null, null, null);
                        return;
                    } else {
                        commentInputManagerLLJLLIL.LJII(null, null, new C1046840dEt(null, Boolean.TRUE, null, null, 13));
                        return;
                    }
                }
                commentInputManagerLLJLLIL.LJII(null, null, new C1046840dEt(Boolean.TRUE, null, null, null, 14));
                return;
            }
            commentInputManagerLLJLLIL.LJII(null, null, new C1046840dEt(null, null, Boolean.TRUE, null, 11));
        }
    }

    @Subscribe
    public final void onStatusViewShowEvent(C859720XhH event) {
        AppBarLayout.LayoutParams layoutParams;
        int iIntValue;
        AppBarLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(event, "event");
        Integer num = event.LIZ;
        int iHashCode = hashCode();
        if (num != null && num.intValue() == iHashCode) {
            View viewFindViewById = findViewById(R.id.viewpager);
            ViewGroup.LayoutParams layoutParams3 = null;
            if (event.LIZIZ) {
                if (!event.LIZJ) {
                    X3().getClass();
                    View view = this.f10418m;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    viewFindViewById.setPadding(0, 0, 0, 0);
                    AbstractC859590Xh4 abstractC859590Xh4 = this.j;
                    if (abstractC859590Xh4 != null) {
                        abstractC859590Xh4.setPlaceHolderVisibility(8);
                    }
                    AbstractC859590Xh4 abstractC859590Xh42 = this.j;
                    if (abstractC859590Xh42 != null) {
                        abstractC859590Xh42.LIZIZ();
                    }
                    AbstractC859590Xh4 abstractC859590Xh43 = this.j;
                    if (abstractC859590Xh43 != null) {
                        layoutParams3 = abstractC859590Xh43.getLayoutParams();
                    }
                    if ((layoutParams3 instanceof AppBarLayout.LayoutParams) && (layoutParams2 = (AppBarLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams2.setScrollFlags(0);
                        return;
                    }
                    return;
                }
                X3().getClass();
                View view2 = this.f10418m;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                viewFindViewById.setPadding(0, 0, 0, 0);
                return;
            }
            Integer value = X3().a.getValue();
            if (value == null || value.intValue() != 11) {
                View view3 = this.f10418m;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                viewFindViewById.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(56));
            }
            X3().getClass();
            AbstractC859590Xh4 abstractC859590Xh44 = this.j;
            if (abstractC859590Xh44 != null) {
                layoutParams3 = abstractC859590Xh44.getLayoutParams();
            }
            if (!(layoutParams3 instanceof AppBarLayout.LayoutParams) || (layoutParams = (AppBarLayout.LayoutParams) layoutParams3) == null) {
                return;
            }
            Integer num2 = this.x;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 1;
            }
            layoutParams.setScrollFlags(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        HotSearchCommentParam hotSearchCommentParam;
        Long bigEventId;
        DuxTextView duxTextView;
        TextView textView;
        float f;
        boolean zAreEqual;
        String strIsGray;
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf;
        AppBarLayout.LayoutParams layoutParams2;
        TextView textView2;
        Long discussingPv;
        Integer viewPointCount;
        NoScrollViewPager noScrollViewPager;
        Long discussingPv2;
        String sentence;
        String sentence2;
        String name = HotSearchCommentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d15fc);
        EventBusWrapper.register(this);
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_hot_search_comment_param");
        String strIsGray2 = null;
        if (!(serializableExtra instanceof HotSearchCommentParam) || (hotSearchCommentParam = (HotSearchCommentParam) serializableExtra) == null) {
            hotSearchCommentParam = new HotSearchCommentParam();
        }
        this.u = hotSearchCommentParam;
        X3().c = hotSearchCommentParam;
        this.h = findViewById(R.id.m9q);
        this.e = (TextView) findViewById(R.id.d_0_res_0x7f0a203e);
        this.a = (GrayLinearLayout) findViewById(R.id._01k_res_0x7f0aafd0);
        this.i = (HotSpotAppBarLayout) findViewById(R.id.klb);
        this.g = (GrayFrameLayout) findViewById(R.id.klc);
        findViewById(R.id.mz1);
        this.j = (AbstractC859590Xh4) findViewById(R.id.edb);
        this.k = findViewById(R.id.ksi);
        this.b = (ViewGroup) findViewById(R.id.yop);
        this.c = (TextView) findViewById(R.id._2_k_res_0x7f0abe48);
        this.d = findViewById(R.id.kmi);
        findViewById(R.id.f79);
        this.f = (DuxTextView) findViewById(R.id.ksg);
        this.l = findViewById(R.id.bj8);
        this.f10418m = findViewById(R.id.d_v_res_0x7f0a1fe9);
        this.n = (GrayLinearLayout) findViewById(R.id.d_u_res_0x7f0a1fe8);
        this.o = (TextView) findViewById(R.id.b5g);
        this.p = findViewById(R.id.d_w_res_0x7f0a1fea);
        this.q = (GrayFrameLayout) findViewById(R.id.kta);
        this.r = (DmtTabLayout) findViewById(R.id.isl);
        this.s = (NoScrollViewPager) findViewById(R.id.viewpager);
        this.f10419t = (TextView) findViewById(R.id.ks2);
        TextView textView3 = this.e;
        if (textView3 != null) {
            HotSearchCommentParam hotSearchCommentParam2 = this.u;
            if (hotSearchCommentParam2 != null) {
                sentence2 = hotSearchCommentParam2.getSentence();
            } else {
                sentence2 = null;
            }
            textView3.setText(sentence2);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            HotSearchCommentParam hotSearchCommentParam3 = this.u;
            if (hotSearchCommentParam3 != null) {
                sentence = hotSearchCommentParam3.getSentence();
            } else {
                sentence = null;
            }
            textView4.setText(sentence);
        }
        X3().d.observe(this, new C03GJ(new ALambdaS908S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        AbstractC859590Xh4 abstractC859590Xh4 = this.j;
        if (abstractC859590Xh4 != null) {
            C859370Xgi c859370XgiX3 = X3();
            HotSearchCommentParam hotSearchCommentParam4 = this.u;
            if (hotSearchCommentParam4 != null) {
                discussingPv2 = hotSearchCommentParam4.getDiscussingPv();
            } else {
                discussingPv2 = null;
            }
            abstractC859590Xh4.LIZ(c859370XgiX3, discussingPv2);
        }
        final boolean z = true;
        long jLongValue = 0;
        if (Z3()) {
            DuxTextView duxTextView2 = this.f;
            if (duxTextView2 != null) {
                duxTextView2.setText("观点总结");
            }
            HotSpotAppBarLayout hotSpotAppBarLayout = this.i;
            if (hotSpotAppBarLayout != null) {
                hotSpotAppBarLayout.setOnlyShowViewPoint(true);
            }
        } else {
            HotSearchCommentParam hotSearchCommentParam5 = this.u;
            if (hotSearchCommentParam5 != null && (bigEventId = hotSearchCommentParam5.getBigEventId()) != null && bigEventId.longValue() > 0 && (duxTextView = this.f) != null) {
                duxTextView.setText("事件讨论");
            }
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            textView = this.e;
            if (textView != null) {
                f = 20.0f;
                textView.setTextSize(f);
            }
        } else {
            textView = this.e;
            if (textView != null) {
                f = 24.0f;
                textView.setTextSize(f);
            }
        }
        HotSearchCommentParam hotSearchCommentParam6 = this.u;
        final boolean z2 = false;
        if (hotSearchCommentParam6 != null) {
            zAreEqual = Intrinsics.areEqual(hotSearchCommentParam6.getHasViewPoint(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.z = zAreEqual;
        if (Z3()) {
            NoScrollViewPager noScrollViewPager2 = this.s;
            if (noScrollViewPager2 != null) {
                final FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                final boolean z3 = this.z;
                noScrollViewPager2.setAdapter(new FragmentPagerAdapter(supportFragmentManager, z3, z) { // from class: X.0XgY
                    public final boolean a;
                    public final boolean b;
                    public final List<String> c;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        if (this.a && !this.b) {
                            return 2;
                        }
                        return 1;
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i) {
                        if (this.b) {
                            return new HotSearchViewPointFragment();
                        }
                        if (i == 0) {
                            return new HotSearchCommentFragment();
                        }
                        return new HotSearchViewPointFragment();
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i) {
                        String str;
                        if (this.b) {
                            str = this.c.get(1);
                        } else {
                            str = this.c.get(i);
                        }
                        return str;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(supportFragmentManager);
                        Intrinsics.checkNotNullParameter(supportFragmentManager, "fm");
                        this.a = z3;
                        this.b = z;
                        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"实时讨论", "AI观点总结"});
                    }
                });
            }
        } else {
            NoScrollViewPager noScrollViewPager3 = this.s;
            if (noScrollViewPager3 != null) {
                final FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                final boolean z4 = this.z;
                noScrollViewPager3.setAdapter(new FragmentPagerAdapter(supportFragmentManager2, z4, z2) { // from class: X.0XgY
                    public final boolean a;
                    public final boolean b;
                    public final List<String> c;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        if (this.a && !this.b) {
                            return 2;
                        }
                        return 1;
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i) {
                        if (this.b) {
                            return new HotSearchViewPointFragment();
                        }
                        if (i == 0) {
                            return new HotSearchCommentFragment();
                        }
                        return new HotSearchViewPointFragment();
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i) {
                        String str;
                        if (this.b) {
                            str = this.c.get(1);
                        } else {
                            str = this.c.get(i);
                        }
                        return str;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(supportFragmentManager2);
                        Intrinsics.checkNotNullParameter(supportFragmentManager2, "fm");
                        this.a = z4;
                        this.b = z2;
                        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"实时讨论", "AI观点总结"});
                    }
                });
            }
        }
        DmtTabLayout dmtTabLayout = this.r;
        if (dmtTabLayout != null) {
            dmtTabLayout.setupWithViewPager(this.s);
        }
        if (this.z && !Z3()) {
            DmtTabLayout dmtTabLayout2 = this.r;
            if (dmtTabLayout2 != null) {
                dmtTabLayout2.setSelectedTabIndicatorHeight(DuxUnitExtensionKt.dp2px(34));
            }
            DmtTabLayout dmtTabLayout3 = this.r;
            if (dmtTabLayout3 != null) {
                dmtTabLayout3.setSelectedTabIndicatorRadius(DuxUnitExtensionKt.dp2px(7));
            }
            DmtTabLayout dmtTabLayout4 = this.r;
            if (dmtTabLayout4 != null) {
                dmtTabLayout4.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060e54));
            }
            DmtTabLayout dmtTabLayout5 = this.r;
            if (dmtTabLayout5 != null) {
                dmtTabLayout5.setSelectedTabHorizontalPadding(DuxUnitExtensionKt.dp2px(1));
            }
            DmtTabLayout dmtTabLayout6 = this.r;
            if (dmtTabLayout6 != null) {
                dmtTabLayout6.setSelectedTabIndicatorBottomPadding(DuxUnitExtensionKt.dp2px(1));
            }
            DmtTabLayout dmtTabLayout7 = this.r;
            if (dmtTabLayout7 != null) {
                dmtTabLayout7.setCustomTabViewResId(R.layout.__res_0x7f0d15fd);
            }
            DmtTabLayout dmtTabLayout8 = this.r;
            if (dmtTabLayout8 != null) {
                dmtTabLayout8.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0e2w
                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabReselected(DmtTabLayout.Tab tab) {
                    }

                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    }

                    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                    public final void onTabSelected(DmtTabLayout.Tab tab) {
                        int i;
                        MutableLiveData<Integer> mutableLiveData = this.a.X3().a;
                        boolean z5 = false;
                        if (tab != null && tab.getPosition() == 1) {
                            i = 11;
                        } else {
                            i = 10;
                        }
                        mutableLiveData.postValue(Integer.valueOf(i));
                        if (tab != null && tab.getPosition() == 1) {
                            z5 = true;
                        }
                        if (z5) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                            alphaAnimation.setDuration(200L);
                            alphaAnimation.setFillAfter(true);
                            final HotSearchCommentActivity hotSearchCommentActivity = this.a;
                            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0e30
                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationRepeat(Animation animation) {
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationStart(Animation animation) {
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    View view = hotSearchCommentActivity.f10418m;
                                    if (view != null) {
                                        view.setVisibility(8);
                                    }
                                    View view2 = hotSearchCommentActivity.p;
                                    if (view2 != null) {
                                        view2.setVisibility(8);
                                    }
                                    NoScrollViewPager noScrollViewPager4 = hotSearchCommentActivity.s;
                                    if (noScrollViewPager4 != null) {
                                        noScrollViewPager4.setPadding(0, 0, 0, 0);
                                    }
                                }
                            });
                            View view = this.a.f10418m;
                            if (view != null) {
                                view.startAnimation(alphaAnimation);
                            }
                            View view2 = this.a.p;
                            if (view2 != null) {
                                view2.startAnimation(alphaAnimation);
                                return;
                            }
                            return;
                        }
                        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation2.setDuration(200L);
                        alphaAnimation2.setFillAfter(true);
                        final HotSearchCommentActivity hotSearchCommentActivity2 = this.a;
                        alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0e2x
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                                View view3 = hotSearchCommentActivity2.f10418m;
                                if (view3 != null) {
                                    view3.setVisibility(0);
                                }
                                View view4 = hotSearchCommentActivity2.p;
                                if (view4 != null) {
                                    view4.setVisibility(0);
                                }
                                NoScrollViewPager noScrollViewPager4 = hotSearchCommentActivity2.s;
                                if (noScrollViewPager4 != null) {
                                    noScrollViewPager4.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(56));
                                }
                            }
                        });
                        View view3 = this.a.f10418m;
                        if (view3 != null) {
                            view3.startAnimation(alphaAnimation2);
                        }
                        View view4 = this.a.p;
                        if (view4 == null) {
                            return;
                        }
                        view4.startAnimation(alphaAnimation2);
                    }
                });
            }
            DmtTabLayout dmtTabLayout9 = this.r;
            if (dmtTabLayout9 != null) {
                dmtTabLayout9.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0e2z
                    @Override // X.InterfaceC1214170ham
                    public final void LIZ(DmtTabLayout.Tab tab) {
                        if (tab.getPosition() == 0) {
                            HotSearchCommentActivity hotSearchCommentActivity = this.a;
                            hotSearchCommentActivity.c4("click", "ai_summary", hotSearchCommentActivity.Y3());
                        } else {
                            HotSearchCommentActivity hotSearchCommentActivity2 = this.a;
                            hotSearchCommentActivity2.c4("click", hotSearchCommentActivity2.Y3(), "ai_summary");
                        }
                        tab.LIZIZ();
                    }
                });
            }
            final NoScrollViewPager noScrollViewPager4 = this.s;
            if (noScrollViewPager4 != null) {
                noScrollViewPager4.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0e2y
                    public int a;
                    public boolean b;

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f2, int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        if (i == 1) {
                            this.b = true;
                            this.a = noScrollViewPager4.getCurrentItem();
                            return;
                        }
                        if (i != 0 || !this.b) {
                            return;
                        }
                        this.b = false;
                        if (this.a == noScrollViewPager4.getCurrentItem()) {
                            return;
                        }
                        if (noScrollViewPager4.getCurrentItem() == 0) {
                            HotSearchCommentActivity hotSearchCommentActivity = this;
                            hotSearchCommentActivity.c4("slide", "ai_summary", hotSearchCommentActivity.Y3());
                        } else {
                            HotSearchCommentActivity hotSearchCommentActivity2 = this;
                            hotSearchCommentActivity2.c4("slide", hotSearchCommentActivity2.Y3(), "ai_summary");
                        }
                        this.a = noScrollViewPager4.getCurrentItem();
                    }
                });
            }
            HotSearchCommentParam hotSearchCommentParam7 = this.u;
            if (hotSearchCommentParam7 != null && Intrinsics.areEqual(hotSearchCommentParam7.getLandViewPoint(), Boolean.TRUE) && (noScrollViewPager = this.s) != null) {
                noScrollViewPager.setCurrentItem(1);
            }
        } else {
            GrayFrameLayout grayFrameLayout = this.q;
            if (grayFrameLayout != null) {
                grayFrameLayout.setVisibility(8);
            }
            if (!Z3()) {
                View viewFindViewById = findViewById(R.id.isn);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                ViewExtensionFunctionsKt.setMargin(findViewById(R.id.kln), 0, 0, 0, 0);
            } else {
                View view = this.f10418m;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }
        X3().e.observe(this, new C03GJ(new ALambdaS904S0100000_20(this, 230)));
        X3().j.observe(this, new C03GJ(new ALambdaS908S0100000_24(this, 509)));
        if (Z3()) {
            Drawable drawable = ContextCompat.getDrawable(this, R.drawable.__res_0x7f082a91);
            if (drawable != null) {
                drawable.setBounds(0, 0, DuxUnitExtensionKt.dp2px(20), DuxUnitExtensionKt.dp2px(20));
            }
            TextView textView5 = this.f10419t;
            if (textView5 != null) {
                textView5.setCompoundDrawables(drawable, null, null, null);
            }
            TextView textView6 = this.f10419t;
            if (textView6 != null) {
                textView6.setCompoundDrawablePadding(DuxUnitExtensionKt.dp2px(4));
            }
            TextView textView7 = this.f10419t;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            HotSearchCommentParam hotSearchCommentParam8 = this.u;
            if (hotSearchCommentParam8 != null && (viewPointCount = hotSearchCommentParam8.getViewPointCount()) != null) {
                int iIntValue = viewPointCount.intValue();
                if (iIntValue > 0) {
                    TextView textView8 = this.f10419t;
                    if (textView8 != null) {
                        textView8.setText("AI为你总结" + iIntValue + "个精炼观点");
                    }
                } else {
                    TextView textView9 = this.f10419t;
                    if (textView9 != null) {
                        textView9.setText("AI为你总结了如下精炼观点");
                    }
                }
            }
            HotSearchCommentParam hotSearchCommentParam9 = this.u;
            if ((hotSearchCommentParam9 == null || hotSearchCommentParam9.getViewPointCount() == null) && (textView2 = this.f10419t) != null) {
                textView2.setText("AI为你总结了如下精炼观点");
            }
            HotSearchCommentParam hotSearchCommentParam10 = this.u;
            if (hotSearchCommentParam10 != null && (discussingPv = hotSearchCommentParam10.getDiscussingPv()) != null) {
                jLongValue = discussingPv.longValue();
            }
            String strLIZ = C859460Xgr.LIZ(jLongValue, this);
            TextView textView10 = (TextView) findViewById(R.id._2_j_res_0x7f0abe47);
            if (strLIZ.length() == 0) {
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
            } else if (textView10 != null) {
                textView10.setText(strLIZ);
            }
        }
        View view2 = this.h;
        if (view2 != null) {
            ViewExKt.LIZJ(((Number) this.B.getValue()).intValue(), view2);
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.setMargins(0, ((Number) this.B.getValue()).intValue(), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
        if (TiktokSkinHelper.isNightMode()) {
            StatusBarUtil.LJ(this, false);
        } else {
            StatusBarUtil.LJ(this, true);
        }
        if (this.x == null) {
            AbstractC859590Xh4 abstractC859590Xh42 = this.j;
            if (abstractC859590Xh42 != null) {
                layoutParams = abstractC859590Xh42.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof AppBarLayout.LayoutParams) && (layoutParams2 = (AppBarLayout.LayoutParams) layoutParams) != null) {
                numValueOf = Integer.valueOf(layoutParams2.getScrollFlags());
            } else {
                numValueOf = null;
            }
            this.x = numValueOf;
        }
        HotSpotAppBarLayout hotSpotAppBarLayout2 = this.i;
        if (hotSpotAppBarLayout2 != null) {
            hotSpotAppBarLayout2.setMHeightChangeListener(new ALambdaS908S0100000_24(this, 507));
        }
        X3().a.observe(this, new C03GJ(new ALambdaS908S0100000_24(this, 508)));
        HotSpotAppBarLayout hotSpotAppBarLayout3 = this.i;
        if (hotSpotAppBarLayout3 != null) {
            hotSpotAppBarLayout3.setMViewPager(this.s);
        }
        HotSpotAppBarLayout hotSpotAppBarLayout4 = this.i;
        if (hotSpotAppBarLayout4 != null) {
            hotSpotAppBarLayout4.setMBgView(this.g);
        }
        HotSpotAppBarLayout hotSpotAppBarLayout5 = this.i;
        if (hotSpotAppBarLayout5 != null) {
            TimonTransmit.android_view_View_post(hotSpotAppBarLayout5, new Runnable() { // from class: X.0e2v
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity r3 = r5.a
                        X.0Xh4 r0 = r3.j
                        r4 = 0
                        if (r0 == 0) goto L63
                        int r0 = r0.getMeasuredHeight()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        int r0 = r1.intValue()
                        if (r0 <= 0) goto L63
                        int r2 = r1.intValue()
                    L19:
                        com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity r0 = r5.a
                        X.0Xgi r0 = r0.X3()
                        androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Integer r0 = (java.lang.Integer) r0
                        if (r0 == 0) goto L31
                        int r1 = r0.intValue()
                        r0 = 11
                        if (r1 == r0) goto L49
                    L31:
                        com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity r0 = r5.a
                        com.ss.android.ugc.aweme.common.widget.GrayFrameLayout r0 = r0.q
                        if (r0 == 0) goto L49
                        int r0 = r0.getMeasuredHeight()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        int r0 = r1.intValue()
                        if (r0 <= 0) goto L49
                        int r4 = r1.intValue()
                    L49:
                        int r2 = r2 + r4
                        r3.v = r2
                        com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity r0 = r5.a
                        com.ss.android.ugc.aweme.hotspot.hotflow.view.HotSpotAppBarLayout r1 = r0.i
                        if (r1 == 0) goto L57
                        X.0e2t r0 = r0.F
                        r1.removeOnOffsetChangedListener(r0)
                    L57:
                        com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity r0 = r5.a
                        com.ss.android.ugc.aweme.hotspot.hotflow.view.HotSpotAppBarLayout r1 = r0.i
                        if (r1 == 0) goto L62
                        X.0e2t r0 = r0.F
                        r1.addOnOffsetChangedListener(r0)
                    L62:
                        return
                    L63:
                        r2 = 200(0xc8, float:2.8E-43)
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1077860e2v.run():void");
                }
            });
        }
        View view3 = this.l;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2332));
        }
        TextView textView11 = this.o;
        if (textView11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView11, new ACListenerS40S0100000_2(this, 2333));
        }
        View viewFindViewById2 = findViewById(R.id.b42);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2334));
        }
        View viewFindViewById3 = findViewById(R.id.b4w);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 2335));
        }
        View viewFindViewById4 = findViewById(R.id.b41);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 2336));
        }
        HotSearchCommentParam hotSearchCommentParam11 = this.u;
        if (hotSearchCommentParam11 != null) {
            strIsGray = hotSearchCommentParam11.isGray();
        } else {
            strIsGray = null;
        }
        if (!Intrinsics.areEqual(strIsGray, ProfileManager.VERSION)) {
            HotSearchCommentParam hotSearchCommentParam12 = this.u;
            if (hotSearchCommentParam12 != null) {
                strIsGray2 = hotSearchCommentParam12.isGray();
            }
            if (!Intrinsics.areEqual(strIsGray2, "true")) {
                z = false;
            }
        }
        GrayFrameLayout grayFrameLayout2 = this.g;
        if (grayFrameLayout2 != null) {
            grayFrameLayout2.setShouldUseGrayStyle(z);
        }
        GrayLinearLayout grayLinearLayout = this.a;
        if (grayLinearLayout != null) {
            grayLinearLayout.setShouldUseGrayStyle(z);
        }
        GrayLinearLayout grayLinearLayout2 = this.n;
        if (grayLinearLayout2 != null) {
            grayLinearLayout2.setShouldUseGrayStyle(z);
        }
        GrayFrameLayout grayFrameLayout3 = this.q;
        if (grayFrameLayout3 != null) {
            grayFrameLayout3.setShouldUseGrayStyle(z);
        }
        GrayFrameLayout grayFrameLayout4 = (GrayFrameLayout) findViewById(R.id.kmj);
        if (grayFrameLayout4 != null) {
            grayFrameLayout4.setShouldUseGrayStyle(z);
        }
        AbstractC859590Xh4 abstractC859590Xh43 = this.j;
        if (abstractC859590Xh43 != null) {
            abstractC859590Xh43.setGray(z);
        }
        C1077980e37.LIZ(HotSpotPageState.ACTIVITY_CREATE, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), HotSearchCommentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void c4(String str, String str2, String str3) {
        String previousPage;
        String hotspotParam;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("from_tab_name", str2);
        eventMapBuilderNewBuilder.appendParam("to_tab_name", str3);
        HotSearchCommentParam hotSearchCommentParam = X3().c;
        String searchParam = null;
        if (hotSearchCommentParam != null) {
            previousPage = hotSearchCommentParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        HotSearchCommentParam hotSearchCommentParam2 = X3().c;
        if (hotSearchCommentParam2 != null) {
            hotspotParam = hotSearchCommentParam2.getHotspotParam();
        } else {
            hotspotParam = null;
        }
        eventMapBuilderNewBuilder.appendParam("hotspot_params", hotspotParam);
        HotSearchCommentParam hotSearchCommentParam3 = X3().c;
        if (hotSearchCommentParam3 != null) {
            searchParam = hotSearchCommentParam3.getSearchParam();
        }
        eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_discussion_tab_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchCommentActivity", "sendTabChangeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
