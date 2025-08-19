package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.AbstractC19287710Rc;
import X.C10W6;
import X.C817760Vvn;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment;
import com.ss.android.ugc.aweme.music.model.MusicCardData;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.VSStruct;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VSOriginalTrackTab implements IProfileTab {
    public static volatile VSOriginalTrackTab LIZ;

    public static VSOriginalTrackTab LIZ() {
        if (LIZ == null) {
            synchronized (VSOriginalTrackTab.class) {
                if (LIZ == null) {
                    LIZ = new VSOriginalTrackTab();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean isProfileTabV3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return 15;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f11b814);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        if (profileTabManager.useMergedMusicCardStylePage()) {
            return new MergedOriginMusicListNewStyleFragment();
        }
        if (profileTabManager.useMusicCardStylePage()) {
            return new LunaOriginMusicListFragment();
        }
        return new OriginMusicListNewStyleFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        VSStruct vSStruct;
        MusicCardData musicCardData;
        List<ProfileTabItem> profileTabList;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        OriginalMusician originalMusician = user.getOriginalMusician();
        if (originalMusician != null && (musicCardData = originalMusician.getMusicCardData()) != null && musicCardData.useNewSelfSwitch()) {
            ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
            if (profileTabInfoStruct == null || (profileTabList = profileTabInfoStruct.getProfileTabList()) == null) {
                return false;
            }
            Iterator<T> it = profileTabList.iterator();
            while (it.hasNext()) {
                if (((ProfileTabItem) it.next()).getId() == 15) {
                    return true;
                }
            }
            return false;
        }
        if (C10W6.LJJI(user) && (vSStruct = user.vsPersonal) != null && vSStruct.show_original_music_tab) {
            return true;
        }
        return false;
    }
}
