package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

/* loaded from: classes11.dex */
public abstract class SaveDraftTaskError extends Error {

    public static final class NoCoverError extends SaveDraftTaskError {
        public static final NoCoverError INSTANCE = new NoCoverError();
    }

    public static final class NoLoginError extends SaveDraftTaskError {
        public static final NoLoginError INSTANCE = new NoLoginError();
    }
}
