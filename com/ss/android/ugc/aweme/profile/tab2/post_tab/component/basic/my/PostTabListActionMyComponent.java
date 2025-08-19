package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my;

import X.C018R;
import X.C098S;
import X.C10RI;
import X.C14F6;
import X.C19293210Tf;
import X.C19305510Xy;
import X.C19348110g0;
import X.C19361010i5;
import X.C19361310i8;
import X.C2262381Da5;
import X.C2262461DaD;
import X.C2262741Daf;
import X.C2262751Dag;
import X.InterfaceC19509511Ek;
import X.InterfaceC2262521DaJ;
import X.InterfaceC2262811Dam;
import X.InterfaceC2263561Dbz;
import Y.AConsumerS292S0200000_48;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.experiment.SmartPostLoadExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostTabListActionMyComponent extends PostTabListActionComponent {
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListActionMyComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent, X.InterfaceC2263171DbM, X.C10S6
    public final boolean tryRefreshList() {
        C2262381Da5 c2262381Da5LJIIJ;
        boolean zTryRefreshList = super.tryRefreshList();
        if (zTryRefreshList && (c2262381Da5LJIIJ = LJIIJ()) != null) {
            c2262381Da5LJIIJ.LJJ = System.currentTimeMillis();
            c2262381Da5LJIIJ.LJJIIJ++;
        }
        return zTryRefreshList;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent
    public final int LJJII() {
        Boolean boolValueOf;
        PostAwemeModel postAwemeModel;
        if (!SmartPostLoadExp.LIZ()) {
            return 0;
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if ((absPostAwemeModelOT instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModelOT) != null) {
            boolValueOf = Boolean.valueOf(postAwemeModel.f11851t);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return 0;
        }
        SmartPostLoadCntHelper.PostLoadType type = SmartPostLoadCntHelper.PostLoadType.LOAD_MORE;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 381);
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始主态的预测策略 type=");
            sb.append(type);
            sb.append(" rawData=");
            sb.append(0);
            SmartPostLoadCntHelper.LIZIZ(StringBuilderCache.release(sb));
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_my_page_req_cnt");
            if (service != null && service.enable()) {
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                Map<String, Object> mapImportantMap = smartInputData.importantMap();
                aLambdaS932S0100000_48.invoke(mapImportantMap);
                mapImportantMap.put("trigger_type", "load_more");
                SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
                    Object extData = smartOutputDataRunSync.getExtData("cnt");
                    if (extData != null && (extData instanceof Integer)) {
                        int iIntValue = ((Number) extData).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("主态load数量预测服务成功 预测结果是：");
                        sb2.append(iIntValue);
                        SmartPostLoadCntHelper.LIZIZ(StringBuilderCache.release(sb2));
                        return iIntValue;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("主态load数量预测服务失败 直接返回");
                    sb3.append(0);
                    SmartPostLoadCntHelper.LIZIZ(StringBuilderCache.release(sb3));
                    return 0;
                }
                SmartPostLoadCntHelper.LIZIZ("主态load数量预测服务执行失败");
                return 0;
            }
            SmartPostLoadCntHelper.LIZIZ("主态load数量预测服务启动失败");
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.sma42", "gmypolocnt", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent, X.InterfaceC2263171DbM
    public final void tt() {
        Context context;
        Boolean boolValueOf;
        InterfaceC2262521DaJ interfaceC2262521DaJ;
        String str;
        C19305510Xy.LIZ("PostTabMyFragment <setListData> showDraftBox start");
        super.tt();
        boolean z = false;
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        Fragment fragment = this.b;
        Boolean boolValueOf2 = null;
        final C19361310i8 c19361310i8LIZ = null;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        if (iMainServiceCreateIMainServicebyMonsterPlugin.isMainPage(context)) {
            C14F6.LIZJ(LJJJ(), LJIJJLI()).LJFF();
            C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
            if (c2262381Da5LJIIJ != null) {
                c2262381Da5LJIIJ.LIZJ = false;
            }
            final AbsPostAwemeModel absPostAwemeModelOT = oT();
            if (absPostAwemeModelOT != null) {
                C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
                if (c2262381Da5LJIIJ2 != null) {
                    boolValueOf = Boolean.valueOf(c2262381Da5LJIIJ2.LJIL);
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    PandaLog.LIZLLL("PostTabFragment2TAG", "setListData() myProfile getCachedPostList");
                    FeedItemList feedItemList = C2262461DaD.LIZJ;
                    if (feedItemList == null) {
                        PandaLog.LIZLLL("PostTabFragment2TAG", "setListData() result is null，读取兜底缓存");
                        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
                        if (c2262741DafLJJIFFI != null) {
                            str = c2262741DafLJJIFFI.LIZIZ;
                        } else {
                            str = null;
                        }
                        Observable<FeedItemList> observableLJIL = absPostAwemeModelOT.LJIL(str);
                        if (observableLJIL != null) {
                            PandaLog.LIZLLL("PostTabFragment2TAG", "setListData() result is null，读取兜底缓存，不为空");
                            if (C018R.LIZ) {
                                C2262751Dag c2262751Dag = new C2262751Dag();
                                c2262751Dag.LIZ = LJJJ();
                                c2262751Dag.LIZIZ = 1;
                                c2262751Dag.LIZJ = true;
                                c19361310i8LIZ = c2262751Dag.LIZ();
                            }
                            C19361010i5 c19361010i5 = C19348110g0.LIZ;
                            if (c19361010i5 != null) {
                                c19361010i5.LJII(c19361310i8LIZ);
                            }
                            observableLJIL.subscribe(new Consumer() { // from class: X.1Dan
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    FeedItemList feedItemList2 = (FeedItemList) obj;
                                    if (feedItemList2 != null) {
                                        this.a.LJJIIZI(absPostAwemeModelOT, feedItemList2);
                                        C19361010i5 c19361010i52 = C19348110g0.LIZ;
                                        if (c19361010i52 != null) {
                                            c19361010i52.LIZLLL(c19361310i8LIZ);
                                        }
                                        C2262461DaD.LJFF(2);
                                        return;
                                    }
                                    C19361010i5 c19361010i53 = C19348110g0.LIZ;
                                    if (c19361010i53 != null) {
                                        c19361010i53.LIZJ(c19361310i8LIZ);
                                    }
                                    C2262461DaD.LJFF(3);
                                }
                            }, new AConsumerS292S0200000_48(this, c19361310i8LIZ, 1));
                        } else {
                            PandaLog.LIZLLL("PostTabFragment2TAG", "setListData() result is null，读取兜底缓存，为空");
                            tryRefreshList();
                            C2262461DaD.LJFF(0);
                        }
                    } else {
                        PandaLog.LIZLLL("PostTabFragment2TAG", "setListData() result is not null，有缓存，开始加载");
                        absPostAwemeModelOT.LJJIIZ();
                        absPostAwemeModelOT.a = true;
                        feedItemList.setHasMore(0);
                        C19361010i5 c19361010i52 = C19348110g0.LIZ;
                        if (c19361010i52 != null) {
                            c19361010i52.LIZ.LIZ(null, "event_use_post_cache_direct");
                        }
                        LJJIIZI(absPostAwemeModelOT, feedItemList);
                        C2262461DaD.LJI();
                        C2262461DaD.LJFF(1);
                    }
                } else {
                    PandaLog.LIZLLL("PostTabFragment2TAG", "setListData() 没有缓存，网络请求提前了，现在开始请求合集数据");
                    C2262461DaD.LJFF(0);
                    InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
                    if (interfaceC2262811DamQK0 != null) {
                        boolValueOf2 = Boolean.valueOf(interfaceC2262811DamQK0.isLoading());
                    }
                    if (C098S.LIZIZ(boolValueOf2) && (interfaceC2262521DaJ = (InterfaceC2262521DaJ) LIZJ(InterfaceC2262521DaJ.class)) != null) {
                        interfaceC2262521DaJ.onShowLoading();
                    }
                    InterfaceC2263561Dbz interfaceC2263561Dbz = (InterfaceC2263561Dbz) LIZJ(InterfaceC2263561Dbz.class);
                    if (interfaceC2263561Dbz != null) {
                        interfaceC2263561Dbz.cM();
                    }
                }
            }
        } else {
            tryRefreshList();
        }
        InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) LIZJ(InterfaceC19509511Ek.class);
        StringBuilder sb = new StringBuilder("PostTabMyFragment <setListData> postDraftAbility is null: ");
        if (interfaceC19509511Ek == null) {
            z = true;
        }
        sb.append(z);
        C19305510Xy.LIZ(sb.toString());
        if (interfaceC19509511Ek != null) {
            interfaceC19509511Ek.N21(true);
        }
        C19305510Xy.LIZ("PostTabMyFragment <setListData> showDraftBox done");
        if (interfaceC19509511Ek == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "set");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("post_draft_ability_is_null", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListActionMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListActionMyComponent", "setListData", "()V", "0");
        }
    }

    public final void LJJIIZI(AbsPostAwemeModel absPostAwemeModel, FeedItemList feedItemList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setListData() myProfile getCachedPostList res: ");
        sb.append(feedItemList.size());
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        if (CollectionUtils.isEmpty(feedItemList.getItems())) {
            tryRefreshList();
            return;
        }
        C14F6.LIZJ(LJJJ(), LJIJJLI()).LJIIIZ(feedItemList.size());
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = LJJJ();
        c2262751Dag.LIZIZ = 1;
        c2262751Dag.LIZJ = true;
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        Fragment fragment = this.b;
        if (fragment != null) {
            C19293210Tf.LIZ(fragment, LJIJJLI()).LJIIL(c19361310i8LIZ);
        }
        absPostAwemeModel.LJJIZ(feedItemList);
        if (NetworkStateManager.getInstance().LIZ()) {
            tryRefreshList();
            return;
        }
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ == null) {
            return;
        }
        c2262381Da5LJIIJ.LIZJ = true;
    }
}
