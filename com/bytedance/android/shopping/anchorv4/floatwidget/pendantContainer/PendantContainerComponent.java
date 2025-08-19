package com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer;

import X.C319930CZg;
import X.C329260Coj;
import X.C331800Csp;
import X.C333060Cur;
import X.C333070Cus;
import X.C333260CvB;
import X.C334320Cwt;
import X.C357840Dtj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.anchorv3.PdpPendantVmSDKManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PendantContainerComponent {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final ViewGroup LIZLLL;
    public final ViewGroup LJ;
    public final String LJFF;
    public final SlcContext LJI;
    public final AnchorV4VM LJII;
    public final ConcurrentHashMap<String, C333060Cur> LJIIIIZZ;
    public String LJIIIZ;
    public PendantContainerVO LJIIJ;
    public FrameLayout LJIIJJI;
    public C331800Csp LJIIL;
    public PdpPendantVmSDKManager LJIILIIL;

    public final void LJ() {
        IECLiveHybridComponent iECLiveHybridComponent;
        Iterator<Map.Entry<String, C333060Cur>> it = this.LJIIIIZZ.entrySet().iterator();
        while (it.hasNext()) {
            C333060Cur value = it.next().getValue();
            if (value != null && (iECLiveHybridComponent = value.LIZIZ) != null) {
                iECLiveHybridComponent.release();
            }
        }
        this.LJIIIIZZ.clear();
        FrameLayout frameLayout = this.LJIIJJI;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.LJIIJJI = null;
        EventBusWrapper.unregister(this);
        PdpPendantVmSDKManager pdpPendantVmSDKManager = this.LJIILIIL;
        if (pdpPendantVmSDKManager != null) {
            pdpPendantVmSDKManager.LIZ();
        }
        this.LJIILIIL = null;
    }

    public final void LJI() {
        Object objCreateFailure;
        IECLiveHybridComponent iECLiveHybridComponent;
        if (this.LJIIJ == null) {
            return;
        }
        try {
            Iterator<Map.Entry<String, C333060Cur>> it = this.LJIIIIZZ.entrySet().iterator();
            while (it.hasNext()) {
                C333060Cur value = it.next().getValue();
                if (value != null && (iECLiveHybridComponent = value.LIZIZ) != null) {
                    JSONObject jSONObject = new JSONObject();
                    KtSafeMethodExtensionKt.safePut(jSONObject, "identifier", this.LJFF);
                    KtSafeMethodExtensionKt.safePut(jSONObject, "width", Integer.valueOf(ScreenUtils.getScreenWidth2Dp()));
                    KtSafeMethodExtensionKt.safePut(jSONObject, "height", Integer.valueOf(ScreenUtils.getScreenHeight2Dp()));
                    iECLiveHybridComponent.sendJsEvent("pdp_screen_size_change", jSONObject);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.flo7.pen2.pen3", "sensichae", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public final void LIZLLL() {
        ViewGroup viewGroup;
        Object objCreateFailure;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Object tag;
        LynxElementVO lynxElementVO;
        PendantGravity gravity;
        View view;
        View view2;
        if (this.LJIIJ != null && (viewGroup = this.LIZJ) != null && viewGroup.getHeight() > 0 && 1 != 0) {
            try {
                for (Map.Entry<String, C333060Cur> entry : this.LJIIIIZZ.entrySet()) {
                    C333060Cur value = entry.getValue();
                    if (value != null && (view2 = value.LIZ) != null) {
                        layoutParams = view2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                        C333060Cur value2 = entry.getValue();
                        if (value2 != null && (view = value2.LIZ) != null) {
                            tag = view.getTag();
                        } else {
                            tag = null;
                        }
                        if ((tag instanceof LynxElementVO) && (lynxElementVO = (LynxElementVO) tag) != null && (gravity = lynxElementVO.getGravity()) != null) {
                            int i = C329260Coj.LIZ[gravity.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            layoutParams2.topMargin = lynxElementVO.getUseTopMargin();
                                            layoutParams2.leftMargin = lynxElementVO.getUseLeftMargin();
                                            layoutParams2.gravity = 8388659;
                                        }
                                    } else {
                                        layoutParams2.bottomMargin = this.LIZJ.getHeight() + lynxElementVO.getUseBottomMargin();
                                        layoutParams2.rightMargin = lynxElementVO.getUseRightMargin();
                                        layoutParams2.gravity = 8388693;
                                    }
                                } else {
                                    int useTopMargin = lynxElementVO.getUseTopMargin();
                                    int useRightMargin = lynxElementVO.getUseRightMargin();
                                    layoutParams2.topMargin = useTopMargin;
                                    layoutParams2.gravity = 8388661;
                                    layoutParams2.rightMargin = useRightMargin;
                                }
                            } else {
                                int useBottomMargin = lynxElementVO.getUseBottomMargin();
                                int useLeftMargin = lynxElementVO.getUseLeftMargin();
                                layoutParams2.bottomMargin = this.LIZJ.getHeight() + useBottomMargin;
                                layoutParams2.gravity = 8388691;
                                layoutParams2.leftMargin = useLeftMargin;
                            }
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.flo7.pen2.pen3", "nobotsicha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }

    public final void LIZ(PendantContainerVO pendantContainerVO) {
        Object objCreateFailure;
        PendantContainerVO pendantContainerVOMerge;
        AnchorV4VM anchorV4VM;
        int i;
        if (this.LJIIJJI == null) {
            FrameLayout frameLayout = new FrameLayout(this.LIZ);
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                LJFF(-1, -1, frameLayout, viewGroup);
            }
            this.LJIIJJI = frameLayout;
            C331800Csp c331800Csp = this.LJIIL;
            if (c331800Csp != null && (i = c331800Csp.LIZJ) > 0) {
                int statusBarHeight = i + StatusBarUtils.getStatusBarHeight(this.LIZ);
                FrameLayout frameLayout2 = this.LJIIJJI;
                if (frameLayout2 != null) {
                    C333070Cus.LIZ(frameLayout2, statusBarHeight);
                }
            }
        }
        FrameLayout frameLayout3 = this.LJIIJJI;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        }
        if (pendantContainerVO == null) {
            return;
        }
        try {
            PendantContainerVO pendantContainerVO2 = this.LJIIJ;
            if (pendantContainerVO2 == null || (pendantContainerVOMerge = pendantContainerVO2.merge(pendantContainerVO)) == null) {
                pendantContainerVOMerge = pendantContainerVO;
            }
            this.LJIIJ = pendantContainerVOMerge;
            List<LynxElementVO> leftBottom = pendantContainerVO.getLeftBottom();
            if (leftBottom != null) {
                Iterator<T> it = leftBottom.iterator();
                while (it.hasNext()) {
                    LIZIZ((LynxElementVO) it.next());
                }
            }
            List<LynxElementVO> topRight = pendantContainerVO.getTopRight();
            if (topRight != null) {
                Iterator<T> it2 = topRight.iterator();
                while (it2.hasNext()) {
                    LIZIZ((LynxElementVO) it2.next());
                }
            }
            List<LynxElementVO> topLeft = pendantContainerVO.getTopLeft();
            if (topLeft != null) {
                Iterator<T> it3 = topLeft.iterator();
                while (it3.hasNext()) {
                    LIZIZ((LynxElementVO) it3.next());
                }
            }
            List<LynxElementVO> rightBottom = pendantContainerVO.getRightBottom();
            if (rightBottom != null) {
                Iterator<T> it4 = rightBottom.iterator();
                while (it4.hasNext()) {
                    LIZIZ((LynxElementVO) it4.next());
                }
            }
            LIZLLL();
            if (C334320Cwt.LJFF == 1 && (anchorV4VM = this.LJII) != null) {
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.flo7.pen2.pen3", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdatePendantPosition(C333260CvB event) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        String str;
        Object tag;
        LynxElementVO lynxElementVO;
        PendantGravity gravity;
        int height;
        Intrinsics.checkNotNullParameter(event, "event");
        String pendantId = event.LIZ;
        Integer num = event.LIZIZ;
        if (num != null) {
            numValueOf = Integer.valueOf(C357840Dtj.LIZIZ(num));
        } else {
            numValueOf = null;
        }
        Integer num2 = event.LIZJ;
        if (num2 != null) {
            numValueOf2 = Integer.valueOf(C357840Dtj.LIZIZ(num2));
        } else {
            numValueOf2 = null;
        }
        Integer num3 = event.LIZLLL;
        if (num3 != null) {
            numValueOf3 = Integer.valueOf(C357840Dtj.LIZIZ(num3));
        } else {
            numValueOf3 = null;
        }
        Integer num4 = event.LJ;
        if (num4 != null) {
            numValueOf4 = Integer.valueOf(C357840Dtj.LIZIZ(num4));
        } else {
            numValueOf4 = null;
        }
        Intrinsics.checkNotNullParameter(pendantId, "pendantId");
        Iterator<Map.Entry<String, C333060Cur>> it = this.LJIIIIZZ.entrySet().iterator();
        while (it.hasNext()) {
            C333060Cur value = it.next().getValue();
            if (value != null) {
                str = value.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, pendantId)) {
                View view = value.LIZ;
                if (view != null) {
                    tag = view.getTag();
                } else {
                    tag = null;
                }
                if (tag instanceof LynxElementVO) {
                    lynxElementVO = (LynxElementVO) tag;
                } else {
                    lynxElementVO = null;
                }
                if (numValueOf4 == null) {
                    continue;
                } else {
                    if (lynxElementVO != null) {
                        gravity = lynxElementVO.getGravity();
                    } else {
                        gravity = null;
                    }
                    View view2 = value.LIZ;
                    if (gravity != null && view2 != null) {
                        int i = C329260Coj.LIZ[gravity.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        if (numValueOf2 != null) {
                                            C333070Cus.LJFF(view2, numValueOf2.intValue());
                                        }
                                        if (numValueOf != null) {
                                            C333070Cus.LIZJ(view2, numValueOf.intValue());
                                        }
                                        C333070Cus.LIZIZ(8388659, view2);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    ViewGroup viewGroup = this.LIZJ;
                                    if (viewGroup != null) {
                                        C333070Cus.LIZ(view2, numValueOf4.intValue() + viewGroup.getHeight());
                                    } else {
                                        new ALambdaS532S0200000_7(view2, numValueOf4, 81);
                                    }
                                    if (numValueOf3 != null) {
                                        C333070Cus.LJ(view2, numValueOf3.intValue());
                                    }
                                    C333070Cus.LIZIZ(8388693, view2);
                                }
                            } else {
                                if (numValueOf2 != null) {
                                    C333070Cus.LJFF(view2, numValueOf2.intValue());
                                }
                                if (numValueOf3 != null) {
                                    C333070Cus.LJ(view2, numValueOf3.intValue());
                                }
                                C333070Cus.LIZIZ(8388661, view2);
                            }
                        } else {
                            ViewGroup viewGroup2 = this.LIZJ;
                            if (viewGroup2 != null) {
                                C333070Cus.LIZ(view2, numValueOf4.intValue() + viewGroup2.getHeight());
                            } else {
                                new ALambdaS532S0200000_7(view2, numValueOf4, 80);
                            }
                            if (numValueOf != null) {
                                C333070Cus.LIZJ(view2, numValueOf.intValue());
                            }
                            C333070Cus.LIZIZ(8388691, view2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pendant_id:");
                        sb.append(pendantId);
                        sb.append(", leftMargin:");
                        sb.append(numValueOf);
                        sb.append(", topMargin:");
                        sb.append(numValueOf2);
                        sb.append(", rightMargin:");
                        sb.append(numValueOf3);
                        sb.append(", bottomMargin:");
                        int iIntValue = numValueOf4.intValue();
                        ViewGroup viewGroup3 = this.LIZJ;
                        if (viewGroup3 != null) {
                            height = viewGroup3.getHeight();
                        } else {
                            height = 0;
                        }
                        sb.append(iIntValue + height);
                        StringBuilderCache.release(sb);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO r20) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerComponent.LIZIZ(com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO):void");
    }

    public static int LIZJ(PendantContainerComponent pendantContainerComponent, C319930CZg c319930CZg) {
        Integer num;
        int iIntValue;
        pendantContainerComponent.getClass();
        if (c319930CZg != null && (num = c319930CZg.LIZ) != null) {
            if (num.intValue() == 0) {
                Integer num2 = c319930CZg.LIZIZ;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                return C357840Dtj.LIZIZ(Integer.valueOf(iIntValue));
            }
            if (num.intValue() != 2) {
                num.intValue();
                return -2;
            }
            return -2;
        }
        return -2;
    }

    public static void LJFF(int i, int i2, View child, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.getParent() != null) {
            ViewParent parent2 = child.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, child);
        }
        parent.addView(child, i, i2);
    }

    public PendantContainerComponent(Context context, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, ViewGroup viewGroup4, String str, SlcContext slcContext, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = viewGroup;
        this.LIZJ = viewGroup2;
        this.LIZLLL = viewGroup3;
        this.LJ = viewGroup4;
        this.LJFF = str;
        this.LJI = slcContext;
        this.LJII = anchorV4VM;
        this.LJIIIIZZ = new ConcurrentHashMap<>();
        if (viewGroup2 != null) {
            viewGroup2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CvY
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.a.LIZLLL();
                }
            });
        }
        EventBusWrapper.register(this);
    }
}
