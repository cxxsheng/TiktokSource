package com.ss.android.ugc.aweme.closefriends.moment3.db;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.cache.SocialAwemeCacheLegoTask;
import com.ss.android.ugc.aweme.closefriends.moment3.cache.SocialAwemeCacheTasksComponent;
import com.ss.android.ugc.aweme.closefriends.service.IAwemeDbService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* loaded from: classes12.dex */
public final class AwemeDbService implements IAwemeDbService {
    public static volatile AwemeDbService LIZ;

    public static AwemeDbService LIZJ() {
        if (LIZ == null) {
            synchronized (AwemeDbService.class) {
                if (LIZ == null) {
                    LIZ = new AwemeDbService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IAwemeDbService
    public final BaseComponent<ViewModel> LIZ() {
        return new SocialAwemeCacheTasksComponent();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IAwemeDbService
    public final LegoTask LIZIZ() {
        return new SocialAwemeCacheLegoTask();
    }
}
