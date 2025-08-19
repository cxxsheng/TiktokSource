package com.ss.android.ugc.aweme.o.oplayer.modules.render;

import X.C09B0;
import X.C09DR;
import X.C09DT;
import X.C0G0D;
import X.C0Y56;
import X.C1683440tnf;
import X.C1683860toL;
import X.C1684170toq;
import X.C941520aV1;
import X.InterfaceC1684020tob;
import X.InterfaceC1684060tof;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC20176913qO;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.render.DRenderAbility;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.render.ORenderViewPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class ORenderViewPresenter extends OBasePlayerPresenter {
    public final RenderType b;
    public final C1683860toL c;
    public final DClientConfig d;
    public float e;
    public float f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C1684170toq j;
    public final Lazy k;
    public InterfaceC1684060tof l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11464m;

    public final C09DT U() {
        return (C09DT) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        View view;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        QArchLiveData<RenderType> qArchLiveData2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJJIJIIJI(this.j);
        }
        this.a = null;
        C09DT c09dtU = U();
        if (c09dtU != null && (qArchLiveData2 = c09dtU.c) != null) {
            qArchLiveData2.removeObserver((Observer) this.h.getValue());
        }
        C09DT c09dtU2 = U();
        if (c09dtU2 != null && (qArchLiveData = c09dtU2.b) != null) {
            qArchLiveData.removeObserver((Observer) this.i.getValue());
        }
        Object parent = getView().getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.k.getValue());
        }
        this.f = -1.0f;
        this.e = -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC1684020tob interfaceC1684020tobLIZJ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        QArchLiveData<RenderType> qArchLiveData2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        String strId;
        C09DR player;
        Surface surface;
        InterfaceC1684120tol interfaceC1684120tolLIZJ3;
        DBaseViewAbility dBaseViewAbility;
        super.onBind(qModel);
        if (!(qModel instanceof C0Y56)) {
            return;
        }
        this.f = -1.0f;
        this.e = -1.0f;
        this.l = ((C0Y56) qModel).getPlayModel();
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        String strId2 = null;
        if (interfaceC1684230tow != null) {
            interfaceC1684020tobLIZJ = interfaceC1684230tow.LIZJ();
        } else {
            interfaceC1684020tobLIZJ = null;
        }
        if ((interfaceC1684020tobLIZJ instanceof DRenderAbility) && (dBaseViewAbility = (DBaseViewAbility) interfaceC1684020tobLIZJ) != null) {
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            dBaseViewAbility.LJLLJ(view);
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow2.LIZJ()) != null && interfaceC1684120tolLIZJ2.isTextureAvailable()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.d;
            InterfaceC1684060tof interfaceC1684060tof = this.l;
            if (interfaceC1684060tof != null) {
                strId = interfaceC1684060tof.id();
            } else {
                strId = null;
            }
            DPlayerLogger.LJIIIIZZ(dClientConfig, "ORenderViewPresenter", "onBind", "isTextureAvailable", strId, 32);
            InterfaceC1684230tow interfaceC1684230tow3 = this.a;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                InterfaceC1684230tow interfaceC1684230tow4 = this.a;
                if (interfaceC1684230tow4 != null && (interfaceC1684120tolLIZJ3 = interfaceC1684230tow4.LIZJ()) != null) {
                    surface = interfaceC1684120tolLIZJ3.getSurface();
                } else {
                    surface = null;
                }
                player.setSurface(surface);
            }
        } else {
            InterfaceC1684230tow interfaceC1684230tow5 = this.a;
            if (interfaceC1684230tow5 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow5.LIZJ()) != null) {
                interfaceC1684120tolLIZJ.LLIIJI(this.j);
            }
        }
        C09DT c09dtU = U();
        if (c09dtU != null && (qArchLiveData2 = c09dtU.c) != null) {
            qArchLiveData2.observeForever((Observer) this.h.getValue());
        }
        C09DT c09dtU2 = U();
        if (c09dtU2 != null && (qArchLiveData = c09dtU2.b) != null) {
            qArchLiveData.observeForever((Observer) this.i.getValue());
        }
        if (this.c.LIZLLL) {
            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
            DClientConfig dClientConfig2 = this.d;
            InterfaceC1684060tof interfaceC1684060tof2 = this.l;
            if (interfaceC1684060tof2 != null) {
                strId2 = interfaceC1684060tof2.id();
            }
            DPlayerLogger.LJII(dClientConfig2, "ORenderViewPresenter", "onBind", "resizeWithContainer", strId2, 32);
            getView().setVisibility(4);
            InterfaceC1684060tof interfaceC1684060tof3 = this.l;
            if (interfaceC1684060tof3 == null) {
                return;
            }
            W(interfaceC1684060tof3, new ALambdaS864S0100000_33(this, 723));
            return;
        }
        InterfaceC1684060tof interfaceC1684060tof4 = this.l;
        if (interfaceC1684060tof4 == null) {
            return;
        }
        W(interfaceC1684060tof4, null);
    }

    public final void T(int i, int i2) {
        float fFloatValue;
        float fFloatValue2;
        Pair<Float, Float> containerSize;
        InterfaceC1684060tof interfaceC1684060tof = this.l;
        String strId = null;
        if (interfaceC1684060tof != null && (containerSize = interfaceC1684060tof.getContainerSize()) != null) {
            fFloatValue = containerSize.getFirst().floatValue();
            fFloatValue2 = containerSize.getSecond().floatValue();
        } else {
            fFloatValue = i;
            fFloatValue2 = i2;
        }
        C09DT c09dtU = U();
        if (c09dtU != null && c09dtU.k) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptCheckResize, viewWidth = ");
            sb.append(fFloatValue);
            sb.append(", viewHeight = ");
            sb.append(fFloatValue2);
            sb.append(", view = ");
            sb.append(getView());
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1684060tof interfaceC1684060tof2 = this.l;
            if (interfaceC1684060tof2 != null) {
                strId = interfaceC1684060tof2.id();
            }
            DPlayerLogger.LJIIIIZZ(dClientConfig, "ORenderViewPresenter", "checkResize", strRelease, strId, 32);
            return;
        }
        if (this.e == fFloatValue && this.f == fFloatValue2) {
            return;
        }
        this.e = fFloatValue;
        this.f = fFloatValue2;
        V(fFloatValue, fFloatValue2);
    }

    public final void W(final InterfaceC1684060tof interfaceC1684060tof, final Function0<Unit> function0) {
        final View view;
        if (this.c.LIZLLL) {
            Object parent = getView().getParent();
            if ((parent instanceof View) && (view = (View) parent) != null) {
                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                if (layoutParams != null) {
                    if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        layoutParams2.topToTop = 0;
                        layoutParams2.bottomToBottom = 0;
                        layoutParams2.startToStart = 0;
                        layoutParams2.endToEnd = 0;
                    } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
                    } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
                    } else if (layoutParams instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
                    }
                }
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0tos
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.T(view.getWidth(), view.getHeight());
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
                view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.k.getValue());
                view.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.k.getValue());
                return;
            }
            return;
        }
        View view2 = getView();
        Intrinsics.checkNotNullParameter(view2, "view");
        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        if (layoutParams3 != null) {
            if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.topToTop = 0;
                layoutParams4.bottomToBottom = 0;
                layoutParams4.startToStart = 0;
                layoutParams4.endToEnd = 0;
            } else if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
            } else if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams3).addRule(13);
            } else if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams3).gravity = 17;
            }
            layoutParams3.width = -1;
            layoutParams3.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
        }
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0tor
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float width;
                float height;
                Pair<Float, Float> containerSize = interfaceC1684060tof.getContainerSize();
                if (containerSize != null) {
                    width = containerSize.getFirst().floatValue();
                    height = containerSize.getSecond().floatValue();
                } else {
                    width = this.getView().getWidth();
                    height = this.getView().getHeight();
                }
                this.V(width, height);
            }
        });
    }

    public final void V(float f, float f2) {
        Float fLIZJ;
        float fFloatValue;
        InterfaceC1684060tof interfaceC1684060tof;
        RenderType renderTypeLIZIZ;
        String strId;
        String strId2;
        C09B0<Pair<Float, Float>> c09b0;
        FakeHorizontalStruct fakeHorizontalStructLJFF;
        C1683440tnf c1683440tnfLIZ;
        float f3;
        boolean z;
        String strId3;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        QArchLiveData<RenderType> qArchLiveData;
        C1683440tnf c1683440tnfLIZ2;
        float f4 = f;
        InterfaceC1684060tof interfaceC1684060tof2 = this.l;
        if (interfaceC1684060tof2 != null && (c1683440tnfLIZ2 = interfaceC1684060tof2.LIZ()) != null) {
            fFloatValue = c1683440tnfLIZ2.LIZJ;
        } else {
            InterfaceC1684060tof interfaceC1684060tof3 = this.l;
            if (interfaceC1684060tof3 != null && (fLIZJ = interfaceC1684060tof3.LIZJ()) != null) {
                fFloatValue = fLIZJ.floatValue();
            } else {
                return;
            }
        }
        C09DT c09dtU = U();
        if ((c09dtU == null || (qArchLiveData = c09dtU.c) == null || (renderTypeLIZIZ = qArchLiveData.getValue()) == null) && ((interfaceC1684060tof = this.l) == null || (renderTypeLIZIZ = interfaceC1684060tof.LIZIZ()) == null)) {
            renderTypeLIZIZ = this.b;
        }
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewWidth = ");
        sb.append(f4);
        sb.append(", viewHeight = ");
        sb.append(f2);
        sb.append(", videoRadio = ");
        sb.append(fFloatValue);
        sb.append(", view = ");
        sb.append(getView());
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1684060tof interfaceC1684060tof4 = this.l;
        if (interfaceC1684060tof4 != null) {
            strId = interfaceC1684060tof4.id();
        } else {
            strId = null;
        }
        DPlayerLogger.LJIIIIZZ(dClientConfig, "ORenderViewPresenter", "resize", strRelease, strId, 32);
        if (this.c.LIZIZ) {
            InterfaceC1684060tof interfaceC1684060tof5 = this.l;
            if (interfaceC1684060tof5 != null) {
                fakeHorizontalStructLJFF = interfaceC1684060tof5.LJFF();
            } else {
                fakeHorizontalStructLJFF = null;
            }
            InterfaceC1684060tof interfaceC1684060tof6 = this.l;
            if (interfaceC1684060tof6 != null) {
                c1683440tnfLIZ = interfaceC1684060tof6.LIZ();
            } else {
                c1683440tnfLIZ = null;
            }
            if (fakeHorizontalStructLJFF != null && c1683440tnfLIZ != null) {
                int iLJ = (int) (c1683440tnfLIZ.LIZIZ * C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.top)));
                int iLJ2 = (int) (c1683440tnfLIZ.LIZIZ * C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.bottom)));
                C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.left));
                C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.right));
                int i = iLJ2 - iLJ;
                float f5 = i;
                float f6 = c1683440tnfLIZ.LIZ / f5;
                float f7 = f4 / f2;
                if (f7 >= f6) {
                    f3 = (c1683440tnfLIZ.LIZIZ / f5) * f2;
                    f4 = c1683440tnfLIZ.LIZJ * f3;
                    z = false;
                } else {
                    f3 = f4 / c1683440tnfLIZ.LIZJ;
                    z = true;
                }
                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                layoutParams.width = (int) f4;
                layoutParams.height = (int) f3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams);
                double d = f3;
                double dLJ = (f3 / 2) - ((C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.top)) + ((C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.bottom)) - C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.top))) / 2)) * d);
                if (Math.abs(dLJ) > 1.0d) {
                    getView().setTranslationY((float) dLJ);
                }
                String str = "resizeFakeHorizontal: topY = " + iLJ + ", bottomY = " + iLJ2 + ", fakeVideoRealHeight = " + i + ", video.width = " + c1683440tnfLIZ.LIZ + ", video.height = " + c1683440tnfLIZ.LIZIZ + ", fakeInfo.top = " + fakeHorizontalStructLJFF.top + ", fakeInfo.bottom = " + fakeHorizontalStructLJFF.bottom + ", fakeVideoRatio = " + f6 + ", viewRatio = " + f7 + ", finalWidth = " + f4 + ", finalHeight = " + f3 + ", verticalDiff = " + dLJ + ", showMask = " + z;
                DClientConfig dClientConfig2 = this.d;
                InterfaceC1684060tof interfaceC1684060tof7 = this.l;
                if (interfaceC1684060tof7 != null) {
                    strId3 = interfaceC1684060tof7.id();
                } else {
                    strId3 = null;
                }
                DPlayerLogger.LJIIIIZZ(dClientConfig2, "ORenderViewPresenter", "resizeView", str, strId3, 32);
                if (this.f11464m) {
                    this.f11464m = false;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.smy);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        View view = getView();
                        if ((view instanceof FrameLayout) && (viewGroup4 = (ViewGroup) view) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.smx);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        View view2 = getView();
                        if ((view2 instanceof FrameLayout) && (viewGroup3 = (ViewGroup) view2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        }
                    }
                }
                if (z) {
                    View view3 = getView();
                    if (view3 instanceof FrameLayout) {
                        viewGroup = (ViewGroup) view3;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        View view4 = new View(getQContext().context());
                        view4.setId(R.id.smy);
                        SceneContextHookUtil.setViewInvokePoint(view4, "com.ss.android.ugc.aweme.o.oplayer.modules.render.ORenderViewPresenter.resizeFakeHorizontal()");
                        view4.setBackground(ContextCompat.getDrawable(getQContext().context(), R.color.__res_0x7f0603d9));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, new FrameLayout.LayoutParams(-1, (int) (C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.top)) * d), 48));
                        viewGroup.addView(view4);
                    }
                    View view5 = getView();
                    if ((view5 instanceof FrameLayout) && (viewGroup2 = (ViewGroup) view5) != null) {
                        View view6 = new View(getQContext().context());
                        view6.setId(R.id.smx);
                        SceneContextHookUtil.setViewInvokePoint(view6, "com.ss.android.ugc.aweme.o.oplayer.modules.render.ORenderViewPresenter.resizeFakeHorizontal()");
                        view6.setBackground(ContextCompat.getDrawable(getQContext().context(), R.color.__res_0x7f0603d9));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, new FrameLayout.LayoutParams(-1, (int) (d * (1 - C0G0D.LJ(Double.valueOf(fakeHorizontalStructLJFF.bottom)))), 80));
                        viewGroup2.addView(view6);
                    }
                    this.f11464m = true;
                    return;
                }
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams2 = getView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        int i2 = C941520aV1.LIZ[renderTypeLIZIZ.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                if (f4 / f2 > fFloatValue) {
                    layoutParams2.height = (int) (f4 / fFloatValue);
                    layoutParams2.width = (int) f4;
                    C09DT c09dtU2 = U();
                    if (c09dtU2 != null) {
                        c09dtU2.f1319m = (layoutParams2.height - f2) / 2;
                    }
                } else {
                    layoutParams2.width = (int) (fFloatValue * f2);
                    layoutParams2.height = (int) f2;
                    C09DT c09dtU3 = U();
                    if (c09dtU3 != null) {
                        c09dtU3.l = (layoutParams2.width - f4) / 2;
                    }
                }
            }
        } else if (f4 / f2 > fFloatValue) {
            layoutParams2.width = (int) (f2 * fFloatValue);
            layoutParams2.height = -1;
        } else {
            layoutParams2.height = (int) (f4 / fFloatValue);
            layoutParams2.width = -1;
        }
        DClientConfig dClientConfig3 = this.d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("renderType=");
        sb2.append(renderTypeLIZIZ);
        sb2.append(": lp.width = ");
        sb2.append(layoutParams2.width);
        sb2.append(",lp.height = ");
        sb2.append(layoutParams2.height);
        String strRelease2 = StringBuilderCache.release(sb2);
        InterfaceC1684060tof interfaceC1684060tof8 = this.l;
        if (interfaceC1684060tof8 != null) {
            strId2 = interfaceC1684060tof8.id();
        } else {
            strId2 = null;
        }
        DPlayerLogger.LJIIJ(dClientConfig3, "ORenderViewPresenter", "resizeView", strRelease2, strId2, 32);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams2);
        C09DT c09dtU4 = U();
        if (c09dtU4 != null && (c09b0 = c09dtU4.d) != null) {
            c09b0.setValue(TuplesKt.to(Float.valueOf(layoutParams2.width), Float.valueOf(layoutParams2.height)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0toq] */
    public ORenderViewPresenter(RenderType renderType, C1683860toL renderParams, DClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(renderParams, "renderParams");
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.b = renderType;
        this.c = renderParams;
        this.d = clientConfig;
        this.e = -1.0f;
        this.f = -1.0f;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 724));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 725));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 726));
        this.j = new InterfaceC20176913qO() { // from class: X.0toq
            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                String strId;
                C09DR player;
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                ORenderViewPresenter oRenderViewPresenter = this.a;
                DClientConfig dClientConfig = oRenderViewPresenter.d;
                InterfaceC1684060tof interfaceC1684060tof = oRenderViewPresenter.l;
                if (interfaceC1684060tof != null) {
                    strId = interfaceC1684060tof.id();
                } else {
                    strId = null;
                }
                DPlayerLogger.LJIIIIZZ(dClientConfig, "ORenderViewPresenter", "onSurfaceDestroyed", null, strId, 40);
                InterfaceC1684230tow interfaceC1684230tow = this.a.a;
                if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                    player.setSurface(null);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                String strId;
                C09DR player;
                InterfaceC1684120tol interfaceC1684120tolLIZJ;
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DClientConfig dClientConfig = this.a.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("width=");
                sb.append(i);
                sb.append(", height=");
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC1684060tof interfaceC1684060tof = this.a.l;
                Surface surface = null;
                if (interfaceC1684060tof != null) {
                    strId = interfaceC1684060tof.id();
                } else {
                    strId = null;
                }
                DPlayerLogger.LJIIIIZZ(dClientConfig, "ORenderViewPresenter", "onSurfaceAvailable", strRelease, strId, 32);
                InterfaceC1684230tow interfaceC1684230tow = this.a.a;
                if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a.a;
                    if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null) {
                        surface = interfaceC1684120tolLIZJ.getSurface();
                    }
                    player.setSurface(surface);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 722));
    }
}
