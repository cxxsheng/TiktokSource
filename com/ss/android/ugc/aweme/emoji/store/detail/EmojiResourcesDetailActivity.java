package com.ss.android.ugc.aweme.emoji.store.detail;

import X.AbstractActivityC1297010jkO;
import X.C08QF;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1474605jB;
import X.C1737650vD6;
import X.C1740710vI2;
import X.C1740800vIB;
import X.C1740940vIP;
import X.C1741860vJt;
import X.C1742300vKb;
import X.C1742570vL2;
import X.C1746130vQm;
import X.C1844710xzm;
import X.C1883590z0U;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0200000_34;
import Y.ACListenerS71S0100000_34;
import Y.ATListenerS640S0100000_34;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class EmojiResourcesDetailActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int I = 0;
    public C1737650vD6 B;
    public Long b;
    public int c;
    public boolean d;
    public String e;
    public String f;
    public ResourceInfo g;
    public boolean h;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 102));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 104));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 105));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 103));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9696m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 100));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 94));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 97));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 95));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 96));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 90));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 86));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9697t = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 87));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 88));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 91));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 89));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 85));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 99));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 93));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 101));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 98));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 106));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 92));
    public final ArrayList<String> F = new ArrayList<>();
    public final ArrayList<String> G = new ArrayList<>();
    public final ArrayList<String> H = new ArrayList<>();

    static {
        new C1742300vKb();
    }

    public final DmtTextView X3() {
        return (DmtTextView) this.q.getValue();
    }

    public final DmtTextView Y3() {
        return (DmtTextView) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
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

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Resources resource;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.h) {
            ResourceInfo resourceInfo = this.g;
            if (resourceInfo != null) {
                resource = resourceInfo.getResource();
            } else {
                resource = null;
            }
            c4(resource);
            this.h = false;
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.de.emo16", "com_ss_android_ugc_aweme_emoji_store_detail_EmojiResourcesDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.de.emo16", "com_ss_android_ugc_aweme_emoji_store_detail_EmojiResourcesDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[PHI: r0
      0x00b2: PHI (r0v26 com.ss.android.ugc.aweme.emoji.shop.ResourceInfo) = (r0v22 com.ss.android.ugc.aweme.emoji.shop.ResourceInfo), (r0v27 com.ss.android.ugc.aweme.emoji.shop.ResourceInfo) binds: [B:23:0x00b0, B:20:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initData() {
        /*
            r10 = this;
            java.lang.String r0 = "enter_resource_detail_perf"
            X.C1742570vL2.LIZJ(r0)
            android.content.Intent r1 = r10.getIntent()
            java.lang.String r0 = "is_group_chat"
            r2 = 0
            boolean r0 = r1.getBooleanExtra(r0, r2)
            r10.d = r0
            android.content.Intent r0 = r10.getIntent()
            android.os.Bundle r1 = r0.getExtras()
            r9 = 0
            if (r1 == 0) goto Le3
            java.lang.String r0 = "conversation_id"
            java.lang.String r0 = r1.getString(r0)
        L23:
            r10.e = r0
            android.content.Intent r1 = r10.getIntent()
            java.lang.String r0 = "call_type"
            int r0 = r1.getIntExtra(r0, r2)
            r10.c = r0
            android.content.Intent r0 = r10.getIntent()
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto Le0
            java.lang.String r0 = "chat_type"
            java.lang.String r0 = r1.getString(r0)
        L41:
            r10.f = r0
            android.content.Intent r4 = r10.getIntent()
            java.lang.String r3 = "id"
            r0 = 0
            long r0 = r4.getLongExtra(r3, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r10.b = r0
            if (r0 == 0) goto Lb5
            long r3 = r0.longValue()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.emoji.store.detail.ResourceDetailPreloadHelper.LIZ
            java.util.LinkedList<com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources> r0 = X.C1741020vIX.LIZJ
            java.util.Iterator r1 = r0.iterator()
        L63:
            boolean r0 = r1.hasNext()
            r7 = 1
            if (r0 == 0) goto Lde
            java.lang.Object r8 = r1.next()
            r0 = r8
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r0
            long r5 = r0.getId()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L63
        L79:
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r8 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r8
            if (r8 == 0) goto L9c
            com.ss.android.ugc.aweme.emoji.shop.ResourceInfo r0 = new com.ss.android.ugc.aweme.emoji.shop.ResourceInfo
            r0.<init>()
            r0.setResource(r8)
            java.util.LinkedHashMap<com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources, java.util.List<com.ss.android.ugc.aweme.emoji.model.Emoji>> r1 = X.C1741020vIX.LIZIZ
            java.lang.Object r1 = r1.get(r8)
            java.util.List r1 = (java.util.List) r1
            r0.setEmojiList(r1)
            java.util.List r1 = r0.getEmojiList()
            if (r1 == 0) goto L9c
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Lb2
        L9c:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.emoji.store.detail.ResourceDetailPreloadHelper.LIZ
            java.lang.Object r1 = r0.getValue()
            android.util.LruCache r1 = (android.util.LruCache) r1
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.emoji.shop.ResourceInfo r0 = (com.ss.android.ugc.aweme.emoji.shop.ResourceInfo) r0
            if (r0 == 0) goto Lc6
            if (r0 == 0) goto Lc6
        Lb2:
            r10.a4(r0)
        Lb5:
            kotlin.Lazy r0 = r10.f9696m
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.emoji.store.detail.EmojiNestedScrollView r1 = (com.ss.android.ugc.aweme.emoji.store.detail.EmojiNestedScrollView) r1
            X.0vKc r0 = new X.0vKc
            r0.<init>()
            r1.setOnScrollChange(r0)
            return
        Lc6:
            java.lang.Long[] r1 = new java.lang.Long[r7]
            java.lang.Long r0 = r10.b
            r1[r2] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            java.lang.String r2 = r0.toString()
            kotlin.jvm.internal.ALambdaS59S0100100_34 r1 = new kotlin.jvm.internal.ALambdaS59S0100100_34
            r0 = 0
            r1.<init>(r10, r3, r0)
            com.ss.android.ugc.aweme.emoji.store.StoreManager.LJ(r2, r1)
            goto Lb5
        Lde:
            r8 = r9
            goto L79
        Le0:
            r0 = r9
            goto L41
        Le3:
            r0 = r9
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity.initData():void");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        initData();
    }

    public static void Z3(String str) {
        String uid;
        if (Intrinsics.areEqual(str, C1740940vIP.LIZIZ().getSecUid())) {
            uid = C1740940vIP.LIZIZ().getUid();
        } else {
            uid = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C1740710vI2.LIZJ(), "aweme://user/profile/");
        smartRouteBuildRoute.withParam("uid", uid);
        smartRouteBuildRoute.withParam("sec_user_id", str);
        smartRouteBuildRoute.withParam("enter_from", "author_list_detail");
        smartRouteBuildRoute.open();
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
        if (Intrinsics.areEqual(lValueOf, this.b) && c1741860vJt != null && (numValueOf = Integer.valueOf(c1741860vJt.LIZIZ)) != null) {
            if (numValueOf.intValue() == 1) {
                ResourceInfo resourceInfo = this.g;
                if (resourceInfo != null && (resource2 = resourceInfo.getResource()) != null) {
                    resource2.setAdd(true);
                }
                this.h = true;
                return;
            }
            if (numValueOf.intValue() != 2) {
                return;
            }
            ResourceInfo resourceInfo2 = this.g;
            if (resourceInfo2 != null && (resource = resourceInfo2.getResource()) != null) {
                resource.setAdd(false);
            }
            this.h = true;
        }
    }

    public final void c4(Resources resources) {
        X3().setVisibility(0);
        if (resources != null && resources.isAdd()) {
            X3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060198));
            X3().setText(getString(R.string.__res_0x7f112b18));
            X3().setSelected(false);
            X3().setClickable(true);
            X3().setBackground(getBaseContext().getDrawable(R.drawable.__res_0x7f081bf0));
            C1474605jB.LIZIZ(X3(), getString(R.string.__res_0x7f112b19));
            return;
        }
        X3().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.ConstTextInverse));
        X3().setText(getString(R.string.__res_0x7f112b16));
        X3().setSelected(false);
        X3().setClickable(true);
        X3().setBackground(getBaseContext().getDrawable(R.drawable.__res_0x7f081bee));
        C1474605jB.LIZIZ(X3(), getString(R.string.__res_0x7f112b17));
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0vGA] */
    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = EmojiResourcesDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1742570vL2.LIZLLL("enter_resource_detail_perf");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f8d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.i.getValue(), new ACListenerS40S0100000_2(this, 1954));
        ((RecyclerView) this.y.getValue()).setLayoutManager(new GridLayoutManager(this, 4));
        C1737650vD6 c1737650vD6 = new C1737650vD6(new C08QF() { // from class: X.0vGA
            @Override // X.C08QF
            public final void LIZ(int i, View view, Emoji emoji) {
                boolean z;
                int i2;
                Intrinsics.checkNotNullParameter(view, "view");
                if (emoji == null) {
                    return;
                }
                C1739040vFL c1739040vFL = new C1739040vFL();
                C1739000vFH c1739000vFH = c1739040vFL.LIZ;
                c1739000vFH.LIZ = "store_emoji_detail";
                if (this.LIZ.c == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1739000vFH.LIZIZ = z;
                c1739040vFL.LIZ("store");
                C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
                c1739000vFH2.LIZLLL = "single_click";
                EmojiResourcesDetailActivity emojiResourcesDetailActivity = this.LIZ;
                String str = emojiResourcesDetailActivity.f;
                if (str == null) {
                    str = "";
                }
                c1739000vFH2.LJIIJ = str;
                c1739000vFH2.LJIIIIZZ = emojiResourcesDetailActivity.e;
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZLLL = emoji;
                if (emoji.getStickerType() == 19) {
                    i2 = 25;
                } else {
                    i2 = 4;
                }
                C1739530vG8 c1739530vG8 = new C1739530vG8(view, baseEmoji, c1739000vFH2, i2);
                c1739530vG8.LJ = i % EmojiColumnsHelper.LIZLLL(0, 0);
                c1739530vG8.LJIILIIL = "long_press_emoji_detail_emoji";
                c1739530vG8.LJIIJ = true;
                ((PopHelper) this.LIZ.C.getValue()).LIZ(c1739530vG8);
            }
        }, (RecyclerView) this.y.getValue());
        this.B = c1737650vD6;
        c1737650vD6.setShowFooter(false);
        ((RecyclerView) this.y.getValue()).setAdapter(this.B);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.r.getValue(), new ACListenerS71S0100000_34(this, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(X3(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity.onCreate.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                boolean z;
                Resources resource;
                boolean z2;
                Resources resource2;
                List<Emoji> stickerList;
                Resources resource3;
                Resources resource4;
                Resources resource5;
                Resources resource6;
                ResourceInfo resourceInfo = EmojiResourcesDetailActivity.this.g;
                if (resourceInfo != null && (resource6 = resourceInfo.getResource()) != null && resource6.isAdd()) {
                    z = true;
                } else {
                    z = false;
                }
                String simpleName = null;
                if (z) {
                    ResourceInfo resourceInfo2 = EmojiResourcesDetailActivity.this.g;
                    if (resourceInfo2 != null && (resource5 = resourceInfo2.getResource()) != null && resource5.getStickerType() == 19) {
                        DuxToast.showText(EmojiResourcesDetailActivity.this, R.string.__res_0x7f112b22);
                    } else {
                        ResourceInfo resourceInfo3 = EmojiResourcesDetailActivity.this.g;
                        if (resourceInfo3 != null) {
                            resource4 = resourceInfo3.getResource();
                        } else {
                            resource4 = null;
                        }
                        StoreManager.LJFF(resource4, new ALambdaS918S0100000_34(EmojiResourcesDetailActivity.this, 24));
                    }
                } else {
                    EmojiResourcesDetailActivity emojiResourcesDetailActivity = EmojiResourcesDetailActivity.this;
                    ResourceInfo resourceInfo4 = emojiResourcesDetailActivity.g;
                    if (resourceInfo4 != null) {
                        resource = resourceInfo4.getResource();
                    } else {
                        resource = null;
                    }
                    EmojiResourcesDetailActivity emojiResourcesDetailActivity2 = EmojiResourcesDetailActivity.this;
                    if (emojiResourcesDetailActivity2.c == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StoreManager.LIZ(new ALambdaS918S0100000_34(emojiResourcesDetailActivity2, 25), emojiResourcesDetailActivity, resource, "emoji_detail", z2, 0);
                    ResourceInfo resourceInfo5 = EmojiResourcesDetailActivity.this.g;
                    if (resourceInfo5 != null && (resource2 = resourceInfo5.getResource()) != null && resource2.getStickerType() == 19) {
                        ResourceInfo resourceInfo6 = EmojiResourcesDetailActivity.this.g;
                        if (resourceInfo6 != null && (resource3 = resourceInfo6.getResource()) != null) {
                            stickerList = resource3.getStickerList();
                        } else {
                            stickerList = null;
                        }
                        EmojiResourcesDetailActivity emojiResourcesDetailActivity3 = EmojiResourcesDetailActivity.this;
                        C1740800vIB.LIZ("emoji_detail", emojiResourcesDetailActivity3.c, emojiResourcesDetailActivity3.d, stickerList);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sto.de.EmojiResourcesDetailActivity$onCreate$5", "com_ss_android_ugc_aweme_emoji_store_detail_EmojiResourcesDetailActivity$onCreate$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(X3(), new ATListenerS640S0100000_34(this, 2));
        initData();
        EventBusWrapper.register(this);
    }

    public final void a4(ResourceInfo resourceInfo) {
        String iconUrl;
        boolean z;
        boolean z2;
        int i;
        String displayName;
        String displayName2;
        final String description;
        Resources resource;
        String avatarUrl;
        String name;
        Resources resource2;
        Author author;
        Resources resource3;
        Author author2;
        String description2;
        String description3;
        Resources resource4;
        Author author3;
        String copyright;
        String copyright2;
        Resources resource5;
        List<Emoji> emojiList;
        Resources resource6;
        Resources resource7;
        Author author4;
        Resources resource8;
        String avatarUrl2;
        String name2;
        Resources resource9;
        Author author5;
        Resources resource10;
        Author author6;
        String strRelease;
        String strRelease2;
        Resources resource11;
        List<Emoji> stickerList;
        String secUid;
        Resources resource12;
        Resources resource13;
        Resources resource14;
        Resources resource15;
        Author author7;
        Resources resource16;
        C1746130vQm c1746130vQmUserFrescoImCache;
        Resources resource17;
        this.g = resourceInfo;
        C1742570vL2.LIZIZ("enter_resource_detail_perf");
        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) this.n.getValue());
        List<Emoji> emojiList2 = null;
        if (resourceInfo != null && (resource17 = resourceInfo.getResource()) != null) {
            iconUrl = resource17.getIconUrl();
        } else {
            iconUrl = null;
        }
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZJ = iconUrl;
        loadParams.LJI = true;
        IIMInternalService.Companion.getClass();
        IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
        if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
            z = true;
        } else {
            z = false;
        }
        builder.LIZIZ(z);
        C1883590z0U.LIZIZ(builder.LIZ());
        ImageView imageView = (ImageView) this.j.getValue();
        if (resourceInfo != null && (resource16 = resourceInfo.getResource()) != null && resource16.getStickerType() == 19) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        if (resourceInfo != null && (resource15 = resourceInfo.getResource()) != null && (author7 = resource15.getAuthor()) != null && author7.getNotFromAweme()) {
            ((ImageView) this.x.getValue()).setVisibility(8);
        } else {
            ((ImageView) this.x.getValue()).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.j.getValue(), new ACListenerS46S0200000_34(resourceInfo, this, 2));
        ((View) this.l.getValue()).setVisibility(8);
        TextView textView = (TextView) this.o.getValue();
        if (resourceInfo != null && (resource14 = resourceInfo.getResource()) != null) {
            displayName = resource14.getDisplayName();
        } else {
            displayName = null;
        }
        textView.setText(displayName);
        DmtTextView dmtTextViewY3 = Y3();
        if (resourceInfo != null && (resource13 = resourceInfo.getResource()) != null) {
            displayName2 = resource13.getDisplayName();
        } else {
            displayName2 = null;
        }
        dmtTextViewY3.setText(displayName2);
        if (resourceInfo != null && (resource12 = resourceInfo.getResource()) != null) {
            description = resource12.getDescription();
        } else {
            description = null;
        }
        final DmtTextView dmtTextView = (DmtTextView) this.p.getValue();
        if (TextUtils.isEmpty(description)) {
            dmtTextView.setVisibility(8);
        } else {
            dmtTextView.setVisibility(0);
            dmtTextView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.05KC
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    dmtTextView.removeOnLayoutChangeListener(this);
                    DmtTextView dmtTextView2 = dmtTextView;
                    this.getClass();
                    int height = dmtTextView2.getHeight();
                    int paddingTop = dmtTextView2.getPaddingTop();
                    int paddingBottom = dmtTextView2.getPaddingBottom();
                    int lineHeight = dmtTextView2.getLineHeight();
                    int i10 = (height - paddingTop) - paddingBottom;
                    int i11 = i10 / lineHeight;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getVisibleLines height=");
                    sb.append(height);
                    sb.append(",lineHeight=");
                    sb.append(lineHeight);
                    sb.append("，visibleHeight=");
                    sb.append(i10);
                    sb.append(",lines=");
                    sb.append(i11);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (1 > i11 || i11 >= 4) {
                        i11 = 2;
                    }
                    dmtTextView2.setMaxLines(i11);
                    dmtTextView.setText(description);
                }
            });
        }
        if (resourceInfo != null) {
            resource = resourceInfo.getResource();
        } else {
            resource = null;
        }
        c4(resource);
        if (resourceInfo != null && (resource8 = resourceInfo.getResource()) != null && resource8.getStickerType() == 19) {
            ResourceInfo resourceInfo2 = this.g;
            if (resourceInfo2 != null && (resource11 = resourceInfo2.getResource()) != null && (stickerList = resource11.getStickerList()) != null && (!stickerList.isEmpty())) {
                Iterator<T> it = stickerList.iterator();
                while (it.hasNext()) {
                    com.ss.android.ugc.aweme.emoji.model.Author author8 = ((Emoji) it.next()).getAuthor();
                    if (author8 != null && (secUid = author8.getSecUid()) != null && !this.F.contains(secUid)) {
                        this.F.add(0, secUid);
                        ArrayList<String> arrayList = this.G;
                        String name3 = author8.getName();
                        String str = "";
                        if (name3 == null) {
                            name3 = "";
                        }
                        arrayList.add(0, name3);
                        ArrayList<String> arrayList2 = this.H;
                        String avatarUrl3 = author8.getAvatarUrl();
                        if (avatarUrl3 != null) {
                            str = avatarUrl3;
                        }
                        arrayList2.add(0, str);
                    }
                }
            }
            int size = this.G.size();
            if (size != 0) {
                if (size != 1) {
                    if (size != 2) {
                        LoadParams.Builder builder2 = new LoadParams.Builder((RemoteImageView) this.s.getValue());
                        String str2 = this.H.get(0);
                        LoadParams loadParams2 = builder2.LIZIZ;
                        loadParams2.LIZJ = str2;
                        loadParams2.LJI = true;
                        C1883590z0U.LIZIZ(builder2.LIZ());
                        LoadParams.Builder builder3 = new LoadParams.Builder((RemoteImageView) this.f9697t.getValue());
                        String str3 = this.H.get(1);
                        LoadParams loadParams3 = builder3.LIZIZ;
                        loadParams3.LIZJ = str3;
                        loadParams3.LJI = true;
                        C1883590z0U.LIZIZ(builder3.LIZ());
                        LoadParams.Builder builder4 = new LoadParams.Builder((RemoteImageView) this.u.getValue());
                        String str4 = this.H.get(2);
                        LoadParams loadParams4 = builder4.LIZIZ;
                        loadParams4.LIZJ = str4;
                        loadParams4.LJI = true;
                        C1883590z0U.LIZIZ(builder4.LIZ());
                        ((ImageView) this.f9697t.getValue()).setVisibility(0);
                        ((ImageView) this.u.getValue()).setVisibility(0);
                        TextView textView2 = (TextView) this.v.getValue();
                        if (this.G.get(0).length() > 6) {
                            StringBuilder sb = StringBuilderCache.get();
                            String str5 = this.G.get(0);
                            Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
                            String strSubstring = str5.substring(0, 6);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append("...等");
                            sb.append(this.G.size());
                            sb.append("位创作者");
                            strRelease2 = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.G.get(0));
                            sb2.append((char) 31561);
                            sb2.append(this.G.size());
                            sb2.append("位创作者");
                            strRelease2 = StringBuilderCache.release(sb2);
                        }
                        textView2.setText(strRelease2);
                    } else {
                        LoadParams.Builder builder5 = new LoadParams.Builder((RemoteImageView) this.s.getValue());
                        String str6 = this.H.get(0);
                        LoadParams loadParams5 = builder5.LIZIZ;
                        loadParams5.LIZJ = str6;
                        loadParams5.LJI = true;
                        C1883590z0U.LIZIZ(builder5.LIZ());
                        LoadParams.Builder builder6 = new LoadParams.Builder((RemoteImageView) this.f9697t.getValue());
                        String str7 = this.H.get(1);
                        LoadParams loadParams6 = builder6.LIZIZ;
                        loadParams6.LIZJ = str7;
                        loadParams6.LJI = true;
                        C1883590z0U.LIZIZ(builder6.LIZ());
                        ((ImageView) this.f9697t.getValue()).setVisibility(0);
                        TextView textView3 = (TextView) this.v.getValue();
                        if (this.G.get(0).length() > 6) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            String str8 = this.G.get(0);
                            Intrinsics.checkNotNullExpressionValue(str8, "get(...)");
                            String strSubstring2 = str8.substring(0, 6);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb3.append(strSubstring2);
                            sb3.append("...等2位创作者");
                            strRelease = StringBuilderCache.release(sb3);
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(this.G.get(0));
                            sb4.append("等2位创作者");
                            strRelease = StringBuilderCache.release(sb4);
                        }
                        textView3.setText(strRelease);
                    }
                } else {
                    LoadParams.Builder builder7 = new LoadParams.Builder((RemoteImageView) this.s.getValue());
                    String str9 = this.H.get(0);
                    LoadParams loadParams7 = builder7.LIZIZ;
                    loadParams7.LIZJ = str9;
                    loadParams7.LJI = true;
                    C1883590z0U.LIZIZ(builder7.LIZ());
                    ((TextView) this.v.getValue()).setText(this.G.get(0));
                }
            } else {
                LoadParams.Builder builder8 = new LoadParams.Builder((RemoteImageView) this.s.getValue());
                ResourceInfo resourceInfo3 = this.g;
                if (resourceInfo3 != null && (resource10 = resourceInfo3.getResource()) != null && (author6 = resource10.getAuthor()) != null) {
                    avatarUrl2 = author6.getAvatarUrl();
                } else {
                    avatarUrl2 = null;
                }
                LoadParams loadParams8 = builder8.LIZIZ;
                loadParams8.LIZJ = avatarUrl2;
                loadParams8.LJI = true;
                C1883590z0U.LIZIZ(builder8.LIZ());
                TextView textView4 = (TextView) this.v.getValue();
                ResourceInfo resourceInfo4 = this.g;
                if (resourceInfo4 != null && (resource9 = resourceInfo4.getResource()) != null && (author5 = resource9.getAuthor()) != null) {
                    name2 = author5.getName();
                } else {
                    name2 = null;
                }
                textView4.setText(name2);
            }
        } else {
            LoadParams.Builder builder9 = new LoadParams.Builder((RemoteImageView) this.s.getValue());
            if (resourceInfo != null && (resource3 = resourceInfo.getResource()) != null && (author2 = resource3.getAuthor()) != null) {
                avatarUrl = author2.getAvatarUrl();
            } else {
                avatarUrl = null;
            }
            LoadParams loadParams9 = builder9.LIZIZ;
            loadParams9.LIZJ = avatarUrl;
            loadParams9.LJI = true;
            C1883590z0U.LIZIZ(builder9.LIZ());
            TextView textView5 = (TextView) this.v.getValue();
            if (resourceInfo != null && (resource2 = resourceInfo.getResource()) != null && (author = resource2.getAuthor()) != null) {
                name = author.getName();
            } else {
                name = null;
            }
            textView5.setText(name);
        }
        if (resourceInfo != null && (resource7 = resourceInfo.getResource()) != null && (author4 = resource7.getAuthor()) != null) {
            description2 = author4.getDescription();
        } else {
            description2 = null;
        }
        if (TextUtils.isEmpty(description2)) {
            ((View) this.w.getValue()).setVisibility(8);
        } else {
            ((View) this.w.getValue()).setVisibility(0);
            TextView textView6 = (TextView) this.w.getValue();
            if (resourceInfo != null && (resource4 = resourceInfo.getResource()) != null && (author3 = resource4.getAuthor()) != null) {
                description3 = author3.getDescription();
            } else {
                description3 = null;
            }
            textView6.setText(description3);
        }
        if (resourceInfo != null && (resource6 = resourceInfo.getResource()) != null) {
            copyright = resource6.getCopyright();
        } else {
            copyright = null;
        }
        if (TextUtils.isEmpty(copyright)) {
            ((View) this.z.getValue()).setVisibility(8);
        } else {
            ((View) this.z.getValue()).setVisibility(0);
            TextView textView7 = (TextView) this.z.getValue();
            String string = getString(R.string.__res_0x7f112acc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            if (resourceInfo != null && (resource5 = resourceInfo.getResource()) != null) {
                copyright2 = resource5.getCopyright();
            } else {
                copyright2 = null;
            }
            Intrinsics.checkNotNull(copyright2);
            objArr[0] = copyright2;
            String str10 = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
            textView7.setText(str10);
        }
        if (resourceInfo != null && (emojiList = resourceInfo.getEmojiList()) != null) {
            Iterator<T> it2 = emojiList.iterator();
            while (it2.hasNext()) {
                ((Emoji) it2.next()).setStickerInfoSource("heycan_collections");
            }
        }
        C1737650vD6 c1737650vD6 = this.B;
        if (c1737650vD6 != null) {
            if (resourceInfo != null) {
                emojiList2 = resourceInfo.getEmojiList();
            }
            c1737650vD6.setData(emojiList2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EmojiResourcesDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
