package com.bytedance.bdp.app.interactgame.biz.ui.button;

import X.AbstractC1796310wji;
import X.C1796180wjV;
import X.C1796190wjW;
import X.C1796200wjX;
import X.C1796240wjb;
import X.C1796250wjc;
import Y.ATListenerS641S0100000_35;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.live.BdpLiveService;
import com.bytedance.bdp.app.live.MediaStateListener;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class InteractButton extends AbstractC1796310wji {
    public final InteractGameContext LIZ;
    public final C1796240wjb LIZIZ;
    public final C1796190wjW LIZJ;
    public final BdpLiveService LIZLLL;
    public int LJ;
    public final int LJFF;
    public final Context LJI;
    public final TextView LJII;
    public final RoundedImageView LJIIIIZZ;
    public final FrameLayout LJIIIZ;
    public final C1796250wjc LJIIJ;
    public FrameLayout LJIIJJI;

    public enum TYPE {
        MIC(1),
        CAMERA(0),
        UNKNOWN(-1);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        TYPE(int i) {
            this.value = i;
        }
    }

    @Override // X.AbstractC1796310wji
    public final int LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult<com.bytedance.bdp.appbase.base.entity.SandboxJsonObject, com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager.NativeViewError> LJ() {
        /*
            r5 = this;
            X.0wjc r0 = r5.LJIIJ
            java.lang.String r1 = r0.LJIIJ()
            java.lang.String r0 = "click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 == 0) goto L49
            int r1 = r5.LJ
            if (r1 == 0) goto L46
            r0 = 1
            if (r1 != r0) goto L54
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L18:
            if (r0 == 0) goto L54
            boolean r1 = r0.booleanValue()
            com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton$applyStyle$1 r0 = new com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton$applyStyle$1
            r0.<init>()
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r0)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r4 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            X.0whA r3 = new X.0whA
            r3.<init>()
            int r0 = r5.LJFF
            java.lang.String r2 = java.lang.String.valueOf(r0)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r1 = r3.LIZ
            java.lang.String r0 = "buttonId"
            r1.put(r0, r2)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r1 = r3.LIZ
            java.lang.String r0 = "create().buttonId(getViewId().toString()).build()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r4.createOK(r1)
            return r0
        L46:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L18
        L49:
            java.lang.String r0 = "longpress"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L54
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L18
        L54:
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            java.lang.String r0 = "media is not ready"
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r1.createInternalError(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton.LJ():com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult");
    }

    @Override // X.AbstractC1796310wji
    public final void LIZJ(ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError> extendDataFetchListener) {
        FrameLayout frameLayout = this.LJIIJJI;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.LJIIIZ);
        }
        if (extendDataFetchListener != null) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
        }
    }

    @Override // X.AbstractC1796310wji
    public final ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> LIZIZ(FrameLayout parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIIJJI = parentView;
        this.LJ = this.LIZLLL.getMediaState(this.LJIIJ.LJIIJJI().getValue());
        this.LIZLLL.registerMediaStateListener(this.LJIIJ.LJIIJJI().getValue(), this.LIZIZ);
        return LJ();
    }

    public final String LJFF(boolean z) {
        String strLJIIJ = this.LJIIJ.LJIIJ();
        String string = "";
        if (Intrinsics.areEqual(strLJIIJ, "click")) {
            if (z) {
                int i = C1796180wjV.LIZ[this.LJIIJ.LJIIJJI().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        string = this.LJI.getString(R.string.__res_0x7f1159ff);
                    }
                } else {
                    string = this.LJI.getString(R.string.__res_0x7f115a01);
                }
            } else if (!z) {
                int i2 = C1796180wjV.LIZ[this.LJIIJ.LJIIJJI().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        string = this.LJI.getString(R.string.__res_0x7f1159fe);
                    }
                } else {
                    string = this.LJI.getString(R.string.__res_0x7f115a00);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNullExpressionValue(string, "when (isTextOpen) {\n    …          }\n            }");
        } else if (Intrinsics.areEqual(strLJIIJ, "longpress")) {
            if (z) {
                if (C1796180wjV.LIZ[this.LJIIJ.LJIIJJI().ordinal()] == 1) {
                    string = this.LJI.getString(R.string.__res_0x7f115a02);
                }
            } else if (!z) {
                if (C1796180wjV.LIZ[this.LJIIJ.LJIIJJI().ordinal()] == 1) {
                    string = this.LJI.getString(R.string.__res_0x7f115a03);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNullExpressionValue(string, "when (isTextOpen) {\n    …          }\n            }");
            return string;
        }
        return string;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wjb] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wjY] */
    public InteractButton(InteractGameContext appContext, JSONObject styleJSONObject) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(styleJSONObject, "styleJSONObject");
        this.LIZ = appContext;
        ?? r1 = new C1796200wjX() { // from class: X.0wjY
            @Override // X.C1796200wjX, com.bytedance.bdp.app.live.OperateResultListener
            public final void onResult(JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                super.onResult(jsonObject);
                int iOptInt = jsonObject.optInt("errCode", -1);
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("operate result: ");
                    sb.append(jsonObject);
                    BdpLogger.d("InteractButton", StringBuilderCache.release(sb));
                }
                JsRuntimeService jsRuntimeService = (JsRuntimeService) this.LIZ.LIZ.getService(JsRuntimeService.class);
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntime apiRuntime = ((CpApiService) this.LIZ.LIZ.getService(CpApiService.class)).getApiRuntime();
                C1796220wjZ c1796220wjZ = new C1796220wjZ();
                c1796220wjZ.LIZ.put("buttonId", String.valueOf(this.LIZ.LJFF));
                c1796220wjZ.LIZ.put("result", Integer.valueOf(iOptInt));
                jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onLiveButtonTapResult", new BdpCpApiInvokeParam(c1796220wjZ.LIZ)).build());
            }
        };
        this.LIZIZ = new MediaStateListener() { // from class: X.0wjb
            @Override // com.bytedance.bdp.app.live.MediaStateListener
            public final void onStateChanged(int i, int i2) {
                Boolean bool;
                this.LIZ.LJ = i2;
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append(" changed to ");
                    sb.append(i2);
                    BdpLogger.d("InteractButton", StringBuilderCache.release(sb));
                }
                if (!Intrinsics.areEqual(this.LIZ.LJIIJ.LJIIJ(), "longpress") && Intrinsics.areEqual(this.LIZ.LJIIJ.LJIIJ(), "click")) {
                    int i3 = this.LIZ.LJ;
                    if (i3 != 0) {
                        if (i3 == 1) {
                            bool = Boolean.FALSE;
                        } else {
                            return;
                        }
                    } else {
                        bool = Boolean.TRUE;
                    }
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        InteractButton interactButton = this.LIZ;
                        interactButton.LJII.setText(interactButton.LJFF(zBooleanValue));
                    }
                }
            }
        };
        this.LIZJ = new C1796190wjW(appContext, r1);
        this.LIZLLL = (BdpLiveService) BdpManager.getInst().getService(BdpLiveService.class);
        this.LJ = -1;
        this.LJFF = View.generateViewId();
        Application applicationContext = appContext.getApplicationContext();
        this.LJI = applicationContext;
        TextView textView = new TextView(applicationContext);
        this.LJII = textView;
        RoundedImageView roundedImageView = new RoundedImageView(applicationContext);
        this.LJIIIIZZ = roundedImageView;
        FrameLayout frameLayout = new FrameLayout(applicationContext);
        frameLayout.addView(roundedImageView);
        frameLayout.addView(textView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS641S0100000_35(this, 3));
        this.LJIIIZ = frameLayout;
        this.LJIIJ = new C1796250wjc(applicationContext, styleJSONObject);
    }

    @Override // X.AbstractC1796310wji
    public final void LIZLLL(JSONObject jSONObject, String type, ExtendDataFetchListener listener) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iHashCode = type.hashCode();
        if (iHashCode != -838846263) {
            if (iHashCode != 3202370) {
                if (iHashCode == 3529469 && type.equals("show")) {
                    this.LJIIIZ.setVisibility(0);
                    listener.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
                    return;
                }
                listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) NativeViewManager.NativeViewError.OPERATE_TYPE_ERROR, (NativeViewManager.NativeViewError) null));
            }
            if (type.equals("hide")) {
                this.LJIIIZ.setVisibility(4);
                listener.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
                return;
            }
            listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) NativeViewManager.NativeViewError.OPERATE_TYPE_ERROR, (NativeViewManager.NativeViewError) null));
        }
        if (type.equals("update")) {
            if (jSONObject != null) {
                C1796250wjc c1796250wjc = this.LJIIJ;
                c1796250wjc.getClass();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "newJSONObject.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (c1796250wjc.LIZIZ.has(next)) {
                            if (Intrinsics.areEqual(next, "image") && !c1796250wjc.LIZIZ.get(next).equals(jSONObject.get(next))) {
                                c1796250wjc.LIZJ = true;
                            }
                            c1796250wjc.LIZIZ.put(next, jSONObject.get(next));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.but.int55", "u", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                listener.onCompleted((ExtendDataFetchResult) LJ());
                return;
            }
            listener.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
            return;
        }
        listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) NativeViewManager.NativeViewError.OPERATE_TYPE_ERROR, (NativeViewManager.NativeViewError) null));
    }
}
