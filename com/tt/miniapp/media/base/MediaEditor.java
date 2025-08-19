package com.tt.miniapp.media.base;

/* loaded from: classes30.dex */
public interface MediaEditor {
    boolean cancel(int i);

    int edit(MediaEditParams mediaEditParams, MediaEditListener mediaEditListener);

    int getCurTaskNum();
}
