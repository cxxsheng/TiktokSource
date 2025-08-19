package com.ss.android.ugc.aweme.im.sdk.chat.location.poi;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C162C;
import X.C162L;
import X.C162S;
import X.C1723450uqC;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS179S0100000_42;
import Y.AObjectS9S1110000_42;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiSearchActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiSearchActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int o = 0;
    public double d;
    public double e;
    public boolean f;
    public String g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 332));
    public DmtStatusView i;
    public DmtEditText j;
    public ImageView k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public C162L f10653m;
    public ImTextTitleBar n;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "PoiSearchActivity";
    }

    public final PoiViewModel X3() {
        return (PoiViewModel) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f01019f, R.anim.__res_0x7f01019f);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C162S<PoiItem> c162s;
        C162L c162l = this.f10653m;
        if (c162l != null && (c162s = c162l.d) != null) {
            c162s.c = false;
            TransmitHandler transmitHandler = c162s.b;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            c162s.g.run();
        }
        super.onDestroy();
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.loc2.p.PoiSearchActivity", "com_ss_android_ugc_aweme_im_sdk_chat_location_poi_PoiSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.cha.loc2.p.PoiSearchActivity", "com_ss_android_ugc_aweme_im_sdk_chat_location_poi_PoiSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TransmitHandler transmitHandler;
        CharSequence hint;
        String name = PoiSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1b86);
        this.d = getIntent().getDoubleExtra("latitude", 0.0d);
        this.e = getIntent().getDoubleExtra("longitude", 0.0d);
        boolean z = false;
        this.f = getIntent().getBooleanExtra("with_gcj02", false);
        this.g = getIntent().getStringExtra("conversation_id");
        overridePendingTransition(R.anim.__res_0x7f01019f, R.anim.__res_0x7f01019f);
        this.i = (DmtStatusView) findViewById(R.id.k_b_res_0x7f0a4c90);
        this.j = (DmtEditText) findViewById(R.id.k_f_res_0x7f0a4c94);
        this.k = (ImageView) findViewById(R.id.k_g_res_0x7f0a4c95);
        this.l = (RecyclerView) findViewById(R.id.k___res_0x7f0a4c8d);
        this.n = (ImTextTitleBar) findViewById(R.id.k_h_res_0x7f0a4c96);
        C162C.LIZ(this.i, X3());
        ImTextTitleBar imTextTitleBar = this.n;
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.162D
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
        DmtEditText dmtEditText = this.j;
        if (dmtEditText != null) {
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.05Nt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtEditText dmtEditText2 = this.a.j;
                    if (dmtEditText2 != null) {
                        dmtEditText2.requestFocus();
                    }
                    KeyboardUtils.LIZIZ(this.a.j);
                }
            }, 500L);
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            DmtEditText dmtEditText2 = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("编辑框");
            DmtEditText dmtEditText3 = this.j;
            if (dmtEditText3 != null) {
                hint = dmtEditText3.getHint();
            } else {
                hint = null;
            }
            sb.append((Object) hint);
            C1435805cv.LIZIZ(dmtEditText2, StringBuilderCache.release(sb));
        }
        DmtEditText dmtEditText4 = this.j;
        if (dmtEditText4 != null) {
            dmtEditText4.addTextChangedListener(new TextWatcher() { // from class: X.162B
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    Editable text;
                    CharSequence text2 = null;
                    if (editable != null) {
                        string = editable.toString();
                    } else {
                        string = null;
                    }
                    if (string != null && string.length() != 0) {
                        String string2 = editable.toString();
                        PoiViewModel poiViewModelX3 = this.a.X3();
                        PoiSearchActivity poiSearchActivity = this.a;
                        poiViewModelX3.dl1(string2, poiSearchActivity.d, poiSearchActivity.e, null);
                        ImageView imageView = this.a.k;
                        if (imageView != null) {
                            C1707880uR5.LJFF(imageView);
                        }
                    } else {
                        ImageView imageView2 = this.a.k;
                        if (imageView2 != null) {
                            C1707880uR5.LIZLLL(imageView2);
                        }
                        PoiViewModel poiViewModelX32 = this.a.X3();
                        poiViewModelX32.reset();
                        poiViewModelX32.f.setValue(0);
                        poiViewModelX32.c.setValue(new ArrayList());
                        poiViewModelX32.g = "";
                    }
                    if (IMFixTalkBackDetailPageSetting.LIZ()) {
                        DmtEditText dmtEditText5 = this.a.j;
                        if (dmtEditText5 != null) {
                            text = dmtEditText5.getText();
                        } else {
                            text = null;
                        }
                        if (TextUtils.isEmpty(text)) {
                            DmtEditText dmtEditText6 = this.a.j;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("编辑框");
                            DmtEditText dmtEditText7 = this.a.j;
                            if (dmtEditText7 != null) {
                                text2 = dmtEditText7.getHint();
                            }
                            sb2.append((Object) text2);
                            C1435805cv.LIZIZ(dmtEditText6, StringBuilderCache.release(sb2));
                            return;
                        }
                        DmtEditText dmtEditText8 = this.a.j;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("编辑框");
                        DmtEditText dmtEditText9 = this.a.j;
                        if (dmtEditText9 != null) {
                            text2 = dmtEditText9.getText();
                        }
                        sb3.append((Object) text2);
                        C1435805cv.LIZIZ(dmtEditText8, StringBuilderCache.release(sb3));
                    }
                }
            });
        }
        ImageView imageView = this.k;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2660));
        }
        this.f10653m = new C162L(this, X3());
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f10653m);
        }
        String str = this.g;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            z = true;
        }
        C162L c162l = this.f10653m;
        if (c162l != null) {
            c162l.f = str;
            c162l.g = z;
            C162S<PoiItem> c162s = c162l.d;
            if (c162s != null) {
                c162s.c = true;
                c162s.d.clear();
                c162s.f.clear();
                if (c162s.b == null) {
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "RecyclerViewItemShowReporter_initMobShow_refreshHandler");
                    c162s.b = transmitHandler2;
                }
                TransmitHandler transmitHandler3 = c162s.b;
                if (transmitHandler3 != null) {
                    QmiHandler.removeCallbacksAndMessages2(transmitHandler3, null);
                }
                if (c162s.c && (transmitHandler = c162s.b) != null) {
                    transmitHandler.postDelayed(c162s.g, c162s.a);
                }
            }
        }
        X3().c.observe(this, new AObjectS9S1110000_42(this, str, z, 0));
        X3().d.observe(this, new AObjectS9S1110000_42(this, str, z, 1));
        X3().f.observe(this, new AObjectS179S0100000_42(this, 93));
        X3().e = -1;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
