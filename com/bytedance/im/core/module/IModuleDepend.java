package com.bytedance.im.core.module;

import com.bytedance.im.core.model.Message;

/* loaded from: classes29.dex */
public interface IModuleDepend {
    Object LIZ(Message message);

    boolean LIZIZ();

    boolean LIZJ();

    boolean contentOpt();

    String getSecUid();

    long getUid();

    boolean isContentClassMatch(Message message, Object obj);

    boolean isDebug();

    void logD(String str);
}
