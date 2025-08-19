package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser;

import X.C0FQF;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareIMContactConfigParser {
    public final IMContactSelectDataConfig LIZ;
    public final List<ShareSegmentConfigParser> LIZIZ;
    public Function0<Unit> LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public ShareIMContactConfigParser(IMContactSelectDataConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZ(C0FQF monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            Map<String, String> map = ((ShareSegmentConfigParser) it.next()).LJ;
            monitor.getClass();
            Intrinsics.checkNotNullParameter(map, "map");
            monitor.LJFF.putAll(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00da -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(int r15, kotlin.coroutines.Continuation<? super java.util.List<? extends java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>>> r16) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser.LIZIZ(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
