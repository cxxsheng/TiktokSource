package com.minigame.merge.miniapp.component.nativeview.liveplayer;

import X.C0JPP;
import X.C0XNL;
import X.C1810840x79;
import X.C1810850x7A;
import X.C1CB3;
import X.C1CCA;
import X.C2230111CAc;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import defpackage.v2;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LivePlayer extends RelativeLayout {
    public final Context a;
    public final C2230111CAc b;
    public final C1CCA c;
    public final C1810840x79 d;
    public final JSONObject e;
    public C1810850x7A f;
    public final Lazy g;

    public final Context getMContext() {
        return this.a;
    }

    private final IGameTTLivePlayer getMLivePlayer() {
        return (IGameTTLivePlayer) this.g.getValue();
    }

    private final void setMuted(boolean z) {
        String str;
        if (z) {
            str = "mute";
        } else {
            str = "unmute";
        }
        LIZLLL(null, str);
    }

    private final void setHidden(boolean z) {
        if (z) {
            if (getVisibility() == 0) {
                setVisibility(8);
                C1810850x7A c1810850x7A = this.f;
                Intrinsics.checkNotNull(c1810850x7A);
                c1810850x7A.LJII();
                return;
            }
            return;
        }
        setVisibility(0);
    }

    public final void LIZ(ParamsProvider paramsProvider) {
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        Application application = this.b.a.a;
        Intrinsics.checkNotNullExpressionValue(application, "livePlayerComponent.mini…ontext.applicationContext");
        C1810850x7A c1810850x7A = new C1810850x7A(application, this.b, this, getMLivePlayer());
        this.f = c1810850x7A;
        Intrinsics.checkNotNull(c1810850x7A);
        C1810840x79 c1810840x79 = this.d;
        Intrinsics.checkNotNull(c1810840x79);
        c1810850x7A.LIZ(c1810840x79);
        this.c.addView(this);
        LJ(paramsProvider);
    }

    public final void LIZJ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("livePlayerId", getComponentId());
        jSONObject.put("data", this.e.opt("data"));
        jSONObject.put("code", i);
        C2230111CAc c2230111CAc = this.b;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        c2230111CAc.publishEventToJsc("onLivePlayerStateChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.liv16.liv633", "com_minigame_merge_miniapp_component_nativeview_liveplayer_LivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setLayout(JSONObject jSONObject) {
        C1810850x7A c1810850x7A = this.f;
        Intrinsics.checkNotNull(c1810850x7A);
        if (c1810850x7A.h) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof C1CB3)) {
            return;
        }
        if (jSONObject.has("position")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
            int iConvertRxToPx = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left"));
            int iConvertRxToPx2 = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top"));
            int webScrollX = iConvertRxToPx - this.c.getWebScrollX();
            int webScrollY = iConvertRxToPx2 - this.c.getWebScrollY();
            layoutParams.height = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("height"));
            layoutParams.width = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("width"));
            C1CB3 c1cb3 = (C1CB3) layoutParams;
            c1cb3.LIZ = webScrollX;
            c1cb3.LIZIZ = webScrollY;
        }
        if (jSONObject.has("fixed")) {
            jSONObject.optBoolean("fixed");
            layoutParams.getClass();
        }
        if (jSONObject.has("zIndex")) {
            ((C1CB3) layoutParams).LIZJ = jSONObject.optInt("zIndex");
        }
        requestLayout();
    }

    public final void LJ(ParamsProvider paramsProvider) {
        boolean zOptBoolean;
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
        setLayout(jSONObjectAsJsonObj);
        if (jSONObjectAsJsonObj.has("muted")) {
            setMuted(jSONObjectAsJsonObj.optBoolean("muted"));
        }
        String strOptString = jSONObjectAsJsonObj.optString("objectFit", "CONTAIN");
        Intrinsics.checkNotNullExpressionValue(strOptString, "updateParam.optString(NA…r.ObjectFit.CONTAIN.name)");
        String strOptString2 = jSONObjectAsJsonObj.optString("orientation", "VERTICAL");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "updateParam.optString(NA…rientation.VERTICAL.name)");
        C1810850x7A c1810850x7A = this.f;
        Intrinsics.checkNotNull(c1810850x7A);
        IGameTTLivePlayer.ObjectFit objectFit = IGameTTLivePlayer.ObjectFit.FILLCROP;
        if (!TextUtils.equals(strOptString, objectFit.getValue())) {
            objectFit = IGameTTLivePlayer.ObjectFit.CONTAIN;
        }
        IGameTTLivePlayer.Orientation orientation = IGameTTLivePlayer.Orientation.HORIZONTAL;
        if (!TextUtils.equals(strOptString2, orientation.getValue())) {
            orientation = IGameTTLivePlayer.Orientation.VERTICAL;
        }
        c1810850x7A.LJ(new IGameTTLivePlayer.DisplayMode(objectFit, orientation));
        if (jSONObjectAsJsonObj.has("hide")) {
            setHidden(jSONObjectAsJsonObj.optBoolean("hide"));
        }
        if (jSONObjectAsJsonObj.has("filePath")) {
            if (jSONObjectAsJsonObj.has("autoplay")) {
                zOptBoolean = jSONObjectAsJsonObj.optBoolean("autoplay");
            } else {
                zOptBoolean = this.e.optBoolean("autoplay");
            }
            String strOptString3 = jSONObjectAsJsonObj.optString("filePath");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "updateParam.optString(NAME_FILEPATH)");
            if (!TextUtils.isEmpty(strOptString3)) {
                C1810850x7A c1810850x7A2 = this.f;
                Intrinsics.checkNotNull(c1810850x7A2);
                c1810850x7A2.LJI(strOptString3);
                if (zOptBoolean) {
                    LIZLLL(null, "play");
                }
            }
        }
        Iterator<String> itKeys = jSONObjectAsJsonObj.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "diff.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.e.put(next, jSONObjectAsJsonObj.opt(next));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C1810850x7A c1810850x7A = this.f;
        if (c1810850x7A != null && c1810850x7A.h) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void LIZIZ(boolean z, MediaService.ScreenOrientation direction) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(direction, "direction");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("livePlayerId", getComponentId());
        jSONObject.put("data", this.e.opt("data"));
        jSONObject.put("fullScreen", z);
        int i = C0JPP.LIZ[direction.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            str = "vertical";
        } else {
            str = "horizontal";
        }
        jSONObject.put("direction", str);
        C2230111CAc c2230111CAc = this.b;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        c2230111CAc.publishEventToJsc("onLivePlayerFullscreenChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r8.equals("pause") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (r8.equals("stop") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(java.lang.Object r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "operateType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.hashCode()
            r1 = 0
            r2 = 1
            switch(r0) {
                case -840405966: goto Lb3;
                case -802181223: goto La2;
                case 3363353: goto L91;
                case 3443508: goto L80;
                case 3540994: goto L6e;
                case 106440182: goto L65;
                case 458133450: goto L1a;
                default: goto Le;
            }
        Le:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r0 = "unsupported operateType"
            r2[r1] = r0
            java.lang.String r0 = "LivePlayer"
            com.tt.miniapphost.AppBrandLogger.e(r0, r2)
            return r1
        L1a:
            java.lang.String r0 = "requestFullScreen"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            boolean r0 = r7 instanceof org.json.JSONObject
            if (r0 == 0) goto Lc3
            X.0x7A r5 = r6.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            java.lang.String r0 = "direction"
            int r1 = r7.optInt(r0, r1)
            r0 = -90
            if (r1 == r0) goto L62
            if (r1 == 0) goto L5f
            r0 = 90
            if (r1 == r0) goto L5c
            com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService$ScreenOrientation r4 = com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService.ScreenOrientation.PORTRAIT
        L3f:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "data"
            org.json.JSONObject r2 = r7.optJSONObject(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            java.lang.String r0 = "zIndex"
            if (r2 == 0) goto L55
            int r1 = r2.optInt(r0, r1)
        L55:
            r3.put(r0, r1)
            r5.LIZLLL(r6, r4, r3)
            goto Lc3
        L5c:
            com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService$ScreenOrientation r4 = com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService.ScreenOrientation.REVERSE_LANDSCAPE
            goto L3f
        L5f:
            com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService$ScreenOrientation r4 = com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService.ScreenOrientation.PORTRAIT
            goto L3f
        L62:
            com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService$ScreenOrientation r4 = com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService.ScreenOrientation.LANDSCAPE
            goto L3f
        L65:
            java.lang.String r0 = "pause"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L77
            goto Le
        L6e:
            java.lang.String r0 = "stop"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L77
            goto Le
        L77:
            X.0x7A r0 = r6.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.LJII()
            goto Lc3
        L80:
            java.lang.String r0 = "play"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            X.0x7A r0 = r6.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.LIZJ()
            goto Lc3
        L91:
            java.lang.String r0 = "mute"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            X.0x7A r0 = r6.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.LJFF(r2)
            goto Lc3
        La2:
            java.lang.String r0 = "exitFullScreen"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            X.0x7A r0 = r6.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.LIZIZ(r6)
            goto Lc3
        Lb3:
            java.lang.String r0 = "unmute"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Le
            X.0x7A r0 = r6.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.LJFF(r1)
        Lc3:
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.component.nativeview.liveplayer.LivePlayer.LIZLLL(java.lang.Object, java.lang.String):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayer(android.content.Context r5, X.C2230111CAc r6, X.C1CCA r7) {
        /*
            r4 = this;
            java.lang.String r0 = "livePlayerComponent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "mParent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4.<init>(r5)
            r4.a = r5
            r4.b = r6
            r4.c = r7
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r4.e = r0
            kotlin.jvm.internal.ALambdaS878S0100000_47 r1 = new kotlin.jvm.internal.ALambdaS878S0100000_47
            r0 = 134(0x86, float:1.88E-43)
            r1.<init>(r4, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r4.g = r0
            java.lang.String r0 = "#ff000000"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r4.setBackgroundColor(r0)
            X.0x79 r3 = new X.0x79
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.<init>(r1)
            r4.d = r3
            android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
            r1 = -1
            r2.<init>(r1, r1)
            r0 = 13
            r2.addRule(r0, r1)
            r4.addView(r3, r2)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService> r0 = com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService r0 = (com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService) r0
            com.byted.mgl.merge.service.api.liveplayer.IGameLivePlayerDns r3 = r0.getLivePlayerDnsOptimizer(r5)
            if (r3 == 0) goto L82
            X.1CAf r2 = X.C2230121CAd.LIZIZ
            X.1CAd r1 = r2.LIZ()
            monitor-enter(r1)
            boolean r0 = com.tt.miniapp.util.ProcessUtils.isBdpProcess()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L83
            com.byted.mgl.merge.service.api.liveplayer.IGameLivePlayerDns r0 = r1.LIZ     // Catch: java.lang.Throwable -> L70
            goto L73
        L70:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L73:
            if (r0 == 0) goto L83
            r0 = 1
        L76:
            monitor-exit(r1)
            if (r0 != 0) goto L82
            X.1CAd r1 = r2.LIZ()
            X.0Iso r0 = r6.a
            r1.LIZ(r0, r3)
        L82:
            return
        L83:
            r0 = 0
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.component.nativeview.liveplayer.LivePlayer.<init>(android.content.Context, X.1CAc, X.1CCA):void");
    }
}
