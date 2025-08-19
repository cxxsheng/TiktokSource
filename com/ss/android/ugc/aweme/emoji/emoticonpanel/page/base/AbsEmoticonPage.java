package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base;

import X.AbstractC1739910vGk;
import X.AbstractC1740450vHc;
import X.C0MDJ;
import X.C1474605jB;
import X.C1734480v7z;
import X.C1737600vD1;
import X.C1738050vDk;
import X.C1739780vGX;
import X.C1739850vGe;
import X.C1739970vGq;
import X.C1740240vHH;
import X.C1740490vHg;
import X.C1740520vHj;
import X.C1740530vHk;
import X.C1740750vI6;
import X.C1741150vIk;
import X.C1741200vIp;
import X.C1742040vKB;
import X.InterfaceC1740400vHX;
import X.InterfaceC1741420vJB;
import Y.ACListenerS57S0100000_20;
import Y.ASListenerS10S0200000_34;
import Y.ATListenerS454S0200000_34;
import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmotionPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmotionPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.event.PanelHeightMode;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiPanelFpsTrackSettings;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelHeightSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMFixUpEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public abstract class AbsEmoticonPage<T extends AbstractC1739910vGk> implements InterfaceC1741420vJB, IEmojiType {
    public final EmoticonPanelVM LIZ;
    public final T LIZIZ;
    public final EmojiChooseParams LIZJ;
    public final CoroutineScope LIZLLL;
    public View LJ;
    public C1740240vHH LJFF;
    public RecyclerView LJI;
    public InterfaceC1740400vHX LJII;
    public ViewStub LJIIIIZZ;
    public C1739850vGe LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public boolean LJIIL;
    public Job LJIILIIL;
    public float LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public int LJIJ;
    public final Lazy LJIJI;
    public int LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public int LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final String LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final Emoji LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1741420vJB
    public final int LJII() {
        return 3;
    }

    public abstract InterfaceC1740400vHX LJIIIZ(Context context);

    public int LJIIJJI() {
        return R.layout.__res_0x7f0d0f74;
    }

    public abstract int LJIIL();

    public int LJIILLIIL() {
        return 16;
    }

    public abstract int LJIIZILJ();

    public void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final long getResourceId() {
        return this.LIZIZ.getResourceId();
    }

    public final String LJIILIIL() {
        Object value = this.LJIJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final C1739850vGe LJIILL() {
        C1739850vGe c1739850vGe = this.LJIIIZ;
        if (c1739850vGe != null) {
            return c1739850vGe;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageViewParams");
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page-emojiTypeKey=");
        sb.append(LIZJ());
        return StringBuilderCache.release(sb);
    }

    public void LJIJJLI() {
        if (this.LJIILIIL != null) {
            return;
        }
        this.LJIILIIL = FlowKt.launchIn(FlowKt.onEach(FlowKt.drop(this.LIZIZ.LJFF, 1), new AbsEmoticonPage$observeUIState$1(this, null)), this.LIZLLL);
    }

    public void LJIL() {
        InterfaceC1740400vHX interfaceC1740400vHX;
        C1739850vGe c1739850vGeLJJIJ = LJJIJ(this.LIZ.LJIJJ);
        Intrinsics.checkNotNullParameter(c1739850vGeLJJIJ, "<set-?>");
        this.LJIIIZ = c1739850vGeLJJIJ;
        C1740240vHH c1740240vHH = this.LJFF;
        if (c1740240vHH != null) {
            C1739850vGe pageViewParams = LJIILL();
            Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
            c1740240vHH.LIZJ = pageViewParams;
            c1740240vHH.LIZIZ();
        }
        RecyclerView recyclerView = this.LJI;
        if (recyclerView != null && (interfaceC1740400vHX = this.LJII) != null) {
            interfaceC1740400vHX.LLILZ(recyclerView, false, true, LJIILL());
        }
    }

    public void LJJII() {
        this.LIZIZ.LJ = false;
        if (this.LIZ.LJIIJ.getValue().booleanValue()) {
            this.LIZ.LJIIJ.setValue(Boolean.FALSE);
        }
        EmojiBusinessMobHelper.LIZIZ();
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(LIZIZ()), LIZJ(), Long.valueOf(getResourceId()));
    }

    public final HashMap<String, String> LJIILJJIL() {
        String str;
        Integer numValueOf;
        String strValueOf;
        String str2;
        String convId;
        HashMap<String, String> map = new HashMap<>();
        if (this.LIZJ.isIMHalfScreen) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        Integer numValueOf2 = Integer.valueOf(LIZIZ());
        Emoji emojiLIZLLL = LIZLLL();
        Long toUserId = null;
        if (emojiLIZLLL != null) {
            numValueOf = Integer.valueOf(emojiLIZLLL.getStickerType());
        } else {
            numValueOf = null;
        }
        String strLJII = EmojiBusinessMobHelper.LJII(numValueOf2, numValueOf);
        map.put("enter_from", str);
        String str3 = "";
        if (strLJII == null) {
            strLJII = "";
        }
        map.put("tab_name", strLJII);
        EmojiExtParams emojiExtParams = this.LIZJ.extParams;
        if (emojiExtParams != null && (convId = emojiExtParams.getConvId()) != null) {
            str3 = convId;
        }
        map.put("conversation_id", str3);
        EmojiExtParams emojiExtParams2 = this.LIZJ.extParams;
        if (emojiExtParams2 != null && Intrinsics.areEqual(emojiExtParams2.isGroupChat(), Boolean.TRUE)) {
            strValueOf = "0";
            str2 = "group";
        } else {
            EmojiExtParams emojiExtParams3 = this.LIZJ.extParams;
            if (emojiExtParams3 != null) {
                toUserId = emojiExtParams3.getToUserId();
            }
            strValueOf = String.valueOf(toUserId);
            str2 = "private";
        }
        map.put("chat_type", str2);
        map.put("to_user_id", strValueOf);
        return map;
    }

    public final void LJJI() {
        Object objCreateFailure;
        try {
            CoroutineScopeKt.cancel$default(this.LIZLLL, null, 1, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.emo1.pag.ba.abs72", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMLog.LIZLLL(LJIILIIL(), "onDestroy-cancel error", thM1869exceptionOrNullimpl);
        }
        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
        if (interfaceC1740400vHX != null) {
            interfaceC1740400vHX.LLIIJI(new ArrayList(), true);
            RecyclerView recyclerView = this.LJI;
            if (recyclerView != null) {
                recyclerView.setAdapter(null);
            }
        }
        this.LIZIZ.LJIIIZ();
        EventBusWrapper.unregister(this);
    }

    public void LJJIFFI() {
        RecyclerView recyclerView;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView recyclerView2;
        LinearLayoutManager linearLayoutManager2;
        int iFindFirstVisibleItemPosition2;
        int iFindLastVisibleItemPosition2;
        C1739780vGX c1739780vGX;
        RecyclerView.Adapter adapter;
        C1739780vGX c1739780vGX2;
        LinearLayoutManager linearLayoutManager3;
        int iFindFirstVisibleItemPosition3;
        int iFindLastVisibleItemPosition3;
        String strLJIILIIL = LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected,uiState=");
        sb.append(this.LIZIZ.LJFF);
        IMLog.LIZIZ(strLJIILIIL, StringBuilderCache.release(sb));
        this.LIZIZ.LJ = true;
        if (this.LJ != null && !this.LJIIL) {
            LJIIJ("initOpt fallback");
        }
        if (!(this instanceof SmallEmotionPage)) {
            RecyclerView recyclerView3 = this.LJI;
            if (recyclerView3 != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                if ((layoutManager instanceof WrapGridLayoutManager) && (iFindFirstVisibleItemPosition3 = (linearLayoutManager3 = (LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition3 = linearLayoutManager3.findLastVisibleItemPosition())) {
                    while (true) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView3.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition3);
                        if (viewHolderFindViewHolderForLayoutPosition instanceof BigEmoticonHolder) {
                            this.LIZIZ.LJIIIIZZ(iFindFirstVisibleItemPosition3, ((BigEmoticonHolder) viewHolderFindViewHolderForLayoutPosition).c, false);
                        }
                        if (iFindFirstVisibleItemPosition3 == iFindLastVisibleItemPosition3) {
                            break;
                        } else {
                            iFindFirstVisibleItemPosition3++;
                        }
                    }
                }
            }
        } else if (ABIMEmojiMobOpt.LIZ() && (recyclerView = this.LJI) != null) {
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if ((layoutManager2 instanceof WrapGridLayoutManager) && (iFindFirstVisibleItemPosition = (linearLayoutManager = (LinearLayoutManager) layoutManager2).findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition2 = recyclerView.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                    if (viewHolderFindViewHolderForLayoutPosition2 instanceof SmallEmoticonHolder) {
                        this.LIZIZ.LJIIIIZZ(iFindFirstVisibleItemPosition, ((SmallEmoticonHolder) viewHolderFindViewHolderForLayoutPosition2).c, true);
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
        }
        if ((this instanceof SelfEmotionPage) && (recyclerView2 = this.LJI) != null) {
            RecyclerView.LayoutManager layoutManager3 = recyclerView2.getLayoutManager();
            if ((layoutManager3 instanceof WrapGridLayoutManager) && (iFindFirstVisibleItemPosition2 = (linearLayoutManager2 = (LinearLayoutManager) layoutManager3).findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition2 = linearLayoutManager2.findLastVisibleItemPosition())) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition3 = recyclerView2.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition2);
                    RecyclerView.Adapter adapter2 = null;
                    if (viewHolderFindViewHolderForLayoutPosition3 instanceof C1737600vD1) {
                        RecyclerView recyclerView4 = this.LJI;
                        if (recyclerView4 != null) {
                            adapter = recyclerView4.getAdapter();
                        } else {
                            adapter = null;
                        }
                        if ((adapter instanceof C1739780vGX) && (c1739780vGX2 = (C1739780vGX) adapter) != null) {
                            int i = C1739780vGX.G;
                            c1739780vGX2.LLLZZ(null);
                        }
                    } else if (viewHolderFindViewHolderForLayoutPosition3 instanceof BigEmoticonHolder) {
                        RecyclerView recyclerView5 = this.LJI;
                        if (recyclerView5 != null) {
                            adapter2 = recyclerView5.getAdapter();
                        }
                        if ((adapter2 instanceof C1739780vGX) && (c1739780vGX = (C1739780vGX) adapter2) != null) {
                            c1739780vGX.LLLZZ((BigEmoticonHolder) viewHolderFindViewHolderForLayoutPosition3);
                        }
                    }
                    if (iFindFirstVisibleItemPosition2 == iFindLastVisibleItemPosition2) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition2++;
                    }
                }
            }
        }
        this.LIZIZ.LJIILL("onPageSelected");
    }

    @Override // X.InterfaceC1741420vJB
    public final void LIZ(boolean z) {
        this.LIZ.LJFF.tryEmit(new C1741150vIk(this, C1742040vKB.LIZIZ));
    }

    public final void LJJIIJZLJL(View view) {
        Context context;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener(this) { // from class: X.0vGn
            public final /* synthetic */ AbsEmoticonPage<T> a;

            {
                this.a = this;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJJIIZ(true);
                this.a.LJIILJJIL = e.getRawY();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                AbsEmoticonPage<T> absEmoticonPage = this.a;
                PanelHeightMode panelHeightMode = absEmoticonPage.LIZ.LJIIZILJ;
                PanelHeightMode panelHeightMode2 = PanelHeightMode.NORMAL;
                if (panelHeightMode == panelHeightMode2) {
                    IMLog.LIZIZ("UP-EMOJI-PANEL", "from normal to higher");
                    EmoticonPanelVM emoticonPanelVM = absEmoticonPage.LIZ;
                    PanelHeightMode panelHeightMode3 = PanelHeightMode.HIGHER;
                    emoticonPanelVM.LJFF(panelHeightMode3);
                    EventBusWrapper.post(new C1734480v7z(panelHeightMode3, Integer.valueOf(absEmoticonPage.LIZ.LJIJ), true));
                    Lazy lazy = EmojiBusinessMobHelper.LIZ;
                    EmojiBusinessMobHelper.LJIL("click_handle_to_up", absEmoticonPage.LJIILJJIL());
                    return true;
                }
                IMLog.LIZIZ("UP-EMOJI-PANEL", "from higher to normal");
                absEmoticonPage.LIZ.LJFF(panelHeightMode2);
                EventBusWrapper.post(new C1734480v7z(panelHeightMode2, Integer.valueOf(absEmoticonPage.LIZJ.panelHeight), true));
                absEmoticonPage.LIZ.getClass();
                Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
                EmojiBusinessMobHelper.LJIL("click_handle_to_down", absEmoticonPage.LJIILJJIL());
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                this.a.LJIIIIZZ(e2, true);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                AbsEmoticonPage<T> absEmoticonPage = this.a;
                PanelHeightMode panelHeightMode = absEmoticonPage.LIZ.LJIIZILJ;
                if (panelHeightMode == PanelHeightMode.NORMAL) {
                    absEmoticonPage.LJIILL = absEmoticonPage.LIZJ.panelHeight;
                } else if (panelHeightMode == PanelHeightMode.HIGHER) {
                    absEmoticonPage.LJIILL = IMEmojiPanelHeightSetting.LIZ();
                }
                float rawY = this.a.LJIILJJIL - e2.getRawY();
                int i = this.a.LJIILL + ((int) rawY);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initialY = ");
                sb.append(this.a.LJIILJJIL);
                sb.append(", e2.rawY = ");
                sb.append(e2.getRawY());
                sb.append(", dy = ");
                sb.append(rawY);
                sb.append("， initialPanelHeight = ");
                sb.append(this.a.LJIILL);
                sb.append(", distanceY = ");
                sb.append(f2);
                sb.append(", onScroll targetHeight = ");
                sb.append(i);
                IMLog.LIZIZ("UP-EMOJI-PANEL", StringBuilderCache.release(sb));
                if (rawY > 0.0f) {
                    AbsEmoticonPage<T> absEmoticonPage2 = this.a;
                    absEmoticonPage2.LJIILLIIL = true;
                    int i2 = absEmoticonPage2.LIZ.LJIJ;
                    if (i > i2) {
                        i = i2;
                    }
                    EventBusWrapper.post(new C1734480v7z(PanelHeightMode.VARIABLE, Integer.valueOf(i), false));
                } else if (rawY < 0.0f) {
                    AbsEmoticonPage<T> absEmoticonPage3 = this.a;
                    absEmoticonPage3.LJIIZILJ = true;
                    int i3 = absEmoticonPage3.LIZJ.panelHeight;
                    if (i < i3) {
                        i = i3;
                    }
                    absEmoticonPage3.LIZ.getClass();
                    EventBusWrapper.post(new C1734480v7z(PanelHeightMode.VARIABLE, Integer.valueOf(i), false));
                }
                this.a.LJIJ = i;
                return true;
            }
        });
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS454S0200000_34(this, gestureDetector, 0));
        }
    }

    public final void LJJIIZ(boolean z) {
        Lazy lazy = IMFixUpEmojiPanelUp.LIZ;
        if (((Number) IMFixUpEmojiPanelUp.LIZ.getValue()).intValue() == 1) {
            this.LIZ.LJIILL.setValue(Boolean.valueOf(z));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFirstFrame(C1740750vI6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: X.0vHW
            public final /* synthetic */ AbsEmoticonPage<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                this.LIZ.LIZ.LJIIJ.setValue(Boolean.FALSE);
                this.LIZ.LJIIJ("initView-firstFrame-init");
                return false;
            }
        });
    }

    @Override // X.InterfaceC1741420vJB
    public int LJ(int i) {
        if (i == 0 && ABIMEmojiOrderSetting.LIZLLL()) {
            Integer num = (Integer) ABIMEmojiOrderSetting.LIZIZ().get(Integer.valueOf(getSortType()));
            if (num != null) {
                return num.intValue();
            }
            return LJIIZILJ();
        }
        return LJIIZILJ();
    }

    public final void LJIIJ(String str) {
        if (this.LJIIL) {
            return;
        }
        if (Intrinsics.areEqual(this.LIZIZ.LJFF.getValue().LIZ, C1740490vHg.LIZ)) {
            IMLog.i(LJIILIIL(), "tryLoadOnInitView");
            this.LIZIZ.LJIILJJIL("initView", null);
        }
        LJJIIJ(str);
        LJIJJLI();
        this.LJIIL = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbsEmoticonPage)) {
            return false;
        }
        AbsEmoticonPage absEmoticonPage = (AbsEmoticonPage) obj;
        if (LIZIZ() == absEmoticonPage.LIZIZ() && Intrinsics.areEqual(LIZJ(), absEmoticonPage.LIZJ()) && getResourceId() == absEmoticonPage.getResourceId()) {
            return true;
        }
        return false;
    }

    public void LJIJI(View view) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJI = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJII = LJIIIZ(C1741200vIp.LIZ(context));
        if (((Boolean) EmojiPanelFpsTrackSettings.LIZ.getValue()).booleanValue() && (recyclerView = this.LJI) != null) {
            C1738050vDk c1738050vDk = (C1738050vDk) this.LJIJJLI.getValue();
            FpsTracer fpsTracer = (FpsTracer) this.LJIL.getValue();
            c1738050vDk.getClass();
            Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
            recyclerView.addOnScrollListener(new ASListenerS10S0200000_34(fpsTracer, c1738050vDk, 1));
        }
    }

    public void LJJIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1739970vGq value = this.LIZIZ.LJFF.getValue();
        String strLJIILIIL = LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderUI,source=");
        sb.append(source);
        sb.append(",pageStatus=");
        sb.append(value.LIZ);
        IMLog.LIZIZ(strLJIILIIL, StringBuilderCache.release(sb));
        AbstractC1740450vHc abstractC1740450vHc = value.LIZ;
        if (abstractC1740450vHc instanceof C1740530vHk) {
            LJJIII(source, value);
        } else if (abstractC1740450vHc instanceof C1740520vHj) {
            LJJIIZI(true, true);
        } else {
            LJJIIZI(true, true);
        }
    }

    public C1739850vGe LJJIJ(int i) {
        int iLIZJ;
        float f;
        EmoticonPanelVM emoticonPanelVM = this.LIZ;
        EmojiChooseParams emojiChooseParams = emoticonPanelVM.LIZIZ;
        if (!emojiChooseParams.isPadMode || (iLIZJ = emojiChooseParams.screenWidthInject) <= 0) {
            iLIZJ = emoticonPanelVM.LIZJ();
        }
        boolean z = this.LIZJ.isLandscape;
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        int iLIZLLL = EmojiColumnsHelper.LIZLLL(iLIZJ, i);
        if (iLIZLLL <= 0) {
            iLIZLLL = 4;
        }
        this.LIZIZ.LIZLLL = iLIZLLL;
        if (z) {
            f = 32.0f;
        } else {
            f = 16.0f;
        }
        C1739850vGe c1739850vGe = new C1739850vGe(iLIZLLL, iLIZJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiTypeKey:");
        sb.append(this.LIZIZ.LIZJ());
        sb.append(",params= ");
        sb.append(c1739850vGe);
        IMLog.i(StringBuilderCache.release(sb));
        return c1739850vGe;
    }

    @Override // X.InterfaceC1741420vJB
    public void LJFF(boolean z, ImageView redDot) {
        Intrinsics.checkNotNullParameter(redDot, "redDot");
        ViewExtensionKt.LJFF(redDot);
    }

    public final void LJIJ(boolean z, boolean z2) {
        C1740240vHH c1740240vHH;
        View view;
        View view2 = this.LJIIJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (z && (view = this.LJIIJJI) != null) {
            view.setVisibility(0);
        }
        if (z2 && (c1740240vHH = this.LJFF) != null) {
            if (c1740240vHH.LJIIJJI || c1740240vHH.LJIIL) {
                c1740240vHH.LIZ.setVisibility(0);
                if (c1740240vHH.LJIIJJI) {
                    c1740240vHH.LJ.setVisibility(0);
                }
                if (c1740240vHH.LJIIL) {
                    c1740240vHH.LJFF.setVisibility(0);
                }
            }
        }
    }

    public void LJJIII(String source, C1739970vGq uiState) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        LJIJ(true, true);
        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
        if (interfaceC1740400vHX != null) {
            interfaceC1740400vHX.LLIIJI(uiState.LIZIZ, true);
            RecyclerView recyclerView = this.LJI;
            Intrinsics.checkNotNull(recyclerView);
            interfaceC1740400vHX.LLILZ(recyclerView, false, false, LJIILL());
        }
    }

    public final void LJJIIZI(boolean z, boolean z2) {
        C1740240vHH c1740240vHH;
        View view;
        View viewInflate;
        if (this.LJIIJ == null) {
            ViewStub viewStub = this.LJIIIIZZ;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.LJIIJ = viewInflate;
        }
        View view2 = this.LJIIJ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (z && (view = this.LJIIJJI) != null) {
            view.setVisibility(4);
        }
        if (z2 && (c1740240vHH = this.LJFF) != null) {
            c1740240vHH.LIZ();
        }
    }

    public AbsEmoticonPage(EmoticonPanelVM panelVM, T pageVM) {
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.LIZ = panelVM;
        this.LIZIZ = pageVM;
        EmojiChooseParams emojiChooseParams = panelVM.LIZIZ;
        this.LIZJ = emojiChooseParams;
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(C0MDJ.LIZ.getImmediate()));
        this.LJIILL = emojiChooseParams.panelHeight;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 15));
        this.LJIJJ = -1;
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 16));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 14));
    }

    public final void LJIIIIZZ(MotionEvent motionEvent, boolean z) {
        float fAbs = Math.abs(this.LJIILJJIL - motionEvent.getRawY());
        EmoticonPanelVM emoticonPanelVM = this.LIZ;
        int i = emoticonPanelVM.LJIJ;
        int i2 = this.LIZJ.panelHeight;
        int i3 = (i - i2) / 2;
        if (this.LJIILLIIL) {
            int i4 = this.LJIJ;
            if (i4 < i) {
                if (fAbs < i3 && !z) {
                    PanelHeightMode panelHeightMode = PanelHeightMode.NORMAL;
                    emoticonPanelVM.LJFF(panelHeightMode);
                    IMLog.LIZIZ("UP-EMOJI-PANEL", "touchBarView up slide not enough");
                    EventBusWrapper.post(new C1734480v7z(panelHeightMode, Integer.valueOf(this.LJIJ), true));
                } else {
                    PanelHeightMode panelHeightMode2 = PanelHeightMode.HIGHER;
                    emoticonPanelVM.LJFF(panelHeightMode2);
                    IMLog.LIZIZ("UP-EMOJI-PANEL", "touchBarView up slide enough");
                    EventBusWrapper.post(new C1734480v7z(panelHeightMode2, Integer.valueOf(this.LJIJ), true));
                }
            } else if (i4 == i) {
                emoticonPanelVM.LJFF(PanelHeightMode.HIGHER);
            }
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            EmojiBusinessMobHelper.LJIL("long_press_up", LJIILJJIL());
        } else if (this.LJIIZILJ) {
            int i5 = this.LJIJ;
            if (i5 > i2) {
                if (fAbs < i3 && !z) {
                    PanelHeightMode panelHeightMode3 = PanelHeightMode.HIGHER;
                    emoticonPanelVM.LJFF(panelHeightMode3);
                    EventBusWrapper.post(new C1734480v7z(panelHeightMode3, Integer.valueOf(this.LJIJ), true));
                } else {
                    IMLog.LIZIZ("UP-EMOJI-PANEL", "touchBarView down slide");
                    EmoticonPanelVM emoticonPanelVM2 = this.LIZ;
                    PanelHeightMode panelHeightMode4 = PanelHeightMode.NORMAL;
                    emoticonPanelVM2.LJFF(panelHeightMode4);
                    EventBusWrapper.post(new C1734480v7z(panelHeightMode4, Integer.valueOf(this.LJIJ), true));
                }
            } else if (i5 == i2) {
                emoticonPanelVM.LJFF(PanelHeightMode.NORMAL);
            }
            Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
            EmojiBusinessMobHelper.LJIL("long_press_down", LJIILJJIL());
        }
        this.LJIILLIIL = false;
        this.LJIIZILJ = false;
    }

    public void LJIJJ(View view, boolean z) {
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIIIIZZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoi);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wmz);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xr__res_0x7f0a9b55);
        if (viewGroup != null) {
            C1740240vHH c1740240vHH = new C1740240vHH(viewGroup, this.LIZJ, LJIILL());
            this.LJFF = c1740240vHH;
            int iLIZIZ = LIZIZ();
            ACListenerS57S0100000_20 aCListenerS57S0100000_20 = new ACListenerS57S0100000_20(this, 82);
            ACListenerS57S0100000_20 aCListenerS57S0100000_202 = new ACListenerS57S0100000_20(this, 83);
            c1740240vHH.LJIIJ = iLIZIZ;
            boolean z4 = true;
            if (iLIZIZ == 1 || c1740240vHH.LIZIZ.isEnableSendAndDeleteButtonToBigEmoji) {
                if (1 != c1740240vHH.LIZIZ.getCallerType() && 2 != c1740240vHH.LIZIZ.getCallerType() && c1740240vHH.LIZIZ.getCallerType() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (c1740240vHH.LIZIZ.enableSmallEmojiSendBtn && z2) {
                    c1740240vHH.LJIIJJI = true;
                    c1740240vHH.LJ.setVisibility(0);
                    c1740240vHH.LJIILIIL = aCListenerS57S0100000_20;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1740240vHH.LJ, aCListenerS57S0100000_20);
                    C1474605jB.LIZJ(c1740240vHH.LJ, c1740240vHH.LJIIIZ.getString(R.string.__res_0x7f112b0e));
                }
                c1740240vHH.LJIIL = true;
                c1740240vHH.LJFF.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1740240vHH.LJFF, aCListenerS57S0100000_202);
                EmojiChooseParams emojiChooseParams = c1740240vHH.LIZIZ;
                if (emojiChooseParams != null && emojiChooseParams.lightDarkMode) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 && TiktokSkinHelper.isNightMode()) {
                    c1740240vHH.LIZ.setBackgroundResource(R.drawable.__res_0x7f081bf8);
                    c1740240vHH.LJI.setImageResource(R.drawable.__res_0x7f081bf7);
                    View view2 = c1740240vHH.LJFF;
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    view2.setBackground(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f081c4b));
                } else {
                    View view3 = c1740240vHH.LJFF;
                    Context context2 = view3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    view3.setBackground(ThemeHelperKt.getLightDrawable(context2, R.drawable.__res_0x7f081c4b));
                }
                c1740240vHH.LIZIZ();
                C1474605jB.LIZJ(c1740240vHH.LJFF, c1740240vHH.LJIIIZ.getString(R.string.__res_0x7f112aa8));
                Integer num = c1740240vHH.LIZIZ.customSendDeleteHeight;
                if (num != null) {
                    int iIntValue = num.intValue();
                    ImageView imageView = c1740240vHH.LJI;
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    layoutParams.height = iIntValue;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    DmtTextView dmtTextView = c1740240vHH.LJ;
                    ViewGroup.LayoutParams layoutParams2 = dmtTextView.getLayoutParams();
                    layoutParams2.height = iIntValue;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams2);
                }
                Integer num2 = c1740240vHH.LIZIZ.customDeleteBGRes;
                if (num2 != null) {
                    c1740240vHH.LJFF.setBackgroundResource(num2.intValue());
                }
                Integer num3 = c1740240vHH.LIZIZ.customSendBGRes;
                if (num3 != null) {
                    c1740240vHH.LJ.setBackgroundResource(num3.intValue());
                }
                Integer num4 = c1740240vHH.LIZIZ.buttonFullBgRes;
                if (num4 != null) {
                    int iIntValue2 = num4.intValue();
                    View view4 = c1740240vHH.LJII;
                    if (view4 != null) {
                        view4.setBackgroundResource(iIntValue2);
                    }
                    View view5 = c1740240vHH.LJIIIIZZ;
                    if (view5 != null) {
                        view5.setBackgroundResource(iIntValue2);
                    }
                }
            }
            if (c1740240vHH.LJIIJJI || c1740240vHH.LJIIL) {
                EmoticonPanelVM emoticonPanelVM = this.LIZ;
                String textFromEditText = emoticonPanelVM.LIZJ.getTextFromEditText();
                if (textFromEditText != null) {
                    if (textFromEditText.length() <= 0) {
                        z4 = false;
                    }
                } else {
                    z4 = emoticonPanelVM.LJIJJLI;
                }
                c1740240vHH.LIZJ(z4);
                FlowKt.launchIn(FlowKt.onEach(this.LIZ.LJIIL, new AbsEmoticonPage$initSendDeleteLayout$1$3(c1740240vHH, null)), this.LIZLLL);
                FlowKt.launchIn(FlowKt.onEach(this.LIZ.LJIILIIL, new AbsEmoticonPage$initSendDeleteLayout$1$4(c1740240vHH, null)), this.LIZLLL);
            }
        }
        LJIJI(view);
        if (this.LIZ.LJIIJ.getValue().booleanValue()) {
            if (z) {
                LJIIJ("initView-initOpt-landing");
                return;
            }
            return;
        }
        LJIIJ("initView");
    }
}
