package com.ss.android.mannor_core.mannor_element;

import X.C347601Gl;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class MannorView extends LynxUI<RelativeLayout> {
    public Object a;

    @LynxProp(name = "src")
    public final void renderByLynx(String str) {
        if (str != null && str.length() != 0) {
            boolean z = this.a instanceof C347601Gl;
        }
    }

    @LynxUIMethod
    public final void updateData(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        readableMap.getString("data");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }

    @LynxProp(name = "component_data")
    public final void renderByComponentData(String str) {
        if ((this.a instanceof C347601Gl) && str != null && str.length() != 0) {
            boolean z = this.a instanceof C347601Gl;
        }
    }

    @LynxProp(name = "component_type")
    public final void renderByComponentType(String str) {
        if ((this.a instanceof C347601Gl) && str != null && str.length() != 0) {
            boolean z = this.a instanceof C347601Gl;
        }
    }

    @LynxUIMethod
    public final void sendGlobalEvent(ReadableMap readableMap) {
        String string;
        Object objCreateFailure;
        if (readableMap != null && (string = readableMap.getString("name")) != null && string.length() != 0) {
            try {
                objCreateFailure = new JSONObject(readableMap.getString("data"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mannor_core.mannor_element.MannorView", "sengle", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                new JSONObject();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MannorView(LynxContext context, C347601Gl mannorViewDepend) {
        super(context, mannorViewDepend);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mannorViewDepend, "mannorViewDepend");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = obj;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }
}
