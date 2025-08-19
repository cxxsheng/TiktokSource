package com.ss.android.ugc.aweme.emoji.aiemoji.generate;

import X.C08T5;
import X.C08T8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1501905na;
import X.C1743020vLl;
import Y.ACListenerS25S0200000_12;
import Y.ACListenerS40S0100000_2;
import Y.AComparatorS78S0000000_25;
import Y.AObjectS183S0100000_48;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class AIEmojiComposeActivity extends AmeActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 6));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 85));
    public C08T8 c;
    public LinearLayout d;
    public View e;
    public View f;
    public DmtStatusView g;
    public DmtStatusView h;
    public View i;
    public DuxTextView j;
    public DuxTextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public AIEmojiRouteParam f9690m;
    public PublishNoLandingStack n;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final AIEmojiViewModel X3() {
        return (AIEmojiViewModel) this.a.getValue();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        AIEmojiViewModel aIEmojiViewModelX3 = X3();
        if (!aIEmojiViewModelX3.f9688m.isEmpty()) {
            aIEmojiViewModelX3.il1(aIEmojiViewModelX3.f9688m);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        AIEmojiViewModel aIEmojiViewModelX3 = X3();
        aIEmojiViewModelX3.getClass();
        IMLog.i("destroy");
        aIEmojiViewModelX3.h.clear();
        QmiHandler.removeMessages2(aIEmojiViewModelX3.el1(), 1);
        QmiHandler.removeMessages2(aIEmojiViewModelX3.el1(), 2);
        QmiHandler.removeMessages2(aIEmojiViewModelX3.el1(), 3);
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.aie.gen24.AIEmojiComposeActivity", "com_ss_android_ugc_aweme_emoji_aiemoji_generate_AIEmojiComposeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.aie.gen24.AIEmojiComposeActivity", "com_ss_android_ugc_aweme_emoji_aiemoji_generate_AIEmojiComposeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        C08T8 c08t8;
        X3().k.setValue(Boolean.valueOf(!X3().fl1()));
        boolean zFl1 = X3().fl1();
        View view = this.e;
        if (view != null) {
            view.setSelected(zFl1);
        }
        List<AiEmoji> listBl1 = X3().bl1();
        for (AiEmoji aiEmoji : listBl1) {
            if (aiEmoji.LJ != zFl1) {
                aiEmoji.LJ = zFl1;
                int iIndexOf = listBl1.indexOf(aiEmoji);
                if (iIndexOf >= 0 && (c08t8 = this.c) != null) {
                    c08t8.notifyItemChanged(iIndexOf, aiEmoji);
                }
            }
        }
        d4();
    }

    public final void d4() {
        List<AiEmoji> listBl1 = X3().bl1();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBl1) {
            if (((AiEmoji) obj).LJ) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        String string = getString(R.string.__res_0x7f110458);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (size > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(" (");
            sb.append(size);
            sb.append(')');
            string = StringBuilderCache.release(sb);
        }
        DuxTextView duxTextView = this.k;
        if (duxTextView != null) {
            duxTextView.setText(string);
        }
    }

    public final void a4() {
        List<AiEmoji> listGl1 = X3().gl1();
        Collection<AiEmoji> collectionValues = X3().l.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((AiEmoji) obj).LJII) {
                arrayList.add(obj);
            }
        }
        for (Object aiEmoji : CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(49)))) {
            int iIndexOf = listGl1.indexOf(aiEmoji);
            if (iIndexOf >= 0) {
                C08T8 c08t8 = this.c;
                if (c08t8 != null) {
                    Intrinsics.checkNotNullParameter(aiEmoji, "aiEmoji");
                    ((ArrayList) c08t8.b).remove(aiEmoji);
                }
                C08T8 c08t82 = this.c;
                if (c08t82 != null) {
                    c08t82.notifyItemRemoved(iIndexOf);
                }
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("indexOf ");
                sb.append(iIndexOf);
                log.d("ch.kb", StringBuilderCache.release(sb));
            }
        }
    }

    public final void showToast(final String str) {
        if (str == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0K4l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxToast.showText(this.a, str);
            }
        });
    }

    public final void Y3(String str) {
        String enterFrom;
        AIEmojiRouteParam aIEmojiRouteParam = this.f9690m;
        if (aIEmojiRouteParam != null) {
            enterFrom = aIEmojiRouteParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        HashMap map = new HashMap();
        if (enterFrom == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        if (!TextUtils.isEmpty(str)) {
            map.put("toast_content", str);
        }
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("ai_generation_failed_toast", map);
    }

    public final void c4(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb setEmojiProgress ");
        sb.append(f);
        IMLog.i(StringBuilderCache.release(sb));
        if (f < 1.0f) {
            DmtStatusView dmtStatusView = this.g;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            DuxTextView duxTextView = this.j;
            if (duxTextView != null) {
                String string = getString(R.string.__res_0x7f11046a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((int) (f * 100));
                sb2.append('%');
                String str = String.format(string, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                duxTextView.setText(str);
                return;
            }
            return;
        }
        a4();
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            return;
        }
        UtilityKotlinExtentionsKt.setVisibilityGone(linearLayout);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AIEmojiRouteParam aIEmojiRouteParam;
        String photoPath;
        Integer numValueOf;
        Float fValueOf;
        PublishNoLandingStack publishNoLandingStack;
        String photoPath2;
        String photoPath3;
        AIEmojiRouteParam aIEmojiRouteParam2;
        String artID;
        String str;
        String name = AIEmojiComposeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f63);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        Serializable serializableExtra = intent.getSerializableExtra("route_param");
        String artID2 = null;
        if (serializableExtra instanceof AIEmojiRouteParam) {
            aIEmojiRouteParam = (AIEmojiRouteParam) serializableExtra;
        } else {
            aIEmojiRouteParam = null;
        }
        this.f9690m = aIEmojiRouteParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb aiEmojiRouteParam photoPath ");
        AIEmojiRouteParam aIEmojiRouteParam3 = this.f9690m;
        if (aIEmojiRouteParam3 != null) {
            photoPath = aIEmojiRouteParam3.getPhotoPath();
        } else {
            photoPath = null;
        }
        sb.append(photoPath);
        IMLog.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ch.kb aiEmojiRouteParam shootCount ");
        AIEmojiRouteParam aIEmojiRouteParam4 = this.f9690m;
        if (aIEmojiRouteParam4 != null) {
            numValueOf = Integer.valueOf(aIEmojiRouteParam4.getShootCount());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ch.kb aiEmojiRouteParam maleProb ");
        AIEmojiRouteParam aIEmojiRouteParam5 = this.f9690m;
        if (aIEmojiRouteParam5 != null) {
            fValueOf = Float.valueOf(aIEmojiRouteParam5.getMaleProb());
        } else {
            fValueOf = null;
        }
        sb3.append(fValueOf);
        IMLog.i(StringBuilderCache.release(sb3));
        AIEmojiRouteParam aIEmojiRouteParam6 = this.f9690m;
        if (aIEmojiRouteParam6 != null) {
            aIEmojiRouteParam6.setPhotoPath(intent.getStringExtra("ai_emoji_photo_path"));
        }
        Serializable serializableExtra2 = intent.getSerializableExtra("publish_no_landing_stack");
        if (serializableExtra2 instanceof PublishNoLandingStack) {
            publishNoLandingStack = (PublishNoLandingStack) serializableExtra2;
        } else {
            publishNoLandingStack = null;
        }
        this.n = publishNoLandingStack;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ch.kb aiEmojiRouteParam ");
        sb4.append(this.f9690m);
        IMLog.i(StringBuilderCache.release(sb4));
        AIEmojiRouteParam aIEmojiRouteParam7 = this.f9690m;
        if (aIEmojiRouteParam7 != null && (photoPath3 = aIEmojiRouteParam7.getPhotoPath()) != null && photoPath3.length() != 0 && (aIEmojiRouteParam2 = this.f9690m) != null && (artID = aIEmojiRouteParam2.getArtID()) != null && artID.length() != 0) {
            overridePendingTransition(0, 0);
            this.e = findViewById(R.id._u);
            this.d = (LinearLayout) findViewById(R.id._q);
            this.g = (DmtStatusView) findViewById(R.id._w);
            this.h = (DmtStatusView) findViewById(R.id.uje);
            this.i = findViewById(R.id.y1p);
            this.l = findViewById(R.id._4p_res_0x7f0a0520);
            View view = this.i;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04gY
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1203504gY.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1203504gY viewOnClickListenerC1203504gY, View view2) {
                        String simpleName;
                        viewOnClickListenerC1203504gY.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(System.currentTimeMillis());
                                sb5.append(",2,");
                                sb5.append(viewOnClickListenerC1203504gY.toString());
                                sb5.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb5.append(simpleName);
                                sb5.append(',');
                                sb5.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb5.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.aie.gen24.AIEmojiComposeActivity$initView$1", "com_ss_android_ugc_aweme_emoji_aiemoji_generate_AIEmojiComposeActivity$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            this.j = (DuxTextView) findViewById(R.id._s);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._r), new ACListenerS40S0100000_2(this, 1949));
            View view2 = this.e;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1950));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._t), new ACListenerS40S0100000_2(this, 1951));
            this.f = findViewById(R.id._i);
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id._o);
            View viewFindViewById = findViewById(R.id._k);
            Intrinsics.checkNotNull(viewFindViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS25S0200000_12(viewFindViewById, this, 2));
            View view3 = this.l;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS25S0200000_12(view3, this, 3));
            }
            View viewFindViewById2 = findViewById(R.id._j);
            this.k = (DuxTextView) findViewById(R.id._h);
            d4();
            Intrinsics.checkNotNull(viewFindViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS25S0200000_12(viewFindViewById2, this, 4));
            View view4 = this.e;
            if (view4 != null) {
                view4.setSelected(X3().fl1());
            }
            DmtStatusView dmtStatusView = this.g;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
            }
            c4(0.0f);
            this.c = new C08T8(new C08T5(new ALambdaS932S0100000_48(this, 81), new ALambdaS932S0100000_48(this, 82)));
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), Math.max(ScreenUtils.getScreenWidth(this) / C1501905na.LIZ(200.0f), 2)));
            recyclerView.setAdapter(this.c);
            recyclerView.setItemAnimator(null);
            final int iLIZ = (int) UtilityKotlinExtentionsKt.LIZ(8.0f);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ) { // from class: X.05VG
                public final int a;

                {
                    this.a = iLIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view5, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view5, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int i = this.a;
                    outRect.left = i / 2;
                    outRect.right = i / 2;
                    outRect.bottom = i;
                }
            });
            AIEmojiViewModel aIEmojiViewModelX3 = X3();
            aIEmojiViewModelX3.j = this.f9690m;
            aIEmojiViewModelX3.k.setValue(Boolean.TRUE);
            ((LiveData) this.b.getValue()).observe(this, new AObjectS183S0100000_48(this, 17));
            X3().getClass();
            FileUtils.LJIIIZ(AiEmoji.LJIIL);
            AIEmojiRouteParam aIEmojiRouteParam8 = this.f9690m;
            if (aIEmojiRouteParam8 != null) {
                X3().kl1(aIEmojiRouteParam8);
            }
            AIEmojiRouteParam aIEmojiRouteParam9 = this.f9690m;
            if (aIEmojiRouteParam9 != null) {
                String enterMethod = aIEmojiRouteParam9.getEnterMethod();
                String enterFrom = aIEmojiRouteParam9.getEnterFrom();
                String displayName = aIEmojiRouteParam9.getDisplayName();
                if (aIEmojiRouteParam9.getShootCount() > 0) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C1743020vLl.LIZ("ai_emoji_edit_page", null, enterMethod, displayName, enterFrom, str, null, aIEmojiRouteParam9.getParamsForActivity());
                return;
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("no photo path or artId: ");
        AIEmojiRouteParam aIEmojiRouteParam10 = this.f9690m;
        if (aIEmojiRouteParam10 != null) {
            photoPath2 = aIEmojiRouteParam10.getPhotoPath();
        } else {
            photoPath2 = null;
        }
        sb5.append(photoPath2);
        sb5.append("  ");
        AIEmojiRouteParam aIEmojiRouteParam11 = this.f9690m;
        if (aIEmojiRouteParam11 != null) {
            artID2 = aIEmojiRouteParam11.getArtID();
        }
        sb5.append(artID2);
        IMLog.LIZJ(StringBuilderCache.release(sb5));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AIEmojiComposeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
