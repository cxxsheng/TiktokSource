package com.ss.android.ugc.aweme.music.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1343990kyA;
import Y.ACListenerS552S0100000_28;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.music.presenter.EditOriginMusicTitlePresenter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class EditOriginMusicTitleActivity extends AmeSSActivity implements InterfaceC1343990kyA {
    public static final /* synthetic */ int g = 0;
    public Button a;
    public EditText b;
    public ImageButton c;
    public String d;
    public String e;
    public EditOriginMusicTitlePresenter f;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ui.edi37", "com_ss_android_ugc_aweme_music_ui_EditOriginMusicTitleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mu.ui.edi37", "com_ss_android_ugc_aweme_music_ui_EditOriginMusicTitleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(boolean z) {
        int i;
        Drawable background = this.a.getBackground();
        if (z) {
            i = 255;
        } else {
            i = 150;
        }
        background.setAlpha(i);
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060005));
        this.a.setEnabled(z);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d263e);
        new EditOriginMusicTitleActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        this.f = new EditOriginMusicTitlePresenter(this);
        this.e = getIntent().getStringExtra("MUSIC_TITLE");
        X3(false);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
        this.b.addTextChangedListener(new TextWatcher() { // from class: X.0ky3
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.length() > 0) {
                    this.a.X3(true);
                    this.a.c.setVisibility(0);
                } else {
                    this.a.X3(false);
                    this.a.c.setVisibility(4);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.status_bar), new LinearLayout.LayoutParams(-1, StatusBarUtils.getStatusBarHeight(this)));
    }

    public void onViewClicked(View view) throws JSONException {
        int id = view.getId();
        if (id == R.id.back_btn) {
            finish();
            return;
        }
        if (id == R.id.f_7_res_0x7f0a2d06) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("music_id", this.e);
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("save_sound_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity", "com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity", "onViewClicked", "(Landroid/view/View;)V", "0");
            String strTrim = this.b.getText().toString().trim().replaceAll("[ ]{2,}", " ").trim();
            if (!Pattern.matches("[._ \\u0030-\\u0039\\u0041-\\u005A\\u005F\\u0061-\\u007A\\u00C0-\\u02B8\\u0370-\\u058F\\u0600-\\u077F\\u0900-\\u1DBF\\u1E00-\\u1FFF\\u2150-\\u218F\\u2C00-\\u2DDF\\u2E80-\\u2FDF\\u3040-\\u31FF\\u3400-\\u4DBF\\u4E00-\\uA6FF\\uA720-\\uABFF\\uAC00-\\uD7A3]+", strTrim)) {
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f1129f3).show();
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(MiPushMessage.KEY_TITLE, strTrim);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ui.edi37", "ovcli3", "org/json/JSONException", ProfileManager.VERSION);
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("confirm_title");
            mobClickObtain.setLabelName("song_cover");
            mobClickObtain.setValue(this.e);
            mobClickObtain.setJsonObject(jSONObject);
            MobClickHelper.onEvent(mobClickObtain);
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("original_title_change_alert");
            mobClickObtain2.setLabelName("original_music");
            MobClickHelper.onEvent(mobClickObtain2);
            this.d = strTrim;
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(R.string.__res_0x7f111e61);
            builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS552S0100000_28(this, 32));
            builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0ky9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.setCancelable(false);
            builder.show();
            return;
        }
        if (id != R.id.dtd) {
            return;
        }
        this.b.setText("");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
