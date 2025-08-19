package com.ss.android.ugc.aweme.xsearch.longvideo;

import X.C0YAO;
import X.C0YAV;
import X.C2281071EAc;
import X.C873950YAc;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Type;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS134S0110000_21;
import kotlin.jvm.internal.ALambdaS165S0101000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class LynxSearchLongVideoV2 extends PreloadedLynxUI<SearchLongVideoV2ForLynx> implements C0YAV {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(617));

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-long-video-v2";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void measure() {
        super.measure();
    }

    @LynxUIMethod
    public final void pause() {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS852S0100000_21(this, 1085));
    }

    @LynxUIMethod
    public final void play() {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS852S0100000_21(this, 1086));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() throws JSONException {
        super.destroy();
        final SearchLongVideoV2ForLynx searchLongVideoV2ForLynx = (SearchLongVideoV2ForLynx) this.mView;
        searchLongVideoV2ForLynx.getClass();
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            searchLongVideoV2ForLynx.a.post(new Runnable() { // from class: X.0Y4U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    searchLongVideoV2ForLynx.c.unbind(DVideoContainerModule.class);
                }
            });
        } else {
            searchLongVideoV2ForLynx.c.unbind(DVideoContainerModule.class);
        }
    }

    public LynxSearchLongVideoV2(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "playbackRate")
    public final void setPlaybackRate(float f) {
        ((SearchLongVideoV2ForLynx) this.mView).setPlaybackRate(f);
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new SearchLongVideoV2ForLynx(context);
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) {
        C873950YAc.LIZ(this);
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(117), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(readableMap, this, 105));
    }

    @LynxProp(name = "isautoplay")
    public final void setIsAutoPlay(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 7));
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(readableMap, this, 106));
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 8));
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 9));
    }

    @LynxProp(name = "startposition")
    public final void setStartPosition(int i) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS165S0101000_21(this, i, 2));
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        SearchLongVideoV2ForLynx view2 = (SearchLongVideoV2ForLynx) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setEventChangeListener(new ALambdaS951S0100000_14(this, 68));
        C2281071EAc.LIZ(String.valueOf(System.identityHashCode(view2)));
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(this, params, 104));
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0YAR
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((SearchLongVideoV2ForLynx) this.mView).setBtmInfo(searchBtmInfo);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS197S1100000_21(this, objectFit, 28));
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            C2281071EAc.LIZIZ(AFLambdaS408S0000000_49.get$arr$(56), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS197S1100000_21(this, str, 29));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
