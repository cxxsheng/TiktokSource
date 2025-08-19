package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC1023460cdB;
import X.AbstractC869170XwW;
import X.C0Y16;
import X.C0YR8;
import X.C0YVO;
import X.C0YVT;
import X.C0ZHL;
import X.C1048150dH0;
import X.C1051100dLl;
import X.C1093670eSQ;
import X.C10W6;
import X.C13J7;
import X.C13S7;
import X.C868340XvB;
import X.C874120YAt;
import X.C880740Ya5;
import X.C897930Z4i;
import X.InterfaceC1052130dNQ;
import X.InterfaceC1073290dvY;
import X.InterfaceC862090Xl6;
import X.InterfaceC864470Xow;
import X.InterfaceC867480Xtn;
import X.InterfaceC884120YfX;
import X.InterfaceC887870Yla;
import X.InterfaceC887930Ylg;
import X.InterfaceC887950Yli;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.discover.absettings.GeneralCommentFix;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchShareUpdateAB;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.AutoPlayModule;
import com.ss.android.ugc.aweme.experiment.CommentSearchReplyShowOptSettings;
import com.ss.android.ugc.aweme.feed.controller.CommerceController;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.flowfeed.utils.k;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.SearchResultDisableVideoPreload;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public class MixCardInteractModule extends BaseModule implements InterfaceC867480Xtn, InterfaceC1073290dvY {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 578));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 579));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 577));
    public final MixItemInteractListener g = new MixItemInteractListener(this);

    @Override // X.InterfaceC1073290dvY
    public final void LLLLJI(String str) {
    }

    public String getEventType() {
        return "general_search";
    }

    public String o2() {
        return "general_search";
    }

    @Override // X.InterfaceC867480Xtn
    public final MixItemInteractListener LLLLII() {
        return this.g;
    }

    @Override // X.InterfaceC1073290dvY
    public final Fragment getFragment() {
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        return c0zhlB0.LIZIZ;
    }

    @Override // X.InterfaceC1073290dvY
    public final String getKeyword() {
        String strLJ;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (strLJ = C897930Z4i.LJ(c0zhlB0)) == null) {
            return "";
        }
        return strLJ;
    }

    @Override // X.InterfaceC1073290dvY
    public final boolean isViewValid() {
        return getFragment().getUserVisibleHint();
    }

    @Override // X.InterfaceC1073290dvY
    public final void pauseVideo() {
        AutoPlayModule autoPlayModule = (AutoPlayModule) this.f.getValue();
        if (autoPlayModule != null) {
            autoPlayModule.pauseVideo();
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final void resumeVideo() {
        AutoPlayModule autoPlayModule = (AutoPlayModule) this.f.getValue();
        if (autoPlayModule != null) {
            autoPlayModule.resumeVideo();
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final AbstractC1023460cdB<?, ?> getModel() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC862090Xl6) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC862090Xl6)) {
            next = null;
        }
        InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) next;
        if (interfaceC862090Xl6 == null) {
            return null;
        }
        return interfaceC862090Xl6.LJIIZILJ();
    }

    @Override // X.InterfaceC1073290dvY
    public final Boolean isPlaying() {
        C880740Ya5 c880740Ya5;
        boolean z;
        AutoPlayModule autoPlayModule = (AutoPlayModule) this.f.getValue();
        if (autoPlayModule != null && (c880740Ya5 = autoPlayModule.d) != null) {
            List<Object> listLIZIZ = c880740Ya5.f2608m.LIZIZ();
            if (!CollectionUtils.isEmpty(listLIZIZ)) {
                for (Object obj : listLIZIZ) {
                    if ((obj instanceof C868340XvB) && ((C868340XvB) obj).isPlaying()) {
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        MixItemInteractListener mixItemInteractListener = this.g;
        C1093670eSQ c1093670eSQ = mixItemInteractListener.b;
        if (c1093670eSQ != null) {
            c1093670eSQ.onDetach();
        }
        CommerceController commerceController = mixItemInteractListener.i;
        if (commerceController != null) {
            commerceController.onDetach();
        }
        InterfaceC1052130dNQ interfaceC1052130dNQ = mixItemInteractListener.h;
        if (interfaceC1052130dNQ != null) {
            Intrinsics.checkNotNull(interfaceC1052130dNQ);
            interfaceC1052130dNQ.unbind();
        }
        ICommentInputManager iCommentInputManager = mixItemInteractListener.c;
        if (iCommentInputManager != null) {
            iCommentInputManager.destroy();
            mixItemInteractListener.c = null;
        }
        ItemDeletePresenter itemDeletePresenter = mixItemInteractListener.n;
        if (itemDeletePresenter != null) {
            itemDeletePresenter.unBindModel();
            ItemDeletePresenter itemDeletePresenter2 = mixItemInteractListener.n;
            if (itemDeletePresenter2 != null) {
                itemDeletePresenter2.unBindView();
            }
        }
        InterfaceC887950Yli interfaceC887950Yli = mixItemInteractListener.l;
        if (interfaceC887950Yli != null) {
            interfaceC887950Yli.release();
        }
        EventBusWrapper.unregister(this);
    }

    public String getEnterFrom(boolean z) {
        String strO2 = o2();
        if (strO2 == null) {
            return "";
        }
        return strO2;
    }

    @Override // X.InterfaceC1073290dvY
    public final SearchMixFeed x(String str) {
        if (str == null) {
            return null;
        }
        return I0(getAwemePosition(str));
    }

    public final SearchMixFeed I0(int i) {
        Object orNull;
        List listLJJIIZ;
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue();
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(listLJJIIZ, i);
        } else {
            orNull = null;
        }
        if (!(orNull instanceof SearchMixFeed)) {
            return null;
        }
        return (SearchMixFeed) orNull;
    }

    @Override // X.InterfaceC1073290dvY
    public final void LLILZIL(String str) {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        NodeEditTransaction nodeEditTransactionLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDeleteItem, aid: ");
        sb.append(str);
        CachalotALog.LJ("MixCardInteractModule", StringBuilderCache.release(sb));
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) this.e.getValue();
        if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (nodeEditTransactionLIZLLL = treeEditApiLLZZ.LIZLLL(new ALambdaS72S1000000_21(str, 3))) != null) {
            nodeEditTransactionLIZLLL.remove();
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final int getAwemePosition(String str) {
        List listLJJIIZ;
        String aid;
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue();
        int i = 0;
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null) {
            i = 0;
            for (Object obj : listLJJIIZ) {
                if (obj instanceof SearchMixFeed) {
                    Aweme aweme = ((BaseFlowFeed) obj).getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, str)) {
                    }
                }
                i++;
            }
            return -1;
        }
        return i;
    }

    @Subscribe
    public final void onShareEvent(IMFakeWriteAwemeShareCountEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = SearchShareUpdateAB.LIZ;
        if (((Boolean) SearchShareUpdateAB.LIZ.getValue()).booleanValue() && (aid = event.getAid()) != null && getAwemePosition(aid) >= 0) {
            Object objJ0 = J0(aid);
            if (objJ0 instanceof C0YVT) {
                InterfaceC887930Ylg interfaceC887930YlgLLIIIZ = ((C0YVT) objJ0).LLIIIZ();
                if (interfaceC887930YlgLLIIIZ instanceof InterfaceC864470Xow) {
                    ((InterfaceC864470Xow) interfaceC887930YlgLLIIIZ).onShareEvent(event);
                }
            }
        }
    }

    public final Object J0(String str) {
        Object next;
        Object next2;
        C0YR8 c0yr8LLJJIJIIJIL;
        List<Object> listLIZIZ;
        String aid;
        AbstractC869170XwW abstractC869170XwW;
        SearchCardParams searchCardParams;
        Aweme aweme;
        C0YR8 c0yr8LLJJIJIIJIL2;
        List<Object> listLIZIZ2;
        String aid2;
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
        Aweme aweme2;
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) this.e.getValue();
        if (interfaceC891850Ys0 != null && (c0yr8LLJJIJIIJIL2 = interfaceC891850Ys0.LLJJIJIIJIL()) != null && (listLIZIZ2 = c0yr8LLJJIJIIJIL2.LIZIZ()) != null) {
            Iterator<T> it = listLIZIZ2.iterator();
            while (it.hasNext()) {
                next = it.next();
                if ((next instanceof ViewOnAttachStateChangeListenerC868360XvD) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) next) != null && (aweme2 = viewOnAttachStateChangeListenerC868360XvD.b) != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid2, str)) {
                    break;
                }
            }
            next = null;
        } else {
            next = null;
        }
        if (!(next instanceof InterfaceC887930Ylg) || next == null) {
            InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) this.e.getValue();
            if (interfaceC891850Ys02 != null && (c0yr8LLJJIJIIJIL = interfaceC891850Ys02.LLJJIJIIJIL()) != null && (listLIZIZ = c0yr8LLJJIJIIJIL.LIZIZ()) != null) {
                Iterator<T> it2 = listLIZIZ.iterator();
                while (it2.hasNext()) {
                    next2 = it2.next();
                    if ((next2 instanceof AbstractC869170XwW) && (abstractC869170XwW = (AbstractC869170XwW) next2) != null && (searchCardParams = abstractC869170XwW.a) != null && (aweme = searchCardParams.f8617m) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, str)) {
                        break;
                    }
                }
                next2 = null;
            } else {
                next2 = null;
            }
            if (!(next2 instanceof C0YVT)) {
                return null;
            }
            return next2;
        }
        return next;
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        CommentEventDiggParam commentEventDiggParam;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return;
        }
        Object obj = event.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
        Object[] objArr = (Object[]) obj;
        if (objArr.length < 2) {
            return;
        }
        try {
            int i = event.LIZ;
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Object obj2 = objArr[0];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = objArr[1];
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                        LJJLIIIJJI((String) obj2, (String) obj3);
                        return;
                    }
                    return;
                }
                Object obj4 = objArr[0];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                Object obj5 = objArr[1];
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.Comment");
                K0((Comment) obj5, (String) obj4);
                return;
            }
            Object obj6 = objArr[1];
            if ((obj6 instanceof CommentEventDiggParam) && (commentEventDiggParam = (CommentEventDiggParam) obj6) != null) {
                Object obj7 = objArr[0];
                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                String cid = commentEventDiggParam.getCid();
                e0(commentEventDiggParam.getDiggCount(), (String) obj7, Boolean.valueOf(commentEventDiggParam.isUserDigged()), cid);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.mix16", "ocom1e", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreate(Bundle bundle) {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onCreate", "business");
        super.onCreate(bundle);
        SceneContextTracker.pop(zPush);
        EventBusWrapper.register(this);
        MixItemInteractListener mixItemInteractListener = this.g;
        mixItemInteractListener.getClass();
        C1093670eSQ c1093670eSQ = new C1093670eSQ(mixItemInteractListener.LJIL(true), 9, mixItemInteractListener);
        mixItemInteractListener.b = c1093670eSQ;
        c1093670eSQ.LIZIZ(mixItemInteractListener.LJIJJ(), mixItemInteractListener.getFragment());
        C1093670eSQ c1093670eSQ2 = mixItemInteractListener.b;
        if (c1093670eSQ2 != null) {
            c1093670eSQ2.LJFF();
        }
        CommerceController commerceController = new CommerceController(mixItemInteractListener.LJIL(true), mixItemInteractListener.d);
        mixItemInteractListener.i = commerceController;
        commerceController.LIZIZ(mixItemInteractListener.LJIJJ(), mixItemInteractListener.getFragment());
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
        C0ZHL c0zhlB0 = B0();
        Fragment fragment2 = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        c1048150dH0.LIZJ(fragment, new AObjectS159S0100000_21(this, 236));
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            fragment2 = c0zhlB02.LIZIZ;
        }
        commentServiceLLLL.LJJJJIZL(fragment2, new AObjectS159S0100000_21(this, 237));
    }

    @Subscribe
    public final void onPreloadEvent(C0Y16 event) {
        List listLJJIIZ;
        BaseFlowFeed baseFlowFeed;
        BaseFlowFeed baseFlowFeed2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!FlowFeedPlayOptPreloadExperiment.LIZ() && !SearchResultDisableVideoPreload.getDisable() && !((Boolean) GeneralSearchVideoPreloadAB.LIZJ.getValue()).booleanValue() && event.LIZ != null && isViewValid()) {
            InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.d.getValue();
            List listLJJIIZ2 = null;
            if (interfaceC887870Yla != null) {
                listLJJIIZ = interfaceC887870Yla.LJJIIZ();
            } else {
                listLJJIIZ = null;
            }
            if (listLJJIIZ instanceof List) {
                if (listLJJIIZ != null && listLJJIIZ.size() != 0) {
                    Aweme forwardItem = event.LIZ;
                    if (forwardItem != null && forwardItem.getAwemeType() == 13) {
                        forwardItem = forwardItem.getForwardItem();
                    }
                    InterfaceC887870Yla interfaceC887870Yla2 = (InterfaceC887870Yla) this.d.getValue();
                    if (interfaceC887870Yla2 != null) {
                        listLJJIIZ2 = interfaceC887870Yla2.LJJIIZ();
                    }
                    if ((listLJJIIZ2 instanceof List) && listLJJIIZ2 != null && !CollectionUtils.isEmpty(listLJJIIZ2) && forwardItem != null) {
                        int size = listLJJIIZ2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj = listLJJIIZ2.get(i);
                            if ((obj instanceof BaseFlowFeed) && (baseFlowFeed = (BaseFlowFeed) obj) != null && baseFlowFeed.getAweme() != null && C0YVO.LLLZIIL(baseFlowFeed.getAweme()) == 16 && TextUtils.equals(baseFlowFeed.getAweme().getAid(), forwardItem.getAid())) {
                                if (i != -1) {
                                    int size2 = listLJJIIZ2.size();
                                    for (int i2 = i + 1; i2 < size2; i2++) {
                                        Object obj2 = listLJJIIZ2.get(i2);
                                        if ((obj2 instanceof BaseFlowFeed) && (baseFlowFeed2 = (BaseFlowFeed) obj2) != null && baseFlowFeed2.getAweme() != null && C0YVO.LLLZIIL(baseFlowFeed2.getAweme()) == 16) {
                                            Aweme aweme = baseFlowFeed2.getAweme();
                                            if (aweme != null) {
                                                C13J7.LIZ().cancelAll();
                                                Video video = aweme.getVideo();
                                                if (video == null || video.getProperPlayAddr() == null) {
                                                    return;
                                                }
                                                video.setRationAndSourceId(aweme.getAid());
                                                C13S7.LJIIJJI(aweme);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final void LLJJIII(Aweme aweme, boolean z) {
        int awemePosition;
        InterfaceC891850Ys0 interfaceC891850Ys0;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        if (z && aweme != null && (awemePosition = getAwemePosition(aweme.getAid())) >= 0 && (interfaceC891850Ys0 = (InterfaceC891850Ys0) this.e.getValue()) != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
            interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(awemePosition, 0);
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final void LLLIZZ(Comment comment, String str) {
        InterfaceC887930Ylg interfaceC887930YlgLLIIIZ;
        int awemePosition = getAwemePosition(str);
        if (awemePosition >= 0) {
            SearchMixFeed searchMixFeedI0 = I0(awemePosition);
            Intrinsics.checkNotNull(searchMixFeedI0);
            k.LIZ(searchMixFeedI0, comment);
            Object objJ0 = J0(str);
            if (objJ0 instanceof InterfaceC887930Ylg) {
                InterfaceC887930Ylg interfaceC887930Ylg = (InterfaceC887930Ylg) objJ0;
                interfaceC887930Ylg.N0();
                interfaceC887930Ylg.T1();
            } else {
                if (!(objJ0 instanceof C0YVT) || (interfaceC887930YlgLLIIIZ = ((C0YVT) objJ0).LLIIIZ()) == null) {
                    return;
                }
                interfaceC887930YlgLLIIIZ.N0();
                interfaceC887930YlgLLIIIZ.T1();
            }
        }
    }

    public final void K0(Comment comment, String str) {
        InterfaceC887930Ylg interfaceC887930YlgLLIIIZ;
        User user;
        if (((Boolean) CommentSearchReplyShowOptSettings.LIZ.getValue()).booleanValue()) {
            if (comment != null) {
                user = comment.getUser();
            } else {
                user = null;
            }
            if (C10W6.LJIL(user)) {
                return;
            }
        }
        int awemePosition = getAwemePosition(str);
        if (awemePosition >= 0) {
            SearchMixFeed searchMixFeedI0 = I0(awemePosition);
            Intrinsics.checkNotNull(searchMixFeedI0);
            k.LIZ(searchMixFeedI0, comment);
            Object objJ0 = J0(str);
            if (objJ0 instanceof InterfaceC887930Ylg) {
                ((InterfaceC887930Ylg) objJ0).T1();
            } else {
                if (!(objJ0 instanceof C0YVT) || (interfaceC887930YlgLLIIIZ = ((C0YVT) objJ0).LLIIIZ()) == null) {
                    return;
                }
                interfaceC887930YlgLLIIIZ.T1();
            }
        }
    }

    public final void L0(long j, String str) {
        InterfaceC887930Ylg interfaceC887930YlgLLIIIZ;
        Aweme aweme;
        int awemePosition = getAwemePosition(str);
        if (awemePosition >= 0) {
            SearchMixFeed searchMixFeedI0 = I0(awemePosition);
            if (searchMixFeedI0 != null && (aweme = searchMixFeedI0.getAweme()) != null) {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    if (j < 0) {
                        j = statistics.getCommentCount() + 1;
                    }
                    statistics.setCommentCount(j);
                } else {
                    statistics = new AwemeStatistics();
                    if (j < 0) {
                        j = 1;
                    }
                    statistics.setCommentCount(j);
                }
                aweme.setStatistics(statistics);
            }
            Object objJ0 = J0(str);
            if (objJ0 instanceof InterfaceC887930Ylg) {
                ((InterfaceC887930Ylg) objJ0).N0();
            } else {
                if (!(objJ0 instanceof C0YVT) || (interfaceC887930YlgLLIIIZ = ((C0YVT) objJ0).LLIIIZ()) == null) {
                    return;
                }
                interfaceC887930YlgLLIIIZ.N0();
            }
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final void LJJLIIIJJI(String str, String str2) {
        SearchMixFeed searchMixFeedI0;
        Aweme aweme;
        int awemePosition = getAwemePosition(str);
        if (awemePosition >= 0) {
            if (!((Boolean) GeneralCommentFix.LIZ.getValue()).booleanValue() && (searchMixFeedI0 = I0(awemePosition)) != null && (aweme = searchMixFeedI0.getAweme()) != null) {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null && statistics.getCommentCount() > 0) {
                    statistics.setCommentCount(statistics.getCommentCount() - 1);
                }
                aweme.setStatistics(statistics);
            }
            SearchMixFeed searchMixFeedI02 = I0(awemePosition);
            Intrinsics.checkNotNull(searchMixFeedI02);
            int iLIZJ = k.LIZJ(searchMixFeedI02, str2);
            if (iLIZJ >= 0) {
                Object objJ0 = J0(str);
                if (objJ0 instanceof InterfaceC887930Ylg) {
                    InterfaceC887930Ylg interfaceC887930Ylg = (InterfaceC887930Ylg) objJ0;
                    interfaceC887930Ylg.Q(iLIZJ);
                    interfaceC887930Ylg.N0();
                } else {
                    if (!(objJ0 instanceof C0YVT)) {
                        return;
                    }
                    C0YVT c0yvt = (C0YVT) objJ0;
                    InterfaceC887930Ylg interfaceC887930YlgLLIIIZ = c0yvt.LLIIIZ();
                    if (interfaceC887930YlgLLIIIZ != null) {
                        interfaceC887930YlgLLIIIZ.Q(iLIZJ);
                    }
                    InterfaceC887930Ylg interfaceC887930YlgLLIIIZ2 = c0yvt.LLIIIZ();
                    if (interfaceC887930YlgLLIIIZ2 == null) {
                        return;
                    }
                    interfaceC887930YlgLLIIIZ2.N0();
                }
            }
        }
    }

    @Override // X.InterfaceC1073290dvY
    public final void e0(int i, String str, Boolean bool, String str2) {
        int iLIZLLL;
        InterfaceC887930Ylg interfaceC887930YlgLLIIIZ;
        int awemePosition = getAwemePosition(str);
        SearchMixFeed searchMixFeedI0 = I0(awemePosition);
        if (awemePosition >= 0 && searchMixFeedI0 != null && (iLIZLLL = k.LIZLLL(searchMixFeedI0, str2, bool, i)) >= 0) {
            Object objJ0 = J0(str);
            if (objJ0 instanceof InterfaceC887930Ylg) {
                ((InterfaceC887930Ylg) objJ0).LLLZ(iLIZLLL, bool);
            } else {
                if (!(objJ0 instanceof C0YVT) || (interfaceC887930YlgLLIIIZ = ((C0YVT) objJ0).LLIIIZ()) == null) {
                    return;
                }
                interfaceC887930YlgLLIIIZ.LLLZ(iLIZLLL, bool);
            }
        }
    }
}
