package com.ss.android.ugc.aweme.im.shareflip;

import X.C098S;
import X.C0FF8;
import X.C1025120cfr;
import X.C1082720eAl;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.C1350640l8t;
import X.C1655810t56;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1841960xvL;
import X.C1849320y7D;
import X.C1849430y7O;
import X.C1866710yZG;
import X.C193E;
import X.C19ZV;
import X.C2248961CtX;
import X.C318800CUx;
import X.C792950Uws;
import X.C997020bwX;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC2247911Crq;
import X.InterfaceC559030LpS;
import Y.AConsumerS135S0100000_48;
import Y.AObserverS271S0100000_42;
import Y.AObserverS393S0200000_24;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipManager;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipManager$ptyHandler$2$1;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.IMShortcutShareInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class IMShareIconFlipPresenter extends C1348700l5l implements InterfaceC2247911Crq {
    public static final List<String> E = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"share_flip_type", "share_flip_trigger", "share_flip_conversation_id", "is_red_packet_show"});
    public String A;
    public boolean B;
    public boolean C;
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 476));
    public Disposable u;
    public WeakReference<FeedItemFragmentVM> v;
    public Drawable w;
    public Pair<String, ? extends List<? extends IMContact>> x;
    public String y;
    public String z;

    public final RemoteImageView LJJJIL() {
        C1350640l8t c1350640l8tLLJI;
        C19ZV c19zvLJJJJI = LJJJJI(this.g);
        if (c19zvLJJJJI != null && (c1350640l8tLLJI = c19zvLJJJJI.LLJI()) != null) {
            return c1350640l8tLLJI.image();
        }
        return null;
    }

    public final String LJJJJIZL() {
        String aid;
        Aweme aweme;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return C1849430y7O.LIZ("IMShareIconFlipPresenter", aid);
    }

    public final TextView LJJJJJL() {
        C1350640l8t c1350640l8tLLJI;
        C19ZV c19zvLJJJJI = LJJJJI(this.g);
        if (c19zvLJJJJI != null && (c1350640l8tLLJI = c19zvLJJJJI.LLJI()) != null) {
            return c1350640l8tLLJI.countText();
        }
        return null;
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C2248961CtX.LIZJ(LJJJJIZL(), FeedImQuickShareBtnShowState.UNBIND, -1, null);
        IMShareIconFlipManager.LIZIZ(this);
        EventBusWrapper.unregister(this);
        LJJJJLL();
    }

    @Override // X.InterfaceC2247911Crq
    public final JSONObject LJIJ() throws JSONException {
        Double dValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", true);
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
                dValueOf = Double.valueOf(aweme4.lowActiveRecommendShareScoreRate);
            } else {
                dValueOf = null;
            }
            jSONObject.put("share_rate", dValueOf);
            VideoItemParams videoItemParams2 = this.g;
            if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
                numValueOf = Integer.valueOf(aweme3.getGuideBtnType());
            } else {
                numValueOf = null;
            }
            jSONObject.put("guide_btn_type", numValueOf);
            VideoItemParams videoItemParams3 = this.g;
            if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                numValueOf2 = Integer.valueOf(aweme2.recallType);
            } else {
                numValueOf2 = null;
            }
            jSONObject.put("share_btn_recall_type", numValueOf2);
            VideoItemParams videoItemParams4 = this.g;
            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null) {
                str = aweme.shareRecExtra;
            } else {
                str = null;
            }
            jSONObject.put("share_rec_extra", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha159.ims42", "gjsonres", "org/json/JSONException", ProfileManager.VERSION);
            IMLog2.LJFF(IMModuleTag.SHARE_ICON_FLIP, e);
            return null;
        }
    }

    public final Map<String, String> LJJJJ() {
        String str;
        List<? extends IMContact> second;
        IMContact iMContact;
        if (!this.C) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, ? extends List<? extends IMContact>> pair = this.x;
        if (pair != null && (second = pair.getSecond()) != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.firstOrNull((List) second)) != null) {
            linkedHashMap.put("share_flip_conversation_id", C1841960xvL.LIZIZ(iMContact));
        }
        String str2 = this.A;
        if (str2 != null) {
            linkedHashMap.put("share_flip_type", str2);
        }
        String str3 = this.z;
        if (str3 != null) {
            linkedHashMap.put("share_flip_trigger", str3);
        }
        if (this.B) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_red_packet_show", str);
        return linkedHashMap;
    }

    public final void LJJJJLL() {
        Aweme aweme;
        String aid;
        C19ZV c19zvLJJJJI;
        FeedParam feedParamLJJ;
        HashMap<String, String> map;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (map = feedParamLJJ.logExtra) != null) {
            CollectionsKt__MutableCollectionsKt.removeAll(map.entrySet(), new Function1<Map.Entry<? extends String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter$reset$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Set setEmptySet;
                    Map.Entry<? extends String, ? extends String> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Map<String, String> mapLJJJJ = this.this$0.LJJJJ();
                    if (mapLJJJJ == null || (setEmptySet = ((LinkedHashMap) mapLJJJJ).keySet()) == null) {
                        setEmptySet = SetsKt__SetsKt.emptySet();
                    }
                    return Boolean.valueOf(setEmptySet.contains(it.getKey()));
                }
            });
        }
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.C = false;
        this.B = false;
        this.v = null;
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u = null;
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (aid = aweme.getAid()) != null && (c19zvLJJJJI = LJJJJI(this.g)) != null) {
            c19zvLJJJJI.LJLJI(aid, null);
        }
    }

    public final C19ZV LJJJJI(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) == null) {
            return null;
        }
        return (C19ZV) interfaceC1669210tQiLIZ.getAbility(C19ZV.class);
    }

    @Subscribe
    public final void onShareIconFlipBackEvent(C997020bwX event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && this.C) {
            LJJJJLL();
            IMLog2.LJIIJ(IMModuleTag.SHARE_ICON_FLIP, "ShareIconFlipBackEvent", null);
        }
    }

    @Subscribe
    public final void onSharePanelCloseEvent(C318800CUx event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && this.C) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS879S0100000_48(this, 321));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        final FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        final C1025120cfr c1025120cfr = (C1025120cfr) fragment;
        C792950Uws.LIZIZ(feedItemFragmentVM.b, fragment, this.f, new Observer() { // from class: X.1CtV
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int iIntValue;
                Pair pair;
                String aid;
                String eventType;
                String str;
                Aweme aweme;
                Object obj2 = null;
                if (((Boolean) obj).booleanValue()) {
                    IMShareIconFlipPresenter iMShareIconFlipPresenter = this;
                    FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                    Fragment fragment2 = c1025120cfr;
                    iMShareIconFlipPresenter.getClass();
                    EventBusWrapper.register(iMShareIconFlipPresenter);
                    if (C2248961CtX.LIZ(iMShareIconFlipPresenter.LJJJJIZL())) {
                        C2248951CtW c2248951CtW = (C2248951CtW) ((LinkedHashMap) C2248961CtX.LIZ).get(iMShareIconFlipPresenter.LJJJJIZL());
                        if (c2248951CtW != null && (pair = TuplesKt.to(c2248951CtW.LIZJ, c2248951CtW.LIZIZ)) != null) {
                            VideoItemParams videoItemParams = iMShareIconFlipPresenter.g;
                            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            VideoItemParams videoItemParams2 = iMShareIconFlipPresenter.g;
                            if (videoItemParams2 != null) {
                                eventType = videoItemParams2.getEventType();
                            } else {
                                eventType = null;
                            }
                            Map map = (Map) pair.getSecond();
                            if (map != null) {
                                obj2 = map.get("share_flip_type");
                            }
                            boolean z = !Intrinsics.areEqual(obj2, "user");
                            Map map2 = (Map) pair.getSecond();
                            if (map2 == null || (str = (String) map2.get("share_flip_trigger")) == null) {
                                str = "enter_page";
                            }
                            iMShareIconFlipPresenter.LIZLLL(aid, eventType, str, z, false);
                            return;
                        }
                        return;
                    }
                    String str2 = IMShareIconFlipManager.LIZ;
                    IMLog2.LJIIJ(IMModuleTag.SHARE_ICON_FLIP, "init register pitaya", null);
                    if (!IMShareIconFlipManager.LIZJ) {
                        IMShareIconFlipManager.LIZJ = true;
                        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.1Crr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IPitayaCore core = PitayaCoreFactory.getCore(IMShareIconFlipManager.LIZ);
                                String str3 = IMShareIconFlipManager.LIZ;
                                core.registerMessageHandler("im_share_icon_flip", (IMShareIconFlipManager$ptyHandler$2$1) IMShareIconFlipManager.LIZLLL.getValue());
                            }
                        });
                    }
                    ((ArrayList) IMShareIconFlipManager.LIZIZ).add(new WeakReference(iMShareIconFlipPresenter));
                    iMShareIconFlipPresenter.v = new WeakReference<>(feedItemFragmentVM2);
                    Integer numLJFF = IMShareIconFlipExp.LIZ().LJFF();
                    if (numLJFF != null) {
                        iIntValue = numLJFF.intValue();
                    } else {
                        iIntValue = 16;
                    }
                    iMShareIconFlipPresenter.u = Observable.timer(RangesKt___RangesKt.coerceAtLeast(iIntValue - 1, 0), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS256S0300000_33(feedItemFragmentVM2, fragment2, iMShareIconFlipPresenter, 10), 36));
                    return;
                }
                IMShareIconFlipPresenter iMShareIconFlipPresenter2 = this;
                iMShareIconFlipPresenter2.getClass();
                IMShareIconFlipManager.LIZIZ(iMShareIconFlipPresenter2);
                EventBusWrapper.unregister(iMShareIconFlipPresenter2);
                Disposable disposable = iMShareIconFlipPresenter2.u;
                if (disposable != null) {
                    disposable.dispose();
                }
                iMShareIconFlipPresenter2.u = null;
                NoticeSessionUtilsKt.runOnMain(iMShareIconFlipPresenter2, new ALambdaS864S0100000_33(iMShareIconFlipPresenter2, 475));
            }
        });
        feedItemFragmentVM.O4.observe(fragment, new AObserverS271S0100000_42(this, 45));
        feedItemFragmentVM.P3.observe(fragment, new AObserverS271S0100000_42(this, 46));
        Integer numLJFF = IMShareIconFlipExp.LIZ().LJFF();
        QContext qContext = getQContext();
        if (numLJFF != null) {
            numLJFF.intValue();
            ((C1655810t56) qContext.vmOfFragment(C1655810t56.class, fragment)).b.observe(fragment, new AObserverS393S0200000_24(this, numLJFF, 6));
        }
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        IFeedDataContext iFeedDataContextFeedDataContext;
        int currentPosition;
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = ((VideoItemParams) qModel).mFeedContext;
            if (interfaceC1659530tB6 != null) {
                iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
            } else {
                iFeedDataContextFeedDataContext = null;
            }
            if (iFeedDataContextFeedDataContext != null) {
                currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
            } else {
                currentPosition = -1;
            }
            C2248961CtX.LIZIZ(currentPosition);
        }
    }

    public static void LJJJJL(String str, String str2) {
        if (str == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_id", str);
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("action", "complete");
        C1866710yZG.LJFF("im_share_guide_video_play_event", c1849320y7D.builder());
    }

    public static void LJJJJLI(String str, String str2) {
        if (str == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_id", str);
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJI(IMShareIconFlipExp.LIZ().LJFF(), "play_x_s");
        c1849320y7D.LJJIFFI("action", "play_x_s");
        C1866710yZG.LJFF("im_share_guide_video_play_event", c1849320y7D.builder());
    }

    @Override // X.InterfaceC2247911Crq
    public final boolean LJIL(String aid, String eventType) {
        String aid2;
        String eventType2;
        Boolean boolValueOf;
        Aweme aweme;
        Aweme aweme2;
        Integer numValueOf;
        Aweme aweme3;
        Aweme aweme4;
        VideoItemParams videoItemParams;
        Aweme aweme5;
        String strJoinToString$default;
        String eventType3;
        String eventType4;
        String aid3;
        Aweme aweme6;
        Aweme aweme7;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (aweme7 = videoItemParams2.getAweme()) != null) {
            aid2 = aweme7.getAid();
        } else {
            aid2 = null;
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_ICON_FLIP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            sb.append(aid);
            sb.append(", cur: ");
            VideoItemParams videoItemParams3 = this.g;
            if (videoItemParams3 != null && (aweme6 = videoItemParams3.getAweme()) != null) {
                aid3 = aweme6.getAid();
            } else {
                aid3 = null;
            }
            sb.append(aid3);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (this.C) {
            IMLog2.LJIIJ(IMModuleTag.SHARE_ICON_FLIP, "showed", null);
            return false;
        }
        VideoItemParams videoItemParams4 = this.g;
        if (videoItemParams4 != null) {
            eventType2 = videoItemParams4.getEventType();
        } else {
            eventType2 = null;
        }
        if (!Intrinsics.areEqual(eventType, eventType2)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_ICON_FLIP;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("eventType: ");
            sb2.append(eventType);
            sb2.append(", cur: ");
            VideoItemParams videoItemParams5 = this.g;
            if (videoItemParams5 != null) {
                eventType4 = videoItemParams5.getEventType();
            } else {
                eventType4 = null;
            }
            sb2.append(eventType4);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        if (!AccountProxyService.get().userService().isLogin()) {
            return false;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getFeedRecommendShareSwitch() != 0) {
            return false;
        }
        List<String> listLIZJ = IMShareIconFlipExp.LIZ().LIZJ();
        if (listLIZJ != null) {
            VideoItemParams videoItemParams6 = this.g;
            if (videoItemParams6 != null) {
                eventType3 = videoItemParams6.getEventType();
            } else {
                eventType3 = null;
            }
            boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(listLIZJ, eventType3));
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZ(boolValueOf)) {
            IMModuleTag iMModuleTag3 = IMModuleTag.SHARE_ICON_FLIP;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("eventType: ");
            sb3.append(eventType);
            sb3.append(", allow: ");
            List<String> listLIZJ2 = IMShareIconFlipExp.LIZ().LIZJ();
            if (listLIZJ2 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZJ2, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(239), 31, null);
            } else {
                strJoinToString$default = null;
            }
            sb3.append(strJoinToString$default);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return false;
        }
        VideoItemParams videoItemParams7 = this.g;
        if (videoItemParams7 != null) {
            aweme = videoItemParams7.getAweme();
        } else {
            aweme = null;
        }
        if (C193E.LIZIZ(aweme)) {
            IMLog2.LJIIJ(IMModuleTag.SHARE_ICON_FLIP, "广告", null);
            return false;
        }
        VideoItemParams videoItemParams8 = this.g;
        if (videoItemParams8 != null) {
            aweme2 = videoItemParams8.getAweme();
        } else {
            aweme2 = null;
        }
        if (CoCreatorUtils.LJI(aweme2) != -1) {
            IMLog2.LJIIJ(IMModuleTag.SHARE_ICON_FLIP, "共创", null);
            return false;
        }
        if (ImDebugShareBtnSetting.LIZJ()) {
            IMLog2.LJIIJ(IMModuleTag.SHARE_ICON_FLIP, "忽略类型", null);
            return true;
        }
        VideoItemParams videoItemParams9 = this.g;
        if (videoItemParams9 != null && (aweme4 = videoItemParams9.getAweme()) != null && aweme4.getGuideBtnType() == 12 && (videoItemParams = this.g) != null && (aweme5 = videoItemParams.getAweme()) != null && aweme5.recallType > 0) {
            return true;
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.SHARE_ICON_FLIP;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("guideBtnType: ");
        VideoItemParams videoItemParams10 = this.g;
        if (videoItemParams10 != null && (aweme3 = videoItemParams10.getAweme()) != null) {
            numValueOf = Integer.valueOf(aweme3.getGuideBtnType());
        } else {
            numValueOf = null;
        }
        sb4.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
        return false;
    }

    @Override // X.InterfaceC2247911Crq
    public final void LIZLLL(final String str, final String str2, final String trigger, boolean z, final boolean z2) {
        final Aweme aweme;
        Integer numValueOf;
        List<Long> list;
        Long l;
        final String string;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (str == null || str2 == null) {
            return;
        }
        if (z) {
            String strLIZLLL = IMShareIconFlipExp.LIZ().LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "icon";
            }
            Drawable drawable = this.w;
            if (drawable != null) {
                LJJJJZ(str, str2, trigger, strLIZLLL, new ALambdaS573S0200000_48(this, drawable, 54), z2);
                return;
            }
            String strLJ = IMShareIconFlipExp.LIZ().LJ();
            if (strLJ != null && strLJ.length() != 0) {
                ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJ));
                final String str3 = strLIZLLL;
                ConsumerC consumerC = new ConsumerC() { // from class: X.1CtZ
                    @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                    public final void accept(Object obj) {
                        Bitmap bitmap = (Bitmap) obj;
                        if (bitmap == null) {
                            IMShareIconFlipPresenter iMShareIconFlipPresenter = this.LIZ;
                            iMShareIconFlipPresenter.LJJJJZ(str, str2, trigger, str3, new ALambdaS879S0100000_48(iMShareIconFlipPresenter, 323), z2);
                            return;
                        }
                        this.LIZ.w = new BitmapDrawable(bitmap);
                        IMShareIconFlipPresenter iMShareIconFlipPresenter2 = this.LIZ;
                        iMShareIconFlipPresenter2.LJJJJZ(str, str2, trigger, str3, new ALambdaS879S0100000_48(iMShareIconFlipPresenter2, 324), z2);
                    }
                };
                imFrescoUtils.getClass();
                ImFrescoUtils.LIZLLL(0, 0, consumerC, urlModel, "IMShareIconFlipPresenter");
                return;
            }
            LJJJJZ(str, str2, trigger, strLIZLLL, new ALambdaS879S0100000_48(this, 322), z2);
            return;
        }
        VideoItemParams videoItemParams = this.g;
        ArrayList arrayList = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        final Function1<Pair<? extends String, ? extends List<? extends IMContact>>, Unit> function1 = new Function1<Pair<? extends String, ? extends List<? extends IMContact>>, Unit>() { // from class: com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter$showAvatarType$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
            /* JADX WARN: Type inference failed for: r5v1, types: [X.1Cta] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlin.Pair<? extends java.lang.String, ? extends java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r13) {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter$showAvatarType$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        if (aweme == null) {
            C1082720eAl.LIZ(aweme, function1);
            return;
        }
        IMShortcutShareInfo iMShortcutShareInfo = aweme.imShortcutShareInfo;
        if (iMShortcutShareInfo != null && (numValueOf = Integer.valueOf(iMShortcutShareInfo.recGroupType)) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
            IMShortcutShareInfo iMShortcutShareInfo2 = aweme.imShortcutShareInfo;
            if (iMShortcutShareInfo2 != null && (list = iMShortcutShareInfo2.recGroupIdList) != null && (l = (Long) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (string = l.toString()) != null && string.length() != 0) {
                C1723450uqC.LIZ().LJIIJJI(0L, new IRequestListener<Conversation>() { // from class: X.0y4H
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C1082720eAl.LIZ(aweme, function1);
                        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GroupFeedImShareGuideDisplay get conversation ");
                        sb.append(string);
                        sb.append(" fail");
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        if (conversation2 == null) {
                            C1082720eAl.LIZ(aweme, function1);
                            return;
                        }
                        IMContact iMContactLIZIZ = C1748520vUd.LIZIZ(conversation2, "GroupFeedImShareGuideDisplay");
                        if (iMContactLIZIZ != null && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation2) && !C1711230uWU.LIZLLL(conversation2.getMember())) {
                            function1.invoke(TuplesKt.to("rec_group", CollectionsKt__CollectionsJVMKt.listOf(iMContactLIZIZ)));
                        } else {
                            C1082720eAl.LIZ(aweme, function1);
                        }
                    }
                }, string);
                return;
            } else {
                C1082720eAl.LIZ(aweme, function1);
                return;
            }
        }
        if (aweme.isImSharedUidRec == 1 && C1748690vUu.LIZIZ(aweme.imSharedUidList)) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LJ = "RemoteFeedImShareGuideDisplayV2-tryShowByAweme";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            List<Long> list2 = aweme.imSharedUidList;
            if (list2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Long) it.next()).toString());
                }
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZJ = arrayList;
            IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS497S0200000_24(aweme, (Aweme) function1, (Function1<? super Pair<String, ? extends List<? extends IMContact>>, Unit>) 119));
            return;
        }
        C1082720eAl.LIZ(aweme, function1);
    }

    public final void LJJJJZ(String str, String str2, final String str3, final String str4, final Function0 function0, final boolean z) {
        if (!LJIL(str, str2)) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter$showWithAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String string;
                int currentPosition;
                String aid;
                String eventType;
                String str5;
                Aweme aweme;
                List<? extends IMContact> second;
                IMContact iMContact;
                String strLIZIZ;
                Aweme aweme2;
                Long lValueOf;
                Aweme aweme3;
                AwemeStatistics statistics;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                IFeedDataContext iFeedDataContextFeedDataContext;
                VideoItemParams videoItemParams;
                FeedParam feedParamLJJ;
                HashMap<String, String> map;
                CharSequence text;
                IMShareIconFlipPresenter iMShareIconFlipPresenter = this.this$0;
                iMShareIconFlipPresenter.C = true;
                iMShareIconFlipPresenter.A = str4;
                iMShareIconFlipPresenter.z = str3;
                TextView textViewLJJJJJL = iMShareIconFlipPresenter.LJJJJJL();
                String aid2 = null;
                if (textViewLJJJJJL != null && (text = textViewLJJJJJL.getText()) != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                iMShareIconFlipPresenter.y = string;
                Map<String, String> mapLJJJJ = this.this$0.LJJJJ();
                if (mapLJJJJ != null && (videoItemParams = this.this$0.g) != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (map = feedParamLJJ.logExtra) != null) {
                    map.putAll(mapLJJJJ);
                }
                IMModuleTag iMModuleTag = IMModuleTag.SHARE_ICON_FLIP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realShow: ");
                sb.append(z);
                sb.append(", trigger: ");
                sb.append(str3);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (z) {
                    String strLJJJJIZL = this.this$0.LJJJJIZL();
                    FeedImQuickShareBtnShowState feedImQuickShareBtnShowState = FeedImQuickShareBtnShowState.SHOWN;
                    VideoItemParams videoItemParams2 = this.this$0.g;
                    if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
                        currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
                    } else {
                        currentPosition = -1;
                    }
                    C2248961CtX.LIZJ(strLJJJJIZL, feedImQuickShareBtnShowState, currentPosition, MapsKt__MapsKt.mapOf(TuplesKt.to("share_flip_type", str4), TuplesKt.to("share_flip_trigger", str3)));
                    String str6 = IMShareIconFlipManager.LIZ;
                    IMShareIconFlipManager.LIZIZ(this.this$0);
                    IMShareIconFlipPresenter iMShareIconFlipPresenter2 = this.this$0;
                    String strValueOf = iMShareIconFlipPresenter2.y;
                    if (strValueOf == null) {
                        VideoItemParams videoItemParams3 = iMShareIconFlipPresenter2.g;
                        if (videoItemParams3 != null && (aweme3 = videoItemParams3.getAweme()) != null && (statistics = aweme3.getStatistics()) != null) {
                            lValueOf = Long.valueOf(statistics.getShareCount());
                        } else {
                            lValueOf = null;
                        }
                        strValueOf = String.valueOf(lValueOf);
                    }
                    int i = FeedShareFlipAnimationHelper.LIZIZ;
                    RemoteImageView remoteImageViewLJJJIL = this.this$0.LJJJIL();
                    TextView textViewLJJJJJL2 = this.this$0.LJJJJJL();
                    VideoItemParams videoItemParams4 = this.this$0.g;
                    if (videoItemParams4 != null && (aweme2 = videoItemParams4.getAweme()) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    FeedShareFlipAnimationHelper.LIZ(remoteImageViewLJJJIL, textViewLJJJJJL2, aid, strValueOf, false, new ALambdaS879S0100000_48(function0, (Function0<Unit>) 325), null);
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    IMShareIconFlipPresenter iMShareIconFlipPresenter3 = this.this$0;
                    String str7 = str4;
                    String str8 = str3;
                    Pair<String, ? extends List<? extends IMContact>> pair = iMShareIconFlipPresenter3.x;
                    if (pair != null && (second = pair.getSecond()) != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.firstOrNull((List) second)) != null && (strLIZIZ = C1841960xvL.LIZIZ(iMContact)) != null) {
                        ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("share_flip_conversation_id", strLIZIZ);
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("share_flip_type", str7);
                    c1849320y7D.LJJIFFI("share_flip_trigger", str8);
                    VideoItemParams videoItemParams5 = iMShareIconFlipPresenter3.g;
                    if (videoItemParams5 != null) {
                        eventType = videoItemParams5.getEventType();
                    } else {
                        eventType = null;
                    }
                    c1849320y7D.LJJIFFI("enter_from", eventType);
                    VideoItemParams videoItemParams6 = iMShareIconFlipPresenter3.g;
                    if (videoItemParams6 != null && (aweme = videoItemParams6.getAweme()) != null) {
                        aid2 = aweme.getAid();
                    }
                    c1849320y7D.LJJIFFI("group_id", aid2);
                    if (iMShareIconFlipPresenter3.B) {
                        str5 = ProfileManager.VERSION;
                    } else {
                        str5 = "0";
                    }
                    c1849320y7D.LJJIFFI("is_red_packet_show", str5);
                    C1866710yZG.LJFF("show_more_button_flip_portrait", c1849320y7D.builder());
                } else {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
