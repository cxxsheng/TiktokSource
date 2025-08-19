package com.bytedance.oscar.common.view.ui.case_;

import X.C0G0J;
import X.C0QIO;
import X.C0WG1;
import X.C0WTH;
import X.C0WTM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C826790WOs;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.module.p015case.PlayCase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS124S0101000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class OscarCaseListActivity extends AppCompatActivity {
    public HashMap a;
    public static final C0WTH c = new C0WTH();
    public static final Lazy b = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(BuildConfig.VERSION_CODE));

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        View view = (View) this.a.get(Integer.valueOf(R.id.recycler_view));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(R.id.recycler_view);
        this.a.put(Integer.valueOf(R.id.recycler_view), viewFindViewById);
        return viewFindViewById;
    }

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
                CatcherTrace.reportThrowable(th, "c.b.os.com.v.ui.case_.OscarCaseListActivity", "com_bytedance_oscar_common_view_ui_case__OscarCaseListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.com.v.ui.case_.OscarCaseListActivity", "com_bytedance_oscar_common_view_ui_case__OscarCaseListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* renamed from: com.bytedance.oscar.common.view.ui.case_.OscarCaseListActivity$onCreate$3, reason: invalid class name */
    public static final class AnonymousClass3 implements C0QIO {
        public final /* synthetic */ C826790WOs LIZ;

        public AnonymousClass3(C826790WOs c826790WOs) {
            this.LIZ = c826790WOs;
        }

        @Override // X.C0QIO
        public final void LIZ(int i) {
            OscarCaseListActivity.c.getClass();
            File file = (File) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(FileExtensionKt.LIZJ(C0WTH.LIZ().toFile(), false), new ALambdaS124S0101000_20(this, i, 2)));
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                this.LIZ.b.remove(i);
                this.LIZ.notifyItemRemoved(i);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String str;
        String str2;
        String name = OscarCaseListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d276f);
        C826790WOs c826790WOs = new C826790WOs(this);
        ArrayList<C0WG1> arrayList = new ArrayList<>();
        c.getClass();
        for (File file : SequencesKt___SequencesKt.filter(FileExtensionKt.LIZJ(C0WTH.LIZ().toFile(), false), AFLambdaS378S0000000_20.get$arr$(57))) {
            JSONObject jSONObject = new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null));
            PlayCase.LJI.getClass();
            PlayCase playCaseLIZ = PlayCase.Companion.LIZ(jSONObject);
            Map<String, String> map = playCaseLIZ.LJ;
            String str3 = "";
            if (map == null || (str = map.get("Case Title")) == null) {
                str = "";
            }
            String name2 = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "it.name");
            Map<String, String> map2 = playCaseLIZ.LJ;
            if (map2 != null && (str2 = map2.get("Case Desc")) != null) {
                str3 = str2;
            }
            arrayList.add(new C0WG1(str, name2, str3, C0WTM.LIZ(new Date(playCaseLIZ.LIZ))));
        }
        c826790WOs.b = arrayList;
        c826790WOs.c = new AnonymousClass3(c826790WOs);
        RecyclerView recycler_view = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recycler_view2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setAdapter(c826790WOs);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OscarCaseListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
