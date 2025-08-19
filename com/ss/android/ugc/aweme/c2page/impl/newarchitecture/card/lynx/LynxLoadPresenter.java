package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.lynx;

import X.AbstractC2204171B8i;
import X.C1121340fB3;
import X.C1685120tqN;
import X.C1B63;
import X.C1B9I;
import X.C1BEU;
import X.C1BEV;
import X.C1BEW;
import X.C21620319cc;
import X.C788190UpC;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dislike.panel.LynxDislikePanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class LynxLoadPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 212));
    public LynxDislikePanel b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final HunterContainerView LIZIZ() {
        return (HunterContainerView) this.a.getValue();
    }

    public final void LJFF() {
        RecyclerView recyclerView;
        Aweme aweme = getAweme();
        if (aweme == null) {
            return;
        }
        getPageContext().getDataContext().remove(aweme);
        C1B63 c1b63 = getPageContext().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            new C1B9I(recyclerView);
        }
        C1B63 c1b632 = getPageContext().getViewContext().LIZ;
        if (c1b632 != null) {
            c1b632.LJ();
        }
    }

    public LynxLoadPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 214));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 213));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS856S0100000_25(this, NitaOptAB.OPEN_ALL));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 215));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 158));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 216));
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        super.onViewRecycled();
        HunterContainerView hunterContainerViewLIZIZ = LIZIZ();
        if (hunterContainerViewLIZIZ != null) {
            hunterContainerViewLIZIZ.unregisterListener("closeCommonLynxCard", (C1BEV) this.c.getValue());
        }
        HunterContainerView hunterContainerViewLIZIZ2 = LIZIZ();
        if (hunterContainerViewLIZIZ2 != null) {
            hunterContainerViewLIZIZ2.unregisterListener("clickCommonLynxCard", (C1BEU) this.d.getValue());
        }
        HunterContainerView hunterContainerViewLIZIZ3 = LIZIZ();
        if (hunterContainerViewLIZIZ3 != null) {
            hunterContainerViewLIZIZ3.unregisterListener("dislikeCommonLynxCard", (C1BEW) this.f.getValue());
        }
        HunterContainerView hunterContainerViewLIZIZ4 = LIZIZ();
        if (hunterContainerViewLIZIZ4 != null) {
            hunterContainerViewLIZIZ4.unregisterListener("statsCommonLynxCard", (C1685120tqN) this.g.getValue());
        }
        HunterContainerView hunterContainerViewLIZIZ5 = LIZIZ();
        if (hunterContainerViewLIZIZ5 != null) {
            hunterContainerViewLIZIZ5.unregisterListener("dislikePanelCommonLynxCard", (C1121340fB3) this.e.getValue());
        }
        if (C788190UpC.LIZ[getPageContext().getLifecycle().getCurrentState().ordinal()] == 1) {
            HunterContainerView hunterContainerViewLIZIZ6 = LIZIZ();
            if (hunterContainerViewLIZIZ6 != null) {
                hunterContainerViewLIZIZ6.destroy();
                return;
            }
            return;
        }
        HunterContainerView hunterContainerViewLIZIZ7 = LIZIZ();
        if (hunterContainerViewLIZIZ7 == null) {
            return;
        }
        hunterContainerViewLIZIZ7.LJIJ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState);
        HunterContainerView hunterContainerViewLIZIZ = LIZIZ();
        if (hunterContainerViewLIZIZ != null) {
            hunterContainerViewLIZIZ.LJIIZILJ("commonLynxCardAppearStateDidChange", new JSONObject().put("type", 0));
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        HunterContainerView hunterContainerViewLIZIZ = LIZIZ();
        if (hunterContainerViewLIZIZ != null) {
            hunterContainerViewLIZIZ.LJIIZILJ("commonLynxCardAppearStateDidChange", new JSONObject().put("type", 1));
        }
    }

    public static Map LIZLLL(Js2NativeEvent jsEvent) {
        XDynamic xDynamic;
        XReadableMap xReadableMapAsMap;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        try {
            XReadableMap params = jsEvent.getParams();
            if (params != null && (xDynamic = params.get("log_extra")) != null && (xReadableMapAsMap = xDynamic.asMap()) != null && (map = xReadableMapAsMap.toMap()) != null) {
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
                }
                Map map2 = MapsKt__MapsKt.toMap(arrayList);
                if (map2 != null) {
                    return map2;
                }
            }
            return MapsKt__MapsKt.emptyMap();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.im.new8.car.ly.lyn12", "gjsep", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public static JSONObject LJ(Js2NativeEvent js2NativeEvent) {
        XReadableMap params;
        XDynamic xDynamic;
        XReadableMap xReadableMapAsMap;
        Map<String, Object> map;
        try {
            params = js2NativeEvent.getParams();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.im.new8.car.ly.lyn12", "grereq10p", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (params != null && (xDynamic = params.get("request_required_params")) != null && (xReadableMapAsMap = xDynamic.asMap()) != null && (map = xReadableMapAsMap.toMap()) != null) {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(map);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return jSONObjectAnyToJSONObject;
        }
        Result.m1866constructorimpl(null);
        return new JSONObject();
    }

    public final void LJI(Point touch) {
        RecyclerView recyclerView;
        View rootView;
        Context context;
        Intrinsics.checkNotNullParameter(touch, "touch");
        if (this.b == null && (rootView = getRootView()) != null && (context = rootView.getContext()) != null) {
            this.b = new LynxDislikePanel(context);
        }
        FragmentActivity activity = getPageContext().getFragment().getActivity();
        if (activity != null) {
            Rect rect = new Rect();
            C1B63 c1b63 = getPageContext().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                recyclerView.getGlobalVisibleRect(rect);
            }
            LynxDislikePanel lynxDislikePanel = this.b;
            if (lynxDislikePanel != null) {
                lynxDislikePanel.LIZIZ(activity, rect, touch, new ALambdaS877S0100000_46(this, 217));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014d A[Catch: all -> 0x01f2, TRY_LEAVE, TryCatch #0 {all -> 0x01f2, blocks: (B:59:0x0143, B:61:0x014d), top: B:95:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176 A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:62:0x0165, B:63:0x0170, B:65:0x0176, B:66:0x0183, B:68:0x0189, B:69:0x0196, B:71:0x019c, B:72:0x01a9, B:74:0x01af, B:75:0x01bc, B:77:0x01c2, B:78:0x01cf, B:80:0x01dd, B:81:0x01e8), top: B:99:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0189 A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:62:0x0165, B:63:0x0170, B:65:0x0176, B:66:0x0183, B:68:0x0189, B:69:0x0196, B:71:0x019c, B:72:0x01a9, B:74:0x01af, B:75:0x01bc, B:77:0x01c2, B:78:0x01cf, B:80:0x01dd, B:81:0x01e8), top: B:99:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:62:0x0165, B:63:0x0170, B:65:0x0176, B:66:0x0183, B:68:0x0189, B:69:0x0196, B:71:0x019c, B:72:0x01a9, B:74:0x01af, B:75:0x01bc, B:77:0x01c2, B:78:0x01cf, B:80:0x01dd, B:81:0x01e8), top: B:99:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:62:0x0165, B:63:0x0170, B:65:0x0176, B:66:0x0183, B:68:0x0189, B:69:0x0196, B:71:0x019c, B:72:0x01a9, B:74:0x01af, B:75:0x01bc, B:77:0x01c2, B:78:0x01cf, B:80:0x01dd, B:81:0x01e8), top: B:99:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c2 A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:62:0x0165, B:63:0x0170, B:65:0x0176, B:66:0x0183, B:68:0x0189, B:69:0x0196, B:71:0x019c, B:72:0x01a9, B:74:0x01af, B:75:0x01bc, B:77:0x01c2, B:78:0x01cf, B:80:0x01dd, B:81:0x01e8), top: B:99:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01dd A[Catch: all -> 0x01f4, TryCatch #2 {all -> 0x01f4, blocks: (B:62:0x0165, B:63:0x0170, B:65:0x0176, B:66:0x0183, B:68:0x0189, B:69:0x0196, B:71:0x019c, B:72:0x01a9, B:74:0x01af, B:75:0x01bc, B:77:0x01c2, B:78:0x01cf, B:80:0x01dd, B:81:0x01e8), top: B:99:0x0165 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0205  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Integer] */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r28) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.lynx.LynxLoadPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static String LIZ(String str, JSONObject jSONObject) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        int i = C788190UpC.LIZIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String strOptString = jSONObject.optString("enable_font_scale");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                builderBuildUpon.appendQueryParameter("enable_font_scale", strOptString);
            }
            String strOptString2 = jSONObject.optString("font_scale");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() > 0) {
                builderBuildUpon.appendQueryParameter("font_scale", strOptString2);
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
