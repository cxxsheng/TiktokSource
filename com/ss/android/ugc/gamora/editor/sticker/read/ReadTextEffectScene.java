package com.ss.android.ugc.gamora.editor.sticker.read;

import X.AbstractC1882690yz2;
import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0GR3;
import X.C0GU1;
import X.C0R1K;
import X.C0XNL;
import X.C1234610i7k;
import X.C1375530ln2;
import X.C1395270mIs;
import X.C1776250wDM;
import X.C1882620yyv;
import X.C1882670yz0;
import X.C1882720yz5;
import X.C1894240zHf;
import X.C1901220zSv;
import X.C1FGD;
import X.C1FGE;
import X.C1FGF;
import X.C1FGH;
import X.C1FGI;
import X.C1FGJ;
import X.C1FGL;
import X.C1FGM;
import X.C1FGN;
import X.C1FGR;
import X.C1FGU;
import X.C1FGX;
import X.C1FID;
import X.C1G59;
import X.C2237981Cbp;
import X.C234200ob;
import X.C418520GMl;
import X.C427150GiE;
import X.C680400Qfj;
import X.C692300Qyv;
import X.C693630R2o;
import X.C696830REw;
import X.C706770RhA;
import X.C724810SOm;
import X.C733600SjL;
import X.C738060SqX;
import X.C744200T1b;
import X.C744300T1l;
import X.C901003Xh;
import X.C963890b56;
import X.InterfaceC1101350eeo;
import X.InterfaceC1882660yyz;
import X.InterfaceC1882700yz3;
import X.InterfaceC2308151FGg;
import X.InterfaceC2308161FGh;
import X.InterfaceC679930Qey;
import X.InterfaceC733870Sjm;
import X.InterfaceC733880Sjn;
import X.InterfaceC734580Skv;
import X.InterfaceC736130SnQ;
import X.InterfaceC737660Spt;
import X.InterfaceC738070SqY;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS86S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.setting.EnableVoiceClone;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.gamora.editor.sticker.read.TTSApplyMetrics$post$1;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamService;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.vesdk.VEEditor;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsData;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS11S0100200_50;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS1S1000200_16;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS4S1220000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.ALambdaS9S0101100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ReadTextEffectScene extends Scene implements BaseJediView {
    public static final List<String> T2 = CollectionsKt__CollectionsJVMKt.listOf("https://p3.douyinpic.com/aweme-client-static-resource/ic_readtext_default.png~tplv-obj.image");
    public static final int V2 = 52;
    public final C738060SqX A;
    public String B;
    public String C;
    public boolean C1;
    public Function1<? super TextStickerV2, Unit> C2;
    public long D;
    public boolean E;
    public boolean F;
    public ReadTextViewModel G;
    public final C1FGR G2;
    public FrameLayout H;
    public StyleImageView H0;
    public ImageView H1;
    public int H2;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public DmtStatusView f13871J;
    public DmtTextView K;
    public DmtStatusView L;
    public View L0;
    public final C1234610i7k L1;
    public DmtTextView M;
    public StyleImageView N;

    /* renamed from: O, reason: collision with root package name */
    public StyleImageView f13872O;
    public LinearLayout P;
    public TextView P0;
    public boolean P1;
    public final Map<String, AVChallenge> P2;
    public RelativeLayout Q;
    public LinearLayout R;
    public InterfaceC679930Qey S;
    public C1FID T;
    public boolean T1;
    public View U;
    public View V;
    public RecyclerView V0;
    public boolean V1;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public View f13873X;

    /* renamed from: Y, reason: collision with root package name */
    public ViewPager f13874Y;
    public TabLayout Z;
    public final IEditPageEventsDelegate a;
    public final EditStickerAdaptApi b;
    public GridLayoutManager b1;
    public final C738060SqX b2;
    public final C692300Qyv<Boolean> c;
    public final C1FGI d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public View g1;
    public final int g2;
    public boolean h;
    public String i;
    public boolean j;
    public InterfaceC734580Skv k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f13875m;
    public C1882720yz5 n;
    public long o;
    public boolean p;
    public InterfaceC2308161FGh p1;
    public final int p2;
    public final RenamedArrayMap<C1882720yz5, String> q;
    public List<C1FGE> r;
    public List<? extends EffectCategoryResponse> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<C1882720yz5> f13876t;
    public List<C1FGE> u;
    public final List<String> u1;
    public int u2;
    public List<C1FGE> v;
    public final Lazy v1;
    public int v2;
    public View w;
    public CheckableImageView x;
    public final CompositeDisposable x1;
    public final ReadTextEffectScene$mOnKeyDownListener$1 x2;
    public TextView y;
    public MediaPlayer y1;
    public boolean y2;
    public View z;

    public final int LLLJL() {
        if (this.f) {
            return 1;
        }
        return 2;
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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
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

    public final C0GU1 LLLJIL() {
        return (C0GU1) this.e.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final int LLLILZLLLI() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (int) UIUtils.dip2Px(activity, V2);
    }

    public final String LLLL() {
        BaseSticker baseSticker;
        String str;
        Object obj = this.k;
        if (!(obj instanceof BaseSticker) || (baseSticker = (BaseSticker) obj) == null || (str = baseSticker.j) == null) {
            return "";
        }
        return str;
    }

    public final boolean LLLLJ() {
        InterfaceC736130SnQ interfaceC736130SnQBd = this.a.LJIIJJI().Bd();
        if (interfaceC736130SnQBd != null) {
            return interfaceC736130SnQBd.isVisible();
        }
        return isVisible();
    }

    public final boolean LLLLLILLIL() {
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        EditStickerAdaptApi editStickerAdaptApi = this.b;
        if (editStickerAdaptApi == null || (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) == null || (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) == null || !interfaceC738070SqYLJIIIIZZ.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final void LLLLLLZ() {
        C1FGF c1fgf;
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter;
        ViewPager viewPager = this.f13874Y;
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        C1FGH c1fgh = (C1FGH) adapter;
        if (c1fgh != null && (c1fgf = c1fgh.n) != null && (readTextPageRecyclerViewAdapter = c1fgf.o) != null) {
            readTextPageRecyclerViewAdapter.LLLLJI();
        }
    }

    public final void LLLLZLLIL() throws IllegalStateException {
        LLLLLLZ();
        MediaPlayer mediaPlayer = this.y1;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
            mediaPlayer.reset();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() throws IllegalStateException {
        super.onDestroyView();
        LLLLZLLIL();
        MediaPlayer mediaPlayer = this.y1;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.y1 = null;
        LLLJIL().destroy();
        this.x1.clear();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() throws IllegalStateException {
        super.onResume();
        C1G59.LJIILIIL(C1776250wDM.LIZIZ, "[ReadText] scene onResume");
        MediaPlayer mediaPlayer = this.y1;
        if (mediaPlayer != null && this.C1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
        }
        this.C1 = false;
        LLLZLZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FGV] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$buildCustomVoiceList$1] */
    public final void LLJJJIL() {
        this.u2 = 1;
        C1G59.LIZJ(C1901220zSv.LIZIZ, "start fetch custom voice list");
        final ?? r5 = new C1FGU() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$buildCustomVoiceList$1
            @Override // X.C1FGU
            public final void onFail() {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS881S0100000_50(this.LIZ, 412));
            }

            @Override // X.C1FGU
            public final void onSuccess(List<C1FGE> customList) {
                Intrinsics.checkNotNullParameter(customList, "customList");
                C1395270mIs.LIZJ(500L, new ALambdaS575S0200000_50(this.LIZ, (ReadTextEffectScene) customList, (List<C1FGE>) 76));
                this.LIZ.LLLLLZL(true);
            }
        };
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LLLJIL().LJJIJLIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cus_type", "2")), new IEffectPlatformBaseListener<QueryCustomizedEffectsData>() { // from class: X.1FGV
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(QueryCustomizedEffectsData queryCustomizedEffectsData) {
                List list;
                Integer numValueOf;
                QueryCustomizedEffectsData response = queryCustomizedEffectsData;
                Intrinsics.checkNotNullParameter(response, "response");
                this.u2 = 0;
                List<Effect> effects = response.getEffects();
                if (effects != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                    Iterator<T> it = effects.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Effect((Effect) it.next()));
                    }
                    list = CollectionsKt___CollectionsKt.toList(arrayList);
                } else {
                    list = null;
                }
                C1901220zSv c1901220zSv = C1901220zSv.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch custom voice list success, size = ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1G59.LIZJ(c1901220zSv, StringBuilderCache.release(sb));
                ArrayList arrayList2 = new ArrayList();
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C1FGG.LIZIZ((Effect) it2.next(), arrayList2, -1);
                    }
                }
                r5.onSuccess(arrayList2);
                ReadTextEffectScene readTextEffectScene = this;
                long j = jCurrentTimeMillis;
                readTextEffectScene.getClass();
                CreativeMonitorExperiment.LJII("voice_clone_fetch_custom_voice", new ALambdaS9S0101100_9(0, j, (ExceptionResult) null, 2));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(QueryCustomizedEffectsData queryCustomizedEffectsData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                r5.onFail();
                ReadTextEffectScene readTextEffectScene = this;
                long j = jCurrentTimeMillis;
                readTextEffectScene.getClass();
                CreativeMonitorExperiment.LJII("voice_clone_fetch_custom_voice", new ALambdaS9S0101100_9(1, j, exception, 2));
            }
        });
    }

    public final void LLJJL() {
        C1FGX c1fgxLIZJ;
        String str;
        String str2;
        String str3;
        C1G59.LJIILIIL(C1776250wDM.LIZIZ, "[ReadText] cancel!");
        InterfaceC734580Skv interfaceC734580Skv = this.k;
        List<String> list = null;
        if (interfaceC734580Skv != null) {
            c1fgxLIZJ = interfaceC734580Skv.LIZJ();
        } else {
            c1fgxLIZJ = null;
        }
        C1882720yz5 c1882720yz5 = this.n;
        if (c1882720yz5 != null) {
            str = c1882720yz5.LIZ;
            str2 = c1882720yz5.LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        if (c1882720yz5 != null) {
            str3 = c1882720yz5.LIZJ;
            list = c1882720yz5.LIZLLL;
        } else {
            str3 = null;
        }
        LLLLLLLLLL(c1fgxLIZJ, str, str2, 0, str3, list, null);
        LLLLLL();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS881S0100000_50(this, 413));
    }

    public final int LLLILZJ() {
        View view = this.V;
        Intrinsics.checkNotNull(view);
        if (view.getHeight() == 0) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            return (int) UIUtils.dip2Px(activity, 243.0f);
        }
        View view2 = this.V;
        Intrinsics.checkNotNull(view2);
        return view2.getHeight();
    }

    public final int LLLIZZ() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        int iLIZJ = (C706770RhA.LIZJ(activity) - LLLILZLLLI()) - LLLILZJ();
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        return (iLIZJ - C706770RhA.LJIILIIL(activity2)) - C706770RhA.LJFF(getActivity());
    }

    public final void LLLLIILL() {
        if (EnableVoiceClone.enable() && this.v2 == 1 && this.u2 == 1) {
            return;
        }
        DmtStatusView dmtStatusView = this.f13871J;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtTextView dmtTextView = this.K;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        RecyclerView recyclerView = this.V0;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.M;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        DmtStatusView dmtStatusView2 = this.L;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
        DmtStatusView dmtStatusView3 = this.L;
        if (dmtStatusView3 != null) {
            dmtStatusView3.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$buildCategoryEffectList$1] */
    public final void LLJJJ() {
        List<C1FGE> list;
        this.v2 = 1;
        this.D = System.currentTimeMillis();
        DmtStatusView dmtStatusView = this.f13871J;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtTextView dmtTextView = this.K;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        RecyclerView recyclerView = this.V0;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        DmtStatusView dmtStatusView2 = this.f13871J;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        DmtStatusView dmtStatusView3 = this.L;
        if (dmtStatusView3 != null) {
            dmtStatusView3.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.M;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        DmtStatusView dmtStatusView4 = this.L;
        if (dmtStatusView4 != null) {
            dmtStatusView4.showLoading();
        }
        View view = this.g1;
        if (view != null) {
            view.setVisibility(0);
        }
        LLLLLZL(false);
        final ?? r5 = new C1FGJ() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$buildCategoryEffectList$1
            @Override // X.C1FGJ
            public final void LIZIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS881S0100000_50(this.LIZ, 411));
            }

            @Override // X.C1FGJ
            public final void LIZ(List<? extends EffectCategoryResponse> list2, List<C1FGE> list3) {
                if (list2 != null && !list2.isEmpty() && list3 != null && !list3.isEmpty()) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS323S0300000_50(this.LIZ, (ReadTextEffectScene) list3, (List<C1FGE>) list2, (List<? extends EffectCategoryResponse>) 14));
                } else {
                    LIZIZ("catagory is empty");
                }
            }
        };
        List<? extends EffectCategoryResponse> list2 = this.s;
        if (list2 != null && (list = this.r) != null) {
            this.v2 = 0;
            r5.LIZ(list2, list);
        } else {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            LLLJIL().LJJJIL(new IFetchEffectChannelListener() { // from class: X.1FGK
                /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r3) {
                    /*
                        r2 = this;
                        X.1FGJ r1 = r4
                        if (r3 == 0) goto Ld
                        r3.getErrorCode()
                        java.lang.String r0 = r3.getMsg()
                        if (r0 != 0) goto Lf
                    Ld:
                        java.lang.String r0 = ""
                    Lf:
                        r1.LIZIZ(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1FGK.onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    List<EffectCategoryResponse> categoryResponseList;
                    EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                    ReadTextEffectScene readTextEffectScene = this.LIZ;
                    readTextEffectScene.v2 = 0;
                    ArrayList arrayList = null;
                    if (effectChannelResponse2 != null) {
                        categoryResponseList = effectChannelResponse2.getCategoryResponseList();
                    } else {
                        categoryResponseList = null;
                    }
                    readTextEffectScene.s = categoryResponseList;
                    ReadTextEffectScene readTextEffectScene2 = this.LIZ;
                    if (effectChannelResponse2 != null) {
                        arrayList = new ArrayList();
                        for (Effect effect : effectChannelResponse2.getAllCategoryEffects()) {
                            if (effect != null) {
                                C1FGG.LIZIZ(effect, arrayList, -1);
                            }
                        }
                    }
                    readTextEffectScene2.r = arrayList;
                    ReadTextEffectScene readTextEffectScene3 = this.LIZ;
                    long j = jElapsedRealtime;
                    readTextEffectScene3.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_read_text_panel_load", new ALambdaS1S1000200_16(SystemClock.elapsedRealtime(), j, "list", 1));
                    C1FGJ c1fgj = r5;
                    ReadTextEffectScene readTextEffectScene4 = this.LIZ;
                    c1fgj.LIZ(readTextEffectScene4.s, readTextEffectScene4.r);
                    ReadTextEffectScene readTextEffectScene5 = this.LIZ;
                    List<C1FGE> list3 = readTextEffectScene5.r;
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            readTextEffectScene5.LLLJIL().LJIIL(((C744200T1b) it.next()).LIZ);
                        }
                    }
                }
            }, "speaking-voice", false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public final boolean LLJLLIL() {
        ?? EmptyList;
        ChallengeCenter challengeCenterLJJIIZ;
        List<AVChallenge> challenges;
        if (!ABManager.getInstance().getBooleanValue(true, "AWETtsChallengeHashtag", 31744, false)) {
            return false;
        }
        InterfaceC737660Spt interfaceC737660SptLJLJL = this.a.LIZLLL().LJLJL();
        if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null && (challenges = challengeCenterLJJIIZ.getChallenges()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(challenges, 10));
            Iterator it = challenges.iterator();
            while (it.hasNext()) {
                EmptyList.add(((AVChallenge) it.next()).cid);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<C1FGE> list = this.r;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((C744200T1b) it2.next()).LIZ.getChallenge() != null && (!CollectionsKt___CollectionsKt.intersect(r0, EmptyList).isEmpty())) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LLL() {
        PagerAdapter adapter;
        C1FGF c1fgf;
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter;
        ViewPager viewPager = this.f13874Y;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        C1FGH c1fgh = (C1FGH) adapter;
        if (c1fgh != null && (c1fgf = c1fgh.n) != null && (readTextPageRecyclerViewAdapter = c1fgf.o) != null) {
            readTextPageRecyclerViewAdapter.o = -1;
            VideoEditPageMobHelper.LJLIL(readTextPageRecyclerViewAdapter.j.LIZIZ(), readTextPageRecyclerViewAdapter.j.LIZ(), readTextPageRecyclerViewAdapter.i, readTextPageRecyclerViewAdapter.b);
            readTextPageRecyclerViewAdapter.LLLLJI();
            ReadTextViewModel readTextViewModel = readTextPageRecyclerViewAdapter.k;
            if (readTextViewModel != null) {
                readTextViewModel.cl1(new C693630R2o<>(new C963890b56(-1, null, null, Boolean.FALSE)));
            }
        }
        View view = this.w;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.z;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        StyleImageView styleImageView = this.H0;
        if (styleImageView != null) {
            styleImageView.announceForAccessibility("已清除特效");
        }
    }

    public final C2237981Cbp LLLILZ() {
        PagerAdapter adapter;
        C1FGH c1fgh;
        C1FGF c1fgf;
        C1FGE currentReadingSpeaker;
        ViewPager viewPager = this.f13874Y;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1FGH) && (c1fgh = (C1FGH) adapter) != null) {
            Iterator<Map.Entry<Integer, View>> it = c1fgh.f4870m.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View value = it.next().getValue();
                if ((value instanceof C1FGF) && (c1fgf = (C1FGF) value) != null && (currentReadingSpeaker = c1fgf.getCurrentReadingSpeaker()) != null) {
                    C2237981Cbp c2237981Cbp = currentReadingSpeaker.LIZJ;
                    if (c2237981Cbp != null) {
                        return c2237981Cbp;
                    }
                }
            }
        }
        return null;
    }

    public final void LLLLLL() {
        EditStickerAdaptApi editStickerAdaptApi;
        InterfaceC733880Sjn interfaceC733880SjnX60;
        InterfaceC733870Sjm interfaceC733870SjmHT0;
        InterfaceC734580Skv interfaceC734580Skv = this.k;
        if (interfaceC734580Skv instanceof TextStickerV2) {
            EditStickerAdaptApi editStickerAdaptApi2 = this.b;
            if (editStickerAdaptApi2 != null && (interfaceC733870SjmHT0 = editStickerAdaptApi2.hT0()) != null) {
                InterfaceC734580Skv interfaceC734580Skv2 = this.k;
                Intrinsics.checkNotNull(interfaceC734580Skv2, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2");
                interfaceC733870SjmHT0.LIZIZ((TextStickerV2) interfaceC734580Skv2, EditStickerAdaptApi.StickerEventType.READ_TEXT);
            }
            Function1<? super TextStickerV2, Unit> function1 = this.C2;
            if (function1 != null) {
                InterfaceC734580Skv interfaceC734580Skv3 = this.k;
                Intrinsics.checkNotNull(interfaceC734580Skv3, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2");
                function1.invoke(interfaceC734580Skv3);
                return;
            }
            return;
        }
        if (!(interfaceC734580Skv instanceof C733600SjL) || (editStickerAdaptApi = this.b) == null || (interfaceC733880SjnX60 = editStickerAdaptApi.x60()) == null) {
            return;
        }
        InterfaceC734580Skv interfaceC734580Skv4 = this.k;
        Intrinsics.checkNotNull(interfaceC734580Skv4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.template.v2.TextTemplateStickerV2");
        interfaceC733880SjnX60.LIZJ((C733600SjL) interfaceC734580Skv4, EditStickerAdaptApi.StickerEventType.READ_TEXT);
    }

    public final void LLLZLZ() {
        ImageView imageView = this.H1;
        if (imageView != null) {
            int i = 8;
            if (this.h && this.a.getEditor().LJJIIJZLJL(LLLL()) == VEEditor.VEState.PAUSED) {
                int iLJI = C706770RhA.LJI(getApplicationContext());
                View view = this.V;
                Intrinsics.checkNotNull(view);
                int measuredHeight = view.getMeasuredHeight();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 1;
                layoutParams.topMargin = ((iLJI - measuredHeight) / 2) + 135;
                ImageView imageView2 = this.H1;
                if (imageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
                }
                i = 0;
            }
            imageView.setVisibility(i);
        }
    }

    public final void Zy() {
        if (LLLLLILLIL()) {
            return;
        }
        this.h = false;
        if (this.P1) {
            return;
        }
        IPreviewApiDelegate iPreviewApiDelegateLJIIJJI = this.a.LJIIJJI();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        iPreviewApiDelegateLJIIJJI.Ld(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f06069f), C706770RhA.LJIILIIL(getActivity()) + LLLILZLLLI(), LLLILZJ(), LLLIZZ(), AVScreenAdaptPresenter.LIZ.LIZLLL());
        ImageView imageView = this.H1;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void initData() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ReadTextEffectAdapter readTextEffectAdapter = new ReadTextEffectAdapter((AppCompatActivity) activity, this, this.a.LIZLLL(), this.i, this.G2);
        readTextEffectAdapter.g = new ALambdaS986S0100000_50(this, 17);
        RecyclerView recyclerView = this.V0;
        if (recyclerView != null) {
            recyclerView.setAdapter(readTextEffectAdapter);
        }
        this.f13876t.clear();
        if (EnableVoiceClone.enable()) {
            LLJJJIL();
        }
        C1FGN c1fgn = new C1FGN(this);
        LLLJIL().LJII("speaking-voice", null, new C1FGL(this, SystemClock.elapsedRealtime(), c1fgn));
        LLJJJ();
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() throws IllegalStateException {
        super.onPause();
        C1G59.LJIILIIL(C1776250wDM.LIZIZ, "[ReadText] scene onPause");
        if (this.H2 == 3 && this.f) {
            if (C1882620yyv.LIZ(1).LIZ()) {
                LLLLLLZZ(this);
            }
            Lazy<TTSStreamService> lazy = TTSStreamService.LIZIZ;
            ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).LJII();
        }
        MediaPlayer mediaPlayer = this.y1;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
            this.C1 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIIIL() {
        /*
            r6 = this;
            X.0wDM r1 = X.C1776250wDM.LIZIZ
            java.lang.String r0 = "[ReadText] mReadTextEffectLayout.doClick!"
            X.C1G59.LJIILIIL(r1, r0)
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r6.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r4 = r0.LIZLLL()
            X.1Cbp r3 = r6.LLLILZ()
            java.lang.String r2 = r6.C
            java.lang.String r1 = r6.B
            java.lang.String r0 = r6.i
            com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJLIIL(r4, r3, r2, r1, r0)
            boolean r0 = r6.LLLLLILLIL()
            r5 = 0
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L7e
            X.0yz5 r0 = r6.n
            if (r0 == 0) goto Lb1
            java.lang.String r1 = r0.LIZIZ
        L29:
            X.0Skv r0 = r6.k
            if (r0 == 0) goto Laf
            X.1FGX r0 = r0.LIZJ()
            if (r0 == 0) goto Laf
            java.lang.String r0 = r0.getSpeakerID()
        L37:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L57
            X.0yz5 r0 = r6.n
            if (r0 == 0) goto Lad
            java.lang.String r1 = r0.LIZJ
        L43:
            X.0Skv r0 = r6.k
            if (r0 == 0) goto Lab
            X.1FGX r0 = r0.LIZJ()
            if (r0 == 0) goto Lab
            java.lang.String r0 = r0.getVoiceEffectId()
        L51:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L7e
        L57:
            X.0yz5 r0 = r6.n
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L99
            int r0 = r0.length()
            if (r0 != 0) goto L99
        L65:
            com.ss.ugc.android.editor.core.listener.ActionType r2 = com.ss.ugc.android.editor.core.listener.ActionType.READ_TEXT_STICKER
        L67:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r6.b
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.jy()
            if (r0 == 0) goto L7e
            X.0SiD r1 = r0.getEditor()
            if (r1 == 0) goto L7e
            java.lang.String r0 = r2.getNameId()
            r1.LJIIIZ(r3, r3, r0)
        L7e:
            boolean r0 = r6.g
            if (r0 == 0) goto Lb4
            r6.LLLLIILLL()
            X.1FGh r0 = r6.p1
            if (r0 == 0) goto L8c
            r0.O7()
        L8c:
            r6.LLLLZLLIL()
            android.media.MediaPlayer r0 = r6.y1
            if (r0 == 0) goto L96
            r0.release()
        L96:
            r6.y1 = r3
            return
        L99:
            X.0yz5 r0 = r6.n
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.LIZJ
            if (r0 == 0) goto La8
            int r0 = r0.length()
            if (r0 != 0) goto La8
            goto L65
        La8:
            com.ss.ugc.android.editor.core.listener.ActionType r2 = com.ss.ugc.android.editor.core.listener.ActionType.READ_TEXT_STICKER_CHANGE_VOICE
            goto L67
        Lab:
            r0 = r3
            goto L51
        Lad:
            r1 = r3
            goto L43
        Laf:
            r0 = r3
            goto L37
        Lb1:
            r1 = r3
            goto L29
        Lb4:
            r6.LLLLIILLL()
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r6.a
            com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate r0 = r0.LJIIJJI()
            r0.tc(r4, r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene.LLLIIIIL():void");
    }

    public final void LLLLIILLL() {
        BaseSticker baseSticker;
        C733600SjL c733600SjL;
        BaseSticker baseSticker2;
        BaseSticker baseSticker3;
        C692300Qyv<Boolean> c692300Qyv = this.c;
        if (c692300Qyv != null) {
            c692300Qyv.LJFF(Boolean.FALSE);
        }
        InterfaceC736130SnQ interfaceC736130SnQBd = this.a.LJIIJJI().Bd();
        if (interfaceC736130SnQBd != null) {
            interfaceC736130SnQBd.LIZ(false);
        }
        LLLLZLLIL();
        this.f = false;
        this.a.LIZIZ().LJJIJIIJIL(this.x2);
        C1FID c1fid = this.T;
        if (c1fid != null) {
            c1fid.endTransition(new C696830REw() { // from class: X.1FGY
                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZ() {
                    int startTime;
                    C1FGX c1fgxLIZJ;
                    if (!this.LIZ.LLLLLILLIL()) {
                        InterfaceC732900SiD editor = this.LIZ.a.getEditor();
                        ReadTextEffectScene readTextEffectScene = this.LIZ;
                        if (!readTextEffectScene.V1) {
                            editor.pause();
                            InterfaceC734580Skv interfaceC734580Skv = readTextEffectScene.k;
                            if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
                                startTime = c1fgxLIZJ.getStartTime();
                            } else {
                                startTime = 0;
                            }
                            editor.LJLZ(startTime, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, readTextEffectScene.LLLL());
                            editor.LIZ(100);
                        }
                    }
                    InterfaceC2308161FGh interfaceC2308161FGh = this.LIZ.p1;
                    if (interfaceC2308161FGh != null) {
                        interfaceC2308161FGh.P7();
                    }
                    AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) this.LIZ.getParentScene();
                    if (abstractC2274651Dts != null) {
                        abstractC2274651Dts.hide(this.LIZ);
                    }
                }
            });
        }
        LLLLLLZZ(this);
        Iterator it = ((LinkedHashMap) C1882620yyv.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1882700yz3) ((Map.Entry) it.next()).getValue()).destroy();
        }
        ((LinkedHashMap) C1882620yyv.LIZ).clear();
        if (LLLLLILLIL()) {
            if (C724810SOm.LIZ()) {
                Object obj = this.k;
                if ((obj instanceof TextStickerV2) && (baseSticker3 = (BaseSticker) obj) != null) {
                    baseSticker3.G = false;
                    baseSticker3.LLIIJI(false);
                }
                Object obj2 = this.k;
                if ((obj2 instanceof C733600SjL) && (baseSticker2 = (BaseSticker) obj2) != null) {
                    baseSticker2.G = false;
                    baseSticker2.LLIIJI(false);
                }
            } else {
                Object obj3 = this.k;
                if ((obj3 instanceof TextStickerV2) && (baseSticker = (BaseSticker) obj3) != null) {
                    baseSticker.G = false;
                    baseSticker.LLIIJI(false);
                }
            }
            InterfaceC734580Skv interfaceC734580Skv = this.k;
            if ((interfaceC734580Skv instanceof C733600SjL) && (c733600SjL = (C733600SjL) interfaceC734580Skv) != null) {
                c733600SjL.G = false;
                c733600SjL.L0.LJJIII().LJIIZILJ();
                c733600SjL.LLIIJI(false);
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public final List<String> LLLIILIL(String str) {
        Object next;
        Effect effect;
        List<String> challenge;
        List<C1FGE> list = this.r;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C744200T1b) next).LIZ.getEffectId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C744200T1b c744200T1b = (C744200T1b) next;
            if (c744200T1b != null && (effect = c744200T1b.LIZ) != null && (challenge = effect.getChallenge()) != null) {
                return challenge;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean LLLLLIL(String str) {
        List<C1FGE> list = this.v;
        if (list != null) {
            for (C1FGE c1fge : list) {
                if (Intrinsics.areEqual(c1fge.LIZJ.LIZ(), str) && c1fge.LIZJ.LIZIZ()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean LLLLLJLJLL(String str) {
        List<C1FGE> list = this.u;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1FGE) it.next()).LIZJ.LIZ(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LLLLLZL(boolean z) {
        if (z) {
            StyleImageView styleImageView = this.H0;
            if (styleImageView != null) {
                styleImageView.setVisibility(0);
            }
            View view = this.L0;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        StyleImageView styleImageView2 = this.H0;
        if (styleImageView2 != null) {
            styleImageView2.setVisibility(4);
        }
        View view2 = this.L0;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }

    public static void LLLLLLZZ(ReadTextEffectScene readTextEffectScene) {
        C1882720yz5 next;
        readTextEffectScene.getClass();
        String strLIZJ = C1882620yyv.LIZ(0).LIZJ();
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetCurDownloadingUI-->processingSpeakerId:");
        sb.append(strLIZJ);
        sb.append(" isDownloading:");
        sb.append(C1882620yyv.LIZ(0).LIZ());
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        if (C1882620yyv.LIZ(0).LIZ() && strLIZJ != null) {
            readTextEffectScene.LLJLIL(0, strLIZJ);
            Iterator<C1882720yz5> it = readTextEffectScene.f13876t.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZIZ, strLIZJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ToolsLogBusiness.StreamTTS streamTTS2 = ToolsLogBusiness.StreamTTS.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resetCurDownloadingUI: check removeModel ");
            sb2.append(next);
            ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb2));
            if (next != null) {
                readTextEffectScene.f13876t.remove(next);
            }
        }
    }

    public final void LLLIIL(List<C1FGE> list) {
        ArrayList arrayList;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            List<C1FGE> list2 = this.u;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    String strLIZ = ((C1FGE) it.next()).LIZJ.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    if (LLJLLL(strLIZ, list)) {
                        arrayList2.add(strLIZ);
                    }
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                List<C1FGE> list3 = this.u;
                if (list3 != null) {
                    arrayList = new ArrayList();
                    int i = 0;
                    for (Object obj : list3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (!Intrinsics.areEqual(((C1FGE) obj).LIZJ.LIZ(), next)) {
                            arrayList.add(obj);
                        }
                        i = i2;
                    }
                } else {
                    arrayList = null;
                }
                this.u = arrayList;
            }
        }
    }

    public final void LLLLZI(InterfaceC734580Skv interfaceC734580Skv) {
        List<String> readTextList;
        C1FGX c1fgxLIZJ;
        C1FGX c1fgxLIZJ2;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] mTextSticker change: ");
        sb.append(this.k);
        sb.append(" text:");
        InterfaceC734580Skv interfaceC734580Skv2 = this.k;
        List<String> readTextList2 = null;
        if (interfaceC734580Skv2 != null && (c1fgxLIZJ2 = interfaceC734580Skv2.LIZJ()) != null) {
            readTextList = c1fgxLIZJ2.getReadTextList();
        } else {
            readTextList = null;
        }
        sb.append(readTextList);
        sb.append(" -> ");
        sb.append(interfaceC734580Skv);
        sb.append(" text:");
        if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
            readTextList2 = c1fgxLIZJ.getReadTextList();
        }
        sb.append(readTextList2);
        sb.append(' ');
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        this.k = interfaceC734580Skv;
    }

    public final void LLLZIIL(String str) {
        if (str == null || getSceneContext() == null || this.w == null) {
            return;
        }
        if (LLLLLIL(str)) {
            View view = this.w;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.w;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (LLLLLJLJLL(str)) {
            CheckableImageView checkableImageView = this.x;
            if (checkableImageView != null) {
                checkableImageView.setImageResource(R.drawable.__res_0x7f082622);
            }
            TextView textView = this.y;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f1185f3);
                return;
            }
            return;
        }
        CheckableImageView checkableImageView2 = this.x;
        if (checkableImageView2 != null) {
            checkableImageView2.setImageResource(R.drawable.__res_0x7f082623);
        }
        TextView textView2 = this.y;
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f1185ee);
        }
    }

    public final void LLJJIJIL(String str) {
        ChallengeCenter challengeCenterLJJIIZ;
        List<String> challenge;
        if (str == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<C1FGE> list = this.r;
        if (list != null) {
            for (C744200T1b c744200T1b : list) {
                if (Intrinsics.areEqual(c744200T1b.LIZ.getEffectId(), str) && (challenge = c744200T1b.LIZ.getChallenge()) != null) {
                    arrayList.addAll(challenge);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                AVChallenge aVChallenge = (AVChallenge) ((LinkedHashMap) this.P2).get(str2);
                if (aVChallenge != null) {
                    InterfaceC737660Spt interfaceC737660SptLJLJL = this.a.LIZLLL().LJLJL();
                    if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null) {
                        challengeCenterLJJIIZ.offerChallenge(IChallengeCenter.Type.READ_TEXT, IChallengeCenter.Status.EDIT, aVChallenge);
                    }
                } else {
                    Activity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    new C1375530ln2((FragmentActivity) activity, str2).LIZ(new ALambdaS142S1100000_17(this, str2, 63));
                }
            }
        }
    }

    public final void LLLLZIL(InterfaceC734580Skv interfaceC734580Skv) {
        String audioText;
        LLLLZI(interfaceC734580Skv);
        if (interfaceC734580Skv.LIZJ().getHasReadTextAudio() && (audioText = interfaceC734580Skv.LIZJ().getAudioText()) != null && audioText.length() != 0) {
            String speakerID = interfaceC734580Skv.LIZJ().getSpeakerID();
            if (speakerID == null || speakerID.length() == 0) {
                interfaceC734580Skv.LIZJ().setSpeakerID("xiaomei");
            }
            String audioText2 = interfaceC734580Skv.LIZJ().getAudioText();
            String speakerID2 = interfaceC734580Skv.LIZJ().getSpeakerID();
            String voiceEffectId = interfaceC734580Skv.LIZJ().getVoiceEffectId();
            List<String> ttsChallenges = interfaceC734580Skv.LIZJ().getTtsChallenges();
            if (ttsChallenges == null) {
                ttsChallenges = CollectionsKt__CollectionsKt.emptyList();
            }
            C1882720yz5 c1882720yz5 = new C1882720yz5(audioText2, speakerID2, voiceEffectId, ttsChallenges);
            if (!this.q.containsKey(c1882720yz5)) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ReadText] store old path into cache: ");
                sb.append(c1882720yz5);
                sb.append(" -> ");
                sb.append(interfaceC734580Skv.LIZJ().getAudioTrackFilePath());
                C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
                this.q.put(c1882720yz5, interfaceC734580Skv.LIZJ().getAudioTrackFilePath());
            }
        }
        String str = this.f13875m;
        String speakerID3 = interfaceC734580Skv.LIZJ().getSpeakerID();
        String voiceEffectId2 = interfaceC734580Skv.LIZJ().getVoiceEffectId();
        List<String> ttsChallenges2 = interfaceC734580Skv.LIZJ().getTtsChallenges();
        if (ttsChallenges2 == null) {
            ttsChallenges2 = CollectionsKt__CollectionsKt.emptyList();
        }
        this.n = new C1882720yz5(str, speakerID3, voiceEffectId2, ttsChallenges2);
    }

    public final void LLLLLLLLL(int i) {
        String speakerID;
        MediaPlayer mediaPlayer;
        C1FGX c1fgxLIZJ;
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playVoice-->playType:");
        sb.append(i);
        sb.append(' ');
        InterfaceC734580Skv interfaceC734580Skv = this.k;
        if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
            speakerID = c1fgxLIZJ.getSpeakerID();
        } else {
            speakerID = null;
        }
        sb.append(speakerID);
        sb.append(' ');
        sb.append(Log.getStackTraceString(new Throwable()));
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        InterfaceC734580Skv interfaceC734580Skv2 = this.k;
        if (interfaceC734580Skv2 == null) {
            return;
        }
        boolean hasReadTextAudio = interfaceC734580Skv2.LIZJ().getHasReadTextAudio();
        if (hasReadTextAudio) {
            if (!Intrinsics.areEqual(C744300T1l.LJIIZILJ(interfaceC734580Skv2.LIZJ().getReadTextList()), interfaceC734580Skv2.LIZJ().getAudioText())) {
                return;
            }
            LLJLIL(4, interfaceC734580Skv2.LIZJ().getSpeakerID());
            if (!LLLLJ()) {
                LLLLLLZ();
            }
        }
        if (i != 1) {
            if (i == 2) {
                this.a.getEditor().LJLZ(interfaceC734580Skv2.LIZJ().getStartTime(), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, LLLL());
                if (hasReadTextAudio) {
                    this.a.getEditor().LJJZZIII(interfaceC734580Skv2.LIZJ().getNleAudioTrackUuid(), C234200ob.LIZ * 1.0f, LLLL());
                }
                this.a.getEditor().LJIIJJI(LLLL(), true);
                if (LLLLJ()) {
                    this.a.getEditor().LIZ(100);
                    LLLZLZ();
                    return;
                }
                return;
            }
            return;
        }
        if (!hasReadTextAudio || !LLLLJ()) {
            return;
        }
        if (this.y1 == null) {
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setAudioStreamType(3);
            this.y1 = mediaPlayer2;
        }
        MediaPlayer mediaPlayer3 = this.y1;
        if (mediaPlayer3 != null) {
            if (mediaPlayer3.isPlaying()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer3);
            }
            mediaPlayer3.reset();
            mediaPlayer3.setDataSource(interfaceC734580Skv2.LIZJ().getAudioTrackFilePath());
            mediaPlayer3.prepare();
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer3);
            mediaPlayer3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1FGf
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer4) {
                    this.a.LLLLLLZ();
                }
            });
        }
        if (isVisible() || (mediaPlayer = this.y1) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLJLIL(int i, String str) {
        C1FGF c1fgf;
        ViewPager viewPager = this.f13874Y;
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        C1FGH c1fgh = (C1FGH) adapter;
        if (c1fgh != null && (c1fgf = c1fgh.n) != null) {
            c1fgf.LIZ(i, str);
        }
    }

    public final boolean LLJLLL(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((C1FGE) it.next()).LIZJ.LIZ(), str)) {
                return false;
            }
        }
        return true;
    }

    public final boolean LLJZIJLIL(String str, String str2) {
        String str3;
        if (str == null) {
            return false;
        }
        C1882720yz5 c1882720yz5 = new C1882720yz5(this.f13875m, str, str2, LLLIILIL(str2));
        if (!this.q.containsKey(c1882720yz5) || (str3 = this.q.get(c1882720yz5)) == null || str3.length() <= 0 || !new File(str3).exists()) {
            return false;
        }
        return true;
    }

    public static final void LLLLIL(ReadTextEffectScene readTextEffectScene, boolean z) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        EditStickerAdaptApi editStickerAdaptApi;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        TextView textView;
        String str;
        View view2 = readTextEffectScene.I;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.o3h)) != null) {
            C1882720yz5 c1882720yz5 = readTextEffectScene.n;
            if (c1882720yz5 != null && c1882720yz5.LJ) {
                str = "更换音色";
            } else {
                str = "读文字";
            }
            textView.setText(str);
        }
        if (z && (view = readTextEffectScene.I) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4zw_res_0x7f0ac8bb)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null && (editStickerAdaptApi = readTextEffectScene.b) != null && (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) != null && (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) != null) {
            int iDc = interfaceC738070SqYLJIIIIZZ.dc() + interfaceC738070SqYLJIIIIZZ.Oe();
            if (iDc <= 0) {
                iDc = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 370, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            layoutParams.height = iDc;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
    }

    public final String LLLLLZ(C1882720yz5 c1882720yz5, String str) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateTTS [ReadText] saveAudioToFile: speaker ");
        sb.append(c1882720yz5);
        sb.append(" filePath:");
        sb.append(str);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        File file = new File(str);
        if (file.exists()) {
            this.q.put(c1882720yz5, file.getAbsolutePath());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TemplateTTS [ReadText] saveAudioToFile: model ");
            sb2.append(c1882720yz5);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb2));
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        return "";
    }

    public final void LLLZ(String str, List<String> list) {
        ChallengeCenter challengeCenterLJJIIZ;
        List<? extends AVChallenge> mutableList;
        List<AVChallenge> listNf;
        List<C1FGE> list2;
        List<String> challenge;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty() && (list2 = this.r) != null) {
            for (C744200T1b c744200T1b : list2) {
                if (Intrinsics.areEqual(c744200T1b.LIZ.getEffectId(), str) && (challenge = c744200T1b.LIZ.getChallenge()) != null) {
                    arrayList.addAll(challenge);
                }
            }
        }
        InterfaceC737660Spt interfaceC737660SptLJLJL = this.a.LIZLLL().LJLJL();
        if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null) {
            Iterator<AVChallenge> it = challengeCenterLJJIIZ.getChallenges(IChallengeCenter.Type.READ_TEXT).iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (arrayList.contains(next.cid) && challengeCenterLJJIIZ.removeChallenge(next)) {
                    TypeIntrinsics.asMutableCollection(this.u1).remove(str);
                    InterfaceC737660Spt interfaceC737660SptLJLJL2 = this.a.LIZLLL().LJLJL();
                    if (interfaceC737660SptLJLJL2 != null) {
                        InterfaceC737660Spt interfaceC737660SptLJLJL3 = this.a.LIZLLL().LJLJL();
                        if (interfaceC737660SptLJLJL3 != null && (listNf = interfaceC737660SptLJLJL3.nf()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listNf)) != null) {
                            mutableList.remove(next);
                        } else {
                            mutableList = null;
                        }
                        interfaceC737660SptLJLJL2.LIZJ(mutableList);
                    }
                    InterfaceC737660Spt interfaceC737660SptLJLJL4 = this.a.LIZLLL().LJLJL();
                    if (interfaceC737660SptLJLJL4 != null) {
                        interfaceC737660SptLJLJL4.LIZIZ(next);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZIL(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpK r0 = r0.LJLLILLLL()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L36
            boolean r0 = com.ss.android.ugc.aweme.property.CreateEnableImageDynamic.LIZ()
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpK r0 = r0.LJLLILLLL()
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpK r0 = r0.LJLLILLLL()
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L46
        L36:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpK r0 = r0.LJLLILLLL()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto Lbf
        L46:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate r0 = r0.LJIIJJI()
            boolean r0 = r0.Ad(r6)
            if (r0 != 0) goto L63
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpK r0 = r0.LJLLILLLL()
            boolean r0 = r0.LJFF()
            if (r0 != 0) goto L63
            return
        L63:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate r0 = r0.LJIIJJI()
            boolean r0 = r0.Cd(r6)
            if (r0 == 0) goto L70
            return
        L70:
            if (r6 == 0) goto Lbf
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpP r0 = r0.LJZ()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData r0 = r0.LIZLLL(r6)
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel r0 = r0.getInfoStickerModel()
            if (r0 == 0) goto L99
            java.util.List<com.ss.android.ugc.aweme.editSticker.model.StickerItemModel> r1 = r0.stickers
            if (r1 == 0) goto L99
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lc0
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc0
        L99:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r0 = r0.LIZLLL()
            X.0SpK r0 = r0.LJLLILLLL()
            boolean r0 = r0.LJI()
            if (r0 != 0) goto Ld4
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            X.0SiD r0 = r0.getEditor()
            X.0Si4 r4 = r0.LJIILL()
            double r2 = X.C703410Rbk.LIZ()
            r0 = 1000(0x3e8, float:1.401E-42)
            double r0 = (double) r0
            double r2 = r2 * r0
            long r0 = (long) r2
            r4.LIZLLL(r0, r6, r7)
        Lbf:
            return
        Lc0:
            java.util.Iterator r1 = r1.iterator()
        Lc4:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r0 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r0
            boolean r0 = r0.isDynamicSticker
            if (r0 == 0) goto Lc4
        Ld4:
            com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r5.a
            X.0SiD r0 = r0.getEditor()
            X.0Si4 r2 = r0.LJIILL()
            r0 = 5000(0x1388, double:2.4703E-320)
            r2.LIZLLL(r0, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene.LLLZIL(java.lang.String, boolean):void");
    }

    public final void LLLZI(final List<? extends EffectCategoryResponse> list, final List<C1FGE> list2) {
        boolean z;
        ViewPager viewPager = this.f13874Y;
        if (viewPager != null && viewPager.getAdapter() != null) {
            z = true;
        } else {
            ViewPager viewPager2 = this.f13874Y;
            if (viewPager2 != null) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                z = false;
                viewPager2.setAdapter(new C1FGH((AppCompatActivity) activityRequireActivity, this.a.LIZLLL(), list, new ALambdaS986S0100000_50(this, 19), new ALambdaS934S0100000_50(this, 270), new ALambdaS934S0100000_50(this, 271), new ALambdaS881S0100000_50(this, 418), new ALambdaS881S0100000_50(this, 419), new ALambdaS934S0100000_50(this, 272), this.i, C680400Qfj.LIZIZ(this, SceneExtensionsKt.LJ(this), SceneExtensionsKt.LJ(this)), this.G2));
            } else {
                z = false;
            }
            ViewPager viewPager3 = this.f13874Y;
            if (viewPager3 != null) {
                viewPager3.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(this.Z));
            }
            TabLayout tabLayout = this.Z;
            if (tabLayout != null) {
                TabLayout.Tab tabNewTab = tabLayout.newTab();
                Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab(...)");
                tabNewTab.setContentDescription("收藏");
                tabNewTab.setText("收藏");
                tabLayout.addTab(tabNewTab);
                for (EffectCategoryResponse effectCategoryResponse : list) {
                    TabLayout.Tab tabNewTab2 = tabLayout.newTab();
                    Intrinsics.checkNotNullExpressionValue(tabNewTab2, "newTab(...)");
                    tabNewTab2.setContentDescription(effectCategoryResponse.getName());
                    tabNewTab2.setText(effectCategoryResponse.getName());
                    tabLayout.addTab(tabNewTab2);
                }
            }
            TabLayout tabLayout2 = this.Z;
            if (tabLayout2 != null) {
                tabLayout2.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$updateCatagoryView$7
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(final TabLayout.Tab tab) throws Resources.NotFoundException {
                        boolean z2;
                        PagerAdapter adapter;
                        final C1FGF c1fgfLJJI;
                        String str;
                        Integer numValueOf;
                        if (tab != null) {
                            int position = tab.getPosition();
                            ReadTextEffectScene readTextEffectScene = this.a;
                            List<EffectCategoryResponse> list3 = list;
                            if (position == 0) {
                                readTextEffectScene.C = "收藏";
                            } else {
                                int i = position - 1;
                                if (i < list3.size()) {
                                    readTextEffectScene.C = list3.get(i).getName();
                                }
                            }
                            if (readTextEffectScene.F) {
                                ViewPager viewPager4 = readTextEffectScene.f13874Y;
                                if (viewPager4 != null && position == viewPager4.getCurrentItem()) {
                                    readTextEffectScene.B = "slide";
                                } else {
                                    readTextEffectScene.B = "click_tab";
                                }
                            }
                            ViewPager viewPager5 = readTextEffectScene.f13874Y;
                            if (viewPager5 != null) {
                                viewPager5.setCurrentItem(position);
                            }
                        }
                        ReadTextEffectScene readTextEffectScene2 = this.a;
                        Integer numValueOf2 = null;
                        if (readTextEffectScene2.F) {
                            IEditDataDelegate iEditDataDelegateLIZLLL = readTextEffectScene2.a.LIZLLL();
                            ReadTextEffectScene readTextEffectScene3 = this.a;
                            if (readTextEffectScene3.g) {
                                str = "text_edit_icon";
                            } else {
                                str = "text_popup";
                            }
                            String str2 = readTextEffectScene3.C;
                            String str3 = readTextEffectScene3.B;
                            String str4 = readTextEffectScene3.i;
                            List<C1FGE> list4 = readTextEffectScene3.v;
                            if (list4 != null) {
                                numValueOf = Integer.valueOf(list4.size());
                            } else {
                                numValueOf = null;
                            }
                            VideoEditPageMobHelper.LJLIIIL(iEditDataDelegateLIZLLL, 0, str, str2, str3, str4, numValueOf);
                        }
                        IEditDataDelegate iEditDataDelegateLIZLLL2 = this.a.a.LIZLLL();
                        ReadTextEffectScene readTextEffectScene4 = this.a;
                        C1882720yz5 c1882720yz5 = readTextEffectScene4.n;
                        if (c1882720yz5 != null && c1882720yz5.LJ) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        VideoEditPageMobHelper.LJJII(z2, readTextEffectScene4.F, readTextEffectScene4.C, iEditDataDelegateLIZLLL2);
                        this.a.F = true;
                        if (tab != null && tab.getPosition() == 0) {
                            ViewPager viewPager6 = this.a.f13874Y;
                            if (viewPager6 != null) {
                                adapter = viewPager6.getAdapter();
                            } else {
                                adapter = null;
                            }
                            C1FGH c1fgh = (C1FGH) adapter;
                            final ReadTextEffectScene readTextEffectScene5 = this.a;
                            final List<C1FGE> list5 = list2;
                            if (c1fgh != null) {
                                c1fgfLJJI = c1fgh.LJJI();
                            } else {
                                c1fgfLJJI = null;
                            }
                            List<C1FGE> list6 = readTextEffectScene5.u;
                            if (list6 != null) {
                                if (c1fgfLJJI != null) {
                                    c1fgfLJJI.LIZJ(list6);
                                }
                            } else {
                                readTextEffectScene5.LLLJIL().LJII("speaking-voice", null, new C1FGL(readTextEffectScene5, SystemClock.elapsedRealtime(), new C1FGM() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$updateCatagoryView$7$onTabSelected$2$1
                                    @Override // X.C1FGM
                                    public final void onFail(String msg) {
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        readTextEffectScene5.u = CollectionsKt__CollectionsKt.emptyList();
                                    }

                                    @Override // X.C1FGM
                                    public final void onSuccess(final List<C1FGE> favoriteList) {
                                        Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
                                        final ReadTextEffectScene readTextEffectScene6 = readTextEffectScene5;
                                        final List<C1FGE> list7 = list5;
                                        final C1FGF c1fgf = c1fgfLJJI;
                                        final TabLayout.Tab tab2 = tab;
                                        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$updateCatagoryView$7$onTabSelected$2$1$onSuccess$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                Integer numValueOf3;
                                                C1FGX c1fgxLIZJ;
                                                ReadTextEffectScene readTextEffectScene7 = readTextEffectScene6;
                                                readTextEffectScene7.u = favoriteList;
                                                readTextEffectScene7.LLLIIL(list7);
                                                C1FGF c1fgf2 = c1fgf;
                                                if (c1fgf2 != null) {
                                                    c1fgf2.LIZJ(readTextEffectScene6.u);
                                                }
                                                ReadTextEffectScene readTextEffectScene8 = readTextEffectScene6;
                                                TabLayout.Tab tab3 = tab2;
                                                String speakerID = null;
                                                if (tab3 != null) {
                                                    numValueOf3 = Integer.valueOf(tab3.getPosition());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                readTextEffectScene8.getClass();
                                                if (numValueOf3 != null) {
                                                    C1395270mIs.LIZJ(0L, new ALambdaS575S0200000_50(readTextEffectScene8, numValueOf3, 78));
                                                }
                                                InterfaceC734580Skv interfaceC734580Skv = readTextEffectScene6.k;
                                                if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
                                                    speakerID = c1fgxLIZJ.getSpeakerID();
                                                }
                                                if (StringExtKt.isNotNullOrEmpty(speakerID)) {
                                                    readTextEffectScene6.LLLZIIL(speakerID);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                }));
                            }
                        }
                        ReadTextEffectScene readTextEffectScene6 = this.a;
                        if (tab != null) {
                            numValueOf2 = Integer.valueOf(tab.getPosition());
                        }
                        readTextEffectScene6.getClass();
                        if (numValueOf2 != null) {
                            C1395270mIs.LIZJ(0L, new ALambdaS575S0200000_50(readTextEffectScene6, numValueOf2, 78));
                        }
                    }
                });
            }
            StyleImageView styleImageView = this.H0;
            if (styleImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.1FGS
                    {
                        super(0, 3);
                    }

                    @Override // X.AbstractViewOnClickListenerC1395280mIt
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.f.LLL();
                    }
                });
            }
        }
        InterfaceC734580Skv interfaceC734580Skv = this.k;
        if (interfaceC734580Skv != null) {
            String speakerID = interfaceC734580Skv.LIZJ().getSpeakerID();
            if (speakerID != null && speakerID.length() != 0) {
                if (LLJLLL(speakerID, list2)) {
                    CreativeStyleToastFactory.LIZJ(getActivity(), getString(R.string.__res_0x7f117360));
                    C1395270mIs.LIZJ(500L, new ALambdaS881S0100000_50(this, 420));
                    return;
                } else {
                    LLLLLZIL(speakerID, z, false, list);
                    return;
                }
            }
            String string = this.A.LIZ.getString("last_used_speaker", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (string.length() == 0) {
                LLLLLZIL(string, z, true, list);
            } else {
                LLLLLZIL(string, z, false, list);
            }
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dce, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.H = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            return null;
        }
        return frameLayout;
    }

    public static InterfaceC679930Qey LLLFF(final ReadTextEffectScene readTextEffectScene, final boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        InterfaceC679930Qey interfaceC679930Qey = readTextEffectScene.S;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        C1G59.LJIILIIL(C418520GMl.LIZIZ, "[ReadText] ReadTextEffectScene.kt 创建loading createReadTextLoadingDialogIfNeed");
        Activity activityRequireActivity = readTextEffectScene.requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        String string = null;
        creativeStyleProgressBuilder.LIZ.LJ = null;
        Activity activity = readTextEffectScene.getActivity();
        if (activity != null) {
            string = activity.getString(R.string.__res_0x7f11735e);
        }
        creativeStyleProgressBuilder.LIZ.LIZJ = string;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new View.OnClickListener() { // from class: X.0yz4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1882710yz4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1882710yz4 viewOnClickListenerC1882710yz4, View view) {
                C1FGX c1fgxLIZJ;
                String strLJIIZILJ;
                C1FGX c1fgxLIZJ2;
                List<String> readTextList;
                ReadTextEffectScene.LLLLLLZZ(viewOnClickListenerC1882710yz4.a);
                viewOnClickListenerC1882710yz4.a.getClass();
                int i2 = 0;
                C1882620yyv.LIZ(0).cancel();
                ReadTextEffectScene readTextEffectScene2 = viewOnClickListenerC1882710yz4.a;
                InterfaceC734580Skv interfaceC734580Skv = readTextEffectScene2.k;
                String simpleName = null;
                if (interfaceC734580Skv != null) {
                    c1fgxLIZJ = interfaceC734580Skv.LIZJ();
                } else {
                    c1fgxLIZJ = null;
                }
                InterfaceC734580Skv interfaceC734580Skv2 = viewOnClickListenerC1882710yz4.a.k;
                if (interfaceC734580Skv2 != null && (c1fgxLIZJ2 = interfaceC734580Skv2.LIZJ()) != null && (readTextList = c1fgxLIZJ2.getReadTextList()) != null) {
                    strLJIIZILJ = C744300T1l.LJIIZILJ(readTextList);
                } else {
                    strLJIIZILJ = null;
                }
                if (z) {
                    i2 = 2;
                }
                readTextEffectScene2.LLLLLLLLLL(c1fgxLIZJ, strLJIIZILJ, null, i2, null, null, null);
                viewOnClickListenerC1882710yz4.a.LLLLLL();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1882710yz4.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.ReadTextEffectScene$createReadTextLoadingDialogIfNeed$1$1", "com_ss_android_ugc_gamora_editor_sticker_read_ReadTextEffectScene$createReadTextLoadingDialogIfNeed$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityRequireActivity, 1224, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        readTextEffectScene.S = interfaceC679930QeyLIZ;
        Intrinsics.checkNotNull(interfaceC679930QeyLIZ);
        return interfaceC679930QeyLIZ;
    }

    public final void Rf(boolean z, InterfaceC734580Skv sticker, String text) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        LinearLayout linearLayout;
        CheckableImageView checkableImageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        BaseSticker baseSticker;
        BaseSticker baseSticker2;
        BaseSticker baseSticker3;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(text, "text");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        LLLLZIL(sticker);
        this.f13875m = text;
        this.o = System.currentTimeMillis();
        this.p = true;
        if (this.G == null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.G = (ReadTextViewModel) C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(ReadTextViewModel.class);
        }
        this.x1.clear();
        CompositeDisposable compositeDisposable = this.x1;
        ReadTextViewModel readTextViewModel = this.G;
        Intrinsics.checkNotNull(readTextViewModel);
        ReadTextEffectScene$initObserver$1 readTextEffectScene$initObserver$1 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ReadTextState) obj).getSubmitSpeaker();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setForce(true);
        subscriptionConfig.setSkipInitial(true);
        compositeDisposable.add(BaseJediView.DefaultImpls.LJ(this, readTextViewModel, readTextEffectScene$initObserver$1, subscriptionConfig, new ALambdaS986S0100000_50(this, 18)));
        boolean zLLLLLILLIL = LLLLLILLIL();
        if (zLLLLLILLIL) {
            if (C724810SOm.LIZ()) {
                Object obj = this.k;
                if ((obj instanceof TextStickerV2) && (baseSticker3 = (BaseSticker) obj) != null) {
                    baseSticker3.G = true;
                    baseSticker3.LLIIJI(false);
                }
                Object obj2 = this.k;
                if ((obj2 instanceof C733600SjL) && (baseSticker2 = (BaseSticker) obj2) != null) {
                    baseSticker2.G = true;
                    baseSticker2.LLIIJI(false);
                }
            } else {
                Object obj3 = this.k;
                if ((obj3 instanceof TextStickerV2) && (baseSticker = (BaseSticker) obj3) != null) {
                    baseSticker.G = true;
                    baseSticker.LLIIJI(false);
                }
            }
        }
        C692300Qyv<Boolean> c692300Qyv = this.c;
        if (c692300Qyv != null) {
            c692300Qyv.LJFF(Boolean.TRUE);
        }
        InterfaceC736130SnQ interfaceC736130SnQBd = this.a.LJIIJJI().Bd();
        if (interfaceC736130SnQBd != null) {
            interfaceC736130SnQBd.LIZ(true);
        }
        this.g = z;
        this.f = true;
        this.a.LJIIJJI().tc(false, false, false);
        if (zLLLLLILLIL) {
            InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = this.a.LJIIIIZZ();
            if (interfaceC738070SqYLJIIIIZZ != null) {
                interfaceC738070SqYLJIIIIZZ.pause();
            }
        } else {
            this.a.getEditor().pause();
        }
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) getParentScene();
        if (abstractC2274651Dts != null) {
            abstractC2274651Dts.show(this);
        }
        FrameLayout frameLayout = this.H;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        if (zLLLLLILLIL != this.y2) {
            this.I = null;
        }
        this.y2 = zLLLLLILLIL;
        if (this.I != null) {
            LLLLIL(this, zLLLLLILLIL);
            initData();
        } else {
            if (zLLLLLILLIL) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
                FrameLayout frameLayout2 = this.H;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    frameLayout2 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d030f, frameLayout2, false);
            } else {
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getActivity());
                FrameLayout frameLayout3 = this.H;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    frameLayout3 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d030e, frameLayout3, false);
            }
            this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            LLLLIL(this, zLLLLLILLIL);
            View view = this.I;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ljm)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.1FGZ
                    {
                        super(0, 3);
                    }

                    @Override // X.AbstractViewOnClickListenerC1395280mIt
                    public final void LIZ(View v) {
                        IEditPageEventsDelegate iEditPageEventsDelegateJy;
                        IEditDataDelegate iEditDataDelegateLIZLLL;
                        String str;
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.f.LLLIIIIL();
                        EditStickerAdaptApi editStickerAdaptApi = this.f.b;
                        if (editStickerAdaptApi != null && (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) != null && (iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) != null) {
                            ReadTextEffectScene readTextEffectScene = this.f;
                            C2237981Cbp c2237981CbpLLLILZ = readTextEffectScene.LLLILZ();
                            C1882720yz5 c1882720yz5 = readTextEffectScene.n;
                            boolean z2 = false;
                            if (c1882720yz5 != null && c1882720yz5.LJ) {
                                z2 = true;
                            }
                            String strLIZ = null;
                            if (c1882720yz5 != null) {
                                str = c1882720yz5.LIZIZ;
                            } else {
                                str = null;
                            }
                            if (c2237981CbpLLLILZ != null) {
                                strLIZ = c2237981CbpLLLILZ.LIZ();
                            }
                            VideoEditPageMobHelper.LJIJI(c2237981CbpLLLILZ, z2, !TextUtils.equals(str, strLIZ), iEditDataDelegateLIZLLL);
                        }
                    }
                });
            }
            View view2 = this.I;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lju)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.1FGb
                    {
                        super(0, 3);
                    }

                    @Override // X.AbstractViewOnClickListenerC1395280mIt
                    public final void LIZ(View v) {
                        IEditPageEventsDelegate iEditPageEventsDelegateJy;
                        IEditDataDelegate iEditDataDelegateLIZLLL;
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.f.LLJJL();
                        EditStickerAdaptApi editStickerAdaptApi = this.f.b;
                        if (editStickerAdaptApi != null && (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) != null && (iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) != null) {
                            C1882720yz5 c1882720yz5 = this.f.n;
                            boolean z2 = false;
                            if (c1882720yz5 != null && c1882720yz5.LJ) {
                                z2 = true;
                            }
                            VideoEditPageMobHelper.LJIILLIIL(z2, iEditDataDelegateLIZLLL);
                        }
                    }
                });
            }
            View view3 = this.I;
            Intrinsics.checkNotNull(view3);
            this.f13871J = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.l7m);
            View view4 = this.I;
            if (view4 != null) {
                this.L = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.c8a);
                DmtStatusView dmtStatusView = this.f13871J;
                if (dmtStatusView != null) {
                    DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
                    builderCreateDefaultBuilder.setColorMode(1);
                    dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                }
                DmtStatusView dmtStatusView2 = this.L;
                if (dmtStatusView2 != null) {
                    DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getActivity());
                    builderCreateDefaultBuilder2.setColorMode(1);
                    dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
                }
                View view5 = this.I;
                Intrinsics.checkNotNull(view5);
                this.g1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.c7v);
                View view6 = this.I;
                Intrinsics.checkNotNull(view6);
                this.K = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.phn);
                View view7 = this.I;
                if (view7 != null) {
                    this.M = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.c8b);
                    View view8 = this.I;
                    if (view8 != null) {
                        linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.fuc);
                    } else {
                        linearLayout = null;
                    }
                    this.R = linearLayout;
                    View view9 = this.I;
                    Intrinsics.checkNotNull(view9);
                    this.P = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.f_8_res_0x7f0a2d07);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(C427150GiE.LIZIZ(getActivity(), 2.0d));
                    gradientDrawable.setColor(654311423);
                    LinearLayout linearLayout2 = this.P;
                    Intrinsics.checkNotNull(linearLayout2);
                    linearLayout2.setBackground(gradientDrawable);
                    LinearLayout linearLayout3 = this.P;
                    if (linearLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS86S0100000_50(this, 2));
                    }
                    View view10 = this.I;
                    Intrinsics.checkNotNull(view10);
                    this.V = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._4zv_res_0x7f0ac8ba);
                    View view11 = this.I;
                    if (view11 != null) {
                        this.W = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._4zx_res_0x7f0ac8bc);
                        View view12 = this.I;
                        if (view12 != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.ibt);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                if (this.T1 && !zLLLLLILLIL) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext().getDrawable(R.drawable.__res_0x7f080581));
                                }
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                            }
                            this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.lkj);
                            } else {
                                checkableImageView = null;
                            }
                            this.x = checkableImageView;
                            View view13 = this.w;
                            if (view13 != null) {
                                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.y_1_res_0x7f0aa49e);
                            } else {
                                textView = null;
                            }
                            this.y = textView;
                            if (EnableVoiceClone.enable()) {
                                View view14 = this.I;
                                if (view14 != null) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.fuz);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                        if (this.T1 && !zLLLLLILLIL) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext().getDrawable(R.drawable.__res_0x7f080581));
                                        }
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                                    }
                                    this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                } else {
                                    "Required value was null.".toString();
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                            }
                            View view15 = this.I;
                            if (view15 != null) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id._4zw_res_0x7f0ac8bb);
                                this.f13873X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                    this.H0 = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id.i60);
                                    View view16 = this.f13873X;
                                    if (view16 != null) {
                                        this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id._0xy_res_0x7f0aaf3c);
                                        View view17 = this.f13873X;
                                        if (view17 != null) {
                                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id.pv4);
                                            this.P0 = textView2;
                                            if (textView2 != null) {
                                                textView2.setText("网络不佳，请点击重试");
                                            }
                                            TextView textView3 = this.P0;
                                            if (textView3 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new DebounceOnClickListener() { // from class: X.1FGO
                                                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                                                    public final void doClick(View view18) {
                                                        if (EnableVoiceClone.enable()) {
                                                            this.a.LLJJJIL();
                                                        }
                                                        ReadTextEffectScene readTextEffectScene = this.a;
                                                        readTextEffectScene.getClass();
                                                        C1FGN c1fgn = new C1FGN(readTextEffectScene);
                                                        readTextEffectScene.LLLJIL().LJII("speaking-voice", null, new C1FGL(readTextEffectScene, SystemClock.elapsedRealtime(), c1fgn));
                                                        this.a.LLJJJ();
                                                    }
                                                });
                                            }
                                            View view18 = this.f13873X;
                                            if (view18 != null) {
                                                this.Z = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id.x_g_res_0x7f0a9eb0);
                                                View view19 = this.f13873X;
                                                if (view19 != null) {
                                                    this.f13874Y = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view19, R.id.c8e);
                                                    FrameLayout frameLayout4 = this.H;
                                                    if (frameLayout4 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                                                        frameLayout4 = null;
                                                    }
                                                    View view20 = this.I;
                                                    Intrinsics.checkNotNull(view20);
                                                    View view21 = this.f13873X;
                                                    if (view21 != null) {
                                                        this.T = new C1FID(frameLayout4, view20, view21);
                                                        View view22 = this.I;
                                                        Intrinsics.checkNotNull(view22);
                                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view22, R.id._40u_res_0x7f0ac8e1);
                                                        this.U = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                                                        if (zLLLLLILLIL) {
                                                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, null);
                                                            View view23 = this.U;
                                                            Intrinsics.checkNotNull(view23);
                                                            view23.setClickable(false);
                                                        } else {
                                                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.1FGe
                                                                {
                                                                    super(0, 3);
                                                                }

                                                                @Override // X.AbstractViewOnClickListenerC1395280mIt
                                                                public final void LIZ(View v) {
                                                                    Intrinsics.checkNotNullParameter(v, "v");
                                                                    this.f.LLLIIIIL();
                                                                }
                                                            });
                                                        }
                                                        View view24 = this.V;
                                                        if (view24 != null) {
                                                            view24.setVisibility(8);
                                                        }
                                                        View view25 = this.W;
                                                        if (view25 != null) {
                                                            view25.setVisibility(8);
                                                        }
                                                        View view26 = this.V;
                                                        if (view26 != null) {
                                                            view26.setVisibility(8);
                                                        }
                                                        View view27 = this.f13873X;
                                                        if (view27 != null) {
                                                            view27.setVisibility(8);
                                                        }
                                                        View view28 = this.I;
                                                        if (view28 != null) {
                                                            this.V0 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view28, R.id._40e_res_0x7f0ac8d1);
                                                            this.b1 = new GridLayoutManager(getActivity(), 4);
                                                            RecyclerView recyclerView = this.V0;
                                                            if (recyclerView != null) {
                                                                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TU
                                                                    public final int a = 4;

                                                                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                                                                    public final void getItemOffsets(Rect outRect, View view29, RecyclerView parent, RecyclerView.State state) {
                                                                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                                                                        Intrinsics.checkNotNullParameter(view29, "view");
                                                                        Intrinsics.checkNotNullParameter(parent, "parent");
                                                                        Intrinsics.checkNotNullParameter(state, "state");
                                                                        int childAdapterPosition = parent.getChildAdapterPosition(view29);
                                                                        outRect.left = DuxUnitExtensionKt.dp2px(12);
                                                                        outRect.right = DuxUnitExtensionKt.dp2px(12);
                                                                        if (childAdapterPosition >= this.a) {
                                                                            outRect.top = DuxUnitExtensionKt.dp2px(24);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                            RecyclerView recyclerView2 = this.V0;
                                                            if (recyclerView2 != null) {
                                                                recyclerView2.setLayoutManager(this.b1);
                                                            }
                                                            View view29 = this.I;
                                                            Intrinsics.checkNotNull(view29);
                                                            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view29, R.id.hji);
                                                            this.Q = relativeLayout;
                                                            Intrinsics.checkNotNull(relativeLayout);
                                                            this.N = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.vgr);
                                                            RelativeLayout relativeLayout2 = this.Q;
                                                            Intrinsics.checkNotNull(relativeLayout2);
                                                            this.f13872O = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout2, R.id.vgs);
                                                            StyleImageView styleImageView = this.N;
                                                            Intrinsics.checkNotNull(styleImageView);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, new ACListenerS40S0100000_2(this, 4432));
                                                            StyleImageView styleImageView2 = this.f13872O;
                                                            Intrinsics.checkNotNull(styleImageView2);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView2, new View.OnClickListener() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$initView$10
                                                                @Override // android.view.View.OnClickListener
                                                                public final void onClick(View view30) {
                                                                    ViewEventTracker.onViewClick(view30);
                                                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                                        LIZ(this, view30);
                                                                    } else {
                                                                        OperateMonitor.onClick(view30, ReadTextEffectScene$initView$10.class.getName());
                                                                        LIZ(this, view30);
                                                                    }
                                                                }

                                                                public static void LIZ(ReadTextEffectScene$initView$10 readTextEffectScene$initView$10, View view30) {
                                                                    String simpleName;
                                                                    readTextEffectScene$initView$10.getClass();
                                                                    C1G59.LJIILIIL(C1776250wDM.LIZIZ, "[ReadText] confirm!");
                                                                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS881S0100000_50(readTextEffectScene$initView$10.a, 415));
                                                                    try {
                                                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                                            String strLIZ = v2.LIZ();
                                                                            StringBuilder sb = new StringBuilder();
                                                                            sb.append(System.currentTimeMillis());
                                                                            sb.append(",2,");
                                                                            sb.append(readTextEffectScene$initView$10.toString());
                                                                            sb.append(',');
                                                                            if (view30 == null) {
                                                                                simpleName = null;
                                                                            } else {
                                                                                simpleName = view30.getClass().getSimpleName();
                                                                            }
                                                                            sb.append(simpleName);
                                                                            sb.append(',');
                                                                            sb.append(strLIZ);
                                                                            C0XNL.LIZJ.LIZ(sb.toString());
                                                                        }
                                                                    } catch (Exception e) {
                                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.ReadTextEffectScene$initView$10", "com_ss_android_ugc_gamora_editor_sticker_read_ReadTextEffectScene$initView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                                    }
                                                                }
                                                            });
                                                            int iUd = this.a.LJIIJJI().Ud();
                                                            int iLIZ = (int) C901003Xh.LIZ(243.0f);
                                                            if (iLIZ > iUd) {
                                                                int i = iLIZ - iUd;
                                                                DmtStatusView dmtStatusView3 = this.f13871J;
                                                                if (dmtStatusView3 != null && (dmtStatusView3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                                                                    ViewGroup.LayoutParams layoutParams = dmtStatusView3.getLayoutParams();
                                                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                                                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin -= i / 2;
                                                                    dmtStatusView3.requestLayout();
                                                                }
                                                                RecyclerView recyclerView3 = this.V0;
                                                                if (recyclerView3 != null && (recyclerView3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                                                                    ViewGroup.LayoutParams layoutParams2 = recyclerView3.getLayoutParams();
                                                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                                                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin -= i / 2;
                                                                    recyclerView3.requestLayout();
                                                                }
                                                                RelativeLayout relativeLayout3 = this.Q;
                                                                if (relativeLayout3 != null && (relativeLayout3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                                                                    ViewGroup.LayoutParams layoutParams3 = relativeLayout3.getLayoutParams();
                                                                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                                                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin -= i / 2;
                                                                    relativeLayout3.requestLayout();
                                                                }
                                                            }
                                                            initData();
                                                        } else {
                                                            "Required value was null.".toString();
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                    } else {
                                                        "Required value was null.".toString();
                                                        throw new IllegalArgumentException("Required value was null.");
                                                    }
                                                } else {
                                                    "Required value was null.".toString();
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                            } else {
                                                "Required value was null.".toString();
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                        } else {
                                            "Required value was null.".toString();
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                    } else {
                                        "Required value was null.".toString();
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                } else {
                                    "Required value was null.".toString();
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                            } else {
                                "Required value was null.".toString();
                                throw new IllegalArgumentException("Required value was null.");
                            }
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        this.a.LIZIZ().LJJLIL(this.x2);
        C1FID c1fid = this.T;
        if (c1fid != null) {
            c1fid.startTransition(new C696830REw() { // from class: X.1FGc
                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    View view30 = this.LIZ.I;
                    if (view30 != null) {
                        view30.setVisibility(0);
                    }
                    RelativeLayout relativeLayout4 = this.LIZ.Q;
                    if (relativeLayout4 != null) {
                        relativeLayout4.setVisibility(4);
                    }
                    LinearLayout linearLayout4 = this.LIZ.P;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                }

                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void onShowEnd() {
                    ReadTextEffectScene readTextEffectScene = this.LIZ;
                    long j = jElapsedRealtime;
                    readTextEffectScene.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_read_text_panel_enter", new ALambdaS11S0100200_50(SystemClock.elapsedRealtime(), j, readTextEffectScene, 1));
                    readTextEffectScene.j = false;
                }
            });
        }
        if (!zLLLLLILLIL) {
            if (this.T1) {
                int iLIZLLL = this.b2.LIZLLL() + this.p2;
                if (iLIZLLL > this.g2) {
                    LinearLayout linearLayout4 = this.R;
                    if (linearLayout4 != null) {
                        ViewGroup.LayoutParams layoutParams4 = linearLayout4.getLayoutParams();
                        layoutParams4.height = iLIZLLL;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, layoutParams4);
                    }
                    View view30 = this.f13873X;
                    if (view30 != null) {
                        ViewGroup.LayoutParams layoutParams5 = view30.getLayoutParams();
                        layoutParams5.height = iLIZLLL + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view30, layoutParams5);
                        return;
                    }
                    return;
                }
                return;
            }
            LinearLayout linearLayout5 = this.R;
            if (linearLayout5 != null) {
                ViewGroup.LayoutParams layoutParams6 = linearLayout5.getLayoutParams();
                layoutParams6.height = this.g2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, layoutParams6);
            }
            View view31 = this.f13873X;
            if (view31 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams7 = view31.getLayoutParams();
            layoutParams7.height = this.g2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view31, layoutParams7);
        }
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
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    public final void LLLLLZIL(String str, boolean z, boolean z2, List list) {
        if (!this.p) {
            return;
        }
        this.F = false;
        C1395270mIs.LIZJ(0L, new ALambdaS4S1220000_50(z2, (boolean) this, (ReadTextEffectScene) list, (List<? extends EffectCategoryResponse>) z, (boolean) str, (String) 1));
        C1395270mIs.LIZJ(0L, new ALambdaS881S0100000_50(this, 417));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    public final void LLJJIJIIJIL(InterfaceC734580Skv interfaceC734580Skv, final boolean z, boolean z2, final InterfaceC2308151FGg interfaceC2308151FGg) {
        String strLJIIZILJ = C744300T1l.LJIIZILJ(interfaceC734580Skv.LIZJ().getReadTextList());
        String speakerID = interfaceC734580Skv.LIZJ().getSpeakerID();
        String str = "";
        if (speakerID == null) {
            speakerID = "";
        }
        String voiceEffectId = interfaceC734580Skv.LIZJ().getVoiceEffectId();
        if (voiceEffectId != null) {
            str = voiceEffectId;
        }
        LLLII(strLJIIZILJ, speakerID, str, this.a.LIZLLL().getShortVideoContext().getEditContextModel().getCreationId(), null, z2, new AbstractC1882690yz2() { // from class: X.1FGa
            @Override // X.AbstractC1882690yz2, X.InterfaceC1101350eeo
            public final void onCancel(int i) {
                InterfaceC679930Qey interfaceC679930Qey = this.LIZ.S;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                this.LIZ.LLLLLL();
                InterfaceC2308151FGg interfaceC2308151FGg2 = interfaceC2308151FGg;
                if (interfaceC2308151FGg2 != null) {
                    interfaceC2308151FGg2.onCancel();
                }
            }

            @Override // X.AbstractC1882690yz2, X.InterfaceC1101350eeo
            public final void LIZ(int i, int i2, String msg, String str2) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                InterfaceC679930Qey interfaceC679930Qey = this.LIZ.S;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                this.LIZ.LLLLLL();
                InterfaceC2308151FGg interfaceC2308151FGg2 = interfaceC2308151FGg;
                if (interfaceC2308151FGg2 != null) {
                    interfaceC2308151FGg2.onFail();
                }
            }

            @Override // X.AbstractC1882690yz2, X.InterfaceC1101350eeo
            public final void LIZIZ(int i, String outFile, String speakerId, String str2, boolean z3) {
                Intrinsics.checkNotNullParameter(outFile, "outFile");
                Intrinsics.checkNotNullParameter(speakerId, "speakerId");
                super.LIZIZ(i, outFile, speakerId, str2, z3);
                InterfaceC679930Qey interfaceC679930Qey = this.LIZ.S;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                this.LIZ.LLLLLL();
                InterfaceC2308151FGg interfaceC2308151FGg2 = interfaceC2308151FGg;
                if (interfaceC2308151FGg2 != null) {
                    interfaceC2308151FGg2.onSuccess();
                }
                if (z) {
                    this.LIZ.a.getEditor().LIZ(100);
                }
            }
        }, null);
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$mOnKeyDownListener$1] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.1FGR] */
    public ReadTextEffectScene(IEditPageEventsDelegate eventsDelegate, EditStickerAdaptApi editStickerAdaptApi, C692300Qyv<Boolean> c692300Qyv, C1FGI c1fgi) {
        Intrinsics.checkNotNullParameter(eventsDelegate, "eventsDelegate");
        this.a = eventsDelegate;
        this.b = editStickerAdaptApi;
        this.c = c692300Qyv;
        this.d = c1fgi;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1025));
        this.j = true;
        this.p = true;
        this.q = new RenamedArrayMap<>(20);
        this.f13876t = new HashSet<>();
        this.A = new C738060SqX();
        this.B = "first_landing";
        this.C = "";
        new ConcurrentHashMap();
        this.F = true;
        this.u1 = new ArrayList();
        this.v1 = LazyKt__LazyKt.lazyOf(new ReadTextApi());
        this.x1 = new CompositeDisposable();
        this.L1 = new C1234610i7k();
        this.b2 = new C738060SqX();
        this.g2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 287, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.p2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 98, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.u2 = -1;
        this.v2 = -1;
        this.x2 = new C0GR3() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$mOnKeyDownListener$1
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    ReadTextEffectScene readTextEffectScene = this.a;
                    if (readTextEffectScene.f) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS881S0100000_50(readTextEffectScene, 416));
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.G2 = new C1FGD() { // from class: X.1FGR
            @Override // X.C1FGD
            public final boolean LIZIZ() {
                return this.LIZ.LLLLLILLIL();
            }

            @Override // X.C1FGD
            public final boolean LIZ() {
                C1882720yz5 c1882720yz5 = this.LIZ.n;
                if (c1882720yz5 == null || !c1882720yz5.LJ) {
                    return false;
                }
                return true;
            }
        };
        this.P2 = new LinkedHashMap();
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

    public final void ef0(InterfaceC734580Skv interfaceC734580Skv, boolean z, boolean z2, boolean z3, InterfaceC2308151FGg interfaceC2308151FGg) {
        if (interfaceC734580Skv == null) {
            return;
        }
        if (!interfaceC734580Skv.LIZJ().getHasReadTextAudio()) {
            if (interfaceC2308151FGg != null) {
                interfaceC2308151FGg.onFail();
                return;
            }
            return;
        }
        LLLLZI(interfaceC734580Skv);
        if (!this.f && z) {
            this.S = LLLFF(this, z3, 1);
        }
        this.p = false;
        this.a.getEditor().pause();
        LLJJIJIIJIL(interfaceC734580Skv, z2, z3, interfaceC2308151FGg);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLLLL(X.C1FGX r28, java.lang.String r29, java.lang.String r30, int r31, java.lang.String r32, java.util.List<java.lang.String> r33, java.lang.Boolean r34) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene.LLLLLLLLLL(X.1FGX, java.lang.String, java.lang.String, int, java.lang.String, java.util.List, java.lang.Boolean):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }

    public final void LLLII(final String str, String str2, final String str3, String str4, final Boolean bool, final boolean z, final AbstractC1882690yz2 abstractC1882690yz2, Function0<Unit> function0) throws IllegalStateException, JSONException {
        boolean z2;
        int iLLLJL;
        boolean z3;
        int iLLLJL2;
        int iLLLJL3;
        int iLLLJL4;
        final String str5 = str2;
        final C1882720yz5 c1882720yz5 = new C1882720yz5(str, str5, str3, LLLIILIL(str3));
        if (!this.f13876t.contains(c1882720yz5)) {
            this.f13876t.add(c1882720yz5);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final long j = this.o;
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ReadText] fetchAudioTrack: ");
            sb.append(str);
            sb.append(", ");
            sb.append(str5);
            sb.append(", ");
            sb.append(str3);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
            ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchAudioTrack: begin,");
            sb2.append(str5);
            ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb2));
            final Function2<Boolean, Integer, Unit> function2 = new Function2<Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene$downloadAudio$changeSelected$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2, Integer num) {
                    String strLJIIZILJ;
                    String str6;
                    String str7;
                    C1FGX c1fgxLIZJ;
                    List<String> readTextList;
                    String voiceEffectId;
                    List<String> ttsChallenges;
                    String str8;
                    C1FGX c1fgxLIZJ2;
                    C1FGX c1fgxLIZJ3;
                    boolean zBooleanValue = bool2.booleanValue();
                    int iIntValue = num.intValue();
                    this.this$0.f13876t.remove(c1882720yz5);
                    this.this$0.getClass();
                    C1FGX c1fgxLIZJ4 = null;
                    if (ABManager.getInstance().getBooleanValue(true, "AWETtsChallengeHashtag", 31744, false)) {
                        ReadTextEffectScene readTextEffectScene = this.this$0;
                        InterfaceC734580Skv interfaceC734580Skv = readTextEffectScene.k;
                        if (interfaceC734580Skv != null && (c1fgxLIZJ3 = interfaceC734580Skv.LIZJ()) != null) {
                            voiceEffectId = c1fgxLIZJ3.getVoiceEffectId();
                        } else {
                            voiceEffectId = null;
                        }
                        InterfaceC734580Skv interfaceC734580Skv2 = this.this$0.k;
                        if (interfaceC734580Skv2 != null && (c1fgxLIZJ2 = interfaceC734580Skv2.LIZJ()) != null) {
                            ttsChallenges = c1fgxLIZJ2.getTtsChallenges();
                        } else {
                            ttsChallenges = null;
                        }
                        readTextEffectScene.LLLZ(voiceEffectId, ttsChallenges);
                        ReadTextEffectScene readTextEffectScene2 = this.this$0;
                        if (readTextEffectScene2.LLJLLIL() && (str8 = (String) CollectionsKt___CollectionsKt.getOrNull(readTextEffectScene2.u1, 0)) != null) {
                            readTextEffectScene2.LLJJIJIL(str8);
                        }
                    }
                    String str9 = str;
                    InterfaceC734580Skv interfaceC734580Skv3 = this.this$0.k;
                    if (interfaceC734580Skv3 != null && (c1fgxLIZJ = interfaceC734580Skv3.LIZJ()) != null && (readTextList = c1fgxLIZJ.getReadTextList()) != null) {
                        strLJIIZILJ = C744300T1l.LJIIZILJ(readTextList);
                    } else {
                        strLJIIZILJ = null;
                    }
                    if (Intrinsics.areEqual(str9, strLJIIZILJ) && zBooleanValue) {
                        ReadTextEffectScene readTextEffectScene3 = this.this$0;
                        if (readTextEffectScene3.o == j) {
                            InterfaceC734580Skv interfaceC734580Skv4 = readTextEffectScene3.k;
                            if (interfaceC734580Skv4 != null) {
                                c1fgxLIZJ4 = interfaceC734580Skv4.LIZJ();
                            }
                            String str10 = str;
                            String str11 = str5;
                            String str12 = str3;
                            readTextEffectScene3.LLLLLLLLLL(c1fgxLIZJ4, str10, str11, iIntValue, str12, this.this$0.LLLIILIL(str12), bool);
                        }
                    }
                    this.this$0.getClass();
                    if (ABManager.getInstance().getBooleanValue(true, "AWETtsChallengeHashtag", 31744, false) && (str7 = str3) != null) {
                        ((ArrayList) this.this$0.u1).add(str7);
                    }
                    if (this.this$0.LLJLLIL() && (str6 = str3) != null) {
                        this.this$0.LLJJIJIL(str6);
                    }
                    return Unit.INSTANCE;
                }
            };
            LLLLLLZZ(this);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ReadText] cache model:");
            sb3.append(this.q.get(c1882720yz5));
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb3));
            String str6 = this.q.get(c1882720yz5);
            if (str6 != null && str6.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                C1G59.LJIILIIL(c1776250wDM, "[ReadText] fetchAudioTrack: cache hit!");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("fetchAudioTrack: cache hit ");
                sb4.append(str5);
                sb4.append(" model:");
                sb4.append(c1882720yz5);
                sb4.append(" path:");
                sb4.append(this.q.get(c1882720yz5));
                ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb4));
                LLJLIL(1, str5);
                if (this.H2 == 3) {
                    Lazy<TTSStreamService> lazy = TTSStreamService.LIZIZ;
                    ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).LJII();
                }
                Boolean bool2 = Boolean.TRUE;
                if (!z) {
                    iLLLJL4 = 0;
                } else {
                    iLLLJL4 = LLLJL();
                }
                function2.invoke(bool2, Integer.valueOf(iLLLJL4));
                if (abstractC1882690yz2 != null) {
                    String str7 = this.q.get(c1882720yz5);
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    abstractC1882690yz2.LIZIZ(0, str7, str5, null, true);
                    return;
                }
                return;
            }
            if (str5 != null && str5.length() != 0 && str.length() != 0 && str4 != null) {
                if (!C1894240zHf.LIZIZ(str)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("fetchAudioTrack: checkText failed ");
                    sb5.append(str5);
                    ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb5));
                    CreativeStyleToastFactory.LIZJ(getActivity(), getString(R.string.__res_0x7f1120fa));
                    LLJLIL(1, str5);
                    Boolean bool3 = Boolean.FALSE;
                    if (!z) {
                        iLLLJL3 = 0;
                    } else {
                        iLLLJL3 = LLLJL();
                    }
                    function2.invoke(bool3, Integer.valueOf(iLLLJL3));
                    if (abstractC1882690yz2 != null) {
                        String string = getString(R.string.__res_0x7f1120fa);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        abstractC1882690yz2.LIZ(0, -1, string, null);
                        return;
                    }
                    return;
                }
                if (!NetworkUtils.isNetworkAvailable(requireSceneContext())) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("fetchAudioTrack: network error ");
                    sb6.append(str5);
                    ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb6));
                    CreativeStyleToastFactory.LIZJ(getActivity(), getString(R.string.__res_0x7f1120f5));
                    LLJLIL(3, str5);
                    Boolean bool4 = Boolean.FALSE;
                    if (!z) {
                        iLLLJL2 = 0;
                    } else {
                        iLLLJL2 = LLLJL();
                    }
                    function2.invoke(bool4, Integer.valueOf(iLLLJL2));
                    if (abstractC1882690yz2 != null) {
                        abstractC1882690yz2.LIZ(0, -1, "network error", null);
                        return;
                    }
                    return;
                }
                int i = 2;
                LLJLIL(2, str5);
                int iLLLJL5 = LLLJL();
                this.H2 = iLLLJL5;
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                C1234610i7k c1234610i7k = this.L1;
                c1234610i7k.getClass();
                c1234610i7k.LIZ = new JSONObject();
                c1234610i7k.LIZJ("speaker_id", str5);
                c1234610i7k.LIZ(str.length(), "content_sum");
                if (iLLLJL5 == 3) {
                    i = 1;
                }
                c1234610i7k.LIZ(i, "action");
                c1234610i7k.LIZ(0, "is_stream");
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("fetchAudioTrack: fetchTTS,");
                sb7.append(str5);
                ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb7));
                InterfaceC1882700yz3 interfaceC1882700yz3LIZ = C1882620yyv.LIZ(0);
                if (iLLLJL5 == 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                interfaceC1882700yz3LIZ.LIZIZ(str, str5, null, str4, z3, new InterfaceC1101350eeo() { // from class: X.0yz1
                    @Override // X.InterfaceC1101350eeo
                    public final void LIZLLL(int i2) throws JSONException {
                        this.LIZ.L1.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis2, "connect_suc_duration");
                    }

                    @Override // X.InterfaceC1101350eeo
                    public final void onCancel(int i2) {
                        ToolsLogBusiness.StreamTTS streamTTS2 = ToolsLogBusiness.StreamTTS.INSTANCE;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("fetchAudioTrack: onCancel ");
                        sb8.append(str5);
                        ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb8));
                        this.LIZ.f13876t.remove(c1882720yz5);
                    }

                    @Override // X.InterfaceC1101350eeo
                    public final void LIZJ(int i2) throws IllegalStateException, JSONException {
                        ToolsLogBusiness.StreamTTS streamTTS2 = ToolsLogBusiness.StreamTTS.INSTANCE;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("fetchAudioTrack: onFirstAudioReceived ");
                        sb8.append(i2);
                        ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb8));
                        if (i2 == 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("fetchAudioTrack: onFirstAudioReceived ");
                            sb9.append(i2);
                            sb9.append(" stopPlay");
                            ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb9));
                            this.LIZ.LLLLZLLIL();
                        } else if (!C1882620yyv.LIZ(1).LIZ()) {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("fetchAudioTrack: onFirstAudioReceived ");
                            sb10.append(i2);
                            sb10.append(" stopReading");
                            ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb10));
                            Lazy<TTSStreamService> lazy2 = TTSStreamService.LIZIZ;
                            ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).LJII();
                        }
                        this.LIZ.L1.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis2, "first_frame_duration");
                    }

                    @Override // X.InterfaceC1101350eeo
                    public final void LJ(int i2, String result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        ReadTextEffectScene readTextEffectScene = this.LIZ;
                        try {
                            int iOptInt = new JSONObject(result).optInt("underrun_count");
                            C1234610i7k c1234610i7k2 = readTextEffectScene.L1;
                            c1234610i7k2.LIZ(iOptInt, "caton_time");
                            Result.m1866constructorimpl(c1234610i7k2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.rea4.ReadTextEffectScene$downloadAudio$1", "onGetMetrics", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }

                    @Override // X.InterfaceC1101350eeo
                    public final void LIZ(int i2, int i3, String msg, String str8) throws JSONException {
                        String string2;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ToolsLogBusiness.StreamTTS streamTTS2 = ToolsLogBusiness.StreamTTS.INSTANCE;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("fetchAudioTrack: onFailure ");
                        sb8.append(str5);
                        sb8.append(" msg = ");
                        sb8.append(msg);
                        ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb8));
                        boolean z4 = false;
                        if (msg.length() != 0 && !Intrinsics.areEqual(msg, "success")) {
                            string2 = msg;
                        } else {
                            string2 = this.LIZ.getString(R.string.__res_0x7f1120fd);
                        }
                        Intrinsics.checkNotNull(string2);
                        this.LIZ.LLJLIL(3, str5);
                        Context sceneContext = this.LIZ.getSceneContext();
                        if (sceneContext != null) {
                            CreativeStyleToastFactory.LIZJ(sceneContext, string2);
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        long j2 = jCurrentTimeMillis;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", i3);
                            jSONObject.put("duration", jCurrentTimeMillis3 - j2);
                            TerminalMonitor.monitorDuration("edit_text_read_request", new JSONObject().put("duration", 0), jSONObject);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.rea4.ReadTextEffectScene$downloadAudio$1", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        Function2<Boolean, Integer, Unit> function22 = function2;
                        if (i3 == 0) {
                            z4 = true;
                        }
                        function22.invoke(Boolean.valueOf(z4), Integer.valueOf(this.LIZ.LLLJL()));
                        AbstractC1882690yz2 abstractC1882690yz22 = abstractC1882690yz2;
                        if (abstractC1882690yz22 != null) {
                            abstractC1882690yz22.LIZ(i2, i3, msg, null);
                        }
                        C1234610i7k c1234610i7k2 = this.LIZ.L1;
                        c1234610i7k2.LIZ(1, "save_file_suc");
                        c1234610i7k2.LIZ(i3, "error_code");
                        c1234610i7k2.LIZJ("error_msg", msg);
                        c1234610i7k2.LIZJ("task_id", str8);
                        CreativeMonitorExperiment.LJI("tts_action", "", new TTSApplyMetrics$post$1(c1234610i7k2));
                    }

                    @Override // X.InterfaceC1101350eeo
                    public final void LIZIZ(int i2, String outFile, String speakerId, String str8, boolean z4) throws JSONException {
                        C1882720yz5 next;
                        int i3;
                        Intrinsics.checkNotNullParameter(outFile, "outFile");
                        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
                        Iterator<C1882720yz5> it = this.LIZ.f13876t.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(next.LIZIZ, speakerId)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ToolsLogBusiness.StreamTTS streamTTS2 = ToolsLogBusiness.StreamTTS.INSTANCE;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("fetchAudioTrack: onSuccess ");
                        sb8.append(str5);
                        sb8.append(" speakerId:");
                        sb8.append(speakerId);
                        sb8.append(" mDownloadingSet:");
                        sb8.append(this.LIZ.f13876t.size());
                        sb8.append(" findModel:");
                        sb8.append(next);
                        sb8.append("  outFile:");
                        sb8.append(outFile);
                        ToolsLogUtil.d(streamTTS2, StringBuilderCache.release(sb8));
                        int iLLLJL6 = 0;
                        if (next == null) {
                            this.LIZ.LLJLIL(0, speakerId);
                            return;
                        }
                        String strLLLLLZ = this.LIZ.LLLLLZ(c1882720yz5, outFile);
                        C1234610i7k c1234610i7k2 = this.LIZ.L1;
                        if (strLLLLLZ.length() > 0) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        c1234610i7k2.LIZ(i3 ^ 1, "save_file_suc");
                        c1234610i7k2.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis2, "total_duration");
                        c1234610i7k2.LIZ(0, "error_code");
                        c1234610i7k2.LIZJ("task_id", str8);
                        CreativeMonitorExperiment.LJI("tts_action", "", new TTSApplyMetrics$post$1(c1234610i7k2));
                        this.LIZ.LLJLIL(1, str5);
                        Function2<Boolean, Integer, Unit> function22 = function2;
                        Boolean bool5 = Boolean.TRUE;
                        if (z) {
                            iLLLJL6 = this.LIZ.LLLJL();
                        }
                        function22.invoke(bool5, Integer.valueOf(iLLLJL6));
                        AbstractC1882690yz2 abstractC1882690yz22 = abstractC1882690yz2;
                        if (abstractC1882690yz22 != null) {
                            abstractC1882690yz22.LIZIZ(i2, outFile, speakerId, str8, false);
                        }
                    }
                });
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("fetchAudioTrack: parameter error ");
            sb8.append(str5);
            ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb8));
            LLLLZLLIL();
            LLJLIL(1, str5);
            Boolean bool5 = Boolean.TRUE;
            if (!z) {
                iLLLJL = 0;
            } else {
                iLLLJL = LLLJL();
            }
            function2.invoke(bool5, Integer.valueOf(iLLLJL));
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (abstractC1882690yz2 != null) {
            abstractC1882690yz2.onCancel(0);
        }
    }
}
