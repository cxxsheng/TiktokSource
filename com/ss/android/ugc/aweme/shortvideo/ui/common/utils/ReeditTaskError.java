package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

/* loaded from: classes11.dex */
public abstract class ReeditTaskError extends Error {
    public final String name;

    public final String getName() {
        return this.name;
    }

    public static final class EmptyTitleError extends ReeditTaskError {
        public static final EmptyTitleError INSTANCE = new EmptyTitleError();

        public EmptyTitleError() {
            super("EmptyTitleError");
        }
    }

    public static final class HashTagCountError extends ReeditTaskError {
        public static final HashTagCountError INSTANCE = new HashTagCountError();

        public HashTagCountError() {
            super("HashTagCountError");
        }
    }

    public ReeditTaskError(String str) {
        this.name = str;
    }
}
