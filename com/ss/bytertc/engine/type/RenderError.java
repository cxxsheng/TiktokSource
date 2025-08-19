package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum RenderError {
    RENDER_ERROR_OK(0),
    RENDER_ERROR_USING_INTERNAL_SURFACE(-1),
    RENDER_ERROR_USING_SOFTWARE_DECODER(-2);

    public int value;

    public int value() {
        return this.value;
    }

    public static RenderError fromId(int i) {
        for (RenderError renderError : values()) {
            if (renderError.value() == i) {
                return renderError;
            }
        }
        return RENDER_ERROR_OK;
    }

    RenderError(int i) {
        this.value = i;
    }
}
