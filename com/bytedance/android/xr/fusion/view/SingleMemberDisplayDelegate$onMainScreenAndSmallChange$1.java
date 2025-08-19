package com.bytedance.android.xr.fusion.view;

import X.C1817500xHt;
import X.C1821540xOP;
import X.C1821610xOW;
import X.C1822000xP9;
import X.C1822560xQ3;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class SingleMemberDisplayDelegate$onMainScreenAndSmallChange$1 extends Lambda implements Function1<View, Unit> {
    public final /* synthetic */ SingleMemberDisplayDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleMemberDisplayDelegate$onMainScreenAndSmallChange$1(SingleMemberDisplayDelegate singleMemberDisplayDelegate) {
        super(1);
        this.this$0 = singleMemberDisplayDelegate;
    }

    /* renamed from: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$onMainScreenAndSmallChange$1$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public final /* synthetic */ C1821610xOW $toFullView;
        public final /* synthetic */ C1821610xOW $toSmallView;
        public final /* synthetic */ SingleMemberDisplayDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1821610xOW c1821610xOW, SingleMemberDisplayDelegate singleMemberDisplayDelegate, C1821610xOW c1821610xOW2) {
            super(0, Intrinsics.Kotlin.class, "finishFunc", "invoke$finishFunc(Lcom/bytedance/android/xr/group/commonpreview/CallingMemberInfoDisplayView;Lcom/bytedance/android/xr/fusion/view/SingleMemberDisplayDelegate;Lcom/bytedance/android/xr/group/commonpreview/CallingMemberInfoDisplayView;)V", 0);
            this.$toSmallView = c1821610xOW;
            this.this$0 = singleMemberDisplayDelegate;
            this.$toFullView = c1821610xOW2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SingleMemberDisplayDelegate$onMainScreenAndSmallChange$1.invoke$finishFunc(this.$toSmallView, this.this$0, this.$toFullView);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) throws JSONException {
        String str;
        String str2;
        String callId;
        String callId2;
        C1821610xOW c1821610xOW;
        C1821610xOW c1821610xOW2;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        View it = view;
        Intrinsics.checkNotNullParameter(it, "it");
        C1822000xP9 c1822000xP9 = (C1822000xP9) this.this$0.p.getValue();
        boolean z = !this.this$0.i;
        c1822000xP9.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMainScreenAndSmallChange targetMainScreenIsMe ");
        sb.append(z);
        sb.append(' ');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb), 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = "me";
        String str4 = "friend";
        if (z) {
            str = "me";
            str3 = "friend";
        } else {
            str = "friend";
        }
        String str5 = C1817500xHt.LIZ;
        AvCallPreviewConfig.LIZ.getClass();
        if (!AvCallPreviewConfig.LIZ()) {
            str2 = "friend";
        } else {
            str2 = "half";
        }
        XrRoomInfo xrRoomInfo = c1822000xP9.LIZ.c;
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null) {
            callId = serverRoom2.getCallId();
        } else {
            callId = null;
        }
        C1817500xHt.LJJIIZ(str, str3, str2, callId);
        if (AvCallPreviewConfig.LIZ()) {
            str4 = "half";
        }
        XrRoomInfo xrRoomInfo2 = c1822000xP9.LIZ.c;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
            callId2 = serverRoom.getCallId();
        } else {
            callId2 = null;
        }
        C1817500xHt.LJJIIJZLJL(str, str4, callId2, Long.valueOf(jCurrentTimeMillis - c1822000xP9.LIZ.o));
        c1822000xP9.LIZ.o = jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onMainScreenAndSmallChange isRemoteUporSmall=");
        sb2.append(this.this$0.i);
        C1822560xQ3.LIZLLL(xrRtcLogger, "[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb2), null, 4);
        SingleMemberDisplayDelegate singleMemberDisplayDelegate = this.this$0;
        if (singleMemberDisplayDelegate.i) {
            c1821610xOW = singleMemberDisplayDelegate.l;
            c1821610xOW2 = singleMemberDisplayDelegate.f7392m;
        } else {
            c1821610xOW = singleMemberDisplayDelegate.f7392m;
            c1821610xOW2 = singleMemberDisplayDelegate.l;
        }
        if (c1821610xOW != null && c1821610xOW2 != null) {
            c1821610xOW2.setEnabled(false);
            c1821610xOW.setEnabled(false);
            this.this$0.i = !r1.i;
            c1821610xOW2.setOnMoveGestureListener(null);
            if (XrUseSurfaceViewExp.LIZJ()) {
                this.this$0.n.LIZIZ("onMainScreenAndSmallChange");
                this.this$0.n.LIZJ();
            }
            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(c1821610xOW, this.this$0, c1821610xOW2);
            c1821540xOP.getClass();
            if (Intrinsics.areEqual(c1821610xOW.getParent(), c1821610xOW2.getParent())) {
                float translationX = c1821610xOW2.getTranslationX();
                float translationY = c1821610xOW2.getTranslationY();
                float scaleX = c1821610xOW2.getScaleX();
                float scaleY = c1821610xOW2.getScaleY();
                c1821610xOW2.LJIIIZ(false);
                c1821610xOW2.w = true;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1821610xOW2, R.id.bcf);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C1821540xOP.LJIIIZ(1.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    C1821540xOP.LJIIJ(1.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                C1821540xOP.LJIIIZ(1.0f, c1821610xOW2);
                C1821540xOP.LJIIJ(1.0f, c1821610xOW2);
                c1821610xOW2.setTranslationX(0.0f);
                c1821610xOW2.setTranslationY(0.0f);
                C1821540xOP.LJIIIZ(scaleX, c1821610xOW);
                C1821540xOP.LJIIJ(scaleY, c1821610xOW);
                c1821610xOW.setTranslationX(translationX);
                c1821610xOW.setTranslationY(translationY);
                c1821610xOW.setCornerRadius(AvCallPreviewConfig.LJI);
                anonymousClass1.invoke();
                c1821610xOW.LJIIIZ(true);
                c1821610xOW.w = false;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1821610xOW, R.id.bcf);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    C1821540xOP.LJIIIZ(1.0f / scaleX, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    C1821540xOP.LJIIJ(1.0f / scaleX, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                }
            }
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                iXRLiveCore.switchSmallScreen(this.this$0.i, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void invoke$finishFunc(C1821610xOW c1821610xOW, SingleMemberDisplayDelegate singleMemberDisplayDelegate, C1821610xOW c1821610xOW2) {
        c1821610xOW.setOnMoveGestureListener(singleMemberDisplayDelegate.LJIIZILJ(c1821610xOW));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOW, singleMemberDisplayDelegate.r);
        c1821610xOW2.setEnabled(true);
        c1821610xOW.setEnabled(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1821610xOW2, singleMemberDisplayDelegate.j);
        singleMemberDisplayDelegate.LJIILL(null);
    }
}
