package com.minigame.merge.miniapp.userrecord;

import X.C0JN1;
import X.C472780IZd;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserRecordContextService extends AbsUserRecordContextService {
    public static final C0JN1 Companion = new Object() { // from class: X.0JN1
    };
    public boolean a;
    public boolean hasUpdateRecentlyUsedRecord;
    public int updateRecentlyUsedRecordTaskId;

    @Override // com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService
    public boolean hasUpdateRecentlyUsedRecord() {
        return this.hasUpdateRecentlyUsedRecord;
    }

    @Override // com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService
    public void launchFromDirectPlay() {
        LIZ(true);
    }

    @Override // com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService
    public void onFp() {
        BdpLogger.d("UsedRecordContextService", "onColdLaunchFinish");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("micro_game_sidebar_filter_config");
        if (jSONObjectLIZIZ == null || jSONObjectLIZIZ.optInt("launch_duration", -1) == -1) {
            LIZ(false);
        }
    }

    @Override // com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService
    public void onColdLaunchStart() {
        BdpLogger.d("UsedRecordContextService", "onColdLaunchStart");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("micro_game_sidebar_filter_config");
        int iOptInt = -1;
        if (jSONObjectLIZIZ != null) {
            iOptInt = jSONObjectLIZIZ.optInt("launch_duration", -1);
        }
        Integer numValueOf = Integer.valueOf(iOptInt);
        if (numValueOf.intValue() >= 0) {
            int iIntValue = numValueOf.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recently used record time: ");
            sb.append(iIntValue);
            BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb));
            if (iIntValue == 0) {
                LIZ(false);
                return;
            }
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayed(iIntValue, TimeUnit.SECONDS);
            builder.onCPU();
            builder.runnable(new ALambdaS842S0100000_11(this, 472));
            this.updateRecentlyUsedRecordTaskId = builder.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRecordContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.updateRecentlyUsedRecordTaskId = -1;
    }

    public final void LIZ(boolean z) {
        if (!z && ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            return;
        }
        BdpLogger.d("UsedRecordContextService", "updateRecentlyUsedRecordInner");
        BdpPool.postIOQuickly(new ALambdaS187S1100000_11(this, "https://aweme.snssdk.com/aweme/v1/microapp/record/update/", 14));
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStop, updateRecentlyUsedRecordTaskId: ");
            sb.append(this.updateRecentlyUsedRecordTaskId);
            BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb));
            int i = this.updateRecentlyUsedRecordTaskId;
            if (i != -1) {
                BdpPool.cancelTask(i);
                this.updateRecentlyUsedRecordTaskId = -1;
                this.hasUpdateRecentlyUsedRecord = false;
                return;
            }
            return;
        }
        if (event != Lifecycle.Event.ON_RESUME) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onResume, hasResumeBefore: ");
        sb2.append(this.a);
        BdpLogger.d("UsedRecordContextService", StringBuilderCache.release(sb2));
        if (this.a) {
            LIZ(false);
        }
        this.a = true;
    }

    @Override // com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService
    public void uploadUsingInfo(long j, long j2, int i) {
        String string = Uri.parse("https://api.amemv.com/aweme/v2/microapp/revisit_guidance/upload_using_info/").buildUpon().appendQueryParameter(Constants.APP_ID, getAppContext().getAppInfo().getAppId()).appendQueryParameter("timestamp", String.valueOf(j / 1000)).appendQueryParameter("use_duration", String.valueOf(j2)).appendQueryParameter("show_ad_times", String.valueOf(i)).appendQueryParameter("type", "2").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(\"https://api.amemv…      .build().toString()");
        BdpPool.postIOQuickly(new ALambdaS187S1100000_11(this, string, 15));
    }
}
