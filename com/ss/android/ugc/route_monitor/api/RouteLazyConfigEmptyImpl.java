package com.ss.android.ugc.route_monitor.api;

import X.AbstractC1252760ib1;
import X.C01UM;
import X.C1253440ic7;
import X.C1253450ic8;
import X.C1253730ica;
import X.InterfaceC1251290iYe;
import X.InterfaceC1252720iax;
import X.InterfaceC1252730iay;
import X.InterfaceC1253100ibZ;
import X.InterfaceC1254360idb;
import android.app.Application;
import android.content.Intent;
import com.ss.android.ugc.route_monitor.impl.route_in.config.RouteInMonitorConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouteLazyConfigEmptyImpl implements IRouteLazyConfig {
    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1254360idb> LJII() {
        return null;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final C01UM LJIIIIZZ() {
        return null;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final RouteInMonitorConfig LJIIJJI() {
        return null;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final Application getApplication() {
        return null;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final AbstractC1252760ib1 LIZ() {
        return new AbstractC1252760ib1() { // from class: X.0ich
            @Override // X.AbstractC1252760ib1
            public final int LIZLLL() {
                return -1;
            }

            @Override // X.AbstractC1252760ib1
            public final String LJI(Intent intent) {
                return "";
            }

            @Override // X.AbstractC1252760ib1
            public final String LJIIIIZZ() {
                return "";
            }

            @Override // X.AbstractC1252760ib1
            public final long LJIILLIIL() {
                return -1L;
            }

            @Override // X.AbstractC1252760ib1
            public final boolean LJIIZILJ() {
                return true;
            }

            @Override // X.AbstractC1252760ib1
            public final void LJJIII(String str, JSONObject jSONObject) {
            }

            @Override // X.AbstractC1252760ib1
            public final List<String> LJFF() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.AbstractC1252760ib1
            public final AbstractC1254510idq LJIILIIL() {
                return new AbstractC1254510idq() { // from class: X.0ici
                    @Override // X.AbstractC1254510idq
                    public final void LIZIZ(C1254490ido c1254490ido, String str, C1254140idF c1254140idF) {
                    }

                    @Override // X.AbstractC1254510idq
                    public final String LIZJ() {
                        return "";
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final C1253450ic8 LJ() {
        return C1253440ic7.LJFF;
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1252730iay> LIZJ() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final <T> List<T> LIZLLL() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1253100ibZ> LJFF() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1251290iYe> LJI() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<C1253730ica> LJIIIZ() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1252720iax> LJIIJ() {
        return new ArrayList();
    }
}
