package com.ss.android.ugc.aweme.im.sdk.chatprofile;

import X.AbstractC540800L2t;
import X.C1486205l3;
import X.C1501300p3t;
import X.C1720520ulT;
import X.C1723450uqC;
import X.C1727210uwG;
import X.C1728580uyT;
import X.C1730550v1e;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1835580xl3;
import X.C1847060y3Z;
import X.C1857460yKL;
import X.InterfaceC1730600v1j;
import X.InterfaceC1730620v1l;
import X.InterfaceC1847080y3b;
import X.InterfaceC398260Fcj;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ImMsgIndexEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEditSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS210S1100000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public abstract class BaseChatProfileActivity extends BaseImSlideActivity implements InterfaceC398260Fcj, InterfaceC1730620v1l {
    public ImTextTitleBar e;
    public View f;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);
    public String g = "";
    public final Map<Integer, InterfaceC1730600v1j> h = new LinkedHashMap();

    public abstract int Z3();

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    public void initParams() {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivitySlideStyle() {
        return true;
    }

    @Override // X.InterfaceC1730620v1l
    public final Map<Integer, InterfaceC1730600v1j> LLJJIII() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            modifyStatusBarColor();
        } else {
            super.setStatusBarColor();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha4.bas87", "com_ss_android_ugc_aweme_im_sdk_chatprofile_BaseChatProfileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final JSONObject Y3() throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("conversation_id", this.g);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        if (conversationLJII != null) {
            numValueOf = Integer.valueOf(conversationLJII.getConversationType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("chat_type", numValueOf);
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ImExceptionMonitor.LIZ.LJIJJ(4, false);
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_conv_settings_page_disappear", new ALambdaS865S0100000_34(this, 889), false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ImExceptionMonitor.LIZ.LJIJJ(4, true);
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_conv_settings_page_appear", new ALambdaS865S0100000_34(this, 890), false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (ImEditSaveOptExperiment.LIZIZ()) {
            EventBusWrapper.unregister(this);
        }
        HashMap<String, Integer> map = C1501300p3t.LIZIZ;
        if (map != null) {
            map.remove(null);
        }
        C1501300p3t.LIZLLL(null);
        Iterator it = ((LinkedHashMap) this.h).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1730600v1j) it.next()).unBind();
        }
        if (IMExperienceOpt.LIZ(4)) {
            overridePendingTransition(R.anim.__res_0x7f010487, R.anim.slide_out_left);
        }
    }

    public void initViews() {
        View viewFindViewById = findViewById(R.id.title_bar);
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) viewFindViewById;
        if (C1857460yKL.LIZLLL) {
            imTextTitleBar.setRightIcon(R.drawable.__res_0x7f08322a);
            int dp = getDp(22);
            int dp2 = getDp(22);
            AutoRTLImageView autoRTLImageView = imTextTitleBar.H;
            if (autoRTLImageView != null) {
                ViewGroup.LayoutParams layoutParams = autoRTLImageView.getLayoutParams();
                layoutParams.width = dp;
                layoutParams.height = dp2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imTextTitleBar.H, layoutParams);
            }
            imTextTitleBar.setRightIconColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imTextTitleBar.getContext(), R.color.__res_0x7f060198));
            imTextTitleBar.setRightText(getString(R.string.__res_0x7f113cdf));
            imTextTitleBar.setRightTextSize(UIUtils.dip2Px(C1740710vI2.LIZJ(), 14));
            imTextTitleBar.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imTextTitleBar.getContext(), R.color.__res_0x7f060198));
            imTextTitleBar.setRightBackgroudResource(R.drawable.im_bg_input_corner_100);
            int dp3 = getDp(6);
            int dp4 = getDp(4);
            int dp5 = getDp(10);
            int dp6 = getDp(4);
            ViewGroup viewGroup = imTextTitleBar.f10876J;
            if (viewGroup != null) {
                viewGroup.setPadding(dp3, dp4, dp5, dp6);
            }
            int dp7 = getDp(16);
            ViewGroup viewGroup2 = imTextTitleBar.f10876J;
            if (viewGroup2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup2.getLayoutParams();
                if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                    marginLayoutParams.setMargins(0, 0, dp7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imTextTitleBar.f10876J, marginLayoutParams);
                }
            }
            ViewGroup viewGroup3 = imTextTitleBar.f10876J;
            if (viewGroup3 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup3.getLayoutParams();
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imTextTitleBar.f10876J, layoutParams2);
            }
            imTextTitleBar.setRighLayoutGravity(8388627);
        }
        View titleLayout = imTextTitleBar.getTitleLayout();
        if (titleLayout != null) {
            titleLayout.setVisibility(8);
        }
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.e = imTextTitleBar;
        View viewFindViewById2 = findViewById(R.id._0m4_res_0x7f0aad74);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f = viewFindViewById2;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS210S1100000_34(this, name, 5));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgJumpEvent(ImMsgIndexEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ImEditSaveOptExperiment.LIZIZ()) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "PageFinishEvent start ", null);
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (useNewActivitySlideStyle()) {
            try {
                Window window = getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.07TN
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                            List<View> children;
                            View view2;
                            List<View> children2;
                            Window window2 = this.a.getWindow();
                            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null && (children = ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2)) != null && (view2 = children.get(0)) != null && (children2 = ViewKt.getChildren(view2)) != null) {
                                for (View view3 : children2) {
                                    if (view3.getVisibility() == 0 && (!ViewKt.getChildren(view3).isEmpty()) && (ViewKt.getChildren(view3).get(0).getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                                        ViewGroup.LayoutParams layoutParams = ViewKt.getChildren(view3).get(0).getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        marginLayoutParams.bottomMargin = 0;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ViewKt.getChildren(view3).get(0), marginLayoutParams);
                                    }
                                }
                            }
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.bas87", "remsafvbotmar2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, Z3());
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        if (C1720520ulT.LIZJ) {
            C1727210uwG.LIZIZ(this);
        } else {
            C1486205l3.LIZ(this);
        }
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3}).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Intent intent = getIntent();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local_media_preload_id_");
            sb.append(iIntValue);
            String stringExtra = intent.getStringExtra(StringBuilderCache.release(sb));
            if (stringExtra != null) {
                Map<String, C1730550v1e> map = C1728580uyT.LIZ;
                C1730550v1e c1730550v1eRemove = C1728580uyT.LIZ.remove(stringExtra);
                C1730550v1e c1730550v1e = c1730550v1eRemove;
                if (c1730550v1e != null) {
                    c1730550v1e.LJFF = false;
                }
                if (c1730550v1eRemove != null) {
                    this.h.put(Integer.valueOf(iIntValue), c1730550v1eRemove);
                }
            }
        }
        initParams();
        if (ImEditSaveOptExperiment.LIZIZ()) {
            EventBusWrapper.register(this);
        }
        if (!isFinishing()) {
            initViews();
            AbstractC540800L2t<C1835580xl3> abstractC540800L2t = new AbstractC540800L2t<C1835580xl3>(this) { // from class: X.0xl2
                @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
                public final void LJIILL() {
                }

                @Override // X.AbstractC540800L2t, com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent
                public final AbstractC1719310ujW LJIJI() {
                    return new AbstractC1719310ujW() { // from class: X.0xl3
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "activity");
                }
            };
            abstractC540800L2t.LJIILLIIL(abstractC540800L2t);
            ImTextTitleBar imTextTitleBar = this.e;
            if (imTextTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
                imTextTitleBar = null;
            }
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0vEe
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    this.LIZ.finish();
                }
            });
        }
        Window window2 = getWindow();
        if (C1720520ulT.LIZJ) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C1720520ulT.LIZLLL;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary);
        }
        window2.setBackgroundDrawable(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        if (IMExperienceOpt.LIZ(4)) {
            overridePendingTransition(R.anim.slide_in_right, R.anim.__res_0x7f010488);
        }
    }
}
