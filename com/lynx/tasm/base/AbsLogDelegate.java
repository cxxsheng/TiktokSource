package com.lynx.tasm.base;

/* loaded from: classes26.dex */
public abstract class AbsLogDelegate implements ILogDelegate {
    public int mMinimumLoggingLevel = 4;

    private void println(int i, String str, String str2) {
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void k(String str, String str2) {
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public int type() {
        return 2;
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public int getMinimumLoggingLevel() {
        return this.mMinimumLoggingLevel;
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void setMinimumLoggingLevel(int i) {
        this.mMinimumLoggingLevel = i;
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public boolean isLoggable(int i) {
        if (this.mMinimumLoggingLevel <= i) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void d(String str, String str2) {
        println(3, str, str2);
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void e(String str, String str2) {
        println(6, str, str2);
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void i(String str, String str2) {
        println(4, str, str2);
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void v(String str, String str2) {
        println(2, str, str2);
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void w(String str, String str2) {
        println(5, str, str2);
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public boolean isLoggable(LogSource logSource, int i) {
        if (this.mMinimumLoggingLevel <= i) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.base.ILogDelegate
    public void log(int i, String str, String str2) {
        println(i, str, str2);
    }
}
