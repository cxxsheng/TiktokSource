package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.view;

import X.C0XNL;
import X.C591070N0c;
import X.C595690NHw;
import X.C603702Gy;
import X.C619670OCc;
import X.C619690OCe;
import X.InterfaceC619680OCd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MarkDialogFragmentLynxView extends FrameLayout {
    public IECAnnieXComponent a;
    public C619670OCc b;
    public InterfaceC619680OCd c;
    public final Lazy d;
    public String e;

    private final C619690OCe getLynxViewLifecycle() {
        return (C619690OCe) this.d.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IECAnnieXComponent iECAnnieXComponent = this.a;
        if (iECAnnieXComponent != null) {
            iECAnnieXComponent.release();
        }
    }

    public final void LIZIZ() {
        IECAnnieXComponent iECAnnieXComponent;
        String str = this.e;
        if (str != null && (iECAnnieXComponent = this.a) != null) {
            iECAnnieXComponent.LIZ(str, getLynxViewLifecycle());
        }
    }

    private final String getFinalUrl() {
        String str;
        boolean z;
        Object objCreateFailure;
        String jSONString;
        boolean z2;
        boolean z3;
        boolean z4;
        Long l;
        String string;
        Map<String, String> map;
        C619670OCc c619670OCc = this.b;
        Object obj = null;
        if (c619670OCc != null) {
            str = c619670OCc.LIZ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C619670OCc c619670OCc2 = this.b;
            String str2 = "";
            if (c619670OCc2 == null || (map = c619670OCc2.LIZLLL) == null || (jSONString = FormatExtensionKtKt.toJSONString(map)) == null) {
                jSONString = "";
            }
            linkedHashMap.put("context_params", jSONString);
            C619670OCc c619670OCc3 = this.b;
            if (c619670OCc3 != null && (l = c619670OCc3.LIZIZ) != null && (string = l.toString()) != null) {
                str2 = string;
            }
            linkedHashMap.put("spu_id", str2);
            C619670OCc c619670OCc4 = this.b;
            if (c619670OCc4 != null && c619670OCc4.LIZJ) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                linkedHashMap.put("type", "popup");
            }
            linkedHashMap.put("status_bar_height", String.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(ScreenUtils.getStatusBarHeight()))));
            C603702Gy c603702Gy = new C603702Gy(str);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (str3.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (str4.length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        c603702Gy.LIZIZ.put(str3, str4);
                    }
                }
            }
            objCreateFailure = c603702Gy.LIZ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.markpage.v.MarkDialogFragmentLynxView", "getFinalUrl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.markanchor.pag.markpage.v.MarkDialogFragmentLynxView", "com_ss_android_ugc_aweme_commerce_sdk_markanchor_page_markpage_view_MarkDialogFragmentLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkDialogFragmentLynxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 909));
    }

    public final void LIZ(C619670OCc c619670OCc, InterfaceC619680OCd interfaceC619680OCd) {
        IECAnnieXHostService eCAnnieXHostService;
        Integer num;
        this.b = c619670OCc;
        this.c = interfaceC619680OCd;
        String finalUrl = getFinalUrl();
        if (finalUrl == null) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkDialogFragmentLynxView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url = ");
        sb.append(finalUrl);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        this.e = finalUrl;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        C595690NHw c595690NHwLIZ = null;
        String str = null;
        c595690NHwLIZ = null;
        if (iECHostService != null && (eCAnnieXHostService = iECHostService.getECAnnieXHostService()) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c619670OCc != null) {
                str = c619670OCc.LJFF;
            }
            linkedHashMap.put("data", str);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("container_init_start", Long.valueOf(System.currentTimeMillis()));
            if (c619670OCc != null && (num = c619670OCc.LJI) != null) {
                linkedHashMap2.put("popup_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(num.intValue()))));
            }
            linkedHashMap2.put("screenHeight", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(ScreenUtils.getScreenHeight(getContext())))));
            c595690NHwLIZ = eCAnnieXHostService.LIZ(context, finalUrl, linkedHashMap, this, null, "default_bid", linkedHashMap2);
        }
        this.a = c595690NHwLIZ;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("ec.video.close", new ALambdaS898S0100000_14(this, 572));
        linkedHashMap3.put("ec.video.finishloading", new ALambdaS898S0100000_14(this, 573));
        linkedHashMap3.put("ec.video.android.navigation", new ALambdaS898S0100000_14(this, 574));
        IECAnnieXComponent iECAnnieXComponent = this.a;
        if (iECAnnieXComponent != null) {
            iECAnnieXComponent.registerAnnieXMethod(new C591070N0c(linkedHashMap3));
        }
        LIZIZ();
    }
}
