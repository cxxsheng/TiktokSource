package com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit;

import android.view.ViewGroup;
import com.bytedance.dux.tools.ViewExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ChapterReeditDownloadScene$initAction$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public ChapterReeditDownloadScene$initAction$3(Object obj) {
        super(0, obj, ChapterReeditDownloadScene.class, "showNetError", "showNetError()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ChapterReeditDownloadScene chapterReeditDownloadScene = (ChapterReeditDownloadScene) this.receiver;
        ViewGroup viewGroup = chapterReeditDownloadScene.h;
        if (viewGroup != null) {
            ViewExtensionsKt.LJIIIIZZ(viewGroup);
        }
        ViewGroup viewGroup2 = chapterReeditDownloadScene.i;
        if (viewGroup2 != null) {
            ViewExtensionsKt.makeGone(viewGroup2);
        }
    }
}
