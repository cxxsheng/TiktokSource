package com.ss.android.ugc.aweme.commercialize.search;

import X.AbstractC878530YRs;
import X.C0Y1L;
import X.C0YJ2;
import X.C1162460gFN;
import X.C1192970h2a;
import X.C1219210hiu;
import X.C867940XuX;
import X.C870250XyG;
import X.C871270Xzu;
import X.C872910Y6c;
import X.C876050YIe;
import X.C890720YqB;
import X.InterfaceC869450Xwy;
import X.InterfaceC869950Xxm;
import X.InterfaceC870240XyF;
import X.InterfaceC870590Xyo;
import X.InterfaceC871300Xzx;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdSingleVideoCard;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchAdSingleVideoCard extends AbstractCachalotCard<SearchMixFeed> implements C0YJ2, InterfaceC870590Xyo, View.OnAttachStateChangeListener, InterfaceC869950Xxm {
    public final ViewGroup e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public LinearLayout i;
    public Aweme j;
    public C1219210hiu k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public int f9205m;
    public ItemMobParam n;
    public final C867940XuX o;

    @Override // X.InterfaceC870590Xyo
    public final void LJFF() {
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0YJ2
    public final void onDestroy() {
    }

    @Override // X.InterfaceC870590Xyo
    public final void onLoading() {
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // X.InterfaceC870590Xyo
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC870590Xyo
    public final void onViewDetachedFromWindow() {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    /* loaded from: classes12.dex */
    public static final class Factory extends AbstractC878530YRs<SearchMixFeed> {
        public static volatile Factory LIZJ;
        public final String LIZIZ = "107";

        public static Factory LIZ() {
            if (LIZJ == null) {
                synchronized (Factory.class) {
                    if (LIZJ == null) {
                        LIZJ = new Factory();
                    }
                }
            }
            return LIZJ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public final String getCardType() {
            return this.LIZIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
        public final CachalotCard<?> createRenderableCard(CachalotContext context, ViewGroup parent, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SearchAdSingleVideoCard(parent, context);
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.n;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    public final InterfaceC869450Xwy LJJLIIIJJIZ() {
        return (InterfaceC869450Xwy) this.l.getValue();
    }

    public final SearchSimpleVideoView LJJLIIIJLLLLLLLZ() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchSimpleVideoView) value;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.C0YJ2
    public final void onPause() {
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ != null) {
            interfaceC869450XwyLJJLIIIJJIZ.LIZ();
        }
    }

    public final String getTokenType() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.j);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdStyleType() == 13) {
            return "brand_ad_sup";
        }
        return "brand_ad_reg";
    }

    @Override // X.InterfaceC870590Xyo
    public final void onPlay() {
        this.f9205m = C0Y1L.LIZIZ().LJFF;
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ != null) {
            interfaceC869450XwyLJJLIIIJJIZ.LIZJ();
        }
    }

    @Override // X.InterfaceC870590Xyo
    public final void onEnded() {
        String aid;
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ != null) {
            interfaceC869450XwyLJJLIIIJJIZ.onPlayCompleted();
        }
        this.f9205m++;
        C0Y1L.LIZIZ().LJFF = this.f9205m;
        C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
        if (c890720YqBLJIIJJI != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c890720YqBLJIIJJI.LJI(aid);
        }
    }

    @Override // X.InterfaceC870590Xyo
    public final void onFirstFrame() {
        C0Y1L.LIZIZ().LJFF = 0;
        this.f9205m = C0Y1L.LIZIZ().LJFF;
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ != null) {
            interfaceC869450XwyLJJLIIIJJIZ.LIZLLL();
        }
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ2 != null) {
            interfaceC869450XwyLJJLIIIJJIZ2.onRenderFirstFrame();
        }
    }

    @Override // X.C0YJ2
    public final void onResume() {
        Context context;
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ != null) {
            interfaceC869450XwyLJJLIIIJJIZ.onResume();
        }
        Object objLJFF = getContext().LJFF("FragmentActivity");
        if ((objLJFF instanceof FragmentActivity) && (context = (Context) objLJFF) != null) {
            SearchSimpleVideoView searchSimpleVideoViewLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            Aweme aweme = this.j;
            this.o.getClass();
            searchSimpleVideoViewLJJLIIIJLLLLLLLZ.setDiggAndDialogData(new C871270Xzu(context, aweme));
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ;
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ2;
        AwemeRawAd awemeRawAdLIZIZ;
        long videoLength;
        Video video;
        super.onDetachedFromWindow();
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ3 = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ3 != null) {
            interfaceC869450XwyLJJLIIIJJIZ3.onViewDetachedFromWindow(getView());
        }
        if (this.j != null && (((interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ()) == null || !interfaceC869450XwyLJJLIIIJJIZ.LJIILJJIL()) && (interfaceC869450XwyLJJLIIIJJIZ2 = LJJLIIIJJIZ()) != null)) {
            interfaceC869450XwyLJJLIIIJJIZ2.getLog();
            C872910Y6c c872910Y6c = C872910Y6c.LIZ;
            long progress = LJJLIIIJLLLLLLLZ().getProgress();
            Aweme aweme = this.j;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            Aweme aweme2 = this.j;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                videoLength = video.getVideoLength();
            } else {
                videoLength = 0;
            }
            c872910Y6c.LJII(progress, awemeRawAdLIZIZ, videoLength, this.f9205m + 1);
        }
        C1219210hiu c1219210hiu = this.k;
        if (c1219210hiu != null) {
            c1219210hiu.LJIJ = false;
            EventBusWrapper.post(new C1162460gFN(true, false));
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC870590Xyo
    public final void onError(String errorStr) {
        Intrinsics.checkNotNullParameter(errorStr, "errorStr");
    }

    @Subscribe
    public final void logResultClick(C870250XyG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C876050YIe.LJIIIIZZ(this.n, AwemeRawAdExtensions.LIZIZ(this.j), event.LIZ, getTokenType());
    }

    @Override // X.InterfaceC870590Xyo
    public final void LJJIZ(int i) {
        long duration;
        Video video;
        InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (interfaceC869450XwyLJJLIIIJJIZ != null) {
            long j = i;
            Aweme aweme = this.o.LIZ.j;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            interfaceC869450XwyLJJLIIIJJIZ.onPlayProgressChange(null, j, duration);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C1192970h2a.LIZ(getView(), new Runnable() { // from class: X.0XuY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ;
                SearchAdSingleVideoCard searchAdSingleVideoCard = this.a;
                Aweme aweme = searchAdSingleVideoCard.j;
                if (aweme != null && (interfaceC869450XwyLJJLIIIJJIZ = searchAdSingleVideoCard.LJJLIIIJJIZ()) != null) {
                    interfaceC869450XwyLJJLIIIJJIZ.LIZIZ(searchAdSingleVideoCard.getView(), aweme);
                }
            }
        });
        C1219210hiu c1219210hiu = this.k;
        if (c1219210hiu != null) {
            c1219210hiu.LJIJ = true;
            EventBusWrapper.post(new C1162460gFN(false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdSingleVideoCard(ViewGroup parent, final CachalotContext cachalotContext) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.e = parent;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 145));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 146));
        this.l = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS852S0100000_21(this, 144));
        this.o = new C867940XuX(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4kd_res_0x7f0ac64c).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0XyE
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                UIUtils.updateLayoutMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LJJLIIIJLLLLLLLZ(), R.id.oe4), -3, -3, -3, view.getHeight());
            }
        });
        getView().addOnAttachStateChangeListener(this);
        LJJLIIIJLLLLLLLZ().setShowProgressBar(false);
        SearchSimpleVideoView searchSimpleVideoViewLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
        searchSimpleVideoViewLJJLIIIJLLLLLLLZ.getClass();
        CollectionsKt__MutableCollectionsKt.addAll(searchSimpleVideoViewLJJLIIIJLLLLLLLZ.n, new InterfaceC870590Xyo[]{this});
        SearchSimpleVideoView searchSimpleVideoViewLJJLIIIJLLLLLLLZ2 = LJJLIIIJLLLLLLLZ();
        InterfaceC870240XyF interfaceC870240XyF = new InterfaceC870240XyF() { // from class: X.0XyD
            @Override // X.InterfaceC870240XyF
            public final void LIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                InterfaceC869450Xwy interfaceC869450XwyLJJLIIIJJIZ = this.LIZ.LJJLIIIJJIZ();
                if (interfaceC869450XwyLJJLIIIJJIZ != null) {
                    interfaceC869450XwyLJJLIIIJJIZ.getLog();
                    C872910Y6c c872910Y6c = C872910Y6c.LIZ;
                    Aweme aweme = this.LIZ.j;
                    if (aweme != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    c872910Y6c.LJ(awemeRawAdLIZIZ);
                }
            }
        };
        searchSimpleVideoViewLJJLIIIJLLLLLLLZ2.getClass();
        searchSimpleVideoViewLJJLIIIJLLLLLLLZ2.o = interfaceC870240XyF;
        LJJLIIIJLLLLLLLZ().LIZ(new InterfaceC871300Xzx() { // from class: X.0XyC
            @Override // X.InterfaceC871300Xzx
            public final void LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
            @Override // X.InterfaceC871300Xzx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r12) {
                /*
                    Method dump skipped, instructions count: 297
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C870210XyC.LIZ(android.view.View):void");
            }

            @Override // X.InterfaceC871300Xzx
            public final void LIZJ(float f, float f2, View view) {
                String aid;
                Intrinsics.checkNotNullParameter(view, "view");
                C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
                if (c890720YqBLJIIJJI != null) {
                    Aweme aweme = this.LIZ.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    c890720YqBLJIIJJI.LJFF(aid);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019a A[PHI: r9
      0x019a: PHI (r9v2 java.lang.String) = (r9v7 java.lang.String), (r9v8 java.lang.String) binds: [B:72:0x0198, B:70:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e4  */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r18, org.json.JSONObject r19) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.SearchAdSingleVideoCard.onBindData(java.lang.Object, org.json.JSONObject):void");
    }
}
