package com.ss.android.ugc.aweme.comment.ui;

import X.AbstractC817160Vup;
import X.C0G0D;
import X.C0VSS;
import X.C1053360dPP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C16EO;
import X.C1741480vJH;
import X.C1883590z0U;
import X.C490510J5i;
import X.InterfaceC1741560vJP;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GifEmojiDetailActivity extends AmeSSActivity implements InterfaceC1741560vJP {
    public Map<Integer, View> a = new LinkedHashMap();
    public Emoji b;
    public boolean c;
    public CommentMobParameters d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9017m;
    public boolean n;
    public String o;

    @Override // X.InterfaceC1741560vJP
    public final void LLZZ(String str, List list, boolean z) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void onGetSelfEmojis(List<Emoji> list) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void p(String str, boolean z, List list, List list2) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void r0(List<Emoji> list) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void y3(List<Emoji> list, Emoji emoji, boolean z, String str) {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.c) {
            overridePendingTransition(0, R.anim.__res_0x7f010067);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH.LIZ.LIZ(this);
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ui.GifEmojiDetailActivity", "com_ss_android_ugc_aweme_comment_ui_GifEmojiDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com4.ui.GifEmojiDetailActivity", "com_ss_android_ugc_aweme_comment_ui_GifEmojiDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public GifEmojiDetailActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 350));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 353));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 354));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 355));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 351));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 349));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 352));
        this.f9017m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 194));
    }

    public final void X3(boolean z) {
        int i;
        if (this.n ^ z) {
            TextView textView = (TextView) this.k.getValue();
            if (z) {
                i = R.string.__res_0x7f112afe;
            } else {
                i = R.string.__res_0x7f112ab3;
            }
            textView.setText(i);
            this.n = z;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void toggleCollectState(final View view) {
        String enterFrom;
        String groupId;
        String commentId;
        String uri;
        List<String> urlList;
        String enterFrom2;
        Emoji emoji;
        String string;
        String string2;
        String groupId2;
        String enterFrom3;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        String str = "";
        String groupId3 = null;
        if (!AccountProxyService.userService().isLogin()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            CommentMobParameters commentMobParameters = this.d;
            if (commentMobParameters != null && (enterFrom3 = commentMobParameters.getEnterFrom()) != null) {
                str = enterFrom3;
            }
            C0VSS c0vss = new C0VSS();
            CommentMobParameters commentMobParameters2 = this.d;
            if (commentMobParameters2 != null) {
                groupId2 = commentMobParameters2.getGroupId();
            } else {
                groupId2 = null;
            }
            c0vss.LIZ.putString("group_id", groupId2);
            CommentMobParameters commentMobParameters3 = this.d;
            if (commentMobParameters3 != null) {
                groupId3 = commentMobParameters3.getGroupId();
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(groupId3));
            AccountProxyService.showLogin(currentActivity, str, "like_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.05Oa
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.toggleCollectState(view);
                }
            });
            return;
        }
        Emoji emoji2 = this.b;
        if (emoji2 != null) {
            ((DmtStatusView) this.h.getValue()).showLoading();
            if (this.n) {
                EmojiServiceProxy.get().LJIILLIIL();
                C1741480vJH.LIZ.LJII(emoji2);
                return;
            }
            UrlModel animateUrl = emoji2.getAnimateUrl();
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            CommentMobParameters commentMobParameters4 = this.d;
            if (commentMobParameters4 != null) {
                enterFrom = commentMobParameters4.getEnterFrom();
            } else {
                enterFrom = null;
            }
            CommentMobParameters commentMobParameters5 = this.d;
            if (commentMobParameters5 != null) {
                groupId = commentMobParameters5.getGroupId();
            } else {
                groupId = null;
            }
            CommentMobParameters commentMobParameters6 = this.d;
            if (commentMobParameters6 != null) {
                commentId = commentMobParameters6.getCommentId();
            } else {
                commentId = null;
            }
            EmojiBusinessMobHelper.LJIILIIL(false, enterFrom, groupId, commentId, "", "", Long.valueOf(emoji2.getId()), "click", EmojiBusinessMobHelper.LJFF(emoji2.getEmojiType(), null, null), "single_click");
            EmojiServiceProxy.get().LJIILLIIL();
            C1741480vJH c1741480vJH = C1741480vJH.LIZ;
            long id = emoji2.getId();
            if (animateUrl != null) {
                uri = animateUrl.getUri();
                urlList = animateUrl.getUrlList();
            } else {
                uri = null;
                urlList = null;
            }
            String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(C0G0D.LIZ(urlList));
            long resourcesId = emoji2.getResourcesId();
            int stickerType = emoji2.getStickerType();
            CommentMobParameters commentMobParameters7 = this.d;
            if (commentMobParameters7 == null || (enterFrom2 = commentMobParameters7.getEnterFrom()) == null) {
                enterFrom2 = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("emoji_type", EmojiBusinessMobHelper.LJFF(emoji2.getEmojiType(), null, null));
            linkedHashMap.put("enter_method", "single_click");
            Emoji emoji3 = this.b;
            if ((emoji3 == null || (string = emoji3.getSingleHeyCanId()) == null) && ((emoji = this.b) == null || (string = Long.valueOf(emoji.getId()).toString()) == null)) {
                string = "";
            }
            linkedHashMap.put("emoji_id", string);
            Emoji emoji4 = this.b;
            if (emoji4 != null && (string2 = Long.valueOf(emoji4.getResourcesId()).toString()) != null) {
                str = string2;
            }
            linkedHashMap.put("emoji_set_id", str);
            c1741480vJH.LJ(stickerType, id, resourcesId, uri, str2, enterFrom2, linkedHashMap, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Emoji emoji;
        String str;
        Emoji emoji2;
        UrlModel animateUrl;
        int iIntValue;
        int iIntValue2;
        Emoji next;
        Configuration configuration;
        String name = GifEmojiDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.e = getIntent().getBooleanExtra("isLandscape", false);
        Resources resources = getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null && configuration.screenWidthDp > configuration.screenHeightDp) {
            this.e = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, !this.e ? 1 : 0);
        this.c = getIntent().getBooleanExtra("withZoomAnimation", false);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d03ff);
        Serializable serializableExtra = getIntent().getSerializableExtra("gif_emoji");
        if (serializableExtra instanceof Emoji) {
            emoji = (Emoji) serializableExtra;
        } else {
            emoji = null;
        }
        this.b = emoji;
        if (emoji != null && emoji.getId() <= 0) {
            EmojiServiceProxy.get().LJIILLIIL();
            Iterator<Emoji> it = C1741480vJH.LIZ.LJIIJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next, this.b)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Emoji emoji3 = next;
            if (emoji3 == null) {
                emoji3 = this.b;
            }
            this.b = emoji3;
        }
        ((View) this.g.getValue()).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        ((DmtStatusView) this.h.getValue()).setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        ((AbstractC817160Vup) this.i.getValue()).setTitle(R.string.__res_0x7f112ad4);
        ((TextTitleBar) this.i.getValue()).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0dkx
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.finish();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.k.getValue(), new ACListenerS40S0100000_2(this, 1630));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f.getValue(), new ACListenerS40S0100000_2(this, 1631));
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH c1741480vJH = C1741480vJH.LIZ;
        X3(c1741480vJH.LJIILIIL(this.b));
        Emoji emoji4 = this.b;
        if (emoji4 != null && emoji4.getAnimateUrl() != null && (emoji2 = this.b) != null && (animateUrl = emoji2.getAnimateUrl()) != null) {
            if (this.e) {
                iIntValue = ((Number) this.f9017m.getValue()).intValue();
            } else {
                iIntValue = ((Number) this.l.getValue()).intValue();
            }
            if (this.e) {
                iIntValue2 = ((Number) this.f9017m.getValue()).intValue();
            } else {
                iIntValue2 = ((Number) this.l.getValue()).intValue();
            }
            Emoji emoji5 = this.b;
            Intrinsics.checkNotNull(emoji5);
            int width = emoji5.getWidth();
            Emoji emoji6 = this.b;
            Intrinsics.checkNotNull(emoji6);
            int height = emoji6.getHeight();
            if (width == 0 || height == 0) {
                Integer width2 = animateUrl.getWidth();
                Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                width = width2.intValue();
                Integer height2 = animateUrl.getHeight();
                Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                height = height2.intValue();
            }
            if (width > height) {
                iIntValue2 = (height * iIntValue) / width;
            } else if (height > width) {
                iIntValue = (width * iIntValue2) / height;
            }
            ViewGroup.LayoutParams layoutParams = ((View) this.j.getValue()).getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            layoutParams.height = iIntValue2;
            layoutParams.width = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.j.getValue(), layoutParams);
            LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) this.j.getValue());
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZIZ = animateUrl;
            loadParams.LIZLLL = iIntValue;
            loadParams.LJ = iIntValue2;
            loadParams.LJI = true;
            C1883590z0U.LIZIZ(builder.LIZ());
        }
        EmojiServiceProxy.get().LJIILLIIL();
        c1741480vJH.LIZIZ(this);
        if (this.c) {
            C490510J5i.LIZIZ(this, null);
        }
        this.d = (CommentMobParameters) getIntent().getSerializableExtra("commentMobParameters");
        String stringExtra = getIntent().getStringExtra("enter_from");
        this.o = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            String str2 = this.o;
            if (this.n) {
                str = "remove";
            } else {
                str = "collect";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("button_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_comment_emoji_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "com.ss.android.ugc.aweme.social.statistics.CommentGifStatistics", "sendCommentGifShowButton", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
        if (!TiktokSkinHelper.isNightMode()) {
            ((AppCompatTextView) this.k.getValue()).setBackgroundResource(R.drawable.__res_0x7f0807f3);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GifEmojiDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC1741560vJP
    public final void C3(String str, List list, boolean z) {
        Emoji emoji;
        ((DmtStatusView) this.h.getValue()).reset();
        if (z || Intrinsics.areEqual(str, getString(R.string.__res_0x7f112ab7))) {
            X3(true);
            if (list != null && (emoji = (Emoji) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                this.b = emoji;
            }
        }
        if (!TextUtils.isEmpty(this.o)) {
            C1053360dPP.LIZ(this.o, "collect");
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void l(String str, List list, boolean z) {
        ((DmtStatusView) this.h.getValue()).reset();
        if (z) {
            X3(false);
        }
        if (!TextUtils.isEmpty(this.o)) {
            C1053360dPP.LIZ(this.o, "remove");
        }
    }
}
