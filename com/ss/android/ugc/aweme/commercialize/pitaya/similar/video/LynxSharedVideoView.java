package com.ss.android.ugc.aweme.commercialize.pitaya.similar.video;

import X.C20026013Hb;
import X.C20026613Hh;
import X.C20027213Hn;
import X.InterfaceC20026313He;
import X.InterfaceC20026413Hf;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LynxSharedVideoView extends LynxUI<FrameLayout> {
    public C20027213Hn a;

    @LynxUIMethod
    public final void pause() {
        InterfaceC20026313He interfaceC20026313He;
        C20027213Hn c20027213Hn = this.a;
        if (c20027213Hn != null && c20027213Hn.b && !c20027213Hn.d && (interfaceC20026313He = C20026613Hh.LIZ) != null) {
            interfaceC20026313He.pausePlayer();
        }
    }

    @LynxUIMethod
    public final void play() {
        InterfaceC20026313He interfaceC20026313He;
        C20027213Hn c20027213Hn = this.a;
        if (c20027213Hn != null && c20027213Hn.b && !c20027213Hn.d && (interfaceC20026313He = C20026613Hh.LIZ) != null) {
            interfaceC20026313He.resumePlayer();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxSharedVideoView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20026013Hb.LIZ.getClass();
        C20027213Hn c20027213HnLIZ = C20026013Hb.LIZ(context);
        this.a = c20027213HnLIZ;
        c20027213HnLIZ.LIZJ();
        InterfaceC20026413Hf interfaceC20026413Hf = c20027213HnLIZ.a;
        if (interfaceC20026413Hf != null) {
            interfaceC20026413Hf.LIZLLL();
        }
        return c20027213HnLIZ;
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        InterfaceC20026313He interfaceC20026313He;
        Intrinsics.checkNotNullParameter(params, "params");
        C20027213Hn c20027213Hn = this.a;
        if (c20027213Hn != null) {
            int i = params.getInt("time", 0);
            if (c20027213Hn.b && !c20027213Hn.d && (interfaceC20026313He = C20026613Hh.LIZ) != null) {
                interfaceC20026313He.seekTo(i);
            }
        }
        play();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20026013Hb.LIZ.getClass();
        C20027213Hn c20027213HnLIZ = C20026013Hb.LIZ(context);
        this.a = c20027213HnLIZ;
        c20027213HnLIZ.LIZJ();
        InterfaceC20026413Hf interfaceC20026413Hf = c20027213HnLIZ.a;
        if (interfaceC20026413Hf != null) {
            interfaceC20026413Hf.LIZLLL();
        }
        return c20027213HnLIZ;
    }
}
