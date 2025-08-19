package com.ss.android.ugc.aweme.im.search.ui.sub;

import X.C0FF8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1857330yK8;
import X.C559670LqU;
import Y.ACListenerS45S0100000_8;
import Y.AObjectS173S0100000_36;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.ImMsgIndexEvent;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEditSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.search.SpecificMsgView;
import com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity;
import com.ss.android.ugc.aweme.im.search.ui.sub.ImSubSearchActivity;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class ImSubSearchActivity extends ImBaseSearchActivity {
    public static final /* synthetic */ int x = 0;

    /* renamed from: t, reason: collision with root package name */
    public Map<Integer, View> f10889t = new LinkedHashMap();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 798));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 799));
    public final TransmitHandler w;

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1663;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "im_subsearch";
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (ImEditSaveOptExperiment.LIZIZ()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public ImSubSearchActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImSubSearchActivity_<init>_handler");
        this.w = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sea.ui.sub.ImSubSearchActivity", "com_ss_android_ugc_aweme_im_search_ui_sub_ImSubSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sea.ui.sub.ImSubSearchActivity", "com_ss_android_ugc_aweme_im_search_ui_sub_ImSubSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        EnterImSearchParams enterImSearchParams;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (c4().a == 4 && (enterImSearchParams = this.p) != null && enterImSearchParams.getPureUi()) {
            this.w.postDelayed(new Runnable() { // from class: X.0yKI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Z3().requestFocus();
                    C1749930vWu.LJI(2, this.a.Z3());
                }
            }, 200L);
        }
        if (c4().a == 4) {
            long jLJ = C1754620veT.LJ(c4().f);
            if (jLJ > 0) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                C559670LqU c559670LqU = c4().j;
                if (c559670LqU != null) {
                    str = c559670LqU.LJIIJJI;
                } else {
                    str = null;
                }
                c0ff8.LIZ.LIZIZ = str;
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "ImSubSearchActivity-onResume";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(this, 443));
                return;
            }
            C1723450uqC.LIZ().LJIIIIZZ(c4().f, new IRequestListener<Conversation>() { // from class: X.0yKH
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    String name;
                    ConversationCoreInfo coreInfo;
                    Conversation conversation2 = conversation;
                    ImSubSearchActivity imSubSearchActivity = this.a;
                    if (conversation2 != null && (coreInfo = conversation2.getCoreInfo()) != null) {
                        name = coreInfo.getName();
                    } else {
                        name = null;
                    }
                    imSubSearchActivity.d4(name);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity
    public final void initView() {
        String conversationId;
        boolean z;
        boolean z2;
        super.initView();
        if (c4().a == 4) {
            EnterImSearchParams enterImSearchParams = this.p;
            if (enterImSearchParams != null && enterImSearchParams.getPureUi()) {
                IMViewExtKt.LIZJ((View) this.i.getValue(), C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b9));
                IMViewExtKt.LJIIIIZZ((View) this.i.getValue(), C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b8));
                ((ImageView) this.g.getValue()).setVisibility(0);
                ((View) this.h.getValue()).setVisibility(8);
                SpecificMsgView specificMsgView = (SpecificMsgView) this.v.getValue();
                if (specificMsgView != null) {
                    EnterImSearchParams enterImSearchParams2 = this.p;
                    if (enterImSearchParams2 == null || (conversationId = enterImSearchParams2.getConversationId()) == null) {
                        conversationId = "";
                    }
                    specificMsgView.b = conversationId;
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                    if (conversationLJII != null && (conversationLJII.isGroupChat() || conversationLJII.isSingleChat())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    specificMsgView.c = z;
                    if (!z) {
                        specificMsgView.setVisibility(8);
                    } else {
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(specificMsgView.b);
                        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                        if (!ConversationExtKt.LLILL(conversationLJII2) && (ConversationExtKt.LLD(conversationLJII2) || ConversationExtKt.LLILZ(conversationLJII2))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2 || (conversationLJII2 != null && conversationLJII2.isSingleChat())) {
                            ((LinearLayout) specificMsgView.LIZ(R.id.cg)).setWeightSum(2.0f);
                            specificMsgView.LIZ(R.id.j_3).setVisibility(8);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(specificMsgView.LIZ(R.id.j_3), new ACListenerS45S0100000_8(specificMsgView, 80));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(specificMsgView.LIZ(R.id.w6m), new ACListenerS45S0100000_8(specificMsgView, 81));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(specificMsgView.LIZ(R.id.tb8), new ACListenerS45S0100000_8(specificMsgView, 82));
                    }
                }
            } else {
                ((View) this.u.getValue()).setVisibility(0);
                ViewGroup.LayoutParams layoutParams = Z3().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.leftToRight = R.id.e7v;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Z3(), layoutParams2);
            }
            c4().c.observe(this, new AObjectS173S0100000_36(this, 69));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgJumpEvent(ImMsgIndexEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ImEditSaveOptExperiment.LIZIZ()) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "PageFinishEvent start ", null);
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity
    public final View _$_findCachedViewById(int i) {
        if (this.f10889t == null) {
            this.f10889t = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.f10889t).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.f10889t.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void d4(String str) {
        if (str != null && str.length() > 0 && str.length() > 7) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            str = StringBuilderCache.release(sb);
        }
        ((TextView) this.u.getValue()).setText(str);
    }

    @Override // com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        EnterImSearchParams enterImSearchParams;
        String name = ImSubSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (C1754270vdu.LJI().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        super.onCreate(bundle);
        if (c4().a == 4 && (enterImSearchParams = this.p) != null && enterImSearchParams.getPureUi()) {
            KeyboardUtils.LIZJ(this, 5, 15);
        }
        SearchUtils.LJIIIZ("ImSubSearchActivity onCreate");
        C1857330yK8 c1857330yK8 = this.q;
        if (c1857330yK8 != null) {
            c1857330yK8.y = false;
        }
        if (ImEditSaveOptExperiment.LIZIZ()) {
            EventBusWrapper.register(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImSubSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
