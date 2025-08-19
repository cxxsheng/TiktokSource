package kotlin.jvm.internal;

import X.C0SDQ;
import X.C0SGL;
import X.C0T1U;
import X.C21237017wz;
import X.C2274291DtI;
import X.C721270SAw;
import X.C721280SAx;
import X.InterfaceC679930Qey;
import Y.AConsumerS104S0100000_17;
import Y.AOSubscribeS8S1001000_7;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.content.manager.PoiEditPageMobHelper;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ImagesChooseCoverFragment;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMonitorKt;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ALambdaS45S0100100_17 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        PoiEditPageMobHelper.LIZIZ(aLambdaS45S0100100_17.j1);
        ((StaticImageVideoAutoMusicLoader) aLambdaS45S0100100_17.l0).LJIIIZ = false;
        C721270SAw.LJ("PoiImageEditingRootScene", "loadMusicSuccess");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        AVMusic it = (AVMusic) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((StaticImageVideoAutoMusicLoader) aLambdaS45S0100100_17.l0).LJFF(aLambdaS45S0100100_17.j1, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        AVMusic it = (AVMusic) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((StaticImageVideoAutoMusicLoader) aLambdaS45S0100100_17.l0).LJFF(aLambdaS45S0100100_17.j1, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        PoiEditPageMobHelper.LIZIZ(aLambdaS45S0100100_17.j1);
        ((StaticImageVideoAutoMusicLoader) aLambdaS45S0100100_17.l0).LJIIIZ = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        C721280SAx c721280SAx = C721270SAw.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiImageEditingRootScene");
        sb.append("  ");
        sb.append("loadMusicError");
        StringBuilderCache.release(sb);
        c721280SAx.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afc, C2274291DtI.LJFF((InfiniEditTextPanelBottomAreaComponent) aLambdaS45S0100100_17.l0));
        TextMonitorKt.LIZLLL(((InfiniEditTextPanelBottomAreaComponent) aLambdaS45S0100100_17.l0).getCreationData(), false, aLambdaS45S0100100_17.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        Throwable th = (Throwable) obj;
        ((HashtagStickerEditComponentV2) aLambdaS45S0100100_17.l0).x0(HashtagNetworkState.Error);
        Lazy lazy = HashtagStickerMobUtils.LIZ;
        String message = th.getMessage();
        Integer numValueOf = null;
        if ((th instanceof Exception) && th != null) {
            numValueOf = Integer.valueOf(C21237017wz.LIZ(th));
        }
        HashtagStickerMobUtils.LIZJ(0, message, numValueOf, System.currentTimeMillis() - aLambdaS45S0100100_17.j1, 0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step("click_next", Long.valueOf(aLambdaS45S0100100_17.j1));
        PublishData publishDataT0 = ((PublishPrefMobComponent) aLambdaS45S0100100_17.l0).t0();
        if (publishDataT0 != null) {
            String shootWay = publishDataT0.getMobData().getEditReportModel().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            path.param("shoot_way", shootWay);
            path.param("enter_from", publishDataT0.getMobData().getEditReportModel().getEnterFrom());
            path.param("content_type", publishDataT0.getMobData().getContentType());
            path.param("publish_content_type", publishDataT0.getMobData().getContentType());
            path.param("content_source", publishDataT0.getMobData().getContentSource());
            path.param("creation_id", publishDataT0.getCreationId());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, aLambdaS45S0100100_17.j1 / ((Number) aLambdaS45S0100100_17.l0).floatValue(), null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -1025, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, aLambdaS45S0100100_17.j1 / ((Number) aLambdaS45S0100100_17.l0).floatValue(), null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -1025, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S0100100_17 aLambdaS45S0100100_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ImagesChooseCoverFragment imagesChooseCoverFragment = (ImagesChooseCoverFragment) aLambdaS45S0100100_17.l0;
        final long j = aLambdaS45S0100100_17.j1;
        PublishData publishData = imagesChooseCoverFragment.u;
        if (publishData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishData");
            publishData = null;
        }
        ImagesChooseCoverFragment.wV(publishData).setImageCurrentIndex(imagesChooseCoverFragment.r);
        Context context = imagesChooseCoverFragment.getContext();
        Intrinsics.checkNotNull(context);
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = "正在合成...";
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1101, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        imagesChooseCoverFragment.p = interfaceC679930QeyLIZ;
        C0T1U c0t1u = new C0T1U() { // from class: X.0T1G
            @Override // X.C0T1U
            public final void onComplete() {
                InterfaceC679930Qey interfaceC679930Qey = imagesChooseCoverFragment.p;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                ViewGroup viewGroup = imagesChooseCoverFragment.j;
                C0T1S c0t1s = null;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeaderContainer");
                    viewGroup = null;
                }
                viewGroup.setVisibility(4);
                ImagesChooseCoverFragment imagesChooseCoverFragment2 = imagesChooseCoverFragment;
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                imagesChooseCoverFragment2.getClass();
                CreativeMonitorExperiment.LJII("image_select_cover_save_action", new ALambdaS21S0000100_16(jCurrentTimeMillis, 18));
                C0T1S c0t1s2 = imagesChooseCoverFragment.d;
                if (c0t1s2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDependency");
                } else {
                    c0t1s = c0t1s2;
                }
                c0t1s.LLLIILIL(false);
            }
        };
        List<C0SDQ> list = imagesChooseCoverFragment.y;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            Observable observableCreate = Observable.create(new AOSubscribeS8S1001000_7(imagesChooseCoverFragment.CV(imagesChooseCoverFragment.r), (int) list.get(imagesChooseCoverFragment.r).LIZIZ, 2));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(imagesChooseCoverFragment, c0t1u, 86), 9), new AConsumerS104S0100000_17(AFLambdaS362S0000000_9.get$arr$(385), 9));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            imagesChooseCoverFragment.f12633t.add(disposableSubscribe);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniEditTextPanelBottomAreaComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(HashtagStickerEditComponentV2 hashtagStickerEditComponentV2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = hashtagStickerEditComponentV2;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(ImagesChooseCoverFragment imagesChooseCoverFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = imagesChooseCoverFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = staticImageVideoAutoMusicLoader;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(long j, PublishPrefMobComponent publishPrefMobComponent, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = publishPrefMobComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(long j, StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = staticImageVideoAutoMusicLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0100100_17(long j, Object obj, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = obj;
    }
}
