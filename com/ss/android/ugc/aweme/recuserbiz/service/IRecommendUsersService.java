package com.ss.android.ugc.aweme.recuserbiz.service;

import X.C19345410fZ;
import X.C19345710fc;
import X.InterfaceC1021040cZH;
import X.InterfaceC941250aUa;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;

/* loaded from: classes33.dex */
public interface IRecommendUsersService {
    InterfaceC941250aUa LIZ();

    void LIZIZ(User user, RelationItemViewMobParams relationItemViewMobParams, int i);

    void LIZJ(C19345410fZ c19345410fZ);

    void LIZLLL(User user, RelationItemViewMobParams relationItemViewMobParams, int i);

    void LJ(User user, RelationItemViewMobParams relationItemViewMobParams, int i, int i2);

    boolean LJFF();

    void LJI(int i, User user, RelationItemViewMobParams relationItemViewMobParams);

    void LJII(User user, RelationItemViewMobParams relationItemViewMobParams, int i);

    BaseAdapter<User> LJIIIIZZ(LifecycleOwner lifecycleOwner, RelationItemViewMobParams relationItemViewMobParams);

    void LJIIIZ(User user, RelationItemViewMobParams relationItemViewMobParams, int i);

    long LJIIJ();

    void LJIIJJI(User user, RelationItemViewMobParams relationItemViewMobParams, int i);

    InterfaceC1021040cZH LJIIL();

    void LJIILIIL(C19345710fc c19345710fc);

    void LJIILJJIL(Context context, User user, RelationItemViewMobParams relationItemViewMobParams, int i);
}
