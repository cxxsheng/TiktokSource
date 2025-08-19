package com.bytedance.bdp.app.miniapp.se.debug;

import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.business.security.DetectionCallback;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.se.debug.SecurityDebugActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class SecurityDebugActivity extends AppCompatActivity {
    public String b;
    public EditText c;
    public EditText d;
    public TextView e;
    public EditText f;
    public final String a = "SecurityDebug";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(124));

    public final SensitiveService Y3() {
        return (SensitiveService) this.g.getValue();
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

    public final JSONObject W3() throws JSONException {
        int iX3 = X3();
        EditText editText = this.c;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            editText = null;
        }
        String string = editText.getText().toString();
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < iX3; i++) {
            jSONObject.put(String.valueOf(i), string);
        }
        return jSONObject;
    }

    public final int X3() {
        EditText editText = null;
        try {
            EditText editText2 = this.f;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("epochView");
                editText2 = null;
            }
            return Integer.parseInt(editText2.getText().toString());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.sec38", "gepo", "java/lang/NumberFormatException", ProfileManager.VERSION);
            EditText editText3 = this.f;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("epochView");
            } else {
                editText = editText3;
            }
            editText.setText(ProfileManager.VERSION);
            return 1;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.sec38", "com_bytedance_bdp_app_miniapp_se_debug_SecurityDebugActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.sec38", "com_bytedance_bdp_app_miniapp_se_debug_SecurityDebugActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void testCorpusPatch(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y3().updateCorpus();
    }

    public final void testResourceUpdate(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y3().preloadService();
    }

    public final void testServiceInit(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y3().loadServiceIfNeed();
    }

    public final void testTextDesensitization(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BdpPool.postLogic(new Runnable() { // from class: X.0lwN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditText editText = this.a.c;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("input");
                    editText = null;
                }
                String string = editText.getText().toString();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iX3 = this.a.X3();
                String strDesensitizeText = "";
                for (int i = 0; i < iX3; i++) {
                    strDesensitizeText = this.a.Y3().desensitizeText(string);
                }
                double dCurrentTimeMillis = ((System.currentTimeMillis() - jCurrentTimeMillis) * 1.0d) / iX3;
                String str = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(dCurrentTimeMillis / string.length())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("循环测试 ");
                sb.append(iX3);
                sb.append(" 次【单次 ");
                sb.append(dCurrentTimeMillis);
                sb.append(" ms，单字符 ");
                sb.append(str);
                sb.append(" ms】\n\n");
                sb.append(strDesensitizeText);
                sb.append('\n');
                final String strRelease = StringBuilderCache.release(sb);
                final SecurityDebugActivity securityDebugActivity = this.a;
                TimonTransmit.android_app_Activity_runOnUiThread(securityDebugActivity, new Runnable() { // from class: X.0lKh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView = securityDebugActivity.e;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("output");
                            textView = null;
                        }
                        textView.setText(strRelease);
                    }
                });
            }
        });
    }

    public final void testServiceDegrade(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y3().onMemoryWarning(10, 123);
    }

    public final void testServiceRelease(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Y3().onMemoryWarning(15, 456);
    }

    public final void testDetect(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        EditText editText = this.c;
        String str = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            editText = null;
        }
        final String string = editText.getText().toString();
        JSONObject jSONObjectW3 = W3();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        SensitiveService sensitiveServiceY3 = Y3();
        String str2 = this.b;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
        } else {
            str = str2;
        }
        sensitiveServiceY3.detectSensitiveWords(jSONObjectW3, str, new DetectionCallback() { // from class: X.0lwM
            @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
            public final void onFail(final String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                final SecurityDebugActivity securityDebugActivity = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(securityDebugActivity, new Runnable() { // from class: X.0lKd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView = securityDebugActivity.e;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("output");
                            textView = null;
                        }
                        textView.setText(errMsg);
                    }
                });
            }

            @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
            public final void LIZ(boolean z, ArrayList<UnisusSecuritySearchResult> arrayList, C473310IaU c473310IaU) {
                HashSet hashSet;
                int iX3 = this.LIZ.X3();
                double dCurrentTimeMillis = ((System.currentTimeMillis() - jCurrentTimeMillis) * 1.0d) / iX3;
                String str3 = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(dCurrentTimeMillis / string.length())}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                if (arrayList != null) {
                    hashSet = new HashSet(arrayList);
                } else {
                    hashSet = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("循环测试 ");
                sb.append(iX3);
                sb.append(" 次【单次 ");
                sb.append(dCurrentTimeMillis);
                sb.append(" ms，单字符 ");
                sb.append(str3);
                sb.append(" ms】\n\n");
                sb.append(hashSet);
                sb.append('\n');
                final String strRelease = StringBuilderCache.release(sb);
                final SecurityDebugActivity securityDebugActivity = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(securityDebugActivity, new Runnable() { // from class: X.0lKe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView = securityDebugActivity.e;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("output");
                            textView = null;
                        }
                        textView.setText(strRelease);
                    }
                });
            }
        });
    }

    public final void testQRCode(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(getApplication()), "bdp/vesdk/test.png");
        if (file.exists()) {
            BdpPool.execute(new ALambdaS554S0200000_29(file, this, 4));
        } else {
            TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0lKc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.e;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("output");
                        textView = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(file);
                    sb.append(" 不存在，请自行push");
                    textView.setText(StringBuilderCache.release(sb));
                }
            });
        }
    }

    public final void testDetectAndMask(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EditText editText = this.c;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            editText = null;
        }
        final String string = editText.getText().toString();
        EditText editText3 = this.d;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("regexInput");
        } else {
            editText2 = editText3;
        }
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) editText2.getText().toString(), new String[]{"\n"}, false, 0, 6, (Object) null);
        for (String str : listSplit$default) {
            String str2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" - pattern: ");
            sb.append(str);
            BdpLogger.i(str2, StringBuilderCache.release(sb));
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Y3().detectAndMaskSensitiveWords(string, listSplit$default, true, new DetectionCallback() { // from class: X.0lwL
            @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
            public final void onFail(final String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                final SecurityDebugActivity securityDebugActivity = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(securityDebugActivity, new Runnable() { // from class: X.0lKf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView = securityDebugActivity.e;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("output");
                            textView = null;
                        }
                        textView.setText(errMsg);
                    }
                });
            }

            @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
            public final void LIZ(boolean z, ArrayList<UnisusSecuritySearchResult> arrayList, C473310IaU c473310IaU) {
                int iX3 = this.LIZ.X3();
                double dCurrentTimeMillis = ((System.currentTimeMillis() - jCurrentTimeMillis) * 1.0d) / iX3;
                String str3 = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(dCurrentTimeMillis / string.length())}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("循环测试 ");
                sb2.append(iX3);
                sb2.append(" 次【单次 ");
                sb2.append(dCurrentTimeMillis);
                sb2.append(" ms，单字符 ");
                sb2.append(str3);
                sb2.append(" ms】\n\n");
                sb2.append(c473310IaU);
                sb2.append('\n');
                final String strRelease = StringBuilderCache.release(sb2);
                final SecurityDebugActivity securityDebugActivity = this.LIZ;
                TimonTransmit.android_app_Activity_runOnUiThread(securityDebugActivity, new Runnable() { // from class: X.0lKg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView = securityDebugActivity.e;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("output");
                            textView = null;
                        }
                        textView.setText(strRelease);
                    }
                });
            }
        });
    }

    public final void testThreadSafe(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        testServiceInit(view);
        final JSONObject jSONObjectW3 = W3();
        int i = 0;
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Runnable[]{new Runnable() { // from class: X.0lwS
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a = 1000;

            @Override // java.lang.Runnable
            public final void run() {
                for (int i2 = 0; i2 < this.a; i2++) {
                    this.b.Y3().loadServiceIfNeed();
                }
                BdpLogger.i(this.b.a, ThreadMethodProxy.currentThread().getName(), "init done");
            }
        }, new Runnable() { // from class: X.0lwP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SensitiveService sensitiveServiceY3 = this.a.Y3();
                JSONObject jSONObject = jSONObjectW3;
                String str = this.a.b;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appId");
                    str = null;
                }
                final SecurityDebugActivity securityDebugActivity = this.a;
                sensitiveServiceY3.detectSensitiveWords(jSONObject, str, new DetectionCallback() { // from class: X.0lwO
                    @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                    public final void onFail(String errMsg) {
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        BdpLogger.e(securityDebugActivity.a, ThreadMethodProxy.currentThread().getName(), errMsg);
                    }

                    @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                    public final void LIZ(boolean z, ArrayList<UnisusSecuritySearchResult> arrayList, C473310IaU c473310IaU) {
                        String str2 = securityDebugActivity.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has sensitive words: ");
                        sb.append(z);
                        BdpLogger.i(str2, ThreadMethodProxy.currentThread().getName(), StringBuilderCache.release(sb));
                    }
                });
            }
        }, new Runnable() { // from class: X.0lwQ
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a = 1000;

            @Override // java.lang.Runnable
            public final void run() {
                for (int i2 = 0; i2 < this.a; i2++) {
                    this.b.Y3().onMemoryWarning(10, 123);
                }
                BdpLogger.i(this.b.a, ThreadMethodProxy.currentThread().getName(), "degrade done");
            }
        }, new Runnable() { // from class: X.0lwR
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a = 1000;

            @Override // java.lang.Runnable
            public final void run() {
                for (int i2 = 0; i2 < this.a; i2++) {
                    this.b.Y3().onMemoryWarning(15, 456);
                }
                BdpLogger.i(this.b.a, ThreadMethodProxy.currentThread().getName(), "release done");
            }
        }});
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(50);
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "newFixedThreadPool(threadCount)");
        do {
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.execute(new Runnable() { // from class: X.0X1X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    try {
                        countDownLatch.await();
                        List<Runnable> list = listListOf;
                        list.get(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(list), Random.Default)).run();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.SecurityDebugActivity$testThreadSafe$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        BdpLogger.e(this.a, e);
                    }
                }
            });
            i++;
        } while (i < 50);
        countDownLatch.countDown();
        executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.shutdown();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SecurityDebugActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24bc);
        String stringExtra = getIntent().getStringExtra("appId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        View viewFindViewById = findViewById(R.id.z_o_res_0x7f0aab55);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.test_input)");
        this.c = (EditText) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.z_t_res_0x7f0aab5a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.test_regex)");
        this.d = (EditText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.z_p_res_0x7f0aab56);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.test_output)");
        TextView textView = (TextView) viewFindViewById3;
        this.e = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("output");
            textView = null;
        }
        textView.setMovementMethod(new ScrollingMovementMethod());
        View viewFindViewById4 = findViewById(R.id.z_j_res_0x7f0aab50);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.test_epoch)");
        this.f = (EditText) viewFindViewById4;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SecurityDebugActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
