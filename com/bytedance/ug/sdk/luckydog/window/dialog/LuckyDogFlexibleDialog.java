package com.bytedance.ug.sdk.luckydog.window.dialog;

import X.AbstractActivityC205003153m;
import X.AnonymousClass1518;
import X.AnonymousClass1535;
import X.C043B;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1511990pL8;
import X.C151E;
import X.C153Z;
import X.C204989152y;
import X.C205001153k;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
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
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog;
import com.bytedance.ug.sdk.luckydog.window.view.LineGradientButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class LuckyDogFlexibleDialog extends AbstractActivityC205003153m {
    public RelativeLayout e;
    public TextView f;
    public TextView g;
    public ImageView h;
    public ImageView i;
    public LinearLayout j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f8138m;
    public LineGradientButton n;
    public ImageView o;
    public TextView p;
    public String q;
    public long r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f8139t;
    public String u;
    public String v;
    public long w;
    public String x = "";
    public long y = System.currentTimeMillis();
    public int z = 0;

    @Override // X.AbstractActivityC205003153m
    public final int W3() {
        return R.layout.__res_0x7f0d0b8c;
    }

    @Override // X.AbstractActivityC205003153m, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C043B.LIZJ(this, this.c);
    }

    @Override // X.AbstractActivityC205003153m, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C204989152y.LJIIL(false);
    }

    @Override // X.AbstractActivityC205003153m
    public final void initActions() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new C153Z() { // from class: X.153l
            @Override // X.C153Z
            public final void LIZ() throws JSONException {
                LuckyDogFlexibleDialog luckyDogFlexibleDialog = this.b;
                C043B.LIZJ(luckyDogFlexibleDialog, luckyDogFlexibleDialog.c);
                LuckyDogFlexibleDialog luckyDogFlexibleDialog2 = this.b;
                long j = luckyDogFlexibleDialog2.r;
                String str = luckyDogFlexibleDialog2.s;
                long jCurrentTimeMillis = System.currentTimeMillis();
                LuckyDogFlexibleDialog luckyDogFlexibleDialog3 = this.b;
                AnonymousClass1535.LJFF((int) ((jCurrentTimeMillis - luckyDogFlexibleDialog3.w) / 1000), j, str, "close", luckyDogFlexibleDialog3.f8139t);
                C151E.LJFF(this.b.r, "", "native click close", "native click close", true);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f8138m, new C205001153k(this));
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
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.di.LuckyDogFlexibleDialog", "com_bytedance_ug_sdk_luckydog_window_dialog_LuckyDogFlexibleDialog_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.wi.di.LuckyDogFlexibleDialog", "com_bytedance_ug_sdk_luckydog_window_dialog_LuckyDogFlexibleDialog_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC205003153m
    public final void initViews() {
        this.e = (RelativeLayout) findViewById(R.id.r6y);
        this.f = (TextView) findViewById(R.id.tv_title);
        this.g = (TextView) findViewById(R.id.tv_subtitle);
        this.h = (ImageView) findViewById(R.id.iv_close);
        this.i = (ImageView) findViewById(R.id.p_r_res_0x7f0a6bd6);
        this.j = (LinearLayout) findViewById(R.id.pqc);
        this.k = (TextView) findViewById(R.id.zim);
        this.l = (TextView) findViewById(R.id._3hy_res_0x7f0abf96);
        this.f8138m = (RelativeLayout) findViewById(R.id.wba);
        this.n = (LineGradientButton) findViewById(R.id.oq__res_0x7f0a627a);
        this.o = (ImageView) findViewById(R.id.msw);
        this.p = (TextView) findViewById(R.id.tv_confirm);
        C1511990pL8.LIZ(this.f);
        C1511990pL8.LIZ(this.l);
        C1511990pL8.LIZ(this.p);
    }

    @Override // X.AbstractActivityC205003153m
    public final void initData() throws JSONException {
        String string;
        Uri uriTryGetConvertedUri;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        int[] iArr;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            LuckyDogLogger.e("LuckyDogFlexibleActivity", "bundle == null");
            finish();
            return;
        }
        long j = extras.getLong("popup_id");
        this.r = j;
        if (LuckyDogLocalStorage.hasShownPopup(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popupId= ");
            sb.append(this.r);
            sb.append(" has shown");
            LuckyDogLogger.i("LuckyDogFlexibleActivity", StringBuilderCache.release(sb));
            C151E.LJFF(this.r, "", "native has show", "native has show", false);
            finish();
            return;
        }
        this.x = extras.getString("enter_from");
        this.y = extras.getLong("enter_time");
        this.z = extras.getInt("is_force");
        AnonymousClass1518.LJII(this.r);
        String string2 = extras.getString(MiPushMessage.KEY_TITLE);
        this.s = string2;
        if (!TextUtils.isEmpty(string2)) {
            this.f.setText(Html.fromHtml(this.s));
        }
        this.f8139t = extras.getString("popup_key");
        String string3 = extras.getString("sub_title");
        if (!TextUtils.isEmpty(string3)) {
            UIUtils.setViewVisibility(this.g, 0);
            this.g.setText(Html.fromHtml(string3));
        } else {
            UIUtils.setViewVisibility(this.g, 8);
        }
        String string4 = extras.getString("button_text");
        this.u = string4;
        if (!TextUtils.isEmpty(string4)) {
            this.p.setText(Html.fromHtml(this.u));
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("button_bg_color");
        if (stringArrayList != null && !stringArrayList.isEmpty()) {
            UIUtils.setViewVisibility(this.n, 8);
            try {
                if (stringArrayList.size() > 1) {
                    iArr = new int[stringArrayList.size()];
                    for (int i = 0; i < stringArrayList.size(); i++) {
                        iArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(stringArrayList.get(i));
                    }
                } else {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(stringArrayList.get(0));
                    iArr = new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor};
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setGradientType(0);
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(this, 22.0f));
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawable.setColors(iArr);
                this.f8138m.setBackground(gradientDrawable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.di.LuckyDogFlexibleDialog", "setButtonBg", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogFlexibleActivity", "setButtonBg exception:" + e);
            }
        } else {
            UIUtils.setViewVisibility(this.n, 0);
        }
        String string5 = extras.getString("button_bg_url");
        if (!TextUtils.isEmpty(string5)) {
            UIUtils.setViewVisibility(this.o, 0);
            Bitmap bitmapByGeckoUrl = ResLoadManager.getBitmapByGeckoUrl(string5);
            if (bitmapByGeckoUrl != null) {
                this.o.setImageBitmap(bitmapByGeckoUrl);
            } else {
                ResLoadManager.showImageWhenUrlLoaded(this.o, string5);
            }
        } else {
            UIUtils.setViewVisibility(this.o, 8);
        }
        if (extras.getBoolean("hide_close", false)) {
            UIUtils.setViewVisibility(this.h, 8);
        } else {
            UIUtils.setViewVisibility(this.h, 0);
            String string6 = extras.getString("close_color");
            if (!TextUtils.isEmpty(string6) && string6.startsWith("#") && string6.length() == 7) {
                this.h.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string6));
            }
        }
        String string7 = extras.getString("bg_color");
        if (!TextUtils.isEmpty(string7) && string7.startsWith("#") && string7.length() == 7) {
            ((GradientDrawable) this.e.getBackground()).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string7));
        }
        String string8 = extras.getString("pic_url");
        if (!TextUtils.isEmpty(string8) && (uriTryGetConvertedUri = ImagePreloadManager.getInstance().tryGetConvertedUri(string8)) != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(uriTryGetConvertedUri.getPath())) != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
            UIUtils.setViewVisibility(this.i, 0);
            this.i.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            String string9 = extras.getString("reward_amount");
            if (!TextUtils.isEmpty(string9)) {
                UIUtils.setViewVisibility(this.j, 0);
                this.k.setText(string9);
                String string10 = extras.getString("reward_unit");
                if (!TextUtils.isEmpty(string10)) {
                    this.l.setText(string10);
                }
            } else {
                UIUtils.setViewVisibility(this.j, 8);
            }
        } else {
            UIUtils.setViewVisibility(this.i, 8);
            UIUtils.setViewVisibility(this.j, 8);
        }
        this.q = extras.getString("schema");
        this.v = extras.getString("callback_url");
        if (!TextUtils.isEmpty(extras.getString("dialog_show_top_activity_name"))) {
            string = extras.getString("dialog_show_top_activity_name");
        } else {
            string = "";
        }
        AnonymousClass1535.LJI(this.z, this.s, this.f8139t, this.x, this.r, this.y, string);
        long j2 = this.r;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("current_activity_name = ");
        sb2.append(string);
        C151E.LJFF(j2, "", "native show success", StringBuilderCache.release(sb2), true);
        this.w = System.currentTimeMillis();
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
