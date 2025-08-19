package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import X.C0UI3;
import X.C1697090u9g;
import X.C1697120u9j;
import X.C510710Jti;
import X.C528201uv;
import X.C649902Ys;
import Y.ACListenerS70S0100000_33;
import Y.AComparatorS78S0000000_25;
import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaApi;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.RecommendEntranceStruct;
import com.ss.ugc.aweme.SeriesAwemeRecommendEntranceStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PlayletInnerRightBottomRecommendPresenter extends DetailFeedQPresenter<FeedParam> {
    public View a;
    public RemoteImageView b;
    public DmtTextView c;
    public Aweme d;
    public SeriesViewModel e;
    public SeriesStructV2 f;
    public final HashMap<String, C1697120u9j> g;
    public boolean h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String string;
        super.onUnBind();
        EventBusWrapper.unregister(this);
        View view = this.a;
        Context context = null;
        if (view != null) {
            context = view.getContext();
        }
        if (!(context instanceof FragmentActivity) || context == null || (string = Integer.valueOf(context.hashCode()).toString()) == null) {
            string = "";
        }
        PlayletCinemaApi playletCinemaApi = C649902Ys.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, uniqueId: ");
        sb.append(string);
        ALog.i("PlayletCategoryDataPreloadViewModel", StringBuilderCache.release(sb));
        Set<String> setKeySet = C649902Ys.LIZJ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            Intrinsics.checkNotNull(str);
            if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null), 0), string)) {
                C649902Ys.LIZJ.remove(str);
            }
        }
        ALog.i("PlayletInnerRightBottomRecommendPresenter", "saveRecordsLocally");
        for (Map.Entry<String, C1697120u9j> entry : this.g.entrySet()) {
            if (entry.getValue().LIZIZ) {
                int i = ((Keva) this.i.getValue()).getInt(entry.getKey(), -1);
                int i2 = entry.getValue().LIZ.recommendEntranceType;
                if (i == -1 || i2 < i) {
                    ((Keva) this.i.getValue()).storeInt(entry.getKey(), i2);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerRightBottomRecommendPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.g = new HashMap<>();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(820));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (!(qModel instanceof DetailAwemeQModel)) {
            return;
        }
        DetailAwemeQModel detailAwemeQModel = (DetailAwemeQModel) qModel;
        if (detailAwemeQModel.getAweme().isSeriesAweme()) {
            this.d = detailAwemeQModel.getAweme();
        }
    }

    public final void U(SeriesStructV2 seriesStructV2) {
        List<RecommendEntranceStruct> list;
        Context context;
        String string;
        DmtTextView dmtTextView;
        Object obj = null;
        if (seriesStructV2 != null) {
            String str = seriesStructV2.seriesId;
            SeriesAwemeRecommendEntranceStruct seriesAwemeRecommendEntranceStruct = seriesStructV2.seriesAwemeRecommendEntrance;
            if (seriesAwemeRecommendEntranceStruct != null) {
                list = seriesAwemeRecommendEntranceStruct.recommendEntrances;
            } else {
                list = null;
            }
            if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
                View view = this.a;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.a;
                if (view2 != null) {
                    context = view2.getContext();
                } else {
                    context = null;
                }
                if (!(context instanceof FragmentActivity)) {
                    context = null;
                }
                String str2 = "";
                if (context == null || (string = Integer.valueOf(context.hashCode()).toString()) == null) {
                    string = "";
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS78S0000000_25(70));
                C1697120u9j c1697120u9j = this.g.get(str);
                if (c1697120u9j == null) {
                    int i = ((Keva) this.i.getValue()).getInt(str, -1);
                    if (i == -1) {
                        Object obj2 = listSortedWith.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        c1697120u9j = new C1697120u9j((RecommendEntranceStruct) obj2);
                    } else {
                        Iterator it = listSortedWith.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((RecommendEntranceStruct) next).recommendEntranceType < i) {
                                obj = next;
                                break;
                            }
                        }
                        RecommendEntranceStruct recommendEntranceStruct = (RecommendEntranceStruct) obj;
                        if (recommendEntranceStruct == null) {
                            recommendEntranceStruct = (RecommendEntranceStruct) CollectionsKt___CollectionsKt.last(listSortedWith);
                        }
                        Intrinsics.checkNotNull(recommendEntranceStruct);
                        c1697120u9j = new C1697120u9j(recommendEntranceStruct);
                    }
                }
                RecommendEntranceStruct recommendEntranceStruct2 = c1697120u9j.LIZ;
                String str3 = recommendEntranceStruct2.icon;
                if (str3 != null) {
                    FrescoHelper.bindImage(this.b, str3);
                }
                String str4 = recommendEntranceStruct2.title;
                if (str4 != null && (dmtTextView = this.c) != null) {
                    dmtTextView.setText(str4);
                }
                this.g.put(str, c1697120u9j);
                PlayletCinemaApi playletCinemaApi = C649902Ys.LIZ;
                RecommendEntranceStruct recommendEntranceStruct3 = c1697120u9j.LIZ;
                int i2 = recommendEntranceStruct3.recommendEntranceType;
                String str5 = recommendEntranceStruct3.schema;
                if (str5 != null) {
                    str2 = str5;
                }
                C649902Ys.LIZ(i2, string, str, str2);
                if (!this.h) {
                    this.h = true;
                    T(MorePlayletButtonActionType.SHOW, c1697120u9j.LIZ.recommendEntranceType);
                    return;
                }
                return;
            }
        }
        View view3 = this.a;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayletCategoryPagePreloadDataReleaseEvent(C528201uv event) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (Intrinsics.areEqual(String.valueOf(QPresenterKt.getActivity(this).hashCode()), event.LIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayletCategoryPagePreloadDataReleaseEvent, uniqueId=");
                sb.append(event.LIZ);
                sb.append(", preloadDataId=");
                sb.append(event.LIZIZ);
                ALog.i("PlayletInnerRightBottomRecommendPresenter", StringBuilderCache.release(sb));
                C649902Ys.LIZJ.remove(event.LIZIZ);
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) event.LIZIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                String str = (String) listSplit$default.get(1);
                int i = Integer.parseInt((String) listSplit$default.get(2));
                C1697120u9j c1697120u9j = this.g.get(str);
                if (c1697120u9j != null && c1697120u9j.LIZ.recommendEntranceType == i) {
                    ALog.i("PlayletInnerRightBottomRecommendPresenter", "onPlayletCategoryPagePreloadDataReleaseEvent, to preload next data");
                    String strValueOf = String.valueOf(QPresenterKt.getActivity(this).hashCode());
                    RecommendEntranceStruct recommendEntranceStruct = c1697120u9j.LIZ;
                    int i2 = recommendEntranceStruct.recommendEntranceType;
                    String str2 = recommendEntranceStruct.schema;
                    if (str2 == null) {
                        str2 = "";
                    }
                    C649902Ys.LIZ(i2, strValueOf, str, str2);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.uim.pre.pla152", "opla4catpagpredrele", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPlayletCategoryPagePreloadDataReleaseEvent, onFailure: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            ALog.e("PlayletInnerRightBottomRecommendPresenter", StringBuilderCache.release(sb2));
        }
    }

    public final void onViewCreated(View view) {
        SeriesViewModel viewModel;
        ComponentActivity componentActivity;
        SeriesViewModel seriesViewModel;
        MutableLiveData<SeriesStructV2> mutableLiveData;
        MutableLiveData<SeriesStructV2> mutableLiveData2;
        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(8);
        this.a = view;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.to8);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.to9);
        View view2 = this.a;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS70S0100000_33(this, 22));
        }
        Fragment fragmentP = getFeedContext().getFragmentP();
        SeriesStructV2 value = null;
        if ((fragmentP instanceof SeriesVideoPlayDetailPageFragment) && (seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) fragmentP) != null) {
            viewModel = seriesVideoPlayDetailPageFragment.getViewModel();
        } else {
            viewModel = null;
        }
        this.e = viewModel;
        if (viewModel != null && (mutableLiveData2 = viewModel.H0) != null) {
            value = mutableLiveData2.getValue();
        }
        this.f = value;
        U(value);
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (seriesViewModel = this.e) != null && (mutableLiveData = seriesViewModel.H0) != null) {
            mutableLiveData.observe(componentActivity, new C510710Jti(new ALambdaS917S0100000_33(this, 595)));
        }
        EventBusWrapper.register(this);
    }

    public final void T(MorePlayletButtonActionType morePlayletButtonActionType, int i) {
        String str;
        PlayletVideoParam playletVideoParam;
        String trackParamsExtra;
        int i2 = C0UI3.LIZ[morePlayletButtonActionType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                str = "more_playlet_button_click";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "more_playlet_button_show";
        }
        HashMap map = new HashMap();
        map.put("button_type", String.valueOf(i));
        SeriesViewModel seriesViewModel = this.e;
        if (seriesViewModel != null && (playletVideoParam = seriesViewModel.L0) != null && (trackParamsExtra = playletVideoParam.getTrackParamsExtra()) != null && trackParamsExtra.length() > 0) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
            if (jSONObjectString2JSONObject != null) {
                map.put("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
            }
        }
        C1697090u9g.LJIILL("playlet", str, map, this.f, null, this.d);
    }
}
