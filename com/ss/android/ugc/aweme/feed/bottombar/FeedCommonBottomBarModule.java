package com.ss.android.ugc.aweme.feed.bottombar;

import X.C1679350th4;
import X.C1701650uH2;
import X.C1701660uH3;
import X.C816640Vtz;
import X.C819040Vxr;
import X.C892803Ud;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarOpt;
import com.ss.android.ugc.aweme.feed.bottombar.helper.CommonBarUtils;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.CommonBottomBarContext;
import com.ss.android.ugc.aweme.feed.model.FeedInteractionContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarVisibilityOpt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedCommonBottomBarModule extends FeedEntryModule {
    public final FeedCommonBottomBarPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCommonBottomBarModule";
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.ENTRY_BOTTOM_BAR;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public FeedCommonBottomBarModule() {
        super((Object) null);
        this.b = new FeedCommonBottomBarPresenter();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        BottomBarInfo bottomBarInfoLJJLIIIIJ;
        String str;
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = this.b;
        if (feedCommonBottomBarPresenter == null || (bottomBarInfoLJJLIIIIJ = feedCommonBottomBarPresenter.LJJLIIIIJ()) == null || (str = bottomBarInfoLJJLIIIIJ.id) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        Object objCreateFailure;
        int i;
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = this.b;
        feedCommonBottomBarPresenter.getClass();
        Ref.IntRef intRef = new Ref.IntRef();
        int iIntValue = Integer.MIN_VALUE;
        intRef.element = Integer.MIN_VALUE;
        try {
            BottomBarInfo bottomBarInfoLJJLIIIIJ = feedCommonBottomBarPresenter.LJJLIIIIJ();
            if (bottomBarInfoLJJLIIIIJ != null) {
                IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL = feedCommonBottomBarPresenter.LJJLIIIJILLIZJL();
                if (iBottomBarProviderLJJLIIIJILLIZJL != null) {
                    i = bottomBarInfoLJJLIIIIJ.priority;
                    iBottomBarProviderLJJLIIIJILLIZJL.LJIL(i, feedCommonBottomBarPresenter.LJJIZ());
                } else {
                    i = bottomBarInfoLJJLIIIIJ.priority;
                }
                iIntValue = Integer.valueOf(i).intValue();
            }
            intRef.element = iIntValue;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.fee55", "pri2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return intRef.element;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C816640Vtz.LIZ(this, qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final List<String> LJIJJLI(QModel qModel) {
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL = this.b.LJJLIIIJILLIZJL();
        if (iBottomBarProviderLJJLIIIJILLIZJL != null) {
            return iBottomBarProviderLJJLIIIJILLIZJL.LJIILJJIL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJIII(QModel qModel) {
        BottomBarInfo bottomBarInfoLJJLIIIIJ = this.b.LJJLIIIIJ();
        if (bottomBarInfoLJJLIIIIJ != null) {
            return bottomBarInfoLJJLIIIIJ.id;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        String aid;
        ArrayList arrayList;
        Aweme aweme;
        List<BottomBarInfo> list;
        C892803Ud c892803UdLIZ;
        IBottomBarProvider iBottomBarProviderLIZ;
        String aid2;
        JSONObject jSONObject;
        QUIModule qUIModule;
        CommonBottomBarContext commonBottomBarContextLIZ;
        Aweme aweme2;
        List<BottomBarInfo> list2;
        IBottomBarProvider iBottomBarProviderLIZ2;
        List<BottomBarInfo> list3;
        String aid3 = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        int i = 8;
        if (videoItemParams == null) {
            return 8;
        }
        StringBuilder sb = new StringBuilder("aid = ");
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", commonBarInfoList = ");
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 != null && (list3 = aweme4.commonBarInfo) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((BottomBarInfo) it.next()).id);
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        C1701660uH3.LIZ(sb.toString());
        if (SearchBarVisibilityOpt.LIZ() && FeedBottomBarOpt.LIZ()) {
            CommonBottomBarContext commonBottomBarContextLIZ2 = videoItemParams.LJIL().LIZ();
            Aweme aweme5 = videoItemParams.getAweme();
            if (aweme5 != null && (list2 = aweme5.commonBarInfo) != null) {
                for (BottomBarInfo bottomBarInfo : list2) {
                    String str = bottomBarInfo.id;
                    if (str != null) {
                        iBottomBarProviderLIZ2 = commonBottomBarContextLIZ2.LIZ().LIZ(str);
                    } else {
                        iBottomBarProviderLIZ2 = null;
                    }
                    Intrinsics.checkNotNull(bottomBarInfo);
                    if (CommonBarUtils.LIZ(bottomBarInfo, videoItemParams, iBottomBarProviderLIZ2)) {
                        if (ArraysKt___ArraysKt.contains(FeedCommonBottomBarPresenter.B, Integer.valueOf(bottomBarInfo.viewType))) {
                            commonBottomBarContextLIZ2.LJ(iBottomBarProviderLIZ2);
                            commonBottomBarContextLIZ2.LIZLLL(bottomBarInfo);
                            videoItemParams.LJLLLLLL(new C1679350th4(LJJII(), this, priority()));
                            i = 0;
                            break;
                        }
                        if (FeedCommonPrioritySearchBarModule.Companion.LIZLLL(videoItemParams)) {
                            break;
                        }
                    }
                }
            }
        } else {
            FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = this.b;
            VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
            feedCommonBottomBarPresenter.getClass();
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (list = aweme.commonBarInfo) != null) {
                for (BottomBarInfo bottomBarInfo2 : list) {
                    if (FeedBottomBarOpt.LIZ()) {
                        FeedInteractionContext feedInteractionContextLJIL = videoItemParams2.LJIL();
                        if (feedInteractionContextLJIL != null && (commonBottomBarContextLIZ = feedInteractionContextLJIL.LIZ()) != null) {
                            c892803UdLIZ = commonBottomBarContextLIZ.LIZ();
                        } else {
                            c892803UdLIZ = null;
                        }
                    } else {
                        c892803UdLIZ = feedCommonBottomBarPresenter.v;
                    }
                    String str2 = bottomBarInfo2.id;
                    if (str2 != null && c892803UdLIZ != null) {
                        iBottomBarProviderLIZ = c892803UdLIZ.LIZ(str2);
                    } else {
                        iBottomBarProviderLIZ = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("aid = ");
                    Aweme aweme6 = videoItemParams2.getAweme();
                    if (aweme6 != null) {
                        aid2 = aweme6.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb2.append(aid2);
                    sb2.append(", start checking visibility, id = ");
                    sb2.append(bottomBarInfo2.id);
                    sb2.append('}');
                    C1701660uH3.LIZ(StringBuilderCache.release(sb2));
                    Intrinsics.checkNotNull(bottomBarInfo2);
                    if (CommonBarUtils.LIZ(bottomBarInfo2, videoItemParams2, iBottomBarProviderLIZ)) {
                        if (ArraysKt___ArraysKt.contains(FeedCommonBottomBarPresenter.B, Integer.valueOf(bottomBarInfo2.viewType))) {
                            feedCommonBottomBarPresenter.LJJLIL(iBottomBarProviderLIZ);
                            feedCommonBottomBarPresenter.LJJLIIIJLLLLLLLZ(bottomBarInfo2);
                            try {
                                String str3 = bottomBarInfo2.extra;
                                if (str3 != null) {
                                    jSONObject = new JSONObject(str3);
                                } else {
                                    jSONObject = null;
                                }
                                if (!FeedBottomBarOpt.LIZ()) {
                                    feedCommonBottomBarPresenter.u = jSONObject;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.fee55", "shos", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            videoItemParams.LJLLLLLL(new C1679350th4(LJJII(), this, priority()));
                            i = 0;
                            break;
                        }
                        if (SearchBarVisibilityOpt.LIZ()) {
                            if (FeedCommonPrioritySearchBarModule.Companion.LIZLLL(videoItemParams2)) {
                                break;
                            }
                        } else if (C1701650uH2.LIZIZ && Intrinsics.areEqual(bottomBarInfo2.id, "related_search_anchor") && bottomBarInfo2.viewType == 3 && (qUIModule = feedCommonBottomBarPresenter.z) != null && qUIModule.visibility(videoItemParams2) == 0) {
                            break;
                        }
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("aid = ");
        VideoItemParams videoItemParams3 = (VideoItemParams) qModel;
        if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
            aid3 = aweme2.getAid();
        }
        sb3.append(aid3);
        sb3.append(", container visibility = ");
        sb3.append(i);
        C1701660uH3.LIZ(StringBuilderCache.release(sb3));
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        QUIAction qUIAction = super.handleConflict(conflictModule, qModel);
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter = this.b;
        feedCommonBottomBarPresenter.getClass();
        Intrinsics.checkNotNullParameter(qUIAction, "qUIAction");
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL = feedCommonBottomBarPresenter.LJJLIIIJILLIZJL();
        if (iBottomBarProviderLJJLIIIJILLIZJL != null) {
            iBottomBarProviderLJJLIIIJILLIZJL.LJJI(conflictModule, qModel, qUIAction);
        }
        return qUIAction;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07e7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
