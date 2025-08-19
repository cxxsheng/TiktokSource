package com.ss.android.ugc.aweme.album.flow;

import X.C098W;
import X.C0XNL;
import X.InterfaceC672920QKx;
import X.InterfaceC675100QTh;
import Y.ACListenerS18S0200000_4;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.flow.AlbumEditModeUIAlbumBottom;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MediaListState;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.AlbumEditMode;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class AlbumEditModeUIAlbumBottom extends FlowControlUIAlbumBottom {
    public final AvAlbumModel a;
    public final ShortVideoContext b;
    public final ChooseMediaViewModel c;
    public final Function1<Long, Unit> d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DuxCheckBox g;
    public final View h;
    public InterfaceC672920QKx i;
    public final boolean j;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom
    public final void updateSelectMediaSize(int i) {
    }

    public final ChooseMediaViewModel getChooseMediaViewModel() {
        return this.c;
    }

    public final InterfaceC672920QKx getController() {
        return this.i;
    }

    public final ShortVideoContext getShortVideoContext() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
    public DmtTextView getSureTextView() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
    public View getHintTextView() {
        if (this.j) {
            return new View(getContext());
        }
        return this.f;
    }

    public final void LIZ() {
        FlowConfig flowConfig;
        AlbumEditMode albumEditMode;
        View view;
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKx = this.i;
        MediaModel mediaModel = null;
        if (interfaceC672920QKx != null && (listLJIIL = interfaceC672920QKx.LJIIL()) != null && (!listLJIIL.isEmpty())) {
            mediaModel = (MediaModel) CollectionsKt___CollectionsKt.first((List) listLJIIL);
        }
        int i = 8;
        if (mediaModel == null) {
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        Creation creation = this.b.U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (albumEditMode = flowConfig.getAlbumEditMode()) != null) {
            if (mediaModel.isImageType() && !mediaModel.isLivePhotoType()) {
                View view3 = this.h;
                if (view3 != null) {
                    if (Intrinsics.areEqual(albumEditMode.getEnablePhotoEdit(), Boolean.TRUE)) {
                        i = 0;
                    }
                    view3.setVisibility(i);
                    return;
                }
                return;
            }
            if (mediaModel.isLivePhotoType()) {
                View view4 = this.h;
                if (view4 == null) {
                    return;
                }
                if (Intrinsics.areEqual(albumEditMode.getEnableVideoEdit(), Boolean.TRUE)) {
                    i = 0;
                }
                view4.setVisibility(i);
                return;
            }
            if (!mediaModel.isVideoType() || (view = this.h) == null) {
                return;
            }
            if (Intrinsics.areEqual(albumEditMode.getEnableLivePhotoEdit(), Boolean.TRUE)) {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    public final void setController(InterfaceC672920QKx interfaceC672920QKx) {
        this.i = interfaceC672920QKx;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.AlbumEditModeUIAlbumBottom", "com_ss_android_ugc_aweme_album_flow_AlbumEditModeUIAlbumBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AlbumEditModeUIAlbumBottom(FragmentActivity activity, AvAlbumModel avAlbumModel, ShortVideoContext shortVideoContext, ChooseMediaViewModel chooseMediaViewModel, Function1<? super Long, Unit> editResource) {
        boolean zAreEqual;
        View viewInflate;
        FlowConfig flowConfig;
        AlbumEditMode albumEditMode;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(editResource, "editResource");
        this.a = avAlbumModel;
        this.b = shortVideoContext;
        this.c = chooseMediaViewModel;
        this.d = editResource;
        Creation creation = shortVideoContext.U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (albumEditMode = flowConfig.getAlbumEditMode()) != null) {
            zAreEqual = Intrinsics.areEqual(albumEditMode.getShowOriginPic(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.j = zAreEqual;
        if (zAreEqual) {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0239, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0238, (ViewGroup) null);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3nm_res_0x7f0ac081);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j1w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (zAreEqual) {
            DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c9c);
            this.g = duxCheckBox;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d_r);
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (chooseMediaViewModel != null) {
                chooseMediaViewModel.Zk1(activity, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.AlbumEditModeUIAlbumBottom$1$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((ChooseMediaState) obj).getOriginPicState();
                    }
                }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 119));
                MutableLiveData<MediaListState> mutableLiveData = chooseMediaViewModel.r;
                if (mutableLiveData != null) {
                    mutableLiveData.observe(activity, new C098W(new ALambdaS900S0100000_16(this, 120)));
                }
                MutableLiveData<Unit> mutableLiveData2 = chooseMediaViewModel.v;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.observe(activity, new C098W(new ALambdaS900S0100000_16(this, BuildConfig.VERSION_CODE)));
                }
                MutableLiveData<Unit> mutableLiveData3 = chooseMediaViewModel.u;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.observe(activity, new C098W(new ALambdaS900S0100000_16(this, 122)));
                }
            }
            if (duxCheckBox != null) {
                duxCheckBox.setChecked(avAlbumModel.v4);
                duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0QPC
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        AlbumEditModeUIAlbumBottom albumEditModeUIAlbumBottom = this.LIZ;
                        albumEditModeUIAlbumBottom.a.v4 = z;
                        if (z) {
                            ChooseMediaViewModel chooseMediaViewModel2 = albumEditModeUIAlbumBottom.getChooseMediaViewModel();
                            if (chooseMediaViewModel2 != null) {
                                chooseMediaViewModel2.Ll1();
                                return;
                            }
                            return;
                        }
                        ChooseMediaViewModel chooseMediaViewModel3 = albumEditModeUIAlbumBottom.getChooseMediaViewModel();
                        if (chooseMediaViewModel3 == null) {
                            return;
                        }
                        chooseMediaViewModel3.Gl1();
                    }
                });
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this, 91));
            }
        }
        addView(viewInflate, layoutParams);
    }
}
