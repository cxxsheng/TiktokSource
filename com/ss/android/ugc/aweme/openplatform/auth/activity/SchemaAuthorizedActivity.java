package com.ss.android.ugc.aweme.openplatform.auth.activity;

import X.C0LIM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C535900KtF;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.util.Util;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class SchemaAuthorizedActivity extends AwemeAuthorizedActivity {
    public final String a = "SchemaAuthorizedActivity";

    @Override // com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.aut.act.SchemaAuthorizedActivity", "com_ss_android_ugc_aweme_openplatform_auth_activity_SchemaAuthorizedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.o.aut.act.SchemaAuthorizedActivity", "com_ss_android_ugc_aweme_openplatform_auth_activity_SchemaAuthorizedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity
    public final boolean interceptAuth() throws JSONException {
        Uri data;
        if (!isFromDouYinSchema()) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFromDouYinSchema= false, data=");
            Intent intent = getIntent();
            if (intent != null) {
                data = intent.getData();
            } else {
                data = null;
            }
            sb.append(data);
            C535900KtF.LIZJ(str, StringBuilderCache.release(sb), null);
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = 10005;
            sendAuth$Response.errorMsg = getString(R.string.__res_0x7f1164ff);
            onAuthFailed(sendAuth$Response);
            return true;
        }
        if (isFromDouYinSchema() && C0LIM.LIZ().getBlockOpenPlatformAuthSchema() == 1) {
            C535900KtF.LIZJ(this.a, "blockOpenPlatformAuthSchema", null);
            SendAuth$Response sendAuth$Response2 = new SendAuth$Response();
            sendAuth$Response2.errorCode = 10005;
            sendAuth$Response2.errorMsg = getString(R.string.__res_0x7f1164ff);
            onAuthFailed(sendAuth$Response2);
            return true;
        }
        return super.interceptAuth();
    }

    @Override // com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String string;
        Map<String, String> mapSliceUrlParams;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = SchemaAuthorizedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        Uri data = getIntent().getData();
        if (data != null) {
            string = data.toString();
        } else {
            string = null;
        }
        if (intent != null && string != null && (mapSliceUrlParams = Util.sliceUrlParams(string)) != null && mapSliceUrlParams.size() != 0) {
            for (Map.Entry<String, String> entry : mapSliceUrlParams.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        super.onCreate(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SchemaAuthorizedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
