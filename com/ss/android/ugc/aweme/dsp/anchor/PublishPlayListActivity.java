package com.ss.android.ugc.aweme.dsp.anchor;

import X.C06UC;
import X.C0L28;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C14R6;
import X.C1652106Se;
import X.C1900440zRf;
import X.C2187561Ach;
import X.C2188161Adf;
import X.C2188171Adg;
import X.C2188221Adl;
import X.C2190031Agg;
import X.C2190321Ah9;
import X.C2190341AhB;
import X.C2190371AhE;
import X.C2190381AhF;
import X.C2190391AhG;
import X.C2190401AhH;
import X.C2190411AhI;
import X.C2191221Aib;
import X.C2191591AjC;
import X.C2194421Anl;
import X.InterfaceC1512505pI;
import X.InterfaceC2190141Agr;
import X.InterfaceC2192081Ajz;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS82S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.ATListenerS650S0100000_46;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.BannerStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListActivity;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListViewModel;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.publish.PublishPlaylistClickArea;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongActivity;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PublishPlayListActivity extends C0L28 implements C06UC, InterfaceC2192081Ajz {
    public String A;
    public PublishPlaylistAnchorUserInfo C;
    public C2191221Aib D;
    public boolean E;
    public boolean F;
    public boolean G;

    /* renamed from: J, reason: collision with root package name */
    public SongListInfo f9576J;
    public PlaylistVideoEntranceFragment K;
    public PublishPlayListViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f9577m;
    public View n;
    public MDErrorView o;
    public View p;
    public LinearLayout q;
    public ViewGroup r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public DuxAlertDialog f9578t;
    public String x;
    public String y;
    public String z;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 347));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 346));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 348));
    public final String w = AccountProxyService.userService().getCurSecUserId();
    public int B = 1;
    public final Lazy H = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(199));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    @Override // X.AbstractActivityC2192071Ajy
    public final boolean a4() {
        return true;
    }

    @Override // X.C06UC
    public final Context getContext() {
        return this;
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        MDPageKey mDPageKey = this.b;
        Intrinsics.checkNotNull(mDPageKey);
        return new PageContext(mDPageKey, "select_playlist_page");
    }

    @Override // X.C0L28
    public final int c4() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // X.C0L28
    public final void d4() {
        MusicLoggerUtil.LJJL(null, true, "select_playlist_page", v1(null, null));
        finish();
    }

    @Override // X.InterfaceC2192081Ajz
    public final C2191221Aib getPlayerManager() {
        C2191221Aib c2191221Aib = this.D;
        if (c2191221Aib == null) {
            C2191221Aib c2191221Aib2 = new C2191221Aib(false);
            this.D = c2191221Aib2;
            return c2191221Aib2;
        }
        return c2191221Aib;
    }

    @Override // X.C06UC
    public final String n2() {
        C2188161Adf c2188161Adf;
        C2188171Adg c2188171AdgR4 = r4();
        if (c2188171AdgR4 != null && (c2188161Adf = c2188171AdgR4.c) != null) {
            return c2188161Adf.LIZ;
        }
        return null;
    }

    public final C2190401AhH n4() {
        return (C2190401AhH) this.u.getValue();
    }

    public final LoadingDialog o4() {
        return (LoadingDialog) this.v.getValue();
    }

    public final HashSet<String> q4() {
        return (HashSet) this.H.getValue();
    }

    @Override // X.InterfaceC2192081Ajz
    public final MDPageKey T1() {
        MDPageKey mDPageKey = (MDPageKey) getIntent().getParcelableExtra("KEY_PAGE_KEY_INFO");
        if (mDPageKey == null) {
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(hashCode(), "select_playlist_page");
            getIntent().putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
            return mDPageKeyLIZ;
        }
        return mDPageKey;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.f9576J == null) {
            int iL4 = l4();
            String str = this.A;
            if (str == null) {
                str = "";
            }
            MusicLoggerUtil.LJJLI("", iL4, str, PublishPlaylistClickArea.Exit, v1(null, null));
        }
    }

    public final int l4() {
        PublishPlayListViewModel publishPlayListViewModel = this.l;
        if (publishPlayListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel = null;
        }
        ArrayList<SongListInfo> value = publishPlayListViewModel.e.getValue();
        if (value != null) {
            return value.size();
        }
        return -1;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        C2194421Anl c2194421Anl;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C2191221Aib c2191221Aib = this.D;
        if (c2191221Aib != null && (c2194421Anl = c2191221Aib.LIZLLL) != null) {
            c2194421Anl.LJJ();
        }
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

    public final boolean j4() {
        PublishPlayListViewModel publishPlayListViewModel = this.l;
        PublishPlayListViewModel publishPlayListViewModel2 = null;
        if (publishPlayListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel = null;
        }
        if (!Intrinsics.areEqual(publishPlayListViewModel.f.getValue(), Boolean.FALSE)) {
            return false;
        }
        if (this.B != 3) {
            PublishPlayListViewModel publishPlayListViewModel3 = this.l;
            if (publishPlayListViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                publishPlayListViewModel2 = publishPlayListViewModel3;
            }
            if (!Intrinsics.areEqual(publishPlayListViewModel2.n.getValue(), Boolean.TRUE)) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C06UC
    public final void o() {
        String str;
        if (this.B > 1) {
            str = this.A;
        } else {
            str = null;
        }
        k4(str, null);
        int iL4 = l4();
        String str2 = this.A;
        if (str2 == null) {
            str2 = "";
        }
        MusicLoggerUtil.LJJLI("", iL4, str2, PublishPlaylistClickArea.Create, v1(Boolean.TRUE, null));
    }

    @Override // X.C0L28, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.an.pub20", "com_ss_android_ugc_aweme_dsp_anchor_PublishPlayListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.an.pub20", "com_ss_android_ugc_aweme_dsp_anchor_PublishPlayListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final C2188171Adg r4() {
        Object objCreateFailure;
        Object obj = null;
        try {
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment = this.K;
            if (playlistVideoEntranceFragment != null) {
                objCreateFailure = playlistVideoEntranceFragment.vV();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.an.pub20", "gpla5vivm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C2188171Adg) obj;
    }

    @Subscribe
    public final void onPlaylistSelect(C2188221Adl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        t4(event.LIZIZ, event.LIZ);
    }

    @Override // X.C06UC
    public final void S1(SongListInfo songListInfo) {
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        t4("select_playlist_page", songListInfo);
        String id = songListInfo.getId();
        String str = "";
        if (id == null) {
            id = "";
        }
        int iL4 = l4();
        String str2 = this.A;
        if (str2 != null) {
            str = str2;
        }
        MusicLoggerUtil.LJJLI(id, iL4, str, PublishPlaylistClickArea.SelectPlaylist, v1(Boolean.valueOf(q4().contains(id)), null));
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.pub20", "INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_anchor_PublishPlayListActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        int i = newConfig.orientation;
        Integer num = n4().y;
        if ((num == null || i != num.intValue()) && this.F) {
            n4().notifyItemChanged(0);
        }
    }

    @Override // X.C06UC
    public final void LL(SongListInfo songListInfo) {
        PageContext pageContextLIZ;
        String str;
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        String id = songListInfo.getId();
        if (id != null && id.length() > 0 && 1 != 0) {
            boolean zContains = q4().contains(id);
            int category = songListInfo.getCategory();
            PageContext pageContext = this.c;
            String str2 = "";
            if (pageContext != null) {
                PageContext.CREATOR.getClass();
                pageContextLIZ = C2191591AjC.LIZ(pageContext);
                MobParam mobParam = pageContextLIZ.c;
                if (mobParam != null) {
                    mobParam.setQueueName("my_create_playlist");
                }
                MobParam mobParam2 = pageContextLIZ.c;
                if (mobParam2 != null) {
                    PageContext pageContext2 = this.c;
                    if (pageContext2 == null || (str = pageContext2.a) == null) {
                        str = "";
                    }
                    mobParam2.setEnterFrom(str);
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    String str3 = this.A;
                    if (str3 == null) {
                        str3 = "";
                    }
                    mobParam3.setPreviousPage(str3);
                }
            } else {
                pageContextLIZ = null;
            }
            C2187561Ach.LIZIZ(this, 101, id, category, pageContextLIZ, v1(Boolean.valueOf(zContains), Boolean.FALSE), this.B);
            int iL4 = l4();
            String str4 = this.A;
            if (str4 != null) {
                str2 = str4;
            }
            MusicLoggerUtil.LJJLI(id, iL4, str2, PublishPlaylistClickArea.EnterPlaylist, v1(Boolean.valueOf(q4().contains(id)), null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v4(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String title;
        PublishPlayListViewModel publishPlayListViewModel = this.l;
        LinearLayout linearLayout = null;
        if (publishPlayListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel = null;
        }
        ArrayList<SongListInfo> value = publishPlayListViewModel.e.getValue();
        PublishPlayListViewModel publishPlayListViewModel2 = this.l;
        if (publishPlayListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel2 = null;
        }
        BannerStruct bannerStruct = (BannerStruct) publishPlayListViewModel2.p.getValue();
        if (this.B != 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((!z2 || bannerStruct != null) && value != null) {
            C2190401AhH c2190401AhHN4 = n4();
            c2190401AhHN4.getClass();
            final ArrayList arrayList = new ArrayList();
            if (bannerStruct != null && C2190391AhG.LIZ(bannerStruct)) {
                arrayList.add(bannerStruct);
            }
            if (!value.isEmpty()) {
                arrayList.add(100);
                arrayList.addAll(value);
            }
            final ArrayList<Object> arrayList2 = c2190401AhHN4.x;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList2, arrayList) { // from class: X.1Ah7
                public final List<Object> a;
                public final List<Object> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList2, "oldList");
                    Intrinsics.checkNotNullParameter(arrayList, "newList");
                    this.a = arrayList2;
                    this.b = arrayList;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    Object obj = this.a.get(i);
                    Object obj2 = this.b.get(i2);
                    if ((obj instanceof SongListInfo) && (obj2 instanceof SongListInfo)) {
                        return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
                    }
                    return Intrinsics.areEqual(obj.getClass(), obj2.getClass());
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    Object obj = this.a.get(i);
                    Object obj2 = this.b.get(i2);
                    if ((obj instanceof SongListInfo) && (obj2 instanceof SongListInfo)) {
                        SongListInfo songListInfo = (SongListInfo) obj;
                        SongListInfo songListInfo2 = (SongListInfo) obj2;
                        if (Intrinsics.areEqual(songListInfo.getId(), songListInfo2.getId()) && songListInfo.isCollected() == songListInfo2.isCollected() && songListInfo.isInvalid() == songListInfo2.isInvalid() && Intrinsics.areEqual(songListInfo.getTitle(), songListInfo2.getTitle()) && Intrinsics.areEqual(songListInfo.getDesc(), songListInfo2.getDesc())) {
                            return true;
                        }
                        return false;
                    }
                    return Intrinsics.areEqual(obj.getClass(), obj2.getClass());
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(c2190401AhHN4);
            c2190401AhHN4.x.clear();
            c2190401AhHN4.x.addAll(arrayList);
            int size = value.size();
            String str = "";
            if (!this.E) {
                String str2 = this.A;
                if (str2 == null) {
                    str2 = "";
                }
                PublishPlaylistAnchorInfo publishPlaylistAnchorInfoV1 = v1(null, null);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("num_of_playlist", size);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfoV1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_post_show_playlist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logShowPlaylistEvent", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
                this.E = true;
            }
            Iterator<SongListInfo> it = value.iterator();
            while (it.hasNext()) {
                SongListInfo next = it.next();
                String id = next.getId();
                if (id != null && !((HashMap) this.I.getValue()).containsKey(id)) {
                    ((HashMap) this.I.getValue()).put(id, Integer.valueOf((int) next.getSongCount()));
                }
            }
            PublishPlayListViewModel publishPlayListViewModel3 = this.l;
            if (publishPlayListViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                publishPlayListViewModel3 = null;
            }
            MutableLiveData<Boolean> mutableLiveData = publishPlayListViewModel3.h;
            if (value.size() <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            mutableLiveData.postValue(Boolean.valueOf(z3));
            if (bannerStruct != null && C2190391AhG.LIZ(bannerStruct)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!this.F && z4) {
                this.F = true;
                PublishPlaylistAnchorInfo anchorInfo = v1(null, null);
                Iterator<Object> it2 = n4().x.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    if (it2.next() instanceof SongListInfo) {
                        i++;
                    }
                }
                if (bannerStruct != null && (title = bannerStruct.getTitle()) != null) {
                    str = title;
                }
                Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                C2190321Ah9.LIZIZ(eventMapBuilderNewBuilder2, anchorInfo.f);
                eventMapBuilderNewBuilder2.appendParam("enter_from", "video_post_page");
                eventMapBuilderNewBuilder2.appendParam("num_of_playlist", i);
                eventMapBuilderNewBuilder2.appendParam("playlist_activity_name", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_activity_banner_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBannerShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;ILjava/lang/String;)V", "0");
            }
            if (!z) {
                if (z4 && value.size() <= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.G = z5;
                if (!z5) {
                    RecyclerView recyclerView = this.f9577m;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRlvPlaylist");
                        recyclerView = null;
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, null);
                    n4().setShowFooter(true);
                } else {
                    RecyclerView recyclerView2 = this.f9577m;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRlvPlaylist");
                        recyclerView2 = null;
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView2, new ATListenerS650S0100000_46(this, 4));
                    n4().setShowFooter(false);
                }
            }
            if (n4().getItemCount() <= 0) {
                LinearLayout linearLayout2 = this.q;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playlistContent");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.setVisibility(8);
                return;
            }
            LinearLayout linearLayout3 = this.q;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playlistContent");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(0);
            return;
        }
        PublishPlayListViewModel publishPlayListViewModel4 = this.l;
        if (publishPlayListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel4 = null;
        }
        publishPlayListViewModel4.i.postValue(Boolean.TRUE);
        LinearLayout linearLayout4 = this.q;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playlistContent");
        } else {
            linearLayout = linearLayout4;
        }
        linearLayout.setVisibility(8);
    }

    @Override // X.C0L28, X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo;
        C2194421Anl c2194421Anl;
        String name = PublishPlayListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String string = getString(R.string.__res_0x7f117205);
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = this.i;
        boolean z = true;
        if (textView2 != null) {
            ViewExtensionFunctionsKt.setBold(textView2, true, false);
        }
        h4(R.layout.__res_0x7f0d23d7);
        this.x = getIntent().getStringExtra("anchor_title");
        this.y = getIntent().getStringExtra("creation_id");
        this.z = getIntent().getStringExtra("shoot_way");
        this.A = getIntent().getStringExtra("enter_from");
        this.B = getIntent().getIntExtra("publish_shoot_guide", 1);
        String stringExtra = getIntent().getStringExtra("anchor_extra");
        if (stringExtra != null && stringExtra.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(stringExtra);
                publishPlaylistAnchorUserInfo = new PublishPlaylistAnchorUserInfo(jSONObject.optBoolean("is_musician_verify"), jSONObject.optBoolean("is_music_fans_tag"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.an.pub20", "paancusi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            publishPlaylistAnchorUserInfo = null;
        }
        this.C = publishPlaylistAnchorUserInfo;
        View viewFindViewById = findViewById(R.id.wei);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f9577m = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.itt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.n = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qmq);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.o = (MDErrorView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._1me_res_0x7f0ab3b5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAddPlaylistContent");
            textView3 = null;
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2190371AhE c2190371AhE = C2190381AhF.LIZIZ;
        C2190371AhE c2190371AhE2 = (C2190371AhE) settingsManager.getValueSafely("publisher_playlist_anchor_config", C2190371AhE.class, c2190371AhE);
        if (c2190371AhE2 == null) {
            c2190371AhE2 = C2190381AhF.LIZ;
        }
        String strLIZ = c2190371AhE2.LIZ();
        if (strLIZ == null) {
            strLIZ = "音乐类视频添加优质歌单将获流量扶持";
        }
        textView3.setText(strLIZ);
        View viewFindViewById5 = findViewById(R.id._1mf_res_0x7f0ab3b6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.p = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id._12f_res_0x7f0ab63a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById6;
        this.s = textView4;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCreatePlaylistBtn");
            textView4 = null;
        }
        C2190371AhE c2190371AhE3 = (C2190371AhE) SettingsManager.getInstance().getValueSafely("publisher_playlist_anchor_config", C2190371AhE.class, c2190371AhE);
        if (c2190371AhE3 == null) {
            c2190371AhE3 = C2190381AhF.LIZ;
        }
        String strLIZIZ = c2190371AhE3.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "创建歌单";
        }
        textView4.setText(strLIZIZ);
        View viewFindViewById7 = findViewById(R.id._1sd_res_0x7f0ab4a6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById7;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBlankTips");
            textView5 = null;
        }
        C2190371AhE c2190371AhE4 = (C2190371AhE) SettingsManager.getInstance().getValueSafely("publisher_playlist_anchor_config", C2190371AhE.class, c2190371AhE);
        if (c2190371AhE4 == null) {
            c2190371AhE4 = C2190381AhF.LIZ;
        }
        String strLIZJ = c2190371AhE4.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "创建歌单添加到视频获流量扶持";
        }
        textView5.setText(strLIZJ);
        View viewFindViewById8 = findViewById(R.id.pb4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.q = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.its);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.r = (ViewGroup) viewFindViewById9;
        if (this.B == 3) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            String str = "choose_playlist";
            PlaylistVideoLogParams playlistVideoLogParams = new PlaylistVideoLogParams(str, str, 3, 7);
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment = new PlaylistVideoEntranceFragment();
            this.K = playlistVideoEntranceFragment;
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("page_context", this.c);
            bundle2.putParcelable("log_params", playlistVideoLogParams);
            bundle2.putString("disable_toast", C1900440zRf.LJFF(R.string.__res_0x7f1160a6));
            bundle2.putBoolean("button_enable", false);
            playlistVideoEntranceFragment.setArguments(bundle2);
            fragmentTransactionBeginTransaction.add(R.id.its, playlistVideoEntranceFragment);
            fragmentTransactionBeginTransaction.commit();
            ViewGroup viewGroup = this.r;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(0);
        }
        PublishPlayListViewModel publishPlayListViewModel = (PublishPlayListViewModel) ViewModelProviders.of(this).get(PublishPlayListViewModel.class);
        publishPlayListViewModel.h.observe(this, new C1652106Se(new ALambdaS930S0100000_46(this, 220)));
        publishPlayListViewModel.f.observe(this, new C1652106Se(new ALambdaS930S0100000_46(this, 221)));
        publishPlayListViewModel.n.observe(this, new C1652106Se(new ALambdaS930S0100000_46(this, 222)));
        publishPlayListViewModel.r.observe(this, new C1652106Se(new ALambdaS900S0100000_16(this, 235)));
        publishPlayListViewModel.g.observe(this, new C1652106Se(new ALambdaS930S0100000_46(this, 223)));
        publishPlayListViewModel.i.observe(this, new C1652106Se(new ALambdaS930S0100000_46(this, 224)));
        publishPlayListViewModel.e.observe(this, new C1652106Se(AFLambdaS405S0000000_46.get$arr$(110)));
        publishPlayListViewModel.j.observe(this, new C1652106Se(new ALambdaS518S0200000_46(publishPlayListViewModel, this, 39)));
        publishPlayListViewModel.l.observe(this, new C1652106Se(new ALambdaS930S0100000_46(this, 225)));
        this.l = publishPlayListViewModel;
        RecyclerView recyclerView = this.f9577m;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRlvPlaylist");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager() { // from class: com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListActivity.onCreate.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return !PublishPlayListActivity.this.G;
            }

            {
                super(PublishPlayListActivity.this);
            }
        });
        RecyclerView recyclerView2 = this.f9577m;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRlvPlaylist");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(n4());
        n4().o = new InterfaceC1512505pI() { // from class: X.1AhC
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                PublishPlayListViewModel publishPlayListViewModel2 = this.a.l;
                if (publishPlayListViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    publishPlayListViewModel2 = null;
                }
                String str2 = this.a.w;
                if (!Intrinsics.areEqual(publishPlayListViewModel2.j.getValue(), Boolean.FALSE)) {
                    publishPlayListViewModel2.Zk1(str2, true);
                }
            }
        };
        MDErrorView mDErrorView = this.o;
        if (mDErrorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMdRetryView");
            mDErrorView = null;
        }
        mDErrorView.setRetryClickListener(new ACListenerS53S0100000_16(this, 53));
        PublishPlayListViewModel publishPlayListViewModel2 = this.l;
        if (publishPlayListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel2 = null;
        }
        EventCenter.registerJsEventSubscriber("dsp_playlist_campaign", (C2190341AhB) publishPlayListViewModel2.f9580t.getValue());
        PublishPlayListViewModel publishPlayListViewModel3 = this.l;
        if (publishPlayListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel3 = null;
        }
        String str2 = this.w;
        if (this.B == 3) {
            z = false;
        }
        publishPlayListViewModel3.Yk1(str2, z);
        View view = this.p;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAddPlaylistTips");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS82S0100000_46(this, 15));
        TextView textView6 = this.s;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCreatePlaylistBtn");
            textView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS41S0100000_3(this, 313));
        EventBusWrapper.register(this);
        C2191221Aib c2191221Aib = this.D;
        if (c2191221Aib != null && (c2194421Anl = c2191221Aib.LIZLLL) != null) {
            c2194421Anl.LJIL(this.c);
        }
        setOnActivityResultListener(100, new AmeSSActivity.IOnActivityResultListener() { // from class: X.0QTF
            @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                boolean z2;
                if (i2 == -1) {
                    return;
                }
                PublishPlayListViewModel publishPlayListViewModel4 = this.a.l;
                if (publishPlayListViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    publishPlayListViewModel4 = null;
                }
                PublishPlayListActivity publishPlayListActivity = this.a;
                String str3 = publishPlayListActivity.w;
                if (publishPlayListActivity.B != 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                publishPlayListViewModel4.Yk1(str3, z2);
            }
        });
        setOnActivityResultListener(101, new AmeSSActivity.IOnActivityResultListener() { // from class: X.1Ah8
            @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                String stringExtra2;
                if (i2 != -1 && intent != null && (stringExtra2 = intent.getStringExtra("playlist_id")) != null && stringExtra2.length() > 0) {
                    PublishPlayListViewModel publishPlayListViewModel4 = null;
                    if (1 != 0) {
                        PublishPlayListViewModel publishPlayListViewModel5 = this.a.l;
                        if (publishPlayListViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                        } else {
                            publishPlayListViewModel4 = publishPlayListViewModel5;
                        }
                        publishPlayListViewModel4.getClass();
                        Disposable disposableSubscribe = DspRepository.LJIIIZ(true, 0L, stringExtra2, false, 0, 202).subscribeOn(Schedulers.io()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(publishPlayListViewModel4, 228), 37), new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(111), 37));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        C2189431Afi.LIZ(disposableSubscribe, publishPlayListViewModel4);
                    }
                }
            }
        });
    }

    @Override // X.C06UC
    public final PublishPlaylistAnchorInfo v1(Boolean bool, Boolean bool2) {
        String str = this.y;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.z;
        if (str3 != null) {
            str2 = str3;
        }
        return new PublishPlaylistAnchorInfo(bool, bool2, str, str2, l4(), this.C);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PublishPlayListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void k4(String str, String str2) {
        String str3 = str;
        C2190031Agg c2190031Agg = MusicPlaylistCreateBottomDialog.Companion;
        InterfaceC2190141Agr interfaceC2190141Agr = new InterfaceC2190141Agr() { // from class: X.1Ada
            @Override // X.InterfaceC2190141Agr
            public final void LIZ(SongListInfo songListInfo, MusicPlaylistCreateResponse musicPlaylistCreateResponse) {
                PageContext pageContextLIZ;
                String str4;
                String str5;
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                Intrinsics.checkNotNullParameter(musicPlaylistCreateResponse, "musicPlaylistCreateResponse");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116063).show();
                String id = songListInfo.getId();
                if (id != null && id.length() > 0) {
                    PublishPlayListActivity publishPlayListActivity = this.LIZ;
                    Integer numValueOf = Integer.valueOf(songListInfo.getCategory());
                    publishPlayListActivity.getClass();
                    PageContext pageContext = publishPlayListActivity.c;
                    if (pageContext != null) {
                        PageContext.CREATOR.getClass();
                        pageContextLIZ = C2191591AjC.LIZ(pageContext);
                        MobParam mobParam = pageContextLIZ.c;
                        if (mobParam != null) {
                            mobParam.setEnterMethod("empty_playlist");
                        }
                        MobParam mobParam2 = pageContextLIZ.c;
                        if (mobParam2 != null) {
                            if (publishPlayListActivity.n4() != null) {
                                str5 = "0";
                            } else {
                                str5 = ProfileManager.VERSION;
                            }
                            mobParam2.setEmpty(str5);
                        }
                        MobParam mobParam3 = pageContextLIZ.c;
                        String str6 = "";
                        if (mobParam3 != null) {
                            if (publishPlayListActivity.B > 1) {
                                str4 = publishPlayListActivity.A;
                            } else {
                                str4 = pageContextLIZ.a;
                            }
                            if (str4 == null) {
                                str4 = "";
                            }
                            mobParam3.setEnterFrom(str4);
                        }
                        MobParam mobParam4 = pageContextLIZ.c;
                        if (mobParam4 != null) {
                            String str7 = publishPlayListActivity.A;
                            if (str7 != null) {
                                str6 = str7;
                            }
                            mobParam4.setPreviousPage(str6);
                        }
                    } else {
                        pageContextLIZ = null;
                    }
                    Boolean bool = Boolean.TRUE;
                    PublishPlaylistAnchorInfo publishPlaylistAnchorInfoV1 = publishPlayListActivity.v1(bool, bool);
                    int i = publishPlayListActivity.B;
                    Intent intent = new Intent(publishPlayListActivity, (Class<?>) MusicPlaylistAddSongActivity.class);
                    intent.putExtra("playlist_id", id);
                    intent.putExtra("playlist_category", numValueOf);
                    intent.putExtra("EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
                    intent.putExtra("EXTRA_KEY_FROM_PUBLISHER", true);
                    intent.putExtra("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", publishPlaylistAnchorInfoV1);
                    intent.putExtra("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO", (Parcelable) null);
                    intent.putExtra("mini_luna", false);
                    intent.putExtra("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(publishPlayListActivity, intent, 100);
                    publishPlayListActivity.overridePendingTransition(R.anim.__res_0x7f010022, R.anim.__res_0x7f010024);
                    publishPlayListActivity.q4().add(id);
                    return;
                }
                C2188301Adt.LIZIZ.LIZIZ("PublishPlayListActivity#createPlaylist: can't open add song page", null, null);
            }
        };
        if (str3 == null) {
            str3 = "select_playlist_page";
        }
        C2190031Agg.LIZ(c2190031Agg, interfaceC2190141Agr, null, str3, "create_card", this.c, null, null, new MusicPlaylistCreateBottomDialog.Config(true, getString(R.string.__res_0x7f1160ac), getString(R.string.__res_0x7f1171bb)), v1(Boolean.TRUE, null), str2, false, 1122).show(getSupportFragmentManager(), "MusicPlaylistCreateBottomDialog");
    }

    @Override // X.C06UC
    public final void LLF(SongListInfo info, boolean z) {
        String str;
        C2188171Adg c2188171AdgR4;
        String str2;
        String str3;
        C2190411AhI c2190411AhI;
        DuxCheckBox duxCheckBox;
        String str4;
        Intrinsics.checkNotNullParameter(info, "info");
        C2188171Adg c2188171AdgR42 = r4();
        if (c2188171AdgR42 == null) {
            return;
        }
        if (z) {
            if (info.getSongCount() > 0) {
                C2188161Adf c2188161Adf = c2188171AdgR42.c;
                if (c2188161Adf != null) {
                    str2 = c2188161Adf.LIZ;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, info.getId())) {
                    C2188161Adf c2188161Adf2 = c2188171AdgR42.c;
                    if (c2188161Adf2 != null) {
                        str3 = c2188161Adf2.LIZ;
                    } else {
                        str3 = null;
                    }
                    C2188171Adg c2188171AdgR43 = r4();
                    if (c2188171AdgR43 != null) {
                        String id = info.getId();
                        String str5 = "";
                        if (id == null) {
                            id = "";
                        }
                        String title = info.getTitle();
                        if (title == null) {
                            title = "";
                        }
                        List<String> urlList = info.getPicUrl().getUrlList();
                        if (urlList != null && (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                            str5 = str4;
                        }
                        c2188171AdgR43.c = new C2188161Adf(id, title, str5);
                    }
                    if (str3 != null) {
                        C2190401AhH c2190401AhHN4 = n4();
                        c2190401AhHN4.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator<Object> it = c2190401AhHN4.x.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if ((next instanceof SongListInfo) && Intrinsics.areEqual(((SongListInfo) next).getId(), str3)) {
                                arrayList.add(Integer.valueOf(i));
                            }
                            i = i2;
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            int iIntValue = ((Number) it2.next()).intValue();
                            RecyclerView recyclerView = this.f9577m;
                            if (recyclerView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mRlvPlaylist");
                                recyclerView = null;
                            }
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof C2190411AhI) && (c2190411AhI = (C2190411AhI) viewHolderFindViewHolderForAdapterPosition) != null && (duxCheckBox = c2190411AhI.f) != null) {
                                duxCheckBox.setChecked(false);
                            }
                        }
                    }
                }
            }
        } else {
            C2188161Adf c2188161Adf3 = c2188171AdgR42.c;
            if (c2188161Adf3 != null) {
                str = c2188161Adf3.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, info.getId()) && (c2188171AdgR4 = r4()) != null) {
                c2188171AdgR4.c = null;
            }
        }
        C2188171Adg c2188171AdgR44 = r4();
        if (c2188171AdgR44 != null && c2188171AdgR44.c != null) {
            C2188171Adg c2188171AdgR45 = r4();
            if (c2188171AdgR45 != null) {
                c2188171AdgR45.d.postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        C2188171Adg c2188171AdgR46 = r4();
        if (c2188171AdgR46 == null) {
            return;
        }
        c2188171AdgR46.d.postValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t4(String str, SongListInfo songListInfo) {
        boolean z;
        boolean z2;
        boolean z3;
        int iIntValue;
        String uid;
        if (songListInfo.isEmpty()) {
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f1171bc).show();
            return;
        }
        this.f9576J = songListInfo;
        String id = songListInfo.getId();
        String str2 = "";
        if (id == null) {
            id = "";
        }
        PublishPlayListViewModel publishPlayListViewModel = this.l;
        if (publishPlayListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel = null;
        }
        String str3 = this.x;
        HashMap map = new HashMap();
        HashSet<String> hashSetQ4 = q4();
        String id2 = songListInfo.getId();
        if (id2 == null) {
            id2 = "";
        }
        map.put("is_new_create", C2190321Ah9.LIZJ(hashSetQ4.contains(id2)));
        PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo = this.C;
        if (publishPlaylistAnchorUserInfo != null) {
            z = publishPlaylistAnchorUserInfo.a;
        } else {
            z = false;
        }
        map.put("is_musician_verify", C2190321Ah9.LIZJ(z));
        PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo2 = this.C;
        if (publishPlaylistAnchorUserInfo2 != null) {
            z2 = publishPlaylistAnchorUserInfo2.b;
        } else {
            z2 = false;
        }
        map.put("is_music_fans_tag", C2190321Ah9.LIZJ(z2));
        PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo3 = this.C;
        if (publishPlaylistAnchorUserInfo3 != null && (publishPlaylistAnchorUserInfo3.a || publishPlaylistAnchorUserInfo3.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        map.put("is_music_target", C2190321Ah9.LIZJ(z3));
        map.put("new_playlist", String.valueOf(q4().size()));
        int songCount = (int) songListInfo.getSongCount();
        HashMap map2 = (HashMap) this.I.getValue();
        String id3 = songListInfo.getId();
        if (id3 == null) {
            id3 = "";
        }
        Integer num = (Integer) map2.get(id3);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put("add_song_count", String.valueOf(songCount - iIntValue));
        PublishPlayListViewModel publishPlayListViewModel2 = this.l;
        if (publishPlayListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel2 = null;
        }
        BannerStruct bannerStruct = (BannerStruct) publishPlayListViewModel2.p.getValue();
        if (bannerStruct != null) {
            PublishPlayListViewModel publishPlayListViewModel3 = this.l;
            if (publishPlayListViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                publishPlayListViewModel3 = null;
            }
            if (publishPlayListViewModel3.s && C2190391AhG.LIZ(bannerStruct)) {
                String title = bannerStruct.getTitle();
                if (title == null) {
                    title = "";
                }
                map.put("playlist_activity_name", title);
            }
        }
        HashMap map3 = new HashMap();
        PublishPlayListViewModel publishPlayListViewModel4 = this.l;
        if (publishPlayListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            publishPlayListViewModel4 = null;
        }
        BannerStruct bannerStruct2 = (BannerStruct) publishPlayListViewModel4.p.getValue();
        if (bannerStruct2 != null && C2190391AhG.LIZ(bannerStruct2)) {
            String title2 = bannerStruct2.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            map3.put("playlist_activity_name", title2);
        }
        publishPlayListViewModel.getClass();
        ICommercializeGlueService iCommercializeGlueService = (ICommercializeGlueService) publishPlayListViewModel.c.getValue();
        String id4 = songListInfo.getId();
        if (id4 == null) {
            id4 = "";
        }
        String title3 = songListInfo.getTitle();
        if (title3 == null) {
            title3 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
        if (ownerInfo != null && (uid = ownerInfo.getUid()) != null) {
            str2 = uid;
        }
        iCommercializeGlueService.LJ(id4, title3, str3, str2, map, map3);
        MusicLoggerUtil.LJJL(id, false, str, v1(Boolean.valueOf(q4().contains(id)), null));
        finish();
    }
}
