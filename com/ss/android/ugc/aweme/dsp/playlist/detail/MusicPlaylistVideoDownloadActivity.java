package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.AbstractActivityC2192071Ajy;
import X.C0L4Y;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19883912kE;
import X.C2189431Afi;
import X.C505320Jl1;
import X.C519850KKe;
import Y.AConsumerS99S0100000_12;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class MusicPlaylistVideoDownloadActivity extends AbstractActivityC2192071Ajy {
    public static final /* synthetic */ int l = 0;
    public C0L4Y g;
    public TextView h;
    public ImageView i;
    public String j;
    public ShootPlaylistAnchorConfig k;

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.de.MusicPlaylistVideoDownloadActivity", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistVideoDownloadActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.de.MusicPlaylistVideoDownloadActivity", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistVideoDownloadActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        C0L4Y c0l4y = this.g;
        if (c0l4y != null) {
            String str = c0l4y.h;
            if (str != null) {
                C19883912kE.LIZ.cancelPlaylistVideo(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(241), 26), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(242), 26));
            }
            Disposable disposable = c0l4y.e;
            if (disposable != null) {
                disposable.dispose();
            }
            Integer num = c0l4y.k;
            if (num != null) {
                DownloadServiceManager.INSTANCE.getDownloadService().cancel(num.intValue());
            }
        }
        super.onDestroy();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C519850KKe> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        String name = MusicPlaylistVideoDownloadActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d6);
        this.g = (C0L4Y) ViewModelProviders.of(this).get(C0L4Y.class);
        this.j = getIntent().getStringExtra("playlist_title");
        this.k = (ShootPlaylistAnchorConfig) getIntent().getParcelableExtra("extra_shoot_playlist_anchor");
        String stringExtra = getIntent().getStringExtra("cover_url");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(stringExtra);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.pwq));
        lightenImageRequestBuilderLoad.blur(new BlurOptions(24));
        lightenImageRequestBuilderLoad.resize(ReportExperiment.MASK_REPORT, ReportExperiment.MASK_REPORT);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLoad.display();
        this.h = (TextView) findViewById(R.id.progress);
        ImageView imageView = (ImageView) findViewById(R.id.close);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new DebounceOnClickListener() { // from class: X.0L4W
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C0L4Y c0l4y = this.a.g;
                if (c0l4y != null) {
                    c0l4y.Yk1("click_return");
                }
                this.a.finish();
            }
        });
        this.i = imageView;
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            layoutParams = imageView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            imageView3.requestLayout();
        }
        C0L4Y c0l4y = this.g;
        if (c0l4y != null && (mutableLiveData3 = c0l4y.o) != null) {
            mutableLiveData3.observe(this, new C505320Jl1(new ALambdaS896S0100000_12(this, 241)));
        }
        C0L4Y c0l4y2 = this.g;
        if (c0l4y2 != null && (mutableLiveData2 = c0l4y2.p) != null) {
            mutableLiveData2.observe(this, new C505320Jl1(new ALambdaS896S0100000_12(this, 247)));
        }
        C0L4Y c0l4y3 = this.g;
        if (c0l4y3 != null && (mutableLiveData = c0l4y3.n) != null) {
            mutableLiveData.observe(this, new C505320Jl1(new ALambdaS896S0100000_12(this, 248)));
        }
        if (!NetworkUtils.isNetworkAvailable(this)) {
            C0L4Y c0l4y4 = this.g;
            if (c0l4y4 != null) {
                c0l4y4.Yk1("no_internet");
            }
            DmtToast.makeNeutralToast(getApplicationContext(), getString(R.string.__res_0x7f115738)).show();
            finish();
            return;
        }
        C0L4Y c0l4y5 = this.g;
        if (c0l4y5 == null) {
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("playlist_id");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        c0l4y5.g = str;
        c0l4y5.f1642m = System.currentTimeMillis();
        Disposable disposableSubscribe = C19883912kE.LIZ.createPlaylistVideo(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0l4y5, 253), 26), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0l4y5, 254), 26));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, c0l4y5);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicPlaylistVideoDownloadActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
