package com.ss.android.ugc.aweme.feed.adapter;

import X.C0HKO;
import X.C0LWL;
import X.C1020950cZ8;
import X.C1023970ce0;
import X.C1081320e8V;
import X.C1093580eSH;
import X.C14BS;
import X.C1666030tLa;
import X.C1673850tYC;
import X.C1673870tYE;
import X.C1673900tYH;
import X.C1673910tYI;
import X.C19353610gt;
import X.C1EYU;
import X.C1EYW;
import X.C1ISK;
import X.C20279914Gs;
import X.C21629419e5;
import X.C21629519e6;
import X.C2287301EYb;
import X.C800630VMc;
import X.C8244033v;
import X.C938403et;
import X.C938870aQk;
import X.InterfaceC1023300ccv;
import X.InterfaceC1024010ce4;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import X.InterfaceC1673940tYL;
import X.InterfaceC1673950tYM;
import X.InterfaceC20178413qd;
import X.InterfaceC202373140i;
import X.InterfaceC202564147r;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import Y.ACallableS62S0300000_33;
import Y.AComparatorS55S0000000_1;
import android.content.Context;
import android.database.DataSetObservable;
import android.os.MessageQueue;
import android.os.Trace;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.viewpager.IPageFetcher;
import com.ss.android.ugc.aweme.experiment.FormatFeedCardExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.videobullet.VideoActivityCardAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.PreloadVideoInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.MainThreadIdleWorker;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.VideoViewHolderTypeProvider;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.forward.holder.BarrageForwardVideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import com.ss.android.ugc.aweme.live.settings.LiveUserGsonOpt;
import com.ss.android.ugc.aweme.settings.AdPhotosViewHolderDivideSettings;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.specact.activitycard.ActivityCardResourceSetting;
import com.ss.android.ugc.aweme.specact.legacy.IActivityCardResourceSetting;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public abstract class AbstractFeedAdapter extends C1EYU<Aweme, IFeedViewHolder> implements InterfaceC202373140i, IPageFetcher {
    public InterfaceC20178413qd A;
    public final C1673900tYH B;
    public boolean C;
    public long D;
    public InterfaceC1673940tYL E;
    public InterfaceC1673950tYM F;
    public final List<InterfaceC1023300ccv> G;
    public final Lazy H;
    public final DataAsyncProcessor I;

    /* renamed from: J, reason: collision with root package name */
    public final InterfaceC1657860t8P f9768J;
    public View K;
    public final Lazy L;
    public boolean M;
    public boolean N;
    public final Context i;
    public final LayoutInflater j;
    public final InterfaceC2238708j8<C21629419e5> k;
    public final InterfaceC1659530tB6 l;

    /* renamed from: m, reason: collision with root package name */
    public final Fragment f9769m;
    public final View.OnTouchListener n;
    public final BaseFeedPageParams o;
    public final InterfaceC928600aAB p;
    public final Map<Integer, FeedTypeConfig> q;
    public final C1666030tLa r;
    public final C1673850tYC s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9770t;
    public boolean u;
    public long v;
    public final DataSetObservable w;
    public boolean x;
    public boolean y;
    public final C20279914Gs z;

    public AbstractFeedAdapter() {
        throw null;
    }

    public abstract List<FeedTypeConfig> LJJJ();

    public boolean LJJLIIIJJIZ() {
        return false;
    }

    public void LJJLIIIJLLLLLLLZ() {
    }

    public List<InterfaceC1023300ccv> LJJJJLI() {
        return this.G;
    }

    public ImageViewHolderTypeConfig LJJJJZ() {
        return DefaultImageViewHolderTypeConfig.LJFF;
    }

    public VideoViewHolderTypeConfig LJJJLZIJ() {
        return DefaultVideoViewHolderTypeConfig.LJFF;
    }

    public boolean LJJLIIIJILLIZJL() {
        return this.x;
    }

    static {
        new Object() { // from class: X.0tYK
        };
    }

    @Override // X.InterfaceC202373140i
    public final void LJIIIZ() {
        setData(null);
    }

    public List<Aweme> LJJJLIIL() {
        return this.r.LIZ;
    }

    public final C2287301EYb LJJLIIIJL() {
        C2287301EYb mRecyclePool = this.a;
        Intrinsics.checkNotNullExpressionValue(mRecyclePool, "mRecyclePool");
        return mRecyclePool;
    }

    public final String getEventType() {
        return this.o.LIZIZ();
    }

    public List<Aweme> getItems() {
        return this.r.LIZ;
    }

    public final StoryListViewHolderTypeConfig LJJJLL() {
        return new StoryListViewHolderTypeConfig(new ALambdaS917S0100000_33(this, 247));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.r.LIZ.size();
    }

    public final Map<Integer, FeedTypeConfig> getFeedTypeConfigMap() {
        return (Map) this.H.getValue();
    }

    public HardAdHolderTypeConfig getHardAdViewHolderTypeConfig() {
        return new HardAdHolderTypeConfig(new ALambdaS917S0100000_33(this, 245));
    }

    public SoftAdHolderTypeConfig getSoftAdViewHolderTypeConfig() {
        return new SoftAdHolderTypeConfig(new ALambdaS917S0100000_33(this, 246));
    }

    @Override // X.C1EYU
    public final boolean LJJIJIIJIL() {
        if (C1673910tYI.LIZ.LIZIZ() && ((Boolean) this.L.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void preloadTypeConfig() {
        if (Intrinsics.areEqual(getEventType(), "homepage_hot") && !AdapterTypeConfigPreloadExp.LIZIZ && ((Boolean) AdapterTypeConfigPreloadExp.LIZ.getValue()).booleanValue()) {
            AdapterTypeConfigPreloadExp.LIZIZ = true;
            MainThreadIdleWorker.LIZ(new MessageQueue.IdleHandler() { // from class: X.0aYP
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    Aweme aweme = new Aweme();
                    TypeParams typeParams = new TypeParams(aweme, 0, this.LIZ.i, CollectionsKt__CollectionsJVMKt.listOf(aweme), "homepage_hot", 1, false, 0);
                    try {
                        for (Map.Entry<Integer, FeedTypeConfig> entry : this.LIZ.getFeedTypeConfigMap().entrySet()) {
                            entry.getKey().intValue();
                            entry.getValue().LIZIZ.invoke(typeParams);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.AbstractFeedAdapter$preloadTypeConfig$1", "queueIdle", "java/lang/Exception", ProfileManager.VERSION);
                        FeedCommonLogger.LIZ.LIZIZ("preloadTypeConfig", e);
                    }
                    return false;
                }
            });
        }
    }

    public final List<FeedTypeConfig> LJJJJIZL() {
        ArrayList arrayList = new ArrayList();
        if (C8244033v.LIZ()) {
            return arrayList;
        }
        arrayList.add(new BarrageStoryListViewHolderTypeConfig(new ALambdaS917S0100000_33(this, 242)));
        arrayList.add(BarrageHorizonPhotosViewHolderTypeConfig.LJFF);
        arrayList.add(BarrageHorizonStoryViewHolderTypeConfig.LJFF);
        arrayList.add(BarrageHorizonSlidesViewHolderTypeConfig.LJFF);
        arrayList.add(new BarrageImageViewHolderTypeConfig(new ALambdaS917S0100000_33(this, 243)));
        arrayList.add(new BarrageVideoViewHolderTypeConfig(new ALambdaS917S0100000_33(this, 244)));
        BarrageForwardVideoViewHolderTypeConfig barrageForwardVideoViewHolderTypeConfigLIZ = C1093580eSH.LIZIZ.LIZIZ().LIZ();
        if ((barrageForwardVideoViewHolderTypeConfigLIZ instanceof BarrageViewHolderTypeConfig) && barrageForwardVideoViewHolderTypeConfigLIZ != null) {
            arrayList.add(barrageForwardVideoViewHolderTypeConfigLIZ);
        }
        return arrayList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" notifyDataSetChanged() begin eventType: ");
        sb.append(getEventType());
        sb.append(" pageType ");
        sb.append(this.o.LIZLLL());
        sb.append(" count: ");
        sb.append(getCount());
        feedCommonLogger.i("AbstractFeedAdapter", StringBuilderCache.release(sb));
        this.w.notifyChanged();
        C1673900tYH c1673900tYH = this.B;
        List<Aweme> items = getItems();
        c1673900tYH.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        Map<String, InterfaceC1024010ce4> map = C1020950cZ8.LIZ;
        FeedParam feedParamLJ = c1673900tYH.LIZ.LJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
        if (!C1020950cZ8.LIZIZ(feedParamLJ)) {
            String eventType = feedParamLJ.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            InterfaceC1024010ce4 interfaceC1024010ce4LIZ = C1020950cZ8.LIZ(eventType);
            if (interfaceC1024010ce4LIZ != null) {
                interfaceC1024010ce4LIZ.LIZJ(items);
            }
        }
        super.notifyDataSetChanged();
        C1673900tYH c1673900tYH2 = this.B;
        List<Aweme> items2 = getItems();
        c1673900tYH2.getClass();
        Intrinsics.checkNotNullParameter(items2, "items");
        FeedParam feedParamLJ2 = c1673900tYH2.LIZ.LJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJ2, "getParam(...)");
        if (!C1020950cZ8.LIZIZ(feedParamLJ2)) {
            String eventType2 = feedParamLJ2.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
            InterfaceC1024010ce4 interfaceC1024010ce4LIZ2 = C1020950cZ8.LIZ(eventType2);
            if (interfaceC1024010ce4LIZ2 != null) {
                interfaceC1024010ce4LIZ2.LJFF(items2);
            }
        }
        InterfaceC1673940tYL interfaceC1673940tYL = this.E;
        if (interfaceC1673940tYL != null) {
            interfaceC1673940tYL.notifyDataSetChanged();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(hashCode());
        sb2.append("  notifyDataSetChanged() end count: ");
        sb2.append(getCount());
        feedCommonLogger.i("AbstractFeedAdapter", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC202373140i
    public final void LJIIJ(InterfaceC1673940tYL interfaceC1673940tYL) {
        this.E = interfaceC1673940tYL;
    }

    @Override // X.C1EYU
    public final int LJJIJ(int i) {
        return getItemViewType(i);
    }

    public Aweme LJJJJJ(int i) {
        return this.r.LIZ(i);
    }

    public Aweme LJJJJZI(int i) {
        return getItem(i);
    }

    @Override // X.AbstractC1674020tYT
    public Object LJJ(int i) {
        Aweme awemeLIZ = this.r.LIZ(i);
        if (awemeLIZ == null) {
            return Integer.valueOf(i);
        }
        return awemeLIZ;
    }

    @Override // X.C1EYU
    public final void LJJIJIL(View view) {
        IFeedViewHolder iFeedViewHolderLJJJZ;
        if (view == null || (iFeedViewHolderLJJJZ = LJJJZ(view)) == null) {
            return;
        }
        iFeedViewHolderLJJJZ.onInstantiateItem();
    }

    @Override // X.C1EYU
    public final void LJJIJL(Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(o);
        if (iFeedViewHolderLJJJZ != null) {
            iFeedViewHolderLJJJZ.onRecycle();
        }
    }

    public void LJJJJI(int i) {
        if (i >= 0 && i < getCount()) {
            getItems().remove(i);
        }
    }

    public FeedImageViewHolder LJJJJJL(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new FeedImageViewHolder(params);
    }

    public VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new VideoViewHolder(params);
    }

    public final boolean LJJLIIIJLJLI(int i) {
        Trace.beginSection("preloadViewHolder");
        boolean zPreloadViewHolder = preloadViewHolder(i, false);
        Trace.endSection();
        return zPreloadViewHolder;
    }

    @Override // X.C1EYU, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(container, "container");
        super.finishUpdate(container);
        C19353610gt.LIZJ(this.o.LIZIZ()).LJIILJJIL();
    }

    public Aweme getItem(int i) {
        Aweme awemeLIZ = this.r.LIZ(i);
        if (LJJLIIIJJIZ() && C21629519e6.LJJLIIIJLJLI(awemeLIZ)) {
            return this.f9768J.sw(awemeLIZ);
        }
        return awemeLIZ;
    }

    public final FeedTypeConfig getTypeConfigByType(int i) {
        FeedTypeConfig feedTypeConfig = getFeedTypeConfigMap().get(Integer.valueOf(i));
        if (feedTypeConfig == null) {
            return LJJJLZIJ();
        }
        return feedTypeConfig;
    }

    public Aweme LJJL(int i) {
        Aweme awemeLJJLI;
        Aweme awemeLIZ = this.r.LIZ(i);
        if (awemeLIZ != null) {
            ShareDependService.LIZ.getClass();
            awemeLJJLI = C1081320e8V.LIZ().LJJLI(awemeLIZ);
        } else {
            awemeLJJLI = null;
        }
        if (LJJLIIIJJIZ() && C21629519e6.LJJLIIIJLJLI(awemeLJJLI)) {
            return awemeLJJLI;
        }
        return LJJJJZI(i);
    }

    @Override // X.C1EYU
    public final int LJJIIZ(View view) {
        Object tag;
        String simpleName = null;
        if (view != null) {
            tag = view.getTag(R.id.iim);
        } else {
            tag = null;
        }
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expect tag is type int,but no:");
        sb.append(tag);
        sb.append(' ');
        if (view != null) {
            simpleName = view.getClass().getSimpleName();
        }
        sb.append(simpleName);
        feedCommonLogger.LIZIZ("getItemViewTypeForConvertView", new RuntimeException(StringBuilderCache.release(sb)));
        return 0;
    }

    public final IFeedViewHolder LJJJZ(Object obj) {
        Object tag;
        View view;
        View viewLIZ;
        View view2;
        Object tag2;
        if (this.C) {
            if (obj instanceof C1EYW) {
                C1EYW c1eyw = (C1EYW) obj;
                if (c1eyw.LJFF != null && (viewLIZ = c1eyw.LIZ()) != null) {
                    tag2 = viewLIZ.getTag(R.id.iij);
                } else {
                    tag2 = null;
                }
            } else {
                if ((obj instanceof View) && (viewLIZ = (View) obj) != null) {
                    Object tag3 = viewLIZ.getTag(R.id.iii);
                    if ((tag3 instanceof View) && (view2 = (View) tag3) != null) {
                        viewLIZ = view2;
                    }
                    tag2 = viewLIZ.getTag(R.id.iij);
                }
                tag2 = null;
            }
            if (!(tag2 instanceof IFeedViewHolder)) {
                return null;
            }
            return (IFeedViewHolder) tag2;
        }
        if ((obj instanceof View) && (view = (View) obj) != null) {
            tag = view.getTag(R.id.iij);
        } else {
            tag = null;
        }
        if (!(tag instanceof IFeedViewHolder)) {
            return null;
        }
        return (IFeedViewHolder) tag;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getPageWidth(int r4) {
        /*
            r3 = this;
            X.0tLa r0 = r3.r
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZ(r4)
            if (r2 == 0) goto L44
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r3.o
            com.ss.android.ugc.aweme.feed.param.FeedParam r1 = r0.LJ()
            java.lang.String r0 = "getParam(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeExtentsions.LIZ(r2, r1)
            if (r0 == 0) goto L44
            android.view.View r0 = r3.K
            if (r0 == 0) goto L3c
            int r0 = r0.getMeasuredHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L3c
            int r1 = r1.intValue()
        L2f:
            int r0 = X.C14HE.LJIJ
            int r2 = r0 + 1
            int r0 = r1 * r2
            if (r0 <= 0) goto L3f
            float r1 = (float) r1
            float r0 = (float) r2
            float r0 = r0 + r1
            float r0 = r0 / r1
            return r0
        L3c:
            int r1 = X.C14HE.LJIJI
            goto L2f
        L3f:
            float r0 = super.getPageWidth(r4)
            return r0
        L44:
            float r0 = super.getPageWidth(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.getPageWidth(int):float");
    }

    @Override // X.C1EYU
    public final void unbindView(View view) {
        IFeedViewHolder iFeedViewHolder;
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.iij);
        }
        if ((tag instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) tag) != null) {
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(" holder.unbind() ");
            sb.append(iFeedViewHolder.hashCode());
            sb.append(' ');
            sb.append(getCount());
            feedCommonLogger.i("AbstractFeedAdapter", StringBuilderCache.release(sb));
            iFeedViewHolder.unBind();
            if (this.F != null) {
                DPlayerFeedUtilsKt.LJIILIIL(iFeedViewHolder);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [V, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [V, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder, java.lang.Object] */
    public void LJIJJ(C1EYW<Aweme, IFeedViewHolder> lazyItem) {
        IFeedViewHolder iFeedViewHolder;
        IFeedViewHolder iFeedViewHolder2;
        String str;
        Intrinsics.checkNotNullParameter(lazyItem, "lazyItem");
        int i = lazyItem.LIZ;
        Aweme awemeLJJL = LJJL(i);
        int i2 = lazyItem.LIZIZ;
        View viewLIZ = lazyItem.LIZ();
        ?? LJJJZ = LJJJZ(viewLIZ);
        viewLIZ.setTag(R.id.yb__res_0x7f0a9f22, this.A);
        if (awemeLJJL != null && awemeLJJL.configType == null) {
            Object tag = viewLIZ.getTag(R.id.iih);
            String simpleName = null;
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                str = null;
            }
            awemeLJJL.configType = str;
            if (LJJJZ != 0) {
                simpleName = LJJJZ.getClass().getSimpleName();
            }
            awemeLJJL.holderType = simpleName;
        }
        if (LJJJZ == 0) {
            IFeedViewHolder iFeedViewHolder3 = lazyItem.LJI;
            if (iFeedViewHolder3 != null) {
                iFeedViewHolder2 = iFeedViewHolder3;
            } else {
                FeedTypeConfig feedTypeConfigLJJJLZIJ = getFeedTypeConfigMap().get(Integer.valueOf(i2));
                if (feedTypeConfigLJJJLZIJ == null) {
                    feedTypeConfigLJJJLZIJ = LJJJLZIJ();
                }
                IFeedViewHolder holder = feedTypeConfigLJJJLZIJ.LIZLLL.invoke(LJJJIL(i2, viewLIZ));
                Intrinsics.checkNotNullParameter(holder, "holder");
                lazyItem.LJI = holder;
                iFeedViewHolder2 = holder;
            }
            viewLIZ.setTag(R.id.iij, iFeedViewHolder2);
            lazyItem.LIZLLL.setTag(R.id.iij, iFeedViewHolder2);
            iFeedViewHolder = iFeedViewHolder2;
        } else {
            iFeedViewHolder = LJJJZ;
            if (lazyItem.LJI == null) {
                lazyItem.LJI = LJJJZ;
                lazyItem.LIZLLL.setTag(R.id.iij, LJJJZ);
                iFeedViewHolder = LJJJZ;
            }
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" holder.bind() lazy position ");
        sb.append(i);
        sb.append(' ');
        sb.append(iFeedViewHolder.hashCode());
        sb.append(' ');
        sb.append(getCount());
        feedCommonLogger.i("AbstractFeedAdapter", StringBuilderCache.release(sb));
        iFeedViewHolder.bind(awemeLJJL, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b A[LOOP:0: B:5:0x0013->B:36:0x008b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[EDGE_INSN: B:37:0x0085->B:33:0x0085 BREAK  A[LOOP:0: B:5:0x0013->B:36:0x008b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIL(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "uid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.List r0 = r7.getItems()
            int r0 = r0.size()
            int r3 = r0 + (-1)
            r6 = 0
            if (r3 < 0) goto L8a
            r6 = 0
        L13:
            int r5 = r3 + (-1)
            java.util.List r0 = r7.getItems()
            java.lang.Object r4 = r0.get(r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.String r0 = r4.getAuthorUid()
            boolean r0 = android.text.TextUtils.equals(r8, r0)
            r2 = 1
            if (r0 != 0) goto L7f
            java.lang.String r1 = r7.getEventType()
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L83
            java.lang.String r0 = r4.getProfileUid()
            boolean r0 = android.text.TextUtils.equals(r8, r0)
            if (r0 != 0) goto L7f
            java.lang.String r0 = r4.getProfileUid()
            if (r0 == 0) goto L4c
            int r0 = r0.length()
            if (r0 != 0) goto L83
        L4c:
            com.ss.ugc.aweme.CooperationInfoStruct r0 = r4.cooperationInfo
            if (r0 == 0) goto L83
            java.util.List<com.ss.ugc.aweme.CoCreatorStruct> r0 = r0.coCreators
            if (r0 == 0) goto L83
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto L83
            com.ss.ugc.aweme.CooperationInfoStruct r0 = r4.cooperationInfo
            if (r0 == 0) goto L83
            java.util.List<com.ss.ugc.aweme.CoCreatorStruct> r0 = r0.coCreators
            if (r0 == 0) goto L83
            java.util.Iterator r2 = r0.iterator()
        L68:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.ugc.aweme.CoCreatorStruct r0 = (com.ss.ugc.aweme.CoCreatorStruct) r0
            java.lang.String r0 = r0.uid
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L68
            if (r1 == 0) goto L83
        L7f:
            r7.LJJJJI(r3)
            r6 = 1
        L83:
            if (r5 >= 0) goto L8b
            if (r6 == 0) goto L8a
            r7.notifyDataSetChanged()
        L8a:
            return r6
        L8b:
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.LJJLIL(java.lang.String):boolean");
    }

    public void setData(List<? extends Aweme> list) {
        List listFilterNotNull;
        if (LJJLIIIJILLIZJL()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            boolean z = this.y;
            feedRecallHelper.getClass();
            FeedRecallHelper.LIZJ(list, z);
        }
        C1023970ce0 c1023970ce0 = new C1023970ce0(this.f9769m, getEventType(), LJJLIIIJJIZ());
        if (list != null) {
            for (Aweme aweme : list) {
                Iterator<T> it = LJJJJLI().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1023300ccv) it.next()).LIZ(c1023970ce0, aweme);
                }
            }
        }
        C1666030tLa c1666030tLa = this.r;
        c1666030tLa.LIZ.clear();
        if (list != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        } else {
            listFilterNotNull = null;
        }
        C0LWL.LIZ(c1666030tLa.LIZ, listFilterNotNull);
        LJJLIIIJLLLLLLLZ();
        notifyDataSetChanged();
        DataAsyncProcessor dataAsyncProcessor = this.I;
        List<Aweme> items = getItems();
        if (!dataAsyncProcessor.LIZJ.isEmpty() && !dataAsyncProcessor.LIZIZ) {
            if (items != null && !items.isEmpty()) {
                int size = items.size();
                int i = size - dataAsyncProcessor.LIZ;
                dataAsyncProcessor.LIZ = size;
                if (i > 0) {
                    dataAsyncProcessor.LIZIZ = true;
                    SparseArray sparseArray = new SparseArray(i);
                    for (int i2 = size - i; i2 < size; i2++) {
                        sparseArray.put(i2, items.get(i2));
                    }
                    Task.callInBackground(new ACallableS62S0300000_33(dataAsyncProcessor, sparseArray, items, 0));
                    return;
                }
                return;
            }
            dataAsyncProcessor.LIZLLL.clear();
            dataAsyncProcessor.LIZ = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0079 A[SYNTHETIC] */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getItemPosition(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.getItemPosition(java.lang.Object):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r14.N != false) goto L14;
     */
    @Override // X.C1EYU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getItemViewType(int r15) {
        /*
            r14 = this;
            boolean r0 = com.ss.android.ugc.aweme.feed.adapter.AdapterTypeConfigPreloadExp.LIZIZ
            r2 = 1
            if (r0 != 0) goto L7
            com.ss.android.ugc.aweme.feed.adapter.AdapterTypeConfigPreloadExp.LIZIZ = r2
        L7:
            boolean r1 = com.ss.android.ugc.aweme.experiment.ViewPagerPopulateOptAB.LIZJ
            java.lang.String r0 = "getEventType(...)"
            r7 = r15
            if (r1 != 0) goto L2e
            com.ss.android.ugc.aweme.experiment.LaunchConfig r1 = com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB.LIZIZ()
            boolean r1 = r1.LIZJ()
            if (r1 == 0) goto L99
            boolean r1 = r14.M
            if (r1 != 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            java.lang.String r1 = r1.LIZIZ()
            boolean r1 = com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB.LIZJ(r1)
            r14.N = r1
            r14.M = r2
        L2a:
            boolean r1 = r14.N
            if (r1 == 0) goto L99
        L2e:
            r14.LJJL(r7)
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r14.LJJJJJ(r7)
            if (r6 == 0) goto L104
            java.util.Map r1 = r14.getFeedTypeConfigMap()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r4 = r1.iterator()
        L43:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L104
            java.lang.Object r2 = r4.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r1 = r2.getKey()
            java.lang.Number r1 = (java.lang.Number) r1
            int r3 = r1.intValue()
            java.lang.Object r1 = r2.getValue()
            com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig r1 = (com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig) r1
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.adapter.TypeParams, java.lang.Boolean> r2 = r1.LIZIZ
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r5 = new com.ss.android.ugc.aweme.feed.adapter.TypeParams
            android.content.Context r8 = r14.i
            java.util.List r9 = r14.getItems()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            java.lang.String r10 = r1.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            int r11 = r1.LIZ()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            boolean r12 = r1.LJIIIIZZ()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            int r13 = r1.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            r1.getClass()
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r1 = r2.invoke(r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L43
            return r3
        L99:
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r14.LJJJJJ(r7)
            if (r6 == 0) goto L104
            java.util.Map r1 = r14.getFeedTypeConfigMap()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r4 = r1.iterator()
        Lab:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L104
            java.lang.Object r2 = r4.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r1 = r2.getKey()
            java.lang.Number r1 = (java.lang.Number) r1
            int r3 = r1.intValue()
            java.lang.Object r1 = r2.getValue()
            com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig r1 = (com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig) r1
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.adapter.TypeParams, java.lang.Boolean> r2 = r1.LIZIZ
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r5 = new com.ss.android.ugc.aweme.feed.adapter.TypeParams
            r14.LJJL(r7)
            android.content.Context r8 = r14.i
            java.util.List r9 = r14.getItems()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            java.lang.String r10 = r1.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            int r11 = r1.LIZ()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            boolean r12 = r1.LJIIIIZZ()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            int r13 = r1.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r14.o
            r1.getClass()
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r1 = r2.invoke(r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lab
            return r3
        L104:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.getItemViewType(int):int");
    }

    public static boolean LJJLIIIJJI(IFeedViewHolder holder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (aweme == holder.getWrappedOriginalAweme()) {
            return true;
        }
        return false;
    }

    @Override // X.C1EYU
    public final boolean LJJIIJ(int i, View view) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag(R.id.iim);
        Object tag2 = view.getTag(R.id.iij);
        if (!C0HKO.LIZ(tag, Integer.valueOf(i)) || tag2 == null) {
            return false;
        }
        return true;
    }

    public int LJJLIIJ(int i, boolean z) {
        if (!LJJLIIIJILLIZJL()) {
            return 0;
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        List<Aweme> items = getItems();
        boolean z2 = this.y;
        feedRecallHelper.getClass();
        int iLJI = FeedRecallHelper.LJI(i, items, z, z2);
        notifyDataSetChanged();
        return iLJI;
    }

    public final boolean LJJJI(IFeedViewHolder holder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LJJLIIIJJIZ()) {
            if ((C21629519e6.LJJLIIIJLJLI(aweme) || C21629519e6.LJJLIIIJLJLI(holder.getWrappedOriginalAweme())) && aweme != holder.getWrappedOriginalAweme()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.C1EYY
    public final View LJIJJLI(int i, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        FeedTypeConfig feedTypeConfigLJJJLZIJ = getFeedTypeConfigMap().get(Integer.valueOf(i));
        if (feedTypeConfigLJJJLZIJ == null) {
            feedTypeConfigLJJJLZIJ = LJJJLZIJ();
        }
        Function1<C938403et, View> function1 = feedTypeConfigLJJJLZIJ.LIZJ;
        Context context = this.i;
        LayoutInflater layoutInflater = this.j;
        String strLIZIZ = this.o.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEventType(...)");
        View viewInvoke = function1.invoke(new C938403et(container, context, layoutInflater, strLIZIZ, this.o.LIZ(), false));
        viewInvoke.setTag(R.id.iim, Integer.valueOf(i));
        viewInvoke.setTag(R.id.iih, feedTypeConfigLJJJLZIJ.LIZ());
        return viewInvoke;
    }

    public VideoViewHolderProducerParams LJJJIL(int i, View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.k;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.l;
        Fragment fragment = this.f9769m;
        View.OnTouchListener onTouchListener = this.n;
        BaseFeedPageParams baseFeedPageParams = this.o;
        InterfaceC928600aAB interfaceC928600aAB = this.p;
        C20279914Gs c20279914Gs = this.z;
        String eventType = getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        VideoViewHolderProducerParams videoViewHolderProducerParams = new VideoViewHolderProducerParams(convertView, i, interfaceC2238708j8, interfaceC1659530tB6, fragment, onTouchListener, baseFeedPageParams, interfaceC928600aAB, c20279914Gs, eventType, this.v);
        if (videoViewHolderProducerParams.LJ instanceof InterfaceC202564147r) {
            videoViewHolderProducerParams.LJIIJJI.LIZLLL = C14BS.LIZIZ.LJII().LLJLLIL(((InterfaceC202564147r) videoViewHolderProducerParams.LJ).n3());
        }
        return videoViewHolderProducerParams;
    }

    public void LJJLIIIIJ(int i, Aweme aweme) {
        if (aweme == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbstractFeedAdapter insert position:");
            sb.append(i);
            sb.append(", count:");
            sb.append(getCount());
            sb.append(", aweme is null");
            Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        if (i >= 0 && i <= getCount()) {
            getItems().add(i, aweme);
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("position out of range");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AbstractFeedAdapter insert position:");
        sb2.append(i);
        sb2.append(", count:");
        sb2.append(getCount());
        sb2.append(",  index of range");
        Ensure.ensureNotReachHere(illegalArgumentException, StringBuilderCache.release(sb2));
    }

    public final boolean preloadViewHolder(int i, boolean z) {
        if (!this.f9769m.isAdded()) {
            return false;
        }
        FeedTypeConfig typeConfigByType = getTypeConfigByType(i);
        View viewLJFF = this.a.LJFF(typeConfigByType.LIZ);
        if (viewLJFF != null) {
            viewLJFF.setTag(R.id.iih, typeConfigByType.LIZ());
        } else {
            if (z) {
                return false;
            }
            viewLJFF = createItemView(typeConfigByType, new FrameLayout(this.i), false);
        }
        viewLJFF.setTag(R.id.yb__res_0x7f0a9f22, this.A);
        IFeedViewHolder iFeedViewHolderLJJJJ = LJJJJ(typeConfigByType, viewLJFF, i);
        viewLJFF.setTag(R.id.iim, Integer.valueOf(i));
        viewLJFF.setTag(R.id.iij, iFeedViewHolderLJJJJ);
        this.a.LIZJ(i, viewLJFF);
        return true;
    }

    public final boolean replace(Aweme aweme, int i) {
        if (aweme == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbstractFeedAdapter replace position:");
            sb.append(i);
            sb.append(", count:");
            sb.append(getCount());
            sb.append(", aweme is null");
            Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
            return false;
        }
        if (i >= 0 && i < getItems().size()) {
            getItems().remove(i);
            getItems().add(i, aweme);
            setData(new ArrayList(getItems()));
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("position out of range");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AbstractFeedAdapter insert replace:");
        sb2.append(i);
        sb2.append(", count:");
        sb2.append(getCount());
        sb2.append(",  index of range");
        Ensure.ensureNotReachHere(illegalArgumentException, StringBuilderCache.release(sb2));
        return false;
    }

    @Override // X.C1EYY
    public final void LIZLLL(int i, long j, boolean z) {
        this.l.feedViewPagerContext().a.lazyLoadVHSuccess(i, j, z);
    }

    @Override // com.ss.android.ugc.aweme.common.widget.viewpager.IPageFetcher
    public View prefetchItemView(int i, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!this.f9769m.isAdded()) {
            return null;
        }
        View viewCreateItemView = createItemView(getTypeConfigByType(i), parent, z);
        viewCreateItemView.setTag(R.id.iim, Integer.valueOf(i));
        viewCreateItemView.setTag(R.id.yb__res_0x7f0a9f22, this.A);
        return viewCreateItemView;
    }

    public final IFeedViewHolder LJJJJ(FeedTypeConfig feedTypeConfig, View view, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create holder: ");
        sb.append(i);
        Trace.beginSection(StringBuilderCache.release(sb));
        IFeedViewHolder iFeedViewHolderInvoke = feedTypeConfig.LIZLLL.invoke(LJJJIL(i, view));
        Trace.endSection();
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createViewHolder:");
        sb2.append(feedTypeConfig.LIZ());
        sb2.append(' ');
        sb2.append(iFeedViewHolderInvoke.hashCode());
        sb2.append(' ');
        sb2.append(view.getContext());
        feedCommonLogger.e("AbstractFeedAdapter", StringBuilderCache.release(sb2), null);
        return iFeedViewHolderInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJLI(int i, int i2, List list) {
        if (list != null && !list.isEmpty() && i >= 0 && i < list.size() && i <= getCount()) {
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i + i3;
                Object obj = list.get(i4);
                if (obj != null) {
                    getItems().add(i4, obj);
                }
            }
            C1666030tLa c1666030tLa = this.r;
            List<Aweme> items = getItems();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : items) {
                if (hashSet.add(((Aweme) obj2).getAid())) {
                    arrayList.add(obj2);
                }
            }
            c1666030tLa.LIZ.clear();
            C0LWL.LIZ(c1666030tLa.LIZ, CollectionsKt___CollectionsKt.filterNotNull(arrayList));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJLIIIJ(int i, int i2, List list) {
        if (list == null || list.isEmpty() || i < 0 || i > getCount()) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = list.get(i3);
            if (obj != null) {
                getItems().add(i + i3, obj);
            }
        }
        List<Aweme> items = getItems();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : items) {
            if (hashSet.add(((Aweme) obj2).getAid())) {
                arrayList.add(obj2);
            }
        }
        setData(arrayList);
        return true;
    }

    public final View createItemView(FeedTypeConfig typeConfig, ViewGroup parent, boolean z) {
        View viewLJFF;
        Intrinsics.checkNotNullParameter(typeConfig, "typeConfig");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!z && (viewLJFF = this.a.LJFF(typeConfig.LIZ)) != null) {
            viewLJFF.setTag(R.id.iih, typeConfig.LIZ());
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createItemView:");
            sb.append(typeConfig.LIZ());
            sb.append(' ');
            sb.append(viewLJFF.hashCode());
            sb.append(' ');
            sb.append(viewLJFF.getContext());
            sb.append(' ');
            sb.append(Intrinsics.areEqual(viewLJFF.getContext(), this.i));
            feedCommonLogger.e("VHPreLoader", StringBuilderCache.release(sb), null);
            return viewLJFF;
        }
        Function1<C938403et, View> function1 = typeConfig.LIZJ;
        Context context = this.i;
        LayoutInflater layoutInflater = this.j;
        String strLIZIZ = this.o.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEventType(...)");
        View viewInvoke = function1.invoke(new C938403et(parent, context, layoutInflater, strLIZIZ, this.o.LIZ(), z));
        viewInvoke.setTag(R.id.iih, typeConfig.LIZ());
        FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createItemView:");
        sb2.append(typeConfig.LIZ());
        sb2.append(' ');
        sb2.append(viewInvoke.hashCode());
        sb2.append(' ');
        sb2.append(viewInvoke.getContext());
        sb2.append(' ');
        sb2.append(Intrinsics.areEqual(viewInvoke.getContext(), this.i));
        feedCommonLogger2.e("VHPreLoader", StringBuilderCache.release(sb2), null);
        return viewInvoke;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    @Override // X.AbstractC1674020tYT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJJI(int r11, java.lang.Object r12, int r13, java.lang.Object r14) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r1 = 0
            if (r0 == 0) goto Leb
            r2 = r12
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r2 == 0) goto Leb
            X.0e8V r0 = com.ss.android.ugc.aweme.share.ShareDependService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.share.ShareDependService r0 = X.C1081320e8V.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.LJJLI(r2)
            if (r5 == 0) goto Leb
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 == 0) goto Le6
            r2 = r14
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r2 == 0) goto Le6
            com.ss.android.ugc.aweme.share.ShareDependService r0 = X.C1081320e8V.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.LJJLI(r2)
            if (r3 == 0) goto Le6
            boolean r0 = r5.isNotFreeSeriesAweme()
            r2 = 1
            if (r0 != 0) goto L51
            boolean r0 = X.C1694890u68.LIZIZ(r5)
            if (r0 != 0) goto L51
            boolean r0 = X.C1694890u68.LJ(r5)
            if (r0 != 0) goto L51
            boolean r0 = X.C1694890u68.LIZLLL(r5)
            if (r0 == 0) goto Lb8
            boolean r0 = X.C1693080u3D.LIZLLL(r5)
            if (r0 == 0) goto Lb8
            boolean r0 = X.C1693080u3D.LJIIIZ(r5)
            if (r0 == 0) goto Lb8
        L51:
            int r4 = r5.getSeriesPaidStatus()
            int r0 = r3.getSeriesPaidStatus()
            if (r4 != r0) goto Lb6
            long r8 = r5.seriesTotalPrice()
            long r6 = r3.seriesTotalPrice()
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto Lb6
        L67:
            r7 = 1
        L68:
            X.0u4p r0 = X.C1694080u4p.LIZIZ
            boolean r0 = r0.LJ(r5)
            r6 = r0 ^ 1
            boolean r0 = r5.isLive()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r5.getRequestId()
            if (r0 == 0) goto L7d
            r1 = r0
        L7d:
            java.lang.String r0 = r3.getRequestId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lb4
            r4 = 0
        L88:
            if (r5 != r3) goto Lb2
            r1 = 1
        L8b:
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r10.o
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto Lcd
            boolean r0 = r0.getIsInMentionFeed()
            if (r0 != r2) goto Lcd
            if (r1 == 0) goto Lcb
            java.lang.String r1 = r5.getSpotAid()
            java.lang.String r0 = r3.getSpotAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcb
            if (r7 == 0) goto Lcb
            if (r4 == 0) goto Lcb
            if (r6 == 0) goto Lcb
            return r2
        Lb2:
            r1 = 0
            goto L8b
        Lb4:
            r4 = 1
            goto L88
        Lb6:
            r7 = 0
            goto L68
        Lb8:
            boolean r0 = X.C1694880u67.LIZLLL(r5)
            if (r0 != 0) goto L51
            boolean r0 = X.C1694880u67.LIZJ(r5)
            if (r0 != 0) goto L51
            boolean r0 = X.C1694880u67.LIZ(r5)
            if (r0 == 0) goto L67
            goto L51
        Lcb:
            r2 = 0
            return r2
        Lcd:
            if (r5 != r3) goto Le4
            java.lang.String r1 = r5.getSpotAid()
            java.lang.String r0 = r3.getSpotAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le4
            if (r7 == 0) goto Le4
            if (r4 == 0) goto Le4
            if (r6 == 0) goto Le4
            return r2
        Le4:
            r2 = 0
            return r2
        Le6:
            boolean r0 = super.LJJI(r11, r12, r13, r14)
            return r0
        Leb:
            boolean r0 = super.LJJI(r11, r12, r13, r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.LJJI(int, java.lang.Object, int, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025d A[PHI: r32 r33
      0x025d: PHI (r32v3 int) = (r32v1 int), (r32v4 int) binds: [B:182:0x0315, B:129:0x0259] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r33v2 int) = (r33v0 int), (r33v3 int) binds: [B:182:0x0315, B:129:0x0259] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0313 A[PHI: r32
      0x0313: PHI (r32v1 int) = (r32v0 int), (r32v4 int), (r32v4 int), (r32v4 int), (r32v4 int) binds: [B:179:0x030f, B:122:0x0245, B:124:0x024b, B:126:0x024f, B:128:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x031f A[PHI: r8 r12 r13 r39 r40
      0x031f: PHI (r8v2 java.lang.String) = (r8v4 java.lang.String), (r8v5 java.lang.String) binds: [B:103:0x020e, B:185:0x031d] A[DONT_GENERATE, DONT_INLINE]
      0x031f: PHI (r12v2 java.lang.String) = (r12v4 java.lang.String), (r12v5 java.lang.String) binds: [B:103:0x020e, B:185:0x031d] A[DONT_GENERATE, DONT_INLINE]
      0x031f: PHI (r13v2 java.lang.String) = (r13v4 java.lang.String), (r13v5 java.lang.String) binds: [B:103:0x020e, B:185:0x031d] A[DONT_GENERATE, DONT_INLINE]
      0x031f: PHI (r39v0 boolean) = (r39v2 boolean), (r39v3 boolean) binds: [B:103:0x020e, B:185:0x031d] A[DONT_GENERATE, DONT_INLINE]
      0x031f: PHI (r40v0 java.lang.Boolean) = (r40v2 java.lang.Boolean), (r40v3 java.lang.Boolean) binds: [B:103:0x020e, B:185:0x031d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0349 A[PHI: r13
      0x0349: PHI (r13v8 java.lang.String) = (r13v7 java.lang.String), (r13v11 java.lang.String) binds: [B:198:0x0345, B:80:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0200  */
    @Override // X.C1EYU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View LJJIJIIJI(final int r45, int r46, android.view.View r47, android.view.ViewGroup r48) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter.LJJIJIIJI(int, int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractFeedAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8 listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Map<Integer, FeedTypeConfig> configs = VideoViewHolderTypeProvider.LIZ.createConfigs();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        Intrinsics.checkNotNullParameter(configs, "configs");
        super(context, configs.size() + 100, feedContext.getFeedParamP().getEventType());
        this.i = context;
        this.j = inflater;
        this.k = listener;
        this.l = feedContext;
        this.f9769m = fragment;
        this.n = tapTouchListener;
        this.o = baseFeedPageParams;
        this.p = iHandlePlay;
        this.q = configs;
        this.r = new C1666030tLa();
        this.s = new C1673850tYC(baseFeedPageParams.LIZIZ());
        this.w = new DataSetObservable();
        this.x = true;
        C20279914Gs c20279914Gs = new C20279914Gs();
        C20279914Gs.LJIIIIZZ(this.b);
        this.z = c20279914Gs;
        this.B = new C1673900tYH(baseFeedPageParams);
        this.D = 500L;
        Object objLJIIIZ = C1ISK.LIZIZ.LJIIIZ();
        Intrinsics.checkNotNull(objLJIIIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.story.model.IFeedDataProcessor");
        this.G = CollectionsKt__CollectionsKt.mutableListOf(objLJIIIZ, new InterfaceC1023300ccv() { // from class: X.0tda
            @Override // X.InterfaceC1023300ccv
            public final Aweme LIZ(C1023970ce0 params, Aweme aweme) {
                AwemeActivity awemeActivity;
                String activityType;
                AwemeActivity awemeActivity2;
                String activityTag;
                IActivityCardResourceSetting iActivityCardResourceSettingLIZJ;
                ActivityCardResource[] activityCardResourceArrLIZ;
                String activityTag2;
                String activityType2;
                FeedEventCardClientData feedEventCardClientData;
                List<PreloadVideoInfo> preLoadVideoUrl;
                Intrinsics.checkNotNullParameter(params, "params");
                if (aweme != null) {
                    Set<String> set = C2138208Jd.LIZ;
                    if (!set.contains(aweme.getAid())) {
                        set.add(aweme.getAid());
                        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                        if (feedEventCardInfo != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null && (preLoadVideoUrl = feedEventCardClientData.getPreLoadVideoUrl()) != null) {
                            for (PreloadVideoInfo preloadVideoInfo : preLoadVideoUrl) {
                                String strLIZ = preloadVideoInfo.LIZ();
                                String strLIZIZ = preloadVideoInfo.LIZIZ();
                                if (strLIZ != null && strLIZ.length() != 0 && strLIZIZ != null && strLIZIZ.length() != 0) {
                                    PreloaderURLItem preloaderURLItem = new PreloaderURLItem(strLIZIZ, (String) null, 5242880L, new String[]{strLIZ});
                                    preloaderURLItem.setPriorityLevel(0);
                                    preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0tdn
                                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("processActivityData() called ");
                                            sb.append(preLoaderItemCallBackInfo.getKey());
                                            ALog.i("why", StringBuilderCache.release(sb));
                                        }
                                    });
                                    TTVideoEngine.addTask(preloaderURLItem);
                                }
                            }
                        }
                    }
                    if (((Boolean) VideoActivityCardAb.LIZ.getValue()).booleanValue()) {
                        AppContextManager.INSTANCE.getApplicationContext().getClassLoader();
                        if (aweme.feedEventCardInfo == null && aweme.getAwemeActivity() != null && (awemeActivity = aweme.getAwemeActivity()) != null && (activityType = awemeActivity.getActivityType()) != null && activityType.length() != 0 && (awemeActivity2 = aweme.getAwemeActivity()) != null && (activityTag = awemeActivity2.getActivityTag()) != null && activityTag.length() != 0) {
                            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityCardResourceSetting.class, false);
                            if (serviceFromMap != null) {
                                iActivityCardResourceSettingLIZJ = (IActivityCardResourceSetting) serviceFromMap;
                            } else {
                                iActivityCardResourceSettingLIZJ = ActivityCardResourceSetting.LIZJ();
                            }
                            if (iActivityCardResourceSettingLIZJ != null && (activityCardResourceArrLIZ = iActivityCardResourceSettingLIZJ.LIZ()) != null && activityCardResourceArrLIZ.length != 0) {
                                for (ActivityCardResource activityCardResource : activityCardResourceArrLIZ) {
                                    AwemeActivity awemeActivity3 = aweme.getAwemeActivity();
                                    if (awemeActivity3 != null) {
                                        activityTag2 = awemeActivity3.getActivityTag();
                                    } else {
                                        activityTag2 = null;
                                    }
                                    if (TextUtils.equals(activityTag2, activityCardResource.getActivityTag())) {
                                        AwemeActivity awemeActivity4 = aweme.getAwemeActivity();
                                        if (awemeActivity4 != null) {
                                            activityType2 = awemeActivity4.getActivityType();
                                        } else {
                                            activityType2 = null;
                                        }
                                        if (TextUtils.equals(activityType2, activityCardResource.getActivityType())) {
                                            FeedEventCardInfo feedEventCardInfo2 = new FeedEventCardInfo();
                                            feedEventCardInfo2.feData = activityCardResource.feData;
                                            feedEventCardInfo2.clientData = activityCardResource.clientData;
                                            feedEventCardInfo2.schema = activityCardResource.schema;
                                            feedEventCardInfo2.settingKey = activityCardResource.settingKey;
                                            feedEventCardInfo2.extra = activityCardResource.extra;
                                            aweme.feedEventCardInfo = feedEventCardInfo2;
                                            return aweme;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return aweme;
            }
        });
        this.H = LazyKt__LazyJVMKt.lazy(new Function0<Map<Integer, ? extends FeedTypeConfig>>() { // from class: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter$feedTypeConfigMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends FeedTypeConfig> invoke() {
                List<FeedTypeConfig> listLJJJ = this.this$0.LJJJ();
                this.this$0.getClass();
                List<FeedTypeConfig> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(listLJJJ, new AComparatorS55S0000000_1(16)));
                AbstractFeedAdapter abstractFeedAdapter = this.this$0;
                if (mutableList.size() > 0) {
                    mutableList.add(0, VideoErrorHolderTypeConfig.LJFF);
                } else {
                    mutableList.add(VideoErrorHolderTypeConfig.LJFF);
                }
                if (((Boolean) AdPhotosViewHolderDivideSettings.LIZ.getValue()).booleanValue()) {
                    abstractFeedAdapter.getClass();
                    DefaultHorizonPhotosViewHolderTypeConfig defaultHorizonPhotosViewHolderTypeConfig = DefaultHorizonPhotosViewHolderTypeConfig.LJI;
                    mutableList.add(new SoftAdPhotosHolderTypeConfig(defaultHorizonPhotosViewHolderTypeConfig));
                    mutableList.add(new HardAdPhotosHolderTypeConfig(defaultHorizonPhotosViewHolderTypeConfig));
                }
                mutableList.add(abstractFeedAdapter.LJJJJZ());
                mutableList.add(DefaultAntiAddictionHolderTypeConfig.LJFF);
                mutableList.add(DefaultProductCardViewHolderTypeConfig.LJFF);
                mutableList.add(DefaultGrootListVideoViewHolderTypeConfig.LJFF);
                mutableList.add(DefaultExplainReplayViewHolderTypeConfig.LJFF);
                mutableList.add(DefaultXiGuaVideoViewHolderTypeConfig.LJFF);
                mutableList.add(DefaultPlayableHolderTypeConfig.LJFF);
                mutableList.add(MentionFeedEmptyConfig.LJFF);
                mutableList.add(DefaultInteractivePlayableHolderTypeConfig.LJFF);
                mutableList.addAll((List) SimpleViewHolderTypeProvider.LIZIZ.getValue());
                Map<Integer, FeedTypeConfig> map = abstractFeedAdapter.q;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<Integer, FeedTypeConfig>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue());
                }
                mutableList.addAll(arrayList);
                if (FormatFeedCardExperiment.LIZ()) {
                    mutableList.add(FormatFeedVideoViewHolderTypeConfig.LJFF);
                }
                mutableList.add(abstractFeedAdapter.getSoftAdViewHolderTypeConfig());
                mutableList.add(abstractFeedAdapter.getHardAdViewHolderTypeConfig());
                mutableList.add(abstractFeedAdapter.LJJJLZIJ());
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                for (FeedTypeConfig feedTypeConfig : mutableList) {
                    arrayList2.add(TuplesKt.to(Integer.valueOf(feedTypeConfig.LIZ), feedTypeConfig));
                }
                return MapsKt__MapsKt.toMap(arrayList2);
            }
        });
        DataAsyncProcessor dataAsyncProcessor = new DataAsyncProcessor();
        this.I = dataAsyncProcessor;
        C938870aQk c938870aQk = C938870aQk.LIZ;
        C800630VMc.LIZ.getClass();
        if ((C800630VMc.LIZIZ & 4) == 4) {
            Task.callInBackground(new Callable() { // from class: X.0Lkz
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    System.currentTimeMillis();
                    this.a.getFeedTypeConfigMap();
                    System.currentTimeMillis();
                    this.a.preloadTypeConfig();
                    return Unit.INSTANCE;
                }
            });
        } else {
            System.currentTimeMillis();
            getFeedTypeConfigMap();
            System.currentTimeMillis();
            preloadTypeConfig();
        }
        LiveUserGsonOpt.LIZ.getClass();
        if ((((Number) LiveUserGsonOpt.LIZIZ.getValue()).intValue() & 1) == 1) {
            dataAsyncProcessor.LIZJ.add(c938870aQk);
        }
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        String eventType = getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        this.f9768J = familiarStoryService.LJIIL(fragment, fragment, eventType);
        new LinkedHashMap();
        this.L = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter$supportTDView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                String strLIZ;
                String eventType2 = this.this$0.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                C1673870tYE c1673870tYE = C1673910tYI.LIZ;
                boolean z = false;
                if (!TextUtils.isEmpty(c1673870tYE.LIZ()) && (strLIZ = c1673870tYE.LIZ()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) eventType2, false, 2, (Object) null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
