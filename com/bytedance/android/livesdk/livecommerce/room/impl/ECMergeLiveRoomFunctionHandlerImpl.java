package com.bytedance.android.livesdk.livecommerce.room.impl;

import X.C0OWP;
import X.InterfaceC2351691Guq;
import Y.AFunctionS482S0100000_51;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler;
import com.bytedance.android.ec.adapter.api.logger.IECExternalRoomLogger;
import com.bytedance.android.ec.adapter.api.logger.IECLivePromotionActionListener;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ECMergeLiveRoomFunctionHandlerImpl implements C0OWP {
    public final Object LIZ;

    @Override // X.C0OWP
    public final void LIZLLL() {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).startVBoost(0);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).startVBoost(0);
        }
    }

    @Override // X.C0OWP
    public final boolean isLinkmic() {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            return ((IECLiveRoomFunctionHandler) obj).isLinkmic();
        }
        if (obj instanceof IBaseLiveRoomFunctionHandler) {
            return ((IBaseLiveRoomFunctionHandler) obj).isLinkmic();
        }
        throw new IllegalStateException("functionHandler is illegal");
    }

    @Override // X.C0OWP
    public final void onPurchasingIntentionAction() {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).onPurchasingIntentionAction();
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).onPurchasingIntentionAction();
        }
    }

    @Override // X.C0OWP
    public final Observable<Boolean> previewCompShowEvent() {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            return ((IECLiveRoomFunctionHandler) obj).previewCompShowEvent();
        }
        if (obj instanceof IBaseLiveRoomFunctionHandler) {
            return ((IBaseLiveRoomFunctionHandler) obj).previewCompShowEvent();
        }
        throw new IllegalStateException("functionHandler is illegal");
    }

    public ECMergeLiveRoomFunctionHandlerImpl(Object handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
    }

    @Override // X.C0OWP
    public final void LIZ(boolean z) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).onPermissionChange(0, z);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).onPermissionChange(0, z);
        }
    }

    @Override // X.C0OWP
    public final void LIZJ(InterfaceC2351691Guq<String, String> bitmapObserver) {
        Intrinsics.checkNotNullParameter(bitmapObserver, "bitmapObserver");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).takeLiveRoomScreenshot(bitmapObserver);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).takeLiveRoomScreenshot(bitmapObserver);
        }
    }

    @Override // X.C0OWP
    public final void fullDialogHoverStateChange(int i) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).fullDialogHoverStateChange(i);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).fullDialogHoverStateChange(i, false);
        }
    }

    @Override // X.C0OWP
    public final <T extends IECExternalRoomLogger> T getLogger(Class<T> loggerClass) throws Exception {
        Intrinsics.checkNotNullParameter(loggerClass, "loggerClass");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            return (T) ((IECLiveRoomFunctionHandler) obj).getLogger(loggerClass);
        }
        if (obj instanceof IBaseLiveRoomFunctionHandler) {
            if (Intrinsics.areEqual(loggerClass, IECLivePromotionActionListener.class)) {
                return new IECLivePromotionActionListener() { // from class: X.1Gup
                    @Override // com.bytedance.android.ec.adapter.api.logger.IECLivePromotionActionListener
                    public final void onClickPromotion(String str, String str2, String str3, JSONObject jSONObject) {
                        ((InterfaceC1617480s5H) ((IBaseLiveRoomFunctionHandler) this.LIZ.LIZ).getLogger(InterfaceC1617480s5H.class)).onClickPromotion(str, str2, str3, jSONObject);
                    }
                };
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown logger class ");
            sb.append(loggerClass.getSimpleName());
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new IllegalStateException("functionHandler is illegal");
    }

    @Override // X.C0OWP
    public final void sendLogger(String eventName, Map<String, String> logExtra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).sendLogger(eventName, logExtra);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).sendLogger(eventName, logExtra);
        }
    }

    @Override // X.C0OWP
    public final Observable<ECIUser> login(Context context, ECLoginParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            return ((IECLiveRoomFunctionHandler) obj).login(context, params);
        }
        if (obj instanceof IBaseLiveRoomFunctionHandler) {
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setSource(params.getSource());
            builder.setActionType(params.getActionType());
            builder.setEnterFrom(params.getEnterFrom());
            builder.setFromType(params.getFromType());
            builder.setImageUrl(params.getImageUrl());
            builder.setMsg(params.getMsg());
            MiddlewareLoginParams middlewareLoginParamsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(middlewareLoginParamsBuild, "build(...)");
            Observable map = ((IBaseLiveRoomFunctionHandler) obj).loginIn(context, middlewareLoginParamsBuild).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(37), 6));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        throw new IllegalStateException("functionHandler is illegal");
    }

    @Override // X.C0OWP
    public final void detachWindow(Activity activity, String str, Window window) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).detachWindow(activity, str, window);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).detachWindow(activity, str, window);
        }
    }

    @Override // X.C0OWP
    public final void toFullScreen(Activity activity, String str, Window window) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).toFullScreen(activity, str, window);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).toFullScreen(activity, str, window);
        }
    }

    @Override // X.C0OWP
    public final void toHalfScreen(Activity activity, String str, Window window) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).toHalfScreen(activity, str, window);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).toHalfScreen(activity, str, window);
        }
    }

    @Override // X.C0OWP
    public final boolean insertLegalMessage(long j, String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            return ((IECLiveRoomFunctionHandler) obj).insertLegalMessage(j, content, z);
        }
        if (obj instanceof IBaseLiveRoomFunctionHandler) {
            return ((IBaseLiveRoomFunctionHandler) obj).insertLegalMessage(j, content, z);
        }
        throw new IllegalStateException("functionHandler is illegal");
    }

    @Override // X.C0OWP
    public final void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).attachWindow(activity, str, window, function2);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).attachWindow(activity, str, window, function2);
        }
    }

    @Override // X.C0OWP
    public final void jetDanmaku(String str, long j, String str2, String str3) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).jetDanmaku(str, j, str2, str3);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).jetDanmaku(str, j, str2, str3);
        }
    }

    @Override // X.C0OWP
    public final void LIZIZ(String businesskey, Bundle businessBundle, String clickMethod, Map map) {
        Intrinsics.checkNotNullParameter(businesskey, "businesskey");
        Intrinsics.checkNotNullParameter(businessBundle, "businessBundle");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).enterRoom(businesskey, businessBundle, clickMethod, null, map);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).enterRoom(businesskey, businessBundle, clickMethod, null, map);
        }
    }

    @Override // X.C0OWP
    public final void onCouponMessage(int i, long j, String str, int i2, long j2) {
        Object obj = this.LIZ;
        if (obj instanceof IECLiveRoomFunctionHandler) {
            ((IECLiveRoomFunctionHandler) obj).onCouponMessage(i, j, str, i2, j2);
        } else {
            if (!(obj instanceof IBaseLiveRoomFunctionHandler)) {
                return;
            }
            ((IBaseLiveRoomFunctionHandler) obj).onCouponMessage(i, j, str, i2, j2);
        }
    }
}
