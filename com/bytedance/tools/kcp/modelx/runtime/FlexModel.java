package com.bytedance.tools.kcp.modelx.runtime;

import X.InterfaceC21248217yn;
import X.InterfaceC21248317yo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;

/* loaded from: classes39.dex */
public interface FlexModel<SELF extends FlexModel<SELF>> extends InterfaceC21248317yo<SELF> {

    public interface Delegated<SELF extends FlexModel<SELF>> extends FlexModel<SELF> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ <R extends InterfaceC21248217yn<SELF>> R castTo(Class<R> cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ <R extends InterfaceC21248217yn<SELF>> R castToOrNull(Class<R> cls);

        FlexModelDelegate<SELF> getDelegate();
    }

    <R extends InterfaceC21248217yn<SELF>> R castTo(Class<R> cls);

    <R extends InterfaceC21248217yn<SELF>> R castToOrNull(Class<R> cls);
}
