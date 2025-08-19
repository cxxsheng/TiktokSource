package com.ss.android.ugc.aweme.services.external;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public interface IAVDraftService extends IDraftService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void attachXbizFragment(FragmentActivity fragmentActivity);

    void checkDraftEntranceActuallyShow();

    void checkDraftEntranceNeedShow();

    void consumeReShootGuideIfAny(String str);

    Observable<String> copyDrafts(int i);

    File copyLocalMusicToDraftSync(String str, String str2, String str3);

    void debugXBizLocalCheckDialog(Context context, Function1<? super Function1<? super List<String>, Unit>, Unit> function1);

    void deleteDraft(int i, AwemeDraft awemeDraft, String str);

    void deleteImage(String str, String str2, Function1<? super Integer, Unit> function1);

    ExecutorService executor();

    String getCheckDraftEntranceActuallyShowUid();

    String getCheckDraftEntranceNeedShowUid();

    Object getCover(AwemeDraft awemeDraft, Continuation<? super String> continuation);

    String getDBCreationTime();

    String getDBEventAsJSON();

    IDraftDataWatcher getDataWatcher();

    Pair<Integer, Long> getDraftCountAndStorageSize();

    String getDraftLifeCycle();

    String getDraftPublishContent();

    String getReadableDBPath();

    String getUploadDraftInfo();

    PublishCallback getXBizFragmentPublishMonitor();

    boolean isDraftTransQRCode(Activity activity, String str);

    void loadAwemeDraftThumbCover(AwemeDraft awemeDraft, IEffectService.OnVideoCoverCallback onVideoCoverCallback);

    String packFiles(String str, List<? extends Pair<? extends File, String>> list);

    AwemeDraft queryDraft(int i, String str);

    List<AwemeDraft> queryDraftList(boolean z);

    void queryDraftListAsync(boolean z, Function1<? super List<? extends AwemeDraft>, Unit> function1);

    AwemeDraft queryFirstNormalDraft();

    void queryFirstNormalDraftAsync(Function1<? super AwemeDraft, Unit> function1);

    int queryMyDraftListCountForMob();

    int queryMyVisibleDraftCount();

    List<Integer> queryUserDraftCounts(boolean z);

    int queryVisibleDraftCount(boolean z);

    void recoverDraft(String str);

    void restoreFeedbackDraft(String str);

    void saveDraftForLocalFile(String str, Intent intent, IDraftSaveCallback iDraftSaveCallback);

    void setCheckDraftEntranceActuallyShowUid(String str);

    void setCheckDraftEntranceNeedShowUid(String str);

    View tryGetReshootGuideAfterPublish(Activity activity, Object obj, boolean z, String str);

    @Deprecated(message = "已废弃即将下线，勿用")
    boolean updateDraft(DraftSaveFrom draftSaveFrom, AwemeDraft awemeDraft);

    void updateImage(String str, String str2, String str3, String str4, Function1<? super Boolean, Unit> function1);

    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ int queryVisibleDraftCount$default(IAVDraftService iAVDraftService, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                return iAVDraftService.queryVisibleDraftCount(z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryVisibleDraftCount");
        }
    }
}
