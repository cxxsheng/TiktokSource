package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.IMediaPlayerCustomSourceProvider;

/* loaded from: classes42.dex */
public class MediaPlayerCustomSource {
    public MediaPlayerCustomSourceMode mode;
    public IMediaPlayerCustomSourceProvider provider;
    public MediaPlayerCustomSourceStreamType type;

    public MediaPlayerCustomSource() {
        this.mode = MediaPlayerCustomSourceMode.PUSH;
        this.type = MediaPlayerCustomSourceStreamType.RAW;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPlayerCustomSource{provider='");
        sb.append(this.provider);
        sb.append('\'');
        sb.append(", MediaPlayerCustomSourceMode='");
        sb.append(this.mode);
        sb.append('\'');
        sb.append(", MediaPlayerCustomSourceStreamType='");
        sb.append(this.type);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MediaPlayerCustomSource(IMediaPlayerCustomSourceProvider iMediaPlayerCustomSourceProvider, MediaPlayerCustomSourceMode mediaPlayerCustomSourceMode, MediaPlayerCustomSourceStreamType mediaPlayerCustomSourceStreamType) {
        this.mode = MediaPlayerCustomSourceMode.PUSH;
        this.mode = mediaPlayerCustomSourceMode;
        this.type = mediaPlayerCustomSourceStreamType;
        this.provider = iMediaPlayerCustomSourceProvider;
    }
}
