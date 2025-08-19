package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2187601Acl;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2192121Ak3;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS165S0100000_28;
import Y.AObjectS182S0100000_46;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistPreviewActivity;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistPreviewActivity extends AbstractActivityC2192071Ajy {
    public static final /* synthetic */ int q = 0;
    public TextView g;
    public TextView h;
    public TextView i;
    public ImageView j;
    public C2192121Ak3 k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f9616m;
    public ImageView n;
    public ConstraintLayout o;
    public boolean p;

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

    public final void d4() {
        Observable.just(1).observeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS930S0100000_46(this, 329), 37));
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.de.mus16", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.de.mus16", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final Bitmap c4() {
        Integer numValueOf;
        Bitmap bitmapDecodeResource;
        Bitmap bitmapDecodeResource2;
        Bitmap bitmapDecodeResource3;
        C2192121Ak3 c2192121Ak3 = null;
        if (!this.p) {
            return null;
        }
        SongListInfo songListInfo = C2187601Acl.LIZ;
        if (songListInfo != null) {
            numValueOf = Integer.valueOf(songListInfo.getCategory());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            try {
                bitmapDecodeResource3 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f084550);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.de.mus16", "glunpla5defbit", "java/lang/Throwable", ProfileManager.VERSION);
                bitmapDecodeResource3 = null;
            }
            C2192121Ak3 c2192121Ak32 = this.k;
            if (c2192121Ak32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                c2192121Ak3 = c2192121Ak32;
            }
            c2192121Ak3.j = bitmapDecodeResource3;
            return bitmapDecodeResource3;
        }
        if (numValueOf != null && numValueOf.intValue() == 7) {
            try {
                bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08454f);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.de.mus16", "glunlis2lat2pla5defbit", "java/lang/Throwable", ProfileManager.VERSION);
                bitmapDecodeResource2 = null;
            }
            C2192121Ak3 c2192121Ak33 = this.k;
            if (c2192121Ak33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                c2192121Ak3 = c2192121Ak33;
            }
            c2192121Ak3.j = bitmapDecodeResource2;
            return bitmapDecodeResource2;
        }
        try {
            bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f084508);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ds.pla6.de.mus16", "gotpla5defbit", "java/lang/Throwable", ProfileManager.VERSION);
            bitmapDecodeResource = null;
        }
        C2192121Ak3 c2192121Ak34 = this.k;
        if (c2192121Ak34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            c2192121Ak3 = c2192121Ak34;
        }
        c2192121Ak3.j = bitmapDecodeResource;
        return bitmapDecodeResource;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MobParam mobParam;
        String previousPage;
        String enterFrom;
        String enterMethod;
        String desc;
        String str;
        String secUid;
        boolean z;
        SongListInfo songListInfo;
        SongListInfo songListInfo2;
        SongListPermission permission;
        SongListOwnerInfo ownerInfo;
        PlaylistPicURLStruct picUrl;
        List<String> urlList;
        String name = MusicPlaylistPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23ce);
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) C2192121Ak3.class);
        final C2192121Ak3 c2192121Ak3 = (C2192121Ak3) viewModel;
        SongListInfo songListInfo3 = C2187601Acl.LIZ;
        PageContext pageContext = c2192121Ak3.b;
        C2192121Ak3 c2192121Ak32 = null;
        if (pageContext != null) {
            mobParam = pageContext.c;
        } else {
            mobParam = null;
        }
        if (mobParam != null) {
            previousPage = mobParam.getPreviousPage();
            enterFrom = mobParam.getEnterFrom();
            enterMethod = mobParam.getEnterMethod();
        } else {
            previousPage = null;
            enterFrom = null;
            enterMethod = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_playlist_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logEnterPlaylistInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        c2192121Ak3.f.postValue(Boolean.FALSE);
        boolean z2 = true;
        if (songListInfo3 != null) {
            c2192121Ak3.c = songListInfo3;
            c2192121Ak3.d.postValue(songListInfo3.getTitle());
            MutableLiveData<String> mutableLiveData = c2192121Ak3.e;
            SongListInfo songListInfo4 = c2192121Ak3.c;
            if (songListInfo4 != null) {
                desc = songListInfo4.getDesc();
            } else {
                desc = null;
            }
            mutableLiveData.postValue(desc);
            SongListInfo songListInfo5 = c2192121Ak3.c;
            if (songListInfo5 != null && (picUrl = songListInfo5.getPicUrl()) != null && (urlList = picUrl.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            } else {
                str = null;
            }
            c2192121Ak3.k = str;
            MutableLiveData<Boolean> mutableLiveData2 = c2192121Ak3.g;
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            SongListInfo songListInfo6 = c2192121Ak3.c;
            if (songListInfo6 != null && (ownerInfo = songListInfo6.getOwnerInfo()) != null) {
                secUid = ownerInfo.getSecUid();
            } else {
                secUid = null;
            }
            if (!Intrinsics.areEqual(curSecUserId, secUid) || ((songListInfo = c2192121Ak3.c) != null && C2189441Afj.LIZIZ(songListInfo) && (songListInfo2 = c2192121Ak3.c) != null && (permission = songListInfo2.getPermission()) != null && !permission.getEditEnable())) {
                z = true;
            } else {
                z = false;
            }
            mutableLiveData2.postValue(Boolean.valueOf(z));
        }
        if (c2192121Ak3.g.getValue() == null) {
            c2192121Ak3.g.setValue(Boolean.TRUE);
        }
        if (!TextUtils.isEmpty(c2192121Ak3.k)) {
            Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(c2192121Ak3.k)).build(), c2192121Ak3).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0tZI
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "封面加载失败", 0));
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap != null) {
                        c2192121Ak3.j = bitmap.copy(bitmap.getConfig(), true);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "封面加载失败", 0));
                    }
                    c2192121Ak3.f.postValue(Boolean.TRUE);
                }
            }, UiThreadImmediateExecutorService.getInstance());
        }
        Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistPreviewViewModel");
        this.k = c2192121Ak3;
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra("mini_luna", false)) {
            z2 = false;
        }
        this.p = z2;
        View viewFindViewById = findViewById(R.id.cue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cud);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.cuf);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rvi);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.j = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id._0ci_res_0x7f0aabc9);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.l = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id._0ch_res_0x7f0aabc8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.f9616m = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.c_x_res_0x7f0a19ab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.n = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.o = (ConstraintLayout) viewFindViewById8;
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditionButton");
            textView = null;
        }
        C2189431Afi.LIZLLL(R.color.__res_0x7f060078, textView);
        TextView textView2 = this.g;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownloadButtonOwner");
            textView2 = null;
        }
        C2189431Afi.LIZLLL(R.color.__res_0x7f060078, textView2);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownloadButtonGuest");
            textView3 = null;
        }
        C2189431Afi.LIZLLL(R.color.__res_0x7f060078, textView3);
        TextView textView4 = this.g;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownloadButtonOwner");
            textView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new DebounceOnClickListener() { // from class: X.1Ak1
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.d4();
            }
        });
        TextView textView5 = this.h;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownloadButtonGuest");
            textView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new DebounceOnClickListener() { // from class: X.1Ak2
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.d4();
            }
        });
        TextView textView6 = this.i;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditionButton");
            textView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new DebounceOnClickListener() { // from class: X.1AhZ
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                MobParam mobParam2;
                C2192121Ak3 c2192121Ak33 = this.a.k;
                PageContext pageContext2 = null;
                mobParam = null;
                MobParam mobParam3 = null;
                if (c2192121Ak33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    c2192121Ak33 = null;
                }
                SongListInfo songListInfo7 = c2192121Ak33.c;
                if (songListInfo7 != null) {
                    MusicPlaylistPreviewActivity musicPlaylistPreviewActivity = this.a;
                    PageContext pageContext3 = musicPlaylistPreviewActivity.c;
                    if (pageContext3 != null) {
                        PageContext.CREATOR.getClass();
                        PageContext pageContextLIZ = C2191591AjC.LIZ(pageContext3);
                        PageContext pageContext4 = musicPlaylistPreviewActivity.c;
                        if (pageContext4 != null && (mobParam2 = pageContext4.c) != null) {
                            mobParam3 = (MobParam) C418600GMt.LIZ(mobParam2);
                        }
                        pageContextLIZ.c = mobParam3;
                        if (mobParam3 != null) {
                            mobParam3.setEnterFrom("preview");
                        }
                        pageContext2 = pageContextLIZ;
                    }
                    C2187631Aco.LIZ(musicPlaylistPreviewActivity, songListInfo7, pageContext2, musicPlaylistPreviewActivity.p);
                    musicPlaylistPreviewActivity.finish();
                }
            }
        });
        ImageView imageView = this.n;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackButton");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new DebounceOnClickListener() { // from class: X.1Ak0
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.finish();
            }
        });
        C2192121Ak3 c2192121Ak33 = this.k;
        if (c2192121Ak33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            c2192121Ak33 = null;
        }
        c2192121Ak33.g.observe(this, new AObjectS182S0100000_46(this, 86));
        C2192121Ak3 c2192121Ak34 = this.k;
        if (c2192121Ak34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            c2192121Ak34 = null;
        }
        c2192121Ak34.e.observe(this, new AObjectS182S0100000_46(this, 87));
        C2192121Ak3 c2192121Ak35 = this.k;
        if (c2192121Ak35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            c2192121Ak35 = null;
        }
        c2192121Ak35.d.observe(this, new AObjectS182S0100000_46(this, 88));
        C2192121Ak3 c2192121Ak36 = this.k;
        if (c2192121Ak36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            c2192121Ak36 = null;
        }
        c2192121Ak36.f.observe(this, new AObjectS182S0100000_46(this, 89));
        C2192121Ak3 c2192121Ak37 = this.k;
        if (c2192121Ak37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            c2192121Ak37 = null;
        }
        c2192121Ak37.h.observe(this, new AObjectS165S0100000_28(this, 40));
        C2192121Ak3 c2192121Ak38 = this.k;
        if (c2192121Ak38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            c2192121Ak32 = c2192121Ak38;
        }
        c2192121Ak32.i.observe(this, new AObjectS165S0100000_28(this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        try {
            StatusBarUtils.setTransparentSystemUI(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.de.mus16", "con31stabar", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("ConfigureStatusBar for playlist preview crash");
        }
        if (ToolUtils.isFlyme()) {
            StatusBarUtils.setTranslucent(this);
        }
        View viewFindViewById9 = findViewById(R.id._0wg_res_0x7f0aaf00);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        ViewGroup.LayoutParams layoutParams = viewFindViewById9.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        viewFindViewById9.requestLayout();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicPlaylistPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
