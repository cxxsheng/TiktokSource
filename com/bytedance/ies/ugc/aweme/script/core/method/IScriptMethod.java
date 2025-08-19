package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868210ybg;
import X.C1868730ycW;

/* loaded from: classes32.dex */
public interface IScriptMethod extends IMethod {
    void injectHostInfo(C1868210ybg c1868210ybg);

    boolean isGlobal();

    boolean isMatchMethodOptions(C1868730ycW c1868730ycW);

    boolean isProperty();

    boolean isPrototype();

    String name();

    void onDestroy();

    Object targetInvoke(Object obj, Object obj2);
}
