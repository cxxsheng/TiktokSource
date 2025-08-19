package com.ss.android.ugc.aweme.draft;

import X.C2268221DjV;
import Y.AConsumerS97S0100000_9;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes2.dex */
public final class PublishDraftManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(198));
    public static final Map<String, Disposable> LIZIZ = new LinkedHashMap();

    public static Keva LIZLLL() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @JvmStatic
    public static final void LIZ(String str) {
        if (str == null) {
            return;
        }
        LIZLLL().erase(str);
        Disposable disposableRemove = LIZIZ.remove(str);
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
    }

    @JvmStatic
    public static final void LIZJ(Object obj, String str, String source) {
        long intValue;
        Intrinsics.checkNotNullParameter(source, "source");
        if (str == null) {
            return;
        }
        LIZLLL().storeLong(str, System.currentTimeMillis());
        if (obj != null && (obj instanceof VideoPublishEditModel) && Intrinsics.areEqual(((BaseShortVideoContext) obj).getEditReportModel().getEnterMethod(), "storage_clean_page")) {
            intValue = 0;
        } else {
            intValue = SettingsManager.getInstance().getIntValue("deleted_aweme_max_edit_minutes", 30);
        }
        LIZIZ.put(str, Observable.timer(intValue, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS33S2100000_9(str, obj, source, 3), 14), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(112), 14)));
    }

    @JvmStatic
    public static final void LIZIZ(Object obj, String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (str == null) {
            if (obj instanceof VideoPublishEditModel) {
                str = ((BaseShortVideoContext) obj).getEditContextModel().getCreationId();
            } else {
                str = null;
            }
        }
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishOpt  VideoFramesUploadService deleteDraft=");
        sb.append(str);
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        if (awemeDraftQueryDraft != null) {
            if (awemeDraftQueryDraft.LJLJLLL() != 41) {
                CreativeMonitorExperiment.LJII("draft_delete_visible_published_draft", new ALambdaS893S0100000_9(awemeDraftQueryDraft, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                return;
            } else {
                ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).draftService().deleteDraft(1, awemeDraftQueryDraft, source);
                return;
            }
        }
        if (obj instanceof VideoPublishEditModel) {
            C2268221DjV.LIZ().LJLL().LIZLLL().LIZJ((VideoPublishEditModel) obj, source);
            return;
        }
        Throwable th = new Throwable();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, "draftKey and editModel is null");
    }
}
