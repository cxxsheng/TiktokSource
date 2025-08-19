package com.ss.android.ugc.aweme.challenge.ui;

import X.AbstractC1023460cdB;
import X.AbstractC1331620keD;
import X.C01B2;
import X.C08SJ;
import X.C1330020kbd;
import X.C1330790kcs;
import X.C1330860kcz;
import X.C1331450kdw;
import X.C1331750keQ;
import X.C213400lF;
import X.C414130G5o;
import X.C562600LvD;
import X.C883730Yeu;
import X.InterfaceC1477705jg;
import X.InterfaceC926670a74;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailFirstFetchSuccessEvent;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ChallengeDetailDouyinAwemeListProvider extends DetailAwemeListFragment.MultiTypeDetailAwemeListProvider {
    public static final C1330860kcz Companion = new Object() { // from class: X.0kcz
    };
    public boolean challengeIsNearby;
    public String challengeName;
    public WeakReference<C883730Yeu> challengeScrollStateManager;
    public final ChallengeDetailParam mDetailParam;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public boolean sendCustomRequest(BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter, int i) {
        return false;
    }

    public final boolean getChallengeIsNearby() {
        return this.challengeIsNearby;
    }

    public final String getChallengeName() {
        return this.challengeName;
    }

    public final WeakReference<C883730Yeu> getChallengeScrollStateManager() {
        return this.challengeScrollStateManager;
    }

    public final ChallengeDetailParam getMDetailParam() {
        return this.mDetailParam;
    }

    public final void setChallengeIsNearby(boolean z) {
        this.challengeIsNearby = z;
    }

    public final void setChallengeScrollStateManager(WeakReference<C883730Yeu> weakReference) {
        this.challengeScrollStateManager = weakReference;
    }

    public final void setChallengeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.challengeName = str;
    }

    public ChallengeDetailDouyinAwemeListProvider(ChallengeDetailParam mDetailParam) {
        Intrinsics.checkNotNullParameter(mDetailParam, "mDetailParam");
        this.mDetailParam = mDetailParam;
        this.challengeName = "";
    }

    public final void setScrollStateManager(C883730Yeu c883730Yeu) {
        if (c883730Yeu != null) {
            this.challengeScrollStateManager = new WeakReference<>(c883730Yeu);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public void onJumpToDetail(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onJumpToDetail(aweme);
        if (C01B2.LIZ() && C1330020kbd.LIZJ(this.mDetailParam)) {
            C414130G5o c414130G5o = new C414130G5o();
            c414130G5o.setItems(CollectionsKt__CollectionsJVMKt.listOf(aweme));
            ((ChallengeAwemeList) c414130G5o.mData).setHasMore(0);
            C562600LvD.LIZ = c414130G5o;
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public int getDetailAwemeViewType(int i, Aweme aweme) {
        if (aweme != null && AwemeUtilsKt.LIZ(aweme) != null) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNull(fragmentActivity);
        final ChallengeDetailViewModel challengeDetailViewModelLIZ = C08SJ.LIZ(fragmentActivity);
        challengeDetailViewModelLIZ.getClass();
        BaseListPresenter<C414130G5o> baseListPresenter = new BaseListPresenter<C414130G5o>() { // from class: X.0kcW
            public boolean a;

            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() throws JSONException {
                boolean z;
                boolean z2;
                Map<String, Object> localExtra;
                ChallengeDetailViewModel challengeDetailViewModel;
                int i2;
                if (!this.a) {
                    this.a = true;
                    ChallengeDetailViewModel challengeDetailViewModel2 = challengeDetailViewModelLIZ;
                    EventBusWrapper.post(new ChallengeDetailFirstFetchSuccessEvent(challengeDetailViewModel2.r, challengeDetailViewModel2.b.getEnterFrom()));
                }
                C1330500kcP.LIZJ(true);
                if (C1330500kcP.LJI == 0) {
                    C1330500kcP.LJI = SystemClock.elapsedRealtime();
                }
                T t2 = this.mModel;
                if (t2 != 0 && this.mView != 0) {
                    if (((AbstractC1023460cdB) t2).isDataEmpty() && ((AbstractC1023460cdB) this.mModel).isHasMore() && (i2 = (challengeDetailViewModel = challengeDetailViewModelLIZ).a) > 0) {
                        challengeDetailViewModel.a = i2 - 1;
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((!((AbstractC1023460cdB) this.mModel).isHasMore() || ((AbstractC1023460cdB) this.mModel).isDataEmpty()) && !z) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
                    if (listQueryType != 1) {
                        if (listQueryType != 2) {
                            if (listQueryType == 4) {
                                challengeDetailViewModelLIZ.f8885m.setValue(((C414130G5o) this.mModel).LJIILIIL());
                                ((C0XH9) this.mView).onLoadMoreResult(((C414130G5o) this.mModel).LJIILIIL(), z2);
                                return;
                            }
                            return;
                        }
                        challengeDetailViewModelLIZ.f8885m.setValue(((C414130G5o) this.mModel).LJIILIIL());
                        ((C0XH9) this.mView).onLoadLatestResult(((C414130G5o) this.mModel).LJIILIIL(), z2);
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty() && !z) {
                        challengeDetailViewModelLIZ.f8885m.setValue(CollectionsKt__CollectionsKt.emptyList());
                        ((C0XH9) this.mView).showLoadEmpty();
                        return;
                    }
                    challengeDetailViewModelLIZ.f8885m.setValue(((C414130G5o) this.mModel).LJIILIIL());
                    ((C0XH9) this.mView).onRefreshResult(((C414130G5o) this.mModel).LJIILIIL(), z2);
                    if (!challengeDetailViewModelLIZ.c) {
                        return;
                    }
                    challengeDetailViewModelLIZ.c = false;
                    if (challengeDetailViewModelLIZ.b.getActivityStartTime() <= 0) {
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - challengeDetailViewModelLIZ.b.getActivityStartTime();
                    BaseResponse baseResponse = (BaseResponse) this.mModel.getData();
                    if (baseResponse != null) {
                        localExtra = baseResponse.getLocalExtra();
                    } else {
                        localExtra = null;
                    }
                    if (localExtra == null) {
                        return;
                    }
                    Object obj = localExtra.get("is_from_cache");
                    Boolean bool = Boolean.TRUE;
                    boolean zAreEqual = Intrinsics.areEqual(obj, bool);
                    boolean zAreEqual2 = Intrinsics.areEqual(localExtra.get("is_from_preload"), bool);
                    boolean zAreEqual3 = Intrinsics.areEqual(localExtra.get("is_fresh_cache"), bool);
                    if (zAreEqual2) {
                        localExtra.put("is_from_preload", Boolean.FALSE);
                    }
                    if (zAreEqual3) {
                        localExtra.put("is_fresh_cache", Boolean.FALSE);
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_page_load", new JSONObject().put("load_result", 0).put("load_time", jElapsedRealtime).put(Scene.SCENE_SERVICE, "challenge_detail").put(MiPushMessage.KEY_EXTRA, StringsKt__IndentKt.trimIndent("{\"is_hit_net_cache\":" + (zAreEqual ? 1 : 0) + ",\"is_hit_net_preload\":" + (zAreEqual2 ? 1 : 0) + ",\"is_fresh_net_cache\":" + (zAreEqual3 ? 1 : 0) + '}')), "com.ss.android.ugc.aweme.network.monitor.PageNetMonitor", "com.ss.android.ugc.aweme.network.monitor.PageNetMonitor", "loadSuccess", "(Ljava/lang/String;JLjava/util/Map;)V", "0");
                }
            }

            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                C1330500kcP.LIZJ(false);
                if (challengeDetailViewModelLIZ.c) {
                    challengeDetailViewModelLIZ.c = false;
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_page_load", new JSONObject().put("load_result", 1).put("load_time", SystemClock.elapsedRealtime() - challengeDetailViewModelLIZ.b.getActivityStartTime()).put(Scene.SCENE_SERVICE, "challenge_detail"), "com.ss.android.ugc.aweme.network.monitor.PageNetMonitor", "com.ss.android.ugc.aweme.network.monitor.PageNetMonitor", "loadFail", "(Ljava/lang/String;J)V", "0");
                }
            }
        };
        baseListPresenter.bindModel(challengeDetailViewModelLIZ.q);
        challengeDetailViewModelLIZ.a = 10;
        return baseListPresenter;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ param, Aweme aweme) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str2 = C414130G5o.o.get(aweme.getAid());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", str2);
        jSONObject.put("search_result_id", aweme.getGroupIdForMob());
        jSONObject.put("enter_from", "challenge");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "challenge");
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        param.getClass();
        eventMapBuilder.appendParam("tag_id", "");
        eventMapBuilder.appendParam("search_id", str2);
        eventMapBuilder.appendParam("rank_index", String.valueOf(0));
        eventMapBuilder.appendParam("process_id", param.LIZLLL);
        if (this.challengeIsNearby) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_nearby_tag", str);
        if (C213400lF.LIZ) {
            eventMapBuilder.appendParam("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider", "getJumpToVideoParam", "(Lcom/ss/android/ugc/aweme/challenge/ui/DetailAwemeListFragment$DetailJumpParam;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Lcom/ss/android/ugc/aweme/challenge/ui/DetailAwemeListFragment$DetailJumpParam;", "0");
        param.LIZ = "from_challenge";
        if (C01B2.LIZ() && this.mDetailParam.isInDialog()) {
            param.LIZ = "from_no_request";
        }
        param.LIZIZ = "challenge_id";
        if ((StringsKt__StringsJVMKt.equals$default(this.mDetailParam.getEnterFrom(), "homepage_hot", false, 2, null) | StringsKt__StringsJVMKt.equals$default(this.mDetailParam.getEnterFrom(), "homepage_follow", false, 2, null)) || StringsKt__StringsJVMKt.equals$default(this.mDetailParam.getEnterFrom(), "homepage_fresh", false, 2, null)) {
            param.LJFF = this.mDetailParam.getAwemeId();
        }
        param.LJI = this.mDetailParam.getStructureEnterMethod();
        return param;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public AbstractC1331620keD onCreateDetailAwemeViewHolder(ViewGroup parent, int i, String str, InterfaceC1477705jg interfaceC1477705jg) {
        C883730Yeu c883730Yeu;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            InterfaceC926670a74 interfaceC926670a74 = C1330790kcs.LIZ;
            InterfaceC926670a74 interfaceC926670a742 = C1330790kcs.LIZ;
            WeakReference<C883730Yeu> weakReference = this.challengeScrollStateManager;
            if (weakReference != null) {
                c883730Yeu = weakReference.get();
            } else {
                c883730Yeu = null;
            }
            AbstractC1331620keD abstractC1331620keDCreateLiveChallengeDetailViewHolder = interfaceC926670a742.createLiveChallengeDetailViewHolder(parent, str, interfaceC1477705jg, c883730Yeu);
            Intrinsics.checkNotNull(abstractC1331620keDCreateLiveChallengeDetailViewHolder);
            return abstractC1331620keDCreateLiveChallengeDetailViewHolder;
        }
        return new C1331450kdw(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d064e, parent, false), str, this.mDetailParam.getCid(), this.challengeName, this.mDetailParam.getEnterFrom(), interfaceC1477705jg, this.challengeIsNearby);
    }
}
