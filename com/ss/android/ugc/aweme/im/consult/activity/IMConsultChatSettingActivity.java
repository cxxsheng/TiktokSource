package com.ss.android.ugc.aweme.im.consult.activity;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C1485705ky;
import X.C1486205l3;
import X.C1501300p3t;
import X.C1720520ulT;
import X.C1727210uwG;
import X.C1752820vbZ;
import X.C1754270vdu;
import X.C1754720ved;
import X.C1858220yLZ;
import X.C1858230yLa;
import X.C1858260yLd;
import X.C1858460yLx;
import X.C1858470yLy;
import X.C1858710yMM;
import X.C1866710yZG;
import X.C20433614qh;
import X.C398470Fd4;
import X.InterfaceC1847080y3b;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.consult.activity.IMConsultChatSettingActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class IMConsultChatSettingActivity extends BaseImSlideActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    public static final C1858260yLd p;
    public static final /* synthetic */ KProperty<Object>[] q;
    public ImTextTitleBar d;
    public ViewGroup e;
    public TextView f;
    public SwitchCompat g;
    public ViewGroup h;
    public TextView i;
    public SwitchCompat j;
    public TextView k;
    public final C1858220yLZ l;

    /* renamed from: m, reason: collision with root package name */
    public final C1858230yLa f10563m;
    public Conversation n;
    public HashMap<String, String> o;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "consult_chat_setting";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            modifyStatusBarColor();
        } else {
            super.setStatusBarColor();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0yLZ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yLa] */
    public IMConsultChatSettingActivity() {
        final Boolean bool = Boolean.FALSE;
        this.l = new ObservableProperty<Boolean>(bool) { // from class: X.0yLZ
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                boolean zBooleanValue = bool3.booleanValue();
                bool2.booleanValue();
                SwitchCompat switchCompat = this.g;
                SwitchCompat switchCompat2 = null;
                if (switchCompat == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                    switchCompat = null;
                }
                if (switchCompat.isChecked() ^ zBooleanValue) {
                    SwitchCompat switchCompat3 = this.g;
                    if (switchCompat3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                    } else {
                        switchCompat2 = switchCompat3;
                    }
                    switchCompat2.setChecked(zBooleanValue);
                }
            }
        };
        this.f10563m = new ObservableProperty<Boolean>(bool) { // from class: X.0yLa
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                boolean zBooleanValue = bool3.booleanValue();
                bool2.booleanValue();
                SwitchCompat switchCompat = this.j;
                SwitchCompat switchCompat2 = null;
                if (switchCompat == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
                    switchCompat = null;
                }
                if (switchCompat.isChecked() ^ zBooleanValue) {
                    SwitchCompat switchCompat3 = this.j;
                    if (switchCompat3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
                    } else {
                        switchCompat2 = switchCompat3;
                    }
                    switchCompat2.setChecked(zBooleanValue);
                }
            }
        };
    }

    public final boolean Z3() {
        return getValue(this, q[0]).booleanValue();
    }

    public final boolean a4() {
        return getValue(this, q[1]).booleanValue();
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

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yLd] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(IMConsultChatSettingActivity.class, "mIsMute", "getMIsMute()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(IMConsultChatSettingActivity.class, "mIsStickTop", "getMIsStickTop()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        q = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        p = new Object() { // from class: X.0yLd
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String conversationId;
        super.onDestroy();
        Conversation conversation = this.n;
        String conversationId2 = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        HashMap<String, Integer> map = C1501300p3t.LIZIZ;
        if (map != null) {
            map.remove(conversationId);
        }
        Conversation conversation2 = this.n;
        if (conversation2 != null) {
            conversationId2 = conversation2.getConversationId();
        }
        C1501300p3t.LIZLLL(conversationId2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.con27.act.IMConsultChatSettingActivity", "com_ss_android_ugc_aweme_im_consult_activity_IMConsultChatSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.con27.act.IMConsultChatSettingActivity", "com_ss_android_ugc_aweme_im_consult_activity_IMConsultChatSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, IMConsultChatSettingActivity.class.getName());
            Y3(this, view);
        }
    }

    public void com_ss_android_ugc_aweme_im_consult_activity_IMConsultChatSettingActivity__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        SwitchCompat switchCompat = null;
        String conversationId = null;
        SwitchCompat switchCompat2 = null;
        if (id == R.id.v3a) {
            X3("report", a4(), Z3());
            Conversation conversation = this.n;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            }
            C398470Fd4.LIZIZ(this, conversationId, new Runnable() { // from class: X.0vUa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    String strLJIIJJI;
                    IMConsultChatSettingActivity iMConsultChatSettingActivity = this.a;
                    Conversation conversation2 = iMConsultChatSettingActivity.n;
                    if (conversation2 != null) {
                        HashMap<String, String> map = iMConsultChatSettingActivity.o;
                        Long lValueOf = null;
                        if (map != null) {
                            str = map.get("entrance_from");
                        } else {
                            str = null;
                        }
                        ConversationCoreInfo coreInfo = conversation2.getCoreInfo();
                        if (coreInfo != null) {
                            lValueOf = Long.valueOf(coreInfo.getOwner());
                        }
                        String conversationId2 = conversation2.getConversationId();
                        if (Long.valueOf(conversation2.getConversationShortId()) != null && conversationId2 != null && conversationId2.length() != 0 && lValueOf != null && lValueOf.longValue() > 0) {
                            C1501300p3t.LIZ(5, conversationId2);
                            C1501300p3t.LIZLLL(conversationId2);
                            try {
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("conversation_id", conversationId2);
                                strLJIIJJI = GsonUtil.LJIIJJI(jsonObject);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.con15", "rcon24", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 12);
                                strLJIIJJI = "";
                            }
                            Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("owner_id", lValueOf.toString()).appendQueryParameter(MiPushMessage.KEY_EXTRA, strLJIIJJI).appendQueryParameter("object_id", conversationId2).appendQueryParameter("hide_nav_bar", ProfileManager.VERSION);
                            if (str == null) {
                                str = "";
                            }
                            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("enter_from", str).appendQueryParameter("report_type", "live_im");
                            InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
                            Intrinsics.checkNotNull(builderAppendQueryParameter2);
                            securityCompliance.LIZIZ(iMConsultChatSettingActivity, builderAppendQueryParameter2);
                        }
                    }
                }
            });
            return;
        }
        if (id == R.id.od__res_0x7f0a6074) {
            SwitchCompat switchCompat3 = this.g;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                switchCompat3 = null;
            }
            SwitchCompat switchCompat4 = this.g;
            if (switchCompat4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                switchCompat4 = null;
            }
            switchCompat3.setChecked(!switchCompat4.isChecked());
            TextView textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteText");
                textView = null;
            }
            String string = textView.getText().toString();
            SwitchCompat switchCompat5 = this.g;
            if (switchCompat5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
            } else {
                switchCompat2 = switchCompat5;
            }
            C1435805cv.LIZLLL(v, string, switchCompat2.isChecked());
            return;
        }
        if (id != R.id.ohv) {
            return;
        }
        SwitchCompat switchCompat6 = this.j;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
            switchCompat6 = null;
        }
        SwitchCompat switchCompat7 = this.j;
        if (switchCompat7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
            switchCompat7 = null;
        }
        switchCompat6.setChecked(!switchCompat7.isChecked());
        TextView textView2 = this.i;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopText");
            textView2 = null;
        }
        String string2 = textView2.getText().toString();
        SwitchCompat switchCompat8 = this.j;
        if (switchCompat8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
        } else {
            switchCompat = switchCompat8;
        }
        C1435805cv.LIZLLL(v, string2, switchCompat.isChecked());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        Conversation conversation;
        Serializable serializableExtra2;
        HashMap<String, String> map;
        int i;
        int i2;
        boolean z;
        String name = IMConsultChatSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        SwitchCompat switchCompat = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("key_conversation");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof Conversation) {
            conversation = (Conversation) serializableExtra;
        } else {
            conversation = null;
        }
        this.n = conversation;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            serializableExtra2 = intent2.getSerializableExtra("key_log_map");
        } else {
            serializableExtra2 = null;
        }
        if (serializableExtra2 instanceof HashMap) {
            map = (HashMap) serializableExtra2;
        } else {
            map = null;
        }
        this.o = map;
        if (this.n == null) {
            IMLog.LIZJ("conversation null");
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1636);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            C1727210uwG.LIZIZ(this);
        } else {
            C1486205l3.LIZ(this);
        }
        View viewFindViewById = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (ImTextTitleBar) viewFindViewById;
        C1720520ulT.LIZIZ(findViewById(R.id.wh_));
        View viewFindViewById2 = findViewById(R.id.od__res_0x7f0a6074);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id._2qo_res_0x7f0abaac);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.zp0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.g = (SwitchCompat) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id._3au_res_0x7f0abe7a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.i = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.zro);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.j = (SwitchCompat) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.ohv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.h = (ViewGroup) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.v3a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.k = (TextView) viewFindViewById8;
        if (C1485705ky.LIZ()) {
            i = R.color.__res_0x7f0607ec;
        } else {
            i = R.color.__res_0x7f0607eb;
        }
        if (C1485705ky.LIZ()) {
            i2 = R.color.__res_0x7f0607ea;
        } else {
            i2 = R.color.__res_0x7f0607e9;
        }
        SwitchCompat switchCompat2 = this.g;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
            switchCompat2 = null;
        }
        switchCompat2.setTrackTintList(AppCompatResources.getColorStateList(this, i));
        SwitchCompat switchCompat3 = this.g;
        if (switchCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
            switchCompat3 = null;
        }
        switchCompat3.setThumbTintList(AppCompatResources.getColorStateList(this, i2));
        SwitchCompat switchCompat4 = this.j;
        if (switchCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
            switchCompat4 = null;
        }
        switchCompat4.setTrackTintList(AppCompatResources.getColorStateList(this, i));
        SwitchCompat switchCompat5 = this.j;
        if (switchCompat5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
            switchCompat5 = null;
        }
        switchCompat5.setThumbTintList(AppCompatResources.getColorStateList(this, i2));
        Conversation conversation2 = this.n;
        boolean z2 = true;
        if (conversation2 != null && conversation2.isStickTop()) {
            z = true;
        } else {
            z = false;
        }
        C1858230yLa c1858230yLa = this.f10563m;
        KProperty<?>[] kPropertyArr = q;
        c1858230yLa.setValue(this, kPropertyArr[1], Boolean.valueOf(z));
        Conversation conversation3 = this.n;
        if (conversation3 == null || !conversation3.isMute()) {
            z2 = false;
        }
        setValue(this, kPropertyArr[0], Boolean.valueOf(z2));
        ImTextTitleBar imTextTitleBar = this.d;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            imTextTitleBar = null;
        }
        imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0yLc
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
        TextView textView = this.k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReportText");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteLayout");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopLayout");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, this);
        SwitchCompat switchCompat6 = this.g;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
            switchCompat6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchCompat6, this);
        SwitchCompat switchCompat7 = this.j;
        if (switchCompat7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
        } else {
            switchCompat = switchCompat7;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchCompat, this);
        HashMap<String, String> map2 = this.o;
        if (map2 == null) {
            return;
        }
        C1866710yZG.LJFF("livesdk_im_more_settings_show", map2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMConsultChatSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(IMConsultChatSettingActivity iMConsultChatSettingActivity, View view) {
        String simpleName;
        iMConsultChatSettingActivity.com_ss_android_ugc_aweme_im_consult_activity_IMConsultChatSettingActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(iMConsultChatSettingActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.con27.act.IMConsultChatSettingActivity", "com_ss_android_ugc_aweme_im_consult_activity_IMConsultChatSettingActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.0yLY] */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Integer numValueOf;
        String str;
        String conversationId;
        Integer numValueOf2;
        String conversationId2;
        if (compoundButton == null) {
            return;
        }
        int id = compoundButton.getId();
        String str2 = "";
        String conversationId3 = null;
        if (id == R.id.zp0) {
            if (z != Z3()) {
                SwitchCompat switchCompat = this.g;
                if (switchCompat == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                    switchCompat = null;
                }
                switchCompat.setEnabled(false);
                X3("not_disturb", a4(), Z3());
                if (ImAbNewReportV2Experiment.LIZ()) {
                    Conversation conversation = this.n;
                    if (conversation != null && (conversationId2 = conversation.getConversationId()) != null) {
                        str2 = conversationId2;
                    }
                    C1754720ved c1754720ved = new C1754720ved(str2);
                    c1754720ved.LJIIJ(z);
                    c1754720ved.LJII();
                    c1754720ved.report();
                }
                Conversation conversation2 = this.n;
                if (conversation2 != null) {
                    numValueOf2 = Integer.valueOf(conversation2.getRole());
                } else {
                    numValueOf2 = null;
                }
                Conversation conversation3 = this.n;
                if (conversation3 != null) {
                    conversationId3 = conversation3.getConversationId();
                }
                boolean z2 = !Z3();
                ?? r2 = new IRequestListener<Conversation>() { // from class: X.0yLY
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C398470Fd4.LIZJ(this.a, iMError, true);
                        SwitchCompat switchCompat2 = this.a.g;
                        SwitchCompat switchCompat3 = null;
                        if (switchCompat2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                            switchCompat2 = null;
                        }
                        switchCompat2.setChecked(this.a.Z3());
                        SwitchCompat switchCompat4 = this.a.g;
                        if (switchCompat4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                        } else {
                            switchCompat3 = switchCompat4;
                        }
                        switchCompat3.setEnabled(true);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation4) {
                        IMConsultChatSettingActivity iMConsultChatSettingActivity = this.a;
                        iMConsultChatSettingActivity.l.setValue(iMConsultChatSettingActivity, IMConsultChatSettingActivity.q[0], Boolean.valueOf(!iMConsultChatSettingActivity.Z3()));
                        SwitchCompat switchCompat2 = this.a.g;
                        if (switchCompat2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMuteSwitch");
                            switchCompat2 = null;
                        }
                        switchCompat2.setEnabled(true);
                    }
                };
                if (conversationId3 != null) {
                    int i = C1858710yMM.LIZ;
                    if (numValueOf2 != null && numValueOf2.intValue() == i) {
                        C1858460yLx.LIZ().getClass();
                        C20433614qh.LJIILL().LJJJJLL(conversationId3, z2, r2);
                        return;
                    }
                    int i2 = C1858710yMM.LIZIZ;
                    if (numValueOf2 != null && numValueOf2.intValue() == i2) {
                        C1858470yLy.LIZ().getClass();
                        C20433614qh.LJIILLIIL().LJJJJLL(conversationId3, z2, r2);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("role=");
                    sb.append(numValueOf2);
                    sb.append(" is invalid");
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        if (id != R.id.zro || z == a4()) {
            return;
        }
        SwitchCompat switchCompat2 = this.j;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
            switchCompat2 = null;
        }
        switchCompat2.setEnabled(false);
        if (ImAbNewReportV2Experiment.LIZ()) {
            Conversation conversation4 = this.n;
            if (conversation4 != null && (conversationId = conversation4.getConversationId()) != null) {
                str2 = conversationId;
            }
            C1752820vbZ c1752820vbZ = new C1752820vbZ(str2);
            c1752820vbZ.LJII();
            if (z) {
                str = "on";
            } else {
                str = "off";
            }
            c1752820vbZ.LIZJ("to_status", str);
            c1752820vbZ.report();
        }
        X3("on_top", a4(), Z3());
        Conversation conversation5 = this.n;
        if (conversation5 != null) {
            numValueOf = Integer.valueOf(conversation5.getRole());
        } else {
            numValueOf = null;
        }
        Conversation conversation6 = this.n;
        if (conversation6 != null) {
            conversationId3 = conversation6.getConversationId();
        }
        IMConsultMsgManager.LIZLLL(numValueOf, conversationId3, !a4(), new IRequestListener<Conversation>() { // from class: X.0yLX
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C398470Fd4.LIZJ(this.a, error, true);
                SwitchCompat switchCompat3 = this.a.j;
                SwitchCompat switchCompat4 = null;
                if (switchCompat3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
                    switchCompat3 = null;
                }
                switchCompat3.setChecked(this.a.a4());
                SwitchCompat switchCompat5 = this.a.j;
                if (switchCompat5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
                } else {
                    switchCompat4 = switchCompat5;
                }
                switchCompat4.setEnabled(true);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation7) {
                IMConsultChatSettingActivity iMConsultChatSettingActivity = this.a;
                iMConsultChatSettingActivity.f10563m.setValue(iMConsultChatSettingActivity, IMConsultChatSettingActivity.q[1], Boolean.valueOf(!iMConsultChatSettingActivity.a4()));
                SwitchCompat switchCompat3 = this.a.j;
                if (switchCompat3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStickTopSwitch");
                    switchCompat3 = null;
                }
                switchCompat3.setEnabled(true);
            }
        });
    }

    public final void X3(String str, boolean z, boolean z2) {
        String str2;
        HashMap<String, String> map = this.o;
        if (map != null) {
            map.put("setting_name", str);
            String str3 = ProfileManager.VERSION;
            if (!z2) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_not_disturb", str2);
            if (!z) {
                str3 = "0";
            }
            map.put("is_on_top", str3);
            C1866710yZG.LJFF("livesdk_im_more_settings_change", map);
        }
    }
}
