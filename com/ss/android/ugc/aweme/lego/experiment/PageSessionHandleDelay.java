package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("page_session_handle_delay")
/* loaded from: classes.dex */
public final class PageSessionHandleDelay {

    @Group(isDefault = true, value = "3s")
    public static final long DEFAULT = 3000;
    public static final String REPO_PAGE_SESSION_HANDLE_DELAY = "repo_page_session_handle_delay";
    public static final PageSessionHandleDelay INSTANCE = new PageSessionHandleDelay();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((PageSessionHandleDelay$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            boolean zCheckProcess = ProcessRuntime.INSTANCE.checkProcess(1);
            long j = PageSessionHandleDelay.DEFAULT;
            if (zCheckProcess) {
                j = Keva.getRepo("ab_repo_cold_boot").getLong(PageSessionHandleDelay.REPO_PAGE_SESSION_HANDLE_DELAY, PageSessionHandleDelay.DEFAULT);
            }
            return Long.valueOf(j);
        }
    });

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        Keva.getRepo("ab_repo_cold_boot").storeLong(REPO_PAGE_SESSION_HANDLE_DELAY, ABManager.getInstance().getLongValue(true, "page_session_handle_delay", 31744, DEFAULT));
    }
}
