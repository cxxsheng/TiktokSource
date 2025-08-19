package com.tt.miniapp.media;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.media.base.MediaEditListener;
import com.tt.miniapp.media.base.MediaEditParams;
import com.tt.miniapp.media.base.MediaEditor;

/* loaded from: classes30.dex */
public class MediaSupport implements MediaEditor {
    public MediaEditor mEditor;

    public static class InstanceHolder {
        public static MediaSupport INSTANCE = new MediaSupport();
    }

    public static MediaSupport getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public MediaSupport() {
        this.mEditor = ImplInjector.getMediaEditImpl();
    }

    @Override // com.tt.miniapp.media.base.MediaEditor
    public int getCurTaskNum() {
        MediaEditor mediaEditor = this.mEditor;
        if (mediaEditor != null) {
            return mediaEditor.getCurTaskNum();
        }
        return 0;
    }

    @Override // com.tt.miniapp.media.base.MediaEditor
    public boolean cancel(int i) {
        MediaEditor mediaEditor = this.mEditor;
        if (mediaEditor != null) {
            return mediaEditor.cancel(i);
        }
        return false;
    }

    @Override // com.tt.miniapp.media.base.MediaEditor
    public int edit(MediaEditParams mediaEditParams, MediaEditListener mediaEditListener) {
        int curTaskNum = getCurTaskNum();
        if (curTaskNum >= 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaEditor working busy, cur taskNum = ");
            sb.append(curTaskNum);
            sb.append(", maxTaskNum = ");
            sb.append(3);
            mediaEditListener.onFail(-1002, StringBuilderCache.release(sb));
            return -1002;
        }
        MediaEditor mediaEditor = this.mEditor;
        if (mediaEditor != null) {
            return mediaEditor.edit(mediaEditParams, mediaEditListener);
        }
        return -1000;
    }
}
