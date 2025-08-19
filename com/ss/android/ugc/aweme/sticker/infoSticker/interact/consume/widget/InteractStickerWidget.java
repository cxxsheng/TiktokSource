package com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget;

import X.AbstractC1665450tKe;
import X.C09BB;
import X.C09BC;
import X.C0USY;
import X.C1093580eSH;
import X.C1225580htB;
import X.C1318760kJT;
import X.C1324270kSM;
import X.C1328620kZN;
import X.C14BS;
import X.C1665280tKN;
import X.C1665370tKW;
import X.C1665430tKc;
import X.C1665620tKv;
import X.C2405221Iyz;
import X.C418520GMl;
import X.C985903mY;
import X.InterfaceC1324310kSQ;
import X.InterfaceC1328600kZL;
import X.InterfaceC1328610kZM;
import X.InterfaceC1338150kok;
import X.InterfaceC1654620t3B;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666960tN5;
import X.InterfaceC1673860tYD;
import X.ViewOnTouchListenerC1328590kZK;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.base.StickerCleanMode;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flashmob.FeedInteractStickerDefaultArea;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarInteractStickerMarginExp;
import com.ss.android.ugc.aweme.setting.StickerContainerGlobalResize;
import com.ss.android.ugc.aweme.setting.StickerContainerOptResize;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.view.InteractStickerParent;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS101S0110000_33;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class InteractStickerWidget extends AbstractC1665450tKe implements Observer<C09BC>, InterfaceC1328600kZL, InterfaceC1324310kSQ {
    public boolean B;
    public Aweme D;
    public final List<Integer> E;
    public final Map<Integer, Integer> F;
    public InteractStickerParams i;
    public InteractStickerParent j;
    public InterfaceC1328610kZM k;
    public FeedParam l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1338150kok f12774m;
    public ViewOnTouchListenerC1328590kZK n;
    public boolean o;
    public InteractStickerContainer q;
    public InteractStickerContainer r;
    public List<? extends InteractStickerStruct> u;
    public List<? extends InteractStickerStruct> v;
    public C09BB x;
    public C1324270kSM z;
    public final Queue<Function1<InteractStickerContainer, Unit>> p = new ArrayDeque();
    public Integer s = 0;

    /* renamed from: t, reason: collision with root package name */
    public Integer f12775t = 0;
    public final ArrayList<InteractStickerStruct> w = new ArrayList<>();
    public List<C2405221Iyz> y = new ArrayList();
    public Boolean A = Boolean.FALSE;
    public final int C = Math.max(0, (int) ((((Number) SearchLongBarInteractStickerMarginExp.LIZ.getValue()).intValue() + 84) - new FeedInteractStickerDefaultArea().getTopMargin()));

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d44f4;
    }

    @Override // X.AbstractC1665450tKe, X.C1665490tKi, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1665450tKe
    public final InteractStickerParams LJJ() {
        return this.i;
    }

    @Override // X.AbstractC1665450tKe
    public final C09BB LJJI() {
        if (this.x == null) {
            C09BB c09bb = new C09BB();
            this.x = c09bb;
            c09bb.c = this;
        }
        C09BB c09bb2 = this.x;
        Intrinsics.checkNotNull(c09bb2);
        return c09bb2;
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIFFI() {
        Iterator<T> it = this.y.iterator();
        if (!it.hasNext()) {
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJII() {
        Iterator<T> it = this.y.iterator();
        if (!it.hasNext()) {
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.C1665490tKi, X.AbstractC1330370kcC
    public final void onResume() {
        super.onResume();
        Iterator<T> it = this.y.iterator();
        if (!it.hasNext()) {
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.InterfaceC1328600kZL
    public final void LJIIIZ() {
        Aweme aweme = this.D;
        if (aweme != null && aweme.isMeteor() && Intrinsics.areEqual(this.A, Boolean.TRUE)) {
            return;
        }
        if (this.o) {
            C14BS.LIZIZ.LJIIJJI().LJ(this.a);
            return;
        }
        Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(this.y).iterator();
        if (!it.hasNext()) {
            return;
        }
        it.next().getClass();
        throw null;
    }

    public final void LJJIJIL() {
        int i;
        InteractStickerContainer interactStickerContainer = this.q;
        int i2 = 0;
        if (interactStickerContainer != null) {
            if (this.B) {
                i = this.C;
            } else {
                i = 0;
            }
            interactStickerContainer.LIZ(Integer.valueOf(i));
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null) {
            if (this.B) {
                i2 = 0 + this.C;
            }
            interactStickerContainer2.LIZ(Integer.valueOf(i2));
        }
    }

    public final void LJJJJI() {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        Iterator<T> it = this.y.iterator();
        if (!it.hasNext()) {
            InteractStickerContainer interactStickerContainer = this.q;
            if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
                layoutManager2.LIZ();
            }
            InteractStickerContainer interactStickerContainer2 = this.r;
            if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
                layoutManager.LIZ();
                return;
            }
            return;
        }
        it.next().getClass();
        throw null;
    }

    public final boolean LJJIZ() {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerWidget#isSlides] sticker position, isSlides=");
        PhotosService photosService = PhotosService.LIZIZ;
        sb.append(photosService.LJIIL(this.D));
        sb.append(", flash text=");
        StickerUtils stickerUtils = StickerUtils.INSTANCE;
        Aweme aweme = this.D;
        stickerUtils.getClass();
        sb.append(StickerUtils.LIZIZ(aweme));
        sb.append(", hashtag text=");
        sb.append(StickerUtils.LJFF(this.D));
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        return photosService.LJIIL(this.D);
    }

    @Override // X.C1665490tKi, X.AbstractC1330370kcC
    public final void onCreate() {
        ToolsLogUtil.e(C418520GMl.LIZIZ, "[InteractStickerWidget#onCreate]");
        super.onCreate();
        C1318760kJT c1318760kJT = this.d;
        if (c1318760kJT != null) {
            c1318760kJT.al1("interact_sticker_data", this, false);
            this.d.al1("interact_sticker_video_data", this, false);
            this.d.al1("interact_sticker_aweme_data", this, false);
            this.d.al1("interact_sticker_clear_data", this, false);
            this.d.al1("is_blur_cover", this, false);
            return;
        }
        LJJI().Yk1("interact_sticker_data", this);
        LJJI().Yk1("interact_sticker_video_data", this);
        LJJI().Yk1("interact_sticker_aweme_data", this);
        LJJI().Yk1("interact_sticker_clear_data", this);
        LJJI().Yk1("is_blur_cover", this);
    }

    @Override // X.C1665490tKi, X.AbstractC1330370kcC
    public final void onDestroy() {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        super.onDestroy();
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            Iterator it = ((ArrayList) layoutManager2.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1665500tKj) it.next()).onDestroy();
            }
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            Iterator it2 = ((ArrayList) layoutManager.LJII).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1665500tKj) it2.next()).onDestroy();
            }
        }
        EventBus.getDefault().unregister(this);
    }

    @Override // X.C1665490tKi, X.AbstractC1330370kcC
    public final void onPause() {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        super.onPause();
        Iterator<C2405221Iyz> it = this.y.iterator();
        if (!it.hasNext()) {
            InteractStickerContainer interactStickerContainer = this.q;
            if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
                Iterator it2 = ((ArrayList) layoutManager2.LJII).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1665500tKj) it2.next()).onPause();
                }
            }
            InteractStickerContainer interactStickerContainer2 = this.r;
            if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
                Iterator it3 = ((ArrayList) layoutManager.LJII).iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1665500tKj) it3.next()).onPause();
                }
                return;
            }
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.AbstractC1665450tKe
    public final void LJIJJLI() {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            Iterator it = ((ArrayList) layoutManager2.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1665500tKj) it.next()).clearData();
            }
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            Iterator it2 = ((ArrayList) layoutManager.LJII).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1665500tKj) it2.next()).clearData();
            }
        }
        InteractStickerContainer interactStickerContainer3 = this.q;
        if (interactStickerContainer3 != null) {
            interactStickerContainer3.LIZLLL();
            InteractStickerParent interactStickerParent = this.j;
            if (interactStickerParent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(interactStickerParent, interactStickerContainer3);
            }
        }
        InteractStickerContainer interactStickerContainer4 = this.r;
        if (interactStickerContainer4 != null) {
            interactStickerContainer4.LIZLLL();
            InteractStickerParent interactStickerParent2 = this.j;
            if (interactStickerParent2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(interactStickerParent2, interactStickerContainer4);
            }
        }
        InteractStickerParent interactStickerParent3 = this.j;
        if (interactStickerParent3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactStickerParent3);
        }
        this.u = null;
        this.v = null;
        this.w.clear();
        List<C2405221Iyz> list = this.y;
        if (list != null && !list.isEmpty()) {
            Iterator<C2405221Iyz> it3 = list.iterator();
            if (it3.hasNext()) {
                it3.next().getClass();
                throw null;
            }
        }
        this.y = new ArrayList();
        this.z = null;
    }

    public InteractStickerWidget() {
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS864S0100000_33(this, 1001));
        this.E = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 8, 9, 14, 13, 10, 21});
        this.F = MapsKt__MapsKt.mapOf(new Pair(15, 1), new Pair(23, 1), new Pair(20, 1), new Pair(1, 2), new Pair(8, 3), new Pair(9, 3), new Pair(14, 3), new Pair(13, 3), new Pair(6, 4), new Pair(4, 5), new Pair(101, 6), new Pair(16, 7), new Pair(17, 7), new Pair(21, 7), new Pair(11, 8), new Pair(3, 9), new Pair(22, 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL() {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget.LJJIJL():void");
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIIZI(Aweme aweme) {
        this.D = aweme;
    }

    public final void LJJJ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.l = feedParam;
    }

    public final void LJJJI(C1665430tKc feedStickerUICallback) {
        Intrinsics.checkNotNullParameter(feedStickerUICallback, "feedStickerUICallback");
        this.f12774m = feedStickerUICallback;
    }

    public final void LJJJJ(C1328620kZN videoDataGetter) {
        Intrinsics.checkNotNullParameter(videoDataGetter, "videoDataGetter");
        this.k = videoDataGetter;
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIJIIJI(boolean z) {
        if (z) {
            LJJJJI();
        }
        this.A = Boolean.valueOf(z);
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ((ArrayDeque) this.p).offer(new ALambdaS917S0100000_33(block, (Function0<Unit>) 611));
    }

    @Subscribe(sticky = true)
    public final void onSearchLongBarEntranceShowEvent(C1225580htB event) {
        String eventType;
        Intrinsics.checkNotNullParameter(event, "event");
        FeedParam feedParam = this.l;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual("homepage_hot", eventType)) {
            return;
        }
        this.B = event.LIZ;
        LJJIJIL();
    }

    @Subscribe
    public final void onDissmissInteractWindow(C985903mY event) {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        Iterator<T> it = this.y.iterator();
        if (!it.hasNext()) {
            InteractStickerContainer interactStickerContainer = this.q;
            if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
                layoutManager2.LIZ();
            }
            InteractStickerContainer interactStickerContainer2 = this.r;
            if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
                layoutManager.LIZ();
                return;
            }
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIII(boolean z) {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            Iterator it = ((ArrayList) layoutManager2.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1665500tKj) it.next()).X9(z);
            }
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            Iterator it2 = ((ArrayList) layoutManager.LJII).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1665500tKj) it2.next()).X9(z);
            }
        }
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIIJ(boolean z) {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            Iterator it = ((ArrayList) layoutManager2.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1665500tKj) it.next()).aa(z);
            }
            layoutManager2.LIZ();
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            Iterator it2 = ((ArrayList) layoutManager.LJII).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1665500tKj) it2.next()).aa(z);
            }
            layoutManager.LIZ();
        }
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIIJZLJL(String str) {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            Iterator it = ((ArrayList) layoutManager2.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1665500tKj) it.next()).onRenderFirstFrame(str);
            }
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            Iterator it2 = ((ArrayList) layoutManager.LJII).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1665500tKj) it2.next()).onRenderFirstFrame(str);
            }
        }
    }

    @Subscribe
    public final void onDismissInteractEvent(C0USY event) {
        InteractStickerLayoutManager layoutManager;
        List<InterfaceC1665500tKj> list;
        int i;
        InteractStickerLayoutManager layoutManager2;
        List<InterfaceC1665500tKj> list2;
        int i2;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        Iterator<T> it = this.y.iterator();
        if (!it.hasNext()) {
            InteractStickerContainer interactStickerContainer = this.q;
            if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null && (list2 = layoutManager2.LJII) != null) {
                for (Object obj : list2) {
                    if (obj instanceof View) {
                        View view = (View) obj;
                        if (z) {
                            i2 = 4;
                        } else {
                            i2 = 0;
                        }
                        view.setVisibility(i2);
                    }
                }
            }
            InteractStickerContainer interactStickerContainer2 = this.r;
            if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null && (list = layoutManager.LJII) != null) {
                for (Object obj2 : list) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        if (z) {
                            i = 4;
                        } else {
                            i = 0;
                        }
                        view2.setVisibility(i);
                    }
                }
                return;
            }
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        InteractStickerParent interactStickerParent;
        InteractStickerParent interactStickerParent2;
        InteractStickerParent interactStickerParent3;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        ToolsLogUtil.e(c418520GMl, "[InteractStickerWidget#onBindView]");
        EventBus.getDefault().register(this);
        if (view != null) {
            interactStickerParent = (InteractStickerParent) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        } else {
            interactStickerParent = null;
        }
        this.j = interactStickerParent;
        if (interactStickerParent != null) {
            interactStickerParent.setLayoutDirection(0);
        }
        Activity activityLJIILL = LJIILL();
        Intrinsics.checkNotNullExpressionValue(activityLJIILL, "getActivity(...)");
        ViewOnTouchListenerC1328590kZK viewOnTouchListenerC1328590kZK = new ViewOnTouchListenerC1328590kZK((FragmentActivity) activityLJIILL, this.y, this.i, this.k, this);
        this.n = viewOnTouchListenerC1328590kZK;
        InteractStickerParent interactStickerParent4 = this.j;
        if (interactStickerParent4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(interactStickerParent4, viewOnTouchListenerC1328590kZK);
        }
        InteractStickerParent interactStickerParent5 = this.j;
        if (interactStickerParent5 != null) {
            interactStickerParent5.setInteractStickerParams(this.i);
        }
        ToolsLogUtil.e(c418520GMl, "[InteractStickerWidget#initView]");
        if (StickerContainerOptResize.isOpen()) {
            LJJIJLIJ(1);
        } else {
            LJJIJLIJ(0);
        }
        LJJIJLIJ(2);
        LJJIJL();
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (interactStickerParent3 = this.j) != null) {
            interactStickerParent3.addView(interactStickerContainer);
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (interactStickerParent2 = this.j) != null) {
            interactStickerParent2.addView(interactStickerContainer2);
        }
        final InteractStickerContainer interactStickerContainer3 = this.q;
        if (interactStickerContainer3 != null) {
            TimonTransmit.android_view_View_post(interactStickerContainer3, new Runnable() { // from class: X.0tKl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    while (!this.a.p.isEmpty()) {
                        Function1 function1 = (Function1) ((ArrayDeque) this.a.p).poll();
                        if (function1 != null) {
                            function1.invoke(interactStickerContainer3);
                        }
                    }
                }
            });
        }
        final InteractStickerContainer interactStickerContainer4 = this.r;
        if (interactStickerContainer4 != null) {
            TimonTransmit.android_view_View_post(interactStickerContainer4, new Runnable() { // from class: X.0tKm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    while (!this.a.p.isEmpty()) {
                        Function1 function1 = (Function1) ((ArrayDeque) this.a.p).poll();
                        if (function1 != null) {
                            function1.invoke(interactStickerContainer4);
                        }
                    }
                }
            });
        }
        ToolsLogUtil.e(c418520GMl, "[InteractStickerWidget#initData]");
    }

    @Override // X.AbstractC1665450tKe
    public final void LJIJI(InteractStickerParams interactStickerParams) {
        C1665370tKW c1665370tKWLIZ;
        String str;
        C1665280tKN c1665280tKN;
        Video video;
        Aweme aweme;
        Video video2;
        float f;
        InterfaceC1654620t3B interfaceC1654620t3B;
        ToolsLogUtil.e(C418520GMl.LIZIZ, "[InteractStickerWidget#bindStickerParamsData]");
        this.i = interactStickerParams;
        if (interactStickerParams != null) {
            interactStickerParams.LJIIZILJ = this.f12774m;
        }
        if (interactStickerParams != null && (interfaceC1654620t3B = interactStickerParams.LJIILIIL) != null) {
            c1665370tKWLIZ = interfaceC1654620t3B.LIZ();
        } else {
            c1665370tKWLIZ = null;
        }
        Aweme aweme2 = this.D;
        if (aweme2 != null && (video = aweme2.getVideo()) != null && video.getWidth() > 0 && (aweme = this.D) != null && (video2 = aweme.getVideo()) != null && video2.getHeight() > 0) {
            float f2 = 0.0f;
            if (interactStickerParams != null) {
                if (c1665370tKWLIZ != null) {
                    f = c1665370tKWLIZ.LIZ;
                } else {
                    f = 0.0f;
                }
                interactStickerParams.LIZ = f;
                if (c1665370tKWLIZ != null) {
                    f2 = c1665370tKWLIZ.LIZIZ;
                }
                interactStickerParams.LIZIZ = f2;
            }
        } else {
            InterfaceC1673860tYD interfaceC1673860tYDLIZIZ = C1093580eSH.LIZIZ.LIZIZ();
            Aweme aweme3 = this.D;
            if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                str = c1665280tKN.LIZ;
            } else {
                str = null;
            }
            if (interfaceC1673860tYDLIZIZ.LJIIIIZZ(aweme3, str)) {
                float screenWidth = ScreenUtils.getScreenWidth(this.a);
                if (interactStickerParams != null) {
                    interactStickerParams.LIZ = screenWidth;
                    interactStickerParams.LIZIZ = (screenWidth / 9) * 16;
                }
            } else if (interactStickerParams != null) {
                interactStickerParams.LIZ = ScreenUtils.getScreenWidth(this.a);
                interactStickerParams.LIZIZ = interactStickerParams.LIZIZ;
            }
        }
        InteractStickerParent interactStickerParent = this.j;
        if (interactStickerParent != null) {
            interactStickerParent.setInteractStickerParams(interactStickerParams);
        }
        if (interactStickerParams != null) {
            Iterator it = ((ArrayList) this.y).iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw null;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        String str2;
        C09BC c09bc = (C09BC) obj;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerWidget#onChanged] kvData?.key ");
        Object obj2 = null;
        if (c09bc != null) {
            str = c09bc.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        if (c09bc == null || (str2 = c09bc.LIZ) == null) {
            return;
        }
        switch (str2.hashCode()) {
            case -1213045287:
                if (str2.equals("interact_sticker_video_data")) {
                    Object obj3 = c09bc.LIZIZ;
                    if (obj3 == null) {
                        obj3 = null;
                    }
                    List<? extends InteractStickerStruct> list = (List) obj3;
                    this.v = list;
                    LJIJJ(null, list);
                    break;
                }
                break;
            case -949174003:
                if (str2.equals("interact_sticker_aweme_data")) {
                    Object obj4 = c09bc.LIZIZ;
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    List<? extends InteractStickerStruct> list2 = (List) obj4;
                    this.u = list2;
                    LJIJJ(list2, null);
                    break;
                }
                break;
            case -328001721:
                if (str2.equals("interact_sticker_clear_data")) {
                    LJIJJLI();
                    break;
                }
                break;
            case -153749291:
                if (str2.equals("interact_sticker_data")) {
                    Object obj5 = c09bc.LIZIZ;
                    if (obj5 != null) {
                        obj2 = obj5;
                    }
                    InteractStickerParams interactStickerParams = (InteractStickerParams) obj2;
                    this.i = interactStickerParams;
                    LJIJI(interactStickerParams);
                    break;
                }
                break;
            case 1251543060:
                if (str2.equals("is_blur_cover")) {
                    Object obj6 = c09bc.LIZIZ;
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    if (((Boolean) obj6).booleanValue()) {
                        LJJJJI();
                    }
                    Object obj7 = c09bc.LIZIZ;
                    if (obj7 != null) {
                        obj2 = obj7;
                    }
                    this.A = (Boolean) obj2;
                    break;
                }
                break;
        }
    }

    public final void LJJIJLIJ(int i) {
        Float fValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        Context context;
        int screenWidth;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4 = null;
        if (i != 1) {
            if (i != 2) {
                LJJIL(null, null);
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InteractStickerWidget#createInteractStickerContainer] sticker position, 创建interact_stickers对齐容器，Width=");
                InteractStickerParams interactStickerParams = this.i;
                if (interactStickerParams != null) {
                    fValueOf3 = Float.valueOf(interactStickerParams.LIZ);
                } else {
                    fValueOf3 = null;
                }
                sb.append(fValueOf3);
                sb.append(", Height=");
                InteractStickerParams interactStickerParams2 = this.i;
                if (interactStickerParams2 != null) {
                    fValueOf4 = Float.valueOf(interactStickerParams2.LIZIZ);
                }
                sb.append(fValueOf4);
                sb.append(", hashtag text=");
                StickerUtils stickerUtils = StickerUtils.INSTANCE;
                Aweme aweme = this.D;
                stickerUtils.getClass();
                sb.append(StickerUtils.LJFF(aweme));
                ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                return;
            }
            InteractStickerParent interactStickerParent = this.j;
            if (interactStickerParent == null || (context = interactStickerParent.getContext()) == null) {
                context = this.a;
            }
            Intrinsics.checkNotNull(context);
            this.r = new InteractStickerContainer(context, null, 6);
            StickerUtils stickerUtils2 = StickerUtils.INSTANCE;
            Aweme aweme2 = this.D;
            stickerUtils2.getClass();
            NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme2);
            Context mContext = this.a;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            float fLJ = StickerUtils.LJ(normalTrackTimeStampLIZLLL, mContext);
            Context mContext2 = this.a;
            Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
            float fLIZJ = StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, mContext2);
            InteractStickerParams interactStickerParams3 = this.i;
            if (interactStickerParams3 != null) {
                screenWidth = (int) interactStickerParams3.LIZ;
            } else {
                screenWidth = ScreenUtils.getScreenWidth(this.a);
            }
            Integer numValueOf3 = Integer.valueOf(screenWidth);
            this.s = numValueOf3;
            Intrinsics.checkNotNull(numValueOf3);
            this.f12775t = Integer.valueOf((int) ((numValueOf3.intValue() * fLIZJ) / fLJ));
            InteractStickerContainer interactStickerContainer = this.r;
            if (interactStickerContainer != null) {
                Integer num = this.s;
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                Integer num2 = this.f12775t;
                Intrinsics.checkNotNull(num2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, num2.intValue());
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactStickerContainer, layoutParams);
            }
            InteractStickerParams interactStickerParams4 = this.i;
            if (interactStickerParams4 != null) {
                interactStickerParams4.LJIJ = this.l;
            }
            InteractStickerContainer interactStickerContainer2 = this.r;
            if (interactStickerContainer2 != null) {
                Integer num3 = this.s;
                Intrinsics.checkNotNull(num3);
                int iIntValue2 = num3.intValue();
                Integer num4 = this.f12775t;
                Intrinsics.checkNotNull(num4);
                interactStickerContainer2.LIZJ(interactStickerParams4, new C1665620tKv(iIntValue2, num4.intValue(), 0, 0), new ALambdaS859S0100000_28(this, 637));
            }
            InteractStickerContainer interactStickerContainer3 = this.r;
            if (interactStickerContainer3 != null) {
                interactStickerContainer3.setId(R.id.j24);
                SceneContextHookUtil.setViewInvokePoint(interactStickerContainer3, "com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget.createInteractStickerContainer()");
            }
            C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[InteractStickerWidget#createInteractStickerContainer] sticker position, 创建global容器 globalWidth=");
            if (normalTrackTimeStampLIZLLL != null) {
                fValueOf2 = Float.valueOf(normalTrackTimeStampLIZLLL.getGlobalWidth());
            } else {
                fValueOf2 = null;
            }
            sb2.append(fValueOf2);
            sb2.append(", globalHeight=");
            if (normalTrackTimeStampLIZLLL != null) {
                fValueOf4 = Float.valueOf(normalTrackTimeStampLIZLLL.getGlobalHeight());
            }
            sb2.append(fValueOf4);
            sb2.append(", containerWidth=");
            sb2.append(this.s);
            sb2.append(", containerHeight=");
            sb2.append(this.f12775t);
            sb2.append(", flash text=");
            sb2.append(StickerUtils.LIZIZ(this.D));
            sb2.append(", hashtag text=");
            sb2.append(StickerUtils.LJFF(this.D));
            sb2.append('}');
            ToolsLogUtil.d(c418520GMl2, StringBuilderCache.release(sb2));
            return;
        }
        if (!LJJIZ() && !C1093580eSH.LIZIZ.LIZIZ().LJI(this.D)) {
            InteractStickerParams interactStickerParams5 = this.i;
            if (interactStickerParams5 != null) {
                numValueOf = Integer.valueOf((int) interactStickerParams5.LIZ);
            } else {
                numValueOf = null;
            }
            InteractStickerParams interactStickerParams6 = this.i;
            if (interactStickerParams6 != null) {
                numValueOf2 = Integer.valueOf((int) interactStickerParams6.LIZIZ);
            } else {
                numValueOf2 = null;
            }
            LJJIL(numValueOf, numValueOf2);
        } else {
            LJJIL(null, null);
        }
        C418520GMl c418520GMl3 = C418520GMl.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[InteractStickerWidget#createInteractStickerContainer] sticker position, 创建InterStickerContainer对齐容器，Width=");
        InteractStickerParams interactStickerParams7 = this.i;
        if (interactStickerParams7 != null) {
            fValueOf = Float.valueOf(interactStickerParams7.LIZ);
        } else {
            fValueOf = null;
        }
        sb3.append(fValueOf);
        sb3.append(", Height=");
        InteractStickerParams interactStickerParams8 = this.i;
        if (interactStickerParams8 != null) {
            fValueOf4 = Float.valueOf(interactStickerParams8.LIZIZ);
        }
        sb3.append(fValueOf4);
        sb3.append(", hashtag text=");
        StickerUtils stickerUtils3 = StickerUtils.INSTANCE;
        Aweme aweme3 = this.D;
        stickerUtils3.getClass();
        sb3.append(StickerUtils.LJFF(aweme3));
        ToolsLogUtil.d(c418520GMl3, StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC1328600kZL
    public final void LJ(int i, MotionEvent motionEvent) {
        InterfaceC1666960tN5 interfaceC1666960tN5;
        Aweme aweme = this.D;
        if (aweme != null && aweme.isMeteor() && Intrinsics.areEqual(this.A, Boolean.TRUE)) {
            return;
        }
        Iterator it = ((ArrayList) this.y).iterator();
        if (!it.hasNext()) {
            InteractStickerParams interactStickerParams = this.i;
            if (interactStickerParams != null && (interfaceC1666960tN5 = interactStickerParams.LJIILJJIL) != null) {
                interfaceC1666960tN5.handleDoubleClick(motionEvent);
                return;
            }
            return;
        }
        it.next().getClass();
        throw null;
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIJIIJIL(String modeName, boolean z) {
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        for (StickerCleanMode stickerCleanMode : StickerCleanMode.values()) {
            if (Intrinsics.areEqual(stickerCleanMode.name(), modeName)) {
                ALambdaS101S0110000_33 aLambdaS101S0110000_33 = new ALambdaS101S0110000_33(stickerCleanMode, z, 4);
                InteractStickerContainer interactStickerContainer = this.q;
                if (interactStickerContainer != null) {
                    aLambdaS101S0110000_33.invoke(interactStickerContainer);
                } else {
                    ((ArrayDeque) this.p).offer(aLambdaS101S0110000_33);
                }
                InteractStickerContainer interactStickerContainer2 = this.r;
                if (interactStickerContainer2 != null) {
                    aLambdaS101S0110000_33.invoke(interactStickerContainer2);
                    return;
                } else {
                    ((ArrayDeque) this.p).offer(aLambdaS101S0110000_33);
                    return;
                }
            }
        }
    }

    public final void LJJIL(Integer num, Integer num2) {
        Context context;
        int iIntValue;
        int screenWidth;
        int screenWidth2;
        InteractStickerParent interactStickerParent = this.j;
        if (interactStickerParent == null || (context = interactStickerParent.getContext()) == null) {
            context = this.a;
        }
        Intrinsics.checkNotNull(context);
        InteractStickerContainer interactStickerContainer = new InteractStickerContainer(context, null, 6);
        this.q = interactStickerContainer;
        int iIntValue2 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactStickerContainer, layoutParams);
        InteractStickerParams interactStickerParams = this.i;
        if (interactStickerParams != null) {
            interactStickerParams.LJIJ = this.l;
        }
        InteractStickerContainer interactStickerContainer2 = this.q;
        if (interactStickerContainer2 != null) {
            if (interactStickerParams != null) {
                screenWidth = (int) interactStickerParams.LIZ;
            } else {
                screenWidth = ScreenUtils.getScreenWidth(this.a);
            }
            InteractStickerParams interactStickerParams2 = this.i;
            if (interactStickerParams2 != null) {
                screenWidth2 = (int) interactStickerParams2.LIZIZ;
            } else {
                screenWidth2 = ScreenUtils.getScreenWidth(this.a);
            }
            interactStickerContainer2.LIZJ(interactStickerParams, new C1665620tKv(screenWidth, screenWidth2, 0, 0), new ALambdaS859S0100000_28(this, 638));
        }
        InteractStickerContainer interactStickerContainer3 = this.q;
        if (interactStickerContainer3 != null) {
            interactStickerContainer3.setId(R.id.l3n);
            SceneContextHookUtil.setViewInvokePoint(interactStickerContainer3, "com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget.createInteractStickerContainer()");
        }
    }

    @Override // X.AbstractC1665450tKe
    public final void LJIJJ(List<? extends InteractStickerStruct> list, List<? extends InteractStickerStruct> list2) {
        Integer numValueOf;
        Integer numValueOf2;
        List listEmptyList;
        Integer numValueOf3;
        InteractStickerParent interactStickerParent;
        InteractStickerParent interactStickerParent2;
        Integer numValueOf4;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerWidget#bindStickersData] newAwemeList.size ");
        Integer numValueOf5 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" newVideoList.size ");
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        if (list != null) {
            listEmptyList = CollectionsKt___CollectionsKt.sortedWith(list, ComparisonsKt__ComparisonsKt.compareBy(new ALambdaS917S0100000_33(this, 610), AFLambdaS391S0000000_33.get$arr$(243)));
        } else {
            listEmptyList = null;
        }
        ArrayList<InteractStickerStruct> arrayList = this.w;
        if (list2 == null) {
            list2 = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(list2);
        ArrayList<InteractStickerStruct> arrayList2 = this.w;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList2.addAll(listEmptyList);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[InteractStickerWidget#bindStickersData] sticker position, interactNew # bindStickersData, child count: ");
        InteractStickerParent interactStickerParent3 = this.j;
        if (interactStickerParent3 != null) {
            numValueOf3 = Integer.valueOf(interactStickerParent3.getChildCount());
        } else {
            numValueOf3 = null;
        }
        sb2.append(numValueOf3);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb2));
        InteractStickerContainer interactStickerContainer = this.q;
        if (interactStickerContainer != null && (interactStickerParent2 = this.j) != null && interactStickerParent2.indexOfChild(interactStickerContainer) == -1) {
            InteractStickerParent interactStickerParent4 = this.j;
            if (interactStickerParent4 != null) {
                interactStickerParent4.addView(interactStickerContainer);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[InteractStickerWidget#bindStickersData] sticker position, interactNew # addContainer, interactStickerContainer, child count: ");
            InteractStickerParent interactStickerParent5 = this.j;
            if (interactStickerParent5 != null) {
                numValueOf4 = Integer.valueOf(interactStickerParent5.getChildCount());
            } else {
                numValueOf4 = null;
            }
            sb3.append(numValueOf4);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb3));
        }
        InteractStickerContainer interactStickerContainer2 = this.r;
        if (interactStickerContainer2 != null && (interactStickerParent = this.j) != null && interactStickerParent.indexOfChild(interactStickerContainer2) == -1) {
            InteractStickerParent interactStickerParent6 = this.j;
            if (interactStickerParent6 != null) {
                interactStickerParent6.addView(interactStickerContainer2);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[InteractStickerWidget#bindStickersData] sticker position, interactNew # addContainer, globalInteractStickerContainer, child count: ");
            InteractStickerParent interactStickerParent7 = this.j;
            if (interactStickerParent7 != null) {
                numValueOf5 = Integer.valueOf(interactStickerParent7.getChildCount());
            }
            sb4.append(numValueOf5);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb4));
        }
        LJJIJL();
    }

    public final void LJJJIL(InteractStickerContainer interactStickerContainer, Integer num, Integer num2) {
        FrameLayout.LayoutParams layoutParams;
        int iIntValue;
        FrameLayout.LayoutParams layoutParams2;
        int iIntValue2;
        int iIntValue3 = -1;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (C1093580eSH.LIZIZ.LIZIZ().LJI(this.D)) {
            if (interactStickerContainer != null) {
                ViewGroup.LayoutParams layoutParams4 = interactStickerContainer.getLayoutParams();
                if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    layoutParams2.width = iIntValue2;
                    if (num2 != null) {
                        iIntValue3 = num2.intValue();
                    }
                    layoutParams2.height = iIntValue3;
                    layoutParams3 = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactStickerContainer, layoutParams3);
                return;
            }
            return;
        }
        if (interactStickerContainer != null) {
            layoutParams3 = interactStickerContainer.getLayoutParams();
        }
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            layoutParams.width = iIntValue;
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            }
            layoutParams.height = iIntValue3;
        }
    }

    @Override // X.AbstractC1665450tKe
    public final void LJJIJ(int[] videoRecLocation, int i, Integer num, Aweme aweme) {
        int screenWidth;
        int screenHeight;
        float fIntValue;
        int screenWidth2;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Object parent;
        View view;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(videoRecLocation, "videoRecLocation");
        Integer numValueOf2 = null;
        if (!LJJIZ() && !C1093580eSH.LIZIZ.LIZIZ().LJI(this.D)) {
            InteractStickerContainer interactStickerContainer = this.q;
            InteractStickerParams interactStickerParams = this.i;
            if (interactStickerParams != null) {
                numValueOf = Integer.valueOf((int) interactStickerParams.LIZ);
            } else {
                numValueOf = null;
            }
            InteractStickerParams interactStickerParams2 = this.i;
            if (interactStickerParams2 != null) {
                numValueOf2 = Integer.valueOf((int) interactStickerParams2.LIZIZ);
            }
            LJJJIL(interactStickerContainer, numValueOf, numValueOf2);
        } else {
            LJJJIL(this.q, null, null);
        }
        StickerUtils stickerUtils = StickerUtils.INSTANCE;
        Aweme aweme2 = this.D;
        stickerUtils.getClass();
        NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme2);
        Context mContext = this.a;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        float fLJ = StickerUtils.LJ(normalTrackTimeStampLIZLLL, mContext);
        Context mContext2 = this.a;
        Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
        float fLIZJ = StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, mContext2);
        InteractStickerParams interactStickerParams3 = this.i;
        if (interactStickerParams3 != null) {
            screenWidth = (int) interactStickerParams3.LIZ;
        } else {
            screenWidth = ScreenUtils.getScreenWidth(this.a);
        }
        Integer numValueOf3 = Integer.valueOf(screenWidth);
        this.s = numValueOf3;
        Intrinsics.checkNotNull(numValueOf3);
        Integer numValueOf4 = Integer.valueOf((int) ((numValueOf3.intValue() * fLIZJ) / fLJ));
        this.f12775t = numValueOf4;
        LJJJIL(this.r, this.s, numValueOf4);
        LJJIJIL();
        Integer num2 = this.f12775t;
        if (num2 != null) {
            screenHeight = num2.intValue();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(this.a);
        }
        if (StickerContainerGlobalResize.isOpen()) {
            int[] iArr = new int[2];
            InteractStickerParent interactStickerParent = this.j;
            if (interactStickerParent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(interactStickerParent, iArr);
            }
            int iIntValue = ((Number) new Pair(Integer.valueOf(videoRecLocation[2] - videoRecLocation[0]), Integer.valueOf(videoRecLocation[3] - videoRecLocation[1])).getSecond()).intValue();
            int i2 = videoRecLocation[1];
            float f = -(((screenHeight * 0.5f) - i2) - (iIntValue * 0.5f));
            int[] iArr2 = new int[2];
            InteractStickerContainer interactStickerContainer2 = this.r;
            if (interactStickerContainer2 != null) {
                parent = interactStickerContainer2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
            }
            fIntValue = f - iArr2[1];
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InteractStickerWidget#setGlobalContainerBottom] sticker position, 设置global容器中心点, resultTopMargin=");
            sb.append(fIntValue);
            sb.append(", globalInteractStickerContainerHeight=");
            sb.append(this.f12775t);
            sb.append(", videoRecHeight=");
            sb.append(iIntValue);
            sb.append(", videoRecTop=");
            sb.append(i2);
            sb.append(", ViewPagerHeight=");
            sb.append(num);
            sb.append(", flash text=");
            sb.append(StickerUtils.LIZIZ(aweme));
            sb.append(", hashtag text=");
            sb.append(StickerUtils.LJFF(aweme));
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        } else if (i != 0 && num != null) {
            InteractStickerParams interactStickerParams4 = this.i;
            if (interactStickerParams4 != null) {
                screenWidth2 = (int) interactStickerParams4.LIZIZ;
            } else {
                screenWidth2 = ScreenUtils.getScreenWidth(this.a);
            }
            fIntValue = ((num.intValue() * 0.5f) - (screenWidth2 * 0.5f)) - i;
            C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[InteractStickerWidget#setGlobalContainerBottom] sticker position, 设置global容器的中心点，resultTopMargin=");
            sb2.append(fIntValue);
            sb2.append(", bottomMargin=");
            sb2.append(i);
            sb2.append(", containerHeight=");
            sb2.append(screenHeight);
            sb2.append(", videoRecHeight=");
            sb2.append(screenWidth2);
            sb2.append(", ViewPagerHeight=");
            sb2.append(num);
            sb2.append(", flash text=");
            sb2.append(StickerUtils.LIZIZ(aweme));
            sb2.append(", hashtag text=");
            sb2.append(StickerUtils.LJFF(aweme));
            ToolsLogUtil.d(c418520GMl2, StringBuilderCache.release(sb2));
        } else {
            fIntValue = 0.0f;
        }
        InteractStickerContainer interactStickerContainer3 = this.r;
        if (interactStickerContainer3 != null) {
            layoutParams = interactStickerContainer3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.topMargin = (int) fIntValue;
        }
        C418520GMl c418520GMl3 = C418520GMl.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[InteractStickerWidget#setGlobalContainerBottom] sticker position, 最终global容器的中心点 resultTopMargin=");
        sb3.append(fIntValue);
        sb3.append(", bottomMargin=");
        sb3.append(i);
        sb3.append(", containerHeight=");
        sb3.append(screenHeight);
        sb3.append("ViewPagerHeight=");
        sb3.append(num);
        sb3.append(", flash text=");
        sb3.append(StickerUtils.LIZIZ(aweme));
        sb3.append(", hashtag text=");
        sb3.append(StickerUtils.LJFF(aweme));
        ToolsLogUtil.d(c418520GMl3, StringBuilderCache.release(sb3));
        LJJIJIL();
    }
}
