package com.bytedance.jedi.arch;

import com.bytedance.jedi.arch.State;

/* loaded from: classes53.dex */
public interface NestedState<SUB extends State> extends State {
    SUB getSubstate();

    NestedState<SUB> newSubstate(SUB sub);
}
