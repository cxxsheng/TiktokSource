package com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit;

import android.widget.TextView;
import com.bytedance.dux.drawable.CircleProgressDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ChapterReeditDownloadScene$initAction$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ChapterReeditDownloadScene$initAction$2(Object obj) {
        super(1, obj, ChapterReeditDownloadScene.class, "updateProgressUI", "updateProgressUI(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ChapterReeditDownloadScene chapterReeditDownloadScene = (ChapterReeditDownloadScene) this.receiver;
        if (i > 100) {
            chapterReeditDownloadScene.getClass();
            return;
        }
        CircleProgressDrawable circleProgressDrawable = chapterReeditDownloadScene.g;
        if (circleProgressDrawable != null) {
            circleProgressDrawable.setProgress(i);
        }
        TextView textView = chapterReeditDownloadScene.e;
        if (textView == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
    }
}
