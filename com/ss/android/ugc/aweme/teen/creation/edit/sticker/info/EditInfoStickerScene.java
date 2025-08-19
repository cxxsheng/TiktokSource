package com.ss.android.ugc.aweme.teen.creation.edit.sticker.info;

import X.C0R1K;
import X.C0S1H;
import X.C0SE6;
import X.C0SE8;
import X.C0SEW;
import X.C0SW3;
import X.C0SW8;
import X.C0SWB;
import X.C0SX2;
import X.C2200071Aws;
import X.C2312821FYf;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C717400RyJ;
import X.C726590SVi;
import X.C726880SWl;
import X.C727020SWz;
import X.GestureDetectorOnGestureListenerC2312791FYc;
import X.HandlerC285110Azi;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC726630SVm;
import X.InterfaceC726790SWc;
import X.InterfaceC726810SWe;
import X.InterfaceC726820SWf;
import X.InterfaceC726860SWj;
import X.InterfaceC726870SWk;
import Y.AObjectS308S0100000_17;
import Y.ARunnableS154S0200000_17;
import Y.ATListenerS623S0100000_17;
import android.app.Activity;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.timeedit.TimeEditLayout;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerViewModel;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerViewModel;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.vesdk.VERecordData;
import dmt.av.video.editorfactory.VEVideoEditor;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class EditInfoStickerScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final FrameLayout b;
    public final C680160QfL c;
    public final Lazy d;
    public final C680150QfK e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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

    public final InterfaceC716520Rwt LLJJIJIIJIL() {
        return (InterfaceC716520Rwt) this.d.getValue();
    }

    public final EditInfoStickerViewModel LLJJIJIL() {
        return (EditInfoStickerViewModel) this.f.getValue();
    }

    public final C0SWB LLJJJIL() {
        return (C0SWB) this.h.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        C0SEW c0sew = LLJJJIL().v;
        if (c0sew != null) {
            c0sew.hide();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditInfoStickerScene.class, "veRecordData", "getVeRecordData()Lcom/ss/android/vesdk/VERecordData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditInfoStickerScene.class, "gestureService", "getGestureService()Lcom/bytedance/createx/editor/gesture/IGestureService;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final List<MediaModel> LLJJJ() {
        List<VERecordData.VERecordSegmentData> segmentData;
        ArrayList arrayList = new ArrayList();
        VERecordData vERecordData = (VERecordData) this.c.getValue(this, i[0]);
        if (vERecordData != null && (segmentData = vERecordData.getSegmentData()) != null) {
            for (VERecordData.VERecordSegmentData vERecordSegmentData : segmentData) {
                MediaModel mediaModel = new MediaModel(-1L);
                mediaModel.setFileLocalUriPath(vERecordSegmentData.mVideo);
                mediaModel.setDuration(vERecordSegmentData.mVideoLength / 1000);
                mediaModel.setSpeed(vERecordSegmentData.mVideoSpeed);
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        GestureDetectorOnGestureListenerC2312791FYc gestureDetectorOnGestureListenerC2312791FYc;
        C0SE6 c0se6;
        super.onActivityCreated(bundle);
        C0SWB c0swbLLJJJIL = LLJJJIL();
        T value = LLJJIJIIJIL().Ll().getValue();
        Intrinsics.checkNotNull(value);
        EditInfoStickerConfigure editInfoStickerConfigure = new EditInfoStickerConfigure();
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(185);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        editInfoStickerConfigure.LJFF = aFLambdaS315S0000000_17;
        AFLambdaS430S0000000_17 aFLambdaS430S0000000_17 = AFLambdaS430S0000000_17.get$arr$(6);
        Intrinsics.checkNotNullParameter(aFLambdaS430S0000000_17, "<set-?>");
        editInfoStickerConfigure.LJIIIIZZ = aFLambdaS430S0000000_17;
        new ALambdaS848S0100000_17(this, 339);
        c0swbLLJJJIL.k = (C0S1H) value;
        c0swbLLJJJIL.f2198m = editInfoStickerConfigure;
        C0SWB c0swbLLJJJIL2 = LLJJJIL();
        VEVideoEditor vEVideoEditorSA = LLJJIJIIJIL().sA();
        C2200071Aws c2200071Aws = null;
        if (vEVideoEditorSA != null) {
            c2200071Aws = vEVideoEditorSA.LJI;
        }
        c0swbLLJJJIL2.R = c2200071Aws;
        final C0SWB c0swbLLJJJIL3 = LLJJJIL();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        View view = getView();
        List<MediaModel> listLLJJJ = LLJJJ();
        EditInfoStickerViewModel editInfoStickerViewModelLLJJIJIL = LLJJIJIL();
        c0swbLLJJJIL3.a = fragmentActivity;
        c0swbLLJJJIL3.s = listLLJJJ;
        ArrayList arrayList = (ArrayList) listLLJJJ;
        if (arrayList.size() > 0) {
            c0swbLLJJJIL3.r = ((MediaModel) arrayList.get(0)).getFileLocalUriPath();
        }
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(fragmentActivity);
        QmiHandler.setName2(handlerC285110Azi, "InfoStickerHelper_initWithoutInflate_handler");
        c0swbLLJJJIL3.u = handlerC285110Azi;
        c0swbLLJJJIL3.l = (C0SW8) ViewModelProviders.of(fragmentActivity).get(C0SW8.class);
        c0swbLLJJJIL3.n = view;
        c0swbLLJJJIL3.o = editInfoStickerViewModelLLJJIJIL;
        c0swbLLJJJIL3.w = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        c0swbLLJJJIL3.b = (InfoStickerEditView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.lvm);
        c0swbLLJJJIL3.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.e7k);
        ViewCompat.setAccessibilityDelegate(c0swbLLJJJIL3.b, new AccessibilityDelegateCompat() { // from class: X.0SW9
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (c0swbLLJJJIL3.c.getVisibility() == 0) {
                    accessibilityNodeInfoCompat.setText(c0swbLLJJJIL3.c.getContext().getString(R.string.__res_0x7f11882a));
                } else {
                    accessibilityNodeInfoCompat.setText(c0swbLLJJJIL3.c.getContext().getString(R.string.__res_0x7f11882c));
                }
            }
        });
        c0swbLLJJJIL3.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.iv_play);
        c0swbLLJJJIL3.e = (TimeEditLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id._0is_res_0x7f0aacc8);
        c0swbLLJJJIL3.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.tdq);
        c0swbLLJJJIL3.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.tdo);
        c0swbLLJJJIL3.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.tdv);
        c0swbLLJJJIL3.i = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.tds);
        c0swbLLJJJIL3.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0swbLLJJJIL3.n, R.id.tdt);
        PinHelper pinHelper = new PinHelper(c0swbLLJJJIL3.R, c0swbLLJJJIL3.k, c0swbLLJJJIL3.a);
        c0swbLLJJJIL3.L = pinHelper;
        pinHelper.LJI = new C726880SWl(c0swbLLJJJIL3);
        ViewGroup viewGroup = c0swbLLJJJIL3.j;
        if (viewGroup != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS623S0100000_17(c0swbLLJJJIL3, 6));
        }
        c0swbLLJJJIL3.b.getClass();
        c0swbLLJJJIL3.b.setVisibility(0);
        InfoStickerEditView infoStickerEditView = c0swbLLJJJIL3.b;
        FragmentActivity fragmentActivity2 = c0swbLLJJJIL3.a;
        HandlerC285110Azi handlerC285110Azi2 = c0swbLLJJJIL3.u;
        C0S1H c0s1h = c0swbLLJJJIL3.k;
        EditInfoStickerConfigure editInfoStickerConfigure2 = c0swbLLJJJIL3.f2198m;
        InterfaceC726820SWf interfaceC726820SWf = c0swbLLJJJIL3.N;
        InterfaceC726810SWe interfaceC726810SWe = c0swbLLJJJIL3.o;
        infoStickerEditView.g = c0s1h;
        infoStickerEditView.h = handlerC285110Azi2;
        infoStickerEditView.j = interfaceC726820SWf;
        infoStickerEditView.i = new C0SE6(fragmentActivity2, infoStickerEditView, c0s1h, editInfoStickerConfigure2.LJII);
        infoStickerEditView.D = new C0SW3(infoStickerEditView);
        infoStickerEditView.H = interfaceC726810SWe;
        infoStickerEditView.I = (C0SW8) ViewModelProviders.of(fragmentActivity2).get(C0SW8.class);
        infoStickerEditView.F.LJIIIZ = editInfoStickerConfigure2;
        infoStickerEditView.LIZJ();
        c0swbLLJJJIL3.e.setVisibility(8);
        if (c0swbLLJJJIL3.f2197O != null) {
            c0swbLLJJJIL3.e.getVideoEditView().setViewConfig(c0swbLLJJJIL3.f2197O);
        }
        c0swbLLJJJIL3.b.setOnInfoStickerTimeEdit(new AObjectS308S0100000_17(c0swbLLJJJIL3, 46));
        c0swbLLJJJIL3.b.setOnInfoStickerPinEditClick(new AObjectS308S0100000_17(c0swbLLJJJIL3, 47));
        c0swbLLJJJIL3.b.setITimeEditListener(c0swbLLJJJIL3);
        c0swbLLJJJIL3.b.setPinHelper(c0swbLLJJJIL3.L);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c0swbLLJJJIL3.w.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0SW6
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C0SWB c0swb = c0swbLLJJJIL3;
                C0S1H c0s1h2 = c0swb.k;
                if (c0s1h2 != null) {
                    c0swb.z = (C706770RhA.LJIIIZ(c0swb.a) - c0s1h2.LJJ().width) >> 1;
                    C706770RhA.LIZJ(c0swb.a);
                    c0swb.N.getBottomMargin();
                    c0swb.N.LIZLLL();
                }
            }
        });
        c0swbLLJJJIL3.b.setStickerOnMoveListener(new C726590SVi(c0swbLLJJJIL3));
        c0swbLLJJJIL3.b.i.LJIIJJI = new AObjectS308S0100000_17(c0swbLLJJJIL3, 48);
        C0SWB c0swbLLJJJIL4 = LLJJJIL();
        FrameLayout frameLayout = this.b;
        if (c0swbLLJJJIL4.k != null && frameLayout != null) {
            TimonTransmit.android_view_View_post(c0swbLLJJJIL4.w, new ARunnableS154S0200000_17(c0swbLLJJJIL4, frameLayout, 4));
        }
        LLJJJIL().y = LLJJIJIIJIL().Sh();
        LLJJJIL().x = LLJJIJIIJIL().getFirstFrameBitmap();
        LLJJJIL().l.c = ((EditStickerViewModel) this.g.getValue()).Yk1();
        LLJJJIL().l.d = (MutableLiveData) ((EditStickerViewModel) this.g.getValue()).d.getValue();
        LLJJJIL().l.e = LLJJIJIIJIL().uq0();
        LLJJJIL().l.a = LLJJIJIIJIL().Z31();
        LLJJJIL().l.b = LLJJIJIIJIL().E30();
        subscribeEvent(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getHideHelpBoxEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 70));
        subscribeEvent(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getResetVideoLengthEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 71));
        subscribeEvent(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getUpdateVideoLengthEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 72));
        subscribeEvent(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getRearrangeStickerLayerEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 73));
        subscribeEvent(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getEditViewAnimEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 68));
        subscribeEvent(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getEditViewLayoutEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 69));
        selectNonNullSubscribe(LLJJIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditInfoStickerState) obj).getViewAlpha();
            }
        }, new SubscriptionConfig(), AFLambdaS429S0000000_16.get$arr$(28));
        C717400RyJ.LIZ.clearSticker();
        LLJJJIL().b.setStickerDataChangeListener(new C0SE8() { // from class: X.0SEC
            @Override // X.C0SE8
            public final void LIZIZ(StickerItemModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                C717400RyJ.LIZ.addSticker(item);
            }

            @Override // X.C0SE8
            public final void LIZ(StickerItemModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                C717400RyJ.LIZ.removeSticker(item);
                EditInfoStickerViewModel editInfoStickerViewModelLLJJIJIL2 = this.LIZ.LLJJIJIL();
                editInfoStickerViewModelLLJJIJIL2.getClass();
                editInfoStickerViewModelLLJJIJIL2.setState(new ALambdaS901S0100000_17(item, 263));
            }
        });
        LLJJJIL().E = new InterfaceC726630SVm() { // from class: X.0SW5
            @Override // X.InterfaceC726630SVm
            public final void LIZJ(C0SVZ item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC726630SVm
            public final int LIZLLL(C0SVZ item, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(item, "item");
                return 0;
            }

            @Override // X.InterfaceC726630SVm
            public final Float LIZ(float f) {
                return Float.valueOf(f);
            }

            @Override // X.InterfaceC726630SVm
            public final PointF LIZIZ(C0SVZ item, float f, float f2) {
                Intrinsics.checkNotNullParameter(item, "item");
                return new PointF();
            }

            @Override // X.InterfaceC726630SVm
            public final void LJ(C0SVZ item, int i2, int i3, boolean z, C726600SVj c726600SVj) {
                Intrinsics.checkNotNullParameter(item, "item");
                Boolean value2 = ((EditStickerViewModel) this.LIZ.g.getValue()).Yk1().getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value2, bool) && !Intrinsics.areEqual(((LiveData) ((EditStickerViewModel) this.LIZ.g.getValue()).d.getValue()).getValue(), bool)) {
                    if (z) {
                        this.LIZ.LLJJIJIIJIL().tc(true, true, true);
                        return;
                    } else {
                        this.LIZ.LLJJIJIIJIL().tc(false, true, false);
                        this.LIZ.LLJJJIL().LIZIZ();
                        return;
                    }
                }
                if (this.LIZ.LLJJJIL().H != null) {
                    C0SWB c0swbLLJJJIL5 = this.LIZ.LLJJJIL();
                    if (c0swbLLJJJIL5.f2199t) {
                        c0swbLLJJJIL5.LJIIJ();
                    }
                }
            }
        };
        LLJJJIL().F = new InterfaceC726870SWk() { // from class: X.0SWq
            @Override // X.InterfaceC726870SWk
            public final void onPlay() {
            }

            @Override // X.InterfaceC726870SWk
            public final void onShow() {
            }
        };
        C0SWB c0swbLLJJJIL5 = LLJJJIL();
        C727020SWz c727020SWz = new C0SX2() { // from class: X.0SWz
            @Override // X.C0SX2
            public final void LIZ() {
            }
        };
        InfoStickerEditView infoStickerEditView2 = c0swbLLJJJIL5.b;
        if (infoStickerEditView2 != null && (c0se6 = infoStickerEditView2.i) != null) {
            c0se6.LJI = c727020SWz;
        }
        LLJJJIL().G = new InterfaceC726860SWj() { // from class: X.0SWr
            @Override // X.InterfaceC726860SWj
            public final void LIZ() {
            }

            @Override // X.InterfaceC726860SWj
            public final void LIZIZ() {
            }
        };
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = i;
        FrameLayout rootView = ((InterfaceC726790SWc) c680150QfK.getValue(this, kPropertyArr[1])).getRootView();
        if ((rootView instanceof GestureDetectorOnGestureListenerC2312791FYc) && (gestureDetectorOnGestureListenerC2312791FYc = (GestureDetectorOnGestureListenerC2312791FYc) rootView) != null) {
            gestureDetectorOnGestureListenerC2312791FYc.getScaleGestureDetector().setQuickScaleEnabled(false);
        }
        ((InterfaceC726790SWc) this.e.getValue(this, kPropertyArr[1])).LJ(new C2312821FYf(100, LLJJJIL().b.getGestureListener()));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public EditInfoStickerScene(ObjectContainer diContainer, FrameLayout borderLineLayout) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(borderLineLayout, "borderLineLayout");
        this.a = diContainer;
        this.b = borderLineLayout;
        this.c = C680170QfM.LIZIZ(diContainer, VERecordData.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC726790SWc.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditInfoStickerViewModel.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 20));
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 340));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(186));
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d35fa, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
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

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
