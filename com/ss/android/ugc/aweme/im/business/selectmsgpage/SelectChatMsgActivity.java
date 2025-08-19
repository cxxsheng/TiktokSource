package com.ss.android.ugc.aweme.im.business.selectmsgpage;

import X.ActivityC1738430vEM;
import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1501300p3t;
import X.C1720520ulT;
import X.C1720750ulq;
import X.C1727210uwG;
import X.C1745320vPT;
import X.C558270LoE;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImReportChatStatusBarFixSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class SelectChatMsgActivity extends ActivityC1738430vEM {
    public View h;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "select_message";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivitySlideStyle() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.getConversationId().length() > 0) {
            C1720750ulq c1720750ulq = new C1720750ulq();
            c1720750ulq.LIZJ = this.f.getConversationId();
            EventBus.getDefault().post(c1720750ulq);
        }
        overridePendingTransition(R.anim.__res_0x7f01019e, R.anim.__res_0x7f0101a3);
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.selectmsgpage.SelectChatMsgActivity", "com_ss_android_ugc_aweme_im_business_selectmsgpage_SelectChatMsgActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.selectmsgpage.SelectChatMsgActivity", "com_ss_android_ugc_aweme_im_business_selectmsgpage_SelectChatMsgActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && !sessionInfo.getFromHalfScreen()) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.transparentStatusBar();
            immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
            immersionBarWith.init();
            return;
        }
        String str = C1720520ulT.LIZ;
        if (!C1720520ulT.LIZJ) {
            return;
        }
        modifyStatusBarColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.ActivityC1738430vEM
    public final boolean Z3() {
        ThreadSessionInfo threadSessionInfo;
        ThreadSessionInfo threadSessionInfo2;
        String rootMsgId;
        if (!super.Z3()) {
            return false;
        }
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null) {
            final String conversationId = sessionInfo.getConversationId();
            String selectMsgIds = sessionInfo.getSelectMsgIds();
            if (selectMsgIds == null) {
                selectMsgIds = "";
            }
            List<Message> listLIZJ = C1501300p3t.LIZJ(conversationId);
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                this.f.setSelectMsgList(listLIZJ);
            } else {
                ArrayList arrayList = new ArrayList();
                Long lSafeToLong = null;
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) selectMsgIds, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.next());
                    if (longOrNull != null) {
                        arrayList.add(longOrNull);
                    }
                }
                if (this.f.isThreadChat()) {
                    SessionInfo sessionInfo2 = this.f;
                    String attachedConversationId = null;
                    if ((sessionInfo2 instanceof ThreadSessionInfo) && (threadSessionInfo2 = (ThreadSessionInfo) sessionInfo2) != null && (rootMsgId = threadSessionInfo2.getRootMsgId()) != null) {
                        lSafeToLong = ExtKt.safeToLong(rootMsgId);
                    }
                    SessionInfo sessionInfo3 = this.f;
                    if ((sessionInfo3 instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo3) != null) {
                        attachedConversationId = threadSessionInfo.getAttachedConversationId();
                    }
                    if (CollectionsKt___CollectionsKt.contains(arrayList, lSafeToLong) && lSafeToLong != null && IMExtensionsKt.isNonNullOrEmpty(attachedConversationId)) {
                        arrayList.remove(lSafeToLong);
                        C1745320vPT.LIZ().LIZLLL(attachedConversationId, CollectionsKt__CollectionsKt.arrayListOf(lSafeToLong), new IRequestListener<List<? extends Message>>() { // from class: X.0p3r
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(List<? extends Message> list) {
                                List arrayList2;
                                List<? extends Message> list2 = list;
                                List listLIZJ2 = C1501300p3t.LIZJ(conversationId);
                                if (listLIZJ2 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ2)) == null) {
                                    arrayList2 = new ArrayList();
                                }
                                if (list2 != null) {
                                    for (Object obj : list2) {
                                        if (!arrayList2.contains(obj)) {
                                            arrayList2.add(obj);
                                        }
                                    }
                                }
                                C1501300p3t.LIZIZ(conversationId, arrayList2);
                                EventBusWrapper.post(new C970400bFb(conversationId));
                            }
                        });
                    }
                }
                C1745320vPT.LIZ().LIZLLL(conversationId, arrayList, new IRequestListener<List<? extends Message>>() { // from class: X.0p3s
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list) {
                        List arrayList2;
                        List<? extends Message> list2 = list;
                        List listLIZJ2 = C1501300p3t.LIZJ(conversationId);
                        if (listLIZJ2 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ2)) == null) {
                            arrayList2 = new ArrayList();
                        }
                        if (list2 != null) {
                            for (Object obj : list2) {
                                if (!arrayList2.contains(obj)) {
                                    arrayList2.add(obj);
                                }
                            }
                        }
                        C1501300p3t.LIZIZ(conversationId, arrayList2);
                        EventBusWrapper.post(new C970400bFb(conversationId));
                    }
                });
                return true;
            }
        }
        return true;
    }

    @Override // X.ActivityC1738430vEM, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SelectChatMsgActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.__res_0x7f0101a2, R.anim.__res_0x7f01019e);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(view);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        this.h = view;
        view.setFitsSystemWindows(false);
        view.setPadding(0, 0, 0, 0);
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: X.0vET
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                view.setPadding(0, 0, 0, 0);
                Intrinsics.checkNotNull(windowInsetsCompat);
                return windowInsetsCompat;
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C558270LoE event) {
        final View view;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = this.f;
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && !this.f.getFromHalfScreen()) {
            if (event.LIZIZ) {
                final View view2 = this.h;
                if (view2 != null) {
                    view2.setFitsSystemWindows(false);
                    view2.setPadding(0, 0, 0, 0);
                    ViewCompat.setOnApplyWindowInsetsListener(view2, new OnApplyWindowInsetsListener() { // from class: X.0vEU
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public final WindowInsetsCompat onApplyWindowInsets(View view3, WindowInsetsCompat windowInsetsCompat) {
                            view2.setPadding(0, 0, 0, 0);
                            Intrinsics.checkNotNull(windowInsetsCompat);
                            return windowInsetsCompat;
                        }
                    });
                    ImmersionBar immersionBarWith = ImmersionBar.with(this);
                    immersionBarWith.reset();
                    immersionBarWith.transparentStatusBar();
                    immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
                    immersionBarWith.init();
                    C1727210uwG.LIZJ(this, getWindow());
                    return;
                }
                return;
            }
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
            immersionBarWith2.reset();
            immersionBarWith2.autoStatusBarDarkModeEnable(true);
            if (C1720520ulT.LIZJ) {
                modifyStatusBarColor(immersionBarWith2);
            } else {
                immersionBarWith2.statusBarColor(R.color.BGPrimary);
            }
            immersionBarWith2.transparentStatusBar();
            immersionBarWith2.init();
            C1727210uwG.LIZJ(this, getWindow());
            if (((Boolean) ImReportChatStatusBarFixSetting.LIZ.getValue()).booleanValue() || (view = this.h) == null) {
                return;
            }
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: X.0vES
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view3, WindowInsetsCompat insets) {
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    View view4 = view;
                    view4.setPadding(view4.getPaddingLeft(), insets.getSystemWindowInsetTop(), view.getPaddingRight(), view.getPaddingBottom());
                    return insets;
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SelectChatMsgActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
