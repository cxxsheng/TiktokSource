package com.ss.android.ugc.aweme.feed.ui.seekbar;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;

/* loaded from: classes24.dex */
public final class PlayerControllerVideoStatusEvent {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final IBaseListFragmentPanel LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;

    public PlayerControllerVideoStatusEvent(Aweme aweme, String str, int i, int i2, IBaseListFragmentPanel iBaseListFragmentPanel) {
        this(aweme, str, i, i2, iBaseListFragmentPanel, null, 96);
    }

    public final Boolean getIsFromUser() {
        return this.LJ;
    }

    static {
        new Object() { // from class: X.0mQr
        };
    }

    public PlayerControllerVideoStatusEvent(Aweme aweme, String str, int i, IBaseListFragmentPanel iBaseListFragmentPanel, Boolean bool, Boolean bool2) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = iBaseListFragmentPanel;
        this.LJ = bool;
        this.LJFF = bool2;
    }

    public /* synthetic */ PlayerControllerVideoStatusEvent(Aweme aweme, String str, int i, int i2, IBaseListFragmentPanel iBaseListFragmentPanel, Boolean bool, int i3) {
        this(aweme, str, i2, iBaseListFragmentPanel, (i3 & 32) != 0 ? null : bool, null);
    }
}
