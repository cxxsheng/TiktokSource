package com.bytedance.ies.ugc.aweme.horizon.feed.component;

import X.C012I;
import X.C1075890dzk;
import X.C1660520tCh;
import X.C1661460tED;
import X.C1661470tEE;
import X.C1665080tK3;
import X.C1665090tK4;
import X.C1665110tK6;
import X.C21629419e5;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPhotosPreloadComponent extends AbsFeedComponent {
    public Aweme j;
    public IFeedViewHolder k;
    public final C1665110tK6 l;

    /* renamed from: m, reason: collision with root package name */
    public int f7691m;
    public IFeedViewHolder n;
    public int o;
    public int p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPhotosPreloadComponent";
    }

    public final void LJJZ() {
        C1660520tCh horizonPlayInfo;
        String aid;
        int i;
        String aid2;
        String eventType;
        String tabName;
        IFeedViewHolder iFeedViewHolder = this.k;
        if (iFeedViewHolder != null) {
            IFeedSlidesPhotosVM feedSlidesPhotosVM = iFeedViewHolder.getFeedSlidesPhotosVM();
            String aid3 = null;
            if (feedSlidesPhotosVM != null) {
                horizonPlayInfo = feedSlidesPhotosVM.getHorizonPlayInfo();
                if (horizonPlayInfo != null) {
                    String aid4 = this.a.getFeedParamP().getAid();
                    Aweme aweme = this.j;
                    if (aweme != null) {
                        aid3 = aweme.getAid();
                    }
                    horizonPlayInfo.LJIIJJI = Intrinsics.areEqual(aid4, aid3) ? 1 : 0;
                    horizonPlayInfo.LJIIJ = this.f7691m;
                    FeedParam paramP = this.a.getParamP();
                    String str = "";
                    if (paramP == null || (eventType = paramP.getEventType()) == null) {
                        eventType = "";
                    }
                    horizonPlayInfo.LJIILIIL = eventType;
                    FeedParam paramP2 = this.a.getParamP();
                    if (paramP2 != null && (tabName = paramP2.getTabName()) != null) {
                        str = tabName;
                    }
                    horizonPlayInfo.LJIIL = str;
                }
            } else {
                horizonPlayInfo = null;
            }
            C1665110tK6 c1665110tK6 = this.l;
            Aweme aweme2 = this.j;
            c1665110tK6.getClass();
            C1661470tEE c1661470tEE = new C1661470tEE();
            c1661470tEE.LIZ = horizonPlayInfo;
            final C1661460tED c1661460tED = new C1661460tED(aweme2, c1661470tEE);
            LruCache<String, C1665090tK4> lruCache = C1665080tK3.LIZ;
            Aweme aweme3 = c1661460tED.LIZ;
            if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                LruCache<String, C1665090tK4> lruCache2 = C1665080tK3.LIZ;
                final C1665090tK4 c1665090tK4 = lruCache2.get(aid);
                lruCache2.remove(aid);
                if (c1665090tK4 != null) {
                    final long j = c1665090tK4.LIZJ;
                    long j2 = c1665090tK4.LIZ;
                    final long j3 = 0;
                    if (j2 == 0) {
                        j3 = j;
                    } else {
                        long j4 = c1665090tK4.LIZIZ;
                        if (j4 == 0) {
                            j3 = -1;
                        } else if (j4 >= j2) {
                            j3 = j4 - j2;
                        }
                    }
                    LruCache<String, String> lruCache3 = HorizonPhotoUrlSelector.LIZ;
                    Aweme aweme4 = c1661460tED.LIZ;
                    if (aweme4 != null && (aid2 = aweme4.getAid()) != null && HorizonPhotoUrlSelector.LIZ.get(aid2) != null) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    final String strValueOf = String.valueOf(i);
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0tEC
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:98:0x01b2 A[Catch: JSONException -> 0x01b5, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01b5, blocks: (B:3:0x0005, B:5:0x0010, B:6:0x0014, B:10:0x0021, B:13:0x0028, B:15:0x0033, B:17:0x0037, B:18:0x003b, B:20:0x0047, B:22:0x004b, B:23:0x004f, B:25:0x0061, B:26:0x0063, B:28:0x0070, B:29:0x0072, B:31:0x007f, B:32:0x0081, B:34:0x008e, B:35:0x0090, B:37:0x009d, B:38:0x009f, B:40:0x00ac, B:41:0x00ae, B:43:0x00bb, B:44:0x00bd, B:46:0x00cb, B:48:0x00cf, B:49:0x00d1, B:63:0x010f, B:65:0x012a, B:66:0x012c, B:68:0x0139, B:69:0x013b, B:71:0x0148, B:72:0x014a, B:74:0x0157, B:80:0x0161, B:82:0x016e, B:83:0x0170, B:85:0x017d, B:88:0x0182, B:92:0x0199, B:94:0x01a4, B:96:0x01aa, B:97:0x01ae, B:98:0x01b2), top: B:110:0x0005 }] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 495
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1661450tEC.run():void");
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tK6] */
    public FeedPhotosPreloadComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = new Object() { // from class: X.0tK6
        };
        this.p = -1;
        this.q = LazyKt__LazyJVMKt.lazy((FeedPhotosPreloadComponent$preloadId$2) new Function0<Integer>() { // from class: com.bytedance.ies.ugc.aweme.horizon.feed.component.FeedPhotosPreloadComponent$preloadId$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int i;
                if (C012I.LIZ) {
                    i = R.layout.__res_0x7f0d3539;
                } else {
                    i = R.layout.__res_0x7f0d3538;
                }
                return Integer.valueOf(i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        super.onInternalEvent(c21629419e5);
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null && numValueOf.intValue() == 55) {
            Object obj = c21629419e5.LIZIZ;
            if ((obj instanceof C1075890dzk) && TextUtils.equals(((C1075890dzk) obj).LIZ, "on_page_selected")) {
                LJJZ();
                this.j = getCurrentAweme();
                this.k = getCurrentViewHolder();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0207, code lost:
    
        if (r1.equals("4") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0210, code lost:
    
        if (r1.equals("3") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0219, code lost:
    
        if (r1.equals("2") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x021c, code lost:
    
        r8 = ((com.bytedance.ies.ugc.aweme.photos.ab.SlidesSmartPlayTimePreloadAB.Config) r10.getValue()).getStayTimeLongPreloadCount();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ec  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r19) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.feed.component.FeedPhotosPreloadComponent.onPageSelected(int):void");
    }
}
