package com.ss.android.ugc.aweme.live.gamebottombar;

import X.C789702w0;
import Y.AObserverS252S0100000_22;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.BtnActionInfo;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class GameLiveButtonFactory implements IFeedBottomBtnFactory {
    public static volatile GameLiveButtonFactory LIZJ;
    public final C789702w0 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02w0
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "game_livehead";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static GameLiveButtonFactory LIZ() {
        if (LIZJ == null) {
            synchronized (GameLiveButtonFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new GameLiveButtonFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.0Vly
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(final IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedBottomBtnTemplatePresenter(ability) { // from class: X.0aR3
                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ability);
                        Intrinsics.checkNotNullParameter(ability, "ability");
                    }

                    public final User LJJL(Aweme aweme) {
                        User userLJ = C21618419cJ.LJ(aweme, LJJIZ().LJJ());
                        if (userLJ == null) {
                            return aweme.getAuthor();
                        }
                        return userLJ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                    public final void LJJJI(Fragment fragment) {
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        super.LJJJI(fragment);
                        if (fragment.isAdded() && fragment.getActivity() != null && isVideoItemParamInitialized()) {
                            try {
                                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
                                if (feedItemFragmentVM != null) {
                                    feedItemFragmentVM.S6.observe(fragment, new AObserverS252S0100000_22(this, 37));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.gam88.gam89", "obsvm", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJZ(TriggerStrategy triggerStrategy) {
                        Long lValueOf;
                        Long lValueOf2;
                        List<BtnData> list;
                        User userLJJL;
                        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showBtn liveStatus:");
                            User userLJJL2 = LJJL(awemeLJJIJLIJ);
                            List<BtnData> list2 = null;
                            if (userLJJL2 != null) {
                                lValueOf = Long.valueOf(userLJJL2.liveStatus);
                            } else {
                                lValueOf = null;
                            }
                            sb.append(lValueOf);
                            sb.append(" cur room id:");
                            User userLJJL3 = LJJL(awemeLJJIJLIJ);
                            if (userLJJL3 != null) {
                                lValueOf2 = Long.valueOf(userLJJL3.roomId);
                            } else {
                                lValueOf2 = null;
                            }
                            sb.append(lValueOf2);
                            sb.append(" data room id:");
                            CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ = this.q.LIZ(awemeLJJIJLIJ);
                            if (commonBtnBasicInfoStructLIZ != null) {
                                list = commonBtnBasicInfoStructLIZ.btnDatas;
                            } else {
                                list = null;
                            }
                            sb.append(LJJLI(awemeLJJIJLIJ, list));
                            ALogger.i("GameLiveButtonPresenter", StringBuilderCache.release(sb));
                            User userLJJL4 = LJJL(awemeLJJIJLIJ);
                            if ((userLJJL4 == null || userLJJL4.liveStatus != 0) && (userLJJL = LJJL(awemeLJJIJLIJ)) != null) {
                                long j = userLJJL.roomId;
                                CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ2 = this.q.LIZ(awemeLJJIJLIJ);
                                if (commonBtnBasicInfoStructLIZ2 != null) {
                                    list2 = commonBtnBasicInfoStructLIZ2.btnDatas;
                                }
                                if (j != LJJLI(awemeLJJIJLIJ, list2)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        super.LJJJZ(triggerStrategy);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
                    public final void LJJJJLI(View view, C20273214Ed config) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(config, "config");
                        BtnActionInfo btnActionInfo = config.LIZ;
                        String strLIZ = btnActionInfo.schema;
                        if (strLIZ != null && strLIZ.length() > 0 && btnActionInfo.clickAction == 0 && 1 != 0) {
                            if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "enter_from_merge", false, 2, (Object) null)) {
                                strLIZ = IMExtKt.LIZ(strLIZ, "enter_from_merge", LJJIZ().getEventType());
                            }
                            if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "enter_method", false, 2, (Object) null)) {
                                strLIZ = IMExtKt.LIZ(strLIZ, "enter_method", "video_head");
                            }
                            SmartRouter.buildRoute(view.getContext(), strLIZ).open();
                        }
                    }

                    public final long LJJLI(Aweme aweme, List<BtnData> list) {
                        Object objCreateFailure;
                        Long lValueOf;
                        if (list != null) {
                            for (BtnData btnData : list) {
                                if (Intrinsics.areEqual(btnData.key, "game_data")) {
                                    try {
                                        objCreateFailure = Long.valueOf(JSONObjectProtectorUtils.getLong(new JSONObject(String.valueOf(btnData.value)), "room_id"));
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.gam88.gam89", "paroid", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = null;
                                    }
                                    Long l = (Long) objCreateFailure;
                                    if (l != null) {
                                        return l.longValue();
                                    }
                                    User userLJJL = LJJL(aweme);
                                    if (userLJJL == null || (lValueOf = Long.valueOf(userLJJL.roomId)) == null) {
                                        return 0L;
                                    }
                                    return lValueOf.longValue();
                                }
                            }
                        }
                        User userLJJL2 = LJJL(aweme);
                        if (userLJJL2 == null) {
                            return 0L;
                        }
                        return userLJJL2.roomId;
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new FeedBottomBtnTemplateView(context);
            }
        };
    }
}
