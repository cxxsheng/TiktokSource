package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public abstract class AudioProcessor extends NativeObject {
    public abstract Buffer process(Buffer buffer, int i, int i2, int i3, long j);
}
