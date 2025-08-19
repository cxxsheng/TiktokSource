package com.ss.android.ugc.aweme.sticker.scan;

import X.C0XNL;
import X.C1338990kq6;
import X.C1665280tKN;
import X.C1665620tKv;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666970tN6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.ugc.aweme.ScanInteractionStruct;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ScanInteractStickerView extends FrameLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public InteractSceneType b;
    public InteractStickerParams c;
    public final FrameLayout d;
    public TextView e;
    public long f;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final InteractSceneType getInteractSceneType() {
        return this.b;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.c;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.c = interactStickerParams;
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setInteractSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.b = interactSceneType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanInteractStickerView(Context context) throws Throwable {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = InteractSceneType.VIEW;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d20cb, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.d = frameLayout;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._2c__res_0x7f0ab88c);
        this.f = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.b != InteractSceneType.VIEW) {
            zOnTouchEvent = true;
            if (motionEvent != null && motionEvent.getAction() == 1) {
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                asyncServiceAsyncSpi.withDialog(context);
                asyncServiceAsyncSpi.execute(new ALambdaS906S0100000_22(this, 673));
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sca.ScanInteractStickerView", "com_ss_android_ugc_aweme_sticker_scan_ScanInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C1665280tKN c1665280tKN;
        ScanInteractionStruct scanInteractionStruct;
        ScanInteractionStruct scanInteractionStruct2;
        C1665280tKN c1665280tKN2;
        C1665280tKN c1665280tKN3;
        C1665280tKN c1665280tKN4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InteractStickerParams interactStickerParams = this.c;
        String str7 = null;
        if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
            str2 = c1665280tKN4.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        InteractStickerParams interactStickerParams2 = this.c;
        if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
            str3 = c1665280tKN3.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        InteractStickerParams interactStickerParams3 = this.c;
        if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
            str4 = c1665280tKN2.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", "scan_feed");
        InteractStickerStruct interactStickerStruct = this.a;
        if (interactStickerStruct != null && (scanInteractionStruct2 = interactStickerStruct.scanInteraction) != null) {
            str5 = scanInteractionStruct2.species;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("reality_type", str5);
        InteractStickerStruct interactStickerStruct2 = this.a;
        if (interactStickerStruct2 != null && (scanInteractionStruct = interactStickerStruct2.scanInteraction) != null) {
            str6 = scanInteractionStruct.label;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("reality_tag_name", str6);
        InteractStickerParams interactStickerParams4 = this.c;
        if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
            str7 = c1665280tKN.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_temp", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.scan.ScanInteractStickerView", "com.ss.android.ugc.aweme.sticker.scan.ScanInteractStickerView", "mobStickerShowAndClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        this.b = interactSceneType;
        this.c = interactStickerParams;
        TextView textView = this.e;
        if (textView != null) {
            ScanInteractionStruct scanInteractionStruct = data.scanInteraction;
            if (scanInteractionStruct == null || (str = scanInteractionStruct.label) == null) {
                str = "物种";
            }
            textView.setText(str);
        }
        LIZ("video_reality_tag_show");
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct interactStickerStruct, NormalTrackTimeStamp normalTrackTimeStamp, C1665620tKv c1665620tKv, InteractStickerContainer interactStickerContainer, int i, int i2, Integer num) {
        C1338990kq6.LIZJ(this, interactStickerStruct, normalTrackTimeStamp, c1665620tKv, interactStickerContainer, i, i2);
    }
}
