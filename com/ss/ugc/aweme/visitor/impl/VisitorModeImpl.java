package com.ss.ugc.aweme.visitor.impl;

import X.C03WC;
import X.C1009160cG7;
import X.C1032020cqz;
import X.C1068880doR;
import X.C1328290kYq;
import X.C16EP;
import X.C780370Uca;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.visitor.api.VisitorModeApi;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import com.ss.ugc.aweme.visitor.impl.ui.view.VisitorProfileFragment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class VisitorModeImpl implements VisitorModeApi {
    public static volatile VisitorModeImpl LIZ;

    public static VisitorModeImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (VisitorModeImpl.class) {
                if (LIZ == null) {
                    LIZ = new VisitorModeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final Class<?> LJIIIIZZ() {
        return VisitorProfileFragment.class;
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final QIPresenter LIZ() {
        return new VisitorFeedDiggExtensionPresenter();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final boolean isEnable() {
        VisitorModeManager.LIZ.getClass();
        return VisitorModeManager.LIZJ();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final Fragment LIZLLL() {
        FullScreenFeedFragment fullScreenFeedFragment = new FullScreenFeedFragment() { // from class: X.0cG7
            public final List<String> L = new ArrayList();

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/ugc/aweme/visitor/impl/followfeed/VisitorFollowFeedFragment";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "VisitorFollowFeedFragment";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C1B2O
            public final void handlePageResume(boolean z) {
                super.handlePageResume(z);
                DmtStatusView dmtStatusView = this.q;
                if ((dmtStatusView != null && dmtStatusView.isShowingEmpty()) || ((ArrayList) this.L).size() > 0) {
                    nf(false);
                }
                ((ArrayList) this.L).clear();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onVisitorEvent(C1328290kYq event) {
                C1008750cFS c1008750cFS;
                FeedItemList data;
                List<Aweme> items;
                Intrinsics.checkNotNullParameter(event, "event");
                int i = event.LIZ;
                if (i == 3) {
                    Object obj = event.LIZIZ;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                    String uid = ((User) obj).getUid();
                    if (uid != null && uid.length() != 0) {
                        ((ArrayList) this.L).remove(uid);
                        return;
                    }
                    return;
                }
                if (i != 4) {
                    return;
                }
                Object obj2 = event.LIZIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                String uid2 = ((User) obj2).getUid();
                if (uid2 != null && uid2.length() != 0) {
                    ((ArrayList) this.L).add(uid2);
                    try {
                        C1004270c8E c1004270c8E = (C1004270c8E) this.r;
                        if (c1004270c8E == null || (c1008750cFS = (C1008750cFS) c1004270c8E.getModel()) == null || (data = c1008750cFS.getData()) == null || (items = data.getItems()) == null) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : items) {
                            if (Intrinsics.areEqual(((Aweme) obj3).getAuthorUid(), uid2)) {
                                arrayList.add(obj3);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((Aweme) it.next()).getAid());
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            deleteItem((String) it2.next());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.aw.vis5.im.fol56.vis28", "deluidite", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
        Bundle bundle = new Bundle();
        bundle.putString("FullFeedExtensionsFactoryKey", "homepage_visitor_follow");
        fullScreenFeedFragment.setArguments(bundle);
        return fullScreenFeedFragment;
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final boolean LJ() {
        if (isEnable() && !AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final boolean LIZIZ(Fragment fragment) {
        return fragment instanceof C1009160cG7;
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LJI(C1328290kYq visitorEvent, Function0<? extends List<? extends Aweme>> awemeListProvider) {
        List<CoCreatorStruct> list;
        String uid;
        List<CoCreatorStruct> list2;
        User author;
        Intrinsics.checkNotNullParameter(visitorEvent, "visitorEvent");
        Intrinsics.checkNotNullParameter(awemeListProvider, "awemeListProvider");
        VisitorModeManager.LIZ.getClass();
        try {
            int i = 0;
            if (visitorEvent.LIZIZ()) {
                Object obj = visitorEvent.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                String uid2 = ((User) obj).getUid();
                if (visitorEvent.LIZ == 3) {
                    i = 1;
                }
                List<? extends Aweme> listInvoke = awemeListProvider.invoke();
                if (listInvoke == null) {
                    listInvoke = CollectionsKt__CollectionsKt.emptyList();
                }
                for (Aweme aweme : listInvoke) {
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        uid = author2.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid, uid2) && (author = aweme.getAuthor()) != null) {
                        author.setFollowStatus(i);
                    }
                    CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
                    if (cooperationInfoStruct != null && (list2 = cooperationInfoStruct.coCreators) != null) {
                        for (CoCreatorStruct coCreatorStruct : list2) {
                            if (Intrinsics.areEqual(coCreatorStruct.uid, uid2)) {
                                coCreatorStruct.followStatus = i;
                            }
                        }
                    }
                }
                return;
            }
            if (visitorEvent.LIZ == 5) {
                List<? extends Aweme> listInvoke2 = awemeListProvider.invoke();
                if (listInvoke2 == null) {
                    listInvoke2 = CollectionsKt__CollectionsKt.emptyList();
                }
                for (Aweme aweme2 : listInvoke2) {
                    User author3 = aweme2.getAuthor();
                    if (author3 != null) {
                        author3.setFollowStatus(0);
                    }
                    CooperationInfoStruct cooperationInfoStruct2 = aweme2.cooperationInfo;
                    if (cooperationInfoStruct2 != null && (list = cooperationInfoStruct2.coCreators) != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((CoCreatorStruct) it.next()).followStatus = 0;
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.vis5.im.vis12", "trreffolstainli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LJFF(Fragment fragment, C1032020cqz param, Function1 result) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(result, "result");
        VisitorModeManager.LIZ.getClass();
        VisitorModeManager.LIZLLL(fragment, param, result);
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LJII(C1328290kYq visitorEvent, Aweme aweme, Function0<Unit> block) {
        User author;
        Long l;
        User author2;
        Intrinsics.checkNotNullParameter(visitorEvent, "visitorEvent");
        Intrinsics.checkNotNullParameter(block, "block");
        VisitorModeManager.LIZ.getClass();
        if (visitorEvent.LIZIZ()) {
            Object obj = visitorEvent.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            User user = (User) obj;
            if (aweme != null) {
                l = aweme.authorUserId;
            } else {
                l = null;
            }
            if (Intrinsics.areEqual(String.valueOf(l), user.getUid())) {
                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                    author2.setFollowStatus(user.getFollowStatus());
                }
                block.invoke();
                return;
            }
            return;
        }
        if (visitorEvent.LIZ != 5) {
            return;
        }
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            author.setFollowStatus(0);
        }
        block.invoke();
    }

    @Override // com.ss.ugc.aweme.visitor.api.VisitorModeApi
    public final void LIZJ(LifecycleOwner lifecycleOwner, C780370Uca param, final Function1<? super Throwable, Unit> result) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(result, "result");
        VisitorModeManager.LIZ.getClass();
        final Aweme aweme = param.LIZIZ;
        if (aweme == null) {
            result.invoke(new Exception("点赞失败"));
            return;
        }
        final String str = param.LIZ;
        final String str2 = "";
        if (str == null) {
            str = "";
        }
        String aid = aweme.getAid();
        if (aid != null) {
            str2 = aid;
        }
        final boolean z = param.LIZJ;
        int awemeType = aweme.getAwemeType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visitor mode digg start, eventType:");
        sb.append(str);
        sb.append(", aid:");
        sb.append(str2);
        sb.append(", isDigg:");
        sb.append(z);
        ALog.i("VisitorModeManager", StringBuilderCache.release(sb));
        Disposable disposableSubscribe = VisitorNetworkApi.LIZ.digg(String.valueOf(C16EP.LIZ(str)), str2, !z ? 1 : 0, awemeType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.VisitorModeManager$sendDiggRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                int i;
                VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("visitor mode digg success, eventType:");
                sb2.append(str);
                sb2.append(", aid:");
                sb2.append(str2);
                sb2.append(", isDigg:");
                sb2.append(z);
                ALog.i("VisitorModeManager", StringBuilderCache.release(sb2));
                AwemeService.LJIJI().LIZJ(z ? 1 : 0, str2);
                if (!Intrinsics.areEqual(aweme, AwemeService.LJIJI().getAwemeById(str2))) {
                    aweme.setUserDigg(z ? 1 : 0);
                    AwemeStatistics statistics = aweme.getStatistics();
                    if (statistics != null) {
                        if (z) {
                            statistics.setDiggCount(RangesKt___RangesKt.coerceAtLeast(statistics.getDiggCount() + 1, 0L));
                        } else {
                            statistics.setDiggCount(RangesKt___RangesKt.coerceAtLeast(statistics.getDiggCount() - 1, 0L));
                        }
                    }
                }
                if (z) {
                    VisitorModeManager.LIZ.getClass();
                    VisitorModeManager.LIZ().add(str2);
                } else {
                    VisitorModeManager.LIZ.getClass();
                    VisitorModeManager.LIZ().remove(str2);
                }
                result.invoke(null);
                if (z) {
                    VisitorModeManager visitorModeManager2 = VisitorModeManager.LIZ;
                    String str3 = str;
                    Aweme aweme2 = aweme;
                    visitorModeManager2.getClass();
                    Activity resumedActivity = ActivityStack.getResumedActivity();
                    if (resumedActivity instanceof IMainActivity) {
                        Lazy lazy = VisitorModeManager.LIZLLL;
                        if (System.currentTimeMillis() - ((Keva) lazy.getValue()).getLong("key_snackbar_last_show_ts", 0L) >= ((Number) VisitorModeManager.LJ.getValue()).longValue()) {
                            ((Keva) lazy.getValue()).storeLong("key_snackbar_last_show_ts", System.currentTimeMillis());
                            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(resumedActivity, new NoticeBiz() { // from class: X.18Qk
                            });
                            builder.setLeftTitle("喜欢成功");
                            builder.setLeftIcon(R.drawable.__res_0x7f082b89);
                            builder.setRightTitle("去看看");
                            builder.setRightTextAttrs(new ALambdaS888S0100000_4(resumedActivity, 810));
                            builder.setRightIconAttrs(new ALambdaS885S0100000_1(resumedActivity, 344));
                            builder.setPopViewClickAction(new ALambdaS153S1100000_28(str3, aweme2, 24));
                            builder.setOutsideTouchable(true);
                            builder.build().show();
                            Intrinsics.checkNotNullParameter(aweme2, "aweme");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("like_snackbar_show", C1068880doR.LIZ(aweme2, str3), "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "mobLikeSnackBarShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                        }
                    }
                }
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                C1328290kYq c1328290kYq = new C1328290kYq(i, str2);
                c1328290kYq.LIZIZ = aweme;
                EventBusWrapper.post(c1328290kYq);
                C1068880doR.LIZJ(1, null, str, !z);
                return Unit.INSTANCE;
            }
        }, 140), new AConsumerS115S0100000_28((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.VisitorModeManager$sendDiggRequest$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("visitor mode digg failed, eventType:");
                sb2.append(str);
                sb2.append(", aid:");
                sb2.append(str2);
                sb2.append(", isDigg:");
                sb2.append(z);
                sb2.append(", error:");
                sb2.append(th2);
                ALog.e("VisitorModeManager", StringBuilderCache.release(sb2));
                result.invoke(th2);
                C1068880doR.LIZJ(1, th2, str, !z);
                return Unit.INSTANCE;
            }
        }, 140));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
    }
}
