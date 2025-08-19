package kotlin.jvm.internal;

import X.C1595440rVj;
import X.C1596260rX3;
import X.C1611990rwQ;
import X.C1614780s0v;
import X.C1624130sG0;
import X.C1640780sgr;
import X.C1640980shB;
import X.C1641780siT;
import X.C1641790siU;
import X.C1641900sif;
import X.C1649250suW;
import X.C1689206ch;
import X.C21236917wy;
import X.C406200FpX;
import X.C658270Pl8;
import X.C902903Ya;
import X.InterfaceC1162204Zt;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579180r5V;
import X.InterfaceC1613830rzO;
import X.InterfaceC1639920sfT;
import X.InterfaceC1640970shA;
import X.InterfaceC1642330sjM;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.MotionEventCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ToolbarOperateManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.LynxVideoView;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.GiftTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator;
import com.bytedance.android.livesdk.interactivity.common.utils.LiveHighlightAppLogger;
import com.bytedance.android.livesdk.interactivity.like.view.DiggCountFlipperLayout;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.LandscapeZDanmakuWidget;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS132S0101000_32 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(InterfaceC1579180r5V interfaceC1579180r5V, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = interfaceC1579180r5V;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(C1595440rVj c1595440rVj, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1595440rVj;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(C1596260rX3 c1596260rX3, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1596260rX3;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(GiftDialogStateDataStore giftDialogStateDataStore, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = giftDialogStateDataStore;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(GiftTabDataStore giftTabDataStore, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = giftTabDataStore;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(LynxVideoView lynxVideoView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = lynxVideoView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(DiggCountFlipperLayout diggCountFlipperLayout, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = diggCountFlipperLayout;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(LandscapeZDanmakuWidget landscapeZDanmakuWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = landscapeZDanmakuWidget;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ((C1596260rX3) aLambdaS132S0101000_32.l0).LIZIZ(aLambdaS132S0101000_32.i1, (Drawable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ((LandscapeZDanmakuWidget) aLambdaS132S0101000_32.l0).wh(aLambdaS132S0101000_32.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        C1624130sG0 margin = (C1624130sG0) obj;
        Intrinsics.checkNotNullParameter(margin, "$this$margin");
        margin.LIZIZ = Integer.valueOf(aLambdaS132S0101000_32.i1);
        margin.LIZJ = Integer.valueOf(((Ref.IntRef) aLambdaS132S0101000_32.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Vf((InterfaceC1579180r5V) aLambdaS132S0101000_32.l0, aLambdaS132S0101000_32.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS132S0101000_32(aLambdaS132S0101000_32.i1, (CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS132S0101000_32(aLambdaS132S0101000_32.i1, (CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ((ILivePreviewBusinessBridge) aLambdaS132S0101000_32.l0).sendLogger("livesdk_toolbar_icon_show", new ALambdaS45S0001000_32(aLambdaS132S0101000_32.i1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        mutateExternal.LIZ(((GiftDialogStateDataStore) aLambdaS132S0101000_32.l0).LJIILJJIL(), Integer.valueOf(aLambdaS132S0101000_32.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setDuration(500L);
        int i = aLambdaS132S0101000_32.i1;
        play.intValues(new int[]{i, i - UtilityKotlinExtentionsKt.LJIIJ(100)}, null, new ALambdaS969S0100000_32((CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 80));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS132S0101000_32(aLambdaS132S0101000_32.i1, (CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 11));
        together.play(new ALambdaS916S0100000_32((CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 713));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setDuration(500L);
        play.intValues(new int[]{aLambdaS132S0101000_32.i1 - UtilityKotlinExtentionsKt.LJIIJ(100), aLambdaS132S0101000_32.i1}, null, new ALambdaS969S0100000_32((CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 82));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS132S0101000_32(aLambdaS132S0101000_32.i1, (CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 14));
        together.play(new ALambdaS916S0100000_32((CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 714));
        together.setOnEnd(new ALambdaS863S0100000_32((CommentWidgetAnimator) aLambdaS132S0101000_32.l0, 255));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        C1614780s0v data = (C1614780s0v) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        long j = data.LIZIZ;
        Long l = (Long) aLambdaS132S0101000_32.l0;
        boolean z = false;
        if (l != null && j == l.longValue()) {
            int i = aLambdaS132S0101000_32.i1;
            int i2 = data.LIZLLL;
            if (i == 0 || i2 == 0 || i == i2) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS132S0101000_32 r4, java.lang.Object r5) {
        /*
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            java.lang.Object r3 = r4.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.new.ToolbarOperateManager r3 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ToolbarOperateManager) r3
            X.0s4o r2 = X.C1617190s4o.LIZ
            int r1 = r4.i1
            r3.getClass()
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.HashMap<X.0s4p, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv> r0 = r3.LJ
            java.lang.Object r0 = r0.get(r2)
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv) r0
            if (r0 == 0) goto L2b
            boolean r1 = r0.LJI(r1)
            r0 = 1
            if (r1 != r0) goto L2b
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2b:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS132S0101000_32.invoke$4(kotlin.jvm.internal.ALambdaS132S0101000_32, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        GiftTabDataStore giftTabDataStore = (GiftTabDataStore) aLambdaS132S0101000_32.l0;
        mutateExternal.LIZ((InterfaceC21118217dp) giftTabDataStore.l.getValue(giftTabDataStore, GiftTabDataStore.p[1]), Integer.valueOf(aLambdaS132S0101000_32.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        GiftTrayDataStore giftTrayDataStore = (GiftTrayDataStore) aLambdaS132S0101000_32.l0;
        mutateExternal.LIZ((InterfaceC21118217dp) giftTrayDataStore.i.getValue(giftTrayDataStore, GiftTrayDataStore.k[2]), Integer.valueOf(aLambdaS132S0101000_32.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJ;
        C1611990rwQ c1611990rwQ = (C1611990rwQ) aLambdaS132S0101000_32.l0;
        int i = aLambdaS132S0101000_32.i1;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, c1611990rwQ.getDataCenter());
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1162204ZtLJIJ = interfaceC1613830rzOLIZJ.LJIJ()) != null) {
            interfaceC1162204ZtLJIJ.setValue(Boolean.TRUE);
        }
        Animator animator = c1611990rwQ.k;
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, c1611990rwQ.g);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS216S0100000_32(c1611990rwQ, 2));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        C902903Ya.LIZ(valueAnimatorOfInt, new ALambdaS916S0100000_32(c1611990rwQ, 92));
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        c1611990rwQ.k = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) throws Resources.NotFoundException {
        int currentItem = ((C1595440rVj) aLambdaS132S0101000_32.l0).LIZ.getCurrentItem();
        int i = currentItem + 1;
        PagerAdapter adapter = ((C1595440rVj) aLambdaS132S0101000_32.l0).LIZ.getAdapter();
        if (adapter != null && i == adapter.getCount()) {
            C1595440rVj c1595440rVj = (C1595440rVj) aLambdaS132S0101000_32.l0;
            if (!c1595440rVj.LIZLLL) {
                Disposable disposable = c1595440rVj.LJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1595440rVj.LJ = null;
            } else {
                i = 0;
            }
        }
        if (currentItem != i && ((C1595440rVj) aLambdaS132S0101000_32.l0).LIZJ) {
            LiveHighlightAppLogger.LIZJ(aLambdaS132S0101000_32.i1);
        }
        ((C1595440rVj) aLambdaS132S0101000_32.l0).LIZ.setCurrentItem(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        GiftSwitchImageView giftSwitchImageView;
        LynxVideoView lynxVideoView = (LynxVideoView) aLambdaS132S0101000_32.l0;
        if (!lynxVideoView.d || (((giftSwitchImageView = lynxVideoView.b) != null && giftSwitchImageView.getCurrentSwitchType() == 0) || aLambdaS132S0101000_32.i1 == 0)) {
            GiftSwitchImageView giftSwitchImageView2 = ((LynxVideoView) aLambdaS132S0101000_32.l0).b;
            if (giftSwitchImageView2 != null) {
                giftSwitchImageView2.setVisibility(8);
            }
        } else {
            GiftSwitchImageView giftSwitchImageView3 = ((LynxVideoView) aLambdaS132S0101000_32.l0).b;
            if (giftSwitchImageView3 != null) {
                giftSwitchImageView3.setVisibility(0);
            }
        }
        int i = aLambdaS132S0101000_32.i1;
        if (i != 0) {
            GiftSwitchImageView giftSwitchImageView4 = ((LynxVideoView) aLambdaS132S0101000_32.l0).b;
            if (giftSwitchImageView4 != null) {
                giftSwitchImageView4.setDuration(i);
            }
            GiftSwitchImageView giftSwitchImageView5 = ((LynxVideoView) aLambdaS132S0101000_32.l0).b;
            if (giftSwitchImageView5 != null) {
                giftSwitchImageView5.P1();
            }
        }
        Disposable disposable = ((LynxVideoView) aLambdaS132S0101000_32.l0).e;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) {
        Long count = (Long) obj;
        Intrinsics.checkNotNullParameter(count, "count");
        if (((DiggCountFlipperLayout) aLambdaS132S0101000_32.l0).q) {
            long jLongValue = count.longValue();
            int i = aLambdaS132S0101000_32.i1;
            int i2 = (int) (jLongValue % i);
            int i3 = ((i2 - 1) + i) % i;
            DiggCountFlipperLayout diggCountFlipperLayout = (DiggCountFlipperLayout) aLambdaS132S0101000_32.l0;
            diggCountFlipperLayout.getClass();
            if (i2 != i3 && i2 >= 0 && i2 < diggCountFlipperLayout.B.size() && i3 >= 0 && i3 < diggCountFlipperLayout.B.size()) {
                Iterator<ArrayList<View>> it = diggCountFlipperLayout.B.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    ArrayList<View> next = it.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ArrayList<View> arrayList = next;
                    if (i4 != i2 && i4 != i3) {
                        Iterator<View> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            View next2 = it2.next();
                            next2.clearAnimation();
                            next2.setVisibility(8);
                        }
                    }
                    i4 = i5;
                }
                ArrayList<View> arrayList2 = diggCountFlipperLayout.B.get(i2);
                Intrinsics.checkNotNullExpressionValue(arrayList2, "get(...)");
                Iterator<T> it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ((View) it3.next()).startAnimation(diggCountFlipperLayout.f6629m);
                }
                ArrayList<View> arrayList3 = diggCountFlipperLayout.B.get(i3);
                Intrinsics.checkNotNullExpressionValue(arrayList3, "get(...)");
                Iterator<T> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).startAnimation(diggCountFlipperLayout.n);
                }
                ArrayList<View> arrayList4 = diggCountFlipperLayout.B.get(i2);
                Intrinsics.checkNotNullExpressionValue(arrayList4, "get(...)");
                for (View view : arrayList4) {
                    view.setVisibility(0);
                    diggCountFlipperLayout.LJFF(i2 + 1, view);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS132S0101000_32 aLambdaS132S0101000_32, Object obj) throws JSONException {
        String anchorId;
        IBaseUser iBaseUser;
        String idString;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        boolean z = C1641790siU.LIZ;
        String message = throwable.getMessage();
        int iLIZ = C21236917wy.LIZ(throwable);
        int i = aLambdaS132S0101000_32.i1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status_code", 1);
        linkedHashMap.put("status", 1);
        linkedHashMap.put("source_type", Integer.valueOf(i));
        String str = "";
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("error_msg", message);
        linkedHashMap.put("error_code", Integer.valueOf(iLIZ));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        InterfaceC1642330sjM interfaceC1642330sjMLIZIZ = C1641790siU.LIZIZ();
        IRoom room = null;
        if (interfaceC1642330sjMLIZIZ != null && (room = interfaceC1642330sjMLIZIZ.k6()) != null) {
            linkedHashMap2.put("room_id", Long.valueOf(room.getId()));
            String anchorId2 = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId2, "getAnchorId(...)");
            linkedHashMap2.put("anchor_id", anchorId2);
        }
        C1649250suW c1649250suWLIZJ = C1641900sif.LIZJ();
        if (c1649250suWLIZJ != null && (iBaseUser = c1649250suWLIZJ.h) != null && (idString = iBaseUser.getIdString()) != null) {
            str = idString;
        } else if (room != null && (anchorId = room.getAnchorId()) != null) {
            str = anchorId;
        }
        linkedHashMap2.put("to_anchor_id", str);
        String strLIZ = C1640780sgr.LIZ("ttlive_asset_list_status");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        EventModule eventModule = EventModule.LIVE_GIFT;
        c1641780siT.LIZ(eventModule);
        new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
        new C406200FpX(c1640980shB.LIZJ).LIZIZ(linkedHashMap2);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
        String strLIZIZ = C1640780sgr.LIZIZ("ttlive_asset_list_status");
        C1640980shB c1640980shB2 = new C1640980shB();
        c1640980shB2.LIZLLL.LIZ(eventModule);
        new C406200FpX(c1640980shB2.LIZ).LIZIZ(linkedHashMap);
        new C406200FpX(c1640980shB2.LIZJ).LIZIZ(linkedHashMap2);
        InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT3 = c1640980shB2.LIZLLL;
        interfaceC1639920sfT2.vi(strLIZIZ, c1641780siT3.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT3.LIZJ);
        Iterator it = CollectionsKt___CollectionsKt.reversed(((AssetsService) aLambdaS132S0101000_32.l0).c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1640970shA) it.next()).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(int i, Ref.IntRef intRef, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(int i, AssetsService assetsService, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = assetsService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(int i, CommentWidgetAnimator commentWidgetAnimator, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = commentWidgetAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(ILivePreviewBusinessBridge iLivePreviewBusinessBridge, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iLivePreviewBusinessBridge;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(C1611990rwQ c1611990rwQ, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1611990rwQ;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(Long l, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = l;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(ToolbarOperateManager toolbarOperateManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = toolbarOperateManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0101000_32(GiftTrayDataStore giftTrayDataStore, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = giftTrayDataStore;
        this.i1 = i;
    }
}
