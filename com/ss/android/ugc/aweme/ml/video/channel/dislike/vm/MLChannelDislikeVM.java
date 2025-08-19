package com.ss.android.ugc.aweme.ml.video.channel.dislike.vm;

import X.C0YXC;
import X.C1686390tsQ;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes42.dex */
public final class MLChannelDislikeVM extends ViewModel {
    public final NextLiveData<Pair<Boolean, String>> a = new NextLiveData<>();
    public final HashMap<String, FeedDislikeParam> b = new HashMap<>();

    public final void Zk1(Context context, String str) {
        Context applicationContext;
        if (str != null) {
            FeedDislikeParam feedDislikeParam = this.b.get(str);
            if (feedDislikeParam != null) {
                Aweme aweme = feedDislikeParam.LIZ;
                String dislikeType = feedDislikeParam.LIZIZ.getLabel();
                Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("enter_method", "outer_long_press");
                eventMapBuilderNewBuilder.appendParam("dislike_type", dislikeType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobDislikeCanel", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MLChannelDislikeVM$dislikeCancel$1$1$1(feedDislikeParam, null), 3, null);
            }
            if (context == null) {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            } else {
                applicationContext = context;
            }
            if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f11134a).show();
                return;
            }
            if (this.b.keySet().contains(str)) {
                this.b.remove(str);
            }
            this.a.setValue(new Pair<>(Boolean.FALSE, str));
        }
    }

    public final void Yk1(Context context, FeedDislikeParam param, Function2<? super Aweme, ? super String, Unit> function2) {
        Boolean value;
        String str;
        Context applicationContext;
        String str2;
        ChanFeedVideoStruct chanFeedVideoStruct;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(param, "param");
        C1686390tsQ c1686390tsQLIZ = C0YXC.LIZ(context);
        if (c1686390tsQLIZ != null && (qArchLiveData = c1686390tsQLIZ.d) != null) {
            value = qArchLiveData.getValue();
        } else {
            value = null;
        }
        Aweme aweme = param.LIZ;
        String dislikeType = param.LIZIZ.getLabel();
        Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_method", "outer_long_press");
        eventMapBuilderNewBuilder.appendParam("dislike_type", dislikeType);
        if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
            str = chanFeedVideoStruct.yummeBoostId;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("boost_task_id", str);
        }
        if (value != null) {
            if (value.booleanValue()) {
                str2 = "auto_switch_to_page";
            } else {
                str2 = "switch_to_page";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobDislike", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Boolean;)V", ProfileManager.VERSION);
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11134a).show();
            return;
        }
        String aid = param.LIZ.getAid();
        if (aid != null) {
            this.a.setValue(new Pair<>(Boolean.TRUE, aid));
            if (!this.b.keySet().contains(aid)) {
                this.b.put(aid, param);
            }
        }
        if (function2 != null) {
            function2.invoke(param.LIZ, param.LIZLLL);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MLChannelDislikeVM$dislike$2(param, null), 3, null);
    }
}
