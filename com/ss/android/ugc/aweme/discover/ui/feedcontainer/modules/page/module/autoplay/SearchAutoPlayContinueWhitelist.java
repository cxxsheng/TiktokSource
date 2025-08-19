package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_autoplay_resume_whitelist")
/* loaded from: classes.dex */
public final class SearchAutoPlayContinueWhitelist {

    @Group("视频垂搜test")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf(UGCMonitor.TYPE_VIDEO);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchAutoPlayContinueWhitelist$resumeWhitelist$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.SearchAutoPlayContinueWhitelist$resumeWhitelist$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                ArrayList<String> arrayList = SearchAutoPlayContinueWhitelist.LIZ;
                return (ArrayList) aBManager.getValueSafely(true, "search_autoplay_resume_whitelist", 31744, ArrayList.class, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.autoplay.SearchAutoPlayContinueWhitelist$resumeWhitelist$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ArrayList<String> arrayList2 = SearchAutoPlayContinueWhitelist.LIZ;
                return null;
            }
        }
    });
}
