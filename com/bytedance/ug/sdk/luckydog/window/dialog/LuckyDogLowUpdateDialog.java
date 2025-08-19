package com.bytedance.ug.sdk.luckydog.window.dialog;

import X.AbstractActivityC205003153m;
import X.AnonymousClass1535;
import X.C043B;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1511990pL8;
import X.C151E;
import X.C153Z;
import X.C205004153n;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class LuckyDogLowUpdateDialog extends AbstractActivityC205003153m {
    public TextView e;
    public TextView f;
    public ImageView g;
    public ImageView h;
    public LinearLayout i;
    public RelativeLayout j;
    public TextView k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public String f8140m;
    public String n;
    public long o;
    public long p = System.currentTimeMillis();

    @Override // X.AbstractActivityC205003153m
    public final int W3() {
        return R.layout.__res_0x7f0d0b8c;
    }

    @Override // X.AbstractActivityC205003153m
    public final void initActions() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new C153Z() { // from class: X.153q
            @Override // X.C153Z
            public final void LIZ() throws JSONException {
                this.b.onBackPressed();
                C151E.LJFF(this.b.l, "", "low_version click close", "low_version click close", true);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new C205004153n(this));
    }

    @Override // X.AbstractActivityC205003153m, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        AnonymousClass1535.LJFF((int) ((System.currentTimeMillis() - this.o) / 1000), this.l, "low_version", "close", "low_version");
        C043B.LIZJ(this, this.c);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC205003153m, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.di.LuckyDogLowUpdateDialog", "com_bytedance_ug_sdk_luckydog_window_dialog_LuckyDogLowUpdateDialog_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.wi.di.LuckyDogLowUpdateDialog", "com_bytedance_ug_sdk_luckydog_window_dialog_LuckyDogLowUpdateDialog_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC205003153m
    public final void initViews() {
        this.e = (TextView) findViewById(R.id.tv_title);
        this.f = (TextView) findViewById(R.id.tv_subtitle);
        this.g = (ImageView) findViewById(R.id.iv_close);
        this.h = (ImageView) findViewById(R.id.p_r_res_0x7f0a6bd6);
        this.i = (LinearLayout) findViewById(R.id.pqc);
        this.j = (RelativeLayout) findViewById(R.id.wba);
        this.k = (TextView) findViewById(R.id.tv_confirm);
        C1511990pL8.LIZ(this.e);
        C1511990pL8.LIZ(this.k);
    }

    @Override // X.AbstractActivityC205003153m
    public final void initData() {
        String string;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            LuckyDogLogger.e("LuckyDogLowUpdateDialog", "bundle == null");
            finish();
            return;
        }
        this.l = extras.getLong("popup_id");
        this.p = extras.getLong("enter_time");
        String string2 = extras.getString(MiPushMessage.KEY_TITLE);
        this.f8140m = string2;
        if (!TextUtils.isEmpty(string2)) {
            this.e.setText(Html.fromHtml(this.f8140m));
        }
        String string3 = extras.getString("sub_title");
        if (!TextUtils.isEmpty(string3)) {
            UIUtils.setViewVisibility(this.f, 0);
            this.f.setText(Html.fromHtml(string3));
        } else {
            UIUtils.setViewVisibility(this.f, 8);
        }
        String string4 = extras.getString("button_text");
        this.n = string4;
        if (!TextUtils.isEmpty(string4)) {
            this.k.setText(Html.fromHtml(this.n));
        }
        UIUtils.setViewVisibility(this.h, 8);
        UIUtils.setViewVisibility(this.i, 8);
        if (!TextUtils.isEmpty(extras.getString("dialog_show_top_activity_name"))) {
            string = extras.getString("dialog_show_top_activity_name");
        } else {
            string = "";
        }
        AnonymousClass1535.LJI(0, "low_version", "low_version", "low_version", this.l, this.p, string);
        long j = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current_activity_name = ");
        sb.append(string);
        C151E.LJFF(j, "", "low_version show success", StringBuilderCache.release(sb), true);
        this.o = System.currentTimeMillis();
        C043B.LIZIZ(this.c);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
