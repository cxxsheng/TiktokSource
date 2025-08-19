package com.ss.android.ugc.aweme.miniluna.collection;

import X.C0L28;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2187561Ach;
import X.C2188081AdX;
import X.C2188301Adt;
import X.C2188531AeG;
import X.C2189291AfU;
import X.C2189311AfW;
import X.C2189341AfZ;
import X.C2189381Afd;
import X.C2189431Afi;
import X.C2190031Agg;
import X.C2190531AhU;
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
import Y.AConsumerS133S0100000_46;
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
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistActivity;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class LunaUserPlaylistActivity extends C0L28 implements InterfaceC1421905ag, InterfaceC2190111Ago {
    public C2189381Afd k;
    public String n;
    public C2191221Aib o;
    public String p;
    public String q;
    public RecyclerView r;
    public MinibarView s;
    public Long v;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(698));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11268m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 841));

    /* renamed from: t, reason: collision with root package name */
    public final C2189311AfW f11269t = new C2189311AfW(this, true);
    public final LinearLayoutManager u = new LinearLayoutManager(this);
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 842));

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C2188081AdX.LIZIZ(this);
    }

    @Override // X.InterfaceC1421905ag
    public final boolean x2() {
        return TextUtils.equals(this.p, AccountProxyService.userService().getCurUserId());
    }

    public final boolean j4() {
        C2189381Afd c2189381Afd = this.k;
        boolean z = false;
        if (c2189381Afd != null) {
            C2190531AhU c2190531AhU = c2189381Afd.j;
            if (!c2190531AhU.LIZJ && !c2190531AhU.LJ && !c2190531AhU.LJI) {
                z = true;
            }
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.InterfaceC1421905ag
    public final void LJJLIIIJILLIZJL() {
        C2190031Agg.LIZ(MusicPlaylistCreateBottomDialog.Companion, new InterfaceC2190141Agr() { // from class: X.1Adc
            @Override // X.InterfaceC2190141Agr
            public final void LIZ(SongListInfo songListInfo, MusicPlaylistCreateResponse musicPlaylistCreateResponse) {
                PageContext pageContextLIZ;
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                Intrinsics.checkNotNullParameter(musicPlaylistCreateResponse, "musicPlaylistCreateResponse");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116063).show();
                LunaUserPlaylistActivity lunaUserPlaylistActivity = this.LIZ;
                String id = songListInfo.getId();
                int category = songListInfo.getCategory();
                PageContext pageContext = this.LIZ.c;
                String uid = null;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext);
                    LunaUserPlaylistActivity lunaUserPlaylistActivity2 = this.LIZ;
                    MobParam mobParam = pageContextLIZ.c;
                    if (mobParam != null) {
                        mobParam.setQueueName(MusicLoggerUtil.LJIIJ(songListInfo, true));
                    }
                    MobParam mobParam2 = pageContextLIZ.c;
                    if (mobParam2 != null) {
                        mobParam2.setEnterFrom((String) lunaUserPlaylistActivity2.f11268m.getValue());
                    }
                    MobParam mobParam3 = pageContextLIZ.c;
                    if (mobParam3 != null) {
                        mobParam3.setEnterMethod("create_card");
                    }
                } else {
                    pageContextLIZ = null;
                }
                SongListInfo songListInfo2 = musicPlaylistCreateResponse.getSongListInfo();
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    uid = ownerInfo.getUid();
                }
                C2187561Ach.LIZ(lunaUserPlaylistActivity, id, category, pageContextLIZ, songListInfo2, uid, 1, true, null, 1664);
            }
        }, null, (String) this.f11268m.getValue(), "create_card", this.c, null, null, null, null, null, false, 2018).show(getSupportFragmentManager(), "MusicPlaylistCreateBottomDialog");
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
        MiniLunaPageParams miniLunaPageParams = pageContext.f;
        if (miniLunaPageParams != null) {
            MiniLunaPage.Companion.getClass();
            miniLunaPageParams.setMiniPage(MiniLunaPage.PLAYLIST_LIST.getPage());
        }
        return pageContext;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        MiniLunaPageParams miniLunaPageParams;
        super.onPause();
        Long l = this.v;
        if (l != null) {
            long jLongValue = l.longValue();
            this.v = null;
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.c, DspType.MINI);
            PageContext pageContext = this.c;
            if (pageContext != null) {
                miniLunaPageParams = pageContext.g;
            } else {
                miniLunaPageParams = null;
            }
            MiniLunaLoggerUtil.LJJ(jCurrentTimeMillis, miniLunaCommonParamsLIZ, miniLunaPageParams, null);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        MiniLunaPageParams miniLunaPageParams;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.v = Long.valueOf(System.currentTimeMillis());
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.c, DspType.MINI);
        PageContext pageContext = this.c;
        if (pageContext != null) {
            miniLunaPageParams = pageContext.g;
        } else {
            miniLunaPageParams = null;
        }
        MiniLunaLoggerUtil.LJIL(miniLunaCommonParamsLIZ, miniLunaPageParams, null);
    }

    @Override // X.C0L28, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.col1.LunaUserPlaylistActivity", "com_ss_android_ugc_aweme_miniluna_collection_LunaUserPlaylistActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min4.col1.LunaUserPlaylistActivity", "com_ss_android_ugc_aweme_miniluna_collection_LunaUserPlaylistActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void l4() {
        if (j4() && this.b != null) {
            this.f11269t.showLoadMoreLoading();
            C2189381Afd c2189381Afd = this.k;
            if (c2189381Afd != null) {
                String str = this.q;
                C2190531AhU c2190531AhU = c2189381Afd.j;
                if (str == null) {
                    str = "";
                }
                Observable observableLIZ = C2190531AhU.LIZ(c2190531AhU, str);
                if (observableLIZ != null) {
                    Disposable disposableSubscribe = observableLIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2189381Afd, 521), 83), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2189381Afd, 522), 83));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C2189431Afi.LIZ(disposableSubscribe, c2189381Afd);
                }
            }
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        if (!x2()) {
            return;
        }
        this.f11269t.LLLLLZIL(playlistId);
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
            r3.n4(r0, r2, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistActivity.b0(X.1AfZ):void");
    }

    @Override // X.InterfaceC1421905ag
    public final void LLL(C2189341AfZ c2189341AfZ) throws Resources.NotFoundException {
        SongListInfo songListInfo;
        Object second;
        PageContext pageContextLIZ;
        if (c2189341AfZ != null && (songListInfo = c2189341AfZ.LIZ) != null) {
            boolean z = true;
            int i = 0;
            String uid = null;
            if (songListInfo.isInvalid()) {
                SongListStatusInfo statusInfo = songListInfo.getStatusInfo();
                if (statusInfo == null || statusInfo.getStatus() != 8) {
                    z = false;
                }
                if (z) {
                    n4(getResources().getString(R.string.__res_0x7f116068), Integer.valueOf(R.string.__res_0x7f11608e), Integer.valueOf(R.string.__res_0x7f1160a2), c2189341AfZ);
                    return;
                } else if (songListInfo.getPrivacyStatus() == 0) {
                    n4(getResources().getString(R.string.__res_0x7f1160a0), Integer.valueOf(R.string.__res_0x7f11608e), Integer.valueOf(R.string.__res_0x7f1160a2), c2189341AfZ);
                    return;
                } else {
                    n4(getResources().getString(R.string.__res_0x7f116067), null, null, c2189341AfZ);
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
                        mobParam2.setEnterFrom((String) this.f11268m.getValue());
                    }
                } else {
                    pageContextLIZ = null;
                }
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    uid = ownerInfo.getUid();
                }
                C2187561Ach.LIZ(context, str, category, pageContextLIZ, null, uid, 1, true, null, 1680);
            }
            String str2 = this.p;
            if (str2 == null) {
                str2 = "";
            }
            String id = songListInfo.getId();
            if (id == null) {
                id = "";
            }
            C2189311AfW c2189311AfW = this.f11269t;
            c2189311AfW.getClass();
            Iterator<C2189341AfZ> it = c2189311AfW.x.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZ.getId(), songListInfo.getId())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            MiniLunaLoggerUtil.LJJIFFI(str2, id, i + 1, "", C2189291AfU.LIZ(this.c, DspType.MINI));
        }
    }

    @Override // X.C0L28, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String str;
        C2192731Al2 c2192731Al2;
        C2189381Afd c2189381Afd;
        MinibarLogicCenter minibarLogicCenter;
        String name = LunaUserPlaylistActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        h4(R.layout.__res_0x7f0d23cf);
        StatusBarUtil.LJ(this, !TiktokSkinHelper.isNightMode());
        MDPageKey mDPageKey = this.b;
        if (mDPageKey != null) {
            this.p = C2191621AjF.LIZJ(mDPageKey).LIZLLL;
            this.q = C2191621AjF.LIZJ(mDPageKey).LJ;
            this.o = C2191621AjF.LIZLLL(mDPageKey);
        }
        if (x2()) {
            str = "my_music";
        } else {
            str = "others_music";
        }
        this.n = str;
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
        this.r = recyclerView;
        if (recyclerView != null) {
            C2189311AfW c2189311AfW = this.f11269t;
            c2189311AfW.o = new InterfaceC1512505pI() { // from class: X.1AfY
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    if (!this.a.j4()) {
                        this.a.f11269t.LLLLLLLLLL();
                        return;
                    }
                    LunaUserPlaylistActivity lunaUserPlaylistActivity = this.a;
                    if (lunaUserPlaylistActivity.b == null) {
                        return;
                    }
                    lunaUserPlaylistActivity.l4();
                }
            };
            recyclerView.setAdapter(c2189311AfW);
        }
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.u);
        }
        MinibarView minibarView2 = (MinibarView) findViewById(R.id.thz);
        if (minibarView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minibarView2, new ACListenerS57S0200000_46(this, minibarView2, 13));
            minibarView2.setPlayButtonClickListener(new ACListenerS43S0100000_6(this, 526));
            minibarView2.setGuideUseClickListener(new ACListenerS82S0100000_46(this, 40));
            minibarView2.setPlayListClickListener(new ACListenerS43S0100000_6(this, 527));
            minibarView2.showPlayList(false);
            minibarView = minibarView2;
        }
        this.s = minibarView;
        C2189381Afd c2189381Afd2 = (C2189381Afd) ViewModelProviders.of(this).get(C2189381Afd.class);
        c2189381Afd2.al1(this.b);
        c2189381Afd2.i = (String) this.f11268m.getValue();
        c2189381Afd2.h = this.n;
        c2189381Afd2.c.observe(this, new AObjectS182S0100000_46(this, 166));
        MinibarLogicCenter minibarLogicCenter2 = c2189381Afd2.f;
        minibarLogicCenter2.e.observe(this, new AObjectS182S0100000_46(this, 167));
        minibarLogicCenter2.g.observe(this, new AObjectS182S0100000_46(this, 168));
        minibarLogicCenter2.f.observe(this, new AObjectS182S0100000_46(this, 169));
        minibarLogicCenter2.h.observe(this, new AObjectS182S0100000_46(this, 170));
        c2189381Afd2.d.observe(this, new AObjectS182S0100000_46(this, 171));
        c2189381Afd2.e.observe(this, new AObjectS146S0100000_6(this, 129));
        this.k = c2189381Afd2;
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        musicMixedCollectionsResponse.setMixedHasMore(Boolean.TRUE);
        k4(musicMixedCollectionsResponse, true);
        l4();
        C2191221Aib c2191221Aib = this.o;
        if (c2191221Aib != null && (c2192731Al2 = c2191221Aib.LIZIZ) != null && c2192731Al2.LJIILIIL() != null && (c2189381Afd = this.k) != null && (minibarLogicCenter = c2189381Afd.f) != null) {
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
        C2189311AfW c2189311AfW = this.f11269t;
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
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LunaUserPlaylistActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void k4(MusicMixedCollectionsResponse musicMixedCollectionsResponse, boolean z) {
        ArrayList arrayList;
        int size;
        ArrayList arrayList2;
        if (musicMixedCollectionsResponse != null) {
            arrayList = new ArrayList();
            ArrayList<MixCollectionInfo> createdList = musicMixedCollectionsResponse.getCreatedList();
            if (createdList != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<MixCollectionInfo> it = createdList.iterator();
                while (it.hasNext()) {
                    SongListInfo playlist = it.next().getPlaylist();
                    if (playlist != null) {
                        arrayList3.add(playlist);
                    }
                }
                arrayList.addAll(arrayList3);
            }
            ArrayList<MixCollectionInfo> collectedList = musicMixedCollectionsResponse.getCollectedList();
            if (collectedList != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator<MixCollectionInfo> it2 = collectedList.iterator();
                while (it2.hasNext()) {
                    SongListInfo playlist2 = it2.next().getPlaylist();
                    if (playlist2 != null) {
                        arrayList4.add(playlist2);
                    }
                }
                arrayList.addAll(arrayList4);
            }
        } else {
            arrayList = null;
        }
        if (z) {
            size = 1;
        } else if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        C2188301Adt.LIZIZ.LJFF("LunaUserPlaylistActivity", this.f11269t.x.size() + size, j4(), true, null, size);
        if (z) {
            this.f11269t.LLLLZIL(AccountProxyService.userService().getCurUser().getNickname(), x2());
            return;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                SongListInfo songListInfo = (SongListInfo) it3.next();
                songListInfo.setGroup(songListInfo.getType());
                C2189341AfZ c2189341AfZ = new C2189341AfZ(songListInfo);
                c2189341AfZ.LIZIZ = 2;
                arrayList2.add(c2189341AfZ);
            }
        } else {
            arrayList2 = new ArrayList();
        }
        if (arrayList2.isEmpty()) {
            this.f11269t.LLLLLLLLLL();
        } else {
            this.f11269t.LLLLLZ(arrayList2);
            this.f11269t.LLLLL();
        }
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
                this.f11269t.LLLLLZIL(playlistId);
                this.f11269t.LLLLZ(songListInfo);
                return;
            } else {
                this.f11269t.LLLLLZIL(playlistId);
                return;
            }
        }
        this.f11269t.LLLLZI(songListInfo);
    }

    public final void n4(String str, Integer num, Integer num2, C2189341AfZ c2189341AfZ) throws Resources.NotFoundException {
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
        builder.setPositiveButton(iIntValue, new ACListenerS264S0200000_46(this, c2189341AfZ, 10));
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = R.string.__res_0x7f11608f;
        }
        builder.setNegativeButton(iIntValue2, new DialogInterface.OnClickListener() { // from class: X.1Afc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }
}
