package kotlin.jvm.internal;

import O.O;
import X.C0HHR;
import X.C1036920cyt;
import X.C1072380du5;
import X.C1421605ad;
import X.C1656390t62;
import X.C1658270t94;
import X.C1658820t9x;
import X.C1664560tJD;
import X.C1669410tR2;
import X.C16EO;
import X.C1972707hK;
import X.C840710Wri;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668290tPE;
import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchMultiBarModel;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabSpeedHelper;
import com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayAudioManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS116S0201000_24 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS116S0201000_24 aLambdaS116S0201000_24) {
        ((MultipleImagesPreviewModule) aLambdaS116S0201000_24.l1).LJJIJIIJI((ImageModel) aLambdaS116S0201000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS116S0201000_24 aLambdaS116S0201000_24) {
        C1036920cyt c1036920cyt = ((MultipleImagesPreviewModule) aLambdaS116S0201000_24.l1).n;
        if (c1036920cyt != null) {
            int i = aLambdaS116S0201000_24.i2;
            ImageModel newImage = (ImageModel) aLambdaS116S0201000_24.l0;
            Intrinsics.checkNotNullParameter(newImage, "newImage");
            C1421605ad c1421605ad = c1036920cyt.LIZJ;
            if (c1421605ad != null && i >= 0 && i < ((ArrayList) c1421605ad.d).size()) {
                ((ArrayList) c1421605ad.d).set(i, newImage);
                c1421605ad.notifyItemChanged(i);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS116S0201000_24 aLambdaS116S0201000_24) {
        LifecycleOwner lifecycleOwnerActivity;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = (FeedSearchBaseBarPresenter) aLambdaS116S0201000_24.l1;
        FeedPlayListener feedPlayListener = feedSearchBaseBarPresenter.L;
        FeedPlayContextObserver feedPlayContextObserver = null;
        if (feedPlayListener != null) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = feedSearchBaseBarPresenter.LJJIZ().mFeedContext;
            if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                feedPlayerContext2.removeObserverForever(feedPlayListener);
            }
            feedSearchBaseBarPresenter.L = null;
        }
        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = (FeedSearchBaseBarPresenter) aLambdaS116S0201000_24.l1;
        AObjectS80S0200000_24 aObjectS80S0200000_24 = feedSearchBaseBarPresenter2.M;
        if (aObjectS80S0200000_24 != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJZI(aObjectS80S0200000_24);
            feedSearchBaseBarPresenter2.M = null;
        }
        int i = aLambdaS116S0201000_24.i2;
        if (i == 3 || i == 5) {
            FeedSearchBaseBarPresenter feedSearchBaseBarPresenter3 = (FeedSearchBaseBarPresenter) aLambdaS116S0201000_24.l1;
            AObjectS80S0200000_24 aObjectS80S0200000_242 = new AObjectS80S0200000_24((Aweme) aLambdaS116S0201000_24.l0, feedSearchBaseBarPresenter3, 10);
            if (ViewLeakFixV3.LIZ()) {
                if (feedSearchBaseBarPresenter3.LJJJ()) {
                    lifecycleOwnerActivity = feedSearchBaseBarPresenter3.LJJIZ().feedItemFragment;
                } else {
                    lifecycleOwnerActivity = null;
                }
            } else {
                lifecycleOwnerActivity = feedSearchBaseBarPresenter3.getQContext().activity();
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJIZL(lifecycleOwnerActivity, aObjectS80S0200000_242);
            feedSearchBaseBarPresenter3.M = aObjectS80S0200000_242;
        }
        final FeedSearchBaseBarPresenter feedSearchBaseBarPresenter4 = (FeedSearchBaseBarPresenter) aLambdaS116S0201000_24.l1;
        final int i2 = aLambdaS116S0201000_24.i2;
        if (i2 == 1 || i2 == 5) {
            final Aweme aweme = (Aweme) aLambdaS116S0201000_24.l0;
            feedPlayContextObserver = new FeedPlayContextObserver() { // from class: X.0mPC
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i3) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i3) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam param) {
                    SearchMultiBarModel searchMultiBarModel;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual(param.getId(), aweme.getAid()) && ViewExtensionsKt.isVisibile(feedSearchBaseBarPresenter4.getView()) && (searchMultiBarModel = feedSearchBaseBarPresenter4.D) != null) {
                        searchMultiBarModel.LIZ++;
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam param) {
                    long jLongValue;
                    Long l;
                    FeedSearchBaseBarPresenter feedSearchBaseBarPresenter5;
                    SearchMultiBarModel searchMultiBarModel;
                    List<Integer> list;
                    int i3;
                    Integer numPrevious;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual(param.LIZJ(), aweme.getAid()) && ViewExtensionsKt.isVisibile(feedSearchBaseBarPresenter4.getView())) {
                        int i4 = i2;
                        long jLJFF = (long) ((param.LJFF() * param.LIZLLL()) / 100.0d);
                        if (i4 != 1) {
                            if (i4 == 5 && (searchMultiBarModel = (feedSearchBaseBarPresenter5 = feedSearchBaseBarPresenter4).D) != null && searchMultiBarModel.LJFF && (list = searchMultiBarModel.LJII) != null && (i3 = searchMultiBarModel.LIZIZ) < list.size()) {
                                List<Integer> listSubList = list.subList(i3, list.size());
                                long jLIZLLL = jLJFF + (searchMultiBarModel.LIZ * param.LIZLLL());
                                ListIterator<Integer> listIterator = listSubList.listIterator(listSubList.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        numPrevious = listIterator.previous();
                                        if (jLIZLLL >= numPrevious.intValue()) {
                                            break;
                                        }
                                    } else {
                                        numPrevious = null;
                                        break;
                                    }
                                }
                                Integer num = numPrevious;
                                if (num != null) {
                                    int iIntValue = num.intValue();
                                    if (System.currentTimeMillis() - searchMultiBarModel.LIZJ >= 9000) {
                                        CommentService.LIZ.getClass();
                                        if (CommentServiceImpl.LLLL().LLJZ(feedSearchBaseBarPresenter5.getQContext().activity())) {
                                            searchMultiBarModel.LJ = 1;
                                            feedSearchBaseBarPresenter5.f10045O = true;
                                        } else {
                                            feedSearchBaseBarPresenter5.LJJLIIJ(feedSearchBaseBarPresenter5.LJJLJ() + 1, 1);
                                        }
                                    }
                                    searchMultiBarModel.LIZIZ = list.indexOf(Integer.valueOf(iIntValue)) + 1;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        int iLJJLJ = feedSearchBaseBarPresenter4.LJJLJ();
                        List<Long> list2 = feedSearchBaseBarPresenter4.K;
                        if (list2 == null) {
                            return;
                        }
                        long jLongValue2 = 0;
                        Long l2 = (Long) CollectionsKt___CollectionsKt.getOrNull(list2, iLJJLJ);
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLJFF >= jLongValue) {
                            int i5 = iLJJLJ + 1;
                            if (i5 >= list2.size()) {
                                return;
                            }
                            List<Long> list3 = feedSearchBaseBarPresenter4.K;
                            if (list3 != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list3, i5)) != null) {
                                jLongValue2 = l.longValue();
                            }
                            if (jLJFF < jLongValue2) {
                                return;
                            }
                        }
                        int size = list2.size() - 1;
                        for (int i6 = 0; i6 < size; i6++) {
                            if (jLJFF >= list2.get(i6).longValue() && jLJFF < list2.get(i6 + 1).longValue()) {
                                feedSearchBaseBarPresenter4.LJJLIIIJLLLLLLLZ(i6);
                                return;
                            }
                        }
                        if (jLJFF < list2.get(list2.size() - 1).longValue()) {
                            return;
                        }
                        feedSearchBaseBarPresenter4.LJJLIIIJLLLLLLLZ(list2.size() - 1);
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            };
        }
        feedSearchBaseBarPresenter4.L = feedPlayContextObserver;
        if (feedPlayContextObserver != null && (interfaceC1659530tB6 = feedSearchBaseBarPresenter4.LJJIZ().mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(feedPlayContextObserver);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS116S0201000_24 aLambdaS116S0201000_24) throws JSONException {
        String aid;
        String uid;
        Integer numValueOf;
        String str;
        String str2;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        Video video;
        int duration;
        User author;
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS116S0201000_24.l0, aLambdaS116S0201000_24.i2);
        if (f != null) {
            float fFloatValue = f.floatValue();
            PadBottomTabSpeedHelper padBottomTabSpeedHelper = (PadBottomTabSpeedHelper) aLambdaS116S0201000_24.l1;
            FragmentActivity activityP = padBottomTabSpeedHelper.LIZ.getActivityP();
            if (activityP != null) {
                InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
                if (interfaceC1668290tPELJII.LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()) && !interfaceC1668290tPELJII.LLLIIIL(true)) {
                    DuxPopover duxPopover = padBottomTabSpeedHelper.LJ;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("enter_from", padBottomTabSpeedHelper.LIZ.getEnterFrom());
                    jSONObject.put("previous_page", padBottomTabSpeedHelper.LIZ.getEnterFrom());
                    Aweme currentAweme = padBottomTabSpeedHelper.LIZ.getCurrentAweme();
                    String aid2 = null;
                    if (currentAweme != null) {
                        aid = currentAweme.getAid();
                    } else {
                        aid = null;
                    }
                    jSONObject.put("group_id", aid);
                    Aweme currentAweme2 = padBottomTabSpeedHelper.LIZ.getCurrentAweme();
                    if (currentAweme2 != null && (author = currentAweme2.getAuthor()) != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    jSONObject.put("author_id", uid);
                    Aweme currentAweme3 = padBottomTabSpeedHelper.LIZ.getCurrentAweme();
                    if (currentAweme3 != null) {
                        numValueOf = Integer.valueOf(currentAweme3.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("aweme_type", numValueOf);
                    jSONObject.put("enter_method", "bottom_tab");
                    jSONObject.put("to_status", String.valueOf(fFloatValue));
                    Aweme currentAweme4 = padBottomTabSpeedHelper.LIZ.getCurrentAweme();
                    if (currentAweme4 != null && currentAweme4.isStory()) {
                        str = "fast_video";
                    } else {
                        str = "";
                    }
                    jSONObject.put("fast_type", str);
                    jSONObject.put("speed_method", "click");
                    jSONObject.put("speed_position", "bottom_type");
                    FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                    String strLJIIJ = feedPinchService.getSpeedService().LJIIJ(padBottomTabSpeedHelper.LIZ.getCurrentAweme(), padBottomTabSpeedHelper.LIZ.getEnterFrom());
                    if (strLJIIJ != null) {
                        jSONObject.put("ad_type", strLJIIJ);
                    }
                    if (feedPinchService.isPinchStableView(padBottomTabSpeedHelper.LIZ.getActivityP(), padBottomTabSpeedHelper.LIZ.getEnterFrom())) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    jSONObject.put("pinch_zoom", str2);
                    jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(padBottomTabSpeedHelper.LIZ.getCurrentAweme())));
                    Aweme currentAweme5 = padBottomTabSpeedHelper.LIZ.getCurrentAweme();
                    if (currentAweme5 != null && (video = currentAweme5.getVideo()) != null && (duration = video.getDuration()) > 0) {
                        jSONObject.put("item_duration", duration / 1000);
                    }
                    MusicCardExtKt.LIZ(jSONObject, padBottomTabSpeedHelper.LIZ.getCurrentAweme());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", jSONObject, "com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabSpeedHelper", "com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabSpeedHelper", "speedClick", "(F)V", "0");
                    C1656390t62 c1656390t62 = (C1656390t62) ViewModelProviders.of(activityP).get(C1656390t62.class);
                    if (c1656390t62 != null && (nextLiveData = c1656390t62.a) != null) {
                        Aweme currentAweme6 = padBottomTabSpeedHelper.LIZ.getCurrentAweme();
                        if (currentAweme6 != null) {
                            aid2 = currentAweme6.getAid();
                        }
                        nextLiveData.setValue(new Triple<>(aid2, padBottomTabSpeedHelper.LIZ.getEnterFrom(), Float.valueOf(fFloatValue)));
                    }
                    DuxPopover duxPopover2 = padBottomTabSpeedHelper.LJ;
                    if (duxPopover2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                    }
                    DuxToast.showText(activityP, O.C("已切换至", C840710Wri.LIZ(fFloatValue), "倍速播放"), 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS116S0201000_24 aLambdaS116S0201000_24) throws JSONException {
        FragmentActivity fragmentActivity;
        int i;
        boolean z;
        String string;
        String str;
        String aid;
        String uid;
        String str2;
        String str3;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        Video video;
        int duration;
        User author;
        Context context;
        String string2;
        View view;
        String string3;
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS116S0201000_24.l0, aLambdaS116S0201000_24.i2);
        if (f != null) {
            float fFloatValue = f.floatValue();
            C1072380du5 c1072380du5 = (C1072380du5) aLambdaS116S0201000_24.l1;
            C1658270t94 c1658270t94 = c1072380du5.b;
            if (c1658270t94 != null && (fragmentActivity = c1658270t94.LIZ) != null) {
                InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
                if (interfaceC1668290tPELJII.LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()) && !interfaceC1668290tPELJII.LLLIIIL(true)) {
                    DuxPopover duxPopover = c1072380du5.y;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                } else {
                    PinchBgPlayAudioManager pinchBgPlayAudioManager = C1664560tJD.LIZ;
                    if (pinchBgPlayAudioManager.LJIIIIZZ()) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    pinchBgPlayAudioManager.LJIJ(fFloatValue, i);
                    View view2 = c1072380du5.o;
                    if (view2 != null && view2.isClickable()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String aid2 = null;
                    if (!z) {
                        View view3 = c1072380du5.o;
                        if (view3 != null) {
                            Context context2 = c1072380du5.e;
                            if (context2 != null) {
                                string3 = context2.getString(R.string.__res_0x7f112ccc);
                            } else {
                                string3 = null;
                            }
                            view3.setContentDescription(string3);
                        }
                    } else {
                        View view4 = c1072380du5.o;
                        if (view4 != null) {
                            Context context3 = c1072380du5.e;
                            if (context3 != null) {
                                string = context3.getString(R.string.__res_0x7f112ccd, String.valueOf(fFloatValue));
                            } else {
                                string = null;
                            }
                            view4.setContentDescription(string);
                        }
                    }
                    if (C0HHR.LIZIZ(c1072380du5.e) && (context = c1072380du5.e) != null && (string2 = context.getString(R.string.__res_0x7f112cc0, String.valueOf(fFloatValue))) != null && (view = c1072380du5.o) != null) {
                        view.announceForAccessibility(string2);
                    }
                    JSONObject jSONObject = new JSONObject();
                    C1658270t94 c1658270t942 = c1072380du5.b;
                    if (c1658270t942 != null) {
                        str = c1658270t942.LJ;
                    } else {
                        str = null;
                    }
                    jSONObject.put("enter_from", str);
                    Aweme aweme = c1072380du5.h;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    jSONObject.put("group_id", aid);
                    Aweme aweme2 = c1072380du5.h;
                    if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    jSONObject.put("author_id", uid);
                    jSONObject.put("enter_method", "pinch_zoom");
                    jSONObject.put("to_status", String.valueOf(fFloatValue));
                    jSONObject.put("content_type", C1658820t9x.LIZ(c1072380du5.h));
                    Aweme aweme3 = c1072380du5.h;
                    if (aweme3 != null && aweme3.isStory()) {
                        str2 = "fast_video";
                    } else {
                        str2 = "";
                    }
                    jSONObject.put("fast_type", str2);
                    C1669410tR2 c1669410tR2 = C1669410tR2.LIZIZ;
                    String strLJIIJ = c1669410tR2.LJIIJ(c1072380du5.h, c1072380du5.i);
                    if (strLJIIJ != null) {
                        jSONObject.put("ad_type", strLJIIJ);
                    }
                    if (FeedPinchService.INSTANCE.isPinchStableView(c1072380du5.e, c1072380du5.i)) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    jSONObject.put("pinch_zoom", str3);
                    Aweme aweme4 = c1072380du5.h;
                    if (aweme4 != null && (video = aweme4.getVideo()) != null && (duration = video.getDuration()) > 0) {
                        jSONObject.put("item_duration", duration / 1000);
                    }
                    MusicCardExtKt.LIZ(jSONObject, c1072380du5.h);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", jSONObject, "com.ss.android.ugc.aweme.pinch.inner.presenter.PadPinchVideoButtonBarPresenter", "com.ss.android.ugc.aweme.pinch.inner.presenter.PadPinchVideoButtonBarPresenter", "speedClick", "(F)V", "0");
                    C1656390t62 c1656390t62 = (C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class);
                    if (c1656390t62 != null && (nextLiveData = c1656390t62.a) != null) {
                        Aweme aweme5 = c1072380du5.h;
                        if (aweme5 != null) {
                            aid2 = aweme5.getAid();
                        }
                        nextLiveData.setValue(new Triple<>(aid2, c1072380du5.i, Float.valueOf(fFloatValue)));
                    }
                    c1669410tR2.LJIILLIIL("pinch_zoom");
                    DuxPopover duxPopover2 = c1072380du5.y;
                    if (duxPopover2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                    }
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    String str4 = new DecimalFormat("####.####").format(Float.valueOf(fFloatValue));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    DuxToast.showText(fragmentActivity, O.C("已切换至", str4, "倍速播放"), 48, 0, iRoundToInt);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0201000_24(MultipleImagesPreviewModule multipleImagesPreviewModule, ImageModel imageModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = multipleImagesPreviewModule;
        this.l0 = imageModel;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0201000_24(List list, List<Float> list2, int i, PadBottomTabSpeedHelper padBottomTabSpeedHelper) {
        super(0);
        this.$t = padBottomTabSpeedHelper;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0201000_24(List list, List<Float> list2, int i, C1072380du5 c1072380du5) {
        super(0);
        this.$t = c1072380du5;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0201000_24(FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, int i, Aweme aweme, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = feedSearchBaseBarPresenter;
        this.i2 = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0201000_24(MultipleImagesPreviewModule multipleImagesPreviewModule, int i, ImageModel imageModel, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = multipleImagesPreviewModule;
        this.i2 = i;
        this.l0 = imageModel;
    }
}
