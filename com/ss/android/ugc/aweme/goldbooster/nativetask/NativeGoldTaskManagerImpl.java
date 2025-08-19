package com.ss.android.ugc.aweme.goldbooster.nativetask;

import X.C1GPY;
import X.C21631119eM;
import X.C21631219eN;
import X.C779860Ubl;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NativeGoldTaskManagerImpl implements INativeGoldTaskManager {
    public static final C21631119eM Companion = new Object() { // from class: X.19eM
    };
    public final HashMap<String, String> taskDoingMap = new HashMap<>();
    public final HashMap<String, Integer> showedAids = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public void otherBusinessShareTaskStart(Aweme aweme) {
        C21631219eN.LIZIZ.otherBusinessShareTaskStart(aweme);
    }

    public boolean pageEnable(String str) {
        return Intrinsics.areEqual("homepage_hot", str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public String getTaskDoing(String str) {
        if (str == null) {
            return null;
        }
        return this.taskDoingMap.get(str);
    }

    public void clearTask(String str) {
        if (str != null && this.taskDoingMap.containsKey(str)) {
            this.taskDoingMap.remove(str);
        }
    }

    public void aidBind(final String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        C1GPY.LIZIZ.aidBind(str);
        int size = this.showedAids.size();
        if (!this.showedAids.containsKey(str)) {
            this.showedAids.put(str, Integer.valueOf(size + 1));
            Task.callInBackground(new Callable() { // from class: X.19eL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C21631219eN.LIZIZ.newAidBind(str);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public void parseCommandSchema(Schema schema) {
        if (schema == null) {
            return;
        }
        try {
            C21631219eN.LIZIZ.commandParse(schema.getShareScene(), schema.getExtra());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.nat30.nat31", "pacom5sc", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("NativeGoldTaskManagerImpl", "parseCommondSchema e:" + th);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public void feedProgressAsyncChange(Aweme aweme, Float f) {
        if (aweme != null && f != null) {
            C21631219eN.LIZIZ.feedProgressAsyncChange(aweme, f.floatValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public void awemeShareTaskBundleMark(Bundle sharePackageExtras, Bundle extras) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("dylite_share_aid_bundle_mark");
        if (string != null) {
            sharePackageExtras.putString("dylite_share_aid_bundle_mark", string);
        }
        String string2 = extras.getString("dylite_share_form_event_type");
        if (string2 != null) {
            sharePackageExtras.putString("dylite_share_form_event_type", string2);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public void setTaskDoing(String aid, String taskKey) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        String str = this.taskDoingMap.get(aid);
        if (str != null && DefaultPathUtils.INSTANCE.isNotNullOrEmpty(str)) {
            this.taskDoingMap.put(aid, taskKey);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTaskDoing aid:");
        sb.append(aid);
        sb.append(" origin:");
        sb.append(this.taskDoingMap.get(aid));
        sb.append(" to taskKey:");
        sb.append(taskKey);
        C779860Ubl.LIZJ("NativeGoldTaskManagerImpl", StringBuilderCache.release(sb));
        this.taskDoingMap.put(aid, taskKey);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public void awemeShareTaskBundleMark(Aweme aweme, Bundle extras, String str) {
        String aid;
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            extras.putString("dylite_share_aid_bundle_mark", aid);
        }
        if (!TextUtils.isEmpty(str)) {
            extras.putString("dylite_share_form_event_type", str);
        }
    }
}
