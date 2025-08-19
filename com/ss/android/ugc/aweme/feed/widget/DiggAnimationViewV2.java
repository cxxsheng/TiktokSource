package com.ss.android.ugc.aweme.feed.widget;

import O.O;
import X.C0XNL;
import X.C1E7X;
import X.C1E7Y;
import X.C1ERC;
import X.C2280281E7b;
import X.C776870USs;
import X.C816040Vt1;
import X.InterfaceC21610819b5;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.JsonReader;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.FamiliarFeedServiceImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DiggAnimationViewV2 extends LottieAnimationView {
    public final String a;
    public final C776870USs b;
    public final TransmitHandler c;

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        this.c.post(new Runnable() { // from class: X.1E7U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                if (this.a.getAnimController() instanceof C1E7Y) {
                    this.a.setPadding(0, 0, 0, 0);
                    return;
                }
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C471180ISz.LIZJ()) {
                    f = 12.0f;
                } else {
                    f = 8.0f;
                }
                int iDp2Px = DimensUtilKt.dp2Px(context, f);
                this.a.setPadding(iDp2Px, iDp2Px, iDp2Px, iDp2Px);
                if (C471180ISz.LIZJ()) {
                    this.a.setScaleX(1.0f);
                    this.a.setScaleY(1.0f);
                }
                InterfaceC21610819b5 animController = this.a.getAnimController();
                Context context2 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawableLIZIZ = animController.LIZIZ(context2);
                if (drawableLIZIZ == null) {
                    drawableLIZIZ = ContextCompat.getDrawable(this.a.getContext(), R.drawable.__res_0x7f0841eb);
                }
                this.a.setImageDrawable(drawableLIZIZ);
                this.a.clearComposition();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LottieAnimationView post end ");
                sb.append(this.a.getAnimController());
                sb.append(' ');
                sb.append(drawableLIZIZ);
                CrashlyticsWrapper.log(4, "DiggAnimationV2", StringBuilderCache.release(sb));
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieAnimationView post ");
        sb.append(getAnimController());
        CrashlyticsWrapper.log(4, "DiggAnimationV2", StringBuilderCache.release(sb));
    }

    public final InterfaceC21610819b5 getAnimController() {
        if (this.a.length() > 0 && !Intrinsics.areEqual(this.a, "common")) {
            String diggBtnType = this.a;
            C776870USs diggStyleConfig = this.b;
            Intrinsics.checkNotNullParameter(diggBtnType, "diggBtnType");
            Intrinsics.checkNotNullParameter(diggStyleConfig, "diggStyleConfig");
            if (C2280281E7b.LIZ(diggBtnType)) {
                HashMap<String, C1E7Y> map = C1E7Y.LIZLLL;
                C1E7Y c1e7y = map.get(diggBtnType);
                if (c1e7y == null) {
                    C1E7Y c1e7y2 = new C1E7Y(diggBtnType, diggStyleConfig);
                    map.put(diggBtnType, c1e7y2);
                    return c1e7y2;
                }
                return c1e7y;
            }
        }
        if (C816040Vt1.LIZJ == null) {
            C816040Vt1.LIZJ = new C816040Vt1();
        }
        C816040Vt1 c816040Vt1 = C816040Vt1.LIZJ;
        Intrinsics.checkNotNull(c816040Vt1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.widget.helper.CommonDiggController");
        return c816040Vt1;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        InterfaceC21610819b5 animController = getAnimController();
        if (animController instanceof C1E7Y) {
            ((C1E7Y) animController).LIZLLL(this);
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.DiggAnimationViewV2", "com_ss_android_ugc_aweme_feed_widget_DiggAnimationViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggAnimationViewV2(Context context, String diggBtnType, C776870USs diggStyleConfig) {
        C1ERC c1erc;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diggBtnType, "diggBtnType");
        Intrinsics.checkNotNullParameter(diggStyleConfig, "diggStyleConfig");
        this.a = diggBtnType;
        this.b = diggStyleConfig;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiggAnimationViewV2_<init>_mHandler");
        this.c = transmitHandler;
        if (isAnimating()) {
            cancelAnimation();
        }
        InterfaceC21610819b5 animController = getAnimController();
        if ((animController instanceof C816040Vt1) && (c1erc = ((C816040Vt1) animController).LIZ) != null) {
            C1E7X c1e7x = c1erc.e;
            c1e7x.LIZIZ();
            c1e7x.d = 0L;
            c1e7x.f = -1;
            c1e7x.a.get().onStop();
        }
        InterfaceC21610819b5 animController2 = getAnimController();
        if (animController2 instanceof C1E7Y) {
            setPadding(0, 0, 0, 0);
            final C1E7Y c1e7y = (C1E7Y) animController2;
            c1e7y.getClass();
            c1e7y.LIZJ.post(new Runnable() { // from class: X.1E7c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IFamiliarFeedService iFamiliarFeedServiceLIZ = FamiliarFeedServiceImpl.LIZ();
                    final String diggResourcePath = iFamiliarFeedServiceLIZ.getDiggResourcePath(c1e7y.LIZ, "");
                    LottieAnimationView lottieAnimationView = this;
                    c1e7y.getClass();
                    lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegateOpt() { // from class: X.0zX9
                        @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                        public final boolean forbidBitmapCopy() {
                            return true;
                        }

                        @Override // com.airbnb.lottie.ImageAssetDelegate
                        public final Bitmap fetchBitmap(LottieImageAsset asset) throws Throwable {
                            FileInputStream fileInputStream;
                            Intrinsics.checkNotNullParameter(asset, "asset");
                            new StringBuilder();
                            FileInputStream fileInputStream2 = null;
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                            try {
                                try {
                                    fileInputStream = new FileInputStream(O.C(diggResourcePath, asset.getDirName(), File.separator, asset.getFileName()));
                                    try {
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream);
                                    } catch (Exception e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.h.LottieDiggController$getImageAssetDelegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        IOUtils.close(fileInputStream);
                                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream2 = fileInputStream;
                                    IOUtils.close(fileInputStream2);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                fileInputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                IOUtils.close(fileInputStream2);
                                throw th;
                            }
                            IOUtils.close(fileInputStream);
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        }
                    });
                    File file = new File(iFamiliarFeedServiceLIZ.getDiggResourcePath(c1e7y.LIZ, "like_with_dislike_lottie.json"));
                    this.setAnimation(new JsonReader(new FileReader(file)), MD5Utils.getFileMD5(file));
                }
            });
            return;
        }
        LIZJ();
    }
}
