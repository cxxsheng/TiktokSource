package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import X.AbstractC2274651Dts;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public interface IMemoriesService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    UIGroupLogicComponent<InfiniBusinessRootApi> createRootComponent(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer);

    IMemoriesDataService dataService();

    String getCloudAlbumVersion();

    String getMemoryVersion(Integer num);

    String getPastMemoryPromoteUrl();

    boolean hasEnterToday();

    void hideTopOnLineMemory(String str);

    boolean isTopOnLineMemoryHidden(String str);

    IMemoriesLaunchService launchService();

    ILocalMemoryHelper localMemoryHelper();

    IMemoriesMobService mobService();

    void pastMemoryShowRecord(int i, int i2, long j, String str);

    IMemoriesPrivateService privateService();

    IMemoriesPublishService publishService();

    IMemoriesRepoService repoService();

    void reportPastMemoryAlbums(List<String> list, int i, Function0<Unit> function0, Function1<? super Throwable, Unit> function1);

    IMemoriesThemeVideoService themeVideoService();

    boolean topOnLineShowShareMemoryEnabled();

    public static final class DefaultImpls {
        public static /* synthetic */ String getMemoryVersion$default(IMemoriesService iMemoriesService, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iMemoriesService.getMemoryVersion(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMemoryVersion");
        }

        public static /* synthetic */ void pastMemoryShowRecord$default(IMemoriesService iMemoriesService, int i, int i2, long j, String str, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 8) != 0) {
                    str = null;
                }
                iMemoriesService.pastMemoryShowRecord(i, i2, j, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pastMemoryShowRecord");
        }
    }
}
