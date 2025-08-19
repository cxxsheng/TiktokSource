package com.ss.android.ugc.aweme.interaction.api.browserecord;

import X.C114B;
import X.InterfaceC1402090mTs;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams;

/* loaded from: classes33.dex */
public interface IBrowseRecordService {
    InterfaceC1402090mTs LIZ(FragmentActivity fragmentActivity, C114B c114b);

    Fragment LIZIZ(String str, long j, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2);

    Fragment LIZJ(BrowseRecordListDialogParams browseRecordListDialogParams);

    void LIZLLL(Aweme aweme, String str, String str2, String str3, String str4);

    InterfaceC1402090mTs LJ(FragmentActivity fragmentActivity);

    boolean LJFF(String str);

    boolean LJI(Aweme aweme, Integer num, String str);

    boolean LJII();
}
