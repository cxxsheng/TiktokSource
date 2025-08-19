package com.ss.android.ugc.aweme.dsp.playlist.edit;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19512111Fk;
import X.C2187601Acl;
import X.C2188591AeM;
import X.C2189431Afi;
import X.C536610KuO;
import X.InterfaceC539640KzH;
import Y.ACListenerS565S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS150S0100000_12;
import Y.AObjectS182S0100000_46;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS157S0101000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS8S3200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicPlaylistEditActivity extends AbstractActivityC2192071Ajy {
    public static final /* synthetic */ int r = 0;
    public View g;
    public TextView h;
    public View i;
    public RemoteImageView j;
    public View k;
    public TextView l;
    public Uri n;
    public boolean o;
    public C2188591AeM p;

    /* renamed from: m, reason: collision with root package name */
    public final C536610KuO f9621m = new C536610KuO(this);
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 381));

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        if (isFinishing()) {
            String strLIZIZ = this.f9621m.LIZIZ(this.n);
            if (strLIZIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strLIZIZ));
            }
            this.n = null;
        }
        super.onPause();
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

    public final void h4() {
        C2188591AeM c2188591AeM;
        if (this.o) {
            String strLIZIZ = this.f9621m.LIZIZ(this.n);
            if (strLIZIZ != null && (c2188591AeM = this.p) != null) {
                c2188591AeM.g.postValue(Boolean.TRUE);
                InterfaceC539640KzH interfaceC539640KzH = c2188591AeM.i;
                if (interfaceC539640KzH == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUploadHelper");
                    interfaceC539640KzH = null;
                }
                interfaceC539640KzH.LJIILJJIL(strLIZIZ, null);
                return;
            }
            return;
        }
        d4(null);
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C2187601Acl.LIZ = null;
        if (isFinishing()) {
            String strLIZIZ = this.f9621m.LIZIZ(this.n);
            if (strLIZIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strLIZIZ));
            }
            this.n = null;
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.edi.MusicPlaylistEditActivity", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusicPlaylistEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.edi.MusicPlaylistEditActivity", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusicPlaylistEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        CharSequence text;
        CharSequence text2;
        SongListInfo songListInfo = C2187601Acl.LIZ;
        if (songListInfo != null) {
            TextView textView = this.h;
            String str = null;
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            String title = songListInfo.getTitle();
            String str2 = "";
            if (title == null) {
                title = "";
            }
            if (Intrinsics.areEqual(title, strValueOf)) {
                strValueOf = null;
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                text2 = textView2.getText();
            } else {
                text2 = null;
            }
            String strValueOf2 = String.valueOf(text2);
            String desc = songListInfo.getDesc();
            if (desc != null) {
                str2 = desc;
            }
            if (!Intrinsics.areEqual(str2, strValueOf2)) {
                str = strValueOf2;
            }
            if (strValueOf == null && str == null && !this.o) {
                super.finish();
                return;
            }
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setMessage(R.string.__res_0x7f11604b);
        builder.setPositiveButton(R.string.__res_0x7f116090, new ACListenerS565S0100000_46(this, 7));
        builder.setNegativeButton(R.string.__res_0x7f11608f, new ACListenerS565S0100000_46(this, 8));
        builder.create().showDmtDialog();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable("KEY_ORIGINAL_PLAYLIST_INFO", C2187601Acl.LIZ);
        TextView textView = this.h;
        CharSequence text2 = null;
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        outState.putString("KEY_CUR_TITLE", String.valueOf(text));
        TextView textView2 = this.l;
        if (textView2 != null) {
            text2 = textView2.getText();
        }
        outState.putString("KEY_CUR_DESC", String.valueOf(text2));
        outState.putParcelable("KEY_CUR_COVER_URI", this.n);
    }

    public final void d4(AvatarUri avatarUri) {
        CharSequence text;
        CharSequence text2;
        String id;
        List<String> urlList;
        SongListInfo songListInfo = C2187601Acl.LIZ;
        if (songListInfo != null) {
            TextView textView = this.h;
            String uri = null;
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            String title = songListInfo.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            if (Intrinsics.areEqual(title, strValueOf)) {
                strValueOf = null;
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                text2 = textView2.getText();
            } else {
                text2 = null;
            }
            String strValueOf2 = String.valueOf(text2);
            String desc = songListInfo.getDesc();
            if (desc == null) {
                desc = "";
            }
            if (Intrinsics.areEqual(desc, strValueOf2)) {
                strValueOf2 = null;
            }
            if (strValueOf == null && strValueOf2 == null && avatarUri == null) {
                super.finish();
                return;
            }
            C2188591AeM c2188591AeM = this.p;
            if (c2188591AeM != null) {
                SongListInfo songListInfo2 = C2187601Acl.LIZ;
                if (songListInfo2 == null || (id = songListInfo2.getId()) == null) {
                    id = "";
                }
                Boolean value = c2188591AeM.g.getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    c2188591AeM.g.postValue(bool);
                }
                if (Intrinsics.areEqual(id, "kTempMusicPlaylistID")) {
                    c2188591AeM.h.postValue(bool);
                    SongListInfo songListInfo3 = C2187601Acl.LIZ;
                    if (songListInfo3 != null) {
                        if (strValueOf != null) {
                            songListInfo3.setTitle(strValueOf);
                            songListInfo3.setTitleModified(true);
                        } else {
                            songListInfo3.setTitleModified(false);
                        }
                        if (strValueOf2 != null) {
                            songListInfo3.setDesc(strValueOf2);
                        }
                        if (avatarUri != null && (urlList = avatarUri.getUrlList()) != null) {
                            songListInfo3.getPicUrl().setUrlList(urlList);
                            songListInfo3.getPicUrl().setUri(avatarUri.getUri());
                            songListInfo3.setPicUrlSource(2);
                        }
                        SongListStatusInfo statusInfo = songListInfo3.getStatusInfo();
                        if (statusInfo != null) {
                            statusInfo.setStatus(2);
                        }
                        Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                        String id2 = songListInfo3.getId();
                        if (id2 != null) {
                            str = id2;
                        }
                        MusicPlaylistChangeDispatcher.LIZ(str, songListInfo3, PlaylistChangeActionEnum.BASE_INFO);
                        return;
                    }
                    return;
                }
                if (avatarUri != null) {
                    uri = avatarUri.getUri();
                }
                String str2 = id;
                Disposable disposableSubscribe = DspRepository.LJIILIIL(str2, strValueOf, strValueOf2, uri, null, c2188591AeM.f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS8S3200000_46(c2188591AeM, strValueOf, strValueOf2, avatarUri, str2, 0), 56), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2188591AeM, 354), 56));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, c2188591AeM);
                SecApiImpl.LIZ().reportData("douyin_playlist_create");
            }
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SongListInfo songListInfoCopy;
        String path;
        String parent;
        String str;
        String name = MusicPlaylistEditActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23d4);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        this.g = findViewById(R.id.drb);
        this.h = (TextView) findViewById(R.id._2xp_res_0x7f0abbc6);
        this.i = findViewById(R.id.dq__res_0x7f0a1c8a);
        this.j = (RemoteImageView) findViewById(R.id.nb9);
        this.k = findViewById(R.id.dra);
        this.l = (TextView) findViewById(R.id._2xg_res_0x7f0abbbd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nb8), new DebounceOnClickListener() { // from class: X.1Ahp
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.finish();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._2xo_res_0x7f0abbc5), new DebounceOnClickListener() { // from class: X.1Ahq
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.h4();
            }
        });
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.1Ahj
                /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void doClick(android.view.View r6) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity r4 = r5.a
                        android.widget.TextView r0 = r4.h
                        if (r0 == 0) goto L1e
                        java.lang.CharSequence r3 = r0.getText()
                    La:
                        com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity r0 = r5.a
                        X.1AeM r0 = r0.p
                        r2 = 0
                        if (r0 == 0) goto L1c
                        boolean r0 = r0.f
                        r1 = 1
                        if (r0 != r1) goto L1c
                    L16:
                        r0 = 257(0x101, float:3.6E-43)
                        X.C540850L2y.LIZ(r4, r2, r3, r0, r1)
                        return
                    L1c:
                        r1 = 0
                        goto L16
                    L1e:
                        r3 = 0
                        goto La
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2190681Ahj.doClick(android.view.View):void");
                }
            });
        }
        View view2 = this.i;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: X.0Kzv
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    C536610KuO c536610KuO = this.a.f9621m;
                    List choseCover = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"更改封面", "拍照", "从相册中选", "取消"});
                    c536610KuO.getClass();
                    Intrinsics.checkNotNullParameter(choseCover, "choseCover");
                    C540060Kzx c540060Kzx = new C540060Kzx(c536610KuO.LIZ);
                    c540060Kzx.LIZJ = (String) choseCover.get(0);
                    c540060Kzx.LIZ(new C08VJ((String) choseCover.get(1), new ALambdaS157S0101000_12(c536610KuO, 0, 3)));
                    c540060Kzx.LIZ(new C08VJ((String) choseCover.get(2), new ALambdaS157S0101000_12(c536610KuO, 0, 4)));
                    String str2 = (String) choseCover.get(3);
                    AFLambdaS309S0000000_12 aFLambdaS309S0000000_12 = AFLambdaS309S0000000_12.get$arr$(113);
                    c540060Kzx.LIZLLL = str2;
                    c540060Kzx.LJ = aFLambdaS309S0000000_12;
                    c540060Kzx.LJFF = new ALambdaS843S0100000_12(c536610KuO, 72);
                    c540060Kzx.LIZIZ = R.style.__res_0x7f120315;
                    c540060Kzx.LIZIZ();
                }
            });
        }
        View view3 = this.k;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new DebounceOnClickListener() { // from class: X.1Ahk
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view4) {
                    CharSequence text;
                    boolean z;
                    MusicPlaylistEditActivity musicPlaylistEditActivity = this.a;
                    TextView textView = musicPlaylistEditActivity.l;
                    if (textView != null) {
                        text = textView.getText();
                    } else {
                        text = null;
                    }
                    C2188591AeM c2188591AeM = this.a.p;
                    if (c2188591AeM != null && c2188591AeM.f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C540850L2y.LIZ(musicPlaylistEditActivity, 1, text, 258, z);
                }
            });
        }
        C2188591AeM c2188591AeM = (C2188591AeM) ViewModelProviders.of(this).get(C2188591AeM.class);
        c2188591AeM.getClass();
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        WeakHandler weakHandler = new WeakHandler(c2188591AeM);
        QmiHandler.setName2(weakHandler, "MusicPlaylistEditViewModel_init");
        String str2 = null;
        c2188591AeM.i = c19512111Fk.createHeadUploadHelper(this, null, weakHandler, null);
        c2188591AeM.e = c2188591AeM.b;
        c2188591AeM.f = getIntent().getBooleanExtra("mini_luna", false);
        this.p = c2188591AeM;
        c2188591AeM.d.observe(this, new AObjectS150S0100000_12(this, 1));
        c2188591AeM.g.observe(this, new AObjectS150S0100000_12(this, 2));
        c2188591AeM.c.observe(this, new AObjectS182S0100000_46(this, 90));
        c2188591AeM.h.observe(this, new AObjectS182S0100000_46(this, 91));
        if (bundle != null) {
            SongListInfo songListInfo = (SongListInfo) bundle.getSerializable("KEY_ORIGINAL_PLAYLIST_INFO");
            C2187601Acl.LIZ = songListInfo;
            if (songListInfo != null && (songListInfoCopy = songListInfo.copy(songListInfo.id, songListInfo.title, songListInfo.picUrl, songListInfo.songCount, songListInfo.ownerInfo, songListInfo.type, songListInfo.desc, songListInfo.collectedCount, songListInfo.privacyStatus, songListInfo.isCollected, songListInfo.statusInfo, songListInfo.isInvalid, songListInfo.titleModified, songListInfo.picUrlSource, songListInfo.category, songListInfo.permission, songListInfo.createTime, songListInfo.collectTime, songListInfo.playlistVideoButton, songListInfo.dailyPlaylistInfo, songListInfo.baseColors)) != null) {
                songListInfoCopy.setTitle(bundle.getString("KEY_CUR_TITLE", songListInfoCopy.getTitle()));
                songListInfoCopy.setDesc(bundle.getString("KEY_CUR_DESC", songListInfoCopy.getDesc()));
            } else {
                songListInfoCopy = null;
            }
            this.n = (Uri) bundle.getParcelable("KEY_CUR_COVER_URI");
        } else {
            songListInfoCopy = C2187601Acl.LIZ;
        }
        if (songListInfoCopy != null) {
            TextView textView = this.h;
            if (textView != null) {
                textView.setText(songListInfoCopy.getTitle());
            }
            List<String> urlList = songListInfoCopy.getPicUrl().getUrlList();
            if (urlList != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                RemoteImageView remoteImageView = this.j;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(0);
                }
                RemoteImageView remoteImageView2 = this.j;
                List<String> urlList2 = songListInfoCopy.getPicUrl().getUrlList();
                if (urlList2 != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.first((List) urlList2);
                }
                FrescoHelper.bindImage(remoteImageView2, str2);
            } else if (this.n != null) {
                RemoteImageView remoteImageView3 = this.j;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
                RemoteImageView remoteImageView4 = this.j;
                if (remoteImageView4 != null) {
                    remoteImageView4.setImageURI(this.n);
                }
            } else {
                RemoteImageView remoteImageView5 = this.j;
                if (remoteImageView5 != null) {
                    remoteImageView5.setVisibility(8);
                }
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                textView2.setText(songListInfoCopy.getDesc());
            }
            C536610KuO c536610KuO = this.f9621m;
            String id = songListInfoCopy.getId();
            Intrinsics.checkNotNull(id);
            c536610KuO.getClass();
            Intrinsics.checkNotNullParameter(id, "<set-?>");
            c536610KuO.LJFF = id;
        }
        C536610KuO c536610KuO2 = this.f9621m;
        c536610KuO2.getClass();
        if (FileHelper.LJIILL() && FileHelper.LJIILLIIL() && !TextUtils.isEmpty("MusiclistCoverByCamera") && (parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(c536610KuO2.LIZ).getParent()) != null) {
            File file = new File(parent, "MusiclistCoverByCamera");
            FileHelper.LIZLLL(file);
            path = file.getPath();
            Intrinsics.checkNotNull(path);
        } else {
            path = "";
        }
        c536610KuO2.LIZLLL = path;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusicPlaylistEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0152, code lost:
    
        if (r8 == null) goto L77;
     */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r23, int r24, android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
