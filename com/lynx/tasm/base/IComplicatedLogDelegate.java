package com.lynx.tasm.base;

/* loaded from: classes26.dex */
public interface IComplicatedLogDelegate extends ILogDelegate {
    boolean getShouldFormatMessage();

    boolean isComplicatedLogLoggable(int i, LogSource logSource, Long l);
}
