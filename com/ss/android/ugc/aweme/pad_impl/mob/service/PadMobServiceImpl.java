package com.ss.android.ugc.aweme.pad_impl.mob.service;

import X.C0IIG;
import X.C109X;
import X.C1303140juH;
import X.C1321710kOE;
import X.InterfaceC1303110juE;
import android.content.res.Configuration;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.pad_api.fold.mob.IFoldMobEventService;
import com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService;
import com.ss.android.ugc.aweme.pad_impl.fold.mob.FoldMobEventServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PadMobServiceImpl implements IPadMobService {
    public static volatile PadMobServiceImpl LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"pad_campaign", "homepage_pad_cinema", "homepage_pad_game", "homepage_pad_hot", "homepage_pad_web"});
    public String LIZIZ;

    public static PadMobServiceImpl LJIIIZ() {
        if (LIZJ == null) {
            synchronized (PadMobServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new PadMobServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final String LJI() {
        return this.LIZIZ;
    }

    public static IPadMobService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadMobService.class, false);
        if (serviceFromMap != null) {
            return (IPadMobService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final void LJII() {
        C1321710kOE configChangedListener = C1321710kOE.LIZ;
        if (!C1321710kOE.LIZIZ) {
            CopyOnWriteArrayList<InterfaceC1303110juE> copyOnWriteArrayList = C1303140juH.LIZ;
            Intrinsics.checkNotNullParameter(configChangedListener, "configChangedListener");
            C1303140juH.LIZ.add(configChangedListener);
            C1321710kOE.LIZIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.LIZ.contains(str);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final void LJFF(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (C0IIG.LIZ()) {
            Lazy lazy = PadUiUtil.LIZ;
            AppContextManager.INSTANCE.getApplicationContext();
            builder.appendParam("is_pad_landscape", PadUiUtil.LIZIZ() ? 1 : 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final void LIZLLL(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (C0IIG.LIZ()) {
            Lazy lazy = PadUiUtil.LIZ;
            builder.appendParam("is_pad_landscape", Boolean.valueOf(PadUiUtil.LIZJ(AppContextManager.INSTANCE.getApplicationContext())));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final void LJ(Configuration config, String str) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.orientation != 2) {
            str = null;
        }
        this.LIZIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService
    public final void LIZIZ(String str, JSONObject jSONObject) {
        IFoldMobEventService iFoldMobEventServiceLIZ;
        if (C0IIG.LIZ()) {
            PadMobEvent.LIZ.onEvent(str, jSONObject);
        } else if (FoldUtils.LJI()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFoldMobEventService.class, false);
            if (serviceFromMap != null) {
                iFoldMobEventServiceLIZ = (IFoldMobEventService) serviceFromMap;
            } else {
                iFoldMobEventServiceLIZ = FoldMobEventServiceImpl.LIZ();
            }
            if (iFoldMobEventServiceLIZ != null) {
                iFoldMobEventServiceLIZ.onEvent(str, jSONObject);
            } else {
                C109X.LIZ("PadMobServiceImpl", "no FoldMobService registered");
            }
        }
        Intrinsics.areEqual(str, "bottom_bar_show");
    }
}
