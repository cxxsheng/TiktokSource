package com.bytedance.bdp.app.miniapp.se.debug.settings;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1780660wKT;
import X.C1780690wKW;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS17S0200000_3;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapp.util.ClipboardManagerUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowHostSettingsActivity extends AppCompatActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 114));
    public final ArrayList<C1780690wKW> b = new ArrayList<>();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.set1.sho133", "com_bytedance_bdp_app_miniapp_se_debug_settings_ShowHostSettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.set1.sho133", "com_bytedance_bdp_app_miniapp_se_debug_settings_ShowHostSettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        menu.add(0, 999, 0, "copy Settings");
        return super.onCreateOptionsMenu(menu);
    }

    public final void W3(JSONObject jSONObject) {
        if (jSONObject == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "不存在该key配置", 0));
            return;
        }
        this.b.clear();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "data.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = jSONObject.opt(key);
            if (objOpt != null) {
                ArrayList<C1780690wKW> arrayList = this.b;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                arrayList.add(new C1780690wKW(key, objOpt.toString()));
            }
        }
        ((C1780660wKT) this.a.getValue()).setData(this.b);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 999) {
            try {
                if (!this.b.isEmpty()) {
                    ClipboardManagerUtil.set(this.b.toString(), this);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "Copied to clipboard", 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.set1.sho133", "oopt5itsel1", "java/lang/Exception", ProfileManager.VERSION);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ShowHostSettings", "copy error", e);
                }
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ShowHostSettingsActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24bd);
        setTitle("Host Settings");
        EditText editText = (EditText) findViewById(R.id.q1s);
        View viewFindViewById = findViewById(R.id.q1r);
        EditText editText2 = (EditText) findViewById(R.id.q1y);
        View viewFindViewById2 = findViewById(R.id.q1x);
        EditText editText3 = (EditText) findViewById(R.id.q1w);
        View viewFindViewById3 = findViewById(R.id.q1v);
        EditText editText4 = (EditText) findViewById(R.id.q1u);
        View viewFindViewById4 = findViewById(R.id.q1t);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.q60);
        recyclerView.setAdapter((RecyclerView.Adapter) this.a.getValue());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS17S0200000_3(editText, this, 52));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(editText2, this, 186));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(editText3, this, 187));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS16S0200000_2(editText4, this, 188));
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShowHostSettings", "in ShowHostSettings activity");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShowHostSettingsActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
