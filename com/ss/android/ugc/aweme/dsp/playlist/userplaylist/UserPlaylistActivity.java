package com.ss.android.ugc.aweme.dsp.playlist.userplaylist;

import X.C0L28;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2187561Ach;
import X.C2188081AdX;
import X.C2188531AeG;
import X.C2189311AfW;
import X.C2189341AfZ;
import X.C2190031Agg;
import X.C2191221Aib;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2192731Al2;
import X.InterfaceC1421905ag;
import X.InterfaceC1512505pI;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190141Agr;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS57S0200000_46;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS146S0100000_6;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCursor;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class UserPlaylistActivity extends C0L28 implements InterfaceC1421905ag, InterfaceC2190111Ago {

    /* renamed from: m, reason: collision with root package name */
    public String f9627m;
    public C2191221Aib n;
    public String o;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public MinibarView f9628t;
    public BaseUserPlaylistViewModel w;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(205));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 382));
    public MusicMixedCursor p = new MusicMixedCursor(0, 0);
    public boolean q = true;
    public int r = 50;
    public final C2189311AfW u = new C2189311AfW(this, false);
    public final LinearLayoutManager v = new LinearLayoutManager(this);
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 383));

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C2188081AdX.LIZIZ(this);
    }

    @Override // X.InterfaceC1421905ag
    public final boolean x2() {
        return TextUtils.equals(this.o, AccountProxyService.userService().getCurSecUserId());
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        PageContext pageContext;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
        if (!(parcelableExtra instanceof PageContext) || (pageContext = (PageContext) parcelableExtra) == null) {
            return null;
        }
        pageContext.a = "playlist_collection";
        MobParam mobParam = pageContext.c;
        if (mobParam != null) {
            mobParam.setPageName("playlist_collection");
        }
        return pageContext;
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

    @Override // X.InterfaceC1421905ag
    public final void LJJLIIIJILLIZJL() {
        C2190031Agg.LIZ(MusicPlaylistCreateBottomDialog.Companion, new InterfaceC2190141Agr() { // from class: X.1Adb
            @Override // X.InterfaceC2190141Agr
            public final void LIZ(SongListInfo songListInfo, MusicPlaylistCreateResponse musicPlaylistCreateResponse) {
                PageContext pageContextLIZ;
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                Intrinsics.checkNotNullParameter(musicPlaylistCreateResponse, "musicPlaylistCreateResponse");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116063).show();
                UserPlaylistActivity userPlaylistActivity = this.LIZ;
                String id = songListInfo.getId();
                int category = songListInfo.getCategory();
                PageContext pageContext = this.LIZ.c;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext);
                    UserPlaylistActivity userPlaylistActivity2 = this.LIZ;
                    MobParam mobParam = pageContextLIZ.c;
                    if (mobParam != null) {
                        mobParam.setQueueName(MusicLoggerUtil.LJIIJ(songListInfo, true));
                    }
                    MobParam mobParam2 = pageContextLIZ.c;
                    if (mobParam2 != null) {
                        mobParam2.setEnterFrom((String) userPlaylistActivity2.l.getValue());
                    }
                    MobParam mobParam3 = pageContextLIZ.c;
                    if (mobParam3 != null) {
                        mobParam3.setEnterMethod("create_card");
                    }
                } else {
                    pageContextLIZ = null;
                }
                C2187561Ach.LIZ(userPlaylistActivity, id, category, pageContextLIZ, musicPlaylistCreateResponse.getSongListInfo(), null, 0, false, null, 2016);
            }
        }, null, (String) this.l.getValue(), "create_card", this.c, null, null, null, null, null, false, 2018).show(getSupportFragmentManager(), "MusicPlaylistCreateBottomDialog");
    }

    @Override // X.C0L28, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.userplaylist.UserPlaylistActivity", "com_ss_android_ugc_aweme_dsp_playlist_userplaylist_UserPlaylistActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.userplaylist.UserPlaylistActivity", "com_ss_android_ugc_aweme_dsp_playlist_userplaylist_UserPlaylistActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        if (!x2()) {
            return;
        }
        this.u.LLLLLZIL(playlistId);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    @Override // X.InterfaceC1421905ag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b0(X.C2189341AfZ r4) throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            boolean r0 = r3.x2()
            if (r0 == 0) goto L3a
            if (r4 == 0) goto L3d
            com.ss.android.ugc.aweme.apibean.SongListInfo r0 = r4.LIZ
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.apibean.SongListPermission r0 = r0.getPermission()
            if (r0 == 0) goto L3d
            boolean r1 = r0.getDeleteEnable()
            r0 = 1
            if (r1 != r0) goto L3d
        L19:
            r2 = 0
            if (r0 != 0) goto L3f
            if (r4 == 0) goto L3b
            com.ss.android.ugc.aweme.apibean.SongListInfo r0 = r4.LIZ
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.apibean.SongListOwnerInfo r0 = r0.getOwnerInfo()
            if (r0 == 0) goto L3b
            java.lang.String r1 = r0.getSecUid()
        L2c:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurSecUserId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L3f
        L3a:
            return
        L3b:
            r1 = r2
            goto L2c
        L3d:
            r0 = 0
            goto L19
        L3f:
            android.content.res.Resources r1 = r3.getResources()
            r0 = 2131845265(0x7f116091, float:1.9323946E38)
            java.lang.String r0 = r1.getString(r0)
            r3.k4(r0, r2, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity.b0(X.1AfZ):void");
    }

    @Override // X.InterfaceC1421905ag
    public final void LLL(C2189341AfZ c2189341AfZ) throws Resources.NotFoundException {
        SongListInfo songListInfo;
        Object second;
        boolean z;
        if (c2189341AfZ != null && (songListInfo = c2189341AfZ.LIZ) != null) {
            PageContext pageContextLIZ = null;
            if (songListInfo.isInvalid()) {
                SongListStatusInfo statusInfo = songListInfo.getStatusInfo();
                if (statusInfo != null && statusInfo.getStatus() == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    k4(getResources().getString(R.string.__res_0x7f116068), Integer.valueOf(R.string.__res_0x7f11608e), Integer.valueOf(R.string.__res_0x7f1160a2), c2189341AfZ);
                    return;
                } else if (songListInfo.getPrivacyStatus() == 0) {
                    k4(getResources().getString(R.string.__res_0x7f1160a0), Integer.valueOf(R.string.__res_0x7f11608e), Integer.valueOf(R.string.__res_0x7f1160a2), c2189341AfZ);
                    return;
                } else {
                    k4(getResources().getString(R.string.__res_0x7f116067), null, null, c2189341AfZ);
                    return;
                }
            }
            Pair pair = new Pair(this, songListInfo.getId());
            Object first = pair.getFirst();
            if (first != null && (second = pair.getSecond()) != null) {
                String str = (String) second;
                Context context = (Context) first;
                int category = songListInfo.getCategory();
                PageContext pageContext = this.c;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext);
                    MobParam mobParam = pageContextLIZ.c;
                    if (mobParam != null) {
                        mobParam.setQueueName(MusicLoggerUtil.LJIIJ(c2189341AfZ.LIZ, x2()));
                    }
                    MobParam mobParam2 = pageContextLIZ.c;
                    if (mobParam2 != null) {
                        mobParam2.setEnterFrom((String) this.l.getValue());
                    }
                }
                C2187561Ach.LIZ(context, str, category, pageContextLIZ, null, null, 0, false, null, 2032);
            }
            MusicLoggerUtil.LJIILJJIL((String) this.l.getValue(), songListInfo);
        }
    }

    @Override // X.C0L28, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String str;
        C2192731Al2 c2192731Al2;
        BaseUserPlaylistViewModel baseUserPlaylistViewModel;
        MinibarLogicCenter minibarLogicCenter;
        String name = UserPlaylistActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        h4(R.layout.__res_0x7f0d23cf);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            this.o = C2191621AjF.LIZJ(mDPageKey).LJ;
            this.n = C2191621AjF.LIZLLL(mDPageKey);
        }
        if (x2()) {
            str = "my_music";
        } else {
            str = "others_music";
        }
        this.f9627m = str;
        String string = getResources().getString(R.string.__res_0x7f1160a4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = this.i;
        MinibarView minibarView = null;
        if (textView2 != null) {
            ViewExtensionFunctionsKt.setBold(textView2, false, false);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.weg);
        this.s = recyclerView;
        if (recyclerView != null) {
            C2189311AfW c2189311AfW = this.u;
            c2189311AfW.o = new InterfaceC1512505pI() { // from class: X.1AfX
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    UserPlaylistActivity userPlaylistActivity = this.a;
                    if (!userPlaylistActivity.q) {
                        userPlaylistActivity.u.LLLLLLLLLL();
                        return;
                    }
                    if (userPlaylistActivity.b == null) {
                        return;
                    }
                    int i = userPlaylistActivity.r;
                    MusicMixedCursor musicMixedCursor = userPlaylistActivity.p;
                    userPlaylistActivity.u.showLoadMoreLoading();
                    BaseUserPlaylistViewModel baseUserPlaylistViewModel2 = userPlaylistActivity.w;
                    if (baseUserPlaylistViewModel2 == null) {
                        return;
                    }
                    baseUserPlaylistViewModel2.cl1(userPlaylistActivity.o, i, musicMixedCursor);
                }
            };
            recyclerView.setAdapter(c2189311AfW);
        }
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.v);
        }
        MinibarView minibarView2 = (MinibarView) findViewById(R.id.thz);
        if (minibarView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minibarView2, new ACListenerS57S0200000_46(this, minibarView2, 4));
            minibarView2.setPlayButtonClickListener(new ACListenerS43S0100000_6(this, 452));
            minibarView2.setGuideUseClickListener(new ACListenerS82S0100000_46(this, 24));
            minibarView2.setPlayListClickListener(new ACListenerS43S0100000_6(this, 453));
            minibarView = minibarView2;
        }
        this.f9628t = minibarView;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) MixedUserPlaylistViewModel.class);
        BaseUserPlaylistViewModel baseUserPlaylistViewModel2 = (BaseUserPlaylistViewModel) viewModel;
        baseUserPlaylistViewModel2.al1(this.b);
        baseUserPlaylistViewModel2.i = (String) this.l.getValue();
        baseUserPlaylistViewModel2.h = this.f9627m;
        baseUserPlaylistViewModel2.c.observe(this, new AObjectS182S0100000_46(this, 92));
        MinibarLogicCenter minibarLogicCenter2 = baseUserPlaylistViewModel2.f;
        minibarLogicCenter2.e.observe(this, new AObjectS182S0100000_46(this, 93));
        minibarLogicCenter2.g.observe(this, new AObjectS182S0100000_46(this, 94));
        minibarLogicCenter2.f.observe(this, new AObjectS182S0100000_46(this, 95));
        minibarLogicCenter2.h.observe(this, new AObjectS182S0100000_46(this, 96));
        baseUserPlaylistViewModel2.d.observe(this, new AObjectS182S0100000_46(this, 97));
        baseUserPlaylistViewModel2.e.observe(this, new AObjectS146S0100000_6(this, BuildConfig.VERSION_CODE));
        this.w = (BaseUserPlaylistViewModel) viewModel;
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        musicMixedCollectionsResponse.setMixedHasMore(Boolean.TRUE);
        j4(musicMixedCollectionsResponse, true);
        MusicMixedCursor musicMixedCursor = new MusicMixedCursor(0L, 0L);
        if (this.q && this.b != null) {
            this.u.showLoadMoreLoading();
            BaseUserPlaylistViewModel baseUserPlaylistViewModel3 = this.w;
            if (baseUserPlaylistViewModel3 != null) {
                baseUserPlaylistViewModel3.cl1(this.o, 50, musicMixedCursor);
            }
        }
        C2191221Aib c2191221Aib = this.n;
        if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null && c2192731Al2.LJIILIIL() != null && (baseUserPlaylistViewModel = this.w) != null && (minibarLogicCenter = baseUserPlaylistViewModel.f) != null) {
            minibarLogicCenter.LJIIJJI(false);
        }
        C2188081AdX.LIZ(this);
    }

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum) {
        C2188531AeG.LIZ(songListInfo, playlistChangeActionEnum);
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
        if (!x2()) {
            return;
        }
        C2189311AfW c2189311AfW = this.u;
        c2189311AfW.getClass();
        if (c2189311AfW.LLLLLZL().size() >= 1) {
            c2189311AfW.LLLLZ(playlistHeadBean);
            c2189311AfW.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UserPlaylistActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j4(com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse r10, boolean r11) {
        /*
            r9 = this;
            if (r10 == 0) goto L82
            java.lang.Boolean r1 = r10.getMixedHasMore()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        Lc:
            r9.q = r0
            com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCursor r5 = new com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCursor
            r2 = 0
            if (r10 == 0) goto L7d
            java.lang.Long r0 = r10.getCreatedCursor()
            if (r0 == 0) goto L7d
            long r0 = r0.longValue()
        L1e:
            java.lang.Long r4 = r10.getCollectedCursor()
            if (r4 == 0) goto L28
            long r2 = r4.longValue()
        L28:
            r5.<init>(r0, r2)
            r9.p = r5
            boolean r0 = r9.q
            if (r0 == 0) goto L7b
            r0 = 50
        L33:
            r9.r = r0
            if (r10 == 0) goto L79
            java.util.ArrayList r0 = r10.getMixedPlaylist()
            if (r0 == 0) goto L79
            java.util.List r1 = X.C2189431Afi.LJFF(r0)
        L41:
            r6 = 1
            if (r11 == 0) goto L70
            r8 = 1
        L45:
            X.1Adt r2 = X.C2188301Adt.LIZIZ
            java.lang.String r3 = "UserPlaylistActivity"
            X.1AfW r0 = r9.u
            java.util.ArrayList<X.1AfZ> r0 = r0.x
            int r4 = r0.size()
            int r4 = r4 + r8
            boolean r5 = r9.q
            r7 = 0
            r2.LJFF(r3, r4, r5, r6, r7, r8)
            if (r11 == 0) goto L84
            X.1AfW r2 = r9.u
            boolean r1 = r9.x2()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r0 = r0.getNickname()
            r2.LLLLZIL(r0, r1)
            return
        L70:
            if (r1 == 0) goto L77
            int r8 = r1.size()
            goto L45
        L77:
            r8 = 0
            goto L45
        L79:
            r1 = 0
            goto L41
        L7b:
            r0 = 0
            goto L33
        L7d:
            r0 = 0
            if (r10 == 0) goto L28
            goto L1e
        L82:
            r0 = 0
            goto Lc
        L84:
            if (r1 == 0) goto Lba
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lba
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L9b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.apibean.SongListInfo r2 = (com.ss.android.ugc.aweme.apibean.SongListInfo) r2
            int r0 = r2.getType()
            r2.setGroup(r0)
            X.1AfZ r1 = new X.1AfZ
            r1.<init>(r2)
            r0 = 2
            r1.LIZIZ = r0
            r4.add(r1)
            goto L9b
        Lba:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        Lbf:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lcb
            X.1AfW r0 = r9.u
            r0.LLLLLLLLLL()
            return
        Lcb:
            X.1AfW r0 = r9.u
            r0.LLLLLZ(r4)
            X.1AfW r0 = r9.u
            r0.LLLLL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity.j4(com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse, boolean):void");
    }

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        if (!x2()) {
            return;
        }
        if (changeActionEnum == PlaylistChangeActionEnum.COLLECT_STATUS_CHANGE) {
            if (songListInfo.isCollected()) {
                this.u.LLLLLZIL(playlistId);
                this.u.LLLLZ(songListInfo);
                return;
            } else {
                this.u.LLLLLZIL(playlistId);
                return;
            }
        }
        this.u.LLLLZI(songListInfo);
    }

    public final void k4(String str, Integer num, Integer num2, C2189341AfZ c2189341AfZ) throws Resources.NotFoundException {
        int iIntValue;
        int iIntValue2;
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        if (str == null) {
            str = getResources().getString(R.string.__res_0x7f116091);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        builder.setMessage(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.string.__res_0x7f116090;
        }
        builder.setPositiveButton(iIntValue, new ACListenerS264S0200000_46(this, c2189341AfZ, 8));
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = R.string.__res_0x7f11608f;
        }
        builder.setNegativeButton(iIntValue2, new DialogInterface.OnClickListener() { // from class: X.1Afb
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }
}
