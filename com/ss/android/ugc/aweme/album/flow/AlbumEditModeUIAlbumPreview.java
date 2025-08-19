package com.ss.android.ugc.aweme.album.flow;

import X.C0XNL;
import X.InterfaceC672920QKx;
import X.InterfaceC675100QTh;
import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.flow.AlbumEditModeUIAlbumPreview;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.AlbumEditMode;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class AlbumEditModeUIAlbumPreview extends FlowControlUIAlbumPreviewBottom {
    public final FragmentActivity a;
    public final AvAlbumModel b;
    public final ShortVideoContext c;
    public final ArrayList<MediaModel> d;
    public final ChooseMediaViewModel e;
    public final Function1<Long, Unit> f;
    public DmtTextView g;
    public View h;
    public InterfaceC672920QKx i;
    public long j;
    public DuxCheckBox k;

    public final FragmentActivity getActivity() {
        return this.a;
    }

    public final DuxCheckBox getCheckBox() {
        return this.k;
    }

    public final InterfaceC672920QKx getController() {
        return this.i;
    }

    public final long getCurSelectId() {
        return this.j;
    }

    public final View getEditView() {
        return this.h;
    }

    public final ShortVideoContext getShortVideoContext() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumPreviewBottom
    public DmtTextView getSureTextView() {
        return this.g;
    }

    public final DmtTextView getTextView() {
        return this.g;
    }

    public final void setCheckBox(DuxCheckBox duxCheckBox) {
        this.k = duxCheckBox;
    }

    public final void setController(InterfaceC672920QKx interfaceC672920QKx) {
        this.i = interfaceC672920QKx;
    }

    public final void setCurSelectId(long j) {
        this.j = j;
    }

    public final void setEditView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.h = view;
    }

    public final void setTextView(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.g = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.AlbumEditModeUIAlbumPreview", "com_ss_android_ugc_aweme_album_flow_AlbumEditModeUIAlbumPreview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z, boolean z2, boolean z3) {
        List<MyMediaModel> listLJIIL;
        int i;
        FlowConfig flowConfig;
        AlbumEditMode albumEditMode;
        InterfaceC672920QKx interfaceC672920QKx = this.i;
        MyMediaModel myMediaModel = null;
        if (interfaceC672920QKx == null || (listLJIIL = interfaceC672920QKx.LJIIL()) == null || !(!listLJIIL.isEmpty())) {
            listLJIIL = this.d;
        }
        ListIterator<MyMediaModel> listIterator = listLJIIL.listIterator(listLJIIL.size());
        while (true) {
            i = 0;
            if (!listIterator.hasPrevious()) {
                break;
            }
            MyMediaModel myMediaModelPrevious = listIterator.previous();
            if (myMediaModelPrevious.getId() == this.j) {
                myMediaModel = myMediaModelPrevious;
                break;
            }
        }
        if (myMediaModel == null) {
            this.h.setVisibility(8);
            return;
        }
        Creation creation = this.c.U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (albumEditMode = flowConfig.getAlbumEditMode()) != null) {
            if (z && !z3) {
                View view = this.h;
                if (!Intrinsics.areEqual(albumEditMode.getEnablePhotoEdit(), Boolean.TRUE)) {
                    i = 8;
                }
                view.setVisibility(i);
                return;
            }
            if (z2) {
                View view2 = this.h;
                if (!Intrinsics.areEqual(albumEditMode.getEnableVideoEdit(), Boolean.TRUE)) {
                    i = 8;
                }
                view2.setVisibility(i);
                return;
            }
            if (!z3) {
                return;
            }
            View view3 = this.h;
            if (!Intrinsics.areEqual(albumEditMode.getEnableLivePhotoEdit(), Boolean.TRUE)) {
                i = 8;
            }
            view3.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AlbumEditModeUIAlbumPreview(FragmentActivity activity, AvAlbumModel avAlbumModel, ShortVideoContext shortVideoContext, ArrayList<MediaModel> selectMediaModel, ChooseMediaViewModel chooseMediaViewModel, Function1<? super Long, Unit> editResource) {
        boolean zAreEqual;
        int i;
        FlowConfig flowConfig;
        AlbumEditMode albumEditMode;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        Intrinsics.checkNotNullParameter(editResource, "editResource");
        this.a = activity;
        this.b = avAlbumModel;
        this.c = shortVideoContext;
        this.d = selectMediaModel;
        this.e = chooseMediaViewModel;
        this.f = editResource;
        Creation creation = shortVideoContext.U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (albumEditMode = flowConfig.getAlbumEditMode()) != null) {
            zAreEqual = Intrinsics.areEqual(albumEditMode.getShowOriginPic(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        if (zAreEqual) {
            i = R.layout.__res_0x7f0d1ee2;
        } else {
            i = R.layout.__res_0x7f0d1ee1;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ea__res_0x7f0a2099);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (zAreEqual) {
            DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c9c);
            this.k = duxCheckBox;
            if (duxCheckBox != null) {
                duxCheckBox.setChecked(avAlbumModel.v4);
            }
            DuxCheckBox duxCheckBox2 = this.k;
            if (duxCheckBox2 != null) {
                duxCheckBox2.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0QPD
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        AlbumEditModeUIAlbumPreview albumEditModeUIAlbumPreview = this.LIZ;
                        albumEditModeUIAlbumPreview.b.v4 = z;
                        if (z) {
                            ChooseMediaViewModel chooseMediaViewModel2 = albumEditModeUIAlbumPreview.e;
                            if (chooseMediaViewModel2 != null) {
                                chooseMediaViewModel2.Ll1();
                                return;
                            }
                            return;
                        }
                        ChooseMediaViewModel chooseMediaViewModel3 = albumEditModeUIAlbumPreview.e;
                        if (chooseMediaViewModel3 == null) {
                            return;
                        }
                        chooseMediaViewModel3.Gl1();
                    }
                });
            }
        }
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.Zk1(activity, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.AlbumEditModeUIAlbumPreview$2$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 123));
            chooseMediaViewModel.Zk1(activity, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.AlbumEditModeUIAlbumPreview$2$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewDockerDelMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 124));
            chooseMediaViewModel.Zk1(activity, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.AlbumEditModeUIAlbumPreview$2$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getOriginPicState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 125));
        }
        View view = this.h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 315));
        addView(viewInflate, layoutParams);
    }
}
