package com.ss.android.ugc.aweme.virgo;

import X.C15C8;
import X.C15C9;
import X.C20528915Em;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.virgo.IVirgoService;
import com.ss.android.ugc.aweme.poi.virgo.VirgoCharacterType;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.virgo.strategy.base.BaseStrategyResultChangedListener;
import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class VirgoServiceImpl implements IVirgoService {
    public static volatile VirgoServiceImpl LIZLLL;
    public final C20528915Em LIZ;
    public final C15C8 LIZIZ;
    public final TaskManagerImpl LIZJ;

    public static VirgoServiceImpl LJIIIZ() {
        if (LIZLLL == null) {
            synchronized (VirgoServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new VirgoServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    public VirgoServiceImpl() {
        C20528915Em c20528915Em = new C20528915Em();
        this.LIZ = c20528915Em;
        this.LIZIZ = new C15C8(c20528915Em);
        this.LIZJ = TaskManagerImpl.LIZ;
    }

    public static IVirgoService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVirgoService.class, false);
        if (serviceFromMap != null) {
            return (IVirgoService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final void LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ.LJ(key);
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final boolean LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C15C8 c15c8 = this.LIZIZ;
        c15c8.getClass();
        Collection<C15C9> collectionValues = c15c8.LIZIZ.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((BaseStrategyResultChangedListener) it.next()).LIZLLL(key)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final void LJI(String section) {
        Intrinsics.checkNotNullParameter(section, "section");
        EventCenter.enqueueEvent(new Event("life_live_unit_section", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("section", section))))));
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final void LJII(String key, Function1<? super Map<String, ? extends Object>, Unit> unit) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.LIZJ.LIZ(key, unit);
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final Map<String, Object> LIZIZ(String key, VirgoStrategyType type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZIZ.LIZIZ(key, type);
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final <T> boolean LIZ(String key, T t2, VirgoCharacterType virgoCharacterType) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.LIZ(key, t2, virgoCharacterType);
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final <T> T LIZJ(String key, T t2, VirgoCharacterType virgoCharacterType) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.LIZ.LIZJ(key, t2, virgoCharacterType);
    }

    @Override // com.ss.android.ugc.aweme.poi.virgo.IVirgoService
    public final boolean LJ(String key, VirgoStrategyType type, Function1<? super Map<String, Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C15C8 c15c8 = this.LIZIZ;
        c15c8.getClass();
        C15C9 c15c9 = c15c8.LIZIZ.get(type);
        if (c15c9 != null) {
            return c15c9.LIZJ(key, type, callback);
        }
        return false;
    }
}
