package com.dragon.reader.lib.parserlevel.processor;

import android.util.Log;
import com.dragon.reader.lib.parserlevel.processor.IParagraphLayoutProcessor;
import com.dragon.reader.lib.util.ReaderLog;
import java.util.List;

/* loaded from: classes43.dex */
public final class ParagraphLayoutChain {
    public final IParagraphLayoutProcessor.Source LIZ;
    public final List<IParagraphLayoutProcessor> LIZIZ;
    public final int LIZJ;

    public void proceed() {
        if (this.LIZJ >= this.LIZIZ.size()) {
            return;
        }
        IParagraphLayoutProcessor iParagraphLayoutProcessor = this.LIZIZ.get(this.LIZJ);
        try {
            new ParagraphLayoutChain(this.LIZ, this.LIZIZ, this.LIZJ + 1);
            iParagraphLayoutProcessor.process();
        } catch (Exception e) {
            ReaderLog.w("[ParagraphLayoutChain] process error:%s", Log.getStackTraceString(e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParagraphLayoutChain(IParagraphLayoutProcessor.Source source, List<? extends IParagraphLayoutProcessor> list, int i) {
        this.LIZ = source;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
