package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes24.dex */
public interface IMemoriesDataService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void addMemoryTypes(List<? extends MemoryType> list);

    void clearScene(String str);

    void fetchMemories(int i, IMemoryLoadCallback iMemoryLoadCallback);

    void fetchMemories(int i, WeakReference<IMemoryLoadCallback> weakReference);

    Observable<String> getAnnualActivitySchema(String str);

    Integer getAnnualMemoryType(String str);

    Object getCacheTemplateStruct(String str);

    MemoriesSource getPublishSource(boolean z);

    boolean hasMore();

    boolean isMemoryTypeAdded(MemoryType memoryType);

    void loadMoreMemories(int i, IMemoryLoadCallback iMemoryLoadCallback);

    void loadMoreMemories(int i, WeakReference<IMemoryLoadCallback> weakReference);

    void preloadGenericTemplate();

    void preloadRemoteVideo(String str);

    void prepareScene(Activity activity, LaunchConfig launchConfig);

    void removeMemoryTypes(List<? extends MemoryType> list);

    Long totalCountOf(MemoryType memoryType);

    public static final class DefaultImpls {
        public static /* synthetic */ void fetchMemories$default(IMemoriesDataService iMemoriesDataService, int i, IMemoryLoadCallback iMemoryLoadCallback, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 20;
                }
                if ((i2 & 2) != 0) {
                    iMemoryLoadCallback = null;
                }
                iMemoriesDataService.fetchMemories(i, iMemoryLoadCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMemories");
        }

        public static /* synthetic */ void loadMoreMemories$default(IMemoriesDataService iMemoriesDataService, int i, IMemoryLoadCallback iMemoryLoadCallback, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 20;
                }
                if ((i2 & 2) != 0) {
                    iMemoryLoadCallback = null;
                }
                iMemoriesDataService.loadMoreMemories(i, iMemoryLoadCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreMemories");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void fetchMemories$default(IMemoriesDataService iMemoriesDataService, int i, WeakReference weakReference, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 20;
                }
                if ((i2 & 2) != 0) {
                    weakReference = null;
                }
                iMemoriesDataService.fetchMemories(i, (WeakReference<IMemoryLoadCallback>) weakReference);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMemories");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void loadMoreMemories$default(IMemoriesDataService iMemoriesDataService, int i, WeakReference weakReference, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 20;
                }
                if ((i2 & 2) != 0) {
                    weakReference = null;
                }
                iMemoriesDataService.loadMoreMemories(i, (WeakReference<IMemoryLoadCallback>) weakReference);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreMemories");
        }
    }
}
