package com.ss.android.ugc.aweme.sticker.prop.fragment;

import O.O;
import X.AbstractC1023460cdB;
import X.AbstractC1330750kco;
import X.C04EG;
import X.C08SH;
import X.C0GIK;
import X.C0GOI;
import X.C0GOK;
import X.C0GU1;
import X.C0GY1;
import X.C0R1K;
import X.C10XR;
import X.C1104390eji;
import X.C1298610jmy;
import X.C1328340kYv;
import X.C1331690keK;
import X.C1331960kel;
import X.C1332060kev;
import X.C1332300kfJ;
import X.C1333020kgT;
import X.C1333890khs;
import X.C1337920koN;
import X.C1338050koa;
import X.C1338580kpR;
import X.C1339010kq8;
import X.C1341480ku7;
import X.C1342060kv3;
import X.C1342300kvR;
import X.C1342830kwI;
import X.C1343050kwe;
import X.C1344010kyC;
import X.C2257308m8;
import X.C2258008mF;
import X.C290530BKe;
import X.C304200zt;
import X.C417570GIu;
import X.C433060Grl;
import X.C5603020g;
import X.C562600LvD;
import X.C693630R2o;
import X.C699860RQn;
import X.InterfaceC1330760kcp;
import X.InterfaceC1330820kcv;
import X.InterfaceC1331770keS;
import X.InterfaceC1342010kuy;
import X.InterfaceC1342480kvj;
import X.InterfaceC1342490kvk;
import X.InterfaceC433050Grk;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.image.ImageAlbumStickerDetailShootName;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.sticker.ab.PropDetailHeadPreloadOptimize;
import com.ss.android.ugc.aweme.sticker.ab.StickerHeaderOptAndQingyanExp;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.presenter.LiteStickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailViewModel;
import com.ss.android.ugc.aweme.sticker.prop.widget.AICreationDetailStyle;
import com.ss.android.ugc.aweme.sticker.prop.widget.DefaultStickerRecordWidget;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerSelectorWidget;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailMusicCutAB;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class StickerPropDetailFragment extends BaseDetailFragment implements InterfaceC433050Grk, BaseJediView, InterfaceC1331770keS {
    public String A;
    public String B;
    public int C;
    public long C1;
    public final MutableLiveData<NewFaceStickerBean> C2;
    public long C3;
    public Integer D;
    public String E;
    public String F;
    public String G;
    public final Lazy G2;
    public String H;
    public String H0;
    public String H1;
    public final Lazy H2;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f12798J;
    public Serializable K;
    public FollowShotDetailParam L;
    public String L0;
    public final List<String> L1;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public JSONObject f12799O;
    public Integer P;
    public String P0;
    public final Lazy P1;
    public C1342060kv3 P2;
    public String Q;
    public String R;
    public String S;
    public String T;
    public final Lazy T1;
    public LiteStickerPropDetailViewModel T2;
    public String U;
    public long V;
    public String V0;
    public CountDownTimer V1;
    public boolean V2;
    public C1328340kYv W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f12800X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f12801Y;
    public C2257308m8 Z;
    public String b1;
    public final Lazy b2;
    public Map<Integer, View> c = new LinkedHashMap();
    public final String d;
    public String e;
    public String f;
    public boolean g;
    public String g1;
    public int g2;
    public String h;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<String> f12802m;
    public String n;
    public String o;
    public String o3;
    public NewFaceStickerListBean p;
    public String p1;
    public InteractStickerStruct p2;
    public final Lazy q;
    public final Lazy r;
    public C1333020kgT s;

    /* renamed from: t, reason: collision with root package name */
    public float f12803t;
    public float u;
    public C0GU1 u1;
    public String u2;
    public InterfaceC1342010kuy v;
    public C1343050kwe v1;
    public Effect v2;
    public NewFaceStickerBean w;
    public String x;
    public String x1;
    public final Lazy x2;
    public String y;
    public String y1;
    public final MutableLiveData<NewFaceStickerListBean> y2;
    public String z;

    @Override // X.AbstractC1330750kco
    public final String getLabelName(int i) {
        return "prop_page";
    }

    @Override // X.AbstractC1330750kco
    public final int getResId() {
        return R.layout.__res_0x7f0d3727;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/prop/fragment/StickerPropDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StickerPropDetailFragment";
    }

    @Override // X.AbstractC1330750kco
    public final String getShootWayLabel() {
        return "";
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC1330750kco
    public final boolean mobStayTimeOnPause() {
        return false;
    }

    @Override // X.InterfaceC1331770keS
    public final /* synthetic */ void onFirstLoadCount(int i) {
    }

    @Override // X.InterfaceC1331770keS
    public final void onLoadResult(boolean z, int i) {
    }

    static {
        C08SH.LIZ(16);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.AbstractC1330750kco
    public final String getCurId() {
        String str;
        NewFaceStickerBean newFaceStickerBean = this.w;
        if (newFaceStickerBean == null || (str = newFaceStickerBean.id) == null) {
            return "";
        }
        return str;
    }

    public final IExternalService getExternalService() {
        return (IExternalService) this.P1.getValue();
    }

    public final DmtStatusView getMStatusView() {
        return (DmtStatusView) this.r.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final StickerPropDetailViewModel getViewModel() {
        return (StickerPropDetailViewModel) this.G2.getValue();
    }

    @Override // X.InterfaceC433050Grk
    public final void onLoadMultiPortraitListFailed() {
        if (getActivity() == null) {
            return;
        }
        getViewModel().cl1(null);
    }

    public final boolean isPropAsTemplateMode() {
        NewFaceStickerListBean newFaceStickerListBean;
        List<NewFaceStickerBean> list;
        NewFaceStickerBean newFaceStickerBean;
        if (!this.g || (newFaceStickerListBean = this.p) == null || (list = newFaceStickerListBean.mStickers) == null || (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || !newFaceStickerBean.stickerAsTemplate) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0GU1 c0gu1 = this.u1;
        if (c0gu1 != null) {
            c0gu1.destroy();
        }
        this.Z = null;
        EventBus.getDefault().unregister(this);
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC1342010kuy interfaceC1342010kuy = this.v;
        if (interfaceC1342010kuy != null) {
            interfaceC1342010kuy.release();
        }
        C1343050kwe c1343050kwe = this.v1;
        if (c1343050kwe != null) {
            ((LinkedHashMap) c1343050kwe.V0).clear();
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        CountDownTimer countDownTimer;
        super.onResume();
        this.C3 = System.currentTimeMillis();
        CountDownTimer countDownTimer2 = this.V1;
        if (countDownTimer2 != null && countDownTimer2.isPaused() && (countDownTimer = this.V1) != null) {
            countDownTimer.resume();
        }
    }

    public final void prepareForAILoraUgc() {
        C1343050kwe c1343050kwe;
        NewFaceStickerBean newFaceStickerBean = this.w;
        if (newFaceStickerBean != null && C0GY1.LJIIJ(newFaceStickerBean) && (c1343050kwe = this.v1) != null) {
            c1343050kwe.LJFF(new ACListenerS40S0100000_2(this, 4050));
        }
    }

    public final String getEnterDetailMethod() {
        String str;
        if (this.g) {
            return "anchor";
        }
        if (Intrinsics.areEqual("trends_page", this.P0)) {
            return "trends_page_banner";
        }
        if (!TextUtils.isEmpty(this.V0) && (str = this.V0) != null) {
            return str;
        }
        return "";
    }

    public final boolean isFromPitaya() {
        if (!TextUtils.equals(this.P0, "pitaya24_bigdragon") && !TextUtils.equals(this.P0, "pitaya24_dragonball") && !TextUtils.equals(this.P0, "pitaya24_luckycards")) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        CountDownTimer countDownTimer;
        super.onPause();
        CountDownTimer countDownTimer2 = this.V1;
        if (countDownTimer2 != null && countDownTimer2.isRunning()) {
            CountDownTimer countDownTimer3 = this.V1;
            if ((countDownTimer3 != null && countDownTimer3.isPaused()) || (countDownTimer = this.V1) == null) {
                return;
            }
            countDownTimer.pause();
        }
    }

    public final void refresh() {
        if (getMStatusView().showOnRefresh(true)) {
            C1333020kgT c1333020kgT = this.s;
            if (c1333020kgT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                c1333020kgT = null;
            }
            c1333020kgT.sendRequest(this.o, 0);
        }
    }

    public final Pair<String, String> getCustomizedPropInfo() {
        String[] strArr;
        String str;
        String str2;
        String str3;
        String str4 = this.h;
        String str5 = null;
        if (str4 != null) {
            Intrinsics.checkNotNull(str4);
            strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
        } else {
            strArr = null;
        }
        if (strArr != null && strArr.length == 2) {
            str5 = strArr[0];
            str3 = strArr[1];
        } else {
            NewFaceStickerBean value = this.C2.getValue();
            if (value != null) {
                str = value.extra;
            } else {
                str = null;
            }
            if (C699860RQn.LJIILJJIL(str, "half_customized")) {
                NewFaceStickerBean value2 = this.C2.getValue();
                if (value2 != null) {
                    str3 = value2.effectId;
                } else {
                    str3 = null;
                }
            } else {
                str2 = null;
                return new Pair<>(str2, str5);
            }
        }
        str2 = str5;
        str5 = str3;
        if (str5 != null && str5.length() == 0) {
            return new Pair<>(str2, str2);
        }
        return new Pair<>(str2, str5);
    }

    public final ArrayList<NewFaceStickerBean> getStickerBeanList() {
        List<NewFaceStickerBean> list;
        NewFaceStickerListBean newFaceStickerListBean = this.p;
        if (newFaceStickerListBean == null || (list = newFaceStickerListBean.mStickers) == null || list.isEmpty()) {
            return null;
        }
        NewFaceStickerListBean newFaceStickerListBean2 = this.p;
        Intrinsics.checkNotNull(newFaceStickerListBean2);
        ArrayList<NewFaceStickerBean> arrayList = new ArrayList<>(newFaceStickerListBean2.mStickers.size());
        NewFaceStickerListBean newFaceStickerListBean3 = this.p;
        Intrinsics.checkNotNull(newFaceStickerListBean3);
        for (NewFaceStickerBean newFaceStickerBean : newFaceStickerListBean3.mStickers) {
            if (!newFaceStickerBean.mIsSelect) {
                arrayList.add(newFaceStickerBean);
            } else {
                arrayList.add(0, newFaceStickerBean);
            }
        }
        return arrayList;
    }

    public final ArrayList<String> getStickerIdList() {
        List<NewFaceStickerBean> list;
        NewFaceStickerListBean newFaceStickerListBean = this.p;
        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && !list.isEmpty()) {
            NewFaceStickerListBean newFaceStickerListBean2 = this.p;
            Intrinsics.checkNotNull(newFaceStickerListBean2);
            ArrayList<String> arrayList = new ArrayList<>(newFaceStickerListBean2.mStickers.size());
            NewFaceStickerListBean newFaceStickerListBean3 = this.p;
            Intrinsics.checkNotNull(newFaceStickerListBean3);
            for (NewFaceStickerBean newFaceStickerBean : newFaceStickerListBean3.mStickers) {
                if (!newFaceStickerBean.mIsSelect) {
                    arrayList.add(newFaceStickerBean.id);
                } else {
                    arrayList.add(0, newFaceStickerBean.id);
                }
            }
            return arrayList;
        }
        return this.f12802m;
    }

    public final boolean isImageTemplateSticker() {
        List<NewFaceStickerBean> list;
        NewFaceStickerBean newFaceStickerBean;
        String str;
        try {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.isInjected()) {
                if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).imageTemplateService("sticker_detail").enableImageTemplateAnchor()) {
                    if (this.k) {
                        return true;
                    }
                    try {
                        NewFaceStickerListBean newFaceStickerListBean = this.p;
                        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && (newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (str = newFaceStickerBean.extra) != null) {
                            if (new JSONObject(str).optBoolean("is_note_image_template_sticker")) {
                                return true;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.sti1", "isnot4sti", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.pro10.fra.sti1", "supimtem", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startShare() {
        boolean z;
        InterfaceC1330760kcp interfaceC1330760kcp;
        C1331690keK c1331690keK;
        SecApiImpl.LIZ().reportData("share");
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        NewFaceStickerBean newFaceStickerBean = this.w;
        String str = this.E;
        List<InterfaceC1330760kcp> list = this.mFragments;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        List list2 = null;
        if (!z && this.mCurPos < this.mFragments.size()) {
            List<InterfaceC1330760kcp> list3 = this.mFragments;
            if (list3 != null) {
                interfaceC1330760kcp = list3.get(this.mCurPos);
            } else {
                interfaceC1330760kcp = null;
            }
            if ((interfaceC1330760kcp instanceof DetailAwemeListFragment) && (c1331690keK = ((DetailAwemeListFragment) interfaceC1330760kcp).r) != null) {
                list2 = c1331690keK.mItems;
            }
        }
        shareService.shareSticker(fragmentActivityRequireActivity, newFaceStickerBean, str, list2, this.B, this.P0);
    }

    public StickerPropDetailFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.d = string;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 642));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 643));
        this.L1 = new ArrayList();
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(469));
        this.T1 = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(525));
        this.b2 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(468));
        this.u2 = "";
        this.x2 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 251));
        this.y2 = new MutableLiveData<>();
        this.C2 = new MutableLiveData<>();
        this.G2 = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, Reflection.getOrCreateKotlinClass(StickerPropDetailViewModel.class), 93));
        this.H2 = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(526));
        this.o3 = "";
        this.C3 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPropAnchorType() {
        JSONObject jSONObjectString2JSONObject;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        String str = (String) callScope.getCallResult().value;
        if (str != null) {
            return str;
        }
        if (Intrinsics.areEqual(this.S, "homepage_hot") && !TextUtils.isEmpty(this.N)) {
            try {
                Json json = Json.INSTANCE;
                JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(this.N);
                if (jSONObjectString2JSONObject2 != null && jSONObjectString2JSONObject2.has("sticker_gold_coin") && (jSONObjectString2JSONObject = json.string2JSONObject(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject2, "sticker_gold_coin"))) != null && jSONObjectString2JSONObject.has("shoot_way") && !TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "shoot_way"))) {
                    return JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "shoot_way");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.sti1", "gpro4ancty", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("StickerPropDetailFragment", e.getMessage());
            }
        } else if (Intrinsics.areEqual(this.f, "coin_task")) {
            this.b1 = this.f;
        }
        return this.b1;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        String str;
        String str2;
        NewFaceStickerBean value;
        NewFaceStickerBean newFaceStickerBean = this.w;
        if (newFaceStickerBean != null) {
            str = newFaceStickerBean.id;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.mStartTime = -1L;
        super.onStop();
        mobStayTime();
        if (this.C3 != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.C3;
            String str3 = this.P0;
            if (str3 == null) {
                str3 = "prop_page";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jCurrentTimeMillis);
            sb.append("");
            C1339010kq8.LJIILL(str, str3, StringBuilderCache.release(sb), this.E, this.B);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.C3;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("parent_enter_from", this.n);
            eventMapBuilderNewBuilder.appendParam("enter_from", "special_effect_anchor");
            eventMapBuilderNewBuilder.appendParam("author_id", this.F);
            eventMapBuilderNewBuilder.appendParam("group_id", this.E);
            eventMapBuilderNewBuilder.appendParam("stay_time", jCurrentTimeMillis2);
            if (AppMonitor.INSTANCE.isAppBackground()) {
                str2 = "other";
            } else {
                str2 = "douyin_page";
            }
            eventMapBuilderNewBuilder.appendParam("enter_to", str2);
            int i = 0;
            if ((((Boolean) StickerHeaderOptAndQingyanExp.LIZIZ.getValue()).booleanValue() || ((Boolean) StickerHeaderOptAndQingyanExp.LIZJ.getValue()).booleanValue()) && (value = this.C2.getValue()) != null && value.effectSource == 6) {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("if_redirect", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bm_related_landing_page_stay", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment", "mobLeaveBmRelatedLandingPageEvent", "()V", "0");
            this.C3 = -1L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v53, types: [T, X.0kel, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment] */
    @Override // X.AbstractC1330750kco
    public final FragmentPagerAdapter getFragmentPagerAdapter() {
        List<NewFaceStickerBean> list;
        boolean z;
        String string;
        String str;
        int i;
        FragmentActivity activity;
        Context applicationContext;
        NewFaceStickerListBean newFaceStickerListBean = this.p;
        if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null && !list.isEmpty()) {
            this.mFragments = new ArrayList(newFaceStickerListBean.mStickers.size() - 1);
            for (NewFaceStickerBean newFaceStickerBean : newFaceStickerListBean.mStickers) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                FragmentManager childFragmentManager = getChildFragmentManager();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AbstractC1330750kco.FRAGMENT_TAG);
                sb.append(newFaceStickerBean.id);
                ?? FindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
                objectRef.element = FindFragmentByTag;
                if (FindFragmentByTag == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("detail_aweme_list_type", 15);
                    bundle.putString("event_label", "sticker_prop_detail");
                    bundle.putString("detail_id", newFaceStickerBean.id);
                    bundle.putString("detail_aweme_from", this.e);
                    bundle.putString("track_params", this.H);
                    bundle.putString("preset_track_params_for_events", this.I);
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        string = arguments.getString("tab_name");
                    } else {
                        string = null;
                    }
                    bundle.putString("tab_name", string);
                    if (isPropAsTemplateMode()) {
                        bundle.putString("panel_single_btn", ProfileManager.VERSION);
                        String strLIZ = C304200zt.LIZ();
                        if (TextUtils.isEmpty(strLIZ) && ((activity = getActivity()) == null || (applicationContext = activity.getApplicationContext()) == null || (strLIZ = applicationContext.getString(R.string.__res_0x7f111bcc)) == null)) {
                            strLIZ = "";
                        }
                        bundle.putString("prefered_pick_btn_title", strLIZ);
                        bundle.putString("prop_as_template_style", ProfileManager.VERSION);
                    } else if (isImageTemplateSticker()) {
                        bundle.putString("prefered_pick_btn_title", (String) ImageAlbumStickerDetailShootName.LIZ.getValue());
                        bundle.putString("prop_as_template_style", "2");
                    }
                    TrendsDetailMusicCutAB.Config config = TrendsDetailMusicCutAB.LIZ;
                    if (TrendsDetailMusicCutAB.LIZIZ(this.E)) {
                        Bundle arguments2 = getArguments();
                        if (arguments2 != null) {
                            i = arguments2.getInt("music_start", 0);
                        } else {
                            i = 0;
                        }
                        bundle.putInt("music_start", i);
                    }
                    Integer num = this.P;
                    if (num != null) {
                        bundle.putString("activity_video_type", String.valueOf(num.intValue()));
                    }
                    String str2 = this.Q;
                    if (str2 != null) {
                        bundle.putString("activity_extra_json", str2);
                    }
                    String str3 = this.R;
                    if (str3 != null) {
                        bundle.putString("activity_mob_json", str3);
                    }
                    bundle.putString("anchor_title", this.u2);
                    bundle.putString("shoot_way", this.b1);
                    StickerDetailAwemeListProvider stickerDetailAwemeListProvider = new StickerDetailAwemeListProvider();
                    stickerDetailAwemeListProvider.setPropId(newFaceStickerBean.id);
                    stickerDetailAwemeListProvider.setCreationId(this.d);
                    stickerDetailAwemeListProvider.setFirstFrameTime(this.C1);
                    String str4 = this.P0;
                    if (str4 != null && str4.length() != 0) {
                        str = this.P0;
                    } else {
                        str = "prop_page";
                    }
                    stickerDetailAwemeListProvider.setEnterFrom(str);
                    stickerDetailAwemeListProvider.setStickerFrom(this.f);
                    stickerDetailAwemeListProvider.setSearchParams(C1338580kpR.LIZLLL(this.U));
                    ?? c1331960kel = new C1331960kel();
                    c1331960kel.setArguments(bundle);
                    c1331960kel.M = stickerDetailAwemeListProvider;
                    c1331960kel.v = this;
                    objectRef.element = c1331960kel;
                }
                T t2 = objectRef.element;
                InterfaceC1330760kcp interfaceC1330760kcp = (InterfaceC1330760kcp) t2;
                if (interfaceC1330760kcp != null && (interfaceC1330760kcp instanceof C1331960kel)) {
                    DetailAwemeListFragment detailAwemeListFragment = (DetailAwemeListFragment) interfaceC1330760kcp;
                    if (this.mCurPos == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    detailAwemeListFragment.D = z;
                    detailAwemeListFragment.E = true;
                }
                this.mFragments.add(t2);
            }
            Intrinsics.checkNotNullExpressionValue(this.mFragments, "mFragments");
        } else {
            List<InterfaceC1330760kcp> mFragments = CollectionsKt__CollectionsKt.emptyList();
            this.mFragments = mFragments;
            Intrinsics.checkNotNullExpressionValue(mFragments, "mFragments");
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1330760kcp interfaceC1330760kcp2 : this.mFragments) {
            Intrinsics.checkNotNull(interfaceC1330760kcp2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment");
            arrayList.add(interfaceC1330760kcp2);
        }
        return new C290530BKe(getChildFragmentManager(), arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017d A[PHI: r2
      0x017d: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:56:0x017a, B:43:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRecord() {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment.startRecord():void");
    }

    @Override // X.InterfaceC433050Grk
    public final void onLoadMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().cl1(aiPortraitModelListResponse);
    }

    @Override // X.InterfaceC433050Grk
    public final void onLoadProfilePortraitFailed(C433060Grl c433060Grl) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().dl1(c433060Grl);
    }

    @Override // X.InterfaceC433050Grk
    public final void onLoadProfilePortraitSuccess(C433060Grl c433060Grl) {
        if (getActivity() == null) {
            return;
        }
        getViewModel().dl1(c433060Grl);
    }

    @Override // X.AbstractC1330750kco
    public final InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs((ViewGroup) _$_findCachedViewById(R.id.yy8));
    }

    @Subscribe
    public final void onEvent(C1332060kev event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.C2.setValue(event.LIZ);
        this.w = event.LIZ;
        getViewModel().bl1(event.LIZ);
        prepareForAILoraUgc();
    }

    @Override // X.InterfaceC433050Grk
    public final void onLoadStickPropDetailFail(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CrashlyticsWrapper.logException(e);
        if (isViewValid()) {
            getMStatusView().showError(true);
        }
        getViewModel().gl1(false);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(LoraPortraitChangeEvent event) {
        IABTestService iABTestServiceAbTestService;
        Intrinsics.checkNotNullParameter(event, "event");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && iABTestServiceAbTestService.isSupportMultiLoraPortraitManager()) {
            return;
        }
        if ((event instanceof LoraPortraitChangeEvent.PortraitResetEvent) || (event instanceof LoraPortraitChangeEvent.PortraitDeleteEvent)) {
            getViewModel().dl1(null);
        }
    }

    public final String appendParamsToMobJson(String str) {
        if (str == null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("prop_from_origin_source", this.P0));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.pro10.fra.sti1", "apptmj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return str;
            }
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str).put("prop_from_origin_source", this.P0));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.pro10.fra.sti1", "apptmj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
            return str;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        EventBus.getDefault().register(this);
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment$observerState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getShareClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 33));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment$observerState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 34));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment$observerState$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 35));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment$observerState$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getCurrentSelectedSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS604S0200000_28(this, booleanRef, 8));
        selectNonNullSubscribe(getViewModel(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment$observerState$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((StickerPropDetailState) obj).getStickerMakerEntranceClickedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 32));
    }

    @Override // X.InterfaceC433050Grk
    public final void onCollectStickerSuccess(NewFaceStickerBean stickerBean) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        EventBusWrapper.post(new C1341480ku7());
        EventBus.getDefault().post(new C1332060kev(stickerBean));
        if (stickerBean.isFavorite) {
            this.f12800X = true;
            showCollectSnackBar(getActivity());
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && ((IAVCameraService) this.b2.getValue()).canAddCameraWidgetPop(activity2, "prop_page", "effect", "collect_effect") && (activity = getActivity()) != null) {
                ((IAVCameraService) this.b2.getValue()).openAddCameraWidgetPop(activity, "prop_page", "effect", "collect_effect");
                return;
            }
            return;
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null) {
            return;
        }
        DuxToast.showText(activity3, activity3.getString(R.string.__res_0x7f110fa2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        IABTestService iABTestServiceAbTestService;
        C1343050kwe c1343050kwe;
        String str;
        UrlStruct coverImpl;
        List<String> urlListImpl;
        Intrinsics.checkNotNullParameter(event, "event");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && iABTestServiceAbTestService.isSupportMultiLoraPortraitManager()) {
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoraMultiPortraitChangeEvent eventType is ");
            sb.append(event.LIZ);
            ToolsLogUtil.i(c0gik, "StickerPropDetailFragment", StringBuilderCache.release(sb));
            SimpleDraweeView simpleDraweeView = null;
            if (event instanceof C417570GIu) {
                C1333020kgT c1333020kgT = this.s;
                if (c1333020kgT == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                    c1333020kgT = null;
                }
                c1333020kgT.LJJJJL();
            }
            if ((event instanceof C0GOI) && (c1343050kwe = this.v1) != null) {
                AiPortraitModelStruct aiPortraitModelStruct = ((C0GOI) event).LIZIZ;
                ViewGroup viewGroup = c1343050kwe.P;
                if (viewGroup != null) {
                    simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.y4__res_0x7f0aa3b7);
                }
                if (aiPortraitModelStruct == null || (coverImpl = aiPortraitModelStruct.getCoverImpl()) == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || (str = urlListImpl.get(0)) == null) {
                    str = "";
                }
                FrescoHelper.bindImage(simpleDraweeView, str);
            }
        }
    }

    public final void showCollectSnackBar(Activity activity) {
        C1328340kYv c1328340kYv;
        if (this.f12800X && this.f12801Y) {
            if (this.W == null) {
                AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = AFLambdaS386S0000000_28.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
                ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(activity, 374);
                String str = null;
                String strBubbleTipAfterCollecting = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().bubbleTipAfterCollecting();
                if (strBubbleTipAfterCollecting.length() != 0) {
                    str = strBubbleTipAfterCollecting;
                }
                this.W = new C1328340kYv(aFLambdaS386S0000000_28, aLambdaS912S0100000_28, str);
            }
            if (activity != null && (c1328340kYv = this.W) != null) {
                c1328340kYv.LIZ(activity, NoticeBizProxy.INSTANCE.LJIIIZ());
            }
            this.f12801Y = false;
            this.f12800X = false;
        }
    }

    @Override // X.InterfaceC433050Grk
    public final void onLoadStickPropDetailSuccess(NewFaceStickerListBean newFaceStickerListBean) throws Resources.NotFoundException {
        List<NewFaceStickerBean> list;
        String str;
        int i;
        Integer afterEnteringEffectDetailsPageSpecifiedSeconds;
        NewFaceStickerBean newFaceStickerBean;
        NewFaceStickerBean newFaceStickerBean2;
        if (!isViewValid()) {
            return;
        }
        if (newFaceStickerListBean != null) {
            list = newFaceStickerListBean.mStickers;
        } else {
            list = null;
        }
        if (list != null && newFaceStickerListBean.mStickers.size() != 0) {
            this.p = newFaceStickerListBean;
            this.y2.setValue(newFaceStickerListBean);
            super.initData();
            getMStatusView().reset(true);
            getViewModel().gl1(true);
            String str2 = this.L0;
            String str3 = this.H;
            String str4 = this.I;
            String str5 = this.n;
            String str6 = this.x;
            String str7 = this.y;
            String str8 = this.B;
            String str9 = this.U;
            String str10 = this.P0;
            ArrayList<NewFaceStickerBean> stickerBeanList = getStickerBeanList();
            if (stickerBeanList != null && (newFaceStickerBean2 = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) stickerBeanList)) != null) {
                str = newFaceStickerBean2.commonBusinessMob;
            } else {
                str = null;
            }
            ArrayList<NewFaceStickerBean> stickerBeanList2 = getStickerBeanList();
            if (stickerBeanList2 != null && (newFaceStickerBean = stickerBeanList2.get(0)) != null && C0GY1.LJII(newFaceStickerBean)) {
                i = 1;
            } else {
                i = 0;
            }
            C1339010kq8.LJIILLIIL(str2, str3, str4, str5, str6, str7, str8, str9, str10, str, i, isImageTemplateSticker());
            CountDownTimer countDownTimer = this.V1;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.V1 = null;
            FragmentActivity activity = getActivity();
            if (activity != null && ((IAVCameraService) this.b2.getValue()).canAddCameraWidgetPop(activity, "prop_page", "effect", "enter_effect_details") && (afterEnteringEffectDetailsPageSpecifiedSeconds = AvOutsideServiceImpl.LIZ().abTestService().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterEnteringEffectDetailsPageSpecifiedSeconds()) != null) {
                long jIntValue = afterEnteringEffectDetailsPageSpecifiedSeconds.intValue() * 1000;
                CountDownTimer countDownTimer2 = new CountDownTimer(jIntValue, jIntValue, new CountDownTimer.CountDownTimerListener() { // from class: X.0kv2
                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onStart() {
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onTick(long j) {
                    }

                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onFinish() {
                        FragmentActivity activity2;
                        StickerPropDetailFragment stickerPropDetailFragment = this.a;
                        FragmentActivity activity3 = stickerPropDetailFragment.getActivity();
                        if (activity3 != null && ((IAVCameraService) stickerPropDetailFragment.b2.getValue()).canAddCameraWidgetPop(activity3, "prop_page", "effect", "enter_effect_details") && (activity2 = stickerPropDetailFragment.getActivity()) != null) {
                            ((IAVCameraService) stickerPropDetailFragment.b2.getValue()).openAddCameraWidgetPop(activity2, "prop_page", "effect", "enter_effect_details");
                        }
                        StickerPropDetailFragment stickerPropDetailFragment2 = this.a;
                        CountDownTimer countDownTimer3 = stickerPropDetailFragment2.V1;
                        if (countDownTimer3 != null) {
                            countDownTimer3.cancel();
                        }
                        stickerPropDetailFragment2.V1 = null;
                    }
                });
                this.V1 = countDownTimer2;
                countDownTimer2.start();
                return;
            }
            return;
        }
        getMStatusView().reset(false);
        getMStatusView().showEmpty();
    }

    @Override // X.AbstractC1330750kco
    public final void initArguments(Bundle bundle) {
        FollowShotDetailParam followShotDetailParam;
        String stringExtra;
        String strLJIIIIZZ;
        InteractStickerStruct flashMobSticker;
        FlashMobInfoStruct flashMobInfoStruct;
        Boolean boolValueOf;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str;
        Intent intent;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("aweme_id");
        this.E = string;
        this.G = bundle.getString("from_group_id", string);
        this.B = bundle.getString("extra_log_pb");
        this.e = bundle.getString("extra_music_from");
        this.f = bundle.getString("extra_sticker_from");
        this.g = Intrinsics.areEqual(ProfileManager.VERSION, bundle.getString("from_anchor"));
        this.mStickerIds = bundle.getString("sticker_id");
        boolean z = bundle.getSerializable("sticker_music") instanceof AVMusic;
        this.K = bundle.getSerializable("music_model");
        Serializable serializable = bundle.getSerializable("follow_shot_detail_param");
        String authorUid = null;
        if (serializable instanceof FollowShotDetailParam) {
            followShotDetailParam = (FollowShotDetailParam) serializable;
        } else {
            followShotDetailParam = null;
        }
        this.L = followShotDetailParam;
        this.M = bundle.getString("new_selected_method");
        this.n = bundle.getString("previous_page");
        this.H0 = bundle.getString("shoot_previous_page");
        this.H = bundle.getString("track_params");
        this.I = bundle.getString("preset_track_params_for_events");
        this.f12798J = bundle.getString("direct_to_detail_feed");
        this.C = bundle.getInt("is_prop_creator", 0);
        this.L0 = bundle.getString("prop_creator_push");
        this.N = bundle.getString("style_info_extra", null);
        this.S = bundle.getString("previous_page");
        this.h = bundle.getString("extra_customized_prop");
        this.j = bundle.getBoolean("extra_is_ai_creation_sticker", false);
        this.k = bundle.getBoolean("extra_is_image_template_sticker", false);
        bundle.getInt("extra_is_note", 0);
        this.l = bundle.getBoolean("extra_is_text_to_image");
        this.P = Integer.valueOf(bundle.getInt("activity_video_type"));
        this.Q = bundle.getString("activity_extra_json");
        this.R = bundle.getString("activity_mob_json");
        this.T = bundle.getString("desc_text");
        this.U = bundle.getString("prop_search_params", null);
        this.P0 = bundle.getString("enter_from", null);
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("shoot_enter_prop_detail_method");
        } else {
            stringExtra = null;
        }
        this.V0 = stringExtra;
        this.g1 = bundle.getString("previous_prop_id");
        this.y = bundle.getString("original_prop_id");
        if (isImageTemplateSticker()) {
            strLJIIIIZZ = "template_page";
        } else {
            strLJIIIIZZ = C1338580kpR.LJIIIIZZ(this.P0, bundle.getString("shoot_way"));
        }
        this.b1 = strLJIIIIZZ;
        this.p1 = bundle.getString("dynamic_record_schema", "");
        this.x1 = bundle.getString("template_type", "");
        this.y1 = bundle.getString("extra_prop_req_id", "");
        String string2 = bundle.getString("from_anchor_prop_id", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.o3 = string2;
        this.V = bundle.getLong("enter_timestamp", System.currentTimeMillis());
        this.g2 = bundle.getInt("music_start", 0);
        this.z = bundle.getString("extra_effect_social_data", null);
        this.A = bundle.getString("follow_material_info", null);
        String string3 = bundle.getString("anchor_title", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.u2 = string3;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("extra_stickers");
        this.f12802m = stringArrayList;
        StringBuilder sb = new StringBuilder();
        if (stringArrayList != null && !stringArrayList.isEmpty()) {
            this.x = stringArrayList.get(0);
            Iterator<String> it = stringArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(next);
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        String string4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(string4, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            String string5 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            String strSubstring = string5.substring(0, sb.toString().length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.o = strSubstring;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.E);
        if (awemeById != null) {
            flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(awemeById);
        } else {
            flashMobSticker = null;
        }
        this.p2 = flashMobSticker;
        if (flashMobSticker != null && (flashMobInfoStruct2 = flashMobSticker.flashMobInfo) != null) {
            if (awemeById != null) {
                str = awemeById.flashMobSpeakId;
            } else {
                str = null;
            }
            flashMobInfoStruct2.setSpeakId(str);
        }
        InteractStickerStruct interactStickerStruct = this.p2;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
            if (awemeById != null) {
                boolValueOf = Boolean.valueOf(awemeById.isUseMusic);
            } else {
                boolValueOf = null;
            }
            flashMobInfoStruct.setIsUseMusic(boolValueOf);
        }
        if (this.p2 == null && C1337920koN.LIZ()) {
            if (awemeById != null) {
                this.p2 = C1338050koa.LIZ(awemeById);
                authorUid = awemeById.getAuthorUid();
            }
        } else if (awemeById != null) {
            authorUid = awemeById.getAuthorUid();
        }
        this.F = authorUid;
        this.mHasRecordHideAnim = false;
        getViewModel().a = this.L;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025c  */
    /* JADX WARN: Type inference failed for: r0v114, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v130, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void downloadSticker(final boolean r27) {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment.downloadSticker(boolean):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.InterfaceC433050Grk
    public final void onCollectStickerFailed(NewFaceStickerBean stickerBean, ExceptionResult result) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        Intrinsics.checkNotNullParameter(result, "result");
        if (getActivity() == null) {
            return;
        }
        getViewModel().bl1(stickerBean);
        EventBus.getDefault().post(new C1332060kev(stickerBean));
        int errorCode = result.getErrorCode();
        if ((errorCode != 2002 && errorCode != 2004) || (activity = getActivity()) == null) {
            return;
        }
        DuxToast.showText(activity, R.string.__res_0x7f112c91);
    }

    @Override // X.AbstractC1330750kco, X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        InterfaceC1342490kvk next;
        int bottom;
        C04EG c04eg;
        InterfaceC1342490kvk next2;
        ViewGroup viewGroup;
        C04EG c04eg2;
        super.onScroll(i, i2);
        C10XR c10xr = ((C1344010kyC) this.H2.getValue()).LIZ;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
        }
        C1342060kv3 c1342060kv3 = this.P2;
        View view = null;
        if (c1342060kv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWidgetInstaller");
            c1342060kv3 = null;
        }
        Iterator<InterfaceC1342490kvk> it = c1342060kv3.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof StickerTitleBarWidget) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof StickerTitleBarWidget)) {
            next = null;
        }
        StickerTitleBarWidget stickerTitleBarWidget = (StickerTitleBarWidget) next;
        int bottom2 = ((View) this.q.getValue()).getBottom();
        int bottom3 = 0;
        if (stickerTitleBarWidget != null && (c04eg2 = stickerTitleBarWidget.k) != null) {
            bottom = c04eg2.getBottom();
        } else {
            bottom = 0;
        }
        float f = 0.0f;
        if (this.u == 0.0f) {
            C1342060kv3 c1342060kv32 = this.P2;
            if (c1342060kv32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWidgetInstaller");
                c1342060kv32 = null;
            }
            Iterator<InterfaceC1342490kvk> it2 = c1342060kv32.c.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C1343050kwe) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C1343050kwe)) {
                next2 = null;
            }
            C1343050kwe c1343050kwe = (C1343050kwe) next2;
            if (c1343050kwe != null && (viewGroup = c1343050kwe.r) != null) {
                if (viewGroup.getVisibility() == 0) {
                    ViewGroup viewGroup2 = c1343050kwe.r;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStickerOwnerProfileView");
                    } else {
                        view = viewGroup2;
                    }
                    bottom3 = view.getBottom();
                } else {
                    TextView textView = c1343050kwe.o;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                        textView = null;
                    }
                    if (textView.getVisibility() == 0) {
                        TextView textView2 = c1343050kwe.o;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                        } else {
                            view = textView2;
                        }
                        bottom3 = view.getBottom();
                    }
                }
            }
            this.u = bottom3 - bottom;
        }
        this.f12803t = bottom2 - bottom;
        ((View) this.q.getValue()).setAlpha((float) (1 - (r6 / this.f12803t)));
        float f2 = this.u;
        float f3 = (i - f2) / (this.f12803t - f2);
        if (f3 >= 0.0f) {
            f = f3;
            if (f > 1.0f) {
                f = 1.0f;
            }
        }
        if (stickerTitleBarWidget != null && (c04eg = stickerTitleBarWidget.k) != null) {
            c04eg.setAlpha(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v118, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        ImageView imageView;
        TextView textView;
        String string;
        String string2;
        String string3;
        MutableLiveData<C1104390eji> mutableLiveData;
        NewFaceStickerBean stickerEntranceInfo;
        int i;
        int i2;
        ViewTreeObserver viewTreeObserver;
        Music music;
        Music music2;
        FlashMobInfoStruct flashMobInfoStruct;
        PitayaRedPacketStruct pitayaRedPacketStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1342060kv3 c1342060kv3 = new C1342060kv3(fragmentActivityRequireActivity, lifecycle);
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._0l9_res_0x7f0aad51);
        MutableLiveData<NewFaceStickerBean> mutableLiveData2 = this.C2;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("extra_is_image_template_sticker", isImageTemplateSticker());
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        StickerTitleBarWidget stickerTitleBarWidget = new StickerTitleBarWidget(fragmentActivityRequireActivity2, getViewModel(), c1342060kv3.b, this, bundle2, new ALambdaS859S0100000_28(this, 640));
        C1342300kvR.LIZ(c1342060kv3, viewGroup, stickerTitleBarWidget);
        mutableLiveData2.observe(c1342060kv3, new AObjectS165S0100000_28(stickerTitleBarWidget, 243));
        C1342300kvR.LIZ(c1342060kv3, (ViewGroup) _$_findCachedViewById(R.id.hte), new C1298610jmy(new ALambdaS912S0100000_28(c1342060kv3, 373)));
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.klr);
        MutableLiveData<NewFaceStickerListBean> mutableLiveData3 = this.y2;
        Bundle bundle3 = new Bundle();
        bundle3.putString("from_anchor_prop_id", this.o3);
        bundle3.putString("sticker_id", this.o);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        StickerSelectorWidget stickerSelectorWidget = new StickerSelectorWidget(fragmentActivityRequireActivity3, getViewModel(), false, bundle3);
        C1342300kvR.LIZ(c1342060kv3, viewGroup2, stickerSelectorWidget);
        mutableLiveData3.observe(c1342060kv3, new AObjectS165S0100000_28(stickerSelectorWidget, 243));
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.yy8);
        MutableLiveData<NewFaceStickerBean> mutableLiveData4 = this.C2;
        Bundle bundle4 = new Bundle();
        bundle4.putLong("first_frame_time", this.C1);
        bundle4.putString("sticker_id", this.o);
        bundle4.putBoolean("extra_is_ai_creation_sticker", this.j);
        bundle4.putBoolean("extra_is_image_template_sticker", isImageTemplateSticker());
        bundle4.putBoolean("extra_is_text_to_image", this.l);
        bundle4.putString("previous_page", this.n);
        bundle4.putString("group_id", this.G);
        String str4 = this.P0;
        if (str4 != null) {
            bundle4.putString("enter_from", str4);
        }
        InteractStickerStruct interactStickerStruct = this.p2;
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            bundle4.putInt("flash_mob_type", flashMobInfoStruct2.type);
        }
        InteractStickerStruct interactStickerStruct2 = this.p2;
        if (interactStickerStruct2 != null && (flashMobInfoStruct = interactStickerStruct2.flashMobInfo) != null && (pitayaRedPacketStruct = flashMobInfoStruct.pitayaRedPacketInfo) != null) {
            bundle4.putInt("flash_mob_red_packet_status", pitayaRedPacketStruct.status);
        }
        Integer num = this.P;
        if (num != null) {
            bundle4.putInt("activity_video_type", num.intValue());
        }
        String str5 = this.Q;
        if (str5 != null) {
            bundle4.putString("activity_extra_json", str5);
        }
        if (Intrinsics.areEqual("personal_homepage", this.P0) || Intrinsics.areEqual("others_homepage", this.P0)) {
            this.R = appendParamsToMobJson(this.R);
        }
        String str6 = this.R;
        if (str6 != null) {
            bundle4.putString("activity_mob_json", str6);
        }
        bundle4.putString("anchor_title", this.u2);
        bundle4.putString("shoot_way", this.b1);
        bundle4.putString("aweme_id", this.E);
        DefaultStickerRecordWidget defaultStickerRecordWidget = new DefaultStickerRecordWidget(c1342060kv3.a, bundle4, c1342060kv3.b, getViewModel(), new InterfaceC1342480kvj() { // from class: X.0kux
            @Override // X.InterfaceC1342480kvj
            public final void LIZ() {
                StickerPropDetailFragment stickerPropDetailFragment = this.LIZ;
                stickerPropDetailFragment.getClass();
                if (AICreationDetailStyle.LIZ()) {
                    ArrayList<NewFaceStickerBean> stickerBeanList = stickerPropDetailFragment.getStickerBeanList();
                    Intrinsics.checkNotNull(stickerBeanList);
                    NewFaceStickerBean newFaceStickerBean = stickerBeanList.get(0);
                    Intrinsics.checkNotNullExpressionValue(newFaceStickerBean, "get(...)");
                    if (C0GY1.LJII(newFaceStickerBean)) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(stickerPropDetailFragment.getContext(), "//tools/ai_creation/add");
                        smartRouteBuildRoute.withParam("force_dark", false);
                        smartRouteBuildRoute.withParam("aigc_create_way", "prop_page_button");
                        smartRouteBuildRoute.withParam("enter_from", stickerPropDetailFragment.P0);
                        smartRouteBuildRoute.withParam("shoot_way", stickerPropDetailFragment.b1);
                        smartRouteBuildRoute.withParam("activity_video_type", stickerPropDetailFragment.P);
                        smartRouteBuildRoute.withParam("activity_extra_json", stickerPropDetailFragment.Q);
                        smartRouteBuildRoute.withParam("activity_mob_json", stickerPropDetailFragment.R);
                        smartRouteBuildRoute.withParam("flash_mob_model", (Serializable) stickerPropDetailFragment.p2);
                        smartRouteBuildRoute.open();
                    }
                }
            }

            @Override // X.InterfaceC1342480kvj
            public final void LIZIZ() {
                StickerPropDetailFragment stickerPropDetailFragment = this.LIZ;
                ArrayList<NewFaceStickerBean> stickerBeanList = stickerPropDetailFragment.getStickerBeanList();
                if (stickerBeanList != null && !stickerBeanList.isEmpty()) {
                    ArrayList<NewFaceStickerBean> stickerBeanList2 = stickerPropDetailFragment.getStickerBeanList();
                    Intrinsics.checkNotNull(stickerBeanList2);
                    NewFaceStickerBean newFaceStickerBean = stickerBeanList2.get(0);
                    if (newFaceStickerBean.effectId != null && newFaceStickerBean.extra != null && stickerPropDetailFragment.getContext() != null) {
                        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                        Context context = stickerPropDetailFragment.getContext();
                        Intrinsics.checkNotNull(context);
                        asyncServiceAsyncSpi.withDialog(context);
                        asyncServiceAsyncSpi.execute(new ALambdaS501S0200000_28(newFaceStickerBean, stickerPropDetailFragment, 71));
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("aigc_create_way", "prop_page_button");
                        eventMapBuilderNewBuilder.appendParam("enter_from", "prop_page");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lora_ai_shoot_invite_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment", "clickMultiAiCreationEnretace", "()V", "0");
                    }
                }
            }
        }, false, new ALambdaS859S0100000_28(this, 641));
        C1342300kvR.LIZ(c1342060kv3, viewGroup3, defaultStickerRecordWidget);
        mutableLiveData4.observe(c1342060kv3, new AObjectS165S0100000_28(defaultStickerRecordWidget, 243));
        String str7 = this.L0;
        if (((((str7 == null || str7.length() == 0) && (str7 = this.n) == null) || str7.length() == 0) && (str7 = this.P0) == null) || str7.length() == 0) {
            str7 = "general_search";
        }
        Bundle bundle5 = new Bundle();
        bundle5.putBoolean("extra_is_image_template_sticker", isImageTemplateSticker());
        FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
        StickerPropDetailViewModel viewModel = getViewModel();
        Lifecycle lifecycle2 = c1342060kv3.b;
        String str8 = this.E;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        Serializable serializable = this.K;
        if ((serializable instanceof Music) && (music2 = (Music) serializable) != null) {
            music2.getId();
        }
        this.v1 = new C1343050kwe(fragmentActivityRequireActivity4, viewModel, lifecycle2, bundle5, str8, str7, viewRequireView);
        ViewGroup viewGroup4 = (ViewGroup) _$_findCachedViewById(R.id.klr);
        MutableLiveData<NewFaceStickerBean> mutableLiveData5 = this.C2;
        C1343050kwe c1343050kwe = this.v1;
        if (c1343050kwe == null) {
            FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity5, "requireActivity(...)");
            StickerPropDetailViewModel viewModel2 = getViewModel();
            Lifecycle lifecycle3 = c1342060kv3.b;
            String str9 = this.E;
            View viewRequireView2 = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "requireView(...)");
            Serializable serializable2 = this.K;
            if ((serializable2 instanceof Music) && (music = (Music) serializable2) != null) {
                music.getId();
            }
            c1343050kwe = new C1343050kwe(fragmentActivityRequireActivity5, viewModel2, lifecycle3, bundle5, str9, str7, viewRequireView2);
        }
        C1342300kvR.LIZ(c1342060kv3, viewGroup4, c1343050kwe);
        mutableLiveData5.observe(c1342060kv3, new AObjectS165S0100000_28(c1343050kwe, 243));
        if (StickerHeaderOptAndQingyanExp.LIZ() && !isImageTemplateSticker()) {
            ViewGroup viewGroup5 = (ViewGroup) _$_findCachedViewById(R.id.l4k);
            MutableLiveData<NewFaceStickerBean> mutableLiveData6 = this.C2;
            Bundle bundle6 = new Bundle();
            bundle6.putString("previous_page", this.n);
            bundle6.putString("group_id", this.G);
            FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity6, "requireActivity(...)");
            C1342830kwI c1342830kwI = new C1342830kwI(fragmentActivityRequireActivity6, getViewModel(), c1342060kv3.b, bundle6, false);
            C1342300kvR.LIZ(c1342060kv3, viewGroup5, c1342830kwI);
            mutableLiveData6.observe(c1342060kv3, new AObjectS165S0100000_28(c1342830kwI, 243));
        } else {
            _$_findCachedViewById(R.id.l4k).setVisibility(8);
        }
        this.P2 = c1342060kv3;
        View rootView = view.getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0kvG
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2;
                    StickerPropDetailFragment stickerPropDetailFragment = this;
                    long j = stickerPropDetailFragment.C1;
                    if (j > 0) {
                        C1339010kq8.LJIIJJI(j, stickerPropDetailFragment.o);
                    }
                    View rootView2 = view.getRootView();
                    if (rootView2 != null && (viewTreeObserver2 = rootView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        super.onViewCreated(view, bundle);
        DmtStatusView mStatusView = getMStatusView();
        MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getContext());
        if (mtEmptyViewLIZ != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            if (isImageTemplateSticker()) {
                i = R.string.__res_0x7f114dae;
            } else {
                i = R.string.__res_0x7f112a89;
            }
            builder.title(i);
            if (isImageTemplateSticker()) {
                i2 = R.string.__res_0x7f114dad;
            } else {
                i2 = R.string.__res_0x7f112a88;
            }
            builder.desc(i2);
            mtEmptyViewLIZ.setStatus(builder.build());
        }
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 4053));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(mtEmptyViewLIZ);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        mStatusView.setBuilder(builderCreateDefaultBuilder);
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.E);
        if (NetworkUtils.isNetworkAvailable(getActivity()) && ((Boolean) PropDetailHeadPreloadOptimize.LIZ.getValue()).booleanValue() && awemeById != null && awemeById.getStickerEntranceInfo() != null && (awemeById == null || (stickerEntranceInfo = awemeById.getStickerEntranceInfo()) == null || !C0GY1.LJII(stickerEntranceInfo))) {
            this.w = awemeById.getStickerEntranceInfo();
            this.C2.setValue(awemeById.getStickerEntranceInfo());
            getMStatusView().reset(true);
        }
        ((ScrollableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scroll_layout)).setCanScrollUp(false);
        if (getActivity() != null && getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity7 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity7, "requireActivity(...)");
            this.T2 = C5603020g.LIZ(fragmentActivityRequireActivity7);
        }
        LiteStickerPropDetailViewModel liteStickerPropDetailViewModel = this.T2;
        if (liteStickerPropDetailViewModel != null && (mutableLiveData = liteStickerPropDetailViewModel.b) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 100));
        }
        C1333020kgT c1333020kgT = new C1333020kgT((IAVEffectService.EffectPlatformLoader) this.x2.getValue());
        this.s = c1333020kgT;
        c1333020kgT.a = this.f;
        c1333020kgT.c = this.x;
        if (this.s == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        }
        C1333020kgT c1333020kgT2 = this.s;
        if (c1333020kgT2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1333020kgT2 = null;
        }
        c1333020kgT2.LJJ(this);
        ViewGroup.LayoutParams layoutParams = getMStatusView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = UnitUtils.dp2px(90.0d);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ALog.i("StickerPropDetailFragment", O.C("isShowGoldIconAndText is called. eventType = ", this.S, ", styleInfoExtra = ", this.N));
            if (Intrinsics.areEqual(this.S, "homepage_hot") && !TextUtils.isEmpty(this.N)) {
                try {
                    Json json = Json.INSTANCE;
                    JSONObject jSONObjectString2JSONObject = json.string2JSONObject(this.N);
                    if (jSONObjectString2JSONObject != null) {
                        JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "sticker_gold_coin"));
                        this.f12799O = jSONObjectString2JSONObject2;
                        if (jSONObjectString2JSONObject2 != null) {
                            try {
                                string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject2, "publish_reason");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.sti1", "issgolicandte", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("StickerPropDetailFragment", e.getMessage());
                                string = null;
                            }
                            this.H1 = string;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j5l);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.ImageView");
                            ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6f);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            JSONObject jSONObject = this.f12799O;
                            if (jSONObject != null) {
                                string2 = JSONObjectProtectorUtils.getString(jSONObject, "gold_icon");
                            } else {
                                string2 = null;
                            }
                            JSONObject jSONObject2 = this.f12799O;
                            if (jSONObject2 != null) {
                                string3 = JSONObjectProtectorUtils.getString(jSONObject2, "reward_text");
                            } else {
                                string3 = null;
                            }
                            JSONObject jSONObject3 = this.f12799O;
                            if (jSONObject3 != null) {
                                JSONObjectProtectorUtils.getString(jSONObject3, "challenge_task_key");
                            }
                            JSONObject jSONObject4 = this.f12799O;
                            if (jSONObject4 != null) {
                                JSONObjectProtectorUtils.getString(jSONObject4, "task_id");
                            }
                            JSONObject jSONObject5 = this.f12799O;
                            if (jSONObject5 != null) {
                                JSONObjectProtectorUtils.getString(jSONObject5, "task_name");
                            }
                            JSONObject jSONObject6 = this.f12799O;
                            if (jSONObject6 != null) {
                                JSONObjectProtectorUtils.getString(jSONObject6, "shoot_way");
                            }
                            JSONObject jSONObject7 = this.f12799O;
                            if (jSONObject7 != null) {
                                JSONObjectProtectorUtils.getString(jSONObject7, "activity_mob_json");
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_m_res_0x7f0a9eb6).setVisibility(0);
                            if (string2 != null) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(string2);
                                lightenImageRequestBuilderLoad.intoImageView(imageView2);
                                lightenImageRequestBuilderLoad.display();
                            }
                            dmtTextView.setText(string3);
                            dmtTextView.setContentDescription(string3);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.pro10.fra.sti1", "issgolicandte", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("StickerPropDetailFragment", e2.getMessage());
                }
            } else if (StringExtKt.isNotNullOrEmpty(this.T)) {
                Bundle bundle7 = new Bundle();
                bundle7.putString("enter_from", this.f);
                bundle7.putString("prop_id", this.x);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", bundle7, "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment", "com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment", "isShowGoldIconAndText", "(Landroid/view/View;)V", "0");
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f084959);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j5l);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof ImageView) {
                    imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                } else {
                    imageView = null;
                }
                lightenImageRequestBuilderLoad2.intoImageView(imageView);
                lightenImageRequestBuilderLoad2.display();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6f);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof DmtTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                    textView.setText(this.T);
                    textView.setContentDescription(this.T);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_m_res_0x7f0a9eb6).setVisibility(0);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new DebounceOnClickListener() { // from class: X.0knP
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    ILandingRecordService iLandingRecordServiceLandingRecordService;
                    if (ToolsDetailServiceImpl.LJJIJIIJI().LJIILJJIL(this.a.getActivity(), "prop_page")) {
                        return;
                    }
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iLandingRecordServiceLandingRecordService = orNull.landingRecordService()) != null && iLandingRecordServiceLandingRecordService.needLegoExecutionDegrade()) {
                        PageExecutionHelper.INSTANCE.toggle(PageExecutionType.RECORD_PAGE_ENTER);
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "enter record page start degrade");
                    }
                    C2257308m8 c2257308m8 = this.a.Z;
                    if (c2257308m8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c2257308m8);
                    }
                    StickerPropDetailFragment stickerPropDetailFragment = this.a;
                    stickerPropDetailFragment.V2 = false;
                    stickerPropDetailFragment.startRecord();
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pfa);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, this, 1096));
        }
        refresh();
        if (Intrinsics.areEqual(ProfileManager.VERSION, this.f12798J) && (str2 = this.x) != null && !StringsKt__StringsKt.isBlank(str2) && (str3 = this.E) != null && !StringsKt__StringsKt.isBlank(str3)) {
            BaseListPresenter baseListPresenter = new BaseListPresenter();
            baseListPresenter.bindModel(new C1332300kfJ(this.n, this.y1, this.C1, this.f));
            baseListPresenter.sendRequest(1, this.x, 15);
            T model = baseListPresenter.getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>");
            C562600LvD.LIZ = (AbstractC1023460cdB) model;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam("id", this.E);
            smartRouteBuildRoute.withParam("sticker_id", this.x);
            smartRouteBuildRoute.withParam("from_group_id", this.E);
            smartRouteBuildRoute.withParam("video_from", "from_sticker");
            smartRouteBuildRoute.withParam("track_params", this.H);
            smartRouteBuildRoute.withParam("preset_track_params_for_events", this.I);
            String str10 = this.E;
            if (str10 != null && !StringsKt__StringsKt.isBlank(str10)) {
                smartRouteBuildRoute.withParam("feed_data_sticker_group_id", this.E);
                smartRouteBuildRoute.withParam("from_group_id", this.E);
            }
            smartRouteBuildRoute.open(10086);
            this.f12798J = null;
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                activity.finish();
            }
        }
        String str11 = this.p1;
        if (str11 != null) {
            AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS63S1000000_12(str11, 150));
        }
        String str12 = this.p1;
        if (str12 == null || str12.length() == 0) {
            getExternalService().abilityService().cameraService().onUIFirstFrameListener(view, new ALambdaS843S0100000_12(this, 326));
        }
        if (this.k) {
            str = "click_photo_template_anchor";
        } else {
            str = "click_prop_publish";
        }
        C1339010kq8.LJIIJ(str, this.P0);
        prepareForAILoraUgc();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.C1 = System.currentTimeMillis();
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
