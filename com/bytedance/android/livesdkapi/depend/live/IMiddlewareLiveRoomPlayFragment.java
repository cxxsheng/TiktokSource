package com.bytedance.android.livesdkapi.depend.live;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes52.dex */
public interface IMiddlewareLiveRoomPlayFragment {
    IRoom getCurRoom();

    Fragment getFragment();

    void preFetchRoomInfo(boolean z);

    boolean prePrepare(String str);

    void prePullStream(boolean z, String str);
}
