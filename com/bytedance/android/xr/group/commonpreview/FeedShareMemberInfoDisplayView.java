package com.bytedance.android.xr.group.commonpreview;

import X.C0XNL;
import X.C10XR;
import X.C1814110xCQ;
import X.C1814130xCS;
import X.C1820480xMh;
import X.C1821260xNx;
import X.C1821510xOM;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1828450xZY;
import X.C847280X5n;
import X.C961510b1G;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FeedShareMemberInfoDisplayView extends MemberInfoDisplayView {
    public final Lazy A;
    public AnimatorSet B;
    public final int C;
    public final List<C1821510xOM> s;

    /* renamed from: t, reason: collision with root package name */
    public final XrRoomInfo f7399t;
    public final Function0<Boolean> u;
    public final Function0<ViewGroup> v;
    public final C961510b1G w;
    public final Function1<View, Unit> x;
    public Map<Integer, View> y;
    public C10XR z;

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public final void LJ() {
    }

    public final Function1<View, Unit> getChatBubbleClickEvent() {
        return this.x;
    }

    public final C961510b1G getDisplayViewParams() {
        return this.w;
    }

    public final Function0<ViewGroup> getGetContainerView() {
        return this.v;
    }

    public final Function0<Boolean> getGetIsUseAbsorbWindow() {
        return this.u;
    }

    public final C10XR getMChatMsgBubbleView() {
        return this.z;
    }

    public final List<C1821510xOM> getMemberList() {
        return this.s;
    }

    public final XrRoomInfo getRoomInfo() {
        return this.f7399t;
    }

    static {
        new Object() { // from class: X.0xKe
        };
    }

    private final IXrAppEnvApi getAppEvnImpl() {
        return (IXrAppEnvApi) this.A.getValue();
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getAvatarContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.bcf);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getDisplayContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.qpa);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getTextureContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a);
    }

    public final void LJIIL() {
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.B = null;
        ImageView imageView = (ImageView) LJIIIIZZ(R.id.mim);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void LJIIIZ() {
        if (this.w.LIZ) {
            return;
        }
        float scaleX = 1.0f / this.v.invoke().getScaleX();
        float scaleY = 1.0f / this.v.invoke().getScaleY();
        float f = 1;
        float f2 = 10;
        float f3 = 6;
        float f4 = 2;
        float f5 = (((f - scaleX) * f2) - f3) * f4;
        float f6 = (((f - scaleY) * f2) - f3) * f4;
        if (scaleX != 0.0f && scaleY != 0.0f) {
            C1822360xPj.LJI(LJIIIIZZ(R.id.mh__res_0x7f0a5478));
            LJIIIIZZ(R.id.mh__res_0x7f0a5478).setScaleX(scaleX);
            LJIIIIZZ(R.id.mh__res_0x7f0a5478).setScaleY(scaleY);
            LJIIIIZZ(R.id.mh__res_0x7f0a5478).setTranslationX(f5);
            LJIIIIZZ(R.id.mh__res_0x7f0a5478).setTranslationY(f6);
        }
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public int getUserAvatarSize() {
        int size = this.s.size();
        if (this.u.invoke().booleanValue()) {
            return C1814130xCS.LIZ(44).intValue();
        }
        if (this.w.LIZ) {
            return getUserAvatarSizeNew();
        }
        if (size < 5) {
            return C1814130xCS.LIZ(56).intValue();
        }
        if (size == 5) {
            return C1814130xCS.LIZ(44).intValue();
        }
        return C1814130xCS.LIZ(32).intValue();
    }

    private final int getUserAvatarSizeNew() {
        boolean z;
        int screenWidth = ScreenUtils.getScreenWidth(getContext());
        int size = this.s.size();
        Iterator<C1821510xOM> it = this.s.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().LJFF == CameraState.OPEN) {
                    z = false;
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        int i = 12;
        if (z) {
            int i2 = size - 1;
            if (((screenWidth - (C1814130xCS.LIZ(60).intValue() * 2)) - (C1814130xCS.LIZ(12).intValue() * i2)) / size > C1814130xCS.LIZ(36).intValue()) {
                return C1814130xCS.LIZ(36).intValue();
            }
            return ((screenWidth - (C1814130xCS.LIZ(60).intValue() * 2)) - (C1814130xCS.LIZ(12).intValue() * i2)) / size;
        }
        if (this.s.size() < 4) {
            i = 16;
        }
        int i3 = size - 1;
        if (((screenWidth - (C1814130xCS.LIZ(4).intValue() * 2)) - (C1814130xCS.LIZ(Integer.valueOf(i)).intValue() * i3)) / size > C1814130xCS.LIZ(88).intValue()) {
            return C1814130xCS.LIZ(88).intValue();
        }
        return ((screenWidth - (C1814130xCS.LIZ(4).intValue() * 2)) - (C1814130xCS.LIZ(Integer.valueOf(i)).intValue() * i3)) / size;
    }

    public final void LJIIJ() {
        CameraState cameraState;
        boolean z;
        ItemSharingParam itemSharingParam;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        String str = "checkCameraState, currentModel = ";
        sb.append("checkCameraState, currentModel = ");
        sb.append(getCurrentModel());
        sb.append(", cameraState is open?: ");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            cameraState = currentModel.LJFF;
        } else {
            cameraState = null;
        }
        CameraState cameraState2 = CameraState.OPEN;
        if (cameraState == cameraState2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        C1821510xOM currentModel2 = getCurrentModel();
        if (currentModel2 != null) {
            if (currentModel2.LJFF == cameraState2 && !this.u.invoke().booleanValue()) {
                C1828450xZY c1828450xZY = currentModel2.LIZJ;
                if (c1828450xZY != null) {
                    try {
                        try {
                            C1822360xPj.LIZ(c1828450xZY);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkCameraState, currentModel = ");
                            sb2.append(getCurrentModel());
                            sb2.append(", addView");
                            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb2), 1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                            C1822360xPj.LJI(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                            C1822360xPj.LJFF(LJIIIIZZ(R.id.bcf));
                            C1822360xPj.LJI(c1828450xZY);
                            c1828450xZY.setAlpha(1.0f);
                            viewGroup = (ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a);
                            layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.fee128", "chcamsta1", "java/lang/Exception", ProfileManager.VERSION);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("checkCameraState, currentModel = ");
                            sb3.append(getCurrentModel());
                            sb3.append(", addView");
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb3), 1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                            C1822360xPj.LJI(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                            C1822360xPj.LJFF(LJIIIIZZ(R.id.bcf));
                            C1822360xPj.LJI(c1828450xZY);
                            c1828450xZY.setAlpha(1.0f);
                            viewGroup = (ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a);
                            layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        }
                        str = null;
                        viewGroup.addView(c1828450xZY, 0, layoutParams);
                    } catch (Throwable th) {
                        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str);
                        sb4.append(getCurrentModel());
                        sb4.append(", addView");
                        C1822560xQ3.LIZLLL(xrRtcLogger3, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb4), 1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                        C1822360xPj.LJI(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                        C1822360xPj.LJFF(LJIIIIZZ(R.id.bcf));
                        C1822360xPj.LJI(c1828450xZY);
                        c1828450xZY.setAlpha(1.0f);
                        ((ViewGroup) LJIIIIZZ(R.id._0fa_res_0x7f0aac3a)).addView(c1828450xZY, 0, new ViewGroup.LayoutParams(-1, -1));
                        throw th;
                    }
                }
                setBackground(null);
            } else {
                if (this.w.LIZ) {
                    setBackground(null);
                } else {
                    setBackground(XQContext.INSTANCE.getContextSecurity().getResources().getDrawable(R.drawable.__res_0x7f087547, null));
                }
                C1822360xPj.LJFF(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a));
                C1822360xPj.LJI(LJIIIIZZ(R.id.bcf));
            }
            XrFeedShareSceneManager.a.getClass();
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
                Long sharing_user = itemSharingParam.getSharing_user();
                long j = currentModel2.LIZ;
                if (sharing_user != null && sharing_user.longValue() == j && !this.w.LIZ) {
                    LJIIIZ();
                    C1822360xPj.LJI(LJIIIIZZ(R.id.mh__res_0x7f0a5478));
                }
            }
        }
    }

    public final void setMChatMsgBubbleView(C10XR c10xr) {
        this.z = c10xr;
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
    }

    public final View LJIIIIZZ(int i) {
        if (this.y == null) {
            this.y = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.y.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.y.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJIILL(CameraState status) {
        CameraState cameraState;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantCameraStateChanged, newstatus = ");
        sb.append(status);
        sb.append(", oldStatus = ");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            cameraState = currentModel.LJFF;
        } else {
            cameraState = null;
        }
        sb.append(cameraState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        C1821510xOM currentModel2 = getCurrentModel();
        if (currentModel2 != null && status != currentModel2.LJFF) {
            currentModel2.LJFF = status;
            LJIIJ();
        }
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.fee128", "com_bytedance_android_xr_group_commonpreview_FeedShareMemberInfoDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILJJIL(int i) {
        CameraState cameraState;
        C1821510xOM currentModel;
        float f;
        XrRoomInfo xrRoomInfo;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        if (getCurrentModel() != null && getVisibility() == 0) {
            C1821510xOM currentModel2 = getCurrentModel();
            if (currentModel2 != null) {
                cameraState = currentModel2.LJFF;
            } else {
                cameraState = null;
            }
            float f2 = 0.0f;
            if ((cameraState == CameraState.OPEN && !this.u.invoke().booleanValue()) || ((currentModel = getCurrentModel()) != null && currentModel.LIZ == XrUserManager.LIZJ() && (xrRoomInfo = this.f7399t) != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LJ())) {
                if (this.w.LIZ) {
                    LJIIIIZZ(R.id.mim).setAlpha(0.0f);
                    ((ImageView) LJIIIIZZ(R.id.mim)).setVisibility(8);
                    return;
                }
                return;
            }
            if (getCurrentModel() == null) {
                return;
            }
            if (this.w.LIZ) {
                if (i >= 30) {
                    f2 = (((i - 30) / 255.0f) * 0.6f) + 0.4f;
                }
                ((ImageView) LJIIIIZZ(R.id.mim)).setVisibility(0);
                LJIIIIZZ(R.id.mim).setAlpha(f2);
                return;
            }
            if (i > 150) {
                f = 178.5f;
            } else if (i < 50) {
                f = (i + 100) * 1.0f;
            } else {
                f = ((i * 1.0f) / CameraPositionSearchWaitTime.DEFAULT) * 255;
            }
            OvalClipImageView ovalClipImageView = (OvalClipImageView) LJIIIIZZ(R.id.mgm);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white);
            int i2 = (int) f;
            if (ovalClipImageView.k == iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 && 5 == ovalClipImageView.h && ovalClipImageView.i == i2) {
                return;
            }
            ovalClipImageView.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            ovalClipImageView.h = 5;
            ovalClipImageView.i = i2;
            if (ovalClipImageView.j == null) {
                Paint paint = new Paint();
                ovalClipImageView.j = paint;
                paint.setAntiAlias(true);
            }
            Paint paint2 = ovalClipImageView.j;
            if (paint2 != null) {
                paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            Paint paint3 = ovalClipImageView.j;
            if (paint3 != null) {
                paint3.setStrokeWidth(ovalClipImageView.h);
            }
            Paint paint4 = ovalClipImageView.j;
            if (paint4 != null) {
                paint4.setAlpha(ovalClipImageView.i);
            }
            Paint paint5 = ovalClipImageView.j;
            if (paint5 != null) {
                paint5.setStyle(Paint.Style.STROKE);
            }
            ovalClipImageView.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.Boolean r13) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView.LJIIJJI(java.lang.Boolean):void");
    }

    public final void LJIIZILJ(C1821510xOM multiCallerModel, boolean z) {
        C1828450xZY c1828450xZY;
        C1821510xOM currentModel;
        Intrinsics.checkNotNullParameter(multiCallerModel, "multiCallerModel");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setModel, multiCallerModel = ");
        sb.append(multiCallerModel);
        sb.append(", return = ");
        boolean z2 = false;
        if (Intrinsics.areEqual(getCurrentModel(), multiCallerModel)) {
            C1821510xOM currentModel2 = getCurrentModel();
            if (currentModel2 != null) {
                c1828450xZY = currentModel2.LIZJ;
            } else {
                c1828450xZY = null;
            }
            if (Intrinsics.areEqual(c1828450xZY, multiCallerModel.LIZJ) && ((currentModel = getCurrentModel()) == null || currentModel.LIZ != XrUserManager.LIZJ())) {
                z2 = true;
            }
        }
        sb.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        if (LJI(multiCallerModel)) {
            LJIIJJI(Boolean.valueOf(!z));
        }
    }

    public final void LJIILLIIL(boolean z, Integer num) {
        int userAvatarSize;
        if (num != null) {
            userAvatarSize = num.intValue();
        } else {
            userAvatarSize = getUserAvatarSize();
        }
        if (z) {
            C847280X5n c847280X5n = new C847280X5n(LJIIIIZZ(R.id.mgm), userAvatarSize, userAvatarSize);
            c847280X5n.setDuration(320L);
            LJIIIIZZ(R.id.mgm).startAnimation(c847280X5n);
        } else {
            ViewGroup.LayoutParams layoutParams = LJIIIIZZ(R.id.mgm).getLayoutParams();
            layoutParams.width = userAvatarSize;
            layoutParams.height = userAvatarSize;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIIIZZ(R.id.mgm), layoutParams);
        }
        if (this.w.LIZ) {
            ViewGroup.LayoutParams layoutParams2 = LJIIIIZZ(R.id.mgz).getLayoutParams();
            layoutParams2.width = userAvatarSize;
            layoutParams2.height = userAvatarSize;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIIIZZ(R.id.mgz), layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = LJIIIIZZ(R.id.mim).getLayoutParams();
            layoutParams3.width = C1814110xCQ.LIZJ(8) + userAvatarSize;
            layoutParams3.height = C1814110xCQ.LIZJ(8) + userAvatarSize;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIIIZZ(R.id.mim), layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = LJIIIIZZ(R.id._0fa_res_0x7f0aac3a).getLayoutParams();
            layoutParams4.width = userAvatarSize;
            layoutParams4.height = userAvatarSize;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIIIZZ(R.id._0fa_res_0x7f0aac3a), layoutParams4);
        }
    }

    public final void LJIJ(C1821260xNx chatMsgModel, Function0<Unit> function0) {
        Long lValueOf;
        String text;
        Intrinsics.checkNotNullParameter(chatMsgModel, "chatMsgModel");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showChatBubble uid = ");
        sb.append(chatMsgModel.LIZ);
        sb.append(", imUid = ");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            lValueOf = Long.valueOf(currentModel.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("uuid = ");
        sb.append(chatMsgModel.LIZJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        if (!this.w.LIZ) {
            function0.invoke();
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            function0.invoke();
            return;
        }
        Object obj = chatMsgModel.LJFF;
        if (!(obj instanceof XrTextContent) || (text = ((XrTextContent) obj).getText()) == null) {
            return;
        }
        DmtTextView dmtTextView = new DmtTextView(validTopActivity);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse));
        dmtTextView.setTextSize(1, 17.0f);
        dmtTextView.setTextAlignment(5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new ViewGroup.LayoutParams(-2, -2));
        dmtTextView.setGravity(8388611);
        dmtTextView.setMaxWidth(ScreenUtils.getScreenWidth(validTopActivity) / 2);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setText(text);
        dmtTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
        EmojiViewHelper.checkEmoji(dmtTextView);
        final ALambdaS155S0400000_36 aLambdaS155S0400000_36 = new ALambdaS155S0400000_36(this, (FeedShareMemberInfoDisplayView) validTopActivity, (Activity) dmtTextView, (DmtTextView) function0, (Function0<Unit>) 6);
        C10XR c10xr = this.z;
        if (c10xr != null && c10xr.isShowing()) {
            C10XR c10xr2 = this.z;
            if (c10xr2 != null) {
                c10xr2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0xPY
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        aLambdaS155S0400000_36.invoke();
                    }
                });
            }
            C10XR c10xr3 = this.z;
            if (c10xr3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr3);
                return;
            }
            return;
        }
        aLambdaS155S0400000_36.invoke();
    }

    public final void LJIJI(CallerState status, C1828450xZY c1828450xZY) {
        List<Long> list;
        XrRoomInfo xrRoomInfo;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCallerStatue, status = ");
        sb.append(status);
        sb.append(", textureView = ");
        sb.append(c1828450xZY);
        CameraState cameraState = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            boolean z = false;
            if (status != currentModel.LIZLLL || !Intrinsics.areEqual(c1828450xZY, currentModel.LIZJ)) {
                if (status.compareTo(currentModel.LIZLLL) > 0) {
                    if (status == CallerState.ACCEPTED) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateCallerStatue, status = ");
                        sb2.append(status);
                        sb2.append(", imUid = ");
                        sb2.append(currentModel.LIZ);
                        sb2.append(", getInitialParticipant = ");
                        XrRoomInfo xrRoomInfo2 = this.f7399t;
                        if (xrRoomInfo2 != null) {
                            list = xrRoomInfo2.LJJJJI;
                        } else {
                            list = null;
                        }
                        sb2.append(list);
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] FeedShareMemberInfoDisplayView", StringBuilderCache.release(sb2), 1);
                        XrRoomInfo xrRoomInfo3 = this.f7399t;
                        if ((xrRoomInfo3 != null && xrRoomInfo3.LJJIIZI()) || ((xrRoomInfo = this.f7399t) != null && xrRoomInfo.LJJ())) {
                            XrFeedShareSceneManager.a.getClass();
                            if (XrFeedShareSceneManager.LJIILLIIL() || (this.f7399t.LJIJJLI().LJII() && C1820480xMh.LIZ(this.f7399t))) {
                                this.f7399t.LJIIL().LIZ(new C1821260xNx(Long.valueOf(currentModel.LIZ), currentModel.LIZIZ, null, 0L, XrChatMsgType.TEXT.getValue(), new XrTextContent(getResources().getString(R.string.__res_0x7f11ba11)), null, 972));
                            }
                        }
                    }
                    currentModel.LIZLLL = status;
                }
                if (c1828450xZY != null) {
                    currentModel.LIZJ = c1828450xZY;
                }
            }
            C1821510xOM currentModel2 = getCurrentModel();
            if (currentModel2 != null) {
                cameraState = currentModel2.LJFF;
            }
            if (cameraState == CameraState.CLOSE) {
                z = true;
            }
            LJIIJJI(Boolean.valueOf(!z));
        }
    }

    public final void LJIILIIL(float f, float f2, int i) {
        Long lValueOf;
        ItemSharingParam itemSharingParam;
        C1821510xOM currentModel = getCurrentModel();
        Long sharing_user = null;
        if (currentModel != null) {
            lValueOf = Long.valueOf(currentModel.LIZ);
        } else {
            lValueOf = null;
        }
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        }
        if (!Intrinsics.areEqual(lValueOf, sharing_user) || this.w.LIZ) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIIIIZZ(R.id.mh__res_0x7f0a5478).setAlpha(1.0f);
                    LJIIIZ();
                    float f3 = 1;
                    XQContext xQContext = XQContext.INSTANCE;
                    float f4 = 6;
                    LJIIIIZZ(R.id.mh__res_0x7f0a5478).setTranslationY(((f3 - (f3 / f2)) * LJIIIIZZ(R.id.mh__res_0x7f0a5478).getHeight()) - ((int) ((xQContext.getContextSecurity().getResources().getDisplayMetrics().density * f4) + 0.5f)));
                    LJIIIIZZ(R.id.mh__res_0x7f0a5478).setTranslationX(((f3 - (f3 / f)) * LJIIIIZZ(R.id.mh__res_0x7f0a5478).getWidth()) - ((int) ((xQContext.getContextSecurity().getResources().getDisplayMetrics().density * f4) + 0.5f)));
                    return;
                }
                return;
            }
            LJIIIIZZ(R.id.mh__res_0x7f0a5478).setAlpha(0.0f);
            return;
        }
        LJIIIIZZ(R.id.mh__res_0x7f0a5478).setAlpha(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedShareMemberInfoDisplayView(Context context, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo, Function0<Boolean> getIsUseAbsorbWindow, Function0<? extends ViewGroup> getContainerView, C961510b1G displayViewParams, Function1<? super View, Unit> chatBubbleClickEvent) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(getIsUseAbsorbWindow, "getIsUseAbsorbWindow");
        Intrinsics.checkNotNullParameter(getContainerView, "getContainerView");
        Intrinsics.checkNotNullParameter(displayViewParams, "displayViewParams");
        Intrinsics.checkNotNullParameter(chatBubbleClickEvent, "chatBubbleClickEvent");
        this.s = memberList;
        this.f7399t = xrRoomInfo;
        this.u = getIsUseAbsorbWindow;
        this.v = getContainerView;
        this.w = displayViewParams;
        this.x = chatBubbleClickEvent;
        this.y = new LinkedHashMap();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(149));
        if (displayViewParams.LIZ) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4548, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4547, this);
        }
        this.C = XrConfigFetchImpl.LJJJJI().LJIILJJIL();
    }
}
