package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.AnonymousClass1454;
import X.AnonymousClass1470;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1479;
import X.C10W6;
import X.C147L;
import X.C147N;
import X.C147P;
import X.C147T;
import X.C1656760t6d;
import X.C1669240tQl;
import X.C1681600tkh;
import X.C1ISG;
import X.C1ISL;
import X.C202560147n;
import X.C202567147u;
import X.C2316708vi;
import X.C23477091s;
import X.C414230G5y;
import X.C777350UUo;
import X.InterfaceC202542146v;
import X.InterfaceC202595148w;
import X.InterfaceC23475091q;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS144S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityCallback;
import com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSharePlayerViewModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FsMonitorScene;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFsMonitorService;
import com.ss.android.ugc.aweme.feedliveshare.experiment.XrFixCoPlayEnterFromEventExp;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.feedliveshare.model.FirstInsertAwemeEvent;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareExtRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareInsertRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareVideoPlayerManager$getLiveAudioProcessor$1;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareVideoPlayerManager$getVoiceTraitListener$1;
import com.ss.android.ugc.aweme.feedliveshare.screen.data.TogetherFeedEvent;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class FeedVoipShareFragment extends FeedShareFragment {

    /* renamed from: J, reason: collision with root package name */
    public AnonymousClass1478 f10204J;
    public C147L K;
    public InterfaceC23475091q L;
    public final AnonymousClass1479 M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10205O;
    public View P;
    public boolean Q;
    public final AObjectS144S0100000_4 R;
    public final C202560147n S;
    public FirstInsertAwemeEvent T;

    @Override // X.C148R
    public final Fragment asFragment() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/ui/FeedVoipShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedVoipShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment
    public final FeedShareFragmentPanel TV() {
        return this.M;
    }

    @Override // X.InterfaceC202564147r
    public final boolean Id() {
        return AnonymousClass1477.a.LIZIZ();
    }

    @Override // X.C148R
    public final String getSessionId() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        return AnonymousClass1477.b;
    }

    @Override // X.InterfaceC202564147r
    public final FeedShareVideoPlayerManager$getLiveAudioProcessor$1 hb() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        return new FeedShareVideoPlayerManager$getLiveAudioProcessor$1();
    }

    @Override // X.C148R
    public final void Ik() {
        C147L c147l = this.K;
        if (c147l != null) {
            c147l.b = "";
            c147l.c = "";
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment
    public final String UV() {
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        if (anonymousClass1478 != null) {
            return anonymousClass1478.getRoomId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C147P.LIZ("FeedVoipShareFragmentTag_", "onViewCreated onDestroyView");
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        C147L c147l = this.K;
        if (c147l != null) {
            c147l.b = "";
            c147l.c = "";
        }
        this.f10204J = null;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        CoroutineScopeKt.cancel$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, 1, null);
        C2316708vi.LIZ.clear();
        AnonymousClass1454.LIZIZ.LJJ("feed_share");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.InterfaceC202564147r, X.C148R
    public void onSlidingChangeEvent() {
        boolean z;
        VerticalViewPager viewPager;
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSlidingChangeEvent canCurUserSliding = ");
        sb.append(z);
        C147P.LIZ("FeedVoipShareFragmentTag_", StringBuilderCache.release(sb));
        AnonymousClass1479 anonymousClass1479 = this.M;
        if (anonymousClass1479 != null && (viewPager = anonymousClass1479.getViewPager()) != null) {
            viewPager.setDisableScroll(z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.147n] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1479] */
    public FeedVoipShareFragment() {
        String str;
        FragmentActivity activity;
        final FeedParam feedParam = new FeedParam();
        if (XrFixCoPlayEnterFromEventExp.LIZ()) {
            str = "co_play_watch";
        } else {
            str = "homepage_hot";
        }
        feedParam.setEventType(str);
        feedParam.setPageType(0);
        feedParam.setInFsMode(true);
        feedParam.setScene("feed_share_scene_name");
        final ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 156);
        final ALambdaS871S0100000_40 aLambdaS871S0100000_402 = new ALambdaS871S0100000_40(this, 157);
        ?? r3 = new FeedShareFragmentPanel(feedParam, aLambdaS871S0100000_40, aLambdaS871S0100000_402) { // from class: X.1479
            public final Function0<FeedVoipShareFragment> H3;
            public final Function0<C147L> P3;
            public String V3;

            @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public final boolean isInFeedSharePage() {
                return true;
            }

            @Override // X.C1231970i3U
            public void onDeleteLivePreviewEvent(C0LNJ c0lnj) {
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel, X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str2) {
                C1024360ced.LIZ(this, j, j2, str2);
            }

            @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel
            public final IPlayerManager getPlayerManager() {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                IPlayerManager iPlayerManager = C1681600tkh.LIZ;
                if (iPlayerManager == null) {
                    return C1690690tzM.LIZJ();
                }
                return iPlayerManager;
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel
            public final void LLZ() {
                Aweme originalAweme;
                IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
                if (curFeedViewHolder != null) {
                    originalAweme = curFeedViewHolder.getOriginalAweme();
                } else {
                    originalAweme = null;
                }
                this.g2 = originalAweme;
                FeedVoipShareFragment feedVoipShareFragmentInvoke = this.H3.invoke();
                if (feedVoipShareFragmentInvoke != null) {
                    feedVoipShareFragmentInvoke.dW(5, 101);
                }
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel, X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
            public final void onDestroy() {
                super.onDestroy();
                if (AnonymousClass1477.a.LJII()) {
                    FamiliarFeedService.INSTANCE.onLive520RoomDetach();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public final void handleTopAndBottomSpace() {
                FragmentActivity activity2;
                FeedVoipShareFragment feedVoipShareFragmentInvoke = this.H3.invoke();
                if (feedVoipShareFragmentInvoke != null) {
                    activity2 = feedVoipShareFragmentInvoke.getActivity();
                } else {
                    activity2 = null;
                }
                if (C903420ZPl.LIZ(activity2)) {
                    this.mTopSpace.setVisibility(8);
                    this.mBottomSpace.LIZIZ(8, "feedShare, handleTopAndBottomSpace");
                } else {
                    super.handleTopAndBottomSpace();
                }
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel
            public final void LLZILL() {
                String str2;
                String str3;
                String str4;
                String string;
                String str5 = this.v2;
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                String str6 = AnonymousClass1477.b;
                if (str6 != null && (str2 = AnonymousClass1477.k) != null && !StringsKt__StringsKt.isBlank(str2) && !Intrinsics.areEqual(str2, "null")) {
                    long j = AnonymousClass1477.d;
                    Fragment fragment = getFragment();
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    C147H c147h = C147H.LIZ;
                    boolean zLLJZIJLIL = c147h.LLJZIJLIL(fragment);
                    boolean zLLLILZ = c147h.LLLILZ(fragment);
                    String str7 = "";
                    if (zLLJZIJLIL) {
                        str3 = "co_play";
                    } else if (zLLLILZ) {
                        str3 = "call";
                    } else {
                        str3 = "";
                    }
                    if (anonymousClass1477.LJIIIIZZ()) {
                        str4 = "anchor";
                    } else {
                        str4 = "guest";
                    }
                    Long lValueOf = Long.valueOf(Long.parseLong(str2));
                    Long lValueOf2 = Long.valueOf(j);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
                    eventMapBuilderNewBuilder.appendParam("group_id", str5);
                    eventMapBuilderNewBuilder.appendParam("session_id", str6);
                    eventMapBuilderNewBuilder.appendParam("anchor_id", lValueOf);
                    eventMapBuilderNewBuilder.appendParam("privacy_status", C19273010Ll.LIZ(lValueOf2));
                    if (lValueOf != null && (string = lValueOf.toString()) != null) {
                        str7 = string;
                    }
                    eventMapBuilderNewBuilder.appendParam("user_type", C19273010Ll.LIZIZ(str7));
                    eventMapBuilderNewBuilder.appendParam("co_play_user_type", str4);
                    eventMapBuilderNewBuilder.appendParam("watch_type", str3);
                    eventMapBuilderNewBuilder.appendParam("co_play_operate_user", "co_play_guest");
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", "call");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "live_cover");
                    eventMapBuilderNewBuilder.appendParam("action_type", "click");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_guest_scroll", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "onGuestScroll", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }

            @Override // X.C1231970i3U, X.C0XH9
            public final void showLoadError(Exception exc) {
                getAdapter().LJIIIZ();
                getAdapter().notifyDataSetChanged();
                super.showLoadError(exc);
            }

            @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public void onVideoEvent(C21629419e5 c21629419e5) {
                Long lYk1;
                AwemeListPanelParams.ShareFeedStatus shareFeedStatusBl1;
                if (c21629419e5 != null && c21629419e5.LIZ == 36) {
                    Object obj = c21629419e5.LIZIZ;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                    User user = (User) obj;
                    FeedShareActionManager feedShareActionManagerLIZ = FeedShareActionManager.LIZLLL.LIZ();
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    AwemeListPanelParams.TargetUserType targetUserTypeLJFF = AnonymousClass1477.LJFF(user);
                    C147L c147lInvoke = this.P3.invoke();
                    if (c147lInvoke != null) {
                        lYk1 = c147lInvoke.Yk1();
                    } else {
                        lYk1 = null;
                    }
                    FeedShareCommandViewModel feedShareCommandViewModel = this.y2;
                    if (feedShareCommandViewModel == null || (shareFeedStatusBl1 = feedShareCommandViewModel.bl1(user.getSecUid())) == null) {
                        shareFeedStatusBl1 = AwemeListPanelParams.ShareFeedStatus.WATCHING;
                    }
                    feedShareActionManagerLIZ.LIZLLL(new AwemeListPanelParams(user, targetUserTypeLJFF, lYk1, shareFeedStatusBl1, null, 0, false, 112));
                }
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel, X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public void onVideoPlayerEvent(C871930Y2i c871930Y2i) throws JSONException {
                Integer numValueOf;
                FeedVoipShareFragment feedVoipShareFragmentInvoke;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoPlayerEvent status = ");
                Aweme originalAweme = null;
                if (c871930Y2i != null) {
                    numValueOf = Integer.valueOf(c871930Y2i.LIZJ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C147P.LIZ("[xr_feed] FeedVoipShareFragmentPanel", StringBuilderCache.release(sb));
                super.onVideoPlayerEvent(c871930Y2i);
                IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
                if (curFeedViewHolder != null) {
                    originalAweme = curFeedViewHolder.getOriginalAweme();
                }
                this.g2 = originalAweme;
                if (c871930Y2i != null) {
                    Integer numValueOf2 = Integer.valueOf(c871930Y2i.LIZJ);
                    int awemeType = 0;
                    if (numValueOf2 != null) {
                        if (numValueOf2.intValue() == 5) {
                            if (C21621719cq.LJJIFFI(this.g2) && (feedVoipShareFragmentInvoke = this.H3.invoke()) != null) {
                                int i = c871930Y2i.LIZJ;
                                Aweme aweme = this.g2;
                                if (aweme != null) {
                                    awemeType = aweme.getAwemeType();
                                }
                                feedVoipShareFragmentInvoke.dW(i, awemeType);
                                return;
                            }
                            return;
                        }
                        if (numValueOf2.intValue() != 3 || !this.C2 || this.V3 != null) {
                            return;
                        }
                        this.V3 = c871930Y2i.LJFF;
                        FeedVoipShareFragment feedVoipShareFragmentInvoke2 = this.H3.invoke();
                        if (feedVoipShareFragmentInvoke2 == null) {
                            return;
                        }
                        Aweme aweme2 = this.g2;
                        if (aweme2 != null) {
                            awemeType = aweme2.getAwemeType();
                        }
                        feedVoipShareFragmentInvoke2.dW(3, awemeType);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel
            public final void LLLZZIL(Aweme aweme) {
                String tag;
                String str2;
                Integer numValueOf;
                String str3;
                String aid;
                Integer numValueOf2;
                FeedShareCommandParams feedShareCommandParams;
                String string;
                String ownerUserIdString;
                InterfaceC1091230eOU interfaceC1091230eOU = this.V2;
                if (interfaceC1091230eOU != null) {
                    interfaceC1091230eOU.hidePanel();
                }
                Dialog dialog = this.o3;
                if (dialog != null) {
                    dialog.dismiss();
                }
                InterfaceC1093990eSw interfaceC1093990eSw = this.C3;
                Boolean boolValueOf = null;
                if ((interfaceC1093990eSw instanceof InterfaceC1093990eSw) && interfaceC1093990eSw != null) {
                    interfaceC1093990eSw.dismissDialog();
                }
                HashMap<String, String> map = new HashMap<>();
                if (aweme != null) {
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (ownerUserIdString = liveRoom.getOwnerUserIdString()) != null) {
                        map.put("anchor_id", ownerUserIdString);
                    }
                    IRoom liveRoom2 = aweme.getLiveRoom();
                    if (liveRoom2 != null) {
                        map.put("live_room_id", String.valueOf(liveRoom2.getRoomId()));
                    }
                }
                FeedShareCommandViewModel feedShareCommandViewModel = this.y2;
                if (feedShareCommandViewModel != null && (feedShareCommandParams = feedShareCommandViewModel.d) != null && (string = Integer.valueOf(feedShareCommandParams.getFeedType()).toString()) != null) {
                    map.put("feed_type", string);
                }
                map.put("play_index", String.valueOf(getCurIndex()));
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
                if (interfaceC202542146v == null || (tag = interfaceC202542146v.getTag()) == null) {
                    tag = "";
                }
                map.put("operator_tag", tag);
                FeedVoipShareFragment feedVoipShareFragmentInvoke = this.H3.invoke();
                String str4 = ProfileManager.VERSION;
                if (feedVoipShareFragmentInvoke != null) {
                    if (feedVoipShareFragmentInvoke.Q) {
                        map.put("click_avatar_enter_live", ProfileManager.VERSION);
                    } else {
                        map.put("click_avatar_enter_live", "0");
                    }
                }
                if (aweme != null) {
                    User author = aweme.getAuthor();
                    if (author != null) {
                        map.put("author_room_id", String.valueOf(author.roomId));
                    }
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid != null) {
                        map.put("author_id", authorUid);
                    }
                }
                if (!(!C10LK.LJI(aweme))) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                map.put("need_landscape_microphone", str2);
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.getAwemeType());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 128) {
                    str4 = "0";
                }
                map.put("aweme_support_swipe", str4);
                if (!C21629519e6.LJJIJ(aweme) && !C21629519e6.LJJJIL(aweme)) {
                    if (aweme != null && aweme.isLive()) {
                        str3 = "live";
                    } else {
                        str3 = UGCMonitor.TYPE_VIDEO;
                    }
                } else {
                    str3 = "image";
                }
                map.put("feed_share_content_type", str3);
                FeedVoipShareFragment feedVoipShareFragmentInvoke2 = this.H3.invoke();
                if (feedVoipShareFragmentInvoke2 != null) {
                    feedVoipShareFragmentInvoke2.Q = false;
                }
                FeedVoipShareFragment feedVoipShareFragmentInvoke3 = this.H3.invoke();
                if (feedVoipShareFragmentInvoke3 != null) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                        numValueOf2 = Integer.valueOf(aweme.getAwemeType());
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            boolValueOf = Boolean.valueOf(author2.isLive());
                        }
                    } else {
                        aid = null;
                        numValueOf2 = null;
                    }
                    AnonymousClass1478 anonymousClass1478 = feedVoipShareFragmentInvoke3.f10204J;
                    if (anonymousClass1478 != null) {
                        anonymousClass1478.LJIIL(aid, numValueOf2, boolValueOf, map);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:87:0x011d  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0137  */
            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel, X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handleVideoEvent(X.C21629419e5 r23) {
                /*
                    Method dump skipped, instructions count: 317
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1479.handleVideoEvent(X.19e5):void");
            }

            @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel, X.C1231970i3U, X.C0XH9
            public final void onRefreshResult(List<Aweme> list, boolean z) {
                super.onRefreshResult(list, z);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedParam);
                Intrinsics.checkNotNullParameter(feedParam, "param");
                Intrinsics.checkNotNullParameter(aLambdaS871S0100000_40, "getFeedShareFragment");
                Intrinsics.checkNotNullParameter(aLambdaS871S0100000_402, "getFeedVoipShareViewModel");
                this.H3 = aLambdaS871S0100000_40;
                this.P3 = aLambdaS871S0100000_402;
            }
        };
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        if (iPlayerManager != null && (activity = getActivity()) != null) {
            FeedSharePlayerViewModel.Companion.getClass();
            FeedSharePlayerViewModel.Companion.LIZIZ(activity).bl1(iPlayerManager);
        }
        this.M = r3;
        this.R = new AObjectS144S0100000_4(this, 75);
        this.S = new InterfaceC202595148w() { // from class: X.147n
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3, types: [X.1488] */
            @Override // X.InterfaceC202595148w
            public final void LIZ(List list, List list2, boolean z) {
                if (z) {
                    if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty()) {
                        TogetherFeedEvent togetherFeedEvent = (TogetherFeedEvent) list2.get(0);
                        final Aweme aweme = (Aweme) list.get(0);
                        AnonymousClass1478 anonymousClass1478 = this.LIZ.f10204J;
                        if (anonymousClass1478 != 0) {
                            TogetherFeedActivityInfo togetherFeedActivityInfo = new TogetherFeedActivityInfo(togetherFeedEvent.getAweme_id(), togetherFeedEvent.getText(), togetherFeedEvent.getTag());
                            final FeedVoipShareFragment feedVoipShareFragment = this.LIZ;
                            anonymousClass1478.LJI(togetherFeedActivityInfo, new TogetherFeedActivityCallback() { // from class: X.1488
                                @Override // com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityCallback
                                public final void onConsumed() {
                                    FeedVoipShareFragment feedVoipShareFragment2 = feedVoipShareFragment;
                                    Aweme aweme2 = aweme;
                                    aweme2.getAid();
                                    feedVoipShareFragment2.eW(aweme2);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    AnonymousClass1478 anonymousClass14782 = this.LIZ.f10204J;
                    if (anonymousClass14782 == null) {
                        return;
                    }
                    anonymousClass14782.LJI(null, null);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment
    public final FeedShareCommandParams SV() {
        String roomId;
        String strLJJII;
        String strLJJI;
        String favoriteUserId;
        FeedShareCommandParams feedShareCommandParams;
        FeedShareCommandParams feedShareCommandParams2;
        FeedShareCommandParams feedShareCommandParams3 = new FeedShareCommandParams();
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        String profileUserId = null;
        if (anonymousClass1478 != null) {
            roomId = anonymousClass1478.getRoomId();
        } else {
            roomId = null;
        }
        feedShareCommandParams3.setRoomId(roomId);
        feedShareCommandParams3.setVersion(0);
        feedShareCommandParams3.setRoomProvider(2);
        AnonymousClass1478 anonymousClass14782 = this.f10204J;
        if (anonymousClass14782 != null) {
            strLJJII = anonymousClass14782.LJJII();
        } else {
            strLJJII = null;
        }
        feedShareCommandParams3.setHostUserId(strLJJII);
        AnonymousClass1478 anonymousClass14783 = this.f10204J;
        if (anonymousClass14783 != null) {
            strLJJI = anonymousClass14783.LJJI();
        } else {
            strLJJI = null;
        }
        feedShareCommandParams3.setHostSecUserId(strLJJI);
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        feedShareCommandParams3.setFeedType(AnonymousClass1477.D.getValue());
        FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
        if (feedShareCommandViewModel != null && (feedShareCommandParams2 = feedShareCommandViewModel.d) != null) {
            favoriteUserId = feedShareCommandParams2.getFavoriteUserId();
        } else {
            favoriteUserId = null;
        }
        feedShareCommandParams3.setFavoriteUserId(favoriteUserId);
        FeedShareCommandViewModel feedShareCommandViewModel2 = AnonymousClass1477.n;
        if (feedShareCommandViewModel2 != null && (feedShareCommandParams = feedShareCommandViewModel2.d) != null) {
            profileUserId = feedShareCommandParams.getProfileUserId();
        }
        feedShareCommandParams3.setProfileUserId(profileUserId);
        return feedShareCommandParams3;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.InterfaceC202564147r
    public final FeedLiveShareParams NT() {
        C147L c147l;
        String strLJJII;
        String roomId;
        String strLJJII2;
        String str;
        String strDl1;
        String enterFrom;
        C147L c147l2 = this.K;
        boolean z = true;
        if ((c147l2 == null || !c147l2.Zk1(SV().getProfileUserId())) && ((c147l = this.K) == null || !c147l.Zk1(SV().getFavoriteUserId()))) {
            z = false;
        }
        FeedLiveShareParams feedLiveShareParams = new FeedLiveShareParams();
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        String tabName = null;
        if (anonymousClass1478 != null) {
            strLJJII = anonymousClass1478.LJJII();
        } else {
            strLJJII = null;
        }
        feedLiveShareParams.setAnchorId(strLJJII);
        feedLiveShareParams.setRoomType(AnonymousClass1477.d);
        feedLiveShareParams.setCoPlayWatchType(C202567147u.LIZ(feedLiveShareParams.getRoomType()));
        feedLiveShareParams.setFeedShareGuest(C147N.LIZIZ.LLLF(feedLiveShareParams.getRoomType()));
        feedLiveShareParams.setPrivacyStatus("call");
        AnonymousClass1478 anonymousClass14782 = this.f10204J;
        if (anonymousClass14782 != null) {
            roomId = anonymousClass14782.getRoomId();
        } else {
            roomId = null;
        }
        feedLiveShareParams.setRoomId(roomId);
        feedLiveShareParams.setWatchType("call_co_play");
        AnonymousClass1478 anonymousClass14783 = this.f10204J;
        if (anonymousClass14783 != null) {
            strLJJII2 = anonymousClass14783.LJJII();
        } else {
            strLJJII2 = null;
        }
        if (Intrinsics.areEqual(strLJJII2, C10W6.LIZJ().getUid())) {
            str = "anchor";
        } else {
            str = "guest";
        }
        feedLiveShareParams.setCoPlayUserType(str);
        FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
        if (feedShareCommandViewModel != null) {
            strDl1 = feedShareCommandViewModel.dl1(z);
        } else {
            strDl1 = null;
        }
        feedLiveShareParams.setCoPlayBelongUserType(strDl1);
        FeedShareCommandViewModel feedShareCommandViewModel2 = AnonymousClass1477.n;
        if (feedShareCommandViewModel2 != null) {
            enterFrom = feedShareCommandViewModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        feedLiveShareParams.setEnterFrom(enterFrom);
        FeedShareCommandViewModel feedShareCommandViewModel3 = AnonymousClass1477.n;
        if (feedShareCommandViewModel3 != null) {
            tabName = feedShareCommandViewModel3.getTabName();
        }
        feedLiveShareParams.setTabName(tabName);
        return feedLiveShareParams;
    }

    @Override // X.InterfaceC202564147r
    public final boolean K6(Aweme aweme) {
        C147L c147l = this.K;
        if (c147l != null) {
            String aid = aweme.getAid();
            if (aid != null) {
                if (TextUtils.equals(c147l.b, c147l.c) && TextUtils.equals(aid, c147l.b)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.InterfaceC202564147r
    public final void hv(String str) {
        C147L c147l = this.K;
        if (c147l != null) {
            if (TextUtils.equals(str, c147l.c)) {
                c147l.c = "";
            }
            if (TextUtils.equals(str, c147l.b)) {
                c147l.b = "";
            }
        }
    }

    @Override // X.C148R
    public final void onPreRenderReady(String str) {
        C147L c147l = this.K;
        if (c147l != null && TextUtils.equals(str, c147l.b)) {
            c147l.c = c147l.b;
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment
    public final void aW(User user) {
        String uid;
        Long longOrNull;
        if (user != null && (uid = user.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            long jLongValue = longOrNull.longValue();
            AnonymousClass1478 anonymousClass1478 = this.f10204J;
            if (anonymousClass1478 != null) {
                Long lValueOf = Long.valueOf(jLongValue);
                String secUid = user.getSecUid();
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                anonymousClass1478.LIZ(lValueOf, secUid, AnonymousClass1477.LJFF(user).name(), Boolean.TRUE);
            }
        }
    }

    public final void fW(User user) {
        Long lYk1;
        AwemeListPanelParams.ShareFeedStatus shareFeedStatusBl1;
        if (user != null) {
            FeedShareActionManager feedShareActionManagerLIZ = FeedShareActionManager.LIZLLL.LIZ();
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            AwemeListPanelParams.TargetUserType targetUserTypeLJFF = AnonymousClass1477.LJFF(user);
            C147L c147l = this.K;
            if (c147l != null) {
                lYk1 = c147l.Yk1();
            } else {
                lYk1 = null;
            }
            FeedShareCommandViewModel feedShareCommandViewModel = this.C;
            if (feedShareCommandViewModel == null || (shareFeedStatusBl1 = feedShareCommandViewModel.bl1(user.getSecUid())) == null) {
                shareFeedStatusBl1 = AwemeListPanelParams.ShareFeedStatus.WATCHING;
            }
            AwemeListPanelParams awemeListPanelParams = new AwemeListPanelParams(user, targetUserTypeLJFF, lYk1, shareFeedStatusBl1, null, 0, false, 112);
            String mEventType = this.d;
            Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
            awemeListPanelParams.LJII = mEventType;
            feedShareActionManagerLIZ.LIZLLL(awemeListPanelParams);
        }
    }

    @Subscribe
    public final void onFirstAwemeEvnet(final FirstInsertAwemeEvent event) {
        IBaseUser owner;
        String secUid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f10204J != null) {
            String aid = event.getAweme().getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            IRoom liveRoom = event.getAweme().getLiveRoom();
            if (liveRoom != null && (owner = liveRoom.getOwner()) != null && (secUid = owner.getSecUid()) != null) {
                str = secUid;
            }
            AnonymousClass1478 anonymousClass1478 = this.f10204J;
            if (anonymousClass1478 != null) {
                anonymousClass1478.LJFF(aid, str, new TogetherFeedActivityCallback() { // from class: X.147b
                    @Override // com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityCallback
                    public final void onConsumed() {
                        Aweme aweme = event.getAweme();
                        Context context = this.getContext();
                        if (context != null) {
                            LiveOuterService.LLLLLLIL().LJJLIL();
                            C937470aOU c937470aOU = C620150ODy.LIZ;
                            C923160a1P c923160a1P = new C923160a1P(context, aweme);
                            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                            abstractC922680a0d.LJ = "co_play_watch";
                            abstractC922680a0d.LJFF = "co_play_watch";
                            c937470aOU.LIZJ(c923160a1P);
                        }
                    }
                });
                return;
            }
            return;
        }
        this.T = event;
    }

    public final void eW(Object obj) {
        if (!(obj instanceof Aweme)) {
            return;
        }
        if (AnonymousClass1477.a.LJIIIIZZ()) {
            Aweme aweme = (Aweme) obj;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            RV(aid, aweme.getAwemeType(), getCurIndex() + 1, aweme);
            return;
        }
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v == null) {
            return;
        }
        int value = FeedLiveShareConstants$FeedShareRequestActionType.INSERT.getValue();
        Aweme aweme2 = (Aweme) obj;
        String aid2 = aweme2.getAid();
        Long lValueOf = null;
        if (aid2 != null) {
            lValueOf = Long.valueOf(Long.parseLong(aid2));
        }
        FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo = new FeedShareAwemeSimpleInfo(lValueOf, aweme2.getAwemeType());
        int curIndex = getCurIndex() + 1;
        String currentAwemeId = getCurrentAwemeId();
        Intrinsics.checkNotNullExpressionValue(currentAwemeId, "getCurrentAwemeId(...)");
        interfaceC202542146v.LJFF(value, new FeedShareExtRequestParams(FeedLiveShareConstants$FeedShareRequestActionType.INSERT.getValue(), new FeedShareInsertRequestParams(feedShareAwemeSimpleInfo, curIndex, currentAwemeId)));
    }

    @Override // X.InterfaceC202592148t
    public final void Cb(C1ISG c1isg) throws JSONException {
        String secUid;
        IBaseUser owner;
        AnonymousClass1477.a.LJIIJJI(c1isg);
        this.f10204J = c1isg;
        String roomId = c1isg.getRoomId();
        String str = "";
        if (roomId == null) {
            roomId = "";
        }
        FirstInsertAwemeEvent firstInsertAwemeEvent = this.T;
        if (firstInsertAwemeEvent != null) {
            Intrinsics.checkNotNull(firstInsertAwemeEvent);
            String aid = firstInsertAwemeEvent.getAweme().getAid();
            FirstInsertAwemeEvent firstInsertAwemeEvent2 = this.T;
            Intrinsics.checkNotNull(firstInsertAwemeEvent2);
            IRoom liveRoom = firstInsertAwemeEvent2.getAweme().getLiveRoom();
            if (liveRoom == null || (owner = liveRoom.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            AnonymousClass1478 anonymousClass1478 = this.f10204J;
            if (anonymousClass1478 != null) {
                if (aid != null) {
                    str = aid;
                }
                anonymousClass1478.LJFF(str, secUid, new TogetherFeedActivityCallback() { // from class: X.147a
                    @Override // com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityCallback
                    public final void onConsumed() {
                        FirstInsertAwemeEvent firstInsertAwemeEvent3 = this.LIZ.T;
                        Intrinsics.checkNotNull(firstInsertAwemeEvent3);
                        Aweme aweme = firstInsertAwemeEvent3.getAweme();
                        Context context = this.LIZ.getContext();
                        if (context != null) {
                            LiveOuterService.LLLLLLIL().LJJLIL();
                            C937470aOU c937470aOU = C620150ODy.LIZ;
                            C923160a1P c923160a1P = new C923160a1P(context, aweme);
                            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                            abstractC922680a0d.LJ = "co_play_watch";
                            abstractC922680a0d.LJFF = "co_play_watch";
                            c937470aOU.LIZJ(c923160a1P);
                        }
                    }
                });
            }
            this.T = null;
        }
        FsMonitorScene fsMonitorScene = FsMonitorScene.VOIP;
        if (fsMonitorScene != null) {
            C147T c147t = new C147T();
            c147t.LIZ = fsMonitorScene;
            c147t.LIZJ("fs_container");
            c147t.LIZ("ready", "event_type");
            c147t.LIZ("audio_pointer", "event_module");
            c147t.LIZ(C10W6.LIZJ().getUid(), "user_id");
            c147t.LIZ(roomId, "room_id");
            IFsMonitorService iFsMonitorServiceLJI = FeedLiveShareServiceImpl.LJIIL().LJI();
            if (iFsMonitorServiceLJI != null) {
                iFsMonitorServiceLJI.monitor(c147t);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedVoipShareViewModel$startSyncAwemeActivityInfo$2] */
    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment
    public final void YV(Bundle bundle) {
        String strLJJII;
        QLiveData<C23477091s> qLiveDataLc0;
        super.YV(bundle);
        AnonymousClass1470 anonymousClass1470 = this.z;
        if (anonymousClass1470 != null) {
            anonymousClass1470.d.observe(this, new Observer() { // from class: X.0Ua7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C778830Ua6 c778830Ua6 = (C778830Ua6) obj;
                    AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                    if (anonymousClass1478 != null) {
                        anonymousClass1478.LIZ(c778830Ua6.LIZ, c778830Ua6.LIZIZ, c778830Ua6.LIZJ, c778830Ua6.LIZLLL);
                    }
                }
            });
        }
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        if (anonymousClass1478 != null) {
            anonymousClass1478.LJIJJLI(this);
        }
        InterfaceC23475091q interfaceC23475091qLJIILIIL = IRelatedVideoService.Companion.get().LJIILIIL(getActivity(), this.d);
        this.L = interfaceC23475091qLJIILIIL;
        if (interfaceC23475091qLJIILIIL != null && (qLiveDataLc0 = interfaceC23475091qLJIILIIL.Lc0()) != null) {
            qLiveDataLc0.observe(this, this.R);
        }
        final C147L c147l = (C147L) C1669240tQl.LIZIZ(this, this, new ViewModelProvider.Factory() { // from class: X.0jpM
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C147L();
            }
        }).get("feed_voip_share_view_model", C147L.class);
        AnonymousClass1478 anonymousClass14782 = this.f10204J;
        Integer numValueOf = null;
        if (anonymousClass14782 != null) {
            strLJJII = anonymousClass14782.LJJII();
        } else {
            strLJJII = null;
        }
        String roomSharingUser = String.valueOf(strLJJII);
        c147l.getClass();
        Intrinsics.checkNotNullParameter(roomSharingUser, "roomSharingUser");
        c147l.d = roomSharingUser;
        AnonymousClass1478 anonymousClass14783 = this.f10204J;
        if (anonymousClass14783 != null) {
            anonymousClass14783.LJII();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipShareVideoFeatureType = ");
        AnonymousClass1478 anonymousClass14784 = this.f10204J;
        if (anonymousClass14784 != null) {
            numValueOf = Integer.valueOf(anonymousClass14784.LJII());
        }
        sb.append(numValueOf);
        C147P.LIZ("FeedVoipShareFragmentTag_", StringBuilderCache.release(sb));
        AnonymousClass1478 anonymousClass14785 = this.f10204J;
        if (anonymousClass14785 != null) {
            anonymousClass14785.LJII();
        }
        AnonymousClass1478 anonymousClass14786 = this.f10204J;
        if (anonymousClass14786 != null) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            AnonymousClass1477.k = anonymousClass14786.LJJII();
        }
        final Long lYk1 = c147l.Yk1();
        final C202560147n callBack = this.S;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (lYk1 != null) {
            lYk1.longValue();
            if (c147l.f == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("sync_aweme_activity_info");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                c147l.e = pthreadHandlerThreadV2;
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "FeedVoipShareViewModel_startSyncAwemeActivityInfo_mProcessThreadHandler");
                c147l.f = transmitHandler;
            }
            ?? r0 = new Runnable() { // from class: com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedVoipShareViewModel$startSyncAwemeActivityInfo$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransmitHandler transmitHandler2;
                    IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
                    c147l.a.add(C414230G5y.LIZ.getFeedShareActivityInfo(Long.valueOf(lYk1.longValue())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS924S0100000_40(callBack, 144), 42), new AConsumerS115S0100000_28((Function1) new ALambdaS924S0100000_40(callBack, 145), 42)));
                    C147L c147l2 = c147l;
                    FeedVoipShareViewModel$startSyncAwemeActivityInfo$2 feedVoipShareViewModel$startSyncAwemeActivityInfo$2 = c147l2.g;
                    if (feedVoipShareViewModel$startSyncAwemeActivityInfo$2 != null && (transmitHandler2 = c147l2.f) != null) {
                        transmitHandler2.postDelayed(feedVoipShareViewModel$startSyncAwemeActivityInfo$2, 60000L);
                    }
                }
            };
            c147l.g = r0;
            r0.run();
        }
        this.K = c147l;
    }

    @Override // X.InterfaceC202564147r
    public final C1ISL UR(Aweme aweme, boolean z) {
        String aid;
        String str = "";
        if (z) {
            C147L c147l = this.K;
            if (c147l != null) {
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    str = aid;
                }
                c147l.b = str;
            }
        } else {
            C147L c147l2 = this.K;
            if (c147l2 != null) {
                c147l2.b = "";
                c147l2.c = "";
            }
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        return new FeedShareVideoPlayerManager$getVoiceTraitListener$1();
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment
    public final void WV(User user, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && user != null && user.isLive()) {
            FeedShareCommandViewModel feedShareCommandViewModel = this.C;
            if (feedShareCommandViewModel != null) {
                feedShareCommandViewModel.al1(new FeedShareAwemeSimpleInfo(Long.valueOf(user.roomId), 101), UV(), new ALambdaS513S0200000_40(this, user, 28));
                return;
            }
            return;
        }
        fW(user);
    }

    public final void dW(int i, int i2) {
        String aid;
        View view;
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        if (anonymousClass1478 != null) {
            anonymousClass1478.LJIILLIIL(i, i2);
        }
        if (i != 3 && i != 5) {
            return;
        }
        if (this.f10205O && (view = this.P) != null) {
            view.setBackgroundResource(R.color.ConstBGInverse);
        }
        if (this.E) {
            return;
        }
        if (this.B) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            IPlayerManager iPlayerManager = C1681600tkh.LIZ;
            if (iPlayerManager != null) {
                iPlayerManager.setSpeed(AnonymousClass1477.C);
            }
            if (AnonymousClass1477.B) {
                AnonymousClass1479 anonymousClass1479 = this.M;
                anonymousClass1479.getFeedContext();
                anonymousClass1479.feedPlayerContext().LJJIII();
            }
            if (AnonymousClass1477.E != 0) {
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    aid = currentAweme.getAid();
                } else {
                    aid = null;
                }
                C1656760t6d c1656760t6d = new C1656760t6d("homepage_hot", aid, AnonymousClass1477.E);
                c1656760t6d.LJ = true;
                EventBusWrapper.post(c1656760t6d);
            }
        }
        this.E = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // X.C148R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long db(com.ss.android.ugc.aweme.feed.model.Aweme r12, boolean r13) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r5 = "FeedVoipShareFragmentTag_"
            java.lang.String r0 = "getProcessAudioAddr"
            X.C147P.LIZ(r5, r0)
            X.1478 r0 = r11.f10204J
            r6 = 0
            if (r0 == 0) goto Ld8
            long r2 = r0.LJIILJJIL()
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lda
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "processAudioAddr: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 3
            java.lang.String r0 = "FeedLiveShare"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logExcludePoorDevice(r1, r0, r4)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L31:
            java.lang.String r7 = ""
            r6 = 0
            if (r13 == 0) goto Lce
            X.147L r8 = r11.K
            if (r8 == 0) goto L45
            if (r12 == 0) goto L42
            java.lang.String r4 = r12.getAid()
            if (r4 != 0) goto L43
        L42:
            r4 = r7
        L43:
            r8.b = r4
        L45:
            X.1478 r4 = r11.f10204J
            if (r4 == 0) goto Lcc
            java.lang.String r10 = r4.getRoomId()
        L4d:
            X.147T r4 = new X.147T
            r4.<init>()
            r4.LIZIZ(r11)
            java.lang.String r8 = "fs_audio_pointer"
            r4.LIZJ(r8)
            java.lang.String r9 = "event_type"
            java.lang.String r8 = "set"
            r4.LIZ(r8, r9)
            java.lang.String r9 = "event_module"
            java.lang.String r8 = "audio_pointer"
            r4.LIZ(r8, r9)
            java.lang.String r8 = "audio_pointer_address_o"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r4.LIZ(r2, r8)
            java.lang.String r3 = "audio_pointer_address"
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            r4.LIZ(r2, r3)
            com.ss.android.ugc.aweme.profile.model.User r2 = X.C10W6.LIZJ()
            java.lang.String r3 = r2.getUid()
            java.lang.String r2 = "user_id"
            r4.LIZ(r3, r2)
            if (r10 == 0) goto L8a
            r7 = r10
        L8a:
            java.lang.String r2 = "room_id"
            r4.LIZ(r7, r2)
            com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService r2 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl.LJIIL()
            com.ss.android.ugc.aweme.feedliveshare.api.service.IFsMonitorService r2 = r2.LJI()
            if (r2 == 0) goto L9c
            r2.monitor(r4)
        L9c:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "getProcessAudioAddrcurrentAwemeId: "
            r3.append(r2)
            X.1479 r2 = r11.M
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.getCurrentAweme()
            if (r2 == 0) goto Lb1
            java.lang.String r6 = r2.getAid()
        Lb1:
            r3.append(r6)
            java.lang.String r2 = " isPrepared: "
            r3.append(r2)
            r3.append(r13)
            java.lang.String r2 = " processAudioAddr: "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            X.C147P.LIZ(r5, r2)
            return r0
        Lcc:
            r10 = r6
            goto L4d
        Lce:
            X.147L r4 = r11.K
            if (r4 == 0) goto L45
            r4.b = r7
            r4.c = r7
            goto L45
        Ld8:
            r2 = 0
        Lda:
            r0 = r2
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment.db(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):long");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        boolean z2 = false;
        if (arguments != null) {
            z = arguments.getBoolean("is_sharing");
        } else {
            z = false;
        }
        this.N = z;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getString("enter_from");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated mIsSharing = ");
        sb.append(this.N);
        C147P.LIZ("FeedVoipShareFragmentTag_", StringBuilderCache.release(sb));
        super.onViewCreated(view, bundle);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z2 = arguments3.getBoolean("is_transparent_bg");
        }
        this.f10205O = z2;
        if (z2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
            this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.color.Transparent);
            }
        }
        if (!this.N) {
            EventBusWrapper.post(new C777350UUo(null, Integer.valueOf(FeedLiveShareConstants$FeedShareRequestActionType.SYNC.getValue()), null, null, 14));
        }
        AnonymousClass1478 anonymousClass1478 = this.f10204J;
        if (anonymousClass1478 != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
            anonymousClass1478.LJIIIIZZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, activity, UV());
        }
    }
}
