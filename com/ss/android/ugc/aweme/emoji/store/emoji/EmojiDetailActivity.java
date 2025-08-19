package com.ss.android.ugc.aweme.emoji.store.emoji;

import X.AbstractActivityC1297010jkO;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1741860vJt;
import X.C1746130vQm;
import X.C1844710xzm;
import X.C1883590z0U;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.ATListenerS626S0100000_20;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiMoreDialog;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class EmojiDetailActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int r = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 114));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 112));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 109));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 110));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 111));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 107));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 108));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 113));
    public Long j;
    public UrlModel k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public long f9698m;
    public String n;
    public ResourceInfo o;
    public boolean p;
    public EmojiMoreDialog q;

    public final DmtTextView X3() {
        return (DmtTextView) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.p) {
            Z3();
            this.p = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.em.emo11", "com_ss_android_ugc_aweme_emoji_store_emoji_EmojiDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.em.emo11", "com_ss_android_ugc_aweme_emoji_store_emoji_EmojiDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        Resources resource;
        X3().setVisibility(0);
        ResourceInfo resourceInfo = this.o;
        if (resourceInfo != null && (resource = resourceInfo.getResource()) != null && resource.isAdd()) {
            X3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060198));
            X3().setText(getString(R.string.__res_0x7f112b18));
            X3().setSelected(true);
        } else {
            X3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.ConstTextInverse));
            X3().setText(getString(R.string.__res_0x7f112b16));
            X3().setSelected(false);
        }
    }

    public final void Y3() {
        String iconUrl;
        Resources resource;
        Resources resource2;
        ((View) this.f.getValue()).setVisibility(0);
        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) this.g.getValue());
        ResourceInfo resourceInfo = this.o;
        String displayName = null;
        if (resourceInfo != null && (resource2 = resourceInfo.getResource()) != null) {
            iconUrl = resource2.getIconUrl();
        } else {
            iconUrl = null;
        }
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZJ = iconUrl;
        loadParams.LJI = true;
        C1883590z0U.LIZIZ(builder.LIZ());
        if (!TextUtils.isEmpty(this.l)) {
            ((View) this.e.getValue()).setVisibility(0);
            ((TextView) this.e.getValue()).setText(this.l);
        } else {
            ((View) this.e.getValue()).setVisibility(8);
        }
        TextView textView = (TextView) this.h.getValue();
        ResourceInfo resourceInfo2 = this.o;
        if (resourceInfo2 != null && (resource = resourceInfo2.getResource()) != null) {
            displayName = resource.getDisplayName();
        }
        textView.setText(displayName);
        Z3();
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

    @Subscribe
    public final void onStoreEmojiChange(C1741860vJt c1741860vJt) {
        Integer numValueOf;
        Resources resource;
        Resources resource2;
        Long lValueOf = null;
        if (c1741860vJt != null) {
            lValueOf = Long.valueOf(c1741860vJt.LIZ);
        }
        if (Intrinsics.areEqual(lValueOf, this.j) && c1741860vJt != null && (numValueOf = Integer.valueOf(c1741860vJt.LIZIZ)) != null) {
            if (numValueOf.intValue() == 1) {
                ResourceInfo resourceInfo = this.o;
                if (resourceInfo != null && (resource2 = resourceInfo.getResource()) != null) {
                    resource2.setAdd(true);
                }
                this.p = true;
                return;
            }
            if (numValueOf.intValue() != 2) {
                return;
            }
            ResourceInfo resourceInfo2 = this.o;
            if (resourceInfo2 != null && (resource = resourceInfo2.getResource()) != null) {
                resource.setAdd(false);
            }
            this.p = true;
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        UrlModel urlModel;
        C1746130vQm c1746130vQmUserFrescoImCache;
        String name = EmojiDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f68);
        ((DuxButtonTitleBar) this.b.getValue()).getStartBtn().setImageResource(R.drawable.__res_0x7f081841);
        ((DuxButtonTitleBar) this.b.getValue()).getEndBtn().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((DuxButtonTitleBar) this.b.getValue()).getStartBtn(), new ACListenerS40S0100000_2(this, 1955));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), new ACListenerS57S0100000_20(this, 84));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(X3(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.emoji.store.emoji.EmojiDetailActivity$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, EmojiDetailActivity$initListener$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(EmojiDetailActivity$initListener$3 emojiDetailActivity$initListener$3, View view) {
                Resources resource;
                String simpleName = null;
                if (!emojiDetailActivity$initListener$3.a.X3().isSelected()) {
                    EmojiDetailActivity emojiDetailActivity = emojiDetailActivity$initListener$3.a;
                    ResourceInfo resourceInfo = emojiDetailActivity.o;
                    if (resourceInfo != null) {
                        resource = resourceInfo.getResource();
                    } else {
                        resource = null;
                    }
                    StoreManager.LIZ(new ALambdaS904S0100000_20(emojiDetailActivity$initListener$3.a, 115), emojiDetailActivity, resource, "emoji_preview", true, 0);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(emojiDetailActivity$initListener$3.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.em.EmojiDetailActivity$initListener$3", "com_ss_android_ugc_aweme_emoji_store_emoji_EmojiDetailActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(X3(), new ATListenerS626S0100000_20(this, 9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f.getValue(), new ACListenerS57S0100000_20(this, 85));
        Serializable serializableExtra = getIntent().getSerializableExtra("emoji_url_model");
        if (serializableExtra instanceof UrlModel) {
            urlModel = (UrlModel) serializableExtra;
        } else {
            urlModel = null;
        }
        this.k = urlModel;
        this.j = Long.valueOf(getIntent().getLongExtra("emoji_resources_id", 0L));
        this.l = getIntent().getStringExtra("emoji_desc_name");
        this.f9698m = getIntent().getLongExtra("emoji_image_id", 0L);
        this.n = getIntent().getStringExtra("emoji_animate_url");
        boolean z = true;
        StoreManager.LJ(CollectionsKt__CollectionsKt.mutableListOf(this.j).toString(), new ALambdaS904S0100000_20(this, 114));
        EventBusWrapper.register(this);
        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) this.d.getValue());
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LJI = true;
        loadParams.LIZIZ = this.k;
        IIMInternalService.Companion.getClass();
        IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
        if (imMainProxy == null || (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) == null || !c1746130vQmUserFrescoImCache.LIZ) {
            z = false;
        }
        builder.LIZIZ(z);
        C1883590z0U.LIZIZ(builder.LIZ());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EmojiDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
