package com.ss.android.ugc.aweme.feed.widget;

import X.C0ZO6;
import X.C0ZVG;
import X.C920120ZwV;
import X.InterfaceC1616790s4A;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveVoipPreviewLandScapeWidget extends VHWidget {
    public Room o;
    public ImageView p;
    public FrameLayout q;
    public View r;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveVoipPreviewLandScapeWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        ui();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        this.p = null;
        this.q = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.geb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 446), 166))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    public final void ui() {
        boolean z;
        StreamUrlExtra streamUrlExtra;
        Room room;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Room room2;
        RoomAuthStatus roomAuthStatus;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (rotation != 1 && rotation != 3) {
            z = false;
        } else {
            z = true;
        }
        Room room3 = this.o;
        ViewParent parent = null;
        if (room3 != null) {
            streamUrlExtra = room3.getStreamUrlExtra();
        } else {
            streamUrlExtra = null;
        }
        Room room4 = this.o;
        if ((room4 == null || room4.getRoomAuthStatus() == null || ((room2 = this.o) != null && (roomAuthStatus = room2.getRoomAuthStatus()) != null && roomAuthStatus.isEnableSwitchLandscape())) && ((streamUrlExtra != null && streamUrlExtra.getWidth() > streamUrlExtra.getHeight()) || ((room = this.o) != null && room.isCompoundScene()))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && z2) {
            Context context2 = this.context;
            if (context2 != null) {
                if (this.q == null) {
                    this.q = new FrameLayout(context2);
                    ImageView imageView = new ImageView(context2);
                    this.p = imageView;
                    imageView.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f084333));
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams3.gravity = 85;
                    float f = 2;
                    layoutParams3.rightMargin = (int) (UIUtils.dip2Px(this.context, 4.0f) / f);
                    layoutParams3.bottomMargin = (int) (UIUtils.dip2Px(this.context, 4.0f) / f);
                    FrameLayout frameLayout = this.q;
                    if (frameLayout != null) {
                        frameLayout.addView(this.p, layoutParams3);
                    }
                }
                FrameLayout frameLayout2 = this.q;
                if (frameLayout2 != null) {
                    parent = frameLayout2.getParent();
                }
                if (!Intrinsics.areEqual(parent, this.containerView)) {
                    GifImageSpanUtilsKt.tryCatch(new ALambdaS853S0100000_22(this, 707), AFLambdaS353S0000000_1.get$arr$(280));
                    ViewGroup viewGroup = this.containerView;
                    if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                        viewGroup.addView(this.q);
                    }
                }
            }
            final View view = this.r;
            if (view != null) {
                if (view.getX() == 0.0f && view.getY() == 0.0f) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Zmi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams4;
                            ViewGroup.LayoutParams layoutParams5;
                            FrameLayout frameLayout3 = this.a.q;
                            if (frameLayout3 != null) {
                                frameLayout3.setX(view.getX());
                            }
                            FrameLayout frameLayout4 = this.a.q;
                            if (frameLayout4 != null) {
                                frameLayout4.setY(view.getY());
                            }
                            FrameLayout frameLayout5 = this.a.q;
                            if (frameLayout5 != null && (layoutParams5 = frameLayout5.getLayoutParams()) != null) {
                                layoutParams5.width = view.getWidth();
                            }
                            FrameLayout frameLayout6 = this.a.q;
                            if (frameLayout6 != null && (layoutParams4 = frameLayout6.getLayoutParams()) != null) {
                                layoutParams4.height = view.getHeight();
                            }
                        }
                    });
                } else {
                    FrameLayout frameLayout3 = this.q;
                    if (frameLayout3 != null) {
                        frameLayout3.setX(view.getX());
                    }
                    FrameLayout frameLayout4 = this.q;
                    if (frameLayout4 != null) {
                        frameLayout4.setY(view.getY());
                    }
                    FrameLayout frameLayout5 = this.q;
                    if (frameLayout5 != null && (layoutParams2 = frameLayout5.getLayoutParams()) != null) {
                        layoutParams2.width = view.getWidth();
                    }
                    FrameLayout frameLayout6 = this.q;
                    if (frameLayout6 != null && (layoutParams = frameLayout6.getLayoutParams()) != null) {
                        layoutParams.height = view.getHeight();
                    }
                }
            }
            FrameLayout frameLayout7 = this.q;
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(0);
            }
            ImageView imageView2 = this.p;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS59S0100000_22(this, 33));
                return;
            }
            return;
        }
        FrameLayout frameLayout8 = this.q;
        if (frameLayout8 == null) {
            return;
        }
        frameLayout8.setVisibility(8);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        boolean z = Eh() instanceof C920120ZwV;
        this.o = room;
    }
}
