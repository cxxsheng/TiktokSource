package kotlin.jvm.internal;

import X.AbstractC215261196a;
import X.C146D;
import X.C196S;
import X.C196T;
import X.C196U;
import X.C215270196j;
import X.InterfaceC215275196o;
import Y.AObserverS272S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers.ButtonControllerPriority;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers.ExpandClickAreaController;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers.VisibleDurationMonitorController;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonHideDescAB;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AFLambdaS497S0000000_44 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(9);
    public final int $t;

    public static AFLambdaS497S0000000_44 get$arr$(int i) {
        AFLambdaS497S0000000_44 aFLambdaS497S0000000_44 = (AFLambdaS497S0000000_44) arr$.get(i);
        if (aFLambdaS497S0000000_44 != null) {
            return aFLambdaS497S0000000_44;
        }
        arr$.compareAndSet(i, null, new AFLambdaS497S0000000_44(i));
        return (AFLambdaS497S0000000_44) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS497S0000000_44(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        final C146D provider = (C146D) obj;
        final C196U buttonData = (C196U) obj2;
        final InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        return new AbstractC215261196a(provider, buttonData, nativeButtonComponentView) { // from class: X.196c
            @Override // X.AbstractC215261196a
            public final int LIZ() {
                return ButtonControllerPriority.PTY_CHANGE_SHOW_SECONDS_PRIORITY.getValue();
            }

            @Override // X.AbstractC215261196a
            public final void LIZJ() {
                C196U c196u = this.b;
                int i = c196u.LJ;
                C191Y c191yLIZ = C1569790qqM.LIZ(this.a.getFragment());
                if (c191yLIZ != null && c191yLIZ.Yk1() && c191yLIZ.e.LJII > 0) {
                    i -= c191yLIZ.c * 1000;
                }
                if (i < 0) {
                    i = 0;
                }
                c196u.LJ = i;
                C196U c196u2 = this.b;
                long j = c196u2.LJFF;
                C191Y c191yLIZ2 = C1569790qqM.LIZ(this.a.getFragment());
                if (c191yLIZ2 != null && c191yLIZ2.Yk1() && c191yLIZ2.e.LJII > 0) {
                    j -= c191yLIZ2.c * 1000;
                }
                c196u2.LJFF = j;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, buttonData, nativeButtonComponentView);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        final C146D provider = (C146D) obj;
        final C196U buttonData = (C196U) obj2;
        final InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        return new AbstractC215261196a(provider, buttonData, nativeButtonComponentView) { // from class: X.196d
            @Override // X.AbstractC215261196a
            public final int LIZ() {
                return ButtonControllerPriority.SLIDE_BACK_CHANGE_SHOW_SECONDS_PRIORITY.getValue();
            }

            @Override // X.AbstractC215261196a
            public final void LIZLLL() {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
                if ((awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getShowButtonSeconds() == 9999) || AnonymousClass1916.LIZ(this.a, false, false) == -1) {
                    return;
                }
                C196U c196u = this.b;
                c196u.LJ = 0;
                c196u.LJFF = 0L;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, buttonData, nativeButtonComponentView);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        C146D provider = (C146D) obj;
        C196U buttonData = (C196U) obj2;
        InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        return new ExpandClickAreaController(provider, buttonData, nativeButtonComponentView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        C146D provider = (C146D) obj;
        C196U buttonData = (C196U) obj2;
        InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        return new VisibleDurationMonitorController(provider, buttonData, nativeButtonComponentView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        final C146D provider = (C146D) obj;
        final C196U buttonData = (C196U) obj2;
        final InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        return new AbstractC215261196a(provider, buttonData, nativeButtonComponentView) { // from class: X.196k
            public C215286196z f;

            @Override // X.AbstractC215261196a
            public final void LIZJ() {
                this.c.LJI();
            }

            @Override // X.AbstractC215261196a
            public final void LJFF() {
                C215286196z c215286196z = this.f;
                if (c215286196z != null) {
                    C215289197c.LIZJ(c215286196z);
                }
                this.f = null;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [X.196z] */
            @Override // X.AbstractC215261196a
            public final void LIZLLL() {
                if (this.f == null) {
                    this.f = new InterfaceC215292197f() { // from class: X.196z
                        @Override // X.InterfaceC215292197f
                        public final void onChanged() {
                            this.LIZ.c.LJI();
                        }
                    };
                }
                C215286196z c215286196z = this.f;
                if (c215286196z != null) {
                    C215289197c.LIZIZ(c215286196z);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, buttonData, nativeButtonComponentView);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        final C146D provider = (C146D) obj;
        final C196U buttonData = (C196U) obj2;
        final InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        if (AwemeRawAdExtensions.LJIIJ(provider.getAweme())) {
            return new C196S(provider, buttonData, nativeButtonComponentView) { // from class: X.196V
                public final AObserverS272S0100000_44 l;

                @Override // X.AbstractC215261196a
                public final int LIZ() {
                    return ButtonControllerPriority.IMAGE_BUTTON_SHOW_PRIORITY.getValue();
                }

                @Override // X.C196S, X.AbstractC215261196a
                public final void LIZJ() {
                    ViewModelProvider viewModelProviderLIZ;
                    C1673220tXB c1673220tXB;
                    C1673830tYA<Pair<Boolean, Boolean>> c1673830tYA;
                    super.LIZJ();
                    Fragment fragment = this.b.LIZ.getFragment();
                    if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1673220tXB = (C1673220tXB) viewModelProviderLIZ.get(C1673220tXB.class)) != null && (c1673830tYA = c1673220tXB.b) != null) {
                        c1673830tYA.observe(fragment, this.l, false);
                    }
                }

                @Override // X.C196S
                public final boolean LJIILIIL() {
                    ImageAdData imageAdData;
                    Integer numValueOf;
                    if (CommonAdDataBaseUtils.LJJIJIL(this.d)) {
                        return true;
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
                    if (awemeRawAdLIZIZ == null) {
                        return false;
                    }
                    if (!CommonAdDataBaseUtils.LJL(this.d) && awemeRawAdLIZIZ.getImageAdData() != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null && imageAdData.getAdType() == 3) {
                        ImageAdData imageAdData2 = awemeRawAdLIZIZ.getImageAdData();
                        Integer numValueOf2 = null;
                        if (imageAdData2 != null) {
                            numValueOf = Integer.valueOf(imageAdData2.getChangeColorPosition());
                        } else {
                            numValueOf = null;
                        }
                        ImageAdData imageAdData3 = awemeRawAdLIZIZ.getImageAdData();
                        if (imageAdData3 != null) {
                            numValueOf2 = Integer.valueOf(imageAdData3.getShowButtonPosition());
                        }
                        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                            return false;
                        }
                    }
                    return super.LJIILIIL();
                }

                @Override // X.C196S, X.AbstractC215261196a
                public final void LJIIIIZZ(InterfaceC951730alU interfaceC951730alU) {
                    if (this.b.LJIIIIZZ) {
                        return;
                    }
                    super.LJIIIIZZ(interfaceC951730alU);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(provider, buttonData, nativeButtonComponentView);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                    Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
                    this.l = new AObserverS272S0100000_44(this, 3);
                }
            };
        }
        return new C196S(provider, buttonData, nativeButtonComponentView) { // from class: X.196Z
            @Override // X.AbstractC215261196a
            public final int LIZ() {
                return ButtonControllerPriority.VIDEO_BUTTON_SHOW_PRIORITY.getValue();
            }

            @Override // X.C196S, X.AbstractC215261196a
            public final void LJIIIIZZ(InterfaceC951730alU interfaceC951730alU) {
                Aweme aweme;
                AwemeRawAd awemeRawAdLIZIZ;
                List<AdLynxContainerModel> adLynxContainerModel;
                Object next;
                int showButtonColorSeconds;
                super.LJIIIIZZ(interfaceC951730alU);
                if (LJIILIIL() && !LJIIL()) {
                    if (AdFeedComponentEnum.MixCard.shouldLoad(this.a) && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) != null) {
                        Iterator<T> it = adLynxContainerModel.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((AdLynxContainerModel) next).getLynxType() == 13) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) next;
                        if (adLynxContainerModel2 != null && (showButtonColorSeconds = adLynxContainerModel2.getShowButtonColorSeconds()) > 0) {
                            LJIIJ(showButtonColorSeconds);
                        }
                    }
                    LJIIJ(this.b.LJFF);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, buttonData, nativeButtonComponentView);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(nativeButtonComponentView, "buttonView");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        final C146D provider = (C146D) obj;
        final C196U buttonData = (C196U) obj2;
        final InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        Aweme aweme = provider.getAweme();
        if (aweme != null && AwemeRawAdExtensions.LJII(aweme)) {
            return new AbstractC215261196a(provider, buttonData, nativeButtonComponentView) { // from class: X.196W
                public String f;

                @Override // X.AbstractC215261196a
                public final void LJFF() {
                    if (!TextUtils.isEmpty(this.f)) {
                        AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader().unbind(this.f, hashCode());
                        this.f = null;
                    }
                }

                @Override // X.AbstractC215261196a
                public final void LIZLLL() {
                    if (!CommonAdDataBaseUtils.LJLIIIL(this.d)) {
                        this.f = CommonAdDataBaseUtils.LJIILIIL(this.d);
                        AdDownloadModel adDownloadModelCreateDownloadModel = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(this.a.getContext(), AwemeRawAdExtensions.LIZIZ(this.d));
                        adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_feed_button");
                        ITTDownloader downloader = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader();
                        Context context = this.a.getContext();
                        int iHashCode = hashCode();
                        InterfaceC215275196o interfaceC215275196o = this.c;
                        Intrinsics.checkNotNull(interfaceC215275196o, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.IDownloadNativeButtonComponentView");
                        final InterfaceC215281196u interfaceC215281196u = (InterfaceC215281196u) interfaceC215275196o;
                        final C196U c196u = this.b;
                        downloader.bind(context, iHashCode, new DownloadStatusChangeListener(interfaceC215281196u, c196u) { // from class: X.196X
                            public final InterfaceC215281196u a;
                            public final C196U b;
                            public DownloadModel c;
                            public final Context d;

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onIdle() {
                                this.a.LJIILL(this.b.LIZIZ);
                            }

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onDownloadFailed(DownloadShortInfo shortInfo) {
                                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                                this.a.LIZLLL(this.d.getString(R.string.__res_0x7f11733e));
                            }

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onDownloadFinished(DownloadShortInfo shortInfo) {
                                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                                InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                                if (downloadDepend != null) {
                                    downloadDepend.LIZIZ(this.c);
                                }
                                this.a.LJIILJJIL(this.d.getString(R.string.__res_0x7f11149b));
                            }

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onInstalled(DownloadShortInfo shortInfo) {
                                String string;
                                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                                if (CommonAdDataBaseUtils.LJJJJJL(this.b.LIZ.getEventType())) {
                                    string = this.d.getString(R.string.open_immediately);
                                } else {
                                    string = this.d.getString(R.string.__res_0x7f1164b7);
                                }
                                Intrinsics.checkNotNull(string);
                                this.a.LJII(string);
                            }

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                                this.c = downloadModel;
                            }

                            {
                                Intrinsics.checkNotNullParameter(interfaceC215281196u, "nativeButtonComponentView");
                                Intrinsics.checkNotNullParameter(c196u, "buttonData");
                                this.a = interfaceC215281196u;
                                this.b = c196u;
                                this.d = c196u.LIZIZ();
                            }

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onDownloadPaused(DownloadShortInfo shortInfo, int i) {
                                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                                this.a.LIZ(this.d.getString(R.string.__res_0x7f111f0a));
                            }

                            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                            public final void onDownloadActive(DownloadShortInfo shortInfo, int i) {
                                long j;
                                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                                StringBuilder sb = StringBuilderCache.get();
                                long j2 = shortInfo.currentBytes;
                                long j3 = 0;
                                if ((j2 >> 20) >= 0) {
                                    j = j2 >> 20;
                                } else {
                                    j = 0;
                                }
                                sb.append(j);
                                sb.append("M/");
                                long j4 = shortInfo.totalBytes;
                                if ((j4 >> 20) >= 0) {
                                    j3 = j4 >> 20;
                                }
                                sb.append(j3);
                                sb.append('M');
                                String strRelease = StringBuilderCache.release(sb);
                                InterfaceC215281196u interfaceC215281196u2 = this.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.d.getString(R.string.__res_0x7f112640));
                                sb2.append(i);
                                sb2.append('%');
                                String strRelease2 = StringBuilderCache.release(sb2);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append('(');
                                sb3.append(strRelease);
                                sb3.append(')');
                                interfaceC215281196u2.LJIIJ(strRelease2, StringBuilderCache.release(sb3));
                            }
                        }, adDownloadModelCreateDownloadModel);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(provider, buttonData, nativeButtonComponentView);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                    Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        C146D provider = (C146D) obj;
        C196U buttonData = (C196U) obj2;
        InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        if (CommonAdDataBaseUtils.LJJJ(provider.getAweme())) {
            return new C196T(provider, buttonData, nativeButtonComponentView);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS497S0000000_44 aFLambdaS497S0000000_44, Object obj, Object obj2, Object obj3) {
        C146D provider = (C146D) obj;
        C196U buttonData = (C196U) obj2;
        InterfaceC215275196o nativeButtonComponentView = (InterfaceC215275196o) obj3;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        if (NativeButtonHideDescAB.LIZ(provider.getAweme())) {
            return new C215270196j(provider, buttonData, nativeButtonComponentView);
        }
        return null;
    }
}
