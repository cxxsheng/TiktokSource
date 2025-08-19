package com.bytedance.bdp.app.miniapp.anniex.component.rtc;

import X.AbstractC1782660wNh;
import X.C1782430wNK;
import X.C1782780wNt;
import X.InterfaceC1782670wNi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModel;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModelBuilder;
import com.tt.miniapp.component.nativeview.rtc.view.RtcRoom;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import com.tt.option.ext.WebEventCallback;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpLynxRtcRoom extends UISimpleView<C1782430wNK> implements InterfaceC1782670wNi {
    public static final C1782780wNt Companion = new Object() { // from class: X.0wNt
    };
    public MiniAppContext bdpAppContext;
    public boolean enableErrorEvent;
    public C1782430wNK lynxRtcRoom;
    public RtcRoomModel rtcModule;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.enableErrorEvent = map.containsKey("rtcerror");
        }
    }

    @LynxProp(name = "mode")
    public final void setMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMode, mode:");
        sb.append(mode);
        BdpLogger.d("MiniAppRtc_BdpLynxRtcRoom", StringBuilderCache.release(sb));
        RtcRoomModel rtcRoomModel = this.rtcModule;
        if (rtcRoomModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcModule");
            rtcRoomModel = null;
        }
        rtcRoomModel.mode = mode;
        C1782430wNK c1782430wNK = this.lynxRtcRoom;
        if (c1782430wNK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxRtcRoom");
            c1782430wNK = null;
        }
        RtcRoomModel rtcRoomModel2 = this.rtcModule;
        if (rtcRoomModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcModule");
            rtcRoomModel2 = null;
        }
        RtcRoom.updateView$default(c1782430wNK, rtcRoomModel2, false, 2, null);
    }

    @LynxProp(name = "user-id")
    public final void setUserId(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserId, userId:");
        sb.append(userId);
        BdpLogger.d("MiniAppRtc_BdpLynxRtcRoom", StringBuilderCache.release(sb));
        RtcRoomModel rtcRoomModel = this.rtcModule;
        if (rtcRoomModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcModule");
            rtcRoomModel = null;
        }
        rtcRoomModel.userId = userId;
        C1782430wNK c1782430wNK = this.lynxRtcRoom;
        if (c1782430wNK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxRtcRoom");
            c1782430wNK = null;
        }
        RtcRoomModel rtcRoomModel2 = this.rtcModule;
        if (rtcRoomModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcModule");
            rtcRoomModel2 = null;
        }
        RtcRoom.updateView$default(c1782430wNK, rtcRoomModel2, false, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpLynxRtcRoom(LynxContext context, BdpAppContext bdpAppContext) {
        super(context, bdpAppContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    @Override // X.InterfaceC1782670wNi
    public void publishEventToJsc(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // X.InterfaceC1782670wNi
    public void publishEventToWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1782430wNK createView(Context context, Object obj) throws Exception {
        MiniAppContext miniAppContext;
        JSONObject jSONObject;
        MiniAppRtcService miniAppRtcService;
        BdpLogger.i("MiniAppRtc_BdpLynxRtcRoom", "createView");
        if (obj instanceof MiniAppContext) {
            miniAppContext = (MiniAppContext) obj;
        } else {
            miniAppContext = null;
        }
        this.bdpAppContext = miniAppContext;
        if (miniAppContext != null && context != null) {
            RtcRoomModel rtcRoomModel = new RtcRoomModel();
            rtcRoomModel.style = new ComponentPositionEntity();
            this.rtcModule = rtcRoomModel;
            ParamsProvider.Companion companion = ParamsProvider.Companion;
            try {
                jSONObject = new RtcRoomModelBuilder(rtcRoomModel).jsonObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.com3.rt.bdp102", "cv", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("MiniAppRtc_BdpLynxRtcRoom", e);
                jSONObject = new JSONObject();
            }
            Intrinsics.checkNotNullExpressionValue(jSONObject, "try {\n                Rt…SONObject()\n            }");
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = companion.from(jSONObject);
            final MiniAppContext miniAppContext2 = this.bdpAppContext;
            Intrinsics.checkNotNull(miniAppContext2);
            AbstractC1782660wNh abstractC1782660wNh = new AbstractC1782660wNh(miniAppContext2) { // from class: X.0wNf
                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                    Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(miniAppContext2);
                    Intrinsics.checkNotNullParameter(miniAppContext2, "miniAppContext");
                }

                @Override // X.AbstractC1782660wNh
                public final View LIZ(Context context2, ParamsProvider properties, WebEventCallback webEventCallback) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(properties, "properties");
                    RtcRoom rtcRoom = new RtcRoom(context2, this.a) { // from class: X.0wNK
                        @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom
                        public String getTAG() {
                            return "MiniAppRtc_LynxRtcRoom";
                        }

                        @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom
                        public final TextureView createView() {
                            return new TextureView(getContext().getApplicationContext());
                        }

                        @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.ann1.com3.rt.LynxRtcRoom", "com_bytedance_bdp_app_miniapp_anniex_component_rtc_LynxRtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context2, appContext);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(appContext, "appContext");
                        }
                    };
                    try {
                        RtcRoomModel rtcRoomModelData = new RtcRoomModelBuilder(properties.asJsonObj()).data();
                        Intrinsics.checkNotNullExpressionValue(rtcRoomModelData, "RtcRoomModelBuilder(properties.asJsonObj()).data()");
                        rtcRoom.addView(rtcRoomModelData);
                        return rtcRoom;
                    } catch (JsonFieldConstraintException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.ann1.com3.rt.lyn121", "oclyv", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
                        BdpLogger.e("MiniAppRtc_LynxRtcRoomComponent", e2);
                        return rtcRoom;
                    }
                }
            };
            abstractC1782660wNh.b = this;
            abstractC1782660wNh.setComponentId(ComponentIDCreator.create());
            abstractC1782660wNh.setComponentName("lynx-rtc-room");
            View viewCreateView = abstractC1782660wNh.createView(context, new FrameLayout(context), jsonParamsProviderFrom, new WebEventCallback() { // from class: X.0wNs
                @Override // com.tt.option.ext.WebEventCallback
                public final void invokeHandler(String str) {
                }

                @Override // com.tt.option.ext.WebEventCallback
                public final JSONObject buildErrorMsg(String str) {
                    return new JSONObject();
                }
            });
            if (viewCreateView instanceof C1782430wNK) {
                this.lynxRtcRoom = (C1782430wNK) viewCreateView;
                MiniAppContext miniAppContext3 = this.bdpAppContext;
                if (miniAppContext3 != null && (miniAppRtcService = (MiniAppRtcService) miniAppContext3.getService(MiniAppRtcService.class)) != null) {
                    miniAppRtcService.addPendingTaskForRtcEngine(new Runnable() { // from class: X.0wNr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1782430wNK c1782430wNK = this.a.lynxRtcRoom;
                            RtcRoomModel rtcRoomModel2 = null;
                            if (c1782430wNK == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("lynxRtcRoom");
                                c1782430wNK = null;
                            }
                            RtcRoomModel rtcRoomModel3 = this.a.rtcModule;
                            if (rtcRoomModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("rtcModule");
                            } else {
                                rtcRoomModel2 = rtcRoomModel3;
                            }
                            c1782430wNK.updateView(rtcRoomModel2, true);
                        }
                    });
                }
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("MiniAppRtc_BdpLynxRtcRoom", "createView success");
                }
                C1782430wNK c1782430wNK = this.lynxRtcRoom;
                if (c1782430wNK == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxRtcRoom");
                    return null;
                }
                return c1782430wNK;
            }
            throw new Exception("view is not LynxRtcRoom");
        }
        throw new Exception("bdpAppContext == null");
    }
}
