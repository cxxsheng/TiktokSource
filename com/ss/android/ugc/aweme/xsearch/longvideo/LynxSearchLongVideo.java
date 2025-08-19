package com.ss.android.ugc.aweme.xsearch.longvideo;

import X.C0YAO;
import X.C0YAV;
import X.C2281071EAc;
import X.C873950YAc;
import X.C883110Ydu;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS134S0110000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LynxSearchLongVideo extends PreloadedLynxUI<C883110Ydu> implements C0YAV {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(617));

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-long-video";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void measure() {
        super.measure();
    }

    @LynxUIMethod
    public final void pause() {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS852S0100000_21(this, 1083));
    }

    @LynxUIMethod
    public final void play() {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS852S0100000_21(this, 1084));
    }

    public LynxSearchLongVideo(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "playbackRate")
    public final void setPlaybackRate(float f) {
        ((C883110Ydu) this.mView).setPlaybackRate(f);
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C883110Ydu(context);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 2));
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) {
        C873950YAc.LIZ(this);
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(116), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(readableMap, this, 100));
    }

    @LynxProp(name = "showguide")
    public final void setGuide(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 3));
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(readableMap, this, 101));
    }

    @LynxProp(name = "long-aweme")
    public final void setLongAweme(ReadableMap readableMap) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(readableMap, this, 102));
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 4));
    }

    @LynxProp(name = "showprogressbar")
    public final void setProgressBar(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 5));
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS134S0110000_21(this, z, 6));
    }

    @LynxProp(name = "seq")
    public final void setSeq(ReadableMap readableMap) {
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(readableMap, this, 103));
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        C883110Ydu view2 = (C883110Ydu) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setEventChangeListener(new ALambdaS951S0100000_14(this, 67));
        C2281071EAc.LIZ(String.valueOf(System.identityHashCode(view2)));
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS546S0200000_21(this, params, 99));
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS197S1100000_21(this, objectFit, 25));
    }

    @LynxProp(name = "poster")
    public final void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        C2281071EAc.LIZIZ(AFLambdaS379S0000000_21.get$arr$(118), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS197S1100000_21(this, poster, 26));
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            C2281071EAc.LIZIZ(AFLambdaS408S0000000_49.get$arr$(55), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS197S1100000_21(this, str, 27));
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
