package com.larus.business.markdown.impl.common.utils;

import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MarkdownLogger implements IMarkdownLogger {
    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void d(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.d(tag, str);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void e(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.e(tag, str);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void i(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.i(tag, str);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void v(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.v(tag, str);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void w(String tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.w(tag, th);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void w(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.w(tag, str);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void e(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.e(tag, str, th);
        }
    }

    @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
    public void w(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        MarkdownService.Companion.getClass();
        IMarkdownLogger iMarkdownLogger = MarkdownService.Companion.LIZLLL;
        if (iMarkdownLogger != null) {
            iMarkdownLogger.w(tag, str, th);
        }
    }
}
