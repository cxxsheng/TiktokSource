package com.ss.android.ugc.aweme.detail.operators;

import X.InterfaceC553750Lgw;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterFlowReplaceExp;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.experiment.JxFeListenEntranceExp;
import com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.detail.operators.ExtDetailChatOperatorImpl;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile DetailPageOperatorServiceImpl LIZ;

    public static DetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_music_children_mode", new InterfaceC553750Lgw() { // from class: X.0lE4
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                final String ids = param.getIds();
                return new C1405020mYb(ids) { // from class: X.0lEA
                    @Override // X.C1405020mYb, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + ReportExperiment.REPORT_RANDOM_MAX;
                    }

                    @Override // X.C1405020mYb, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        this.d.a = feedParam.getPageType();
                        super.request(i, feedParam, i2, z);
                    }
                };
            }
        });
        map.put("from_challenge_children_mode", new InterfaceC553750Lgw() { // from class: X.0lE5
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                final String ids = param.getIds();
                return new C1405020mYb(ids) { // from class: X.0lE9
                    @Override // X.C1405020mYb, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + 3000;
                    }

                    @Override // X.C1405020mYb, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        this.d.a = feedParam.getPageType();
                        super.request(i, feedParam, i2, z);
                    }
                };
            }
        });
        map.put("from_window_following", new InterfaceC553750Lgw() { // from class: X.0hoc
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<AbstractC1023460cdB, BaseListPresenter<AbstractC1023460cdB>>(abstractC1023460cdB) { // from class: X.0cFh
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 8000;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean init(Fragment fragment) {
                        if (this.mModel != 0) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        this.mPresenter.sendRequest(feedParam.getAid());
                    }
                };
            }
        });
        map.put("from_chat", new InterfaceC553750Lgw() { // from class: X.0lE3
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Aweme awemeById;
                Intrinsics.checkNotNullParameter(param, "param");
                IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
                if (iIMAwemeIdProvider != null) {
                    if (!TextUtils.isEmpty(param.getChatRoomPlayingRealAid())) {
                        awemeById = AwemeService.LJIJI().getAwemeById(param.getChatRoomPlayingRealAid());
                    } else {
                        awemeById = null;
                    }
                    param.setOperatorClzName("ExtDetailChatOperator");
                    CrashlyticsWrapper.log("im_video_play: generate ext operator");
                    C05ZV awemeDetailService = IMProxy.get().getAwemeDetailService();
                    boolean zIsFromChatRoomPlaying = param.isFromChatRoomPlaying();
                    awemeDetailService.getClass();
                    return new ExtDetailChatOperatorImpl(iIMAwemeIdProvider, awemeById, zIsFromChatRoomPlaying);
                }
                param.setOperatorClzName(C1405100mYj.class.getSimpleName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im_video_play: generate default operator ");
                sb.append(param.isFromChatDetail());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                final boolean zIsFromChatDetail = param.isFromChatDetail();
                return new InterfaceC1351250l9s(zIsFromChatDetail) { // from class: X.0mYj
                    public final C0G2I a = new C0G2I(false);
                    public WeakReference<InterfaceC2264641Ddj> b = null;
                    public final C2264681Ddn c = new C2264681Ddn();
                    public final boolean d;

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean cannotLoadLatest() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean cannotLoadMore() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean deleteItemByUid(String str) {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 7000;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean inOriginState() {
                        return true;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean isDataEmpty() {
                        return true;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean isHasMore() {
                        return true;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final Object getViewModel() {
                        return this.a;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean isLoading() {
                        return this.c.isLoading();
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final void unInit() {
                        this.b = null;
                        this.c.unBindView();
                        this.c.unBindModel();
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean init(Fragment fragment) {
                        if (this.d) {
                            return false;
                        }
                        return true;
                    }

                    {
                        this.d = false;
                        this.d = zIsFromChatDetail;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
                        this.b = new WeakReference<>(interfaceC2264641Ddj);
                        this.c.LJJ(interfaceC2264641Ddj);
                        this.c.bindModel(this.a);
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final boolean deleteItem(String str) {
                        WeakReference<InterfaceC2264641Ddj> weakReference = this.b;
                        if (weakReference != null && weakReference.get() != null) {
                            this.b.get().back();
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        this.c.a = feedParam.getEventType();
                        this.c.sendRequest(feedParam.getAid(), feedParam.getEventType());
                    }
                };
            }
        });
        map.put("from_no_request", new InterfaceC553750Lgw() { // from class: X.0Z3M
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3L(abstractC1023460cdB);
            }
        });
        map.put("from_olympic", new InterfaceC553750Lgw() { // from class: X.0lE6
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C0G2G, BaseListPresenter<C0G2G>>(abstractC1023460cdB) { // from class: X.0mYc
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 153246;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0mYe] */
                    {
                        if (JxFeListenEntranceExp.LIZ()) {
                            this.mModel = (!(abstractC1023460cdB instanceof C0G2G) || abstractC1023460cdB == null) ? new C0G2G() : abstractC1023460cdB;
                        } else {
                            this.mModel = new C0G2G();
                        }
                        this.mPresenter = new BaseListPresenter<C0G2G>() { // from class: X.0mYe
                            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
                            public final void onSuccess() {
                                super.onSuccess();
                                if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
                                    EventBusWrapper.post(new C1351430lAA());
                                }
                            }
                        };
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam);
                    }
                };
            }
        });
        map.put("from_commerce_banner", new InterfaceC553750Lgw() { // from class: X.0Lgv
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1405110mYk();
            }
        });
        map.put("from_inspire", new InterfaceC553750Lgw() { // from class: X.0Lh1
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<InspireFeedModel, C433580Gsb>() { // from class: X.0Gsa
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 20000;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0Gsb] */
                    {
                        this.mModel = new InspireFeedModel();
                        this.mPresenter = new BaseListPresenter<InspireFeedModel>() { // from class: X.0Gsb
                        };
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean init(Fragment owner) {
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        if (this.mModel != 0) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i), 20000, feedParam.extra.get("enter_from"), feedParam.extra.get("insert_aweme_ids"));
                    }
                };
            }
        });
        map.put("from_scrollable_video_diary", new InterfaceC553750Lgw() { // from class: X.0lE7
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1406320mah();
            }
        });
        map.put("flash_mob_topboard", new InterfaceC553750Lgw() { // from class: X.0kyQ
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1344130kyO();
            }
        });
        if (((Boolean) C2RouterFlowReplaceExp.LIZ.getValue()).booleanValue()) {
            map.put("homepage_square", new InterfaceC553750Lgw() { // from class: X.0Lgq
                @Override // X.InterfaceC553750Lgw
                public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                    AbstractC554310Lhq c0m1x;
                    Intrinsics.checkNotNullParameter(param, "param");
                    C2VariableStore.INSTANCE.getClass();
                    Object obj = C2VariableStore.LJIIIZ("homepage_square").LJIILJJIL;
                    if (!(obj instanceof C0M1X) || (c0m1x = (AbstractC554310Lhq) obj) == null) {
                        c0m1x = new C0M1X(null, null, 15);
                    }
                    return new C554280Lhn(c0m1x);
                }
            });
        }
        return map;
    }
}
