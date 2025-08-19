package com.ss.android.ugc.aweme.launcher.config.impl;

import X.AbstractC537810KwK;
import X.C1289480jYF;
import X.C1482405kR;
import X.InterfaceC2221041Bpb;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2page.api.IC2StoreService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2StoreServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IStorageManagerConfigService;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StorageManagerConfigServiceImpl implements IStorageManagerConfigService {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static StorageManagerConfigServiceImpl LIZ() {
        return new StorageManagerConfigServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerConfigService
    public final void registerStorage() {
        IC2StoreService iC2StoreServiceLIZIZ;
        List<InterfaceC2221041Bpb> listLIZ;
        List<InterfaceC2221041Bpb> aVStorageList;
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (aVStorageList = orNull.initService().getAVStorageList()) != null) {
            Iterator<T> it = aVStorageList.iterator();
            while (it.hasNext()) {
                C1289480jYF.LJ((InterfaceC2221041Bpb) it.next());
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC537810KwK() { // from class: X.0Ktr
            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                File fileLJIIJ = FileHelper.LJIIJ();
                Intrinsics.checkNotNullExpressionValue(fileLJIIJ, "getExternalPictureCacheDir(...)");
                return fileLJIIJ;
            }
        }, new AbstractC537810KwK() { // from class: X.0HM5
            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                sb.append("/aweme_monitor");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        }, new AbstractC537810KwK() { // from class: X.0Kts
            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                File imCachePath = IMProxy.get().getMiscService().getImCachePath();
                Intrinsics.checkNotNull(imCachePath);
                return imCachePath;
            }
        });
        for (final String str : IDocumentProxyService.Companion.get().LIZ()) {
            if (str.length() > 0) {
                listMutableListOf.add(new AbstractC537810KwK(str) { // from class: X.0HM6
                    public final String LIZ;

                    @Override // X.InterfaceC2221041Bpb
                    public final File LIZIZ() {
                        return new File(this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "absolutePath");
                        this.LIZ = str;
                    }
                });
            }
        }
        IChatStorageService.LIZ.getClass();
        if (C1482405kR.LIZ().LIZLLL()) {
            listMutableListOf.add(new InterfaceC2221041Bpb() { // from class: X.0Ktq
                @Override // X.InterfaceC2221041Bpb
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2221041Bpb
                public final String getModule() {
                    return "IM_CHAT_HISTORY";
                }

                @Override // X.InterfaceC2221041Bpb
                public final File LIZIZ() {
                    return new File("");
                }

                @Override // X.InterfaceC2221041Bpb
                public final long LIZ() {
                    IChatStorageService.LIZ.getClass();
                    return C1482405kR.LIZ().LIZ();
                }
            });
        }
        Iterator it2 = listMutableListOf.iterator();
        while (it2.hasNext()) {
            C1289480jYF.LJ((InterfaceC2221041Bpb) it2.next());
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2StoreService.class, false);
        if (serviceFromMap != null) {
            iC2StoreServiceLIZIZ = (IC2StoreService) serviceFromMap;
        } else {
            iC2StoreServiceLIZIZ = C2StoreServiceImpl.LIZIZ();
        }
        if (iC2StoreServiceLIZIZ != null && (listLIZ = iC2StoreServiceLIZIZ.LIZ()) != null) {
            Iterator<T> it3 = listLIZ.iterator();
            while (it3.hasNext()) {
                C1289480jYF.LJ((InterfaceC2221041Bpb) it3.next());
            }
        }
    }
}
