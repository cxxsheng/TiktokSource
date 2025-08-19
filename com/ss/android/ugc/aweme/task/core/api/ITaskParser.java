package com.ss.android.ugc.aweme.task.core.api;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface ITaskParser {
    boolean LIZ(Object obj, Function0 function0, Function1 function1);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean parseTask$default(ITaskParser iTaskParser, Object obj, Function1 function1, Function0 function0, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                if ((i & 4) != 0) {
                    function0 = null;
                }
                return iTaskParser.LIZ(obj, function0, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseTask");
        }
    }
}
