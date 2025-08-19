package com.ss.android.ugc.aweme.im.service.service;

import X.C545890LMi;
import android.widget.TextView;

/* loaded from: classes6.dex */
public interface ExtDetailChatOperator {
    public static final C545890LMi Companion = C545890LMi.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int getERROR_CODE_NO_DATA() {
            ExtDetailChatOperator.Companion.getClass();
            return 2054;
        }
    }

    Long getCurrentShowIndex();

    boolean hasMore();

    void setCurrentAwemePosition(int i);

    void setTitle(int i, TextView textView);
}
