package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated;

import X.C0XNL;
import X.C2182411AMq;
import X.C2182441AMt;
import X.C288000BAl;
import X.C288050BAq;
import X.C735180Slt;
import X.C735190Slu;
import X.InterfaceC287890BAa;
import X.InterfaceC288010BAm;
import X.InterfaceC288020BAn;
import X.RunnableC287900BAb;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.model.ScrollInterceptedLayoutManager;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.manager.StickerTimeDurationType;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes52.dex */
public final class StickerSetTimeLayout extends LinearLayout {
    public StyleImageView a;
    public StyleImageView b;
    public StyleImageView c;
    public View d;
    public View e;
    public View f;
    public View g;
    public RecyclerView h;
    public final Lazy i;
    public StickerTimeRangeSelectView j;
    public boolean k;
    public BaseSticker l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC287890BAa f13955m;
    public final C288000BAl n;
    public final RunnableC287900BAb o;

    public final void LIZLLL() {
        if (this.k) {
            LIZJ();
        }
    }

    private final C288050BAq getStickerAdapter() {
        return (C288050BAq) this.i.getValue();
    }

    public final StickerTimeRangeSelectView getTimeRangeSelectView() {
        StickerTimeRangeSelectView stickerTimeRangeSelectView = this.j;
        if (stickerTimeRangeSelectView != null) {
            return stickerTimeRangeSelectView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeRangeSelectView");
        return null;
    }

    public final void LIZJ() {
        this.k = false;
        StyleImageView styleImageView = this.c;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlView");
            styleImageView = null;
        }
        styleImageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f085c9b));
        InterfaceC287890BAa interfaceC287890BAa = this.f13955m;
        if (interfaceC287890BAa != null) {
            interfaceC287890BAa.onPause();
        }
        getTimeRangeSelectView().LJ();
        Handler handler = getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.o);
        }
    }

    public final void LJI() {
        InterfaceC287890BAa interfaceC287890BAa;
        BaseSticker baseSticker;
        View view = null;
        if (this.l != null && (((interfaceC287890BAa = this.f13955m) != null && interfaceC287890BAa.LIZJ()) || ((baseSticker = this.l) != null && baseSticker.D == StickerTimeDurationType.THREE_SECONDS.getType()))) {
            View view2 = this.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
            } else {
                view = view2;
            }
            view.setEnabled(true);
            return;
        }
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
        } else {
            view = view3;
        }
        view.setEnabled(false);
    }

    public final void setTimeRangeSelectView(StickerTimeRangeSelectView stickerTimeRangeSelectView) {
        Intrinsics.checkNotNullParameter(stickerTimeRangeSelectView, "<set-?>");
        this.j = stickerTimeRangeSelectView;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.StickerSetTimeLayout", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_updated_StickerSetTimeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<? extends BaseSticker> stickers) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        C288050BAq stickerAdapter = getStickerAdapter();
        List stickers2 = CollectionsKt___CollectionsKt.toMutableList((Collection) stickers);
        C288000BAl onItemSelectListener = this.n;
        stickerAdapter.getClass();
        Intrinsics.checkNotNullParameter(stickers2, "stickers");
        Intrinsics.checkNotNullParameter(onItemSelectListener, "onItemSelectListener");
        ((CopyOnWriteArrayList) stickerAdapter.a).clear();
        List<BaseSticker> list = stickerAdapter.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : stickers2) {
            if (!ADVEditorExtKt.LJI((BaseSticker) obj)) {
                arrayList.add(obj);
            }
        }
        ((CopyOnWriteArrayList) list).addAll(arrayList);
        stickerAdapter.d = onItemSelectListener;
        getStickerAdapter().notifyDataSetChanged();
    }

    public final void LJ(BaseSticker baseSticker) {
        InterfaceC288020BAn interfaceC288020BAn;
        C288050BAq stickerAdapter = getStickerAdapter();
        Iterator it = ((CopyOnWriteArrayList) stickerAdapter.a).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(baseSticker, next)) {
                if (stickerAdapter.c == i) {
                    stickerAdapter.c = -1;
                }
                stickerAdapter.notifyItemRemoved(i);
                ((CopyOnWriteArrayList) stickerAdapter.a).remove(i);
                if (i < ((CopyOnWriteArrayList) stickerAdapter.a).size()) {
                    InterfaceC288020BAn interfaceC288020BAn2 = stickerAdapter.d;
                    if (interfaceC288020BAn2 != null) {
                        interfaceC288020BAn2.LIZIZ((BaseSticker) CollectionsKt___CollectionsKt.getOrNull(stickerAdapter.a, i));
                    }
                } else {
                    int i3 = i - 1;
                    if (i3 < ((CopyOnWriteArrayList) stickerAdapter.a).size() && i3 >= 0 && (interfaceC288020BAn = stickerAdapter.d) != null) {
                        interfaceC288020BAn.LIZIZ((BaseSticker) CollectionsKt___CollectionsKt.getOrNull(stickerAdapter.a, i3));
                    }
                }
            }
            i = i2;
        }
        if (getStickerAdapter().getItemCount() <= 0) {
            View view = null;
            this.l = null;
            getTimeRangeSelectView().w = null;
            View view2 = this.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
                view2 = null;
            }
            view2.setEnabled(false);
            View view3 = this.d;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
                view3 = null;
            }
            view3.setSelected(false);
            View view4 = this.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
                view4 = null;
            }
            view4.setEnabled(false);
            View view5 = this.e;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
                view5 = null;
            }
            view5.setSelected(false);
            View view6 = this.f;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
                view6 = null;
            }
            view6.setEnabled(false);
            View view7 = this.f;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
            } else {
                view = view7;
            }
            view.setSelected(false);
            getTimeRangeSelectView().LIZJ();
        }
    }

    public final void setQuickDurationSelected(int i) {
        View view = null;
        if (i == StickerTimeDurationType.THREE_SECONDS.getType()) {
            View view2 = this.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
                view2 = null;
            }
            view2.setSelected(true);
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
                view3 = null;
            }
            view3.setSelected(false);
            View view4 = this.f;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
            } else {
                view = view4;
            }
            view.setSelected(false);
        } else if (i == StickerTimeDurationType.PACK.getType()) {
            View view5 = this.d;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
                view5 = null;
            }
            view5.setSelected(false);
            View view6 = this.e;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
                view6 = null;
            }
            view6.setSelected(true);
            View view7 = this.f;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
            } else {
                view = view7;
            }
            view.setSelected(false);
        } else if (i == StickerTimeDurationType.FULL.getType()) {
            View view8 = this.d;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
                view8 = null;
            }
            view8.setSelected(false);
            View view9 = this.e;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
                view9 = null;
            }
            view9.setSelected(false);
            View view10 = this.f;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
            } else {
                view = view10;
            }
            view.setSelected(true);
        } else {
            View view11 = this.d;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
                view11 = null;
            }
            view11.setSelected(false);
            View view12 = this.e;
            if (view12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
                view12 = null;
            }
            view12.setSelected(false);
            View view13 = this.f;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
            } else {
                view = view13;
            }
            view.setSelected(false);
        }
        BaseSticker baseSticker = this.l;
        if (baseSticker != null) {
            baseSticker.D = i;
        }
    }

    public final void LJFF(BaseSticker baseSticker, int i) {
        int i2;
        int type;
        LIZLLL();
        this.l = baseSticker;
        C288050BAq stickerAdapter = getStickerAdapter();
        BaseSticker baseSticker2 = stickerAdapter.b;
        if (baseSticker2 != null && !Intrinsics.areEqual(baseSticker2, baseSticker)) {
            int itemCount = stickerAdapter.getItemCount();
            int i3 = stickerAdapter.c;
            if (i3 >= 0 && i3 < itemCount) {
                stickerAdapter.notifyItemChanged(i3);
                InterfaceC288020BAn interfaceC288020BAn = stickerAdapter.d;
                if (interfaceC288020BAn != null) {
                    interfaceC288020BAn.LIZ((BaseSticker) CollectionsKt___CollectionsKt.getOrNull(stickerAdapter.a, stickerAdapter.c));
                }
            }
        }
        stickerAdapter.b = baseSticker;
        if (baseSticker != null) {
            Iterator it = ((CopyOnWriteArrayList) stickerAdapter.a).iterator();
            i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(next, baseSticker)) {
                    stickerAdapter.c = i2;
                    stickerAdapter.notifyItemChanged(i2);
                    break;
                }
                i2 = i4;
            }
            i2 = -1;
        } else {
            i2 = -1;
        }
        View view = null;
        if (i2 >= 0) {
            RecyclerView recyclerView = this.h;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
                recyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition > i2 || i2 > iFindLastVisibleItemPosition) {
                RecyclerView recyclerView2 = this.h;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
                    recyclerView2 = null;
                }
                recyclerView2.smoothScrollToPosition(i2);
            }
        }
        LJII(baseSticker, i);
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
            view2 = null;
        }
        view2.setEnabled(true);
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
        } else {
            view = view3;
        }
        view.setEnabled(true);
        if (baseSticker != null) {
            type = baseSticker.D;
        } else {
            type = StickerTimeDurationType.NONE.getType();
        }
        setQuickDurationSelected(type);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0BAl] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0BAb] */
    public StickerSetTimeLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(364));
        this.n = new InterfaceC288020BAn() { // from class: X.0BAl
            @Override // X.InterfaceC288020BAn
            public final void LIZ(BaseSticker baseSticker) {
                if (baseSticker != null) {
                    baseSticker.LJLIIL();
                }
            }

            @Override // X.InterfaceC288020BAn
            public final void LIZIZ(BaseSticker baseSticker) {
                InterfaceC287890BAa interfaceC287890BAa = this.LIZ.f13955m;
                if (interfaceC287890BAa != null) {
                    interfaceC287890BAa.LIZ(baseSticker);
                }
            }
        };
        this.o = new Runnable() { // from class: X.0BAb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int currentTimeStamp;
                InterfaceC287890BAa interfaceC287890BAa = this.a.f13955m;
                if (interfaceC287890BAa != null) {
                    currentTimeStamp = interfaceC287890BAa.getCurrentTimeStamp();
                } else {
                    currentTimeStamp = 0;
                }
                InterfaceC287890BAa interfaceC287890BAa2 = this.a.f13955m;
                if (interfaceC287890BAa2 != null) {
                    interfaceC287890BAa2.LJFF(currentTimeStamp);
                }
                this.a.getTimeRangeSelectView().LJIIIZ(currentTimeStamp);
                this.a.LJI();
                Handler handler = this.a.getHandler();
                if (handler != null) {
                    handler.postDelayed(this, 8L);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d358f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s1x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (StyleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (StyleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s1__res_0x7f0a7d5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (StyleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_u_res_0x7f0a8bc5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_t_res_0x7f0a8bc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_s_res_0x7f0a8bc3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0i7_res_0x7f0aacd7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y5r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        setTimeRangeSelectView((StickerTimeRangeSelectView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        StyleImageView styleImageView = this.a;
        View view = null;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
            styleImageView = null;
        }
        ViewExtensionsKt.expandTouchArea(styleImageView, iRoundToInt);
        StyleImageView styleImageView2 = this.a;
        if (styleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
            styleImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView2, new ACListenerS19S0200000_6(styleImageView2, this, 142));
        StyleImageView styleImageView3 = this.b;
        if (styleImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishView");
            styleImageView3 = null;
        }
        ViewExtensionsKt.expandTouchArea(styleImageView3, iRoundToInt);
        StyleImageView styleImageView4 = this.b;
        if (styleImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishView");
            styleImageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView4, new ACListenerS19S0200000_6(styleImageView4, this, 143));
        StyleImageView styleImageView5 = this.c;
        if (styleImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlView");
            styleImageView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView5, new ACListenerS43S0100000_6(this, 614));
        StyleImageView styleImageView6 = this.c;
        if (styleImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlView");
            styleImageView6 = null;
        }
        ViewExtensionsKt.expandTouchArea(styleImageView6, iRoundToInt);
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickDuration3s");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS19S0200000_6(view2, this, 144));
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickDurationPack");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS19S0200000_6(view3, this, 145));
        View view4 = this.f;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickDurationFill");
        } else {
            view = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS19S0200000_6(view, this, 146));
    }

    public final void LJII(BaseSticker baseSticker, int i) {
        ArrayList<VideoSegment> arrayListLJ;
        StickerTimeRangeSelectView timeRangeSelectView = getTimeRangeSelectView();
        InterfaceC287890BAa interfaceC287890BAa = this.f13955m;
        View view = null;
        if (interfaceC287890BAa != null) {
            arrayListLJ = interfaceC287890BAa.LJ();
        } else {
            arrayListLJ = null;
        }
        timeRangeSelectView.w = baseSticker;
        timeRangeSelectView.f13957t = i;
        RecyclerView recyclerView = timeRangeSelectView.a;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverListView");
            recyclerView = null;
        }
        float x = recyclerView.getX();
        timeRangeSelectView.r = x;
        RecyclerView recyclerView2 = timeRangeSelectView.a;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverListView");
            recyclerView2 = null;
        }
        float measuredWidth = x + recyclerView2.getMeasuredWidth();
        timeRangeSelectView.s = measuredWidth;
        timeRangeSelectView.u = i / (measuredWidth - timeRangeSelectView.r);
        ((ArrayList) timeRangeSelectView.y).clear();
        ((ArrayList) timeRangeSelectView.y).add(Float.valueOf(timeRangeSelectView.LJI(0)));
        if (arrayListLJ != null && (!arrayListLJ.isEmpty())) {
            Iterator<VideoSegment> it = arrayListLJ.iterator();
            long j = 0;
            while (it.hasNext()) {
                j += it.next().c;
                ((ArrayList) timeRangeSelectView.y).add(Float.valueOf(timeRangeSelectView.LJI((int) j)));
            }
        } else {
            ((ArrayList) timeRangeSelectView.y).add(Float.valueOf(timeRangeSelectView.LJI(timeRangeSelectView.f13957t)));
        }
        if (baseSticker != null) {
            int iLJJJLZIJ = baseSticker.LJJJLZIJ();
            int iLJJIIZI = baseSticker.LJJIIZI();
            if (iLJJJLZIJ >= 0 && iLJJJLZIJ != iLJJIIZI) {
                float fLJI = timeRangeSelectView.LJI(iLJJJLZIJ);
                float fLJI2 = timeRangeSelectView.LJI(iLJJIIZI);
                View view2 = timeRangeSelectView.k;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
                    view2 = null;
                }
                View view3 = timeRangeSelectView.l;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftHandleContent");
                    view3 = null;
                }
                view2.setX(fLJI - view3.getMeasuredWidth());
                View view4 = timeRangeSelectView.f13956m;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
                    view4 = null;
                }
                View view5 = timeRangeSelectView.f13956m;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
                    view5 = null;
                }
                int measuredWidth2 = view5.getMeasuredWidth();
                View view6 = timeRangeSelectView.n;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightHandleContent");
                } else {
                    view = view6;
                }
                view4.setX(fLJI2 - (measuredWidth2 - view.getMeasuredWidth()));
                timeRangeSelectView.LJ();
                timeRangeSelectView.LJIIIZ(iLJJJLZIJ);
                timeRangeSelectView.LJIIIIZZ();
                InterfaceC288010BAm interfaceC288010BAm = timeRangeSelectView.x;
                if (interfaceC288010BAm != null) {
                    interfaceC288010BAm.seekTo(iLJJJLZIJ);
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Sticker Time: [");
                sb.append(iLJJJLZIJ);
                sb.append(" - ");
                sb.append(iLJJIIZI);
                sb.append("] fullTime: ");
                sb.append(timeRangeSelectView.f13957t);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        } else {
            timeRangeSelectView.LIZJ();
        }
        LJI();
    }

    public final void LIZ(C735190Slu stickerTimeEditLayoutCallback, C735180Slt stickerTimeRangeChangedCallback, C2182441AMt framesAdapterParameter) {
        Intrinsics.checkNotNullParameter(stickerTimeEditLayoutCallback, "stickerTimeEditLayoutCallback");
        Intrinsics.checkNotNullParameter(stickerTimeRangeChangedCallback, "stickerTimeRangeChangedCallback");
        Intrinsics.checkNotNullParameter(framesAdapterParameter, "framesAdapterParameter");
        this.f13955m = stickerTimeEditLayoutCallback;
        StickerTimeRangeSelectView timeRangeSelectView = getTimeRangeSelectView();
        timeRangeSelectView.getClass();
        timeRangeSelectView.x = stickerTimeRangeChangedCallback;
        timeRangeSelectView.b = new C2182411AMq(timeRangeSelectView.getContext(), framesAdapterParameter, timeRangeSelectView);
        RecyclerView recyclerView = timeRangeSelectView.a;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverListView");
            recyclerView = null;
        }
        recyclerView.setAdapter(timeRangeSelectView.b);
        RecyclerView recyclerView3 = timeRangeSelectView.a;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCoverListView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new ScrollInterceptedLayoutManager(timeRangeSelectView.getContext()));
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(getStickerAdapter());
        RecyclerView recyclerView5 = this.h;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
            recyclerView5 = null;
        }
        recyclerView5.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView6 = this.h;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
        } else {
            recyclerView2 = recyclerView6;
        }
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ty
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.right = (int) UIUtils.dip2Px(view.getContext(), 12.0f);
            }
        });
    }
}
