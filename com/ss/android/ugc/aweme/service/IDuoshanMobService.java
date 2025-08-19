package com.ss.android.ugc.aweme.service;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* loaded from: classes44.dex */
public interface IDuoshanMobService {
    Map<String, String> LIZ(Bundle bundle);

    void LIZIZ(Aweme aweme, String str);

    void LIZJ(Aweme aweme, String str);

    void LIZLLL();

    String LJ();

    void LJFF(Map<String, String> map);

    Integer getFollowFromType(String str);
}
