package com.relax.relaxframework;

import X.C948920agx;
import X.C949380ahh;
import X.InterfaceC500170Jci;
import com.relax.runtime.gen.GlobalEventEmitter;
import com.relax.runtime.gen.MediaQuery;
import com.relax.runtime.gen.RendererFunction;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class RelaxInstance {
    public static final C949380ahh Companion = new Object() { // from class: X.0ahh
    };
    public static RelaxInstance currentInstance;
    public boolean _destroyed;
    public InterfaceC500170Jci _el;
    public GlobalEventEmitter _globalEventEmitter;
    public MediaQuery _mediaQuery;
    public ArrayList<Integer> _modifiersToClean;
    public RendererFunction _renderer;

    public ArrayList<Integer> getModifiersToClean() {
        return this._modifiersToClean;
    }

    public boolean isDestroyed() {
        return this._destroyed;
    }

    public void destroy() {
        this._destroyed = true;
        this._el = null;
    }

    public GlobalEventEmitter getGlobalEventEmitter() {
        GlobalEventEmitter globalEventEmitter = this._globalEventEmitter;
        if (globalEventEmitter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_globalEventEmitter");
            return null;
        }
        return globalEventEmitter;
    }

    public MediaQuery getMediaQuery() {
        MediaQuery mediaQuery = this._mediaQuery;
        if (mediaQuery == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mediaQuery");
            return null;
        }
        return mediaQuery;
    }

    public RendererFunction getRendererFunction() {
        RendererFunction rendererFunction = this._renderer;
        if (rendererFunction == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_renderer");
            return null;
        }
        return rendererFunction;
    }

    public void setRootElement(InterfaceC500170Jci interfaceC500170Jci) {
        this._el = interfaceC500170Jci;
    }

    public void collectModifierToClean(int i) {
        C948920agx.LJIIJ(Integer.valueOf(i), this._modifiersToClean);
    }

    public RelaxInstance(RendererFunction _renderer, MediaQuery _mediaQuery, GlobalEventEmitter _globalEventEmitter) {
        Intrinsics.checkNotNullParameter(_renderer, "_renderer");
        Intrinsics.checkNotNullParameter(_mediaQuery, "_mediaQuery");
        Intrinsics.checkNotNullParameter(_globalEventEmitter, "_globalEventEmitter");
        this._modifiersToClean = C948920agx.LJIIJJI(new Integer[0]);
        this._renderer = _renderer;
        this._mediaQuery = _mediaQuery;
        this._globalEventEmitter = _globalEventEmitter;
    }
}
