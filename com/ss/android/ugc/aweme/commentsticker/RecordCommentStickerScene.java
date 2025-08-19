package com.ss.android.ugc.aweme.commentsticker;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C0T31;
import X.C1FXB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C706770RhA;
import X.C728860Sbh;
import X.C742790SyA;
import X.C742860SyH;
import X.C743500SzJ;
import X.C743860Szt;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC685800QoR;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688340QsX;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC726820SWf;
import X.InterfaceC742920SyN;
import X.InterfaceC743140Syj;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerScene;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class RecordCommentStickerScene extends Scene implements InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f9039t;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public Rect c;
    public int d;
    public int e;
    public boolean f;
    public C728860Sbh g;
    public C743860Szt h;
    public ViewGroup i;
    public C742790SyA j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9040m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final C680150QfK s;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final InterfaceC689590QuY LLJJIJIIJIL() {
        return (InterfaceC689590QuY) this.n.getValue(this, f9039t[0]);
    }

    public final InterfaceC685800QoR LLJJIJIL() {
        return (InterfaceC685800QoR) this.o.getValue(this, f9039t[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.q.getValue(this, f9039t[3]);
    }

    public final boolean LLJJJIL() {
        String strP1;
        InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL = LLJJIJIIJIL();
        if (interfaceC689590QuYLLJJIJIIJIL != null) {
            strP1 = interfaceC689590QuYLLJJIJIIJIL.P1();
        } else {
            strP1 = null;
        }
        InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL2 = LLJJIJIIJIL();
        if (interfaceC689590QuYLLJJIJIIJIL2 == null || !interfaceC689590QuYLLJJIJIIJIL2.mH()) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (!Intrinsics.areEqual(strP1, FamiliarRecordPageUtil.LJ)) {
                InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.p.getValue(this, f9039t[2]);
                if (interfaceC687510QrC != null && interfaceC687510QrC.Kd1()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final void LLJJL() {
        getShortVideoContext().s.setDeleted(true);
        ViewGroup viewGroup = this.i;
        C742790SyA c742790SyA = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup = null;
        }
        C742790SyA c742790SyA2 = this.j;
        if (c742790SyA2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
        } else {
            c742790SyA = c742790SyA2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c742790SyA);
        CreativeMonitorExperiment.LJII("delete_video_sticker", AFLambdaS371S0000000_16.get$arr$(80));
    }

    public final void LLJLIL() {
        C742790SyA c742790SyA = this.j;
        C742790SyA c742790SyA2 = null;
        if (c742790SyA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
            c742790SyA = null;
        }
        if (c742790SyA.getLayoutParams() == null) {
            return;
        }
        C742790SyA c742790SyA3 = this.j;
        if (c742790SyA3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
        } else {
            c742790SyA2 = c742790SyA3;
        }
        TimonTransmit.android_view_View_post(c742790SyA2, new Runnable() { // from class: X.0SzG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
                C742790SyA c742790SyA4 = this.a.j;
                C743860Szt c743860Szt = null;
                if (c742790SyA4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA4 = null;
                }
                aVScreenAdaptPresenter.LIZJ(9, 16, c742790SyA4);
                C742790SyA c742790SyA5 = this.a.j;
                if (c742790SyA5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA5 = null;
                }
                int[] iArrLIZ = C0SWE.LIZ(9, 16, c742790SyA5);
                int i = iArrLIZ[0];
                int i2 = iArrLIZ[1];
                RecordCommentStickerScene recordCommentStickerScene = this.a;
                recordCommentStickerScene.d = i;
                recordCommentStickerScene.e = i2;
                recordCommentStickerScene.f = true;
                C742790SyA c742790SyA6 = recordCommentStickerScene.j;
                if (c742790SyA6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA6 = null;
                }
                c742790SyA6.d = i;
                c742790SyA6.e = i2;
                C743860Szt c743860Szt2 = this.a.h;
                if (c743860Szt2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                } else {
                    c743860Szt = c743860Szt2;
                }
                c743860Szt.setDeltaX(this.a.d);
                RecordCommentStickerScene recordCommentStickerScene2 = this.a;
                CommentVideoModel commentVideoModel = recordCommentStickerScene2.getShortVideoContext().s;
                Intrinsics.checkNotNullExpressionValue(commentVideoModel, "commentVideoModel");
                recordCommentStickerScene2.LLJJJ(commentVideoModel);
            }
        });
    }

    public final void S9() {
        C742790SyA c742790SyA = this.j;
        C742790SyA c742790SyA2 = null;
        if (c742790SyA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
            c742790SyA = null;
        }
        C1FXB c1fxb = c742790SyA.H;
        if (c1fxb != null) {
            c1fxb.LJ(true);
        }
        C742790SyA c742790SyA3 = this.j;
        if (c742790SyA3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
        } else {
            c742790SyA2 = c742790SyA3;
        }
        c742790SyA2.LJ(false);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (getShortVideoContext().s == null) {
            C742790SyA c742790SyA = this.j;
            if (c742790SyA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                c742790SyA = null;
            }
            c742790SyA.setVisibility(8);
            return;
        }
        CommentVideoModel commentVideoModel = getShortVideoContext().s;
        Intrinsics.checkNotNullExpressionValue(commentVideoModel, "commentVideoModel");
        LLJJJ(commentVideoModel);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordCommentStickerScene.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordCommentStickerScene.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordCommentStickerScene.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordCommentStickerScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordCommentStickerScene.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordCommentStickerScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        f9039t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0SzV] */
    public final void LLJJJ(final CommentVideoModel model) {
        String uiTag;
        CameraShootMode cameraShootModeD2;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL = LLJJIJIIJIL();
        C742790SyA c742790SyA = 0;
        if (interfaceC689590QuYLLJJIJIIJIL == null || (uiTag = interfaceC689590QuYLLJJIJIIJIL.P1()) == null) {
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.p.getValue(this, f9039t[2]);
            if (interfaceC687510QrC != null && (cameraShootModeD2 = interfaceC687510QrC.d2()) != null) {
                uiTag = cameraShootModeD2.getUiTag();
            } else {
                uiTag = null;
            }
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (Intrinsics.areEqual(FamiliarRecordPageUtil.LJIIL, uiTag) || Intrinsics.areEqual(FamiliarRecordPageUtil.LJIILIIL, uiTag) || this.f) {
            return;
        }
        if (!model.hasPositionData()) {
            C742790SyA c742790SyA2 = this.j;
            if (c742790SyA2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                c742790SyA2 = null;
            }
            float fDip2Px = UIUtils.dip2Px(c742790SyA2.getContext(), 16.0f) - this.d;
            C742790SyA c742790SyA3 = this.j;
            if (c742790SyA3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                c742790SyA3 = null;
            }
            Pair pair = new Pair(Float.valueOf(fDip2Px), Float.valueOf(UIUtils.dip2Px(c742790SyA3.getContext(), 96.0f)));
            float fFloatValue = ((Number) pair.getFirst()).floatValue();
            float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
            model.setX(fFloatValue);
            model.setY(fFloatValue2);
        }
        C742790SyA c742790SyA4 = this.j;
        if (c742790SyA4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
            c742790SyA4 = null;
        }
        c742790SyA4.getStickerView().LJ(0.75f, false);
        C742790SyA c742790SyA5 = this.j;
        if (c742790SyA5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
        } else {
            c742790SyA = c742790SyA5;
        }
        c742790SyA.LJJIJ(model, new InterfaceC743140Syj() { // from class: X.0SzV
            @Override // X.InterfaceC743140Syj
            public final void LIZ() {
                C742790SyA c742790SyA6 = this.LIZ.j;
                if (c742790SyA6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA6 = null;
                }
                final RecordCommentStickerScene recordCommentStickerScene = this.LIZ;
                final CommentVideoModel commentVideoModel = model;
                TimonTransmit.android_view_View_post(c742790SyA6, new Runnable() { // from class: X.0SzE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        View view;
                        C742790SyA c742790SyA7 = recordCommentStickerScene.j;
                        C742790SyA c742790SyA8 = null;
                        if (c742790SyA7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA7 = null;
                        }
                        c742790SyA7.LJJIII();
                        C742790SyA c742790SyA9 = recordCommentStickerScene.j;
                        if (c742790SyA9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA9 = null;
                        }
                        c742790SyA9.setVisibility(0);
                        C742790SyA c742790SyA10 = recordCommentStickerScene.j;
                        if (c742790SyA10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA10 = null;
                        }
                        Object stickerView = c742790SyA10.getStickerView();
                        if ((stickerView instanceof View) && (view = (View) stickerView) != null) {
                            view.setVisibility(0);
                        }
                        RecordCommentStickerScene recordCommentStickerScene2 = recordCommentStickerScene;
                        C742790SyA c742790SyA11 = recordCommentStickerScene.j;
                        if (c742790SyA11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA11 = null;
                        }
                        int width = c742790SyA11.getWidth();
                        C742790SyA c742790SyA12 = recordCommentStickerScene.j;
                        if (c742790SyA12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA12 = null;
                        }
                        recordCommentStickerScene2.c = new Rect(0, 0, width, c742790SyA12.getHeight());
                        C742790SyA c742790SyA13 = recordCommentStickerScene.j;
                        if (c742790SyA13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA13 = null;
                        }
                        CommentVideoModel commentVideoModel2 = commentVideoModel;
                        C742790SyA c742790SyA14 = recordCommentStickerScene.j;
                        if (c742790SyA14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA14 = null;
                        }
                        View contentView = c742790SyA14.getContentView();
                        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
                        C742790SyA c742790SyA15 = recordCommentStickerScene.j;
                        if (c742790SyA15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA15 = null;
                        }
                        int width2 = c742790SyA15.getWidth();
                        C742790SyA c742790SyA16 = recordCommentStickerScene.j;
                        if (c742790SyA16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            c742790SyA16 = null;
                        }
                        int height = c742790SyA16.getHeight();
                        c742790SyA13.getClass();
                        C742790SyA.LJJIJIIJI(commentVideoModel2, contentView, width2, height);
                        C743860Szt c743860Szt = recordCommentStickerScene.h;
                        if (c743860Szt == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                            c743860Szt = null;
                        }
                        C728660SbN.LIZ(c743860Szt);
                        Object objLJII = recordCommentStickerScene.b.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC682780QjZ.class);
                        if (interfaceC682780QjZ != null && interfaceC682780QjZ.Ey0()) {
                            C742790SyA c742790SyA17 = recordCommentStickerScene.j;
                            if (c742790SyA17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                            } else {
                                c742790SyA8 = c742790SyA17;
                            }
                            c742790SyA8.setVisibility(4);
                            return;
                        }
                        C742790SyA c742790SyA18 = recordCommentStickerScene.j;
                        if (c742790SyA18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                        } else {
                            c742790SyA8 = c742790SyA18;
                        }
                        c742790SyA8.setVisibility(0);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C742790SyA c742790SyA = null;
        if (getShortVideoContext().s == null) {
            C742790SyA c742790SyA2 = this.j;
            if (c742790SyA2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
            } else {
                c742790SyA = c742790SyA2;
            }
            c742790SyA.setVisibility(8);
            return;
        }
        C743860Szt c743860Szt = this.h;
        if (c743860Szt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
            c743860Szt = null;
        }
        ViewGroup.LayoutParams layoutParams = c743860Szt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = AVScreenAdaptPresenter.LIZ.LIZLLL();
        C743860Szt c743860Szt2 = this.h;
        if (c743860Szt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
            c743860Szt2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c743860Szt2, layoutParams2);
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup = null;
        }
        C743860Szt c743860Szt3 = this.h;
        if (c743860Szt3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
            c743860Szt3 = null;
        }
        viewGroup.addView(c743860Szt3);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup2 = null;
        }
        Context context = viewGroup2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.g = new C728860Sbh(context);
        ViewGroup viewGroup3 = this.i;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup3 = null;
        }
        C728860Sbh c728860Sbh = this.g;
        if (c728860Sbh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
            c728860Sbh = null;
        }
        viewGroup3.addView(c728860Sbh.getContentView());
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(C0R03.class, new ALambdaS901S0100000_17(this, 31));
        C742790SyA c742790SyA3 = this.j;
        if (c742790SyA3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
        } else {
            c742790SyA = c742790SyA3;
        }
        c742790SyA.setStickerEditListener(new InterfaceC742920SyN() { // from class: X.0Sz9
            @Override // X.InterfaceC742920SyN
            public final void LJ() {
            }

            @Override // X.InterfaceC742920SyN
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC742920SyN
            public final void onClick() {
            }

            @Override // X.InterfaceC742920SyN
            public final void LJIIIZ() {
                this.LIZ.LLJJL();
            }

            @Override // X.InterfaceC742920SyN
            public final PointF LJFF() {
                C742790SyA c742790SyA4 = this.LIZ.j;
                C743860Szt c743860Szt4 = null;
                if (c742790SyA4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA4 = null;
                }
                PointF[] fourAnglePoint = c742790SyA4.getFourAnglePoint();
                Iterator it = ArrayIteratorKt.iterator(fourAnglePoint);
                while (it.hasNext()) {
                    PointF pointF = (PointF) it.next();
                    pointF.x += 0.0f;
                    pointF.y += 0.0f;
                }
                C743860Szt c743860Szt5 = this.LIZ.h;
                if (c743860Szt5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                } else {
                    c743860Szt4 = c743860Szt5;
                }
                return c743860Szt4.LIZJ(fourAnglePoint, 0.0f, 0.0f);
            }

            @Override // X.InterfaceC742920SyN
            public final Float LIZ(float f) {
                C743860Szt c743860Szt4 = this.LIZ.h;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                return Float.valueOf(c743860Szt4.LIZ(f));
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LIZJ(float f) {
                C743860Szt c743860Szt4 = this.LIZ.h;
                C742790SyA c742790SyA4 = null;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                C742790SyA c742790SyA5 = this.LIZ.j;
                if (c742790SyA5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                } else {
                    c742790SyA4 = c742790SyA5;
                }
                return c743860Szt4.LIZLLL(c742790SyA4.getFourAnglePoint(), f);
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LJIIIIZZ(float f) {
                C743860Szt c743860Szt4 = this.LIZ.h;
                C742790SyA c742790SyA4 = null;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                C742790SyA c742790SyA5 = this.LIZ.j;
                if (c742790SyA5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                } else {
                    c742790SyA4 = c742790SyA5;
                }
                return c743860Szt4.LJ(c742790SyA4.getFourAnglePoint(), f);
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LJII(float f, float f2) {
                C743860Szt c743860Szt4 = this.LIZ.h;
                C742790SyA c742790SyA4 = null;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                C742790SyA c742790SyA5 = this.LIZ.j;
                if (c742790SyA5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                } else {
                    c742790SyA4 = c742790SyA5;
                }
                return c743860Szt4.LJI(c742790SyA4.getFourAnglePoint(), f, f2);
            }

            @Override // X.InterfaceC742920SyN
            public final int LIZIZ(boolean z, boolean z2, boolean z3) {
                C742790SyA c742790SyA4 = null;
                C743860Szt c743860Szt4 = null;
                if (z) {
                    C743860Szt c743860Szt5 = this.LIZ.h;
                    if (c743860Szt5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    } else {
                        c743860Szt4 = c743860Szt5;
                    }
                    c743860Szt4.LIZIZ();
                    return -1;
                }
                C743860Szt c743860Szt6 = this.LIZ.h;
                if (c743860Szt6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt6 = null;
                }
                C742790SyA c742790SyA5 = this.LIZ.j;
                if (c742790SyA5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                } else {
                    c742790SyA4 = c742790SyA5;
                }
                return c743860Szt6.LJII(c742790SyA4.getFourAnglePoint(), z2, z3, true);
            }

            @Override // X.InterfaceC742920SyN
            public final PointF LJIIJ(float f, float f2, boolean z) {
                C742790SyA c742790SyA4 = this.LIZ.j;
                C743860Szt c743860Szt4 = null;
                if (c742790SyA4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA4 = null;
                }
                PointF[] fourAnglePoint = c742790SyA4.getFourAnglePoint();
                Iterator it = ArrayIteratorKt.iterator(fourAnglePoint);
                while (it.hasNext()) {
                    PointF pointF = (PointF) it.next();
                    pointF.x += f;
                    pointF.y += f2;
                }
                C743860Szt c743860Szt5 = this.LIZ.h;
                if (c743860Szt5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                } else {
                    c743860Szt4 = c743860Szt5;
                }
                return c743860Szt4.LJIIJ(fourAnglePoint, f, f2, z);
            }

            @Override // X.InterfaceC742920SyN
            public final int LIZLLL(float f, float f2, RectF helpBox, C726610SVk c726610SVk, C742870SyI view, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(helpBox, "helpBox");
                RecordCommentStickerScene recordCommentStickerScene = this.LIZ;
                C728860Sbh c728860Sbh2 = null;
                if (z) {
                    C742790SyA c742790SyA4 = recordCommentStickerScene.j;
                    if (c742790SyA4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                        c742790SyA4 = null;
                    }
                    c742790SyA4.getStickerView().LJ(0.75f, false);
                } else {
                    C742790SyA c742790SyA5 = recordCommentStickerScene.j;
                    if (c742790SyA5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                        c742790SyA5 = null;
                    }
                    InterfaceC726910SWo stickerView = c742790SyA5.getStickerView();
                    Intrinsics.checkNotNull(stickerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.timeedit.IEditable");
                    ((C0SX1) stickerView).setAlpha(true);
                }
                C742790SyA c742790SyA6 = recordCommentStickerScene.j;
                if (c742790SyA6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA6 = null;
                }
                boolean zLIZ = C726660SVp.LIZ(recordCommentStickerScene.c, c742790SyA6.getFourAnglePoint());
                C742790SyA c742790SyA7 = recordCommentStickerScene.j;
                if (c742790SyA7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                    c742790SyA7 = null;
                }
                PointF centerViewPoint = c742790SyA7.getCenterViewPoint();
                C728860Sbh c728860Sbh3 = recordCommentStickerScene.g;
                if (c728860Sbh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
                } else {
                    c728860Sbh2 = c728860Sbh3;
                }
                if (c728860Sbh2.LIZ(((int) centerViewPoint.x) + recordCommentStickerScene.d, ((int) centerViewPoint.y) + recordCommentStickerScene.e, z, zLIZ) != 3) {
                    return 0;
                }
                recordCommentStickerScene.LLJJL();
                return 1;
            }
        });
    }

    public RecordCommentStickerScene(AbstractC2274651Dts rootScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = rootScene;
        this.b = diContainer;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 18));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 19));
        this.f9040m = GamoraAlsExtKt.LIZIZ(this, InterfaceC688340QsX.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.s = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        this.i = container;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommentVideoModel commentVideoModel = getShortVideoContext().s;
        Intrinsics.checkNotNullExpressionValue(commentVideoModel, "commentVideoModel");
        C742790SyA c742790SyALIZ = C742860SyH.LIZ(context, commentVideoModel);
        this.j = c742790SyALIZ;
        c742790SyALIZ.setLockMode(true);
        int iLIZLLL = AVScreenAdaptPresenter.LIZ.LIZLLL();
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup = null;
        }
        int iLJIIIZ = C706770RhA.LJIIIZ(viewGroup.getContext());
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup2 = null;
        }
        Pair pair = new Pair(Integer.valueOf(iLJIIIZ), Integer.valueOf(C706770RhA.LJI(viewGroup2.getContext()) - iLIZLLL));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i = C743860Szt.C;
        Context context2 = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
        if (interfaceC726820SWf != null) {
            iIntValue2 = interfaceC726820SWf.LIZ();
        }
        this.h = C743500SzJ.LIZ(context2, iIntValue, iIntValue2, this.d, 1, 0.0f, Float.valueOf(201.0f));
        C742790SyA c742790SyA = this.j;
        if (c742790SyA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
            return null;
        }
        return c742790SyA;
    }
}
