package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.C995050btM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FeedCommonDialog$notifyLynxDrawCouponResult$notifyOnMainThread$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $dawCouponInfoStr;
    public final /* synthetic */ boolean $success;
    public final /* synthetic */ Long $ticketId;
    public final /* synthetic */ FeedCommonDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCommonDialog$notifyLynxDrawCouponResult$notifyOnMainThread$1(FeedCommonDialog feedCommonDialog, boolean z, Long l, String str) {
        super(0);
        this.this$0 = feedCommonDialog;
        this.$success = z;
        this.$ticketId = l;
        this.$dawCouponInfoStr = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Unit unit;
        C995050btM c995050btMLJIIZILJ = this.this$0.LJIIZILJ();
        CommonDialogContentView commonDialogContentView = this.this$0.LIZLLL;
        final boolean z = this.$success;
        final Long l = this.$ticketId;
        final String str = this.$dawCouponInfoStr;
        c995050btMLJIIZILJ.getClass();
        if (commonDialogContentView == null) {
            unit = null;
        } else {
            try {
                commonDialogContentView.onEvent(new IEvent(str, l, z) { // from class: X.0WFK
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "outerDrawCouponResult";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        long jLongValue;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", z);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        jSONObject.put("ticketId", jLongValue);
                        jSONObject.put("outer_draw_coupon_info", str == null ? "" : str);
                        this.LIZ = jSONObject;
                    }
                });
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.ev.com167", "sendDrawCouponResultEvent", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        return Unit.INSTANCE;
    }
}
