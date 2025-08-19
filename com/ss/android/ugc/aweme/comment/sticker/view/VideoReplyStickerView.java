package com.ss.android.ugc.aweme.comment.sticker.view;

import X.AbstractC740430SuM;
import X.C0R66;
import X.C0SWV;
import X.C0TMS;
import X.C0XNL;
import X.C2308881FJb;
import X.C421590GYg;
import X.C742990SyU;
import X.HandlerC285110Azi;
import X.InterfaceC2308961FJj;
import X.InterfaceC2308971FJk;
import X.InterfaceC726530SVc;
import X.InterfaceC726910SWo;
import X.InterfaceC742960SyR;
import X.InterfaceC743140Syj;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class VideoReplyStickerView extends RelativeLayout implements C0SWV<C2308881FJb>, InterfaceC726910SWo, InterfaceC742960SyR {
    public View a;
    public InterfaceC2308961FJj b;
    public CommentVideoModel c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public InterfaceC743140Syj j;

    public void setController(InterfaceC2308971FJk controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    public void setPlayPosition(long j) {
    }

    @Override // X.InterfaceC742960SyR
    public final boolean LIZ() {
        return this.i;
    }

    public final CommentVideoModel getData() {
        return this.c;
    }

    private final SmartImageView getCoverView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final SmartImageView getIconView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DmtTextView getNameView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final DmtTextView getTitleView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final LottieAnimationView getLoadingView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    @Override // X.C0SWV
    public final int LJFF() {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        CommentVideoModel commentVideoModel;
        InteractStickerStruct interactStickerStruct;
        InteractStickerStruct interactStickerStructLLD;
        if (this.c == null) {
            this.c = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null);
        }
        CommentVideoModel commentVideoModel2 = this.c;
        if (commentVideoModel2 == null) {
            commentVideoModel = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null);
        } else {
            commentVideoModel = new CommentVideoModel("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, commentVideoModel2.getType(), commentVideoModel2.getTitle(), commentVideoModel2.getCoverImage(), commentVideoModel2.getAwemeType(), commentVideoModel2.getPublishInCommentPanel(), "", "", 0, null, null, null, -1, 0, null);
            commentVideoModel.setStartTime(commentVideoModel2.getStartTime());
            commentVideoModel.setEndTime(commentVideoModel2.getEndTime());
        }
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null && (interactStickerStructLLD = interfaceC2308961FJj.LLD()) != null) {
            interactStickerStruct = new InteractStickerStruct();
            interactStickerStruct.setType(interactStickerStructLLD.getType());
            interactStickerStruct.setIndex(interactStickerStructLLD.getIndex());
            interactStickerStruct.setAttr(interactStickerStructLLD.getAttr());
            interactStickerStruct.setTrackList(interactStickerStructLLD.getTrackList());
        } else {
            interactStickerStruct = new InteractStickerStruct();
        }
        return new C2308881FJb(commentVideoModel, interactStickerStruct);
    }

    public void setDumpData(InterfaceC2308961FJj dumpData) {
        Intrinsics.checkNotNullParameter(dumpData, "dumpData");
        this.b = dumpData;
    }

    @Override // X.InterfaceC742960SyR
    public void setTouching(boolean z) {
        if (z == this.i) {
            return;
        }
        this.i = z;
    }

    @Override // X.C0SX1
    public void setAlpha(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3137255f;
        }
        LJ(f, false);
    }

    @Override // X.InterfaceC726910SWo
    public void setEndTime(int i) {
        CommentVideoModel data = getData();
        if (data != null) {
            data.setEndTime(i);
        }
    }

    @Override // X.InterfaceC726910SWo
    public void setStartTime(int i) {
        CommentVideoModel data = getData();
        if (data != null) {
            data.setStartTime(i);
        }
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        if (getData() != null) {
            CommentVideoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                CommentVideoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.st.v.VideoReplyStickerView", "com_ss_android_ugc_aweme_comment_sticker_view_VideoReplyStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC726910SWo
    public final void LJ(float f, boolean z) {
        setAlpha(f);
    }

    @Override // X.InterfaceC742960SyR
    public final void LIZLLL(CommentVideoModel commentVideoModel, C742990SyU c742990SyU) {
        setVisibility(4);
        this.j = c742990SyU;
        this.c = commentVideoModel;
        if (commentVideoModel != null) {
            DmtTextView nameView = getNameView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(commentVideoModel.getUserName());
            nameView.setText(StringBuilderCache.release(sb));
            getTitleView().setText(commentVideoModel.getTitle());
            TimonTransmit.android_view_View_post(getLoadingView(), new Runnable() { // from class: X.1FJZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getLoadingView().playAnimation();
                }
            });
            AVFrescoHelper.bindImage(getCoverView(), commentVideoModel.getCoverImage());
            Integer awemeType = commentVideoModel.getAwemeType();
            if (awemeType != null && awemeType.intValue() == 68) {
                getIconView().setImageResource(R.drawable.__res_0x7f0831fc);
            } else {
                getIconView().setImageResource(R.drawable.__res_0x7f083201);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1FJS
            public final /* synthetic */ boolean b = true;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View view = this.a.a;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                    view = null;
                }
                if (view.getWidth() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    this.a.requestLayout();
                    if (this.b) {
                        this.a.setVisibility(0);
                    }
                    InterfaceC743140Syj interfaceC743140Syj = this.a.j;
                    if (interfaceC743140Syj != null) {
                        interfaceC743140Syj.LIZ();
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoReplyStickerView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3773, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = null;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setElevation(UIUtils.dip2Px(2.0f));
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        } else {
            view = view2;
        }
        view.setPadding(0, 0, 0, 0);
        setVisibility(8);
        Activity activityLIZ = C421590GYg.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        QmiHandler.setName2(new HandlerC285110Azi(C0R66.LJI(this, (ComponentActivity) activityLIZ)), "VideoReplyStickerView_initView_handler");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 151));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 150));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 148));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 149));
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        InteractStickerStruct interactStickerStructLLD;
        int endTime;
        int startTime;
        C2308881FJb stickerData = (C2308881FJb) interfaceC726530SVc;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        CommentVideoModel commentVideoModel = this.c;
        if (commentVideoModel != null) {
            CommentVideoModel commentVideoModel2 = stickerData.a;
            if (commentVideoModel2 != null) {
                startTime = commentVideoModel2.getStartTime();
            } else {
                startTime = 0;
            }
            commentVideoModel.setStartTime(startTime);
        }
        CommentVideoModel commentVideoModel3 = this.c;
        if (commentVideoModel3 != null) {
            CommentVideoModel commentVideoModel4 = stickerData.a;
            if (commentVideoModel4 != null) {
                endTime = commentVideoModel4.getEndTime();
            } else {
                endTime = 0;
            }
            commentVideoModel3.setEndTime(endTime);
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(stickerData.b);
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null) {
            interactStickerStructLLD = interfaceC2308961FJj.LLD();
        } else {
            interactStickerStructLLD = null;
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ2 = C0TMS.LJ(interactStickerStructLLD);
        if (normalTrackTimeStampLJ != null && normalTrackTimeStampLJ2 != null) {
            normalTrackTimeStampLJ.setRotation(normalTrackTimeStampLJ.getRotation() - normalTrackTimeStampLJ2.getRotation());
            if (!Intrinsics.areEqual(normalTrackTimeStampLJ2.getScale(), 0.0f)) {
                float fFloatValue = normalTrackTimeStampLJ.getScale().floatValue();
                Float scale = normalTrackTimeStampLJ2.getScale();
                Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                normalTrackTimeStampLJ.setScale(Float.valueOf(fFloatValue / scale.floatValue()));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(normalTrackTimeStampLJ);
            String json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList);
            InteractStickerStruct interactStickerStruct = stickerData.b;
            if (interactStickerStruct != null) {
                interactStickerStruct.setTrackList(json);
            }
            InterfaceC2308961FJj interfaceC2308961FJj2 = this.b;
            if (interfaceC2308961FJj2 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj2).LJIILL(false);
            }
            InterfaceC2308961FJj interfaceC2308961FJj3 = this.b;
            if (interfaceC2308961FJj3 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj3).LJIILJJIL(stickerData.b, Boolean.FALSE);
            }
            InterfaceC2308961FJj interfaceC2308961FJj4 = this.b;
            if (interfaceC2308961FJj4 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj4).LJIILL(true);
            }
        }
    }
}
