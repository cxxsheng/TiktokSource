package com.ss.android.ugc.aweme.userservice.jedi.repository;

import X.C19339210eZ;
import X.C19340110ei;
import X.C19340310ek;
import X.C19340410el;
import X.C19340510em;
import X.C19341610ex;
import X.C19342210f3;
import X.C19342310f4;
import X.C19343610fH;
import X.C556160Lkp;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.services.apm.api.IApmAgent;
import com.google.gson.Gson;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.CommitRemarkNameResponse;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.CommonBlockApi;
import com.ss.android.ugc.aweme.userservice.CommonFollowApi;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel;
import com.ss.android.ugc.aweme.userservice.bean.FollowDetailInfo;
import com.ss.android.ugc.aweme.userservice.jedi.model.JediFollowApi;
import com.ss.android.ugc.aweme.userservice.jedi.model.JediRemarkApi;
import com.ss.android.ugc.aweme.userservice.settings.FollowFromFieldAssignEnabledSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS34S2000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class UserRepository extends Repository {
    public final C19340110ei a;
    public final C19340410el b;
    public final ReplaySubject<Pair<C19341610ex, FollowStatus>> c;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10ei] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.10el] */
    public UserRepository() {
        new AbstractFetcher<String, Integer, C19341610ex, FollowStatus>() { // from class: X.10ew
            public final JediFollowApi LIZ;

            {
                JediFollowApi.LIZ.getClass();
                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(JediFollowApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                this.LIZ = (JediFollowApi) objCreate;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object obj) {
                C19341610ex req = (C19341610ex) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                return req.LIZ;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<FollowStatus> requestActual(C19341610ex c19341610ex) {
                C19341610ex req = c19341610ex;
                Intrinsics.checkNotNullParameter(req, "req");
                int i = req.LJ;
                if (i == -1) {
                    Observable<FollowStatus> observableSubscribeOn = this.LIZ.follow(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, null, req.LJFF, null).subscribeOn(Schedulers.io());
                    Intrinsics.checkNotNull(observableSubscribeOn);
                    return observableSubscribeOn;
                }
                Observable<FollowStatus> observableSubscribeOn2 = this.LIZ.follow(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, Integer.valueOf(i), req.LJFF, Integer.valueOf(req.LJI)).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNull(observableSubscribeOn2);
                return observableSubscribeOn2;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                FollowStatus resp = (FollowStatus) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp.status_code == 0) {
                    return Integer.valueOf(resp.getFollowStatus());
                }
                return null;
            }
        };
        this.a = new AbstractFetcher<String, Integer, C19340510em, RemoveFollowerModel>() { // from class: X.10ei
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object obj) {
                C19340510em req = (C19340510em) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                return req.LIZ;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<RemoveFollowerModel> requestActual(C19340510em c19340510em) {
                C19340510em req = c19340510em;
                Intrinsics.checkNotNullParameter(req, "req");
                Observable<RemoveFollowerModel> observableRemove = CommonFollowApi.LIZ.remove(req.LIZ, req.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(observableRemove, "removeFollower(...)");
                return observableRemove;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                BaseResponse resp = (BaseResponse) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return Integer.valueOf(resp.status_code);
            }
        };
        this.b = new AbstractFetcher<String, String, C19340310ek, CommitRemarkNameResponse>() { // from class: X.10el
            public final JediRemarkApi LIZ;

            {
                JediRemarkApi.LIZ.getClass();
                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(JediRemarkApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                this.LIZ = (JediRemarkApi) objCreate;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object obj) {
                C19340310ek req = (C19340310ek) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                return req.LIZIZ;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<CommitRemarkNameResponse> requestActual(C19340310ek c19340310ek) throws JSONException {
                IApmAgent iApmAgent;
                C19340310ek req = c19340310ek;
                Intrinsics.checkNotNullParameter(req, "req");
                if (RelationService.INSTANCE.remarkNameService().LIZJ() && (iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class)) != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(stackTraceElement.getClassName());
                        sb.append('.');
                        sb.append(stackTraceElement.getMethodName());
                        sb.append('(');
                        sb.append(stackTraceElement.getLineNumber());
                        sb.append(')');
                        jSONArray.put(StringBuilderCache.release(sb));
                    }
                    jSONObject.put("thread_stacks", jSONArray);
                    iApmAgent.monitorEvent("remark_name_reverse_monitor", null, null, jSONObject);
                }
                return this.LIZ.commitRemarkName(req.LIZ, req.LIZIZ, req.LIZJ, req.LJFF, req.LJ);
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                CommitRemarkNameResponse resp = (CommitRemarkNameResponse) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp.statusCode == 0) {
                    return resp.remarkName;
                }
                return null;
            }
        };
        ReplaySubject<Pair<C19341610ex, FollowStatus>> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.c = replaySubjectCreate;
    }

    public final BlockUserResponse LJJ(C19339210eZ blockUserRequestModel) {
        Intrinsics.checkNotNullParameter(blockUserRequestModel, "blockUserRequestModel");
        BlockUserResponse blockUserResponseLIZ = CommonBlockApi.LIZ(blockUserRequestModel);
        final ALambdaS312S0300000_38 aLambdaS312S0300000_38 = new ALambdaS312S0300000_38(blockUserRequestModel, this, blockUserResponseLIZ, 21);
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            aLambdaS312S0300000_38.invoke();
        } else {
            Worker.postMain(new Runnable(aLambdaS312S0300000_38) { // from class: X.10en
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS312S0300000_38, "function");
                    this.a = aLambdaS312S0300000_38;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        Intrinsics.checkNotNull(blockUserResponseLIZ);
        return blockUserResponseLIZ;
    }

    public final Observable<CommitRemarkNameResponse> LJJIFFI(C19340310ek remarkNameRequestModel) {
        Intrinsics.checkNotNullParameter(remarkNameRequestModel, "remarkNameRequestModel");
        Observable<CommitRemarkNameResponse> observableDoAfterNext = request(remarkNameRequestModel).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 961), 149)).doAfterNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(remarkNameRequestModel, 962), 149));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        return observableDoAfterNext;
    }

    public static Observable LJJIII(String uid, String secUserId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Observable<RemoveFollowerModel> observableDoAfterNext = CommonFollowApi.LIZIZ.removeHtsFollower(uid, secUserId).observeOn(AndroidSchedulers.mainThread()).doAfterNext(new AConsumerS125S0100000_38((Function1) new ALambdaS34S2000000_38(uid, secUserId, 1), 149));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        return observableDoAfterNext;
    }

    public final Observable<RemoveFollowerModel> LJJII(String uid, String secUserId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Observable<RemoveFollowerModel> observableDoAfterNext = request(new C19340510em(uid, secUserId)).observeOn(AndroidSchedulers.mainThread()).doAfterNext(new AConsumerS125S0100000_38((Function1) new ALambdaS34S2000000_38(uid, secUserId, 0), 149));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        return observableDoAfterNext;
    }

    public final FollowStatus LJJI(String id, String secUserId, int i, int i2, int i3, String str, int i4, String str2, String str3, int i5, int i6, FollowDetailInfo followDetailInfo, int i7, int i8, boolean z, String str4) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        CommonFollowApi.FollowService followService = CommonFollowApi.LIZ;
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(secUserId)) {
            map.put("user_id", id);
        }
        if (!TextUtils.isEmpty(secUserId)) {
            map.put("sec_user_id", secUserId);
        }
        map.put("type", String.valueOf(i));
        map.put("channel_id", String.valueOf(i3));
        map.put("city", str2);
        if (followDetailInfo != null) {
            map.put("detail_type", String.valueOf(followDetailInfo.getDetailInfoType()));
            map.put("detail_uid", followDetailInfo.getDetailUid());
        }
        if (i2 != -1) {
            map.put("from", String.valueOf(i2));
            map.put("from_pre", String.valueOf(i4));
            map.put("from_action", String.valueOf(i7));
        }
        if (i8 > 0) {
            map.put("is_inserted", String.valueOf(i8));
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("item_id", str);
        }
        if (!TextUtils.isEmpty(str3)) {
            Gson gson = new Gson();
            HashMap map2 = new HashMap();
            map2.put("activity_id", str3);
            map.put("activity_info", GsonProtectorUtils.toJson(gson, map2));
        }
        if (i == 1) {
            map.put("need_mark_friend", String.valueOf(i5));
        }
        if (i6 > 0) {
            map.put("from_type", String.valueOf(i6));
        }
        map.put("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
        if (!TextUtils.isEmpty(str4)) {
            map.put(MiPushMessage.KEY_EXTRA, str4);
        }
        if (z) {
            map.put("hide_rec_button", ProfileManager.VERSION);
        }
        String lastDeeplinkSchema = DeepLinkServiceImpl.LIZ().getLastDeeplinkSchema();
        if (lastDeeplinkSchema != null) {
            if (lastDeeplinkSchema.length() > 100) {
                lastDeeplinkSchema = lastDeeplinkSchema.substring(0, 100);
            }
            map.put("launch_url", lastDeeplinkSchema);
        }
        final FollowStatus followStatus = CommonFollowApi.LIZ.follow(map).get();
        followStatus.setSecUserId(secUserId);
        followStatus.setUserId(id);
        followStatus.setFollowFromAction(i7);
        if (((Boolean) FollowFromFieldAssignEnabledSettings.LIZ.getValue()).booleanValue()) {
            followStatus.setFollowFrom(i2);
        }
        this.c.onNext(new Pair<>(new C19341610ex(i, i3, i2, i4, id, secUserId, str, i7, i8), followStatus));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJJJ();
        C19342310f4 c19342310f4LIZ = BasicUserService.LIZ.LIZ(id);
        if (c19342310f4LIZ != null) {
            C19342210f3<Integer> c19342210f3 = c19342310f4LIZ.LJIIIIZZ;
            if (c19342210f3.LIZIZ) {
                Integer value = c19342210f3.LIZ;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                followStatus.setLastFollowStatus(value.intValue());
            }
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            Intrinsics.checkNotNull(followStatus);
            iUserService.LJJII(followStatus);
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0fHJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IUserService iUserService2 = C556160Lkp.LIZ;
                    FollowStatus followStatus2 = followStatus;
                    Intrinsics.checkNotNull(followStatus2);
                    iUserService2.LJJII(followStatus2);
                }
            });
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from", i2);
        eventMapBuilderNewBuilder.appendParam("from_pre", i4);
        eventMapBuilderNewBuilder.appendParam("from_action", i7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_source", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.userservice.jedi.repository.UserRepository", "com.ss.android.ugc.aweme.userservice.jedi.repository.UserRepository", "followSync", "(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IILcom/ss/android/ugc/aweme/userservice/bean/FollowDetailInfo;IIZLjava/lang/String;)Lcom/ss/android/ugc/aweme/profile/model/FollowStatus;", "0");
        Intrinsics.checkNotNull(followStatus);
        return followStatus;
    }
}
