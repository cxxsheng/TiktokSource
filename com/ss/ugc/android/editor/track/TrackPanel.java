package com.ss.ugc.android.editor.track;

import X.C0LVP;
import X.C0SNC;
import X.C0SO6;
import X.C0SQD;
import X.C0SQE;
import X.C0SS8;
import X.C0SS9;
import X.C0SSA;
import X.C0SSB;
import X.C0SSE;
import X.C0SSQ;
import X.C0SST;
import X.C0SSX;
import X.C0STD;
import X.C0SW1;
import X.C0SYK;
import X.C0XNL;
import X.C1235704lk;
import X.C2312451FWu;
import X.C501510Jes;
import X.C548350LVu;
import X.C709920RmF;
import X.C712210Rpw;
import X.C719500S4b;
import X.C721270SAw;
import X.C721520SBv;
import X.C722920SHf;
import X.C724450SNc;
import X.C726000STb;
import X.C726010STc;
import X.InterfaceC2312461FWv;
import X.InterfaceC725790SSg;
import X.InterfaceC725820SSj;
import X.InterfaceC727780SZx;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS54S0100000_17;
import Y.AComparatorS70S0000000_17;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.EditScroller;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import com.ss.ugc.android.editor.track.widget.ScrollState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS13S0220000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS2S0320000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public class TrackPanel extends FrameLayout implements C0SSE, CoroutineScope {
    public boolean A;
    public boolean B;
    public Function1<? super Integer, Unit> C;
    public final CoroutineContext D;
    public Function3<? super ScrollState, ? super Integer, ? super Integer, Unit> E;
    public Function0<Boolean> F;
    public boolean G;
    public final C0SS8 H;
    public C0STD I;

    /* renamed from: J, reason: collision with root package name */
    public final C0SQE f14144J;
    public final Lazy K;
    public final Lazy L;
    public boolean M;
    public Map<Integer, View> a;
    public boolean b;
    public final String c;
    public NLEModel d;
    public long e;
    public long f;
    public NLETrack g;
    public C0SQD h;
    public C0SSX i;
    public final TrackState j;
    public double k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f14145m;
    public final ArrayList<C0SS9> n;
    public final ArrayList<C0SS9> o;
    public final ArrayList<C0SS9> p;
    public final ArrayList<C0SS9> q;
    public final ArrayList<C0SS9> r;
    public final ArrayList<C0SS9> s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<C0SS9> f14146t;
    public final ArrayList<C0SS9> u;
    public boolean v;
    public NLETrackSlot w;
    public VideoTrackHolder x;
    public boolean y;
    public boolean z;

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getAdjustTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getAudioTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getCurrentUIState$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getFilterTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getStickerTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getSubTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getTextTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getTrackList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public static /* synthetic */ void getVideoEffectList$annotations() {
    }

    @Deprecated(message = "高编一期全量后可删")
    public void LJJIII(TrackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d3777;
    }

    public final void setRecording(boolean z) {
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.D;
    }

    public final NLETrackSlot getCurrentSelectSlot() {
        return this.w;
    }

    public TrackItemDisplayStyle getCurrentTrackItemDisplayStyle() {
        return TrackItemDisplayStyle.DURATION_DEPENDENT_WIDTH;
    }

    public final boolean getEnableAutoUnselectCurrentSubTrack() {
        return this.A;
    }

    public final boolean getEnableMainTrackAutoSelectNext() {
        return this.y;
    }

    public final boolean getEnableSubTrackAutoSelectNext() {
        return this.z;
    }

    public final InterfaceC725820SSj getGroupActionListener() {
        return this.f14144J;
    }

    public final C0STD getMultiTrackLayoutListener() {
        return this.I;
    }

    public final NLETrack getNleMainTrack() {
        return this.g;
    }

    public final NLEModel getNleModel() {
        return this.d;
    }

    public final Function1<Integer, Unit> getOnFingerScrollStopAccessibility() {
        return this.C;
    }

    public final Function3<ScrollState, Integer, Integer, Unit> getScrollStateListener() {
        return this.E;
    }

    public final long getTimestamp() {
        return this.f;
    }

    public final C0SQD getTrackPanelActionListener() {
        return this.h;
    }

    public final VideoTrackHolder getVideoTrackHolder() {
        return this.x;
    }

    public final boolean get_isActive() {
        return this.b;
    }

    private final C0SSB getTrackGroupCallback() {
        return (C0SSB) this.K.getValue();
    }

    private final VideoFrameCache getVideoFrameCache() {
        return (VideoFrameCache) this.L.getValue();
    }

    public final Function1<NLETrackSlot, Unit> getOnAudioCollectionTrackClick() {
        return ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getOnAudioCollectionTrackClick();
    }

    public final Function0<Unit> getOnAudioSlotDragBegin() {
        return ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getOnAudioSlotDragBegin();
    }

    public final Function0<Unit> getOnAudioSlotDragEnd() {
        return ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getOnAudioSlotDragEnd();
    }

    public final Function1<View, Unit> getOnClickNullAudioTrack() {
        return ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getOnClickNullAudioTrack();
    }

    public final C0SSX getSubTrackAdapter() {
        C0SSX c0ssx = this.i;
        if (c0ssx != null) {
            return c0ssx;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subTrackAdapter");
        return null;
    }

    public void LJIJI() {
        setSubTrackAdapter(LJIIL());
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setTrackGroupActionListener(this.f14144J);
    }

    public final void LJIJJLI() {
        VideoFrameCache videoFrameCache = getVideoFrameCache();
        videoFrameCache.LIZJ();
        JobKt__JobKt.cancel$default(videoFrameCache.c, (CancellationException) null, 1, (Object) null);
        this.h = null;
    }

    public void LJFF() {
        VideoTrackHolder videoTrackHolder = this.x;
        if (videoTrackHolder != null) {
            videoTrackHolder.LIZJ(false);
        }
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getClipHelper().LJIIIIZZ(false);
        setCurrentSelectSlotValue(null);
        C0SQD c0sqd = this.h;
        if (c0sqd != null) {
            c0sqd.LJJLIIIJJI(null, null, false);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0SSO] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0SSM] */
    public C0SSX LJIIL() {
        ?? r6 = new InterfaceC725790SSg() { // from class: X.0SSO
            @Override // X.InterfaceC725790SSg
            public final void pause() {
            }
        };
        ?? r7 = new C0SSQ() { // from class: X.0SSM
        };
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return new C0SST((AppCompatActivity) context, this, (TrackGroup) LJI(R.id.zb__res_0x7f0aa571), (C0SSA) LJI(R.id.wyt), r6, r7);
    }

    public final void LJIJ() {
        LJI(R.id.gi3).setVisibility(4);
        LJI(R.id.k34).setVisibility(8);
        LJI(R.id.npr).setAlpha(1.0f);
    }

    public final void LJJIFFI() {
        LJI(R.id.gi3).setVisibility(0);
        LJI(R.id.k34).setVisibility(0);
        LJI(R.id.npr).setAlpha(0.8f);
    }

    public final void LJJIIJ() {
        MultiTrackLayout multiTrackLayout = (MultiTrackLayout) LJI(R.id.rnb);
        if (multiTrackLayout.LIZIZ(multiTrackLayout.k)) {
            ImageView transition = ((ItemTrackLayout) ((ArrayList) multiTrackLayout.a).get(multiTrackLayout.k)).getTransition();
            if (transition != null) {
                transition.setSelected(false);
            }
        }
        multiTrackLayout.k = -1;
    }

    @Deprecated(message = "高编一期全量后可删")
    public final void LJIIIIZZ() {
        if (!this.n.isEmpty() && !this.f14146t.isEmpty()) {
            int i = ((C0SS9) CollectionsKt___CollectionsKt.last((List) this.n)).LIZ + 1;
            ArrayList<C0SS9> arrayList = this.f14146t;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<C0SS9> it = arrayList.iterator();
            while (it.hasNext()) {
                C0SS9 next = it.next();
                arrayList2.add(new C0SS9(next.LIZ + i, next.LIZIZ, next.LIZJ));
            }
            this.f14146t.clear();
            this.f14146t.addAll(arrayList2);
        }
    }

    public final void LJJIIZ() throws Resources.NotFoundException {
        String extra;
        String str;
        int i;
        NLETrack nLETrack = this.g;
        if (nLETrack != null) {
            extra = nLETrack.getExtra("is_maintrack_mute");
        } else {
            extra = null;
        }
        this.M = Boolean.parseBoolean(extra);
        TextView textView = (TextView) LJI(R.id._1j1_res_0x7f0ab351);
        if (this.M) {
            str = "原声关";
        } else {
            str = "原声开";
        }
        textView.setText(str);
        Resources resources = getResources();
        if (this.M) {
            i = this.f14145m;
        } else {
            i = this.l;
        }
        ((TextView) LJI(R.id._1j1_res_0x7f0ab351)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, resources.getDrawable(i), (Drawable) null, (Drawable) null);
        C0SQD c0sqd = this.h;
        if (c0sqd != null) {
            c0sqd.LJJL(this.M, false);
        }
    }

    public C0SNC getCurrentSlotInfo() {
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLETrack nLETrack = this.g;
        int i = -1;
        NLETrackSlot nLETrackSlot = null;
        if (nLETrack != null && (arrayListLJJLIIJ = nLETrack.LJJLIIJ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot2 = next;
                long j = 1000;
                long jLJIIJJI = nLETrackSlot2.LJIIJJI() / j;
                long jLIZLLL = nLETrackSlot2.LIZLLL() / j;
                long j2 = this.f;
                if (jLJIIJJI <= j2 && j2 < jLIZLLL) {
                    i = i2;
                    nLETrackSlot = nLETrackSlot2;
                }
                i2 = i3;
            }
        }
        return new C0SNC(this.f * 1000, nLETrackSlot, i);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Function1<? super Integer, Unit> function1;
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        C726000STb.LIZ = 1000;
        ((C0SSA) LJI(R.id.wyt)).setTimelineScale(C726000STb.LIZIZ());
        ((C0SSA) LJI(R.id.wyt)).setSacleGestureDetector(new C2312451FWu(this.H));
        this.x = new VideoTrackHolder(this, (MultiTrackLayout) LJI(R.id.rnb));
        HashMap<String, Object> map = C0SO6.LIZ;
        SettingsKey settingsKey = SettingsKey.ENABLE_ACCESSIBILITY;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) C0SO6.LIZ(settingsKey, bool)).booleanValue()) {
            LJI(R.id._034_res_0x7f0ab034).setFocusable(false);
            LJI(R.id.wyt).setFocusable(false);
        }
        LJIJI();
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setCallback(getTrackGroupCallback());
        C1235704lk.LIZ(1500L, LJI(R.id.mgi), new ALambdaS901S0100000_17(this, 991));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJI(R.id.fb8), new ACListenerS43S0100000_6(this, 619));
        ((C0SSA) LJI(R.id.wyt)).setOnBlankClickListener(new ACListenerS54S0100000_17(this, 78));
        ((EditScroller) LJI(R.id.jjz)).setScrollChangeListener(new ALambdaS954S0100000_17(this, 184));
        ((EditScroller) LJI(R.id.jjz)).setMustUpdateScrollXListener(new ALambdaS901S0100000_17(this, 992));
        final ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 993);
        if (((Boolean) C0SO6.LIZ(settingsKey, bool)).booleanValue() && (function1 = this.C) != null) {
            ((C0SSA) LJI(R.id.wyt)).setFingerStopListener(function1);
        }
        ((C0SSA) LJI(R.id.wyt)).setOnScrollStateChangeListener(new InterfaceC727780SZx() { // from class: X.0SRo
            @Override // X.InterfaceC727780SZx
            public final void LIZ(ScrollState state, int i) {
                VideoTrackHolder videoTrackHolder;
                Function1<Integer, Unit> onFingerScrollStopAccessibility;
                Intrinsics.checkNotNullParameter(state, "state");
                if (state == ScrollState.IDLE) {
                    aLambdaS901S0100000_17.invoke(Integer.valueOf(i));
                    VideoTrackHolder videoTrackHolder2 = this.getVideoTrackHolder();
                    if (videoTrackHolder2 != null) {
                        VideoTrackHolder.LIZLLL(videoTrackHolder2, i, false, true, 2);
                    }
                    HashMap<String, Object> map2 = C0SO6.LIZ;
                    if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue() && (onFingerScrollStopAccessibility = this.getOnFingerScrollStopAccessibility()) != null) {
                        onFingerScrollStopAccessibility.invoke(Integer.valueOf(i));
                    }
                } else if (state == ScrollState.DRAGGING && (videoTrackHolder = this.getVideoTrackHolder()) != null) {
                    VideoTrackHolder.LIZLLL(videoTrackHolder, i, true, false, 4);
                }
                Function3<ScrollState, Integer, Integer, Unit> scrollStateListener = this.getScrollStateListener();
                if (scrollStateListener != null) {
                    scrollStateListener.invoke(state, Integer.valueOf(i), 0);
                }
            }
        });
        View viewLJI = LJI(R.id._1j1_res_0x7f0ab351);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJI, new ACListenerS43S0100000_6(this, 620));
        ViewGroup.LayoutParams layoutParams = viewLJI.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            WindowManager windowManager = (WindowManager) viewLJI.getContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            marginLayoutParams.setMarginStart((displayMetrics.widthPixels / 2) - C719500S4b.LIZ(72));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJI, marginLayoutParams);
        }
        ((MultiTrackLayout) LJI(R.id.rnb)).setMultiTrackListener(this.I);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJI(R.id.k34), new View.OnTouchListener() { // from class: X.0SSH
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        Integer num = ThemeStore.LJIIJ().LJFF;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            num.intValue();
            View target = LJI(R.id.mgi);
            Intrinsics.checkNotNullParameter(target, "target");
            C726010STc c726010STcLJIIJ = ThemeStore.LJIIJ();
            if (c726010STcLJIIJ.LJFF != null) {
                Context context = target.getContext();
                Integer num2 = c726010STcLJIIJ.LJFF;
                Intrinsics.checkNotNull(num2);
                target.setBackground(ContextCompat.getDrawable(context, num2.intValue()));
            }
        }
        Integer num3 = ThemeStore.LJIIJ().LJJIJ;
        if (num3 != null) {
            this.l = num3.intValue();
        }
        Integer num4 = ThemeStore.LJIIJ().LJJIJIIJI;
        if (num4 != null) {
            this.f14145m = num4.intValue();
        }
    }

    public final void setCurrentSelectSlot(NLETrackSlot nLETrackSlot) {
        this.w = nLETrackSlot;
    }

    public void setCurrentSelectSlotValue(NLETrackSlot nLETrackSlot) {
        this.w = nLETrackSlot;
    }

    public final void setEnableAutoUnselectCurrentSubTrack(boolean z) {
        this.A = z;
    }

    public final void setEnableMainTrackAutoSelectNext(boolean z) {
        this.y = z;
    }

    public final void setEnableSubTrackAutoSelectNext(boolean z) {
        this.z = z;
    }

    public final void setFirst(boolean z) {
        this.v = z;
    }

    public final void setNleMainTrack(NLETrack nLETrack) {
        this.g = nLETrack;
    }

    public final void setNleModel(NLEModel nLEModel) {
        this.d = nLEModel;
    }

    public final void setOnFingerScrollStopAccessibility(Function1<? super Integer, Unit> function1) {
        this.C = function1;
    }

    public final void setOnMuteClick(Function0<Boolean> function0) {
        this.F = function0;
    }

    public final void setScrollStateListener(Function3<? super ScrollState, ? super Integer, ? super Integer, Unit> function3) {
        this.E = function3;
    }

    public final void setTimestamp(long j) {
        this.f = j;
    }

    public final void setTrackPanelActionListener(C0SQD c0sqd) {
        this.h = c0sqd;
    }

    public final void setVideoTrackHolder(VideoTrackHolder videoTrackHolder) {
        this.x = videoTrackHolder;
    }

    public final void set_isActive(boolean z) {
        this.b = z;
    }

    public double LJJ(int i) {
        return i / C726000STb.LIZIZ();
    }

    public float LJJI(long j) {
        return j * C726000STb.LIZIZ();
    }

    public void setActionListener(C0SQD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void setMobService(Function2<? super String, ? super Map<String, String>, Unit> function2) {
        getVideoFrameCache().l = function2;
    }

    public final void setMultiTrackLayoutListener(C0STD c0std) {
        Intrinsics.checkNotNullParameter(c0std, "<set-?>");
        this.I = c0std;
    }

    public final void setSubTrackAdapter(C0SSX c0ssx) {
        Intrinsics.checkNotNullParameter(c0ssx, "<set-?>");
        this.i = c0ssx;
    }

    public final void LJII(C0LVP request) {
        Intrinsics.checkNotNullParameter(request, "request");
        getVideoFrameCache().LIZIZ(request);
    }

    public final void LJJIIZI(C724450SNc playState) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        K3(playState, false, false);
    }

    public final void setOnAudioCollectionTrackClick(Function1<? super NLETrackSlot, Unit> function1) {
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setOnAudioCollectionTrackClick(function1);
    }

    public final void setOnAudioSlotDragBegin(Function0<Unit> function0) {
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setOnAudioSlotDragBegin(function0);
    }

    public final void setOnAudioSlotDragEnd(Function0<Unit> function0) {
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setOnAudioSlotDragEnd(function0);
    }

    public final void setOnClickNullAudioTrack(Function1<? super View, Unit> function1) {
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setOnClickNullAudioTrack(function1);
    }

    public final void LJIIJ(float f) {
        ViewGroup.LayoutParams layoutParams = LJI(R.id.jjz).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = C0SW1.LIZ(f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJI(R.id.jjz), marginLayoutParams);
    }

    public final void LJJII(boolean z) {
        TrackGroup trackGroup = (TrackGroup) LJI(R.id.zb__res_0x7f0aa571);
        if (z) {
            trackGroup.k.setVisibility(0);
        } else {
            trackGroup.k.setVisibility(8);
        }
    }

    public void setActive(boolean z) {
        this.b = z;
        if (!z) {
            ((C0SSA) LJI(R.id.wyt)).H(0);
        }
    }

    public final void setAddMediaBtnVisibility(boolean z) {
        int i;
        ImageView imageView = (ImageView) LJI(R.id.mgi);
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
    }

    public final void setNullAudioTrackContentDescription(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getNullAudioTrack$davinci_editor_trackpanel_release().setContentDescription(content);
    }

    public final View LJI(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJIILIIL(boolean z) {
        MultiTrackLayout multiTrackLayout = (MultiTrackLayout) LJI(R.id.rnb);
        Iterator it = ((ArrayList) multiTrackLayout.a).iterator();
        while (it.hasNext()) {
            ((ItemTrackLayout) it.next()).setEnableDragMode(z);
        }
        multiTrackLayout.C = z;
    }

    public final TrackStyle LJIILLIIL(NLETrack nLETrack) {
        NLEModel nLEModel;
        NLETrackSlot nLETrackSlot = this.w;
        if (nLETrackSlot != null) {
            if (nLETrack == null && ((nLEModel = this.d) == null || (nLETrack = nLEModel.LJJLIIIJJI(nLETrackSlot)) == null)) {
                return TrackStyle.NONE;
            }
            if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.VIDEO) {
                return ((MultiTrackLayout) LJI(R.id.rnb)).getSelectedTrackStyle();
            }
            return ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getSelectSegmentStyle();
        }
        return TrackStyle.NONE;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.TrackPanel", "com_ss_ugc_android_editor_track_TrackPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZIZ(TrackStyle style) {
        NLETrack nLETrack;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        Intrinsics.checkNotNullParameter(style, "style");
        if (this.b && (nLETrack = this.g) != null && (arrayListLJJLIIJ = nLETrack.LJJLIIJ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            int i = 0;
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot = next;
                long j = 1000;
                long jLJIIJJI = nLETrackSlot.LJIIJJI() / j;
                long jLIZLLL = nLETrackSlot.LIZLLL() / j;
                long j2 = this.f;
                if (jLJIIJJI <= j2 && j2 < jLIZLLL) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    LIZLLL(nLETrackSlot, style);
                    return;
                }
                i = i2;
            }
        }
    }

    @Deprecated(message = "高编一期全量后可删")
    public final void LJIIIZ(List<C0SS9> list) {
        int i;
        int iLIZ = (C0SW1.LIZ(8.0f) * 2) + C0SW1.LIZ(48.0f);
        int iLIZ2 = C0SW1.LIZ(12.0f);
        int iLIZ3 = C0SW1.LIZ(178.0f);
        int iLIZ4 = C0SW1.LIZ(32.0f);
        int i2 = -1;
        int i3 = iLIZ;
        for (C0SS9 c0ss9 : list) {
            if (c0ss9.LIZIZ == NLETrackType.AUDIO && (i = c0ss9.LIZ) > i2) {
                i3 = iLIZ + ((i + 1) * (iLIZ2 + iLIZ4));
                i2 = i;
            }
            if (i3 > iLIZ3) {
                i3 = iLIZ3;
            }
        }
        ViewGroup.LayoutParams layoutParams = LJI(R.id.npr).getLayoutParams();
        layoutParams.height = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJI(R.id.npr), layoutParams);
    }

    public final void LJIILJJIL(boolean z) {
        LJI(R.id.mgi).setClickable(z);
        LJI(R.id._1j1_res_0x7f0ab351).setClickable(z);
        MultiTrackLayout multiTrackLayout = (MultiTrackLayout) LJI(R.id.rnb);
        Iterator it = ((ArrayList) multiTrackLayout.a).iterator();
        while (it.hasNext()) {
            ImageView transition = ((ItemTrackLayout) it.next()).getTransition();
            if (transition != null) {
                transition.setClickable(z);
            }
        }
        multiTrackLayout.A = z;
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).getClipHelper().LJJIJIIJI = z;
    }

    public void setSelectTrackStyle(TrackStyle style) {
        NLEModel nLEModel;
        NLETrack nLETrackLJJLIIIJJI;
        Intrinsics.checkNotNullParameter(style, "style");
        NLETrackSlot nLETrackSlot = this.w;
        if (nLETrackSlot != null && (nLEModel = this.d) != null && (nLETrackLJJLIIIJJI = nLEModel.LJJLIIIJJI(nLETrackSlot)) != null) {
            if (style == TrackStyle.CLIP) {
                C0SQD c0sqd = this.h;
                if (c0sqd != null) {
                    c0sqd.LJJLIIIJ(nLETrackLJJLIIIJJI, true);
                }
            } else {
                C0SQD c0sqd2 = this.h;
                if (c0sqd2 != null) {
                    c0sqd2.LJJLIIIJ(nLETrackLJJLIIIJJI, false);
                }
            }
            if (C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI) == NLETrackType.VIDEO) {
                VideoTrackHolder videoTrackHolder = this.x;
                if (videoTrackHolder != null) {
                    videoTrackHolder.b.setSelectSlotStyle(style);
                    return;
                }
                return;
            }
            ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).setSelectSegmentStyle(style);
        }
    }

    public final void LJIL(boolean z) {
        int paddingTop;
        if (z) {
            ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).w = true;
            NLETrackSlot nLETrackSlot = this.w;
            if (nLETrackSlot != null) {
                TrackGroup trackGroup = (TrackGroup) LJI(R.id.zb__res_0x7f0aa571);
                trackGroup.getClass();
                int iLJFF = trackGroup.LJFF(nLETrackSlot);
                if (iLJFF >= 0 && (paddingTop = ((trackGroup.getPaddingTop() + (iLJFF * (trackGroup.r + trackGroup.s))) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(trackGroup)) - trackGroup.getPaddingTop()) != 0) {
                    trackGroup.LJIIJJI(paddingTop);
                } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(trackGroup) > trackGroup.getMaxScrollY()) {
                    trackGroup.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(trackGroup) - trackGroup.getMaxScrollY());
                }
            }
            ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).LJ(true);
            return;
        }
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).w = false;
        NLETrackSlot nLETrackSlot2 = this.w;
        if (nLETrackSlot2 != null) {
            TrackGroup trackGroup2 = (TrackGroup) LJI(R.id.zb__res_0x7f0aa571);
            trackGroup2.getClass();
            trackGroup2.LJIIIZ(trackGroup2.LJFF(nLETrackSlot2));
        }
        ((TrackGroup) LJI(R.id.zb__res_0x7f0aa571)).LJ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIJZLJL(com.ss.ugc.android.editor.track.TrackPanel r14) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.TrackPanel.LJJIIJZLJL(com.ss.ugc.android.editor.track.TrackPanel):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LIZJ(boolean z, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LIZ(nleModel, z, false);
    }

    public static void LJIIJJI(float f, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C0SW1.LIZ(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public void LIZLLL(NLETrackSlot nleTrackSlot, TrackStyle style) {
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        Intrinsics.checkNotNullParameter(style, "style");
        if (!this.b) {
            return;
        }
        C501510Jes.LIZIZ(0L, new ALambdaS291S0300000_17(this, nleTrackSlot, style, 34));
    }

    public final Bitmap LJIILL(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        VideoFrameCache videoFrameCache = getVideoFrameCache();
        videoFrameCache.getClass();
        return videoFrameCache.LJFF(i, C548350LVu.LIZIZ(path), path);
    }

    public void LJ(int i, boolean z) {
        NLETrackSlot nLETrackSlot;
        NLEModel nLEModel;
        if (z && (nLETrackSlot = this.w) != null) {
            NLEModel nLEModel2 = this.d;
            if (nLEModel2 != null && nLEModel2.LJJLIIIJJI(nLETrackSlot) != null) {
                return;
            }
            if (C721520SBv.LJIILJJIL(nLETrackSlot) && (nLEModel = this.d) != null && C709920RmF.LIZ(nLEModel, nLETrackSlot) != null) {
                return;
            }
            LJFF();
        }
    }

    public void K3(C724450SNc playState, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        if (!this.b) {
            return;
        }
        C501510Jes.LIZIZ(0L, new ALambdaS13S0220000_17(this, playState, z2, z, 1));
    }

    public static void LJIIZILJ(long[] jArr, int i, List list) {
        long jLIZLLL;
        NLETrackSlot nLETrackSlot;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(list, i);
        long jLIZLLL2 = 0;
        if (nLETrackSlot2 == null) {
            jArr[0] = 0;
            jArr[1] = 0;
            return;
        }
        long jLJIIJJI = nLETrackSlot2.LJIIJJI();
        long jLIZIZ = nLETrackSlot2.LIZIZ();
        NLESegmentTransition nLESegmentTransitionLJJJLL2 = nLETrackSlot2.LJJJLL();
        if (nLESegmentTransitionLJJJLL2 != null && nLESegmentTransitionLJJJLL2.LIZJ()) {
            jLIZLLL = nLESegmentTransitionLJJJLL2.LIZLLL() / 2;
        } else {
            jLIZLLL = 0;
        }
        if (i > 0 && i < list.size() && (nLESegmentTransitionLJJJLL = (nLETrackSlot = (NLETrackSlot) list.get(i - 1)).LJJJLL()) != null && nLESegmentTransitionLJJJLL.LIZJ()) {
            NLESegmentTransition nLESegmentTransitionLJJJLL3 = nLETrackSlot.LJJJLL();
            if (nLESegmentTransitionLJJJLL3 != null) {
                jLIZLLL2 = nLESegmentTransitionLJJJLL3.LIZLLL();
            }
            jLIZLLL2 /= 2;
        }
        jArr[0] = jLJIIJJI + jLIZLLL2;
        jArr[1] = jLIZIZ - jLIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0SS8] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0SQE] */
    public TrackPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C0SYK.LIZIZ(applicationContext);
        this.b = true;
        this.c = "TrackPanel";
        this.j = TrackState.NORMAL;
        this.k = 1.0d;
        this.l = R.drawable.__res_0x7f0825b4;
        this.f14145m = R.drawable.__res_0x7f0825b3;
        this.n = new ArrayList<>();
        this.o = new ArrayList<>();
        this.p = new ArrayList<>();
        this.q = new ArrayList<>();
        this.r = new ArrayList<>();
        this.s = new ArrayList<>();
        this.f14146t = new ArrayList<>();
        this.u = new ArrayList<>();
        this.v = true;
        this.y = true;
        this.z = true;
        this.A = true;
        this.D = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.G = true;
        this.H = new InterfaceC2312461FWv() { // from class: X.0SS8
            @Override // X.InterfaceC2312461FWv
            public final void LIZ(View view, C2312451FWu detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                Iterator it = ((ArrayList) ((MultiTrackLayout) this.LIZ.LJI(R.id.rnb)).a).iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LIZIZ();
                }
            }

            @Override // X.InterfaceC2312461FWv
            public final void LIZJ(View view, C2312451FWu detector) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                Iterator it = ((ArrayList) ((MultiTrackLayout) this.LIZ.LJI(R.id.rnb)).a).iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LIZJ();
                }
            }

            @Override // X.InterfaceC2312461FWv
            public final boolean LIZIZ(View view, C2312451FWu detector) {
                boolean z;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(detector, "detector");
                TrackPanel trackPanel = this.LIZ;
                if (!trackPanel.G) {
                    return false;
                }
                if (trackPanel.k == 0.1d) {
                    z = true;
                } else {
                    z = false;
                }
                if ((z && detector.LIZIZ() < 1.0f) || (this.LIZ.k == 10.0d && detector.LIZIZ() > 1.0f)) {
                    return true;
                }
                final TrackPanel trackPanel2 = this.LIZ;
                final float fLIZIZ = detector.LIZIZ();
                trackPanel2.getClass();
                C501510Jes.LIZIZ(0L, new Function0<Unit>() { // from class: com.ss.ugc.android.editor.track.TrackPanel$updateScale$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        TrackPanel trackPanel3 = trackPanel2;
                        double d = trackPanel3.k;
                        double d2 = fLIZIZ * d;
                        trackPanel3.k = d2;
                        if (d2 <= 0.1d) {
                            trackPanel3.k = 0.1d;
                        }
                        if (trackPanel3.k >= 10.0d) {
                            trackPanel3.k = 10.0d;
                        }
                        int i2 = C726000STb.LIZ;
                        double d3 = 1000;
                        C726000STb.LIZ = (int) (d3 / trackPanel3.k);
                        try {
                            VideoTrackHolder videoTrackHolder = trackPanel3.getVideoTrackHolder();
                            if (videoTrackHolder != null) {
                                videoTrackHolder.b.setScaleSize(trackPanel2.k);
                                TrackPanel.LJIJJ(videoTrackHolder.a, false, null, 3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.TrackPanel$updateScale$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            String str = trackPanel2.c;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("updateScale: error ");
                            sb.append(e);
                            C721270SAw.LIZLLL(str, StringBuilderCache.release(sb));
                            TrackPanel trackPanel4 = trackPanel2;
                            trackPanel4.k = d;
                            C726000STb.LIZ = (int) (d3 / d);
                            VideoTrackHolder videoTrackHolder2 = trackPanel4.getVideoTrackHolder();
                            if (videoTrackHolder2 != null) {
                                videoTrackHolder2.b.setScaleSize(trackPanel2.k);
                                TrackPanel.LJIJJ(videoTrackHolder2.a, false, null, 3);
                            }
                        }
                        MultiTrackLayout multiTrackLayout = (MultiTrackLayout) trackPanel2.LJI(R.id.rnb);
                        multiTrackLayout.getClass();
                        float fLIZIZ2 = 0 * C726000STb.LIZIZ();
                        ViewGroup.LayoutParams layoutParams = multiTrackLayout.h.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = Math.round(fLIZIZ2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(multiTrackLayout.h, layoutParams);
                        }
                        trackPanel2.LJI(R.id._0iu_res_0x7f0aacca).requestLayout();
                        float timestamp = trackPanel2.getTimestamp();
                        if (trackPanel2.LJI(R.id.wyt).getScrollX() != ((int) (C726000STb.LIZIZ() * timestamp))) {
                            ((C0SSA) trackPanel2.LJI(R.id.wyt)).H((int) (timestamp * C726000STb.LIZIZ()));
                        }
                        VideoTrackHolder videoTrackHolder3 = trackPanel2.getVideoTrackHolder();
                        if (videoTrackHolder3 != null) {
                            VideoTrackHolder.LIZLLL(videoTrackHolder3, trackPanel2.LJI(R.id.jjz).getScrollX(), false, true, 2);
                        }
                        ((RelativeLayout) trackPanel2.LJI(R.id.rnb)).requestLayout();
                        ((C0SSA) trackPanel2.LJI(R.id.wyt)).setTimelineScale(C726000STb.LIZIZ());
                        return Unit.INSTANCE;
                    }
                });
                C0SQD trackPanelActionListener = trackPanel2.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.onScale(detector.LIZIZ());
                }
                return true;
            }
        };
        this.I = new C0STD() { // from class: X.0SRh
            @Override // X.C0SSA
            public final void H(int i2) {
            }

            @Override // X.C0STD
            public final void LJJIFFI() {
            }

            @Override // X.C0SSA
            public final void LJJJLIIL(long j) {
            }

            @Override // X.C0SSA
            public final void LJLL(int i2) {
            }

            @Override // X.C0SSA
            public final void setFingerStopListener(Function1<? super Integer, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.C0SSA
            public final void setOnBlankClickListener(View.OnClickListener onClickListener) {
            }

            @Override // X.C0SSA
            public final void setOnScrollStateChangeListener(InterfaceC727780SZx interfaceC727780SZx) {
            }

            @Override // X.C0SSA
            public final void setSacleGestureDetector(C2312451FWu c2312451FWu) {
            }

            @Override // X.C0SSA
            public final void setTimelineScale(float f) {
            }

            @Override // X.C0SSA
            public final void w(int i2) {
            }

            @Override // X.C0STD
            public final int LJJIIZ() {
                return this.a.LJI(R.id.jjz).getScrollX();
            }

            @Override // X.C0STD
            public final void LLIIIILZ() {
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJLIIIJJIZ(null);
                }
            }

            @Override // X.C0STD
            public final void LIZ() {
                this.a.LJI(R.id.npr).setVisibility(4);
                this.a.LJI(R.id.zb__res_0x7f0aa571).setVisibility(4);
                TrackPanel trackPanel = this.a;
                if (!trackPanel.B) {
                    trackPanel.LJI(R.id._1j1_res_0x7f0ab351).setVisibility(4);
                }
                this.a.LJI(R.id._0iv_res_0x7f0aaccb).setVisibility(4);
                this.a.LJI(R.id.giy).setVisibility(0);
                ((ViewGroup) this.a.LJI(R.id.wyt)).setClipChildren(false);
                ((TrackGroup) this.a.LJI(R.id.zb__res_0x7f0aa571)).getClipHelper().LJIIIIZZ(false);
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJLIIIJILLIZJL();
                }
            }

            @Override // X.C0STD
            public final void LLLFZ(String frameId) {
                Intrinsics.checkNotNullParameter(frameId, "frameId");
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJLIIIJJIZ(frameId);
                }
            }

            @Override // X.C0STD
            public final void LLLLILI(long j) {
                this.a.K3(new C724450SNc(j * 1000, false, false), true, false);
            }

            @Override // X.C0STD
            public final void LJJJJLL(NLETrackSlot slot, NLETrackSlot nextSlot) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(nextSlot, "nextSlot");
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJJJLL(slot, nextSlot);
                }
            }

            @Override // X.C0STD
            public final void b(NLETrackSlot nLETrackSlot, boolean z) {
                NLETrack nleMainTrack;
                TrackGroup trackGroup = (TrackGroup) this.a.LJI(R.id.zb__res_0x7f0aa571);
                int i2 = TrackGroup.P;
                trackGroup.getClipHelper().LJIIIIZZ(false);
                this.a.setCurrentSelectSlotValue(nLETrackSlot);
                if (nLETrackSlot == null) {
                    nleMainTrack = null;
                } else {
                    nleMainTrack = this.a.getNleMainTrack();
                }
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJLIIIJJI(nleMainTrack, nLETrackSlot, z);
                }
            }

            @Override // X.C0STD
            public final void LLIIZ(NLETrackSlot nLETrackSlot, TrackStyle style, boolean z) {
                NLETrack nleMainTrack;
                Intrinsics.checkNotNullParameter(style, "style");
                this.a.setCurrentSelectSlotValue(nLETrackSlot);
                if (nLETrackSlot == null) {
                    nleMainTrack = null;
                } else {
                    nleMainTrack = this.a.getNleMainTrack();
                }
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJLIIIJLJLI(nleMainTrack, nLETrackSlot, style, z);
                }
            }

            @Override // X.C0STD
            public final void o1(NLETrackSlot slot, int i2, int i3) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(slot, "slot");
                if (i2 == i3) {
                    NLEModel nleModel = this.a.getNleModel();
                    if (nleModel != null) {
                        this.a.LIZ(nleModel, false, true);
                    }
                } else {
                    C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                    if (trackPanelActionListener != null) {
                        trackPanelActionListener.LJJJJZI(slot, i2, i3);
                    }
                }
                this.a.LJI(R.id.giy).setVisibility(8);
                this.a.LJI(R.id._0iv_res_0x7f0aaccb).setVisibility(0);
                TrackPanel trackPanel = this.a;
                if (!trackPanel.B) {
                    trackPanel.LJI(R.id._1j1_res_0x7f0ab351).setVisibility(0);
                }
                this.a.LJI(R.id.npr).setVisibility(0);
                this.a.LJI(R.id.zb__res_0x7f0aa571).setVisibility(0);
                C0SQD trackPanelActionListener2 = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener2 != null) {
                    trackPanelActionListener2.LJJLIIIJL(i2, i3);
                }
                ((ViewGroup) this.a.LJI(R.id.wyt)).setClipChildren(true);
            }

            @Override // X.C0STD
            public final void LJJIIJ(NLETrackSlot slot, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                C0SQD trackPanelActionListener = this.a.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJIIJ(slot, i2, i3, i4);
                }
            }

            @Override // X.C0SSA
            public final void LJJJ(int i2, int i3, boolean z, boolean z2, boolean z3) {
                ((C0SSA) this.a.LJI(R.id.wyt)).LJJJ(i2, i3, z, z2, z3);
            }
        };
        this.f14144J = new InterfaceC725820SSj() { // from class: X.0SQE
            @Override // X.InterfaceC725820SSj
            public final void LIZ(NLETrackSlot slot) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LIZ(slot);
                }
            }

            @Override // X.InterfaceC725820SSj
            public final boolean LJ(NLETrackSlot nLETrackSlot) {
                NLEModel nleModel;
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    if (nLETrackSlot != null && (nleModel = this.LIZ.getNleModel()) != null) {
                        nleModel.LJJLIIIJJI(nLETrackSlot);
                    }
                    if (trackPanelActionListener.LJ(nLETrackSlot)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC725820SSj
            public final void LJJJJZ(NLETrackSlot nLETrackSlot) {
                NLEModel nleModel;
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    if (nLETrackSlot != null && (nleModel = this.LIZ.getNleModel()) != null) {
                        nleModel.LJJLIIIJJI(nLETrackSlot);
                    }
                    trackPanelActionListener.LJJJJZ(nLETrackSlot);
                }
            }

            @Override // X.InterfaceC725820SSj
            public final void LIZLLL(NLETrackSlot nLETrackSlot, boolean z) {
                NLETrack nLETrackLIZ;
                if (nLETrackSlot != null) {
                    TrackPanel trackPanel = this.LIZ;
                    NLEModel nleModel = trackPanel.getNleModel();
                    if (nleModel == null || (nLETrackLIZ = nleModel.LJJLIIIJJI(nLETrackSlot)) == null) {
                        NLEModel nleModel2 = trackPanel.getNleModel();
                        if (nleModel2 != null) {
                            nLETrackLIZ = C709920RmF.LIZ(nleModel2, nLETrackSlot);
                        } else {
                            nLETrackLIZ = null;
                        }
                    }
                    VideoTrackHolder videoTrackHolder = trackPanel.getVideoTrackHolder();
                    if (videoTrackHolder != null) {
                        videoTrackHolder.LIZJ(false);
                    }
                    trackPanel.setCurrentSelectSlotValue(nLETrackSlot);
                    C0SQD trackPanelActionListener = trackPanel.getTrackPanelActionListener();
                    if (trackPanelActionListener != null) {
                        trackPanelActionListener.LJJLIIIJJI(nLETrackLIZ, nLETrackSlot, z);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                TrackPanel trackPanel2 = this.LIZ;
                trackPanel2.setCurrentSelectSlotValue(null);
                C0SQD trackPanelActionListener2 = trackPanel2.getTrackPanelActionListener();
                if (trackPanelActionListener2 != null) {
                    trackPanelActionListener2.LJJLIIIJJI(null, null, false);
                }
            }

            @Override // X.InterfaceC725820SSj
            public final void LIZJ(HorizontallyState state, NLETrackSlot slot, int i2) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(slot, "slot");
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    trackPanelActionListener.LJJJZ(state, slot, i2);
                }
            }

            @Override // X.InterfaceC725820SSj
            public final void LJFF(NLETrackSlot nLETrackSlot, TrackStyle style, boolean z) {
                NLEModel nleModel;
                Intrinsics.checkNotNullParameter(style, "style");
                this.LIZ.setCurrentSelectSlotValue(nLETrackSlot);
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    NLETrack nLETrackLJJLIIIJJI = null;
                    if (nLETrackSlot != null && (nleModel = this.LIZ.getNleModel()) != null) {
                        nLETrackLJJLIIIJJI = nleModel.LJJLIIIJJI(nLETrackSlot);
                    }
                    trackPanelActionListener.LJJLIIIJLJLI(nLETrackLJJLIIIJJI, nLETrackSlot, style, z);
                }
            }

            @Override // X.InterfaceC725820SSj
            public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
                NLETrack nLETrackLJJLIIIJJI;
                Intrinsics.checkNotNullParameter(slot, "slot");
                Intrinsics.checkNotNullParameter(side, "side");
                NLEModel nleModel = this.LIZ.getNleModel();
                NLETrackType nLETrackTypeLJIILJJIL = null;
                if (nleModel != null) {
                    nLETrackLJJLIIIJJI = nleModel.LJJLIIIJJI(slot);
                } else {
                    nLETrackLJJLIIIJJI = null;
                }
                if (z) {
                    if (nLETrackLJJLIIIJJI != null) {
                        nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI);
                    }
                    if (nLETrackTypeLJIILJJIL == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrackLJJLIIIJJI.getExtra("AudioTrackType"), "BGM") && (j2 != 0 || j3 != slot.getDuration() / 1000)) {
                        nLETrackLJJLIIIJJI.setExtra("AudioTrackType", "EDITOR_MUSIC");
                    }
                }
                C0SQD trackPanelActionListener = this.LIZ.getTrackPanelActionListener();
                if (trackPanelActionListener != null) {
                    long j4 = 1000;
                    trackPanelActionListener.LJJJLL(slot, j * j4, j3 * j4, z, side);
                }
            }
        };
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1390));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1392));
    }

    public void LIZ(NLEModel nleModel, boolean z, boolean z2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (!this.b) {
            return;
        }
        this.d = nleModel;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
        if (nLETrack == null) {
            return;
        }
        this.g = nLETrack;
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q.clear();
        this.f14146t.clear();
        this.r.clear();
        this.s.clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
        while (it2.hasNext()) {
            NLETrack next2 = it2.next();
            if (next2.getEnable()) {
                arrayList2.add(next2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it3.next();
            Intrinsics.checkNotNull(nLETrack2);
            int i = C712210Rpw.LIZ[C722920SHf.LJIILJJIL(nLETrack2).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                String str = this.c;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("found unknown track type ");
                                sb.append(nLETrack2.LJJLJ());
                                C721270SAw.LIZIZ(str, StringBuilderCache.release(sb));
                            } else if (nLETrack2.LJJLIIIJLLLLLLLZ().size() > 0) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                                NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ);
                                ArrayList<NLEFilter> arrayListLJJJLZIJ = nLETrackSlot.LJJJLZIJ();
                                if (arrayListLJJJLZIJ != null && !arrayListLJJJLZIJ.isEmpty()) {
                                    if (nLETrackSlot.LJJJLZIJ().get(0).LJJJJ().LIZJ().LJIIIIZZ() == NLEResType.ADJUST) {
                                        ArrayList<C0SS9> arrayList3 = this.q;
                                        int iLIZJ = nLETrack2.LIZJ();
                                        NLETrackType nLETrackType = NLETrackType.FILTER;
                                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                                        arrayList3.add(new C0SS9(iLIZJ, nLETrackType, arrayListLJJLIIJ));
                                    } else {
                                        ArrayList<C0SS9> arrayList4 = this.p;
                                        int iLIZJ2 = nLETrack2.LIZJ();
                                        NLETrackType nLETrackType2 = NLETrackType.FILTER;
                                        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack2.LJJLIIJ();
                                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                                        arrayList4.add(new C0SS9(iLIZJ2, nLETrackType2, arrayListLJJLIIJ2));
                                    }
                                }
                            }
                        } else {
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrack2.LJJLIIIJLLLLLLLZ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                            Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                            while (it4.hasNext()) {
                                NLETrackSlot next3 = it4.next();
                                if (((ArrayList) linkedHashMap.get(Integer.valueOf(next3.LIZJ()))) != null && (!r0.isEmpty())) {
                                    ArrayList arrayList5 = (ArrayList) linkedHashMap.get(Integer.valueOf(next3.LIZJ()));
                                    if (arrayList5 != null) {
                                        arrayList5.add(next3);
                                    }
                                } else {
                                    Integer numValueOf = Integer.valueOf(next3.LIZJ());
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.add(next3);
                                    linkedHashMap.put(numValueOf, arrayList6);
                                }
                            }
                        }
                    } else if (!nLETrack2.hasExtra("AudioTrackType") || !Intrinsics.areEqual(nLETrack2.getExtra("AudioTrackType"), "ORIGIN")) {
                        ArrayList<C0SS9> arrayList7 = this.f14146t;
                        int iLIZJ3 = nLETrack2.LIZJ();
                        NLETrackType nLETrackType3 = NLETrackType.AUDIO;
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = nLETrack2.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "getSortedSlots(...)");
                        arrayList7.add(new C0SS9(iLIZJ3, nLETrackType3, arrayListLJJLIIJ3));
                    }
                } else {
                    if (!nLETrack2.LJJLIIIJ()) {
                        ArrayList<C0SS9> arrayList8 = this.n;
                        int iLIZJ4 = nLETrack2.LIZJ();
                        NLETrackType nLETrackType4 = NLETrackType.VIDEO;
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = nLETrack2.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ4, "getSortedSlots(...)");
                        arrayList8.add(new C0SS9(iLIZJ4, nLETrackType4, arrayListLJJLIIJ4));
                    }
                    Intrinsics.checkNotNullExpressionValue(nLETrack2.LJJLJLI(), "getVideoEffects(...)");
                    if (!r0.isEmpty()) {
                        ArrayList<NLETrackSlot> arrayListLJJLJLI = nLETrack2.LJJLJLI();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLJLI, "getVideoEffects(...)");
                        Iterator<NLETrackSlot> it5 = arrayListLJJLJLI.iterator();
                        while (it5.hasNext()) {
                            NLETrackSlot next4 = it5.next();
                            if (((ArrayList) linkedHashMap.get(Integer.valueOf(next4.LIZJ()))) != null && (!r0.isEmpty())) {
                                ArrayList arrayList9 = (ArrayList) linkedHashMap.get(Integer.valueOf(next4.LIZJ()));
                                if (arrayList9 != null) {
                                    arrayList9.add(next4);
                                }
                            } else {
                                Integer numValueOf2 = Integer.valueOf(next4.LIZJ());
                                ArrayList arrayList10 = new ArrayList();
                                arrayList10.add(next4);
                                linkedHashMap.put(numValueOf2, arrayList10);
                            }
                        }
                    }
                }
            } else {
                ArrayList<C0SS9> arrayList11 = this.o;
                int iLIZJ5 = nLETrack2.LIZJ();
                NLETrackType nLETrackType5 = NLETrackType.STICKER;
                ArrayList<NLETrackSlot> arrayListLJJLIIJ5 = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ5, "getSortedSlots(...)");
                arrayList11.add(new C0SS9(iLIZJ5, nLETrackType5, arrayListLJJLIIJ5));
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            this.s.add(new C0SS9(((Number) entry.getKey()).intValue(), NLETrackType.EFFECT, (ArrayList) entry.getValue()));
        }
        ArrayList<C0SS9> arrayList12 = this.n;
        if (arrayList12.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList12, new AComparatorS70S0000000_17(42));
        }
        ArrayList<C0SS9> arrayList13 = this.o;
        if (arrayList13.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList13, new AComparatorS70S0000000_17(43));
        }
        ArrayList<C0SS9> arrayList14 = this.q;
        if (arrayList14.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList14, new AComparatorS70S0000000_17(44));
        }
        ArrayList<C0SS9> arrayList15 = this.p;
        if (arrayList15.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList15, new AComparatorS70S0000000_17(45));
        }
        ArrayList<C0SS9> arrayList16 = this.f14146t;
        if (arrayList16.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList16, new AComparatorS70S0000000_17(46));
        }
        ArrayList<C0SS9> arrayList17 = this.r;
        if (arrayList17.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList17, new AComparatorS70S0000000_17(47));
        }
        ArrayList<C0SS9> arrayList18 = this.s;
        if (arrayList18.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList18, new AComparatorS70S0000000_17(48));
        }
        this.u.clear();
        LJJIIZ();
        NLETrack nLETrack3 = this.g;
        if (nLETrack3 != null) {
            C501510Jes.LIZIZ(0L, new ALambdaS2S0320000_17(this, nLETrack3, z2, z, nleModel, 1));
        }
    }

    public static void LJIJJ(TrackPanel trackPanel, boolean z, RefreshFrom from, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            from = RefreshFrom.UNKNOWN;
        }
        trackPanel.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        trackPanel.getVideoFrameCache().LJI(z, from);
    }
}
