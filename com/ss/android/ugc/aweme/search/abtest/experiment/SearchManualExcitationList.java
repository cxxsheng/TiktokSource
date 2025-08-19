package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("manual_search_excitation_source_list")
/* loaded from: classes20.dex */
public final class SearchManualExcitationList {
    public static final SearchManualExcitationList INSTANCE = new SearchManualExcitationList();

    @Group(isDefault = true, value = "默认金币手搜来源")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    public final String[] getValue() {
        return LIZIZ;
    }

    static {
        String[] strArr;
        String[] strArr2 = {"search_sug", "search_history", "normal_search", "voice_input_middle_page", "take_photo", "choose_album", "enrich_sug"};
        LIZ = strArr2;
        try {
            strArr = (String[]) ABManager.getInstance().getValueSafely(true, "manual_search_excitation_source_list", 31744, strArr2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.SearchManualExcitationList", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZ;
        }
        LIZIZ = strArr;
    }
}
