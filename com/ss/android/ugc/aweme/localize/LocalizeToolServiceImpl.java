package com.ss.android.ugc.aweme.localize;

import X.InterfaceC378560Em3;
import X.InterfaceC379100Emv;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class LocalizeToolServiceImpl implements ILocalizeToolService {
    public static volatile LocalizeToolServiceImpl LIZ;

    public static LocalizeToolServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LocalizeToolServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LocalizeToolServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService
    public final InterfaceC378560Em3 LIZIZ() {
        return new InterfaceC378560Em3() { // from class: X.0EjR
            @Override // X.InterfaceC378560Em3
            public final C376760Ej9 LIZJ(String tableName) {
                Intrinsics.checkNotNullParameter(tableName, "tableName");
                return TableConfigHelper.LJ(tableName);
            }

            @Override // X.InterfaceC378560Em3
            public final void LIZ(String table) {
                Intrinsics.checkNotNullParameter(table, "table");
                if (StringsKt__StringsKt.isBlank(table)) {
                    return;
                }
                C376790EjC.LJII(table, "", "out_clear");
            }

            @Override // X.InterfaceC378560Em3
            public final boolean LIZIZ(String tableName) {
                Intrinsics.checkNotNullParameter(tableName, "tableName");
                ILocalizeTableDefineService iLocalizeTableDefineServiceLIZ = TableConfigHelper.LIZ(tableName);
                if (iLocalizeTableDefineServiceLIZ != null && iLocalizeTableDefineServiceLIZ.isEnable()) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService
    public final InterfaceC379100Emv initService() {
        return com.ss.android.ugc.aweme.localize.service.init.LocalizeInitServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService
    public final List<ILocalizeTableDefineService> LIZ() {
        return TableConfigHelper.LIZIZ();
    }
}
