package com.ss.android.ugc.aweme.c2page.impl.viewmodel;

import X.C1671410tUG;
import X.C1BBI;
import X.C1BBR;
import X.C1BBS;
import X.C1BC6;
import X.C1BCK;
import X.C554140LhZ;
import X.InterfaceC2201071AyU;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes42.dex */
public final class DislikeVM extends ViewModel {
    public final NextLiveData<Pair<Boolean, String>> a = new NextLiveData<>();
    public final NextLiveData<Pair<Boolean, String>> b = new NextLiveData<>();
    public final HashMap<String, FeedDislikeParam> c = new HashMap<>();

    public final void Yk1(C2RecommendHolder ctx, C1BC6 c2diggParams) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(c2diggParams, "c2diggParams");
        DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DislikeVM$diggAction$1(c2diggParams, ctx, null), 3, null);
    }

    public final void Zk1(C1BBI ctx, C1BC6 c2diggParams) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(c2diggParams, "c2diggParams");
        DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DislikeVM$diggAction$2(c2diggParams, ctx, null), 3, null);
    }

    public final void al1(Context context, FeedDislikeParam param) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(param, "param");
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
            if (!this.c.keySet().contains(aid)) {
                this.c.put(aid, param);
            }
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            String str = param.LJII;
            c2VariableStore.getClass();
            C2VariableStore.LJIILJJIL(str).add((FixSizeExpirationLinkedList) new C554140LhZ(aid, C1671410tUG.LJFF(param.LIZ)));
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DislikeVM$dislike$2(param, null), 3, null);
    }

    public final void bl1(Context context, C2RecommendHolder vhContext, String str) {
        Context applicationContext;
        String str2;
        C2MobEventName c2MobEventName;
        String str3;
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        if (str != null) {
            FeedDislikeParam feedDislikeParam = this.c.get(str);
            if (feedDislikeParam != null) {
                if (feedDislikeParam.LJ) {
                    InterfaceC2201071AyU interfaceC2201071AyU = feedDislikeParam.LIZIZ;
                    if (interfaceC2201071AyU != FeedDislikeParam.DislikeType.DISLIKE_ITEM && interfaceC2201071AyU != FeedDislikeParam.DislikeType.DISLIKE_AUTHOR) {
                        if (interfaceC2201071AyU == FeedDislikeParam.FeedbackType.AD || interfaceC2201071AyU == FeedDislikeParam.FeedbackType.SEX || interfaceC2201071AyU == FeedDislikeParam.FeedbackType.SIMILAR || interfaceC2201071AyU == FeedDislikeParam.FeedbackType.UNCOMFORTABLE) {
                            c2MobEventName = C2MobEventName.LIVE_SDK_COMPLAIN_CANCEL;
                            str3 = "livesdk_complain_cancel";
                        }
                    } else {
                        c2MobEventName = C2MobEventName.LIVE_SDK_DISLIKE_CANCEL;
                        str3 = "livesdk_dislike_cancel";
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, C1BCK.LJFF(feedDislikeParam.LIZ, interfaceC2201071AyU, feedDislikeParam.LIZJ, null, 24).builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCancelDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    C1BCK.LIZ(eventMapBuilderNewBuilder, vhContext);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "double_cover");
                    eventMapBuilderNewBuilder.appendParam("room_id", feedDislikeParam.LJFF);
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", feedDislikeParam.LJII);
                    C1BBS.LIZIZ(eventMapBuilderNewBuilder, vhContext.i);
                    C1BCK.LIZJ(eventMapBuilderNewBuilder, vhContext);
                    eventMapBuilderNewBuilder.appendParam(vhContext.i.LIZ().LIZ(c2MobEventName, null));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCancelDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                } else {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
                    C1BCK.LIZ(eventMapBuilderNewBuilder2, vhContext);
                    eventMapBuilderNewBuilder2.appendParam("dislike_type", feedDislikeParam.LIZIZ.getLabel());
                    eventMapBuilderNewBuilder2.appendParam("enter_method", feedDislikeParam.LJI);
                    eventMapBuilderNewBuilder2.appendParam("is_outer", 1);
                    C1BBS.LIZIZ(eventMapBuilderNewBuilder2, vhContext.i);
                    C1BCK.LIZJ(eventMapBuilderNewBuilder2, vhContext);
                    eventMapBuilderNewBuilder2.appendParam(vhContext.i.LIZ().LIZ(C2MobEventName.DISLIKE_CANCEL, null));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCancelDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                }
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DislikeVM$dislikeCancel$1$1$1(feedDislikeParam, null), 3, null);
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
            if (this.c.keySet().contains(str)) {
                this.c.remove(str);
            }
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            if (feedDislikeParam == null || (str2 = feedDislikeParam.LJII) == null) {
                str2 = "";
            }
            c2VariableStore.getClass();
            C2VariableStore.LJIILJJIL(str2).removeById(str);
            this.a.setValue(new Pair<>(Boolean.FALSE, str));
        }
    }

    public final void cl1(Context context, C1BBI cardMobInfo, String str) {
        Context applicationContext;
        String str2;
        C2MobEventName c2MobEventName;
        String str3;
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        if (str != null) {
            FeedDislikeParam feedDislikeParam = this.c.get(str);
            if (feedDislikeParam != null) {
                if (feedDislikeParam.LJ) {
                    String key = feedDislikeParam.LIZIZ.getKey();
                    if (Intrinsics.areEqual(key, "button_type")) {
                        c2MobEventName = C2MobEventName.LIVE_SDK_DISLIKE_CANCEL;
                        str3 = "livesdk_dislike_cancel";
                    } else if (Intrinsics.areEqual(key, "feedback_type")) {
                        c2MobEventName = C2MobEventName.LIVE_SDK_COMPLAIN_CANCEL;
                        str3 = "livesdk_complain_cancel";
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, C1BCK.LJFF(feedDislikeParam.LIZ, feedDislikeParam.LIZIZ, feedDislikeParam.LIZJ, cardMobInfo, 16).builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobCancelDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    C1BBR.LIZ(eventMapBuilderNewBuilder, cardMobInfo);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "double_cover");
                    eventMapBuilderNewBuilder.appendParam("room_id", feedDislikeParam.LJFF);
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", feedDislikeParam.LJII);
                    C1BBR.LIZJ(eventMapBuilderNewBuilder, cardMobInfo);
                    eventMapBuilderNewBuilder.appendParam(cardMobInfo.LJI.LIZ().LIZ(c2MobEventName, null));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobCancelDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                } else {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
                    C1BBR.LIZ(eventMapBuilderNewBuilder2, cardMobInfo);
                    eventMapBuilderNewBuilder2.appendParam("dislike_type", feedDislikeParam.LIZIZ.getLabel());
                    eventMapBuilderNewBuilder2.appendParam("enter_method", feedDislikeParam.LJI);
                    eventMapBuilderNewBuilder2.appendParam("is_outer", 1);
                    C1BBR.LIZJ(eventMapBuilderNewBuilder2, cardMobInfo);
                    eventMapBuilderNewBuilder2.appendParam(cardMobInfo.LJI.LIZ().LIZ(C2MobEventName.DISLIKE_CANCEL, null));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_cancel", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobCancelDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                }
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DislikeVM$dislikeCancel$2$1$1(feedDislikeParam, null), 3, null);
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
            if (this.c.keySet().contains(str)) {
                this.c.remove(str);
            }
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            if (feedDislikeParam == null || (str2 = feedDislikeParam.LJII) == null) {
                str2 = "";
            }
            c2VariableStore.getClass();
            C2VariableStore.LJIILJJIL(str2).removeById(str);
            this.a.setValue(new Pair<>(Boolean.FALSE, str));
        }
    }
}
