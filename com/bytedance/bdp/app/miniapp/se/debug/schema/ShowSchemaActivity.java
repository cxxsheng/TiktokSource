package com.bytedance.bdp.app.miniapp.se.debug.schema;

import X.C0BHH;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShowSchemaActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();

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
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.sc.ShowSchemaActivity", "com_bytedance_bdp_app_miniapp_se_debug_schema_ShowSchemaActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.sc.ShowSchemaActivity", "com_bytedance_bdp_app_miniapp_se_debug_schema_ShowSchemaActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ShowSchemaActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24be);
        setTitle("Schema");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(getIntent().getStringExtra("schema"));
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.q66));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.q66);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.q66), viewFindViewById);
            } else {
                viewFindViewById = null;
            }
        }
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        ArrayList arrayList = new ArrayList();
        if (schemaInfo != null) {
            arrayList.add(new Pair(Constants.APP_ID, schemaInfo.getAppId()));
            arrayList.add(new Pair("protocol", schemaInfo.getProtocol()));
            arrayList.add(new Pair("host", schemaInfo.getHost()));
            arrayList.add(new Pair("version_type", schemaInfo.getVersionType()));
            String token = schemaInfo.getToken();
            if (token != null) {
                arrayList.add(new Pair("token", token));
            }
            JSONObject meta = schemaInfo.getMeta();
            if (meta != null) {
                arrayList.add(new Pair(MetaBox.TYPE, meta));
            }
            arrayList.add(new Pair(Scene.SCENE_SERVICE, schemaInfo.getScene()));
            SchemaInfo.LaunchMode launchMode = schemaInfo.getLaunchMode();
            if (launchMode != null) {
                arrayList.add(new Pair("launch_mode", launchMode));
            }
            JSONObject refererInfo = schemaInfo.getRefererInfo();
            if (refererInfo != null) {
                arrayList.add(new Pair("referer_info", refererInfo));
            }
            JSONObject bdpLog = schemaInfo.getBdpLog();
            if (bdpLog != null) {
                arrayList.add(new Pair("bdp_log", bdpLog));
            }
            String startPage = schemaInfo.getStartPage();
            if (startPage != null) {
                arrayList.add(new Pair("start_page", startPage));
            }
            if (schemaInfo.getLocation().length() > 0) {
                arrayList.add(new Pair("location", schemaInfo.getLocation()));
            }
            arrayList.add(new Pair("launch_from", schemaInfo.getLaunchFrom()));
            JSONObject inspect = schemaInfo.getInspect();
            if (inspect != null) {
                arrayList.add(new Pair("inspect", inspect));
            }
            arrayList.add(new Pair("SCHEMA", schemaInfo.toSchema()));
        }
        recyclerView.setAdapter(new C0BHH(this, arrayList));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShowSchemaActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
