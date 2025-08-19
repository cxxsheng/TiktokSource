package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Result;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes24.dex */
public interface ILocalMemoryHelper {
    boolean checkAlbumReady(Context context, Integer num);

    boolean checkAlbumReadyWithoutCheckAuthority(Integer num);

    boolean checkLocalMemoryPermission(Context context);

    void ensureLocalMemoryCanShow(FragmentActivity fragmentActivity, String str, LaunchConfig launchConfig, Function2<? super Boolean, ? super Boolean, Unit> function2);

    String getFinalVersion(String str);

    Boolean getLocalMemoryAuthority();

    Map<String, Integer> getLocalMemoryAuthorityStatus();

    Result getLocalMemoryCover(Context context, LaunchConfig launchConfig, Function1<? super Result.Known, Unit> function1);

    LocalMemoryInfo getLocalMemoryInfo(Context context);

    Result getLocalMemoryInfo(Context context, Function1<? super Result.Known, Unit> function1);

    SharedFlow<Boolean> getMemoriesEntranceStatusChangeEvent();

    Boolean getTargetSceneUserLocalMemoryAuthority(String str);

    LocalMemoryInfo getThemeVideoCover(List<MemoriesThemeVideoServerInfo> list);

    boolean getUserMemoriesEntranceStatus();

    void initialize(Context context);

    boolean isMemoriesEntranceOpen();

    void observeMemoriesEntranceStatusChangeEvent(Function1<? super Boolean, Unit> function1);

    void reportPermissionIfNeeded(boolean z);

    void setFinalVersion(String str, String str2);

    void setLocalMemoryAuthority(boolean z);

    void setMemoriesEntranceStatus(boolean z);

    void setUserLocalMemoryAuthority(boolean z, String str);

    void showFlashbackCloseNotice(Activity activity);

    void showPermissionForbidDialog(Context context, Function0<Unit> function0);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean checkLocalMemoryPermission$default(ILocalMemoryHelper iLocalMemoryHelper, Context context, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    context = null;
                }
                return iLocalMemoryHelper.checkLocalMemoryPermission(context);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkLocalMemoryPermission");
        }

        public static /* synthetic */ void setUserLocalMemoryAuthority$default(ILocalMemoryHelper iLocalMemoryHelper, boolean z, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                iLocalMemoryHelper.setUserLocalMemoryAuthority(z, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUserLocalMemoryAuthority");
        }
    }
}
