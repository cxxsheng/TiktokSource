package com.ss.android.ugc.aweme.dsp.playlist.edit;

import X.AbstractActivityC2192071Ajy;
import X.C0L3A;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2189431Afi;
import X.C508990Jqw;
import X.C540860L2z;
import Y.ACListenerS49S0100000_12;
import Y.ACListenerS540S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AObjectS150S0100000_12;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.ui.TitleBarView;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistTextEditActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class MusicPlaylistTextEditActivity extends AbstractActivityC2192071Ajy {
    public static final /* synthetic */ int o = 0;
    public int h;
    public int j;
    public CharSequence k;
    public String l;
    public Map<Integer, View> g = new LinkedHashMap();
    public String i = "";

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9622m = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 74));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 73));

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.edi.MusicPlaylistTextEditActivity", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusicPlaylistTextEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.edi.MusicPlaylistTextEditActivity", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusicPlaylistTextEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4() {
        Editable text;
        AppCompatEditText appCompatEditText = (AppCompatEditText) _$_findCachedViewById(R.id.hwi);
        Editable text2 = null;
        if (appCompatEditText != null) {
            text = appCompatEditText.getText();
        } else {
            text = null;
        }
        if (TextUtils.isEmpty(text)) {
            if (TextUtils.isEmpty(this.l)) {
                Intent intent = new Intent();
                intent.putExtra("playlist_edit_result", "");
                setResult(-1, intent);
                finish();
                return;
            }
            DmtToast.makeNeutralToast(this, this.l).show();
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("mini_luna", false);
        C540860L2z c540860L2z = (C540860L2z) this.f9622m.getValue();
        AppCompatEditText appCompatEditText2 = (AppCompatEditText) _$_findCachedViewById(R.id.hwi);
        if (appCompatEditText2 != null) {
            text2 = appCompatEditText2.getText();
        }
        String word = String.valueOf(text2);
        int i = this.h;
        c540860L2z.getClass();
        Intrinsics.checkNotNullParameter(word, "word");
        c540860L2z.e.postValue(Boolean.TRUE);
        Disposable disposableSubscribe = DspRepository.LIZJ(i, word, booleanExtra).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c540860L2z, 258), 27), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c540860L2z, 259), 27));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, c540860L2z);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = this.g.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TextView textView;
        String name = MusicPlaylistTextEditActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d5);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        int intExtra = getIntent().getIntExtra("KEY_TYPE", 0);
        this.h = intExtra;
        if (intExtra != 0) {
            if (intExtra == 1) {
                String string = getString(R.string.__res_0x7f116069);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.i = string;
                this.j = 1000;
            }
        } else {
            String string2 = getString(R.string.__res_0x7f1160af);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.i = string2;
            this.j = 30;
            this.l = getString(R.string.__res_0x7f116054);
        }
        this.k = getIntent().getCharSequenceExtra("KEY_ORIGINAL_VALUE");
        ((TitleBarView) _$_findCachedViewById(R.id._0u6_res_0x7f0aaec9)).setTitle(this.i);
        ((TitleBarView) _$_findCachedViewById(R.id._0u6_res_0x7f0aaec9)).setBackListener(new C0L3A() { // from class: X.0L30
            @Override // X.C0L3A
            public final boolean LIZ() {
                Editable text;
                AppCompatEditText appCompatEditText = (AppCompatEditText) this.LIZ._$_findCachedViewById(R.id.hwi);
                if (appCompatEditText != null) {
                    text = appCompatEditText.getText();
                } else {
                    text = null;
                }
                if (TextUtils.equals(text, this.LIZ.k)) {
                    return false;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(this.LIZ);
                MusicPlaylistTextEditActivity musicPlaylistTextEditActivity = this.LIZ;
                builder.setMessage(R.string.__res_0x7f11604b);
                builder.setPositiveButton(R.string.__res_0x7f116090, new ACListenerS540S0100000_12(musicPlaylistTextEditActivity, 5));
                builder.setNegativeButton(R.string.__res_0x7f11608f, new ACListenerS540S0100000_12(musicPlaylistTextEditActivity, 6));
                builder.create().showDmtDialog();
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1kk_res_0x7f0ab369), new ACListenerS49S0100000_12(this, 17));
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hwi);
        String str = this.l;
        if (str == null) {
            str = "";
        }
        textView2.setHint(str);
        textView2.addTextChangedListener(new TextWatcher() { // from class: X.0L2x
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null) {
                    MusicPlaylistTextEditActivity musicPlaylistTextEditActivity = this.a;
                    int length = editable.length();
                    int i = musicPlaylistTextEditActivity.j;
                    if (length > i) {
                        editable.delete(i, editable.length());
                        DmtToast.makeNeutralToast(musicPlaylistTextEditActivity, R.string.__res_0x7f116066).show();
                    }
                    ((TextView) musicPlaylistTextEditActivity._$_findCachedViewById(R.id._1le_res_0x7f0ab38b)).setText(musicPlaylistTextEditActivity.getString(R.string.__res_0x7f116095, Integer.valueOf(editable.length()), Integer.valueOf(musicPlaylistTextEditActivity.j)));
                }
            }
        });
        C2189431Afi.LIZLLL(R.color.BGInput, textView2);
        C540860L2z c540860L2z = (C540860L2z) this.f9622m.getValue();
        c540860L2z.e.observe(this, new AObjectS150S0100000_12(this, 3));
        c540860L2z.c.observe(this, new C508990Jqw(new ALambdaS896S0100000_12(this, 257)));
        c540860L2z.d.observe(this, new AObjectS150S0100000_12(this, 4));
        if (bundle == null && (textView = (TextView) _$_findCachedViewById(R.id.hwi)) != null) {
            textView.setText(this.k);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicPlaylistTextEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
