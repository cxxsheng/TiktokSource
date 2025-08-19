package com.ss.android.ugc.aweme.pad_api.profile;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.pad.PadProfileMobService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public interface IPadProfileMobService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    void LIZ();

    void LIZIZ(EventMapBuilder eventMapBuilder);

    void LIZJ(String str, RecyclerView.ViewHolder viewHolder, Fragment fragment, boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IPadProfileMobService getInstance() {
            IPadProfileMobService iPadProfileMobServiceLIZLLL;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadProfileMobService.class, false);
            if (serviceFromMap != null) {
                iPadProfileMobServiceLIZLLL = (IPadProfileMobService) serviceFromMap;
            } else {
                iPadProfileMobServiceLIZLLL = PadProfileMobService.LIZLLL();
            }
            Intrinsics.checkNotNullExpressionValue(iPadProfileMobServiceLIZLLL, "getService(...)");
            return iPadProfileMobServiceLIZLLL;
        }
    }
}
