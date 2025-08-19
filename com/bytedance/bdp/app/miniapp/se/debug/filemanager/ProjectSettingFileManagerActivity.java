package com.bytedance.bdp.app.miniapp.se.debug.filemanager;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1781100wLB;
import X.C1781280wLT;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ProjectSettingFileManagerActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 113));
    public final List<Node> c = new ArrayList();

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
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.fil17.ProjectSettingFileManagerActivity", "com_bytedance_bdp_app_miniapp_se_debug_filemanager_ProjectSettingFileManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.fil17.ProjectSettingFileManagerActivity", "com_bytedance_bdp_app_miniapp_se_debug_filemanager_ProjectSettingFileManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        menu.add(0, CameraPositionSearchWaitTime.DEFAULT, 0, getString(R.string.__res_0x7f115b1d));
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 200) {
            C1781100wLB c1781100wLB = (C1781100wLB) this.b.getValue();
            if (c1781100wLB.d.isEmpty()) {
                BdpLogger.e("ProjectSettingFileManager_Adapter", "no nodes added, can't refreshData");
            } else {
                Node node = c1781100wLB.d.get(0);
                c1781100wLB.d.clear();
                c1781100wLB.d.add(node);
                node.LIZIZ().clear();
                node.LIZ();
                for (Node node2 : node.LIZIZ()) {
                    if (c1781100wLB.c.invoke(node2.LIZJ()).booleanValue()) {
                        c1781100wLB.d.add(node2);
                    }
                }
                c1781100wLB.notifyDataSetChanged();
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Node node;
        String name = ProjectSettingFileManagerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24b0);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intent path is ");
            sb.append(getIntent().getStringExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
            BdpLogger.d("ProjectSettingFileManager_Activity", StringBuilderCache.release(sb));
        }
        String stringExtra = getIntent().getStringExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this);
        if (stringExtra != null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, stringExtra);
        }
        View view = null;
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.isDirectory()) {
                node = new Node(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, 0, null, 0);
            } else {
                node = new Node(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, 0, null, 1);
            }
            node.LJFF = true ^ node.LJFF;
            ((ArrayList) this.c).add(node);
            node.LIZ();
            for (Node node2 : node.LIZIZ()) {
                if (stringExtra != null || ArraysKt___ArraysKt.contains(C1781280wLT.LIZ, node2.LIZJ())) {
                    ((ArrayList) this.c).add(node2);
                }
            }
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.q18));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.q18);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.q18), viewFindViewById);
                view = viewFindViewById;
            }
        } else {
            view = viewFindViewById;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter((RecyclerView.Adapter) this.b.getValue());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProjectSettingFileManagerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ProjectSettingFileManagerActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (intent != null && intent.getData() != null) {
            if (i == 99) {
                if (i2 == -1) {
                    Uri data = intent.getData();
                    if (data != null) {
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("intent result is: ");
                            sb.append(data);
                            BdpLogger.d("ProjectSettingFileManager_Activity", StringBuilderCache.release(sb));
                        }
                        File file = C1781100wLB.e;
                        if (file != null && C1781280wLT.LIZJ(this, data, file)) {
                            C1781280wLT.LJFF(this, "save file success");
                        } else {
                            C1781280wLT.LJFF(this, "save file fail");
                        }
                    } else {
                        C1781280wLT.LJFF(this, "target uri is null!");
                    }
                }
            } else if (i == 98 && i2 == -1) {
                Uri data2 = intent.getData();
                if (data2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user selected folder uri is ");
                    sb2.append(intent.getData());
                    BdpLogger.i("ProjectSettingFileManager_Activity", StringBuilderCache.release(sb2));
                    File file2 = C1781100wLB.e;
                    if (file2 != null && C1781280wLT.LJ(this, data2, file2)) {
                        C1781280wLT.LJFF(this, "save folder success");
                    } else {
                        C1781280wLT.LJFF(this, "save folder fail");
                    }
                } else {
                    C1781280wLT.LJFF(this, "target uri is null!");
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
